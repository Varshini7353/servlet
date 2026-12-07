package com.xworkz.plumber.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

//create instance
@WebServlet(urlPatterns = "/plumber",loadOnStartup = 1)

public class PlumberServlet extends GenericServlet {

    public PlumberServlet(){
        System.out.println("Created PlumberServlet");
    }


    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running inside plumberService");
    }
}
