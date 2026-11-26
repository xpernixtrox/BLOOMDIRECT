<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>
<div class="auth-wrap">
    <div class="auth-brand">
        <div class="brand">BloomDirect<span>✿</span></div>
        <div class="eyebrow mt-2">Join our growing community</div>
    </div>
    <div class="form-card">
        <h2>Farmer registration</h2>
        <p class="text-secondary">Create an account to list flowers and manage your inventory.</p>
        <c:if test="${not empty error}">
            <div class="alert alert-danger">${error}</div>
        </c:if>
        <form method="post" action="${pageContext.request.contextPath}/farmer/register">
            <div class="mb-3">
                <label class="form-label">Farmer name</label>
                <input class="form-control" type="text" name="name" value="${farmer.name}" maxlength="100" required placeholder="Your full name">
            </div>
            <div class="mb-3">
                <label class="form-label">Email address</label>
                <input class="form-control" type="email" name="email" value="${farmer.email}" maxlength="150" required placeholder="you@example.com">
            </div>
            <div class="mb-3">
                <label class="form-label">Phone number</label>
                <input class="form-control" type="tel" name="phone" value="${farmer.phone}" maxlength="20" placeholder="Your phone number">
            </div>
            <div class="mb-3">
                <label class="form-label">Password</label>
                <input class="form-control" type="password" name="password" minlength="8" required placeholder="At least 8 characters">
            </div>
            <div class="mb-4">
                <label class="form-label">Confirm password</label>
                <input class="form-control" type="password" name="confirmPassword" minlength="8" required placeholder="Enter password again">
            </div>
            <button class="btn-primary-custom w-100" type="submit">Create farmer account <i class="bi bi-arrow-right"></i></button>
        </form>
        <p class="text-secondary text-center mt-4 mb-0">Already registered?
            <a href="${pageContext.request.contextPath}/farmer/login">Sign in</a>
        </p>
    </div>
</div>
<%@ include file="/WEB-INF/views/common/footer.jsp" %>
