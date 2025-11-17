package es.daw.apicompras.repository;

import es.daw.apicompras.entity.Compra;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface CompraRepository extends JpaRepository<Compra,Integer> {
    public List<Compra> findByFechaBetween(LocalDateTime fechaInicio, LocalDateTime fechaFin);
}
