package br.com.ronna.erpchristian.services.impl;

import br.com.ronna.erpchristian.models.ProdutoModel;
import br.com.ronna.erpchristian.repositories.ProdutoRepository;
import br.com.ronna.erpchristian.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class ProdutoServiceImpl implements ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;


    @Override
    public List<ProdutoModel> listar() {
        return produtoRepository.findAllProdutos();
    }

    @Override
    public Set<String> listarGrupos() {
        return produtoRepository.findAllGrupos();
    }

    @Override
    public Set<ProdutoModel> listarPorGrupo(String grupoNome) {
        return produtoRepository.findByGrupoNome(grupoNome);
    }

    @Override
    public String getImagem(long id) {
        return produtoRepository.getImageUrl(id);
    }
}
