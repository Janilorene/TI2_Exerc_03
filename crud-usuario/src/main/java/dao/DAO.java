package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DAO {
    protected Connection conexao;

    public DAO() {
        conexao = null;
    }

    public boolean conectar() {
        boolean status = false;
        try {
            Class.forName("org.postgresql.Driver");
            conexao = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/postgres", // 🔹 troque "seubanco" pelo nome do seu banco
                "ti2cc", // 🔹 troque pelo seu usuário do pgAdmin
                "ti@cc"    // 🔹 troque pela sua senha
            );
            status = (conexao != null);
            System.out.println("Conexão com PostgreSQL realizada com sucesso!");
        } catch (Exception e) {
            System.err.println("Erro ao conectar: " + e.getMessage());
        }
        return status;
    }

    public boolean close() {
        boolean status = false;
        try {
            if (conexao != null && !conexao.isClosed()) {
                conexao.close();
                status = true;
                System.out.println("Conexão com PostgreSQL fechada.");
            }
        } catch (Exception e) {
            System.err.println("Erro ao fechar conexão: " + e.getMessage());
        }
        return status;
    }
}
