/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
/*
 *
 montos negociables 
 suma de todos los recibos pendientes (inc notas), rf	--- pendientes
 
 monto no negociable
 judiciales
 suma de todos los judiciales y que el proceso no ha terminado
 en reclamo
 suma de todos los reclamo y que el proceso no ha sido resuelto
 
 monto en saneamiento
 suma de todos los recibos que estan en saneamiento
 
 cargos a facturar
 suma de cargos pendientes
 */

var tablaCC_Mac = "#listCC_Mac";
var tablaCargosPorFacturarCC_Mac = "#listCargosPorFacturarCC_Mac";

function inicializar_mac_cuentaCorriente() {
    crearComponentesCC_Mac();
    asignarEventosCC_Mac();
    iniciarCC_Mac();
}

function adBtnsVerCC_Mac(visible) {
    adcoui("#btnVerDetalleCC_Mac", visible);
    adcoui("#btnVerCompComerCC_Mac", visible);
    adcoui("#btnVerFichaCatCC_Mac", visible);
    adcoui("#btnVerHistLectCC_Mac", visible);
    adcoui("#btnFacturarCargosCC_Mac", visible);
    adcoui("#btnVerHistFactCC_Mac", visible);
    adcoui("#btnVerHistReFactCC_Mac", visible);
    adcoui("#btnVerCtaCteCC_Mac", visible);
    adcoui("#btnVerCtaCteCCExcel_Mac", visible);
    adcoui("#btnVerHistCortesReaperturasCC_Mac", visible);
    adcoui("#btnVerHistMedidoresCC_Mac", visible);
    adcoui("#btnVerHistOcurrenciasFacturacionCC_Mac", visible);
    adcoui("#btnVerHistRecCC_Mac", visible);
    adcoui("#btnVerCroPagConvCC_Mac", visible);
    adcoui("#btnVerContratoCC_Mac", visible);
    adcoui("#btnImprimirTicketCC_Mac", visible);
    adcoui("#btnVerHistAccionesCC_Mac", visible);
    adcoui("#btnVerHistProgCortesCC_Mac", visible);
    adcoui("#btnImprimirFormato2CC_Mac", visible);
}

function crearComponentesCC_Mac() {
    $("#btnRecargarCC_Mac").button();
    $("#btnCerrarCC_Mac").button();
    $("#btnBuscarCC_Mac").button();
    $("#btnBuscarAvanzadaCC_Mac").button();
    $("#btnVerDetalleCC_Mac").button();
    $("#btnVerCompComerCC_Mac").button();
    $("#btnVerFichaCatCC_Mac").button();
    $("#btnVerHistLectCC_Mac").button();
    $("#btnFacturarCargosCC_Mac").button();
    $("#btnVerHistFactCC_Mac").button();
    $("#btnVerHistReFactCC_Mac").button();
    $("#btnVerCtaCteCC_Mac").button();
    $("#btnImprimirFormato2CC_Mac").button();
    $("#btnVerCtaCteCCExcel_Mac").button();
    $("#btnVerHistCortesReaperturasCC_Mac").button();
    $("#btnVerHistMedidoresCC_Mac").button();
    $("#btnVerHistOcurrenciasFacturacionCC_Mac").button();
    $("#btnVerHistRecCC_Mac").button();
    $("#btnVerCroPagConvCC_Mac").button();
    $("#btnVerContratoCC_Mac").button();
    $("#btnImprimirTicketCC_Mac").button();
    $("#btnVerHistAccionesCC_Mac").button();
    $("#btnVerHistProgCortesCC_Mac").button();
    $("#btnImprime").button();
    estilizaBoton("#btnBuscarCC_Mac", BTN.BUSCAR);
    estilizaBoton("#btnBuscarAvanzadaCC_Mac", BTN.BUSCAR);
    estilizaBoton("#btnCerrarCC_Mac", BTN.CANCELAR);
    estilizaBoton("#btnFacturarCargosCC_Mac", BTN.GENERAR);
    estilizaBoton("#btnRecargarCC_Mac", BTN.ACTUALIZAR_RECARGAR);
    estilizaBoton("#btnVerDetalleCC_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnVerCompComerCC_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnVerFichaCatCC_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnVerHistLectCC_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnVerHistFactCC_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnVerHistReFactCC_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnVerCtaCteCC_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnImprimirFormato2CC_Mac",BTN.IMPRIMIR);
    estilizaBoton("#btnVerCtaCteCCExcel_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnVerHistCortesReaperturasCC_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnVerHistMedidoresCC_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnVerHistOcurrenciasFacturacionCC_Mac",BTN.IMPRIMIR);
    estilizaBoton("#btnVerHistRecCC_Mac", BTN.GENERAR);
    estilizaBoton("#btnVerCroPagConvCC_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnVerContratoCC_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnImprimirTicketCC_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnVerHistAccionesCC_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnVerHistProgCortesCC_Mac", BTN.IMPRIMIR);

    saltoSiguiente("#txtNumInscripcionCC_Mac", "#btnBuscarCC_Mac", 'num');
    buscaEscogeSuministro({
        input: '#txtNumInscripcionCC_Mac',
        btn: '#btnBuscarCC_Mac'
    });
    crearDialogMensajeConfirmacion("#dialog-cerrarCC_Mac", null, function () {
        cerrarPestania();
    }, null, "&#191;DESEA CERRAR LA VENTANA DE CUENTA CORRIENTE?");

    crearDialogMensajeConfirmacion("#dialog-facturarCargosCC_Mac", function () {
        adButtonDialog({
            dialog: "#dialog-facturarCargosCC_Mac",
            buttonText: "FACTURAR",
            habilitado: true
        });
    }, verificarFacturarCargosCC_Mac, function () {
        $("#dialog-facturarCargosCC_Mac").dialog("close");
    }, null, 700, 415, "FACTURAR", "CERRAR", false, "FACTURAR CARGOS DE SUMINISTRO");

    crearDialogMensajeConfirmacion("#dialog-confirmaFacturarCargosCC_Mac", function () {
        actualizarMontosCargosPorFacturarCC_Mac();
        adButtonDialog({
            dialog: "#dialog-confirmaFacturarCargosCC_Mac",
            buttonText: "ACEPTAR",
            habilitado: true
        });
    }, facturarCargosCC_Mac,
            function () {
                $("#dialog-confirmaFacturarCargosCC_Mac").dialog("close");
            }, null, null, null, null, null, false);

    crearDialog({
        div: "#dialog-opcRepHistRecCC_Mac",
        escape: true,
        titulo: "SELECCIONE OPCI\xD3N PARA EL REPORTE",
        funcionOpen: null,
        ancho: 280,
        alto: 125,
        mostrarBotonClose: true
    });
    crearDialog({
        div: "#dialog-opcRepMediosProbatorios_Mac",
        escape: true,
        titulo: "SELECCIONE OPCI\xD3N PARA EL REPORTE",
        funcionOpen: null,
        ancho: 300,
        alto: 300,
        mostrarBotonClose: true
    });
    

    crearDialog({
        div: "#dialog-graficoCC_Mac",
        escape: true,
        autoOpen: false,
        alto: 450,
        ancho: 780,
        titulo: "EVOLUCI&Oacute;N DE CUENTA CORRIENTE",
        funcionOpen: dibujarCC_Mac,
        botones: [
            {
                text: "Cancelar",
                click: function () {
                    $("#dialog-graficoCC_Mac").dialog("close");
                }
            }, {
                text: "Zoom Reset",
                click: function () {
                    ctactegrafico.resetZoom();
                }
            }]
    });

    crearTablaCC_Mac();
    creaTablaCargosCC_Mac();
}
var ctactegrafico;
function facturarCargosCC_Mac() {
    var dataToSend = getDataCargosAFacturarCC_Mac();
    var exito = false;
    ajaxGeneral("facturarCargosCtaCte.htm", dataToSend,
            function () {
                setMensaje("#msjConfirmaFacturarCargosCC_Mac", "FACTURANDO CARGOS... ", MSG.INFO);
                adButtonDialog({
                    dialog: "#dialog-facturarCargosCC_Mac",
                    buttonText: "FACTURAR",
                    habilitado: false
                });
                adButtonDialog({
                    dialog: "#dialog-confirmaFacturarCargosCC_Mac",
                    buttonText: "ACEPTAR",
                    habilitado: false
                });
                adButtonDialog({
                    dialog: "#dialog-confirmaFacturarCargosCC_Mac",
                    buttonText: "CANCELAR",
                    habilitado: false
                });
            },
            function (datar) {
                ejecutarSuccessDefault(datar,
                        function (msg, datat) {
                            exito = true;
                            setMensaje("#msjFacturarCargosCC_Mac", msg, MSG.INFO2);
                            gotoHead();
                            $("#dialog-confirmaFacturarCargosCC_Mac").dialog("close");
                            setTimeout(function () {
                                $("#dialog-facturarCargosCC_Mac").dialog("close");
                                buscar_CuentaCorriente_CC_Mac(dataToSend.numInscripcion);
                            }, T_NORMAL);
                        },
                        function (msg) {
                            setMensaje("#msjConfirmaFacturarCargosCC_Mac", msg, MSG.FRACASO);
                        },
                        function (msg) {
                            setMensaje("#msjConfirmaFacturarCargosCC_Mac", msg, MSG.EXCEPTION);
                        });
            }, function () {
    }, function () {
        adButtonDialog({
            dialog: "#dialog-facturarCargosCC_Mac",
            buttonText: "FACTURAR",
            habilitado: !exito
        });
        adButtonDialog({
            dialog: "#dialog-confirmaFacturarCargosCC_Mac",
            buttonText: "ACEPTAR",
            habilitado: false
        });
        adButtonDialog({
            dialog: "#dialog-confirmaFacturarCargosCC_Mac",
            buttonText: "CERRAR",
            habilitado: true
        });
    }, false);
}

