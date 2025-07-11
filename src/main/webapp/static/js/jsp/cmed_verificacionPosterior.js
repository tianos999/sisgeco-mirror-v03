var var_numInscripCVP_CM;
function inicia_cmed_pruebaContrastacionMasivo_CVP_CM() {
    $("#btnCalcResCVP_CM").click(function () {
        CalcularResultadoCVP_CM();
    });
    $("#btnGuardarCVP_CM").click(function () {
        evaluarPruebaContrastacionCVP_CM();
    });
    $("#btnImprimirCVP_CM").click(function () {
        generarActaContrastacionReporteCVP_CM();
    });
    $("#btnCancelarCVP_CM").click(function () {
        $("#dialog-cerrar_GCVP_CM").dialog('open');
    });
    crearDialogMensajeConfirmacion("#dialog-cerrar_GCVP_CM", null, function () {
        cerrarPestania();
    }, null, "&#191; DESEA CERRAR LA VENTA DE PRUEBAS DE CONTRACION MASIVO ?");
    crearDialogMensajeConfirmacion("#dialog-GnrPruebaContr_GCVP_CM", null,
            function () {
                guardarPruebaContrastacionCVP_CM();
                $("#dialog-GnrPruebaContr_GCVP_CM").dialog('close');
            }, null, "&#191; Est\u00E1 Seguro de Guardar la Prueba de Contrastaci\u00F3n ?", null, null);
    //####################### READY ####################
    $("#btnBuscarCVP_CM").button();
    $("#btnBusqAvanzadaCVP_CM").button();
    $("#btnGuardarCVP_CM").button();
    $("#btnCalcResCVP_CM").button();
    $("#btnCancelarCVP_CM").button();
    $("#btnImprimirCVP_CM").button();
    estilizaBoton("#btnBuscarCVP_CM", BTN.BUSCAR);
    estilizaBoton("#btnBusqAvanzadaCVP_CM", BTN.BUSCAR);
    estilizaBoton("#btnGuardarCVP_CM", BTN.GUARDAR);
    estilizaBoton("#btnCalcResCVP_CM", BTN.GENERAR);
    estilizaBoton("#btnCancelarCVP_CM", BTN.CANCELAR);
    estilizaBoton("#btnImprimirCVP_CM", BTN.IMPRIMIR);
    //#################################################
    saltoSiguiente("#txtCodMedidorCVP_CM", "#btnBuscarCVP_CM");
    saltoSiguiente("#txtVolInicioCVP_CM", "#txtVolFinCVP_CM");
    saltoSiguiente("#txtVolFinCVP_CM", "#txtFechaCVP_CM");
    saltoSiguiente("#txtFechaCVP_CM", "#txtHoraInicioCVP_CM");
    saltoSiguiente("#txtHoraInicioCVP_CM", "#txtHoraFinCVP_CM", null, null, function () {
        validaHora($("#txtHoraInicioCVP_CM"), $("#txtHoraInicioCVP_CM").val(), "#txtFormatoHF");
    });
    saltoSiguiente("#txtHoraFinCVP_CM", "#txtIdNormaCaudalContrastacionCVP_CM", null, null, function () {
        if (validaHora($("#txtHoraFinCVP_CM"), $("#txtHoraFinCVP_CM").val(), "#txtFormatoHF"))
            validarHorasCVP_CM();
    });

    //===================================================
    saltoSiguiente("#txtCodigoRegistroCVP_CM", "#txtNumCertificadoCVP_CM");
    saltoSiguiente("#txtNumCertificadoCVP_CM", "#txtRazonSocialCVP_CM");
    saltoSiguiente("#txtRazonSocialCVP_CM", "#txtDireccionCVP_CM");
    saltoSiguiente("#txtDireccionCVP_CM", "#txtFechaEmisionCVP_CM");
    saltoSiguiente("#txtFechaEmisionCVP_CM", "#txtNumeroExpedienteCVP_CM");
    saltoSiguiente("#txtNumeroExpedienteCVP_CM", "#txtIdCaudalCVP_CM");
    saltoSiguiente("#txtIdCaudalCVP_CM", "#txtIdAlcanceCVP_CM");
    saltoSiguiente("#txtIdAlcanceCVP_CM", "#txtPMACVP_CM");
    saltoSiguiente("#txtPMACVP_CM", "#txtTMACVP_CM");
    saltoSiguiente("#txtTMACVP_CM", "#txtIdClaseCVP_CM");
    saltoSiguiente("#txtIdClaseCVP_CM", "#txtLugarVerificacionCVP_CM");
    saltoSiguiente("#txtLugarVerificacionCVP_CM", "#txtNmpCVP_CM");
    saltoSiguiente("#txtNmpCVP_CM", "#txtFechaEPE_CVP_CM");
    saltoSiguiente("#txtFechaEPE_CVP_CM", "#txtPresionEPE_CVP_CM");
    saltoSiguiente("#txtPresionEPE_CVP_CM", "#txtTiempoEPE_CVP_CM");
    saltoSiguiente("#txtTiempoEPE_CVP_CM", "#txtResultadoEPE_CVP_CM");
    saltoSiguiente("#txtResultadoEPE_CVP_CM", "#txtRequisitoEPE_CVP_CM");
    saltoSiguiente("#txtRequisitoEPE_CVP_CM", "#txtConclusionEPE_CVP_CM");
    saltoSiguiente("#txtConclusionEPE_CVP_CM", "#txtFechaEEI_CVP_CM");
    saltoSiguiente("#txtFechaEEI_CVP_CM", "#txtCaudal1_CVP_CM");
    saltoSiguiente("#txtCaudal1_CVP_CM", "#txtPresionEntrada1_CVP_CM");
    saltoSiguiente("#txtPresionEntrada1_CVP_CM", "#txtPresionSalida1_CVP_CM");
    saltoSiguiente("#txtPresionSalida1_CVP_CM", "#txtTemperaturaAgua1_CVP_CM");
    saltoSiguiente("#txtTemperaturaAgua1_CVP_CM", "#txtVolumenAgua1_CVP_CM");
    saltoSiguiente("#txtVolumenAgua1_CVP_CM", "#txtError1_CVP_CM");
    saltoSiguiente("#txtError1_CVP_CM", "#txtRequisito1_CVP_CM");
    saltoSiguiente("#txtRequisito1_CVP_CM", "#txtRequisito1_CVP_CM");
    saltoSiguiente("#txtRequisito1_CVP_CM", "#txtConclusion1_CVP_CM");
    saltoSiguiente("#txtConclusion1_CVP_CM", "#txtCaudal2_CVP_CM");
    saltoSiguiente("#txtCaudal2_CVP_CM", "#txtPresionEntrada2_CVP_CM");
    saltoSiguiente("#txtPresionEntrada2_CVP_CM", "#txtPresionSalida2_CVP_CM");
    saltoSiguiente("#txtPresionSalida2_CVP_CM", "#txtTemperaturaAgua2_CVP_CM");
    saltoSiguiente("#txtTemperaturaAgua2_CVP_CM", "#txtVolumenAgua2_CVP_CM");
    saltoSiguiente("#txtVolumenAgua2_CVP_CM", "#txtError2_CVP_CM");
    saltoSiguiente("#txtError2_CVP_CM", "#txtRequisito2_CVP_CM");
    saltoSiguiente("#txtRequisito2_CVP_CM", "#txtRequisito2_CVP_CM");
    saltoSiguiente("#txtRequisito2_CVP_CM", "#txtConclusion2_CVP_CM");
    saltoSiguiente("#txtConclusion2_CVP_CM", "#txtCaudal3_CVP_CM");
    saltoSiguiente("#txtCaudal3_CVP_CM", "#txtPresionEntrada3_CVP_CM");
    saltoSiguiente("#txtPresionEntrada3_CVP_CM", "#txtPresionSalida3_CVP_CM");
    saltoSiguiente("#txtPresionSalida3_CVP_CM", "#txtTemperaturaAgua3_CVP_CM");
    saltoSiguiente("#txtTemperaturaAgua3_CVP_CM", "#txtVolumenAgua3_CVP_CM");
    saltoSiguiente("#txtVolumenAgua3_CVP_CM", "#txtError3_CVP_CM");
    saltoSiguiente("#txtError3_CVP_CM", "#txtRequisito3_CVP_CM");
    saltoSiguiente("#txtRequisito3_CVP_CM", "#txtRequisito3_CVP_CM");
    saltoSiguiente("#txtRequisito3_CVP_CM", "#txtConclusion3_CVP_CM");
    saltoSiguiente("#txtConclusion3_CVP_CM", "#txtConclusionCVP_CM");
    
    saltoSiguiente("#txtConclusionCVP_CM", "#txtIdentificacionEquipos1_CVP_CM");
    saltoSiguiente("#txtIdentificacionEquipos1_CVP_CM", "#txtDocumentosCalibracion1_CVP_CM");
    saltoSiguiente("#txtDocumentosCalibracion1_CVP_CM", "#txtFechaCalibracion1_CVP_CM");
    saltoSiguiente("#txtFechaCalibracion1_CVP_CM", "#txtIdentificacionEquipos2_CVP_CM");
    saltoSiguiente("#txtIdentificacionEquipos2_CVP_CM", "#txtDocumentosCalibracion2_CVP_CM");
    saltoSiguiente("#txtDocumentosCalibracion2_CVP_CM", "#txtFechaCalibracion2_CVP_CM");
    saltoSiguiente("#txtFechaCalibracion2_CVP_CM", "#txtObservacionesCVP_CM");
    saltoSiguiente("#txtObservacionesCVP_CM", "#btnGuardarCVP_CM");


    $("#txtFechaEmisionCVP_CM").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        onSelect: function (dateText, inst) {
            $("#txtFechaEmisionCVP_CM").valid();
            $("#txtNumeroExpedienteCVP_CM").focus();
        }
    });
    
    $("#txtFechaEPE_CVP_CM").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        onSelect: function (dateText, inst) {
            $("#txtFechaEPE_CVP_CM").valid();
            $("#txtPresionEPE_CVP_CM").focus();
        }
    });
    
    $("#txtFechaEEI_CVP_CM").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        onSelect: function (dateText, inst) {
            $("#txtFechaEEI_CVP_CM").valid();
            $("#txtCaudal1_CVP_CM").focus();
        }
    });
    
    $("#txtFechaCalibracion1_CVP_CM").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        onSelect: function (dateText, inst) {
            $("#txtFechaCalibracion1_CVP_CM").valid();
            $("#txtIdentificacionEquipos2_CVP_CM").focus();
        }
    });
    $("#txtFechaCalibracion2_CVP_CM").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        onSelect: function (dateText, inst) {
            $("#txtFechaCalibracion2_CVP_CM").valid();
            $("#txtObservacionesCVP_CM").focus();
        }
    });
  
    $("#btnBuscarCVP_CM").click(function () {
        $("#btnBuscarCVP_CM").blur();
        buscarMedidorCVP_CM($("#txtCodMedidorCVP_CM").val(), $("#divPadreCVP_CM"));
    });
    adcoui("#btnBuscarCVP_CM", false);
    $("#txtCodMedidorCVP_CM").keyup(function (event) {
        if ($("#txtCodMedidorCVP_CM").val().length >= 4) {
            adcoui("#btnBuscarCVP_CM", true);
        } else {
            adcoui("#btnBuscarCVP_CM", false);
        }
    });
    habilita_deshabilita_componentes_CVP_CM(false);
}

