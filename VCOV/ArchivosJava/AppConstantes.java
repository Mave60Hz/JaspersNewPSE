package com.bizlinks.web.generate.pdf.util;

import java.io.File;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public final class AppConstantes {

    // Tipos de impresion
    public static final List<String> TIPOS_IMPRESION_ESTANDAR = Arrays.asList("H", "HS", "V", "VS", "TKT", "TKTV");
    public static final String TIPO_IMPRESION_VERTICAL_2_1 = "V21";

    /**
     * <p>
     * Impresion Estandar y Personalizados - TipoImpresionEspeciales.java
     * <p>
     *
     */
    // Correlativos
    public static final List<String> CORRELATIVOS_MITSUI = Arrays.asList("B021", "B011", "B017", "B051", "B321", "B411", "B511", "B081", "F021", "F011", "F017",
            "F051", "F321", "F411", "F511", "F081", "F082", "F081", "F071", "B071", "B025", "F025", "B325", "F325", "F601", "F631", "F611", "F661", "F671", "F651",
            "F641", "F101", "F131", "F111", "F141", "B601", "B631", "B611", "B661", "B671", "B651", "B641", "B101", "B131", "B111", "B141",
            "B811", "B381", "F811", "F381");

    public static final List<String> CORRELATIVOS_VEND_SAC = Arrays.asList("FA01", "FAN1", "BA01", "BAN1");
    public static final List<String> CORRELATIVOS_IPAE = Arrays.asList("B004", "B104", "F004", "F104", "B003", "B103", "F003", "F103");
    public static final List<String> CORRELATIVOS_CINECOLOR_LOGO1 = Arrays.asList("F001", "B001");
    public static final List<String> CORRELATIVOS_CINECOLOR_LOGO2 = Arrays.asList("F002", "B002");

    public static final List<String> CORRELATIVOS_MACHINES_LOGO1 = Arrays.asList("F001", "B001");
    public static final List<String> CORRELATIVOS_MACHINES_LOGO2 = Arrays.asList("F002", "B002");
    public static final List<String> CORRELATIVOS_MACHINES_LOGO3 = Arrays.asList("F003", "B003");

    public static final List<String> CORRELATIVO_YCHIFLEX = Arrays.asList("FF03", "B003", "FC03", "FD03", "BC03", "BD03");
    public static final List<String> ADICIONALES_ANTICIPOS_MITSUI = Arrays.asList("9469", "9470", "9471", "9472", "9473", "9474", "9475", "9476", "9477",
            "9478", "9479");
    public static final List<String> CORRELATIVOS_ERGON_LOGO = Arrays.asList("002", "003", "004", "005", "006", "007", "008", "009", "010", "011", "012");
    public static final List<String> CORRELATIVOS_LUBRINEGOCIOS = Arrays.asList("009", "010", "FC10", "BC10", "FD10", "BD10", "FC09", "BC09", "FD09", "BD09");
    public static final List<String> CORRELATIVOS_PACIFIC = Arrays.asList("001", "002", "003", "004", "005", "006");
    public static final List<String> CORRELATIVO_DEORO = Arrays.asList("002");
    public static final List<String> CORRELATIVO_OZAKA = Arrays.asList("F101", "F102", "F107");
    public static final List<String> LEYENDAS_UBL_21_EXCLUIR_ITEM = Arrays.asList("3060", "4000", "4001", "4002", "4006");
    public static final List<String> LEYENDAS_UBL_21_DUPLICADO_ITEM = Arrays.asList("7000"); // Hay leyendas como DOC_LEY y DOC_LEY_IT a la vez
    public static final List<String> CORRELATIVOS_REMONTEX = Arrays.asList("001", "006", "005");
    public static final List<String> CORRELATIVOS_CALSA = Arrays.asList("102");

    // Formatos
    public static final String ROOT = File.separator;

    public static final ThreadLocal<DateFormat> FORMATO_FECHA = new ThreadLocal<DateFormat>() {
        @Override
        protected DateFormat initialValue() {
            return new SimpleDateFormat("dd/MM/yyyy");
        }
    };

    public static final ThreadLocal<DateFormat> FORMATO_FECHA2 = new ThreadLocal<DateFormat>() {
        @Override
        protected DateFormat initialValue() {
            return new SimpleDateFormat("yyyy-MM-dd");
        }
    };

    public static final ThreadLocal<NumberFormat> FORMATO_MONTO = new ThreadLocal<NumberFormat>() {
        @Override
        protected NumberFormat initialValue() {
            return new DecimalFormat("#,###,##0.00", new DecimalFormatSymbols(Locale.US));
        }
    };

    // Idioma
    public static final String IDIOMA_ESPANOL = "es_PE";
    public static final String IDIOMA_INGLES = "en_US";

    // Tipos de documentos de identificaciones
    public static final String DOC_TRIB_NO_DOM_SIN_RUC = "0";
    public static final String DNI = "1";
    public static final String CARNE_EXTRANJERIA = "4";
    public static final String RUC = "6";
    public static final String PASAPORTE = "7";
    public static final String CED_DIPLOMATICA_IDENTIDAD = "A";
    public static final String DOC_IDENT_PAIS_RESIDENCIA_NO_D = "B";
    public static final String TAX_IDENTIFICATION_NUMBER_TIN = "C";
    public static final String IDENTIFICATION_NUMBER_IN = "D";
    public static final String TARJETA_ANDINA_MIGRACION = "E";
    public static final String PERMISO_TEMPORAL_PERMANENCIA = "F";
    public static final String SALVOCONDUCTO = "G";
    public static final String CARNE_PERMISO_TEMP_PERMAN = "H";

    public static final String CODIGO_MONTO_TOTAL_LETRAS = "9486";

    // Tipos de documentos
    public static final String FACTURA = "01";
    public static final String FACTURA_EMITIDA_PARA_CORREGIR_ERROR_RUC = "01";
    public static final String FACTURA_EMITIDA_ANTICIPO = "02";
    public static final String BOLETA = "03";
    public static final String BOLETA_EMITIDA_ANTICIPO = "03";
    public static final String TICKET_SALIDA_ENAPU = "04";
    public static final String CODIGO_SCOP = "05";
    public static final String NOTA_CREDITO = "07";
    public static final String NOTA_DEBITO = "08";
    public static final String GUIA_REMISION_REMITENTE = "09";
    public static final String RETENCION = "20";
    public static final String GUIA_REMISION_TRANSPORTISTA = "31";
    public static final String PERCEPCION = "40";
    public static final String OTROS_DOCUMENTOS_RELACIONADOS = "99";
    public static final String NUMERACION_DAM = "01";
    public static final String NUMERO_ORDEN_ENTREGA = "02";
    public static final String NUMERO_SCOP = "03";
    public static final String NUMERO_MANIFIESTO_CARGA = "04";
    public static final String NUMERO_CONSTANCIA_DETRACCION = "05";
    public static final String GUIA_REMITENTE_OTROS_DOC_RELACIONADOS = "06";
    public static final String DOCUMENTO_AUTORIZADO = "30";
    public static final String DOCUMENTO_AUTORIZADO_1 = "42";
    public static final String CO_RHE = "R1";

    // Tipos de modalidad de transporte
    public static final String TRANSPORTE_PUBLICO = "01";
    public static final String TRANSPORTE_PRIVADO = "02";

    // Tipos de motivo de traslado
    public static final String MOTIVO_VENTA = "01";
    public static final String MOTIVO_VENTA_CONFIRMACION_COMPRADOR = "14";
    public static final String MOTIVO_COMPRA = "02";
    public static final String MOTIVO_TRASLADO_ESTABLECIMIENTO = "04";
    public static final String MOTIVO_TRASLADO_EMISOR_ITINERANTE = "18";
    public static final String MOTIVO_IMPORTACION = "08";
    public static final String MOTIVO_EXPORTACION = "09";
    public static final String MOTIVO_TRASLADO_ZONA_PRIMARIA = "19";
    public static final String MOTIVO_OTROS = "13";
    public static final String MOTIVO_VENTA_ENTREGA_TERCEROS = "03";
    public static final String MOTIVO_CONSIGNACION = "05";
    public static final String MOTIVO_DEVOLUCION = "06";
    public static final String MOTIVO_RECOJO_BIENES_TRANSFORMADOS = "07";
    public static final String MOTIVO_TRASLADO_BIENES_PARA_TRANSFORMACION = "17";

    // Grupos de comprobantes
    public static final String GRUPO_TIPODOCUMENTO_COMPROBANTE = "CO";
    public static final String GRUPO_TIPODOCUMENTO_REFERENCIA = "RF";

    // Tipos de notas
    public static final String TIPO_DOCUMENTO_ND = "TIPO_ND";
    public static final String TIPO_DOCUMENTO_NC = "TIPO_NC";

    // Campos adicionales de cabecera
    public static final String PARAMETRO_CABECERA_DIRECCION_FISCAL_CLIENTE = "9003";
    public static final String PARAMETRO_CABECERA_PORCENTAJE_IGV = "9011";
    public static final String PARAMETRO_CABECERA_PORCENTAJE_OTROS_CARGOS = "9370";
    public static final String PARAMETRO_CABECERA_ORDEN_COMPRA = "9043";
    public static final String PARAMETRO_CABECERA_TRADUCCION_INGLES = "9777";
    public static final String PARAMETRO_CABECERA_OBSERVACIONES = "9999";

    // Campos adicionales de detalle
    public static final String PARAMETRO_ITEM_IMPORTE_TICKET = "9122";
    public static final String PARAMETRO_ITEM_PRECIO_UNITARIO_TICKET = "9123";
    public static final String PARAMETRO_ITEM_OBSERVACIONES = "9999";

    // Leyendas
    public static final String PARAMETRO_LEYENDA_MONTO_LETRAS = "1000"; // ComprobanteElectronico
    public static final String PARAMETRO_LEYENDA_TRANSFERENCIA_GRATUITA = "1002";
    public static final String PARAMETRO_LEYENDA_CODIGO_BBSS_DETRACCION = "3000";
    public static final String PARAMETRO_LEYENDA_NUMERO_CTA_BN = "3001";
    public static final String PARAMETRO_LEYENDA_TELEFONO_EMISOR = "9000";
    public static final String PARAMETRO_LEYENDA_OBSERVACION_DETALLE = "9002";
    public static final String PARAMETRO_LEYENDA_OBSERVACION_DETRACCION = "2006";

    public static final String NO_PARAMETRO = "DOC_LEY";
    public static final String NO_PARAMETRO_IT = "DOC_LEY_IT";
    //	Solo aparecer  las leyendas en estos tipoOperacion 
    public static final String PARAMETRO_LEYENDA_OPERACCION_DETRACCION_A = "0202";
    public static final String PARAMETRO_LEYENDA_OPERACCION_DETRACCION_B = "0205";

    // Importes
    public static final String RESUMEN_OP_GRAVADA = "Op. Gravada";
    public static final String RESUMEN_OP_INAFECTA = "Op. Inafecta";
    public static final String RESUMEN_OP_EXONARADAS = "Op. Exonerada";
    public static final String RESUMEN_OP_GRATUITAS = "Op. Gratuita";
    public static final String RESUMEN_IGV = "I.G.V";
    public static final String RESUMEN_IVAP = "IVAP";
    public static final String RESUMEN_DESCUENTOS_GLOBALES = "Descuentos Globales";
    public static final String RESUMEN_CARGOS_GLOBALES = "Cargos Globales";
    public static final String RESUMEN_TOTAL_DESCUENTOS = "Total Descuentos";
    public static final String RESUMEN_TOTAL_ATICIPO = "(-) Anticipos";
    public static final String RESUMEN_ISC = "I.S.C";
    public static final String RESUMEN_OTROS_TRIBUTOS = "Otros Tributos";
    public static final String RESUMEN_OTROS_CARGOS = "Otros Cargos";
    public static final String RESUMEN_TOTAL_OTROS_CARGOS = "Total Otros Cargos";
    public static final String RESUMEN_IMPORTE_TOTAL = "Importe Total";
    public static final String RESUMEN_OP_EXPORTACION = "Op. Exportacion";
    public static final String VALIDAR_VENTA_ARROZ_PILADO = "0";
    public static final String RESUMEN_SUB_TOTAL = "Sub Total";
    public static final String RESUMEN_TOTAL_ATICIPO1 = "Anticipo sin IGV";
    public static final String RESUMEN_TOTAL_ATICIPO2 = "Anticipo";
    public static final String RESUMEN_ICBPER = "ICBPER";

    // Importes
    //public static final String RESUMEN_OP_GRAVADA_EXP = "Op. Gravada [Graved Operation]";
    public static final String RESUMEN_OP_GRAVADA_EXP = "Op. Gravada";
    public static final String RESUMEN_OP_INAFECTA_EXP = "Op. Inafecta [Inafected Operation]";
    public static final String RESUMEN_OP_EXONARADAS_EXP = "Op. Exonerada [Exonerated Operation]";
    public static final String RESUMEN_OP_GRATUITAS_EXP = "Op. Gratuita";
    public static final String RESUMEN_IGV_EXP = "I.G.V. [Peruvian Taxes]";
    public static final String RESUMEN_DESCUENTOS_GLOBALES_EXP = "Descuentos Globales";
    public static final String RESUMEN_TOTAL_DESCUENTOS_EXP = "Total Descuentos";
    public static final String RESUMEN_ISC_EXP = "I.S.C";
    public static final String RESUMEN_OTROS_TRIBUTOS_EXP = "Otros Tributos";
    public static final String RESUMEN_OTROS_CARGOS_EXP = "Otros Cargos";
    public static final String RESUMEN_IMPORTE_TOTAL_EXP = "Importe Total [Total Amount]";
    public static final String RESUMEN_OP_EXPORTACION_EXP = "Op. Exportacion";

    // Cabceeras
    public static final String ADICIONAL_CABECERANOTA_FECHA_DOC_AFECTADO = "Fecha de Comprobante Afectado:";

    // Parametros
    public static final String PARAMETRO_RUTA_TEMPORAL = "directorioTemporal";
    public static final String PARAMETRO_RUTA_JASPER = "directorioJasper";
    public static final String PARAMETRO_TIPO_IMPRESION = "tipoImpresion";
    public static final String PARAMETRO_ARCHIVO_JASPER = "jasperFile";
    public static final String PARAMETRO_TRADUCCION_INGLES_JASPER = "traduccionIngles";
    public static final String ARCHIVO_JASPER = "ReporteDocumentoContenedor.jasper";
    public static final String RUTA_TEMPORAL = "resources\\tmp" + ROOT;

    // Rutas - Comprobantes
    public static final String RUTA_JASPER_HORIZONTAL_FACTURA_PRD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "horizontal" + ROOT + "producto" + ROOT + "factura";
    public static final String RUTA_JASPER_HORIZONTAL_FACTURA_SRV = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "horizontal" + ROOT + "servicio" + ROOT + "factura";
    public static final String RUTA_JASPER_HORIZONTAL_BOLETA_PRD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "horizontal" + ROOT + "producto" + ROOT + "boleta";
    public static final String RUTA_JASPER_HORIZONTAL_BOLETA_SRV = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "horizontal" + ROOT + "servicio" + ROOT + "boleta";
    public static final String RUTA_JASPER_HORIZONTAL_NOTA_CREDITO_PRD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "horizontal" + ROOT + "producto" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_HORIZONTAL_NOTA_CREDITO_SRV = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "horizontal" + ROOT + "servicio" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_HORIZONTAL_NOTA_DEBITO_PRD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "horizontal" + ROOT + "producto" + ROOT + "nota_debito";
    public static final String RUTA_JASPER_HORIZONTAL_NOTA_DEBITO_SRV = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "horizontal" + ROOT + "servicio" + ROOT + "nota_debito";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_PRD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "vertical" + ROOT + "producto" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_SRV = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "vertical" + ROOT + "servicio" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_PRD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "vertical" + ROOT + "producto" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_SRV = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "vertical" + ROOT + "servicio" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_PRD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "vertical" + ROOT + "producto" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_SRV = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "vertical" + ROOT + "servicio" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_PRD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "vertical" + ROOT + "producto" + ROOT + "nota_debito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_SRV = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "vertical" + ROOT + "servicio" + ROOT + "nota_debito";

    // Rutas - Guia de Remision
    public static final String RUTA_JASPER_HORIZONTAL_GUIA_REMITENTE = "resources" + ROOT + "jaspers" + ROOT + "guias" + ROOT + "remision_remitente" + ROOT + "horizontal";
    public static final String RUTA_JASPER_VERTICAL_GUIA_REMITENTE = "resources" + ROOT + "jaspers" + ROOT + "guias" + ROOT + "remision_remitente" + ROOT + "vertical";

    // Rutas - Retencion
    public static final String RUTA_JASPER_HORIZONTAL_RETENCION = "resources" + ROOT + "jaspers" + ROOT + "retencion" + ROOT + "horizontal";
    public static final String RUTA_JASPER_VERTICAL_RETENCION = "resources" + ROOT + "jaspers" + ROOT + "retencion" + ROOT + "vertical";

    // Rutas - Percepcion
    public static final String RUTA_JASPER_HORIZONTAL_PERCEPCION = "resources" + ROOT + "jaspers" + ROOT + "percepcion" + ROOT + "horizontal";
    public static final String RUTA_JASPER_VERTICAL_PERCEPCION = "resources" + ROOT + "jaspers" + ROOT + "percepcion" + ROOT + "vertical";

    // Rutas - Documento Autorizado
    //public static final String RUTA_JASPER_HORIZONTAL_DOCUMENTO_AUTORIZADO = "resources" + ROOT + "jaspers" + ROOT + "documento_autorizado" + ROOT + "horizontal";
    public static final String RUTA_JASPER_VERTICAL_DOCUMENTO_AUTORIZADO = "resources" + ROOT + "jaspers" + ROOT + "documento_autorizado" + ROOT + "vertical";

    // Rutas - Guia de Remision Transportista
    public static final String RUTA_JASPER_HORIZONTAL_GUIA_TRANSPORTISTA = "resources" + ROOT + "jaspers" + ROOT + "guias" + ROOT + "remision_transportista" + ROOT + "horizontal";
    public static final String RUTA_JASPER_VERTICAL_GUIA_TRANSPORTISTA = "resources" + ROOT + "jaspers" + ROOT + "guias" + ROOT + "remision_transportista" + ROOT + "vertical";

    // Rutas - Ticket
    public static final String RUTA_JASPER_TICKET_FACTURA = "resources" + ROOT + "jaspers" + ROOT + "ticket" + ROOT + "factura";
    public static final String RUTA_JASPER_TICKET_BOLETA = "resources" + ROOT + "jaspers" + ROOT + "ticket" + ROOT + "boleta";
    public static final String RUTA_JASPER_TICKET_NOTA_CREDITO = "resources" + ROOT + "jaspers" + ROOT + "ticket" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_TICKET_NOTA_DEBITO = "resources" + ROOT + "jaspers" + ROOT + "ticket" + ROOT + "nota_debito";

    // Rutas - Ticket Valor Venta
    public static String RUTA_JASPER_TICKET_VALOR_VENTA_FACTURA = "resources" + ROOT + "jaspers" + ROOT + "ticket_valor_venta" + ROOT + "factura";
    public static String RUTA_JASPER_TICKET_VALOR_VENTA_BOLETA = "resources" + ROOT + "jaspers" + ROOT + "ticket_valor_venta" + ROOT + "boleta";
    public static String RUTA_JASPER_TICKET_VALOR_VENTA_NOTA_CREDITO = "resources" + ROOT + "jaspers" + ROOT + "ticket_valor_venta" + ROOT + "nota_credito";
    public static String RUTA_JASPER_TICKET_VALOR_VENTA_NOTA_DEBITO = "resources" + ROOT + "jaspers" + ROOT + "ticket_valor_venta" + ROOT + "nota_debito";

    // Rutas - Personalizados
    public static String RUTA_JASPER_VERTICAL_COMPROBANTES_VI1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "iccgsa";
    public static String RUTA_JASPER_VERTICAL_COMPROBANTES_VC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "copa_airlines";
    public static String RUTA_JASPER_VERTICAL_COMPROBANTES_VEC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "echecopar";
    //public static String RUTA_JASPER_VERTICAL_COMPROBANTES_VLV1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "laviga";

    //public static String RUTA_JASPER_VERTICAL_COMPROBANTES_VCP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "calsa";	
    public static String RUTA_JASPER_VERTICAL_COMPROBANTE_101_VCP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "calsa" + ROOT + "comprobante_101";
    public static String RUTA_JASPER_VERTICAL_COMPROBANTE_102_VCP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "calsa" + ROOT + "comprobante_102";

    public static String RUTA_JASPER_VERTICAL_COMPROBANTES_VU1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "unibanca";
    public static String RUTA_JASPER_VERTICAL_COMPROBANTES_VMD1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "maestranza";
    public static String RUTA_JASPER_VERTICAL_COMPROBANTES_VP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pepsico";
    public static String RUTA_JASPER_VERTICAL_COMPROBANTES_VHV1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "hv_contratistas";
    public static String RUTA_JASPER_VERTICAL_COMPROBANTES_VM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "minera_veta_dorada";
    public static String RUTA_JASPER_VERTICAL_COMPROBANTES_VET1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "estec";
    public static String RUTA_JASPER_VERTICAL_COMPROBANTES_VSC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "scania";
    public static String RUTA_JASPER_VERTICAL_COMPROBANTES_VFL1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "filtro_lys";
    public static String RUTA_JASPER_VERTICAL_COMPROBANTES_VRTC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "rtc";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VJCH1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jch_llantas" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VJCH1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jch_llantas" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VJCH1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jch_llantas" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VJCH1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jch_llantas" + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VND1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "vend_sac" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VND1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "vend_sac" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VND1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "vend_sac" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VND1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "vend_sac" + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VINKF1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "inkaferro" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VINKF1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "inkaferro" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VINKF1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "inkaferro" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VINKF1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "inkaferro" + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VART1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "arti_sa" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VART1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "arti_sa" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VART1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "arti_sa" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VART1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "arti_sa" + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VSUD1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "procesadora_sudamericana" + ROOT
            + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VSUD1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "procesadora_sudamericana" + ROOT
            + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VSUD1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "procesadora_sudamericana" + ROOT
            + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VSUD1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "procesadora_sudamericana" + ROOT
            + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VTRD1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sudamericana_trading" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VTRD1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sudamericana_trading" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VTRD1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sudamericana_trading" + ROOT
            + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VTRD1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sudamericana_trading" + ROOT
            + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VEXN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "exanco" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VEXN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "exanco" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VEXN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "exanco" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VEXN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "exanco" + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VSQM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sqm_vitas" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VSQM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sqm_vitas" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VSQM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sqm_vitas" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VSQM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sqm_vitas" + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_RETENCION_VLV1 = "resources" + ROOT + "jaspers" + ROOT + "retencion" + ROOT + "personalizado" + ROOT + "la_viga";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VPTH1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "petrothor" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VPTH1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "petrothor" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VPTH1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "petrothor" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VPTH1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "petrothor" + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VIPA1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ipae" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VIPA1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ipae" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VIPA1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ipae" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VIPA1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ipae" + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VSTL1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "stoller_peru" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VSTL1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "stoller_peru" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VSTL1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "stoller_peru" + ROOT
            + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VSTL1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "stoller_peru" + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VGSY1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "garcia_sayan" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VGSY1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "garcia_sayan" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VGSY1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "garcia_sayan" + ROOT
            + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VGSY1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "garcia_sayan" + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VLCG1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "lc_group" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VLCG1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "lc_group" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VLCG1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "lc_group" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VLCG1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "lc_group" + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VPP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "perupetro" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VPP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "perupetro" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VPP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "perupetro" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VPP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "perupetro" + ROOT + "nota_debito";
//	public static String RUTA_JASPER_VERTICAL_FACTURA_VDV1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "depositos_ventas" + ROOT + "factura";
//	public static String RUTA_JASPER_VERTICAL_BOLETA_VDV1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "depositos_ventas" + ROOT + "boleta";
//	public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VDV1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "depositos_ventas" + ROOT
//			+ "nota_credito";
//	public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VDV1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "depositos_ventas" + ROOT
//			+ "nota_debito";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VCMS1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "comacsa" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VCMS1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "comacsa" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VCMS1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "comacsa" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VCMS1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "comacsa" + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VRZZ1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "razzeto" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VRZZ1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "razzeto" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VRZZ1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "razzeto" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VRZZ1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "razzeto" + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VPFM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "plastiform" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VPFM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "plastiform" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VPFM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "plastiform" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VPFM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "plastiform" + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VCNC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cinecolor" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VCNC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cinecolor" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VCNC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cinecolor" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VCNC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cinecolor" + ROOT + "nota_debito";

    public static String RUTA_JASPER_VERTICAL_FACTURA_VCNC2 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cinecolorE" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VCNC2 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cinecolorE" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VCNC2 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cinecolorE" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VCNC2 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cinecolorE" + ROOT + "nota_debito";

    public static String RUTA_JASPER_VERTICAL_FACTURA_VITB1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "itbcp" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VITB1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "itbcp" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VITB1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "itbcp" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VITB1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "itbcp" + ROOT + "nota_debito";

    public static String RUTA_JASPER_VERTICAL_FACTURA_VFCT1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "fierro_centro" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VFCT1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "fierro_centro" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VFCT1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "fierro_centro" + ROOT
            + "nota_credito";

    public static String RUTA_JASPER_VERTICAL_GUIA_REMISION_VRLP1 = "resources" + ROOT + "jaspers" + ROOT + "guias" + ROOT + "remision_remitente" + ROOT + "personalizado" + ROOT + "reliper";
    public static String RUTA_JASPER_VERTICAL_GUIA_REMISION_VQMP = "resources" + ROOT + "jaspers" + ROOT + "guias" + ROOT + "remision_remitente" + ROOT + "personalizado" + ROOT + "quimapol";
    public static String RUTA_JASPER_VERTICAL_GUIA_REMISION_VRFX = "resources" + ROOT + "jaspers" + ROOT + "guias" + ROOT + "remision_remitente" + ROOT + "personalizado" + ROOT + "refax";
    public static String RUTA_JASPER_VERTICAL_GUIA_REMISION_VRMT = "resources" + ROOT + "jaspers" + ROOT + "guias" + ROOT + "remision_remitente" + ROOT + "personalizado" + ROOT + "ronco_motors";
    public static String RUTA_JASPER_VERTICAL_GUIA_REMISION_VLBN1 = "resources" + ROOT + "jaspers" + ROOT + "guias" + ROOT + "remision_remitente" + ROOT + "personalizado" + ROOT + "lubrinegocios";

    public static final String RUTA_JASPER_VERTICAL_DOCUMENTO_AUTORIZADO_VAMX = "resources" + ROOT + "jaspers" + ROOT + "documento_autorizado" + ROOT + "personalizado" + ROOT + "amex" + ROOT + "dae";

    public static final String RUTA_JASPER_VERTICAL_DOCUMENTO_AUTORIZADO_HPMP = "resources" + ROOT + "jaspers" + ROOT + "documento_autorizado" + ROOT + "personalizado" + ROOT + "pmp";
    public static final String RUTA_JASPER_VERTICAL_DOCUMENTO_AUTORIZADO_VALG = "resources" + ROOT + "jaspers" + ROOT + "documento_autorizado" + ROOT + "personalizado" + ROOT + "alignet" + ROOT + "dae";

    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VFCT1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "fierro_centro" + ROOT + "nota_debito";
    public static final String RUTA_JASPER_VERTICAL_RETENCION_VPS1 = "resources" + ROOT + "jaspers" + ROOT + "retencion" + ROOT + "personalizado" + ROOT + "proc_sudamericana";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VPTM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "proterm" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VPTM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "proterm" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VPTM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "proterm" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VPTM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "proterm" + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_RETENCION_VPTM1 = "resources" + ROOT + "jaspers" + ROOT + "retencion" + ROOT + "personalizado" + ROOT + "proterm";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VTYP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "typsa" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VTYP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "typsa" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VTYP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "typsa" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VTYP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "typsa" + ROOT + "nota_debito";
//	public static String RUTA_JASPER_VERTICAL_FACTURA_VFRK1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "franks" + ROOT + "factura";
//	public static String RUTA_JASPER_VERTICAL_BOLETA_VFRK1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "franks" + ROOT + "boleta";
//	public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VFRK1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "franks" + ROOT + "nota_credito";
//	public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VFRK1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "franks" + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VMBD1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "megabanda" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VMBD1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "megabanda" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VMBD1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "megabanda" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VMBD1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "megabanda" + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VGRC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "grucoin" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VGRC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "grucoin" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VGRC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "grucoin" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VGRC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "grucoin" + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VSKN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sakana" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_FACTURA_EXPORTACION_VSKN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sakana" + ROOT
            + "factura_exportacion";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VSKN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sakana" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VSKN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sakana" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VSKN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sakana" + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VAR1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "arin" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VAR1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "arin" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VAR1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "arin" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VAR1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "arin" + ROOT + "nota_debito";
//	public static String RUTA_JASPER_VERTICAL_FACTURA_VYCF1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ychiflex" + ROOT + "factura";
//	public static String RUTA_JASPER_VERTICAL_BOLETA_VYCF1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ychiflex" + ROOT + "boleta";
//	public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VYCF1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ychiflex" + ROOT + "nota_credito";
//	public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VYCF1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ychiflex" + ROOT + "nota_debito";

//	public static String RUTA_JASPER_VERTICAL_FACTURA_VPTP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "proterm" + ROOT + "factura";
//	public static String RUTA_JASPER_VERTICAL_BOLETA_VPTP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "proterm" + ROOT + "boleta";
//	public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VPTP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "proterm" + ROOT + "nota_credito";
//	public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VPTP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "proterm" + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VBUS1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "business" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VBUS1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "business" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VBUS1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "business" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VBUS1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "business" + ROOT + "nota_debito";

    public static String RUTA_JASPER_VERTICAL_FACTURA_VANA1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ana" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VANA1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ana" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VANA1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ana" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VANA1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ana" + ROOT + "nota_debito";

//	public static String RUTA_JASPER_VERTICAL_FACTURA_VOHMI1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ohmi" + ROOT + "factura";
//	public static String RUTA_JASPER_VERTICAL_BOLETA_VOHMI1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ohmi" + ROOT + "boleta";
//	public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VOHMI1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ohmi" + ROOT + "nota_credito";
//	public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VOHMI1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ohmi" + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VPVE1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pevoex" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VPVE1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pevoex" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VPVE1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pevoex" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VPVE1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pevoex" + ROOT + "nota_debito";

    public static String RUTA_JASPER_VERTICAL_FACTURA_VPDM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "produmar" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VPDM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "produmar" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VPDM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "produmar" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VPDM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "produmar" + ROOT + "nota_debito";

    public static String RUTA_JASPER_VERTICAL_FACTURA_VJVA1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jv_ascensores" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VJVA1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jv_ascensores" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VJVA1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jv_ascensores" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VJVA1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jv_ascensores" + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_GUIA_REMISION_VJVA1 = "resources" + ROOT + "jaspers" + ROOT + "guias" + ROOT + "remision_remitente" + ROOT + "personalizado" + ROOT + "jv_ascensores";

    public static String RUTA_JASPER_VERTICAL_FACTURA_VTT1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "tata_consulting" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VTT1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "tata_consulting" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VTT1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "tata_consulting" + ROOT
            + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VTT1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "tata_consulting" + ROOT
            + "nota_debito";

//	public static String RUTA_JASPER_VERTICAL_FACTURA_VFSM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "fundo_sanmiguel" + ROOT + "factura";
//	public static String RUTA_JASPER_VERTICAL_BOLETA_VFSM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "fundo_sanmiguel" + ROOT + "boleta";
//	public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VFSM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "fundo_sanmiguel" + ROOT
//			+ "nota_credito";
//	public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VFSM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "fundo_sanmiguel" + ROOT
//			+ "nota_debito";
    public static String RUTA_JASPER_VERTICAL_FACTURA_VPMC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pmp" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VPMC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pmp" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VPMC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pmp" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VPMC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pmp" + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_DAE_VPMC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pmp" + ROOT + "nota_credito_dae";

    public static String RUTA_JASPER_HORIZONTAL_FACTURA_HMT1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "mitsui" + ROOT + "factura";
    public static String RUTA_JASPER_HORIZONTAL_BOLETA_HMT1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "mitsui" + ROOT + "boleta";
    public static String RUTA_JASPER_HORIZONTAL_NOTA_CREDITO_HMT1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "mitsui" + ROOT + "nota_credito";
    public static String RUTA_JASPER_HORIZONTAL_NOTA_DEBITO_HMT1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "mitsui" + ROOT + "nota_debito";

    public static String RUTA_JASPER_VERTICAL_FACTURA_VSC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "scania" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VSC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "scania" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VSC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "scania" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VSC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "scania" + ROOT + "nota_debito";

    public static String RUTA_JASPER_VERTICAL_FACTURA_VTEP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "tecsur" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VTEP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "tecsur" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VTEP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "tecsur" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VTEP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "tecsur" + ROOT + "nota_debito";

    public static String RUTA_JASPER_VERTICAL_FACTURA_VLS1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "luz_del_sur" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VLS1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "luz_del_sur" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VLS1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "luz_del_sur" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VLS1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "luz_del_sur" + ROOT + "nota_debito";

    public static String RUTA_JASPER_VERTICAL_FACTURA_VGQ1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "grupo_quiroga" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VGQ1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "grupo_quiroga" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VGQ1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "grupo_quiroga" + ROOT
            + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VGQ1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "grupo_quiroga" + ROOT + "nota_debito";

    public static String RUTA_JASPER_VERTICAL_FACTURA_VCN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "casanova" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VCN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "casanova" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VCN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "casanova" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VCN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "casanova" + ROOT + "nota_debito";

    public static String RUTA_JASPER_VERTICAL_FACTURA_VPC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pecar" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VPC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pecar" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VPC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pecar" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VPC1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pecar" + ROOT + "nota_debito";

    public static String RUTA_JASPER_VERTICAL_FACTURA_VFEF1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "export_fruit" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VFEF1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "export_fruit" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VFEF1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "export_fruit"
            + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VFEF1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "export_fruit"
            + ROOT + "nota_debito";
    public static String RUTA_JASPER_VERTICAL_RETENCION_HV1 = "resources" + ROOT + "jaspers" + ROOT + "retencion" + ROOT + "personalizado" + ROOT + "havas";

    public static String RUTA_JASPER_VERTICAL_FACTURA_VPR1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "prolan" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VPR1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "prolan" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VPR1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "prolan" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VPR1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "prolan" + ROOT + "nota_debito";

    public static String RUTA_JASPER_VERTICAL_FACTURA_VSHN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "shenandoa" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VSHN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "shenandoa" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VSHN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "shenandoa" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VSHN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "shenandoa" + ROOT + "nota_debito";

    public static String RUTA_JASPER_VERTICAL_FACTURA_VER1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ergon" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VER1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ergon" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VER1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ergon" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VER1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ergon" + ROOT + "nota_debito";

//	public static String RUTA_JASPER_VERTICAL_FACTURA_VBO1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "bolsipol" + ROOT + "factura";
//	public static String RUTA_JASPER_VERTICAL_BOLETA_VBO1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "bolsipol" + ROOT + "boleta";
//	public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VBO1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "bolsipol" + ROOT + "nota_credito";
//	public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VBO1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "bolsipol" + ROOT + "nota_debito";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_VAQT1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "aqmin_trading" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VAQT1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "aqmin_trading" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VAQT1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "aqmin_trading"
            + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VAQT1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "aqmin_trading" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VCRS1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "crasmer" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VCRS1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "crasmer" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VCRS1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "crasmer" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VCRS1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "crasmer" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VRMD1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "raimoindi" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VRMD1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "raimoindi" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VRMD1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "raimoindi" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VRMD1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "raimoindi" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VFUN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "funvesa" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VFUN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "funvesa" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VFUN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "funvesa" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VFUN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "funvesa" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VFCT2 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sermefit" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VFCT2 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sermefit" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VFCT2 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sermefit" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VFCT2 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sermefit" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VFCT3 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sermefit_grupo" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VFCT3 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sermefit_grupo" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VFCT3 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sermefit_grupo" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VFCT3 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sermefit_grupo" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VMA1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "manuel_aramburu" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VMA1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "manuel_aramburu" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VMA1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "manuel_aramburu" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VMA1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "manuel_aramburu" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VPO1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "prosac" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VPO1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "prosac" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VPO1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "prosac" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VPO1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "prosac" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_WBUS1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "busch" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_WBUS1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "busch" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_WBUS1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "busch" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_WBUS1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "busch" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VTCH = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "technology" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VTCH = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "technology" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VTCH = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "technology" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VTCH = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "technology" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VCDF = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "distribuidora" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VCDF = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "distribuidora" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VCDF = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "distribuidora" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VCDF = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "distribuidora" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VSIMT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "mt_vsi" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VSIMT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "mt_vsi" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VSIMT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "mt_vsi" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VSIMT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "mt_vsi" + ROOT + "nota_debito";
    public static final String RUTA_JASPER_VERTICAL_RETENCION_VSIMT = "resources" + ROOT + "jaspers" + ROOT + "retencion" + ROOT + "personalizado" + ROOT + "mt_vsi";
    public static final String RUTA_JASPER_VERTICAL_RETENCION_VMT = "resources" + ROOT + "jaspers" + ROOT + "retencion" + ROOT + "personalizado" + ROOT + "mt";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VLBN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "lubrinegocios" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VLBN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "lubrinegocios" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VLBN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "lubrinegocios" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VLBN1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "lubrinegocios" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VCA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "comercial_alimenticia" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VCA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "comercial_alimenticia" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VCA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "comercial_alimenticia" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VCA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "comercial_alimenticia" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VORO1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "de_oro" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_EXPORTACION_VORO1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "de_oro" + ROOT + "factura_exportacion";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VORO1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "de_oro" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VORO1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "de_oro" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VORO1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "de_oro" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VORO1_EST = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "de_oro" + ROOT + "de_oro_estandar" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VORO1_EST = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "de_oro" + ROOT + "de_oro_estandar" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VORO1_EST = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "de_oro" + ROOT + "de_oro_estandar" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VORO1_EST = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "de_oro" + ROOT + "de_oro_estandar" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VCAI1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "campos_abogados" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VCAI1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "campos_abogados" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VCAI1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "campos_abogados" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VCAI1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "campos_abogados" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VACO1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "atlas_copco" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VACO1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "atlas_copco" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VACO1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "atlas_copco" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VACO1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "atlas_copco" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VRLP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "reliper" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VRLP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "reliper" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VRLP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "reliper" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VRLP1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "reliper" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VCID1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cidasa" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VCID1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cidasa" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VCID1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cidasa" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VCID1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cidasa" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VSTD1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "standford" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VSTD1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "standford" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VSTD1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "standford" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VSTD1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "standford" + ROOT + "nota_debito";
    public static final String RUTA_JASPER_VERTICAL_RETENCION_VSTD1 = "resources" + ROOT + "jaspers" + ROOT + "retencion" + ROOT + "personalizado" + ROOT + "standford";
    public static final String RUTA_JASPER_VERTICAL_RETENCION_VHOL = "resources" + ROOT + "jaspers" + ROOT + "retencion" + ROOT + "personalizado" + ROOT + "holguin";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VJAM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jamael" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_EXPORTACION_VJAM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jamael" + ROOT + "factura_exportacion";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VJAM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jamael" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VJAM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jamael" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VJAM1 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jamael" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VUEZU = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "uezu_comercial" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VUEZU = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "uezu_comercial" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VUEZU = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "uezu_comercial" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VUEZU = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "uezu_comercial" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VUNPL = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "unionplast" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VUNPL = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "unionplast" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VUNPL = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "unionplast" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VUNPL = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "unionplast" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_EXPORTACION_VFGP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "flint_group" + ROOT + "factura_exportacion";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VECO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ecociencia" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VECO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ecociencia" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VECO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ecociencia" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VECO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ecociencia" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VADP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "aceros_del_peru" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VADP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "aceros_del_peru" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VADP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "aceros_del_peru" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VADP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "aceros_del_peru" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VIPE = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "implementos_peru" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VIPE = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "implementos_peru" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VIPE = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "implementos_peru" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VIPE = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "implementos_peru" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VINEN = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "inland" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VINEN = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "inland" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VINEN = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "inland" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VINEN = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "inland" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VACO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "acoinsa" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VACO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "acoinsa" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VACO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "acoinsa" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VACO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "acoinsa" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VASIA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "asia" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VASIA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "asia" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VASIA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "asia" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VASIA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "asia" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VPCO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "process_control" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VPCO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "process_control" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VPCO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "process_control" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VPCO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "process_control" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VPCORP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "petrocorp" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VPCORP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "petrocorp" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VPCORP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "petrocorp" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VPCORP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "petrocorp" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VDROG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "drogavet" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VDROG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "drogavet" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VDROG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "drogavet" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VDROG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "drogavet" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VEJMC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ejmac" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VEJMC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ejmac" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VEJMC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ejmac" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VEJMC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ejmac" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VCHANG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "chang" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VCHANG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "chang" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VCHANG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "chang" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VCHANG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "chang" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VTRANS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "transervis" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VTRANS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "transervis" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VTRANS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "transervis" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VTRANS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "transervis" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VMINDS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "mineradeisi" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VMIND = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "mineradeisi" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VMIND = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "mineradeisi" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VMIND = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "mineradeisi" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VLOGIS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "logistic" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VLOGIS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "logistic" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VLOGIS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "logistic" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VLOGIS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "logistic" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VGRUPO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "grupo" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VGRUPO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "grupo" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VGRUPO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "grupo" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VGRUPO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "grupo" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VSEPHA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "seven" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VSEPHA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "seven" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VSEPHA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "seven" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VSEPHA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "seven" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VMACHI = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "machines" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VMACHI = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "machines" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VMACHI = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "machines" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VMACHI = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "machines" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VINTE = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "integral" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VINTE = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "integral" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VINTE = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "integral" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VINTE = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "integral" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VEVOL = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "evol" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VEVOL = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "evol" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VEVOL = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "evol" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VEVOL = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "evol" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VSEAC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "seacorp" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_EXPORTACION_VSEAC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "seacorp" + ROOT + "factura_exportacion";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VSEAC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "seacorp" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VSEAC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "seacorp" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VSEAC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "seacorp" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_001_VPAC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pacific" + ROOT + "factura_001";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_002_VPAC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pacific" + ROOT + "factura_002";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_003_VPAC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pacific" + ROOT + "factura_003";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_004_VPAC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pacific" + ROOT + "factura_004";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_005_VPAC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pacific" + ROOT + "factura_005";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_006_VPAC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pacific" + ROOT + "factura_006";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VPAC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pacific" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VPAC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pacific" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VPAC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pacific" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VPAC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pacific" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VSOL = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "solara" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_EXPORTACION_VSOL = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "solara" + ROOT + "factura_exportacion";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VSOL = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "solara" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VSOL = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "solara" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VSOL = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "solara" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VMA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "masacero" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VMA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "masacero" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VMA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "masacero" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VMA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "masacero" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VMMP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "macatt" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VMMP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "macatt" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VMMP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "macatt" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VMMP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "macatt" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VTAC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "survey" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VTAC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "survey" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VTAC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "survey" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VTAC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "survey" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VMULT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "multiservicios" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VMULT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "multiservicios" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VMULT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "multiservicios" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VMULT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "multiservicios" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VPROS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "prosoldes" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VPROS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "prosoldes" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VPROS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "prosoldes" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VPROS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "prosoldes" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VNICO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "grupo_exp" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_EXPORTACION_VNICO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "grupo_exp" + ROOT
            + "factura_exportacion";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VNICO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "grupo_exp" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VNICO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "grupo_exp" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VNICO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "grupo_exp" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VILA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ilaria" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VILA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ilaria" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VILA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ilaria" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VILA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ilaria" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VENV = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "envase" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VENV = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "envase" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VENV = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "envase" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VENV = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "envase" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VEDI = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ediciones" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VEDI = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ediciones" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VEDI = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ediciones" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VEDI = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ediciones" + ROOT + "nota_debito";

//	public static final String RUTA_JASPER_VERTICAL_FACTURA_VTKTP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "paradigma" + ROOT + "factura";
//	public static final String RUTA_JASPER_VERTICAL_BOLETA_VTKTP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "paradigma" + ROOT + "boleta";
//	public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VTKTP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "paradigma" + ROOT + "nota_credito";
//	public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VTKTP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "paradigma" + ROOT + "nota_debito";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_VOSAKA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "osaka" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VOSAKA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "osaka" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VOSAKA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "osaka" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VOSAKA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "osaka" + ROOT + "nota_debito";

//	public static final String RUTA_JASPER_VERTICAL_FACTURA_VAZA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "aza_graphic" + ROOT + "factura";
//	public static final String RUTA_JASPER_VERTICAL_BOLETA_VAZA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "aza_graphic" + ROOT + "boleta";
//	public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VAZA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "aza_graphic" + ROOT + "nota_credito";
//	public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VAZA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "aza_graphic" + ROOT + "nota_debito";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_VTMD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "tendencia_moda" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VTMD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "tendencia_moda" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VTMD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "tendencia_moda" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VTMD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "tendencia_moda" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_V21 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "producto_v21" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_V21 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "producto_v21" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_V21 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "producto_v21" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_V21 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "producto_v21" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_RECEPTOR_V21 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "producto_receptor_v21" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_RECEPTOR_V21 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "producto_receptor_v21" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_RECEPTOR_V21 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "producto_receptor_v21" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_RECEPTOR_V21 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "producto_receptor_v21" + ROOT + "nota_debito";
    public static final String RUTA_JASPER_VERTICAL_RHE_RECEPTOR_V21 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "producto_receptor_v21" + ROOT + "recibo_honorario";

    //public static final String RUTA_JASPER_VERTICAL_FACTURA_V21 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "vertical" + ROOT + "producto_v21" + ROOT + "factura";
    //public static final String RUTA_JASPER_VERTICAL_BOLETA_V21 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "vertical" + ROOT + "producto_v21" + ROOT + "boleta";
    //public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_V21 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "vertical" + ROOT + "producto_v21" + ROOT + "nota_credito";
    //public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_V21 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "vertical" + ROOT + "producto_v21" + ROOT + "nota_debito";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_TKT21 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ticket_21" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_TKT21 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ticket_21" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_TKT21 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ticket_21" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_TKT21 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ticket_21" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_TKTV21 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ticket_valor_venta_21" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_TKTV21 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ticket_valor_venta_21" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_TKTV21 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ticket_valor_venta_21" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_TKTV21 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ticket_valor_venta_21" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VITF = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "interfashionmoda" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VITF = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "interfashionmoda" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VITF = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "interfashionmoda" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VITF = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "interfashionmoda" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VFUCS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "fucsa" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VFUCS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "fucsa" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VFUCS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "fucsa" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VFUCS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "fucsa" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VGST = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "goldstar" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VGST = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "goldstar" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VGST = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "goldstar" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VGST = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "goldstar" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VCAT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "caterpillar" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VCAT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "caterpillar" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VCAT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "caterpillar" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VCAT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "caterpillar" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VWCT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "clinicaTrial" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VWCT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "clinicaTrial" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VWCT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "clinicaTrial" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VWCT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "clinicaTrial" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VPAY = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pagosonlineperu" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VPAY = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pagosonlineperu" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VPAY = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pagosonlineperu" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VPAY = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "pagosonlineperu" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VDIG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "dirige" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VDIG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "dirige" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VDIG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "dirige" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VDIG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "dirige" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VARD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "arida" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VARD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "arida" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VARD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "arida" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VARD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "arida" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VIWA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "iwagen" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VIWA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "iwagen" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VIWA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "iwagen" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VIWA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "iwagen" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VBMT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "mining" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VBMT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "mining" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VBMT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "mining" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VBMT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "mining" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VCMP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cellmark" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VCMP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cellmark" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VCMP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cellmark" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VCMP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cellmark" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VCAR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sanatonio" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_001_VCAR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sanatonio" + ROOT + "factura_001";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_003_VCAR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sanatonio" + ROOT + "factura_003";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_005_VCAR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sanatonio" + ROOT + "factura_005";

    public static final String RUTA_JASPER_VERTICAL_BOLETA_VCAR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sanatonio" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VCAR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sanatonio" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VCAR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sanatonio" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VIPRO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "inversionespro" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VIPRO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "inversionespro" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VIPRO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "inversionespro" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VIPRO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "inversionespro" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VJRT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jeritec" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VJRT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jeritec" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VJRT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jeritec" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VJRT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jeritec" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VATC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "atencio" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VATC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "atencio" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VATC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "atencio" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VATC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "atencio" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VINF = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "infomatica" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VINF = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "infomatica" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VINF = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "infomatica" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VINF = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "infomatica" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VISL = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "islay" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_001_VISL = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "islay" + ROOT + "factura_001";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VISL = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "islay" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VISL = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "islay" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VISL = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "islay" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VFRO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ferrosalt" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VFRO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ferrosalt" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VFRO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ferrosalt" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VFRO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ferrosalt" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VCKF = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ckf" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VCKF = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ckf" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VCKF = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ckf" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VCKF = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ckf" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VAQP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "aqplast" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VAQP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "aqplast" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VAQP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "aqplast" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VAQP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "aqplast" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VSPC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sapisco" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VSPC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sapisco" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VSPC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sapisco" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VSPC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sapisco" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VSCS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sulcosa" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VSCS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sulcosa" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VSCS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sulcosa" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VSCS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sulcosa" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VSEL = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "selva" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VSEL = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "selva" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VSEL = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "selva" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VSEL = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "selva" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VCPC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cuprica" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VCPC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cuprica" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VCPC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cuprica" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VCPC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cuprica" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VINF2 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "infhotel2" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VINF2 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "infhotel2" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VINF2 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "infhotel2" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VINF2 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "infhotel2" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VINF3 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "infhotel3" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VINF3 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "infhotel3" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VINF3 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "infhotel3" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VINF3 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "infhotel3" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VCOND = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "condado" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VCOND = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "condado" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VCOND = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "condado" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VCOND = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "condado" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VJMR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jhomeron" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VJMR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jhomeron" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VJMR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jhomeron" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VJMR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jhomeron" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VKSR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "kaeser" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VKSR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "kaeser" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VKSR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "kaeser" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VKSR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "kaeser" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VMNP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "manpower" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VMNP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "manpower" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VMNP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "manpower" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VMNP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "manpower" + ROOT + "nota_debito";
    public static final String RUTA_JASPER_VERTICAL_RETENCION_VMNP = "resources" + ROOT + "jaspers" + ROOT + "retencion" + ROOT + "personalizado" + ROOT + "manpower";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VDKS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "drokasa" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VDKS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "drokasa" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VDKS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "drokasa" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VDKS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "drokasa" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VSTN = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "santisima_trinidad" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VSTN = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "santisima_trinidad" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VSTN = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "santisima_trinidad" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VSTN = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "santisima_trinidad" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VCFS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cemfisa" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VCFS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cemfisa" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VCFS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cemfisa" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VCFS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cemfisa" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VJPM = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "juan_pablo_mori" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VJPM = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "juan_pablo_mori" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VJPM = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "juan_pablo_mori" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VJPM = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "juan_pablo_mori" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VFWG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "forwarding" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VFWG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "forwarding" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VFWG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "forwarding" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VFWG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "forwarding" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VBMS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "bridgestone" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VBMS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "bridgestone" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VBMS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "bridgestone" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VBMS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "bridgestone" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VULC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "vulco" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VULC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "vulco" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VULC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "vulco" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VULC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "vulco" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VOVS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "optima_vision" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VOVS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "optima_vision" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VOVS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "optima_vision" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VOVS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "optima_vision" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VLAY = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "lay_seca" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VLAY = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "lay_seca" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VLAY = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "lay_seca" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VLAY = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "lay_seca" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VCONT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "continental" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VCONT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "continental" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VCONT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "continental" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VCONT = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "continental" + ROOT + "nota_debito";
    public static final String RUTA_JASPER_VERTICAL_RETENCION_VCONT = "resources" + ROOT + "jaspers" + ROOT + "retencion" + ROOT + "personalizado" + ROOT + "continental";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VPTM2 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "proterm_proyectos" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VPTM2 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "proterm_proyectos" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VPTM2 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "proterm_proyectos" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VPTM2 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "proterm_proyectos" + ROOT + "nota_debito";
    public static final String RUTA_JASPER_VERTICAL_RETENCION_VPTM2 = "resources" + ROOT + "jaspers" + ROOT + "retencion" + ROOT + "personalizado" + ROOT + "proterm_proyectos";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VTXB = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "taxi_beat" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VTXB = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "taxi_beat" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VTXB = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "taxi_beat" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VTXB = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "taxi_beat" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VCHU = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "schubert" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VCHU = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "schubert" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VCHU = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "schubert" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VCHU = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "schubert" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VBGM = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "servicios_bgm" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VBGM = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "servicios_bgm" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VBGM = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "servicios_bgm" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VBGM = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "servicios_bgm" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VINF4 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT;
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VINF4 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT;
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VINF4 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT;
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VINF4 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT;

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VACP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "acepe_sac" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VACP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "acepe_sac" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VACP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "acepe_sac" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VACP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "acepe_sac" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VPJB = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "juan_blass" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VPJB = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "juan_blass" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VPJB = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "juan_blass" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VPJB = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "juan_blass" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VINF6 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "infomatica2" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VINF6 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "infomatica2" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VINF6 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "infomatica2" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VINF6 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "infomatica2" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VINF7 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT;
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VINF7 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT;
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VINF7 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT;
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VINF7 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT;

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VPRU = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "neuma" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VPRU = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "neuma" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VPRU = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "neuma" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VPRU = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "neuma" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VSIGO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "siigo" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VSIGO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "siigo" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VSIGO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "siigo" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VSIGO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "siigo" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VFAST = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "fast_dye" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VFAST = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "fast_dye" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VFAST = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "fast_dye" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VFAST = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "fast_dye" + ROOT + "nota_debito";
    public static final String RUTA_JASPER_VERTICAL_RETENCION_VFAST = "resources" + ROOT + "jaspers" + ROOT + "retencion" + ROOT + "personalizado" + ROOT + "fast_dye";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VEHM = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ehm" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VEHM = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ehm" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VEHM = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ehm" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VEHM = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ehm" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VPMAS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "petramas" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VPMAS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "petramas" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VPMAS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "petramas" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VPMAS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "petramas" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VTYP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "trading_procesadora" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VTYP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "trading_procesadora" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VTYP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "trading_procesadora" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VTYP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "trading_procesadora" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VGAS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "transportadora_gas" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VGAS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "transportadora_gas" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VGAS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "transportadora_gas" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VGAS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "transportadora_gas" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VALUD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "alud" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VALUD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "alud" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VALUD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "alud" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VALUD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "alud" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VSTAR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "starbrands" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VSTAR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "starbrands" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VSTAR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "starbrands" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VSTAR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "starbrands" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VLEO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "leo_andes" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VLEO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "leo_andes" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VLEO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "leo_andes" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VLEO = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "leo_andes" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VSEKUR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sekur" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VSEKUR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sekur" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VSEKUR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sekur" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VSEKUR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sekur" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VMILK = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "milkal" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VMILK = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "milkal" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VMILK = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "milkal" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VMILK = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "milkal" + ROOT + "nota_debito";

//	public static final String RUTA_JASPER_VERTICAL_FACTURA_VIZLI= "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "prueba" + ROOT + "factura";
//	public static final String RUTA_JASPER_VERTICAL_BOLETA_VIZLI= "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "prueba" + ROOT + "boleta";
//	public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VIZLI= "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "prueba" + ROOT + "nota_credito";
//	public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VIZLI= "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "prueba" + ROOT + "nota_debito";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_VSPR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sprind" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VSPR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sprind" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VSPR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sprind" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VSPR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sprind" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VINF5 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "infhotel5" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VINF5 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "infhotel5" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VINF5 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "infhotel5" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VINF5 = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "infhotel5" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VGOLD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "golden_shock" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VGOLD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "golden_shock" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VGOLD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "golden_shock" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VGOLD = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "golden_shock" + ROOT + "nota_debito";

//	public static final String RUTA_JASPER_VERTICAL_FACTURA_VNEU= "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "neuma" + ROOT + "factura";
//	public static final String RUTA_JASPER_VERTICAL_BOLETA_VNEU= "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "neuma" + ROOT + "boleta";
//	public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VNEU= "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "neuma" + ROOT + "nota_credito";
//	public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VNEU= "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "neuma" + ROOT + "nota_debito";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_VSLS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "servi_llantas" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VSLS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "servi_llantas" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VSLS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "servi_llantas" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VSLS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "servi_llantas" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VJDI = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jd_impresiones" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VJDI = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jd_impresiones" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VJDI = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jd_impresiones" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VJDI = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "jd_impresiones" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VLTC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "leitecorp" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VLTC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "leitecorp" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VLTC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "leitecorp" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VLTC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "leitecorp" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VOWG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ortopedia_wong" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VOWG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ortopedia_wong" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VOWG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ortopedia_wong" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VOWG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ortopedia_wong" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VFUN = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "formas_universales" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VFUN = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "formas_universales" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VFUN = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "formas_universales" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VFUN = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "formas_universales" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VHOK = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "hoken" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VHOK = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "hoken" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VHOK = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "hoken" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VHOK = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "hoken" + ROOT + "nota_debito";

//	public static final String RUTA_JASPER_HORIZONTAL_FACTURA_HMBR= "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "mbrenting" + ROOT + "factura";
//	public static final String RUTA_JASPER_HORIZONTAL_BOLETA_HMBR= "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "mbrenting" + ROOT + "boleta";
//	public static final String RUTA_JASPER_HORIZONTAL_NOTA_CREDITO_HMBR= "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "mbrenting" + ROOT + "nota_credito";
//	public static final String RUTA_JASPER_HORIZONTAL_NOTA_DEBITO_HMBR= "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "mbrenting" + ROOT + "nota_debito";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_EXPORTACION_VDMA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "damoa" + ROOT + "factura_exportacion";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_VDMA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "damoa" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VDMA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "damoa" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VDMA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "damoa" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VDMA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "damoa" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VTGA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "tgestiona" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VTGA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "tgestiona" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VTGA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "tgestiona" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VTGA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "tgestiona" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VALTX = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "gestion_servicio" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VALTX = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "gestion_servicio" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VALTX = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "gestion_servicio" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VALTX = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "gestion_servicio" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VCCI = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cementos_inca" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VCCI = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cementos_inca" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VCCI = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cementos_inca" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VCCI = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "cementos_inca" + ROOT + "nota_debito";

   
    public static final String RUTA_JASPER_VERTICAL_FACTURA_VICC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "iccperu" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VICC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "iccperu" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VICC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "iccperu" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VICC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "iccperu" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VPKF = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "almasa" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VPKF = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "almasa" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VPKF = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "almasa" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VPKF = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "almasa" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VFWA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "forwarding_aduanas" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VFWA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "forwarding_aduanas" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VFWA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "forwarding_aduanas" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VFWA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "forwarding_aduanas" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VIPA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ipasa" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VIPA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ipasa" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VIPA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ipasa" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VIPA = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "ipasa" + ROOT + "nota_debito";

//	public static final String RUTA_JASPER_VERTICAL_FACTURA_VRTX = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "romantex" + ROOT + "factura";
//	public static final String RUTA_JASPER_VERTICAL_BOLETA_VRTX = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "romantex" + ROOT + "boleta";
//	public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VRTX = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "romantex" + ROOT + "nota_credito";
//	public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VRTX = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "romantex" + ROOT + "nota_debito";
    public static final String RUTA_JASPER_VERTICAL_FACTURA_VQMP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "quimapol" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VQMP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "quimapol" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VQMP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "quimapol" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VQMP = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "quimapol" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VSUM = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sum" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VSUM = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sum" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VSUM = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sum" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VSUM = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "sum" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VSCM = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "serlircom" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VSCM = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "serlircom" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VSCM = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "serlircom" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VSCM = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "serlircom" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VIPV = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "impervas" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VIPV = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "impervas" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VIPV = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "impervas" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VIPV = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "impervas" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VRDR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "rd_rental" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VRDR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "rd_rental" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VRDR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "rd_rental" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VRDR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "rd_rental" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VGLR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "grupo_lar" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VGLR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "grupo_lar" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VGLR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "grupo_lar" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VGLR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "grupo_lar" + ROOT + "nota_debito";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VAMX = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "amex" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VAMX = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "amex" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VAMX = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "amex" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VAMX = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "amex" + ROOT + "nota_debito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_DAE_VAMX = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "amex" + ROOT + "nota_credito_dae";

    public static final String RUTA_JASPER_VERTICAL_FACTURA_VTGS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "transgesa" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VTGS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "transgesa" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VTGS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "transgesa" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VTGS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "transgesa" + ROOT + "nota_debito";

    //Alignet
    public static final String RUTA_JASPER_VERTICAL_FACTURA_VALG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "alignet" + ROOT + "factura";
    public static final String RUTA_JASPER_VERTICAL_BOLETA_VALG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "alignet" + ROOT + "boleta";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VALG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "alignet" + ROOT + "nota_credito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VALG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "alignet" + ROOT + "nota_debito";
    public static final String RUTA_JASPER_VERTICAL_NOTA_CREDITO_DAE_VALG = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "alignet" + ROOT + "nota_credito_dae";

    public static String RUTA_JASPER_VERTICAL_FACTURA_VINLS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "inmobiliaria_luz_del_sur" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VINLS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "inmobiliaria_luz_del_sur" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VINLS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "inmobiliaria_luz_del_sur" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VINLS = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "inmobiliaria_luz_del_sur" + ROOT + "nota_debito";

    public static String RUTA_JASPER_VERTICAL_FACTURA_VPEOC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "peruvian_oportunity" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VPEOC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "peruvian_oportunity" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VPEOC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "peruvian_oportunity" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VPEOC = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "peruvian_oportunity" + ROOT + "nota_debito";

    public static String RUTA_JASPER_VERTICAL_FACTURA_VMAAR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "majes_arcus" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VMAAR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "majes_arcus" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VMAAR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "majes_arcus" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VMAAR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "majes_arcus" + ROOT + "nota_debito";

    public static String RUTA_JASPER_VERTICAL_FACTURA_VREAR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "reparticion_arcus" + ROOT + "factura";
    public static String RUTA_JASPER_VERTICAL_BOLETA_VREAR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "reparticion_arcus" + ROOT + "boleta";
    public static String RUTA_JASPER_VERTICAL_NOTA_CREDITO_VREAR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "reparticion_arcus" + ROOT + "nota_credito";
    public static String RUTA_JASPER_VERTICAL_NOTA_DEBITO_VREAR = "resources" + ROOT + "jaspers" + ROOT + "comprobantes" + ROOT + "personalizado" + ROOT + "reparticion_arcus" + ROOT + "nota_debito";

    public static final String RUC_LUZDEL_SUR = "20331898008";
    public static final String RUC_TECSUR = "20206018411";
    public static final String RUC_INLAND = "20600676084";
    public static final String RUC_INMOBILIARIA_LUZDEL_SUR = "20305416933";
    public static final String RUC_KAESER = "20538349730";
    public static final String RUC_LUBRINEGOCIOS = "20342636714";
    public static final String RUC_EDICIONES_SM = "20516589656";
    public static final String RUC_LAYSECA = "20492455050";
    public static final String RUC_SQMVITAS = "20392664310";

    public static final String RUC_VSI_INDISTRIAL = "20555189631";
    public static final String RUC_MT_INDISTRIAL = "20555190132";
    public static final String RUC_COMERCIAL_ALIMENTICIA = "20101088295";
    public static final String PORCENTAJE_PACIFIC = "(18.00%)";

    public static final List<String> RUC_ESPANOL_PDF = Arrays.asList("20535884502", "20601560624");

    public static final String IMPRESION_GIF = "printGIF";
    public static final String RUTA_IMPRESION_GIF = "pathToGIF";
    public static final String NOMBRE_IMPRESION_GIF = "namePrintGIF";
    public static final String INFORMACION_IMPRESION_GIF = "sourcePrintGIF";

    public static final String ADICIONAL_PAIS = "Pa s de Origen [Country of Origin]";
    public static final String ADICIONAL_GUIA_REMISION = "Gu as de Remisi n [Reference Guides]";
    public static final String ADICIONAL_ORDEN_PRODUCCION = "Orden de Producci n [P.O.] #";
    public static final String ADICIONAL_TELEFONO = "Tel fono: ";

    public static final String CALATOGO_54 = "CATALOGO_54";

    private AppConstantes() {

    }

}
