pipeline {
    agent any
    tools {
        jdk 'java17'
        maven 'Maven3'
    }
    environment {
        APP_NAME   = "register-app-pipeline"
        RELEASE    = "1.0.0"
        DOCKER_USER = "varadavasu"
        DOCKER_PASS = 'docker-jenkins'

        IMAGE_NAME = "${DOCKER_USER}" + "/" + "${APP_NAME}"
        IMAGE_TAG  = "${RELEASE}-${BUILD_NUMBER}"
    }
    stages {
        stage('cleanup') {
            steps {
                cleanWs()
            }
        }
        stage('Checkout') {
            steps {
                git branch: 'main',
                    credentialsId: 'github-creds',
                    url: 'https://github.com/varadavasu/microservices-demo.git'
            }
        }
        stage('Build application') {
            steps {
                sh "mvn clean package"
            }
        }
        stage('Test application') {
            steps {
                sh "mvn test"
            }
        } 
        stage('sonarqube analysis') {
            steps {
                script {
                    withSonarQubeEnv('sonarqube-server') {
                      sh 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:sonar'
                    }
                }
            }
        }
        stage("Quality Gate"){
              steps {
                 script {
                    waitForQualityGate abortPipeline: false, credentialsId: 'jenkins-sonarqube-token'
                 }
             }
        }
        stage('Build & Push Docker Image') {
           steps {
              script {

                  docker.withRegistry('', DOCKER_PASS) {
                     docker_image = docker.build "${IMAGE_NAME}"
                  }

                     docker.withRegistry('', DOCKER_PASS) {
                     docker_image.push("${IMAGE_TAG}")
                     docker_image.push('latest')
                     }
              }
           }
        }
        stage('Cleanup Artifacts') {
          steps {
             script {
                sh "docker rmi ${IMAGE_NAME}:${IMAGE_TAG}"
                sh "docker rmi ${IMAGE_NAME}:latest"
            }
         }
       }
    }
}
