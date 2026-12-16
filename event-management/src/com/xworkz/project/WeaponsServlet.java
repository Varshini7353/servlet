package com.xworkz.project;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns =  "/weapons",loadOnStartup = 1)

public class WeaponsServlet extends GenericServlet {

    public WeaponsServlet(){
        System.out.println("created weaponsServlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("running inside Weapons servlet");

        String weaponName = servletRequest.getParameter("weaponName");
        String category = servletRequest.getParameter("category");
        String manufacturer = servletRequest.getParameter("manufacturer");
        String country = servletRequest.getParameter("country");
        String material = servletRequest.getParameter("material");
        int quantity = Integer.parseInt(servletRequest.getParameter("quantity"));
        double price = Double.parseDouble(servletRequest.getParameter("price"));
        double weight = Double.parseDouble(servletRequest.getParameter("weight"));
        boolean isAvailable = Boolean.parseBoolean(servletRequest.getParameter("isAvailable"));
        int manufacturingYear = Integer.parseInt(servletRequest.getParameter("manufacturingYear"));

        System.out.println("weaponName:" + weaponName + "\n" +
                "category:" + category + "\n" +
                "manufacturer:" + manufacturer + "\n" +
                "country:" + country + "\n" +
                "material:" + material + "\n" +
                "quantity:" + quantity + "\n" +
                "price:" + price + "\n" +
                "weight:" + weight + "\n" +
                "isAvailable:" + isAvailable + "\n" +
                "manufacturingYear:" + manufacturingYear);

        PrintWriter writer = servletResponse.getWriter();
        writer.println("WeaponsServlet saved successfully");
    }
}
