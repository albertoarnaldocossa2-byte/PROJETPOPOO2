package mz.hoteis.hoteis.Service;
import mz.hoteis.hoteis.Model.Cliente;
import mz.hoteis.hoteis.Repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ClienteService {
    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository){
        this.clienteRepository = clienteRepository;
    }

    public Cliente guardar(Cliente cliente){
        return clienteRepository.save(cliente);
    }

    public List<Cliente> listarTodos(){
        return clienteRepository.findAll();
    }

    public Cliente procurarPorId(Integer IdPessoa){
        return clienteRepository.findById(IdPessoa).orElse(null);
    }

    public void eliminar(Integer IdPessoa){
        clienteRepository.deleteById(IdPessoa);
    }

}
