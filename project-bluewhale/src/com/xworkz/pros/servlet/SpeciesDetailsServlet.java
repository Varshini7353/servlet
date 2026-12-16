package com.xworkz.pros.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/species",loadOnStartup = 1)

public class SpeciesDetailsServlet extends GenericServlet {

    public SpeciesDetailsServlet(){
        System.out.println("created SpeciesDetailsServlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running inside  SpeciesDetailsServlet");
    }
}
