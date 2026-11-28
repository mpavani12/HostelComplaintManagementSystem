<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Student Dashboard</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; }
        body { display: flex; height: 100vh; background-color: #f4f7f6; }
        
        /* Sidebar */
        .sidebar { width: 250px; background-color: #343a40; color: white; display: flex; flex-direction: column; }
        .sidebar h2 { padding: 20px; text-align: center; background-color: #23272b; border-bottom: 1px solid #454d55; }
        .sidebar a { padding: 15px 20px; text-decoration: none; color: #d1d8e0; display: block; border-bottom: 1px solid #454d55; transition: 0.3s; }
        .sidebar a:hover { background-color: #007bff; color: white; padding-left: 30px; }
        .sidebar .logout { margin-top: auto; background-color: #dc3545; color: white; text-align: center; font-weight: bold; }
        
        /* Main Content */
        .main-content { flex: 1; display: flex; flex-direction: column; overflow-y: auto; }
        .top-navbar { background: white; padding: 20px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); display: flex; justify-content: space-between; align-items: center; }
        .content-area { padding: 30px; }
        
        /* Cards */
        .card-container { display: flex; gap: 20px; flex-wrap: wrap; margin-top: 20px; }
        .card { background: white; padding: 30px; border-radius: 8px; box-shadow: 0 4px 6px rgba(0,0,0,0.05); flex: 1; min-width: 250px; text-align: center; transition: transform 0.2s; border-top: 4px solid #007bff; }
        .card:hover { transform: translateY(-5px); }
        .card a { text-decoration: none; color: #333; font-size: 18px; font-weight: bold; }
        .card span { font-size: 40px; display: block; margin-bottom: 15px; }

        /* Alerts */
        .alert-success { background-color: #d4edda; color: #155724; padding: 15px; border-radius: 5px; margin-bottom: 20px; border: 1px solid #c3e6cb; }
    </style>
</head>
<body>

    <% 
        if (session.getAttribute("username") == null || !session.getAttribute("role").equals("STUDENT")) {
            response.sendRedirect("login.jsp");
            return;
        }
    %>

    <!-- Sidebar -->
    <div class="sidebar">
        <h2>🎓 Student Portal</h2>
        <a href="studentDashboard.jsp">🏠 Dashboard</a>
        <a href="raiseComplaint.jsp">➕ Raise Complaint</a>
        <a href="MyComplaintsServlet">📋 My Complaints</a>
        <a href="trackComplaint.jsp">🔍 Track Complaint</a>
        <a href="LogoutServlet" class="logout">🚪 Logout</a>
    </div>

    <!-- Main Content -->
    <div class="main-content">
        <div class="top-navbar">
            <h2>Welcome, <%= session.getAttribute("username") %>!</h2>
        </div>
        
        <div class="content-area">
            <% if (request.getParameter("success") != null) { %>
                <div class="alert-success">
                    ✔ <strong>Success!</strong> Action completed successfully.
                </div>
            <% } %>

            <h3>Quick Actions</h3>
            <div class="card-container">
                <div class="card">
                    <span>➕</span>
                    <a href="raiseComplaint.jsp">Raise a Complaint</a>
                    <p style="color: #777; margin-top: 10px; font-size: 14px;">Report a new issue in your hostel room.</p>
                </div>
                
                <div class="card" style="border-top-color: #17a2b8;">
                    <span>📋</span>
                    <a href="MyComplaintsServlet">Track Complaints</a>
                    <p style="color: #777; margin-top: 10px; font-size: 14px;">View status and close resolved issues.</p>
                </div>
            </div>
        </div>
    </div>

</body>
</html>