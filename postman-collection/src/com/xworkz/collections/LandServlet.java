package com.xworkz.collections;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/land",loadOnStartup = 1)

public class LandServlet extends GenericServlet {

    public LandServlet(){
        System.out.println("created landServlet");
    }


    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("running inside service ....");

        String landOwnerName = servletRequest.getParameter("landOwnerName");
        System.out.println(landOwnerName);
        String landLocation = servletRequest.getParameter("landLocation");
        System.out.println(landLocation);
        String landArea = servletRequest.getParameter("landArea");
        System.out.println(landArea);
        String landType = servletRequest.getParameter("landType");
        System.out.println(landType);
        String surveyNumber = servletRequest.getParameter("surveyNumber");
        System.out.println(surveyNumber);
        String villageName = servletRequest.getParameter("villageName");
        System.out.println(villageName);
        String districtName = servletRequest.getParameter("districtName");
        System.out.println(districtName);
        String landRegistrationDate = servletRequest.getParameter("landRegistrationDate");
        System.out.println(landRegistrationDate);
        String landStatus = servletRequest.getParameter("landStatus");
        System.out.println(landStatus);

        HttpServletRequest request = (HttpServletRequest)servletRequest;
        String location = request.getHeader("xworkz");
        System.out.println(location);
        String dept = request.getHeader("landDepartment");
        System.out.println(dept);

        PrintWriter writer = servletResponse.getWriter();
        writer.println("Welcome to land");
        writer.println("data saved successfully");
    }
}
