package com.doma_store_system.products;

import com.doma_store_system.products.UI.dgShowProductDetails;

import javax.swing.*;
import java.util.List;

//هاد بيتضمن الواجهة يلي بتخص المنتج
// فرضا لو انا المدير او موظف بدي ضيف منتج جديد بيطلعلي فورم هون بنكتب كودو
public class ProductController {


    public ProductController()
    {

    }
    public static void showAddNewProductDialog() {}
    public static void showProductDetailsDialog(String ProductID) {
        Product product = ProductService.findProductByID(ProductID);
        if(product != null) {
            dgShowProductDetails showProductDetails = new dgShowProductDetails(ProductID);

        }
        else {
            JOptionPane.showMessageDialog(null, "No Product with ID "+ProductID, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    public static void showEditProductDialog(String ProductID) {}
    
    public static boolean addProduct(Product product) {
      return ProductService.addNewProduct(product);
    }
    public static boolean updateProduct(String ID,Product product) {
        return ProductService.updateProduct(ID,product);
    }
    public static boolean deleteProduct(String ID){
        return ProductService.deleteProduct(ID);
    }
    public static Product findProductById(String id) {
        return ProductService.findProductByID(id);
    }

    public static List<Product> getAllProducts(){
        return ProductService.getAllProducts();
    }

    public static String[] getProductForComboBox() {
        List<Product> products = getAllProducts();
        // لازم تكون دارس الستريم في لفة Dart
        // بتعمل مرور على كلشي بالليست و بتاخد منو الاسم و بتحطهن بليست مؤشرات و منعمل كاستينغ لمصفوفة سترينغ
        //
        return products.stream().map(Product::getName).toArray(String[] :: new);
    }

    public static boolean validateroductData(String name , String price){
        return  name != null && !name.trim().isEmpty()
                && price != null && price.matches("\\d+(\\.\\d+)?");//هاد السترينغ هو فورمات العدد العشري تمام؟
    }


}
