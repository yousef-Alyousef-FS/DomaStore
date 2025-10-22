package com.supply_chain_system.settings;

import java.io.File;

public class AppSettings {

    private static final String DATA_DIR = "D:\\Coding\\Java\\Intellij\\Supply Chain System\\data";

    public static final String PRODUCTS_FILE = DATA_DIR+"/products.dat";

    public static void initializeDataDirectory()
    {
        File dataDir = new File("D:\\Coding\\Java\\Intellij\\Supply Chain System\\data");
        if(!dataDir.exists())
        {
            dataDir.mkdir();
        }
    }


}
