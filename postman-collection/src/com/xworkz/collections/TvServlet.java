package com.xworkz.collections;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/tv",loadOnStartup = 1)

public class TvServlet extends GenericServlet {

    public TvServlet(){
        System.out.println("created TvServlet");
    }


    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("running inside service");

        String tvBrand = servletRequest.getParameter("tvBrand");
        System.out.println(tvBrand);
        String tvModel = servletRequest.getParameter("tvModel");
        System.out.println(tvModel);
        String tvPrice = servletRequest.getParameter("tvPrice");
        System.out.println(tvPrice);
        String screenSize = servletRequest.getParameter("screenSize");
        System.out.println(screenSize);
        String resolution = servletRequest.getParameter("resolution");
        System.out.println(resolution);
        String tvColor = servletRequest.getParameter("tvColor");
        System.out.println(tvColor);
        String customerName =  servletRequest.getParameter("customerName");
        System.out.println(customerName);
        String customerAge = servletRequest.getParameter("customerAge");
        System.out.println(customerAge);
        String customerEmail = servletRequest.getParameter("customerEmail");
        System.out.println(customerEmail);
        String warrantyYears = servletRequest.getParameter("warrantyYears");
        System.out.println(warrantyYears);



        HttpServletRequest request = (HttpServletRequest)servletRequest;
        String location = request.getHeader("xworkz");
        System.out.println(location);
        String company = request.getHeader("samsung");
        System.out.println(company);


        PrintWriter writer = servletResponse.getWriter();
        writer.println("Welcome to tv showroom");
        writer.println(("Data saved successfully"));
    }
}
