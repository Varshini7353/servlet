package com.xworkz.pros.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/whale",loadOnStartup = 1)

public class WhaleDetailsServlet extends GenericServlet {

    public WhaleDetailsServlet(){
        System.out.println("WhaleDetailsServlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running inside WhaleDetailsServlet");
    }
}
