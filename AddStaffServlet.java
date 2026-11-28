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
import util.DBConnection;

@WebServlet("/AddStaffServlet")
public class AddStaffServlet extends HttpServlet {
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String department = request.getParameter("department");
        
        try (Connection conn = DBConnection.getConnection()) {
            
            // 1. Check if username already exists
            String checkSql = "SELECT * FROM users WHERE username = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkSql);
            checkStmt.setString(1, username);
            ResultSet rs = checkStmt.executeQuery();
            
            if (rs.next()) {
                request.setAttribute("error", "Username already exists! Try another.");
                request.getRequestDispatcher("addStaff.jsp").forward(request, response);
                return;
            }
            
            // 2. Generate the next Staff ID (e.g., SF201 -> SF202)
            String lastId = "SF200"; // Default starting point
            String idSql = "SELECT id FROM users WHERE role = 'STAFF' ORDER BY id DESC LIMIT 1";
            PreparedStatement idStmt = conn.prepareStatement(idSql);
            ResultSet idRs = idStmt.executeQuery();
            
            if (idRs.next()) {
                lastId = idRs.getString("id");
            }
            
            // Extract the number part of the ID (e.g., "201" from "SF201")
            int numberPart = Integer.parseInt(lastId.substring(2)); 
            numberPart++; // Add 1
            String staffId = "SF" + numberPart;
            
            // 3. Insert into database
            String sql = "INSERT INTO users (id, name, phone, username, password, role, department) VALUES (?, ?, ?, ?, ?, 'STAFF', ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, staffId); 
            stmt.setString(2, name); 
            stmt.setString(3, phone);
            stmt.setString(4, username); 
            stmt.setString(5, password); 
            stmt.setString(6, department);
            
            stmt.executeUpdate();
            
            // Redirect to view staff page
            response.sendRedirect("ViewStaffServlet"); 
            
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            request.getRequestDispatcher("addStaff.jsp").forward(request, response);
        }
    }
}