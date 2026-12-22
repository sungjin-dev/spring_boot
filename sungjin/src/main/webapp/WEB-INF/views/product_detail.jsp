<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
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
  <div id="wrap">
    <h1>${product.productName}</h1>
    <p>가격: ${product.price}</p>
    <p>설명: ${product.description}</p>

    <a href="${pageContext.request.contextPath}/product/modify/${product.id}">상품 정보 수정</a>
    <form action="${pageContext.request.contextPath}/product/delete/${product.id}" method="post">
        <p><button type="submit" id="bt_delete">상품 정보 삭제</button></p>
    </form>

    <ul class="list-group">
    <c:forEach var="review" items="${product.reviewList}">
        <li class="list-group-item">
            <strong><c:out value="${review.subject}" /></strong>
            <p class="mb-0"><c:out value="${review.content}" /></p>
        <a href="${pageContext.request.contextPath}/review/modify/${review.id}">리뷰 수정</a>
        </li>
    </c:forEach>
    <c:if test="${empty product.reviewList}">
        <li class="list-group-item text-muted">등록된 리뷰가 없습니다.</li>
    </c:if>
</ul>
    </form>
    <div class="mb-3">
        <form:form action="${pageContext.request.contextPath}/review/create/${product.id}" modelAttribute="reviewForm" method="post">
        <jsp:include page="/WEB-INF/views/form_errors.jsp">
            <jsp:param name="formName" value="reviewForm" />
        </jsp:include>
        
        <label for="exampleFormControlInput1" class="form-label">제목</label>
         <input name="subject" value="<c:out value='${subject}'/>" placeholder="좋은 상품입니다!"> 
    <div class="mb-3">
        <label for="exampleFormControlTextarea1" class="form-label">리뷰 등록</label>
         <textarea name="content" class="form-control" id="exampleFormControlTextarea1" rows="5"></textarea>
         <input type="submit" value="리뷰 등록" class="btn btn-primary">
        </form:form>
    </div>
  </div>
</body>
</html>