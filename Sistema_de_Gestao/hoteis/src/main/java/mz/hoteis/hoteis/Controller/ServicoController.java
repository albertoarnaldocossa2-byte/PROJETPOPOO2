package mz.hoteis.hoteis.Controller;

import mz.hoteis.hoteis.Model.Servico;
import mz.hoteis.hoteis.Service.ServicoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Servicos")
public class ServicoController {

    private final ServicoService servicoService;

    public ServicoController(ServicoService servicoService) {
        this.servicoService = servicoService;
    }

    @PostMapping
    public Servico guardar(@RequestBody Servico servico) {
        return servicoService.guardar(servico);
    }

    @GetMapping
    public List<Servico> listarTodos() {
        return servicoService.listarTodos();
    }

    @GetMapping("/{idServico}")
    public Servico procurarPorId(@PathVariable Integer idServico) {
        return servicoService.procurarPorId(idServico);
    }

    @DeleteMapping("/{idServico}")
    public void eliminar(@PathVariable Integer idServico) {
        servicoService.eliminar(idServico);
    }
}