package ec.edu.uce.pa.grupo.p2;

import java.time.LocalDateTime;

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
/*
        Vehiculo v1 = new Vehiculo();
        v1.setMarca("Mitsubishi");
        v1.setModelo("Lancer Evolution IX");
        v1.setPrecio(30.000);
        this.vehiculoService.guardar(v1);


        Vehiculo v2 = new Vehiculo();
        v2.setMarca("Nissan");
        v2.setModelo("GTR");
        v2.setPrecio(500.000);
        //this.vehiculoService.guardar(v2);

        Matricula m1 = new Matricula();
        m1.setTicket(002);
        m1.setLocalDateTime(LocalDateTime.now());
        m1.setVehiculo(v2);
        this.matriculaService.guardar(m1);
 */


        Vehiculo vehiculo = this.vehiculoService.buscar(1);
        System.out.println(vehiculo.toString());

        Matricula matricula = this.matriculaService.buscar(1);
        System.out.println(matricula.toString());


        return 0;
    }

}
