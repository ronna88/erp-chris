package br.com.ronna.erpchristian.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "Usuarios")
@Data
public class UsuarioModel
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String nome;
    @Column(name = "login")
    private String username;
    @Column(name = "senha")
    private String password;

}
