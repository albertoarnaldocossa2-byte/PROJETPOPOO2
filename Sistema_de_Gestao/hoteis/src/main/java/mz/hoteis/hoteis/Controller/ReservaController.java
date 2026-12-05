package mz.hoteis.hoteis.Controller;

import mz.hoteis.hoteis.Model.Reserva;
import mz.hoteis.hoteis.Service.ReservaService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/Reservas")

public class ReservaController {
    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @PostMapping
    public Reserva reserva(@RequestBody Reserva reserva){
        return reservaService.guardar(reserva);
    }
    @GetMapping
    public List<Reserva> ListarReservas(){
        return reservaService.listarTodas();
    }

    @GetMapping("/{IdReserva}")
    public Reserva ListarReservasPorId(@PathVariable("IdReserva") Integer IdReserva){
        return reservaService.procurarPorId(IdReserva);
    }

    @DeleteMapping("/{IdReserva}")
    public void eliminar(@PathVariable Integer idReserva){
        reservaService.eliminar(idReserva);
    }

}
