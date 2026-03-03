package crud.model;

public class Produto {
	
	private long id;
	private String nome;
	private String descricao;
	private String valor;
	private String isbn;
	
	public Produto() {}
	public Produto(String nome, String descricao, String valor, String isbn) {
		this.nome = nome;
		this.descricao = descricao;
		this.valor = valor;
		this.isbn = isbn;
	}
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		//Random random = new Random();
		//id = random.nextLong();
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getDescricao() {
		return descricao;
	}
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	public String getValor() {
		return valor;
	}
	public void setValor(String valor) {
		this.valor = valor;
	}
	public String getIsbn() {
		return isbn;
	}
	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}
	
	
	@Override
	public String toString() {
		return "id: " + getId() +
				"\nNome: " + getNome() +
				"\nDescrição: " + getDescricao() +
				"\nValor: " + getValor() +
				"\nisbn: " + getIsbn() + "\n";
	}

}
