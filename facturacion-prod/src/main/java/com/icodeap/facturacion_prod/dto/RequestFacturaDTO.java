package com.icodeap.facturacion_prod.dto;

import com.icodeap.facturacion_prod.model.DetalleFactura;
import lombok.Data;

import java.util.Set;

@Data
public class RequestFacturaDTO {
    private Integer id;
    private String numeroFactura;
    private Set<RequestDetalleFacturaDTO> detalleFacturas;
}
