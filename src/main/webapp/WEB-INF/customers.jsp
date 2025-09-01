<%@ page import="java.util.*,com.example.model.*" %>
<html><body>
<h2>Customers & Accounts</h2>
<c:forEach var="c" items="${customers}">
  <h3>Customer: ${c.name} (ID: ${c.id})</h3>
  <ul>
    <c:forEach var="a" items="${c.accounts}">
      <li>Account #: ${a.accountNumber} — Balance: ${a.balance} (ID: ${a.id})</li>
    </c:forEach>
  </ul>
</c:forEach>
<a href="/">Back</a>
</body></html>
