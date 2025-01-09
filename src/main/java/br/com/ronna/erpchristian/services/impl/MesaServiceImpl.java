package br.com.ronna.erpchristian.services.impl;

import br.com.ronna.erpchristian.models.MesasModel;
import br.com.ronna.erpchristian.repositories.MesasRepository;
import br.com.ronna.erpchristian.services.MesaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MesaServiceImpl implements MesaService {

    @Autowired
    private MesasRepository mesasRepository;

    @Override
    public Optional<MesasModel> findMesa(long num_pedido) {
        return mesasRepository.findById(num_pedido);
    }

    @Override
    public void updateMesa(long num_pedido, int num_mesa,  int status) {
        // TODO Auto-generated method stub
        mesasRepository.saveMesa(num_pedido, num_mesa, status);
    }

    @Override
    public boolean isMesaOcupada(int numMesa) {
       if (mesasRepository.isMesaOcupada(numMesa) == 1){
              return true;
        } else {
            return false;
       }
    }
}
