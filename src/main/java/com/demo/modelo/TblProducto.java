package com.demo.modelo;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;

@Data
@Entity
@Table(name="tbl_producto")
public class TblProducto {
	
	//declaramos los atributos
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int idproducto;
	private String nomproducto;
	private double precio;
	private double cantidad;
	private double total;
	private String codbarras;
	private String nrolote;
	
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(iso=ISO.DATE)
	private Date fechaven;
	
	
	public TblProducto() {
		
	}//fin del constructor...
	
	
	
	public TblProducto(int idproducto, String nomproducto, double precio, double cantidad, double total,
			String codbarras, String nrolote, Date fechaven) {
		//super();
		this.idproducto = idproducto;
		this.nomproducto = nomproducto;
		this.precio = precio;
		this.cantidad = cantidad;
		this.total = total;
		this.codbarras = codbarras;
		this.nrolote = nrolote;
		this.fechaven = fechaven;
		
	}// fin del constructor con parametros...



	//setter y getters....

	public int getIdproducto() {
		return idproducto;
	}

	public void setIdproducto(int idproducto) {
		this.idproducto = idproducto;
	}

	public String getNomproducto() {
		return nomproducto;
	}

	public void setNomproducto(String nomproducto) {
		this.nomproducto = nomproducto;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public double getCantidad() {
		return cantidad;
	}

	public void setCantidad(double cantidad) {
		this.cantidad = cantidad;
	}

	public double getTotal() {
		return total;
	}

	public void setTotal(double total) {
		this.total = total;
	}

	public String getCodbarras() {
		return codbarras;
	}

	public void setCodbarras(String codbarras) {
		this.codbarras = codbarras;
	}

	public String getNrolote() {
		return nrolote;
	}

	public void setNrolote(String nrolote) {
		this.nrolote = nrolote;
	}

	public Date getFechaven() {
		return fechaven;
	}

	public void setFechaven(Date fechaven) {
		this.fechaven = fechaven;
	}
	
	
	

} //fin de la clase.......
