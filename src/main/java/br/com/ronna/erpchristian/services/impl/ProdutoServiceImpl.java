package br.com.ronna.erpchristian.services.impl;

import br.com.ronna.erpchristian.models.ProdutoModel;
import br.com.ronna.erpchristian.repositories.ProdutoRepository;
import br.com.ronna.erpchristian.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoServiceImpl implements ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;


    @Override
    public List<ProdutoModel> listar() {
        return produtoRepository.findAllProdutos();
    }
}
