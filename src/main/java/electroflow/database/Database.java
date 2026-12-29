package electroflow.database;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/** Centraliza a configuração e a abertura de conexões JDBC. */
public final class Database {
    private static final Path CONFIG_FILE = Path.of("db.properties");

    private Database() { }

    public static Connection getConnection() throws SQLException {
        Properties config = loadConfiguration();
        String url = config.getProperty("db.url",
                "jdbc:mysql://localhost:3306/electroflow?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Sao_Paulo&characterEncoding=UTF-8").trim();
        String user = config.getProperty("db.user", "root").trim();
        String password = config.getProperty("db.password", "");

        if (password.contains("COLOQUE_SUA_SENHA")) {
            throw new SQLException("Configure db.password no arquivo db.properties antes de executar o ElectroFlow.");
        }
        return DriverManager.getConnection(url, user, password);
    }

    private static Properties loadConfiguration() throws SQLException {
        Properties properties = new Properties();
        if (Files.exists(CONFIG_FILE)) {
            try (InputStream input = Files.newInputStream(CONFIG_FILE)) {
                properties.load(input);
            } catch (IOException ex) {
                throw new SQLException("Não foi possível ler o arquivo db.properties na pasta do projeto.", ex);
            }
        }
        return properties;
    }
}
