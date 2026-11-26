/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import hibernate.HibernateUtil;
import hibernate.OrderItems;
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
import javax.servlet.http.HttpSession;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;

@WebServlet(name = "LoadUserOrderHistory", urlPatterns = {"/LoadUserOrderHistory"})
public class LoadUserOrderHistory extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session s = sf.openSession();
        Criteria c1 = s.createCriteria(Orders.class);
        User userObject = (User) request.getSession().getAttribute("user");
        c1.add(Restrictions.eq("user", userObject));
        List<Orders> orders = c1.list();
        Criteria c2 = s.createCriteria(OrderItems.class);
        c2.add(Restrictions.in("order", orders));
        List<OrderItems> items = c2.list();
        Gson gson = new Gson();
        String toJson = gson.toJson(items);
        response.setContentType("application/json");
        response.getWriter().write(toJson);
        s.close();

    }

}
