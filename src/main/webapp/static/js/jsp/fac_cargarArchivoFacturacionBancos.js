function inicializar_fac_cargarArchivoFacturacionBancos(isCajeroCerrado, isUsuarioEsRecaudador, isUsuarioEsSupervisor, isCajaDiaAnteriorCerrada, isSave,
        isProcesado, mensajeGuardado, mensajeArchivoProcesado, idEntidadFinanciera, planillaEntidadFinanciera) {
    crearComponentesCAFB_Fac();
    asignarEventosCAFB_Fac();
    if (isProcesado)
        inicializarTabsCAFB_Fac();
    evaluarCierreCajeroCAFB_Fac(isCajeroCerrado, isUsuarioEsRecaudador, isUsuarioEsSupervisor, isCajaDiaAnteriorCerrada);
    verMensajeSaveProcesadoCargarArchivoReciboFacturacionCobradosPorBancos(isSave, isProcesado, mensajeGuardado, mensajeArchivoProcesado, idEntidadFinanciera, planillaEntidadFinanciera, '');
    habilitarComponenteFileCAFB_Fac(false);
}

function verMensajeSaveProcesadoCargarArchivoReciboFacturacionCobradosPorBancos(isSave, isProcesado, mensajeGuardado, mensajeArchivoProcesado, idEntidadFinanciera, planillaEntidadFinanciera, fechaPlanilla) {
    if (isSave) {
        if (isProcesado) {
            $("#mensajeInfoCAFB_Fac").html("<span class='lbinfo2'>" + mensajeArchivoProcesado + "</span>");
            asignarValorAC("#txtIdEntFinancieraCAFB_Fac", "#txtDescEntFinancieraCAFB_Fac", idEntidadFinanciera);
            $("#idEntidadFinancieraCAFB_Fac").val(idEntidadFinanciera);
            $("#descEntidadFinancieraCAFB_Fac").val($("#txtDescEntFinancieraCAFB_Fac").val());
            $("#planillaEntidadFinancieraCAFB_Fac").val(planillaEntidadFinanciera);
            $("#txtHFechaPlanillaCAFB_Fac").val(fechaPlanilla);
        } else {
            if (mensajeArchivoProcesado.length !== 0)
                $("#mensajeInfoCAFB_Fac").html("<span class='lbFracaso'>" + mensajeArchivoProcesado + "</span>");
        }
    } else {
        if (mensajeGuardado.length !== 0)
            $("#mensajeInfoCAFB_Fac").html("<span class='lbFracaso'>" + mensajeGuardado + "</span>");
    }
}

function imprimirResultadoCAFB_Fac(opt, boton) {
    var idEntidadFinanciera = $("#idEntidadFinancieraCAFB_Fac").val();
    var descEntidadFinanciera = $("#descEntidadFinancieraCAFB_Fac").val();
    var planillaEntidadFinanciera = $("#planillaEntidadFinancieraCAFB_Fac").val();
    if (idEntidadFinanciera !== '' && descEntidadFinanciera !== '' && planillaEntidadFinanciera !== '') {
        var parametros = {
            filename: "reporte",
            format: "pdf",
            nroReporte: opt,
            idEntidadFinanciera: idEntidadFinanciera,
            descEntidadFinanciera: descEntidadFinanciera,
            planillaEntidadFinanciera: planillaEntidadFinanciera
        };
        $.download('GenerarReporteRecibosPagadosPorEntidadesFinancieras.htm', $.param(parametros), boton, "mensajeCRC_Mac", "GENERANDO RECIBO", "RECIBO GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR RECIBO");
    } else {
        setMensaje("#mensajeInfoCAFB_Fac", "NO SE PUEDE IMPRIMIR REPORTE", MSG.FRACASO);
    }
}

function inicializarTabsCAFB_Fac() {
    crearComponentesTabsCAFB_Fac();
    asignarEventosTabsCAFB_Fac();
}

function crearComponentesTabsCAFB_Fac() {
    $("#tabsCAFB_Fac").crearTabs();
    $("#tabsResultadoObservadosCAFB_Fac").crearTabs();
    $("#btnPagarRecibosPorPagarCAFB_Fac").button();
    estilizaBoton("#btnPagarRecibosPorPagarCAFB_Fac", BTN.ACEPTAR);
    adcoui("#btnPagarRecibosPorPagarCAFB_Fac", false);
    $("#btnImprimirRecibosPorPagarCAFB_Fac").button();
    estilizaBoton("#btnImprimirRecibosPorPagarCAFB_Fac", BTN.IMPRIMIR);
    adcoui("#btnImprimirRecibosPorPagarCAFB_Fac", false);
    $("#btnPagarRecibosPagoDobleCAFB_Fac").button();
    estilizaBoton("#btnPagarRecibosPagoDobleCAFB_Fac", BTN.ACEPTAR);
    adcoui("#btnPagarRecibosPagoDobleCAFB_Fac", false);
    $("#btnImprimirRecibosPagoDobleCAFB_Fac").button();
    estilizaBoton("#btnImprimirRecibosPagoDobleCAFB_Fac", BTN.IMPRIMIR);
    adcoui("#btnImprimirRecibosPagoDobleCAFB_Fac", false);
    $("#btnPagarRecibosNoEncontradosCAFB_Fac").button();
    estilizaBoton("#btnPagarRecibosNoEncontradosCAFB_Fac", BTN.ACEPTAR);
    adcoui("#btnPagarRecibosNoEncontradosCAFB_Fac", false);
    $("#btnImprimirRecibosNoEncontradosCAFB_Fac").button();
    estilizaBoton("#btnImprimirRecibosNoEncontradosCAFB_Fac", BTN.IMPRIMIR);
    adcoui("#btnImprimirRecibosNoEncontradosCAFB_Fac", false);
    crearDialogMensajeConfirmacion("#dialog-confirmaRecibosPorPagarCAFB_Mac", null,
            function () {
                pagarRecibosAPagarCAFB_Fac();
            },
            null, "A CONTINUAC\xD3N SE PROCEDER\xC1 A PAGAR DICHOS RECIBOS. &#191; DESEA CONTINUAR ?");
    crearDialogMensajeConfirmacion("#dialog-confirmaRecibosPagoDobleCAFB_Mac", null,
            function () {
                registrarPagosDoblesCAFB_Fac();
            },
            null, "SE PROCEDER\xC1 A REGISTRAR LOS PAGOS DOBLES. &#191; DESEA CONTINUAR ?");
    crearDialogMensajeConfirmacion("#dialog-confirmaRecibosPagoNoEncontradoCAFB_Mac", null,
            function () {
                registrarPagosNoEncontradosCAFB_Fac();
            },
            null, "SE PROCEDER\xC1 A REGISTRAR LOS PAGOS NO ENCONTRADOS. &#191; DESEA CONTINUAR ?");
    selTab("#tabsCAFB_Fac", 0);
    adcoui("#btnImprimirPlanillaCAFB_Fac", true);
}

