package br.com.ronna.erpchristian.services;

import br.com.ronna.erpchristian.models.OrcamentoModel;

import java.util.Set;

public interface OrcamentoService {

    void save(OrcamentoModel orcamentoModel);

    void update(OrcamentoModel orcamentoModel);

    Set<OrcamentoModel> findAllOpen();

    OrcamentoModel findByNumOrc(long numOrc);

    OrcamentoModel findByComanda(int numMesa);

    boolean isOrcamentoAberto(int numOrc);

    boolean exists(long numOrc);
}
