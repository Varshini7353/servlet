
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
@WebServlet(urlPatterns = "/employee", loadOnStartup = 1)
public class EmployeeRegistrationServlet extends GenericServlet {

    public EmployeeRegistrationServlet() {
        System.out.println("Created EmployeeRegistrationServlet");
    }

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("Running inside service");

        String employeeName = servletRequest.getParameter("employeeName");
        String employeeId = servletRequest.getParameter("employeeId");
        String dateOfBirth = servletRequest.getParameter("dateOfBirth");
        String gender = servletRequest.getParameter("gender");
        String email = servletRequest.getParameter("email");
        String mobileNumber = servletRequest.getParameter("mobileNumber");
        String department = servletRequest.getParameter("department");
        String designation = servletRequest.getParameter("designation");
        String joiningDate = servletRequest.getParameter("joiningDate");
        String experience = servletRequest.getParameter("experience");
        String salary = servletRequest.getParameter("salary");
        String address = servletRequest.getParameter("address");
        String city = servletRequest.getParameter("city");
        String state = servletRequest.getParameter("state");
        String pincode = servletRequest.getParameter("pincode");
        String employmentType = servletRequest.getParameter("employmentType");
        String qualification = servletRequest.getParameter("qualification");
        String emergencyContact = servletRequest.getParameter("emergencyContact");

        HttpServletRequest httpServletRequest =
                (HttpServletRequest) servletRequest;

        Part filePart = httpServletRequest.getPart("file");

        String fileName = filePart.getSubmittedFileName();

        servletResponse.setContentType("text/html");
        PrintWriter writer = servletResponse.getWriter();

        // Validate uploaded file
        if (fileName == null || fileName.isEmpty()
                || !(fileName.toLowerCase().endsWith(".jpg")
                || fileName.toLowerCase().endsWith(".jpeg")
                || fileName.toLowerCase().endsWith(".txt")
                || fileName.toLowerCase().endsWith(".pdf")
                || fileName.toLowerCase().endsWith(".docx"))) {

            writer.println("<h2>Invalid file! Upload JPEG, TXT, PDF or DOCX only.</h2>");
            return;
        }

        // Create upload folder
        String uploadPath = "D:\\uploads";

        File uploadFolder = new File(uploadPath);

        if (!uploadFolder.exists()) {
            uploadFolder.mkdirs();
        }

        // Generate unique file name
        String extension = fileName.substring(fileName.lastIndexOf("."));

        String uniqueFileName = UUID.randomUUID() + extension;

        // Save uploaded file
        String filePath = uploadPath + File.separator + uniqueFileName;

        filePart.write(filePath);

        System.out.println("File saved at: " + filePath);

        // Print employee details
        System.out.println(employeeName);
        System.out.println(employeeId);
        System.out.println(dateOfBirth);
        System.out.println(gender);
        System.out.println(email);
        System.out.println(mobileNumber);
        System.out.println(department);
        System.out.println(designation);
        System.out.println(joiningDate);
        System.out.println(experience);
        System.out.println(salary);
        System.out.println(address);
        System.out.println(city);
        System.out.println(state);
        System.out.println(pincode);
        System.out.println(employmentType);
        System.out.println(qualification);
        System.out.println(emergencyContact);
        System.out.println("Uploaded File: " + fileName);

        // Bootstrap Response
        writer.println("<!DOCTYPE html>");
        writer.println("<html lang='en'>");

        writer.println("<head>");
        writer.println("<meta charset='UTF-8'>");
        writer.println("<title>Employee Registration Success</title>");

        writer.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css' rel='stylesheet'>");

        writer.println("</head>");

        writer.println("<body class='bg-light'>");

        writer.println("<div class='container mt-5'>");
        writer.println("<div class='row justify-content-center'>");
        writer.println("<div class='col-md-7'>");

        writer.println("<div class='card shadow'>");

        writer.println("<div class='card-header bg-success text-white text-center'>");
        writer.println("<h3>Employee Registration Successful</h3>");
        writer.println("</div>");

        writer.println("<div class='card-body'>");

        writer.println("<p><b>Employee Name:</b> " + employeeName + "</p>");
        writer.println("<p><b>Employee ID:</b> " + employeeId + "</p>");
        writer.println("<p><b>Date of Birth:</b> " + dateOfBirth + "</p>");
        writer.println("<p><b>Gender:</b> " + gender + "</p>");
        writer.println("<p><b>Email:</b> " + email + "</p>");
        writer.println("<p><b>Mobile Number:</b> " + mobileNumber + "</p>");
        writer.println("<p><b>Department:</b> " + department + "</p>");
        writer.println("<p><b>Designation:</b> " + designation + "</p>");
        writer.println("<p><b>Joining Date:</b> " + joiningDate + "</p>");
        writer.println("<p><b>Experience:</b> " + experience + "</p>");
        writer.println("<p><b>Salary:</b> " + salary + "</p>");
        writer.println("<p><b>Address:</b> " + address + "</p>");
        writer.println("<p><b>City:</b> " + city + "</p>");
        writer.println("<p><b>State:</b> " + state + "</p>");
        writer.println("<p><b>Pincode:</b> " + pincode + "</p>");
        writer.println("<p><b>Employment Type:</b> " + employmentType + "</p>");
        writer.println("<p><b>Qualification:</b> " + qualification + "</p>");
        writer.println("<p><b>Emergency Contact:</b> " + emergencyContact + "</p>");
        writer.println("<p><b>Uploaded File:</b> " + fileName + "</p>");

        writer.println("<div class='alert alert-success'>");
        writer.println("File uploaded successfully to D:\\uploads");
        writer.println("</div>");

        writer.println("<div class='text-center'>");
        writer.println("<a href='employee.html' class='btn btn-primary'>Back to Form</a>");
        writer.println("<a href='index.html' class='btn btn-secondary ms-2'>Home</a>");
        writer.println("</div>");

        writer.println("</div>");
        writer.println("</div>");

        writer.println("</div>");
        writer.println("</div>");
        writer.println("</div>");

        writer.println("</body>");
        writer.println("</html>");
    }
}
