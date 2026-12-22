<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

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
    <c:set var="ctx" value="${pageContext.request.contextPath}" />

    <div class="search">
     
    <form action="${pageContext.request.contextPath}/product/list" method="get" id="bt_search">
        <input type="text" name="keyword" value="${keyword}">
        <button type="submit">검색</button>
    </form>
    

    <table id="tb_list" class="table table-dark table-striped">
        <thead>
            <tr>
                <th>번호</th>
                <th>상품명</th>
                <th>가격(원)</th>
                <th>설명</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="product" items="${paging.content}" varStatus="loop">
                <tr>
                    <!-- <td>${loop.count}</td> -->
                     <td>${paging.totalElements - (paging.number*paging.size) - loop.index}</td>

                    <td>
                        <a href="${ctx}/product/detail/${product.id}"><c:out value ="${product.productName}" /></a>
                        <c:if test="${fn:length(question.answerList) > 0}">
                            <span class="text-danger small ms-2">${fn:length(question.answerList)}
                            </span>
                        </c:if>
                    </td>
                    <td>${product.price}</td>
                    <td>${product.description}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    <!-- 페이징처리 시작 -->
    <c:if test="${!paging.isEmpty()}">
        <ul class="pagination justify-content-center">
            <li class="page-item ${!paging.hasPrevious() ? 'disabled' : ''}">
                <a class="page-link" href="?page=${paging.number -1}">
                    <span>이전</span>
                </a>
            </li>
            <c:forEach var="page" begin="0" end="${paging.totalPages -1}">
                <c:if test="${page >= paging.number - 5 and page <= pagin.number + 5 }">
                <li class="page-item ${page == paging.number ? 'active' : ''}">
                    <a class="page-link" href="?page=${page}">${page}</a>
                </li>
                </c:if>
            </c:forEach>
            <li class="page-item ${!paging.hasNext() ? 'disabled' : ''}">
                <a class="page-link" href="?page=${paging.number + 1}">
                    <span>다음</span>
                </a>
            </li>
        </ul>
    </c:if>
    <!-- 페이징처리 끝 -->
     <a href="${ctx}/product/create" class="btn btn-primary">상품 추가하기</a>
    </div>
    <%@ include file="layout/footer.jsp" %>
</body>
</html>