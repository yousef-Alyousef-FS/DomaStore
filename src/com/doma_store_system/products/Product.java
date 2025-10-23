package com.doma_store_system.products;

import java.awt.*;
import java.io.Serializable;
//هاد الكلاس بمثل بنية المنتج ما الو علاقة غير بالتخزين بس


// بس في شغلة مشان ما تتساءل عنها
// نحنا بدنا نخزن المنتج متل ما هو بالملف يعني بدك نعتبر الأوبجيكت متل ما هو عم يتخزن في الملف
// و لحتى نعمل هيك لازم يكون الكلاس بطبق الواجهة Serializable

public class Product implements Serializable {
    private String ID ;
    private String Name;
    private float Price;
    private float Quantity;
    private String ImagePath;
    //  Setters & Getters

    public String getID() {
        return ID;
    }
    public void setID(String ID) {
        this.ID = ID;
    }

    public String getName() {
        return Name;
    }
    public void setName(String name) {
        Name = name;
    }

    public float getPrice() {
        return Price;
    }
    public void setPrice(float price) {
        Price = price;
    }

    public float getQuantity() {
        return Quantity;
    }
    public void setQuantity(float quantity) {
        Quantity = quantity;
    }

    public String getImagePath() {
        return ImagePath;
    }

    public void setImage(String ImagePath) {
        this.ImagePath = ImagePath;
    }
//  Constructors

    public Product(String name, float price, float quantity, String ID) {
        Name = name;
        Price = price;
        Quantity = quantity;
        this.ID = ID;
    }
    public Product() {

        Name = "";
        Price = 0.0f;
        Quantity = 0.0f;
        ImagePath = "";
        this.ID = "";
    }
    public Product(String name, float price, float quantity) {
        Name = name;
        Price = price;
        Quantity = quantity;

    }

    public Product(String ID, String name, float price, float quantity, String imagePath) {
        this.ID = ID;
        Name = name;
        Price = price;
        Quantity = quantity;
        this.ImagePath = imagePath;
    }
}
