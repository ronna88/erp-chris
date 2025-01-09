package br.com.ronna.erpchristian.repositories;

import br.com.ronna.erpchristian.models.ItemOrcamentoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Set;

public interface ItensOrcamentoRepository extends JpaRepository<ItemOrcamentoModel, Long> {

    @Query(value = "SELECT * FROM item_orcamento io WHERE io.pedido_id = ?1", nativeQuery = true)
    Set<ItemOrcamentoModel> findByPedidoId(long pedidoId);
}
