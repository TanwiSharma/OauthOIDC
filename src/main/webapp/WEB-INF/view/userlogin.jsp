<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@page import="java.util.List"%>
<%@page import="java.util.Arrays"%>

<html>
<head>
    <title>View Admin List</title>
    <link href="/static/css/style.css" rel="stylesheet">
</head>
<body>
<p>here it is ${users}</p>

    <c:forEach items="${users}" var="element">
    <tr>
        <td>${element.userId}</td>
        <td>${element.fName}</td>
        <td>${element.lName}</td>
        <td>${element.location}</td> </tr>
    </c:forEach>

</body>
</html>