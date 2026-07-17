<%-- 
    Document   : removedStudent
    Created on : 16 Apr 2024, 11:59:32 PM
    Author     : User
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>REMOVED STUDENTE</title>
    </head>
    <body>
        <h1>Removed Student</h1>
        <%
            int studNum=(Integer)request.getAttribute("studNum");
        %>
        <p>
            Student number <b><%=studNum%></b> was removed successfully.
        </p>
    </body>
</html>
