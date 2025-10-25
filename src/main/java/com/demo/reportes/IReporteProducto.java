package com.demo.reportes;
import java.io.FileNotFoundException;
import java.io.IOException;

import jakarta.servlet.http.HttpServletResponse;
import net.sf.jasperreports.engine.JRException;

public interface IReporteProducto {

	void exportJapertReport(HttpServletResponse response) throws JRException, IOException;
	
}  //fin de la interface...