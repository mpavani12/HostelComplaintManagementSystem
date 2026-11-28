package servlet;

import java.io.IOException;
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

@WebServlet("/RaiseComplaintServlet")
public class RaiseComplaintServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Get data from the form
        String category = request.getParameter("category");
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        
        // 2. Get the student's ID from the session
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        String studentId = (String) session.getAttribute("userId");
        
        try (Connection conn = DBConnection.getConnection()) {
            
            // 3. Generate a unique complaint ID (C1001, C1002, etc.)
            String lastId = "C1000"; // Default starting point
            String idSql = "SELECT complaint_id FROM complaints ORDER BY complaint_id DESC LIMIT 1";
            PreparedStatement idStmt = conn.prepareStatement(idSql);
            ResultSet idRs = idStmt.executeQuery();
            
            if (idRs.next()) {
                lastId = idRs.getString("complaint_id");
            }
            
            // Extract the number part of the ID (e.g., "1001" from "C1001")
            int numberPart = Integer.parseInt(lastId.substring(1)); 
            numberPart++; // Add 1
            String complaintId = "C" + numberPart;
            
            // 4. Insert into the database
            String sql = "INSERT INTO complaints (complaint_id, student_id, title, description, category, status) VALUES (?, ?, ?, ?, ?, 'PENDING')";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, complaintId);
            stmt.setString(2, studentId);
            stmt.setString(3, title);
            stmt.setString(4, description);
            stmt.setString(5, category);
            
            int rows = stmt.executeUpdate();
            
            if (rows > 0) {
                response.sendRedirect("studentDashboard.jsp?success=true");
            } else {
                request.setAttribute("error", "Failed to submit complaint.");
                request.getRequestDispatcher("raiseComplaint.jsp").forward(request, response);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Database Error: " + e.getMessage());
            request.getRequestDispatcher("raiseComplaint.jsp").forward(request, response);
        }
    }
}