package es.daw.apicompras.mapper;

import es.daw.apicompras.dto.CompraDTO;
import es.daw.apicompras.entity.Compra;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CompraMapper {
    @Mapping(target = "listaProductos", ignore = true)
    CompraDTO toCompraDTO(Compra compra);
    @Mapping(target = "listaProductos", ignore = true)
    Compra toCompra(CompraDTO compraDTO);

    List<CompraDTO> toCompraDTO(List<Compra> compras);
    @Mapping(target = "listaProductos", ignore = true)
    List<Compra> toCompra(List<CompraDTO> comprasDTO);
}
