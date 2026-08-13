package com.example.web;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class PortalServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private PortalServlet servlet;

    @BeforeEach
    void setup() {
        when(request.getParameter("page")).thenReturn("test");
    }

    @Test
    void testDoGet_PageProvided() throws ServletException, IOException {
        servlet.doGet(request, response);
        verify(request).setAttribute("selectedPage", "test");
        verify(request).getRequestDispatcher("/home.jsp").forward(request, response);
    }

    @Test
    void testDoGet_PageNotProvided() throws ServletException, IOException {
        when(request.getParameter("page")).thenReturn(null);
        servlet.doGet(request, response);
        verify(request).setAttribute("selectedPage", "home");
        verify(request).getRequestDispatcher("/home.jsp").forward(request, response);
    }

    @Test
    void testDoGet_PageBlank() throws ServletException, IOException {
        when(request.getParameter("page")).thenReturn("   ");
        servlet.doGet(request, response);
        verify(request).setAttribute("selectedPage", "home");
        verify(request).getRequestDispatcher("/home.jsp").forward(request, response);
    }

    @Test
    void testDoGet_PageNull() throws ServletException, IOException {
        when(request.getParameter("page")).thenReturn(null);
        servlet.doGet(request, response);
        verify(request).setAttribute("selectedPage", "home");
        verify(request).getRequestDispatcher("/home.jsp").forward(request, response);
    }

    @Test
    void testDoGet_PageEmpty() throws ServletException, IOException {
        when(request.getParameter("page")).thenReturn("");
        servlet.doGet(request, response);
        verify(request).setAttribute("selectedPage", "home");
        verify(request).getRequestDispatcher("/home.jsp").forward(request, response);
    }

    @Test
    void testDoGet_IOException() throws ServletException {
        when(request.getRequestDispatcher("/home.jsp")).thenThrow(IOException.class);
        assertThrows(IOException.class, () -> servlet.doGet(request, response));
    }
}