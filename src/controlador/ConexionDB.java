/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.sql.Connection;
import java.sql.DriverManager;
public class ConexionDB {
    
    Connection connection = null;
    public Connection conectarLibreria(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            String url = System.getenv().getOrDefault("DB_URL", "jdbc:mysql://localhost:3306/libreria");
            String user = System.getenv().getOrDefault("DB_USER", "root");
            String password = System.getenv().getOrDefault("DB_PASSWORD", "");
            connection = DriverManager.getConnection(url, user, password);
            System.out.println("conectado exitosamente!");
        }catch(Exception ex){
            System.out.println("ERROR : "+ex.getMessage());
        }
        return connection;
    }
}
