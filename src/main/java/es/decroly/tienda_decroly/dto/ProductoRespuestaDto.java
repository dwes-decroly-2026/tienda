package es.decroly.tienda_decroly.dto;

import java.math.BigDecimal;

/**
 * Datos de un producto que devuelve la API.
 * En lugar de la familia completa, lleva solo su id y su nombre.
 */
public record ProductoRespuestaDto(Long id,
                                   String nombre,
                                   BigDecimal precio,
                                   int stock,
                                   Long familiaId,
                                   String familiaNombre) {
}