function asignarEventosTabsCAFB_Fac() {
    $("#btnPagarRecibosPorPagarCAFB_Fac").click(function () {
        evaluarRecibosParaEnviarCAFB_Fac("#tablaRecibosPorPagarCAFB_Fac", "NO HAY RECIBOS POR PAGAR", "#dialog-confirmaRecibosPorPagarCAFB_Mac");
    });
    $("#btnImprimirRecibosPorPagarCAFB_Fac").click(function () {
        imprimirResultadoCAFB_Fac(1, "btnImprimirRecibosPorPagarCAFB_Fac");
    });
    $("#btnPagarRecibosPagoDobleCAFB_Fac").click(function () {
        evaluarRecibosParaEnviarCAFB_Fac("#tablaRecibosPagoDobleCAFB_Fac", "NO HAY RECIBOS CON PAGO DOBLE", "#dialog-confirmaRecibosPagoDobleCAFB_Mac");
    });
    $("#btnImprimirRecibosPagoDobleCAFB_Fac").click(function () {
        imprimirResultadoCAFB_Fac(3, "btnImprimirRecibosPagoDobleCAFB_Fac");
    });
    $("#btnPagarRecibosNoEncontradosCAFB_Fac").click(function () {
        evaluarRecibosParaEnviarCAFB_Fac("#tablaRecibosNoEncontradosCAFB_Fac", "NO HAY PAGOS NO ENCONTRADOS", "#dialog-confirmaRecibosPagoNoEncontradoCAFB_Mac");
    });
    $("#btnImprimirRecibosNoEncontradosCAFB_Fac").click(function () {
        var listaRecibos = $("#tablaRecibosNoEncontradosCAFB_Fac").getRowData();
        imprimirResultadoCAFB_Fac(2, "btnImprimirRecibosNoEncontradosCAFB_Fac", listaRecibos);
    });
}

