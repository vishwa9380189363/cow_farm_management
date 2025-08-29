package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class FeedServlet
 */
@WebServlet("/FeedServlet")
public class FeedServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("add".equals(action)) {
            String feedType = request.getParameter("feedType");
            int quantity = Integer.parseInt(request.getParameter("quantity"));
            Feed feed = new Feed(feedType, quantity);
            FeedDAO.addFeed(feed);
            response.sendRedirect("feed.jsp");

        } else if ("consume".equals(action)) {
            int cowId = Integer.parseInt(request.getParameter("cowId"));
            int amount = Integer.parseInt(request.getParameter("amount"));
            FeedDAO.logConsumption(cowId, amount);
            response.sendRedirect("feed.jsp");

        } else if ("delete".equals(action)) {
            int feedId = Integer.parseInt(request.getParameter("id"));
            FeedDAO.deleteFeed(feedId);
            response.sendRedirect("feed.jsp");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Feed> inventory = FeedDAO.getAllFeed();
        request.setAttribute("inventory", inventory);
        request.getRequestDispatcher("feed.jsp").forward(request, response);
    }
}
