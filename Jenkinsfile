pipeline {
    agent any
    tools {
        jdk 'java17'
        maven 'Maven3'
    }
    environment {
        IMAGE_NAME = "your-dockerhub-username/microservices-demo"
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
                scripts {
                    withSonarQubeEnv(credentialsId: 'jenkins-sonarqube-token') {
                      sh 'mvn sonar:sonar'
                    }
                }
            }
        }
    }
}