function mostrarResultadoImportarArchivoCAFB_Fac(resultadoArchivoEntidadFinanciera) {
    var listRecibosAPagar = resultadoArchivoEntidadFinanciera.listRecibosPorPagar;
    var listRecibosPagoDoble = resultadoArchivoEntidadFinanciera.listRecibosPagosDobles;
    var listRecibosYaProcesados = resultadoArchivoEntidadFinanciera.listRecibosYaProcesados;
    var listRecibosNoEncontrados = resultadoArchivoEntidadFinanciera.listRecibosNoEncontrados;
    var iPorPagar = resultadoArchivoEntidadFinanciera.montoPorPagar;
    var iPagosDobles = resultadoArchivoEntidadFinanciera.montoPagosDobles;
    var iNoEncontrados = resultadoArchivoEntidadFinanciera.montoNoEncontrados;
    var iYaProcesados = resultadoArchivoEntidadFinanciera.montoYaProcesados;
    var iTotalPlanilla = resultadoArchivoEntidadFinanciera.totalPlanilla;
    var iMontoRedondeo = resultadoArchivoEntidadFinanciera.montoRedondeoNoPagado;
    $("#tabsCAFB_Fac").show();
    /*RECIBOS A PAGAR*/
    if (listRecibosAPagar.length === 0) {
        setMensaje("#mensajeRecibosPorPagarCAFB_Fac", "NO SE ENCONTRARON RECIBOS A PAGAR", MSG.FRACASO);
        adcoui("#btnImprimirRecibosPorPagarCAFB_Fac", true);
    } else {
        setMensaje("#mensajeRecibosPorPagarCAFB_Fac", "SE ENCONTRARON " + listRecibosAPagar.length + " RECIBO(S) A PAGAR", MSG.INFO2);
        adcoui("#btnPagarRecibosPorPagarCAFB_Fac", true);
    }
    $("#tPorPagarCAFB_Fac").text("Por Pagar (" + listRecibosAPagar.length + ")");
    setListRecibosToTablaJQGridCAFB_Fac(listRecibosAPagar);
    $("#tablaRecibosPorPagarCAFB_Fac").jqGrid('setGridParam', {
        data: listRecibosAPagar
    });
    $("#tablaRecibosPorPagarCAFB_Fac").trigger('reloadGrid');
    /*RECIBOS PAGOS DOBLES*/
    if (listRecibosPagoDoble.length === 0) {
        setMensaje("#mensajeRecibosPagoDobleCAFB_Fac", "NO SE ENCONTRARON RECIBOS CON PAGO DOBLE", MSG.FRACASO);
        adcoui("#btnImprimirRecibosPagoDobleCAFB_Fac", true);
    } else {
        setMensaje("#mensajeRecibosPagoDobleCAFB_Fac", "SE ENCONTRARON " + listRecibosPagoDoble.length + " RECIBO(S) CON PAGO DOBLE", MSG.INFO2);
        adcoui("#btnPagarRecibosPagoDobleCAFB_Fac", true);
    }
    $("#tPagoDobleCAFB_Fac").text("Pagos Dobles (" + listRecibosPagoDoble.length + ")");
    setListRecibosToTablaJQGridCAFB_Fac(listRecibosPagoDoble);
    $("#tablaRecibosPagoDobleCAFB_Fac").jqGrid('setGridParam', {
        data: listRecibosPagoDoble
    });
    $("#tablaRecibosPagoDobleCAFB_Fac").trigger('reloadGrid');
    /*RECIBOS YA PROCESADOS*/
    if (listRecibosYaProcesados.length === 0) {
        setMensaje("#mensajeRecibosYaProcesadosCAFB_Fac", "NO SE ENCONTRARON RECIBOS YA PROCESADOS", MSG.FRACASO);
    } else {
        setMensaje("#mensajeRecibosYaProcesadosCAFB_Fac", "SE ENCONTRARON " + listRecibosYaProcesados.length + " RECIBO(S) YA PROCESADO(S)", MSG.INFO2);
    }
    $("#tObservadosCAFB_Fac").text("Observados (" + (listRecibosNoEncontrados.length + listRecibosYaProcesados.length) + ")");
    setListRecibosToTablaJQGridCAFB_Fac(listRecibosYaProcesados);
    $("#tablaRecibosYaProcesadosCAFB_Fac").jqGrid('setGridParam', {
        data: listRecibosYaProcesados
    });
    $("#tablaRecibosYaProcesadosCAFB_Fac").trigger('reloadGrid');
    /*RECIBOS NO ENCONTRADOS*/
    if (listRecibosNoEncontrados.length === 0) {
        setMensaje("#mensajeRecibosNoEncontradosCAFB_Fac", "TODOS LOS RECIBOS HAN SIDO ENCONTRADOS", MSG.INFO2);
        adcoui("#btnImprimirRecibosNoEncontradosCAFB_Fac", true);
    } else {
        setMensaje("#mensajeRecibosNoEncontradosCAFB_Fac", "EXISTEN " + listRecibosNoEncontrados.length + " RECIBO(S) NO ENCONTRADO(S)", MSG.FRACASO);
        adcoui("#btnPagarRecibosNoEncontradosCAFB_Fac", true);
    }
    $("#tYaProcesadosCAFB_Fac").text("Ya Procesados (" + listRecibosYaProcesados.length + ")");
    $("#tNoEncontradosCAFB_Fac").text("No Encontrados (" + listRecibosNoEncontrados.length + ")");
    setListRecibosToTablaJQGridCAFB_Fac(listRecibosNoEncontrados);
    $("#tablaRecibosNoEncontradosCAFB_Fac").jqGrid('setGridParam', {
        data: listRecibosNoEncontrados
    });
    $("#tablaResumenCAFB_Fac").show();
    $("#tablaRecibosNoEncontradosCAFB_Fac").trigger('reloadGrid');
    $("#lblMontoPorPagarCAFB_Fac").html(iPorPagar.toFixed(2));
    $("#lblMontoPagosDoblesCAFB_Fac").html(iPagosDobles.toFixed(2));
    $("#lblMontoYaProcesadosCAFB_Fac").html(iYaProcesados.toFixed(2));
    $("#lblMontoNoEncontradosCAFB_Fac").html(iNoEncontrados.toFixed(2));
    $("#lblMontoRedondeoNoPagadoCAFB_Fac").html(iMontoRedondeo.toFixed(2));
    $("#lblTotalPlanillaCAFB_Fac").html(iTotalPlanilla.toFixed(2));
    adco("#txtIdEntFinancieraCAFB_Fac", true);
    adcoui("#btnImprimirPlanillaCAFB_Fac", true);
}

function crearTablaRecibosAPagarCAFB_Fac() {
    var tabla = "#tablaRecibosPorPagarCAFB_Fac";
    var pie = "#ptablaRecibosPorPagarCAFB_Fac";
    var c = ['IdCorrRecFac', 'Suministro', 'Cod. Recibo', 'Periodo', 'Monto Pagado Recibo','Redondeo Aplicado', 'Fec.Pago', 'Fec.Vencimiento'];
    var cm = [{
            name: 'idCorrRecFac',
            index: 'idCorrRecFac',
            hidden: true,
            key: true
        },
        {
            name: 'numInscripcion',
            index: 'numInscripcion',
            width: 2,
            align: 'center'
        }, {
            name: 'codRecibo',
            index: 'codRecibo',
            width: 3,
            align: 'center',
            datatype: "string"
        }, {
            name: 'periodo',
            index: 'periodo',
            width: 2,
            align: 'center',
            datatype: "string"
        }, {
            name: 'montoRecibo',
            index: 'montoRecibo',
            width: 2,
            align: 'right'
        },{
            name: 'montoRedondeo',
            index: 'montoRedondeo',
            width: 1,
            align: 'right'
        }, {
            name: 'fechaPago',
            index: 'fechaPago',
            width: 3,
            align: 'center'
        }, {
            name: 'fechaVencimiento',
            index: 'fechaVencimiento',
            width: 3,
            align: 'center'
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 680,
        data: '',
        caption: 'Recibos A Pagar',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [10, 15, 20],
        pager: pie,
        rownumbers: true,
        viewrecords: true,
        viewGrid: true,
        hidegrid: false
    });
    $.addBtnImprimir(tabla);
    $.addFuncBuscar(tabla);
    $(tabla).trigger('reloadGrid');
}

