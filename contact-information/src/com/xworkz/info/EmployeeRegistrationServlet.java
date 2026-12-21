
package com.xworkz.info;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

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
        System.out.println(employeeName);

        String fatherName = servletRequest.getParameter("fatherName");
        System.out.println(fatherName);

        String dateOfBirth = servletRequest.getParameter("dateOfBirth");
        System.out.println(dateOfBirth);

        String gender = servletRequest.getParameter("gender");
        System.out.println(gender);

        String email = servletRequest.getParameter("email");
        System.out.println(email);

        String mobileNumber = servletRequest.getParameter("mobileNumber");
        System.out.println(mobileNumber);

        String alternateMobileNumber = servletRequest.getParameter("alternateMobileNumber");
        System.out.println(alternateMobileNumber);

        String address = servletRequest.getParameter("address");
        System.out.println(address);

        String city = servletRequest.getParameter("city");
        System.out.println(city);

        String state = servletRequest.getParameter("state");
        System.out.println(state);

        String pincode = servletRequest.getParameter("pincode");
        System.out.println(pincode);

        String department = servletRequest.getParameter("department");
        System.out.println(department);

        String designation = servletRequest.getParameter("designation");
        System.out.println(designation);

        String qualification = servletRequest.getParameter("qualification");
        System.out.println(qualification);

        String experience = servletRequest.getParameter("experience");
        System.out.println(experience);


        PrintWriter writer = servletResponse.getWriter();
        writer.println("Employee Registration Successful");

    }
}
