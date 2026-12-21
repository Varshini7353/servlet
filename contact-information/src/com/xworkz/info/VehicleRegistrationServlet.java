
package com.xworkz.info;

import javax.servlet.GenericServlet;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/vehicle", loadOnStartup = 1)
public class VehicleRegistrationServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        String ownerName = request.getParameter("ownerName");
        String dateOfBirth = request.getParameter("dateOfBirth");
        String gender = request.getParameter("gender");
        String mobileNumber = request.getParameter("mobileNumber");
        String email = request.getParameter("email");
        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String state = request.getParameter("state");
        String vehicleType = request.getParameter("vehicleType");
        String vehicleBrand = request.getParameter("vehicleBrand");
        String vehicleModel = request.getParameter("vehicleModel");
        String vehicleNumber = request.getParameter("vehicleNumber");
        String fuelType = request.getParameter("fuelType");
        String manufacturingYear = request.getParameter("manufacturingYear");
        String chassisNumber = request.getParameter("chassisNumber");

        System.out.println("Owner Name: " + ownerName);
        System.out.println("Date of Birth: " + dateOfBirth);
        System.out.println("Gender: " + gender);
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Email: " + email);
        System.out.println("Address: " + address);
        System.out.println("City: " + city);
        System.out.println("State: " + state);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Vehicle Brand: " + vehicleBrand);
        System.out.println("Vehicle Model: " + vehicleModel);
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("Manufacturing Year: " + manufacturingYear);
        System.out.println("Chassis Number: " + chassisNumber);

        response.setContentType("text/html");
        PrintWriter writer = response.getWriter();

        writer.println("<html><body>");
        writer.println("<h2>Vehicle Registration Submitted Successfully</h2>");
        writer.println("<p>Owner Name: " + ownerName + "</p>");
        writer.println("<p>Vehicle Number: " + vehicleNumber + "</p>");
        writer.println("<p>Vehicle Model: " + vehicleModel + "</p>");
        writer.println("</body></html>");
    }
}