function crearTablaRecibosPagoDobleCAFB_Fac() {
    var tabla = "#tablaRecibosPagoDobleCAFB_Fac";
    var pie = "#ptablaRecibosPagoDobleCAFB_Fac";
    var c = ['IdCorrRecFac', 'Suministro', 'Cod. Recibo', 'Periodo', 'Monto Recibo', 'Fec.Pago', 'Fec.Vencimiento'];
    var cm = [{
            name: 'idCorrRecFac',
            index: 'idCorrRecFac',
            hidden: true,
            key: true
        },
        {
            name: 'numInscripcion',
            index: 'numInscripcion',
            width: 2,
            align: 'center'
        }, {
            name: 'codRecibo',
            index: 'codRecibo',
            width: 3,
            align: 'center',
            datatype: "string"
        }, {
            name: 'periodo',
            index: 'periodo',
            width: 2,
            align: 'center',
            datatype: "string"
        }, {
            name: 'montoRecibo',
            index: 'montoRecibo',
            width: 2,
            align: 'right'
        }, {
            name: 'fechaPago',
            index: 'fechaPago',
            width: 3,
            align: 'center'
        }, {
            name: 'fechaVencimiento',
            index: 'fechaVencimiento',
            width: 3,
            align: 'center'
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 700,
        data: '',
        caption: 'Pagos Dobles',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [10, 15, 20],
        pager: pie,
        rownumbers: true,
        viewrecords: true,
        viewGrid: true,
        hidegrid: false
    });
    $.addBtnImprimir(tabla);
    $.addFuncBuscar(tabla);
    $(tabla).trigger('reloadGrid');
}

function crearTablaRecibosYaProcesadosCAFB_Fac() {
    var tabla = "#tablaRecibosYaProcesadosCAFB_Fac";
    var pie = "#ptablaRecibosYaProcesadosCAFB_Fac";
    var c = ['Suministro', 'Monto Pagado', 'Fec.Pago', 'Fec.Proceso', 'Observaci\xF3n'];
    var cm = [
        {
            name: 'numInscripcion',
            index: 'numInscripcion',
            width: 2,
            align: 'center'
        }, {
            name: 'montoRecibo',
            index: 'montoRecibo',
            width: 2,
            align: 'right'
        }, {
            name: 'fechaPago',
            index: 'fechaPago',
            width: 2,
            align: 'center'
        }, {
            name: 'fechaVencimiento',
            index: 'fechaVencimiento',
            width: 2,
            align: 'center'
        }, {
            name: 'motivoObservacion',
            index: 'motivoObservacion',
            width: 7,
            align: 'left'
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 650,
        data: '',
        caption: 'Recibos Ya Procesados',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [10, 15, 20],
        pager: pie,
        rownumbers: true,
        viewrecords: true,
        viewGrid: true,
        hidegrid: false
    });
    $.addBtnImprimir(tabla);
    $.addFuncBuscar(tabla);
    $(tabla).trigger('reloadGrid');
}

function crearTablaRecibosNoEncontradosCAFB_Fac() {
    var tabla = "#tablaRecibosNoEncontradosCAFB_Fac";
    var pie = "#ptablaRecibosNoEncontradosCAFB_Fac";
    var c = ['Suministro', 'No Procesado', 'Fec.Pago', 'Observaci\xF3n'];
    var cm = [{
            name: 'numInscripcion',
            index: 'numInscripcion',
            width: 2,
            align: 'center'
        }, {
            name: 'montoRecibo',
            index: 'montoRecibo',
            width: 2,
            align: 'right'
        }, {
            name: 'fechaPago',
            index: 'fechaPago',
            width: 3,
            align: 'center'
        }, {
            name: 'motivoObservacion',
            index: 'motivoObservacion',
            width: 9,
            align: 'left'
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 650,
        data: '',
        caption: 'Recibos No Encontrados',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [10, 15, 20],
        pager: pie,
        rownumbers: true,
        viewrecords: true,
        viewGrid: true,
        hidegrid: false
    });
    $.addBtnImprimir(tabla);
    $.addFuncBuscar(tabla);
    $(tabla).trigger('reloadGrid');
}

function evaluarRecibosParaEnviarCAFB_Fac(tabla, mensaje, dialog) {
    var data = $(tabla).getGridParam('data');
    var idEntidadFinancieraT = $("#idEntidadFinancieraCAFB_Fac").val();
    var planillaEntidadFinanciera = $("#planillaEntidadFinancieraCAFB_Fac").val();

    if (data.length === 0) {
        setMensaje("#mensajeInfoCAFB_Fac", mensaje, MSG.FRACASO);
        return;
    } else if (idEntidadFinancieraT === '' || planillaEntidadFinanciera === '') {
        setMensaje("#mensajeInfoCAFB_Fac", "FALTAN DATOS: INDICAR ENTIDAD FINANCIERA O SELECCIONAR PLANILLA", MSG.FRACASO);
        return;
    }
    $(dialog).dialog("open");
}

