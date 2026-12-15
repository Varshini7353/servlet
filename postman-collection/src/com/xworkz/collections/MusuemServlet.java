package com.xworkz.collections;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/museum",loadOnStartup = 1)

public class MusuemServlet extends GenericServlet {

    public MusuemServlet(){
        System.out.println("Created MusuemServlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running inside service.....");

        String museumId = servletRequest.getParameter("museumId");
        System.out.println(museumId);
        String museumName = servletRequest.getParameter("museumName");
        System.out.println(museumName);
        String museumLocation = servletRequest.getParameter("museumLocation");
        System.out.println(museumLocation);
        String museumType = servletRequest.getParameter("museumType");
        System.out.println(museumType);
        String ticketPrice = servletRequest.getParameter("ticketPrice");
        System.out.println(ticketPrice);
        String visitorName = servletRequest.getParameter("visitorName");
        System.out.println(visitorName);
        String visitorAge = servletRequest.getParameter("visitorAge");
        System.out.println(visitorAge);
        String openingTime = servletRequest.getParameter("openingTime");
        System.out.println(openingTime);
        String closingTime = servletRequest.getParameter("closingTime");
        System.out.println(closingTime);
        String guideAvailable = servletRequest.getParameter("guideAvailable");
        System.out.println(guideAvailable);

        HttpServletRequest request = (HttpServletRequest)servletRequest;
        String location = request.getHeader("xworkz");
        System.out.println(location);
        String company = request.getHeader("museum-department");
        System.out.println(company);


        PrintWriter writer = servletResponse.getWriter();
        writer.println("Welcome to musuem");
        writer.println("data saved successfully");
    }
}
