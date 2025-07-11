function inicializar_med_registrarInspeccionConsumoAtipico(listas) {
    crearComponentesRIIECA_Med(listas);
    asignarEventosRIIECA_Med();
    iniciarRIIECA_Med();
    buscaEscogeSuministro({
        input: '#txtNumInscripcionRIIECA_Med',
        next: '#txtIdMesRIIECA_Med'
    });

}

function iniciarRIIECA_Med() {
    adcoui("#btnRegistrarRIIECA_Med", false);
    adcoui("#btnImprimirRIIECA_Med", false);
    adcoui("#btnConsultarRIIECA_Med", true);
    setMensaje("#mensajeRIIECA_Med", "INGRESE OBSERVACIONES Y FECHA DE VERIFICACI\xD3N DE CONSUMO AT\xCDPICO", 1);
    gotoHead();
    $("#txtNumInscripcionRIIECA_Med").focus();
    seRealizoInspeccionInternaRIIECA_Med(false);
    seRealizoInspeccionExternaRIIECA_Med(false);
    $(".fugaCajaExtRICAI_Med").hide();
}

function crearComponentesRIIECA_Med(listas) {
    $("#btnConsultarRIIECA_Med").button();
    estilizaBoton("#btnConsultarRIIECA_Med", BTN.BUSCAR);
    $("#btnRecargarRIIECA_Med").button();
    estilizaBoton("#btnRecargarRIIECA_Med", BTN.ACTUALIZAR_RECARGAR);
    $("#btnRegistrarRIIECA_Med").button();
    estilizaBoton("#btnRegistrarRIIECA_Med", BTN.GUARDAR);
    $("#btnImprimirRIIECA_Med").button();
    estilizaBoton("#btnImprimirRIIECA_Med", BTN.DESCARGAR_ARCHIVO);
    cargaDataAutoComp(listas.listaMes, "#txtIdMesRIIECA_Med", "#hddDescMesRIIECA_Med", "#txtIdAnioRIIECA_Med", null, null, "20002");
    cargaDataAutoComp(listas.listaAnio, "#txtIdAnioRIIECA_Med", "#hddDescAnioRIIECA_Med", "#btnConsultarRIIECA_Med", null, null, "20001");
    cargaDataAutoComp(listas.listaTipoInspeccion, "#txtIdTipoInspeccionRIIECA_Med", "#txtDescTipoInspeccionRIIECA_Med", "#btnRegistrarRIIECA_Med", null, null, "9070");
    $('#tabsInspeccionConsumoRIIECA_Med').tabs({
        //disabled: [1, 2, 3]
    });

    crearDialogMensajeConfirmacion("#dialog-nuevoRIIECA_Med", null, function () {
        $("#dialog-nuevoRIIECA_Med").dialog("close");
        recargarRegistrarInspeccionRIIECA_Med();
        $("#txtNumInscripcionRIIECA_Med").focus();
    }, null, "&#191; DESEA LIMPIAR EL FORMULARIO\x3F");

    crearDialogMensajeConfirmacion("#dialog-registrarRIIECA_Med", null, function () {
        guardarInformeRIIECA_Med();
    }, null, "\xBFEST\xC1 SEGURO DE GUARDAR INSPECCIONES INTERNA Y EXTERNA\x3F");

    for (var i = 1; i <= 4; i++) {
        for (var j = 1; j <= 9; j++) {
            if (j < 9) {
                saltoSiguiente("#txtInstal" + i + j + "RICAI_Med", "#txtInstal" + i + (j + 1) + "RICAI_Med", 'num', '0');
            } else {
                if (i < 4) {
                    saltoSiguiente("#txtInstal" + i + j + "RICAI_Med", "#txtInstal" + (i + 1) + "1RICAI_Med", 'num', '0');
                } else {
                    saltoSiguiente("#txtInstal" + i + j + "RICAI_Med", "#txtObservacionesInternaRICAI_Med", 'num', '0');
                }
            }
        }
    }
    saltoSiguiente("#txtFechaInsIntRICAI_Med", "#txtHoraInicioInsIntRICAI_Med");
    saltoSiguiente("#txtHoraInicioInsIntRICAI_Med", "#txtHoraFinalInsIntRICAI_Med");
    saltoSiguiente("#txtHoraFinalInsIntRICAI_Med", "#txtActaInspIntRICAI_Med");
    saltoSiguiente("#txtActaInspIntRICAI_Med", "#txtInstal11RICAI_Med", 'num');
    saltoSiguiente("#txtInstal49RICAI_Med", "#txtObservacionesInternaRICAI_Med", 'num', '0');
    saltoSiguiente("#txtObservacionesInternaRICAI_Med", "#tabsInspeccionConsumoRIIECA_Med", null, null,
            function () {
                $('#tabsInspeccionConsumoRIIECA_Med').tabs('select', 1);
                setTimeout(function () {
                    $("#txtFechaInsExtRICAI_Med").focus();
                }, 500);
            });

    saltoSiguiente("#txtFechaInsExtRICAI_Med", "#txtHoraInicioInsExtRICAI_Med");
    saltoSiguiente("#txtHoraInicioInsExtRICAI_Med", "#txtHoraFinalInsExtRICAI_Med");
    saltoSiguiente("#txtHoraFinalInsExtRICAI_Med", "#txtActaInspExtRICAI_Med");
    saltoSiguiente("#txtActaInspExtRICAI_Med", "#txtObservacionesExternaRICAI_Med", 'num');
    saltoSiguiente("#txtObservacionesExternaRICAI_Med", "#btnRegistrarRIIECA_Med");
    saltoSiguiente("#chkFugasVisiblesInspExtRICAI_Med", "#chkFugasNoVisiblesInspExtRICAI_Med");
    saltoSiguiente("#chkFugasNoVisiblesInspExtRICAI_Med", "#btnRegistrarRIIECA_Med");

    $("#txtFechaInsIntRICAI_Med").datepicker({
        maxDate: fechaActualRIIECA_Med,
        onSelect: function (dateText, inst) {
            $("#txtHoraInicioInsIntRICAI_Med").focus();
        }
    });
    $("#txtFechaInsExtRICAI_Med").datepicker({
        maxDate: fechaActualRIIECA_Med,
        onSelect: function (dateText, inst) {
            $("#txtHoraInicioInsExtRICAI_Med").focus();
        }
    });

    $("#txtHoraInicioInsExtRICAI_Med").mask("Hn:Nn xy");
    $("#txtHoraFinalInsExtRICAI_Med").mask("Hn:Nn xy");
    $("#txtHoraInicioInsIntRICAI_Med").mask("Hn:Nn xy");
    $("#txtHoraFinalInsIntRICAI_Med").mask("Hn:Nn xy");

    $("#divCausaNoInspeccionInternaRICAI_Med").hide();
    $("#divCausaNoInspeccionExternaRICAI_Med").hide();
}

