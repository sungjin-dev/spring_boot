<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>Document</title>
</head>
<body>
    <h1>리뷰 수정하기</h1>
    <form action="${pageContext.request.contextPath}/review/modify/${review.id}" method="post">

        <p>제목 : <input name="subject" value="<c:out value='${review.subject}'/>"></p>
         <textarea name="content" id="content" rows="15"><c:out value='${review.content}'/></textarea>

        <p><button type="submit">등록하기</button></p>
    </form>
</body>
</html>