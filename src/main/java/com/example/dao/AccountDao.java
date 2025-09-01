package com.example.dao;

import com.example.model.Account;
import com.example.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class AccountDao {
    public void save(Account a){
        try (Session s = HibernateUtil.getSessionFactory().openSession()){
            var tx = s.beginTransaction();
            s.saveOrUpdate(a);
            tx.commit();
        }
    }

    public Account findById(Long id){
        try (Session s = HibernateUtil.getSessionFactory().openSession()){
            return s.get(Account.class, id);
        }
    }

    public List<Account> findByCustomerId(Long customerId){
        try (Session s = HibernateUtil.getSessionFactory().openSession()){
            return s.createQuery("from Account a where a.customer.id = :cid", Account.class)
                    .setParameter("cid", customerId).list();
        }
    }
}
