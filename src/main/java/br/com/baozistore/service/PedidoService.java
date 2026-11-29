package br.com.baozistore.service;

import br.com.baozistore.exception.RecursoNaoEncontradoException;
import br.com.baozistore.model.Pedido;
import br.com.baozistore.repository.ClienteRepository;
import br.com.baozistore.repository.PedidoRepository;
import br.com.baozistore.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PedidoService {
    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoService(PedidoRepository pedidoRepository, ClienteRepository clienteRepository, ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }
    public Pedido criar(Pedido pedido) {
        validarReferencias(pedido);
        return pedidoRepository.save(pedido);
    }
    public List<Pedido> listar() { return pedidoRepository.findAll(); }
    public Pedido buscar(Long id) {
        return pedidoRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Pedido não encontrado: " + id));
    }
    public Pedido atualizar(Long id, Pedido dados) {
        Pedido atual = buscar(id);
        dados.setId(atual.getId());
        validarReferencias(dados);
        return pedidoRepository.save(dados);
    }
    public void excluir(Long id) { pedidoRepository.delete(buscar(id)); }
    private void validarReferencias(Pedido pedido) {
        if (!clienteRepository.existsById(pedido.getClienteId())) throw new RecursoNaoEncontradoException("Cliente não encontrado: " + pedido.getClienteId());
        if (!produtoRepository.existsById(pedido.getProdutoId())) throw new RecursoNaoEncontradoException("Produto não encontrado: " + pedido.getProdutoId());
    }
}
