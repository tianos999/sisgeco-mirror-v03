var var_numInscripCVI_CM;
function inicia_cmed_pruebaContrastacionMasivo_CVI_CM() {
    $("#btnCalcResCVI_CM").click(function () {
        CalcularResultadoCVI_CM();
    });
    $("#btnGuardarCVI_CM").click(function () {
        if (!hayCamposObligatoriosVaciosCVI_CM()) {
            $("#dialog-guardarVerificacionInicial_CVI_CM").dialog("open");
        }
    });
    $("#btnImprimirCVI_CM").click(function () {
        generarActaContrastacionReporteCVI_CM();
    });
    $("#btnCancelarCVI_CM").click(function () {
        $("#dialog-cerrar_GCVI_CM").dialog('open');
    });
    crearDialogMensajeConfirmacion("#dialog-cerrar_GCVI_CM", null, function () {
        cerrarPestania();
    }, null, "&#191; DESEA CERRAR LA VENTA DE REGISTRO DE VERIFICACI\xD3N INICIAL ?");
    crearDialogMensajeConfirmacion("#dialog-guardarVerificacionInicial_CVI_CM", null,
            function () {
                guardarVerificacionInicialCVI_CM();
                $("#dialog-guardarVerificacionInicial_CVI_CM").dialog('close');
            }, null, "&#191; Est\u00E1 Seguro de Guardar la Verificaci\xF3n Inicial ?", null, null);
    //####################### READY ####################
    $("#btnBuscarCVI_CM").button();
    $("#btnBusqAvanzadaCVI_CM").button();
    $("#btnGuardarCVI_CM").button();
    $("#btnCalcResCVI_CM").button();
    $("#btnCancelarCVI_CM").button();
    $("#btnImprimirCVI_CM").button();
    estilizaBoton("#btnBuscarCVI_CM", BTN.BUSCAR);
    estilizaBoton("#btnBusqAvanzadaCVI_CM", BTN.BUSCAR);
    estilizaBoton("#btnGuardarCVI_CM", BTN.GUARDAR);
    estilizaBoton("#btnCalcResCVI_CM", BTN.GENERAR);
    estilizaBoton("#btnCancelarCVI_CM", BTN.CANCELAR);
    estilizaBoton("#btnImprimirCVI_CM", BTN.IMPRIMIR);

    saltoSiguiente("#txtCodMedidorCVI_CM", "#btnBuscarCVI_CM");
    saltoSiguiente("#txtCodigoRegistroCVI_CM", "#txtNumCertificadoCVI_CM");
    saltoSiguiente("#txtNumCertificadoCVI_CM", "#txtRazonSocialCVI_CM");
    saltoSiguiente("#txtRazonSocialCVI_CM", "#txtDireccionCVI_CM");
    saltoSiguiente("#txtDireccionCVI_CM", "#txtFechaEmisionCVI_CM");
    saltoSiguiente("#txtFechaEmisionCVI_CM", "#txtNumeroExpedienteCVI_CM");
    saltoSiguiente("#txtNumeroExpedienteCVI_CM", "#txtLugarVerificacionCVI_CM");
//    saltoSiguiente("#txtIdCaudalCVI_CM", "#txtIdAlcanceCVI_CM");
//    saltoSiguiente("#txtIdAlcanceCVI_CM", "#txtPMACVI_CM");
//    saltoSiguiente("#txtPMACVI_CM", "#txtTMACVI_CM");
//    saltoSiguiente("#txtTMACVI_CM", "#txtIdClaseCVI_CM");
//    saltoSiguiente("#txtIdClaseCVI_CM", "#txtLugarVerificacionCVI_CM");
    saltoSiguiente("#txtLugarVerificacionCVI_CM", "#txtNmpCVI_CM");
    saltoSiguiente("#txtNmpCVI_CM", "#txtFechaEPE_CVI_CM");
    saltoSiguiente("#txtFechaEPE_CVI_CM", "#txtPresionEPE_CVI_CM");
    saltoSiguiente("#txtPresionEPE_CVI_CM", "#txtTiempoEPE_CVI_CM");
    saltoSiguiente("#txtTiempoEPE_CVI_CM", "#txtResultadoEPE_CVI_CM");
    saltoSiguiente("#txtResultadoEPE_CVI_CM", "#txtRequisitoEPE_CVI_CM");
    saltoSiguiente("#txtRequisitoEPE_CVI_CM", "#txtConclusionEPE_CVI_CM");
    saltoSiguiente("#txtConclusionEPE_CVI_CM", "#txtFechaEEI_CVI_CM");
    saltoSiguiente("#txtFechaEEI_CVI_CM", "#txtCaudal1_CVI_CM");
    saltoSiguiente("#txtCaudal1_CVI_CM", "#txtPresionEntrada1_CVI_CM");
    saltoSiguiente("#txtPresionEntrada1_CVI_CM", "#txtPresionSalida1_CVI_CM");
    saltoSiguiente("#txtPresionSalida1_CVI_CM", "#txtTemperaturaAgua1_CVI_CM");
    saltoSiguiente("#txtTemperaturaAgua1_CVI_CM", "#txtVolumenAgua1_CVI_CM");
    saltoSiguiente("#txtVolumenAgua1_CVI_CM", "#txtError1_CVI_CM");
    saltoSiguiente("#txtError1_CVI_CM", "#txtRequisito1_CVI_CM");
    saltoSiguiente("#txtRequisito1_CVI_CM", "#txtConclusion1_CVI_CM");
    saltoSiguiente("#txtConclusion1_CVI_CM", "#txtCaudal2_CVI_CM");
    saltoSiguiente("#txtCaudal2_CVI_CM", "#txtPresionEntrada2_CVI_CM");
    saltoSiguiente("#txtPresionEntrada2_CVI_CM", "#txtPresionSalida2_CVI_CM");
    saltoSiguiente("#txtPresionSalida2_CVI_CM", "#txtTemperaturaAgua2_CVI_CM");
    saltoSiguiente("#txtTemperaturaAgua2_CVI_CM", "#txtVolumenAgua2_CVI_CM");
    saltoSiguiente("#txtVolumenAgua2_CVI_CM", "#txtError2_CVI_CM");
    saltoSiguiente("#txtError2_CVI_CM", "#txtRequisito2_CVI_CM");
    saltoSiguiente("#txtRequisito2_CVI_CM", "#txtConclusion2_CVI_CM");
    saltoSiguiente("#txtConclusion2_CVI_CM", "#txtCaudal3_CVI_CM");
    saltoSiguiente("#txtCaudal3_CVI_CM", "#txtPresionEntrada3_CVI_CM");
    saltoSiguiente("#txtPresionEntrada3_CVI_CM", "#txtPresionSalida3_CVI_CM");
    saltoSiguiente("#txtPresionSalida3_CVI_CM", "#txtTemperaturaAgua3_CVI_CM");
    saltoSiguiente("#txtTemperaturaAgua3_CVI_CM", "#txtVolumenAgua3_CVI_CM");
    saltoSiguiente("#txtVolumenAgua3_CVI_CM", "#txtError3_CVI_CM");
    saltoSiguiente("#txtError3_CVI_CM", "#txtRequisito3_CVI_CM");
    saltoSiguiente("#txtRequisito3_CVI_CM", "#txtConclusion3_CVI_CM");
    saltoSiguiente("#txtConclusion3_CVI_CM", "#txtConclusionCVI_CM");

    saltoSiguiente("#txtConclusionCVI_CM", "#txtIdentificacionEquipos1_CVI_CM");
    saltoSiguiente("#txtIdentificacionEquipos1_CVI_CM", "#txtDocumentosCalibracion1_CVI_CM");
    saltoSiguiente("#txtDocumentosCalibracion1_CVI_CM", "#txtFechaCalibracion1_CVI_CM");
    saltoSiguiente("#txtFechaCalibracion1_CVI_CM", "#txtIdentificacionEquipos2_CVI_CM");
    saltoSiguiente("#txtIdentificacionEquipos2_CVI_CM", "#txtDocumentosCalibracion2_CVI_CM");
    saltoSiguiente("#txtDocumentosCalibracion2_CVI_CM", "#txtFechaCalibracion2_CVI_CM");
    saltoSiguiente("#txtFechaCalibracion2_CVI_CM", "#txtObservacionesCVI_CM");
    saltoSiguiente("#txtObservacionesCVI_CM", "#btnGuardarCVI_CM");


    $("#txtFechaEmisionCVI_CM").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        onSelect: function (dateText, inst) {
            $("#txtFechaEmisionCVI_CM").valid();
            $("#txtNumeroExpedienteCVI_CM").focus();
        }
    });

    $("#txtFechaEPE_CVI_CM").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        onSelect: function (dateText, inst) {
            $("#txtFechaEPE_CVI_CM").valid();
            $("#txtPresionEPE_CVI_CM").focus();
        }
    });

    $("#txtFechaEEI_CVI_CM").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        onSelect: function (dateText, inst) {
            $("#txtFechaEEI_CVI_CM").valid();
            $("#txtCaudal1_CVI_CM").focus();
        }
    });

    $("#txtFechaCalibracion1_CVI_CM").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        onSelect: function (dateText, inst) {
            $("#txtFechaCalibracion1_CVI_CM").valid();
            $("#txtIdentificacionEquipos2_CVI_CM").focus();
        }
    });
    $("#txtFechaCalibracion2_CVI_CM").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        onSelect: function (dateText, inst) {
            $("#txtFechaCalibracion2_CVI_CM").valid();
            $("#txtObservacionesCVI_CM").focus();
        }
    });

    $("#btnBuscarCVI_CM").click(function () {
        $("#btnBuscarCVI_CM").blur();
        buscarMedidorCVI_CM($("#txtCodMedidorCVI_CM").val(), $("#divPadreCVI_CM"));
    });
    adcoui("#btnBuscarCVI_CM", false);
    $("#txtCodMedidorCVI_CM").keyup(function (event) {
        if ($("#txtCodMedidorCVI_CM").val().length >= 4) {
            adcoui("#btnBuscarCVI_CM", true);
        } else {
            adcoui("#btnBuscarCVI_CM", false);
        }
    });
    $("#btnImprimirCVI_CM").button("option", "disabled", true);
    habilita_deshabilita_componentes_CVI_CM(false);

    $("#txtCodigoRegistroCVI_CM").focus(function () {
        $("#txtCodigoRegistroCVI_CM").select();
    });
    $("#txtNumCertificadoCVI_CM").focus(function () {
        $("#txtNumCertificadoCVI_CM").select();
    });
    $("#txtRazonSocialCVI_CM").focus(function () {
        $("#txtRazonSocialCVI_CM").select();
    });
    $("#txtDireccionCVI_CM").focus(function () {
        $("#txtDireccionCVI_CM").select();
    });
    $("#txtFechaEmisionCVI_CM").focus(function () {
        $("#txtFechaEmisionCVI_CM").select();
    });
    $("#txtNumeroExpedienteCVI_CM").focus(function () {
        $("#txtNumeroExpedienteCVI_CM").select();
    });
    $("#txtLugarVerificacionCVI_CM").focus(function () {
        $("#txtLugarVerificacionCVI_CM").select();
    });
    $("#txtNmpCVI_CM").focus(function () {
        $("#txtNmpCVI_CM").select();
    });
    $("#txtFechaEPE_CVI_CM").focus(function () {
        $("#txtFechaEPE_CVI_CM").select();
    });
    $("#txtPresionEPE_CVI_CM").focus(function () {
        $("#txtPresionEPE_CVI_CM").select();
    });
    $("#txtTiempoEPE_CVI_CM").focus(function () {
        $("#txtTiempoEPE_CVI_CM").select();
    });
    $("#txtResultadoEPE_CVI_CM").focus(function () {
        $("#txtResultadoEPE_CVI_CM").select();
    });
    $("#txtRequisitoEPE_CVI_CM").focus(function () {
        $("#txtRequisitoEPE_CVI_CM").select();
    });
    $("#txtConclusionEPE_CVI_CM").focus(function () {
        $("#txtConclusionEPE_CVI_CM").select();
    });
    $("#txtFechaEEI_CVI_CM").focus(function () {
        $("#txtFechaEEI_CVI_CM").select();
    });
    $("#txtCaudal1_CVI_CM").focus(function () {
        $("#txtCaudal1_CVI_CM").select();
    });
    $("#txtPresionEntrada1_CVI_CM").focus(function () {
        $("#txtPresionEntrada1_CVI_CM").select();
    });
    $("#txtPresionSalida1_CVI_CM").focus(function () {
        $("#txtPresionSalida1_CVI_CM").select();
    });
    $("#txtTemperaturaAgua1_CVI_CM").focus(function () {
        $("#txtTemperaturaAgua1_CVI_CM").select();
    });
    $("#txtVolumenAgua1_CVI_CM").focus(function () {
        $("#txtVolumenAgua1_CVI_CM").select();
    });
    $("#txtError1_CVI_CM").focus(function () {
        $("#txtError1_CVI_CM").select();
    });
    $("#txtRequisito1_CVI_CM").focus(function () {
        $("#txtRequisito1_CVI_CM").select();
    });
    $("#txtConclusion1_CVI_CM").focus(function () {
        $("#txtConclusion1_CVI_CM").select();
    });
    $("#txtCaudal2_CVI_CM").focus(function () {
        $("#txtCaudal2_CVI_CM").select();
    });
    $("#txtPresionEntrada2_CVI_CM").focus(function () {
        $("#txtPresionEntrada2_CVI_CM").select();
    });
    $("#txtPresionSalida2_CVI_CM").focus(function () {
        $("#txtPresionSalida2_CVI_CM").select();
    });
    $("#txtTemperaturaAgua2_CVI_CM").focus(function () {
        $("#txtTemperaturaAgua2_CVI_CM").select();
    });
    $("#txtVolumenAgua2_CVI_CM").focus(function () {
        $("#txtVolumenAgua2_CVI_CM").select();
    });
    $("#txtError2_CVI_CM").focus(function () {
        $("#txtError2_CVI_CM").select();
    });
    $("#txtRequisito2_CVI_CM").focus(function () {
        $("#txtRequisito2_CVI_CM").select();
    });
    $("#txtConclusion2_CVI_CM").focus(function () {
        $("#txtConclusion2_CVI_CM").select();
    });
    $("#txtCaudal3_CVI_CM").focus(function () {
        $("#txtCaudal3_CVI_CM").select();
    });
    $("#txtPresionEntrada3_CVI_CM").focus(function () {
        $("#txtPresionEntrada3_CVI_CM").select();
    });
    $("#txtPresionSalida3_CVI_CM").focus(function () {
        $("#txtPresionSalida3_CVI_CM").select();
    });
    $("#txtTemperaturaAgua3_CVI_CM").focus(function () {
        $("#txtTemperaturaAgua3_CVI_CM").select();
    });
    $("#txtVolumenAgua3_CVI_CM").focus(function () {
        $("#txtVolumenAgua3_CVI_CM").select();
    });
    $("#txtError3_CVI_CM").focus(function () {
        $("#txtError3_CVI_CM").select();
    });
    $("#txtRequisito3_CVI_CM").focus(function () {
        $("#txtRequisito3_CVI_CM").select();
    });
    $("#txtConclusion3_CVI_CM").focus(function () {
        $("#txtConclusion3_CVI_CM").select();
    });
    $("#txtConclusionCVI_CM").focus(function () {
        $("#txtConclusionCVI_CM").select();
    });
    $("#txtIdentificacionEquipos1_CVI_CM").focus(function () {
        $("#txtIdentificacionEquipos1_CVI_CM").select();
    });
    $("#txtDocumentosCalibracion1_CVI_CM").focus(function () {
        $("#txtDocumentosCalibracion1_CVI_CM").select();
    });
    $("#txtFechaCalibracion1_CVI_CM").focus(function () {
        $("#txtFechaCalibracion1_CVI_CM").select();
    });
    $("#txtIdentificacionEquipos2_CVI_CM").focus(function () {
        $("#txtIdentificacionEquipos2_CVI_CM").select();
    });
    $("#txtDocumentosCalibracion2_CVI_CM").focus(function () {
        $("#txtDocumentosCalibracion2_CVI_CM").select();
    });
    $("#txtFechaCalibracion2_CVI_CM").focus(function () {
        $("#txtFechaCalibracion2_CVI_CM").select();
    });
    $("#txtObservacionesCVI_CM").focus(function () {
        $("#txtObservacionesCVI_CM").select();
    });

}

