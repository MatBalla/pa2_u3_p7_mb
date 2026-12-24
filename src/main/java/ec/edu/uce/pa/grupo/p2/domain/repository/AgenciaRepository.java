package ec.edu.uce.pa.grupo.p2.domain.repository;

import ec.edu.uce.pa.grupo.p2.domain.model.Agencia;

public interface AgenciaRepository {

    public void guardar(Agencia agencia);
    public Agencia buscar(Integer id);
    public void actualizar(Agencia agencia);
    public void borrar(Integer id);

}
