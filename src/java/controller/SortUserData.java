/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.HibernateUtil;
import hibernate.Product;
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
import org.hibernate.criterion.Order;

/**
 *
 * @author Kalindu Senarathne
 */
@WebServlet(name = "SortUserData", urlPatterns = {"/SortUserData"})
public class SortUserData extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Gson gson = new Gson();
        JsonObject responseObject = new JsonObject();

        responseObject.addProperty("status", false);
        JsonObject requestJsonObject = gson.fromJson(request.getReader(), JsonObject.class);
        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session s = sf.openSession();

        if (requestJsonObject.has("sort_id")) {
            String sortValue = requestJsonObject.get("sort_id").getAsString();
            Criteria c1 = s.createCriteria(User.class);
            if (sortValue.equals("Sort By First name")) {
                c1.addOrder(Order.asc("first_name"));

            } else if (sortValue.equals("Sort by date")) {
                c1.addOrder(Order.desc("created_at"));
            }
            List<User> userList = c1.list();
            s.close();
            responseObject.add("userList", gson.toJsonTree(userList));

            responseObject.addProperty("status", true);

        }

        response.setContentType("application/json");
        String toJson = gson.toJson(responseObject);
        response.getWriter().write(toJson);
    }

}
