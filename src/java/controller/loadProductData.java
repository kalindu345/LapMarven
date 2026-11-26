/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.Brand;
import hibernate.CPU;
import hibernate.GraphicBrand;
import hibernate.HibernateUtil;
import hibernate.Model;
import hibernate.Quality;
import hibernate.Ram;
import hibernate.Resolution;
import hibernate.Storage;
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

/**
 *
 * @author Kalindu Senarathne
 */
@WebServlet(name = "loadProductData", urlPatterns = {"/loadProductData"})
public class loadProductData extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);
        
        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session s = sf.openSession();
        
        Criteria c1 = s.createCriteria(Brand.class);
        List<Brand> brandList = c1.list();
        
        Criteria c2=s.createCriteria(Model.class);
        List<Model>modelList=c2.list();
        
        Criteria c3=s.createCriteria(Quality.class);
        List<Quality>qualityList=c3.list();
        
        Criteria c4=s.createCriteria(CPU.class);
        List<CPU>cpuList=c4.list();
        
        Criteria c5=s.createCriteria(Ram.class);
        List<Ram>ramList=c5.list();
        
        Criteria c6=s.createCriteria(GraphicBrand.class);
        List<GraphicBrand>graphicBrandList=c6.list();
        
        Criteria c7=s.createCriteria(Resolution.class);
        List<Resolution>resolutionList=c7.list();
        
        Criteria c8=s.createCriteria(Storage.class);
        List<Storage>storageList=c8.list();
        
        Gson gson = new Gson();
       
        

        responseObject.add("brandList", gson.toJsonTree(brandList));
        responseObject.add("modelList", gson.toJsonTree(modelList));
        responseObject.add("qualityList", gson.toJsonTree(qualityList));
        responseObject.add("cpuList", gson.toJsonTree(cpuList));
        responseObject.add("ramList", gson.toJsonTree(ramList));
        responseObject.add("graphicBrandList", gson.toJsonTree(graphicBrandList));
        responseObject.add("resolutionList", gson.toJsonTree(resolutionList));
        responseObject.add("storageList", gson.toJsonTree(storageList));
        
        responseObject.addProperty("status", true);
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));
        s.close();
        
        
        
                
        
        
    }

    
}
