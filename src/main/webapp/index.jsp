<%@ page import="com.example.Calculator" %>
<%
    Calculator calc = new Calculator();
    int result = calc.add(5, 3);
%>

<html>
<body>
<h2><%= "Hello World desde GLASS" %></h2>
<h1>Resultado: <%= result %></h1>
</body>
</html>
