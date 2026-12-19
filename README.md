# TSN_JSP_SERVLET_MICRO

Минимальное учебное веб-приложение JSP для **Apache Tomcat 9** (Servlet 4.0, **Apache Maven**, **JDK 17 / 21 / 25 LTS**, **JUnit 5**).

> Прежняя версия проекта (NetBeans Ant) сохранена в теге [`v1-ant`](../../tree/v1-ant).

## Скриншот

![Работа минимальной JSP-страницы в браузере](screenshot.png)

## Структура проекта

- `src/main/java/kz/proffix4/jspmicro/DemoMath.java` – простейший вычислительный класс.
- `src/main/webapp/index.jsp` – минимальная JSP-страница (UTF-8, HTML5).
- `src/main/webapp/WEB-INF/web.xml` – дескриптор Servlet 4.0 (Apache Tomcat 9).

## Запуск

- В **Apache NetBeans**: откройте проект через `pom.xml`, выберите сервер **Apache Tomcat 9** и нажмите **Run (F6)**.
- Без установки Tomcat (встроенный Jetty):

```bash
mvn clean test
mvn package
mvn jetty:run
# Откройте: http://localhost:8080/TSN_JSP_SERVLET_MICRO/
```

## Переход на Apache Tomcat 10.1 / 11 (Jakarta Servlet 6.0)

В `pom.xml` замените `javax.servlet-api:4.0.1` на `jakarta.servlet-api:6.0.0` (и `jetty-ee8` на `jetty-ee10`), а в `web.xml` укажите `xmlns="https://jakarta.ee/xml/ns/jakartaee"` и `version="6.0"`.
