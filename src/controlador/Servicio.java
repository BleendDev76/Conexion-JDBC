
package controlador;
import modelo.Libro;
import java.sql.Connection;
import java.sql.PreparedStatement;
public class Servicio {
    //create - save
    
    public boolean save(Libro libro, Connection connection){
        try{
            PreparedStatement preparedStatement;
            String sql ="INSERT INTO libro(titulo,precio) values(?,?);";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,libro.getTitulo());
            preparedStatement.setString(2,String.valueOf(libro.getPrecio()) ); //String.valueOf()
            
            preparedStatement.executeUpdate();
            System.out.println("Guardado correctamente");
            return true;
        }catch(Exception ex){System.out.println("ERROR AGREGAR : "+ex.getMessage());}
    
        return false;
    }
    
    public boolean update(Libro libro , Connection connection , String id){
        try{
            String sql = "UPDATE libro SET titulo = ?, precio = ? WHERE id = ?;";
            PreparedStatement preparedStatement;
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,libro.getTitulo());
            preparedStatement.setString(2,String.valueOf(libro.getPrecio()));
            preparedStatement.setString(3,id);
            preparedStatement.executeUpdate();
            System.out.println("actualizado exitosamente");
        }catch(Exception ex){System.out.println("ERROR AGREGAR : "+ex.getMessage());}
        return false;
    }
    
    public boolean delete(Connection connection, String id){
        try{
            PreparedStatement preparedStatement;
            String sql ="DELETE FROM libro WHERE id = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,id);
            preparedStatement.executeUpdate();
            System.out.println("Eliminado correctamente");
            return true;
        }catch(Exception ex){System.out.println("ERROR AGREGAR : "+ex.getMessage());}
        return false;
    }
    
    public boolean findAll(){
        String sql = "SELECT * FROM libro";
        return false;
    }
    
    public boolean findById(String id){
        String sql = "SELECT * FROM libro WHERE id = ?";
        return false;
    }
    
}
