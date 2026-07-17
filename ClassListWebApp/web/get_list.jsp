<%-- 
    Document   : get_list
    Created on : 17 Apr 2024, 1:03:31 PM
    Author     : User
--%>

<%@page import="za.ac.tut.entity.Student"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Display page</title>
    </head>
    <body>
        <h1>Student List</h1>
        <%
           List<Student> list=(List<Student>)request.getAttribute("list");
        %>
        <p>
           <%
               for(int x=0; x<list.size(); x++){
                   Student num=list.get(x);
                   String name=num.getName();
                   String surname=num.getSurname();
                   int studNum=num.getStudNum();
                   %>
                   <b><%=name%></b> 
                   <br>
                   <b><%=surname%></b>
                   <br>
                   <b><%=studNum%></b>
                    <%
               }
               
           %>
        </p>
    </body>
</html>
