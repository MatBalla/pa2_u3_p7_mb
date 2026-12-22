package ec.edu.uce.pa.grupo.p2.application;

import ec.edu.uce.pa.grupo.p2.domain.model.Matricula;
import ec.edu.uce.pa.grupo.p2.domain.repository.MatriculaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MatriculaService {

    @Inject
    public MatriculaRepository matriculaRepository;

    public void guardar(Matricula matricula){
        this.matriculaRepository.guardar(matricula);
    }
    public Matricula buscar(Integer id){
        return this.matriculaRepository.buscar(id);
    }
    public void actualizar(Matricula matricula){
        this.matriculaRepository.actualizar(matricula);
    }
    public void borrar(Integer id){
        this.matriculaRepository.borrar(id);
    }

}
