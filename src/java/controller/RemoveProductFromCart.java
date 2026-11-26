/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.Cart;
import hibernate.HibernateUtil;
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

@WebServlet(name = "RemoveProductFromCart", urlPatterns = {"/RemoveProductFromCart"})
public class RemoveProductFromCart extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Gson gson=new Gson();
        JsonObject reqObject = gson.fromJson(request.getReader(), JsonObject.class);
        
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);
        String product_id = reqObject.get("productId").getAsString();
        
        SessionFactory sf=HibernateUtil.getSessionFactory();
        Session s=sf.openSession();
        
        if(product_id.isEmpty()){
            responseObject.addProperty("message", "cart Id can not be empty !");
        }else if(!Util.isInteger(product_id)){
            responseObject.addProperty("message", "Invalid cart Id !");
        }else{
            Cart cart=new Cart();
            cart.setId(Integer.parseInt(product_id));
            s.delete(cart);
            s.beginTransaction().commit();
            
            responseObject.addProperty("status", true);
        }
        s.close();
        String responseText = gson.toJson(responseObject);
        response.setContentType("application/json");
        response.getWriter().write(responseText);
        
    }

}
