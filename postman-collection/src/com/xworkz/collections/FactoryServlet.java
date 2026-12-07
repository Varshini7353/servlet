package com.xworkz.collections;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/factory",loadOnStartup = 1)

public class FactoryServlet extends GenericServlet {

    public FactoryServlet(){
        System.out.println("Created factoryServlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running inside service");

        String factoryName = servletRequest.getParameter("factoryName");
        System.out.println(factoryName);
        String factoryLocation = servletRequest.getParameter("factoryLocation");
        System.out.println(factoryLocation);
        String factoryOwner = servletRequest.getParameter("factoryOwner");
        System.out.println(factoryOwner);
        String factoryType = servletRequest.getParameter("factoryType");
        System.out.println(factoryType);
        String employeeCount = servletRequest.getParameter("employeeCount");
        System.out.println(employeeCount);
        String factoryArea = servletRequest.getParameter("factoryArea");
        System.out.println(factoryArea);
        String productName =  servletRequest.getParameter("productName");
        System.out.println(productName);
        String productionCapacity = servletRequest.getParameter("productionCapacity");
        System.out.println(productionCapacity);
        String establishmentYear = servletRequest.getParameter("establishmentYear");
        System.out.println(establishmentYear);;
        String factoryLicense = servletRequest.getParameter("factoryLicense");
        System.out.println(factoryLicense);


        HttpServletRequest request = (HttpServletRequest)servletRequest;
        String location = request.getHeader("xworkz");
        System.out.println(location);
        String company = request.getHeader("factoryCompany");
        System.out.println(company);


        PrintWriter writer = servletResponse.getWriter();
        writer.println("Welcome to factory");
        writer.println("data saved successfully");
    }
}
