package com.xworkz.collections;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/stadium",loadOnStartup = 1)

public class StadiumServlet extends GenericServlet {

    public StadiumServlet(){
        System.out.println("created stadiumServlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Running inside service");

        String stadiumName = servletRequest.getParameter("stadiumName");
        System.out.println(stadiumName);
        String stadiumLocation = servletRequest.getParameter("stadiumLocation");
        System.out.println(stadiumLocation);
        String stadiumCapacity = servletRequest.getParameter("stadiumCapacity");
        System.out.println(stadiumCapacity);
        String matchName = servletRequest.getParameter("matchName");
        System.out.println(matchName);
        String teamName = servletRequest.getParameter("teamName");
        System.out.println(teamName);
        String ticketPrice = servletRequest.getParameter("ticketPrice");
        System.out.println(ticketPrice);
        String playerName = servletRequest.getParameter("playerName");
        System.out.println(playerName);
        String stadiumType = servletRequest.getParameter("stadiumType");
        System.out.println(stadiumType);
        String matchDate = servletRequest.getParameter("matchDate");
        System.out.println(matchDate);
        String totalGates = servletRequest.getParameter("totalGates");
        System.out.println(totalGates);


        HttpServletRequest request = (HttpServletRequest)servletRequest;
        String location = request.getHeader("xworkz");
        System.out.println(location);
        String stadiumOwner = request.getHeader("stadiumOwner");
        System.out.println(stadiumOwner);


        PrintWriter writer = servletResponse.getWriter();
        writer.println("Welcome to stadium");
        writer.println("data saved successfully");
    }
}
