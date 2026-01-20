package com.productos;

import com.productos.CRUD.ProductoCRUD;
import com.productos.modelo.Producto;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        //Crear EntityManagerFactory y EntityManager
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("productosPU");
        EntityManager em = emf.createEntityManager();

        //Crear instancia de ProductoCRUD
        ProductoCRUD crud = new ProductoCRUD(em);

        //INSERT
        crud.insertarProducto();

        //LISTAR todos los productos
        System.out.println("=== Todos los productos ===");
        List<Producto> todos = crud.listarProductos();
        for (Producto p : todos) {
            System.out.println(p.getCodigo() + " - " + p.getNombre() + " - " + p.getPrecio());
        }

        //BUSCAR productos disponibles
        System.out.println("=== Productos disponibles ===");
        List<Producto> disponibles = crud.buscarDisponibles();
        for (Producto p : disponibles) {
            System.out.println(p.getCodigo() + " - " + p.getNombre() + " - Stock: " + p.getStock());
        }

        //ACTUALIZAR precio del producto con código 1
        crud.actualizarPrecioProducto(1, new BigDecimal("1099.99"));
        System.out.println("Precio actualizado del producto 1");

        //LIMINAR productos sin stock
        int eliminados = crud.eliminarSinStock();
        System.out.println("Productos eliminados sin stock: " + eliminados);

        //Cerrar EntityManager y EntityManagerFactory
        em.close();
        emf.close();
    }
}
