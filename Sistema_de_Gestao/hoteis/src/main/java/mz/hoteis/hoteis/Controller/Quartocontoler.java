package mz.hoteis.hoteis.Controller;
import mz.hoteis.hoteis.Model.Quarto;
import mz.hoteis.hoteis.Service.QuartoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Quartos")

public class Quartocontoler {

 private final QuartoService quartoService;

 public Quartocontoler(QuartoService quartoService){
     this.quartoService = quartoService;
 }

 @PostMapping
    public Quarto guardar(@RequestBody Quarto quarto){
     return quartoService.guardar(quarto);
 }

 @GetMapping
    public List<Quarto> ListarTodos(){
     return quartoService.listarTodos();
 }

 @DeleteMapping("/{numeroQuarto}")
    public void eliminar(@PathVariable Integer numeroQuarto){
     quartoService.eliminar(numeroQuarto);
 }
}
