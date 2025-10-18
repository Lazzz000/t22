package com.jpa.dao; // Paquete original

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.jpa.interfaces.IProducto;
import com.jpa.modelo.ProductoT2;  


public class ClassCrudProductoImp implements IProducto {

    public void registrarProducto(ProductoT2 producto) {
        EntityManagerFactory conex = Persistence.createEntityManagerFactory("ProyectoT2_JPA");
        EntityManager em = conex.createEntityManager();
        em.getTransaction().begin();
        em.persist(producto);
        em.getTransaction().commit();
        em.close();
    }

    public void actualizarProducto(ProductoT2 producto) {
        EntityManagerFactory conex = Persistence.createEntityManagerFactory("ProyectoT2_JPA");
        EntityManager em = conex.createEntityManager();
        em.getTransaction().begin();
        em.merge(producto);
        em.getTransaction().commit();
        em.close();
    }

    public void eliminarProducto(ProductoT2 producto) {
        EntityManagerFactory conex = Persistence.createEntityManagerFactory("ProyectoT2_JPA");
        EntityManager em = conex.createEntityManager();
        em.getTransaction().begin();
        ProductoT2 elim = em.merge(producto);
        em.remove(elim);
        em.getTransaction().commit();
        em.close();
    }

    public List<ProductoT2> listadoProducto() {
        EntityManagerFactory conex = Persistence.createEntityManagerFactory("ProyectoT2_JPA");
        EntityManager em = conex.createEntityManager();
        em.getTransaction().begin();
        List<ProductoT2> listado = em.createQuery("select p from ProductoT2 p", ProductoT2.class).getResultList();
        em.getTransaction().commit();
        em.close();
        return listado;
    }

    public ProductoT2 buscarProducto(ProductoT2 producto) {
        EntityManagerFactory conex = Persistence.createEntityManagerFactory("ProyectoT2_JPA");
        EntityManager em = conex.createEntityManager();
        em.getTransaction().begin();
        ProductoT2 buscar = em.find(ProductoT2.class, producto.getIDPRODUCTOT2());
        em.getTransaction().commit();
        em.close();
        return buscar;
    }
}