package es.daw.apicompras.service;

import es.daw.apicompras.dto.CompraDTO;
import es.daw.apicompras.entity.Compra;
import es.daw.apicompras.entity.Producto;
import es.daw.apicompras.mapper.CompraMapper;
import es.daw.apicompras.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import es.daw.apicompras.repository.CompraRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ComprasService {
    private final CompraRepository compraRepository;
    private final ProductoRepository productoRepository;
    private final CompraMapper compraMapper;

    public List<CompraDTO> findAll() {
        List<Compra> comprasEntities = compraRepository.findAll();
        return compraMapper.toCompraDTO(comprasEntities);
    }

    public Optional<CompraDTO> saveCompra(CompraDTO compraDTO){

        Compra compraEntity = compraMapper.toCompra(compraDTO);

        List<Producto> productos = productoRepository.findAllById(compraDTO.getListaProductos());
        productos.forEach(compraEntity::addProducto);

        Compra savedCompra = compraRepository.save(compraEntity);
        return Optional.ofNullable(compraMapper.toCompraDTO(savedCompra));
    }

    public List<CompraDTO> findByFecha(LocalDate fecha) {
        LocalDateTime fechaInicio = fecha.atStartOfDay();
        LocalDateTime fechaFin = fecha.atTime(23, 59, 59);
        List<Compra> comprasEntities = compraRepository.findByFechaBetween(fechaInicio, fechaFin);
        return compraMapper.toCompraDTO(comprasEntities);

    }
}
