package com.montacargasms.orden;

import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;
import java.util.Base64;

/** Dibuja la orden de servicio en una hoja Carta, con el mismo orden de campos que la hoja en papel. */
final class OrdenPdf {

  private static final Color GRIS = new Color(0xEE, 0xEE, 0xEE);
  private static final Color AZUL = new Color(0x00, 0x50, 0xB8);
  private static final Color BORDE = new Color(0x70, 0x70, 0x70);

  private static final Font TITULO = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, AZUL);
  private static final Font NUMERO = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20, Color.BLACK);
  private static final Font EMPRESA = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11, Color.BLACK);
  private static final Font DATOS = FontFactory.getFont(FontFactory.HELVETICA, 8, Color.DARK_GRAY);
  private static final Font ETIQUETA = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 7, Color.DARK_GRAY);
  private static final Font VALOR = FontFactory.getFont(FontFactory.HELVETICA, 10, Color.BLACK);
  private static final Font ENCABEZADO = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9, Color.BLACK);

  private static final DateTimeFormatter FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
  private static final DateTimeFormatter HORA = DateTimeFormatter.ofPattern("HH:mm");

  // Datos de la empresa (los mismos de src/data/empresa.ts)
  private static final String NOMBRE = "Multiservicios Montacargas MS";
  private static final String[] LINEAS_EMPRESA = {
    "Unidad Cívica No. 400, Col. Heberto Castillo, Querétaro, Qro. C.P. 76146",
    "Tel. 442 217 17 50",
    "www.msmontacargas.com.mx",
    "miguel.meza@msmontacargas.com.mx",
  };

  private OrdenPdf() {}

  static byte[] generar(OrdenServicio o) {
    ByteArrayOutputStream salida = new ByteArrayOutputStream();
    Document doc = new Document(PageSize.LETTER, 36, 36, 32, 32);
    try {
      PdfWriter.getInstance(doc, salida);
      doc.addTitle("Orden de servicio " + o.getNumeroOrden());
      doc.addAuthor(NOMBRE);
      doc.open();

      doc.add(cabecera(o));
      doc.add(espacio(8));
      doc.add(campos(o));
      doc.add(espacio(8));
      doc.add(estado(o));
      doc.add(espacio(8));
      doc.add(bloque("Descripción de la falla", o.getDescripcionFalla(), 90));
      doc.add(espacio(6));
      doc.add(bloque("Acción correctiva", o.getAccionCorrectiva(), 120));
      doc.add(espacio(6));
      doc.add(bloque("Comentarios", o.getComentarios(), 60));
      doc.add(espacio(14));
      doc.add(firmas(o));
    } catch (DocumentException e) {
      throw new IllegalStateException("No se pudo generar el PDF.", e);
    } finally {
      if (doc.isOpen()) doc.close();
    }
    return salida.toByteArray();
  }

  private static PdfPTable cabecera(OrdenServicio o) throws DocumentException {
    PdfPTable t = new PdfPTable(new float[] {3.2f, 1.8f});
    t.setWidthPercentage(100);

    PdfPCell izq = sinBorde();
    Paragraph nombre = new Paragraph(NOMBRE, EMPRESA);
    izq.addElement(nombre);
    for (String linea : LINEAS_EMPRESA) izq.addElement(new Paragraph(linea, DATOS));
    t.addCell(izq);

    PdfPCell der = sinBorde();
    Paragraph titulo = new Paragraph("Orden de Servicio", TITULO);
    titulo.setAlignment(Element.ALIGN_RIGHT);
    Paragraph numero = new Paragraph("No. " + o.getNumeroOrden(), NUMERO);
    numero.setAlignment(Element.ALIGN_RIGHT);
    der.addElement(titulo);
    der.addElement(numero);
    t.addCell(der);
    return t;
  }

  private static PdfPTable campos(OrdenServicio o) {
    PdfPTable t = new PdfPTable(6);
    t.setWidthPercentage(100);
    String fecha = o.getFecha() == null ? "" : o.getFecha().format(FECHA);
    String entrada = o.getHoraEntrada() == null ? "" : o.getHoraEntrada().format(HORA);
    String salida = o.getHoraSalida() == null ? "" : o.getHoraSalida().format(HORA);

    t.addCell(campo("Cliente", o.getEmpresa(), 4));
    t.addCell(campo("Fecha", fecha, 2));
    t.addCell(campo("Servicio requerido por", o.getServicioRequeridoPor(), 4));
    t.addCell(campo("Hora de entrada", entrada, 1));
    t.addCell(campo("Hora de salida", salida, 1));

    t.addCell(campo("Marca", o.getMarca(), 2));
    t.addCell(campo("Modelo", o.getModelo(), 2));
    t.addCell(campo("Serie", o.getSerie(), 2));
    t.addCell(campo("No. equipo", o.getNoEquipo(), 2));
    t.addCell(campo("Motor", o.getMotor(), 2));
    t.addCell(campo("Llantas (medida/estado)", o.getLlantas(), 2));
    t.addCell(campo("Capacidad", o.getCapacidad(), 3));
    t.addCell(campo("Horómetro", o.getHorometro(), 3));
    return t;
  }

  private static PdfPTable estado(OrdenServicio o) {
    PdfPTable t = new PdfPTable(new float[] {3f, 1.2f, 1.2f});
    t.setWidthPercentage(100);
    PdfPCell titulo = celda("Descripción de la falla: seleccionar uno", ENCABEZADO);
    titulo.setBackgroundColor(GRIS);
    titulo.setVerticalAlignment(Element.ALIGN_MIDDLE);
    t.addCell(titulo);
    t.addCell(opcion("Trabajando", "TRABAJANDO".equals(o.getEstadoEquipo())));
    t.addCell(opcion("Detenido", "DETENIDO".equals(o.getEstadoEquipo())));
    return t;
  }

  private static PdfPCell opcion(String texto, boolean marcado) {
    // Helvetica estándar no trae la palomita, así que el marcado se dibuja con una X.
    PdfPCell c = celda(texto + "   [ " + (marcado ? "X" : "  ") + " ]", ENCABEZADO);
    c.setHorizontalAlignment(Element.ALIGN_CENTER);
    c.setVerticalAlignment(Element.ALIGN_MIDDLE);
    c.setPadding(7);
    return c;
  }

  private static PdfPTable bloque(String titulo, String texto, float alto) {
    PdfPTable t = new PdfPTable(1);
    t.setWidthPercentage(100);
    PdfPCell cab = celda(titulo, ENCABEZADO);
    cab.setBackgroundColor(GRIS);
    t.addCell(cab);
    PdfPCell cuerpo = celda(vacio(texto), VALOR);
    cuerpo.setMinimumHeight(alto);
    cuerpo.setPadding(6);
    t.addCell(cuerpo);
    return t;
  }

  private static PdfPTable firmas(OrdenServicio o) {
    PdfPTable t = new PdfPTable(2);
    t.setWidthPercentage(100);
    t.addCell(firma(o.getFirmaTecnico(), "Técnico", o.getTecnico()));
    t.addCell(firma(o.getFirma(), "Recibo de conformidad", o.getFirmante()));
    return t;
  }

  private static PdfPCell firma(String dataUrl, String rol, String nombre) {
    PdfPCell c = sinBorde();
    c.setPadding(10);
    Image img = imagen(dataUrl);
    if (img != null) {
      img.scaleToFit(210, 75);
      img.setAlignment(Element.ALIGN_CENTER);
      c.addElement(img);
    } else {
      c.setMinimumHeight(75);
    }
    // La línea de firma es el borde superior del pie.
    PdfPTable interior = new PdfPTable(1);
    interior.setWidthPercentage(100);
    PdfPCell pie = new PdfPCell();
    pie.setBorder(Rectangle.TOP);
    pie.setBorderColor(BORDE);
    pie.setPaddingTop(4);
    pie.addElement(new Paragraph(rol, ETIQUETA));
    pie.addElement(new Paragraph(vacio(nombre), VALOR));
    interior.addCell(pie);
    c.addElement(interior);
    return c;
  }

  private static Image imagen(String dataUrl) {
    if (dataUrl == null || dataUrl.isBlank()) return null;
    int coma = dataUrl.indexOf(',');
    if (coma < 0) return null;
    try {
      return Image.getInstance(Base64.getDecoder().decode(dataUrl.substring(coma + 1).trim()));
    } catch (Exception e) {
      return null; // una firma dañada no debe impedir descargar el PDF
    }
  }

  private static PdfPCell campo(String etiqueta, String valor, int columnas) {
    Phrase p = new Phrase();
    p.add(new com.lowagie.text.Chunk(etiqueta + "\n", ETIQUETA));
    p.add(new com.lowagie.text.Chunk(vacio(valor), VALOR));
    PdfPCell c = new PdfPCell(p);
    c.setColspan(columnas);
    c.setMinimumHeight(34);
    c.setPadding(5);
    c.setBorderColor(BORDE);
    return c;
  }

  private static PdfPCell celda(String texto, Font f) {
    PdfPCell c = new PdfPCell(new Phrase(texto, f));
    c.setPadding(5);
    c.setBorderColor(BORDE);
    return c;
  }

  private static PdfPCell sinBorde() {
    PdfPCell c = new PdfPCell();
    c.setBorder(Rectangle.NO_BORDER);
    return c;
  }

  private static Paragraph espacio(float alto) {
    Paragraph p = new Paragraph(" ");
    p.setLeading(alto);
    return p;
  }

  private static String vacio(String s) {
    return s == null ? "" : s;
  }
}
