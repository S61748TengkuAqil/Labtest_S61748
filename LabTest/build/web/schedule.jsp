<%-- 
    Document   : schedule
    Created on : 16 Jun 2026, 3:52:53 PM
    Author     : MP2-4
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <%@ include file = "header.jsp" %>
    <body>
        
        <table border="1" cellpadding="5">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Branch Location</th>
                    <th>Lesson Type</th>
                    <th>Status</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="session" items="${sessionList}">
                    <tr>
                        <td><c:out value="${session.sessionId}"/></td>
                        <td><c:out value="${session.name}"/></td>
                        <td><c:out value="${session.branch}"/></td>
                        <td><c:out value="${session.lesson}" /></td>
                        <td><c:out value="${session.status}" /></td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </body>
    <%@ include file = "footer.jsp" %>
</html>
