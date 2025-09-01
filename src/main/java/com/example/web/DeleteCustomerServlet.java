package com.example.web;

import com.example.dao.CustomerDao;
import com.example.model.Customer;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class DeleteCustomerServlet extends HttpServlet {
    private CustomerDao dao = new CustomerDao();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long customerId = Long.parseLong(req.getParameter("customerId"));
        Customer c = dao.findById(customerId);
        if (c == null){
            resp.getWriter().write("Customer not found");
            return;
        }
        dao.delete(c);
        resp.getWriter().write("Customer and related data deleted.");
    }
}
