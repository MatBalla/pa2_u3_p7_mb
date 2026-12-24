package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Cliente;

public interface ClienteRepository {

    public void guardar(Cliente Cliente);
    public Cliente buscar(Integer id);
    public void actualizar(Cliente cliente);
    public void borrar(Integer id);

}
