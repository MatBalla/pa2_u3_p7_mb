package ec.edu.uce.pa.grupo.p2.domain.repository;

import ec.edu.uce.pa.grupo.p2.domain.model.Vehiculo;

public interface VehiculoRepository {

    public void guardar(Vehiculo vehiculo);
    public Vehiculo buscar(Integer id);
    public void actualizar(Vehiculo vehiculo);
    public void borrar(Integer id);

}
