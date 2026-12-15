package com.xworkz.project;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/cosmetics",loadOnStartup = 1)

public class CosmeticsServlet extends GenericServlet {

    public CosmeticsServlet(){
        System.out.println("Created cosmeticsServlet");

    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running inside cosmeticsServlet");


//        HttpServletRequest request = (HttpServletRequest)servletRequest;

        String productName = servletRequest.getParameter("productName");
        String brandName = servletRequest.getParameter("brandName");
        String category = servletRequest.getParameter("category");
        String skinType  = servletRequest.getParameter("skinType");
        String shade = servletRequest.getParameter("shade");
        int quantity = Integer.parseInt(servletRequest.getParameter("quantity"));
        double price = Double.parseDouble(servletRequest.getParameter("price"));
        double discount = Double.parseDouble(servletRequest.getParameter("discount"));
        int weight = Integer.parseInt(servletRequest.getParameter("weight"));
        int expiryYear = Integer.parseInt(servletRequest.getParameter("expiryYear"));
        int manufacturedYear = Integer.parseInt(servletRequest.getParameter("manufacturedYear"));
        boolean isWaterproof = Boolean.parseBoolean(servletRequest.getParameter("isWaterproof"));
        boolean isOrganic = Boolean.parseBoolean(servletRequest.getParameter("isOrganic"));
        double rating =  Double.parseDouble(servletRequest.getParameter("rating"));
        String country = servletRequest.getParameter("country");


        System.out.println("productName:" + productName + "\n " +
                "brandName:" + brandName + "\n " +
                "category:" + category + " \n" +
                "skinType:" + skinType + "\n " +
                "shade:" + shade + " \n" +
                "quantity:" + quantity + "\n " +
                "price:" + price + " \n" +
                "discount:" + discount + " \n" +
                "weight:" + weight + " \n" +
                "expiryYear:" + expiryYear + " \n" +
                "manufacturedYear:" + manufacturedYear + "\n " +
                "isWaterproof:" + isWaterproof + " \n" +
                "isOrganic:" + isOrganic + "\n " +
                "rating:" + rating + " \n" +
                "country:" + country);


        PrintWriter writer = servletResponse.getWriter();
        writer.println("CosmeticsServlet saved successfully");
        if(quantity>0){
            writer.println("Valid quantity");
        }else
            writer.println("please enter the valid quantity");

        if(price>0){
            writer.println("valid price");
        }else
            writer.println("enter the valid price");

        if(discount>0){
            writer.println("valid discount");
        }else
            writer.println("Enter the valid discount");

        if(weight<0){
            writer.println("Invalid weight");
        }else
            writer.println("valid weight");

        if(expiryYear>0){
            writer.println("valid year");
        }else
            writer.println("Invalid year");
    }


}
