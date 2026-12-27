<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<%@ include file="layout/header.jsp" %>

<form action="${ctx}/student/list" method="post" id="bt_search">
    <input type="text" name="keyword" value="${keyword}">
    <button type="submit">검색</button>
</form>

    <table id="tb_list" class="table table-dark table-striped">
        <thead>
            <tr class="text-center">
                <th>번호</th>
                <th>학번</th>
                <th>학과</th>
                <th>이름</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="student" items="${paging.content}" varStatus="loop">
                <tr class="text-center">
                    <td>${paging.totalElements - (paging.number*paging.size) - loop.index}</td>
                    <td>${student.studentNo}</td>
                    <td>${student.department}</td>
                    <td>
                        <a href="${ctx}/student/detail/${student.id}"><c:out value="${student.studentName}" /></a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <!-- 페이징처리 시작 -->
     <c:if test="${!paging.isEmpty()}">
        <ul class="pagination justify-content-center">
            <li class="page-item ${!paging.hasPrevious() ? 'disabled' : ''}">
                <a class="page-link" href="?page=${paging.number - 1}"><span>이전</span></a>
            </li>
            <c:forEach var="page" begin="0" end="${paging.totalPages - 1}">
                <c:if test="${page >= paging.number - 5 and page <= paging.number + 5}">
                    <li class="page-item ${page == paging.number ? 'active' : ''}">
                        <a class="page-link" href="?page=${page}">${page}</a>
                    </li>
                </c:if>
                <li class="page-item ${page == paging.number ? 'active' : ''}">
                    <a class="page-link" href="?page=${page}">${page}</a>
                </li>
            </c:forEach>
            <li class="page-item ${!paging.hasNext() ? 'disabled' : ''}">
                <a class="page-link" href="?page=${paging.number + 1}"><span>다음</span></a>
            </li>
        </ul>
     </c:if>
     <!-- 페이징처리 끝 -->

     <%@ include file="layout/footer.jsp" %>