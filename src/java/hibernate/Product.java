/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hibernate;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="product")
public class Product implements Serializable {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="id")
    private int id;
    
    @Column(name="title",nullable=false)
    private String title;
    
    @Column(name="description",nullable=false)
    private String description;
    
    @Column(name="price")
    private double price;
    
    @Column(name="qty")
    private int qty;
    
    @Column(name="created_at")
    private Date created_at;
    
    @ManyToOne
    @JoinColumn(name="model_id")
    private Model model;
    
    @ManyToOne
    @JoinColumn(name="quality_id")
    private Quality quality;
    
    @ManyToOne
    @JoinColumn(name="status_id")
    private Status status;
    
    @ManyToOne
    @JoinColumn(name="admin_id")
    private Admin admin;
    
    @ManyToOne
    @JoinColumn(name="cpu_id")
    private CPU cpu;
    
    @ManyToOne
    @JoinColumn(name="ram_id")
    private Ram ram;
    
    @ManyToOne
    @JoinColumn(name="graphic_brand_id")
    private GraphicBrand graphicBrand;
    
    @ManyToOne
    @JoinColumn(name="resolution_id")
    private Resolution resolution;
    
    @ManyToOne
    @JoinColumn(name="storage_id")
    private Storage storage;

    
    
    public Product(){}
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    
    public double getPrice() {
        return price;
    }

    
    public void setPrice(double price) {
        this.price = price;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public Date getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Date created_at) {
        this.created_at = created_at;
    }

    public Model getModel() {
        return model;
    }

    public void setModel(Model model) {
        this.model = model;
    }

    public Quality getQuality() {
        return quality;
    }

    public void setQuality(Quality quality) {
        this.quality = quality;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    
    public Admin getAdmin() {
        return admin;
    }

    public void setAdmin(Admin admin) {
        this.admin = admin;
    }

    public CPU getCpu() {
        return cpu;
    }

    public void setCpu(CPU cpu) {
        this.cpu = cpu;
    }

    public Ram getRam() {
        return ram;
    }

    public void setRam(Ram ram) {
        this.ram = ram;
    }

    public GraphicBrand getGraphicBrand() {
        return graphicBrand;
    }

    public void setGraphicBrand(GraphicBrand graphicBrand) {
        this.graphicBrand = graphicBrand;
    }

    public Resolution getResolution() {
        return resolution;
    }

    public void setResolution(Resolution resolution) {
        this.resolution = resolution;
    }

    public Storage getStorage() {
        return storage;
    }

    public void setStorage(Storage storage) {
        this.storage = storage;
    }
    
    
}
