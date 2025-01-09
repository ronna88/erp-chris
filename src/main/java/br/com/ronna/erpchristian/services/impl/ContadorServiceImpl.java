package br.com.ronna.erpchristian.services.impl;

import br.com.ronna.erpchristian.repositories.ContadorRepository;
import br.com.ronna.erpchristian.services.ContadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ContadorServiceImpl implements ContadorService {

    @Autowired
    private ContadorRepository contadorRepository;

    @Override
    public long getContador() {
        return contadorRepository.findContador();
    }

    @Override
    public void save(long l) {
        contadorRepository.saveContador(l);
    }
}
