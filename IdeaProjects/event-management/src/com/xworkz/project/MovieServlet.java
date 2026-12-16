package com.xworkz.project;

import javax.servlet.annotation.WebServlet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.http.HttpRequest;

@WebServlet(urlPatterns = "/movie" ,loadOnStartup = 1)

public class MovieServlet extends GenericServlet {

    public MovieServlet(){
        System.out.println("Created movieServlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("running inside servlet");


        String movieName  = servletRequest.getParameter("movieName");
        System.out.println(movieName);
        String directorName =servletRequest.getParameter("directorName");
        System.out.println(directorName);
        String heroName =  servletRequest.getParameter("heroName");
        System.out.println(heroName);
        String heroineName = servletRequest.getParameter("heroineName");
        System.out.println(heroineName);
        String language = servletRequest.getParameter("language");
        System.out.println(language);
        int releaseYear = Integer.parseInt(servletRequest.getParameter("releaseYear"));
        System.out.println(releaseYear);
        double ratings= Double.parseDouble(servletRequest.getParameter("ratings"));
        System.out.println(ratings);


        PrintWriter writer = servletResponse.getWriter();
        writer.println("MovieServlet saved successfully");





    }


}
