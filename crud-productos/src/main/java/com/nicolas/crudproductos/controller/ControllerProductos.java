package com.nicolas.crudproductos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nicolas.crudproductos.modelo.ClassProducto;
import com.nicolas.crudproductos.servicio.IProductoServicio;
@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "http://localhost:4200")
public class ControllerProductos {

	@Autowired
	private IProductoServicio servicio;
	//LISTAR TODOS GET /API/PRODUCTOIS
	@GetMapping
	public List<ClassProducto> listar(){
		return servicio.listadoProducto();
	}
	
	//LISTAR TODOS GET /API/PRODUCTOIS/1
	@GetMapping("/{id}")
	public ClassProducto buscar(@PathVariable Integer id) {
		return servicio.BuscarProducto(id);
	}
	//CREAR->POST /API/PRODUCTS
	@PostMapping
	public void registrar(@RequestBody ClassProducto producto) {
		servicio.RegistrarProducto(producto);
	}
	@PutMapping("/{id}")
	public void actualizar(@PathVariable Integer id, @RequestBody ClassProducto producto) {
		producto.setIdProducto(id);
		servicio.RegistrarProducto(producto);
	}
	@DeleteMapping("/{id}")
	public void eliminar(@PathVariable Integer id) {
		servicio.EliminarProducto(id);
	}
}