function calcularTotalesInstalacionesRICAI_Med() {
    var cantFugasVisibles = 0;
    var cantidadFugasNoVisibles = false;
    var nombreCajaFugaCisterna = "txtInstal27RICAI_Med";
    var nombreCajaFugaTanque = "txtInstal28RICAI_Med";
    for (var j = 1; j <= 9; j++) {
        var sumaCol = 0;
        for (var i = 1; i <= 4; i++) {
            var nombreCajaTexto = "txtInstal" + i + j + "RICAI_Med";
            var valorEvaluado = parseInt($("#"+nombreCajaTexto).val());
            var valorNumerico = !isNaN(valorEvaluado) ? valorEvaluado : 0;
            sumaCol += valorNumerico;
            if (i === 2) {//contamos los que tienen fugas
                console.log("valorEvaluado: "+valorEvaluado);
                if(nombreCajaTexto === nombreCajaFugaCisterna || nombreCajaTexto === nombreCajaFugaTanque){
                    cantidadFugasNoVisibles  = cantidadFugasNoVisibles + valorNumerico;
                } else {
                    cantFugasVisibles = cantFugasVisibles + valorNumerico;
                }
            }
        }
        $("#txtInstalTotal" + j + "RICAI_Med").val(sumaCol);
    }
    if (cantFugasVisibles > 0) {
        mdch("#chkFugasVisiblesInspRICAI_Med", true);
        adco("#chkFugasVisiblesInspRICAI_Med", false);
    } else {
        mdch("#chkFugasVisiblesInspRICAI_Med", false);
        adco("#chkFugasVisiblesInspRICAI_Med", true);
    }
    
    if (cantidadFugasNoVisibles > 0) {
        mdch("#chkFugasNoVisiblesInspRICAI_Med", true);
        adco("#chkFugasNoVisiblesInspRICAI_Med", false);
    } else {
        mdch("#chkFugasNoVisiblesInspRICAI_Med", false);
        adco("#chkFugasNoVisiblesInspRICAI_Med", true);
    }
}

function recargarRegistrarInspeccionRIIECA_Med() {
    cargaDinamicoComercial($("#idFlujoRIIECA_Med").val(), "recargar", "#divPadreRIIECA_Med", {idArea: $("#hddIdAreaRIIECA_Med").val()});
}

