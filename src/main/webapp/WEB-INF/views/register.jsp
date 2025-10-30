<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Employee Registration</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f4f4;
            margin: 0;
            padding: 0;
        }

        .container {
            width: 400px;
            margin: 30px auto;
            background: #fff;
            padding: 30px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
            border-radius: 8px;
        }

        h2 {
            text-align: center;
            margin-bottom: 20px;
            color: #333;
        }

        label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
        }

        input[type="text"],
        input[type="number"],
        input[type="email"],
        input[type="password"],
        select {
            width: 100%;
            padding: 8px;
            margin-bottom: 15px;
            border: 1px solid #ccc;
            border-radius: 4px;
        }

        input[type="submit"] {
            width: 100%;
            padding: 10px;
            background: #007BFF;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 16px;
        }

        input[type="submit"]:hover {
            background: #0056b3;
        }
    </style>
</head>
<body>

  <%@ include file="header.jsp" %>
  <div class="container">
      <h2>Register</h2>
      <form action="/api/users/register" method="post">
          <label>First Name:</label>
          <input type="text" name="firstName" required>

          <label>Last Name:</label>
          <input type="text" name="lastName" required>

          <label>Age:</label>
          <input type="number" name="age" required>

          <label>Gender:</label>
          <select name="gender" required>
              <option value="">Select</option>
              <option>Male</option>
              <option>Female</option>
              <option>Other</option>
          </select>

          <label>Employee ID:</label>
          <input type="text" name="employeeId" required>

          <label>Email:</label>
          <input type="email" name="email" required>

          <label>Password:</label>
          <input type="password" name="password" required>

          <label>Branch ID:</label>
          <input type="number" name="branchId" required>

          <button type="submit">Register</button>
      </form>
  </div>
  <%@ include file="footer.jsp" %>
</body>
</html>
