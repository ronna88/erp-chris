package br.com.ronna.erpchristian.services;

import br.com.ronna.erpchristian.models.ItemOrcamentoModel;

import java.util.Set;

public interface ItensOrcamentoService {
    Set<ItemOrcamentoModel> listarItensOrcamento(long pedidoId);

    void save(ItemOrcamentoModel itemOrcamentoModel);
}
