package br.com.ronna.erpchristian.controllers;

import br.com.ronna.erpchristian.services.MesaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/mesas")
public class MesasController {

    @Autowired
    MesaService mesaService;

    @GetMapping("/listar")
    public ResponseEntity<Object> listarMesas() {
        return ResponseEntity.status(HttpStatus.OK).body(mesaService.listarMesas());
    }

    @GetMapping("/{num_mesa}")
    public ResponseEntity<Object> getMesaPedido(@PathVariable int num_mesa) {
        return ResponseEntity.status(HttpStatus.OK).body(mesaService.getNumPedido(num_mesa));
    }

    @GetMapping("/pedido/{num_pedido}")
    public ResponseEntity<Object> getMesaByPedido(@PathVariable long num_pedido) {
        if(mesaService.findMesaByPedido(num_pedido) == -1) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Não encontrada Mesa com esse pedido!");
        }
        return ResponseEntity.status(HttpStatus.OK).body(mesaService.findMesaByPedido(num_pedido));
    }
}
