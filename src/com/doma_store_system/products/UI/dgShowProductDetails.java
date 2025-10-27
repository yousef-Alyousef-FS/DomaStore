package com.doma_store_system.products.UI;
import com.doma_store_system.products.*;
import com.doma_store_system.settings.AppSettings;

import java.awt.Image;

import javax.swing.JDialog;
import javax.swing.JPanel;

import javax.swing.JLabel;
import javax.swing.ImageIcon;

import java.awt.Font;
import javax.swing.border.LineBorder;
import java.awt.Color;
import java.io.Serial;

public class dgShowProductDetails extends JDialog {
    @Serial
    private static final long serialVersionUID = 1L;
    private void Initialize_Components(){
        this.setResizable(false);
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setTitle("Product Details");
        this.setVisible(true);

        this.getContentPane().setFont(new Font("Tahoma", Font.BOLD, 12));
        this.setBounds(100, 100, 289, 379);
        this.setFocusable(true);
        this.getContentPane().setLayout(null);

        this.panel.setBorder(new LineBorder(new Color(0, 0, 0), 2));
        this.panel.setBounds(0, 0, 275, 208);
        this.getContentPane().add(panel);
        this.panel.setLayout(null);

        this.ImageLabel.setBounds(59, 10, 160, 188);
        this.panel.add(ImageLabel);

        this.lblProductId.setFont(new Font("Tahoma", Font.BOLD, 12));
        this.lblProductId.setBounds(10, 224, 93, 20);
        this.getContentPane().add(lblProductId);

        this.lblProductName.setFont(new Font("Tahoma", Font.BOLD, 12));
        this.lblProductName.setBounds(10, 254, 93, 20);
        this.getContentPane().add(lblProductName);

        this.lblPrice.setFont(new Font("Tahoma", Font.BOLD, 12));
        this.lblPrice.setBounds(10, 284, 48, 20);
        this.getContentPane().add(lblPrice);

        this.lblQuantity.setFont(new Font("Tahoma", Font.BOLD, 12));
        this.lblQuantity.setBounds(10, 314, 66, 20);
        this.getContentPane().add(lblQuantity);

        this.lblProductId_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        this.lblProductId_1.setBounds(91, 224, 93, 20);
        this.getContentPane().add(lblProductId_1);

        this.lblProductName_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        this.lblProductName_1.setBounds(113, 254, 93, 20);
        this.getContentPane().add(lblProductName_1);

        this.lblPrice_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        this.lblPrice_1.setBounds(59, 284, 66, 20);
        this.getContentPane().add(lblPrice_1);

        this.lblQuantity_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        this.lblQuantity_1.setBounds(80, 314, 93, 20);
        this.getContentPane().add(lblQuantity_1);

        this.panel_1.setLayout(null);
        this.panel_1.setBorder(new LineBorder(new Color(0, 0, 0), 2));
        this.panel_1.setBounds(0, 209, 275, 133);
        this.getContentPane().add(panel_1);




    }

    public dgShowProductDetails(String ProductID) {

            Initialize_Components();
            loadProductInfo(ProductID);
    }
    private void loadProductInfo(String ProductID) {
        Product product = new Product();
        product = ProductController.findProductById(ProductID);
        if(product.getQuantity() != 0.0)
                lblQuantity_1.setText(String.valueOf(product.getQuantity()));
        if(product.getPrice() != 0.0)
                lblPrice_1.setText(String.valueOf(product.getPrice()));
        if(product.getName() != "")
                lblProductName_1.setText(product.getName());
        if(product.getID() != "")
                lblProductId_1.setText(product.getID());

        String ImagePath;
        if(product.getImagePath()!= "") {
        ImagePath = product.getImagePath();
        }
        else
        {
        ImagePath = AppSettings.PRODUCTS_IMAGES_DIR +"processor.png";
        }
        ImageIcon image = new ImageIcon(ImagePath);
        Image scaledImage = image.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        ImageLabel.setIcon(new ImageIcon(scaledImage));
    }













    // Components


    JPanel panel = new JPanel();
    JLabel ImageLabel = new JLabel("");
    JLabel lblProductId = new JLabel("Product ID :");
    JLabel lblProductName = new JLabel("Product Name :");
    JLabel lblPrice = new JLabel("Price :");
    JLabel lblQuantity = new JLabel("Quantity :");
    JLabel lblProductId_1 = new JLabel("????");
    JLabel lblProductName_1 = new JLabel("????");
    JLabel lblPrice_1 = new JLabel("????");
    JLabel lblQuantity_1 = new JLabel("????");
    JPanel panel_1 = new JPanel();

}
