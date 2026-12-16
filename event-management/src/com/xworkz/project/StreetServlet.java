package com.xworkz.project;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/street",loadOnStartup = 1)

public class StreetServlet extends GenericServlet {

    public StreetServlet(){
        System.out.println("created streetServlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {


        String streetName = servletRequest.getParameter("streetName");
        int  streetNumber = Integer.parseInt(servletRequest.getParameter("streetNumber"));
        String areaName = servletRequest.getParameter("areaName");
        int pinCode  = Integer.parseInt(servletRequest.getParameter("pinCode"));
        boolean isOneWay = Boolean.parseBoolean(servletRequest.getParameter("isOneWay"));

        System.out.println("StreetName:"+streetName +" \n"+
                "StreetNumber:"+streetNumber+"\n "+
                "AreaName:"+ areaName+ " \n"+
                "Pincode:"+pinCode+" \n"+
                "isOneWay:"+isOneWay);


        PrintWriter writer = servletResponse.getWriter();
        writer.println("Saved StreetServlet");
    }


}
