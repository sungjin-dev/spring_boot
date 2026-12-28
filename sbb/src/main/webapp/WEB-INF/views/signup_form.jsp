<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>

<jsp:include page="/WEB-INF/views/layout/header.jsp" />

<div class="container my-3">
    <div class="my-3 border-bottom">
        <div>
            <h4>회원가입</h4>
        </div>
    </div>
    <form:form action="${ctx}/user/signup" modelAttribute="siteUserCreateForm" method="post">
        <jsp:include page="/WEB-INF/views/form_errors.jsp">
            <jsp:param name="forName" value="siteUserCreateForm" />
        </jsp:include>
        <div class="mb-3">
            <label for="username" class="form-label" value="${siteUserCreateForm.username}">사용자ID</label>
            <form:input path="username" cssClass="form-control" />
        </div>
        <div class="mb-3">
            <label for="password1" class="form-label" value="${siteUserCreateForm.password1}">비밀번호</label>
            <form:input path="password1" cssClass="form-control" />
        </div>

        <div class="mb-3">
            <label for="password2" class="form-label" value="${siteUserCreateForm.password2}">비밀번호 확인</label>
            <form:input path="password2" cssClass="form-control" />
        </div>
        <div class="mb-3">
            <label for="email" class="form-label" value="${siteUserCreateForm.email}">이메일</label>
            <form:input path="email" cssClass="form-control" />
        </div>
        <button type="submit" class="btn btn-primary">회원가입</button>
    </form:form>
</div>
<%@ include file="layout/footer.jsp" %>