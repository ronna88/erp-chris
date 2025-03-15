package br.com.ronna.erpchristian.repositories;

import br.com.ronna.erpchristian.models.MesasModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

public interface MesasRepository extends JpaRepository<MesasModel, Long> {

    @Query(value = "SELECT numero_mesa FROM Mesa where num_pedido =?1", nativeQuery = true)
    Integer findMesaByPedido(long num_pedido);

    @Query(value = "SELECT num_pedido FROM Mesa where numero_mesa = ?1", nativeQuery = true)
    long getPedido(int num_mesa);


    @Transactional
    @Modifying
    @Query(value = "UPDATE Mesa SET num_pedido = ?1, status = ?3 WHERE numero_mesa = ?2", nativeQuery = true)
    void saveMesa(long l, int num_mesa, int status);

    @Query(value = "SELECT status FROM Mesa WHERE numero_mesa = ?1", nativeQuery = true)
    int isMesaOcupada(int numMesa);

    @Query(value = "SELECT * FROM Mesa", nativeQuery = true)
    Set<MesasModel> listarMesas();
}
