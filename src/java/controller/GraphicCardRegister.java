/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.GraphicBrand;
import hibernate.HibernateUtil;
import hibernate.Ram;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author Kalindu Senarathne
 */
@WebServlet(name = "GraphicCardRegister", urlPatterns = {"/GraphicCardRegister"})
public class GraphicCardRegister extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Gson gson = new Gson();
        JsonObject graphicCardObject = gson.fromJson(request.getReader(), JsonObject.class);
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);
        
        String graphicCard = graphicCardObject.get("graphicCard").getAsString();
         if (graphicCard.isEmpty()) {
            responseObject.addProperty("message", "Type of the graphic Card cannot be empty");
        } else {
            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session s = sf.openSession();
            Criteria c = s.createCriteria(GraphicBrand.class);
            c.add(Restrictions.eq("name", graphicCard));

            if (c.list().isEmpty()) {
               GraphicBrand graphicBrand = new GraphicBrand();
                graphicBrand.setName(graphicCard);
                s.save(graphicBrand);
                s.beginTransaction().commit();
                s.close();
                responseObject.addProperty("status", true);
            } else {
                responseObject.addProperty("message", "Type of the graphic Card already exists");
            }
        }
         String responseText = gson.toJson(responseObject);
        response.setContentType("application/json");
        response.getWriter().write(responseText);
    }

}
