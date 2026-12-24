package ec.edu.uce.pa.grupo.p2.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehiculos")
public class Vehiculo {

    @Id
    @SequenceGenerator(name = "seq_vehiculos", sequenceName = "seq_vehiculos", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_vehiculos")
    @Column(name = "vehi_id")
    private Integer id;

    @Column(name="vehi_marca")
    private String marca;

    @Column(name="vehi_modelo")
    private String modelo;

    @Column(name="vehi_precio")
    private Double precio;

    //Clase Padre -> Agencia
    //Clase hija -> Vehiculo
    //Una agencia tiene muchos vehiculos
    //Uno a muchos

    @ManyToOne
    @JoinColumn(name = "agen_id_vehiculo")
    private Agencia agencia;

    

    public Integer getId() {
        return id;
    }



    public void setId(Integer id) {
        this.id = id;
    }



    public String getMarca() {
        return marca;
    }



    public void setMarca(String marca) {
        this.marca = marca;
    }



    public String getModelo() {
        return modelo;
    }



    public void setModelo(String modelo) {
        this.modelo = modelo;
    }



    public Double getPrecio() {
        return precio;
    }



    public void setPrecio(Double precio) {
        this.precio = precio;
    }


    public Agencia getAgencia() {
        return agencia;
    }

    public void setAgencia(Agencia agencia) {
        this.agencia = agencia;
    }


    @Override
    public String toString() {
        return "Vehiculo [id=" + id + ", marca=" + marca + ", modelo=" + modelo + ", precio=" + precio + "]";
    }



}
