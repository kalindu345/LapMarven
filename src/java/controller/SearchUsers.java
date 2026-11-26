/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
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
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author Kalindu Senarathne
 */
@WebServlet(name = "SearchUsers", urlPatterns = {"/SearchUsers"})
public class SearchUsers extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Gson gson = new Gson();
        JsonObject responseObject = new JsonObject();

        responseObject.addProperty("status", false);
        JsonObject requestJsonObject = gson.fromJson(request.getReader(), JsonObject.class);

        if (requestJsonObject.has("searchInput")) {
            String searchInput = requestJsonObject.get("searchInput").getAsString();
            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session s = sf.openSession();
            Criteria c1 = s.createCriteria(User.class);
            c1.add(Restrictions.ilike("first_name", "%" + searchInput + "%"));
            List<User> userList = c1.list();
            responseObject.add("userList", gson.toJsonTree(userList));
            responseObject.addProperty("status", true);
            s.close();

        } else {
            responseObject.addProperty("message", "Please type a text to search");
        }

        response.setContentType("application/json");
        String toJson = gson.toJson(responseObject);
        response.getWriter().write(toJson);
    }

}
