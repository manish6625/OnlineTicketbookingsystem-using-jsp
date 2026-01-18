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
 * Servlet implementation class EditBookingServlet
 */
@WebServlet("/edit-applicant")
public class EditBookingServlet extends HttpServlet {
	 private Bookingservice service = new Bookingserviceimpl();

	    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
	            throws ServletException, IOException {

	        String eventid = req.getParameter("eventid");
	        req.setAttribute("booking", service.getById1(eventid));
	        req.getRequestDispatcher("edit-applicant.jsp").forward(req, resp);
	    }

	    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
	            throws IOException {

	        Booking s = new Booking(
	                req.getParameter("eventid"),
	                req.getParameter("name"),
	                req.getParameter("destination"),
	                req.getParameter("datetime"));

	        service.update(s);
	        resp.sendRedirect("bookings");
	    }
	}