function cargaListasVistaVerificacionInicialCVI_CM(listaTipoCertificadoMedidor, listaTipoFabricanteMedidor, listaProcedencia, listaAnio, listaDiametro, listaCapacidadMedidor, listaTipoAlcanceMedidor, listaTipoMedidor, listaTipoSensibilidadMedidor) {
    cargaDataAutoComp(listaTipoCertificadoMedidor, "#txtIdTipoCertificadoCVI_CM", "#txtDescTipoCertificadoCVI_CM", "#txtCodigoRegistroCVI_CM", null, null, "9074");
//    cargaDataAutoComp(listaMarca, "#txtIdMarcaCVI_CM", "#txtDescMarcaCVI_CM", "#txtIdModeloCVI_CM", null, null, "118");
//    cargaDataAutoComp(listaModelo, "#txtIdModeloCVI_CM", "#txtDescModeloCVI_CM", "#txtNumeroSerieCVI_CM", null, null, "119");
    cargaDataAutoComp(listaTipoFabricanteMedidor, "#txtIdFabricanteCVI_CM", "#txtDescFabricanteCVI_CM", "#txtIdPaisProcedenciaCVI_CM", null, null, "9082");
    cargaDataAutoComp(listaProcedencia, "#txtIdPaisProcedenciaCVI_CM", "#txtDescPaisProcedenciaCVI_CM", "#txtIdAnioCVI_CM", null, null, "117");
    cargaDataAutoComp(listaAnio, "#txtIdAnioCVI_CM", "#txtDescAnioCVI_CM", "#txtIdCertificadoCVI_CM", null, null, "");
    cargaDataAutoComp(listaTipoCertificadoMedidor, "#txtIdCertificadoCVI_CM", "#txtDescCertificadoCVI_CM", "#txtIdDiametroNominalCVI_CM", null, null, "9074");
    cargaDataAutoComp(listaDiametro, "#txtIdDiametroNominalCVI_CM", "#txtDescDiametroNominalCVI_CM", "#txtIdCaudalCVI_CM", null, null, "101");
    cargaDataAutoComp(listaCapacidadMedidor, "#txtIdCaudalCVI_CM", "#txtDescCaudalCVI_CM", "#txtIdAlcanceCVI_CM", null, null, "9085");
    cargaDataAutoComp(listaTipoAlcanceMedidor, "#txtIdAlcanceCVI_CM", "#txtDescAlcanceCVI_CM", "#txtPMACVI_CM", null, null, "9083");
    cargaDataAutoComp(listaTipoMedidor, "#txtIdTipoChorroCVI_CM", "#txtDescTipoChorroCVI_CM", "#txtPMACVI_CM", null, null, "105");
    cargaDataAutoComp(listaTipoSensibilidadMedidor, "#txtIdClaseCVI_CM", "#txtDescClaseCVI_CM", "#txtLugarVerificacionCVI_CM", null, null, "9084");
}

