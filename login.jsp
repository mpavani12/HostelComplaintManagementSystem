<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Hostel System Login</title>
    <style>
        body { font-family: Arial; background-color: #f4f4f4; padding: 50px; }
        .login-box { background: white; padding: 20px; width: 300px; margin: auto; border-radius: 5px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }
        input, select { width: 100%; padding: 8px; margin: 10px 0; box-sizing: border-box; }
        button { width: 100%; padding: 10px; background: #28a745; color: white; border: none; cursor: pointer; font-size: 16px; }
        button:hover { background: #218838; }
    </style>
</head>
<body>
    <div class="login-box">
                <h2 style="text-align: center; color: #343a40; margin-bottom: 5px;">Hostel Complaint</h2>
        <h3 style="text-align: center; color: #6c757d; margin-top: 0; margin-bottom: 20px; font-size: 16px;">🔒 Secure Login</h3>
        
        <!-- PASTE THE CODE RIGHT HERE -->
        <% 
            String errorParam = request.getParameter("error");
            if (errorParam != null) {
                String msg = "";
                String color = "#f8d7da"; // red background default
                String textColor = "#721c24";
                
                if (errorParam.equals("max_password_attempts")) msg = "Too many failed password attempts. Please start over.";
                if (errorParam.equals("max_confirm_attempts")) msg = "Too many failed confirm attempts. Please start over.";
                if (errorParam.equals("registered")) {
                    msg = "Registration successful! You can now log in.";
                    color = "#d4edda"; // green background for success
                    textColor = "#155724";
                }
        %>
            <div style="background-color: <%= color %>; color: <%= textColor %>; padding: 10px; border-radius: 5px; margin-bottom: 15px; border: 1px solid #ccc; font-size: 14px;">
                <%= msg %>
            </div>
        <% } %>

        <!-- The rest of your existing form goes here -->
        <form action="LoginServlet" method="POST">
            <input type="text" name="username" placeholder="Username" required>
            <input type="password" name="password" placeholder="Password" required>
            <select name="role">
                <option value="STUDENT">Student</option>
                <option value="ADMIN">Admin</option>
                <option value="STAFF">Staff</option>
            </select>
            <button type="submit">Login</button>
        </form>
        
        <!-- 3. THE REGISTRATION LINK -->
        <p style="text-align: center; margin-top: 15px; font-size: 14px;">
            New Student? <a href="register.jsp" style="color: #007bff; font-weight: bold; text-decoration: none;">Register here</a>
        </p>
        
    </div>
</body>
</html>