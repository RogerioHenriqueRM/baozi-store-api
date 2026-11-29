package br.com.baozistore.controller;
import br.com.baozistore.model.Pedido;
import br.com.baozistore.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/pedidos")
public class PedidoController {
    private final PedidoService service;
    public PedidoController(PedidoService service) { this.service = service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Pedido criar(@Valid @RequestBody Pedido pedido) { pedido.setId(null); return service.criar(pedido); }
    @GetMapping public List<Pedido> listar() { return service.listar(); }
    @GetMapping("/{id}") public Pedido buscar(@PathVariable Long id) { return service.buscar(id); }
    @PutMapping("/{id}") public Pedido atualizar(@PathVariable Long id, @Valid @RequestBody Pedido dados) { return service.atualizar(id, dados); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable Long id) { service.excluir(id); }
}