function cargaListasVistaVerificacionInicialCVP_CM(listaTipoCertificadoMedidor, listaTipoFabricanteMedidor, listaProcedencia, listaAnio, listaDiametro, listaCapacidadMedidor, listaTipoAlcanceMedidor, listaTipoMedidor, listaTipoSensibilidadMedidor) {
    cargaDataAutoComp(listaTipoCertificadoMedidor, "#txtIdTipoCertificadoCVP_CM", "#txtDescTipoCertificadoCVP_CM", "#txtCodigoRegistroCVP_CM", null, null, "9074");
//    cargaDataAutoComp(listaMarca, "#txtIdMarcaCVP_CM", "#txtDescMarcaCVP_CM", "#txtIdModeloCVP_CM", null, null, "118");
//    cargaDataAutoComp(listaModelo, "#txtIdModeloCVP_CM", "#txtDescModeloCVP_CM", "#txtNumeroSerieCVP_CM", null, null, "119");
    cargaDataAutoComp(listaTipoFabricanteMedidor, "#txtIdFabricanteCVP_CM", "#txtDescFabricanteCVP_CM", "#txtIdPaisProcedenciaCVP_CM", null, null, "9082");
    cargaDataAutoComp(listaProcedencia, "#txtIdPaisProcedenciaCVP_CM", "#txtDescPaisProcedenciaCVP_CM", "#txtIdAnioCVP_CM", null, null, "117");
    cargaDataAutoComp(listaAnio, "#txtIdAnioCVP_CM", "#txtDescAnioCVP_CM", "#txtIdCertificadoCVP_CM", null, null, "");
    cargaDataAutoComp(listaTipoCertificadoMedidor, "#txtIdCertificadoCVP_CM", "#txtDescCertificadoCVP_CM", "#txtIdDiametroNominalCVP_CM", null, null, "9074");
    cargaDataAutoComp(listaDiametro, "#txtIdDiametroNominalCVP_CM", "#txtDescDiametroNominalCVP_CM", "#txtIdCaudalCVP_CM", null, null, "101");
    cargaDataAutoComp(listaCapacidadMedidor, "#txtIdCaudalCVP_CM", "#txtDescCaudalCVP_CM", "#txtIdAlcanceCVP_CM", null, null, "9085");
    cargaDataAutoComp(listaTipoAlcanceMedidor, "#txtIdAlcanceCVP_CM", "#txtDescAlcanceCVP_CM", "#txtPMACVP_CM", null, null, "9083");
    cargaDataAutoComp(listaTipoMedidor, "#txtIdTipoChorroCVP_CM", "#txtDescTipoChorroCVP_CM", "#txtPMACVP_CM", null, null, "105");
    cargaDataAutoComp(listaTipoSensibilidadMedidor, "#txtIdClaseCVP_CM", "#txtDescClaseCVP_CM", "#txtLugarVerificacionCVP_CM", null, null, "9084");
}

