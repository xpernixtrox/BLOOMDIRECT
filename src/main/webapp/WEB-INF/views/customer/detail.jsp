<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<div class="breadcrumbs"><a href="/">Home</a> / <a href="/shop">Shop</a> / ${flower.name}</div>
<div class="detail-layout"><div class="detail-image"><c:choose><c:when test="${not empty flower.imageUrl}"><img src="${flower.imageUrl}" alt="${flower.name}"></c:when><c:otherwise><span style="font-size:7rem">🌺</span></c:otherwise></c:choose></div>
<div class="detail-copy"><div class="eyebrow">${flower.category}</div><h1>${flower.name}</h1><div class="detail-price">₹ ${flower.price}</div><p>${flower.description}</p><p class="text-secondary"><i class="bi bi-person"></i> Grown by ${flower.farmer.name}</p><p class="text-secondary"><i class="bi bi-box-seam"></i> ${flower.stock} items available</p>
<c:if test="${param.error == 'stock'}"><div class="alert alert-warning">Please choose a quantity within the available stock.</div></c:if>
<form method="post" action="/cart/add/${flower.flowerId}" class="mt-4"><label class="form-label">Quantity</label><input class="form-control qty-input mb-3" type="number" name="quantity" min="1" max="${flower.stock}" value="1" required><button class="btn-primary-custom" type="submit"><i class="bi bi-bag-plus"></i> Add to cart</button> <a class="btn-soft" href="/shop">Continue shopping</a></form>
</div></div>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
