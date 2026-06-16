<%-- 
    Document   : book_session
    Created on : 16 Jun 2026, 3:33:00 PM
    Author     : MP2-4
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Book Session</title>
    </head>
    <%@ include file = "header.jsp" %>
    <body>
        <form action="BookSessionServlet" method="POST">
            <label for="name">Student Name</label>
            <input type="text" id="name" name="name"><br><br>
            <label for="branch">Branch Location</label>
            <input type="text" id="branch" name="branch"><br><br>
            <label for="lesson">Lesson type</label>
            <input type="text" id="lesson" name="lesson"><br><br>
            <input type="submit" value="Sumbit">
        </form>
    </body>
    <%@ include file = "footer.jsp" %>
</html>
