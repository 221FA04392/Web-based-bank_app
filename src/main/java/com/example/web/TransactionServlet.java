package com.example.web;

import com.example.service.BankService;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class TransactionServlet extends HttpServlet {
    private BankService service = new BankService();
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long accountId = Long.parseLong(req.getParameter("accountId"));
        String type = req.getParameter("type");
        Double amount = Double.parseDouble(req.getParameter("amount"));
        try {
            service.performTransaction(accountId, type, amount);
            resp.getWriter().write("Transaction successful");
        } catch (Exception e){
            resp.getWriter().write("Error: " + e.getMessage());
        }
    }
}
