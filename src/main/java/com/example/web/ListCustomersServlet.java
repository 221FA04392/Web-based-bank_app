package com.example.web;

import com.example.dao.CustomerDao;
import com.example.model.Customer;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class ListCustomersServlet extends HttpServlet {
    private CustomerDao dao = new CustomerDao();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Customer> customers = dao.findAll();
        req.setAttribute("customers", customers);
        req.getRequestDispatcher("/WEB-INF/customers.jsp").forward(req, resp);
    }
}
