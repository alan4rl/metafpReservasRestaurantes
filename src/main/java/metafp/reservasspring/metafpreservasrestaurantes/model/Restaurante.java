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

    // Añadimos el apartado de comensales actuales
    @Column(name = "comensales_actuales", nullable = false, columnDefinition = "integer default 0")
    private Integer comensalesActuales = 0;

    public Restaurante() {
    }

    public Restaurante(String nombre, Integer capacidad, String tipoComida) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.tipoComida = tipoComida;
        this.comensalesActuales = 0; // Se inicializa a 0 siempre
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Integer getCapacidad() { return capacidad; }
    public void setCapacidad(Integer capacidad) { this.capacidad = capacidad; }

    public String getTipoComida() { return tipoComida; }
    public void setTipoComida(String tipoComida) { this.tipoComida = tipoComida; }

    // Getters y Setters del nuevo campo
    public Integer getComensalesActuales() { return comensalesActuales; }
    public void setComensalesActuales(Integer comensalesActuales) { this.comensalesActuales = comensalesActuales; }
}