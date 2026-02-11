package dao;

import connection.ConnectionFactory;
import model.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO_novo {

  /*  public void fecharConexao() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            System.out.println("Erro ao fechar conexão!");
            e.printStackTrace();
        }
    } */
    
    // Create
    public void salvar(Usuario usuario){
        String sql = "INSERT INTO usuarios (nome, email) VALUES (?, ?)";
    
        Connection conn = null;
        
        PreparedStatement stmt = null; 
        
        try{
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.executeUpdate();
            
        } catch (SQLException e){
            e.printStackTrace();
        } finally {
        try{
            if(stmt != null) stmt.close();
            if(conn != null) conn.close();
        } catch (SQLException e){
            e.printStackTrace();}
    }

    }
    // Read
    public List<Usuario> listar(){
        String sql = "SELECT * FROM usuarios";
        List<Usuario> usuarios  = new ArrayList<>();
        
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet res = null;
        
        try{
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);
            res = stmt.executeQuery();
            
            while(res.next()){
                
                Usuario u = new Usuario();
                
                u.setId(res.getInt("id"));
                u.setNome(res.getString("nome"));
                u.setEmail(res.getString("email"));
                usuarios.add(u);
            }
        } catch (SQLException e){
            e.printStackTrace();
        } finally {
           try{
               if(res!=null) res.close();
               if(stmt!=null) stmt.close();
               if(conn!=null) conn.close();
           } catch (SQLException e) {
               e.printStackTrace();
           }
        }
        return usuarios;
    }

    public Usuario buscarPorId(int id){
        String sql = "SELECT * FROM usuarios WHERE id = ?";
        Usuario usuario = null;
        
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet res = null;
        
        
        try{
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            res = stmt.executeQuery();
            
            if(res.next()){
                usuario = new Usuario();
                usuario.setId(res.getInt("id"));
                usuario.setNome(res.getString("nome"));
                usuario.setEmail(res.getString("email"));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try{
               if(res!=null) res.close();
               if(stmt!=null) stmt.close();
               if(conn!=null) conn.close();
            } catch (SQLException e){
                e.printStackTrace();
            }
        }
        return usuario;
    }
    
    public Usuario buscarPorEmail(String email){
        String sql = "SELECT * FROM usuarios WHERE email = ?";
        Usuario usuario = null;
        
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet res = null;
        
        try{
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, email);
            res = stmt.executeQuery();
            
            if(res.next()){
                usuario = new Usuario();
             
                usuario.setId(res.getInt("id"));
                usuario.setNome(res.getString("nome"));
                usuario.setEmail(res.getString("email"));
            }
            
        } catch (SQLException e){
            e.printStackTrace();
        } finally {
            try{
               if(res!=null) res.close();
               if(stmt!=null) stmt.close();
               if(conn!=null) conn.close();
            } catch (SQLException e){
                e.printStackTrace();
            }
        }
        return usuario;
    }

    // Update
    public void atualizarEmail(int id, String novoEmail){
        String sql = "UPDATE usuarios SET email = ? WHERE id = ?";
        
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try{
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, novoEmail);
            stmt.setInt(2, id);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try{
               if(stmt!=null) stmt.close();
               if(conn!=null) conn.close();
            } catch (SQLException e){
                e.printStackTrace();
            }
        }
    }

    // Delete
    public void deletar(int id){
        String sql = "DELETE FROM usuarios WHERE id = ?";
        
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try{ 
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);
           
            stmt.setInt(1, id);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try{
               if(stmt!=null) stmt.close();
               if(conn!=null) conn.close();
            } catch (SQLException e){
                e.printStackTrace();
            }
        }
    }
    

}
    