function getDataCargosAFacturarCC_Mac() {
    return {
        numInscripcion: $("#txtNumInscripCC_Mac").val(),
        cargos: JSON.stringify(getCargosAFacturarCC_Mac())
    };
}

function verificarFacturarCargosCC_Mac() {
    if (tieneCargosSeleccCC_Mac() === true) {
        setMensaje("#msjFacturarCargosCC_Mac", "", MSG.FRACASO, true);
        $("#dialog-confirmaFacturarCargosCC_Mac").dialog("open");
    } else {
        setMensaje("#msjFacturarCargosCC_Mac", "SELECCIONE AL MENOS UN CARGO PARA FACTURAR", MSG.FRACASO, true);
    }
}

function creaTablaCargosCC_Mac() {
    var c = ['N\xB0 Cargo', 'Concepto', 'Descripcion', 'Fecha de Registro', 'Monto(s/)', '&iquest;Select?'];
    var cn = [
        {
            name: 'id',
            index: 'id',
            width: 65,
            align: 'center',
            sortable: false,
            key: true
        },
        {
            name: 'idConcepto',
            index: 'idConcepto',
            width: 55,
            align: 'center',
            sortable: false
        },
        {
            name: 'concepto',
            index: 'concepto',
            width: 220,
            align: 'center',
            sortable: false
        },
        {
            name: 'fechaRegistro',
            index: 'fechaRegistro',
            width: 120,
            align: 'center',
            sortable: false
        },
        {
            name: 'monto',
            index: 'monto',
            width: 80,
            align: 'center',
            sortable: false
        },
        {
            name: 'sel',
            index: 'sel',
            width: 50,
            align: 'center',
            editable: true,
            sortable: false,
            edittype: "checkbox",
            editoptions: {
                value: "SI:NO",
                dataEvents: [dataEventsChkJqgrid(tablaCargosPorFacturarCC_Mac, {
                        'id': '0',
                        'idConcepto': '',
                        'concepto': '',
                        'fechaRegistro': '',
                        'monto': '',
                        'sel': ''
                    }, function () {
                        actualizarMontosCargosPorFacturarCC_Mac();
                    })]
            }
        }
    ];
    var lastSel;
    jQuery(tablaCargosPorFacturarCC_Mac).jqGrid({
        colNames: c,
        colModel: cn,
        datatype: "local",
        url: "clientArray",
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        width: 640,
        height: '200px',
        caption: 'Lista de Cargos por Facturar',
        sortname: 'id',
        sortorder: 'desc',
        rowNum: 100000,
        scrollrows: true,
        viewrecords: true,
        viewGrid: true,
        pager: $("#plistCargosPorFacturarCC_Mac"),
        shrinkToFit: false,
        pgbuttons: false,
        forceFit: false,
        pgtext: null,
        onSelectRow: function (id) {
            if (id && id !== lastSel) {
                jQuery(tablaCargosPorFacturarCC_Mac).saveRow(lastSel, true, 'clientArray');
                jQuery(tablaCargosPorFacturarCC_Mac).editRow(id, true);
            }
            lastSel = id;
        }
    });
    $(tablaCargosPorFacturarCC_Mac + " .ui-jqgrid .ui-jqgrid-bdiv").css({
        "position": "relative",
        "margin": "0em",
        padding: "0",
        "overflow-x": "hidden",
        "overflow-y": "visible",
        "text-align": "left"
    });
    $(tablaCargosPorFacturarCC_Mac).setSelection(9, false);
    $(tablaCargosPorFacturarCC_Mac).resetSelection(9);
    $.addBtnImprimir(tablaCargosPorFacturarCC_Mac);
    $("#gbox_listCargosPorFacturarCC_Mac").addClass("centro");
    $(tablaCargosPorFacturarCC_Mac).trigger('reloadGrid');
}

function reiniciarPanelCargosFacturadosCC_Mac() {
    $("#lblMontoFacturarCargosCC_Mac").html("0.00");
    $("#msjConfirmaFacturarCargosCC_Mac").html("");
    $("#msjFacturarCargosCC_Mac").html("");
    $("#lblCantSelFacturarCargosCC_Mac").html("0");
    mdch("#chkFacturarCargosCC_Mac", false);
}

function actualizarMontosCargosPorFacturarCC_Mac() {
    var montoTotal = 0.00;
    var listaCargos = $(tablaCargosPorFacturarCC_Mac).getGridParam('data');
    var cantSel = 0;
    for (var i in listaCargos) {
        if (listaCargos[i].sel === "SI") {
            montoTotal = parseFloat(montoTotal) + parseFloat(listaCargos[i].monto);
            cantSel++;
        }
    }
    montoTotal = Number(montoTotal).toFixed(2);
    $("#lblMontoFacturarCargosCC_Mac").html(montoTotal);
    $("#msjConfirmaFacturarCargosCC_Mac").html("SE PROCEDER&Aacute; A FACTURAR " + cantSel + " CARGO(S) POR EL MONTO DE " + montoTotal);
    $("#lblCantSelFacturarCargosCC_Mac").html(cantSel);
}

