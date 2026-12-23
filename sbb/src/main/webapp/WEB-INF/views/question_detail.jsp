<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>


    <jsp:include page="/WEB-INF/views/layout/header.jsp" />

   
    <div class="p-3 text-primary-emphasis bg-primary-subtle border border-primary-subtle rounded-3">
        <h2 class="border-bottom py-2"><c:out value="${question.subject}" /></h2>
    </div>
    <div class="card my-3">
        <div class="card-body">
            <div class="card-text" style="white-space: pre-line;"><c:out value="${question.content}" /></div>
            
            <div class="mb-2">
                <c:if test="${question.author != null}">
                    <c:out value="${question.author.username}" /></div>
                </c:if>

            <div class="card-text" style="white-space: pre-line;"><c:out value="${question.createDate}" /></div>   
             
    <div id="wrap">

        <h5><c:out value="${fn:length(question.answerList)}" />개의 답변이 있습니다. </h5>

        <div>
            <c:forEach var="answer" items="${question.answerList}">
                
            <div class="card my-3">
                <div class="card-body">
                     <div class="card-text" style="white-space:pre-line;">
                        <c:out value="${answer.content}" />
                     </div> 
                     <div class="d-flex justify-content-end">
                        <div class="badge bg-light text-dark p-2 text-start">
                            <div class="mb-2">
                                <c:if test="${answer.author != null}">
                                    <c:out value="${answer.author.username}" />
                                </c:if>
                            </div>
                            <div>${answer.createDate}</div>
                        </div>
                     </div>  
                </div>
            </div>
        </c:forEach>

        <div class="container-sm mt-3">
            
                <form:form action="${ctx}/answer/create/${question.id}" modelAttribute="answerForm" method="post" cssClass="my-3">
                    <jsp:include page="/WEB-INF/views/form_errors.jsp">
                        <jsp:param name="forName" value="answerForm" />
                    </jsp:include>
                    <sec:authorize access="isAnonymous()">
                        <form:textarea path="content"  disabled="true" cssClass="form-control" rows="10" />
                    </sec:authorize>
                    <sec:authorize access="isAuthenticated()">
                        <form:textarea path="content" cssClass="form-control" rows="10" />
                    </sec:authorize>
                <input type="submit" value="답변 등록" class="btn btn-primary  my-2">
             </form:form>
        </div>
   </div>
   <jsp:include page="/WEB-INF/views/layout/footer.jsp" />