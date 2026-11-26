/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.Brand;
import hibernate.CPU;
import hibernate.HibernateUtil;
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
@WebServlet(name = "CPURegister", urlPatterns = {"/CPURegister"})
public class CPURegister extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Gson gson = new Gson();
        JsonObject cpuObject = gson.fromJson(request.getReader(), JsonObject.class);
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);
        
        String cpu_manufacture = cpuObject.get("cpu_manufacture").getAsString();
        
        if (cpu_manufacture.isEmpty()) {
            responseObject.addProperty("message", "CPU Manufacture's name cannot be empty");
        } else {
            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session s = sf.openSession();
            Criteria c = s.createCriteria(CPU.class);
            c.add(Restrictions.eq("name", cpu_manufacture));

            if (c.list().isEmpty()) {
               CPU cpu = new CPU();
                cpu.setName(cpu_manufacture);
                s.save(cpu);
                s.beginTransaction().commit();
                s.close();
                responseObject.addProperty("status", true);
            } else {
                responseObject.addProperty("message", "CPU Manufacturer already exists");
            }
        }
        String responseText = gson.toJson(responseObject);
        response.setContentType("application/json");
        response.getWriter().write(responseText);
    }

}
