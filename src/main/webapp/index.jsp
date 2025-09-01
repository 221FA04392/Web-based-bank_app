<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>

<%
    String jdbcURL = "jdbc:mysql://localhost:3306/banking_db";
    String dbUser = "root";
    String dbPass = "root";
    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    String message = "";

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        conn = DriverManager.getConnection(jdbcURL, dbUser, dbPass);

        String action = request.getParameter("action");
        if (action != null) {
            if (action.equals("create")) {
                String name = request.getParameter("name");
                String email = request.getParameter("email");
                double balance = Double.parseDouble(request.getParameter("balance"));

                ps = conn.prepareStatement("INSERT INTO customers (name,email) VALUES (?,?)", Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, name);
                ps.setString(2, email);
                ps.executeUpdate();
                rs = ps.getGeneratedKeys();
                int customerId = 0;
                if (rs.next()) customerId = rs.getInt(1);

                ps = conn.prepareStatement("INSERT INTO accounts (account_number,balance,customer_id) VALUES (?,?,?)");
                ps.setString(1, "ACC" + customerId + System.currentTimeMillis()%1000);
                ps.setDouble(2, balance);
                ps.setInt(3, customerId);
                ps.executeUpdate();

                message = "✅ Customer created successfully with initial balance " + balance;

            } else if (action.equals("delete")) {
                int id = Integer.parseInt(request.getParameter("id"));

                ps = conn.prepareStatement("DELETE t FROM transactions t JOIN accounts a ON t.account_id=a.id WHERE a.customer_id=?");
                ps.setInt(1, id);
                ps.executeUpdate();

                ps = conn.prepareStatement("DELETE FROM accounts WHERE customer_id=?");
                ps.setInt(1, id);
                ps.executeUpdate();

                ps = conn.prepareStatement("DELETE FROM customers WHERE id=?");
                ps.setInt(1, id);
                int rows = ps.executeUpdate();

                if (rows > 0) message = "🗑 Customer deleted.";
                else message = "❌ Customer not found.";

            } else if (action.equals("transaction")) {
                int accId = Integer.parseInt(request.getParameter("id"));
                String type = request.getParameter("type");
                double amount = Double.parseDouble(request.getParameter("amount"));

                ps = conn.prepareStatement("SELECT balance FROM accounts WHERE id=?");
                ps.setInt(1, accId);
                rs = ps.executeQuery();
                if (rs.next()) {
                    double bal = rs.getDouble(1);
                    if (type.equalsIgnoreCase("DEPOSIT")) {
                        bal += amount;
                        ps = conn.prepareStatement("UPDATE accounts SET balance=? WHERE id=?");
                        ps.setDouble(1, bal);
                        ps.setInt(2, accId);
                        ps.executeUpdate();

                        // timestamp automatically added by DB
                        ps = conn.prepareStatement("INSERT INTO transactions (amount,type,account_id) VALUES (?,?,?)");
                        ps.setDouble(1, amount);
                        ps.setString(2, "DEPOSIT");
                        ps.setInt(3, accId);
                        ps.executeUpdate();

                        message = "💰 Deposited " + amount;

                    } else if (type.equalsIgnoreCase("WITHDRAW")) {
                        if (bal >= amount) {
                            bal -= amount;
                            ps = conn.prepareStatement("UPDATE accounts SET balance=? WHERE id=?");
                            ps.setDouble(1, bal);
                            ps.setInt(2, accId);
                            ps.executeUpdate();

                            ps = conn.prepareStatement("INSERT INTO transactions (amount,type,account_id) VALUES (?,?,?)");
                            ps.setDouble(1, amount);
                            ps.setString(2, "WITHDRAW");
                            ps.setInt(3, accId);
                            ps.executeUpdate();

                            message = "💸 Withdrawn " + amount;
                        } else {
                            message = "❌ Insufficient balance!";
                        }
                    }
                } else {
                    message = "❌ Account not found!";
                }

            } else if (action.equals("view")) {
                int accId = Integer.parseInt(request.getParameter("id"));
                int limit = Integer.parseInt(request.getParameter("limit"));

                ps = conn.prepareStatement("SELECT type, amount, timestamp FROM transactions WHERE account_id=? ORDER BY timestamp DESC LIMIT ?");
                ps.setInt(1, accId);
                ps.setInt(2, limit);
                rs = ps.executeQuery();

                message = "<h3>📜 Transactions for Account " + accId + "</h3><ul>";
                while (rs.next()) {
                    message += "<li>" + rs.getString("type") + " - " + rs.getDouble("amount") + " on " + rs.getTimestamp("timestamp") + "</li>";
                }
                message += "</ul>";
            }
        }
    } catch (Exception e) {
        message = "❌ Error: " + e.getMessage();
    } finally {
        try { if (rs != null) rs.close(); if (ps != null) ps.close(); if (conn != null) conn.close(); } catch (Exception ex) {}
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Banking App - Connected to DB</title>
    <style>
        body { font-family: Arial, sans-serif; background:#f4f6f9; margin:0; padding:20px; }
        h1 { text-align:center; color:#2c3e50; }
        .container { display:grid; grid-template-columns:1fr 1fr; gap:20px; margin-top:30px; }
        .card { background:white; padding:20px; border-radius:12px; box-shadow:0 4px 8px rgba(0,0,0,0.1); }
        .card h3 { margin-top:0; color:#34495e; }
        input, button { margin:5px 0; padding:8px; width:90%; border:1px solid #ccc; border-radius:6px; }
        button { background:#3498db; color:white; cursor:pointer; font-weight:bold; }
        button:hover { background:#2980b9; }
        .result { margin-top:20px; padding:10px; background:#ecf0f1; border-left:5px solid #3498db; }
    </style>
</head>
<body>
    <h1>🏦 Banking Application</h1>

    <div class="container">
        <!-- Create Customer -->
        <div class="card">
            <form method="post">
                <h3>Create Customer</h3>
                Name: <input name="name" required/><br/>
                Email: <input type="email" name="email" required/><br/>
                Initial Balance: <input type="number" name="balance" step="0.01" value="0"/><br/>
                <button type="submit" name="action" value="create">Create</button>
            </form>
        </div>


    
        <!-- Deposit / Withdraw -->
        <div class="card">
            <form method="post">
                <h3>Deposit / Withdraw</h3>
                Account ID: <input name="id" required/><br/>
                Type (DEPOSIT/WITHDRAW): <input name="type" required/><br/>
                Amount: <input type="number" step="0.01" name="amount" required/><br/>
                <button type="submit" name="action" value="transaction">Submit</button>
            </form>
        </div>

<!-- Delete Customer -->
        <div class="card">
            <form method="post">
                <h3>Delete Customer</h3>
                Customer ID: <input name="id" required/><br/>
                <button type="submit" name="action" value="delete" style="background:#e74c3c;">Delete</button>
            </form>
        </div>
    </div>
    <div class="result"><%= message %></div>
</body>
</html>
