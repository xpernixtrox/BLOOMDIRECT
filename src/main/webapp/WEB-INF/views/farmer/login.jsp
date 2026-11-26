<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<div class="auth-wrap">
    <div class="auth-brand">
        <div class="brand">BloomDirect<span>✿</span></div>
        <div class="eyebrow mt-2">Grow with us</div>
    </div>
    <div class="form-card">
        <h2>Farmer sign in</h2>
        <p class="text-secondary">Manage your flower listings and orders.</p>
        <c:if test="${param.registered != null}">
            <div class="alert alert-success">Registration successful. You can now sign in.</div>
        </c:if>
        <c:if test="${not empty error}">
            <div class="alert alert-danger">${error}</div>
        </c:if>
        <form method="post" action="${pageContext.request.contextPath}/farmer/login">
            <div class="mb-3">
                <label class="form-label">Email address</label>
                <input class="form-control" type="email" name="email" required placeholder="you@example.com">
            </div>
            <div class="mb-4">
                <label class="form-label">Password</label>
                <input class="form-control" type="password" name="password" required placeholder="Your password">
            </div>
            <button class="btn-primary-custom w-100" type="submit">Sign in <i class="bi bi-arrow-right"></i></button>
        </form>
        <p class="text-secondary text-center mt-4 mb-0">New to BloomDirect?
            <a href="${pageContext.request.contextPath}/farmer/register">Create a farmer account</a>
        </p>
    </div>
</div>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
