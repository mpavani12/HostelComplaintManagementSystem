<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Raise Complaint</title>
    <style>
        body { font-family: Arial; background-color: #f4f4f4; padding: 50px; }
        .form-box { background: white; padding: 20px; width: 400px; margin: auto; border-radius: 5px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }
        input, select, textarea { width: 100%; padding: 8px; margin: 10px 0; box-sizing: border-box; }
        button { width: 100%; padding: 10px; background: #28a745; color: white; border: none; cursor: pointer; font-size: 16px; }
        button:hover { background: #218838; }
    </style>
</head>
<body>
    <div class="form-box">
        <h2>Raise a New Complaint</h2>
        
        <% if (request.getAttribute("error") != null) { %>
            <p style="color:red;"><%= request.getAttribute("error") %></p>
        <% } %>

        <form action="RaiseComplaintServlet" method="POST">
            <label>Category:</label>
            <select name="category">
                <option value="Electrical">⚡ Electrical</option>
                <option value="Plumbing">🔧 Plumbing</option>
                <option value="Wi-Fi">📶 Wi-Fi</option>
                <option value="Cleaning">🧹 Cleaning</option>
                <option value="Furniture">🪑 Furniture</option>
            </select>

            <label>Title:</label>
            <input type="text" name="title" placeholder="Short title (e.g., Fan not working)" required>

            <label>Description:</label>
            <textarea name="description" rows="4" placeholder="Describe the issue in detail..." required></textarea>

            <button type="submit">Submit Complaint</button>
        </form>
        <p style="text-align: center; margin-top: 15px;">
            <a href="studentDashboard.jsp">← Back to Dashboard</a>
        </p>
    </div>
</body>
</html>