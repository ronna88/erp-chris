package br.com.ronna.erpchristian.controllers;

import br.com.ronna.erpchristian.models.ProdutoModel;
import br.com.ronna.erpchristian.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/produtos")

public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @RequestMapping("/listar")
    public ResponseEntity<Object> listar() {
        List<ProdutoModel> listaProduto = produtoService.listar();
        return ResponseEntity.status(HttpStatus.OK).body(listaProduto);
    }



}
