<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>상품 등록</title>
</head>
<body>
    <h1>상품 등록하기</h1>
    <form action="${pageContext.request.contextPath}/product/create" method="post">
        <p>상품명 <input name="productName" value="<c:out value='${productName}'/>"> </p> 
        <p>가격 : <input name="price" value="<c:out value='${price}'/>"></p>
        <p>설명 : <input name="description" value="<c:out value='${description}'/>"></p>
        <p><button type="submit">정보 등록</button></p>
    </form>
</body>
</html>