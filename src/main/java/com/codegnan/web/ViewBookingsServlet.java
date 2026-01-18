package com.codegnan.web;

import java.io.IOException;

import com.codegnan.Service.Bookingservice;
import com.codegnan.Service.Bookingserviceimpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ViewStudentsServlet
 */
@WebServlet("/bookings")
public class ViewBookingsServlet extends HttpServlet {

    private Bookingservice service = new Bookingserviceimpl();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setAttribute("bookings", service.getAll());
        req.getRequestDispatcher("bookings.jsp").forward(req, resp);
    }
}