function llenarTablaCargosCC_Mac(listaCargos) {
    if (listaCargos.length === 0) {
        setMensaje("#msjFacturarCargosCC_Mac", "NO SE ENCONTRARON CARGOS A FACTURAR", MSG.FRACASO);
    } else {
        setMensaje("#msjFacturarCargosCC_Mac", "SE ENCONTRARON " + listaCargos.length + " CARGOS A FACTURAR", MSG.INFO);
    }

    for (var i in listaCargos) {
        listaCargos[i].id = listaCargos[i].idCargo;
        listaCargos[i].monto = Number(listaCargos[i].monto).toFixed(2);
        listaCargos[i].sel = "NO";
    }

    $(tablaCargosPorFacturarCC_Mac).clearGridData();
    $(tablaCargosPorFacturarCC_Mac).jqGrid('setGridParam', {
        data: listaCargos
    });
    $(tablaCargosPorFacturarCC_Mac).trigger('reloadGrid');
}

function tieneCargosSeleccCC_Mac() {
    var array = getCargosAFacturarCC_Mac();
    return array.length > 0;
}

function getCargosAFacturarCC_Mac() {
    var listaCargos = $(tablaCargosPorFacturarCC_Mac).getGridParam('data');
    var array = [];
    for (var i in listaCargos) {
        if (listaCargos[i].sel === "SI") {
            var cargo = {};
            cargo.id = listaCargos[i].id;
            array.push(cargo);
        }
    }
    return array;
}

