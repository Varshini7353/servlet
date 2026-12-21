
package com.xworkz.info;

import javax.servlet.GenericServlet;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/hotel", loadOnStartup = 1)
public class HotelBookingServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        String guestName = request.getParameter("guestName");
        String email = request.getParameter("email");
        String mobileNumber = request.getParameter("mobileNumber");
        String alternateMobileNumber = request.getParameter("alternateMobileNumber");
        String gender = request.getParameter("gender");
        String dateOfBirth = request.getParameter("dateOfBirth");
        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String state = request.getParameter("state");
        String checkInDate = request.getParameter("checkInDate");
        String checkOutDate = request.getParameter("checkOutDate");
        String roomType = request.getParameter("roomType");
        String numberOfGuests = request.getParameter("numberOfGuests");
        String numberOfRooms = request.getParameter("numberOfRooms");
        String specialRequest = request.getParameter("specialRequest");

        System.out.println("Guest Name: " + guestName);
        System.out.println("Email: " + email);
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Alternate Mobile Number: " + alternateMobileNumber);
        System.out.println("Gender: " + gender);
        System.out.println("Date of Birth: " + dateOfBirth);
        System.out.println("Address: " + address);
        System.out.println("City: " + city);
        System.out.println("State: " + state);
        System.out.println("Check In Date: " + checkInDate);
        System.out.println("Check Out Date: " + checkOutDate);
        System.out.println("Room Type: " + roomType);
        System.out.println("Number of Guests: " + numberOfGuests);
        System.out.println("Number of Rooms: " + numberOfRooms);
        System.out.println("Special Request: " + specialRequest);

        response.setContentType("text/html");
        PrintWriter writer = response.getWriter();

        writer.println("<html><body>");
        writer.println("<h2>Hotel Room Booking Submitted Successfully</h2>");
        writer.println("<p>Guest Name: " + guestName + "</p>");
        writer.println("<p>Room Type: " + roomType + "</p>");
        writer.println("<p>Check In Date: " + checkInDate + "</p>");
        writer.println("</body></html>");
    }
}
