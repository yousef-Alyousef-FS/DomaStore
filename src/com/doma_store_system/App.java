package com.doma_store_system;

// في مجلد فوق اسمو داتا جواتو رح نحط الملفات يلي بدنا نخون فيها
// بكير كتير لسا عليه هاد

import com.doma_store_system.products.Product;
import com.doma_store_system.products.ProductController;

public final class App {
    void main() {
        ProductController pruductController = new ProductController();
       // Product product = new Product("1","test",20,1,"data/product_images/processor.png");
       pruductController.showProductDetailsDialog("1");

    }
}