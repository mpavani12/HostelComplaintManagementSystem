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

@WebServlet("/TrackComplaintServlet")
public class TrackComplaintServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) { response.sendRedirect("login.jsp"); return; }
        
        String studentId = (String) session.getAttribute("userId");
        String complaintId = request.getParameter("complaintId");
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><head><title>Complaint Status</title>");
        out.println("<style>body{font-family:Arial;padding:30px;background:#f4f4f4;} .card{background:white;padding:20px;width:500px;margin:auto;border-radius:5px;box-shadow:0 0 10px rgba(0,0,0,0.1);} p{border-bottom:1px solid #eee;padding:10px 0;} .btn{display:inline-block;padding:10px 20px;background:#007bff;color:white;text-decoration:none;border-radius:3px;margin-top:20px;}</style></head><body>");
        
        try (Connection conn = DBConnection.getConnection()) {
            // Join with users table to get the staff name
            String sql = "SELECT c.*, s.name AS staff_name FROM complaints c LEFT JOIN users s ON c.assigned_staff_id = s.id WHERE c.complaint_id = ? AND c.student_id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, complaintId);
            stmt.setString(2, studentId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                String staffName = rs.getString("staff_name");
                if (staffName == null) staffName = "Not Assigned Yet";
                String note = rs.getString("progress_note");
                if (note == null) note = "No updates yet";
                
                out.println("<div class='card'><h2>Complaint Tracker</h2>");
                out.println("<p><strong>Complaint ID:</strong> " + rs.getString("complaint_id") + "</p>");
                out.println("<p><strong>Title:</strong> " + rs.getString("title") + "</p>");
                out.println("<p><strong>Status:</strong> <span style='color:blue;font-weight:bold;'>" + rs.getString("status") + "</span></p>");
                out.println("<p><strong>Assigned Staff:</strong> " + staffName + "</p>");
                out.println("<p><strong>Progress Note:</strong> " + note + "</p>");
                out.println("<a href='studentDashboard.jsp' class='btn'>Back to Dashboard</a></div>");
            } else {
                out.println("<div class='card'><h2 style='color:red;'>Complaint not found!</h2><p>Make sure the ID is correct and belongs to you.</p><a href='trackComplaint.jsp'>Try Again</a></div>");
            }
        } catch (Exception e) {
            out.println("<p>Error: " + e.getMessage() + "</p>");
        }
        out.println("</body></html>");
    }
}