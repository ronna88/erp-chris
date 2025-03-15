package br.com.ronna.erpchristian.repositories;


import br.com.ronna.erpchristian.models.UsuarioModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository  extends JpaRepository<UsuarioModel, Integer> {

    Optional<UsuarioModel> findByUsername(String username);

    Optional<UsuarioModel> findById(Long userId);

}
