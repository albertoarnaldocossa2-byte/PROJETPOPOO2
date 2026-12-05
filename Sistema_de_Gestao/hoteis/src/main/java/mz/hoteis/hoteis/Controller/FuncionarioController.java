package mz.hoteis.hoteis.Controller;

import mz.hoteis.hoteis.Model.Funcionario;
import mz.hoteis.hoteis.Service.FuncionarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Funcionarios")
public class FuncionarioController {

    private final FuncionarioService funcionarioService;

    public FuncionarioController(FuncionarioService funcionarioService) {
        this.funcionarioService = funcionarioService;
    }

    @PostMapping
    public Funcionario guardar(@RequestBody Funcionario funcionario) {
        return funcionarioService.guardar(funcionario);
    }

    @GetMapping
    public List<Funcionario> listarTodos() {
        return funcionarioService.listarTodos();
    }

    @GetMapping("/{idPessoa}")
    public Funcionario procurarPorId(@PathVariable Integer idPessoa) {
        return funcionarioService.ProcurarPorId(idPessoa);
    }

    @DeleteMapping("/{idPessoa}")
    public void eliminar(@PathVariable Integer idPessoa) {
        funcionarioService.eliminar(idPessoa);
    }
}
