package com.xworkz.project;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

@WebServlet("/download-zip")
public class DownloadZipServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        File folder = new File("C:\\Users\\acer\\Downloads\\task2");
        File[] files = folder.listFiles();

        if (files == null || files.length == 0) {
            System.out.println("Validation Failed: No files found in task2.");
            resp.setContentType("text/plain");
            resp.getWriter().println("Error: No files found to zip.");
            return;
        }

        resp.setContentType("application/zip");
        resp.setHeader("Content-Disposition", "attachment; filename=\"task2_files.zip\"");

        ZipOutputStream zos = new ZipOutputStream(resp.getOutputStream());

        for (File file : files) {
            if (file.isFile()) {
                ZipEntry zipEntry = new ZipEntry(file.getName());
                zos.putNextEntry(zipEntry);

                FileInputStream fis = new FileInputStream(file);
                int data;
                while ((data = fis.read()) != -1) {
                    zos.write(data);
                }

                fis.close();
                zos.closeEntry();
                System.out.println("Added to ZIP: " + file.getName());
            }
        }

        zos.finish();
        zos.close();
        System.out.println("ZIP file sent successfully!");
    }
}
