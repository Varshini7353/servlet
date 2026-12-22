
package com.xworkz.info;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;
import java.io.IOException;
import java.io.PrintWriter;

@MultipartConfig
@WebServlet(urlPatterns = "/hotel", loadOnStartup = 1)
public class HotelBookingServlet extends GenericServlet {

    public HotelBookingServlet() {
        System.out.println("Created HotelBookingServlet");
    }

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        System.out.println("Running inside service");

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

        HttpServletRequest httpServletRequest =
                (HttpServletRequest) request;

        System.out.println("METHOD: " + httpServletRequest.getMethod());
        System.out.println("CONTENT TYPE: " + httpServletRequest.getContentType());
        System.out.println("REQUEST URL: " + httpServletRequest.getRequestURL());

        String contentType = httpServletRequest.getContentType();

        response.setContentType("text/html");
        PrintWriter writer = response.getWriter();

        if (contentType == null ||
                !contentType.startsWith("multipart/form-data")) {
            writer.println("<h2>Please submit the form using hotel.html.</h2>");
            return;
        }

        System.out.println("Request Method: " + httpServletRequest.getMethod());
        System.out.println("Request Content Type: " + httpServletRequest.getContentType());
        Part filePart = httpServletRequest.getPart("file");

        if (filePart == null || filePart.getSize() == 0) {
            writer.println("<h2>Please select a file.</h2>");
            return;
        }

        String fileName = filePart.getSubmittedFileName();

        if (fileName == null || fileName.isEmpty()
                || !(fileName.toLowerCase().endsWith(".jpg")
                || fileName.toLowerCase().endsWith(".jpeg")
                || fileName.toLowerCase().endsWith(".txt")
                || fileName.toLowerCase().endsWith(".pdf")
                || fileName.toLowerCase().endsWith(".docx"))) {

            writer.println("<h2>Invalid file! Upload JPEG, TXT, PDF or DOCX only.</h2>");
            return;
        }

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
        System.out.println("Uploaded File: " + fileName);

        writer.println("<html><body>");
        writer.println("<h2>Hotel Room Booking Submitted Successfully</h2>");
        writer.println("<p>Guest Name: " + guestName + "</p>");
        writer.println("<p>Email: " + email + "</p>");
        writer.println("<p>Mobile Number: " + mobileNumber + "</p>");
        writer.println("<p>Room Type: " + roomType + "</p>");
        writer.println("<p>Check In Date: " + checkInDate + "</p>");
        writer.println("<p>Check Out Date: " + checkOutDate + "</p>");
        writer.println("<p>Uploaded File: " + fileName + "</p>");
        writer.println("</body></html>");
    }
}