function pagarRecibosAPagarCAFB_Fac() {
    var data = $("#tablaRecibosPorPagarCAFB_Fac").getGridParam('data');
    var idEntidadFinancieraT = $("#idEntidadFinancieraCAFB_Fac").val();
    var planillaEntidadFinanciera = $("#planillaEntidadFinancieraCAFB_Fac").val();
    var listaRecibos = [];
    var exito = false;
    for (var i in data) {
        var recibo = {
            idCorrRecFac: data[i].idCorrRecFac,
            numInscripcion: data[i].numInscripcion,
            fechaPago: data[i].fechaPago,
            montoRecibo: data[i].montoRecibo,
            montoRedondeo: data[i].montoRedondeo
        };
        listaRecibos.push(recibo);
    }

    ajaxGeneral("pagarRecibosFacturacionPorEntidadFinanciera.htm", {
        idEntidadFinancieraT: idEntidadFinancieraT,
        planillaEntidadFinanciera: planillaEntidadFinanciera,
        recibosAPagar: JSON.stringify(listaRecibos)
    }, function () {
        adcoui("#btnPagarRecibosPorPagarCAFB_Fac", false);
        adcoui("#btnImprimirRecibosPorPagarCAFB_Fac", false);
        adco("#txtIdEntFinancieraCAFB_Fac", false);
        adcoui("#btnImprimirPlanillaCAFB_Fac", false);
        $("#infoTablaRecibosPorPagarCAFB_Fac").hide();
        setMensaje("#mensajeInfoCAFB_Fac", "PAGANDO RECIBOS. ESPERE POR FAVOR ...", MSG.INFO);
        setMensaje("#mensajeRecibosPorPagarCAFB_Fac", "", MSG.INFO);
        $("#tabsCAFB_Fac").tabs({disabled: [1, 2]});
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    setMensaje("#mensajeInfoCAFB_Fac", mensaje, MSG.INFO2);
                    if (data !== null && data !== undefined && data.length > 0) {
                        var datare = JSON.parse(data);
                        var noPagados = seleccionarRecibosNoPagados('#tablaRecibosPorPagarCAFB_Fac', datare);
                    }
                    var msje = "RECIBOS PAGADOS: " + (listaRecibos.length - noPagados);
                    if (noPagados > 0) {
                        $("#infoTablaRecibosPorPagarCAFB_Fac").show();
                        msje += ". RECIBOS NO PAGADOS: " + noPagados;
                    }
                    exito = true;
                    setMensaje("#mensajeRecibosPorPagarCAFB_Fac", msje, MSG.INFO2);
                }, function (mensaje, data) {
            $("#mensajeInfoCAFB_Fac").html(mensaje);
            if (data !== null && data !== undefined && data.length > 0) {
                var datare = JSON.parse(data);
                var noPagados = seleccionarRecibosNoPagados('#tablaRecibosPorPagarCAFB_Fac', datare);
                $("#infoTablaRecibosPorPagarCAFB_Fac").show();
            }
            setMensaje("#mensajeRecibosPorPagarCAFB_Fac", "RECIBOS NO PAGADOS: " + noPagados, MSG.FRACASO);
        }, function (mensaje) {
            $("#mensajeInfoCAFB_Fac").html(mensaje);
        });
    }, function () {
    }, function () {
        adcoui("#btnPagarRecibosPorPagarCAFB_Fac", !exito);
        adcoui("#btnImprimirRecibosPorPagarCAFB_Fac", exito);
        adco("#txtIdEntFinancieraCAFB_Fac", true);
        adcoui("#btnImprimirPlanillaCAFB_Fac", true);
        $("#tabsCAFB_Fac").tabs({disabled: []});
    });
}

function registrarPagosDoblesCAFB_Fac() {
    var data = $("#tablaRecibosPagoDobleCAFB_Fac").getGridParam('data');
    var idEntidadFinancieraT = $("#idEntidadFinancieraCAFB_Fac").val();
    var planillaEntidadFinanciera = $("#planillaEntidadFinancieraCAFB_Fac").val();
    var listaRecibos = [];
    var exito = false;
    for (var i in data) {
        var recibo = {
            idCorrRecFac: data[i].idCorrRecFac,
            numInscripcion: data[i].numInscripcion,
            monto: data[i].montoRecibo,
            fechaPago: data[i].fechaPago
        };
        listaRecibos.push(recibo);
    }

    ajaxGeneral("registrarPagosDobles.htm", {
        idEntidadFinancieraT: idEntidadFinancieraT,
        planillaEntidadFinanciera: planillaEntidadFinanciera,
        recibosPagoDoble: JSON.stringify(listaRecibos)
    }, function () {
        adcoui("#btnPagarRecibosPagoDobleCAFB_Fac", false);
        adcoui("#btnImprimirRecibosPagoDobleCAFB_Fac", false);
        adco("#txtIdEntFinancieraCAFB_Fac", false);
        adcoui("#btnImprimirPlanillaCAFB_Fac", false);
        $("#infoTablaRecibosPagoDobleCAFB_Fac").hide();
        setMensaje("#mensajeInfoCAFB_Fac", "REGISTRANDO PAGOS DOBLES. ESPERE POR FAVOR ...", MSG.INFO);
        setMensaje("#mensajeRecibosPagoDobleCAFB_Fac", "", MSG.INFO);
        $("#tabsCAFB_Fac").tabs({disabled: [0, 2]});
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    setMensaje("#mensajeInfoCAFB_Fac", mensaje, MSG.INFO2);
                    var datare = JSON.parse(data);
                    var noPagados = seleccionarRecibosNoPagados('#tablaRecibosPagoDobleCAFB_Fac', datare);
                    var msje = "PAGOS DOBLES REGISTRADOS: " + (listaRecibos.length - noPagados);
                    if (noPagados > 0) {
                        $("#infoTablaRecibosPagoDobleCAFB_Fac").show();
                        msje += ". PAGOS DOBLES NO REGISTRADOS: " + noPagados;
                    }
                    setMensaje("#mensajeRecibosPagoDobleCAFB_Fac", msje, MSG.INFO2);
                    exito = true;
                }, function (mensaje, data) {
            $("#mensajeInfoCAFB_Fac").html(mensaje);
            var datare = JSON.parse(data);
            var noPagados = seleccionarRecibosNoPagados('#tablaRecibosPagoDobleCAFB_Fac', datare);
            setMensaje("#mensajeRecibosPagoDobleCAFB_Fac", "PAGOS DOBLES NO REGISTRADOS: " + noPagados, MSG.FRACASO);
            $("#infoTablaRecibosPagoDobleCAFB_Fac").show();
        }, function (mensaje) {
            $("#mensajeInfoCAFB_Fac").html(mensaje);
        });
    }, function () {
    }, function () {
        adcoui("#btnPagarRecibosPagoDobleCAFB_Fac", !exito);
        adcoui("#btnImprimirRecibosPagoDobleCAFB_Fac", exito);
        adco("#txtIdEntFinancieraCAFB_Fac", true);
        adcoui("#btnImprimirPlanillaCAFB_Fac", true);
        $("#tabsCAFB_Fac").tabs({disabled: []});
    });
}

function seleccionarRecibosNoPagados(tabla, data) {
    var noPagados = 0;
    for (var i in data) {
        if (!data[i].flagPago) {
            $(tabla).setRowData(data[i].idCorrRecFac, {}, {background: '#FF9900'});
            noPagados++;
        }
    }
    return noPagados;
}

