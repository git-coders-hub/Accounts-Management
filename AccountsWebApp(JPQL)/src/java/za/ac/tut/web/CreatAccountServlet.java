/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package za.ac.tut.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import za.ac.tut.ejb.bl.AcountFacadeLocal;
import za.ac.tut.entities.AccountHolder;
import za.ac.tut.entities.Acount;

/**
 *
 * @author Lenovo
 */
public class CreatAccountServlet extends HttpServlet {
@EJB AcountFacadeLocal fl;
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
            Long id = Long.parseLong(request.getParameter("id"));
            String aType = (String)request.getParameter("aType");
            Double balance = Double.parseDouble(request.getParameter("balance"));
            String name = (String)request.getParameter("name");
            String surname = (String)request.getParameter("surname");
            String cell1 = (String)request.getParameter("cell1");
            String cell2 = (String)request.getParameter("cell2");
            
            Acount ac = createAccount(id,aType,balance,name,surname,cell1,cell2);
            fl.create(ac);
            
            RequestDispatcher dp = request.getRequestDispatcher("create_account_outcome.jsp");
            dp.forward(request, response);
            
            
    }

    private Acount createAccount(Long id, String aType, Double balance, String name, String surname, String cell1, String cell2) {
        Acount ac = new Acount();
        AccountHolder ah = new AccountHolder();
        
        List<String> cDetails = new ArrayList();
        cDetails.add("cell1");
        cDetails.add("cell2");
        
        ac.setId(id);
        ac.setType(aType);
        ac.setBalance(balance);
        ac.setCreationDate(new Date());
        ah.setName(name);
        ah.setSurname(surname);
        ac.setaHolder(ah);
        
        return ac;
    }

    

}
