package com.doma_store_system;

import com.doma_store_system.products.Product;
import com.doma_store_system.products.ProductController;

public final class App {
    void main() {

      ProductController.addProduct(new Product("1","Test",20,10,"data/product_images/processor.png"));

      ProductController.showProductDetailsDialog("1");
    }
}