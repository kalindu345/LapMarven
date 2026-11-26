/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.Address;
import hibernate.Admin;
import hibernate.HibernateUtil;
import hibernate.User;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Util;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author Kalindu Senarathne
 */
@WebServlet(name = "MyAdminAccount", urlPatterns = {"/MyAdminAccount"})
public class MyAdminAccount extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession ses = request.getSession(false);
        if (ses != null && ses.getAttribute("admin") != null) {
            Admin admin = (Admin) ses.getAttribute("admin");
            JsonObject responseObject = new JsonObject();
            responseObject.addProperty("firstName", admin.getFirst_name());
            responseObject.addProperty("lastName", admin.getLast_name());
            responseObject.addProperty("email", admin.getEmail());
            responseObject.addProperty("password", admin.getPassword());

            Gson gson = new Gson();

            String toJson = gson.toJson(responseObject);
            response.setContentType("application/json");
            response.getWriter().write(toJson);
        }
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Gson gson = new Gson();
        JsonObject userData = gson.fromJson(request.getReader(), JsonObject.class);
        String firstName = userData.get("firstName").getAsString();
        String lastName = userData.get("lastName").getAsString();
        String password = userData.get("password").getAsString();
        String email = userData.get("email").getAsString();

        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);

        if (firstName.isEmpty()) {
            responseObject.addProperty("message", "First Name cannot be empty !");
        } else if (lastName.isEmpty()) {
            responseObject.addProperty("message", "Last Name cannot be empty !");
        } else if (password.isEmpty()) {
            responseObject.addProperty("message", "Enter the password");
        } else if (!Util.isPasswordValid(password)) {
            responseObject.addProperty("message", "the pasword must contains at least uppercase ,lowercase,number,special charcater to pbe minimum eight charcters long ! ");
        } else if (email.isEmpty()) {
            responseObject.addProperty("message", "Enter the email address");
        } else if (!Util.isEmailValid(email)) {
            responseObject.addProperty("message", "Invalid Email");
        } else {
            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session s = sf.openSession();
            Admin adminSession=(Admin)request.getSession().getAttribute("admin");
            Admin admin = (Admin)s.get(Admin.class,adminSession.getId()); 
            admin.setFirst_name(firstName);
            admin.setLast_name(lastName);
            admin.setEmail(email);
            admin.setPassword(password);
            s.update(admin);
            s.beginTransaction().commit();
            responseObject.addProperty("status", true);
            s.close();
            
        }
        
        String toJson = gson.toJson(responseObject);
        response.setContentType("application/json");
        response.getWriter().write(toJson);
    }
}
