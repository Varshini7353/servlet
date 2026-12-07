package com.xworkz.pros.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/register",loadOnStartup = 1)

public class UserRegistrationServlet extends GenericServlet {

    public UserRegistrationServlet(){
        System.out.println("created userRegistrationServlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("running inside service");
    }
}
