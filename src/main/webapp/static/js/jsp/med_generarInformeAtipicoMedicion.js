function inicializar_med_informeAtipicoMedicion(listas) {
    crearComponentesGIOCA_Med(listas);
    asignarEventosGIOCA_Med();
    iniciarGIOCA_Med();
    buscaEscogeSuministro({
        input: '#txtNumInscripcionGIOCA_Med',
        next: '#txtIdMesGIOCA_Med'
    });
}

function iniciarGIOCA_Med() {
    adcoui("#btnRegistrarGIOCA_Med", false);
    adcoui("#btnImprimirGIOCA_Med", false);
    adcoui("#btnConsultarGIOCA_Med", true);
    setMensaje("#mensajeGIOCA_Med", "INGRESE OBSERVACIONES Y FECHA DE VERIFICACI\xD3N DE CONSUMO AT\xCDPICO", 1);
    gotoHead();
    $("#txtNumInscripcionGIOCA_Med").focus();
}

function crearComponentesGIOCA_Med(listas) {
    $("#btnConsultarGIOCA_Med").button();
    estilizaBoton("#btnConsultarGIOCA_Med", BTN.BUSCAR);
    $("#btnRecargarGIOCA_Med").button();
    estilizaBoton("#btnRecargarGIOCA_Med", BTN.ACTUALIZAR_RECARGAR);
    $("#btnRegistrarGIOCA_Med").button();
    estilizaBoton("#btnRegistrarGIOCA_Med", BTN.GUARDAR);
    $("#btnImprimirGIOCA_Med").button();
    estilizaBoton("#btnImprimirGIOCA_Med", BTN.DESCARGAR_ARCHIVO);
    cargaDataAutoComp(listas.listaMes, "#txtIdMesGIOCA_Med", "#hddDescMesGIOCA_Med", "#txtIdAnioGIOCA_Med", null, null, "20002");
    cargaDataAutoComp(listas.listaAnio, "#txtIdAnioGIOCA_Med", "#hddDescAnioGIOCA_Med", "#btnConsultarGIOCA_Med", null, null, "20001");
    cargaDataAutoComp(listas.listaTipoConclusion, "#txtIdTipoConclusionCA_GIAM_Med", "#txtDescTipoConclusionCA_GIAM_Med", "#btnRegistrarGIOCA_Med", null, null, "9070");
    $('#tabsIdentificacionConsumoGIOCA_Med').tabs({
        //disabled: [1, 2, 3]
    });
    crearTablaHistorioConsumosGIOCA_Med();
    $("#txtFechaVerificacionCA_GIAM_Med").datepicker({
        maxDate: fechaActualGIAM_Med
    });
    crearDialogMensajeConfirmacion("#dialog-nuevoGIOCA_Med", null, function () {
        $("#dialog-nuevoGIOCA_Med").dialog("close");
        recargarGenerarInformeGIOCA_Med();
        $("#txtNumInscripcionGIOCA_Med").focus();
    }, null, "&#191; DESEA LIMPIAR EL FORMULARIO?");
    crearDialogMensajeConfirmacion("#dialog-registrarGIOCA_Med", null, function () {
        guardarInformeGIOCA_Med();
    }, null, "\xBFEST\xC1 SEGURO DE GUARDAR IDENTIFICACI\xD3N E INVESTIGACI\xD3N DE CONSUMO AT\xCDPICO\x3F");
}

function recargarGenerarInformeGIOCA_Med() {
    cargaDinamicoComercial($("#idFlujoGIOCA_Med").val(), "recargar", "#divPadreGIOCA_Med", {idArea: $("#hddIdAreaGIOCA_Med").val()});
}

