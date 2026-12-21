package com.xworkz.info;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/student",loadOnStartup = 1)

public class StudentRegistrationServlet extends GenericServlet {

    public StudentRegistrationServlet(){
        System.out.println("Created StudentRegistrationServlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running inside service");

        String studentName = servletRequest.getParameter("studentName");
        System.out.println(studentName);
        String fatherName = servletRequest.getParameter("fatherName");
        System.out.println(fatherName);
        String motherName = servletRequest.getParameter("motherName");
        System.out.println(motherName);
        String dob = servletRequest.getParameter("dob");
        System.out.println(dob);
        String gender =  servletRequest.getParameter("gender");
        System.out.println(gender);
        String email = servletRequest.getParameter("email");
        System.out.println(email);
        long mobileNumber = Long.parseLong(servletRequest.getParameter("mobileNumber"));
        System.out.println(mobileNumber);
        long alternateMobileNo = Long.parseLong(servletRequest.getParameter("alternateMobileNo"));
        System.out.println(alternateMobileNo);
        String address = servletRequest.getParameter("address");
        System.out.println(address);
        String city = servletRequest.getParameter("city");
        System.out.println(city);
        String state = servletRequest.getParameter("state");
        System.out.println(state);
        int pincode = Integer.parseInt(servletRequest.getParameter("pincode"));
        System.out.println(pincode);
        String course = servletRequest.getParameter("course");
        System.out.println(course);
        String collegeName =  servletRequest.getParameter("collegeName");
        System.out.println(collegeName);
        String previousQualification=  servletRequest.getParameter("previousQualification");
        System.out.println(previousQualification);

        PrintWriter writer = servletResponse.getWriter();
        writer.println("Student info saved successfully");
    }


}
