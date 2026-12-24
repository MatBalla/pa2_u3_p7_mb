package ec.edu.uce.pa.grupo.p2.domain.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="agencias")
public class Agencia {

    @Id
    @Column(name="agen_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name="agen_nombre")
    private String nombre;

    @Column(name="agen_direccion")
    private String direccion;

    //Clase Padre -> Agencia
    //Clase hija -> Vehiculo
    //Una agencia tiene muchos vehiculos
    //Muchos a uno
    @OneToMany(mappedBy = "agencia", cascade = CascadeType.PERSIST)
    private List<Vehiculo> vehiculos;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    

    public List<Vehiculo> getVehiculos() {
        return vehiculos;
    }



    public void setVehiculos(List<Vehiculo> vehiculos) {
        this.vehiculos = vehiculos;
    }

    @Override
    public String toString() {
        return "Agencia [id=" + id + ", nombre=" + nombre + ", direccion=" + direccion + "]";
    }

}
