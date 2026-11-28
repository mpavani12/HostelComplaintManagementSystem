package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import util.DBConnection;

@WebServlet("/UpdateProgressServlet")
public class UpdateProgressServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String complaintId = request.getParameter("complaintId");
        String progressNote = request.getParameter("progressNote");
        String staffId = (String) request.getSession().getAttribute("userId");
        
        try (Connection conn = DBConnection.getConnection()) {
            
            // Update status to IN_PROGRESS. Only allow if it's currently ASSIGNED or already IN_PROGRESS
            String sql = "UPDATE complaints SET status = 'IN_PROGRESS', progress_note = ? " +
                         "WHERE complaint_id = ? AND assigned_staff_id = ? AND status IN ('ASSIGNED', 'IN_PROGRESS')";
            
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, progressNote);
            stmt.setString(2, complaintId);
            stmt.setString(3, staffId);
            
            int rows = stmt.executeUpdate();
            
            if (rows > 0) {
                response.sendRedirect("staffDashboard.jsp?success=inprogress");
            } else {
                request.setAttribute("error", "Failed. Check ID, or the complaint might already be resolved.");
                request.getRequestDispatcher("updateProgress.jsp").forward(request, response);
            }
        } catch (Exception e) {
            request.setAttribute("error", "Database Error: " + e.getMessage());
            request.getRequestDispatcher("updateProgress.jsp").forward(request, response);
        }
    }
}