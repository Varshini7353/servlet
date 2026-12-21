
package com.xworkz.info;

import javax.servlet.GenericServlet;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/job", loadOnStartup = 1)
public class JobApplicationServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        String applicantName = request.getParameter("applicantName");
        String email = request.getParameter("email");
        String mobileNumber = request.getParameter("mobileNumber");
        String alternateMobileNumber = request.getParameter("alternateMobileNumber");
        String dateOfBirth = request.getParameter("dateOfBirth");
        String gender = request.getParameter("gender");
        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String state = request.getParameter("state");
        String qualification = request.getParameter("qualification");
        String specialization = request.getParameter("specialization");
        String experience = request.getParameter("experience");
        String applyingPosition = request.getParameter("applyingPosition");
        String expectedSalary = request.getParameter("expectedSalary");
        String skills = request.getParameter("skills");

        System.out.println("Applicant Name: " + applicantName);
        System.out.println("Email: " + email);
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Alternate Mobile Number: " + alternateMobileNumber);
        System.out.println("Date of Birth: " + dateOfBirth);
        System.out.println("Gender: " + gender);
        System.out.println("Address: " + address);
        System.out.println("City: " + city);
        System.out.println("State: " + state);
        System.out.println("Qualification: " + qualification);
        System.out.println("Specialization: " + specialization);
        System.out.println("Experience: " + experience);
        System.out.println("Applying Position: " + applyingPosition);
        System.out.println("Expected Salary: " + expectedSalary);
        System.out.println("Skills: " + skills);

        response.setContentType("text/html");
        PrintWriter writer = response.getWriter();

        writer.println("<html><body>");
        writer.println("<h2>Job Application Submitted Successfully</h2>");
        writer.println("<p>Applicant Name: " + applicantName + "</p>");
        writer.println("<p>Applying Position: " + applyingPosition + "</p>");
        writer.println("</body></html>");
    }
}
