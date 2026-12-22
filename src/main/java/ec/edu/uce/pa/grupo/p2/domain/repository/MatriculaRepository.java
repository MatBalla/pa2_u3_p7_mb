package ec.edu.uce.pa.grupo.p2.domain.repository;

import ec.edu.uce.pa.grupo.p2.domain.model.Matricula;

public interface MatriculaRepository {

    public void guardar(Matricula matricula);
    public Matricula buscar(Integer id);
    public void actualizar(Matricula matricula);
    public void borrar(Integer id);

}
