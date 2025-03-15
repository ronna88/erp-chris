package br.com.ronna.erpchristian.repositories;

import br.com.ronna.erpchristian.models.ProdutoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface ProdutoRepository extends JpaRepository<ProdutoModel, Integer> {

    @Query(value = "SELECT p.id, p.nome, p.preco_vista, p.cod_barras, p.grupo_nome, p.grupo_id, p.unidade, " +
            "p.icms, p.por_substituicao, p.ipi, p.cfop, p.cst_entrada, p.cst_saida, " +
            "p.ncm, p.pis, p.cofins FROM Produto p", nativeQuery = true)
    List<ProdutoModel> findAllProdutos();

    @Query(value = "select distinct grupo_nome from Produto", nativeQuery = true)
    Set<String> findAllGrupos();

    @Query(value = "SELECT p.id, p.nome, p.preco_vista, p.cod_barras, p.grupo_nome, p.grupo_id, p.unidade, " +
            "p.icms, p.por_substituicao, p.ipi, p.cfop, p.cst_entrada, p.cst_saida, " +
            "p.ncm, p.pis, p.cofins FROM Produto p WHERE p.grupo_nome =?1", nativeQuery = true)
    Set<ProdutoModel> findByGrupoNome(String grupoNome);

    @Query(value = "SELECT p.caminho_local FROM ProdutoImagem p WHERE p.cod_produto = ?1", nativeQuery = true)
    String getImageUrl(long id);
}
