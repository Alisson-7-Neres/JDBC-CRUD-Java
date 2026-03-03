package crud.main;

import java.sql.SQLException;

import crud.dao.ProdutoDAO;
import crud.repository.RepositorioDeProdutos;

public class Main {

	public static void main(String[] args) throws SQLException {
		ProdutoDAO produtoDAO = new ProdutoDAO();
		RepositorioDeProdutos repositorioDeProdutos = new RepositorioDeProdutos();
		repositorioDeProdutos.lista();
		produtoDAO.read();
		System.out.println("JDBC");
	}
	
}