function validarHorasCVP_CM() {
    var horaIni = $.trim($("#txtHoraInicioCVP_CM").val()).toUpperCase().split(":");
    var horaFin = $.trim($("#txtHoraFinCVP_CM").val()).toUpperCase().split(":");
    var hhIni = parseInt(horaIni[0], 10);
    var mmIni = parseInt(horaIni[1], 10);
    var hhFin = parseInt(horaFin[0], 10);
    var mmFin = parseInt(horaFin[1], 10);
    var amPmIni = $.trim($("#txtHoraInicioCVP_CM").val()).toUpperCase().split(" ")[1];
    var amPmFin = $.trim($("#txtHoraFinCVP_CM").val()).toUpperCase().split(" ")[1];
    if ((hhFin >= hhIni) && ((amPmFin === amPmIni) || (amPmFin === "PM"))) {
        if (hhFin === hhIni) {
            if (mmFin <= mmIni) {
                $("#id_msg_CVP_CM").html("<span class='lbFracaso'>HORA DE INICIO NO PUEDE SER MAYOR A HORA DE FIN</span>");
            } else {
                $("#txtVolInicioCVP_CM").focus();
                $("#id_msg_CVP_CM").html("<span class='lbinfo'>Los Campos con Asterisco(*) son Obligatorios</span>");
            }
        } else {
            $("#txtP1M_CM").focus();
            $("#id_msg_CVP_CM").html("<span class='lbinfo'>Los Campos con Asterisco(*) son Obligatorios</span>");
        }
    } else {
        if ((amPmFin === "PM" && amPmIni === "AM")) {
            $("#id_msg_CVP_CM").html("<span class='lbinfo'>Los Campos con Asterisco(*) son Obligatorios</span>");
            $("#txtVolInicioCVP_CM").focus();
        } else {
            $("#id_msg_CVP_CM").html("<span class='lbFracaso'>HORA DE INICIO NO PUEDE SER MAYOR A HORA DE FIN</span>");
        }
    }
}
function escogeNormaCaudalesCOntrastacionCVP_CM(idNorma) {
    var idDiametroMedidor = $("#idDiametroMedMov_CVP_CM").val();
    var caudalPermanente;
    var caudalTransicion;
    var caudalMinimo;
    var isNORMA_005_3_2011 = false;
    switch (idDiametroMedidor) {
        case TIPODIAMETRO.DIAMETRO_MEDIA_PULGADA:
            if (idNorma === NORMACAUDALCONTRASTACION.NORMA_005_3_2011) {
                isNORMA_005_3_2011 = true;
                caudalPermanente = QPERMANENTE.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_2011_MEDIA_PULGADA;
            } else {
                caudalPermanente = QPERMANENTE.NORMA_005_3_1996_MEDIA_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_1996_MEDIA_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_1996_MEDIA_PULGADA;
            }
            break;
        case TIPODIAMETRO.DIAMETRO_TRES_CUARTOS_PULGADA:
            if (idNorma === NORMACAUDALCONTRASTACION.NORMA_005_3_2011) {  // PARA 3/4" NO PASARON CAUDALES EN NORMA 2011. CAMBIAR CUANDO YA SE TENGAN LOS CAUDALES.
                isNORMA_005_3_2011 = true;
                caudalPermanente = QPERMANENTE.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_2011_MEDIA_PULGADA;
            } else {
                caudalPermanente = QPERMANENTE.NORMA_005_3_1996_TRES_CUARTOS_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_1996_TRES_CUARTOS_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_1996_TRES_CUARTOS_PULGADA;
            }
            break;
        case TIPODIAMETRO.DIAMETRO_UNA_PULGADA:
            if (idNorma === NORMACAUDALCONTRASTACION.NORMA_005_3_2011) { // PARA 1" NO PASARON CAUDALES EN NORMA 2011. CAMBIAR CUANDO YA SE TENGAN LOS CAUDALES.
                isNORMA_005_3_2011 = true;
                caudalPermanente = QPERMANENTE.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_2011_MEDIA_PULGADA;
            } else {
                caudalPermanente = QPERMANENTE.NORMA_005_3_1996_UNA_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_1996_UNA_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_1996_UNA_PULGADA;
            }
            break;
        case TIPODIAMETRO.DIAMETRO_UNA_Y_MEDIA_PULGADA:
        case TIPODIAMETRO.DIAMETRO_DOS_PULGADAS:
            if (idNorma === NORMACAUDALCONTRASTACION.NORMA_005_3_2011) { // PARA 1y1/2" y 2" NO PASARON CAUDALES EN NORMA 2011. CAMBIAR CUANDO YA SE TENGAN LOS CAUDALES.
                isNORMA_005_3_2011 = true;
                caudalPermanente = QPERMANENTE.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_2011_MEDIA_PULGADA;
            } else {// PARA 1y1/2" y 2" NO PASARON CAUDALES EN NORMA 1996. CAMBIAR CUANDO YA SE TENGAN LOS CAUDALES.
                caudalPermanente = QPERMANENTE.NORMA_005_3_1996_UNA_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_1996_UNA_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_1996_UNA_PULGADA;
            }
            break;
    }
    if (isNORMA_005_3_2011) {
        $("#txtT6CVP_CM").removeClass("txtpcobd");
        $("#txtT6CVP_CM").addClass("txtpcob");
        $("#txtT6CVP_CM").attr('disabled', false);
        saltoSiguiente("#txtT5CVP_CM", "#txtT6CVP_CM");
        saltoSiguiente("#txtT6CVP_CM", "#txtM5CVP_CM");
        $("#txtP1CVP_CM").attr('disabled', false);
        $("#txtT1CVP_CM").attr('disabled', false);
        $("#txtM1CVP_CM").attr('disabled', false);
    } else {
        $("#txtT6CVP_CM").removeClass("txtpcob");
        $("#txtT6CVP_CM").addClass("txtpcobd");
        saltoSiguiente("#txtT5CVP_CM", "#txtM5CVP_CM");
        $("#txtT6CVP_CM").attr('disabled', true);
        $("#txtP1CVP_CM").attr('disabled', true);
        $("#txtT1CVP_CM").attr('disabled', true);
        $("#txtM1CVP_CM").attr('disabled', true);
    }
    $("#txtP1CVP_CM").val(caudalPermanente);
    $("#txtT1CVP_CM").val(caudalTransicion);
    $("#txtM1CVP_CM").val(caudalMinimo);
    $("#txtP2CVP_CM").focus();
}
function habilita_deshabilita_componentes_CVP_CM(valor) {
    adco("#txtIdTipoContCVP_CM", valor);
    adco("#txtIdOperadorCVP_CM", valor);
    adco("#txtVolInicioCVP_CM", valor);
    adco("#txtVolFinCVP_CM", valor);
    adco("#txtFechaCVP_CM", valor);
    adco("#txtHoraInicioCVP_CM", valor);
    adco("#txtHoraFinCVP_CM", valor);
    adco("#txtIdNormaCaudalContrastacionCVP_CM", valor);
    adco("#txtIdResultadoCVP_CM", valor);
    adco("#txtIdLugarCtratcCVP_CM", valor);
    adco("#txtIdMapreCVP_CM", valor);
    adco("#txtIdMacroCVP_CM", valor);
    adco("#txtObsCVP_CM", valor);
    adco("#txtP1CVP_CM", valor);
    adco("#txtP2CVP_CM", valor);
    adco("#txtP3CVP_CM", valor);
    adco("#txtP4CVP_CM", valor);
    adco("#txtP5CVP_CM", valor);
    adco("#txtT1CVP_CM", valor);
    adco("#txtT2CVP_CM", valor);
    adco("#txtT3CVP_CM", valor);
    adco("#txtT4CVP_CM", valor);
    adco("#txtT5CVP_CM", valor);
    adco("#txtM1CVP_CM", valor);
    adco("#txtM2CVP_CM", valor);
    adco("#txtM3CVP_CM", valor);
    adco("#txtM4CVP_CM", valor);
    adco("#txtM5CVP_CM", valor);
    adco("#txtM6CVP_CM", valor);
    adco("#chkManipuladoCVP_CM", valor);
    adcoui("#btnCalcResCVP_CM", valor);
    adcoui("#btnGuardarCVP_CM", valor);
    adcoui("#btnImprimirCVP_CM", valor);
}

