<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Jakarta Pages Learning View</title>
</head>
<body>
    <main>
        <h1>Hello, <c:out value="${requestScope.displayName}" /></h1>
        <p>This value was prepared by the controller and rendered with EL.</p>
        <h2>Topics</h2>
        <ul>
            <c:forEach var="topic" items="${requestScope.learningTopics}">
                <li><c:out value="${topic}" /></li>
            </c:forEach>
        </ul>
    </main>
</body>
</html>
