/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.Cart;
import hibernate.HibernateUtil;
import hibernate.User;
import hibernate.Wishlist;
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
@WebServlet(name = "LoadWishlistItems", urlPatterns = {"/LoadWishlistItems"})
public class LoadWishlistItems extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Gson gson = new Gson();
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);
        
        User user = (User) request.getSession().getAttribute("user");
        
        if (user != null) {
            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session s = sf.openSession();
            Criteria c1 = s.createCriteria(Wishlist.class);
            c1.add(Restrictions.eq("user", user));
            List<Wishlist> wishlistList = c1.list();
            if (wishlistList.isEmpty()) {
                responseObject.addProperty("message", "Your wishlist is Empty");

            } else {
                for (Wishlist wishlist : wishlistList) {
                    wishlist.getProduct().setAdmin(null);
                    wishlist.setUser(null);
                }
                responseObject.addProperty("status", true);
                responseObject.addProperty("message", "Wishlist items successfully loaded");
                responseObject.add("wishlistItems", gson.toJsonTree(wishlistList));
            }
        }
        response.setContentType("application/json");
        String toJson = gson.toJson(responseObject);
        response.getWriter().write(toJson);
    }

}
