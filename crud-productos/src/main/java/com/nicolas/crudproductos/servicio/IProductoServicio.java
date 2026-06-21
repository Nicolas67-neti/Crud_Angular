package com.nicolas.crudproductos.servicio;

import java.util.List;

import com.nicolas.crudproductos.modelo.ClassProducto;

public interface IProductoServicio {
 //declaramos los metodos 
	List<ClassProducto> listadoProducto();
	void RegistrarProducto(ClassProducto producto);
	void EliminarProducto(Integer id);
	ClassProducto BuscarProducto(Integer id);
}