function asignarEventosRIIECA_Med() {
    saltoSiguiente("#txtNumInscripcionRIIECA_Med", "#txtIdMesRIIECA_Med", 'num');
    saltoSiguiente("#txtIdMesRIIECA_Med", "#txtIdAnioRIIECA_Med", 'num');
    saltoSiguiente("#txtObservacionesRIIECA_Med", "#txtFechaVerificacionCA_RIIECA_Med");
    saltoSiguiente("#txtFechaVerificacionCA_RIIECA_Med", "#txtIdTipoConclusionCA_RIIECA_Med");
    saltoSiguiente("#txtIdTipoConclusionCA_RIIECA_Med", "#btnRegistrarRIIECA_Med");

    $("#btnRecargarRIIECA_Med").click(function () {
        $("#dialog-nuevoRIIECA_Med").dialog("open");
    });
    $("#btnConsultarRIIECA_Med").click(function () {
        buscarConsumoAtipicoSuministroRIIECA_Med();
    });
    $("#btnRegistrarRIIECA_Med").click(function () {
        if (!hayCamposObligatoriosVaciosRIIECA_Med()) {
            $("#dialog-registrarRIIECA_Med").dialog("open");
        }
    });

    $("#btnImprimirRIIECA_Med").click(function () {
        //Desde la impresion de reporte se consultara los parametros
        var numInscripcion = $("#lblSuministroRIIECA_Med").html();
        var mes = $("#hddIdMesConsumoAtipicoRIIECA_Med").html();
        var anio = $("#hddIdAnioConsumoAtipicoRIIECA_Med").html();

        $.download('imprimirInformeConsumoAtipico.htm', 'filename=reporte&format=pdf&numInscripcion=' + numInscripcion + '&mes=' + mes + '&anio=' + anio + '&tipoInforme=1&area=4', "btnImprimirRIIECA_Med", "mensajeRIIECA_Med", "GENERANDO REPORTE INFORME OPERACIONAL DE CONSUMO ATIPICO",
                "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
    });

    $("#chkFlagInsIntRICAI_Med").change(function () {
        seRealizoInspeccionInternaRIIECA_Med(valch("#chkFlagInsIntRICAI_Med"));
        if (valch("#chkFlagInsIntRICAI_Med")) {
            adco("#chkFugasVisiblesInspRICAI_Med", true);
            adco("#chkFugasNoVisiblesInspRICAI_Med", true);
            $("#divCausaNoInspeccionInternaRICAI_Med").hide();
        } else {
            limpiarComponentesInspeccionInternaRIIECA_Med();
            $("#divCausaNoInspeccionInternaRICAI_Med").show();
        }
    });

    $("#chkFlagInsExtRICAI_Med").change(function () {
        seRealizoInspeccionExternaRIIECA_Med(valch("#chkFlagInsExtRICAI_Med"));
        if (valch("#chkFlagInsExtRICAI_Med")) {
            adco("#chkFugasVisiblesInspRICAI_Med", true);
            adco("#chkFugasNoVisiblesInspRICAI_Med", true);
            $("#divCausaNoInspeccionExternaRICAI_Med").hide();
        } else {
            limpiarComponentesInspeccionExternaRIIECA_Med();
            $("#divCausaNoInspeccionExternaRICAI_Med").show();
            $(".fugaCajaExtRICAI_Med").hide();
        }
    });

    $("#chkMismaHoraInspInstRICAI_Med").change(function () {
        if (valch("#chkMismaHoraInspInstRICAI_Med")) {
            $("#txtFechaInsExtRICAI_Med").val($("#txtFechaInsIntRICAI_Med").val());
            $("#txtHoraInicioInsExtRICAI_Med").val($("#txtHoraInicioInsIntRICAI_Med").val());
            $("#txtHoraFinalInsExtRICAI_Med").val($("#txtHoraFinalInsIntRICAI_Med").val());
        } else {
            $("#txtFechaInsExtRICAI_Med").val("");
            $("#txtHoraInicioInsExtRICAI_Med").val("");
            $("#txtHoraFinalInsExtRICAI_Med").val("");
        }
    });
    
    $("#chkFugaEnCajaRICAI_Med").change(function () {
        if (valch("#chkFugaEnCajaRICAI_Med")) {
            $(".fugaCajaExtRICAI_Med").show();
        } else {
            $(".fugaCajaExtRICAI_Med").hide();
        }
    });

}

function limpiarDatosInspeccionRIIECA_Med() {
    $(".clInsCA_RICAMed").val("");
    $(".clInsCA_RICAMed").html("");
}

function limpiarComponentesInspeccionInternaRIIECA_Med() {
    $("#txtFechaInsIntRICAI_Med").val("");
    $("#txtHoraInicioInsIntRICAI_Med").val("");
    $("#txtHoraFinalInsIntRICAI_Med").val("");
    $("#txtActaInspIntRICAI_Med").val("");
    mdch("#rbtRadioCausaInternaTitularRICAI_Med", false);
    mdch("#rbtRadioCausaInternaEPSGrauRICAI_Med", false);
    $(".inspInternaRICAI_Med").val("");
    if (!valch("#chkFlagInsExtRICAI_Med")) {//Si esta activo puede haber seleccionado fugas visibles/No visibles o reparacion de gufas, por eso oreguntamos
        mdch("#chkFugasVisiblesInspRICAI_Med", false);
        mdch("#chkFugasNoVisiblesInspRICAI_Med", false);
        mdch("#chkFugasNoVisiblesReparadasRICAI_Med", false);
    }
}

function limpiarComponentesInspeccionExternaRIIECA_Med() {
    $("#txtFechaInsExtRICAI_Med").val("");
    $("#txtHoraInicioInsExtRICAI_Med").val("");
    $("#txtHoraFinalInsExtRICAI_Med").val("");
    $("#txtActaInspExtRICAI_Med").val("");
    mdch("#rbtRadioCausaExternaTitularRICAI_Med", false);
    mdch("#rbtRadioCausaExternaEPSGrauRICAI_Med", false);
    mdch("#chkFugaEnCajaRICAI_Med",false);
    mdch("#rbtRadioFugaAntesRICAI_Med",false);
    mdch("#rbtRadioFugaDespuesRICAI_Med",false);
    if (!valch("#chkFlagInsIntRICAI_Med")) {//Si esta activo puede haber seleccionado fugas visibles/No visibles o reparacion de gufas, por eso oreguntamos
        mdch("#chkFugasVisiblesInspRICAI_Med", false);
        mdch("#chkFugasNoVisiblesInspRICAI_Med", false);
        mdch("#chkFugasNoVisiblesReparadasRICAI_Med", false);
    }
}

function seRealizoInspeccionInternaRIIECA_Med(valor) {
//    adco("#txtFechaInsIntRICAI_Med", valor);
    adco("#txtHoraInicioInsIntRICAI_Med", valor);
    adco("#txtHoraFinalInsIntRICAI_Med", valor);
    adco("#txtActaInspIntRICAI_Med", valor);
    adco(".inspInternaRICAI_Med", valor);
    if (!valch("#chkFlagInsExtRICAI_Med") && !valor) {
        adco("#chkFugasVisiblesInspRICAI_Med", valor);
        adco("#chkFugasNoVisiblesInspRICAI_Med", valor);
    }
}

function seRealizoInspeccionExternaRIIECA_Med(valor) {
//    adco("#txtFechaInsExtRICAI_Med", valor);
    adco("#txtHoraInicioInsExtRICAI_Med", valor);
    adco("#txtHoraFinalInsExtRICAI_Med", valor);
    adco("#txtActaInspExtRICAI_Med", valor);
    adco("#chkFugaEnCajaRICAI_Med", valor);
    adco("#rbtRadioFugaAntesRICAI_Med", valor);
    adco("#rbtRadioFugaDespuesRICAI_Med", valor);
    if (!valch("#chkFlagInsIntRICAI_Med") && !valor) {
        adco("#chkFugasVisiblesInspRICAI_Med", valor);
        adco("#chkFugasNoVisiblesInspRICAI_Med", valor);
    }
}

function hayCamposObligatoriosVaciosRIIECA_Med() {
    setMensaje("#mensajeRIIECA_Med", "", MSG.INFO2);
    
    if (valch("#chkFugasNoVisiblesInspRICAI_Med")) {
        if (!valch("#chkFlagInsIntRICAI_Med") || !valch("#chkFlagInsExtRICAI_Med")) {
            setMensaje("#mensajeRIIECA_Med", "NO PUEDE DETECTAR FUGAS NO VISIBLES SI NO HA REALIZADO LAS INSPECCIONES INTERNA Y EXTERNA", MSG.FRACASO);
            return true;
        }
    }
    if (valch("#chkFlagInsIntRICAI_Med")) {
        var componentes = [
            {
                id: "#txtFechaInsIntRICAI_Med",
                descripcion: "FECHA_INSPECCI\xD3N"
            }, {
                id: "#txtHoraInicioInsIntRICAI_Med",
                descripcion: "HORA_INICIO"
            }, {
                id: "#txtHoraFinalInsIntRICAI_Med",
                descripcion: "HORA_FINAL"
            }, {
                id: "#txtActaInspIntRICAI_Med",
                descripcion: "ACTA"
            }];
        var mensaje = evaluarCamposVacios(componentes);
        if (isNotVacio(mensaje)) {
            $("#tabsInspeccionConsumoRIIECA_Med").tabs("select", 0);
            setMensaje("#mensajeRIIECA_Med", "CAMPOS FALTANTES INSPECCI\xD3N INTERNA: " + mensaje, MSG.FRACASO);
            return true;
        }
    } else {
        if (!valch("#rbtRadioCausaTitularInternaRICAI_Med") && !valch("#rbtRadioCausaEPSGrauInternaRICAI_Med")) {
            $("#tabsInspeccionConsumoRIIECA_Med").tabs("select", 0);
            setMensaje("#mensajeRIIECA_Med", "SELECCIONE UNA CAUSA POR LA CUAL NO SE REALIZ\xD3 LA INSPECCI\xD3N INTERNA", MSG.FRACASO);
            return true;
        }
        var componentes = [
            {
                id: "#txtObservacionesInternaRICAI_Med",
                descripcion: "OBSERVACI\xD3N_INSPECCI\xD3N_INTERNA"
            }];
        var mensaje = evaluarCamposVacios(componentes);
        if (isNotVacio(mensaje)) {
            $("#tabsInspeccionConsumoRIIECA_Med").tabs("select", 0);
            setMensaje("#mensajeRIIECA_Med", "CAMPOS FALTANTES INSPECCI\xD3N INTERNA: " + mensaje, MSG.FRACASO);
            return true;
        }
    }
    if (valch("#chkFlagInsExtRICAI_Med")) {
        var componentes = [
            {
                id: "#txtFechaInsExtRICAI_Med",
                descripcion: "FECHA_INSPECCI\xD3N"
            }, {
                id: "#txtHoraInicioInsExtRICAI_Med",
                descripcion: "HORA_INICIO"
            }, {
                id: "#txtHoraFinalInsExtRICAI_Med",
                descripcion: "HORA_FINAL"
            }, {
                id: "#txtActaInspExtRICAI_Med",
                descripcion: "ACTA"
            }];
        var mensaje = evaluarCamposVacios(componentes);
        if (isNotVacio(mensaje)) {
            $("#tabsInspeccionConsumoRIIECA_Med").tabs("select", 1);
            setMensaje("#mensajeRIIECA_Med", "CAMPOS FALTANTES INSPECCI\xD3N EXTERNA: " + mensaje, MSG.FRACASO);
            return true;
        }
        
        if (valch("#chkFugaEnCajaRICAI_Med")) {
            if (!valch("#rbtRadioFugaAntesRICAI_Med") && !valch("#rbtRadioFugaDespuesRICAI_Med")) {
                $("#tabsInspeccionConsumoRIIECA_Med").tabs("select", 1);
                setMensaje("#mensajeRIIECA_Med", "SELECCIONE UNA UBICACI\xD3N DE FUGA DE CAJA EN INSPECCI\xD3N EXTERNA", MSG.FRACASO);
                return true;
            }
    }
    } else {
        if (!valch("#rbtRadioCausaExternaTitularRICAI_Med") && !valch("#rbtRadioCausaExternaEPSGrauRICAI_Med")) {
            $("#tabsInspeccionConsumoRIIECA_Med").tabs("select", 1);
            setMensaje("#mensajeRIIECA_Med", "SELECCIONE UNA CAUSA POR LA CUAL NO SE REALIZ\xD3 LA INSPECCI\xD3N EXTERNA", MSG.FRACASO);
            return true;
        }
        var componentes = [
            {
                id: "#txtObservacionesExternaRICAI_Med",
                descripcion: "OBSERVACI\xD3N_INSPECCI\xD3N_EXTERNA"
            }];
        var mensaje = evaluarCamposVacios(componentes);
        if (isNotVacio(mensaje)) {
            $("#tabsInspeccionConsumoRIIECA_Med").tabs("select", 1);
            setMensaje("#mensajeRIIECA_Med", "CAMPOS FALTANTES INSPECCI\xD3N EXTERNA: " + mensaje, MSG.FRACASO);
            return true;
        }
    }


    return false;
}

function buscarConsumoAtipicoSuministroRIIECA_Med() {
    var numInscripcion = $("#txtNumInscripcionRIIECA_Med").val();
    var mes = $("#txtIdMesRIIECA_Med").val();
    var anio = $("#txtIdAnioRIIECA_Med").val();
    var eval = evaluarCamposVacios([
        {
            id: "#txtNumInscripcionRIIECA_Med",
            descripcion: "N&Uacute;MERO_DE_INSCRIPCI&Oacute;N"
        }, {
            id: "#txtIdMesRIIECA_Med",
            descripcion: "MES"
        }, {
            id: "#txtIdAnioRIIECA_Med",
            descripcion: "A\xD1O"
        }
    ]);

    if (eval.length != 0) {
        setMensaje("#mensajeRIIECA_Med", "FALTAN CAMPOS: " + eval, 3);
        return;
    }

    busquedaConsumoAtipicoSuministroRIIECA_Med(numInscripcion, mes, anio);
}

function busquedaConsumoAtipicoSuministroRIIECA_Med(numInscripcion, mes, anio) {
    var dataPost = {
        numInscripcion: numInscripcion,
        mes: mes,
        anio: anio,
        idAreaResponsableT: $("#hddIdAreaRIIECA_Med").val(),
        idTipoInformeT: '1'
    };
    var exito = false;
    ajaxGeneral("buscarDataConsumoAtipicoInspeccion.htm", dataPost, function () {
        $("#txtObservacionesInternaRICAI_Med").val("");
        $("#txtObservacionesExternaRICAI_Med").val("");
        mdch("#chkFlagInsIntRICAI_Med", true);
        mdch("#chkFlagInsExtRICAI_Med", true);
        mdch("#chkFugasNoVisiblesReparadasRICAI_Med", false);
        mdch("#chkFugasVisiblesInspRICAI_Med", false);
        mdch("#chkFugasNoVisiblesInspRICAI_Med", false);
        limpiarDatosInspeccionRIIECA_Med();
        limpiarComponentesInspeccionInternaRIIECA_Med();
        limpiarComponentesInspeccionExternaRIIECA_Med();
        seRealizoInspeccionInternaRIIECA_Med(false);
        seRealizoInspeccionExternaRIIECA_Med(false);
        adcoui("#btnConsultarRIIECA_Med", false);
        adcoui("#btnRegistrarRIIECA_Med", false);
        adcoui("#btnImprimirRIIECA_Med", false);
        mdch("#chkMismaHoraInspInstRICAI_Med", false);
        $("#divCausaNoInspeccionInternaRICAI_Med").hide();
        $("#divCausaNoInspeccionExternaRICAI_Med").hide();
        $(".fugaCajaExtRICAI_Med").hide();
        setMensaje("#mensajeRIIECA_Med", "BUSCANDO CONSUMO AT\xCDPICO DE SUMINISTRO " + numInscripcion + " EN " + $("#hddDescMesRIIECA_Med").val() + " " + anio + "...", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            exito = true;
            var dat = JSON.parse(data);
            setMensaje("#mensajeRIIECA_Med", mensaje, 2);
            llenarDatosConsumosAtipicoRIIECA_Med(dat);
        }, function (mensaje) {
            setMensaje("#mensajeRIIECA_Med", mensaje, 3);
        }, function (mensaje) {
            setMensaje("#mensajeRIIECA_Med", mensaje, 4);
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeRIIECA_Med", errorThrow, 4);
    }, function () {
        adcoui("#btnConsultarRIIECA_Med", true);
        adcoui("#btnRegistrarRIIECA_Med", exito);
        $("#txtObservacionesRIIECA_Med").attr("disabled", !exito);
        $("#txtFechaVerificacionCA_RIIECA_Med").attr("disabled", !exito);
        seRealizoInspeccionInternaRIIECA_Med(exito);
        seRealizoInspeccionExternaRIIECA_Med(exito);
        switch ($("#txtIdTipoInspeccionRIIECA_Med").val()) {
            case '1':
                $(".inspeccionTipo1RIIECA_Med").show();
                break;
            case '2':
                $(".inspeccionTipo2RIIECA_Med").show();
                break;
            default:
                adcoui("#btnRegistrarRIIECA_Med", false);
                break;
        }
    });
}

function llenarDatosConsumosAtipicoRIIECA_Med(datos) {
    $("#lblSuministroRIIECA_Med").html($("#txtNumInscripcionRIIECA_Med").val());
    $("#lblMesAnioRIIECA_Med").html(datos.descPeriodoMes + " " + datos.idPeriodoAnio);
    $("#hddIdMesConsumoAtipicoRIIECA_Med").html(datos.idPeriodoMes);
    $("#hddIdAnioConsumoAtipicoRIIECA_Med").html(datos.idPeriodoAnio);
    $("#lblDniCeRIIECA_Med").html(datos.numeroDocumento);
    $("#lblNombreUsuarioRIIECA_Med").html(datos.nombreUsuario);
    $("#lblDireccionRIIECA_Med").html(datos.direccion);
    $("#lblFechaDeterminacionRIIECA_Med").html(datos.fechaDeterminacionConsumoAtipico);
    $("#lblFechaVerificacionRIIECA_Med").html(datos.fechaVerificacionConsumoAtipico);
    $("#hddIdTipoDocumentoRIIECA_Med").html(datos.idTipoDocumentoT);
    $("#hddDescTipoDocumentoRIIECA_Med").html(datos.tipoDocumento);
    $("#txtFechaInsIntRICAI_Med").datepicker("option", "minDate", datos.fechaNotificacionInspeccion);
    $("#txtFechaInsExtRICAI_Med").datepicker("option", "minDate", datos.fechaNotificacionInspeccion);
    $("#lblFechaNotificacionRIIECA_Med").html(datos.fechaNotificacionInspeccion);
    $("#lblFechaInspInternaRIIECA_Med").html(datos.fechaInspeccionInterna);
    $("#lblFechaInspExternaRIIECA_Med").html(datos.fechaInspeccionExterna);
    $("#lblFechaNotificacionReparacionRIIECA_Med").html(datos.fechaNotificacionInspeccionReparacion);
    $("#lblFechaInspInternaReparacionRIIECA_Med").html(datos.fechaInspeccionInternaReparacion);
    $("#lblFechaInspExternaReparacionRIIECA_Med").html(datos.fechaInspeccionExternaReparacion);
    adco("#txtIdTipoInspeccionRIIECA_Med", false);

    /*if (datos.idCorrNotificacionInspeccion > 0) {*/
        if (datos.idCorrInspeccionInterna > 0) {//ya se registro inspeccion
            if (datos.flagFugasNoVisiblesInterna) {
                if (datos.idCorrNotificacionInspeccionReparacion > 0) {
                    //Ya Registro Notificacion
                    if (datos.idCorrInspeccionInternaReparacion > 0) {
                        setMensaje("#mensajeRIIECA_Med", "YA SE REGISTR\xD3 NOTIFICACI\xD3N DE REPARACI\xD3N DE FUGAS", MSG.FRACASO);
                    } else {
                        asignarValorAC("#txtIdTipoInspeccionRIIECA_Med", "#txtDescTipoInspeccionRIIECA_Med", 2);
                        $("#txtFechaInsIntRICAI_Med").datepicker("option", "minDate", datos.fechaNotificacionInspeccionReparacion);
                        $("#txtFechaInsExtRICAI_Med").datepicker("option", "minDate", datos.fechaNotificacionInspeccionReparacion);
                    }
                } else {
                    //Mensaje debe registrar notificacion
                    setMensaje("#mensajeRIIECA_Med", "SE HA REGISTRADO NOTIFICACI\xD3N DE INSPECCI\xD3N INTERNA Y EXTERNA, SI DESEA REGISTRAR INSPECCI\xD3N DE REPARACI\xD3N DE FUGAS DEBE REGISTRAR NOTIFICACI\xD3N DE REPARACI\xD3N DE FUGAS", MSG.FRACASO);
                    asignarValorAC("#txtIdTipoInspeccionRIIECA_Med", "#txtDescTipoInspeccionRIIECA_Med", '');
                    adco("#txtIdTipoInspeccionRIIECA_Med", false);
                }
            } else {
                setMensaje("#mensajeRIIECA_Med", "YA SE REGISTR\xD3 INSPECCI\xD3N INTERNA Y EXTERNA", MSG.FRACASO);
                asignarValorAC("#txtIdTipoInspeccionRIIECA_Med", "#txtDescTipoInspeccionRIIECA_Med", '');
                adco("#txtIdTipoInspeccionRIIECA_Med", false);
            }
        } else {
            asignarValorAC("#txtIdTipoInspeccionRIIECA_Med", "#txtDescTipoInspeccionRIIECA_Med", 1);
        }
    /*} else {
        //Mensaje debe registrar notificacion
        setMensaje("#mensajeRIIECA_Med", "DEBE REGISTRAR NOTIFICACI\xD3N DE INSPECCI\xD3N INTERNA Y EXTERNA", MSG.FRACASO);
        asignarValorAC("#txtIdTipoInspeccionRIIECA_Med", "#txtDescTipoInspeccionRIIECA_Med", '');
        adco("#txtIdTipoInspeccionRIIECA_Med", false);
    }*/

    $(".inspeccionTipo1RIIECA_Med").hide();
    $(".inspeccionTipo2RIIECA_Med").hide();

}

function guardarInformeRIIECA_Med() {
    var exito = false;
    var datosInspeccionesConsumoAtipicoRIIECA_Med = getDatosInspeccionesConsumoAtipicoRIIECA_Med();
    ajaxGeneral("guardarInspeccionesConsumoAtipico.htm", {
        dataInspeccionesConsumoAtipico: JSON.stringify(datosInspeccionesConsumoAtipicoRIIECA_Med)
    },
            function () {
                setMensaje("#mensajeRIIECA_Med", "GUARDANDO INSPECCI\xD3N INTERNA Y EXTERNA DE CONSUMO AT\xCDPICO, ESPERO POR FAVOR...", MSG.INFO);
                adcoui("#btnRegistrarRIIECA_Med", false);
                adcoui("#btnRecargarRIIECA_Med", false);
                bloqueaContenedor($("#divPadreRIIECA_Med"));
                $("#txtHIdCorrInformeRIIECA_Med").val("");
            }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    var datar = JSON.parse(data);
                    setMensaje("#mensajeRIIECA_Med", mensaje, MSG.INFO2);
                    $("#txtHIdCorrInformeRIIECA_Med").val(datar);
                    exito = true;
                }, function (mensaje) {
            setMensaje("#mensajeRIIECA_Med", mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensajeRIIECA_Med", mensaje, MSG.EXCEPTION);
        });
    }, function () {
        desbloqueaContenedor($("#divPadreRIIECA_Med"));
    }, function () {
        adcoui("#btnRegistrarRIIECA_Med", !exito);
        adcoui("#btnRecargarRIIECA_Med", true);
        adcoui("#btnImprimirRIIECA_Med", exito);
        desbloqueaContenedor($("#divPadreRIIECA_Med"));
    });
}

