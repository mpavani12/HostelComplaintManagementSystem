package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import util.DBConnection;

@WebServlet("/CloseComplaintServlet")
public class CloseComplaintServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        String studentId = (String) session.getAttribute("userId");
        String complaintId = request.getParameter("id"); // Matches ?id=... in the URL
        
        try (Connection conn = DBConnection.getConnection()) {
            
            // Security: Ensure the student owns the complaint AND it is currently RESOLVED
            String sql = "UPDATE complaints SET status = 'CLOSED' WHERE complaint_id = ? AND student_id = ? AND status = 'RESOLVED'";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, complaintId);
            stmt.setString(2, studentId);
            
            int rows = stmt.executeUpdate();
            
            // Redirect back to the table
            response.sendRedirect("MyComplaintsServlet?success=closed");
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("MyComplaintsServlet?error=db_error");
        }
    }
}