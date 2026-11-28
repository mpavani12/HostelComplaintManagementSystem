<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Resolve Complaint</title>
    <style>
        body { font-family: Arial; background-color: #f4f4f4; padding: 50px; }
        .form-box { background: white; padding: 20px; width: 400px; margin: auto; border-radius: 5px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }
        input, textarea { width: 100%; padding: 8px; margin: 10px 0; box-sizing: border-box; }
        button { width: 100%; padding: 10px; background: #28a745; color: white; border: none; cursor: pointer; font-size: 16px; }
    </style>
</head>
<body>
    <% if (session.getAttribute("username") == null || !session.getAttribute("role").equals("STAFF")) {
        response.sendRedirect("login.jsp"); return; } %>

    <div class="form-box">
        <h2>Mark Complaint as Resolved</h2>
        
        <% if (request.getAttribute("error") != null) { %>
            <p style="color:red;"><%= request.getAttribute("error") %></p>
        <% } %>

        <form action="UpdateStatusServlet" method="POST">
            <label>Complaint ID:</label>
            <input type="text" name="complaintId" placeholder="e.g., C1001" required>

            <label>Final Resolution Note:</label>
            <textarea name="progressNote" rows="3" placeholder="E.g., Replaced the faulty switch." required></textarea>

            <button type="submit">Mark as Resolved</button>
        </form>
        <p style="text-align: center; margin-top: 15px;">
            <a href="staffDashboard.jsp">← Back to Dashboard</a>
        </p>
    </div>
</body>
</html>