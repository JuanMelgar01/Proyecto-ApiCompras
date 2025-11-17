package es.daw.apicompras.Controller;

import es.daw.apicompras.dto.CompraDTO;
import es.daw.apicompras.service.ComprasService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/compras")
public class CompraController {

    private final ComprasService comprasService;


    @GetMapping
    public ResponseEntity<List<CompraDTO>> getCompras() {
        return ResponseEntity.ok(comprasService.findAll());
    }

    @PostMapping
    public ResponseEntity<CompraDTO> saveCompra(@RequestBody CompraDTO compraDTO) {
        comprasService.saveCompra(compraDTO);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/fecha/{fecha}")
    public ResponseEntity<List<CompraDTO>> getComprasByFecha(@PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fecha) {
        List<CompraDTO> compras = comprasService.findByFecha(fecha);
        if (compras.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(compras);

    }
}
