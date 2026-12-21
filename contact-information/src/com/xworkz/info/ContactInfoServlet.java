package com.xworkz.info;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/contact",loadOnStartup = 1)
public class ContactInfoServlet extends GenericServlet {

    public ContactInfoServlet(){
        System.out.println("created contactInfoServlet");
    }


    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running inside service");

        String firstName = servletRequest.getParameter("firstName");
        System.out.println(firstName);
        String lastName  = servletRequest.getParameter("lastName");
        System.out.println(lastName);
        String email  = servletRequest.getParameter("email");
        System.out.println(email);
        long mobile = Long.parseLong(servletRequest.getParameter("mobile"));
        System.out.println(mobile);
        String comments  = servletRequest.getParameter("comments");
        System.out.println(comments);


        PrintWriter writer = servletResponse.getWriter();
        writer.println("Contact information saved successfully");



    }
}
