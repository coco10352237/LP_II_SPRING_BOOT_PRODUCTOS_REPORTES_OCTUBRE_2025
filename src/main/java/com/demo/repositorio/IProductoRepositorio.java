package com.demo.repositorio;

import org.springframework.data.repository.CrudRepository;

import com.demo.modelo.TblProducto;

public interface IProductoRepositorio extends CrudRepository<TblProducto,Integer> {

	
	
}//fin de la interface...
