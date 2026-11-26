<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<div class="eyebrow">Your selection</div><h1 class="page-title">Shopping bag</h1><p class="page-intro">A few beautiful things, gathered in one place.</p>
<c:choose><c:when test="${empty lines}"><div class="empty-state"><div class="emoji">🛍️</div><h3>Your bag is waiting for flowers</h3><p>Explore the collection and add something lovely.</p><a class="btn-primary-custom" href="/shop">Browse flowers</a></div></c:when>
<c:otherwise><div class="row g-4"><div class="col-lg-8"><div class="content-card">
<c:forEach var="line" items="${lines}"><div class="cart-row"><div class="cart-thumb"><c:choose><c:when test="${not empty line.flower.imageUrl}"><img src="${line.flower.imageUrl}" alt="${line.flower.name}"></c:when><c:otherwise>🌷</c:otherwise></c:choose></div>
<div><strong>${line.flower.name}</strong><div class="text-secondary small">₹ ${line.flower.price} each</div></div>
<form method="post" action="/cart/update" class="d-flex gap-2 align-items-center"><input type="hidden" name="flowerId" value="${line.flower.flowerId}"><input class="form-control" style="width:78px" type="number" name="quantity" min="0" value="${line.quantity}"><button class="btn-soft btn-small">Update</button></form>
<strong>₹ ${line.lineTotal}</strong></div></c:forEach>
<p class="small text-secondary mt-3 mb-0">Set quantity to 0 and update to remove an item.</p></div><a class="btn-soft mt-3" href="/shop">← Continue shopping</a></div>
<div class="col-lg-4"><div class="summary-card"><h3>Order summary</h3><div class="summary-line"><span>Subtotal</span><strong>₹ ${total}</strong></div><div class="summary-line"><span>Delivery</span><span>Calculated later</span></div><hr><div class="summary-line fs-5"><strong>Total</strong><strong>₹ ${total}</strong></div><a class="btn-primary-custom w-100 mt-3" href="/checkout">Continue to checkout <i class="bi bi-arrow-right"></i></a><p class="small text-secondary mt-3 mb-0">Guest checkout — no customer account needed.</p></div></div></div></c:otherwise></c:choose>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
