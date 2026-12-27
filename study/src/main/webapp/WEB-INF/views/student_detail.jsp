<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<%@ include file="layout/header.jsp" %>


<div class="my-3">
    <c:if test="${pageContext.request.userPrincipal != null and student.author != null
        and pageContext.request.userPrincipal.name == student.author.username}">
        <a href="${ctx}/student/modify/${student.id}" class="btn btn-sm btn-outline-secondary">수정</a>
        <a href="javascript:void(0);" data-uri="${ctx}/student/delete/${student.id}" class="delete btn btn-sm btn-outline-secondary">삭제</a>
    </c:if>
</div>

<script type='text/javascript'>
const delete_elements = document.getElementsByClassName("delete");
Array.from(delete_elements).forEach(function(element) {
    element.addEventListener('click', function() {
        if (confirm("정말로 삭제하시겠습니까?")) {
            location.href = this.dataset.uri;
        };
    });
});
</script>

<%@ include file="layout/footer.jsp" %>