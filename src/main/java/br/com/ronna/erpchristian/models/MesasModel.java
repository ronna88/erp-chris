package br.com.ronna.erpchristian.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "Mesa")
public class MesasModel {

    @Id
    private int id;

    private int num_pedido;
    @Column(name = "numero_mesa")
    private int num_mesa;

    private int status; // quais são os status? 0 = livre, 1 = ocupado

}
