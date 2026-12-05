package mz.hoteis.hoteis.Service;
import mz.hoteis.hoteis.Model.Servico;
import mz.hoteis.hoteis.Repository.ServicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicoService {

    private final ServicoRepository servicoRepository;

    public ServicoService(ServicoRepository servicoRepository){
        this.servicoRepository = servicoRepository;
    }

    public Servico guardar(Servico servico){
        return servicoRepository.save(servico);
    }

    public List<Servico> listarTodos(){
        return servicoRepository.findAll();
    }

    public Servico procurarPorId(Integer IdServico){
        return servicoRepository.findById(IdServico).orElse(null);
    }
    public void eliminar(Integer IdServico){
        servicoRepository.deleteById(IdServico);
    }
}
