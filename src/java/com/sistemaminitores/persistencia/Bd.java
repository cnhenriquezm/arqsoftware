/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sistemaminitores.persistencia;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author Unimagdalena
 */
public class Bd {
    

   private Connection conn = null;
    
    

    public Bd() {
       
    }
    
//    public static Connection getConnection() {
//       Connection conn = null;
//        try {
//            String url = ConfigDB.getUrl();
//            String user = ConfigDB.getUser();
//            String password = ConfigDB.getPassword();
//
//            conn = DriverManager.getConnection(url, user, password);
//            System.out.println("Conexión exitosa a PostgreSQL.");
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return conn;
//    }

    public Bd(String DB_URL, String DB_USER, String DB_PASSWORD) throws SQLException {
       conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        
        
        
    }

    public Connection getConn() {
        return conn;
    }
    
    
    
}
