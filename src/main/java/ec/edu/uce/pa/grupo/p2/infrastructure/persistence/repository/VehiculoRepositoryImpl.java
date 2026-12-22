package ec.edu.uce.pa.grupo.p2.infrastructure.persistence.repository;

import ec.edu.uce.pa.grupo.p2.domain.model.Vehiculo;
import ec.edu.uce.pa.grupo.p2.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoRepositoryImpl implements VehiculoRepository{
    @Inject
    private EntityManager entityManager;

    @Override
    public void guardar(Vehiculo vehiculo) {
        this.entityManager.persist(vehiculo);
    }

    @Override
    public Vehiculo buscar(Integer id) {
        return this.entityManager.find(Vehiculo.class, id);
    }

    @Override
    public void actualizar(Vehiculo vehiculo) {
        this.entityManager.merge(vehiculo);
    }

    @Override
    public void borrar(Integer id) {
        Vehiculo vehiculo = this.buscar(id);
        if(vehiculo!=null){
            this.entityManager.remove(vehiculo);
        }
    }

}
