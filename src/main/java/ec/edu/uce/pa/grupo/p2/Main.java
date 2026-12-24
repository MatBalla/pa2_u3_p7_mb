package ec.edu.uce.pa.grupo.p2;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.pa.grupo.p2.application.MatriculaService;
import ec.edu.uce.pa.grupo.p2.application.VehiculoService;
import ec.edu.uce.pa.grupo.p2.domain.model.Matricula;
import ec.edu.uce.pa.grupo.p2.domain.model.Vehiculo;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication{
    @Inject
    public MatriculaService matriculaService;

    @Inject
    public VehiculoService vehiculoService;


    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("Quarkus creado");

        Matricula matricula = this.matriculaService.buscar(1);
        System.out.println(matricula.getTicket());
        System.out.println(matricula.getLocalDateTime());



        return 0;
    }

}
