package br.com.ronna.erpchristian.services.impl;

import br.com.ronna.erpchristian.models.OrcamentoModel;
import br.com.ronna.erpchristian.repositories.OrcamentoRepository;
import br.com.ronna.erpchristian.services.OrcamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class OrcamentoServiceImpl implements OrcamentoService {

    @Autowired
    private OrcamentoRepository orcamentoRepository;

    @Override
    public void save(OrcamentoModel orcamentoModel) {
        // TODO Auto-generated method stub
        orcamentoRepository.save(orcamentoModel);
    }

    @Override
    public void update(OrcamentoModel orcamentoModel) {
        // TODO Auto-generated method stub
        orcamentoRepository.save(orcamentoModel);
    }

    @Override
    public Set<OrcamentoModel> findAllOpen() {
        return orcamentoRepository.findAllOpen();
    }

    @Override
    public OrcamentoModel findByNumOrc(long numOrc) {
        return orcamentoRepository.findByNumOrc(numOrc);
    }

    @Override
    public OrcamentoModel findByComanda(int numMesa) {
        return orcamentoRepository.findByComanda(numMesa);
    }

    @Override
    public boolean isOrcamentoAberto(int numOrc) {
        return orcamentoRepository.isOrcamentoAberto(numOrc).equals("A");
    }

    @Override
    public boolean exists(long numOrc) {

        if (orcamentoRepository.existsByNum_orc(numOrc) == 0) {
            return false;
        }
        return true;
    }
}
