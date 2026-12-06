package metafp.reservasspring.metafpreservasrestaurantes.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "restaurante")
public class Restaurante {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false)
    private Integer capacidad;

    @Column(name = "tipo_comida", length = 50)
    private String tipoComida;

    public Restaurante() {
    }

    public Restaurante(String nombre, Integer capacidad, String tipoComida) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.tipoComida = tipoComida;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Integer getCapacidad() { return capacidad; }
    public void setCapacidad(Integer capacidad) { this.capacidad = capacidad; }

    public String getTipoComida() { return tipoComida; }
    public void setTipoComida(String tipoComida) { this.tipoComida = tipoComida; }
}