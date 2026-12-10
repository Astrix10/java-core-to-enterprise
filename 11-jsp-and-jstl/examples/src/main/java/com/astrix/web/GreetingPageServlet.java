package com.astrix.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

/**
 * Prepares a small view model and forwards to a JSP hidden under WEB-INF.
 */
@WebServlet(name = "GreetingPageServlet", urlPatterns = "/views/greeting")
public final class GreetingPageServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name");
        String displayName = name == null || name.isBlank()
                ? "Java learner"
                : name.strip();

        request.setAttribute("displayName", displayName);
        request.setAttribute("learningTopics", List.of(
                "Expression Language", "JSTL", "Servlet lifecycle"));

        request.getRequestDispatcher("/WEB-INF/views/greeting.jsp")
                .forward(request, response);
    }
}
