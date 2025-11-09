package backend.Projeto.produto.entitie;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class ProdutoE {

	@Id
	@GeneratedValue
	private Long id;
	
	public ProdutoE(Long id, String nomeProduto, String categoriaProduto, double preco) {
		
		this.id = id;
		this.nomeProduto = nomeProduto;
		this.categoriaProduto = categoriaProduto;
		this.preco = preco;
	}

	private String nomeProduto;
	private String categoriaProduto;
	private double preco;

	public ProdutoE() {
	
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNomeProduto() {
		return nomeProduto;
	}

	public void setNomeProduto(String nomeProduto) {
		this.nomeProduto = nomeProduto;
	}

	public String getCategoriaProduto() {
		return categoriaProduto;
	}

	public void setCategoriaProduto(String categoriaProduto) {
		this.categoriaProduto = categoriaProduto;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

}
