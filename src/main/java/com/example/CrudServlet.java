package com.example;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.*;

public class CrudServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h2>CRUD Operations</h2>");
        out.println("<form method='post'>");
        out.println("Name: <input type='text' name='name'/>");
        out.println("<input type='submit' value='Submit'/>");
        out.println("</form>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h3>Data Received: " + name + "</h3>");
        out.println("<a href='crud'>Go Back</a>");
    }
}
