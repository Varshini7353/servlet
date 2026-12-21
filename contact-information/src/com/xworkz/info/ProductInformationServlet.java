
package com.xworkz.info;

import javax.servlet.GenericServlet;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/product", loadOnStartup = 1)
public class ProductInformationServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        String productName = request.getParameter("productName");
        String productCode = request.getParameter("productCode");
        String brand = request.getParameter("brand");
        String category = request.getParameter("category");
        String subCategory = request.getParameter("subCategory");
        String price = request.getParameter("price");
        String quantity = request.getParameter("quantity");
        String color = request.getParameter("color");
        String size = request.getParameter("size");
        String manufactureDate = request.getParameter("manufactureDate");
        String expiryDate = request.getParameter("expiryDate");
        String supplierName = request.getParameter("supplierName");
        String supplierEmail = request.getParameter("supplierEmail");
        String supplierMobile = request.getParameter("supplierMobile");
        String productDescription = request.getParameter("productDescription");

        System.out.println("Product Name: " + productName);
        System.out.println("Product Code: " + productCode);
        System.out.println("Brand: " + brand);
        System.out.println("Category: " + category);
        System.out.println("Sub Category: " + subCategory);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Color: " + color);
        System.out.println("Size: " + size);
        System.out.println("Manufacture Date: " + manufactureDate);
        System.out.println("Expiry Date: " + expiryDate);
        System.out.println("Supplier Name: " + supplierName);
        System.out.println("Supplier Email: " + supplierEmail);
        System.out.println("Supplier Mobile: " + supplierMobile);
        System.out.println("Product Description: " + productDescription);

        response.setContentType("text/html");
        PrintWriter writer = response.getWriter();

        writer.println("<html><body>");
        writer.println("<h2>Product Information Submitted Successfully</h2>");
        writer.println("<p>Product Name: " + productName + "</p>");
        writer.println("<p>Product Code: " + productCode + "</p>");
        writer.println("</body></html>");
    }
}