function asignarEventosCC_Mac() {
    $("#btnRecargarCC_Mac").click(function () {
        cargaDinamicoComercial($("#idFlujoCC_Mac").val(), "recargar", "#divPadreCC_Mac");
    });

    $("#btnCerrarCC_Mac").click(function () {
        $("#dialog-cerrarCC_Mac").dialog('open');
    });

    $("#chkFacturarCargosCC_Mac").click(function () {
        seleccionarTodosCargosPorFacturarCC_Mac(valch("#chkFacturarCargosCC_Mac"));
    });

    $("#btnBuscarCC_Mac").click(function () {
        if ($.trim($("#txtNumInscripcionCC_Mac").val()).length === 0) {
            $("#mensajeCC_Mac").html("<span class='lbFracaso'>INGRESE N&Uacute;MERO DE SUMINISTRO</span>");
            $("#txtNumInscripcionCC_Mac").focus();
            return;
        } else {
            reiniciarPanelCargosFacturadosCC_Mac();
            buscar_CuentaCorriente_CC_Mac($("#txtNumInscripcionCC_Mac").val());
        }
    });
    $("#btnBuscarAvanzadaCC_Mac").click(function () {
        $("#btnBuscarAvanzadaCC_Mac").button('option', 'disabled', true);
        var comp = {
            input: '#txtNumInscripcionCC_Mac',
            btn: '#btnBuscarCC_Mac'
        };
        busquedaAvanzadaButton(comp);
        $("#btnBuscarAvanzadaCC_Mac").button('option', 'disabled', false);
    });

    $("#btnVerDetalleCC_Mac").click(function () {
        eventoDetalle();
      });
    $("#btnFacturarCargosCC_Mac").click(function () {
        $("#dialog-facturarCargosCC_Mac").dialog("open");
    });
    $("#btnVerCompComerCC_Mac").click(function () {
        var numInscripcion = $("#txtNumInscripcion2CC_Mac").html();
        $.download('ImprimirComportamientoComercial.htm', 'filename=reporte&format=pdf&numInscripcion=' + numInscripcion, "btnVerCompComerCC_Mac", "mensajeCC_Mac",
                "GENERANDO COMPORTAMIENTO COMERCIAL", "COMPORTAMIENTO COMERCIAL GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL COMPORTAMIENTO COMERCIAL");
    });
    $("#btnVerFichaCatCC_Mac").click(function () {
        var numInscripcion = $("#txtNumInscripcion2CC_Mac").html();
        $.download('ImprimirFichaCatastral.htm', 'filename=reporte&format=pdf&numInscripcion=' + numInscripcion, "btnVerFichaCatCC_Mac", "mensajeCC_Mac",
                "GENERANDO FICHA CATASTRAL", "FICHA CATASTRAL GENERADA CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR FICHA CATASTRAL");
    });
    $("#btnVerHistLectCC_Mac").click(function () {
        var numInscripcion = $("#txtNumInscripcion2CC_Mac").html();
        $.download('ImprimirHistoricoLecturas.htm', 'filename=reporte&format=pdf&numInscripcion=' + numInscripcion, "btnVerHistLectCC_Mac", "mensajeCC_Mac",
                "GENERANDO FICHA CATASTRAL", "FICHA CATASTRAL GENERADA CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR FICHA CATASTRAL");
    });
    $("#btnVerHistFactCC_Mac").click(function () {
        var numInscripcion = $("#txtNumInscripcion2CC_Mac").html();
        $.download('ImprimirHistoricoConsumos.htm', 'filename=reporte&format=pdf&numInscripcion=' + numInscripcion, "btnVerHistFactCC_Mac", "mensajeCC_Mac",
                "GENERANDO FICHA CATASTRAL", "FICHA CATASTRAL GENERADA CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR FICHA CATASTRAL");
    });
    $("#btnVerHistReFactCC_Mac").click(function () {
        var numInscripcion = $("#txtNumInscripcion2CC_Mac").html();
        $.download('ImprimirHistoricoRefacturacion.htm', 'filename=reporte&format=pdf&numInscripcion=' + numInscripcion, "btnVerHistFactCC_Mac", "mensajeCC_Mac",
                "GENERANDO REPORTE DE REFACTURACIONES", "REFACTURACIONES GENERADA CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
    });
    $("#btnVerCtaCteCC_Mac").click(function () {
        var numInscripcion = $("#txtNumInscripcion2CC_Mac").html();
        $.download('ImprimirCuentaCorriente.htm', 'filename=reporte&format=pdf&numInscripcion=' + numInscripcion, "btnVerCtaCteCC_Mac", "mensajeCC_Mac",
                "GENERANDO CUENTA CORRIENTE", "CUENTA CORRIENTE GENERADA CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR CUENTA CORRIENTE");
    });
    $("#btnVerCtaCteCCExcel_Mac").click(function () {
        var numInscripcion = $("#txtNumInscripcion2CC_Mac").html();
        $.download('ImprimirCuentaCorriente.htm', 'filename=reporte&format=xls&numInscripcion=' + numInscripcion, "btnVerCtaCteCCExcel_Mac", "mensajeCC_Mac",
                "GENERANDO CUENTA CORRIENTE EN EXCEL", "CUENTA CORRIENTE GENERADA CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR CUENTA CORRIENTE EN EXCEL");
    });
    $("#btnVerHistCortesReaperturasCC_Mac").click(function () {
        var numInscripcion = $("#txtNumInscripcion2CC_Mac").html();
        $.download('imprimirHistoricoCorteReaperturaSuministro.htm', 'filename=reporte&format=pdf&numInscripcion=' + numInscripcion, "btnVerHistCortesReaperturasCC_Mac", "mensajeCC_Mac",
                "GENERANDO REPORTE DE HIST\xD3RICO CORTES/REAPERTURAS", "REPORTE DE HIST\xD3RICO CORTES/REAPERTURAS GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR HIST\xD3RICO CORTES/REAPERTURAS");
    });
    $("#btnVerHistMedidoresCC_Mac").click(function () {
        var numInscripcion = $("#txtNumInscripcion2CC_Mac").html();
        $.download('imprimirHistoricoMedidoresSuministro.htm', 'filename=reporte&format=pdf&numInscripcion=' + numInscripcion, "btnVerHistMedidoresCC_Mac", "mensajeCC_Mac",
                "GENERANDO REPORTE DE HIST\xD3RICO MEDIDORES", "REPORTE DE HIST\xD3RICO MEDIDORES GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR HIST\xD3RICO MEDIDORES");
    });
    $("#btnVerHistOcurrenciasFacturacionCC_Mac").click(function () {
        var numInscripcion = $("#txtNumInscripcion2CC_Mac").html();
        $.download('imprimirHistoricoOcurrenciasFacturacion.htm', 'filename=reporte&format=pdf&numInscripcion=' + numInscripcion, "btnVerHistOcurrenciasFacturacionCC_Mac", "mensajeCC_Mac",
                "GENERANDO REPORTE HIST\xD3RICO DE OCURRENCIAS DE FACTURACI\xD3N", "REPORTE DE HIST\xD3RICO DE OCURRENCIAS DE FACTURACI\xD3N GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR HIST\xD3RICO DE OCURRENCIAS DE FACTURACI\xD3N");
    });
    $("#btnVerHistRecCC_Mac").click(function () {
        $("#dialog-opcRepHistRecCC_Mac").dialog('open');
    });
    $("#btnImprime").click(function(){
        var parametros = [];
        var numInscripcion = $("#txtNumInscripcion2CC_Mac").html();
        var urlsDataFH = {
             url: 'ImprimirFormato2Horizontal.htm', 
             data: 'filename=reporte&format=pdf&num_inscripcion=' + numInscripcion+'&histo_lecturas='+valch("#radHistoLecturasCC_Mac")+'&histo_consumos='+valch("#radHistoConsumosCC_Mac")+'&histo_refacturacion='+valch("#radHistoRefacturacionesCC_Mac")+'&histo_cortes_reapertura='+valch("#radHistoCortesReaperturaCC_Mac")+'&histo_medidor='+valch("#radHistoMedidoresCC_Mac")+'&histo_reclamos='+valch("#radHistoReclamosCC_Mac")+'&histo_acciones='+valch("#radHistoAccionesCC_Mac")
            }; 
        var urlsDataFV = {
            url: 'ImprimirFormato2Vertical.htm',  
            data: 'filename=reporte&format=pdf&num_inscripcion=' + numInscripcion+'&cuenta_corriente='+valch("#radCuentaCorrienteCC_Mac")+'&comportamiento_comercial='+valch("#radComportamientoComercialCC_Mac")+'&ficha_catastral='+valch("#radFichaCatastralCC_Mac")+'&his_lec_con='+valch("#radHistoLecturasConsumosCC_Mac")
            };
        var urlsData = [];
        if (valch("#radHistoLecturasCC_Mac") || valch("#radHistoConsumosCC_Mac") || valch("#radHistoRefacturacionesCC_Mac") || valch("#radHistoCortesReaperturaCC_Mac") || valch("#radHistoMedidoresCC_Mac") || valch("#radHistoReclamosCC_Mac")||valch("#radHistoAccionesCC_Mac")){
            //console.log("REP FV");
            urlsData.push(urlsDataFH);
        }
        if (valch("#radCuentaCorrienteCC_Mac") || valch("#radComportamientoComercialCC_Mac") || valch("#radFichaCatastralCC_Mac") || valch("#radHistoLecturasConsumosCC_Mac")){
            //console.log("REP FH");
            urlsData.push(urlsDataFV);
        }
        console.log("urlsData.length: " +  urlsData.length);
        if (urlsData.length === 0){
            setMensaje("#mensajeRepAgrupados_Mac", "DEBE SEELECCIONAR AL MENOS UN REPORTE", MSG.FRACASO, true);
        }else{
            $.downloadVarios(urlsData, "btnImprimirFormato2CC_Mac", "mensajeGeNotaReFacRe_fac", "GENERANDO FORMATO 2 ",
                "FORMATO 2 GENERADO SATISFACTORIAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR FORMATO 2");
        }        
    });
    $("#btnImprimirFormato2CC_Mac").click(function () {
        $("#dialog-opcRepMediosProbatorios_Mac").dialog('open');
    });
    $("#dialog-opcRepHistRecCC_Mac input[type=checkbox]").click(function () {
        var parametros = [];
        parametros.push({key: "num_inscripcion", value: $("#txtNumInscripcion2CC_Mac").html(), tipoDato: TIPO_DATO.LONG},
        {key: "v_opcion", value: $(this).val(), tipoDato: TIPO_DATO.INTEGER});
        var dataReport = {
            filename: "reporte",
            format: "pdf",
            nro_reporte: "304",
            parametros: JSON.stringify(parametros)
        };
        $.download('GenerarReporteMAC.htm', $.param(dataReport),
                "btnVerHistRecCC_Mac", "mensajeCC_Mac", "GENERANDO HISTORICO DE RECLAMOS...",
                "HISTORICO DE RECLAMOS GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR HISTORICO DE RECLAMOS");
        $("#dialog-opcRepHistRecCC_Mac").dialog('close');
    });
    $("#btnVerCroPagConvCC_Mac").click(function () {
        ajaxGeneral("obtenerConvenioActivoPorSuministro.htm", {
            numInscripcion: $("#txtNumInscripcion2CC_Mac").html()
        },
        function () {
            adBtnsVerCC_Mac(false);
            setMensaje("#mensajeCC_Mac", "BUSCANDO CONVENIO ACTIVO DEL SUMINISTRO ...", 1);
        }, function (datare) {
            ejecutarSuccessDefault(datare, function (mensaje, datar) {
                $("#mensajeCC_Mac").html(mensaje);
                imprimirCronogramaPagosConvenioCC_Mac(datar);
            }, function (mensaje) {
                $("#mensajeCC_Mac").html(mensaje);
            }, function (mensaje) {
                $("#mensajeCC_Mac").html(mensaje);
            });
        }, function () {
        }, function () {
            adBtnsVerCC_Mac(true);
        });
    });
    $("#btnVerContratoCC_Mac").click(function () {
        var numContrato = $.trim($("#txtNumContratoCC_Mac").html());
        if (numContrato.length !== 0) {
            $.download('GenerarRep_Mac_ContratoSuministro.htm', 'filename=DuplicadoContrato&format=pdf&duplicado=true&nro_contrato=' + numContrato, "btnVerContratoCC_Mac",
                    "mensajeCC_Mac", "GENERANDO CONTRATO", "CONTRATO GENERADO SATISFACTORIAMENTE", "OCURRIO UN ERROR EL GENERAR CONTRATO");
        } else {
            setMensaje("#mensajeCC_Mac", "EL SUMINISTRO NO TIENE ASOCIADO NING\xDAN CONTRATO", 3);
        }
    });
    $("#btnImprimirTicketCC_Mac").click(function () {
        adcoui("#btnImprimirTicketCC_Mac", false);
        var numInscripcion = $("#txtNumInscripcion2CC_Mac").html();
        setMensaje("#mensajeCC_Mac", "IMPRIMIENDO TICKET DE CUENTA CORRIENTE DEL SUMINISTRO " + numInscripcion, MSG.INFO);
        imprimirTicketCtaCte(numInscripcion);
        setMensaje("#mensajeCC_Mac", "", MSG.INFO2);
        adcoui("#btnImprimirTicketCC_Mac", true);
    });
    $("#btnVerHistAccionesCC_Mac").click(function () {
        var numInscripcion = $("#txtNumInscripcion2CC_Mac").html();
        var dataReport={
            filename: "reporte",
            format: "pdf",
            nro_rep: 2,
            parametros: JSON.stringify([
                {key:"v_suministro", value: numInscripcion,tipoDato: TIPO_DATO.LONG},
                {key:"v_cod_tipo_accion", value: -1,tipoDato: TIPO_DATO.INTEGER}
            ])
        };
        $.download('GenerarReporteCas.htm', $.param(dataReport), "btnVerHistAccionesCC_Mac", "mensajeCC_Mac",
                "GENERANDO REPORTE DE HIST\xD3RICO ACCIONES DEL CAS", "REPORTE DE HIST\xD3RICO ACCIONES DEL CAS GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR HIST\xD3RICO ACCIONES DEL CAS");
    });
    $("#btnVerHistProgCortesCC_Mac").click(function () {
        var numInscripcion = $("#txtNumInscripcion2CC_Mac").html();
        var dataReport={
            filename: "reporte",
            format: "pdf",
            nro_rep: 12,
            parametros: JSON.stringify([
                {key:"num_inscripcion", value: numInscripcion,tipoDato: TIPO_DATO.LONG}
            ])
        };
        $.download('GenerarReporteCobranza.htm', $.param(dataReport), "btnVerHistProgCortesCC_Mac", "mensajeCC_Mac",
                "GENERANDO REPORTE DE HIST\xD3RICO PROGRAMAS DE CORTE", "REPORTE DE HIST\xD3RICO PROGRAMAS DE CORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR HIST\xD3RICO PROGRAMAS DE CORTE");
    });
}

function iniciarCC_Mac() {
    adBtnsVerCC_Mac(false);
    $("#txtNumInscripcionCC_Mac").focus();
    $("#trEstablecimientoCC_Mac").hide();
    $(".classTDSuministroPrincipalCC_Mac").hide();
}

function seleccionarTodosCargosPorFacturarCC_Mac(isSelTodos) {
    var sel = isSelTodos === true ? "SI" : "NO";
    var listaCargos = $(tablaCargosPorFacturarCC_Mac).getGridParam('data');
    for (var i in listaCargos) {
        listaCargos[i].sel = sel;
    }
    $(tablaCargosPorFacturarCC_Mac).clearGridData();
    $(tablaCargosPorFacturarCC_Mac).jqGrid('setGridParam', {
        data: listaCargos
    });
    $(tablaCargosPorFacturarCC_Mac).trigger('reloadGrid');
    actualizarMontosCargosPorFacturarCC_Mac();
}

function llenarDatosCC_Mac(datos) {
    $("#txtNumInscripcion2CC_Mac").html(datos.num_inscrip);
    //$("#ctacteVerMapa").html('(<a target="_blank" title="CLICK PARA VISUALIZAR MAPA EN GIS" href="http://gisteco.epsgrau.pe/service?ope=buscarUsuarioPorSuministro&suministro='+datos.num_inscrip+'">Mapa</a>)');
    $("#ctacteVerMapa").html('(<a target="_blank" title="IR AL GISTECO" href="http://gisteco.epsgrau.pe:7777/public/suministro/'+datos.num_inscrip+'">Mapa</a>)');
    //$("#ctacteVerMapa").html('(<a target="_blank" title="CLICK PARA VISUALIZAR MAPA EN GIS" href="http://gisteco.epsgrau.pe:7777/service?operacion=buscarUsuarioPorSuministro&suministro='+datos.num_inscrip+'">Mapa</a>)');
    $("#txtCodCatCC_Mac").html(datos.cod_catastral);
    $("#txtNumContratoCC_Mac").html(datos.contrato);
    $("#txtDireccionCC_Mac").html(datos.direccion);
    $("#txtEstadoCC_Mac").html(datos.servicio_activo);
    $("#txtNombreCC_Mac").html(datos.tipo_documento + " - " + datos.nro_cliente + " - " + datos.nombre);
    //                $("#txtDocumentoCC_Mac").val(obj.tipo_documento+"-"+obj.nro_cliente);
    $("#txtTipoServicioCC_Mac").html(datos.tipo_servicio);
    $("#txtTipoSuministroCC_Mac").html(datos.tipo_suministro);
    $("#txtSituacionCC_Mac").html(datos.habilitado);
    $("#txtSituConeAguaCC_Mac").html(datos.situConeAgua);
    $("#txtSituConeDesaCC_Mac").html(datos.situConeDesague);
    $("#txtEstadoFacturacionCC_Mac").html(datos.estadoFacturacion);
    $("#txtEstadoTomaLecturaCC_Mac").html(datos.estadoTomaLectura);
    $("#txtEstadoPredioCC_Mac").html(datos.estadoPredio);
    $("#txtNumMedidorCC_Mac").html(datos.numMedidor);
    $("#txtCategoriasCC_Mac").html(datos.categorias);
    $("#txtVolPromCC_Mac").html(datos.volumenPromedio === -1 ? "SIN VOL.PROM." : Number(datos.volumenPromedio).toFixed(2));
    if(datos.numInscripcionPadre !== undefined && datos.numInscripcionPadre !== null){
        $("#txtNumInscripcionPadre2CC_Mac").html(datos.numInscripcionPadre);
        $(".classTDSuministroPrincipalCC_Mac").show();
    }else{
        $(".classTDSuministroPrincipalCC_Mac").hide();
    }
    if(datos.establecimientoSuministro !== undefined && datos.establecimientoSuministro !== null){
        $("#txtEstablecimientoCC_Mac").html(datos.establecimientoSuministro);
        $("#trEstablecimientoCC_Mac").show();
    }else{
        $("#trEstablecimientoCC_Mac").hide();
    }
    if (!isNaN(datos.saldoFavor)) {
        $("#txtSaldoFavorCC_Mac").html(Number(datos.saldoFavor).toFixed(2));
    } else {
        $("#txtSaldoFavorCC_Mac").html(datos.saldoFavor);
    }
    $("#txtCicloCC_Mac").html(datos.ciclo);
    $("#txtGrupoSuministroCC_Mac").html(datos.grupoSuministro);
    $("#txtMesesDeudaSuministroCC_Mac").html(datos.mesesDeudaSuministro);
    $("#txtTipoEstratoSocioEconomicoSuministroCC_Mac").html(datos.tipoEstratoSocioEconomico);
    $("#txtSuministroSubsidiadoCC_Mac").html(datos.suministroSubsidiado);
    $("#txtFechaVigenciaSubsidioCC_Mac").html(datos.suministroSubsidiado=="NO"?"":datos.fechaVigenciaSubsidio);
    $("#txtEnConsumoAtribuibleCC_Mac").html(datos.enConsumoAtribuible);
    $("#txtNumeroFactibilidadCC_Mac").html(datos.numFactibilidad);
    $("#txtPredioHabitadoCC_Mac").html(datos.predioHabitado);
    $("#txtEnProyectoOTASSCC_Mac").html(datos.enProyectoOtass);
    $("#txtInstitucionEducativaCC_Mac").html(datos.esInstitucionEducativa);
    $("#txtFacturacionVMACC_Mac").html(datos.facturacionVMA);
    var montos = datos.montos;
    //Negociables
    $("#lblMPensionesCC_Mac").html(Number(montos.recibosFacturacion).toFixed(2));
    $("#lblMNotasCC_Mac").html(Number(montos.recibosNota).toFixed(2));
    $("#lblMCuotasFactCC_Mac").html(Number(montos.cuotasFacturadas).toFixed(2));
    $("#lblMNotasCobranzaCC_Mac").html(Number(montos.notasCobranza).toFixed(2));
    $("#lblMFacturasBoletasElectronicasCC_Mac").html(Number(montos.facturasBoletasElectronicas).toFixed(2));
    $("#lblMNotasElectronicasCC_Mac").html(Number(montos.notasElectronicas).toFixed(2));
    $("#lblMNegoCC_Mac").html(Number(parseFloat(montos.recibosNota) + parseFloat(montos.recibosFacturacion) + parseFloat(montos.cuotasFacturadas) + parseFloat(montos.notasCobranza) + parseFloat(montos.facturasBoletasElectronicas) + parseFloat(montos.notasElectronicas)).toFixed(2));
    //No negociables
    $("#lblMJudicialesCC_Mac").html(Number(montos.recibosJudicial).toFixed(2));
    $("#lblMReclamoCC_Mac").html(Number(montos.recibosReclamo).toFixed(2));
    $("#lblMNoNegoCC_Mac").html(Number(parseFloat(montos.recibosJudicial) + parseFloat(montos.recibosReclamo)).toFixed(2));
    //convenios
    $("#lblMConvConexionCC_Mac").html(Number(montos.cuotasPendientesConvConexion).toFixed(2));
    $("#lblMConvDeudaCC_Mac").html(Number(montos.cuotasPendientesConvDeuda).toFixed(2));
    $("#lblMConvDecretoCC_Mac").html(Number(montos.cuotasPendientesConvDecreto).toFixed(2));
    $("#lblMConvPend_Mac").html(Number(parseFloat(montos.cuotasPendientesConvConexion) + parseFloat(montos.cuotasPendientesConvDeuda) + parseFloat(montos.cuotasPendientesConvDecreto)).toFixed(2));
    //saneamiento
    $("#lblMSaneamientoCC_Mac").html(Number(montos.recibosSaneamiento).toFixed(2));
    //Responsabilidad de Pago
    $("#lblMResponsabilidadPagoCC_Mac").html(Number(montos.recibosResponsabilidadPago).toFixed(2));
    //cargos a facturar
    $("#lblMCargosFactCC_Mac").html(Number(montos.cargosPorFacturar).toFixed(2));
}

function buscar_CuentaCorriente_CC_Mac(num_inscripc) {
    ajaxGeneral("buscarCuentaCorrienteSuministro.htm", {
        numInscripcion: num_inscripc
    },
    function () {
        setMensaje("#mensajeCC_Mac", "BUSCANDO CUENTA CORRIENTE...", 1);
        $(tablaCC_Mac).clearGridData();
        $(tablaCC_Mac).trigger('reloadGrid');
        $("#btnBuscarCC_Mac").button('option', 'disabled', true);
        $("#btnBuscarAvanzadaCC_Mac").button('option', 'disabled', true);
        adBtnsVerCC_Mac(false);
        $("#divDatosCC_Mac label").html("");
        $("#divMontosCC_Mac label").html("");
        $("#ctacteVerMapa").html("");
    },
            function (datar) {
                ejecutarSuccessDefault(datar,
                        function (msg, datat) {
                            $("#mensajeCC_Mac").html(msg);
                            $("#txtNumInscripCC_Mac").val(num_inscripc);
                            var datos = JSON.parse(datat);
                            llenarDatosCC_Mac(datos);

                            var lista_cuenta_corriente = datos.data;
                            if (lista_cuenta_corriente !== null) {
                                for (var i in lista_cuenta_corriente) {
                                    var le = "";
                                    if (lista_cuenta_corriente[i].estadoProceso === "1") le = " <spam style='color:red'> - PJ(" + lista_cuenta_corriente[i].idProceso + ")</spam>";                                    
                                    if (lista_cuenta_corriente[i].flagSaneado) le = le + " <spam style='color:red'> - S</spam>";                                    
                                    lista_cuenta_corriente[i].id = lista_cuenta_corriente[i].id_corr;
                                    //lista_cuenta_corriente[i].concepto_cuenta = "<a target='new' href='seguridadComercial/ctacte/"+lista_cuenta_corriente[i].id_corr+".htm'>"+lista_cuenta_corriente[i].concepto_cuenta+"</a>";
                                    //lista_cuenta_corriente[i].concepto_cuenta = "" ;
                                    lista_cuenta_corriente[i].estado_anexo = lista_cuenta_corriente[i].estado_anexo + le;
                                    lista_cuenta_corriente[i].cargo = eval(lista_cuenta_corriente[i].cargo).toFixed(2);
                                    lista_cuenta_corriente[i].abono = eval(lista_cuenta_corriente[i].abono).toFixed(2);
                                    lista_cuenta_corriente[i].saldo = eval(lista_cuenta_corriente[i].saldo).toFixed(2);
                                    lista_cuenta_corriente[i].flagSaneadoOculto = lista_cuenta_corriente[i].flagSaneado;
                                    lista_cuenta_corriente[i].flagJudicialOculto = lista_cuenta_corriente[i].flagJudicial;
                                    lista_cuenta_corriente[i].flagResponsabilidadPagoOculto = lista_cuenta_corriente[i].flagResponsabilidadPago;
                                    lista_cuenta_corriente[i].flagSaneado = lista_cuenta_corriente[i].flagSaneado ? "<input type='checkbox' checked onClick='this.checked= !this.checked'>" : "<input type='checkbox' onClick='this.checked= !this.checked'>";
                                    lista_cuenta_corriente[i].flagJudicial = lista_cuenta_corriente[i].flagJudicial ? "<input type='checkbox' checked onClick='this.checked= !this.checked'>" : "<input type='checkbox' onClick='this.checked= !this.checked'>";
                                    lista_cuenta_corriente[i].flagResponsabilidadPago = lista_cuenta_corriente[i].flagResponsabilidadPago ? "<input type='checkbox' checked onClick='this.checked= !this.checked'>" : "<input type='checkbox' onClick='this.checked= !this.checked'>";
                                }
                                lista_cuenta_corriente.sort(sortById);
                                lista_cuenta_corriente.reverse();
                                $(tablaCC_Mac).jqGrid('setGridParam', {
                                    data: lista_cuenta_corriente
                                });

                            }
                            $(tablaCC_Mac).trigger('reloadGrid');
                            llenarTablaCargosCC_Mac(datos.cargos);
                            adBtnsVerCC_Mac(true);
                            //$("#txtNumInscripcionCC_Mac").val(''); 
                            $("#txtNumInscripcionCC_Mac").focus();

                        },
                        function (msg) {
                            $("#mensajeCC_Mac").html(msg);
                            $("#txtNumInscripcionCC_Mac").focus();
                        },
                        function (msg) {
                            $("#mensajeCC_Mac").html(msg);
                            $("#txtNumInscripcionCC_Mac").focus();
                        });
            }, function () {
    }, function () {
        $("#btnBuscarCC_Mac").button('option', 'disabled', false);
        $("#btnBuscarAvanzadaCC_Mac").button('option', 'disabled', false);
    });

}

function crearTablaCC_Mac() {

    var c = ['id', 'Fecha', 'Serie - Nro.', 'Operaci&oacute;n', 'Estado', 'Cargo', 'Abono', 'Saldo', 'tipoAnexo', 'idCorrAnexo', 'S', 'PJ','RP', 'Sane Oculto', 'Judi Oculto', 'Respo. Pago. Oculto'];
    var cm = [
        {
            name: 'id_corr',
            index: 'id_corr',
            width: 60,
            sorttype: "int",
            align: 'center',
            sortable: false,
            hidden: true,
            key: true
        }, {
            name: 'fecha',
            index: 'fecha',
            width: 90,
            align: 'center',
            sortable: false
        },
        {
            name: 'id_anexo',
            index: 'id_anexo',
            width: 86,
            sorttype: "int",
            align: 'center',
            sortable: false
        },
        {
            name: 'concepto_cuenta',
            index: 'concepto_cuenta',
            width: 240,
            align: 'left',
            sortable: false,
            editoptions: {'text-transform': 'uppercase'}
        },
        {
            name: 'estado_anexo',
            index: 'estado_anexo',
            width: 90,
            align: 'left',
            sortable: false
        },
        {
            name: 'cargo',
            index: 'cargo',
            width: 48,
            sorttype: "number",
            align: 'right',
            sortable: false
        },
        {
            name: 'abono',
            index: 'abono',
            width: 48,
            sorttype: "number",
            align: 'right',
            sortable: false
        },
        {
            name: 'saldo',
            index: 'saldo',
            width: 65,
            sorttype: "number",
            align: 'right',
            sortable: false
        },
        {
            name: 'tipoAnexo',
            index: 'tipoAnexo',
            width: 1,
            align: 'right',
            hidden: true
        },
        {
            name: 'idCorrAnexo',
            index: 'idCorrAnexo',
            width: 1,
            align: 'right',
            hidden: true
        },
        {
            name: 'flagSaneado',
            index: 'flagSaneado',
            width: 25,
            align: 'center',
            sortable: false,
            search: false
        },
        {
            name: 'flagJudicial',
            index: 'flagJudicial',
            width: 25,
            align: 'center',
            sortable: false,
            search: false
        },{
            name: 'flagResponsabilidadPago',
            index: 'flagResponsabilidadPago',
            width: 25,
            align: 'center',
            sortable: false,
            search: false
        },
        {
            name: 'flagSaneadoOculto',
            index: 'flagSaneadoOculto',
            width: 2,
            hidden: true,
            align: 'center'
        },
        {
            name: 'flagJudicialOculto',
            index: 'flagJudicialOculto',
            width: 2,
            hidden: true,
            align: 'center'
        },
        {
            name: 'flagResponsabilidadPagoOculto',
            index: 'flagResponsabilidadPagoOculto',
            width: 2,
            hidden: true,
            align: 'center'
        }
    ];
    var data = [];

    jQuery(tablaCC_Mac).jqGrid({
        data: data,
        datatype: "local",
        url: "clientArray",
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        height: '250px',
        width: 735,
        rowNum: 100000,
        //        rownumbers: true,
        colNames: c,
        scrollrows: true,
        colModel: cm,
        pager: "#pListCC_Mac",
        viewrecords: true,
        caption: "LISTADO DE TRANSACCIONES",
        sortname: 'id_corr',
        sortorder: 'desc',
        groupingView: {
            groupField: ['fecha']
        }
        ,
        shrinkToFit: false,
        afterInsertRow: function (rowid, rowdata, rowelem) {
            var color;
            if (rowdata.flagSaneadoOculto) {
                color = 'rgb(255,255,120)';
                $("#" + rowid).css('background', color);
            }
            if (rowdata.flagJudicialOculto) {
                color = 'rgb(119,187,255)';
                $("#" + rowid).css('background', color);
            }
        },
        onCellSelect: function (rowid,iCol) {
             if(iCol==2){
                   eventoDetalle();
             }
        }
        /* shrinkToFit:false,
         pgbuttons: false,
         forceFit:false,
         pgtext: null
         */
        //caption: "RELACION DE RESPONSABLES DEL SUMINISTRO
    });
    /*
     *  $(tablaCC_Mac +" .ui-jqgrid .ui-jqgrid-bdiv").css({
     "position": "relative", 
     "margin": "0em" , 
     padding:"0" ,  
     "overflow-x":"hidden",  
     "overflow-y":"visible", 
     "text-align":"left"
     });$(tablaCC_Mac).setSelection(7, false);
     $(tablaCC_Mac).resetSelection(7);
     */
    $.addBtnImprimir(tablaCC_Mac);
    var pager = $(tablaCC_Mac).getGridParam('pager');
    $(tablaCC_Mac).navGrid(pager, {
        edit: false,
        add: false,
        del: false,
        search: false,
        refresh: false
    }).navButtonAdd(pager, {
        caption: "Gr&aacute;fico",
        buttonicon: "ui-icon-image",
        onClickButton: function () {
            if ($("#txtNumInscripcion2CC_Mac").html().length > 0) {
                $("#dialog-graficoCC_Mac").dialog("open");
            }

        },
        position: "last"
    }).navButtonAdd(pager, {
        caption: "Recaudaci&oacute;n",
        buttonicon: "ui-icon-image",
        onClickButton: function () {
            if ($("#txtNumInscripcion2CC_Mac").html().length > 0) {
                //$("#dialog-recaudacionCC_Mac").dialog("open");
                verDetalleRecaudacionCC_Mac();
            }

        },
        position: "last"
    });
    $.addFuncBuscar(tablaCC_Mac);
}

function eventoDetalle(){
        var numInscripcion = $("#txtNumInscripcion2CC_Mac").html();
        var rowId = $(tablaCC_Mac).getGridParam('selrow');
        if (rowId !== null) {
            setMensaje("#mensajeCC_Mac", "", 1);
            var row = $(tablaCC_Mac).getRowData(rowId);
            var tipoAnexo = row.tipoAnexo;
            var idCorrAnexo = row.idCorrAnexo;
            var id_anexo = row.id_anexo;
            switch (tipoAnexo) {
                case TIPO_ANEXO_CTACTE.NOTA:
                    //$.download('GenerarRep_Fact_Nota.htm', 'filename=DuplicadoNota&format=pdf&duplicado=true&id_corr_nota=' + idCorrAnexo, "btnVerDetalleCC_Mac", "mensajeCC_Mac", "GENERANDO NOTA", "NOTA CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR NOTA");
                    abrirVisorNota({
                        corRecFac: idCorrAnexo,
                        codRecFac: id_anexo,
                        numInscripcion: numInscripcion
                    });
                    break;
                case TIPO_ANEXO_CTACTE.FACTURACION:
                    abrirVisorReciboFacturacion({
                        corRecFac: idCorrAnexo,
                        codRecFac: id_anexo,
                        numInscripcion: numInscripcion
                    });
                    break;
                case TIPO_ANEXO_CTACTE.COLATERAL:
                    $.download('GenerarRep_Mac_Recibo_Numero.htm', 'filename=DuplicadoReciboColateral&format=pdf&duplicado=true&nro_recibo=' + id_anexo, "btnVerDetalleCC_Mac", "mensajeCC_Mac", "GENERANDO RECIBO", "RECIBO GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR RECIBO");
                    break;
                case TIPO_ANEXO_CTACTE.CELECTR:
                    $.download('generarReporteComprobanteElectronico.htm', 'filename=DuplicadoComprobanteElectronico&format=pdf&duplicado=true&id_comprobante=' + idCorrAnexo, "btnVerDetalleCC_Mac", "mensajeCC_Mac", "GENERANDO RECIBO", "RECIBO GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR RECIBO");
                    break;
                case TIPO_ANEXO_CTACTE.NCOB:
                    abrirVisorNotaCobranza({
                        corRecFac: idCorrAnexo,
                        codRecFac: id_anexo,
                        numInscripcion: numInscripcion
                    });
                    break;
                case TIPO_ANEXO_CTACTE.CONVENIO:
                    abrirVisorConvenio({
                        corRecFac: idCorrAnexo,
                        codRecFac: id_anexo,
                        numInscripcion: numInscripcion
                    });
                    break;
                default:
                    break;
            }
        } else {
            setMensaje("#mensajeCC_Mac", "SELECCIONE UNA FILA DE LA TABLA", 2);
        }

        //        $.download('ImprimirFichaCatastral.htm','filename=reporte&format=pdf&numInscripcion=' + numInscripcion,"btnImprimir_guardoSuministro","msjRegistrarSumiFinal",
        //            "GENERANDO FICHA CATASTRAL","FICHA CATASTRAL GENERADA CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR FICHA CATASTRAL");
  
};

function dibujarCC_Mac() {
    $("#dialog-graficoCC_Mac").html("<div id='div-graficoCC_Mac' class='w100'></div>");
    var dataT = $(tablaCC_Mac).getGridParam('data');
    var dataG = [];
    for (var i in dataT) {
        var fs0 = dataT[i].fecha.split(" ");
        var fs = fs0[0].split("/");
        var f = [fs[2], fs[1], fs[0]].join("-");
        dataG.push([f, Number(dataT[i].saldo)]);
    }
    dataG.reverse();
    var plot1 = $.jqplot('div-graficoCC_Mac', [dataG], {
        title: 'SUMINISTRO: ' + $("#txtNumInscripcion2CC_Mac").html(),
        axes: {
            xaxis: {
                label: 'Fecha',
                renderer: $.jqplot.DateAxisRenderer,
                tickOptions: {
                    formatString: '%b&nbsp;%#d'
                }
            },
            yaxis: {
                label: 'Saldo',
                tickOptions: {
                    formatString: 'S/.%.2f'
                }
            }
        },
        serie: [{
                pointLabels: {
                    show: false
                }
            }],
        highlighter: {
            show: true,
            sizeAdjust: 100
        },
        cursor: {
            show: true,
            zoom: true,
            showTooltip: false
        }
    });
    $("#div-graficoCC_Mac .jqplot-highlighter-tooltip").css("font-size", "15pt");
    ctactegrafico = plot1;
}
function imprimirCronogramaPagosConvenioCC_Mac(idCorrConvenio) {
    $.download('ImprimirCronogramaPagosConvenio.htm', 'filename=reporte&format=pdf&idCorrConvenio=' + idCorrConvenio, "btnVerCroPagConvCC_Mac", "mensajeCC_Mac",
            "GENERANDO CRONOGRAMA DE PAGOS DE CONVENIO", "CRONOGRAMA DE PAGOS DE CONVENIO GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR CRONOGRAMA DE PAGOS DE CONVENIO");
}
function imprimirTicketCtaCte(numInscripcion) {
    $.get("reportes/ticketctacte.htm?ni=" + numInscripcion, function (data) {
        var rpta = document.getElementById("imprenta").imprimir2(corrigeFormatoTicket(data));
        if (rpta == "NOPE") {
            $("#dialog-sisgeco-ticketera-mensaje").text("No se ha podido Imprimir");
            crearDialogInformacion("#dialog-sisgeco-ticketera", null, 300, 200, "Cerrar", "Sisgeco");
            $("#dialog-sisgeco-ticketera").dialog("open");
            //console.log("No se ha podido Imprimir");
        } else if (rpta == "IMPOK") {
            console.log("Impresion Satisfactoria");
        } else {
            $("#dialog-sisgeco-ticketera-mensaje").text(rpta);
            crearDialogInformacion("#dialog-sisgeco-ticketera", null, 300, 200, "Cerrar", "Sisgeco");
            $("#dialog-sisgeco-ticketera").dialog("open");
        }
    });
}

function verDetalleRecaudacionCC_Mac() {
    $("#dialog-recaudacionCC_Mac").dialog("destroy");
    $("#dialog-recaudacionCC_Mac").html("<div id='dialog-recaudacionDetalleCC_Mac'></div>");
    crearDialog({
        div: "#dialog-recaudacionCC_Mac",
        escape: true,
        autoOpen: false,
        alto: 250,
        ancho: 700,
        titulo: "DETALLE DE RECAUDACI&Oacute;N",
        funcionOpen: function () {
        },
        botones: [
            {
                text: "Aceptar",
                click: function () {
                    $("#dialog-recaudacionCC_Mac").dialog("close");
                }
            }]
    });
    var rowId = $(tablaCC_Mac).getGridParam('selrow');
    if (rowId !== null) {
        setMensaje("#mensajeCC_Mac", "", MSG.INFO);
        var row = $(tablaCC_Mac).getRowData(rowId);
        var tipoAnexo = row.tipoAnexo;
        switch (tipoAnexo) {
            case TIPO_ANEXO_CTACTE.NOTA:
            case TIPO_ANEXO_CTACTE.FACTURACION:
            case TIPO_ANEXO_CTACTE.COLATERAL:
            case TIPO_ANEXO_CTACTE.NCOB:
            case TIPO_ANEXO_CTACTE.CELECTR:
                $.ajax({ 
                    url: "seguridadComercial/ctacte/" + row.id_corr + ".htm",
                    success: function (data, textStatus, jqXHR) {
                        $("#dialog-recaudacionDetalleCC_Mac").html(data);
                    }
                });
                break;
            default:
                break;
        }
        $("#dialog-recaudacionCC_Mac").dialog("open");
    } else {
        setMensaje("#mensajeCC_Mac", "SELECCIONE UNA FILA DE LA TABLA", MSG.FRACASO);
    }
}