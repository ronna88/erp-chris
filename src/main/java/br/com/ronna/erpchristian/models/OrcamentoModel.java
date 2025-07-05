package br.com.ronna.erpchristian.models;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "Orcamento")
public class OrcamentoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSS")
    private LocalDateTime data_pedido;

    private double valor;

    private int cliente_id; // 0

    private long num_orc; // num_venda -> contador

    private String forma_pagamento; // A VISTA

    private int tipo_venda; // 0

    private String status; // A

    private long id_vendedor; // id do usuario logado

    private String nome_vendedor; // nome do usuario logado

    private String observacao;

    private double mao_de_obra; // 0.00

    private int comanda; // num_mesa

    private int entregar; // 0

    private int orcamento_aberto; // 0

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSS")
    private LocalDateTime data_ultima_alteracao;

    private String conferido; // NAO

    private int transportadora; // 0

    private double custo_insumo; // 0.00

    private double custo_produto; // 0.00

    private double custo_servico; // 0.00

}
