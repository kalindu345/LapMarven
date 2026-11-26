/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import hibernate.City;
import hibernate.HibernateUtil;
import hibernate.User;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

/**
 *
 * @author Kalindu Senarathne
 */
@WebServlet(name = "ViewUsers", urlPatterns = {"/ViewUsers"})
public class ViewUsers extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        SessionFactory sf=HibernateUtil.getSessionFactory();
      Session s=sf.openSession();
      Criteria c=s.createCriteria(User.class);
      List<User>userList=c.list();
      
      
        for(User user:userList){
            
            user.setVerification(null);
            
        }
      Gson gson=new Gson();
      String toJson=gson.toJson(userList);
      response.setContentType("application/json");
      response.getWriter().write(toJson);
      s.close();
    }

}
