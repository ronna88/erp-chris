package br.com.ronna.erpchristian.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import jakarta.persistence.Id;

@Entity
@Data
@Table(name = "Produto")
public class ProdutoModel {

    @Id
    private int id;

    private String nome;

    private double preco_vista;

    private String cod_barras;

    private String grupo_nome;

    private String subgrupo_nome;

    private int grupo_id;

    private String unidade;

    private String icms;

    private char por_substituicao;

    private int ipi;

    private int cfop;

    private int cst_entrada;

    private int cst_saida;

    private int ncm;

    private int pis;

    private int cofins;

    private int produto_cozinha;

    private int exibe_obs_app;






    @Override
    public String toString() {
        return "Produto{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cod_barras='" + cod_barras + '\'' +
                '}';
    }

}
