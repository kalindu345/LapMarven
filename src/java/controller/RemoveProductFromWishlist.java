/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.HibernateUtil;
import hibernate.Wishlist;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Util;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

/**
 *
 * @author Kalindu Senarathne
 */
@WebServlet(name = "RemoveProductFromWishlist", urlPatterns = {"/RemoveProductFromWishlist"})
public class RemoveProductFromWishlist extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Gson gson=new Gson();
        JsonObject reqObject = gson.fromJson(request.getReader(), JsonObject.class);
        
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);
        
        String wishlistId = reqObject.get("wishlistId").getAsString();
        SessionFactory sf=HibernateUtil.getSessionFactory();
        Session s=sf.openSession();
        if(wishlistId.isEmpty()){
            responseObject.addProperty("message", "wishlist Id can not be empty !");
        }else if(!Util.isInteger(wishlistId)){
            responseObject.addProperty("message", "Invalid wishlist Id !");
        }else{
            Wishlist wishlist=new Wishlist();
            wishlist.setId(Integer.parseInt(wishlistId));
            s.delete(wishlist);
            s.beginTransaction().commit();
            
            responseObject.addProperty("status", true);
        }
        s.close();
        String responseText = gson.toJson(responseObject);
        response.setContentType("application/json");
        response.getWriter().write(responseText);
    }

}
