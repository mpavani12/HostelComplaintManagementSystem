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

@WebServlet("/StatisticsServlet")
public class StatisticsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><head><title>System Statistics</title>");
        out.println("<style>body{font-family:Arial;padding:30px;background:#f4f4f4;} table{width:50%;border-collapse:collapse;background:white;margin-top:20px;} th,td{padding:15px;border-bottom:1px solid #ddd;text-align:left;} th{background:#343a40;color:white;}</style></head><body>");
        out.println("<h2>System Statistics</h2>");
        
        try (Connection conn = DBConnection.getConnection()) {
            out.println("<table><tr><th>Status</th><th>Count</th></tr>");
            String[] statuses = {"PENDING", "ASSIGNED", "IN_PROGRESS", "RESOLVED", "CLOSED"};
            for (String status : statuses) {
                String sql = "SELECT COUNT(*) FROM complaints WHERE status = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, status);
                ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    out.println("<tr><td>" + status + "</td><td>" + rs.getInt(1) + "</td></tr>");
                }
            }
            out.println("</table>");
        } catch (Exception e) { out.println("Error: " + e.getMessage()); }
        out.println("<br><a href='adminDashboard.jsp'>Back to Admin Dashboard</a></body></html>");
    }
}