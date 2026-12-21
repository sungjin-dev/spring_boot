<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>상품 등록</title>
    <link href="/css/index.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
</head>
<body>
    <div id="wrap1">
    <h1>상품 등록하기</h1>
    <form action="${pageContext.request.contextPath}/product/create" method="post" id="pro_form">
        <p>상품명 <input name="productName" value="<c:out value='${productName}'/>"> </p> 
        <p>가격 : <input name="price" value="<c:out value='${price}'/>"></p>
        <p>설명 : <input name="description" value="<c:out value='${description}'/>"></p>
        <p><button type="submit">정보 등록</button></p>
    </form>
    </div>
</body>
</html>