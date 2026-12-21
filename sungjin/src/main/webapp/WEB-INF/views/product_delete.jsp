<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>Document</title>
</head>

<body>
    <form action="${pageContext.request.contextPath}/product/delete/${product.id}" method="post">
        <p><button type="submit">삭제하기</button></p>
    </form>
</body>
</html>