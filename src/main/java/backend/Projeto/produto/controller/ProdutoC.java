package backend.Projeto.produto.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import backend.Projeto.produto.dto.ProdutoResponseDTO;
import backend.Projeto.produto.entitie.ProdutoE;
import backend.Projeto.produto.service.ProdutoS;

@RestController
@RequestMapping("/produtos")

public class ProdutoC {

	@Autowired
	private ProdutoS service;

	@GetMapping
	public List<ProdutoE> buscarTudo() {
		return service.listaProdutos();

	}

	@GetMapping("/{id}")
	public Optional<ProdutoE> localizarProduto(@PathVariable Long id) {
		return service.buscaProduto(id);
	}

	@PostMapping
	public ProdutoE cadastrarProduto(@RequestBody ProdutoE produton) {
		return service.cadastrarProduto(produton);
	}

	@PutMapping("/{id}")
	public ProdutoE atualizarProduto(@PathVariable Long id, @RequestBody ProdutoE produtoe) {
		return service.atualizarProduto(id, produtoe);
	}

	@DeleteMapping("/{id}")
	public void apagarProduto(@PathVariable Long id) {
		service.apagarProduto(id);
	}

	@GetMapping("/total")//produtos/total
	public ProdutoResponseDTO buscaTotal() {
		List<ProdutoE> produtos = service.listaProdutos();
		double total = produtos.stream().mapToDouble(ProdutoE::getPreco).sum();
		return new ProdutoResponseDTO(produtos, total);
	}

}
