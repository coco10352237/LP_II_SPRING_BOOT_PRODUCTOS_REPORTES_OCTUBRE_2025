package com.demo.controlador;

import java.io.IOException;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.demo.modelo.TblProducto;
import com.demo.reportes.IReporteProducto;
import com.demo.servicio.IProductoServicio;

import jakarta.servlet.http.HttpServletResponse;
import net.sf.jasperreports.engine.JRException;
import java.text.*;

@Controller
@RequestMapping("/vistasproducto")
public class ClassControllerProducto {

	//aplicamos la inyeccion de dependencia
	@Autowired
	private IProductoServicio iproductoservicio;
	
	@Autowired
	private IReporteProducto ireporteproducto;
	
	//creamos el metodo listado
	@GetMapping("/listadoProductos")
	public String listadoProductos(Model modelo) {
		
		//invocamos al metodo listado...
		List<TblProducto> listado=iproductoservicio.listadosProductos();		
		//enviamos hacia la vista
		modelo.addAttribute("listado",listado);
		//retornamos el listado de la bd....
		return "/vistas/listadoproducto";
	} //fin del metodo....
	
	//creamos el metodo registrar...
	@GetMapping("/registrarProducto")
	public String registrarProducto(Model modelo) {
		//realizmos la respectiva instancia de la clase...
		TblProducto producto=new TblProducto();
		//enviamos a la vista
		modelo.addAttribute("regisproducto",producto);
		//retornamos
		return "/vistas/FrmCrearProducto";
		
	} //fin del metodo string...
	
	
	//***** realizmos el mapeo con postmapping(guardar los datos)
	@PostMapping("/GuardarProducto")
	public String GuardarProducto(@ModelAttribute TblProducto tblproducto) {
	
		iproductoservicio.registrarProducto(tblproducto);
		//emitimos un mensaje por consola
		System.out.println("dato registrado en la BD****");
		//redireccionamos(ruta del controlador)
		//return "redirect:/vistas/listadoproducto";
		return "redirect:/vistasproducto/listadoProductos";
		
	} //fin del metodo.....
	
	//********creamos el metodo editar....
	@GetMapping("/editar/{id}")
	public String Editar(@PathVariable("id") Integer idproducto,Model modelo){
		
			TblProducto prod=iproductoservicio.BuscarporId(idproducto);
			//enviamos hacia la vista...
			modelo.addAttribute("regisproducto",prod);
			//retornamos al frmcrearproducto...
			return "/vistas/FrmCrearProducto";
			} //fin del metodo....
	
	//******** realizamos el metodo eliminar...
	
	
	  @GetMapping("/eliminar/{id}") public String eliminar(@PathVariable("id")
	  Integer idproducto,Model modelo) {
	  
	  //intanciamos la clase 
		  TblProducto prod=new TblProducto();
	     prod.setIdproducto(idproducto); 
	     //aplicamos la inyeccin de dependencia...
	  iproductoservicio.eliminarProducto(prod); 
	  //actualizamos el listado...
	  List<TblProducto> listado=iproductoservicio.listadosProductos(); //enviamos
	  //hacia la vista... modelo.addAttribute("listado",listado); 
	  //redireccionamos (ruta del controlador)
	  return "redirect:/vistasproducto/listadoProductos";
	  
	  } //fin del metodo....
	  
	  @GetMapping("/reportes")	
		public void createPdf(HttpServletResponse response) throws JRException, IOException {
			response.setContentType("application/pdf");
			DateFormat dateforma=new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
			String currenDateTime=dateforma.format(new Date());
			String headerKey="Content-Disposition";
			String headerValue="attachment;filename=pdf_"+currenDateTime+".pdf";
			response.setHeader(headerKey,headerValue);
			ireporteproducto.exportJapertReport(response);	
		}   //fin del metodo create pdf....

	  
	 	
} //fin de la clase.....