function habilita_deshabilita_componentes_CVI_CM(valor) {
    adco("#txtCodigoRegistroCVI_CM", valor);
    adco("#txtNumCertificadoCVI_CM", valor);
    adco("#txtRazonSocialCVI_CM", valor);
    adco("#txtDireccionCVI_CM", valor);
    adco("#txtFechaEmisionCVI_CM", valor);
    adco("#txtNumeroExpedienteCVI_CM", valor);
    adco("#txtLugarVerificacionCVI_CM", valor);
    adco("#txtNmpCVI_CM", valor);
    adco("#txtFechaEPE_CVI_CM", valor);
    adco("#txtPresionEPE_CVI_CM", valor);
    adco("#txtTiempoEPE_CVI_CM", valor);
    adco("#txtResultadoEPE_CVI_CM", valor);
    adco("#txtRequisitoEPE_CVI_CM", valor);
    adco("#txtConclusionEPE_CVI_CM", valor);
    adco("#txtFechaEEI_CVI_CM", valor);
    adco("#txtCaudal1_CVI_CM", valor);
    adco("#txtPresionEntrada1_CVI_CM", valor);
    adco("#txtPresionSalida1_CVI_CM", valor);
    adco("#txtTemperaturaAgua1_CVI_CM", valor);
    adco("#txtVolumenAgua1_CVI_CM", valor);
    adco("#txtError1_CVI_CM", valor);
    adco("#txtRequisito1_CVI_CM", valor);
    adco("#txtConclusion1_CVI_CM", valor);
    adco("#txtCaudal2_CVI_CM", valor);
    adco("#txtPresionEntrada2_CVI_CM", valor);
    adco("#txtPresionSalida2_CVI_CM", valor);
    adco("#txtTemperaturaAgua2_CVI_CM", valor);
    adco("#txtVolumenAgua2_CVI_CM", valor);
    adco("#txtError2_CVI_CM", valor);
    adco("#txtRequisito2_CVI_CM", valor);
    adco("#txtConclusion2_CVI_CM", valor);
    adco("#txtCaudal3_CVI_CM", valor);
    adco("#txtPresionEntrada3_CVI_CM", valor);
    adco("#txtPresionSalida3_CVI_CM", valor);
    adco("#txtTemperaturaAgua3_CVI_CM", valor);
    adco("#txtVolumenAgua3_CVI_CM", valor);
    adco("#txtError3_CVI_CM", valor);
    adco("#txtRequisito3_CVI_CM", valor);
    adco("#txtConclusion3_CVI_CM", valor);

    adco("#txtConclusionCVI_CM", valor);
    adco("#txtIdentificacionEquipos1_CVI_CM", valor);
    adco("#txtDocumentosCalibracion1_CVI_CM", valor);
    adco("#txtFechaCalibracion1_CVI_CM", valor);
    adco("#txtIdentificacionEquipos2_CVI_CM", valor);
    adco("#txtDocumentosCalibracion2_CVI_CM", valor);
    adco("#txtFechaCalibracion2_CVI_CM", valor);
    adco("#txtObservacionesCVI_CM", valor);
}

