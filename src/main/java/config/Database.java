package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {

    // URL de conexão H2 em memória. "DB_CLOSE_DELAY=-1" mantém o DB vivo enquanto a JVM roda.
    private static final String URL = "jdbc:h2:mem:demo_seguranca;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void initialize() {
        String sql = """
                CREATE TABLE IF NOT EXISTS users (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    username VARCHAR(50) NOT NULL UNIQUE,
                    password_hash VARCHAR(255) NOT NULL
                );
                """;

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("[config.Database] Tabela 'users' verificada/criada com sucesso.");
        } catch (SQLException e) {
            System.err.println("[config.Database] Erro ao inicializar banco: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
