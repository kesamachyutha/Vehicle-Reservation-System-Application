<%@ include file="header.jsp" %>
<div class="container">
    <h2>Search Vehicle</h2>
    <form action="vehicleDetails.jsp" method="get">
        <label>Vehicle ID:</label>
        <input type="text" name="vehicleId" required>
        <button type="submit">Search</button>
    </form>
</div>
<%@ include file="footer.jsp" %>
