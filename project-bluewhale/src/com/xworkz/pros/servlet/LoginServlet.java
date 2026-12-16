package com.xworkz.pros.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.lang.reflect.GenericArrayType;

@WebServlet(urlPatterns = "/login",loadOnStartup = 1)

public class LoginServlet extends GenericServlet {

    public LoginServlet(){
        System.out.println("Created loginservlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running inside Loginservice");

    }
}
