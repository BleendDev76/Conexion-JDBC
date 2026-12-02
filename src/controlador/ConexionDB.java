/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionDB {

    Connection connection = null;

    public Connection conectarLibreria(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = env("DB_URL", "jdbc:mysql://localhost:3306/libreria");
            String user = env("DB_USER", "root");
            String password = env("DB_PASSWORD", "");
            connection = DriverManager.getConnection(url, user, password);
            System.out.println("conectado exitosamente!");
        }catch(Exception ex){
            System.out.println("ERROR : "+ex.getMessage());
        }
        return connection;
    }

    /**
     * Lee la variable de entorno y, si no existe, busca la clave en el archivo .env
     * del directorio de trabajo. Si tampoco está ahí, usa el valor por defecto.
     */
    private static String env(String clave, String defecto){
        String valor = System.getenv(clave);
        if (valor != null && !valor.isBlank()) {
            return valor;
        }
        try {
            for (String linea : Files.readAllLines(Path.of(".env"))) {
                if (linea.startsWith(clave + "=")) {
                    return linea.substring(clave.length() + 1).trim();
                }
            }
        } catch (Exception ignored) {
        }
        return defecto;
    }
}
