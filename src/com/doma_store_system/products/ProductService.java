package com.doma_store_system.products;

import java.util.List;
import java.util.stream.Collectors;

// هاد بدك تعتبرو وسيط بين الكلاس المسؤول عن التخزين و الواجهات
// و يلي بميز هاد الكلاس انو فرضا بدك تعمل تقرير عن اكتر منتج استهلاكا
// فبتكتب الفانكشن المسؤول عن هي الشغلة هون

public class ProductService {


    public ProductService()
    {

    }

    public static boolean addNewProduct(Product product) {
        return (ProductRepository.addNewProduct(product));
    }
    public static boolean updateProduct(String ID , Product EditedProduct) {
        return ProductRepository.updateProduct(ID, EditedProduct);
    }
    public static boolean deleteProduct(String ID){
        return ProductRepository.deleteProduct(ID);
    }
    public static Product findProductByID(String ID){
        Product TargetProduct = ProductRepository.findProductByID(ID);
       return TargetProduct;
    }
    public static List<Product> getAllProducts(){
        return ProductRepository.productsList();
    }
    public static boolean isProductExist(String ID){
        return (ProductRepository.findProductByID(ID) != null);
    }

    public static boolean isProductAvailable(String id) {
        Product product = ProductRepository.findProductByID(id);
        return product != null && product.getQuantity() > 0;
    }

    public static List<Product> getAvailableProducts() {
        return getAllProducts().stream()
                .filter(p -> p.getQuantity() > 0)
                .collect(Collectors.toList());
    }
}
