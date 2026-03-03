package crud.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import crud.connection.ConnectionUtil;
import crud.model.Produto;

public class ProdutoDAO {

	Connection connection = ConnectionUtil.getConnection();

	public void create(Produto produto) {
		String sql = "INSERT INTO produtos (nome,descricao,valor,isbn) VALUES (?,?,?,?)";
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setString(1, produto.getNome());
			preparedStatement.setString(2, produto.getDescricao());
			preparedStatement.setString(3, produto.getValor());
			preparedStatement.setString(4, produto.getIsbn());
			preparedStatement.execute();

			System.out.println("Livro cadastrado!");
		} catch (SQLException e) {
			System.err.println("Erro: " + e);
		}
	}

	public List<Produto> read() {
		String sql = "SELECT*FROM produtos";
		List<Produto> produtos = new ArrayList<Produto>();
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			ResultSet resultSet = preparedStatement.executeQuery();

			while (resultSet.next()) {
				Produto produto = new Produto();
				produto.setId(resultSet.getLong("id"));
				produto.setNome(resultSet.getString("nome"));
				produto.setDescricao(resultSet.getString("descricao"));
				produto.setValor(resultSet.getString("valor"));
				produto.setIsbn(resultSet.getString("isbn"));
				produtos.add(produto);
			}
			
			produtos.stream().forEach(System.out::println);

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return produtos;

	}

	public void update(Produto produto) {
		String sql = "UPDATE produtos SET nome=?, descricao=?, valor=? where isbn=?";
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setString(1, produto.getNome());
			preparedStatement.setString(2, produto.getDescricao());
			preparedStatement.setString(3, produto.getValor());
			preparedStatement.setString(4, produto.getIsbn());
			preparedStatement.execute();
			preparedStatement.close();
			System.out.println("Atualizado com sucesso!");
		} catch (SQLException e) {
			System.err.println("Erro ao atualizar: " + e);
		}
	}

	public void delete(Produto produto) {
		String sql = "DELETE FROM produtos where isbn =?";
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setString(1, produto.getIsbn());
			preparedStatement.execute();
		} catch (SQLException e) {
			System.err.println("Erro ao deletar: " + e);
		}
	}

}
