package br.com.ronna.erpchristian.models;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "[ItensOrcamento]")
public class ItemOrcamentoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private double quantidade;

    private double preco_unitario;

    private long pedido_id; // num_orc

    private long produto_id;

    private String descricao; // descricao_produto

    private String icms; //

    private double preco_liquido;

    private String status;

    private double custo;

    private int entrega = 0;

    private double tamanho = 0.0;

    private int tamanho_quantidade = 0;

    private int imprimir = 0;

    private int id_itens_monitor_preparo = 0;

    private String senha ="0";

    private double valor_pago = 0.00;

    private String observacao;
}
