package ec.edu.uce.pa.grupo.p2.infrastructure.persistence.repository;

import ec.edu.uce.pa.grupo.p2.domain.model.Agencia;
import ec.edu.uce.pa.grupo.p2.domain.repository.AgenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AgenciaRepositoryImpl implements AgenciaRepository{
    @Inject
    private EntityManager entityManager;

    @Override
    public void guardar(Agencia agencia) {
        this.entityManager.persist(agencia);
    }

    @Override
    public Agencia buscar(Integer id) {
        return this.entityManager.find(Agencia.class, id);
    }

    @Override
    public void actualizar(Agencia agencia) {
        this.entityManager.merge(agencia);
    }

    @Override
    public void borrar(Integer id) {
        Agencia agencia = this.buscar(id);
        if(agencia!=null){
            this.entityManager.remove(agencia);
        }
    }

}
