<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>Document</title>
    <link href="/css/index.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
</head>

<jsp:include page="/WEB-INF/views/layout/header.jsp" />

    <div class="search">
     <a href="<c:url value='/product/create'/>">상품 추가하기</a>
    <form action="${pageContext.request.contextPath}/product/list" method="get" id="bt_search">
        <input type="text" name="keyword" value="${keyword}">
        <button type="submit">검색</button>
    </form>
    

    <table id="tb_list" class="table table-dark table-striped">
        <thead>
            <tr>
                <th>상품명</th>
                <th>가격(원)</th>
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
    </div>
</body>
</html>