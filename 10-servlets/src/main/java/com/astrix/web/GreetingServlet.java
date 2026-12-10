package com.astrix.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * Minimal servlet demonstrating request parameters and response encoding.
 *
 * <p>This servlet intentionally has no mutable instance fields because one
 * servlet instance can process multiple requests concurrently.</p>
 */
@WebServlet(name = "GreetingServlet", urlPatterns = "/greeting")
public final class GreetingServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String suppliedName = request.getParameter("name");
        String displayName = suppliedName == null || suppliedName.isBlank()
                ? "Java learner"
                : suppliedName.strip();

        response.setStatus(HttpServletResponse.SC_OK);
        response.setContentType("text/plain");
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());

        response.getWriter().println("Hello, " + displayName + "!");
        response.getWriter().println("HTTP method: " + request.getMethod());
        response.getWriter().println("Request URI: " + request.getRequestURI());
    }
}
