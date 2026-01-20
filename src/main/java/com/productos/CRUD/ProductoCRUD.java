package com.productos.CRUD;

import com.productos.modelo.EstadoProducto;
import com.productos.modelo.Producto;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.List;

public class ProductoCRUD {
    private EntityManager em;
    public ProductoCRUD(EntityManager em) {
        this.em = em;
    }
    //INSERT PRODUCTO
    public void insertarProducto(){
        em.getTransaction().begin();
        Producto producto = new Producto(1,"Laptop", new BigDecimal("999.99"), 10);
        em.persist(producto);
        em.getTransaction().commit();
    }
    //SELECT TODOS LOS PRODUCTOS
    public List<Producto> listarProductos(){
        return em.createQuery("SELECT p FROM Producto p").getResultList();
    }
    //SELECT disponibles
    public List<Producto> buscarDisponibles() {
        return em.createQuery(
                        "SELECT p FROM Producto p " +
                                "WHERE p.stock > 0 AND p.estado = :estado",
                        Producto.class)
                .setParameter("estado", EstadoProducto.ACTIVO)
                .getResultList();
    }
    //UPDATE PRODUCTO
    public void actualizarPrecioProducto(int codigo, BigDecimal nuevoPrecio){
        em.getTransaction().begin();
        TypedQuery<Producto> query = em.createQuery(
                "SELECT p FROM Producto p WHERE p.codigo = :codigo",
                Producto.class);
        query.setParameter("codigo", codigo);
        Producto p = query.getSingleResult();
        p.setPrecio(nuevoPrecio);
        em.getTransaction().commit();
    }
    // 4. DELETE sin stock
    public int eliminarSinStock() {
        em.getTransaction().begin();
        int eliminados = em.createQuery(
                        "DELETE FROM Producto p WHERE p.stock = 0")
                .executeUpdate();
        em.getTransaction().commit();
        return eliminados;
    }
}
