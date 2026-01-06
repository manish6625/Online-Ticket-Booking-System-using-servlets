package com.codegnan.web;


import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.codegnan.Service.Bookingservice;
import com.codegnan.Service.Bookingserviceimpl;
import com.codegnan.dto.Booking;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("*.do")
public class ControllerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Bookingservice service = new Bookingserviceimpl();
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String uri = request.getRequestURI();
		response.setContentType("text/html");
		// Handle lsit.do from menu.
		if (uri.endsWith("list.do")) {
			try (PrintWriter out = response.getWriter()) {
				List<Booking> employees = service.getAll();
				if (employees == null || employees.isEmpty()) {
					out.println("<h3 style='color:red align='center'>No bookings Found</h3>");
				} else {
					out.println("<html><body bgcolor='DDF7F3'><center><br><br>");
					out.println("<h2 style='color:green'>Booking List</h2>");
					out.println("<table border='1' cellpadding='10'");
					out.println("<tr style='background-color:lightgray'>"
							+ "<th>eventid</th><th>name</th><th>destination</th><th>datetime</th></tr>");
					for (Booking emp : employees) {
						out.println("<tr>");
						out.println("<td>" + emp.getEventid() + "</td>");
						out.println("<td>" + emp.getTitle() + "</td>");
						out.println("<td>" + emp.getDestination() + "</td>");
						out.println("<td>" + emp.getStatus() + "</td>");
						out.println("<td>" + "<a href='edit.do?eventid=" + emp.getEventid() + "'>Edit</a> | "
								+ "<form action='delete.do' method='post' style='display:inline;'>"
								+ "<input type='hidden' name='eventid' value='" + emp.getEventid() + "'>"
								+ "<input type='submit' value='Delete' "
								+ "onclick=\"return confirm('Are you sure?')\">" + "</form></td>");
						out.println("</tr>");
					}
					out.println("</table></center></body></html>");
				}
			}
		} else {
			if (uri.endsWith("edit.do")) {
				String eventid = request.getParameter("eventid");
				Booking emp = service.getById1(eventid);
				try (PrintWriter out = response.getWriter()) {
					if (emp == null) {
						forward("/notExisted.html", request, response);
					} 
					else {
						printEditForm(out, emp);
					}
				}
			}
		}
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html");
		String uri = request.getRequestURI();
		try (PrintWriter out = response.getWriter()) {
			if (uri.endsWith("add.do")) {
				String eventid = request.getParameter("eventid");
				String name = request.getParameter("name");
				String destination = request.getParameter("destination");
				String datetime = request.getParameter("datetime");
				Booking emp = new Booking(eventid, name, destination, datetime);
				String status = service.add(emp);
				redirectToPage(status, request, response);
			} else {
				if (uri.endsWith("search.do")) {
					String eventid = request.getParameter("eventid");
					Booking emp = service.getById1(eventid);
					if (emp == null) {
						forward("/notexisted.html", request, response);
					} else {
						out.println("<html><body bgcolor='DDF7E3'><center><br><br><table border='1'>");
						out.println("<tr><td>Eventid</td><td>" + emp.getEventid() + "</td></tr>");
						out.println("<tr><td>name</td><td>" + emp.getTitle() + "</td></tr>");
						out.println("<tr><td>destination</td><td>" + emp.getDestination() + "</td></tr>");
						out.println("<tr><td>datetime</td><td>" + emp.getStatus() + "</td></tr>");
						out.println("</table></center></body></html>");
					}
				} else {
					if (uri.endsWith("delete.do")) {
						String eventid = request.getParameter("eventid");
						String status = service.delete(eventid);
						redirectToPage(status, request, response);
					} else {
						if (uri.endsWith("update.do")) {
							String eventid = request.getParameter("eventid");
							String name = request.getParameter("name");
							String destination = request.getParameter("destination");
							String datetime = request.getParameter("datetime");
							Booking emp = new Booking(eventid, name, destination, datetime);
							String status = service.update(emp);
							redirectToPage(status, request, response);
						} else {
							if (uri.endsWith("editform.do")) {
								String eventid = request.getParameter("eventid");
								Booking emp = service.getById1(eventid);
								if (emp == null) {
									forward("notexisted.html", request, response);
								} 
								else {
									printEditForm(out, emp);
								}

							}
						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			try (PrintWriter out = response.getWriter()) {
				out.println("<h3 style='color:red'>Error Occured : " + e.getMessage() + "</h3>");
			}
		}
	}
	private void printEditForm(PrintWriter out, Booking emp) {
		out.println("<html><body bgcolor='FAF1E4'><center>");
		out.println("<h2 style='color:blue'>EditApplicants</h2>");
		out.println("<form action='update.do' method='post'>");
		out.println("<table>");
		out.println("<tr><td>Eventid:</td><td><input type='text' name='eventid' value='"
		+ emp.getEventid()+ "' readonly></td></tr>");
		out.println("<tr><td>name</td><td><input type='text' name='name' value='"
				+ emp.getTitle() + "'></td></tr>");
		out.println("<tr><td>destination:</td><td><input type='text' name='destination' value='"
				+ emp.getDestination() + "'></td></tr>");
		out.println(
				"<tr><td>datetime:</td><td><input type='text' name='datetime' value='"
		+ emp.getStatus() + "'></td></tr>");
		out.println("<tr><td colspan='2' align='center'><input type='submit' "
		+ "value='Update'></td></tr>");
		out.println("</table></form></center></body></html>");
	}
	private void redirectToPage(String status, HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		switch (status.toLowerCase()) {
		case "success" -> forward("/success.html", request, response);
		case "failure" -> forward("/failure.html", request, response);
		case "existed" -> forward("/existed.html", request, response);
		default -> forward("error.html", request, response);
		}
	}
	private void forward(String page, HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		RequestDispatcher rd = request.getRequestDispatcher(page);
		rd.forward(request, response);
	}
}
