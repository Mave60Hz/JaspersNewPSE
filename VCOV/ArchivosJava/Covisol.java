package com.bizlinks.web.generate.pdf.personalizacion.empresa;

import com.bizlinks.web.generate.pdf.generacion.GeneracionComprobanteElectronico;
import com.bizlinks.web.generate.pdf.reporte.ObjetoCabecera;
import com.bizlinks.web.generate.pdf.reporte.ReporteCabecera;
import com.bizlinks.web.generate.pdf.reporte.ReporteGeneral;
import com.bizlinks.web.generate.pdf.model.NotaCreditoDebito;
import com.bizlinks.web.generate.pdf.reporte.ReporteImporte;
import com.bizlinks.web.generate.pdf.util.AppConstantes;
import static com.bizlinks.web.generate.pdf.util.AppConstantes.PARAMETRO_RUTA_TEMPORAL;
import com.bizlinks.web.generate.pdf.util.PDFUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import javax.inject.Inject;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;

/**
 *
 * @author DavidLevano
 */
public class Covisol {

    @Inject
    private Logger log;
//    ==============================================
//    Empresa            COVISOL	           
//    RUC                20522547957      
//    TipoImpresion      VCOV-V-V-V
//    Ticket Jira        GDP-1026 
//    Directorio Jaspers invoice  \PDFGen\generador_pdf\genpdf\resources\jaspers\comprobantes\personalizado\covisol
//    ==============================================

    public void personalizarComprobanteEmpresa(ReporteGeneral reporteGeneral) {
        // personalizacion
        // Fecha - Hora
        reporteGeneral.setFechaEmision(reporteGeneral.getFechaEmision() + " " + reporteGeneral.getHoraEmision());
        //distrito - provincia - departamento
        reporteGeneral.setAdicional1(reporteGeneral.getDistritoEmisor() + " - " + reporteGeneral.getProvinciaEmisor() + " - " + reporteGeneral.getDepartamentoEmisor());

        ResourceBundle resources_es = ResourceBundle.getBundle("messages", new Locale("es"));
        // *********Forma de Pago***********************************
        if (!reporteGeneral.getPagoNegociable().isEmpty()) {
            JSONObject objetoJson = new JSONObject(reporteGeneral.getPagoNegociable());
            int formaPagoNegociable = objetoJson.getInt("formaPagoNegociable");

            if (objetoJson.has("formaPagoNegociable")) {
                if (formaPagoNegociable == 0) {
                    reporteGeneral.setFormapago(resources_es.getString("comprobante.contado"));
                } else {
                    reporteGeneral.setFormapago(resources_es.getString("comprobante.credito"));
                }
            }
        } else {
            reporteGeneral.setFormapago("");
        }


        List<ReporteImporte> listaImporte = new ArrayList<ReporteImporte>();

        int indice = 0, indd = 0;
        boolean encontradasGratuitas = false;

        for (ReporteImporte reporteImporte : reporteGeneral.getImportes()) {
            
            if (reporteImporte.getDescripcion().equals(AppConstantes.RESUMEN_OP_EXPORTACION)) {
                if (StringUtils.isNotEmpty(reporteImporte.getCantidad()) && !reporteImporte.getCantidad().equals("0.00")) {
                    listaImporte.add(reporteImporte);
                    indice++;
                }
            } else {
                if (reporteImporte.getDescripcion().equals(AppConstantes.RESUMEN_IGV)) {
                    reporteImporte.setDescripcion("I.G.V (18%)");
                }

                if (reporteImporte.getDescripcion().equals(AppConstantes.RESUMEN_OP_EXONARADAS)) {
                    listaImporte.add(indice, reporteImporte);
                    listaImporte.add(indice + 1, reporteImporte);
                    indice += 2;
                    indd = indice - 1;
                } else if (reporteImporte.getDescripcion().equals(AppConstantes.RESUMEN_OP_GRATUITAS)) {
                    encontradasGratuitas = true;
                    listaImporte.set(indd, reporteImporte);
                } else {
                    listaImporte.add(reporteImporte);
                    indice++;
                }
            }
       
        }

        if (!encontradasGratuitas) {
            ReporteImporte reporteImporte = new ReporteImporte();
            reporteImporte.setDescripcion(AppConstantes.RESUMEN_OP_GRATUITAS_EXP);
            reporteImporte.setTipoMoneda(reporteGeneral.getSimboloMoneda());
            reporteImporte.setSimboloMoneda(reporteGeneral.getCodigoTipoMoneda().equals("PEN") ? "S/" : "$");
            reporteImporte.setCantidad("0.00");
            listaImporte.set(indd, reporteImporte);
        }

        reporteGeneral.setImportes(listaImporte);

        //************************************************************************
        //capturando etiquetas en la cabecera
        int ind = 0;
        for (ReporteCabecera reportCabecera : reporteGeneral.getDatosCabecera()) {

            if (ind == 0) {
                reporteGeneral.setAdicional2(reportCabecera.getCampo4());
                reporteGeneral.setTipoDocumentoAdquiriente(reportCabecera.getCampo3());
            }

            if (ind == 2) {
                reporteGeneral.setAdicional3(reportCabecera.getCampo4());
            }

            if (ind == 3) {
                reporteGeneral.setAdicional5(reportCabecera.getCampo2());
            }

            ind += 1;
        }

        //*************************************************************************
        //Capturando valor adicional 
        reporteGeneral.setAdicional4(PDFUtil.isStringEmpty(PDFUtil.procesarTagPorCodigo(reporteGeneral.getCamposAdicionales(), "9527")));

        List<String> adicionalesExcluir = new ArrayList<String>();
        adicionalesExcluir.add("9527");

        PDFUtil.eliminarCamposAdicionalesPorCodigo(adicionalesExcluir, reporteGeneral.getCamposAdicionales());

        //******************************************************
        //JSONObject objetoJson3 = new JSONObject(reporteGeneral.getPagoNegociable());
        //String formaPagoNegociable2 = reporteGeneral.getPagoNegociable();
        //log.info("VARIABLES<1" + formaPagoNegociable2 + " |2 "+reporteGeneral.getNumeroDocumento()+" |3 "+reporteGeneral.getDireccionTemporalEmisor()+" |4 " + reporteGeneral.getAdicional5() + ">");
       /* if (reporteGeneral.getNumeroDocumento().startsWith("F")) {

            reporteGeneral.setDireccionEmisor(reporteGeneral.getDireccionTemporalEmisor());
        }*/
       
    }
}
