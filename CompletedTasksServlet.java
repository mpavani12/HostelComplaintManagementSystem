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

@WebServlet("/CompletedTasksServlet")
public class CompletedTasksServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !"STAFF".equals(session.getAttribute("role"))) { response.sendRedirect("login.jsp"); return; }
        
        String staffId = (String) session.getAttribute("userId");
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><head><title>Completed Tasks</title>");
        out.println("<style>body{font-family:Arial;padding:30px;background:#f4f4f4;} table{width:100%;border-collapse:collapse;background:white;} th,td{padding:12px;border-bottom:1px solid #ddd;text-align:left;} th{background:#17a2b8;color:white;} .btn{padding:10px 20px;background:#007bff;color:white;text-decoration:none;border-radius:3px;}</style></head><body>");
        out.println("<h2>Completed Complaints</h2>");
        
        try (Connection conn = DBConnection.getConnection()) {
            // Get complaints that are RESOLVED or CLOSED
            String sql = "SELECT c.complaint_id, c.title, c.status FROM complaints c WHERE c.assigned_staff_id = ? AND c.status IN ('RESOLVED', 'CLOSED')";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, staffId);
            ResultSet rs = stmt.executeQuery();
            
            out.println("<table><tr><th>ID</th><th>Title</th><th>Status</th></tr>");
            boolean has = false;
            while (rs.next()) {
                has = true;
                out.println("<tr><td>" + rs.getString("complaint_id") + "</td><td>" + rs.getString("title") + "</td><td><strong>" + rs.getString("status") + "</strong></td></tr>");
            }
            out.println("</table>");
            if (!has) out.println("<p>No completed tasks yet.</p>");
            
        } catch (Exception e) { out.println("<p>Error: " + e.getMessage() + "</p>"); }
        out.println("<br><a href='staffDashboard.jsp' class='btn'>Back to Dashboard</a></body></html>");
    }
}