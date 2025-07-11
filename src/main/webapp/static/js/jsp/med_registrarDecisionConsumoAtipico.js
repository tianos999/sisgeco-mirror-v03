function inicializar_med_registrarDecisionConsumoAtipico(listas) {
    crearComponentesRDCA_Med(listas);
    asignarEventosRDCA_Med();
    iniciarRDCA_Med();
    buscaEscogeSuministro({
        input: '#txtNumInscripcionRDCA_Med',
        next: '#txtIdMesRDCA_Med'
    });
}

function iniciarRDCA_Med() {
    adcoui("#btnRegistrarRDCA_Med", false);
    adcoui("#btnImprimirRDCA_Med", false);
    adcoui("#btnConsultarRDCA_Med", true);
    setMensaje("#mensajeRDCA_Med", "INGRESE SUMINISTRO Y PER\xCDODO DE CONSUMO AT\xCDPICO", 1);
    gotoHead();
    $("#txtNumInscripcionRDCA_Med").focus();
}

function crearComponentesRDCA_Med(listas) {
    $("#btnConsultarRDCA_Med").button();
    estilizaBoton("#btnConsultarRDCA_Med", BTN.BUSCAR);
    $("#btnRecargarRDCA_Med").button();
    estilizaBoton("#btnRecargarRDCA_Med", BTN.ACTUALIZAR_RECARGAR);
    $("#btnRegistrarRDCA_Med").button();
    estilizaBoton("#btnRegistrarRDCA_Med", BTN.GUARDAR);
    $("#btnImprimirRDCA_Med").button();
    estilizaBoton("#btnImprimirRDCA_Med", BTN.DESCARGAR_ARCHIVO);
    cargaDataAutoComp(listas.listaMes, "#txtIdMesRDCA_Med", "#hddDescMesRDCA_Med", "#txtIdAnioRDCA_Med", null, null, "20002");
    cargaDataAutoComp(listas.listaAnio, "#txtIdAnioRDCA_Med", "#hddDescAnioRDCA_Med", "#btnConsultarRDCA_Med", null, null, "20001");
    cargaDataAutoComp(listas.listaTipoConsumo, "#txtIdModalidadFacturacionRDCA_Med", "#txtDescModalidadFacturacionRDCA_Med", "#txtVolumenFacturadoRDCA_Med",
            function (idElegido) {
                if (idElegido == '1') {
                    $("#txtVolumenFacturadoRDCA_Med").val($("#txtVolumenDifLecturasRDCA_Med").val());
                    adco("#txtVolumenFacturadoRDCA_Med", !($("#txtVolumenFacturadoRDCA_Med").val() > 0));
                } else if (idElegido == '2') {
                    $("#txtVolumenFacturadoRDCA_Med").val($("#txtVolumenPromConsumosRDCA_Med").val());
                    adco("#txtVolumenFacturadoRDCA_Med", !($("#txtVolumenFacturadoRDCA_Med").val() > 0));
                } else {
                    $("#txtVolumenFacturadoRDCA_Med").val("");
                    $("#txtIdModalidadFacturacionRDCA_Med").val("");
                    $("#txtIdModalidadFacturacionRDCA_Med").val("");
                }
            }, null, "4007");
    $('#tabsInspeccionConsumoRDCA_Med').tabs({
        //disabled: [1, 2, 3]
    });

    crearDialogMensajeConfirmacion("#dialog-nuevoRDCA_Med", null, function () {
        $("#dialog-nuevoRDCA_Med").dialog("close");
        recargarRegistrarInspeccionRDCA_Med();
        $("#txtNumInscripcionRDCA_Med").focus();
    }, null, "&#191; DESEA LIMPIAR EL FORMULARIO\x3F");

    crearDialogMensajeConfirmacion("#dialog-registrarRDCA_Med", null, function () {
        guardarDecisionConsumoAtipicoRDCA_Med();
    }, null, "\xBFEST\xC1 SEGURO DE GUARDAR DECISI\xD3N DE CONSUMO AT\xCDPICO\x3F");

}

