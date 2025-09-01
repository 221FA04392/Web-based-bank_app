package com.example.dao;

import com.example.model.Customer;
import com.example.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class CustomerDao {
    public List<Customer> findAll(){
        try (Session s = HibernateUtil.getSessionFactory().openSession()){
            return s.createQuery("select c from Customer c left join fetch c.accounts", Customer.class).list();
        }
    }

    public Customer findById(Long id){
        try (Session s = HibernateUtil.getSessionFactory().openSession()){
            return s.get(Customer.class, id);
        }
    }

    public void delete(Customer c){
        try (Session s = HibernateUtil.getSessionFactory().openSession()){
            var tx = s.beginTransaction();
            s.delete(c);
            tx.commit();
        }
    }
}
