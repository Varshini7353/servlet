package com.xworkz.collections;

import javax.servlet.annotation.WebServlet;
import javax.servlet.annotation.WebServlet;
import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.SortedMap;

@WebServlet(urlPatterns = "/game",loadOnStartup = 1)

public class GameServlet extends GenericServlet {

    public GameServlet(){
        System.out.println("Created gameServlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("running inside service....");

        String gameName = servletRequest.getParameter("gameName");
        System.out.println(gameName);
        String gameType = servletRequest.getParameter("gameType");
        System.out.println(gameType);
        String gameCategory = servletRequest.getParameter("gameCategory");
        System.out.println(gameCategory);
        String gamePrize = servletRequest.getParameter("gamePrize");
        System.out.println(gamePrize);
        String playerName = servletRequest.getParameter("playerName");
        System.out.println(playerName);
        String playerAge = servletRequest.getParameter("playerAge");
        System.out.println(playerAge);
        String teamName = servletRequest.getParameter("teamName");
        System.out.println(teamName);
        String gameDuration = servletRequest.getParameter("gameDuration");
        System.out.println(gameDuration);
        String gameLocation = servletRequest.getParameter("gameLocation");
        System.out.println(gameLocation);
        String gameLevel = servletRequest.getParameter("gameLevel");
        System.out.println(gameLevel);


        HttpServletRequest request = (HttpServletRequest)servletRequest;
        String location = request.getHeader("location");
        System.out.println(location);
        String company = request.getHeader("company");
        System.out.println(company);


        PrintWriter writer = servletResponse.getWriter();
        writer.println("Welcome to cricket");
        writer.println("Data saved successfully");
    }
}
