package backend.Projeto.produto.dto;

import java.util.List;

import backend.Projeto.produto.entitie.ProdutoE;

public class ProdutoResponseDTO {
	private List<ProdutoE> produtos;
	private double total;

	public ProdutoResponseDTO(List<ProdutoE> produtos, double total) {

		this.produtos = produtos;
		this.total = total;
	}

	public List<ProdutoE> getProdutos() {
		return produtos;
	}

	public void setProdutos(List<ProdutoE> produtos) {
		this.produtos = produtos;
	}

	public double getTotal() {
		return total;
	}

	public void setTotal(double total) {
		this.total = total;
	}

}
