<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>Document</title>
</head>

<jsp:include page="/WEB-INF/views/layout/header.jsp" />

    <h1>상품 정보 수정하기</h1>
    <form action="${pageContext.request.contextPath}/product/modify/${product.id}" method="post">

        <p>상품명 <input name="productName" value="<c:out value='${product.productName}'/>" readonly > </p> 
        <p>가격 : <input name="price" value="<c:out value='${price}'/>"></p>
        <p>설명 : <input name="description" value="<c:out value='${description}'/>"></p>
        
        <p><button type="submit">등록하기</button></p>
    </form>
</body>
</html>