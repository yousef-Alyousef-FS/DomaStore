package com.doma_store_system.settings;

// هاد الكلاس بيحتوي عالإعدادات الخاصة بمسار الملفات و هون كلشي بيتعلق بالإعدادات بينحط
// فرضا قررنا نشتغل على داتا بيز بدك تكتب اعدادات هون بتنكتب
import java.io.*;

public class AppSettings {

    private static String APP_BASE_DIR = initializeBaseDirectory();
    private static String DATA_DIR = InitializeDataDir();

    public static String PRODUCTS_IMAGES_DIR = InitializeImageDir();
    public static final String PRODUCTS_FILE = DATA_DIR+"/products.dat";



    private static String initializeBaseDirectory() {
        File dataDir = new File(".");
        try
        {
            return   dataDir.getCanonicalPath();
        } catch (IOException e) {
           return   System.getProperty("user.dir");
        }
    }

    private static String InitializeDataDir() {
        File datadir = new File(APP_BASE_DIR +"/data" );
        if(!datadir.exists())
        {
            datadir.mkdir();
        }
        return datadir.toString();
    }

    private static String InitializeImageDir() {
        File datadir = new File(DATA_DIR +"/product_images" );
        if(!datadir.exists())
        {
            datadir.mkdir();
        }
        return datadir.toString();
    }








}
