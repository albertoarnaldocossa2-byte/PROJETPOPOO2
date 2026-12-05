package mz.hoteis.hoteis.Controller;

import mz.hoteis.hoteis.Model.Cliente;
import mz.hoteis.hoteis.Service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

    @RestController
    @RequestMapping("/Clientes")
    public class ClienteController {

        private final ClienteService clienteService;

        public ClienteController(ClienteService clienteService) {
            this.clienteService = clienteService;
        }

        @PostMapping
        public Cliente guardar(@RequestBody Cliente cliente) {
            return clienteService.guardar(cliente);
        }

        @GetMapping
        public List<Cliente> listarTodos() {
            return clienteService.listarTodos();
        }

        @GetMapping("/{idPessoa}")
        public Cliente procurarPorId(@PathVariable Integer idPessoa) {
            return clienteService.procurarPorId(idPessoa);
        }

        @DeleteMapping("/{idPessoa}")
        public void eliminar(@PathVariable Integer idPessoa) {
            clienteService.eliminar(idPessoa);
        }
    }

