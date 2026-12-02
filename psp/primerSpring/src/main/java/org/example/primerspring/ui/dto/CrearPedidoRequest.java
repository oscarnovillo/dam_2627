package org.example.primerspring.ui.dto;

import java.util.List;

public record CrearPedidoRequest(
    List<ItemPedidoRequest> items
) {}
