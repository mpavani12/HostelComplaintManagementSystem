<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Student Registration</title>
    <style>
        body { font-family: Arial; background-color: #f4f4f4; padding: 50px; }
        .reg-box { background: white; padding: 20px; width: 400px; margin: auto; border-radius: 5px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }
        input { width: 100%; padding: 8px; margin: 10px 0; box-sizing: border-box; }
        button { width: 100%; padding: 10px; background: #007bff; color: white; border: none; cursor: pointer; font-size: 16px; }
        .error { color: red; font-size: 14px; margin-bottom: 10px; }
    </style>
</head>
<body>
    <div class="reg-box">
        <h2>Register as Student</h2>
        
        <% if (request.getAttribute("error") != null) { %>
            <div class="error"><%= request.getAttribute("error") %></div>
        <% } %>

        <form action="RegisterServlet" method="POST">
            <!-- Name: min 5 letters -->
            <input type="text" name="name" placeholder="Full Name" required pattern="[A-Za-z]{5,}" title="Minimum 5 letters, only alphabets.">
            
            <!-- Phone: 10 digits, starts with 6-9 -->
            <input type="text" name="phone" placeholder="Phone (10 digits)" required pattern="^[6789]\d{9}$" title="10 digits, starting with 6, 7, 8, or 9.">
            
            <!-- Username: min 6 chars, starts with letter -->
            <input type="text" name="username" placeholder="Username" required pattern="^[A-Za-z][A-Za-z0-9]{5,}$" title="Min 6 chars, starts with a letter, letters/numbers only.">
            
            <!-- Password: 1 Upper, 1 Lower, 1 Digit, 1 Special, min 6 -->
            <input type="password" name="password" placeholder="Password" required pattern="(?=.*\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[\W]).{6,}" title="Must contain at least 1 uppercase, 1 lowercase, 1 number, 1 special character, and be at least 6 characters long.">
            
            <!-- Confirm Password -->
            <input type="password" name="confirmPassword" placeholder="Confirm Password" required>
            
            <input type="text" name="roomNumber" placeholder="Room Number (Numbers only)" required pattern="\d+">
            
            <button type="submit">Register</button>
        </form>
        <p style="text-align: center; margin-top: 15px;">
            <a href="login.jsp">Already have an account? Login here</a>
        </p>
    </div>
</body>
</html>