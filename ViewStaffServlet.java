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
import util.DBConnection;

@WebServlet("/ViewStaffServlet")
public class ViewStaffServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><head><title>Staff Directory</title>");
        out.println("<style>body{font-family:Arial;padding:30px;background:#f4f4f4;} table{width:100%;border-collapse:collapse;background:white;} th,td{padding:12px;border-bottom:1px solid #ddd;text-align:left;} th{background:#2A9DCC;color:white;}</style></head><body>");
        out.println("<h2>Staff Directory</h2>");
        
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT id, name, department FROM users WHERE role = 'STAFF'";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            out.println("<table><tr><th>Staff ID</th><th>Name</th><th>Department</th></tr>");
            while (rs.next()) {
                out.println("<tr><td>" + rs.getString("id") + "</td><td>" + rs.getString("name") + "</td><td>" + rs.getString("department") + "</td></tr>");
            }
            out.println("</table>");
        } catch (Exception e) { out.println("Error: " + e.getMessage()); }
        out.println("<br><a href='adminDashboard.jsp'>Back to Admin Dashboard</a></body></html>");
    }
}