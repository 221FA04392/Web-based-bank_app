<%@ page import="java.util.*,com.example.model.*" %>
<html><body>
<h2>Transactions</h2>
<c:forEach var="t" items="${transactions}">
  <div>
    ${t.type} — ${t.amount} — ${t.timestamp}
  </div>
</c:forEach>
<a href="/">Back</a>
</body></html>
