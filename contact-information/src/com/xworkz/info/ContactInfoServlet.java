
package com.xworkz.info;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Paths;
import java.util.UUID;

@MultipartConfig
@WebServlet(urlPatterns = "/contact", loadOnStartup = 1)
public class ContactInfoServlet extends GenericServlet {

    public ContactInfoServlet() {
        System.out.println("Created ContactInfoServlet");
    }

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("Running inside service");

        servletResponse.setContentType("text/html");
        PrintWriter writer = servletResponse.getWriter();

        String firstName = servletRequest.getParameter("firstName");
        String lastName = servletRequest.getParameter("lastName");
        String email = servletRequest.getParameter("email");
        String mobile = servletRequest.getParameter("mobile");
        String comments = servletRequest.getParameter("comments");



        System.out.println(firstName);
        System.out.println(lastName);
        System.out.println(email);
        System.out.println(mobile);
        System.out.println(comments);

        HttpServletRequest request =
                (HttpServletRequest) servletRequest;

        Part filePart = request.getPart("file");

        String fileName = Paths.get(filePart.getSubmittedFileName())
                .getFileName().toString();

        String extension = fileName.substring(fileName.lastIndexOf("."))
                .toLowerCase();

        if (!extension.matches("\\.(jpg|jpeg|txt|pdf|docx)")) {
            writer.println("<h2>Invalid file format</h2>");
            return;
        }

        String uploadPath = "D:\\uploads";

        File uploadFolder = new File(uploadPath);

        if (!uploadFolder.exists()) {
            uploadFolder.mkdirs();
        }

        String uniqueFileName = UUID.randomUUID() + extension;

        String filePath = uploadPath + File.separator + uniqueFileName;

        filePart.write(filePath);

        System.out.println("File saved at: " + filePath);

        // Bootstrap response
        writer.println("<!DOCTYPE html>");
        writer.println("<html>");
        writer.println("<head>");
        writer.println("<title>Contact Information</title>");
        writer.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");
        writer.println("</head>");

        writer.println("<body class='bg-light'>");
        writer.println("<div class='container mt-5'>");
        writer.println("<div class='card shadow mx-auto' style='max-width:600px;'>");

        writer.println("<div class='card-header bg-success text-white text-center'>");
        writer.println("<h3>Contact Information Saved Successfully</h3>");
        writer.println("</div>");

        writer.println("<div class='card-body'>");

        writer.println("<p><b>First Name:</b> " + firstName + "</p>");
        writer.println("<p><b>Last Name:</b> " + lastName + "</p>");
        writer.println("<p><b>Email:</b> " + email + "</p>");
        writer.println("<p><b>Mobile:</b> " + mobile + "</p>");
        writer.println("<p><b>Comments:</b> " + comments + "</p>");
        writer.println("<p><b>Uploaded File:</b> " + fileName + "</p>");

        writer.println("<p class='text-success'>File saved successfully in D:\\uploads</p>");

        writer.println("<a href='contacts.html' class='btn btn-primary'>Back to Form</a>");
        writer.println("<a href='index.html' class='btn btn-secondary ms-2'>Home</a>");

        writer.println("</div>");
        writer.println("</div>");
        writer.println("</div>");
        writer.println("</body>");
        writer.println("</html>");
    }
}
