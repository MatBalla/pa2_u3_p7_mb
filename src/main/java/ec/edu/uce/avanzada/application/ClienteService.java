package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Cliente;
import ec.edu.uce.avanzada.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ClienteService {
    @Inject
    private ClienteRepository clienteRepository;

    public void guardar(Cliente Cliente){
        this.clienteRepository.guardar(Cliente);
    }
    public Cliente buscar(Integer id){
        return this.clienteRepository.buscar(id);
    }
    public void actualizar(Cliente cliente){
        this.clienteRepository.actualizar(cliente);
    }
    public void borrar(Integer id){
        this.clienteRepository.borrar(id);
    }

}
