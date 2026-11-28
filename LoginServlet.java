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

// This tells Tomcat to map the URL /LoginServlet to this class
@WebServlet("/LoginServlet") 
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM users WHERE username = ? AND password = ? AND role = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setString(3, role);
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                // Login successful!
                HttpSession session = request.getSession();
                session.setAttribute("username", username);
                session.setAttribute("role", role);
                session.setAttribute("userId", rs.getString("id")); // Save ID for later use
                
                // Redirect based on role
                if (role.equals("STUDENT")) {
                    response.sendRedirect("studentDashboard.jsp");
                } else if (role.equals("ADMIN")) {
                    response.sendRedirect("adminDashboard.jsp");
                } else if (role.equals("STAFF")) {
                    response.sendRedirect("staffDashboard.jsp");
                }
            } else {
                // Login failed
                response.setContentType("text/html");
                response.getWriter().println("<h2 style='color:red;'>Invalid Credentials!</h2>");
                response.getWriter().println("<a href='login.jsp'>Try again</a>");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Database Error: " + e.getMessage());
        }
    }
}