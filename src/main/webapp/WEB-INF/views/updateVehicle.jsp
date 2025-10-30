<%@ include file="header.jsp" %>
<div class="container">
    <h2>Update Vehicle Details</h2>
    <form action="/vehicles/update" method="post">
        <label>Vehicle ID:</label>
        <input type="text" name="vehicleId" required>

        <label>Model:</label>
        <input type="text" name="model" required>

        <label>Type:</label>
        <input type="text" name="type" required>

        <label>Status:</label>
        <select name="status">
            <option>Available</option>
            <option>Reserved</option>
            <option>Maintenance</option>
        </select>

        <button type="submit">Update</button>
    </form>
</div>
<%@ include file="footer.jsp" %>
