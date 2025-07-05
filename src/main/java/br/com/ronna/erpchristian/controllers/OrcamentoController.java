package br.com.ronna.erpchristian.controllers;

import br.com.ronna.erpchristian.dtos.AbritMesaDto;
import br.com.ronna.erpchristian.dtos.ItensOrcamentoDto;
import br.com.ronna.erpchristian.models.ItemOrcamentoModel;
import br.com.ronna.erpchristian.models.OrcamentoModel;
import br.com.ronna.erpchristian.models.UsuarioModel;
import br.com.ronna.erpchristian.repositories.ProdutoRepository;
import br.com.ronna.erpchristian.repositories.UsuarioRepository;
import br.com.ronna.erpchristian.security.JwtUtil;
import br.com.ronna.erpchristian.services.ContadorService;
import br.com.ronna.erpchristian.services.ItensOrcamentoService;
import br.com.ronna.erpchristian.services.MesaService;
import br.com.ronna.erpchristian.services.OrcamentoService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

@RestController
@RequestMapping("/orcamento")
@Log4j2
public class OrcamentoController {

    @Autowired
    private OrcamentoService orcamentoService;
    @Autowired
    private ItensOrcamentoService itensOrcamentoService;
    @Autowired
    private ContadorService contadorService;
    @Autowired
    private MesaService mesaService;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private ProdutoRepository produtoRepository;


    @GetMapping("/listar")
    public ResponseEntity<Object> openedOrcamentoList() {
        Set<OrcamentoModel> orcamentoModelSet = orcamentoService.findAllOpen();
        return ResponseEntity.status(HttpStatus.OK).body(orcamentoModelSet);
    }

    @GetMapping("/{num_orc}/itens")
    public ResponseEntity<Object> getItensOrcamento(@PathVariable long num_orc) {
        if (!orcamentoService.exists(num_orc)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Orçamento não encontrado!");
        }
        return ResponseEntity.ok(itensOrcamentoService.listarItensOrcamento(num_orc));
    }

    @PostMapping("/abrirMesa")
    public ResponseEntity<Object> openTable(@RequestHeader("Authorization") String token , @RequestBody AbritMesaDto abritMesaDto) {

        String jwtToken = token.substring(7);

        String username = jwtUtil.getUsernameFromToken(jwtToken);
        Optional<UsuarioModel> usuarioModelOptional = usuarioRepository.findByUsername(username);
        if (!usuarioModelOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Usuário não encontrado!");
        }

        Long userId = usuarioModelOptional.get().getId();
        String userName = usuarioModelOptional.get().getNome();

        // Verificar se mesa está disponível
        log.info("Verificando se mesa está disponível");
        log.info("Mesa: " + abritMesaDto.getNum_mesa());
        if (mesaService.isMesaOcupada(abritMesaDto.getNum_mesa())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Mesa já está ocupada!");
        }

        // reservar um contador
        long num_orc = contadorService.getContador() + 1;
        contadorService.save(num_orc);

        // criar um orcamento
        OrcamentoModel orcamentoModel = new OrcamentoModel();
        orcamentoModel.setObservacao(abritMesaDto.getObservacao());
        orcamentoModel.setNum_orc(num_orc);
        orcamentoModel.setData_pedido(LocalDateTime.now(ZoneId.of("America/Sao_Paulo")));
        orcamentoModel.setValor(0.0);
        orcamentoModel.setCliente_id(0);
        orcamentoModel.setForma_pagamento("A VISTA");
        orcamentoModel.setTipo_venda(0);
        orcamentoModel.setStatus("A");
        orcamentoModel.setId_vendedor(userId); // TODO: id do usuario logado
        orcamentoModel.setNome_vendedor(userName); // TODO: nome do usuario logado
        orcamentoModel.setMao_de_obra(0.0);
        orcamentoModel.setComanda(abritMesaDto.getNum_mesa());
        orcamentoModel.setEntregar(0);
        orcamentoModel.setOrcamento_aberto(0);
        orcamentoModel.setData_ultima_alteracao(LocalDateTime.now(ZoneId.of("America/Sao_Paulo")));
        orcamentoModel.setConferido("NAO");
        orcamentoModel.setTransportadora(0);
        orcamentoModel.setCusto_insumo(0.0);
        orcamentoModel.setCusto_produto(0.0);
        orcamentoModel.setCusto_servico(0.0);

        // salvar orcamento inicial
        orcamentoService.save(orcamentoModel);

        // atualizar tabela mesa
        mesaService.updateMesa(num_orc, abritMesaDto.getNum_mesa(), 1);

        return ResponseEntity.status(HttpStatus.OK).body(orcamentoModel);
    }


    @PostMapping("/{num_orc}/addItem")
    public ResponseEntity<Object> addItemMesa(@PathVariable int num_orc, @RequestBody Set<ItemOrcamentoModel> itensOrcamentoSet) {

        // Verifica num_orc está aberto
        if( !orcamentoService.isOrcamentoAberto(num_orc)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Orçamento não está aberto!");
        }


        AtomicReference<Double> valorTotal = new AtomicReference<>(0.0);
        // atualizar a tabela itensOrcamento
        itensOrcamentoSet.forEach(item -> {
            // Verifica se o produto é marcado para impressao na cozinha
            var produtoOptional = produtoRepository.findById((int) item.getProduto_id());
            if (produtoOptional.isEmpty()) {
                throw new RuntimeException("Produto não encontrado: " + item.getProduto_id());
            }
            if (produtoOptional.get().getProduto_cozinha() == 1) {
                item.setImprimir(1);
            } else {
                item.setImprimir(0);
            }
            valorTotal.set(valorTotal.get() + item.getPreco_liquido());
            itensOrcamentoService.save(item);
        });


        // atualizar o valor total do orcamento
        OrcamentoModel orcamentoModel = orcamentoService.findByNumOrc(num_orc);
        System.out.println(orcamentoModel);
        System.out.println(valorTotal.get());
        System.out.println("teste");
        orcamentoModel.setValor(valorTotal.get());
        orcamentoService.update(orcamentoModel);

        return ResponseEntity.status(HttpStatus.OK).body("Item(s) adicionado com sucesso");
    }

    @PostMapping("/{num_orc}/addItem1")
    public ResponseEntity<Object> addItemMesa1(@PathVariable int num_orc, @RequestBody ItemOrcamentoModel itemOrcamento) {

        // Verifica num_orc está aberto
        if( !orcamentoService.isOrcamentoAberto(num_orc)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Orçamento não está aberto!");
        }

        // Verifica se o produto é marcado para impressao na cozinha
        var produtoOptional = produtoRepository.findById((int) itemOrcamento.getProduto_id());
        if (produtoOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Produto não encontrado: " + itemOrcamento.getProduto_id());
        }
        if (produtoOptional.get().getProduto_cozinha() == 1) {
            itemOrcamento.setImprimir(1);
        } else {
            itemOrcamento.setImprimir(0);
        }
        log.info("Adicionando item ao orçamento: " + itemOrcamento);
        log.info("Orçamento número: " + num_orc);
        log.info("Observação: " + itemOrcamento.getObservacao());
        log.info("Imprimir: " + itemOrcamento.getImprimir());



        itensOrcamentoService.save(itemOrcamento);

        // atualizar o valor total do orcamento
        OrcamentoModel orcamentoModel = orcamentoService.findByNumOrc(num_orc);
        orcamentoModel.setValor(orcamentoModel.getValor() + itemOrcamento.getPreco_liquido());
        orcamentoService.update(orcamentoModel);

        return ResponseEntity.status(HttpStatus.OK).body("Item(s) adicionado com sucesso");
    }



}