package com.example.model;

import javax.persistence.*;
import java.util.Set;

@Entity
@Table(name = "accounts")
public class Account {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name="customer_id")
    private Customer customer;

    @Column(name="account_number", unique=true, nullable=false)
    private String accountNumber;

    private Double balance;

    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Set<TransactionRecord> transactions;

    // getters & setters
    public Long getId(){return id;}
    public void setId(Long id){this.id = id;}
    public Customer getCustomer(){return customer;}
    public void setCustomer(Customer customer){this.customer = customer;}
    public String getAccountNumber(){return accountNumber;}
    public void setAccountNumber(String accountNumber){this.accountNumber = accountNumber;}
    public Double getBalance(){return balance;}
    public void setBalance(Double balance){this.balance = balance;}
    public Set<TransactionRecord> getTransactions(){return transactions;}
    public void setTransactions(Set<TransactionRecord> transactions){this.transactions = transactions;}
}
