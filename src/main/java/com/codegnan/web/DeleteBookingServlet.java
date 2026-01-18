package com.codegnan.web;

import java.io.IOException;

import com.codegnan.Service.Bookingservice;
import com.codegnan.Service.Bookingserviceimpl;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/delete-applicant")

public class DeleteBookingServlet extends HttpServlet {

    private Bookingservice service = new Bookingserviceimpl();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        service.delete(req.getParameter("eventid"));
        resp.sendRedirect("bookings");
    }
}
