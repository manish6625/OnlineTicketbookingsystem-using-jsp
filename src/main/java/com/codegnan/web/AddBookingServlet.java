package com.codegnan.web;

import java.io.IOException;

import com.codegnan.Service.Bookingservice;
import com.codegnan.Service.Bookingserviceimpl;
import com.codegnan.model.Booking;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class AddStudentServlet
 */
@WebServlet("/add-applicant")
public class AddBookingServlet extends HttpServlet {

    private Bookingservice service = new Bookingserviceimpl();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("add-applicant.jsp").forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        Booking s = new Booking();
        s.setEventid(req.getParameter("eventid"));
        s.setTitle(req.getParameter("name"));
        s.setDestination(req.getParameter("destination"));
        s.setStatus(req.getParameter("datetime"));

        service.add(s);
        resp.sendRedirect("bookings");
    }
}

