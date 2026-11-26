<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<div class="eyebrow">The BloomDirect collection</div><h1 class="page-title">Shop flowers</h1><p class="page-intro">Find the right flowers for your moment.</p>
<form class="filter-bar" method="get" action="/shop">
<div class="flex-grow-1"><input class="form-control" name="search" value="${search}" placeholder="Search by flower name..."></div>
<div style="min-width:190px"><select class="form-select" name="category"><option value="">All categories</option><option value="Roses">Roses</option><option value="Seasonal">Seasonal</option><option value="Jasmine">Jasmine</option><option value="Marigold">Marigold</option></select></div>
<button class="btn-primary-custom" type="submit"><i class="bi bi-search"></i> Search</button><a class="btn-soft" href="/shop">Clear</a>
</form>
<div class="product-grid">
<c:forEach var="f" items="${flowers}">
<div class="product-card"><a href="/flower/${f.flowerId}"><div class="product-photo"><c:choose><c:when test="${not empty f.imageUrl}"><img src="${f.imageUrl}" alt="${f.name}"></c:when><c:otherwise><span class="photo-placeholder">🌸</span></c:otherwise></c:choose></div></a>
<div class="product-info"><div class="product-category">${f.category}</div><h3>${f.name}</h3><div class="product-meta"><span class="product-price">₹ ${f.price}</span><a class="btn-soft btn-small" href="/flower/${f.flowerId}">View</a></div><div class="stock-note mt-2">${f.stock} available</div></div></div>
</c:forEach></div>
<c:if test="${empty flowers}"><div class="empty-state"><div class="emoji">🔎</div><h3>No flowers found</h3><p>Try another search or browse all available flowers.</p><a class="btn-primary-custom" href="/shop">Show all flowers</a></div></c:if>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
