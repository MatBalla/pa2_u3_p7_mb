package ec.edu.uce.pa.grupo.p2;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.pa.grupo.p2.application.AgenciaService;
import ec.edu.uce.pa.grupo.p2.application.MatriculaService;
import ec.edu.uce.pa.grupo.p2.application.VehiculoService;
import ec.edu.uce.pa.grupo.p2.domain.model.Agencia;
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

    @Inject
    public AgenciaService agenciaService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("Quarkus creado");

        Agencia a1 = new Agencia();
        a1.setNombre("Masseratti");
        a1.setDireccion("6 de diciembre");

        List<Vehiculo> vehiculosC1 = new ArrayList<>();

        
        Vehiculo v1 = new Vehiculo();
        v1.setMarca("Honda");
        v1.setModelo("Civic TypeR");
        v1.setPrecio(30000.0);
        v1.setAgencia(a1);
        vehiculosC1.add(v1);

        Vehiculo v2 = new Vehiculo();
        v2.setMarca("Nissan");
        v2.setModelo("Silvia");
        v2.setPrecio(20000.0);
        v2.setAgencia(a1);
        vehiculosC1.add(v2);

        Vehiculo v3 = new Vehiculo();
        v3.setMarca("Dodge");
        v3.setModelo("Challenger");
        v3.setPrecio(180000.0);
        v3.setAgencia(a1);
        vehiculosC1.add(v3);

         a1.setVehiculos(vehiculosC1);
        this.agenciaService.guardar(a1);



        




        return 0;
    }

}
