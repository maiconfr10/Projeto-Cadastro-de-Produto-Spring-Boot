package backend.Projeto.produto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import backend.Projeto.produto.entitie.ProdutoE;

@Repository
public interface ProdutoR extends JpaRepository<ProdutoE,Long>{

}
