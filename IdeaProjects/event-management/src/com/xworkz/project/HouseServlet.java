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

import static java.lang.System.out;

@WebServlet("/house")
@MultipartConfig(maxFileSize = 500*1024)//50kb limit

public class HouseServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        resp.setContentType("text/plain");//meaning file must be text/plain
        PrintWriter out = resp.getWriter();//send the response to postman

        //read 5 text fields
        String ownerName = req.getParameter("ownerName");
        String houseNumber = req.getParameter("houseNumber");
        String area = req.getParameter("area");
        String city = req.getParameter("city");
        int rent = Integer.parseInt(req.getParameter("rent"));

        //get the uploaded file
        Part filePart = req.getPart("file");
        if (filePart == null || filePart.getSize() == 0) {
            out.println("Error:Please upload a file");
            return;
        }

        //validate the file size
        if (filePart.getSize() > 500 * 1024) {
            out.println("Error:File size exceeds");
            return;
        }

        //validate the filename
        String fileName = filePart.getSubmittedFileName();
        if (fileName == null || !fileName.toLowerCase().endsWith("jpg")) {
            out.println("Error:Only jpg files are allowed ");
            return;
        }

        //save file and print details to postman
        filePart.write("C:\\Users\\acer\\Downloads\\task2"+fileName);
        out.println("House details saved successfully");
        out.println("OwnerName:"+ownerName +"\n" +
                "HouseNumber:"+ houseNumber+" \n"+
                "Area:"+ area + "\n"+
                "City:"+city+ "\n"+
                "Rent :"+rent);
        out.println("Saved file:"+fileName);

    }


}
