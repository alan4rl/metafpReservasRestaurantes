package metafp.reservasspring.metafpreservasrestaurantes.repository;

import metafp.reservasspring.metafpreservasrestaurantes.model.Restaurante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface RestauranteRepository extends JpaRepository<Restaurante, UUID> {
}