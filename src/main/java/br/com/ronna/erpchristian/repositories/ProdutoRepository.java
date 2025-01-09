package br.com.ronna.erpchristian.repositories;

import br.com.ronna.erpchristian.models.ProdutoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProdutoRepository extends JpaRepository<ProdutoModel, Integer> {

    @Query(value = "SELECT p.id, p.nome, p.preco_vista, p.cod_barras, p.grupo_nome, p.grupo_id, p.unidade, " +
            "p.icms, p.por_substituicao, p.ipi, p.cfop, p.cst_entrada, p.cst_saida, " +
            "p.ncm, p.pis, p.cofins FROM Produto p", nativeQuery = true)
    List<ProdutoModel> findAllProdutos();

}