function crearComponentesCAFB_Fac() {
    $("#btnMostrarCodigosCAFB_Fac").button();
    estilizaBoton("#btnMostrarCodigosCAFB_Fac", BTN.BUSCAR);
    $("#btnImprimirPlanillaCAFB_Fac").button();
    estilizaBoton("#btnImprimirPlanillaCAFB_Fac", BTN.IMPRIMIR);
    adcoui("#btnImprimirPlanillaCAFB_Fac", false);
    estilizaFileInput($("#archivoSubirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras"));
    cargaDataAutoComp(listas.entidadesFinancieras, "#txtIdEntFinancieraCAFB_Fac", "#txtDescEntFinancieraCAFB_Fac", "#archivoSubirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras", null, 1, '5002');
    crearTablasResultadosCAFB_Fac();
    $("#tablaResumenCAFB_Fac").hide();
}

function asignarEventosCAFB_Fac() {
    $("#archivoSubirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras").change(function (e) {
        leerArchivoAjaxCAFB_Fac();
    });

    $("#txtIdEntFinancieraCAFB_Fac").blur(function () {
        habilitarComponenteFileCAFB_Fac(isNotVacio($(this).val()));
    });

    $("#btnImprimirPlanillaCAFB_Fac").click(function () {
        imprimirPlanillaCAFB_Fac();
    });

    $("#txtIdEntFinancieraCAFB_Fac").focus();
}

function evaluarCierreCajeroCAFB_Fac(isCajeroCerrado, isUsuarioEsRecaudador, isUsuarioEsSupervisor, isCajaDiaAnteriorCerrada) {
    var modo = false;
    if (eval(isCajeroCerrado)) {
        $("#mensajeInfoCAFB_Fac").html("<span class='lbFracaso'>YA SE EFECTU&Oacute; CIERRE DE CAJA</span>");
    } else if (isUsuarioEsRecaudador !== "true") {
        $("#mensajeInfoCAFB_Fac").html("<span class='lbFracaso'>" + isUsuarioEsRecaudador + "</span>");
    } else if (isUsuarioEsSupervisor !== "true") {
        $("#mensajeInfoCAFB_Fac").html("<span class='lbFracaso'>" + isUsuarioEsSupervisor + "</span>");
    } else if (isCajaDiaAnteriorCerrada !== "true") {
        $("#mensajeInfoCAFB_Fac").html("<span class='lbFracaso'>" + isCajaDiaAnteriorCerrada + "</span>");
    } else {
        $("#mensajeInfoCAFB_Fac").html("<span class='lbinfo'>ABRIR ARCHIVO DE RECIBOS DE FACTURACI&Oacute;N COBRADOS POR BANCOS</span>");
        modo = true;
    }
    adco("#txtIdEntFinancieraCAFB_Fac", modo);
}

function setListRecibosToTablaJQGridCAFB_Fac(listRecibos) {
    for (var i in listRecibos) {
        listRecibos[i].montoRecibo = (listRecibos[i].montoRecibo).toFixed(2);
    }
}