function buscarMedidorCVP_CM(medidorBuscado, contenedor) {
    if (medidorBuscado.length < 4) {
        setMensaje("#id_msg_CVP_CM", "LA CANTIDAD MINIMA DE DIGITOS DEL C&Oacute;DIGO DEL MEDIDOR ES 4", 1);
        return;
    }
    var dataPost = {
        idMedidor: medidorBuscado
    };
    ajaxGeneral("obtenerDataVerificacionInicial.htm", dataPost,
            function () {
                bloqueaContenedor(contenedor);
                limpiarDatosHeadCVP_CM();
                adcoui("#btnBuscarCVP_CM", false);
                habilita_deshabilita_componentes_CVP_CM(false);
                var_numInscripCVP_CM = "";
                setMensaje("#id_msg_CVP_CM", "BUSCANDO ... ", 1);
            },
            function (datar) {
                ejecutarSuccessDefault(datar, function (mensaje, datare) {
                    var datar = JSON.parse(datare);
                    $("#id_msg_CVP_CM").html(mensaje);
                    console.log(datar);
                    $("#lblIdMedidorCVP_CM").val(datar.idMedidor);
                    $("#txtNumeroSerieCVP_CM").val(datar.idMedidor);
                    asignarValorAC("#txtIdTipoCertificadoCVP_CM", "#txtDescTipoCertificadoCVP_CM", datar.idTipoCertificadoAprobacionT);
                    $("#txtIdMarcaCVP_CM").val(datar.idMarcaMedidor);
                    $("#txtDescMarcaCVP_CM").val(datar.descMarcaMedidor);
                    $("#txtIdModeloCVP_CM").val(datar.idModeloMedidor);
                    $("#txtDescModeloCVP_CM").val(datar.descModeloMedidor);
                    asignarValorAC("#txtIdFabricanteCVP_CM", "#txtDescFabricanteCVP_CM", datar.idFabricanteMedidor);
                    asignarValorAC("#txtIdPaisProcedenciaCVP_CM", "#txtDescPaisProcedenciaCVP_CM", datar.idLugarFabricacionT);
                    asignarValorAC("#txtIdAnioCVP_CM", "#txtDescAnioCVP_CM", datar.anio);
                    asignarValorAC("#txtIdCertificadoCVP_CM", "#txtDescCertificadoCVP_CM", datar.idTipoCertificadoAprobacionT);
                    asignarValorAC("#txtIdDiametroNominalCVP_CM", "#txtDescDiametroNominalCVP_CM", datar.idDiametroT);
                    asignarValorAC("#txtIdCaudalCVP_CM", "#txtDescCaudalCVP_CM", datar.idCaudalMedidorT);
                    asignarValorAC("#txtIdAlcanceCVP_CM", "#txtDescAlcanceCVP_CM", datar.idAlcanceMedidorT);
                    asignarValorAC("#txtIdTipoChorroCVP_CM", "#txtDescTipoChorroCVP_CM", datar.idTipoMedidorT);
                    asignarValorAC("#txtIdClaseCVP_CM", "#txtDescClaseCVP_CM", datar.idSensibilidadMedidorT);
                    $("#txtPMACVP_CM").val(datar.pmaMedidor);
                    $("#txtTMACVP_CM").val(datar.tmaMedidor);
                    $("#txtCodigoRegistroCVP_CM").focus();
                }, function (mensaje) {
                    $("#id_msg_CVP_CM").html(mensaje);
                }, function (mensaje) {
                    $("#id_msg_CVP_CM").html(mensaje);
                });
            }, function () {
        adcoui("#btnBuscarCVP_CM", true);
        desbloqueaContenedor(contenedor);
    }, function () {
        adcoui("#btnBuscarCVP_CM", true);
        desbloqueaContenedor(contenedor);
    }, true);

}
function limpiarDatosHeadCVP_CM() {
    $("#idMeCVP_CM").val("");
    $("#numInscripCVP_CM").val("");
    $("#estadoMedidorCVP_CM").val("");
    $("#direccionMedidorCVP_CM").val("");
    $("#numMovimientosCVP_CM").val("");
    $("#numPruebasCVP_CM").val("");
    $("#numUltMovCVP_CM").val("");
    $("#motivoUltMovCVP_CM").val("");
    $("#tipoUltMovCVP_CM").val("");
    $("#proyectoUltMovCVP_CM").val("");
    $("#fecUltMovCVP_CM").val("");
    $("#numMovCVP_CM").val("");
    $("#numPruebaCVP_CM").val("");
    $("#descartadoUltMovCVP_CM").attr("checked", false);
}
function consultaErrorMedidorPruebaContrastacionCVP_CM(codMedidor) {
    ajaxGeneral("consultaERROR.htm", {
        id: codMedidor
    }, function () {},
            function (data) {
                try {
                    data = JSON.parse(data);
                } catch (ex) {
                    $("#id_msg_CVP_CM").html(msjErrorJSONData);
                    return;
                }
                $("#txtP9CVP_CM").val(data[0].txtP9);
                $("#txtT9CVP_CM").val(data[0].txtT9);
                $("#txtM9CVP_CM").val(data[0].txtM9);
            }, function () {}, function () {});
}
function CalcularResultadoCVP_CM() {
    $("#btnCalcResCVP_CM").button("option", "disabled", true);
    $("#msjCalcResCVP_CM").text("");

    if ($("#txtP1CVP_CM").val() !== "" & $("#txtP2CVP_CM").val() !== "" & $("#txtP3CVP_CM").val() !== "" & $("#txtP4CVP_CM").val() !== "" & $("#txtP5CVP_CM").val() !== ""
            & $("#txtT1CVP_CM").val() !== "" & $("#txtT2CVP_CM").val() !== "" & $("#txtT3CVP_CM").val() !== "" & $("#txtT4CVP_CM").val() !== "" & $("#txtT5CVP_CM").val() !== ""
            & $("#txtM1CVP_CM").val() !== "" & $("#txtM2CVP_CM").val() !== "" & $("#txtM3CVP_CM").val() !== "" & $("#txtM4CVP_CM").val() !== "" & $("#txtM5CVP_CM").val() !== ""
            & $("#txtM6CVP_CM").val() !== "") {
        $("#txtP6CVP_CM").val($("#txtT5CVP_CM").val());
        var idNorma = $("#txtIdNormaCaudalContrastacionCVP_CM").val();
        if (idNorma === NORMACAUDALCONTRASTACION.NORMA_005_3_1996) {
            $("#txtT6CVP_CM").val($("#txtM5CVP_CM").val());
        } else {
            if ($.trim($("#txtT6CVP_CM").val()).length === 0) {
                $("#msjCalcResCVP_CM").html("<span class='lbFracaso'>INGRESE LECTURA FINAL AL QTRANSICI&Oacute;N</span>");
                $("#btnCalcResCVP_CM").button("option", "disabled", false);
                return;
            }
        }
        ajaxGeneral("calcularPrueba.htm", {
            txtP4: $("#txtP4CVP_CM").val(),
            txtP5: $("#txtP5CVP_CM").val(),
            txtP6: $("#txtP6CVP_CM").val(),
            txtP7: $("#txtP7CVP_CM").val(),
            txtP8: $("#txtP8CVP_CM").val(),
            txtP9: $("#txtP9CVP_CM").val(),
            txtT4: $("#txtT4CVP_CM").val(),
            txtT5: $("#txtT5CVP_CM").val(),
            txtT6: $("#txtT6CVP_CM").val(),
            txtT7: $("#txtT7CVP_CM").val(),
            txtT8: $("#txtT8CVP_CM").val(),
            txtT9: $("#txtT9CVP_CM").val(),
            txtM4: $("#txtM4CVP_CM").val(),
            txtM5: $("#txtM5CVP_CM").val(),
            txtM6: $("#txtM6CVP_CM").val(),
            txtM7: $("#txtM7CVP_CM").val(),
            txtM8: $("#txtM8CVP_CM").val(),
            txtM9: $("#txtM9CVP_CM").val()
        }, function () {}, function (data)
        {
            $("#msjCalcResCVP_CM").text("Calculando...");
            try {
                data = JSON.parse(data);
            } catch (ex) {
                $("#msjCalcResCVP_CM").html(msjErrorJSONData);
                return;
            }
            $("#txtP7CVP_CM").val(data.txtP7);
            $("#txtP8CVP_CM").val(data.txtP8);
            $("#txtT7CVP_CM").val(data.txtT7);
            $("#txtT8CVP_CM").val(data.txtT8);
            $("#txtM7CVP_CM").val(data.txtM7);
            $("#txtM8CVP_CM").val(data.txtM8);
            asignarValorAC("#txtIdResultadoCVP_CM", "#txtDescResultadoCVP_CM", data.cmbResultado);
            $("#txtIdLugarCtratcCVP_CM").focus();
        },
                function () {},
                function ()
                {
                    $("#btnCalcResCVP_CM").button("option", "disabled", false);
                    $("#msjCalcResCVP_CM").text("");
                    $("#btnCalcResCVP_CM").blur();
                }
        );
    } else {
        $("#msjCalcResCVP_CM").html("<span class='lbFracaso'>Faltan Datos para el C\u00E1lculo</span>");
        $("#btnCalcResCVP_CM").button("option", "disabled", false);
    }
    saltoSiguiente("#txtHoraFinCVP_CM", "#txtIdNormaCaudalContrastacionCVP_CM");
}
function evaluarPruebaContrastacionCVP_CM() {
    if ($("#txtP1CVP_CM").val() !== "" & $("#txtP2CVP_CM").val() !== "" & $("#txtP3CVP_CM").val() !== "" & $("#txtP4CVP_CM").val() !== "" & $("#txtP5CVP_CM").val() !== ""
            & $("#txtT1CVP_CM").val() !== "" & $("#txtT2CVP_CM").val() !== "" & $("#txtT3CVP_CM").val() !== "" & $("#txtT4CVP_CM").val() !== "" & $("#txtT5CVP_CM").val() !== ""
            & $("#txtM1CVP_CM").val() !== "" & $("#txtM2CVP_CM").val() !== "" & $("#txtM3CVP_CM").val() !== "" & $("#txtM4CVP_CM").val() !== "" & $("#txtM5CVP_CM").val() !== ""
            & $("#txtM6CVP_CM").val() !== "" & $("#txtP6CVP_CM").val() !== "" & $("#txtP7CVP_CM").val() !== "" & $("#txtP8CVP_CM").val() !== "" & $("#txtT6CVP_CM").val() !== ""
            & $("#txtT7CVP_CM").val() !== "" & $("#txtT8CVP_CM").val() !== "" & $("#txtM7CVP_CM").val() !== "" & $("#txtM8CVP_CM").val() !== "") {
        var prueba = [
            {
                id: "#txtHoraInicioCVP_CM",
                descripcion: "HORA_INICIO"
            },
            {
                id: "#txtHoraFinCVP_CM",
                descripcion: "HORA_FIN"
            },
            {
                id: "#txtVolInicioCVP_CM",
                descripcion: "VOL_INICIO"
            },
            {
                id: "#txtVolFinCVP_CM",
                descripcion: "VOL_FIN"
            },
            {
                id: "#txtIdOperadorCVP_CM",
                descripcion: "OPERADOR"
            },
            {
                id: "#txtFechaCVP_CM",
                descripcion: "FECHA_PRUEBA"
            }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if ($.trim(mensaje).length === 0) {
            $("#dialog-GnrPruebaContr_GCVP_CM").dialog('open');
        } else {
            $('html,body').animate({
                scrollTop: '0px'
            }, 200);
            $("#id_msg_CVP_CM").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        }
    } else {
        $('html,body').animate({
            scrollTop: '0px'
        }, 200);
        $("#id_msg_CVP_CM").html("<span class='lbFracaso'>CAMPOS FALTANTES PARA EL CALCULO DE LA PRUEBA</span>");
    }
}
function guardarPruebaContrastacionCVP_CM() {
    var dataPost = {
        idMed: $("#idMeCVP_CM").val(),
        numInscripPC: var_numInscripCVP_CM,
        numPrueba: $("#numPruebaCVP_CM").val(),
        numMovMed: $("#numMovCVP_CM").val(),
        txtFecha: $("#txtFechaCVP_CM").val(),
        txtHoraInicio: $("#txtHoraInicioCVP_CM").val(),
        txtHoraFin: $("#txtHoraFinCVP_CM").val(),
        txtVolInicio: $("#txtVolInicioCVP_CM").val(),
        txtVolFin: $("#txtVolFinCVP_CM").val(),
        txtOperador: $.trim($("#txtIdOperadorCVP_CM").val()),
        chkSegundaPrueba: $("#chkSegundaPruebaCVP_CM").is(":checked") ? true : false,
        txtP1: $("#txtP1CVP_CM").val(),
        txtP2: $("#txtP2CVP_CM").val(),
        txtP3: $("#txtP3CVP_CM").val(),
        txtP4: $("#txtP4CVP_CM").val(),
        txtP5: $("#txtP5CVP_CM").val(),
        txtP6: $("#txtP6CVP_CM").val(),
        txtP7: $("#txtP7CVP_CM").val(),
        txtP8: $("#txtP8CVP_CM").val(),
        txtP9: $("#txtP9CVP_CM").val(),
        txtT1: $("#txtT1CVP_CM").val(),
        txtT2: $("#txtT2CVP_CM").val(),
        txtT3: $("#txtT3CVP_CM").val(),
        txtT4: $("#txtT4CVP_CM").val(),
        txtT5: $("#txtT5CVP_CM").val(),
        txtT6: $("#txtT6CVP_CM").val(),
        txtT7: $("#txtT7CVP_CM").val(),
        txtT8: $("#txtT8CVP_CM").val(),
        txtT9: $("#txtT9CVP_CM").val(),
        txtM1: $("#txtM1CVP_CM").val(),
        txtM2: $("#txtM2CVP_CM").val(),
        txtM3: $("#txtM3CVP_CM").val(),
        txtM4: $("#txtM4CVP_CM").val(),
        txtM5: $("#txtM5CVP_CM").val(),
        txtM6: $("#txtM6CVP_CM").val(),
        txtM7: $("#txtM7CVP_CM").val(),
        txtM8: $("#txtM8CVP_CM").val(),
        txtM9: $("#txtM9CVP_CM").val(),
        cmbResultado: $("#txtIdResultadoCVP_CM").val(),
        cmbLugarCtratc: $("#txtIdLugarCtratcCVP_CM").val(),
        cmbMapre: $("#txtIdMapreCVP_CM").val(),
        cmbMacro: $("#txtIdMacroCVP_CM").val(),
        chkManipulado: $("#chkManipuladoCVP_CM").is(":checked") ? true : false,
        txtObs: $("#txtObsCVP_CM").val(),
        descartarMedidor: paraDescartarCVP_CM()
    };
    ajaxGeneral("guardarPrueba.htm", dataPost,
            function () {
                $("#btnGuardarCVP_CM").button("option", "disabled", true);
            },
            function (data) {
                ejecutarSuccessDefault(data,
                        function (mensaje, data) {
                            $("#id_msg_CVP_CM").html(mensaje);
                            $("#btnImprimirCVP_CM").button("option", "disabled", false);
                            $("#numPruebaCVP_CM").val(data);
                            gotoHead();
                        },
                        function (mensaje) {
                            $("#id_msg_CVP_CM").html(mensaje);
                            $("#btnGuardarCVP_CM").button("option", "disabled", false);
                            $("#btnImprimirCVP_CM").button("option", "disabled", true);
                        },
                        function (mensaje) {
                            $("#id_msg_CVP_CM").html(mensaje);
                            $("#btnGuardarCVP_CM").button("option", "disabled", false);
                            $("#btnImprimirCVP_CM").button("option", "disabled", true);
                        });
            },
            function () {

            }, function () {

    });
}
function paraDescartarCVP_CM() {
    var paraDescartar = false;
    if ($("#txtIdResultadoCVP_CM").val() !== TIPORESULTADOPRUEBACONTRASTACION.APROBADO && ($("#txtIdMapreCVP_CM").val() === TIPOMAPRE.PARACAMBIOKIT || $("#txtIdMapreCVP_CM").val() === TIPOMAPRE.DESCARTADOPORDESGASTE)) {
        paraDescartar = true;
    }
    return paraDescartar;
}
function generarActaContrastacionReporteCVP_CM() {
    $.download('ReporteContrast.htm', 'filename=reporte&format=pdf&numPruebaC=' + $("#numPruebaCVP_CM").val(), "btnImprimirCVP_CM", "id_msg_CVP_CM", "GENERANDO REPORTE...", "REPORTE GENERADO CORRECTAMENTE");
}