/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionDao {
    public static Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/familypets_appweb";
        String user = "root";
        String pass = "L4cr1m0z4";

        Class.forName("com.mysql.cj.jdbc.Driver"); 
        return DriverManager.getConnection(url, user, pass);
    }
}
