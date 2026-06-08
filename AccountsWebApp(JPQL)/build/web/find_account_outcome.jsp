<%-- 
    Document   : find_account_outcome
    Created on : 20 Apr 2026, 20:48:00
    Author     : Lenovo
--%>

<%@page import="java.util.List"%>
<%@page import="za.ac.tut.entities.Acount"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Find Account Outcome Page</title>
    </head>
    <body>
        <h1>Find Account Outcome</h1>

        <p>
            Below are the details for the account you requested.
        </p>

        <%
            

            List<Acount> list = (List<Acount>)request.getAttribute("list");
            
            for(int x = 0; x < list.size(); x++){
            Acount ac = list.get(x);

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
            <%}%>


        <ol>
            <li>Click <a href='index.html'>here</a> to go to the home page</li>
            <li>Click <a href='admin_menu.html'>here</a> to go to the menu page</li>
        </ol>
    </body>
</html>
