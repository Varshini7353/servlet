
package com.xworkz.info;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/customer", loadOnStartup = 1)
public class CustomerRegistrationServlet extends GenericServlet {

    public CustomerRegistrationServlet() {
        System.out.println("Created CustomerRegistrationServlet");
    }

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("Running inside service");

        String customerName = servletRequest.getParameter("customerName");
        System.out.println(customerName);

        String dateOfBirth = servletRequest.getParameter("dateOfBirth");
        System.out.println(dateOfBirth);

        String gender = servletRequest.getParameter("gender");
        System.out.println(gender);

        String email = servletRequest.getParameter("email");
        System.out.println(email);

        String mobileNumber = servletRequest.getParameter("mobileNumber");
        System.out.println(mobileNumber);

        String alternateMobileNumber = servletRequest.getParameter("alternateMobileNumber");
        System.out.println(alternateMobileNumber);

        String address = servletRequest.getParameter("address");
        System.out.println(address);

        String city = servletRequest.getParameter("city");
        System.out.println(city);

        String state = servletRequest.getParameter("state");
        System.out.println(state);

        String pincode = servletRequest.getParameter("pincode");
        System.out.println(pincode);

        String customerType = servletRequest.getParameter("customerType");
        System.out.println(customerType);

        String occupation = servletRequest.getParameter("occupation");
        System.out.println(occupation);

        String companyName = servletRequest.getParameter("companyName");
        System.out.println(companyName);

        String preferredContactMethod = servletRequest.getParameter("preferredContactMethod");
        System.out.println(preferredContactMethod);

        String comments = servletRequest.getParameter("comments");
        System.out.println(comments);

        servletResponse.setContentType("text/html");

        PrintWriter writer = servletResponse.getWriter();

        writer.println("<html>");
        writer.println("<body>");
        writer.println("<h2>Customer Registration Successful</h2>");
        writer.println("</body>");
        writer.println("</html>");
    }
}