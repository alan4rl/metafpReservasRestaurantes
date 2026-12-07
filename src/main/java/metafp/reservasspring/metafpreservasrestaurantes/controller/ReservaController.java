package metafp.reservasspring.metafpreservasrestaurantes.controller;

import metafp.reservasspring.metafpreservasrestaurantes.model.Reserva;
import metafp.reservasspring.metafpreservasrestaurantes.model.Restaurante;
import metafp.reservasspring.metafpreservasrestaurantes.model.Usuario;
import metafp.reservasspring.metafpreservasrestaurantes.repository.ReservaRepository;
import metafp.reservasspring.metafpreservasrestaurantes.repository.RestauranteRepository;
import metafp.reservasspring.metafpreservasrestaurantes.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RestauranteRepository restauranteRepository;

    // Clase para pedir solo los 3 datos necesarios en Swagger
    public static class SolicitudReserva {
        public UUID usuarioId;
        public UUID restauranteId;
        public Integer comensales;
    }

    // 1. Hacer una reserva
    @PostMapping
    @Transactional
    public ResponseEntity<?> hacerReserva(@RequestBody SolicitudReserva solicitud) {
        if (solicitud.usuarioId == null || solicitud.restauranteId == null || solicitud.comensales == null || solicitud.comensales <= 0) {
            return ResponseEntity.badRequest().body("Debes indicar usuarioId, restauranteId y un número de comensales mayor que 0.");
        }

        Optional<Usuario> usuarioOpt = usuarioRepository.findById(solicitud.usuarioId);
        Optional<Restaurante> restauranteOpt = restauranteRepository.findById(solicitud.restauranteId);

        if (usuarioOpt.isEmpty() || restauranteOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Error: El usuario o el restaurante indicado no existe.");
        }

        Restaurante restaurante = restauranteOpt.get();
        int nuevaOcupacion = restaurante.getComensalesActuales() + solicitud.comensales;

        // Comprobar si caben en el restaurante
        if (nuevaOcupacion > restaurante.getCapacidad()) {
            return ResponseEntity.badRequest()
                    .body("Error: No hay capacidad suficiente en el restaurante. Plazas disponibles: "
                            + (restaurante.getCapacidad() - restaurante.getComensalesActuales()));
        }

        // Actualizar comensales actuales del restaurante y crear la reserva
        restaurante.setComensalesActuales(nuevaOcupacion);
        restauranteRepository.save(restaurante);

        Reserva nuevaReserva = new Reserva(usuarioOpt.get(), restaurante, solicitud.comensales);
        Reserva reservaGuardada = reservaRepository.save(nuevaReserva);

        return new ResponseEntity<>(reservaGuardada, HttpStatus.CREATED);
    }

    // 2. Dejar reserva
    @PutMapping("/dejar/{usuarioId}")
    @Transactional
    public ResponseEntity<?> dejarReserva(@PathVariable UUID usuarioId) {
        if (!usuarioRepository.existsById(usuarioId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Error: El usuario no existe.");
        }

        List<Reserva> reservasActivas = reservaRepository.findByUsuarioIdAndActivaTrue(usuarioId);

        if (reservasActivas.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("El usuario no tiene reservas activas en este momento.");
        }

        for (Reserva reserva : reservasActivas) {
            reserva.setActiva(false);
            reservaRepository.save(reserva);

            Restaurante restaurante = reserva.getRestaurante();
            int comensalesActualizados = Math.max(0, restaurante.getComensalesActuales() - reserva.getComensales());
            restaurante.setComensalesActuales(comensalesActualizados);
            restauranteRepository.save(restaurante);
        }

        return ResponseEntity.ok(reservasActivas);
    }
}