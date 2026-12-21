<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>

    <link href="/css/style.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
</head>
<body>
    <div class = "container">
        <h5 class="my-3 border-bottom pb-2">질문 등록</h5>
        <form action="${pageContext.request.contextPath}/question/create" modelAttribute="questionForm" method="post">

            <!--  전체 검증 오류 출격 -->
              <spring:hasBindErrors name="questionForm">
                <c:if test="${errors.hasGlobalErrors() or errors.hasFieldErrors()}">
                    <div class="alert alert-danger" role="alert">
                        <c:forEach items="${errors.allErrors}" var="err">
                            <div>${err.defaultMessege}</div>
                        </c:forEach>
                    </div>
                </c:if>
              </spring:hasBindErrors>

            <!-- <jsp:include page="/WEB-INF/views/form_errors.jsp" /> -->

            <div class="mb-3">
                <label for="subject" class="form-label">제목</label>
                <input type="text" name ="subject" id="subject"  value="${questionForm.subject}" class="form-control" />
            </div>
            <div class="mb-3">
                <label for="content" class="form-label">내용</label>
                <textarea name="content" id="content" class="form-control" rows="10">${questionForm.content}</textarea>
            </div>
            <input type="submit" value="저장하기" class="btn btn-primary my-2">
        </form>
    </div>
    
    <script src="http://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>