package com.example.service;

import com.example.dao.AccountDao;
import com.example.dao.TransactionDao;
import com.example.model.Account;
import com.example.model.TransactionRecord;
import com.example.util.HibernateUtil;
import org.hibernate.Session;

import java.time.LocalDateTime;

public class BankService {
    private AccountDao accountDao = new AccountDao();
    private TransactionDao txDao = new TransactionDao();

    /**
     * Performs deposit or withdrawal and records transaction inside a single DB transaction.
     * Throws RuntimeException on insufficient funds.
     */
    public void performTransaction(Long accountId, String type, double amount){
        try (Session s = HibernateUtil.getSessionFactory().openSession()){
            var tx = s.beginTransaction();
            Account acc = s.get(Account.class, accountId);
            if (acc == null) throw new RuntimeException("Account not found: " + accountId);
            double bal = acc.getBalance() == null ? 0.0 : acc.getBalance();
            if ("WITHDRAW".equalsIgnoreCase(type) && bal < amount){
                throw new RuntimeException("Insufficient funds");
            }
            double newBal = ("DEPOSIT".equalsIgnoreCase(type)) ? bal + amount : bal - amount;
            acc.setBalance(newBal);
            s.saveOrUpdate(acc);

            TransactionRecord tr = new TransactionRecord();
            tr.setAccount(acc);
            tr.setType(type.toUpperCase());
            tr.setAmount(amount);
            tr.setTimestamp(LocalDateTime.now());
            s.save(tr);

            tx.commit();
        }
    }
}
