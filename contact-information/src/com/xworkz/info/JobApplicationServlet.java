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
import java.util.UUID;

@MultipartConfig
@WebServlet(urlPatterns = "/job", loadOnStartup = 1)
public class JobApplicationServlet extends GenericServlet {

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        HttpServletRequest request = (HttpServletRequest) servletRequest;

        String applicantName = request.getParameter("applicantName");
        String email = request.getParameter("email");
        String mobileNumber = request.getParameter("mobileNumber");
        String dateOfBirth = request.getParameter("dateOfBirth");
        String gender = request.getParameter("gender");
        String qualification = request.getParameter("qualification");
        String jobRole = request.getParameter("jobRole");
        String experience = request.getParameter("experience");
        String address = request.getParameter("address");

        System.out.println("Applicant Name: " + applicantName);
        System.out.println("Email: " + email);
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Date of Birth: " + dateOfBirth);
        System.out.println("Gender: " + gender);
        System.out.println("Qualification: " + qualification);
        System.out.println("Job Role: " + jobRole);
        System.out.println("Experience: " + experience);
        System.out.println("Address: " + address);

        Part filePart = request.getPart("file");

        String fileName = filePart.getSubmittedFileName();

        servletResponse.setContentType("text/html");
        PrintWriter writer = servletResponse.getWriter();

        if (fileName == null || fileName.isEmpty()
                || !(fileName.toLowerCase().endsWith(".jpg")
                || fileName.toLowerCase().endsWith(".jpeg")
                || fileName.toLowerCase().endsWith(".txt")
                || fileName.toLowerCase().endsWith(".pdf")
                || fileName.toLowerCase().endsWith(".docx"))) {

            writer.println("<h2>Invalid file! Upload JPEG, TXT, PDF or DOCX only.</h2>");
            return;
        }

        String uploadPath = "D:\\uploads";

        File uploadFolder = new File(uploadPath);

        if (!uploadFolder.exists()) {
            uploadFolder.mkdirs();
        }

        String extension = fileName.substring(fileName.lastIndexOf("."));

        String uniqueFileName = UUID.randomUUID() + extension;

        String filePath = uploadPath + File.separator + uniqueFileName;

        filePart.write(filePath);

        System.out.println("Uploaded File: " + fileName);
        System.out.println("Saved Location: " + filePath);

        writer.println("<html>");
        writer.println("<head>");
        writer.println("<title>Job Application Status</title>");
        writer.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");
        writer.println("</head>");

        writer.println("<body class='bg-light'>");
        writer.println("<div class='container mt-5'>");
        writer.println("<div class='card shadow p-4'>");

        writer.println("<h2 class='text-success text-center'>Job Application Submitted Successfully!</h2>");

        writer.println("<hr>");
        writer.println("<p><b>Applicant Name:</b> " + applicantName + "</p>");
        writer.println("<p><b>Email:</b> " + email + "</p>");
        writer.println("<p><b>Mobile Number:</b> " + mobileNumber + "</p>");
        writer.println("<p><b>Job Role:</b> " + jobRole + "</p>");
        writer.println("<p><b>Qualification:</b> " + qualification + "</p>");
        writer.println("<p><b>Experience:</b> " + experience + "</p>");
        writer.println("<p><b>Uploaded File:</b> " + fileName + "</p>");
        writer.println("<p><b>Saved Location:</b> " + uploadPath + "</p>");

        writer.println("<a href='job-application.html' class='btn btn-primary'>Back to Application</a>");
        writer.println("<a href='index.html' class='btn btn-secondary ms-2'>Home</a>");

        writer.println("</div>");
        writer.println("</div>");
        writer.println("</body>");
        writer.println("</html>");
    }
}