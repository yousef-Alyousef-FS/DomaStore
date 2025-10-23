package com.doma_store_system.products;
import com.doma_store_system.products.Product;

import com.doma_store_system.settings.AppSettings;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
// هاد الكلاس المسؤول عن تخزين المنتج في قاعدة البيانات
// في حالتنا هي استخدمنا ملفات ممكن فيما بعد نستخدم داتا بيز اسهل بكتير بالتعامل
// بشكل اساسي عنا اربع عمليات اسمها CRUD
// Creat, Read , Update , Delete
// لازم نعملها بهاد الكلاس
// ممكن نخصص كل عملية اكتر يعني بدل ما تبدل معلومات المنتج كلو
// بتعمل فانكشن بس لتعدل على السعر مثلا
public class ProductRepository {

    private static List<Product> products = new ArrayList<>();
    private static final String FILE_NAME = AppSettings.PRODUCTS_FILE;

    ProductRepository() {
        AppSettings.initializeDataDirectory();
        loadDataFromFile();
    }

    public  boolean addNewProduct(Product Newproduct) {
        products.add(Newproduct);
        return saveToFile();
    }
    public  boolean updateProduct(String ID ,Product EditedProduct) {
        for(Product p : products)
        {
            if(p.getID().equals(ID))
            {
                p.setName(EditedProduct.getName());
                p.setPrice(EditedProduct.getPrice());
                p.setQuantity(EditedProduct.getQuantity());

                return saveToFile();
            }
        }

        return false;
    }
    public  boolean deleteProduct(String ID) {
        if(products.removeIf(product -> product.getID().equals(ID)))
        {
            return saveToFile();
        }

        return false;
    }
    public  Product findProductByID(String ID ) {
        for(Product p : products)
        {
            if(p.getID().equals(ID))
            {
                return p;
            }
        }
        return null;
    }

    private  boolean saveToFile()  {


        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME)))
        {
            oos.writeObject(products);
            return true;
        }
        catch (IOException e)
        {
            e.printStackTrace();
            return false;
        }
    }
    private  void loadDataFromFile() {
        File file = new File(FILE_NAME);
        if(!file.exists() || file.length()==0)
        {
            products = new ArrayList<>();
            return;
        }

        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME)))
        {
            products = (List<Product>) ois.readObject();

        }
        catch (Exception e)
        {
            products = new ArrayList<>();
        }
    }

    public  List<Product> productsList()
    {
        return products;
    }

}
