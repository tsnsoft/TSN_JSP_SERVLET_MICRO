<%-- Указываем кодировку UTF-8 и импортируем класс вычислений --%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="kz.proffix4.jspmicro.DemoMath" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>TSN_JSP_SERVLET_MICRO</title>
</head>
<body>
    <h1>Hello World! (JSP)</h1>
    <%-- Выводим результат вычисления на веб-страницу --%>
    <p><%= DemoMath.format(DemoMath.calculate()) %></p>
</body>
</html>
