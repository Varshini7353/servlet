package com.xworkz.info;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Part;
import java.io.IOException;
import java.io.PrintWriter;

@MultipartConfig
@WebServlet(urlPatterns = "/contact", loadOnStartup = 1)
public class ContactInfoServlet extends GenericServlet {

    public ContactInfoServlet() {
        System.out.println("Created ContactInfoServlet");
    }

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("Running inside service");

        String firstName = servletRequest.getParameter("firstName");
        String lastName = servletRequest.getParameter("lastName");
        String email = servletRequest.getParameter("email");
        String mobile = servletRequest.getParameter("mobile");
        String comments = servletRequest.getParameter("comments");

        Part filePart = ((javax.servlet.http.HttpServletRequest) servletRequest)
                .getPart("file");

        String fileName = filePart.getSubmittedFileName();

        PrintWriter writer = servletResponse.getWriter();
        servletResponse.setContentType("text/html");

        writer.println("<h2>Contact Information Saved Successfully</h2>");
        writer.println("First Name: " + firstName + "<br>");
        writer.println("Last Name: " + lastName + "<br>");
        writer.println("Email: " + email + "<br>");
        writer.println("Mobile: " + mobile + "<br>");
        writer.println("Comments: " + comments + "<br>");
        writer.println("Uploaded File: " + fileName);
    }
}