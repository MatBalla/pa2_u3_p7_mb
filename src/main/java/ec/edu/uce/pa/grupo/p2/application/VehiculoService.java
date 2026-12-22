package ec.edu.uce.pa.grupo.p2.application;

import ec.edu.uce.pa.grupo.p2.domain.model.Vehiculo;
import ec.edu.uce.pa.grupo.p2.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoService {

    @Inject
    public VehiculoRepository vehiculoRepository;

    public void guardar(Vehiculo vehiculo){
        this.vehiculoRepository.guardar(vehiculo);
    }
    public Vehiculo buscar(Integer id){
        return this.vehiculoRepository.buscar(id);
    }
    public void actualizar(Vehiculo vehiculo){
        this.vehiculoRepository.actualizar(vehiculo);
    }
    public void borrar(Integer id){
        this.vehiculoRepository.borrar(id);
    }
}
