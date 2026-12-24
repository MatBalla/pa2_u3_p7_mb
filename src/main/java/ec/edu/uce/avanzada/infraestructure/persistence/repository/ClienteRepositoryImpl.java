package ec.edu.uce.avanzada.infraestructure.persistence.repository;

import ec.edu.uce.avanzada.domain.model.Cliente;
import ec.edu.uce.avanzada.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ClienteRepositoryImpl implements ClienteRepository{

    @Inject
    private EntityManager entityManager;

    @Override
    public void guardar(Cliente Cliente) {
       this.entityManager.persist(Cliente);
    }

    @Override
    public Cliente buscar(Integer id) {
        return this.entityManager.find(Cliente.class, id);
    }

    @Override
    public void actualizar(Cliente cliente) {
        this.entityManager.merge(cliente);
    }

    @Override
    public void borrar(Integer id) {
       Cliente cliente = this.buscar(id);
       if(cliente != null){
        this.entityManager.remove(cliente);
       }
    }

}
