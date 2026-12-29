<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>

<%@ include file="../layout/header.jsp" %>

  <div class="container my-3">
    
    <h2 class="border-bottom py-2"><c:out value="${goods.goods_title}"/></h2>
    <table>
  <thead>
    <tr>
      <th>항목</th>
      <th>내용</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <th>종류</th>
      <td>${goods.goods_sort}</td>
    </tr>
    <tr>
      <th>저자</th>
      <td>${goods.goods_writer}</td>
    </tr>
    <tr>
      <th>출판사</th>
      <td>${goods.goods_publisher}</td>
    </tr>
    <tr>
      <th>판매가격</th>
      <td>${goods.goods_sales_price}</td>
    </tr>
    <tr>
      <th>상품포인트</th>
      <td>${goods.goods_point}</td>
    </tr>
    <tr>
      <th>출판일</th>
      <td>${goods.publishedDate}</td>
    </tr>
    <tr>
      <th>총페이지 수</th>
      <td>${goods.goods_total_page}</td>
    </tr>
    <tr>
      <th>식별번호</th>
      <td>${goods.goods_isbn}</td>
    </tr>
    <tr>
      <th>배달요금</th>
      <td>${goods.goods_delivery_price}</td>
    </tr>
    <tr>
      <th>운송날짜</th>
      <td>${goods.goods_delivery_date}</td>
    </tr>
    <tr>
      <th>분류</th>
      <td>${goods.goods_status}</td>
    </tr>
    <tr>
      <th>책소개</th>
      <td>${goods.goods_intro}</td>
    </tr>
    <tr>
      <th>저자 소개</th>
      <td>${goods.goods_writer_intro}</td>
    </tr>
    <tr>
      <th>출판사평</th>
      <td>${goods.goods_publisher_comment}</td>
    </tr>
    <tr>
      <th>추천사</th>
      <td>${goods.goods_recommendation}</td>
    </tr>
    <tr>
      <th>목차</th>
      <td>${goods.goods_contents_order}</td>
    </tr>
    <tr>
      <th>입고일</th>
      <td>${goods.goods_entered_date}</td>
    </tr>
  </tbody>
</table>
    
    <div class="d-flex justify-content-end">
            <c:if test="${goods.modifyDate != null}">
                <div class="badge bg-light text-dark p-2 text-start mx-3">
                    <div class="mb-2">modified at</div>
                    <div>${commonUtil.format(goods.modifyDate)}</div>
                </div>
            </c:if>
            <div class="badge bg-light text-dark p-2 text-start">
                <div class="mb-2">
                    <c:if test="${goods.author != null}">
                        <c:out value="${goods.author.memberId}" />
                    </c:if>
                </div>
                <div>${commonUtil.format(goods.createDate)}</div> 
        </div>
        
    </div>

    <div class="my-3">

        <a href="javascript:void(0);" class="recommend btn btn-sm btn-outline-secondary" data-uri="${ctx}/goods/vote/${goods.id}">
            추천<span class="badge rounded-pill bg-success">${fn:length(goods.voter)}</span>
        </a>

        <c:if test="${pageContext.request.userPrincipal !=null and goods.author != null
                        and pageContext.request.userPrincipal.name == goods.author.memberId}">
            <a href="${ctx}/goods/modify/${goods.id}" class="btn btn-sm btn-outline-secondary">상품 수정</a>
            <a href="javascript:void(0);" data-uri="${ctx}/goods/delete/${goods.id}" class="delete btn btn-sm btn-outline-secondary">삭제</a>
        </c:if>      
    </div>

    <!-- 답변 개수 -->
     <h5 class="border-bottom my-3 py-2">${fn:length(goods.reviewList)}개의 리뷰 </h5>
    <c:if test="${empty goods.reviewList}">
        <p class="list-group-item text-muted">등록된 리뷰가 없습니다.</p>
    </c:if>

    <ul class="list-group">
    <c:forEach var="review" items="${goods.reviewList}">
        <a id="review_${review.id}"></a>
        <li class="list-group-item">
        
        <div class="card-text">${commonUtil.markdown(review.content)}</div>
            
        <div class="d-flex justify-content-end">

            <c:if test="${review.modifyDate != null}">
                <div class="badge bg-light text-dark p-2 text-start mx-3">
                    <div class="mb-2">modified at</div>
                    <div>${commonUtil.format(review.modifyDate)}</div>
                </div>
            </c:if>
            <div class="badge bg-light text-dark p-2 text-start">
                <div class="mb-2">
                    <c:if test="${review.author != null}">
                        <c:out value="${review.author.memberId}" />
                    </c:if>
                </div>
                <div>${commonUtil.format(review.createDate)}</div>
            </div>
        </div>    

        <div class="my-3">

            <a href="javascript:void(0);" class="recommend btn btn-sm btn-outline-secondary" data-uri="${ctx}/review/vote/${review.id}">
                추천<span class="badge rounded-pill bg-success">${fn:length(review.voter)}</span>
            </a>

            <c:if test="${pageContext.request.userPrincipal != null and review.author != null
                        and 
                    pageContext.request.userPrincipal.name == review.author.memberId}">
                    <a href="${ctx}/review/modify/${review.id}" class="btn btn-sm btn-outline-secondary">수정</a>
                    <a href="javascript:void(0)" data-uri="${ctx}/review/delete/${review.id}" class="delete btn btn-sm btn-outline-secondary">삭제</a>
            </c:if>
        </div>
        
        </li>
    </c:forEach>
</ul>

    <!-- 리뷰 작성 -->
    <div class="mb-3">
    <form:form action="${pageContext.request.contextPath}/review/create/${goods.id}"
               modelAttribute="reviewForm" method="post">
        <jsp:include page="/WEB-INF/views/form_errors.jsp">
            <jsp:param name="forName" value="reviewForm" />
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
   
<%@ include file="../layout/footer.jsp" %>