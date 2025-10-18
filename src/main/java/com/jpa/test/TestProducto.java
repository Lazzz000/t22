package com.jpa.test;

import java.util.List;
import com.jpa.dao.ClassCrudProductoImp; 
import com.jpa.modelo.ProductoT2;       

public class TestProducto {

    public static void main(String[] args) {
        
        ClassCrudProductoImp crud = new ClassCrudProductoImp();
        
       
        
        //listar test
        System.out.println("listadooo");
        List<ProductoT2> listado = crud.listadoProducto();
        if (listado.isEmpty()) {
            System.out.println("No hay productos en la base de datos.");
        } else {
            for(ProductoT2 p: listado) {
                System.out.println("ID: " + p.getIDPRODUCTOT2() + " | Nombre: " + p.getNOMBRET2());
            }
        }
        System.out.println("-------------------------------------------\n");
        
        //registrar test
        System.out.println("registrado");
        ProductoT2 prodNuevo = new ProductoT2();
        prodNuevo.setNOMBRET2("leche gloria");
        prodNuevo.setPRECIOT2(2.80);
        prodNuevo.setCANTIDADT2(150.0);
        prodNuevo.setNROLOTET2("lote 0520");
        prodNuevo.setESTADOT2("activo");
        crud.registrarProducto(prodNuevo);
        System.out.println("Producto '" + prodNuevo.getNOMBRET2() + "rgistro exitoso");
        
        // Listamos de nuevo para ver el cambio
        System.out.println("--> Listado después de registrar...");
        listado = crud.listadoProducto();
        for(ProductoT2 p: listado) {
            System.out.println("ID: " + p.getIDPRODUCTOT2() + " | Nombre: " + p.getNOMBRET2());
        }
     
    }
}