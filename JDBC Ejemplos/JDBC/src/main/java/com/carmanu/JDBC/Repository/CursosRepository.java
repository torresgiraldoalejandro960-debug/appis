package com.carmanu.JDBC.Repository;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.carmanu.JDBC.Db.Conexion;
import com.carmanu.JDBC.Model.Cursos;

public class CursosRepository {
    
    public String insertarCurso(Cursos curso){

        String resultado = "No guardado";

        String sql = "INSERT INTO cursos (nombre, descripcion, horas) values (?,?,?)";

        try(Connection connection = Conexion.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

                preparedStatement.setString(1, curso.getNombre());
                preparedStatement.setString(2, curso.getDescripcion());
                preparedStatement.setInt(3, curso.getHoras());

                preparedStatement.executeUpdate();
                resultado = "Guardado";


        }catch(Exception e){
            e.printStackTrace();
        }

        return resultado;

    }

    public List<Cursos> mostrarCursos(){
        String sql = "SELECT * FROM cursos";
        List<Cursos> misCursos = new ArrayList<>();

        try(Connection connection = Conexion.getConnection()){
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while(resultSet.next()){
                Cursos cursoActual = new Cursos();
                cursoActual.setId(resultSet.getInt("id"));
                cursoActual.setNombre(resultSet.getString("nombre"));
                cursoActual.setDescripcion(resultSet.getString("descripcion"));
                cursoActual.setHoras(resultSet.getInt("horas"));
                misCursos.add(cursoActual);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }

        return misCursos;
    }

    /* 
     // Eliminar usuario por ID 
    public void eliminarUsuarioPorId(int id) {
        String sql = "DELETE FROM usuario WHERE id = ?";

        try (Connection conn = Conexion.getConnection()) {
            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setInt(1, id);

            int filasAfectadas = preparedStatement.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("Usuario eliminado correctamente");
            } else {
                System.out.println("No se encontró un usuario con el ID especificado");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Buscar usuario por nombre 
    public Usuario buscarUsuarioPorNombre(String nombre) {
        String sql = "SELECT * FROM usuario WHERE nombre = ?";
        Usuario usuario = null;

        try (Connection conn = Conexion.getConnection()) {
            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setString(1, nombre);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                usuario = new Usuario(
                        resultSet.getLong("id"),
                        resultSet.getString("nombre"),
                        resultSet.getLong("edad"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return usuario;
    }*/
}
