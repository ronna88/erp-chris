package br.com.ronna.erpchristian.services;

import br.com.ronna.erpchristian.models.MesasModel;

import java.util.Optional;
import java.util.Set;

public interface MesaService {

    Optional<MesasModel> findMesa(long num_pedido);

    void updateMesa(long num_orc, int num_mesa, int status);

    boolean isMesaOcupada(int numMesa);

    Set<MesasModel> listarMesas();

    Long getNumPedido(int numMesa);

    int findMesaByPedido(long numPedido);
}
