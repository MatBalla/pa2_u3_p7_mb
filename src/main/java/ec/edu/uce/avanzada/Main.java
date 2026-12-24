package ec.edu.uce.avanzada;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.avanzada.application.ClienteService;
import ec.edu.uce.avanzada.application.PasaporteService;
import ec.edu.uce.avanzada.application.PedidoService;
import ec.edu.uce.avanzada.application.PersonaService;
import ec.edu.uce.avanzada.domain.model.Cliente;
import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.domain.model.Pedido;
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

    @Inject
    private PedidoService pedidoService;

    @Inject ClienteService clienteService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("Quarkus creada");
        
       List<Pedido> pedidos1 = new ArrayList<>();
       
       Cliente c1 = new Cliente();
       c1.setNombre("Juan");
       c1.setCedula("171921988");
       c1.setPedidos(pedidos1); 
       this.clienteService.guardar(c1);
       
       Pedido p1 = new Pedido();
       p1.setCliente(c1);
       p1.setFecha(LocalDate.now());
       p1.setNumero("1");
       pedidos1.add(p1);
       this.pedidoService.guardar(p1);

       Pedido p2 = new Pedido();
       p2.setCliente(c1);
       p2.setFecha(LocalDate.now());
       p2.setNumero("2");
       pedidos1.add(p2);
       this.pedidoService.guardar(p2);

       Pedido p3 = new Pedido();
       p3.setCliente(c1);
       p3.setFecha(LocalDate.now());
       p3.setNumero("3");
       pedidos1.add(p3);
       this.pedidoService.guardar(p3);
    

        return 0;
    }

}
