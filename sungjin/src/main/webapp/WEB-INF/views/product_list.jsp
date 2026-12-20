<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>Document</title>
</head>
<body>
    <form action="${pageContext.request.contextPath}/product/list" method="get">
        <input type="text" name="keyword" value="${keyword}">
        <button type="submit">검색</button>
    </form>

    <table>
        <thead>
            <tr>
                <th>상품명</th>
                <th>가격</th>
                <th>설명</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="product" items="${productList}" varStatus="status">
                <tr>
                    <td>
                        <a href="<c:url value='/product/detail/${product.id}'/>">${product.productName}</a>
                    </td>
                    <td>${product.price}</td>
                    <td>${product.description}</td>
                    
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>