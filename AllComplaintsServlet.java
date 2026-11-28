package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import util.DBConnection;

@WebServlet("/AllComplaintsServlet")
public class AllComplaintsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Security Check
        HttpSession session = request.getSession(false);
        if (session == null || !"ADMIN".equals(session.getAttribute("role"))) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // HTML Header & CSS
        out.println("<!DOCTYPE html><html><head><title>All Complaints</title>");
        out.println("<style>");
        out.println("body { font-family: Arial; background-color: #f4f4f4; padding: 30px; }");
        
        // Changed table to have rounded corners
        out.println("table { width: 100%; border-collapse: collapse; background: white; box-shadow: 0 4px 8px rgba(0,0,0,0.1); margin-bottom: 20px; border-radius: 8px; overflow: hidden; }");
        out.println("th, td { padding: 15px; text-align: left; border-bottom: 1px solid #ddd; }");
        
        // THIS IS THE COLOR CHANGE: Dark Navy Blue background
        out.println("th { background-color: #1e293b; color: white; font-weight: bold; }");
        
        // Hover effect for rows
        out.println("tr:hover { background-color: #f8f9fa; }");
        
        // Centered button and styled
        out.println(".btn-container { text-align: center; margin-top: 30px; }");
        out.println(".btn { padding: 10px 20px; background: #007bff; color: white; text-decoration: none; border-radius: 5px; font-weight: bold; transition: 0.3s; }");
        out.println(".btn:hover { background: #0056b3; }");
        
        out.println("</style></head><body>");
        
        out.println("<h2>All System Complaints</h2>");
        try (Connection conn = DBConnection.getConnection()) {
            // Join complaints with users (student) AND users (staff)
            String sql = "SELECT c.complaint_id, c.title, c.category, c.status, s.name AS staff_name, u.name AS student_name " +
                         "FROM complaints c " +
                         "JOIN users u ON c.student_id = u.id " +
                         "LEFT JOIN users s ON c.assigned_staff_id = s.id";
            
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            
            out.println("<table>");
            out.println("<tr><th>ID</th><th>Student</th><th>Category</th><th>Title</th><th>Status</th><th>Assigned Staff</th></tr>");
            
            boolean hasComplaints = false;
            while (rs.next()) {
                hasComplaints = true;
                String staffName = rs.getString("staff_name");
                if (staffName == null) staffName = "Not Assigned";
                
                // --- COLOR LOGIC FOR STATUS ---
                String status = rs.getString("status");
                String statusColor = "black";
                if (status.equals("PENDING")) statusColor = "#ffc107"; // Yellow
                else if (status.equals("ASSIGNED")) statusColor = "#17a2b8"; // Blue
                else if (status.equals("IN_PROGRESS")) statusColor = "#fd7e14"; // Orange
                else if (status.equals("RESOLVED")) statusColor = "#28a745"; // Green
                else if (status.equals("CLOSED")) statusColor = "#6c757d"; // Grey
                
                out.println("<tr>");
                out.println("<td>" + rs.getString("complaint_id") + "</td>");
                out.println("<td>" + rs.getString("student_name") + "</td>");
                out.println("<td>" + rs.getString("category") + "</td>");
                out.println("<td>" + rs.getString("title") + "</td>");
                // Print status with the dynamic color
                out.println("<td><strong style='color: " + statusColor + ";'>" + status + "</strong></td>");
                out.println("<td>" + staffName + "</td>");
                out.println("</tr>");
            }
            out.println("</table>");
            
            if (!hasComplaints) {
                out.println("<p>No complaints in the system yet.</p>");
            }
            
        } catch (Exception e) {
            out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
        }
        
        out.println("<div class='btn-container'>");
        out.println("<a href='adminDashboard.jsp' class='btn'>Back to Admin Dashboard</a>");
        out.println("</div>");
        
        out.println("</body></html>");
    }
}