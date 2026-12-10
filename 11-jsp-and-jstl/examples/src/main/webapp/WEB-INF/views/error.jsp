<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Request could not be completed</title>
</head>
<body>
    <main>
        <h1>We could not complete the request</h1>
        <p>Reference: <c:out value="${requestScope.requestId}" /></p>
        <p>Please retry or contact support with the reference above.</p>
    </main>
</body>
</html>
