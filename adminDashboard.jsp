<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; }
        body { display: flex; height: 100vh; background-color: #f4f7f6; }
        
        /* Sidebar */
        .sidebar { width: 250px; background-color: #1e293b; color: white; display: flex; flex-direction: column; }
        .sidebar h2 { padding: 20px; text-align: center; background-color: #0f172a; border-bottom: 1px solid #334155; }
        .sidebar a { padding: 15px 20px; text-decoration: none; color: #cbd5e1; display: block; border-bottom: 1px solid #334155; transition: 0.3s; }
        .sidebar a:hover { background-color: #3b82f6; color: white; padding-left: 30px; }
        .sidebar .logout { margin-top: auto; background-color: #ef4444; color: white; text-align: center; font-weight: bold; }
        
        /* Main Content */
        .main-content { flex: 1; display: flex; flex-direction: column; overflow-y: auto; }
        .top-navbar { background: white; padding: 20px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); display: flex; justify-content: space-between; align-items: center; }
        .content-area { padding: 30px; }
        
        /* Cards */
        .card-container { display: flex; gap: 20px; flex-wrap: wrap; margin-top: 20px; }
        .card { background: white; padding: 30px; border-radius: 8px; box-shadow: 0 4px 6px rgba(0,0,0,0.05); flex: 1; min-width: 250px; text-align: center; transition: transform 0.2s; border-top: 4px solid #3b82f6; }
        .card:hover { transform: translateY(-5px); }
        .card a { text-decoration: none; color: #333; font-size: 18px; font-weight: bold; }
        .card span { font-size: 40px; display: block; margin-bottom: 15px; }
    </style>
</head>
<body>

    <% 
        if (session.getAttribute("username") == null || !session.getAttribute("role").equals("ADMIN")) {
            response.sendRedirect("login.jsp");
            return;
        }
    %>

    <!-- Sidebar -->
     <div class="sidebar">
        <h2>👑 Admin Panel</h2>
        <a href="adminDashboard.jsp">🏠 Dashboard</a>
        <a href="AllComplaintsServlet">📋 All Complaints</a>
        <a href="assignComplaint.jsp">👷 Assign Staff</a>
        <!-- ADD THESE 3 NEW LINKS -->
        <a href="addStaff.jsp">➕ Add Staff</a>
        <a href="ViewStaffServlet">👥 View Staff</a>
        <a href="StatisticsServlet">📊 View Statistics</a>
        
        <a href="LogoutServlet" class="logout">🚪 Logout</a>
    </div>

    <!-- Main Content -->
    <div class="main-content">
        <div class="top-navbar">
            <h2>System Administration</h2>
            <span style="font-weight: bold; color: #3b82f6;">Admin: <%= session.getAttribute("username") %></span>
        </div>
        
        <div class="content-area">
            <h3>Management Actions</h3>
            <div class="card-container">
                <div class="card" style="border-top-color: #3b82f6;">
                    <span>📊</span>
                    <a href="AllComplaintsServlet">View All Complaints</a>
                    <p style="color: #777; margin-top: 10px; font-size: 14px;">Monitor the status of all hostel issues.</p>
                </div>
                
                <div class="card" style="border-top-color: #f59e0b;">
                    <span>👷</span>
                    <a href="assignComplaint.jsp">Assign to Staff</a>
                    <p style="color: #777; margin-top: 10px; font-size: 14px;">Delegate pending complaints to workers.</p>
                </div>
            </div>
        </div>
    </div>

</body>
</html>