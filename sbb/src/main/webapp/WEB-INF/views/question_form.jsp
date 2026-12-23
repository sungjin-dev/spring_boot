<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>

    <jsp:include page="/WEB-INF/views/layout/header.jsp" />

    <div class = "container">
        <h5 class="my-3 border-bottom pb-2">질문 등록</h5>

            <form:form modelAttribute="questionForm" method="post">
                <jsp:include page="/WEB-INF/views/form_errors.jsp">
                    <jsp:param name="forName" value="questionForm" />
                </jsp:include>
                
                <div class="mb-3">
                    <label for="subject" class="form-label">제목</label>
                    <input type="text" name ="subject" id="subject"  value="${questionForm.subject}" class="form-control" />
                </div>
                <div class="mb-3">
                    <label for="content" class="form-label">내용</label>
                    <textarea name="content" id="content" class="form-control" rows="10">${questionForm.content}</textarea>
                </div>
                <input type="submit" value="저장하기" class="btn btn-primary my-2">

            </form:form>
    </div>
    <jsp:include page="/WEB-INF/views/layout/footer.jsp" />

