package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Pedido;

public interface PedidoRepository {

    public void guardar(Pedido pedido);
    public Pedido buscar(Integer id);
    public void actualizar(Pedido pedido);
    public void borrar(Integer id);

}
