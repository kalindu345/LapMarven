/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.Admin;
import hibernate.HibernateUtil;

import java.io.IOException;
import java.io.PrintWriter;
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
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author Kalindu Senarathne
 */
@WebServlet(name = "AdminSignin", urlPatterns = {"/AdminSignin"})
public class AdminSignin extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Gson gson = new Gson();
        JsonObject adminsignIn = gson.fromJson(request.getReader(), JsonObject.class);
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);

        String adminEmail = adminsignIn.get("adminEmail").getAsString();
        String adminPassword = adminsignIn.get("adminPassword").getAsString();

        if (adminEmail.isEmpty()) {
            responseObject.addProperty("message", "Admin Email cannot be empty");
        } else if (!Util.isEmailValid(adminEmail)) {
            responseObject.addProperty("message", "Invalid Email");
        } else if (adminPassword.isEmpty()) {
            responseObject.addProperty("message", "Admin Password cannot be empty");
        } else if (!Util.isPasswordValid(adminPassword)) {
            responseObject.addProperty("message", "The password must contain at least an uppercase letter, a lowercase letter, a number, and a special character, and be at least eight characters long.");
        } else {
            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session s = sf.openSession();

            Criteria c = s.createCriteria(Admin.class);
            Criterion crt1 = Restrictions.eq("email", adminEmail);
            Criterion crt2 = Restrictions.eq("password", adminPassword);
            c.add(crt1);
            c.add(crt2);

            if (c.list().isEmpty()) {
                responseObject.addProperty("message", "Invalid admin login credentials");
            } else {
                Admin admin = (Admin) c.list().get(0);
                responseObject.addProperty("status", true);
                HttpSession ses = request.getSession();
                ses.setAttribute("admin", admin);
            }

            s.close();
        }

      
        String responseText = gson.toJson(responseObject);
        response.setContentType("application/json");
        response.getWriter().write(responseText);
    }

}
