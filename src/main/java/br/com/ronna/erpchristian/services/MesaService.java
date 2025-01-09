package br.com.ronna.erpchristian.services;

import br.com.ronna.erpchristian.models.MesasModel;

import java.util.Optional;

public interface MesaService {

    Optional<MesasModel> findMesa(long num_pedido);

    void updateMesa(long num_orc, int num_mesa, int status);

    boolean isMesaOcupada(int numMesa);
}
