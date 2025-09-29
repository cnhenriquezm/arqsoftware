/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sistemaminitores.persistencia;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigDB {
    private static Properties properties = new Properties();

     static {
        try {
            // Cargar archivo de configuración desde el classpath
            InputStream input = ConfigDB.class.getClassLoader().getResourceAsStream("config.properties");
            if (input == null) {
                throw new IOException("Archivo config.properties no encontrado en el classpath.");
            }
            properties.load(input);
            input.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static String getUrl() {
        return properties.getProperty("db.url");
    }

    public static String getUser() {
        return properties.getProperty("db.user");
    }

    public static String getPassword() {
        return properties.getProperty("db.password");
    }
}
