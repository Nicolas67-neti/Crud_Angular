package com.nicolas.crudproductos.servicio;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nicolas.crudproductos.modelo.ClassProducto;
import com.nicolas.crudproductos.repositorio.IProductoRepositorio;
@Service
public class ProductoServicioImp implements IProductoServicio {

	
	@Autowired 
	  private IProductoRepositorio repositorio;
	@Override
	public List<ClassProducto> listadoProducto() {

		return repositorio.findAll();
	}

	@Override
	public void RegistrarProducto(ClassProducto producto) {
	repositorio.save(producto);
		
	}

	@Override
	public void EliminarProducto(Integer id) {
		repositorio.deleteById(id);
		
	}

	@Override
	public ClassProducto BuscarProducto(Integer id) {

		return repositorio.findById(id).orElse(null);
	}
 
	
}
