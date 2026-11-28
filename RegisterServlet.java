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
import util.ValidationUtil; 

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        
        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String roomNumber = request.getParameter("roomNumber");
        
        // --- 1. PASSWORD VALIDATION (10 Attempts) ---
        Integer pwdAttempts = (Integer) session.getAttribute("pwdAttempts");
        if (pwdAttempts == null) pwdAttempts = 0;
        
        String passwordError = ValidationUtil.validatePassword(password);
        
        if (passwordError != null) {
            pwdAttempts++;
            session.setAttribute("pwdAttempts", pwdAttempts);
            
            if (pwdAttempts >= 10) {
                session.invalidate(); // Kick them out
                response.sendRedirect("login.jsp?error=max_password_attempts");
                return;
            }
            
            request.setAttribute("error", passwordError + " Attempts left: " + (10 - pwdAttempts));
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }
        
        // --- 2. CONFIRM PASSWORD VALIDATION (3 Attempts) ---
        Integer confirmAttempts = (Integer) session.getAttribute("confirmAttempts");
        if (confirmAttempts == null) confirmAttempts = 0;
        
        if (!password.equals(confirmPassword)) {
            confirmAttempts++;
            session.setAttribute("confirmAttempts", confirmAttempts);
            
            if (confirmAttempts >= 3) {
                session.invalidate(); // Kick them out
                response.sendRedirect("login.jsp?error=max_confirm_attempts");
                return;
            }
            
            request.setAttribute("error", "Passwords do not match. Attempts left: " + (3 - confirmAttempts));
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }
        
        // --- 3. SAVE TO DATABASE ---
        try (Connection conn = DBConnection.getConnection()) {
            
            // Check if username exists
            String checkSql = "SELECT * FROM users WHERE username = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkSql);
            checkStmt.setString(1, username);
            ResultSet rs = checkStmt.executeQuery();
            
            if (rs.next()) {
                request.setAttribute("error", "Username already exists! Try another.");
                request.getRequestDispatcher("register.jsp").forward(request, response);
                return;
            }
            
            // Generate ID and Insert
         // Generate the next Student ID (e.g., ST101 -> ST102)
            String lastId = "ST100"; 
            String idSql = "SELECT id FROM users WHERE role = 'STUDENT' ORDER BY id DESC LIMIT 1";
            PreparedStatement idStmt = conn.prepareStatement(idSql);
            ResultSet idRs = idStmt.executeQuery();

            if (idRs.next()) {
                lastId = idRs.getString("id");
            }

            int numberPart = Integer.parseInt(lastId.substring(2)); 
            numberPart++; 
            String studentId = "ST" + numberPart;
            String insertSql = "INSERT INTO users (id, name, phone, username, password, role, room_number) VALUES (?, ?, ?, ?, ?, 'STUDENT', ?)";
            PreparedStatement insertStmt = conn.prepareStatement(insertSql);
            insertStmt.setString(1, studentId);
            insertStmt.setString(2, name);
            insertStmt.setString(3, phone);
            insertStmt.setString(4, username);
            insertStmt.setString(5, password);
            insertStmt.setString(6, roomNumber);
            
            insertStmt.executeUpdate();
            
            // Success! Clear attempts and redirect to login
            session.removeAttribute("pwdAttempts");
            session.removeAttribute("confirmAttempts");
            response.sendRedirect("login.jsp?success=registered");
            
        } catch (Exception e) {
            request.setAttribute("error", "Database Error: " + e.getMessage());
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
}