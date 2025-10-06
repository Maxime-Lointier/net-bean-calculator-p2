package com.maxime_calculatrice_etape_2;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "calculator", urlPatterns = {"/calculator"})
public class calculator extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet calculator</title>");
            out.println("</head>");
            out.println("<body>");

            out.println("<form action='http://localhost:8180/Maxime_calculatrice_etape_1/calculate' method='get'>");
            out.println("<label for='operande1'>Opérande 1: </label>");
            out.println("<input type='text' id='operande1' name='operande1'>");

            out.println("<label for='operande2'>Opérande 2: </label>");
            out.println("<input type='text' id='operande2' name='operande2'>");

            out.println("<label for='operations'>Opération: </label>");
            out.println("<select name='operation' id='operation'>");
            out.println("<option value='+'>+</option>");
            out.println("<option value='-'>-</option>");
            out.println("<option value='*'>*</option>");
            out.println("<option value='/'>/</option>");
            out.println("</select>");

            out.println("<input type='submit' name='submit' value='Calculer'>");
            out.println("</form>");

            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }
}
