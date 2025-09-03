<%@ page session="true" %>
<%
    String user = (String) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("/error");
    }
%>
<html>
<head><title>Welcome</title></head>
<body>
    <h2>Welcome, <%= user %>!</h2>
    <a href="/LogoutServlet">Logout</a>
</body>
</html>