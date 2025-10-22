package com.doma_store_system.settings;

// هاد الكلاس بيحتوي عالإعدادات الخاصة بمسار الملفات و هون كلشي بيتعلق بالإعدادات بينحط
// فرضا قررنا نشتغل على داتا بيز بدك تكتب اعدادات هون بتنكتب
import java.io.File;

public class AppSettings {

    private static final String DATA_DIR = "C:\\Coding\\Java\\Intellij\\Supply Chain System\\data";

    public static final String PRODUCTS_FILE = DATA_DIR+"/products.dat";

    public static void initializeDataDirectory()
    {
        File dataDir = new File("C:\\Coding\\Java\\Intellij\\Supply Chain System\\data");
        if(!dataDir.exists())
        {
            dataDir.mkdir();
        }
    }


}
