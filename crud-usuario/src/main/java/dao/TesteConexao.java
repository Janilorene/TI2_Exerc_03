package dao;

public class TesteConexao {
    public static void main(String[] args) {
        DAO dao = new DAO();
        if (dao.conectar()) {
            System.out.println("✅ Conectado ao PostgreSQL com sucesso!");
            dao.close();
        } else {
            System.out.println("❌ Falha na conexão!");
        }
    }
}