function leerArchivoAjaxCAFB_Fac() {
    if (!verificarContinuaSubidaCAFB_Fac()) {
        return;
    }
    var files = document.getElementById('archivoSubirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras').files;
    if (!files.length) {
        setMensaje("#mensajeInfoCAFB_Fac", "POR FAVOR DEBE SELECIONAR EL ARCHIVO A PROCESAR", MSG.FRACASO);
        $("#txtIdEntFinancieraCAFB_Fac").focus();
        return;
    }
    var file = files[0];
    var formatoArchivo = file.name.substring(file.name.lastIndexOf(".") + 1, file.name.length);
    if (formatoArchivo.toUpperCase() === FORMATO_ARCHIVO_BANCOS.TXT) {
        //*Lectura Completa del Archivo*//        
        var longitudTotal = file.size;
        var buffer = 1000;
        var blob = null;
        var continuarLectura = true;
        var partes = Math.ceil(longitudTotal / buffer);
        var readers = new Array();
        var idEntidadFinanciera = $("#txtIdEntFinancieraCAFB_Fac").val().trim();
        var planillaEntFinanciera = file.name.split('.').shift();
        for (var k = 1; k <= partes; k++) {
            readers[k] = new FileReader();
        }
        $("#progressUploadCAFB_Fac").data("parte", "0");
        $("#progressUploadCAFB_Fac").data("partes", partes);
        $.ajax({
            url: "seguridadComercial/uploadArchivoEntidadesFinancieras.htm",
            type: 'POST',
            data: {
                idEntidadFinanciera: idEntidadFinanciera,
                planillaEntidadFinanciera: planillaEntFinanciera,
                partes: partes,
                extension: file.name.split('.').pop().toLowerCase()
            },
            beforeSend: function (xhr) {
                habilitarComponenteFileCAFB_Fac(false);
                setMensaje("#mensajeInfoCAFB_Fac", "PROCESANDO EL ARCHIVO SELECCIONADO. ESPERE POR FAVOR...", MSG.INFO);
                adco("#txtIdEntFinancieraCAFB_Fac", false);
                adcoui("#btnImprimirPlanillaCAFB_Fac", false);
                $("#progressUploadCAFB_Fac").val("0");
                $("#lblpuCAFB_Fac").text("0%");
                limpiarTablasResultadosCAFB_Fac();
                habilitarBotonesPagarImprimirCAFB_Fac(false);
                limpiarMensajesPestaniasCAFB_Fac();
            },
            success: function (data, textStatus, jqXHR) {
                var nombreArchivo = data;
                for (var i = 0, parte = 1; parte <= partes && continuarLectura; i += buffer, parte++) {
                    blob = file.slice(i, i + buffer);
                    readers[parte].parte = parte;
                    readers[parte].partes = partes;
                    readers[parte].onloadend = function (evt) {
                        var target = evt.target;
                        if (target.readyState === FileReader.DONE) {
                            var opciones = {
                                url: "seguridadComercial/uploadArchivoEntidadesFinancieras1.htm",
                                type: 'POST',
                                data: {
                                    idEntidadFinanciera: idEntidadFinanciera,
                                    planillaEntidadFinanciera: planillaEntFinanciera,
                                    nombre: nombreArchivo,
                                    datos: target.result.replace(/^[^,]*,/, ''),
                                    parte: evt.target.parte - 1,
                                    partes: evt.target.partes
//                                    final1: ((evt.target.parte + 1) > partes)
                                },
                                success: function (data, textStatus, jqXHR) {
                                    $("#progressUploadCAFB_Fac").data("parte", parseInt($("#progressUploadCAFB_Fac").data("parte")) + 1);
                                    var avance = Math.round((Number($("#progressUploadCAFB_Fac").data("parte")) * 100) / Number($("#progressUploadCAFB_Fac").data("partes")));
                                    $("#progressUploadCAFB_Fac").val(avance);
                                    $("#lblpuCAFB_Fac").text("" + avance + "%");
                                    continuarLectura = Boolean(data);
                                    try {
                                        var rptaFinal = JSON.parse(data);
                                        var isSave = rptaFinal.subidaExitosa;
                                        var isProcesado = rptaFinal.archivoProcesado;
                                        var mensajeGuardado = rptaFinal.mensaje;
                                        var mensajeArchivoProcesado = rptaFinal.mensajeArchivoProcesado;
                                        var resultadoArchivoEntidadFinanciera = rptaFinal.toResultadoArchivoCobradoEntidadFinanciera;
                                        var fechaPlanilla = rptaFinal.fechaPlanilla;
                                        verMensajeSaveProcesadoCargarArchivoReciboFacturacionCobradosPorBancos(isSave, isProcesado, mensajeGuardado, mensajeArchivoProcesado, idEntidadFinanciera, planillaEntFinanciera, fechaPlanilla);
                                        if (isProcesado) {
                                            inicializarTabsCAFB_Fac();
                                            mostrarResultadoImportarArchivoCAFB_Fac(resultadoArchivoEntidadFinanciera);
                                        } else if (isProcesado !== null && isProcesado !== undefined) {
                                            setMensaje("#mensajeInfoCAFB_Fac", isNotVacio(mensajeArchivoProcesado) ? mensajeArchivoProcesado : mensajeGuardado, MSG.FRACASO);
                                            adco("#txtIdEntFinancieraCAFB_Fac", true);
                                        }
                                    } catch (e) {
//                                        setMensaje("#mensajeInfoCAFB_Fac", "OCURRIO UN ERROR AL PROCESAR ARCHIVO", MSG.FRACASO);
                                    }
                                },
                                error: function (jqXHR, textStatus, errorThrown) {
                                    continuarLectura = false;
                                    for (var k = 1; k < partes; k++) {
                                        readers[k] = null;
                                    }
                                    ajaxEjecutando = false;
                                    setMensaje("#mensajeInfoCAFB_Fac", "OCURRIO UN ERROR AL PROCESAR ARCHIVO", MSG.FRACASO);
                                },
                                complete: function () {
                                    ajaxEjecutando = false;
                                }
                            };
                            ajaxPool.push(opciones);
                        }
                    };
                    readers[parte].readAsDataURL(blob);
                }
                //*Fin Lectura Completa del Archivo*//
            }
        });
    } else {
        setMensaje("#mensajeInfoCAFB_Fac", "EL FORMATO DEL ARCHIVO SELECCIONADO ES INCORRECTO. DEBE SER FORMATO " + FORMATO_ARCHIVO_BANCOS.TXT, MSG.FRACASO);
    }
}

function ejecutarAjax(opciones) {
    $.ajax(opciones);
}

function verificarContinuaSubidaCAFB_Fac() {
    var idEntidadFinanciera = $("#txtIdEntFinancieraCAFB_Fac").val();
    if (!isNotVacio(idEntidadFinanciera)) {
        setMensaje("#mensajeInfoCAFB_Fac", "POR FAVOR SELECCIONE LA ENTIDAD FINANCIERA PARA CONTINUAR", MSG.FRACASO);
        $("#txtIdEntFinancieraCAFB_Fac").focus();
        return false;
    } else {
        return true;
    }
}

function habilitarComponenteFileCAFB_Fac(modo) {
    $("#archivoSubirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras").parent("div").css({opacity: modo ? '' : 0.4});
    adco("#archivoSubirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras", modo);
}

function limpiarTablasResultadosCAFB_Fac() {
    $("#tablaRecibosPorPagarCAFB_Fac").clearGridData();
    $("#tPorPagarCAFB_Fac").text("Por Pagar");
    $("#tablaRecibosPagoDobleCAFB_Fac").clearGridData();
    $("#tPagoDobleCAFB_Fac").text("Pagos Dobles");
    $("#tObservadosCAFB_Fac").text("Observados");
    $("#tablaRecibosYaProcesadosCAFB_Fac").clearGridData();
    $("#tYaProcesadosCAFB_Fac").text("Ya Procesados");
    $("#tablaRecibosNoEncontradosCAFB_Fac").clearGridData();
    $("#tNoEncontradosCAFB_Fac").text("No Encontrados");
    $("#lblMontoPorPagarCAFB_Fac").html("0.00");
    $("#lblMontoPagosDoblesCAFB_Fac").html("0.00");
    $("#lblMontoYaProcesadosCAFB_Fac").html("0.00");
    $("#lblMontoNoEncontradosCAFB_Fac").html("0.00");
    $("#lblMontoRedondeoNoPagadoCAFB_Fac").html("0.00");
    $("#lblTotalPlanillaCAFB_Fac").html("0.00");
}

function crearTablasResultadosCAFB_Fac() {
    crearTablaRecibosAPagarCAFB_Fac();
    crearTablaRecibosPagoDobleCAFB_Fac();
    crearTablaRecibosYaProcesadosCAFB_Fac();
    crearTablaRecibosNoEncontradosCAFB_Fac();
}

