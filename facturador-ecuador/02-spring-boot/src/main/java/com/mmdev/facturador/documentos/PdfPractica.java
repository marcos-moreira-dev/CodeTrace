package com.mmdev.facturador.documentos;

import com.mmdev.facturador.facturacion.HistorialService.Documento;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.*;

/** Representación de estudio. No es un RIDE conforme a la ficha técnica del SRI. */
public final class PdfPractica {
    public byte[] generar(Documento d) throws IOException {
        var regular=new PDType1Font(Standard14Fonts.FontName.HELVETICA);
        var negrita=new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);
        var lineas=new ArrayList<String>();
        lineas.add("Emisor: "+d.emisor());
        lineas.add("Fecha del documento: "+d.factura().fecha());
        lineas.add("Comprador: "+d.factura().cliente()+" / "+d.identificacion());
        lineas.add("Estado documental: "+d.factura().estado());
        lineas.add("Resultado tributario simulado: "+d.factura().estadoSri());
        lineas.add("");
        lineas.add("DETALLES");
        for(var l:d.detalles()) {
            lineas.add(l.descripcion());
            lineas.add("Cantidad: "+l.cantidad()+" | Precio USD: "+l.precio());
            lineas.add("Descuento: "+l.descuento()+" | Impuesto: "+l.impuesto()+" | Total: "+l.total());
            lineas.add("");
        }
        lineas.add("RESUMEN MONETARIO (USD)");
        lineas.add("Bruto: "+d.bruto()+" | Descuento: "+d.descuento());
        lineas.add("Base imponible: "+d.base()+" | Impuesto simulado: "+d.impuesto());
        lineas.add("TOTAL USD "+d.factura().total());
        lineas.add("");
        lineas.add("FORMAS DE PAGO DECLARADAS");
        for(var p:d.formasPago())
            lineas.add(p.codigo()+" | USD "+p.importe()+" | Plazo: "+p.plazoDias()+" dias");
        lineas.add("Una forma declarada no demuestra un cobro.");
        lineas.add("No se ha transmitido este documento al SRI.");

        // Ancho medido en puntos PDF; no truncamos una descripción larga.
        var ajustadas=new ArrayList<String>();
        for(String linea:lineas) ajustadas.addAll(ajustar(linea,regular,10,PDRectangle.A4.getWidth()-88));
        try(var doc=new PDDocument();var salida=new ByteArrayOutputStream()) {
            doc.getDocumentInformation().setTitle("Factura de practica "+d.factura().numero());
            int porPagina=43;
            for(int inicio=0;inicio<ajustadas.size();inicio+=porPagina) {
                var pagina=new PDPage(PDRectangle.A4);
                doc.addPage(pagina);
                try(var contenido=new PDPageContentStream(doc,pagina)) {
                    float y=pagina.getMediaBox().getHeight()-44;
                    texto(contenido,negrita,12,44,y,"DELTA | FACTURA DE PRACTICA");
                    texto(contenido,negrita,12,44,y-22,"SIN VALIDEZ TRIBUTARIA");
                    texto(contenido,regular,10,44,y-42,d.factura().numero()+" | SIMULACION");
                    contenido.moveTo(44,y-52);
                    contenido.lineTo(pagina.getMediaBox().getWidth()-44,y-52);
                    contenido.stroke();
                    y-=75;
                    for(int i=inicio;i<Math.min(inicio+porPagina,ajustadas.size());i++) {
                        texto(contenido,regular,10,44,y,ajustadas.get(i));
                        y-=15;
                    }
                    texto(contenido,regular,9,44,34,"CodeTrace | SIN VALIDEZ TRIBUTARIA | Pagina "+doc.getNumberOfPages());
                }
            }
            doc.save(salida);
            return salida.toByteArray();
        }
    }

    private List<String> ajustar(String linea,PDFont fuente,float tamano,float ancho) throws IOException {
        // Las fuentes Standard 14 admiten español y caracteres WinAnsi, no todo Unicode.
        // Si un glifo no existe se rechaza el PDF en lugar de alterar la identidad histórica.
        if(linea.isEmpty()) return List.of("");
        var resultado=new ArrayList<String>();
        StringBuilder actual=new StringBuilder();
        for(int i=0;i<linea.length();) {
            int cp=linea.codePointAt(i);
            i+=Character.charCount(cp);
            String letra=Character.isISOControl(cp)?" ":new String(Character.toChars(cp));
            String candidato=actual.toString()+letra;
            if(fuente.getStringWidth(candidato)*tamano/1000>ancho && !actual.isEmpty()) {
                resultado.add(actual.toString());
                actual.setLength(0);
            }
            actual.append(letra);
        }
        if(!actual.isEmpty()) resultado.add(actual.toString());
        return resultado;
    }

    private void texto(PDPageContentStream contenido,PDFont fuente,float tamano,
                       float x,float y,String texto) throws IOException {
        contenido.beginText();
        contenido.setFont(fuente,tamano);
        contenido.newLineAtOffset(x,y);
        contenido.showText(texto);
        contenido.endText();
    }
}
