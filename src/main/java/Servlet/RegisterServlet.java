package Servlet;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import DAO.CustomerDAO;
import model.Customer;

@WebServlet("/Register")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private CustomerDAO customerDAO;

    @Override
    public void init() {
        customerDAO = new CustomerDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	
    	System.out.println(">>> RegisterServlet doPost called");
    	
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String name = request.getParameter("name");
        String dobStr = request.getParameter("dob");
        String address = request.getParameter("address");
        
        if(password == null || password.length() < 6) {
        	request.setAttribute("errorMessage", "Password required at least 6 characters!");
            request.getRequestDispatcher("registerView.jsp").forward(request, response);
            return;
        }

        Date dob = null;
        try {
            if (dobStr != null && !dobStr.isEmpty()) {
                dob = new SimpleDateFormat("yyyy-MM-dd").parse(dobStr);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        Customer customer = new Customer();
        customer.setUsername(username);
        customer.setPassword(password);
        customer.setName(name);
        customer.setDob(dob);
        customer.setAddress(address);
        customer.setMemberLevel(1);
        customer.setPoints(0);

        try {
            boolean success = customerDAO.addNewCustomer(customer);
            if (success) {
            	request.getSession().setAttribute("registerMsg", "Succesful registration!");
            	response.sendRedirect(request.getContextPath() + "/MenuView.jsp");
            } else {
                request.setAttribute("errorMessage", "Username already existed!");
                request.getRequestDispatcher("RegisterView.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error: " + e.getMessage());
            request.getRequestDispatcher("RegisterView.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("RegisterView.jsp");
    }
}
