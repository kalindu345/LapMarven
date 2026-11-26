/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.HibernateUtil;
import hibernate.Orders;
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

@WebServlet(name = "SortOrderData", urlPatterns = {"/SortOrderData"})
public class SortOrderData extends HttpServlet {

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
            Criteria c1 = s.createCriteria(Orders.class);
            if (sortValue.equals("Oldest to Newest")) {
                c1.addOrder(Order.asc("created_at"));

            } else if (sortValue.equals("Newest to Oldest")) {
                c1.addOrder(Order.desc("created_at"));
            }
            List<Orders> orderList = c1.list();
            s.close();
            responseObject.add("orderList", gson.toJsonTree(orderList));
            responseObject.addProperty("status", true);

        }

        response.setContentType("application/json");
        String toJson = gson.toJson(responseObject);
        response.getWriter().write(toJson);
    }

}
