<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Staff Dashboard</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; }
        body { display: flex; height: 100vh; background-color: #f4f7f6; }
        
        /* Sidebar */
        .sidebar { width: 250px; background-color: #0f766e; color: white; display: flex; flex-direction: column; }
        .sidebar h2 { padding: 20px; text-align: center; background-color: #115e59; border-bottom: 1px solid #14b8a6; }
        .sidebar a { padding: 15px 20px; text-decoration: none; color: #ccfbf1; display: block; border-bottom: 1px solid #14b8a6; transition: 0.3s; }
        .sidebar a:hover { background-color: #14b8a6; color: white; padding-left: 30px; }
        .sidebar .logout { margin-top: auto; background-color: #ef4444; color: white; text-align: center; font-weight: bold; }
        
        /* Main Content */
        .main-content { flex: 1; display: flex; flex-direction: column; overflow-y: auto; }
        .top-navbar { background: white; padding: 20px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); display: flex; justify-content: space-between; align-items: center; }
        .content-area { padding: 30px; }
        
        /* Cards */
        .card-container { display: flex; gap: 20px; flex-wrap: wrap; margin-top: 20px; }
        .card { background: white; padding: 30px; border-radius: 8px; box-shadow: 0 4px 6px rgba(0,0,0,0.05); flex: 1; min-width: 250px; text-align: center; transition: transform 0.2s; border-top: 4px solid #14b8a6; }
        .card:hover { transform: translateY(-5px); }
        .card a { text-decoration: none; color: #333; font-size: 18px; font-weight: bold; }
        .card span { font-size: 40px; display: block; margin-bottom: 15px; }
    </style>
</head>
<body>

    <% if (session.getAttribute("username") == null || !session.getAttribute("role").equals("STAFF")) {
        response.sendRedirect("login.jsp"); return; } %>

    <!-- Sidebar -->
    <div class="sidebar">
        <h2>🛠️ Staff Portal</h2>
        <a href="staffDashboard.jsp">🏠 Dashboard</a>
        <a href="MyAssignedTasksServlet">📋 My Tasks</a>
        <a href="updateProgress.jsp">⏳ Update Progress</a>
        <a href="updateStatus.jsp">✅ Resolve Task</a>
        <a href="CompletedTasksServlet">🏁 Completed Tasks</a>
        <a href="LogoutServlet" class="logout">🚪 Logout</a>
    </div>

    <!-- Main Content -->
    <div class="main-content">
        <div class="top-navbar">
            <h2>Worker Workspace</h2>
            <span style="font-weight: bold; color: #0f766e;">Staff ID: <%= session.getAttribute("userId") %></span>
        </div>
        
        <div class="content-area">
            <% if (request.getParameter("success") != null) { %>
                <div style="background-color: #d1fae5; color: #065f46; padding: 15px; border-radius: 5px; margin-bottom: 20px; border: 1px solid #a7f3d0;">
                    ✔ <strong>Success!</strong> Task updated successfully.
                </div>
            <% } %>

            <h3>Task Management</h3>
            <div class="card-container">
                <div class="card">
                    <span>📋</span>
                    <a href="MyAssignedTasksServlet">View My Tasks</a>
                    <p style="color: #777; margin-top: 10px; font-size: 14px;">See complaints assigned to you.</p>
                </div>
                
                <div class="card" style="border-top-color: #f59e0b;">
                    <span>⏳</span>
                    <a href="updateProgress.jsp">Update Progress</a>
                    <p style="color: #777; margin-top: 10px; font-size: 14px;">Mark as 'In Progress' and add a note.</p>
                </div>
                
                <div class="card" style="border-top-color: #10b981;">
                    <span>✅</span>
                    <a href="updateStatus.jsp">Mark Resolved</a>
                    <p style="color: #777; margin-top: 10px; font-size: 14px;">Complete the task and resolve the issue.</p>
                </div>
            </div>
        </div>
    </div>

</body>
</html>