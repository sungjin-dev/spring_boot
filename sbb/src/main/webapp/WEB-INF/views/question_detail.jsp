<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>질문 상세</title>

    <link href="/css/style.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
</head>
<body>
    <jsp:include page="/WEB-INF/views/layout/header.jsp" />

    <div class="p-3 text-primary-emphasis bg-primary-subtle border border-primary-subtle rounded-3">
        <h1>${question.subject}</h1>
    </div>

    <small class="text-body-secondary">${question.content}</small>
  
    <div id="wrap">

        <h5><c:out value="${fn:length(question.answerList)}" />개의 답변이 있습니다. </h5>

        <div>
            <c:forEach var="answer" items="${question.answerList}">
                <table class="answer_table">
                   <tbody>
                    <tr>
                    <td id="answer_td">답변: <c:out value="${answer.content}" /></td> 
                    <td>수정</td> 
                    <td>삭제</td> 
                   </tr>   
                   </tbody>    
                </table>   
            </c:forEach>     
        </div>

        <div class="container-sm mt-3">
            
                <form:form action="${pageContext.request.contextPath}/answer/create/${question.id}" modelAttribute="answerForm" method="post">
                    <jsp:include page="/WEB-INF/views/form_errors.jsp">
                        <jsp:param name="formName" value="answerForm" />
                    </jsp:include>
               
                <p>제목
                    <input type="text" name="subject" id="subject">
                </p>
                <p>답변</p>
                <textarea name="content" id="content" rows="15"></textarea>
                <input type="submit" value="답변 등록" class="btn btn-primary">
             </form:form>
        </div>
   </div>
   <jsp:include page="/WEB-INF/views/layout/footer.jsp" />
</body>
</html>