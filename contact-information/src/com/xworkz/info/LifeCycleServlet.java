
package com.xworkz.info;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebServlet(urlPatterns = "/cycle", loadOnStartup = 1)
public class LifeCycleServlet implements Servlet {

    private ServletConfig servletConfig;

    private static final Logger logger =
            Logger.getLogger(LifeCycleServlet.class.getName());

    public LifeCycleServlet() {
        System.out.println("Created LifeCycleServlet");
    }

    @Override
    public void init(ServletConfig servletConfig) throws ServletException {
        this.servletConfig = servletConfig;
        System.out.println("Running inside init");
    }

    @Override
    public ServletConfig getServletConfig() {
        return servletConfig;
    }

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        System.out.println("Service method called");

        try {
            throw new Exception("Testing ConsoleHandler");

        } catch (Exception exception) {
            logger.log(Level.SEVERE, "Exception occurred", exception);
            exception.printStackTrace();
        }

        PrintWriter writer = response.getWriter();
        writer.println("Servlet is running successfully");
    }
    @Override
    public String getServletInfo() {
        return "Servlet life cycle";
    }

    @Override
    public void destroy() {
        System.out.println("Running inside destroy");
    }
}
