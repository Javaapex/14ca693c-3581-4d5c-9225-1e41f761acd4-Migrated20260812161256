package com.example.web;

/**
 * Migrated to Java 21 by Java Migration Accelerator
 * Original location: PortalServlet.java
 * Package: com.example.web
 */


import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/portal")
public class PortalServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String page = request.getParameter("page");

        if (page == null || page.isBlank()) {
            page = "home";
        }

        request.setAttribute("selectedPage", page);
        request.getRequestDispatcher("/home.jsp").forward(request, response);
    }
}
