package com.doma_store_system.products.UI;
import com.doma_store_system.products.*;

import java.awt.Image;

import javax.swing.JDialog;
import javax.swing.JPanel;

import javax.swing.JLabel;
import javax.swing.ImageIcon;

import java.awt.Font;
import javax.swing.border.LineBorder;
import java.awt.Color;

public class dgShowProductDetails extends JDialog {

    private static final long serialVersionUID = 1L;


    private ProductController pc = new ProductController();
    private String productImagesFolder = "D:\\Coding\\Java\\Intellij\\Doma Store\\data\\products_images\\";


    public dgShowProductDetails(String ProductID) {

        Product product = new Product();
        product = pc.findProductById(ProductID);


        getContentPane().setFont(new Font("Tahoma", Font.BOLD, 12));
        setBounds(100, 100, 289, 379);
        setFocusable(true);


        getContentPane().setLayout(null);

        JPanel panel = new JPanel();
        panel.setBorder(new LineBorder(new Color(0, 0, 0), 2));
        panel.setBounds(0, 0, 275, 208);
        getContentPane().add(panel);
        panel.setLayout(null);


        JLabel ImageLabel = new JLabel("");
        ImageLabel.setBounds(59, 10, 160, 188);
        String ImagePath;
        if(product.getImagePath()!= "") {
            ImagePath = product.getImagePath();
        }
        else
        {
            ImagePath = productImagesFolder +"processor.png";
        }
        ImageIcon image = new ImageIcon(ImagePath);
        Image scaledImage = image.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        ImageLabel.setIcon(new ImageIcon(scaledImage));

        panel.add(ImageLabel);




        JLabel lblProductId = new JLabel("Product ID :");
        lblProductId.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblProductId.setBounds(10, 224, 93, 20);
        getContentPane().add(lblProductId);

        JLabel lblProductName = new JLabel("Product Name :");
        lblProductName.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblProductName.setBounds(10, 254, 93, 20);
        getContentPane().add(lblProductName);


        JLabel lblPrice = new JLabel("Price :");
        lblPrice.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblPrice.setBounds(10, 284, 48, 20);
        getContentPane().add(lblPrice);

        JLabel lblQuantity = new JLabel("Quantity :");
        lblQuantity.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblQuantity.setBounds(10, 314, 66, 20);
        getContentPane().add(lblQuantity);

        JLabel lblProductId_1 = new JLabel("");
        lblProductId_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblProductId_1.setBounds(91, 224, 93, 20);
        getContentPane().add(lblProductId_1);

        if(product.getID() != "")
            lblProductId_1.setText(product.getID());

        JLabel lblProductName_1 = new JLabel("");
        lblProductName_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblProductName_1.setBounds(113, 254, 93, 20);
        getContentPane().add(lblProductName_1);

        if(product.getName() != "")
            lblProductName_1.setText(product.getName());

        JLabel lblPrice_1 = new JLabel("");
        lblPrice_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblPrice_1.setBounds(59, 284, 66, 20);
        getContentPane().add(lblPrice_1);

        if(product.getPrice() != 0.0)
            lblPrice_1.setText(String.valueOf(product.getPrice()));

        JLabel lblQuantity_1 = new JLabel("");
        lblQuantity_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblQuantity_1.setBounds(80, 314, 93, 20);
        getContentPane().add(lblQuantity_1);

        if(product.getQuantity() != 0.0)
            lblQuantity_1.setText(String.valueOf(product.getQuantity()));

        JPanel panel_1 = new JPanel();
        panel_1.setLayout(null);
        panel_1.setBorder(new LineBorder(new Color(0, 0, 0), 2));
        panel_1.setBounds(0, 209, 275, 133);
        getContentPane().add(panel_1);

        setResizable(false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setTitle("Product Details");
        setVisible(true);

    }
}
