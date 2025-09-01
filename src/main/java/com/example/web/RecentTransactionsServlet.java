package com.example.web;

import com.example.dao.TransactionDao;
import com.example.model.TransactionRecord;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class RecentTransactionsServlet extends HttpServlet {
    private TransactionDao dao = new TransactionDao();

    @Override
    protected void doGet(javax.servlet.http.HttpServletRequest req, javax.servlet.http.HttpServletResponse resp) throws ServletException, IOException {
        Long accountId = Long.parseLong(req.getParameter("accountId"));
        int limit = Integer.parseInt(req.getParameter("limit"));
        List<TransactionRecord> list = dao.recentForAccount(accountId, limit);
        req.setAttribute("transactions", list);
        req.getRequestDispatcher("/WEB-INF/transactions.jsp").forward(req, resp);
    }
}
