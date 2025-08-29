package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class BreedingServlet
 */
@WebServlet("/BreedingServlet")
public class BreedingServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("add".equals(action)) {
            int cowId = Integer.parseInt(request.getParameter("cowId"));
            String date = request.getParameter("date");
            String outcome = request.getParameter("outcome");
            BreedingEvent event = new BreedingEvent(cowId, date, outcome);
            BreedingDAO.addEvent(event);
            response.sendRedirect("breeding.jsp");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<BreedingEvent> events = BreedingDAO.getAllEvents();
        request.setAttribute("events", events);
        request.getRequestDispatcher("breeding.jsp").forward(request, response);
    }
}
