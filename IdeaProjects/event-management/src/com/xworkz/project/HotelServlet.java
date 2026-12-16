package com.xworkz.project;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns =  "/hotel",loadOnStartup = 1)

public class HotelServlet extends GenericServlet {

    public HotelServlet(){
        System.out.println("created hotelServlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("running inside hotelServlet");

        String hotelName = servletRequest.getParameter("hotelName");
        String ownerName = servletRequest.getParameter("ownerName");
        String location = servletRequest.getParameter("location");
        String hotelType = servletRequest.getParameter("hotelType");
        String roomType = servletRequest.getParameter("roomType");
        int roomNumber = Integer.parseInt(servletRequest.getParameter("roomNumber"));
        int totalRooms  = Integer.parseInt(servletRequest.getParameter("totalRooms"));
        int availableRooms = Integer.parseInt(servletRequest.getParameter("availableRooms"));
        double pricePerDay = Double.parseDouble(servletRequest.getParameter("pricePerDay"));
        double rating =  Double.parseDouble(servletRequest.getParameter("rating"));
        int numberOfFloors = Integer.parseInt(servletRequest.getParameter("numberOfFloors"));
        long contactNumber = Long.parseLong(servletRequest.getParameter("contactNumber"));
        String email = servletRequest.getParameter("email");
        String checkInTime = servletRequest.getParameter("checkInTime");
        String checkOutTime = servletRequest.getParameter("checkOutTime");
        boolean isACAvailable = Boolean.parseBoolean(servletRequest.getParameter("isACAvailable"));
        boolean isWifiAvailable = Boolean.parseBoolean(servletRequest.getParameter("isWifiAvailable"));
        boolean isParkingAvailable = Boolean.parseBoolean(servletRequest.getParameter("isParkingAvailable"));
        boolean isSwimmingAvailable = Boolean.parseBoolean(servletRequest.getParameter("isSwimmingAvailable"));
        boolean isRestaurantAvailable = Boolean.parseBoolean(servletRequest.getParameter("isRestaurantAvailable"));
        int establishedYear = Integer.parseInt(servletRequest.getParameter("establishedYear"));
        String gstNumber = servletRequest.getParameter("gstNumber");
        String country  = servletRequest.getParameter("country");
        double breakfastPrice = Double.parseDouble(servletRequest.getParameter("breakfastPrice"));
        int customerCount = Integer.parseInt(servletRequest.getParameter("customerCount"));


        System.out.println("hotelName:" + hotelName + "\n" +
                "ownerName:" + ownerName + "\n" +
                "location:" + location + "\n" +
                "hotelType:" + hotelType + "\n" +
                "roomType:" + roomType + "\n" +
                "roomNumber:" + roomNumber + "\n" +
                "totalRooms:" + totalRooms + "\n" +
                "availableRooms:" + availableRooms + "\n" +
                "pricePerDay:" + pricePerDay + "\n" +
                "rating:" + rating + "\n" +
                "numberOfFloors:" + numberOfFloors + "\n" +
                "contactNumber:" + contactNumber + "\n" +
                "email:" + email + "\n" +
                "checkInTime:" + checkInTime + "\n" +
                "checkOutTime:" + checkOutTime + "\n" +
                "isACAvailable:" + isACAvailable + "\n" +
                "isWifiAvailable:" + isWifiAvailable + "\n" +
                "isParkingAvailable:" + isParkingAvailable + "\n" +
                "isSwimmingAvailable:" + isSwimmingAvailable + "\n" +
                "isRestaurantAvailable:" + isRestaurantAvailable + "\n" +
                "establishedYear:" + establishedYear + "\n" +
                "gstNumber:" + gstNumber + "\n" +
                "country:" + country + "\n" +
                "breakfastPrice:" + breakfastPrice + "\n" +
                "customerCount:" + customerCount);


        PrintWriter writer = servletResponse.getWriter();
        writer.println("Hotelservlet saved successfully");
    }


}
