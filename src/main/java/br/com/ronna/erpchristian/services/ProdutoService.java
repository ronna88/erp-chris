package br.com.ronna.erpchristian.services;

import br.com.ronna.erpchristian.models.ProdutoModel;

import java.util.List;
import java.util.Set;

public interface ProdutoService {
    List<ProdutoModel> listar();

    Set<String> listarGrupos();

    Set<ProdutoModel> listarPorGrupo(String grupoNome);

    String getImagem(long id);
}
