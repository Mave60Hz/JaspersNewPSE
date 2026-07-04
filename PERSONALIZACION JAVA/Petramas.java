public void personalizarComprobantePetramas(ReporteGeneral reporteGeneral) {

        // Direccion Emisor:
        reporteGeneral.setDireccionEmisor(
                PDFUtil.direccionEmisorPersonalizado("", reporteGeneral.getDireccionTemporalEmisor(),
                        reporteGeneral.getUrbanizacionEmisor(), reporteGeneral.getDistritoEmisor(),
                        reporteGeneral.getProvinciaEmisor(), reporteGeneral.getDepartamentoEmisor()));
        // Adicionales

        reporteGeneral.setZona(
                PDFUtil.isStringEmpty(PDFUtil.procesarTagPorCodigo(reporteGeneral.getCamposAdicionales(), "9413")));
        reporteGeneral.setVendedor(
                PDFUtil.isStringEmpty(PDFUtil.procesarTagPorCodigo(reporteGeneral.getCamposAdicionales(), "9218")));
        reporteGeneral.setPedido(
                PDFUtil.isStringEmpty(PDFUtil.procesarTagPorCodigo(reporteGeneral.getCamposAdicionales(), "8604")));
        reporteGeneral.setIncoterm(
                PDFUtil.isStringEmpty(PDFUtil.procesarTagPorCodigo(reporteGeneral.getCamposAdicionales(), "9032")));
        reporteGeneral.setTelefono(
                PDFUtil.isStringEmpty(PDFUtil.procesarTagPorCodigo(reporteGeneral.getCamposAdicionales(), "9210")));
        reporteGeneral.setFax(
                PDFUtil.isStringEmpty(PDFUtil.procesarTagPorCodigo(reporteGeneral.getCamposAdicionales(), "9116")));
        reporteGeneral.setAdicional1(
                PDFUtil.isStringEmpty(PDFUtil.procesarTagPorCodigo(reporteGeneral.getCamposAdicionales(), "8012"))); // tipo
        // op.
        reporteGeneral.setAdicional2(
                PDFUtil.isStringEmpty(PDFUtil.procesarTagPorCodigo(reporteGeneral.getCamposAdicionales(), "8043"))); // tipo
        // moneda
        reporteGeneral.setAdicional3(
                PDFUtil.isStringEmpty(PDFUtil.procesarTagPorCodigo(reporteGeneral.getCamposAdicionales(), "8603"))); // num
        // interno
        reporteGeneral.setAdicional4(
                PDFUtil.isStringEmpty(PDFUtil.procesarTagPorCodigo(reporteGeneral.getCamposAdicionales(), "9157"))); // cond.
        // pago

        reporteGeneral.setAdicional5(PDFUtil.procesarTagPorCodigo(reporteGeneral.getCamposAdicionales(), "9211")); // concat
        // -
        // direccion
        // cliente

        if (!StringUtils.isEmpty(reporteGeneral.getAdicional5())) {

            reporteGeneral.setRazonSocialCliente(
                    reporteGeneral.getAdicional5() + " - " + reporteGeneral.getRazonSocialCliente());
        } else {
            reporteGeneral.setRazonSocialCliente(reporteGeneral.getRazonSocialCliente());
        }

        List<String> adicionalesExcluir = new ArrayList<String>();
        adicionalesExcluir.add("9413");
        adicionalesExcluir.add("9218");
        adicionalesExcluir.add("8604");
        adicionalesExcluir.add("9032");
        adicionalesExcluir.add("9210");
        adicionalesExcluir.add("9116");
        adicionalesExcluir.add("8012");
        adicionalesExcluir.add("8043");
        adicionalesExcluir.add("8603");
        adicionalesExcluir.add("9157");
        adicionalesExcluir.add("9211");

        PDFUtil.eliminarCamposAdicionalesPorCodigo(adicionalesExcluir, reporteGeneral.getCamposAdicionales());

        // Item
        List<String> adicionalesExcluirItem = new ArrayList<String>();
        adicionalesExcluirItem.add("8088");
        adicionalesExcluirItem.add("8086");

        // Adicionales Item:
        int nroSlash = 0;
        int tamDescripcion = 66;
        int margenesCant = 0; // 1 -> margenesSaltos="\n"
        String margenesSaltos = "";
        for (ReporteItem reporteItem : reporteGeneral.getItems()) {

            StringBuffer sb = new StringBuffer();
            sb.append(reporteItem.getDescripcion());

            // Adicionales
            // String petraCodigo =
            // PDFUtil.isStringEmpty(PDFUtil.procesarTagPorCodigo(reporteItem.getCamposAdicionales(),
            // "8088"));
            String petraISC = PDFUtil
                    .isStringEmpty(PDFUtil.procesarTagPorCodigo(reporteItem.getCamposAdicionales(), "8086"));

            /*
			 * if (StringUtils.isNotEmpty(petraCodigo)) {
			 * reporteItem.setPetraCodigo(petraCodigo); }
             */
            if (StringUtils.isNotEmpty(petraISC)) {
                reporteItem.setPetraIsc(petraISC);
            }

            // Margenes
            nroSlash = nroSlash + margenesCant + reporteItem.getDescripcion().length() / tamDescripcion;
            if (reporteItem.getDescripcion().length() / tamDescripcion < 1) {
                nroSlash++;
            }

            sb.append(PDFUtil.construirDescripcionProducto21(adicionalesExcluirItem, reporteItem.getCamposAdicionales(),
                    reporteGeneral.getTi_operacion_factura_n(), reporteGeneral.getCodigoTipoDocumento(),
                    reporteGeneral.getTipoImpresion(), reporteGeneral.getCodigoTipoDocumentoCliente()));

            sb.append(margenesSaltos);

            reporteItem.setDescripcionProducto(sb.toString());
        }

        // IMPORTES:
        String resumenOperacionGravada = null;
        String resumenOperacionInafecta = null;
        String resumenOperacionExoneradas = null;
        String resumenOperacionGratuitas = null;
        String resumenIgv = null;
        String resumenImporteTotal = null;

        for (ReporteImporte re : reporteGeneral.getImportes()) {
            if (re.getDescripcion().equals(AppConstantes.RESUMEN_OP_GRAVADA)) {
                resumenOperacionGravada = PDFUtil.isStringMontoEmpty(re.getCantidad());

            }
            if (re.getDescripcion().equals(AppConstantes.RESUMEN_OP_INAFECTA)) {
                resumenOperacionInafecta = PDFUtil.isStringMontoEmpty(re.getCantidad());

            }
            if (re.getDescripcion().equals(AppConstantes.RESUMEN_OP_EXONARADAS)) {
                resumenOperacionExoneradas = PDFUtil.isStringMontoEmpty(re.getCantidad());

            }
            if (re.getDescripcion().equals(AppConstantes.RESUMEN_OP_GRATUITAS)) {
                resumenOperacionGratuitas = PDFUtil.isStringMontoEmpty(re.getCantidad());

            }
            if (re.getDescripcion().equals(AppConstantes.RESUMEN_IGV)) {
                resumenIgv = PDFUtil.isStringMontoEmpty(re.getCantidad());

            }

            if (re.getDescripcion().equals(AppConstantes.RESUMEN_IMPORTE_TOTAL)) {
                resumenImporteTotal = PDFUtil.isStringMontoEmpty(re.getCantidad());

            }

        }

        reporteGeneral
                .setOperacionGravada(StringUtils.isEmpty(resumenOperacionGravada) ? "0.00" : resumenOperacionGravada);
        reporteGeneral.setOperacionInafecta(
                StringUtils.isEmpty(resumenOperacionInafecta) ? "0.00" : resumenOperacionInafecta);
        reporteGeneral.setOperacionExonerada(
                StringUtils.isEmpty(resumenOperacionExoneradas) ? "0.00" : resumenOperacionExoneradas);
        reporteGeneral.setOperacionGratuita(
                StringUtils.isEmpty(resumenOperacionGratuitas) ? "0.00" : resumenOperacionGratuitas);
        reporteGeneral.setImporteIGV(StringUtils.isEmpty(resumenIgv) ? "0.00" : resumenIgv);
        reporteGeneral.setTotalPagar(StringUtils.isEmpty(resumenImporteTotal) ? "0.00" : resumenImporteTotal);

        // Margenes : Final del codigo
        int last = reporteGeneral.getItems().size() - 1;
        String descripcionProducto = reporteGeneral.getItems().get(last).getDescripcionProducto();
        // Casos Espacios X BANDA : Detraccion , Percepcion + leyendas, anticipo
        // Mensaje SUNAT siempre se visualizará
        int limite = 22;
        if (reporteGeneral.getMontoDetraccion().doubleValue() > 0D) {
            limite = limite - 3;
        } else if (reporteGeneral.getMontoPercepcion().doubleValue() > 0D) {
            limite = limite - 3;
        } else if (reporteGeneral.getTotalAnticipo().doubleValue() > 0D) {
            limite = limite - 5;
        } else if (reporteGeneral.getCamposAdicionales().size() > 0) {
            limite = limite - 3;
        } else if (reporteGeneral.getLeyendas().size() > 0) {
            limite = limite - 3;
        } else if (!StringUtils.isEmpty(reporteGeneral.getDireccionPuntoLlegada())
                || !StringUtils.isEmpty(reporteGeneral.getDireccionPuntoPartida())
                || !StringUtils.isEmpty(reporteGeneral.getModalidadTraslado())
                || !StringUtils.isEmpty(reporteGeneral.getPeso())) {
            limite = limite - 5;
        }

        // Caso 1: Agregar al ultimo item espacios vacios
        if (nroSlash < limite) {

            StringBuffer nuevaDescripcion = new StringBuffer();
            nuevaDescripcion.append(descripcionProducto);
            for (int i = 0; i < limite - nroSlash; i++) {
                nuevaDescripcion.append("\n ");

            }
            reporteGeneral.getItems().get(last).setDescripcionProducto(nuevaDescripcion.toString());

        }

        this.petramas.personalizarComprobanteNegociable(reporteGeneral);

    }