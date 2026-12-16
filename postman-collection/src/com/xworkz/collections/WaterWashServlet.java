package com.xworkz.collections;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/water",loadOnStartup = 1)

public class WaterWashServlet extends GenericServlet {

    public WaterWashServlet(){
        System.out.println("created WaterWashServlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running inside service... ");


        String serviceId = servletRequest.getParameter("serviceId");
        System.out.println(serviceId);
        String customerName = servletRequest.getParameter("customerName");
        System.out.println(customerName);
        String vehicleType = servletRequest.getParameter("vehicleType");
        System.out.println(vehicleType);
        String washType = servletRequest.getParameter("vehicleType");
        System.out.println(washType);
        String waterUsage = servletRequest.getParameter("waterUsage");
        System.out.println(waterUsage);
        String servicePrice = servletRequest.getParameter("servicePrice");
        System.out.println(servicePrice);
        String washDate = servletRequest.getParameter("washDate");
        System.out.println(washDate);
        String employeeName = servletRequest.getParameter("employeeName");
        System.out.println(employeeName);
        String paymentStatus = servletRequest.getParameter("paymentStatus");
        System.out.println(paymentStatus);

        HttpServletRequest request = (HttpServletRequest)servletRequest;
        String location  = request.getHeader("xworkz");
        System.out.println(location);
        String company = request.getHeader("water-wash-company");
        System.out.println(company);



        PrintWriter writer = servletResponse.getWriter();
        writer.println("Welcome to WaterWashServlet");
        writer.println("Data saved successfully");
    }
}
