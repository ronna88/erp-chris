package br.com.ronna.erpchristian.repositories;

import br.com.ronna.erpchristian.models.ProdutoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface ProdutoRepository extends JpaRepository<ProdutoModel, Integer> {

    @Query(value = "SELECT p.id, p.nome, p.preco_vista, p.cod_barras, p.grupo_nome, p.subgrupo_nome, p.grupo_id, p.unidade, " +
            "p.icms, p.por_substituicao, p.ipi, p.cfop, p.cst_entrada, p.cst_saida, " +
            "p.ncm, p.pis, p.cofins, p.produto_cozinha, p.exibe_obs_app FROM Produto p where exibe_app = 1", nativeQuery = true)
    List<ProdutoModel> findAllProdutos();

    @Query(value = "select distinct subgrupo_nome from Produto where exibe_app = 1", nativeQuery = true)
    Set<String> findAllGrupos();

    @Query(value = "SELECT p.id, p.nome, p.preco_vista, p.cod_barras, p.subgrupo_nome, p.grupo_nome, p.grupo_id, p.unidade, " +
            "p.icms, p.por_substituicao, p.ipi, p.cfop, p.cst_entrada, p.cst_saida, " +
            "p.ncm, p.pis, p.cofins, p.produto_cozinha, p.exibe_obs_app FROM Produto p WHERE p.subgrupo_nome =?1", nativeQuery = true)
    Set<ProdutoModel> findByGrupoNome(String subgrupo_nome);

    @Query(value = "SELECT p.caminho_local FROM ProdutoImagem p WHERE p.cod_produto = ?1", nativeQuery = true)
    String getImageUrl(long id);
}
