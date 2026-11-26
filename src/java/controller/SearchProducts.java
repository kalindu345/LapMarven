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
import hibernate.Model;
import hibernate.Product;
import hibernate.Quality;
import hibernate.Resolution;
import hibernate.Status;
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
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author Kalindu Senarathne
 */
@WebServlet(name = "SearchProducts", urlPatterns = {"/SearchProducts"})
public class SearchProducts extends HttpServlet {

    private static final int MAX_RESULTS = 6;
    private static final int ACTIVE_ID = 1;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Gson gson = new Gson();
        JsonObject responseObject = new JsonObject();

        responseObject.addProperty("status", false);
        JsonObject requestJsonObject = gson.fromJson(request.getReader(), JsonObject.class);

        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session s = sf.openSession();

        Criteria c1 = s.createCriteria(Product.class);
        if (requestJsonObject.has("brand_name")) {
            String brandName = requestJsonObject.get("brand_name").getAsString();

            Criteria c2 = s.createCriteria(Brand.class);
            c2.add(Restrictions.eq("name", brandName));
            Brand brand = (Brand) c2.uniqueResult();

            Criteria c3 = s.createCriteria(Model.class);
            c3.add(Restrictions.eq("brand", brand));
            List<Model> modelList = c3.list();

            c1.add(Restrictions.in("model", modelList));
        }
        if (requestJsonObject.has("condition_name")) {
            String qualityValue = requestJsonObject.get("condition_name").getAsString();
            Criteria c4 = s.createCriteria(Quality.class);
            c4.add(Restrictions.eq("name", qualityValue));
            Quality quality = (Quality) c4.uniqueResult();

            c1.add(Restrictions.eq("quality", quality));

        }

        if (requestJsonObject.has("cpu_name")) {
            String cpuName = requestJsonObject.get("cpu_name").getAsString();
            Criteria c5 = s.createCriteria(CPU.class);
            c5.add(Restrictions.eq("name", cpuName));
            CPU cpu = (CPU) c5.uniqueResult();

            c1.add(Restrictions.eq("cpu", cpu));
        }
        if (requestJsonObject.has("resolution_name")) {
            String resolutionName = requestJsonObject.get("resolution_name").getAsString();
            Criteria c6 = s.createCriteria(Resolution.class);
            c6.add(Restrictions.eq("name", resolutionName));
            Resolution resolution = (Resolution) c6.uniqueResult();

            c1.add(Restrictions.eq("resolution", resolution));
        }

        responseObject.addProperty("allProductCount", c1.list().size());

        if (requestJsonObject.has("firstResult")) {
            int firstResult = requestJsonObject.get("firstResult").getAsInt();
            c1.setFirstResult(firstResult);
            c1.setMaxResults(SearchProducts.MAX_RESULTS);

        }

//        if (requestJsonObject.has("price_min") & requestJsonObject.has("price_max")) {
//            double priceStart = requestJsonObject.get("price_min").getAsDouble();
//            double priceEnd = requestJsonObject.get("price_max").getAsDouble();
//
//            c1.add(Restrictions.ge("price", priceStart));
//            c1.add(Restrictions.le("price", priceEnd));
//        }
        if (requestJsonObject.has("price_min") && requestJsonObject.has("price_max")) {
            String minPriceStr = requestJsonObject.get("price_min").getAsString();
            String maxPriceStr = requestJsonObject.get("price_max").getAsString();

            if (!minPriceStr.isEmpty() && !maxPriceStr.isEmpty()) {
                try {
                    double priceStart = Double.parseDouble(minPriceStr);
                    double priceEnd = Double.parseDouble(maxPriceStr);

                    c1.add(Restrictions.ge("price", priceStart));
                    c1.add(Restrictions.le("price", priceEnd));
                } catch (NumberFormatException e) {
                    e.printStackTrace(); // or log it, or ignore and skip price filtering
                }
            }
        }

        if (requestJsonObject.has("sort_value")) {
            String sortValue = requestJsonObject.get("sort_value").getAsString();
            if (sortValue.equals("Sort by Latest")) {
                c1.addOrder(Order.desc("id"));

            } else if (sortValue.equals("Sort by Oldest")) {
                c1.addOrder(Order.asc("id"));
            } else if (sortValue.equals("Sort by Name")) {
                c1.addOrder(Order.asc("title"));
            } else if (sortValue.equals("Sort by Price")) {
                c1.addOrder(Order.asc("price"));
            }
        }

        Status status = (Status) s.get(Status.class, SearchProducts.ACTIVE_ID);
        c1.add(Restrictions.eq("status", status));

        List<Product> productList = c1.list();
        s.close();

        responseObject.add("productList", gson.toJsonTree(productList));

        responseObject.addProperty("status", true);
        response.setContentType("application/json");
        String toJson = gson.toJson(responseObject);
        response.getWriter().write(toJson);
    }

}
