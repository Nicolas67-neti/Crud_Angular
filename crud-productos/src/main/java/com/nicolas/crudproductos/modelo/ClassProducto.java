package com.nicolas.crudproductos.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
@Table(name="tbl_productos")
public class ClassProducto {

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idProducto;
	private  String nombre;
	private String descripcion;
	private double precio;
	private int stock;
	
	
	

	public ClassProducto() {
		super();
	}




	public ClassProducto(int idProducto, String nombre, String descripcion, double precio, int stock) {
		super();
		this.idProducto = idProducto;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.precio = precio;
		this.stock = stock;
	}



	
	
	
	  
}
