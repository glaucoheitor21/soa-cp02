package br.com.fiap3ESPF.checkpoint2.service;

import br.com.fiap3ESPF.checkpoint2.model.Pedido;
import br.com.fiap3ESPF.checkpoint2.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository repository;

    public List<Pedido> listarTodos() {
        return repository.findAll();
    }

    public Optional<Pedido> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Pedido criar(Pedido pedido) {
        return repository.save(pedido);
    }

    public Optional<Pedido> atualizar(Long id, Pedido pedidoAtualizado) {
        return repository.findById(id).map(pedido -> {
            pedido.setClienteNome(pedidoAtualizado.getClienteNome());
            pedido.setValorTotal(pedidoAtualizado.getValorTotal());
            return repository.save(pedido);
        });
    }

    public boolean deletar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}