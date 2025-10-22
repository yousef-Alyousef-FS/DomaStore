package com.supply_chain_system.products;

import java.util.List;
import java.util.stream.Collectors;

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
    public boolean findByIDandFill (String ID , Product product){
        Product current;
        if((current = productRepository.findProductByID(ID))!= null)
        {
            product.setName(current.getName());
            product.setPrice(current.getPrice());
            product.setQuantity(current.getQuantity());
            product.setID(ID);
            return true;
        }
        else return false;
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
