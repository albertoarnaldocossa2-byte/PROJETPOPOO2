package mz.hoteis.hoteis.Service;


import mz.hoteis.hoteis.Model.Reserva;
import mz.hoteis.hoteis.Repository.ReservaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReservaService {
    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository){
        this.reservaRepository = reservaRepository;
    }
    public Reserva guardar(Reserva reserva){
        return reservaRepository.save(reserva);
    }

    public List<Reserva> listarTodas(){
        return reservaRepository.findAll();
    }

    public Reserva procurarPorId(Integer IdReserva){
        return reservaRepository.findById(IdReserva).orElse(null);
    }

    public void eliminar(Integer IdReserva){
        reservaRepository.deleteById(IdReserva);
    }
}
