package mz.hoteis.hoteis.Service;
import mz.hoteis.hoteis.Model.Funcionario;
import mz.hoteis.hoteis.Repository.FuncionarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FuncionarioService {

    private final FuncionarioRepository funcionarioRepository;

    public FuncionarioService(FuncionarioRepository funcionarioRepository){
        this.funcionarioRepository = funcionarioRepository;
    }

    public Funcionario guardar(Funcionario funcionario){
        return funcionarioRepository.save(funcionario);
    }

    public List<Funcionario> listarTodos(){
        return funcionarioRepository.findAll();
    }

    public Funcionario ProcurarPorId(Integer IdPessoa){
        return funcionarioRepository.findById(IdPessoa).orElse(null);
    }

    public void eliminar(Integer IdPessoa){
        funcionarioRepository.deleteById(IdPessoa);
    }
}
