package com.supply_chain_system;

import com.supply_chain_system.products.Product;
import com.supply_chain_system.products.ProductService;
import com.supply_chain_system.settings.AppSettings;
import com.supply_chain_system.products.ProductRepository.*;

import java.util.List;

import static com.supply_chain_system.products.ProductRepository.*;


public final class App {
    void main() {

        Product testProduct = new Product("human",250000.0f,100.0f,"hu1");
        ProductService productService = new ProductService();
        Product product = new Product();
        AppSettings.initializeDataDirectory();


        // 3. جرب الإضافة
        boolean added = productService.addNewProduct(testProduct);
        System.out.println("Product added: " + added);

        // 4. جرب البحث
        boolean found = productService.findByIDandFill("hu1",product);
        System.out.println("Product found: " + (found != false ? product.getName() : "Not found"));

        // 5. جرب جلب القائمة
        List<Product> allProducts =productService.getAllProducts();

        System.out.println("Test Project in java");
    }
}