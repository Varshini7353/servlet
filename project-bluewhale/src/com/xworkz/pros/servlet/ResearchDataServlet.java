package com.xworkz.pros.servlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/research",loadOnStartup = 1)

public class ResearchDataServlet extends GenericServlet {

    public ResearchDataServlet(){
        System.out.println("created ResearchDataServlet ");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("running inside ResearchDataServlet");
    }
}
