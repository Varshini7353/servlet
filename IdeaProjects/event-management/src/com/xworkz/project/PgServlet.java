package com.xworkz.project;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Collection;

@WebServlet("/pg")
@MultipartConfig(maxRequestSize = 5*1024*1024)
public class PgServlet extends HttpServlet {


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        resp.setContentType("plane/text");
        PrintWriter out = resp.getWriter();

        String pgName = req.getParameter("pgName");
        String ownerName =req.getParameter("ownerName");
        long phone = Long.parseLong(req.getParameter("phone"));
        String address = req.getParameter("address");
        String city = req.getParameter("city");
        String sharingType = req.getParameter("sharingType");
        double rent = Double.parseDouble(req.getParameter("rent"));
        int depositAmount = Integer.parseInt(req.getParameter("depositAmount"));
        boolean foodIncluded = Boolean.parseBoolean(req.getParameter("foodIncluded"));
        boolean wifiAvailable = Boolean.parseBoolean("wifiAvailable");


        out.println("PgName:"+pgName +"\n"+
                "OwnerName:"+ ownerName +"\n"+
                "Phone :"+phone +"\n"+
                "Address:"+address +"\n"+
                "City:"+city +"\n"+
                "SharingType:"+sharingType +"\n"+
                "Rent :"+ rent +"\n"+
                "Deposit:"+ depositAmount +"\n"+
                "FoodIncluded:"+ foodIncluded +"\n"+
                "WifiAvailable :"+wifiAvailable );

        //get all parts
        Collection<Part> parts  = req.getParts();
        for(Part part : parts){
            String fileName  = part.getSubmittedFileName();

            if(fileName !=null && !fileName.isEmpty()){
                String lowerName = fileName.toLowerCase();


                if(!(lowerName.endsWith(".jpeg") || lowerName.endsWith(".jpg") || lowerName.endsWith(".png"))) {
                    out.println("Skipped valid file(only jpeg,jpg,and png files are allowed):" + fileName);
                    System.out.println("Skipped valid file(only jpeg,jpg,and png files are allowed):" + fileName);
                }

                part.write("C:\\Users\\acer\\Downloads\\assignment_uploads\\" + fileName);
                out.println("Saved file:"+fileName);
                System.out.println("Saved file:"+fileName);
                }
            }
        }



    }
