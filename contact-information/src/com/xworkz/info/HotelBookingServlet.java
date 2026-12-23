
package com.xworkz.info;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.UUID;

@MultipartConfig
@WebServlet(urlPatterns = "/hotel", loadOnStartup = 1)
public class HotelBookingServlet extends GenericServlet {

    public HotelBookingServlet() {
        System.out.println("Created HotelBookingServlet");
    }

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("Running inside service");

        String guestName = servletRequest.getParameter("guestName");
        String email = servletRequest.getParameter("email");
        String mobileNumber = servletRequest.getParameter("mobileNumber");
        String alternateMobileNumber = servletRequest.getParameter("alternateMobileNumber");
        String checkInDate = servletRequest.getParameter("checkInDate");
        String checkOutDate = servletRequest.getParameter("checkOutDate");
        String roomType = servletRequest.getParameter("roomType");
        String numberOfRooms = servletRequest.getParameter("numberOfRooms");
        String numberOfGuests = servletRequest.getParameter("numberOfGuests");
        String adults = servletRequest.getParameter("adults");
        String children = servletRequest.getParameter("children");
        String mealPlan = servletRequest.getParameter("mealPlan");
        String paymentMethod = servletRequest.getParameter("paymentMethod");
        String specialRequests = servletRequest.getParameter("specialRequests");
        String address = servletRequest.getParameter("address");
        String city = servletRequest.getParameter("city");
        String state = servletRequest.getParameter("state");
        String pincode = servletRequest.getParameter("pincode");
        String idProofType = servletRequest.getParameter("idProofType");

        HttpServletRequest httpServletRequest =
                (HttpServletRequest) servletRequest;

        Part filePart = httpServletRequest.getPart("file");

        String fileName = filePart.getSubmittedFileName();

        servletResponse.setContentType("text/html");
        PrintWriter writer = servletResponse.getWriter();

        // Validate uploaded file
        if (fileName == null || fileName.isEmpty()
                || !(fileName.toLowerCase().endsWith(".jpg")
                || fileName.toLowerCase().endsWith(".jpeg")
                || fileName.toLowerCase().endsWith(".txt")
                || fileName.toLowerCase().endsWith(".pdf")
                || fileName.toLowerCase().endsWith(".docx"))) {

            writer.println("<h2>Invalid file! Upload JPEG, TXT, PDF or DOCX only.</h2>");
            return;
        }

        // Create upload folder
        String uploadPath = "D:\\uploads";

        File uploadFolder = new File(uploadPath);

        if (!uploadFolder.exists()) {
            uploadFolder.mkdirs();
        }

        // Generate unique file name
        String extension = fileName.substring(fileName.lastIndexOf("."));

        String uniqueFileName = UUID.randomUUID() + extension;

        // Save uploaded file
        String filePath = uploadPath + File.separator + uniqueFileName;

        filePart.write(filePath);

        System.out.println("File saved at: " + filePath);

        // Print hotel booking details
        System.out.println(guestName);
        System.out.println(email);
        System.out.println(mobileNumber);
        System.out.println(alternateMobileNumber);
        System.out.println(checkInDate);
        System.out.println(checkOutDate);
        System.out.println(roomType);
        System.out.println(numberOfRooms);
        System.out.println(numberOfGuests);
        System.out.println(adults);
        System.out.println(children);
        System.out.println(mealPlan);
        System.out.println(paymentMethod);
        System.out.println(specialRequests);
        System.out.println(address);
        System.out.println(city);
        System.out.println(state);
        System.out.println(pincode);
        System.out.println(idProofType);
        System.out.println("Uploaded File: " + fileName);

        // Bootstrap Response
        writer.println("<!DOCTYPE html>");
        writer.println("<html lang='en'>");

        writer.println("<head>");
        writer.println("<meta charset='UTF-8'>");
        writer.println("<title>Hotel Booking Success</title>");

        writer.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css' rel='stylesheet'>");

        writer.println("</head>");

        writer.println("<body class='bg-light'>");

        writer.println("<div class='container mt-5'>");
        writer.println("<div class='row justify-content-center'>");
        writer.println("<div class='col-md-7'>");

        writer.println("<div class='card shadow'>");

        writer.println("<div class='card-header bg-success text-white text-center'>");
        writer.println("<h3>Hotel Booking Successful</h3>");
        writer.println("</div>");

        writer.println("<div class='card-body'>");

        writer.println("<p><b>Guest Name:</b> " + guestName + "</p>");
        writer.println("<p><b>Email:</b> " + email + "</p>");
        writer.println("<p><b>Mobile Number:</b> " + mobileNumber + "</p>");
        writer.println("<p><b>Alternate Mobile:</b> " + alternateMobileNumber + "</p>");
        writer.println("<p><b>Check-in Date:</b> " + checkInDate + "</p>");
        writer.println("<p><b>Check-out Date:</b> " + checkOutDate + "</p>");
        writer.println("<p><b>Room Type:</b> " + roomType + "</p>");
        writer.println("<p><b>Number of Rooms:</b> " + numberOfRooms + "</p>");
        writer.println("<p><b>Number of Guests:</b> " + numberOfGuests + "</p>");
        writer.println("<p><b>Adults:</b> " + adults + "</p>");
        writer.println("<p><b>Children:</b> " + children + "</p>");
        writer.println("<p><b>Meal Plan:</b> " + mealPlan + "</p>");
        writer.println("<p><b>Payment Method:</b> " + paymentMethod + "</p>");
        writer.println("<p><b>Special Requests:</b> " + specialRequests + "</p>");
        writer.println("<p><b>Address:</b> " + address + "</p>");
        writer.println("<p><b>City:</b> " + city + "</p>");
        writer.println("<p><b>State:</b> " + state + "</p>");
        writer.println("<p><b>Pincode:</b> " + pincode + "</p>");
        writer.println("<p><b>ID Proof Type:</b> " + idProofType + "</p>");
        writer.println("<p><b>Uploaded File:</b> " + fileName + "</p>");

        writer.println("<div class='alert alert-success'>");
        writer.println("File uploaded successfully to D:\\uploads");
        writer.println("</div>");

        writer.println("<div class='text-center'>");
        writer.println("<a href='hotel-booking.html' class='btn btn-primary'>Back to Form</a>");
        writer.println("<a href='index.html' class='btn btn-secondary ms-2'>Home</a>");
        writer.println("</div>");

        writer.println("</div>");
        writer.println("</div>");

        writer.println("</div>");
        writer.println("</div>");
        writer.println("</div>");

        writer.println("</body>");
        writer.println("</html>");
    }
}
