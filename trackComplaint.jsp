<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Track Complaint</title>
    <style>
        body { font-family: Arial; background-color: #f4f4f4; padding: 50px; }
        .form-box { background: white; padding: 20px; width: 400px; margin: auto; border-radius: 5px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }
        input { width: 100%; padding: 8px; margin: 10px 0; box-sizing: border-box; }
        button { width: 100%; padding: 10px; background: #17a2b8; color: white; border: none; cursor: pointer; font-size: 16px; }
    </style>
</head>
<body>
    <% if (session.getAttribute("username") == null) { response.sendRedirect("login.jsp"); return; } %>
    <div class="form-box">
        <h2>Track Complaint Status</h2>
        <form action="TrackComplaintServlet" method="POST">
            <label>Enter Complaint ID:</label>
            <input type="text" name="complaintId" placeholder="e.g., C1001" required>
            <button type="submit">Track Status</button>
        </form>
        <p style="text-align: center; margin-top: 15px;"><a href="studentDashboard.jsp">← Back to Dashboard</a></p>
    </div>
</body>
</html>