/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package za.ac.tut.web;

import java.io.IOException;
import java.io.PrintWriter;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import za.ac.tut.ejb.bl.AcountFacadeLocal;
import za.ac.tut.entities.Acount;

/**
 *
 * @author Lenovo
 */
public class FindAccountHolderServlet extends HttpServlet {
@EJB AcountFacadeLocal fl;

   
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String name = (String)request.getParameter("name");
        String surname = (String)request.getParameter("surname");
        
        Acount ac = fl.findAccountByName(name, surname);
        request.setAttribute("ac", ac);
        
        RequestDispatcher dp = request.getRequestDispatcher("find_account_holder_outcome.jsp");
        dp.forward(request, response);
    }
    

}