function hayCamposObligatoriosVaciosCVI_CM() {
    var componentes = [
        {
            id: "#txtCodigoRegistroCVI_CM",
            descripcion: "C\xD3DIGO_REGISTRO"
        }, {
            id: "#txtNumCertificadoCVI_CM",
            descripcion: "NUMERO_CERTIFICADO"
        }, {
            id: "#txtRazonSocialCVI_CM",
            descripcion: "RAZ\xD3N_SOCIAL"
        }, {
            id: "#txtDireccionCVI_CM",
            descripcion: "DIRECCI\xD3N"
        }
    ];
    var mensaje = evaluarCamposVacios(componentes);
    if (isNotVacio(mensaje)) {
        setMensaje("#id_msg_CVI_CM", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
        return true;
    }
    return false;
}

function buscarMedidorCVI_CM(medidorBuscado, contenedor) {
    if (medidorBuscado.length < 4) {
        setMensaje("#id_msg_CVI_CM", "LA CANTIDAD MINIMA DE DIGITOS DEL C&Oacute;DIGO DEL MEDIDOR ES 4", 1);
        return;
    }
    var dataPost = {
        idMedidor: medidorBuscado
    };
    var busquedaExitosa = false;
    ajaxGeneral("obtenerDataVerificacionInicial.htm", dataPost,
            function () {
                bloqueaContenedor(contenedor);
                limpiarDatosVerificacionInicialCVI_CM();
                adcoui("#btnBuscarCVI_CM", false);
                habilita_deshabilita_componentes_CVI_CM(false);
                var_numInscripCVI_CM = "";
                setMensaje("#id_msg_CVI_CM", "BUSCANDO ... ", 1);
            },
            function (datar) {
                ejecutarSuccessDefault(datar, function (mensaje, datare) {
                    var datar = JSON.parse(datare);
                    console.log(datar);
                    $("#id_msg_CVI_CM").html(mensaje);
                    $("#lblIdMedidorCVI_CM").val(datar.idMedidor);
                    $("#txtNumeroSerieCVI_CM").val(datar.idMedidor);
                    asignarValorAC("#txtIdTipoCertificadoCVI_CM", "#txtDescTipoCertificadoCVI_CM", datar.idTipoCertificadoAprobacionT);
                    $("#txtIdMarcaCVI_CM").val(datar.idMarcaMedidor);
                    $("#txtDescMarcaCVI_CM").val(datar.descMarcaMedidor);
                    $("#txtIdModeloCVI_CM").val(datar.idModeloMedidor);
                    $("#txtDescModeloCVI_CM").val(datar.descModeloMedidor);
                    asignarValorAC("#txtIdFabricanteCVI_CM", "#txtDescFabricanteCVI_CM", datar.idFabricanteMedidor);
                    asignarValorAC("#txtIdPaisProcedenciaCVI_CM", "#txtDescPaisProcedenciaCVI_CM", datar.idLugarFabricacionT);
                    asignarValorAC("#txtIdAnioCVI_CM", "#txtDescAnioCVI_CM", datar.anio);
                    asignarValorAC("#txtIdCertificadoCVI_CM", "#txtDescCertificadoCVI_CM", datar.idTipoCertificadoAprobacionT);
                    asignarValorAC("#txtIdDiametroNominalCVI_CM", "#txtDescDiametroNominalCVI_CM", datar.idDiametroT);
                    asignarValorAC("#txtIdCaudalCVI_CM", "#txtDescCaudalCVI_CM", datar.idCaudalMedidorT);
                    asignarValorAC("#txtIdAlcanceCVI_CM", "#txtDescAlcanceCVI_CM", datar.idAlcanceMedidorT);
                    asignarValorAC("#txtIdTipoChorroCVI_CM", "#txtDescTipoChorroCVI_CM", datar.idTipoMedidorT);
                    asignarValorAC("#txtIdClaseCVI_CM", "#txtDescClaseCVI_CM", datar.idSensibilidadMedidorT);
                    $("#txtPMACVI_CM").val(datar.pmaMedidor);
                    $("#txtTMACVI_CM").val(datar.tmaMedidor);
                    //De la VI
                    if (datar.idCorrVerificacionInicial > 0) {
                        $("#hddIdVerificacionInicialCVI_CM").val(datar.idCorrVerificacionInicial);
                        $("#txtCodigoRegistroCVI_CM").val(datar.codigoRegistro);
                        $("#txtNumCertificadoCVI_CM").val(datar.numCertificado);
                        $("#txtRazonSocialCVI_CM").val(datar.razonSocial);
                        $("#txtDireccionCVI_CM").val(datar.direccion);
                        $("#txtFechaEmisionCVI_CM").val(datar.fechaEmision);
                        $("#txtNumeroExpedienteCVI_CM").val(datar.numExpediente);
                        $("#txtLugarVerificacionCVI_CM").val(datar.lugarInspeccion);
                        $("#txtNmpCVI_CM").val(datar.nmpResultado);
                        $("#txtFechaEPE_CVI_CM").val(datar.fechaEnsayoPresionEstatica);
                        $("#txtPresionEPE_CVI_CM").val(datar.presionEnsayoPresionEstatica);
                        $("#txtTiempoEPE_CVI_CM").val(datar.tiempoEnsayoPresionEstatica);
                        $("#txtResultadoEPE_CVI_CM").val(datar.resultadoEnsayoPresionEstatica);
                        $("#txtRequisitoEPE_CVI_CM").val(datar.requisitoEnsayoPresionEstatica);
                        $("#txtConclusionEPE_CVI_CM").val(datar.conclusionEnsayoPresionEstatica);

                        $("#txtFechaEEI_CVI_CM").val(datar.fechaEnsayoErroresIndicacion);
                        $("#txtCaudal1_CVI_CM").val(datar.caudalEnsayo1ErroresIndicacion);
                        $("#txtPresionEntrada1_CVI_CM").val(datar.presionEntrada1ErroresIndicacion);
                        $("#txtPresionSalida1_CVI_CM").val(datar.presionSalida1ErroresIndicacion);
                        $("#txtTemperaturaAgua1_CVI_CM").val(datar.temperaturaAgua1ErroresIndicacion);
                        $("#txtVolumenAgua1_CVI_CM").val(datar.volumenPrueba1ErroresIndicacion);
                        $("#txtError1_CVI_CM").val(datar.error1ErroresIndicacion);
                        $("#txtRequisito1_CVI_CM").val(datar.requisito1ErroresIndicacion);
                        $("#txtConclusion1_CVI_CM").val(datar.conclusion1ErroresIndicacion);
                        $("#txtCaudal2_CVI_CM").val(datar.caudalEnsayo2ErroresIndicacion);
                        $("#txtPresionEntrada2_CVI_CM").val(datar.presionEntrada2ErroresIndicacion);
                        $("#txtPresionSalida2_CVI_CM").val(datar.presionSalida2ErroresIndicacion);
                        $("#txtTemperaturaAgua2_CVI_CM").val(datar.temperaturaAgua2ErroresIndicacion);
                        $("#txtVolumenAgua2_CVI_CM").val(datar.volumenPrueba2ErroresIndicacion);
                        $("#txtError2_CVI_CM").val(datar.error2ErroresIndicacion);
                        $("#txtRequisito2_CVI_CM").val(datar.requisito2ErroresIndicacion);
                        $("#txtConclusion2_CVI_CM").val(datar.conclusion2ErroresIndicacion);
                        $("#txtCaudal3_CVI_CM").val(datar.caudalEnsayo3ErroresIndicacion);
                        $("#txtPresionEntrada3_CVI_CM").val(datar.presionEntrada3ErroresIndicacion);
                        $("#txtPresionSalida3_CVI_CM").val(datar.presionSalida3ErroresIndicacion);
                        $("#txtTemperaturaAgua3_CVI_CM").val(datar.temperaturaAgua3ErroresIndicacion);
                        $("#txtVolumenAgua3_CVI_CM").val(datar.volumenPrueba3ErroresIndicacion);
                        $("#txtError3_CVI_CM").val(datar.error3ErroresIndicacion);
                        $("#txtRequisito3_CVI_CM").val(datar.requisito3ErroresIndicacion);
                        $("#txtConclusion3_CVI_CM").val(datar.conclusion3ErroresIndicacion);
                        $("#txtConclusionCVI_CM").val(datar.conclusionErroresIndicacion);
                        $("#txtIdentificacionEquipos1_CVI_CM").val(datar.identificacionEquipos1Trazabilidad);
                        $("#txtDocumentosCalibracion1_CVI_CM").val(datar.documentosCalibracion1Trazabilidad);
                        $("#txtFechaCalibracion1_CVI_CM").val(datar.fechaCalibracion1Trazabilidad);
                        $("#txtIdentificacionEquipos2_CVI_CM").val(datar.identificacionEquipos2Trazabilidad);
                        $("#txtDocumentosCalibracion2_CVI_CM").val(datar.documentosCalibracion2Trazabilidad);
                        $("#txtFechaCalibracion2_CVI_CM").val(datar.fechaCalibracion2Trazabilidad);
                        $("#txtObservacionesCVI_CM").val(datar.observaciones);
                    }

                    habilita_deshabilita_componentes_CVI_CM(true);
                    $("#txtCodigoRegistroCVI_CM").focus();
                    busquedaExitosa = true;
                }, function (mensaje) {
                    $("#id_msg_CVI_CM").html(mensaje);
                }, function (mensaje) {
                    $("#id_msg_CVI_CM").html(mensaje);
                });
            }, function () {
        adcoui("#btnBuscarCVI_CM", true);
        desbloqueaContenedor(contenedor);
    }, function () {
        adcoui("#btnBuscarCVI_CM", true);
        desbloqueaContenedor(contenedor);
        adcoui("#btnGuardarCVI_CM", busquedaExitosa);
    }, true);

}

function limpiarDatosVerificacionInicialCVI_CM() {
    //Los que se traen de medidor
    $("#id_msg_CVI_CM").html("");
    $("#lblIdMedidorCVI_CM").val("");
    $("#txtNumeroSerieCVI_CM").val("");
    asignarValorAC("#txtIdTipoCertificadoCVI_CM", "#txtDescTipoCertificadoCVI_CM", "");
    $("#txtIdMarcaCVI_CM").val("");
    $("#txtDescMarcaCVI_CM").val("");
    $("#txtIdModeloCVI_CM").val("");
    $("#txtDescModeloCVI_CM").val("");
    asignarValorAC("#txtIdFabricanteCVI_CM", "#txtDescFabricanteCVI_CM", "");
    asignarValorAC("#txtIdPaisProcedenciaCVI_CM", "#txtDescPaisProcedenciaCVI_CM", "");
    asignarValorAC("#txtIdAnioCVI_CM", "#txtDescAnioCVI_CM", "");
    asignarValorAC("#txtIdCertificadoCVI_CM", "#txtDescCertificadoCVI_CM", "");
    asignarValorAC("#txtIdDiametroNominalCVI_CM", "#txtDescDiametroNominalCVI_CM", "");
    asignarValorAC("#txtIdCaudalCVI_CM", "#txtDescCaudalCVI_CM", "");
    asignarValorAC("#txtIdAlcanceCVI_CM", "#txtDescAlcanceCVI_CM", "");
    asignarValorAC("#txtIdTipoChorroCVI_CM", "#txtDescTipoChorroCVI_CM", "");
    asignarValorAC("#txtIdClaseCVI_CM", "#txtDescClaseCVI_CM", "");
    $("#txtPMACVI_CM").val("");
    $("#txtTMACVI_CM").val("");
    //Lo que se traen de Verificacion Inicial
    $("#hddIdVerificacionInicialCVI_CM").val("");
    $("#txtCodigoRegistroCVI_CM").val("");
    $("#txtNumCertificadoCVI_CM").val("");
    $("#txtRazonSocialCVI_CM").val("");
    $("#txtDireccionCVI_CM").val("");
    $("#txtFechaEmisionCVI_CM").val("");
    $("#txtNumeroExpedienteCVI_CM").val("");
    $("#txtLugarVerificacionCVI_CM").val("");
    $("#txtNmpCVI_CM").val("");
    $("#txtFechaEPE_CVI_CM").val("");
    $("#txtPresionEPE_CVI_CM").val("");
    $("#txtTiempoEPE_CVI_CM").val("");
    $("#txtResultadoEPE_CVI_CM").val("");
    $("#txtRequisitoEPE_CVI_CM").val("");
    $("#txtConclusionEPE_CVI_CM").val("");
    $("#txtFechaEEI_CVI_CM").val("");
    $("#txtCaudal1_CVI_CM").val("");
    $("#txtPresionEntrada1_CVI_CM").val("");
    $("#txtPresionSalida1_CVI_CM").val("");
    $("#txtTemperaturaAgua1_CVI_CM").val("");
    $("#txtVolumenAgua1_CVI_CM").val("");
    $("#txtError1_CVI_CM").val("");
    $("#txtRequisito1_CVI_CM").val("");
    $("#txtConclusion1_CVI_CM").val("");
    $("#txtCaudal2_CVI_CM").val("");
    $("#txtPresionEntrada2_CVI_CM").val("");
    $("#txtPresionSalida2_CVI_CM").val("");
    $("#txtTemperaturaAgua2_CVI_CM").val("");
    $("#txtVolumenAgua2_CVI_CM").val("");
    $("#txtError2_CVI_CM").val("");
    $("#txtRequisito2_CVI_CM").val("");
    $("#txtConclusion2_CVI_CM").val("");
    $("#txtCaudal3_CVI_CM").val("");
    $("#txtPresionEntrada3_CVI_CM").val("");
    $("#txtPresionSalida3_CVI_CM").val("");
    $("#txtTemperaturaAgua3_CVI_CM").val("");
    $("#txtVolumenAgua3_CVI_CM").val("");
    $("#txtError3_CVI_CM").val("");
    $("#txtRequisito3_CVI_CM").val("");
    $("#txtConclusion3_CVI_CM").val("");

    $("#txtConclusionCVI_CM").val("");
    $("#txtIdentificacionEquipos1_CVI_CM").val("");
    $("#txtDocumentosCalibracion1_CVI_CM").val("");
    $("#txtFechaCalibracion1_CVI_CM").val("");
    $("#txtIdentificacionEquipos2_CVI_CM").val("");
    $("#txtDocumentosCalibracion2_CVI_CM").val("");
    $("#txtFechaCalibracion2_CVI_CM").val("");
    $("#txtObservacionesCVI_CM").val("");

}

function guardarVerificacionInicialCVI_CM() {
    var dataPost = {
        idCorrVerificacionInicial: $("#hddIdVerificacionInicialCVI_CM").val(),
        idMedidor: $("#lblIdMedidorCVI_CM").val(),
        codigoRegistro: $("#txtCodigoRegistroCVI_CM").val(),
        numCertificado: $("#txtNumCertificadoCVI_CM").val(),
        razonSocial: $("#txtRazonSocialCVI_CM").val(),
        direccion: $("#txtDireccionCVI_CM").val(),
        fechaEmision: $("#txtFechaEmisionCVI_CM").val(),
        numExpediente: $("#txtNumeroExpedienteCVI_CM").val(),
        lugarInspeccion: $("#txtLugarVerificacionCVI_CM").val(),
        nmpResultado: $("#txtNmpCVI_CM").val(),
        fechaEnsayoPresionEstatica: $("#txtFechaEPE_CVI_CM").val(),
        presionEnsayoPresionEstatica: $("#txtPresionEPE_CVI_CM").val(),
        tiempoEnsayoPresionEstatica: $("#txtTiempoEPE_CVI_CM").val(),
        resultadoEnsayoPresionEstatica: $("#txtResultadoEPE_CVI_CM").val(),
        requisitoEnsayoPresionEstatica: $("#txtRequisitoEPE_CVI_CM").val(),
        conclusionEnsayoPresionEstatica: $("#txtConclusionEPE_CVI_CM").val(),
        fechaEnsayoErroresIndicacion: $("#txtFechaEEI_CVI_CM").val(),
        caudalEnsayo1ErroresIndicacion: $("#txtCaudal1_CVI_CM").val(),
        presionEntrada1ErroresIndicacion: $("#txtPresionEntrada1_CVI_CM").val(),
        presionSalida1ErroresIndicacion: $("#txtPresionSalida1_CVI_CM").val(),
        temperaturaAgua1ErroresIndicacion: $("#txtTemperaturaAgua1_CVI_CM").val(),
        volumenPrueba1ErroresIndicacion: $("#txtVolumenAgua1_CVI_CM").val(),
        error1ErroresIndicacion: $("#txtError1_CVI_CM").val(),
        requisito1ErroresIndicacion: $("#txtRequisito1_CVI_CM").val(),
        conclusion1ErroresIndicacion: $("#txtConclusion1_CVI_CM").val(),
        caudalEnsayo2ErroresIndicacion: $("#txtCaudal2_CVI_CM").val(),
        presionEntrada2ErroresIndicacion: $("#txtPresionEntrada2_CVI_CM").val(),
        presionSalida2ErroresIndicacion: $("#txtPresionSalida2_CVI_CM").val(),
        temperaturaAgua2ErroresIndicacion: $("#txtTemperaturaAgua2_CVI_CM").val(),
        volumenPrueba2ErroresIndicacion: $("#txtVolumenAgua2_CVI_CM").val(),
        error2ErroresIndicacion: $("#txtError2_CVI_CM").val(),
        requisito2ErroresIndicacion: $("#txtRequisito2_CVI_CM").val(),
        conclusion2ErroresIndicacion: $("#txtConclusion2_CVI_CM").val(),
        caudalEnsayo3ErroresIndicacion: $("#txtCaudal3_CVI_CM").val(),
        presionEntrada3ErroresIndicacion: $("#txtPresionEntrada3_CVI_CM").val(),
        presionSalida3ErroresIndicacion: $("#txtPresionSalida3_CVI_CM").val(),
        temperaturaAgua3ErroresIndicacion: $("#txtTemperaturaAgua3_CVI_CM").val(),
        volumenPrueba3ErroresIndicacion: $("#txtVolumenAgua3_CVI_CM").val(),
        error3ErroresIndicacion: $("#txtError3_CVI_CM").val(),
        requisito3ErroresIndicacion: $("#txtRequisito3_CVI_CM").val(),
        conclusion3ErroresIndicacion: $("#txtConclusion3_CVI_CM").val(),
        conclusionErroresIndicacion: $("#txtConclusionCVI_CM").val(),
        identificacionEquipos1Trazabilidad: $("#txtIdentificacionEquipos1_CVI_CM").val(),
        documentosCalibracion1Trazabilidad: $("#txtDocumentosCalibracion1_CVI_CM").val(),
        fechaCalibracion1Trazabilidad: $("#txtFechaCalibracion1_CVI_CM").val(),
        identificacionEquipos2Trazabilidad: $("#txtIdentificacionEquipos2_CVI_CM").val(),
        documentosCalibracion2Trazabilidad: $("#txtDocumentosCalibracion2_CVI_CM").val(),
        fechaCalibracion2Trazabilidad: $("#txtFechaCalibracion2_CVI_CM").val(),
        observaciones: $("#txtObservacionesCVI_CM").val()
    };
    ajaxGeneral("guardarVerificacionInicial.htm", {toVerificacionMedidor: JSON.stringify(dataPost)},
            function () {
                $("#btnGuardarCVI_CM").button("option", "disabled", true);
            },
            function (data) {
                ejecutarSuccessDefault(data,
                        function (mensaje, data) {
                            $("#id_msg_CVI_CM").html(mensaje);
                            $("#btnImprimirCVI_CM").button("option", "disabled", false);
                            $("#numPruebaCVI_CM").val(data);
                            gotoHead();
                        },
                        function (mensaje) {
                            $("#id_msg_CVI_CM").html(mensaje);
                            $("#btnGuardarCVI_CM").button("option", "disabled", false);
                            $("#btnImprimirCVI_CM").button("option", "disabled", true);
                        },
                        function (mensaje) {
                            $("#id_msg_CVI_CM").html(mensaje);
                            $("#btnGuardarCVI_CM").button("option", "disabled", false);
                            $("#btnImprimirCVI_CM").button("option", "disabled", true);
                        });
            },
            function () {

            }, function () {

    });
}

function generarActaContrastacionReporteCVI_CM() {
    $.download('ReporteContrast.htm', 'filename=reporte&format=pdf&numPruebaC=' + $("#numPruebaCVI_CM").val(), "btnImprimirCVI_CM", "id_msg_CVI_CM", "GENERANDO REPORTE...", "REPORTE GENERADO CORRECTAMENTE");
}