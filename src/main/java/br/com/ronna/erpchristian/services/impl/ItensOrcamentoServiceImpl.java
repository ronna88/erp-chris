package br.com.ronna.erpchristian.services.impl;

import br.com.ronna.erpchristian.models.ItemOrcamentoModel;
import br.com.ronna.erpchristian.repositories.ItensOrcamentoRepository;
import br.com.ronna.erpchristian.services.ItensOrcamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class ItensOrcamentoServiceImpl implements ItensOrcamentoService {

    @Autowired
    private ItensOrcamentoRepository itensOrcamentoRepository;

    @Override
    public Set<ItemOrcamentoModel> listarItensOrcamento(long pedidoId) {
        return itensOrcamentoRepository.findByPedidoId(pedidoId);
    }

    @Override
    public void save(ItemOrcamentoModel itemOrcamentoModel) {
        itensOrcamentoRepository.save(itemOrcamentoModel);
    }
}
