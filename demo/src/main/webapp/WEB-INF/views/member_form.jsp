<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>

<%@ include file="layout/header.jsp" %>

<div class="container my-3">
    <div class="my-3 border-bottom">
        <div>
            <h4>회원가입</h4>
        </div>
    </div>
    <form:form action="${ctx}/member/create" modelAttribute="memberCreateDto" method="post">
        <jsp:include page="/WEB-INF/views/form_errors.jsp">
            <jsp:param name="forName" value="memberCreateDto" />
        </jsp:include>
        <div class="mb-3">
            <label for="username" class="form-label" value="${memberCreateDto.username}">사용자ID</label>
            <form:input path="username" cssClass="form-control" />
        </div>

        <div class="mb-3">
            <label for="bio" class="form-label" value="${memberCreateDto.bio}">bio</label>
            <form:input path="bio" cssClass="form-control" />
        </div>
        
        <div class="mb-3">
            <label for="email" class="form-label" value="${memberCreateDto.email}">이메일</label>
            <form:input path="email" cssClass="form-control" />
        </div>
        <button type="submit" class="btn btn-primary">회원가입</button>
    </form:form>
</div>
<%@ include file="layout/footer.jsp" %>