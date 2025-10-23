package com.doma_store_system.products;

import com.doma_store_system.products.UI.dgShowProductDetails;

import javax.swing.*;
import java.util.List;

//هاد بيتضمن الواجهة يلي بتخص المنتج
// فرضا لو انا المدير او موظف بدي ضيف منتج جديد بيطلعلي فورم هون بنكتب كودو
public class ProductController {
    private ProductService productService;

    public ProductController()
    {
        this.productService = new ProductService();
    }
    public void showAddNewProductDialog() {}
    public void showProductDetailsDialog(String ProductID) {
        Product product = productService.findProductByID(ProductID);
        if(product != null) {
            dgShowProductDetails showProductDetails = new dgShowProductDetails(ProductID);
        }
        else {
            JOptionPane.showMessageDialog(null, "No Product with ID "+ProductID, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    public void showEditProductDialog(String ProductID) {}


    public boolean addProduct(Product product) {
      return productService.addNewProduct(product);
    }
    public boolean updateProduct(String ID,Product product) {
        return productService.updateProduct(ID,product);
    }
    public boolean deleteProduct(String ID){
        return productService.deleteProduct(ID);
    }
    public Product findProductById(String id) {
        return productService.findProductByID(id);
    }

    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

    public String[] getProductForComboBox() {
        List<Product> products = getAllProducts();
        // لازم تكون دارس الستريم في لفة Dart
        // بتعمل مرور على كلشي بالليست و بتاخد منو الاسم و بتحطهن بليست مؤشرات و منعمل كاستينغ لمصفوفة سترينغ
        //
        return products.stream().map(Product::getName).toArray(String[] :: new);
    }

    public boolean validateroductData(String name , String price){
        return  name != null && !name.trim().isEmpty()
                && price != null && price.matches("\\d+(\\.\\d+)?");//هاد السترينغ هو فورمات العدد العشري تمام؟
    }


}
