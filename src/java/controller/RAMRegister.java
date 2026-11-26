/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.CPU;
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
@WebServlet(name = "RAMRegister", urlPatterns = {"/RAMRegister"})
public class RAMRegister extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Gson gson = new Gson();
        JsonObject ramObject = gson.fromJson(request.getReader(), JsonObject.class);
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);

        String ram_storage = ramObject.get("ram_storage").getAsString();
        if (ram_storage.isEmpty()) {
            responseObject.addProperty("message", "Storage of RAM cannot be empty");
        } else {
            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session s = sf.openSession();
            Criteria c = s.createCriteria(Ram.class);
            c.add(Restrictions.eq("name", ram_storage));

            if (c.list().isEmpty()) {
                Ram ram = new Ram();
                ram.setName(ram_storage);
                s.save(ram);
                s.beginTransaction().commit();
                s.close();
                responseObject.addProperty("status", true);
            } else {
                responseObject.addProperty("message", "Storage of RAM already exists");
            }
        }
        String responseText = gson.toJson(responseObject);
        response.setContentType("application/json");
        response.getWriter().write(responseText);
    }

}
