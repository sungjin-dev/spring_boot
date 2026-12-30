<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>

<jsp:include page="/WEB-INF/views/layout/header.jsp" />
  <div class="container my-3">
    
    <h2 class="border-bottom py-2"><c:out value="${member.username}"/></h2>
    <p>DIO: ${member.dio}</p>
    <p>이메일: ${member.email}</p>
    
    <div class="d-flex justify-content-end">
            <c:if test="${member.modifyDate != null}">
                <div class="badge bg-light text-dark p-2 text-start mx-3">
                    <div class="mb-2">modified at</div>
                    <div>${member.modifyDate}</div>
                </div>
            </c:if>
            <div class="badge bg-light text-dark p-2 text-start">
                <div>${member.createDate}</div> 
            </div>
        
    </div>

    <div class="my-3">
            <a href="${ctx}/member/modify/${member.id}" class="btn btn-sm btn-outline-secondary">상품 수정</a>
            <a href="javascript:void(0);" data-uri="${ctx}/member/delete/${member.id}" class="delete btn btn-sm btn-outline-secondary">삭제</a>     
    </div>

    <!-- 답변 개수 -->
     <h5 class="border-bottom my-3 py-2">${fn:length(member.comtList)}개의 리뷰 </h5>
    <c:if test="${empty member.comtList}">
        <p class="list-group-item text-muted">등록된 리뷰가 없습니다.</p>
    </c:if>

    <c:forEach var="comt" items="${member.comtList}">
        <a id="comt_${comt.id}"></a>
        
        <div class="card-text">${comt.content}</div>
            
        <div class="d-flex justify-content-end">

            <c:if test="${comt.modifyDate != null}">
                <div class="badge bg-light text-dark p-2 text-start mx-3">
                    <div class="mb-2">modified at</div>
                    <div>${comt.modifyDate}</div>
                </div>
            </c:if>
            <div class="badge bg-light text-dark p-2 text-start">
                <div>${comt.createDate}</div>
            </div>
        </div>    

        <div class="my-3">
            <a href="${ctx}/comt/modify/${comt.id}" class="btn btn-sm btn-outline-secondary">수정</a>
            <a href="javascript:void(0)" data-uri="${ctx}/comt/delete/${comt.id}" class="delete btn btn-sm btn-outline-secondary">삭제</a>
        </div>
        
    </c:forEach>


    <!-- 리뷰 작성 -->
    <div class="mb-3">
    <form:form action="${pageContext.request.contextPath}/comt/create/${member.id}"
               modelAttribute="comtCreateDto" method="post">
        <jsp:include page="/WEB-INF/views/form_errors.jsp">
            <jsp:param name="forName" value="comtCreateDto" />
        </jsp:include>

        <label for="content" class="form-label">리뷰 등록</label>
        <sec:authorize access="isAnonymous()">
            <form:textarea path="content" disabled="true" cssClass="form-control" rows="5" />
        </sec:authorize>
        <sec:authorize access="isAuthenticated()">
            <form:textarea path="content" cssClass="form-control" rows="5" />
            <input type="submit" value="리뷰 등록" class="btn btn-primary">
        </sec:authorize>
    </form:form>
</div>
  <!-- 자바스크립트 넣기 -->
   <script type='text/javascript'>
    const delete_elements = document.getElementsByClassName("delete");
    Array.from(delete_elements).forEach(function(element) {
        element.addEventListener('click', function() {
            if (confirm("정말 삭제하시겠습니까?")) {
                location.href = this.dataset.uri;
            };    
        });
    });
    const recommend_elements = document.getElementsByClassName("recommend");
    Array.from(recommend_elements).forEach(function(element) {
        element.addEventListener('click', function() {
            if (confirm("정말 추천하시겠습니까?")) {
                location.href = this.dataset.uri;
            };    
        });
    });
   </script>
   
<%@ include file="layout/footer.jsp" %>