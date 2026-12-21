
package com.xworkz.info;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/user", loadOnStartup = 1)
public class UserRegistrationServlet extends GenericServlet {

    public UserRegistrationServlet() {
        System.out.println("Created UserRegistrationServlet");
    }

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("Running inside service");

        String userName = servletRequest.getParameter("userName");
        System.out.println(userName);

        String fullName = servletRequest.getParameter("fullName");
        System.out.println(fullName);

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

        String password = servletRequest.getParameter("password");
        System.out.println(password);

        String confirmPassword = servletRequest.getParameter("confirmPassword");
        System.out.println(confirmPassword);

        String address = servletRequest.getParameter("address");
        System.out.println(address);

        String city = servletRequest.getParameter("city");
        System.out.println(city);

        String state = servletRequest.getParameter("state");
        System.out.println(state);

        String pincode = servletRequest.getParameter("pincode");
        System.out.println(pincode);

        String securityQuestion = servletRequest.getParameter("securityQuestion");
        System.out.println(securityQuestion);

        String securityAnswer = servletRequest.getParameter("securityAnswer");
        System.out.println(securityAnswer);

        servletResponse.setContentType("text/html");

        PrintWriter writer = servletResponse.getWriter();

        writer.println("<html>");
        writer.println("<body>");
        writer.println("<h2>User Registration Successful</h2>");
        writer.println("</body>");
        writer.println("</html>");
    }
}
