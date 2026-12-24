package ec.edu.uce.pa.grupo.p2.application;

import ec.edu.uce.pa.grupo.p2.domain.model.Agencia;
import ec.edu.uce.pa.grupo.p2.domain.repository.AgenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AgenciaService {
    @Inject
    private AgenciaRepository agenciaRepository;

    public void guardar(Agencia agencia){
        this.agenciaRepository.guardar(agencia);
    }
    public Agencia buscar(Integer id){
        return this.agenciaRepository.buscar(id);
    }
    public void actualizar(Agencia agencia){
        this.agenciaRepository.actualizar(agencia);
    }
    public void borrar(Integer id){
        this.agenciaRepository.borrar(id);
    }

}
