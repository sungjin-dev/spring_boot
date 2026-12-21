<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>Document</title>
</head>
<body>
    <h1>Hello Template</h1>
    <table>
        <thead>
            <tr>
                <!-- <th>번호</th> -->
                <th>제목</th>
                <th>내용</th>
                <th>작성일시</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="question" items="${questionList}" varStatus="status">
                <tr>
                    <td>
                        <a href="<c:url value='/question/detail/${question.id}'/>">${question.subject}</a>
                    </td>
                    <td>${question.content}</td>
                    <td>${question.createDate}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    <a href="${pageContext.request.contextPath}/question/create" class="btn btn-primary">질문 등록하기</a>
</body>
</html>