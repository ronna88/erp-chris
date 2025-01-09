package br.com.ronna.erpchristian.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class ContadorModel {

    @Id
    private long id = 1L;

    private long num_venda;

}
