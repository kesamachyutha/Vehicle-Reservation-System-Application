<%@ include file="header.jsp" %>
<div class="container">
    <h2>Login</h2>
    <form action="/login" method="post">
        <label>Email Address:</label>
        <input type="employeeId" name="employeeId" required>

        <label>Password:</label>
        <input type="password" name="password" required>

        <button type="submit">Login</button>
    </form>
</div>
<%@ include file="footer.jsp" %>




