package com.xworkz.collections;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/car",loadOnStartup = 1)

public class CarSparePartServlet extends GenericServlet {

    public CarSparePartServlet(){
        System.out.println("created CarSparePartServlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running inside service....");

        String partId = servletRequest.getParameter("partId");
        System.out.println(partId);
        String partName = servletRequest.getParameter("partName");
        System.out.println(partName);
        String partCategory = servletRequest.getParameter("partCategory");
        System.out.println(partCategory);
        String carBrand = servletRequest.getParameter("carBrand");
        System.out.println(carBrand);
        String carModel = servletRequest.getParameter("carModel");
        System.out.println(carModel);
        String partPrice = servletRequest.getParameter("partPrice");
        System.out.println(partPrice);
        String partQuantity = servletRequest.getParameter("partQuantity");
        System.out.println(partQuantity);
        String manufacturerName = servletRequest.getParameter("manufacturerName");
        System.out.println(manufacturerName);
        String partWarranty = servletRequest.getParameter("partWarranty");
        System.out.println(partWarranty);
        String partAvailability = servletRequest.getParameter("partAvailability");
        System.out.println(partAvailability);

        HttpServletRequest request = (HttpServletRequest)servletRequest;
        String location = request.getHeader("xworkz");
        System.out.println(location);
        String company = request.getHeader("spare-part-company");
        System.out.println(company);


        PrintWriter writer = servletResponse.getWriter();
        writer.println("Welcome to CarSparePart");
        writer.println("Data saved successfully");
    }
}
