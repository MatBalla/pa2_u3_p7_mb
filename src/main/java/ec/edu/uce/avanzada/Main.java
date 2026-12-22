package ec.edu.uce.avanzada;

import java.time.LocalDateTime;

import ec.edu.uce.avanzada.application.PasaporteService;
import ec.edu.uce.avanzada.application.PersonaService;
import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.domain.model.Persona;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication{

    @Inject
    private PersonaService personaService;

    @Inject
    private PasaporteService pasaporteService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("Quarkus creada");

        //Insertar una persona sin pasaporte
        /*
        Persona p1 = new Persona();
        p1.setCedula("1750114603");
        p1.setNombre("Edison");
        this.personaService.insertar(p1);
         */

        //Insertar persona con pasaporte
        /*
         Persona p2 = new Persona();
        p2.setCedula("1734523434");
        p2.setNombre("Pedro");
        //this.personaService.insertar(p2); //comento pero tengo que generarun desencadenamiento en cascada

        Pasaporte pas2 = new Pasaporte();
        pas2.setFechaEmision(LocalDateTime.now());
        pas2.setNumero("efnjrkjsjn123123");
        pas2.setPersona(p2);
        this.pasaporteService.insertar(pas2);
         */
        /*
        Persona persona = this.personaService.buscarId(2);
        System.out.println(persona.toString());
         */
        
        Pasaporte pass = this.pasaporteService.buscarId(2);
        System.out.println(pass.toString());



        return 0;
    }

}
