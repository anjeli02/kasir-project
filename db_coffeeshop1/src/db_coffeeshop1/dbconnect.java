/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package db_coffeeshop1;

import com.mysql.jdbc.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author ain jelita ikhwati
 */
public class dbconnect {
    private static java.sql.Connection dbconnect;
    
public static java.sql.Connection getdbconnect() {
        if (dbconnect == null) {
            try {
                // Konfigurasi koneksi
                String url = "jdbc:mysql://localhost/db_coffeeshop1";
                String user = "root"; // Sesuaikan jika ada user database lain
                String password = ""; // Sesuaikan jika ada password database
                
                // Daftarkan driver
                DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
                
                // Buat koneksi
                dbconnect = DriverManager.getConnection(url, user, password);
                System.out.println("Koneksi Berhasil!");
            } catch (SQLException e) {
                System.out.println("Gagal Terhubung");
            }
        }
            return dbconnect;
    }
        public static void main(String args[]){
            getdbconnect();
        }


    }
