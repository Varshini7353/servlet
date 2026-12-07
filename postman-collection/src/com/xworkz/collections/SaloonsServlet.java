package com.xworkz.collections;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/saloon",loadOnStartup = 1)

public class SaloonsServlet extends GenericServlet{

    public SaloonsServlet() {
        System.out.println("Created saloon servlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running inside service");

        String saloonName =  servletRequest.getParameter("saloonName");
        System.out.println(saloonName);
        String customerName = servletRequest.getParameter("customerName");
        System.out.println(customerName);
        String price = servletRequest.getParameter("price");
        System.out.println(price);
        String address = servletRequest.getParameter("address");
        System.out.println(address);
        String ownerName = servletRequest.getParameter("ownerName");
        System.out.println(ownerName);
        String haircutName = servletRequest.getParameter("haircutName");
        System.out.println(haircutName);
        String customerAge = servletRequest.getParameter("customerAge");
        System.out.println(customerAge);
        String customerEmail = servletRequest.getParameter("customerEmail");
        System.out.println(customerEmail);
        String customerMobileNo = servletRequest.getParameter("customerMobileNo");
        System.out.println(customerMobileNo);
        String serviceName = servletRequest.getParameter("serviceName");
        System.out.println(serviceName);




        HttpServletRequest request = (HttpServletRequest)servletRequest;
        String location = request.getHeader("xworkz");
        System.out.println(location);
        String location1 = request.getHeader("jspiders");
        System.out.println(location1);



        PrintWriter writer = servletResponse.getWriter();
        writer.println("Welcome to saloon");
        writer.println("Data saved successfully ");
    }
}