function getDatosInspeccionesConsumoAtipicoRIIECA_Med() {
    var data = {
        numInscripcion: $("#lblSuministroRIIECA_Med").html(),
        idPeriodoMes: $("#hddIdMesConsumoAtipicoRIIECA_Med").html(),
        idPeriodoAnio: $("#hddIdAnioConsumoAtipicoRIIECA_Med").html(),
        dataInspeccionInternaConsumoAtipico: getDatosInspeccionInternaRIIECA_Med(),
        dataInspeccionExternaConsumoAtipico: getDatosInspeccionExternaRIIECA_Med()
    };
    return data;
}

function getDatosInspeccionInternaRIIECA_Med() {
    var data = {
        idTipoInspeccionConsumoAtipicoT: $("#txtIdTipoInspeccionRIIECA_Med").val(),
        fecha: (valch("#chkFlagInsIntRICAI_Med") ? $("#txtFechaInsIntRICAI_Med").val() : null),
        horaInicio: (valch("#chkFlagInsIntRICAI_Med") ? $("#txtHoraInicioInsIntRICAI_Med").val() : null),
        horaFin: (valch("#chkFlagInsIntRICAI_Med") ? $("#txtHoraFinalInsIntRICAI_Med").val() : null),
        numActa: (valch("#chkFlagInsIntRICAI_Med") ? $("#txtActaInspIntRICAI_Med").val() : null),
        buenoInodoro: $("#txtInstal11RICAI_Med").val(),
        buenoLavatorio: $("#txtInstal12RICAI_Med").val(),
        buenoDucha: $("#txtInstal13RICAI_Med").val(),
        buenoUrinario: $("#txtInstal14RICAI_Med").val(),
        buenoBidet: $("#txtInstal15RICAI_Med").val(),
        buenoGrifo: $("#txtInstal16RICAI_Med").val(),
        buenoCisterna: $("#txtInstal17RICAI_Med").val(),
        buenoTanque: $("#txtInstal18RICAI_Med").val(),
        buenoPiscina: $("#txtInstal19RICAI_Med").val(),
        conFugaInodoro: $("#txtInstal21RICAI_Med").val(),
        conFugaLavatorio: $("#txtInstal22RICAI_Med").val(),
        conFugaDucha: $("#txtInstal23RICAI_Med").val(),
        conFugaUrinario: $("#txtInstal24RICAI_Med").val(),
        conFugaBidet: $("#txtInstal25RICAI_Med").val(),
        conFugaGrifo: $("#txtInstal26RICAI_Med").val(),
        conFugaCisterna: $("#txtInstal27RICAI_Med").val(),
        conFugaTanque: $("#txtInstal28RICAI_Med").val(),
        conFugaPiscina: $("#txtInstal29RICAI_Med").val(),
        reparadoInodoro: $("#txtInstal31RICAI_Med").val(),
        reparadoLavatorio: $("#txtInstal32RICAI_Med").val(),
        reparadoDucha: $("#txtInstal33RICAI_Med").val(),
        reparadoUrinario: $("#txtInstal34RICAI_Med").val(),
        reparadoBidet: $("#txtInstal35RICAI_Med").val(),
        reparadoGrifo: $("#txtInstal36RICAI_Med").val(),
        reparadoCisterna: $("#txtInstal37RICAI_Med").val(),
        reparadoTanque: $("#txtInstal38RICAI_Med").val(),
        reparadoPiscina: $("#txtInstal39RICAI_Med").val(),
        clausuradoInodoro: $("#txtInstal41RICAI_Med").val(),
        clausuradoLavatorio: $("#txtInstal42RICAI_Med").val(),
        clausuradoDucha: $("#txtInstal43RICAI_Med").val(),
        clausuradoUrinario: $("#txtInstal44RICAI_Med").val(),
        clausuradoBidet: $("#txtInstal45RICAI_Med").val(),
        clausuradoGrifo: $("#txtInstal46RICAI_Med").val(),
        clausuradoCisterna: $("#txtInstal47RICAI_Med").val(),
        clausuradoTanque: $("#txtInstal48RICAI_Med").val(),
        clausuradoPiscina: $("#txtInstal49RICAI_Med").val(),
        flagFugasVisibles: valch("#chkFugasVisiblesInspRICAI_Med"), //Se pidio que se repita en insp interna y externa
        flagFugasNoVisibles: valch("#chkFugasNoVisiblesInspRICAI_Med"), //Se pidio que se repita en insp interna y externa
        flagFugasReparadas: valch("#chkFugasNoVisiblesReparadasRICAI_Med"), //Al igual que fugas visible/no visibles,se repite en insp interna y externa
        flagInspeccionRealizada: valch("#chkFlagInsIntRICAI_Med"),
        flagCausaTitular: valch("#rbtRadioCausaTitularInternaRICAI_Med"),
        flagCausaEps: valch("#rbtRadioCausaEPSGrauInternaRICAI_Med"),
        observaciones: $("#txtObservacionesInternaRICAI_Med").val()
    };
    return data;
}

