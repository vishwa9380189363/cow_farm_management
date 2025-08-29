package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class CowServlet
 */
@WebServlet("/CowServlet")
public class CowServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    String action = request.getParameter("action");

    if ("add".equals(action)) {
        String name = request.getParameter("name");
        String breed = request.getParameter("breed");
        Cow cow = new Cow(name, breed);
        CowDAO.addCow(cow);
        response.sendRedirect("cows.jsp");
    } else if ("delete".equals(action)) {
        int cowId = Integer.parseInt(request.getParameter("id"));
        CowDAO.deleteCow(cowId);
        response.sendRedirect("cows.jsp");
    }


    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	List<Cow> cows = CowDAO.getAllCows();
    	request.setAttribute("cows", cows);
    	request.getRequestDispatcher("cows.jsp").forward(request, response);
    }

}
