package metafp.reservasspring.metafpreservasrestaurantes.repository;

import metafp.reservasspring.metafpreservasrestaurantes.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, UUID> {
    List<Reserva> findByUsuarioIdAndActivaTrue(UUID usuarioId);
}