function getDatosInspeccionExternaRIIECA_Med() {
    var data = {
        idTipoInspeccionConsumoAtipicoT: $("#txtIdTipoInspeccionRIIECA_Med").val(),
        fecha: (valch("#chkFlagInsExtRICAI_Med") ? $("#txtFechaInsExtRICAI_Med").val() : null),
        horaInicio: (valch("#chkFlagInsExtRICAI_Med") ? $("#txtHoraInicioInsExtRICAI_Med").val() : null),
        horaFin: (valch("#chkFlagInsExtRICAI_Med") ? $("#txtHoraFinalInsExtRICAI_Med").val() : null),
        numActa: (valch("#chkFlagInsExtRICAI_Med") ? $("#txtActaInspExtRICAI_Med").val() : null),
//        flagFugasVisibles: valch("#chkFugasVisiblesInspRICAI_Med"), //Se pidio que se repita en insp interna y externa
//        flagFugasNoVisibles: valch("#chkFugasNoVisiblesInspRICAI_Med"), //Se pidio que se repita en insp interna y externa
//        flagFugasReparadas: valch("#chkFugasNoVisiblesReparadasRICAI_Med"), //Al igual que fugas visible/no visibles,se repite en insp interna y externa
        flagInspeccionRealizada: valch("#chkFlagInsExtRICAI_Med"),
        flagCausaTitular: valch("#rbtRadioCausaExternaTitularRICAI_Med"),
        flagCausaEps: valch("#rbtRadioCausaExternaEPSGrauRICAI_Med"),
        observaciones: $("#txtObservacionesExternaRICAI_Med").val(),
        flagFugaCaja: valch("#chkFugaEnCajaRICAI_Med"),
        flagFugaCajaAntesMedidor: valch("#rbtRadioFugaAntesRICAI_Med"),
        flagFugaCajaDespuesMedidor: valch("#rbtRadioFugaDespuesRICAI_Med")
    };
    return data;
}