@GetMappin**value = "/users", produces = "tex**html")
public**tring users() {
    return """
**  <html>
    <head>
   **style>
    body{**nt-family:Arial;background:#f5**fa;padding**0px;}
**  .card{background:white;padding:****;border-radius:10px;max-width:**0px;margin:auto;}
   **able{width:100%%;border-collapse:**llapse;}
    th**d**adding:12**;border-bottom:1px solid #ddd;}
 ** th{background:#0078d7;color:whit**}
    </style>
    </head>
    <b**y>
    <div class='card'>
       **h1>👤 User Management Service</h1**        <h3>Registered Customers<**3>

        <table>
            <**>
                <th>ID</th>
   **           <th>Name</th>
        **      <th>Email</th>
            **  <th>Status</th>
            </t**
            <tr>
               **td>101</td>
                <td>J**n Smith</td>
                <td>**hn@example.com</td>
             ** <td>Active</td>
            </tr**            <tr>
                **d>102</td>
                <td>Em** Watson</td>
                <td>**ma@example.com</td>
             ** <td>Active</td**            </tr>
            <tr**                <td>103</td>
    **          <td**obert Lee</td>
               **td>robert@example.com</td>
**              <td>Premium</td>
  **        </**>
        </table>

    </div>
**  </body>
    </html>
    ""**
}
