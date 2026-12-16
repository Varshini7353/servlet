package com.xworkz.pros.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/habitat",loadOnStartup = 1)

public class HabitatInfoServlet extends GenericServlet {

    public HabitatInfoServlet(){
        System.out.println("created HabitatInfoServlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("running inside HabitatInfoServlet");
    }
}
