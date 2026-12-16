package com.xworkz.project;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;

@WebServlet("/read-file")
public class ReadFileServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String fileName = req.getParameter("fileName");
        if (fileName == null || fileName.isEmpty()) {
            fileName = "house.jpg";
        }

        File file = new File("C:\\Users\\acer\\Downloads\\assignment_uploads\\" + fileName);
        if (!file.exists()) {
            resp.setContentType("text/plain");
            resp.getWriter().println("Error: File not found -> " + fileName);
            return;
        }

        // 1. Set the exact image content type so Postman renders the picture
        if (fileName.toLowerCase().endsWith(".png")) {
            resp.setContentType("image/png");
        } else {
            resp.setContentType("image/jpeg");
        }

        // 2. Read the image bytes and send them in the response
        FileInputStream fis = new FileInputStream(file);
        OutputStream out = resp.getOutputStream();

        int data;
        while ((data = fis.read()) != -1) {
            out.write(data);
        }

        fis.close();
        out.flush();
    }
}
