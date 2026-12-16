package com.xworkz.collections;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/paint",loadOnStartup = 1)

public class PaintServlet extends GenericServlet {

    public PaintServlet(){
        System.out.println("created paintServlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running inside service....");

        String paintBrand = servletRequest.getParameter("paintBrand");
        System.out.println(paintBrand);
        String paintName = servletRequest.getParameter("paintName");
        System.out.println(paintName);
        String paintPrice = servletRequest.getParameter("paintPrice");
        System.out.println(paintPrice);
        String paintColor = servletRequest.getParameter("paintColor");
        System.out.println(paintColor);
        String paintType = servletRequest.getParameter("paintType");
        System.out.println(paintType);
        String paintQuantity = servletRequest.getParameter("paintQuantity");
        System.out.println(paintQuantity);
        String paintFinish = servletRequest.getParameter("paintFinish");
        System.out.println(paintFinish);
        String manufactureName = servletRequest.getParameter("manufactureName");
        System.out.println(manufactureName);
        String expiryDate = servletRequest.getParameter("expiryDate");
        System.out.println(expiryDate);


        HttpServletRequest request = (HttpServletRequest)servletRequest;
        String location = request.getHeader("xworkz");
        System.out.println(location);
        String companyName = request.getHeader("paintCompany");
        System.out.println(companyName);


        PrintWriter writer = servletResponse.getWriter();
        writer.println("Welcome to PaintServlet");
        writer.println("Data saved successfully");
    }
}
