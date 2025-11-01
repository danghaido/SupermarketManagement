package Servlet;

import java.io.IOException;
import java.util.List;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import DAO.TransactionDAO;
import model.Transaction;

@WebServlet("/transactionList")
public class TransactionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private TransactionDAO transactionDAO;

    public void init() {
        transactionDAO = new TransactionDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String itemIdStr = request.getParameter("id");
        String startDate = request.getParameter("startDate");
        String endDate = request.getParameter("endDate");
        System.out.println("Start Date: " + startDate + ", End Date: " + endDate);

        if (itemIdStr == null || startDate == null || endDate == null) {
            request.setAttribute("errorMessage", "Missing required parameters.");
            request.getRequestDispatcher("ItemStatisticView.jsp").forward(request, response);
            return;
        }

        int itemId = Integer.parseInt(itemIdStr);

        List<Transaction> transactions = transactionDAO.getTransactionList(itemId, startDate, endDate);
        request.setAttribute("transactions", transactions);
        request.setAttribute("itemName", request.getParameter("name"));
        request.setAttribute("startDate", startDate);
        request.setAttribute("endDate", endDate);

        RequestDispatcher dispatcher = request.getRequestDispatcher("TransactionListView.jsp");
        dispatcher.forward(request, response);
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}
}
