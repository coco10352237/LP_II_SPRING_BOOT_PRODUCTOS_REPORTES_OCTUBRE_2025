package com.demo.servicio;

import java.util.List;

import com.demo.modelo.TblProducto;

public interface IProductoServicio {
	
	//declaramos los metodos...
	List<TblProducto> listadosProductos();
	void registrarProducto(TblProducto tblproducto);
	void eliminarProducto(TblProducto tblproducto);
	TblProducto BuscarporId(Integer id);
	

} //fin de la interface......
