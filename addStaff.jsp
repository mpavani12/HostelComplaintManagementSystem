<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Add New Staff</title>
    <style>
        body { font-family: Arial; background-color: #f4f4f4; padding: 50px; }
        .form-box { background: white; padding: 20px; width: 400px; margin: auto; border-radius: 5px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }
        input, select { width: 100%; padding: 8px; margin: 10px 0; box-sizing: border-box; }
        button { width: 100%; padding: 10px; background: #007bff; color: white; border: none; cursor: pointer; font-size: 16px; }
    </style>
</head>
<body>
    <% if (session.getAttribute("username") == null || !session.getAttribute("role").equals("ADMIN")) { response.sendRedirect("login.jsp"); return; } %>
    <div class="form-box">
        <h2>Add New Staff</h2>
        <form action="AddStaffServlet" method="POST">
            <input type="text" name="name" placeholder="Full Name" required>
            <input type="text" name="phone" placeholder="Phone (10 digits)" required>
            <input type="text" name="username" placeholder="Username" required>
            <input type="password" name="password" placeholder="Password" required>
            <select name="department">
                <option value="Electrical">Electrical</option>
                <option value="Plumbing">Plumbing</option>
                <option value="Wi-Fi">Wi-Fi</option>
                <option value="Cleaning">Cleaning</option>
                <option value="Furniture">Furniture</option>
            </select>
            <button type="submit">Register Staff</button>
        </form>
        <p style="text-align: center; margin-top: 15px;"><a href="adminDashboard.jsp">← Back to Dashboard</a></p>
    </div>
</body>
</html>