function registrarPagosNoEncontradosCAFB_Fac() {
    var data = $("#tablaRecibosNoEncontradosCAFB_Fac").getGridParam('data');
    var idEntidadFinancieraT = $("#idEntidadFinancieraCAFB_Fac").val();
    var planillaEntidadFinanciera = $("#planillaEntidadFinancieraCAFB_Fac").val();
    var listaNoEncontrados = [];
    var exito = false;
    for (var i in data) {
        var recibo = {
            numInscripcion: data[i].numInscripcion,
            monto: data[i].montoRecibo,
            fechaPago: data[i].fechaPago
        };
        listaNoEncontrados.push(recibo);
    }

    ajaxGeneral("registrarPagosNoEncontrados.htm", {
        idEntidadFinancieraT: idEntidadFinancieraT,
        planillaEntidadFinanciera: planillaEntidadFinanciera,
        listaNoEncontrados: JSON.stringify(listaNoEncontrados)
    }, function () {
        adcoui("#btnPagarRecibosNoEncontradosCAFB_Fac", false);
        adcoui("#btnImprimirRecibosNoEncontradosCAFB_Fac", false);
        adco("#txtIdEntFinancieraCAFB_Fac", false);
        adcoui("#btnImprimirPlanillaCAFB_Fac", false);
        $("#infoTablaRecibosPagosNoEncontradosCAFB_Fac").hide();
        setMensaje("#mensajeInfoCAFB_Fac", "REGISTRANDO PAGOS NO ENCONTRADOS. ESPERE POR FAVOR ...", MSG.INFO);
        setMensaje("#mensajeRecibosNoEncontradosCAFB_Fac", "", MSG.INFO);
        $("#tabsCAFB_Fac").tabs({disabled: [0, 1]});
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    setMensaje("#mensajeInfoCAFB_Fac", mensaje, MSG.INFO2);
                    var datare = JSON.parse(data);
                    var noPagados = seleccionarRecibosNoPagados('#tablaRecibosNoEncontradosCAFB_Fac', datare);
                    var msje = "PAGOS PROCESADOS: " + (listaNoEncontrados.length - noPagados);
                    if (noPagados > 0) {
                        $("#infoTablaRecibosPagosNoEncontradosCAFB_Fac").show();
                        msje += ". PAGOS NO ENCONTRADOS NO REGISTRADOS: " + noPagados;
                    }
                    setMensaje("#mensajeRecibosNoEncontradosCAFB_Fac", msje, MSG.INFO2);
                    exito = true;
                }, function (mensaje, data) {
            $("#mensajeInfoCAFB_Fac").html(mensaje);
            var datare = JSON.parse(data);
            var noPagados = seleccionarRecibosNoPagados('#tablaRecibosNoEncontradosCAFB_Fac', datare);
            setMensaje("#mensajeRecibosNoEncontradosCAFB_Fac", "PAGOS NO ENCONTRADOS NO REGISTRADOS: " + noPagados, MSG.FRACASO);
            $("#infoTablaRecibosPagosNoEncontradosCAFB_Fac").show();
        }, function (mensaje) {
            $("#mensajeInfoCAFB_Fac").html(mensaje);
        });
    }, function () {
    }, function () {
        adcoui("#btnPagarRecibosNoEncontradosCAFB_Fac", !exito);
        adcoui("#btnImprimirRecibosNoEncontradosCAFB_Fac", exito);
        adco("#txtIdEntFinancieraCAFB_Fac", true);
        adcoui("#btnImprimirPlanillaCAFB_Fac", true);
        $("#tabsCAFB_Fac").tabs({disabled: []});
    });
}

function habilitarBotonesPagarImprimirCAFB_Fac(modo) {
    adcoui("#btnPagarRecibosPorPagarCAFB_Fac", modo);
    adcoui("#btnImprimirRecibosPorPagarCAFB_Fac", modo);
    adcoui("#btnPagarRecibosPagoDobleCAFB_Fac", modo);
    adcoui("#btnImprimirRecibosPagoDobleCAFB_Fac", modo);
    adcoui("#btnPagarRecibosNoEncontradosCAFB_Fac", modo);
    adcoui("#btnImprimirRecibosNoEncontradosCAFB_Fac", modo);
}

function limpiarMensajesPestaniasCAFB_Fac() {
    setMensaje("#mensajeRecibosPorPagarCAFB_Fac", "", MSG.INFO);
    setMensaje("#mensajeRecibosPagoDobleCAFB_Fac", "", MSG.INFO);
    setMensaje("#mensajeRecibosYaProcesadosCAFB_Fac", "", MSG.INFO);
    setMensaje("#mensajeRecibosNoEncontradosCAFB_Fac", "", MSG.INFO);
}

function imprimirPlanillaCAFB_Fac() {
    var idEntidadFinancieraT = $("#idEntidadFinancieraCAFB_Fac").val();
    var planillaEntidadFinanciera = $("#planillaEntidadFinancieraCAFB_Fac").val();
    var descEntidadFinancieraT = $("#txtDescEntFinancieraCAFB_Fac").val();
    var fechaPlanilla = $("#txtHFechaPlanillaCAFB_Fac").val();
    if (idEntidadFinancieraT !== '' && descEntidadFinancieraT !== '' && planillaEntidadFinanciera !== '' && fechaPlanilla !== '') {
        var dataReport = {
            filename: "reporte",
            format: "pdf",
            nro_rep: 7,
            parametros: JSON.stringify([
                {key:"id_entidad_financiera_t", value: idEntidadFinancieraT, tipoDato: TIPO_DATO.STRING},
                {key:"desc_entidad_financiera_t", value: descEntidadFinancieraT, tipoDato: TIPO_DATO.STRING},
                {key:"fecha_planilla", value: fechaPlanilla, tipoDato: TIPO_DATO.DATE}
            ])
        };
        console.log(dataReport);
        $.download('GenerarReporteRecaudacion.htm', $.param(dataReport), "btnImprimirPlanillaCAFB_Fac", "mensajeInfoCAFB_Fac", "GENERANDO PLANILLA", "PLANILLA GENERADA CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR PLANILLA");
    }else{
        setMensaje("#mensajeInfoCAFB_Fac", "PLANILLA DE BANCO NO HA SIDO CARGADA, REVISE POR FAVOR.", MSG.FRACASO);
    }
}