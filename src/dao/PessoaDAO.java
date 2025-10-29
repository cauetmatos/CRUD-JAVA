package dao;

import java.sql.*;
import java.util.*;
import model.Pessoa;

public class PessoaDAO {

    // Método para inserir uma nova pessoa no banco de dados
    public void inserir(Pessoa p) throws SQLException {
        String sql = "INSERT INTO pessoa (nome, email, senha) VALUES (?, ?, ?)";
        
        // Abre conexão
        Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql);
        
        // Define os parâmetros do SQL (os ?)
        stmt.setString(1, p.getNome());
        stmt.setString(2, p.getEmail());
        stmt.setString(3, p.getSenha());
        
        // Executa o comando de inserção
        stmt.executeUpdate();
        
        // Fecha a conexão
        conn.close();
    }

    // Método para listar todas as pessoas do banco
    public List<Pessoa> listar() throws SQLException {
        List<Pessoa> lista = new ArrayList<>();
        String sql = "SELECT * FROM pessoa";
        
        Connection conn = Conexao.conectar();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        
        // Percorrer cada linha retornada e monta um objeto Pessoa
        while (rs.next()) {
            Pessoa p = new Pessoa();
            p.setId(rs.getInt("id"));
            p.setNome(rs.getString("nome"));
            p.setEmail(rs.getString("email"));
            p.setSenha(rs.getString("senha"));
            
            lista.add(p);
        }
        
        conn.close();
        return lista;
    }

    // Método para atualizar uma pessoa existente nao atualiza senha
    public void atualizar(Pessoa p) throws SQLException {
        
        String sql = "UPDATE pessoa SET nome = ?, email = ?, senha = ? WHERE id = ?";
        
        Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql);
        
        stmt.setString(1, p.getNome());
        stmt.setString(2, p.getEmail());
        stmt.setString(3, p.getSenha());
        stmt.setInt(4, p.getId());
        stmt.executeUpdate();
        stmt.close();
        conn.close();
    }
            public void excluir(int id) throws SQLException{
                String sql = "DELETE FROM pessoa WHERE id = ?";
    
        Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
            conn.close();
            }
}
