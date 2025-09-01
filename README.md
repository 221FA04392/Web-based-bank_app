Banking App (Java, Hibernate, MySQL) - quickstart

Prerequisites:
- Java 8+
- Maven
- Tomcat 9
- MySQL

1) Create the DB:
   mysql> CREATE DATABASE banking_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   mysql> USE banking_db;
   -- The schema is created automatically via hbm2ddl.auto=update, but you can create tables manually if desired.

2) Configure DB user:
   Edit src/main/resources/hibernate.cfg.xml to set connection.url, username and password.

3) Build:
   mvn clean package

4) Deploy:
   Copy target/banking-app.war to Tomcat's webapps/ and start Tomcat 9.

Features:
- List customers with accounts
- Add account for existing customer
- Show recent transactions
- Deposit / Withdraw with transactional integrity
- Delete customer (cascade deletes accounts & transactions)

Default DB user/password in config: root / root (change for production)

Notes:
- This is a demonstration project: add authentication, validation, error handling before using in production.
