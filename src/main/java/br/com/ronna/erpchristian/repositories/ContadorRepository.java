package br.com.ronna.erpchristian.repositories;

import br.com.ronna.erpchristian.models.ContadorModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

public interface ContadorRepository extends JpaRepository<ContadorModel, Long> {

    @Query(value = "SELECT num_venda FROM Contador", nativeQuery = true)
    long findContador();

    @Modifying
    @Transactional
    @Query(value = "UPDATE Contador SET num_venda = ?1", nativeQuery = true)
    void saveContador(long l);
}