function recargarRegistrarInspeccionRDCA_Med() {
    cargaDinamicoComercial($("#idFlujoRDCA_Med").val(), "recargar", "#divPadreRDCA_Med", {idArea: $("#hddIdAreaRDCA_Med").val()});
}

function asignarEventosRDCA_Med() {
    saltoSiguiente("#txtNumInscripcionRDCA_Med", "#txtIdMesRDCA_Med", 'num');
    saltoSiguiente("#txtIdMesRDCA_Med", "#txtIdAnioRDCA_Med", 'num');
    saltoSiguiente("#txtVolumenFacturadoRDCA_Med", "#txtObservacionesRDCA_Med");
    saltoSiguiente("#txtObservacionesRDCA_Med", "#btnRegistrarRDCA_Med");

    $("#btnRecargarRDCA_Med").click(function () {
        $("#dialog-nuevoRDCA_Med").dialog("open");
    });
    $("#btnConsultarRDCA_Med").click(function () {
        buscarConsumoAtipicoSuministroRDCA_Med();
    });
    $("#btnRegistrarRDCA_Med").click(function () {
        if (!hayCamposObligatoriosVaciosRDCA_Med()) {
            $("#dialog-registrarRDCA_Med").dialog("open");
        }
    });

    $("#btnImprimirRDCA_Med").click(function () {
        //Desde la impresion de reporte se consultara los parametros
        var numInscripcion = $("#lblSuministroRDCA_Med").html();
        var mes = $("#hddIdMesConsumoAtipicoRDCA_Med").html();
        var anio = $("#hddIdAnioConsumoAtipicoRDCA_Med").html();

        $.download('imprimirInformeConsumoAtipico.htm', 'filename=reporte&format=pdf&numInscripcion=' + numInscripcion + '&mes=' + mes + '&anio=' + anio + '&tipoInforme=1&area=4', "btnImprimirRDCA_Med", "mensajeRDCA_Med", "IMPRIMIENDO INFORME OPERACIONAL DE CONSUMO ATIPICO",
                "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
    });
    
    $("#chkModificarOrigenRDCA_Med").change(function () {
        var chk = valch("#chkModificarOrigenRDCA_Med");
        adco("#txtIdModalidadFacturacionRDCA_Med", chk);
        if (chk == true)
            $("#txtIdModalidadFacturacionRDCA_Med").focus();
        else {
            asignarValorAC("#txtIdModalidadFacturacionRDCA_Med", "#txtDescModalidadFacturacionRDCA_Med", $("#txtIdModalidadFacturacionCalculadaRDCA_Med").val());
            $("#txtVolumenFacturadoRDCA_Med").val($("#txtVolumenCalculadoRDCA_Med").val());
        }
    });

}

function limpiarDatosDecisionRDCA_Med() {
    $(".clDecCA_RDCAMed").val("");
    $(".clDecCA_RDCAMed").html("");
}

function hayCamposObligatoriosVaciosRDCA_Med() {
    setMensaje("#mensajeRDCA_Med", "", MSG.INFO2);
    var componentes = [
        {
            id: "#txtIdModalidadFacturacionRDCA_Med",
            descripcion: "MODALIDAD_FACTURACI\xD3N"
        }, {
            id: "#txtVolumenFacturadoRDCA_Med",
            descripcion: "VOLUMEN_A_FACTURAR"
        }];
    var mensaje = evaluarCamposVacios(componentes);
    if (isNotVacio(mensaje)) {
        setMensaje("#mensajeRDCA_Med", "CAMPOS FALTANTES " + mensaje, MSG.FRACASO);
        return true;
    }
    return false;
}

function buscarConsumoAtipicoSuministroRDCA_Med() {
    var numInscripcion = $("#txtNumInscripcionRDCA_Med").val();
    var mes = $("#txtIdMesRDCA_Med").val();
    var anio = $("#txtIdAnioRDCA_Med").val();
    var eval = evaluarCamposVacios([
        {
            id: "#txtNumInscripcionRDCA_Med",
            descripcion: "N&Uacute;MERO_DE_INSCRIPCI&Oacute;N"
        }, {
            id: "#txtIdMesRDCA_Med",
            descripcion: "MES"
        }, {
            id: "#txtIdAnioRDCA_Med",
            descripcion: "A\xD1O"
        }
    ]);

    if (eval.length != 0) {
        setMensaje("#mensajeRDCA_Med", "FALTAN CAMPOS: " + eval, 3);
        return;
    }

    busquedaConsumoAtipicoSuministroRDCA_Med(numInscripcion, mes, anio);
}

function busquedaConsumoAtipicoSuministroRDCA_Med(numInscripcion, mes, anio) {
    var dataPost = {
        numInscripcion: numInscripcion,
        mes: mes,
        anio: anio,
        idAreaResponsableT: $("#hddIdAreaRDCA_Med").val(),
        idTipoInformeT: '1'
    };
    var exito = false;
    ajaxGeneral("buscarDataConsumoAtipicoDecision.htm", dataPost, function () {
        limpiarDatosDecisionRDCA_Med();
        adcoui("#btnConsultarRDCA_Med", false);
        adcoui("#btnRegistrarRDCA_Med", false);
        adcoui("#btnImprimirRDCA_Med", false);
        adco("#txtVolumenFacturadoRDCA_Med", false);
        mdch("#chkModificarOrigenRDCA_Med", false);
        mdch("#chkProcedimientoValidoRDCA_Med", false);
        mdch("#chkVerificacionLecturaRDCA_Med", false);
        mdch("#chkNotificacionInspeccionInternaExterna_Med", false);
        mdch("#chkAvisoNotificacionSegundaVisitaRDCA_Med", false);
        mdch("#chkActaInspeccionInternaExternaRDCA_Med", false);
        mdch("#chkNotificacionReparacionFugasNoVisiblesRDCA_Med", false);
        mdch("#chkActaInspeccionFugasNoVisiblesRDCA_Med", false);
        adco("#txtIdModalidadFacturacionRDCA_Med", false);
        setMensaje("#mensajeRDCA_Med", "BUSCANDO CONSUMO AT\xCDPICO DE SUMINISTRO " + numInscripcion + " EN " + $("#hddDescMesRDCA_Med").val() + " " + anio + "...", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            exito = true;
            var dat = JSON.parse(data);
            setMensaje("#mensajeRDCA_Med", mensaje, 2);
            llenarDatosConsumosAtipicoRDCA_Med(dat);
        }, function (mensaje) {
            setMensaje("#mensajeRDCA_Med", mensaje, 3);
        }, function (mensaje) {
            setMensaje("#mensajeRDCA_Med", mensaje, 4);
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeRDCA_Med", errorThrow, 4);
    }, function () {
        adcoui("#btnConsultarRDCA_Med", true);
        adcoui("#btnRegistrarRDCA_Med", exito);
        $("#txtObservacionesRDCA_Med").attr("disabled", !exito);
    });
}

function llenarDatosConsumosAtipicoRDCA_Med(datos) {
    $("#lblSuministroRDCA_Med").html($("#txtNumInscripcionRDCA_Med").val());
    $("#lblMesAnioRDCA_Med").html(datos.descPeriodoMes + " " + datos.idPeriodoAnio);
    $("#hddIdMesConsumoAtipicoRDCA_Med").html(datos.idPeriodoMes);
    $("#hddIdAnioConsumoAtipicoRDCA_Med").html(datos.idPeriodoAnio);
    $("#lblDniCeRDCA_Med").html(datos.numeroDocumento);
    $("#lblNombreUsuarioRDCA_Med").html(datos.nombreUsuario);
    $("#lblDireccionRDCA_Med").html(datos.direccion);
    $("#lblFechaDeterminacionRDCA_Med").html(datos.fechaDeterminacionConsumoAtipico);
    $("#lblFechaVerificacionRDCA_Med").html(datos.fechaVerificacionConsumoAtipico);
    $("#hddIdTipoDocumentoRDCA_Med").html(datos.idTipoDocumentoT);
    $("#hddDescTipoDocumentoRDCA_Med").html(datos.tipoDocumento);
    $("#lblFechaNotificacionRDCA_Med").html(datos.fechaNotificacionInspeccion);
    $("#lblFechaInspInternaRDCA_Med").html(datos.fechaInspeccionInterna);
    $("#lblFechaInspExternaRDCA_Med").html(datos.fechaInspeccionExterna);
    $("#lblFechaNotificacionReparacionRDCA_Med").html(datos.fechaNotificacionInspeccionReparacion);
    $("#lblFechaInspInternaReparacionRDCA_Med").html(datos.fechaInspeccionInternaReparacion);
    $("#lblFechaInspExternaReparacionRDCA_Med").html(datos.fechaInspeccionExternaReparacion);
    asignarValorAC("#txtIdModalidadFacturacionRDCA_Med", "#txtDescModalidadFacturacionRDCA_Med", datos.idModalidadFacturacionDecision);
    $("#txtVolumenFacturadoRDCA_Med").val(datos.volumenFacturadoDecision > 0 ? datos.volumenFacturadoDecision : '');
    adco("#txtVolumenFacturadoRDCA_Med", (datos.volumenFacturadoDecision == 0));
    $("#txtVolumenCalculadoRDCA_Med").val(datos.volumenFacturadoDecision);
    $("#txtIdModalidadFacturacionCalculadaRDCA_Med").val(datos.idModalidadFacturacionDecision);
    $("#txtVolumenDifLecturasRDCA_Med").val(datos.diferenciaLecturas);
    $("#txtVolumenPromConsumosRDCA_Med").val(datos.promedioValido);
    $("#hddFlagTieneDecisionPromedioRDCA_Med").val(datos.flagTieneDecisionPromedio);
    $("#hddIdTipoDecisionCalculadaRDCA_Med").val(datos.idTipoDecisionCalculada);
    /*
     if (datos.idCorrNotificacionInspeccion > 0) {
     if (datos.idCorrInspeccionInterna > 0) {//ya se registro inspeccion
     if (datos.flagFugasNoVisiblesInterna) {
     if (datos.idCorrNotificacionInspeccionReparacion > 0) {
     //Ya Registro Notificacion
     if (datos.idCorrInspeccionInternaReparacion > 0) {
     setMensaje("#mensajeRDCA_Med", "YA SE REGISTR\xD3 NOTIFICACI\xD3N DE REPARACI\xD3N DE FUGAS", MSG.FRACASO);
     } else {
     asignarValorAC("#txtIdTipoInspeccionRDCA_Med", "#txtDescTipoInspeccionRDCA_Med", 2);
     $("#txtFechaInsIntRICAI_Med").datepicker("option", "minDate", datos.fechaNotificacionInspeccionReparacion);
     $("#txtFechaInsExtRICAI_Med").datepicker("option", "minDate", datos.fechaNotificacionInspeccionReparacion);
     }
     } else {
     //Mensaje debe registrar notificacion
     setMensaje("#mensajeRDCA_Med", "SE HA REGISTRADO NOTIFICACI\xD3N DE INSPECCI\xD3N INTERNA Y EXTERNA, SI DESEA REGISTRAR INSPECCI\xD3N DE REPARACI\xD3N DE FUGAS DEBE REGISTRAR NOTIFICACI\xD3N DE REPARACI\xD3N DE FUGAS", MSG.FRACASO);
     asignarValorAC("#txtIdTipoInspeccionRDCA_Med", "#txtDescTipoInspeccionRDCA_Med", '');
     adco("#txtIdTipoInspeccionRDCA_Med", false);
     }
     } else {
     setMensaje("#mensajeRDCA_Med", "YA SE REGISTR\xD3 INSPECCI\xD3N INTERNA Y EXTERNA", MSG.FRACASO);
     asignarValorAC("#txtIdTipoInspeccionRDCA_Med", "#txtDescTipoInspeccionRDCA_Med", '');
     adco("#txtIdTipoInspeccionRDCA_Med", false);
     }
     } else {
     asignarValorAC("#txtIdTipoInspeccionRDCA_Med", "#txtDescTipoInspeccionRDCA_Med", 1);
     }
     } else {
     //Mensaje debe registrar notificacion
     setMensaje("#mensajeRDCA_Med", "DEBE REGISTRAR NOTIFICACI\xD3N DE INSPECCI\xD3N INTERNA Y EXTERNA", MSG.FRACASO);
     asignarValorAC("#txtIdTipoInspeccionRDCA_Med", "#txtDescTipoInspeccionRDCA_Med", '');
     adco("#txtIdTipoInspeccionRDCA_Med", false);
     }*/

}

function guardarDecisionConsumoAtipicoRDCA_Med() {
    var exito = false;
    var dataPost = {
        numInscripcion: $("#lblSuministroRDCA_Med").html(),
        mes: $("#hddIdMesConsumoAtipicoRDCA_Med").html(),
        anio: $("#hddIdAnioConsumoAtipicoRDCA_Med").html(),
        idAreaResponsableT: $("#hddIdAreaRDCA_Med").val(),
        idTipoInformeT: '1',
        idModalidadFacturacion: $("#txtIdModalidadFacturacionRDCA_Med").val(),
        volumenFacturado: $("#txtVolumenFacturadoRDCA_Med").val(),
        flagTieneDecisionPromedio: $("#hddFlagTieneDecisionPromedioRDCA_Med").val(),
        idTipoDecisionCalculada: $("#hddIdTipoDecisionCalculadaRDCA_Med").val(),
        observaciones: ($("#txtObservacionesRDCA_Med").val().toUpperCase()),
        idModalidadFaturacionCalculada: ($("#txtIdModalidadFacturacionCalculadaRDCA_Med").val()),
        promedioConsumosMostrado: ($("#txtVolumenPromConsumosRDCA_Med").val()),
        diferenciaLecturasMostrado: ($("#txtVolumenDifLecturasRDCA_Med").val()),
        flagModificarModalidad: (valch("#chkModificarOrigenRDCA_Med") && $("#txtIdModalidadFacturacionCalculadaRDCA_Med").val() != $("#txtIdModalidadFacturacionRDCA_Med").val() && $("#txtVolumenFacturadoRDCA_Med").val() != $("#txtVolumenCalculadoRDCA_Med").val()),
        flagProcedimientoValido: valch("#chkProcedimientoValidoRDCA_Med"),
        flagVerificacionLectura: valch("#chkVerificacionLecturaRDCA_Med"),
        flagNotificacionInspeccionInternaExterna: valch("#chkNotificacionInspeccionInternaExterna_Med"),
        flagAvisoNotificacionSegundaVisita: valch("#chkAvisoNotificacionSegundaVisitaRDCA_Med"),
        flagActaInspeccionInternaExterna: valch("#chkActaInspeccionInternaExternaRDCA_Med"),
        flagNotificacionReparacionFugasNoVisibles: valch("#chkNotificacionReparacionFugasNoVisiblesRDCA_Med"),
        flagActaInspeccionFugasNoVisibles: valch("#chkActaInspeccionFugasNoVisiblesRDCA_Med")
    };
    console.log(dataPost);
    ajaxGeneral("guardarDecisionConsumoAtipico.htm", dataPost,
            function () {
                setMensaje("#mensajeRDCA_Med", "GUARDANDO DECISI\xD3N DE CONSUMO AT\xCDPICO, ESPERE POR FAVOR...", MSG.INFO);
                adcoui("#btnRegistrarRDCA_Med", false);
                adcoui("#btnRecargarRDCA_Med", false);
                bloqueaContenedor($("#divPadreRDCA_Med"));
                $("#txtHIdCorrInformeRDCA_Med").val("");
            }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    var datar = JSON.parse(data);
                    setMensaje("#mensajeRDCA_Med", mensaje, MSG.INFO2);
                    $("#txtHIdCorrInformeRDCA_Med").val(datar);
                    exito = true;
                }, function (mensaje) {
            setMensaje("#mensajeRDCA_Med", mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensajeRDCA_Med", mensaje, MSG.EXCEPTION);
        });
    }, function () {
        desbloqueaContenedor($("#divPadreRDCA_Med"));
    }, function () {
        adcoui("#btnRegistrarRDCA_Med", !exito);
        adcoui("#btnRecargarRDCA_Med", true);
        adcoui("#btnImprimirRDCA_Med", exito);
        desbloqueaContenedor($("#divPadreRDCA_Med"));
    });
}
