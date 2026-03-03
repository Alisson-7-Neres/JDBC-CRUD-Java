package crud.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Criando uma conexão com o banco de dados MySQL

public class ConnectionUtil {
	
	private static Connection connection;
	
	public static Connection getConnection() {
		if(connection == null) {
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
			
			try {
				connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/livraria", "user", "");
			} catch (SQLException e) {
				System.err.println("Erro ao conectar: " + e.getMessage());
			}
			System.out.println("Conectado com sucesso");
		}
		return connection;
	}
}
