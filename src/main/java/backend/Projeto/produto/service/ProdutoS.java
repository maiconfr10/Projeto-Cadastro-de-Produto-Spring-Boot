package backend.Projeto.produto.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import backend.Projeto.produto.entitie.ProdutoE;
import backend.Projeto.produto.repository.ProdutoR;

@Service
public class ProdutoS {
	@Autowired
	private ProdutoR produtor;

	public List<ProdutoE> listaProdutos() {//Get
		return produtor.findAll();
	}

	public ProdutoE atualizarProduto(Long id, ProdutoE produtoNovo) {//Put

		ProdutoE produtoExistente = produtor.findById(id)
				.orElseThrow(() -> new RuntimeException("Produto não encontrado com Id" + id));

		produtoExistente.setNomeProduto(produtoNovo.getNomeProduto());
		produtoExistente.setCategoriaProduto(produtoNovo.getCategoriaProduto());
		produtoExistente.setPreco(produtoNovo.getPreco());

		return produtor.save(produtoExistente);

	}

	public ProdutoE cadastrarProduto(ProdutoE produtoe) {//Post
		return produtor.save(produtoe);

	}

	public void apagarProduto(Long id) {//Delete
		produtor.deleteById(id);

	}public Optional<ProdutoE> buscaProduto(Long id) {
	      return produtor.findById(id);
	
	}public double calcularTotalProdutos() {
		List<ProdutoE>produtos =produtor.findAll();
		return produtos.stream()
				       .mapToDouble(ProdutoE::getPreco)
				       .sum();
	}
	
}
