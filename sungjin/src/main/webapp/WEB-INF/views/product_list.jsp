<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<%@ include file="layout/header.jsp" %>

    <div class="container my-3">
        <div class="col-6">
            <a href="${ctx}/product/create" class="btn btn-primary">상품 추가하기</a>    
        </div>
        <div class="col-6">
            <div class="input-group">
                <input type="text" id="search_kw" class="form-control" value="<c:out value='${kw}' />">
                <button class="btn btn-outline-secondary" type="button" id="btn_search">검색</button>
            </div>
        </div>
     
        <form action="${ctx}/product/list" method="get" id="bt_search">
            <input type="text" name="keyword" value="${keyword}">
            <button type="submit">검색</button>
        </form>

        <table id="tb_list" class="table table-dark table-striped">
            <thead>
                <tr class="text-center">
                    <th>번호</th>
                    <th style="width:50%">상품명</th>
                    <th>가격(원)</th>
                    <th>설명</th>
                    <th>글쓴이</th>
                    <th>작성일시</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="product" items="${paging.content}" varStatus="loop">
                    <tr class="text-center">
                        <!-- <td>${loop.count}</td> -->
                        <td>${paging.totalElements - (paging.number*paging.size) - loop.index}</td>

                        <td class="text-start">
                            <a href="${ctx}/product/detail/${product.id}"><c:out value ="${product.productName}" /></a>
                            <c:if test="${fn:length(product.reviewList) > 0}">
                                <span class="text-danger small ms-2">${fn:length(product.reviewList)}
                                </span>
                            </c:if>
                        </td>
                        <td>${product.price}</td>
                        <td>${product.description}</td>
                        <td><c:if test="${product.author != null}">
                            <c:out value="${product.author.username}" />
                        </c:if></td>
                        <td>${commonUtil.format(product.createDate)}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        <!-- 페이징처리 시작 -->
        <c:if test="${!paging.isEmpty()}">
            <ul class="pagination justify-content-center">
                <li class="page-item ${!paging.hasPrevious() ? 'disabled' : ''}">

                    <a class="page-link" href="javascript:void(0)" data-page="${paging.number -1}">
                        <span>이전</span>
                    </a>

                </li>
                <c:forEach var="page" begin="0" end="${paging.totalPages -1}">
                    <c:if test="${page >= paging.number - 5 and page <= pagin.number + 5 }">
                    <li class="page-item ${page == paging.number ? 'active' : ''}">

                        <a class="page-link" href="javascript=void(0)" data-page="${page}">${page}</a>

                    </li>
                    </c:if>
                </c:forEach>
                <li class="page-item ${!paging.hasNext() ? 'disabled' : ''}">
                    <a class="page-link" href="javascript=void(0)" data-page="${paging.number + 1}">
                        <span>다음</span>
                    </a>
                </li>
            </ul>
        </c:if>
        <!-- 페이징처리 끝 -->
         <form action="${ctx}/product/list" method="get" id="searchForm">
            <input type="hidden" id="kw" name="kw" value="<c:out value='${kw}' />">
            <input type="hidden" id="page" name="page" value="${paging.number}">
         </form>
    </div>

    <script type='text/javascript'>
        const page_elements = document.getElementsByClassName("page-link");
        Array.from(page_elements).forEach(function(element) {
            element.addEventListener('click', function() {
                document,getElementById('page').value = this.dataset.page;
                document.getElementById('searchForm').submit();
            });
           
        });
        const btn_search = document.getElementsById("btn_search");
            btn_search.addEventListener('click', function() {
                document.getElementById('kw').value = document.getElementById('search_kw').value;
                document,getElementById('page').value = 0;
                document.getElementById('searchForm').submit();
            });
    </script>

    <%@ include file="layout/footer.jsp" %>