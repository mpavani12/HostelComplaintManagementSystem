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

@WebServlet("/MyAssignedTasksServlet")
public class MyAssignedTasksServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || !"STAFF".equals(session.getAttribute("role"))) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        String staffId = (String) session.getAttribute("userId");
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html><html><head><title>My Assigned Tasks</title>");
        out.println("<style>");
        out.println("body { font-family: Arial; background-color: #f4f4f4; padding: 30px; }");
        out.println("table { width: 100%; border-collapse: collapse; background: white; box-shadow: 0 0 10px rgba(0,0,0,0.1); }");
        out.println("th, td { padding: 12px; text-align: left; border-bottom: 1px solid #ddd; }");
        out.println("th { background-color: #17a2b8; color: white; }");
        out.println("tr:hover { background-color: #f1f1f1; }");
        out.println(".btn-container { text-align: center; margin-top: 30px; }");
        out.println(".btn { padding: 10px 20px; background: #007bff; color: white; text-decoration: none; border-radius: 3px; }");
        out.println("</style></head><body>");
        
        out.println("<h2>My Assigned Complaints</h2>");
        
        try (Connection conn = DBConnection.getConnection()) {
            // Get complaints assigned to this staff member, and join with users to get student name
            String sql = "SELECT c.complaint_id, c.title, c.category, c.status, u.name AS student_name, u.room_number " +
                         "FROM complaints c JOIN users u ON c.student_id = u.id " +
                         "WHERE c.assigned_staff_id = ? AND c.status != 'CLOSED'";
            
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, staffId);
            ResultSet rs = stmt.executeQuery();
            
            out.println("<table>");
            out.println("<tr><th>ID</th><th>Student</th><th>Room</th><th>Category</th><th>Title</th><th>Status</th></tr>");
            
            boolean hasTasks = false;
            while (rs.next()) {
                hasTasks = true;
                out.println("<tr>");
                out.println("<td>" + rs.getString("complaint_id") + "</td>");
                out.println("<td>" + rs.getString("student_name") + "</td>");
                out.println("<td>" + rs.getString("room_number") + "</td>");
                out.println("<td>" + rs.getString("category") + "</td>");
                out.println("<td>" + rs.getString("title") + "</td>");
                out.println("<td><strong>" + rs.getString("status") + "</strong></td>");
                out.println("</tr>");
            }
            out.println("</table>");
            
            if (!hasTasks) {
                out.println("<p>You have no assigned tasks right now.</p>");
            }
            
        } catch (Exception e) {
            out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
        }
        
        out.println("<div class='btn-container'>");
        out.println("<a href='staffDashboard.jsp' class='btn'>Back to Dashboard</a>");
        out.println("</div>");
        out.println("</body></html>");
    }
}