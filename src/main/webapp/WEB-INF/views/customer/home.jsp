<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<section class="hero"><div class="hero-content"><div class="eyebrow">Grown with love · Delivered with care</div>
<h1>Flowers that make every day feel special.</h1>
<p>Discover beautiful seasonal blooms from local farmers. Choose your favourites and bring a little more nature home.</p>
<a class="btn-primary-custom mt-3" href="/shop">Explore the collection <i class="bi bi-arrow-right"></i></a>
</div></section>
<div class="feature-strip">
<div class="feature"><div class="feature-icon"><i class="bi bi-flower1"></i></div><div><strong>Fresh from farms</strong><small>Directly sourced from growers</small></div></div>
<div class="feature"><div class="feature-icon"><i class="bi bi-heart"></i></div><div><strong>Thoughtfully selected</strong><small>Seasonal blooms and favourites</small></div></div>
<div class="feature"><div class="feature-icon"><i class="bi bi-truck"></i></div><div><strong>Easy ordering</strong><small>Simple guest checkout</small></div></div>
</div>
<div class="section-head"><div><div class="eyebrow">A little colour for your day</div><h2>Fresh picks from our farmers</h2><p>Explore flowers currently available to order.</p></div><a href="/shop" class="btn-soft">View all flowers <i class="bi bi-arrow-right"></i></a></div>
<div class="product-grid">
<c:forEach var="f" items="${flowers}">
<div class="product-card"><a href="/flower/${f.flowerId}"><div class="product-photo">
<c:choose><c:when test="${not empty f.imageUrl}"><img src="${f.imageUrl}" alt="${f.name}"></c:when><c:otherwise><span class="photo-placeholder">🌷</span></c:otherwise></c:choose>
</div></a><div class="product-info"><div class="product-category">${f.category}</div><h3>${f.name}</h3><div class="product-meta"><span class="product-price">₹ ${f.price}</span><a class="btn-soft btn-small" href="/flower/${f.flowerId}">View details</a></div></div></div>
</c:forEach>
</div>
<c:if test="${empty flowers}"><div class="empty-state"><div class="emoji">🌼</div><h3>New blooms are on their way</h3><p>There are no flower listings yet. Please check back soon.</p></div></c:if>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
