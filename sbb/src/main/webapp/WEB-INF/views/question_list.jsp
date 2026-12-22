<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>Document</title>
</head>
<body>
    <jsp:include page="/WEB-INF/views/layout/header.jsp" />

    <c:set var="ctx" value="${pageContext.request.contextPath}" />
    <div class="w-80 p-3">

   
    <table class="table table-Light table-striped-columns">
        <thead class="table-dark">
            <tr>
                <th>번호</th>
                <th>제목</th>
                <th>내용</th>
                <th>작성일시</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="question" items="${paging.content}" varStatus="loop">
                <tr>
                    <td>${paging.totalElements - (paging.number * paging.size) - loop.index}</td>
                    <td>
                        <a href="${ctx}/question/detail/${question.id}"><c:out value = "${question.subject}" /></a>
                        <c:if test="${fn:length(question.answerList) > 0}">
                            <span class="text-danger small ms-2">${fn:length(question.answerList)}</span>
                        </c:if>
                    </td>
                    <td>${question.content}</td>
                    <td>${question.createDate}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    <!--페이징처리시작-->
    <c:if test="${!paging.isEmpty()}">
        <ul class="pagination justify-content-center">
            <li class="page-item ${!paging.hasPrevious() ? 'disabled' :''}">    
                <a class="page-link" href="?page=${paging.number -1}">
                    <span>이전</span>
                </a>
            </li>
            <c:forEach var="page" begin="0" end="${paging.totalPages -1}">
                <c:if test="${page >= paging.number - 5 and page <= paging.number+5}">
                    <li class="page-item ${page == paging.number ? 'active' : ''}">
                        <a class="page-link" href="?page=${page}">${page}</a>
                    </li> 
                </c:if>
             </c:forEach>
            <li class="page-item ${!paging.hasNext() ? 'disabled' : ''}">
                <a class="page-link" href="?page=${paging.number + 1}">
                    <span>다음</span> 
                </a>
            </li>
        </ul>
    </c:if>
    <div>
        <a href="${ctx}/question/create" class="btn btn-primary">질문 등록하기</a>
    </div>
   
    <jsp:include page="/WEB-INF/views/layout/footer.jsp" />
 </div>
</body>
</html>

