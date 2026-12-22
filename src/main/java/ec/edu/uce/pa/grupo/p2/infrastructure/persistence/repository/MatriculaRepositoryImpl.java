package ec.edu.uce.pa.grupo.p2.infrastructure.persistence.repository;

import ec.edu.uce.pa.grupo.p2.domain.model.Matricula;
import ec.edu.uce.pa.grupo.p2.domain.repository.MatriculaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MatriculaRepositoryImpl implements MatriculaRepository{
    @Inject
    private EntityManager entityManager;

    @Override
    public void guardar(Matricula matricula) {
        this.entityManager.persist(matricula);
    }

    @Override
    public Matricula buscar(Integer id) {
        return this.entityManager.find(Matricula.class, id);
    }

    @Override
    public void actualizar(Matricula matricula) {
        this.entityManager.merge(matricula);
    }

    @Override
    public void borrar(Integer id) {
        Matricula matricula = this.buscar(id);
        if(matricula !=null){
            this.entityManager.remove(matricula);
        }
    }

}
