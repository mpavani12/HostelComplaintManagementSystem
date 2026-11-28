package servlet;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import util.DBConnection;

@WebServlet("/AssignComplaintServlet")
public class AssignComplaintServlet extends HttpServlet {

    // Add this method inside your AssignComplaintServlet class
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // If someone tries to open the servlet directly, redirect them to the form
        response.sendRedirect("assignComplaint.jsp");
    }
	
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String complaintId = request.getParameter("complaintId");
        String staffId = request.getParameter("staffId");
        
        try (Connection conn = DBConnection.getConnection()) {
            
            // 1. Check if the complaint exists and get its category
            String compSql = "SELECT category, status FROM complaints WHERE complaint_id = ?";
            PreparedStatement compStmt = conn.prepareStatement(compSql);
            compStmt.setString(1, complaintId);
            ResultSet compRs = compStmt.executeQuery();
            
            if (!compRs.next()) {
                request.setAttribute("error", "Complaint ID not found.");
                request.getRequestDispatcher("assignComplaint.jsp").forward(request, response);
                return;
            }
            
            String complaintCategory = compRs.getString("category");
            String complaintStatus = compRs.getString("status");
            
            if (!complaintStatus.equals("PENDING")) {
                request.setAttribute("error", "Only PENDING complaints can be assigned.");
                request.getRequestDispatcher("assignComplaint.jsp").forward(request, response);
                return;
            }
            
            // 2. Check if the staff exists and get their department
            String staffSql = "SELECT department FROM users WHERE id = ? AND role = 'STAFF'";
            PreparedStatement staffStmt = conn.prepareStatement(staffSql);
            staffStmt.setString(1, staffId);
            ResultSet staffResult = staffStmt.executeQuery();
            
            if (!staffResult.next()) {
                request.setAttribute("error", "Staff ID not found.");
                request.getRequestDispatcher("assignComplaint.jsp").forward(request, response);
                return;
            }
            String staffDepartment = staffResult.getString("department");
            
            // 3. THE MISSING EXCEPTION CHECK: Does the department match the category?
            if (!complaintCategory.equalsIgnoreCase(staffDepartment)) {
                request.setAttribute("error", "Department mismatch! You cannot assign a " + complaintCategory + 
                                              " complaint to a " + staffDepartment + " staff member.");
                request.getRequestDispatcher("assignComplaint.jsp").forward(request, response);
                return; // Stop the assignment
            }
            
            // 4. If everything passes, do the UPDATE
            String updateSql = "UPDATE complaints SET assigned_staff_id = ?, status = 'ASSIGNED' WHERE complaint_id = ?";
            PreparedStatement updateStmt = conn.prepareStatement(updateSql);
            updateStmt.setString(1, staffId);
            updateStmt.setString(2, complaintId);
            updateStmt.executeUpdate();
            
            response.sendRedirect("adminDashboard.jsp?success=assigned");
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Database Error: " + e.getMessage());
            request.getRequestDispatcher("assignComplaint.jsp").forward(request, response);
        }
    }
}