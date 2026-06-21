package com.nicolas.crudproductos.repositorio;
import org.springframework.data.jpa.repository.JpaRepository;

import com.nicolas.crudproductos.modelo.ClassProducto;
public interface IProductoRepositorio extends JpaRepository<ClassProducto, Integer> {
   
}
