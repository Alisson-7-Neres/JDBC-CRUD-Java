package crud.repository;

import java.util.Arrays;
import java.util.List;

import crud.connection.ConnectionUtil;
import crud.dao.ProdutoDAO;
import crud.model.Produto;

public class RepositorioDeProdutos {
	
	ConnectionUtil connectionUtill;
	ProdutoDAO produtoDAO = new ProdutoDAO();
	
	public List<Produto> lista() {
		
		Produto uxDesign = new Produto();
		uxDesign.setNome("UX Design");
		uxDesign.setDescricao("Introdução e boas práticas");
		uxDesign.setValor("59.9");
		uxDesign.setIsbn("978-85-66250-48-0");
		
		Produto testDrivenDevelopment = new Produto();
		testDrivenDevelopment.setNome("Test-Driven Development");
		testDrivenDevelopment.setDescricao("Teste e Design no Mundo Real");
		testDrivenDevelopment.setValor("49.9");
		testDrivenDevelopment.setIsbn("123-45-67890-11-2");
		
		Produto Java8Pratico = new Produto();
		Java8Pratico.setNome("Java 8 Prático");
		Java8Pratico.setDescricao("Novos recursos da linguagem");
		Java8Pratico.setValor("59.9");
		Java8Pratico.setIsbn("978-85-66250-46-6");
		
		Produto jsfJpa = new Produto();
		jsfJpa.setNome("JSF e JPA");
		jsfJpa.setDescricao("Aplicações Java para a web");
		jsfJpa.setValor("59.9");
		jsfJpa.setIsbn("978-85-66250-01-5");
		
		Produto htmlCss3 = new Produto();
		htmlCss3.setNome("HTML5 e CSS3");
		htmlCss3.setDescricao("Domine a web do futuro");
		htmlCss3.setValor("59.9");
		htmlCss3.setIsbn("978-85-66250-05-3");
		
		produtoDAO.delete(testDrivenDevelopment);
		
		List<Produto> produtos = Arrays.asList(uxDesign, testDrivenDevelopment, Java8Pratico, jsfJpa, htmlCss3);
		
		return produtos;
	}

}
