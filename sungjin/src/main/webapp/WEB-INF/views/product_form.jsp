<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>상품 등록</title>
    <link href="/css/index.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
</head>

    <jsp:include page="/WEB-INF/views/layout/header.jsp" />

    <div class = "container">
        <h5 class="my-3 border-bottom pb-2">상품 등록</h5>

        <form:form modelAttribute="productForm"  method="post">
            <jsp:include page="/WEB-INF/views/form_errors.jsp">
                <jsp:param name="formName" value="productForm" />
            </jsp:include>
        
            <div class="mb-3">
                <label for="productName" class="form-label">상품명</label> 
                <input type="text" name="productName" id="productName" value="${productForm.productName}" class="form-control" />
            </div>   
            <div class="mb-3">
                <label for="price" class="form-label">가격</label> 
                <input type="text" name="price" id="price" value="${productForm.price}" class="form-control" />
            </div>   
            <div class="mb-3">
                <label for="description" class="form-label">설명</label> 
                <input type="text" name="description" id="description" value="${productForm.description}" class="form-control" />
            </div>   
        
            <input type="submit" value="저장하기" class="btn btn-primary my-2">
        </form:form>
    </div>
        <jsp:include page="/WEB-INF/views/layout/footer.jsp" />
</body>
</html>