<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<div class="eyebrow">Almost there</div><h1 class="page-title">Delivery details</h1><p class="page-intro">You can place your order as a guest. No account is required.</p>
<div class="form-card"><h2>Where should we send your flowers?</h2><c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>
<form method="post" action="/checkout">
<div class="mb-3"><label class="form-label">Full name</label><input class="form-control" name="customerName" required maxlength="100" placeholder="Your name"></div>
<div class="mb-3"><label class="form-label">Phone number</label><input class="form-control" name="phone" required maxlength="20" placeholder="Mobile number"></div>
<div class="mb-3"><label class="form-label">Email address</label><input class="form-control" type="email" name="email" required maxlength="180" placeholder="you@example.com"></div>
<div class="mb-4"><label class="form-label">Delivery address</label><textarea class="form-control" name="deliveryAddress" rows="4" required maxlength="500" placeholder="House name, street, town, PIN code"></textarea></div>
<button class="btn-primary-custom w-100" type="submit">Place my order <i class="bi bi-arrow-right"></i></button>
</form></div>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
