<%-- 
    Document   : addedStudent
    Created on : 16 Apr 2024, 10:44:29 PM
    Author     : User
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Student Added</title>
    </head>
    <body>
        <h1>Student Added</h1>
        <%
            String name=(String)request.getAttribute("name");
            String surname=(String)request.getAttribute("surname");
            Integer studNum=(Integer)request.getAttribute("studNum");
        
        %>
        <p>
            Student succefully added:
            <br>
            Name:<b><%=name%></b>
            <br>
            Surname: :<b><%=surname%></b>
            <br>
            Student Number: <b><%=studNum%></b>
            
        </p>
        <p>
            Click <a href="addStudent.html">here</a> to add another student or Click <a href="index.html">here</a> to go back to main page 
        </p>
    </body>
</html>
