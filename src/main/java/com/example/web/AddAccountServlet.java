package com.example.web;

import com.example.dao.AccountDao;
import com.example.dao.CustomerDao;
import com.example.model.Account;
import com.example.model.Customer;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class AddAccountServlet extends HttpServlet {
    private AccountDao accountDao = new AccountDao();
    private CustomerDao customerDao = new CustomerDao();

    @Override
    protected void doPost(javax.servlet.http.HttpServletRequest req, javax.servlet.http.HttpServletResponse resp) throws ServletException, IOException {
        Long customerId = Long.parseLong(req.getParameter("customerId"));
        String accountNumber = req.getParameter("accountNumber");
        Double balance = Double.parseDouble(req.getParameter("balance"));

        Customer c = customerDao.findById(customerId);
        if (c == null){
            resp.getWriter().write("Customer not found");
            return;
        }
        Account a = new Account();
        a.setCustomer(c);
        a.setAccountNumber(accountNumber);
        a.setBalance(balance);
        accountDao.save(a);
        resp.getWriter().write("Account created with ID: " + a.getId());
    }
}
