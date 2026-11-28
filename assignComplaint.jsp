<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Assign Complaint</title>
    <style>
        body { font-family: Arial; background-color: #f4f4f4; padding: 50px; }
        .form-box { background: white; padding: 20px; width: 400px; margin: auto; border-radius: 5px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }
        input { width: 100%; padding: 8px; margin: 10px 0; box-sizing: border-box; }
        button { width: 100%; padding: 10px; background: #28a745; color: white; border: none; cursor: pointer; font-size: 16px; }
        button:hover { background: #218838; }
    </style>
</head>
<body>

    <%-- Security Check --%>
    <% 
        if (session.getAttribute("username") == null || !session.getAttribute("role").equals("ADMIN")) {
            response.sendRedirect("login.jsp");
            return;
        }
    %>

    <div class="form-box">
        <h2>Assign Complaint</h2>
        
        <% if (request.getAttribute("error") != null) { %>
            <p style="color:red;"><%= request.getAttribute("error") %></p>
        <% } %>

        <form action="AssignComplaintServlet" method="POST">
            <label>Complaint ID:</label>
            <input type="text" name="complaintId" placeholder="e.g., C1001" required>

            <label>Staff ID:</label>
            <input type="text" name="staffId" placeholder="e.g., SF201" required>

            <button type="submit">Assign Staff</button>
        </form>
        <p style="text-align: center; margin-top: 15px;">
            <a href="adminDashboard.jsp">← Back to Dashboard</a>
        </p>
    </div>
</body>
</html>