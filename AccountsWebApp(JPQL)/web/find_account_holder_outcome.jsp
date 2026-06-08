<%-- 
    Document   : find_account_holder_outcome
    Created on : 20 Apr 2026, 20:56:37
    Author     : Lenovo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Find Account Holder Outcome Page</title>
    </head>
    <body>
        <h1>Find Account Holder Outcome</h1>
        
        <p>
            Below are the details for the account you requested.
        </p>

        <%
            Acount ac = (Acount) request.getAttribute("ac");

            Long id = ac.getId();
            Double balance = ac.getBalance();
            String name = ac.getaHolder().getName();
            String surname = ac.getaHolder().getSurname();
            String cell1 = ac.getaHolder().getContacts().get(0);
        %>

        <table>
            <tr>
                <td>Account Number:</td>
                <td><%=id%></td>
            </tr>
            <tr>
                <td>Balance:</td>
                <td><%=balance%></td>
            </tr>
            <tr>
                <td>Name:</td>
                <td><%=name%></td>
            </tr>
            <tr>
                <td>Surname:</td>
                <td><%=surname%></td>
            </tr>
            <tr>
                <td>Cell Number:</td>
                <td><%=cell1%></td>
            </tr>
        </table>


        <ol>
            <li>Click <a href='index.html'>here</a> to go to the home page</li>
            <li>Click <a href='admin_menu.html'>here</a> to go to the menu page</li>
        </ol>
    </body>
</html>
