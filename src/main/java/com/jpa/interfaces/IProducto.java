package com.jpa.interfaces;
import java.util.List;

import java.util.List;
import com.jpa.modelo.ProductoT2; // Import corregido

public interface IProducto {
    void registrarProducto(ProductoT2 producto);
    void actualizarProducto(ProductoT2 producto);
    void eliminarProducto(ProductoT2 producto);
    List<ProductoT2> listadoProducto();
    ProductoT2 buscarProducto(ProductoT2 producto);
}