function asignarEventosGIOCA_Med() {
    saltoSiguiente("#txtNumInscripcionGIOCA_Med", "#txtIdMesGIOCA_Med", 'num');
    saltoSiguiente("#txtIdMesGIOCA_Med", "#txtIdAnioGIOCA_Med", 'num');
    saltoSiguiente("#txtObservacionesGIAM_Med", "#txtFechaVerificacionCA_GIAM_Med");
    saltoSiguiente("#txtFechaVerificacionCA_GIAM_Med", "#txtLecturaFinalLevantadaGIAM_Med");
    saltoSiguiente("#txtLecturaFinalLevantadaGIAM_Med", "#txtIdTipoConclusionCA_GIAM_Med");
    saltoSiguiente("#txtIdTipoConclusionCA_GIAM_Med", "#btnRegistrarGIOCA_Med");

    $("#btnRecargarGIOCA_Med").click(function () {
        $("#dialog-nuevoGIOCA_Med").dialog("open");
    });
    $("#btnConsultarGIOCA_Med").click(function () {
        buscarConsumoAtipicoSuministroGIOCA_Med();
    });
    $("#btnRegistrarGIOCA_Med").click(function () {
        if (!hayCamposObligatoriosVaciosGIOCA_Med()) {
            $("#dialog-registrarGIOCA_Med").dialog("open");
        }
    });
    
     $("#btnImprimirGIOCA_Med").click(function () {
        //Desde la impresion de reporte se consultara los parametros
        var numInscripcion = $("#txtSuministroGIAMMF_Med").val();
        var mes = $("#hddIdMesFacturadoGIAMMF_Med").val();
        var anio = $("#hddIdAnioFacturadoGIAMMF_Med").val();

        $.download('imprimirInformeConsumoAtipico.htm', 'filename=reporte&format=pdf&numInscripcion=' + numInscripcion + '&mes=' + mes + '&anio=' + anio + '&tipoInforme=1&area=4', "btnImprimirGIOCA_Med", "mensajeGIOCA_Med", "GENERANDO INFORME OPERACIONAL DE CONSUMO ATIPICO",
                "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
    });
     
}
function hayCamposObligatoriosVaciosGIOCA_Med() {
    setMensaje("#mensajeGIOCA_Med", "", MSG.INFO2);
    var componentes = [
        {
            id: "#txtObservacionesGIAM_Med",
            descripcion: "OBSERVACI\xD3N"
        }, {
            id: "#txtFechaVerificacionCA_GIAM_Med",
            descripcion: "FECHA_VERIFICACI\xD3N"
        }, {
            id: "#txtLecturaFinalLevantadaGIAM_Med",
            descripcion: "LECTURA_VERIFICACI\xD3N"
        }, {
            id: "#txtIdTipoConclusionCA_GIAM_Med",
            descripcion: "CONCLUSI\xD3N"
        }];
    var mensaje = evaluarCamposVacios(componentes);
    if (isNotVacio(mensaje)) {
        setMensaje("#mensajeGIOCA_Med", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
        return true;
    }
    return false;
}
function buscarConsumoAtipicoSuministroGIOCA_Med() {
    var numInscripcion = $("#txtNumInscripcionGIOCA_Med").val();
    var mes = $("#txtIdMesGIOCA_Med").val();
    var anio = $("#txtIdAnioGIOCA_Med").val();
    var eval = evaluarCamposVacios([
        {
            id: "#txtNumInscripcionGIOCA_Med",
            descripcion: "N&Uacute;MERO_DE_INSCRIPCI&Oacute;N"
        }, {
            id: "#txtIdMesGIOCA_Med",
            descripcion: "MES"
        }, {
            id: "#txtIdAnioGIOCA_Med",
            descripcion: "A\xD1O"
        }
    ]);

    if (eval.length != 0) {
        setMensaje("#mensajeGIOCA_Med", "FALTAN CAMPOS: " + eval, 3);
        return;
    }

    busquedaConsumoAtipicoSuministroGIOCA_Med(numInscripcion, mes, anio);
}
function limpiarDatosGIOCA_Med() {
    $("#txtObservacionesGIAM_Med").attr("disabled", true);
    $("#txtIdTipoConclusionCA_GIAM_Med").attr("disabled", true);
    //limpiamos
    $("#txtMesFacturadoGIAMMF_Med").val("");
    $("#txtSuministroGIAMMF_Med").val("");
    $("#txtNombreUsuarioGIAMMF_Med").val("");
    $("#txtDniCeGIAMMF_Med").val("");
    $("#txtDireccionGIAMMF_Med").val("");
    $("#txtUnidadesDomestica1GIAMMI_Med").val("");
    $("#txtUnidadesDomestica2GIAMMI_Med").val("");
    $("#txtUnidadesComercialesGIAMMI_Med").val("");
    $("#txtUnidadesIndustrialGIAMMI_Med").val("");
    $("#txtUnidadesEstatalGIAMMI_Med").val("");
    $("#txtUnidadesSocialGIAMMI_Med").val("");
    $("#txtModalidadFacturacionGIAMMI_Med").val("");
    $("#txtVolumenFacturadoGIAMMI_Med").val("");
    $("#txtFechaLecturaAnteriorGIAMMI_Med").val("");
    $("#txtLecturaAnteriorGIAMMI_Med").val("");
    $("#txtDiferenciaLecturasGIAMMI_Med").val("");
    $("#txtPromedioValidoGIAMMI_Med").val("");
    $("#txtConsumoAsignadoGIAMMI_Med").val("");
    $("#txtFechaLecturaActualGIAMMI_Med").val("");
    $("#txtLecturaActualGIAMMI_Med").val("");
    $("#txtMesesDePromedioGIAMMI_Med").val("");
    $("#txtFechaDeterminacionCA_GIAM_Med").val("");
    $("#txtFechaVerificacionCA_GIAM_Med").val("");
    $("#lblLecturaInicialCriticadaGIAM_Med").val("");
    $("#txtLecturaFinalLevantadaGIAM_Med").val("");
    $("#txtFechaVerificacionCAMostrada_GIAM_Med").val("");
    $("#txtLecturaFinalLevantadaModificadaGIAM_Med").val("");
//    $("#lblMensajeConsumoAtipicoGIAM_Med").val("");
    $("#hddFlagAtipicaCA_GIAM_Med").val("");
    asignarValorAC("#txtIdTipoConclusionCA_GIAM_Med", "#txtDescTipoConclusionCA_GIAM_Med", '');
    $("#txtObservacionesGIAM_Med").focus();
    $("#tblHistoricoConsumosGIAMHC_Med").clearGridData();
    $("#txtObservacionesGIAM_Med").val("");
    $("#txtFechaVerificacionCA_GIAM_Med").val("");
    $("#txtIdTipoConclusionCA_GIAM_Med").val("");

}

function busquedaConsumoAtipicoSuministroGIOCA_Med(numInscripcion, mes, anio) {
    //var periodos = [];
    //periodos.push({mes: mes, anio: anio});
    var dataPost = {
        numInscripcion: numInscripcion,
        mes: mes,
        anio: anio,
        idAreaResponsableT: $("#hddIdAreaGIOCA_Med").val(),
        idTipoInformeT: '1'
    };
    var exito = false;
    ajaxGeneral("buscarDataConsumoAtipicoOficio.htm", dataPost, function () {
        limpiarDatosGIOCA_Med();
        adcoui("#btnConsultarGIOCA_Med", false);
        adcoui("#btnRegistrarGIOCA_Med", false);
        setMensaje("#mensajeGIOCA_Med", "BUSCANDO CONSUMO AT\xCDPICO DE SUMINISTRO " + numInscripcion + " EN " + $("#hddDescMesGIOCA_Med").val() + " " + anio + "...", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            exito = true;
            var dat = JSON.parse(data);
            llenarDatosConsumosAtipicoGIOCA_Med(dat);
            setMensaje("#mensajeGIOCA_Med", mensaje, 2);
        }, function (mensaje) {
            setMensaje("#mensajeGIOCA_Med", mensaje, 3);
        }, function (mensaje) {
            setMensaje("#mensajeGIOCA_Med", mensaje, 4);
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeGIOCA_Med", errorThrow, 4);
    }, function () {
        adcoui("#btnConsultarGIOCA_Med", true);
        adcoui("#btnRegistrarGIOCA_Med", exito);
        $("#txtObservacionesGIAM_Med").attr("disabled", !exito);
//        $("#txtIdTipoConclusionCA_GIAM_Med").attr("disabled", !exito);
    });
}

function llenarDatosConsumosAtipicoGIOCA_Med(datos) {
    llenarTablaHistorioConsumosGIOCA_Med(datos.listaDataHistoricoConsumoAtipico);
    $("#txtMesFacturadoGIAMMF_Med").val(datos.descPeriodoMes + " - " + datos.idPeriodoAnio);
    $("#hddIdMesFacturadoGIAMMF_Med").val(datos.idPeriodoMes);
    $("#hddIdAnioFacturadoGIAMMF_Med").val(datos.idPeriodoAnio);
    $("#txtSuministroGIAMMF_Med").val($("#txtNumInscripcionGIOCA_Med").val());
    $("#txtNombreUsuarioGIAMMF_Med").val(datos.nombreUsuario);
    $("#hddIdTipoDocumentoGIAMMF_Med").val(datos.idTipoDocumentoT);
    $("#txtDniCeGIAMMF_Med").val(datos.numeroDocumento);
    $("#txtDireccionGIAMMF_Med").val(datos.direccion);
    $("#txtFechaDeterminacionCA_GIAM_Med").val(datos.fechaDeterminacionConsumoAtipico);
    $("#txtFechaVerificacionCA_GIAM_Med").datepicker('option', 'minDate', datos.fechaDeterminacionConsumoAtipico);
    $("#txtFechaVerificacionCA_GIAM_Med").val(datos.fechaVerificacionConsumoAtipico);
    $("#txtFechaVerificacionCAMostrada_GIAM_Med").val(datos.fechaVerificacionConsumoAtipico);//fecha mostrada
    $("#lblLecturaInicialCriticadaGIAM_Med").val(datos.lecturaInicialCriticada);
    $("#txtLecturaFinalLevantadaGIAM_Med").val(datos.lecturaFinalLevantada);
    $("#txtLecturaFinalLevantadaModificadaGIAM_Med").val(datos.lecturaFinalLevantada);//lectura final mostrada
    asignarValorAC("#txtIdTipoConclusionCA_GIAM_Med", "#txtDescTipoConclusionCA_GIAM_Med", datos.idConclusionConsumoAtipicoT);
//    $("#lblMensajeConsumoAtipicoGIAM_Med").val(datos.flagAtipica ? "La selecci\xF3n de conclusi\xF3n es indistinto de la determinaci\xF3n de consumo at\xEDpico" : "DEJ\xD3 DE SER CONSUMO AT\xCDPICO");
    $("#hddFlagAtipicaCA_GIAM_Med").val(datos.flagAtipica);
    mdch("#chkHabilitadoGIAM_Med", datos.flagAtipica);
    adco("#txtIdTipoConclusionCA_GIAM_Med", datos.flagAtipica);
    $("#txtUnidadesDomestica1GIAMMI_Med").val(datos.unidadesDomestica1);
    $("#txtUnidadesDomestica2GIAMMI_Med").val(datos.unidadesDomestica2);
    $("#txtUnidadesComercialesGIAMMI_Med").val(datos.unidadesComerciales);
    $("#txtUnidadesIndustrialGIAMMI_Med").val(datos.unidadesIndustrial);
    $("#txtUnidadesEstatalGIAMMI_Med").val(datos.unidadesEstatal);
    $("#txtUnidadesSocialGIAMMI_Med").val(datos.unidadesSocial);
    $("#hddIdModalidadFacturacionGIAMMI_Med").val(datos.idModalidadFacturacion);
    $("#txtModalidadFacturacionGIAMMI_Med").val(datos.descModalidadFacturacion);
    $("#txtVolumenFacturadoGIAMMI_Med").val(datos.idModalidadFacturacion !== "" ? datos.volumenFacturado : "");
    $("#txtFechaLecturaAnteriorGIAMMI_Med").val(datos.fechaLecturaAnterior);
    $("#txtLecturaAnteriorGIAMMI_Med").val(datos.lecturaAnterior);
    $("#txtFechaLecturaActualGIAMMI_Med").val(datos.fechaLecturaActual);
    $("#txtLecturaActualGIAMMI_Med").val(datos.lecturaActual);
    $("#txtDiferenciaLecturasGIAMMI_Med").val(datos.diferenciaLecturas);
    $("#txtPromedioValidoGIAMMI_Med").val((datos.promedioValido == '0' && datos.mesesParaPromedio == '') ? '' : datos.promedioValido);
    $("#txtMesesDePromedioGIAMMI_Med").val(datos.mesesParaPromedio);
    $("#txtConsumoAsignadoGIAMMI_Med").val(datos.sumaConsumoAsignado);
    $("#txtHflagTuvoMesProcedimientoValidoGIOCA_Med").val(datos.flagTuvoMesProcedimientoValido);
    $("#txtHmesProcedimientoValidoGIOCA_Med").val(datos.mesProcedimientoValido);
    if (datos.flagTuvoMesProcedimientoValido) {
        setTimeout(function () {
            setMensaje("#mensajeGIOCA_Med", "EL SUMINISTRO " + $("#txtNumInscripcionGIOCA_Med").val() + " YA REALIZ\xD3 V\xC1LIDAMENTE EL PROCEDIMIENTO DE CONTROL DE CONSUMO AT\xCDPICO EN EL(LOS) MES(ES): " + datos.mesProcedimientoValido + ". REGISTRE LA IDENTIFICACI\xD3N Y LUEGO DEBE PASAR A REGISTRAR DECISI\xD3N", 1);
        }, 500);
    }
    evaluarCHKHabilitadoGIAM_Med();
}

function llenarTablaHistorioConsumosGIOCA_Med(recibos) {
    for (var i in recibos) {
        if (recibos[i].flagReclamado || recibos[i].flagRefacturadoNota || recibos[i].flagRefacturadoPrefacturacion) {
            console.log(" " + recibos[i].flagRefacturadoPrefacturacion);
            var mensaje = '';
            if (recibos[i].flagReclamado) {
                mensaje = "RECLAMADO";
            }
            if (recibos[i].flagRefacturadoNota) {
                mensaje = ($.trim(mensaje).length === 0 ? "REFAC. CON NOTA" : " | REFACTURADO CON NOTA");
            }
            if (recibos[i].flagRefacturadoPrefacturacion) {
                mensaje = ($.trim(mensaje).length === 0 ? "REFAC. EN PREFACTURACI\xD3N" : " | REFACTURADO EN PREFACTURACI\xD3N");
            }
            recibos[i].reclamadoRefacturado = mensaje;
        }
    }
    $("#tblHistoricoConsumosGIAMHC_Med").clearGridData();
    $("#tblHistoricoConsumosGIAMHC_Med").setDataJQrid(recibos);
    $("#tblHistoricoConsumosGIAMHC_Med").trigger('reloadGrid');
}

function guardarInformeGIOCA_Med() {
    var exito = false;
    var dataInformeConsumoAtipico = getDatosInformeGIOCA_Med();
    ajaxGeneral("guardarIdentificacionInvestConsumoAtipico.htm", {
        dataInformeConsumoAtipico: JSON.stringify(dataInformeConsumoAtipico)
    },
            function () {
                setMensaje("#mensajeGIOCA_Med", "GUARDANDO IDENTIFICACI\xD3N E INVESTIGACI\xD3N DE CONSUMO AT\xCDPICO, ESPERO POR FAVOR...", MSG.INFO);
                adcoui("#btnRegistrarGIOCA_Med", false);
                adcoui("#btnRecargarGIOCA_Med", false);
                bloqueaContenedor($("#divPadreGIOCA_Med"));
                $("#txtHIdCorrInformeGIOCA_Med").val("");
            }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    var datar = JSON.parse(data);
                    setMensaje("#mensajeGIOCA_Med", mensaje, MSG.INFO2);
                    $("#txtHIdCorrInformeGIOCA_Med").val(datar);
                    exito = true;
                }, function (mensaje) {
            setMensaje("#mensajeGIOCA_Med", mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensajeGIOCA_Med", mensaje, MSG.EXCEPTION);
        });
    }, function () {
        desbloqueaContenedor($("#divPadreGIOCA_Med"));
    }, function () {
        adcoui("#btnRegistrarGIOCA_Med", !exito);
        adcoui("#btnRecargarGIOCA_Med", true);
        adcoui("#btnImprimirGIOCA_Med", exito);
        desbloqueaContenedor($("#divPadreGIOCA_Med"));
    });
}

function getDatosInformeGIOCA_Med() {
    var data = {
        idTipoInformeAtipicoT: '1',
        idAreaResponsableT: $("#hddIdAreaGIOCA_Med").val(),
        numInscripcion: $("#txtNumInscripcionGIOCA_Med").val(),
        unidadesDomestica1: $("#txtUnidadesDomestica1GIAMMI_Med").val(),
        unidadesDomestica2: $("#txtUnidadesDomestica2GIAMMI_Med").val(),
        unidadesComerciales: $("#txtUnidadesComercialesGIAMMI_Med").val(),
        unidadesIndustrial: $("#txtUnidadesIndustrialGIAMMI_Med").val(),
        unidadesEstatal: $("#txtUnidadesEstatalGIAMMI_Med").val(),
        unidadesSocial: $("#txtUnidadesSocialGIAMMI_Med").val(),
        idPeriodoMes: $("#hddIdMesFacturadoGIAMMF_Med").val(),
        descPeriodoMes: $("#txtMesFacturadoGIAMMF_Med").val(),
        idPeriodoAnio: $("#hddIdAnioFacturadoGIAMMF_Med").val(),
        nombreUsuario: $("#txtNombreUsuarioGIAMMF_Med").val(),
        idTipoDocumentoT: $("#hddIdTipoDocumentoGIAMMF_Med").val(),
        numeroDocumento: $("#txtDniCeGIAMMF_Med").val(),
        direccion: $("#txtDireccionGIAMMF_Med").val(),
        idModalidadFacturacion: $("#hddIdModalidadFacturacionGIAMMI_Med").val(),
        volumenFacturado: $("#txtVolumenFacturadoGIAMMI_Med").val(),
        fechaLecturaAnterior: $("#txtFechaLecturaAnteriorGIAMMI_Med").val(),
        lecturaAnterior: $("#txtLecturaAnteriorGIAMMI_Med").val(),
        fechaLecturaActual: $("#txtFechaLecturaActualGIAMMI_Med").val(),
        lecturaActual: $("#txtLecturaActualGIAMMI_Med").val(),
        diferenciaLecturas: $("#txtDiferenciaLecturasGIAMMI_Med").val(),
        promedioValido: $("#txtPromedioValidoGIAMMI_Med").val(),
        mesesParaPromedio: $("#txtMesesDePromedioGIAMMI_Med").val(),
        sumaConsumoAsignado: $("#txtConsumoAsignadoGIAMMI_Med").val(),
        observaciones: $("#txtObservacionesGIAM_Med").val().toUpperCase(),
        fechaDeterminacionConsumoAtipico: $("#txtFechaDeterminacionCA_GIAM_Med").val(),
        fechaVerificacionConsumoAtipico: $("#txtFechaVerificacionCA_GIAM_Med").val(),
        lecturaInicialCriticada: $("#lblLecturaInicialCriticadaGIAM_Med").val(),
        lecturaFinalLevantada: $("#txtLecturaFinalLevantadaGIAM_Med").val(),
        fechaVerificacionConsumoAtipicoMostrada: $("#txtFechaVerificacionCAMostrada_GIAM_Med").val(),
        lecturaFinalLevantadaModificada: $("#txtLecturaFinalLevantadaModificadaGIAM_Med").val(),
        idConclusionConsumoAtipicoT: $("#txtIdTipoConclusionCA_GIAM_Med").val(),
        flagAtipicaInicial: $("#hddFlagAtipicaCA_GIAM_Med").val(),
        flagAtipica: valch("#chkHabilitadoGIAM_Med"),
        listaDataHistoricoConsumoAtipico: getDatosInformeListaHistoricoConsumosGIOCA_Med(),
        flagTuvoMesProcedimientoValido:$("#txtHflagTuvoMesProcedimientoValidoGIOCA_Med").val(),
        mesProcedimientoValido:$("#txtHmesProcedimientoValidoGIOCA_Med").val()
    };
    return data;
}

function getDatosInformeListaHistoricoConsumosGIOCA_Med() {
    var consumos = $("#tblHistoricoConsumosGIAMHC_Med").getGridParam("data");
    var listaConsumos = [];
    for (var i in consumos) {
        listaConsumos.push({
            idCorrRecfac: consumos[i].idCorrRecfac,
            idTipoPeriodoHistoricoT: consumos[i].idTipoPeriodoHistoricoT,
            idPeriodoMes: consumos[i].idPeriodoMes,
            descPeriodoMes: consumos[i].descPeriodoMes,
            idPeriodoAnio: consumos[i].idPeriodoAnio,
            idOrigenConsumoT: consumos[i].idOrigenConsumoT,
            descOrigenConsumoT: consumos[i].descOrigenConsumoT,
            volumenFacturado: consumos[i].volumenFacturado,
            flagReclamado: consumos[i].flagReclamado,
            idCorrReclamo: consumos[i].idCorrReclamo,
            flagRefacturadoNota: consumos[i].flagRefacturadoNota,
            flagRefacturadoPrefacturacion: consumos[i].flagRefacturadoPrefacturacion
        });
    }
    return listaConsumos;
}

function crearTablaHistorioConsumosGIOCA_Med() {
    var c = ['idCorrRecfac', 'idTipoPeriodoHistoricoT', 'idPeriodoMes', 'MES', 'A\xD1O',
        'idOrigenConsumoT', 'MODALIDAD FACTURACI\xD3N', 'VOLUMEN FACTURADO', 'flagReclamado', 'idCorrReclamo', 'flagRefacturado', 'RECLAMADO/REFACTURADO'];
    var cm = [
        {
            name: 'idCorrRecfac',
            index: 'idCorrRecfac',
            width: 100,
            align: 'center',
            sortable: false,
            hidden: true,
            key: true
        },
        {
            name: 'idTipoPeriodoHistoricoT',
            index: 'idTipoPeriodoHistoricoT',
            width: 100,
            align: 'center',
            sortable: false,
            hidden: true,
            key: true
        }, {
            name: 'idPeriodoMes',
            index: 'idPeriodoMes',
            width: 150,
            align: 'center',
            sortable: false,
            hidden: true
        }, {
            name: 'descPeriodoMes',
            index: 'descPeriodoMes',
            width: 100,
            align: 'left',
            sortable: false
        },
        {
            name: 'idPeriodoAnio',
            index: 'idPeriodoAnio',
            width: 80,
            align: 'center',
            sortable: false
        },
        {
            name: 'idOrigenConsumoT',
            index: 'idOrigenConsumoT',
            width: 100,
            align: 'center',
            sortable: false,
            hidden: true
        },
        {
            name: 'descOrigenConsumoT',
            index: 'descOrigenConsumoT',
            width: 160,
            align: 'center',
            sortable: false
        },
        {
            name: 'volumenFacturado',
            index: 'volumenFacturado',
            width: 120,
            align: 'right',
            sortable: false
        },
        {
            name: 'flagReclamado',
            index: 'flagReclamado',
            width: 80,
            align: 'right',
            sortable: false,
            hidden: true
        },
        {
            name: 'idCorrReclamo',
            index: 'idCorrReclamo',
            width: 80,
            align: 'right',
            sortable: false,
            hidden: true
        },
        {
            name: 'flagRefacturadoNota',
            index: 'flagRefacturadoNota',
            width: 80,
            align: 'right',
            sortable: false,
            hidden: true
        },
        {
            name: 'reclamadoRefacturado',
            index: 'reclamadoRefacturado',
            width: 180,
            align: 'center',
            sortable: false
        }
    ];
    var data = [];
    jQuery("#tblHistoricoConsumosGIAMHC_Med").jqGrid({
        data: data,
        datatype: "local",
        url: "clientArray",
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        height: 'auto',
        width: 680,
        rowNum: 100000,
        colNames: c,
        scrollrows: true,
        colModel: cm,
        pager: "#pTblHistoricoConsumosGIAMHC_Med",
        viewrecords: true,
        sortname: 'idCorrRecfac',
        sortorder: 'asc',
        caption: "HIST\xD3RICO DE CONSUMOS",
        shrinkToFit: false,
        pgbuttons: false,
        forceFit: false,
        pgtext: null
    });
//    $.addBtnImprimir("#tblHistoricoConsumosGIAMHC_Med");
}

function evaluarCHKHabilitadoGIAM_Med() {
    var ischk = valch("#chkHabilitadoGIAM_Med");
    var mensaje = "NO";
    if (ischk === true) {
        mensaje = "SI";
    }
    $("#idHabilitadoGIAM_Med").html(mensaje);
}
/*
function actualizarLecturaDiferenciaGIAM_Med() {
    var valorActual = $("#txtLecturaFinalLevantadaGIAM_Med").val();
    var valorAnterior = $("#lblLecturaInicialCriticadaGIAM_Med").val();
    $("#txtLecturaActualGIAMMI_Med").val(valorActual);
    $("#txtDiferenciaLecturasGIAMMI_Med").val(valorActual - valorAnterior);
}*/