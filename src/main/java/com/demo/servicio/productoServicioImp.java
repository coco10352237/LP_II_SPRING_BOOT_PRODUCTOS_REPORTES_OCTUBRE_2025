package com.demo.servicio;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.modelo.TblProducto;
import com.demo.repositorio.IProductoRepositorio;



@Service
public class productoServicioImp implements IProductoServicio {

	@Autowired //para aplicar la inyeccion de dependencia...
	
	private IProductoRepositorio iproductorepositorio;
	
	
	
	@Override
	public List<TblProducto> listadosProductos() {
		// retorna listado de clientes
		
		return (List<TblProducto>) iproductorepositorio.findAll() ;
	} //fin del metodo listado....

	@Override
	public void registrarProducto(TblProducto tblproducto) {
		//invocamos el metodo para registrar...
		iproductorepositorio.save(tblproducto);
		
	} //fin del metodo registrar.....

	@Override
	public void eliminarProducto(TblProducto tblproducto) {
		
		//invocamos el metodo para eliminar...
		iproductorepositorio.deleteById(tblproducto.getIdproducto());
		
	} //fin del metodo eliminar....

	@Override
	public TblProducto BuscarporId(Integer id) {
		// TODO Auto-generated method stub
		return iproductorepositorio.findById(id).orElse(null);
	} //fin del metodo buscar....

}//fin de la clase...
