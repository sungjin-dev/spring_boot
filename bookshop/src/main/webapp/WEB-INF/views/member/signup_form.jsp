<%@ page contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>

<%@ include file="../layout/header.jsp" %>

<div class="container my-3">
    <div class="my-3 border-bottom">
        <div>
            <h4>회원가입</h4>
        </div>
    </div>
<form:form action="${ctx}/user/signup" modelAttribute="userCreateForm" method="post">
    <jsp:include page="/WEB-INF/views/form_errors.jsp">
        <jsp:param name="forName" value="userCreateForm" />
    </jsp:include>
    <div class="mb-3">
        <label for="memberId" class="form-label">사용자ID</label>
        <form:input path="memberId" cssClass="form-control" />
    </div>
    <div class="mb-3">
        <label for="memberName" class="form-label">이름</label>
        <form:input path="memberName" cssClass="form-control" />
    </div>
    <div class="mb-3">
        <label for="password1" class="form-label">비밀번호</label>
        <form:password path="password1" cssClass="form-control" />
    </div>
    <div class="mb-3">
        <label for="password2" class="form-label">비밀번호 확인</label>
        <form:password path="password2" cssClass="form-control" />
    </div>
    <div class="mb-3">
        <label for="email" class="form-label">이메일</label>
        <form:input path="email" type="email" cssClass="form-control" />
    </div>
    <div class="mb-3">
        <label for="memberGender" class="form-label">성별</label>
        <form:radiobutton path="memberGender" value="남성" />남성
        <form:radiobutton path="memberGender" value="여성" />여성
    </div>
    <div class="mb-3">
        <label for="phoneNo" class="form-label">휴대폰 번호</label>
        <form:input path="phoneNo" type="phoneNo" cssClass="form-control" />
    </div>
    <div class="mb-3">
        <label for="address" class="form-label">주소</label>
        <form:input path="address" type="address" cssClass="form-control" />
    </div>
    <div class="mb-3">
        <label for="memberBirth" class="form-label">생일</label>
        <form:input path="memberBirth" type="memberBirth" cssClass="form-control" />
    </div>

    <button type="submit" class="btn btn-primary">회원가입</button>
</form:form>
</div>
<%@ include file="../layout/footer.jsp" %>    
