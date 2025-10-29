package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {
    public static Connection conectar() {
        Connection conn = null;
        try {
            String url = "jdbc:mysql://localhost:SEUHOST/SUASENHA";
            String user = "TESTE_USER";
            String password = "SUA_SENHA_AQUI";
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Conectado com sucesso!");
        
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("❌ Erro na conexão com o banco!");
        }
        return conn;
    }
}