package com.doma_store_system.products;

import java.util.List;
import java.util.stream.Collectors;

// هاد بدك تعتبرو وسيط بين الكلاس المسؤول عن التخزين و الواجهات
// و يلي بميز هاد الكلاس انو فرضا بدك تعمل تقرير عن اكتر منتج استهلاكا
// فبتكتب الفانكشن المسؤول عن هي الشغلة هون

public class ProductService {

    private ProductRepository productRepository;
    public ProductService()
    {
        productRepository = new ProductRepository();
    }

    public boolean addNewProduct(Product product) {
        return (productRepository.addNewProduct(product));
    }
    public boolean updateProduct(String ID , Product EditedProduct) {
        return productRepository.updateProduct(ID, EditedProduct);
    }
    public boolean deleteProduct(String ID){
        return productRepository.deleteProduct(ID);
    }
    public Product findProductByID(String ID){
        Product TargetProduct = productRepository.findProductByID(ID);
       return TargetProduct;
    }
    public List<Product> getAllProducts(){
        return productRepository.productsList();
    }
    public boolean isProductExist(String ID){
        return (productRepository.findProductByID(ID) != null);
    }

    public boolean isProductAvailable(String id) {
        Product product = productRepository.findProductByID(id);
        return product != null && product.getQuantity() > 0;
    }

    public List<Product> getAvailableProducts() {
        return getAllProducts().stream()
                .filter(p -> p.getQuantity() > 0)
                .collect(Collectors.toList());
    }
}
