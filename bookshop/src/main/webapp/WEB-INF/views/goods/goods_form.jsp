<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<%@ include file="../layout/header.jsp" %>

    <div class = "container">
        <h5 class="my-3 border-bottom pb-2">도서 등록</h5>

        <form:form modelAttribute="goodsForm"  method="post">
            <jsp:include page="/WEB-INF/views/form_errors.jsp">
                <jsp:param name="forName" value="goodsForm" />
            </jsp:include>
        
            <div class="mb-3">
                <label for="goods_sort" class="form-label">종류</label> 
                <input type="text" name="goods_sort" id="goods_sort" value="${goodsForm.goods_sort}" class="form-control" />
            </div>   
            <div class="mb-3">
                <label for="goods_title" class="form-label">제목</label> 
                <input type="text" name="goods_title" id="goods_title" value="${goodsForm.goods_title}" class="form-control" />
            </div>   
            <div class="mb-3">
                <label for="goods_writer" class="form-label">저자</label> 
                <input type="text" name="goods_writer" id="goods_writer" value="${goodsForm.goods_writer}" class="form-control" />
            </div>   
            <div class="mb-3">
                <label for="goods_publisher" class="form-label">출판사</label> 
                <input type="text" name="goods_publisher" id="goods_publisher" value="${goodsForm.goods_publisher}" class="form-control" />
            </div>   
            <div class="mb-3">
                <label for="goods_price" class="form-label">도서가격</label> 
                <input type="text" name="goods_price" id="goods_price" value="${goodsForm.goods_price}" class="form-control" />
            </div>   
            <div class="mb-3">
                <label for="goods_sales_price" class="form-label">판매가격</label> 
                <input type="text" name="goods_sales_price" id="goods_sales_price" value="${goodsForm.goods_sales_price}" class="form-control" />
            </div>   
            <div class="mb-3">
                <label for="goods_point" class="form-label">상품포인트</label> 
                <input type="text" name="goods_point" id="goods_point" value="${goodsForm.goods_point}" class="form-control" />
            </div>   
            <div class="mb-3">
                <label for="publishedDate" class="form-label">출판일</label> 
                <input type="text" name="publishedDate" id="publishedDate" value="${goodsForm.publishedDate}" class="form-control" />
            </div>   
            <div class="mb-3">
                <label for="goods_total_page" class="form-label">총페이지 수</label> 
                <input type="text" name="goods_total_page" id="goods_total_page" value="${goodsForm.goods_total_page}" class="form-control" />
            </div>   
            <div class="mb-3">
                <label for="goods_isbn" class="form-label">ISBN 식별번호</label> 
                <input type="text" name="goods_isbn" id="goods_isbn" value="${goodsForm.goods_isbn}" class="form-control" />
            </div>   
            <div class="mb-3">
                <label for="goods_delivery_price" class="form-label">배달 가격</label> 
                <input type="text" name="goods_delivery_price" id="goods_delivery_price" value="${goodsForm.goods_delivery_price}" class="form-control" />
            </div>   
            <div class="mb-3">
                <label for="goods_delivery_date" class="form-label">상품배송일</label> 
                <input type="text" name="goods_delivery_date" id="goods_delivery_date" value="${goodsForm.goods_delivery_date}" class="form-control" />
            </div>   
            <div class="mb-3">
                <label for="goods_status" class="form-label">도서 분류</label> 
                <input type="text" name="goods_status" id="goods_status" value="${goodsForm.goods_status}" class="form-control" />
            </div>   
            <div class="mb-3">
                <label for="goods_intro" class="form-label">도서 소개</label> 
                <input type="text" name="goods_intro" id="goods_intro" value="${goodsForm.goods_intro}" class="form-control" />
            </div>   
            <div class="mb-3">
                <label for="goods_writer_intro" class="form-label">저자 소개</label> 
                <input type="text" name="goods_writer_intro" id="goods_writer_intro" value="${goodsForm.goods_writer_intro}" class="form-control" />
            </div>   
            <div class="mb-3">
                <label for="goods_publisher_comment" class="form-label">출판사평</label> 
                <input type="text" name="goods_publisher_comment" id="goods_publisher_comment" value="${goodsForm.goods_publisher_comment}" class="form-control" />
            </div>   
            <div class="mb-3">
                <label for="goods_recommendation" class="form-label">추천사</label> 
                <input type="text" name="goods_recommendation" id="goods_recommendation" value="${goodsForm.goods_recommendation}" class="form-control" />
            </div>   
            <div class="mb-3">
                <label for="goods_contents_order" class="form-label">목차</label> 
                <input type="text" name="goods_contents_order" id="goods_contents_order" value="${goodsForm.goods_contents_order}" class="form-control" />
            </div>   
            <div class="mb-3">
                <label for="goods_entered_date" class="form-label">상품 입고일</label> 
                <input type="text" name="goods_entered_date" id="goods_entered_date" value="${goodsForm.goods_entered_date}" class="form-control" />
            </div>   
        
            <input type="submit" value="저장하기" class="btn btn-primary my-2">
        </form:form>
    </div>

<%@ include file="../layout/footer.jsp" %>