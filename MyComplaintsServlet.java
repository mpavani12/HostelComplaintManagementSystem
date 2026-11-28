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

@WebServlet("/MyComplaintsServlet")
public class MyComplaintsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        String studentId = (String) session.getAttribute("userId");
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html><html><head><title>My Complaints</title>");
        out.println("<style>");
        out.println("body { font-family: Arial; background-color: #f4f4f4; padding: 30px; }");
        out.println("table { width: 100%; border-collapse: collapse; background: white; box-shadow: 0 0 10px rgba(0,0,0,0.1); margin-bottom: 20px;}");
        out.println("th, td { padding: 12px; text-align: left; border-bottom: 1px solid #ddd; }");
        out.println("th { background-color: #007bff; color: white; }");
        out.println("tr:hover { background-color: #f1f1f1; }");
        out.println(".btn-close { background: #dc3545; color: white; padding: 5px 10px; text-decoration: none; border-radius: 3px; font-size: 14px; }");
        out.println(".btn-container { text-align: center; margin-top: 30px; }");
        out.println(".btn { padding: 10px 20px; background: #007bff; color: white; text-decoration: none; border-radius: 3px; }");
        out.println("</style></head><body>");
        
        out.println("<h2>My Complaints</h2>");
        
        // Show success message if just closed
        if (request.getParameter("success") != null) {
            out.println("<p style='color:green; font-weight:bold;'>✔ Complaint closed successfully!</p>");
        }
        
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM complaints WHERE student_id = ? ORDER BY complaint_id DESC";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, studentId);
            ResultSet rs = stmt.executeQuery();
            
            out.println("<table>");
            out.println("<tr><th>ID</th><th>Category</th><th>Title</th><th>Status</th><th>Action</th></tr>");
            
            boolean hasComplaints = false;
            while (rs.next()) {
                hasComplaints = true;
                String status = rs.getString("status");
                String id = rs.getString("complaint_id");
                
                out.println("<tr>");
                out.println("<td>" + id + "</td>");
                out.println("<td>" + rs.getString("category") + "</td>");
                out.println("<td>" + rs.getString("title") + "</td>");
                out.println("<td><strong>" + status + "</strong></td>");
                
                // If RESOLVED, show the Close button!
                if (status.equals("RESOLVED")) {
                    out.println("<td><a href='CloseComplaintServlet?id=" + id + "' class='btn-close' onclick=\"return confirm('Are you sure you want to close this complaint?');\">Close</a></td>");
                } else {
                    out.println("<td>-</td>");
                }
                
                out.println("</tr>");
            }
            out.println("</table>");
            
            if (!hasComplaints) {
                out.println("<p>You haven't raised any complaints yet.</p>");
            }
            
        } catch (Exception e) {
            out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
        }
        
        out.println("<div class='btn-container'>");
        out.println("<a href='studentDashboard.jsp' class='btn'>Back to Dashboard</a>");
        out.println("</div>");
        
        out.println("</body></html>");
    }
}