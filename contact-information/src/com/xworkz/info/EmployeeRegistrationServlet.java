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
@WebServlet(urlPatterns = "/employee", loadOnStartup = 1)
public class EmployeeRegistrationServlet extends GenericServlet {

    public EmployeeRegistrationServlet() {
        System.out.println("Created EmployeeRegistrationServlet");
    }

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("Running inside service");

        String employeeName = servletRequest.getParameter("employeeName");
        String fatherName = servletRequest.getParameter("fatherName");
        String dateOfBirth = servletRequest.getParameter("dateOfBirth");
        String gender = servletRequest.getParameter("gender");
        String email = servletRequest.getParameter("email");
        String mobileNumber = servletRequest.getParameter("mobileNumber");
        String alternateMobileNumber = servletRequest.getParameter("alternateMobileNumber");
        String address = servletRequest.getParameter("address");
        String city = servletRequest.getParameter("city");
        String state = servletRequest.getParameter("state");
        String pincode = servletRequest.getParameter("pincode");
        String department = servletRequest.getParameter("department");
        String designation = servletRequest.getParameter("designation");
        String qualification = servletRequest.getParameter("qualification");
        String experience = servletRequest.getParameter("experience");

        HttpServletRequest httpServletRequest =
                (HttpServletRequest) servletRequest;

        Part filePart = httpServletRequest.getPart("file");
        String fileName = filePart.getSubmittedFileName();

        if (fileName == null || fileName.isEmpty()
                || !(fileName.toLowerCase().endsWith(".jpg")
                || fileName.toLowerCase().endsWith(".jpeg")
                || fileName.toLowerCase().endsWith(".txt")
                || fileName.toLowerCase().endsWith(".pdf")
                || fileName.toLowerCase().endsWith(".docx"))) {

            servletResponse.setContentType("text/html");
            PrintWriter writer = servletResponse.getWriter();
            writer.println("<h2>Invalid file! Upload JPEG, TXT, PDF or DOCX only.</h2>");
            return;
        }

        System.out.println(employeeName);
        System.out.println(fatherName);
        System.out.println(dateOfBirth);
        System.out.println(gender);
        System.out.println(email);
        System.out.println(mobileNumber);
        System.out.println(alternateMobileNumber);
        System.out.println(address);
        System.out.println(city);
        System.out.println(state);
        System.out.println(pincode);
        System.out.println(department);
        System.out.println(designation);
        System.out.println(qualification);
        System.out.println(experience);
        System.out.println("Uploaded File: " + fileName);

        servletResponse.setContentType("text/html");

        PrintWriter writer = servletResponse.getWriter();
        writer.println("<html><body>");
        writer.println("<h2>Employee Registration Successful</h2>");
        writer.println("<p>Employee Name: " + employeeName + "</p>");
        writer.println("<p>Uploaded File: " + fileName + "</p>");
        writer.println("</body></html>");
    }
}
