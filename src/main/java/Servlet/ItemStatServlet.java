package Servlet;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import DAO.ItemStatDAO;
import model.ItemStat;

@WebServlet("/itemStat")
public class ItemStatServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ItemStatDAO itemStatDAO;

    @Override
    public void init() throws ServletException {
        itemStatDAO = new ItemStatDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String startDateStr = request.getParameter("startDate");
        String endDateStr = request.getParameter("endDate");
        
        Date startDate = null;
        Date endDate = null;
        try {
			if (startDateStr != null && !startDateStr.isEmpty()) {
				startDate = Date.valueOf(startDateStr);
			}
			if (endDateStr != null && !endDateStr.isEmpty()) {
				endDate = Date.valueOf(endDateStr);
			}
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("errorMessage", "Invalid date format.");
			request.getRequestDispatcher("TimePeriodView.jsp").forward(request, response);
			return;
		}
        
        try {
            List<ItemStat> stats = itemStatDAO.getItemStatisticsList(startDate, endDate);
            request.setAttribute("stats", stats);
            request.setAttribute("startDate", startDate);
            request.setAttribute("endDate", endDate);
            request.getRequestDispatcher("ItemStatisticView.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error: " + e.getMessage());
            request.getRequestDispatcher("TimePeriodView.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
