<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<div class="eyebrow">Order updates</div><h1 class="page-title">Track your flowers</h1><p class="page-intro">Enter the order ID and phone number used at checkout.</p>
<div class="form-card"><h2>Find your order</h2><form method="post" action="/track"><div class="mb-3"><label class="form-label">Order ID</label><input class="form-control" type="number" name="orderId" required placeholder="e.g. 1001"></div><div class="mb-4"><label class="form-label">Phone number</label><input class="form-control" name="phone" required placeholder="Checkout phone number"></div><button class="btn-primary-custom w-100">Track order <i class="bi bi-search"></i></button></form>
<c:if test="${not empty result}"><hr class="my-4"><div class="alert alert-success mb-0"><h3>Order #${result.orderId}</h3><p class="mb-1">Current status: <span class="status-pill">${result.status}</span></p><p class="mb-0">Total: ₹ ${result.totalAmount}</p></div></c:if>
<c:if test="${searched && empty result}"><div class="alert alert-warning mt-3">We couldn't find an order with those details. Please check and try again.</div></c:if>
</div>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
