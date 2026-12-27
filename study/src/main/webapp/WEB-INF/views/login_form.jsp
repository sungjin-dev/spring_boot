<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<%@ include file="layout/header.jsp" %>

<%--CSRF 토큰을 직접 hidden
<form>을 쓰면 CSRF 토큰이 실제로 어떤 name과 value로 전송되는지 명시
action="${ctx}/user/login" 경로도 한눈에--%>

<div class="container my-3">
    <form action="${ctx}/user/login" method="post">
        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />
            <c:if test="${param.error != null}">
                 <div class="alert alert-danger">사용자ID 또는 비밀번호를 확인해 주세요.</div>
            </c:if>
        <div class="mb-3">
            <label for="username" class="form-label">사용자ID</label>
            <input type="text" name="username" id="username" class="form-control">
        </div>   
        <div class="mb-3">
            <label for="password" class="form-label">비밀번호</label>
            <input type="password" name="password" id="password" class="form-control">
        </div>   
        <button type="submit" class="btn btn-primary">로그인</button>  
    </form>
</div>
<%@ include file="layout/footer.jsp" %>