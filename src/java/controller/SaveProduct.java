/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.Admin;
import hibernate.Brand;
import hibernate.CPU;
import hibernate.GraphicBrand;
import hibernate.HibernateUtil;
import hibernate.Model;
import hibernate.Product;
import hibernate.Quality;
import hibernate.Ram;
import hibernate.Resolution;
import hibernate.Status;
import hibernate.Storage;
import hibernate.User;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import model.Util;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;

@MultipartConfig
@WebServlet(name = "SaveProduct", urlPatterns = {"/SaveProduct"})
public class SaveProduct extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String title = request.getParameter("title");
        String brandId = request.getParameter("brandId");
        String modelId = request.getParameter("modelId");
        String conditionId = request.getParameter("conditionId");
        String cpuManufactureId = request.getParameter("cpuManufactureId");
        String ramStorageId = request.getParameter("ramStorageId");
        String graphicBrandId = request.getParameter("graphicBrandId");
        String resolutionId = request.getParameter("resolutionId");
        String storageId = request.getParameter("StorageId");
        String qty = request.getParameter("qty");
        String price = request.getParameter("price");
        String description = request.getParameter("description");

        Part part1 = request.getPart("image1");
        Part part2 = request.getPart("image2");
        Part part3 = request.getPart("image3");

        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);
        
        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session s = sf.openSession();

        if (request.getSession().getAttribute("admin") == null) {
            responseObject.addProperty("message", "Please sign in");
        } else if (title.isEmpty()) {
            responseObject.addProperty("message", "Product Title can not be empty !");

        } else if (!Util.isInteger(brandId)) {
            responseObject.addProperty("message", "Invalid brand!");
        } else if (Integer.parseInt(brandId) == 0) {
            responseObject.addProperty("message", "Please select a brand !");
        } else if (!Util.isInteger(modelId)) {
            responseObject.addProperty("message", "Invalid model!");
        } else if (Integer.parseInt(modelId) == 0) {
            responseObject.addProperty("message", "Please select a model !");
        } else if (Integer.parseInt(conditionId) == 0) {
            responseObject.addProperty("message", "Please select a condition");
        } else if (!Util.isInteger(conditionId)) {
            responseObject.addProperty("message", "Invalid Condition");
        } else if (Integer.parseInt(cpuManufactureId) == 0) {
            responseObject.addProperty("message", "Please select a cpu Manufacturer");
        } else if (!Util.isInteger(cpuManufactureId)) {
            responseObject.addProperty("message", "Invalid cpu Manufacturer");
        } else if (Integer.parseInt(ramStorageId) == 0) {
            responseObject.addProperty("message", "Please select a RAM Storage");
        } else if (!Util.isInteger(ramStorageId)) {
            responseObject.addProperty("message", "Invalid RAM Storage");
        } else if (Integer.parseInt(graphicBrandId) == 0) {
            responseObject.addProperty("message", "Please select a Graphic Brand");
        } else if (!Util.isInteger(graphicBrandId)) {
            responseObject.addProperty("message", "Invalid Graphic Brand");
        } else if (Integer.parseInt(resolutionId) == 0) {
            responseObject.addProperty("message", "Please select a resolution");
        } else if (!Util.isInteger(resolutionId)) {
            responseObject.addProperty("message", "Invalid resolution");
        } else if (Integer.parseInt(storageId) == 0) {
            responseObject.addProperty("message", "Please select a storage");
        } else if (!Util.isInteger(storageId)) {
            responseObject.addProperty("message", "Invalid storage");
        } else if (!Util.isInteger(qty)) {
            responseObject.addProperty("message", "Invalid quantity");

        } else if (Integer.parseInt(qty) <= 0) {
            responseObject.addProperty("message", "Quantity must be greater than 0");

        } else if (!Util.isDouble(price)) {
            responseObject.addProperty("message", "Invalid Price");

        } else if (Double.parseDouble(price) <= 0) {
            responseObject.addProperty("message", "Price must be greater than 0");

        } else if (description.isEmpty()) {
            responseObject.addProperty("message", "Product Description Cannot be Empty");

        } else if (part1.getSubmittedFileName() == null) {
            responseObject.addProperty("message", "Product image 1 required");
        } else if (part2.getSubmittedFileName() == null) {
            responseObject.addProperty("message", "Product image 2 required");
        } else if (part3.getSubmittedFileName() == null) {
            responseObject.addProperty("message", "Product image 3 required");
        } else {
            Brand brand = (Brand) s.get(Brand.class, Integer.valueOf(brandId));
            if (brand == null) {
                responseObject.addProperty("message", "Please select a valid Brand Name!");
            } else {
                Model model = (Model) s.get(Model.class, Integer.valueOf(modelId));
                if (model == null) {
                    responseObject.addProperty("message", "Please select a valid Model name!");
                } else {
                    if (model.getBrand().getId() != brand.getId()) {
                        responseObject.addProperty("message", "Please select a suitable model !");
                    } else {
                        Quality quality = (Quality) s.get(Quality.class, Integer.valueOf(conditionId));
                        if (quality == null) {
                            responseObject.addProperty("message", "Please select a valid Condition");
                        } else {
                            CPU cpu = (CPU) s.get(CPU.class, Integer.valueOf(cpuManufactureId));
                            if (cpu == null) {
                                responseObject.addProperty("message", "Please select a valid CPU Manufacture");
                            } else {
                                Ram ram = (Ram) s.get(Ram.class, Integer.valueOf(ramStorageId));
                                if (ram == null) {
                                    responseObject.addProperty("message", "Please select a valid RAM Storage");
                                } else {
                                    GraphicBrand graphicBrand = (GraphicBrand) s.get(GraphicBrand.class, Integer.valueOf(graphicBrandId));
                                    if (graphicBrand == null) {
                                        responseObject.addProperty("message", "Please select a valid Graphic card Brand");
                                    } else {
                                        Resolution resolution = (Resolution) s.get(Resolution.class, Integer.valueOf(resolutionId));
                                        if (resolution == null) {
                                            responseObject.addProperty("message", "Please select a valid Resolution");
                                        } else {
                                            Storage storage = (Storage) s.get(Storage.class, Integer.valueOf(storageId));
                                            if (storage == null) {
                                                responseObject.addProperty("message", "Please select a valid Storage");
                                            } else {
                                                Product p = new Product();
                                                p.setTitle(title);
                                                p.setDescription(description);
                                                p.setPrice(Double.parseDouble(price));
                                                p.setQty(Integer.parseInt(qty));
                                                p.setCreated_at(new Date());
                                                p.setModel(model);
                                                p.setQuality(quality);

                                                Status status = (Status) s.get(Status.class, 1);
                                                p.setStatus(status);

                                                Admin admin = (Admin) request.getSession().getAttribute("admin");
                                                p.setAdmin(admin);

                                                p.setCpu(cpu);
                                                p.setRam(ram);
                                                p.setGraphicBrand(graphicBrand);
                                                p.setResolution(resolution);
                                                p.setStorage(storage);

                                                int id = (int) s.save(p);
                                                s.beginTransaction().commit();
                                                s.close();

                                                //image uploading
                                                String appPath = getServletContext().getRealPath("");
                                                String newPath = appPath.replace("build" + File.separator + "web", "web" + File.separator + "product-images");

                                                File productFolder = new File(newPath, String.valueOf(id));
                                                productFolder.mkdir();

                                                File file1 = new File(productFolder, "image1.png");
                                                Files.copy(part1.getInputStream(), file1.toPath(), StandardCopyOption.REPLACE_EXISTING);

                                                File file2 = new File(productFolder, "image2.png");
                                                Files.copy(part2.getInputStream(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);

                                                File file3 = new File(productFolder, "image3.png");
                                                Files.copy(part3.getInputStream(), file3.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                                //image uploading

                                                responseObject.addProperty("status", true);

                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

        }
        //validation
        Gson gson = new Gson();
        String toJson = gson.toJson(responseObject);
        response.setContentType("application/json");
        response.getWriter().write(toJson);

    } 
}
