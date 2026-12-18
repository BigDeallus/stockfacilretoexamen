package com.stockfacil.controller;

import com.stockfacil.model.Producto;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.util.List;
import com.stockfacil.dao.CategoriaDAO;
import com.stockfacil.dao.MovimientoDAO;
import com.stockfacil.dao.ProductoDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
 
/**
 * Semana 12. Una página con los tres reportes; las fechas llegan por GET.
 */
@WebServlet("/reportes")
public class ReporteServlet extends HttpServlet {

    private final ProductoDAO productoDAO = new ProductoDAO();
    private final MovimientoDAO movimientoDAO = new MovimientoDAO();
    private final CategoriaDAO categoriaDAO = new CategoriaDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { // 1. Leer las fechas del filtro; si no vienen, se usa el mes actual 
        LocalDate hoy = LocalDate.now();
        LocalDate desde = leerFecha(req.getParameter("desde"), hoy.withDayOfMonth(1));
        LocalDate hasta = leerFecha(req.getParameter("hasta"), hoy);
        if (hasta.isBefore(desde)) {
            req.setAttribute("error", "La fecha final no puede ser anterior a la inicial.");
            hasta = desde;
        } // 2. Pedir los tres reportes y mostrarlos en una sola página 
        try {
            if ("pdf".equals(req.getParameter("formato"))) {
                exportarStock(resp, hoy);
                return;
            }
            req.setAttribute("desde", desde);
            req.setAttribute("hasta", hasta);
            req.setAttribute("stockBajo", productoDAO.listarStockBajo());
            req.setAttribute("movimientos", movimientoDAO.listarPorFecha(desde, hasta));
            req.setAttribute("resumen", categoriaDAO.resumenPorCategoria());
            req.getRequestDispatcher("/WEB-INF/jsp/reportes.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private void exportarStock(HttpServletResponse resp, LocalDate fecha)
            throws SQLException, IOException, ServletException {
        List<Producto> productos = productoDAO.listarStockBajo();
        resp.setContentType("application/pdf");
        resp.setHeader("Content-Disposition", "attachment; filename=stock_bajo_" + fecha + ".pdf");
        Document documento = new Document();
        try {
            PdfWriter.getInstance(documento, resp.getOutputStream());
            documento.open();
            Image logo = Image.getInstance(getServletContext().getResource("/img/logo.png"));
            logo.scaleToFit(175, 40);
            documento.add(logo);
            BaseColor verde = new BaseColor(8, 120, 63);
            documento.add(new Paragraph("Productos con stock bajo",
                    new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD, verde)));
            documento.add(new Paragraph("StockFácil  |  Fecha de generación: " + fecha));
            PdfPTable tabla = new PdfPTable(new float[]{2, 4, 3, 1.5f, 1.5f});
            tabla.setWidthPercentage(100);
            tabla.setSpacingBefore(18);
            tabla.getDefaultCell().setPadding(6);
            tabla.getDefaultCell().setBackgroundColor(verde);
            Font blanco = new Font(Font.FontFamily.HELVETICA, 11, Font.BOLD, BaseColor.WHITE);
            for (String titulo : new String[]{"Código", "Producto", "Categoría", "Stock", "Mínimo"}) {
                tabla.addCell(new Phrase(titulo, blanco));
            }
            tabla.setHeaderRows(1);
            tabla.getDefaultCell().setBackgroundColor(BaseColor.WHITE);
            for (Producto p : productos) {
                tabla.addCell(p.getCodigo());
                tabla.addCell(p.getNombre());
                tabla.addCell(p.getNombreCategoria());
                tabla.addCell(String.valueOf(p.getStock()));
                tabla.addCell(String.valueOf(p.getStockMinimo()));
            }
            if (productos.isEmpty()) {
                tabla.getDefaultCell().setColspan(5);
                tabla.addCell("Ningún producto en stock bajo.");
            }
            documento.add(tabla);
        } catch (DocumentException e) {
            throw new ServletException(e);
        } finally {
            documento.close();
        }
    }

    /**
     * Convierte el texto "2026-11-30" en fecha; si viene vacío o mal escrito,
     * usa la fecha por defecto.
     */
    static LocalDate leerFecha(String texto, LocalDate porDefecto) {
        try {
            return (texto == null || texto.isBlank()) ? porDefecto : LocalDate.parse(texto);
        } catch (DateTimeParseException e) {
            return porDefecto;
        }
    }
}

