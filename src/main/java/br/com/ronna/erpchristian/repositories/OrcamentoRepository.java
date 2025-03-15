package br.com.ronna.erpchristian.repositories;

import br.com.ronna.erpchristian.models.OrcamentoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Set;

public interface OrcamentoRepository extends JpaRepository<OrcamentoModel, Long> {
    @Query(value = "SELECT o.num_orcamento FROM orcamento o", nativeQuery = true)
    OrcamentoModel findOrcamento();

    @Transactional
    @Modifying
    @Query(value = "UPDATE orcamento o SET o.valor = ?1, o.data_ultima_alteracao = ?2 WHERE o.id = ?3", nativeQuery = true)
    void updateOrcamento(double orcamentoValor, LocalDateTime orcamentoDataUltimaAlteracao, long orcamentoId);

    @Query(value = "SELECT * FROM orcamento o WHERE o.status = 'A'", nativeQuery = true)
    Set<OrcamentoModel> findAllOpen();

    @Query(value = "SELECT * FROM orcamento o WHERE o.num_orc = ?1", nativeQuery = true)
    OrcamentoModel findByNumOrc(long numOrc);

    @Query(value = "SELECT * FROM orcamento o WHERE o.comanda = ?1", nativeQuery = true)
    OrcamentoModel findByComanda(int numMesa);

    @Query(value = "SELECT o.status FROM orcamento o WHERE o.num_orc = ?1", nativeQuery = true)
    String isOrcamentoAberto(int numOrc);

    @Query(value = "SELECT CASE WHEN COUNT(o.num_orc) > 0 THEN 1 ELSE 0 END FROM orcamento o WHERE o.num_orc = ?1", nativeQuery = true)
    Integer existsByNum_orc(long numOrc);



}
