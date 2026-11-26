<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<div class="content-card success-panel"><div class="success-icon"><i class="bi bi-check2-circle"></i></div><div class="eyebrow">Thank you for choosing BloomDirect</div><h1 class="mt-2">Your order is placed!</h1><p class="text-secondary">Your flowers are one step closer. Keep these details to track your order.</p>
<div class="summary-card text-start my-4"><div class="summary-line"><span>Order ID</span><strong>#${order.orderId}</strong></div><div class="summary-line"><span>Order total</span><strong>₹ ${order.totalAmount}</strong></div><div class="summary-line"><span>Status</span><span class="status-pill">${order.status}</span></div></div>
<a class="btn-primary-custom" href="/track">Track my order</a> <a class="btn-soft" href="/shop">Continue shopping</a></div>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
