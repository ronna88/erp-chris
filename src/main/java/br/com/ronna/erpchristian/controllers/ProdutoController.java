package br.com.ronna.erpchristian.controllers;

import br.com.ronna.erpchristian.models.ProdutoModel;
import br.com.ronna.erpchristian.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/produtos")
@CrossOrigin(origins = "*")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @GetMapping("/listar")
    public ResponseEntity<Object> listar() {
        List<ProdutoModel> listaProduto = produtoService.listar();
        return ResponseEntity.status(HttpStatus.OK).body(listaProduto);
    }

    @GetMapping("/grupos")
    public ResponseEntity<Object> listarGrupos() {
        Set<String> listaGrupos = produtoService.listarGrupos();

        return ResponseEntity.status(HttpStatus.OK).body(listaGrupos);
    }

    @GetMapping("/grupos/{grupo_nome}")
    public ResponseEntity<Object> listarPorGrupo(@PathVariable String grupo_nome) {
        Set<ProdutoModel> listaProduto = produtoService.listarPorGrupo(grupo_nome);
        return ResponseEntity.status(HttpStatus.OK).body(listaProduto);
    }

    @GetMapping("/imagem/{id}")
    public ResponseEntity<Object> getImagem(@PathVariable long id) {
        return ResponseEntity.status(HttpStatus.OK).body(produtoService.getImagem(id));
    }



}
