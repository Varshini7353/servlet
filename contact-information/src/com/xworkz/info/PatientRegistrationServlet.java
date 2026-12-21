
package com.xworkz.info;

import javax.servlet.GenericServlet;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/patient", loadOnStartup = 1)
public class PatientRegistrationServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        String patientName = request.getParameter("patientName");
        String dateOfBirth = request.getParameter("dateOfBirth");
        String gender = request.getParameter("gender");
        String bloodGroup = request.getParameter("bloodGroup");
        String mobileNumber = request.getParameter("mobileNumber");
        String email = request.getParameter("email");
        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String state = request.getParameter("state");
        String pincode = request.getParameter("pincode");
        String doctorName = request.getParameter("doctorName");
        String department = request.getParameter("department");
        String appointmentDate = request.getParameter("appointmentDate");
        String emergencyContact = request.getParameter("emergencyContact");
        String medicalHistory = request.getParameter("medicalHistory");

        System.out.println("Patient Name: " + patientName);
        System.out.println("Date of Birth: " + dateOfBirth);
        System.out.println("Gender: " + gender);
        System.out.println("Blood Group: " + bloodGroup);
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Email: " + email);
        System.out.println("Address: " + address);
        System.out.println("City: " + city);
        System.out.println("State: " + state);
        System.out.println("Pincode: " + pincode);
        System.out.println("Doctor Name: " + doctorName);
        System.out.println("Department: " + department);
        System.out.println("Appointment Date: " + appointmentDate);
        System.out.println("Emergency Contact: " + emergencyContact);
        System.out.println("Medical History: " + medicalHistory);

        response.setContentType("text/html");
        PrintWriter writer = response.getWriter();

        writer.println("<html><body>");
        writer.println("<h2>Patient Registration Successful</h2>");
        writer.println("<p>Patient Name: " + patientName + "</p>");
        writer.println("<p>Appointment Date: " + appointmentDate + "</p>");
        writer.println("</body></html>");
    }
}
