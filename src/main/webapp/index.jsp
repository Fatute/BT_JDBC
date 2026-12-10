<%@ taglib prefix ="c" uri="jakarta.tags.core"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Murach Java Servlet and JSP</title>
    <style>
        table, th, td {
            border: 1px solid black;
            border-collapse: collapse;
        }
    </style>
</head>
<body>
    <h1 style="font-weight:bold;color:steelblue">The SQL Gateway</h1>
    <p>Enter an SQL statement and click Execute button</p>

    <h2><b>SQL Statement:</b></h2>

    <c:if test="${statement == null}">
        <c:set var="statement" value="select * from User_test" />
    </c:if>

    <form action="gateway" method="post">
        <textarea name="statement" cols="60" rows="8"><c:out value="${statement}"/></textarea>
        <br>
        <input type="submit" value="Execute">
    </form>

    <h2><b>SQL results:</b></h2>
    ${sqlResult}
</body>
</html>
