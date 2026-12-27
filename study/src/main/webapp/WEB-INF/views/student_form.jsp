<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<%@ include file="layout/header.jsp" %>

<div class = "container">
    <h5 class="my-3 border-bottom pb-2">학생 등록</h5>

    <form:form modelAttribute="studentForm" method="post">
        <jsp:include page="/WEB-INF/views/form_errors.jsp">
            <jsp:param name="forName" value="studentForm" />
        </jsp:include>
        <div class="mb-3">
            <label for="studentNo" class="form-label">학번</label> 
            <input type="text" name="studentNo" id="studentNo" value="${studentForm.studentNo}" class="form-control" />
        </div>

        <div class="mb-3">
            <label for="studentName" class="form-label">학생이름</label> 
            <input type="text" name="studentName" id="studentName" value="${studentForm.studentName}" class="form-control" />
        </div>

        <div class="mb-3">
            <label for="department" class="form-label">학과</label> 
            <input type="text" name="department" id="department" value="${studentForm.department}" class="form-control" />
        </div>
            
        <input type="submit" value="저장하기" class="btn btn-primary my-2">
    </form:form>
</div>

<%@ include file="layout/footer.jsp" %>