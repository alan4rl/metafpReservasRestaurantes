package metafp.reservasspring.metafpreservasrestaurantes.controller;

import metafp.reservasspring.metafpreservasrestaurantes.model.Restaurante;
import metafp.reservasspring.metafpreservasrestaurantes.repository.RestauranteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/restaurantes")
public class RestauranteController {

    @Autowired
    private RestauranteRepository restauranteRepository;

    // Crear un restaurante
    @PostMapping
    public ResponseEntity<Restaurante> crearRestaurante(@RequestBody Restaurante restaurante) {
        restaurante.setComensalesActuales(0);
        Restaurante nuevoRestaurante = restauranteRepository.save(restaurante);
        return new ResponseEntity<>(nuevoRestaurante, HttpStatus.CREATED);
    }

    // Listar todos los restaurantes
    @GetMapping
    public List<Restaurante> listarRestaurantes() {
        return restauranteRepository.findAll();
    }

    // Listar un restaurante por id
    @GetMapping("/{id}")
    public ResponseEntity<Restaurante> obtenerRestaurante(@PathVariable UUID id) {
        Optional<Restaurante> restaurante = restauranteRepository.findById(id);
        return restaurante.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Modificar un restaurante (sólo capacidad y tipo de comida)
    @PutMapping("/{id}")
    public ResponseEntity<Restaurante> actualizarRestaurante(@PathVariable UUID id, @RequestBody Restaurante detallesRestaurante) {
        Optional<Restaurante> restauranteOpcional = restauranteRepository.findById(id);

        if (restauranteOpcional.isPresent()) {
            Restaurante restaurante = restauranteOpcional.get();

            restaurante.setCapacidad(detallesRestaurante.getCapacidad());
            restaurante.setTipoComida(detallesRestaurante.getTipoComida());

            Restaurante restauranteActualizado = restauranteRepository.save(restaurante);
            return ResponseEntity.ok(restauranteActualizado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Eliminar un restaurante
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarRestaurante(@PathVariable UUID id) {
        if (restauranteRepository.existsById(id)) {
            restauranteRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}