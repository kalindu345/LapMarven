/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.CPU;
import hibernate.HibernateUtil;
import hibernate.Storage;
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
@WebServlet(name = "StorageRegister", urlPatterns = {"/StorageRegister"})
public class StorageRegister extends HttpServlet {

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       Gson gson = new Gson();
        JsonObject storageObject = gson.fromJson(request.getReader(), JsonObject.class);
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);
        
        String storage_type = storageObject.get("storage_type").getAsString();
         if (storage_type.isEmpty()) {
            responseObject.addProperty("message", "Storage type cannot be empty");
        } else {
            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session s = sf.openSession();
            Criteria c = s.createCriteria(Storage.class);
            c.add(Restrictions.eq("name", storage_type));

            if (c.list().isEmpty()) {
               Storage storage = new Storage();
                storage.setName(storage_type);
                s.save(storage);
                s.beginTransaction().commit();
                s.close();
                responseObject.addProperty("status", true);
            } else {
                responseObject.addProperty("message", "Storage type already exists");
            }
        }
         String responseText = gson.toJson(responseObject);
        response.setContentType("application/json");
        response.getWriter().write(responseText);
    }

}
