package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class HealthServlet
 */
@WebServlet("/HealthServlet")
public class HealthServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("add".equals(action)) {
            int cowId = Integer.parseInt(request.getParameter("cowId"));
            String diagnosis = request.getParameter("diagnosis");
            String treatment = request.getParameter("treatment");
            HealthRecord record = new HealthRecord(cowId, diagnosis, treatment);
            HealthDAO.addRecord(record);
            response.sendRedirect("health.jsp");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<HealthRecord> records = HealthDAO.getAllRecords();
        request.setAttribute("records", records);
        request.getRequestDispatcher("health.jsp").forward(request, response);
    }

}
