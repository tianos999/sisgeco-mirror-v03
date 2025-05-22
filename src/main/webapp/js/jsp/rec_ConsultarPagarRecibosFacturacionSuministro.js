var IdTipoDocumentoSustento_CPRFS = new Array();
IdTipoDocumentoSustento_CPRFS[1] = "R Fact.";
IdTipoDocumentoSustento_CPRFS[2] = "R Col.";
IdTipoDocumentoSustento_CPRFS[3] = "N Cred.";
IdTipoDocumentoSustento_CPRFS[4] = "N Deb.";
IdTipoDocumentoSustento_CPRFS[5] = "N Pago.";
IdTipoDocumentoSustento_CPRFS[6] = "N Cob.";
var flagPagarCualquierRecibo_CPRFS = true;

function inicia_rec_ConsultarPagarRecibosFacturacionSuministro() {
    $("#btnBuscarRecibo_CPRFS").button();
    $("#btnBuscarAvanzada_CPRFS").button();
    estilizaBoton("#btnBuscarRecibo_CPRFS", BTN.BUSCAR);
    estilizaBoton("#btnBuscarAvanzada_CPRFS", BTN.BUSCAR);
    $("#txtImporteEntregado_CPRFS").attr("disabled", true);
    $("#trEstablecimientoPRF").hide();
    creaTabla_CPRFS();
    creaTablaAplicar_CPRFS();
    $.addBtnImprimir("#tbDetalle_CPRFS");

    crearDialogMensajeConfirmacion("#dialog-ConfirmarSeleccionReciboPagar_CPRFS", null, function () {
        seleccionarRecibos_CPRFS(true);//marcar los recibos anteriores
    },
            null, "NO PUEDE SELECCIONAR ESTE RECIBO, DEBE SELECCIONAR El(LOS) RECIBO(S) ANTERIOR(ES). \u00BFDESEA REALIZAR DICHA OPERACI\xD3N?");

    crearDialogMensajeConfirmacion("#dialog-ConfirmarDeseleccionReciboPagar_CPRFS", null, function () {
        seleccionarRecibos_CPRFS(false);//desmarcar los recibos posteriores
    },
            null, "NO PUEDE DESELECCIONAR ESTE RECIBO, DEBE DESELECCIONAR El(LOS) RECIBO(S) POSTERIOR(ES). \u00BFDESEA REALIZAR DICHA OPERACI\xD3N?");


    saltoSiguiente("#txtSuminitro_CPRFS", "#btnBuscarRecibo_CPRFS", "num");
    saltoSiguiente("#txtImporteEntregado_CPRFS", null, "num", 2, function () {
        calcularVuelto_CPRFS();
    });

    $("#btnBuscarRecibo_CPRFS").click(function () {
        buscarRecibosPendientesSuministro_CPRFS();
    });

    $("#txtSuminitro_CPRFS").focus();

    buscaEscogeSuministro({
        input: '#txtSuminitro_CPRFS',
        btn: '#btnBuscarRecibo_CPRFS'
    });

    $("#chkPagarTodosRecibos_CPRFS").click(function () {
        marcarTodosRecibos2_CPRFS($(this).is(":checked"));
    });
    $("#chkAplicarTodasRebajas_CPRFS").click(function () {
        marcarTodosDocumentosAplicar_CPRFS($(this).is(":checked"));
    });
    $("#btnBuscarAvanzada_CPRFS").click(function () {
        $("#btnBuscarAvanzada_CPRFS").button('option', 'disabled', true);
        var comp = {
            input: '#txtSuminitro_CPRFS',
            btn: '#btnBuscarRecibo_CPRFS'
        };
        busquedaAvanzadaButton(comp);
        $("#btnBuscarAvanzada_CPRFS").button('option', 'disabled', false);
    });
    $(".divComplementoTP_CPRFS").hide();
}

function creaTabla_CPRFS() {
    var lastSel;
    jQuery("#tbDetalle_CPRFS").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 'auto',
        rowNum: 10,
        rowList: [10],
        colNames: ['ID', 'TIPO', 'N\u00B0 Recibo', 'Periodo', 'Vencimiento', 'Monto', '\xBFCancelar?'],
        colModel: [
            {
                name: 'id',
                index: 'id',
                key: true,
                hidden: true,
                width: 1,
                align: 'center'
            }, {
                name: 'tipoDocumentoSustento',
                index: 'tipoDocumentoSustento',
                key: true,
                width: 30,
                align: 'center'
            },
            {
                name: 'codigoRecibo',
                index: 'codigoRecibo',
                width: 100,
                align: "center",
                sortable: false
            },
            {
                name: 'periodoFacturacion',
                index: 'periodoFacturacion',
                width: 50,
                align: "center",
                sortable: false
            },
            {
                name: 'fechaVencimiento',
                index: 'fechaVencimiento',
                width: 70,
                align: "center",
                sortable: false
            },
            {
                name: 'montoTotal',
                index: 'montoTotal',
                width: 60,
                align: "right",
                sortable: false
            },
            {
                name: 'chk_recibo',
                index: 'chk_recibo',
                width: 65,
                align: 'center',
                editable: true,
                edittype: "checkbox",
                editoptions: {
                    value: "SI:NO",
                    dataEvents: [dataEventsChkJqgrid("#tbDetalle_CPRFS", {
                            'id': '0',
                            'codigoRecibo': '',
                            'fechaVencimiento': '',
                            'montoTotal': '0.00',
                            'chk_recibo': ''
                        }, function (e) {
                            if (!$(e.target).is(':checked')) {
                                mdchChkPagarTodosRecibos_CPRFS(false);
                            } else {
                                if (esUltimoRecibo_CPRFS())
                                    mdchChkPagarTodosRecibos_CPRFS(true);
                            }
                            actualizarImporteTotalPagar_CPRFS();
                        })]
                },
                search: false
            }
        ],
        onSelectRow: function (id) {
            if (id && id !== lastSel) {
                $("#tbDetalle_CPRFS").saveRow(lastSel, true, 'clientArray');
                lastSel = id;
            }
            var recibo = $("#tbDetalle_CPRFS").getRowData(id);
            if (recibo.chk_recibo == 'NO') {
                if (flagPagarCualquierRecibo_CPRFS == true)
                    $("#tbDetalle_CPRFS").editRow(id, true);
                else {
                    if (verificarSeleccionarRecibo_CPRFS(recibo, '1')) {//1: Seleccionar
                        $("#tbDetalle_CPRFS").editRow(id, true);
                    } else {
                        $("#dialog-ConfirmarSeleccionReciboPagar_CPRFS").dialog("open");
                    }
                }
            } else if (recibo.chk_recibo == 'SI') {
                if (flagPagarCualquierRecibo_CPRFS == true)
                    $("#tbDetalle_CPRFS").editRow(id, true);
                else {
                    if (verificarSeleccionarRecibo_CPRFS(recibo, '0')) {//0: Deseleccionar
                        $("#tbDetalle_CPRFS").editRow(id, true);
                    } else {
                        $("#dialog-ConfirmarDeseleccionReciboPagar_CPRFS").dialog("open");
                    }
                }
            }
        },
        viewrecords: true,
        pager: '#ptbDetalle_CPRFS',
        loadtext: 'cargando',
        emptyrecords: 'No hay resultados',
        caption: "DOCUMENTOS PENDIENTES DE PAGO"
    });
}
function creaTablaAplicar_CPRFS() {
    var lastSel;
    jQuery("#tbDetalleAplicar_CPRFS").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 'auto',
        rowNum: 10,
        rowList: [10],
        colNames: ['ID', 'TIPO', 'N\u00B0 Recibo', 'Periodo', 'Monto', '\xBFAplicar?'],
        colModel: [
            {
                name: 'id',
                index: 'id',
                key: true,
                hidden: true,
                width: 1,
                align: 'center'
            }, {
                name: 'tipoDocumentoSustento',
                index: 'tipoDocumentoSustento',
                key: true,
                width: 30,
                align: 'center'
            },
            {
                name: 'codigoRecibo',
                index: 'codigoRecibo',
                width: 100,
                align: "center",
                sortable: false
            },
            {
                name: 'periodoFacturacion',
                index: 'periodoFacturacion',
                width: 50,
                align: "center",
                sortable: false
            },
            {
                name: 'montoTotal',
                index: 'montoTotal',
                width: 60,
                align: "right",
                sortable: false
            },
            {
                name: 'chk_recibo',
                index: 'chk_recibo',
                width: 55,
                align: 'center',
                editable: true,
                edittype: "checkbox",
                editoptions: {
                    value: "SI:NO",
                    dataEvents: [dataEventsChkJqgrid("#tbDetalleAplicar_CPRFS", {
                            'id': '0',
                            'codigoRecibo': '',
                            'fechaVencimiento': '',
                            'montoTotal': '0.00',
                            'chk_recibo': ''
                        }, function (e) {
                            if (!$(e.target).is(':checked')) {
                                mdchChkAplicarTodasRebajas_CPRFS(false);
                            } else {
                                if (esUltimoRebaja_CPRFS())
                                    mdchChkAplicarTodasRebajas_CPRFS(true);
                            }                            
                            actualizarImporteTotalPagar_CPRFS();
                        })]
                },
                search: false
            }
        ],
        onSelectRow: function (id) {
            if (id && id !== lastSel) {
                $("#tbDetalleAplicar_CPRFS").saveRow(lastSel, true, 'clientArray');
                lastSel = id;
            }
            var recibo = $("#tbDetalleAplicar_CPRFS").getRowData(id);
            if (recibo.chk_recibo == 'NO') {
//                if (verificarSeleccionarRecibo_CPRFS(recibo, '1')) {//1: Seleccionar
                $("#tbDetalleAplicar_CPRFS").editRow(id, true);
//                } else {
                //$("#dialog-ConfirmarSeleccionReciboPagar_CPRFS").dialog("open");
//                }
            } else if (recibo.chk_recibo == 'SI') {
//                if (verificarSeleccionarRecibo_CPRFS(recibo, '0')) {//0: Deseleccionar
                $("#tbDetalleAplicar_CPRFS").editRow(id, true);
//                } else {
                //$("#dialog-ConfirmarDeseleccionReciboPagar_CPRFS").dialog("open");
//                }
            }
        },
        viewrecords: true,
        pager: '#ptbDetalleAplicar_CPRFS',
        loadtext: 'cargando',
        emptyrecords: 'No hay resultados',
        caption: "DOCUMENTOS DE APLICACI\xD3N"
    });
}
function buscarRecibosPendientesSuministro_CPRFS() {
    $("#lblNumCliente_CPRFS").val("");
    $("#lblNumSuministro_CPRFS").val("");
    $("#lblNumDireccion_CPRFS").val("");
    $("#lblcodCatastral_CPRFS").val("");
    $("#lblCategoriasSuministro_CPRFS").val("");
    $("#txtImporteEntregado_CPRFS").val("");
    $("#lblMontoRedondeo_PRFS").html("");
    $("#lblVueltoCalculado_CPRFS").html("");
    $("#tbDetalle_CPRFS").clearGridData();
    $("#tbDetalleAplicar_CPRFS").clearGridData();
    var numSuministro = $("#txtSuminitro_CPRFS").val();
    var camposObligatorios = [];
    camposObligatorios.push({
        id: "#txtSuminitro_CPRFS",
        descripcion: "SUMINISTRO"
    });
    var mensaje = evaluarCamposVacios(camposObligatorios);
    if ($.trim(mensaje).length != 0) {
        $("#mensaje_CPRFS").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        $("#txtSuminitro_CPRFS").focusSelAll();
        return;
    }

    ajaxGeneral("consultaBuscarRecibosFacturacionPendientesSuministro.htm", {
        numSuministro: numSuministro
    },
            function () {
                $("#btnBuscarRecibo_CPRFS").blur();
                $("#btnBuscarRecibo_CPRFS").button("option", "disabled", true);
                $("#btnBuscarAvanzada_CPRFS").button('option', 'disabled', true);
                adco("#txtImporteEntregado_CPRFS", false);
                adco("#chkPagarTodosRecibos_CPRFS", false);
                mdch("#chkPagarTodosRecibos_CPRFS", false);
                adco("#chkAplicarTodasRebajas_CPRFS", false);
                mdch("#chkAplicarTodasRebajas_CPRFS", false);
                adcoui("#btnBuscarRecibo_CPRFS", false);
                $("#txtTotalPagar_CPRFS").val("");
                $("#mensaje_CPRFS").html('<span class="lbinfo">BUSCANDO RECIBO...</span>');
                $(".divComplementoTP_CPRFS").hide();
            }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    setMensaje("#mensaje_CPRFS", mensaje, 2);
                    var datare = JSON.parse(data);
                    var dataHeader = datare.suministroHeader;
                    var listaDocumentosNegocioPendientes = new Array();
                    var listaDocumentosNegocioAplicables = new Array();
                    llenarDatosHeader_CPRFS(dataHeader);

                    $("#btnBuscarRecibo_CPRFS").button("option", "disabled", false);
                    for (var i in datare.listaDocumentosNegocioPendientes) {
                        if (parseInt(datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento) === 1
                                || parseInt(datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento) === 4
                                || (parseInt(datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento) === 6 && Number(datare.listaDocumentosNegocioPendientes[i].monto) > 0)
                                ) {
                            datare.listaDocumentosNegocioPendientes[i].id = datare.listaDocumentosNegocioPendientes[i].idCorr;
                            datare.listaDocumentosNegocioPendientes[i].tipoDocumentoPagar = datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento;
                            datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento = IdTipoDocumentoSustento_CPRFS[datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento];
                            datare.listaDocumentosNegocioPendientes[i].codigoRecibo = datare.listaDocumentosNegocioPendientes[i].serie + "-" + datare.listaDocumentosNegocioPendientes[i].numero + "-" + datare.listaDocumentosNegocioPendientes[i].verificacion;
                            datare.listaDocumentosNegocioPendientes[i].periodoFacturacion = datare.listaDocumentosNegocioPendientes[i].mes + "/" + datare.listaDocumentosNegocioPendientes[i].anio;
                            datare.listaDocumentosNegocioPendientes[i].chk_recibo = 'NO';
                            datare.listaDocumentosNegocioPendientes[i].montoTotal = Number(datare.listaDocumentosNegocioPendientes[i].monto).toFixed(2);
                            listaDocumentosNegocioPendientes.push(datare.listaDocumentosNegocioPendientes[i]);
                        } else if (
                                parseInt(datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento) === 3
                                || (parseInt(datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento) === 6 && Number(datare.listaDocumentosNegocioPendientes[i].monto) < 0)
                                ) {
                            datare.listaDocumentosNegocioPendientes[i].id = datare.listaDocumentosNegocioPendientes[i].idCorr;
                            datare.listaDocumentosNegocioPendientes[i].tipoDocumentoPagar = datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento;
                            datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento = IdTipoDocumentoSustento_CPRFS[datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento];
                            datare.listaDocumentosNegocioPendientes[i].codigoRecibo = datare.listaDocumentosNegocioPendientes[i].serie + "-" + datare.listaDocumentosNegocioPendientes[i].numero + "-" + datare.listaDocumentosNegocioPendientes[i].verificacion;
                            datare.listaDocumentosNegocioPendientes[i].periodoFacturacion = datare.listaDocumentosNegocioPendientes[i].mes + "/" + datare.listaDocumentosNegocioPendientes[i].anio;
                            datare.listaDocumentosNegocioPendientes[i].chk_recibo = 'NO';
                            datare.listaDocumentosNegocioPendientes[i].montoTotal = Number(datare.listaDocumentosNegocioPendientes[i].monto).toFixed(2);
                            listaDocumentosNegocioAplicables.push(datare.listaDocumentosNegocioPendientes[i]);
                        }
                    }
                    $("#tbDetalle_CPRFS").jqGrid('setGridParam', {
                        data: listaDocumentosNegocioPendientes
                    });
                    $("#tbDetalleAplicar_CPRFS").jqGrid('setGridParam', {
                        data: listaDocumentosNegocioAplicables
                    });
                    $("#tbDetalle_CPRFS").trigger('reloadGrid');
                    $("#tbDetalleAplicar_CPRFS").trigger('reloadGrid');
                    adco("#txtImporteEntregado_CPRFS", true);
                    radco("#txtImporteEntregado_CPRFS", false);
                    adco("#chkPagarTodosRecibos_CPRFS", true);
                    adco("#chkAplicarTodasRebajas_CPRFS", true);

                    var montoTotal = 0.00;
//                    $("#txtTotalPagar_CPRFS").val(Number(montoTotal).toFixed(2));
                    $("#chkPagarTodosRecibos_CPRFS").attr('checked', 'true');
                    $("#chkAplicarTodasRebajas_CPRFS").attr('checked', 'true');
                    marcarTodosRecibos2_CPRFS($("#chkPagarTodosRecibos_CPRFS").is(":checked"));
                    marcarTodosDocumentosAplicar_CPRFS($("#chkAplicarTodasRebajas_CPRFS").is(":checked"));

                }, function (mensaje) {
            $("#mensaje_CPRFS").html(mensaje);
            $("#txtSuminitro_CPRFS").focus();
        }, function (mensaje) {
            $("#mensaje_CPRFS").html(mensaje);
            $("#txtSuminitro_CPRFS").focus();
        });
    }, function () {
    }, function () {
        $("#btnBuscarRecibo_CPRFS").button("option", "disabled", false);
        $("#btnBuscarAvanzada_CPRFS").button('option', 'disabled', false);
    });
}
function llenarDatosHeader_CPRFS(dataHeader) {
    $("#lblNumSuministro_CPRFS").val(dataHeader.numInscripcion);
    $("#lblNumCliente_CPRFS").val(dataHeader.nombreCliente);
    $("#lblNumDireccion_CPRFS").val(dataHeader.direccionPredio);
    $("#lblcodCatastral_CPRFS").val(dataHeader.codCatastral);
    $("#lblCategoriasSuministro_CPRFS").val(dataHeader.cadenaCategoriasAbreviatVigente);
}
/*
function actualizarImporteTotalPagar_CPRFS() {
    var montoTotal = 0.00;
    var listaRecibos = $("#tbDetalle_CPRFS").getGridParam('data');
    var listaAplicables = $("#tbDetalleAplicar_CPRFS").getGridParam('data');
    var cantSel = 0;

    for (var i in listaRecibos) {
        if (listaRecibos[i].chk_recibo == "SI") {
            montoTotal = Number(montoTotal) + Number(listaRecibos[i].montoTotal);
            cantSel++;
        }
    }
    for (var i in listaAplicables) {
        if (listaAplicables[i].chk_recibo == "SI") {
            montoTotal = Number(montoTotal) + Number(listaAplicables[i].montoTotal);
            cantSel++;
        }
    }
    montoTotal = Number(montoTotal).toFixed(2);
    $("#txtTotalPagar_CPRFS").val(montoTotal);
    calcularVuelto_CPRFS();
}
*/
function actualizarImporteTotalPagar_CPRFS() {
    var montoTotal = 0.00;
    var listaRecibos = $("#tbDetalle_CPRFS").getGridParam('data');
    var listaAplicables = $("#tbDetalleAplicar_CPRFS").getGridParam('data');
    var cantSel = 0;

    for (var i in listaRecibos) {
        if (listaRecibos[i].chk_recibo == "SI") {            
            montoTotal = Number((Number(montoTotal) + Number(listaRecibos[i].montoTotal)).toFixed(2));            
            cantSel++;
        }
    }
    for (var i in listaAplicables) {
        if (listaAplicables[i].chk_recibo == "SI") {            
            montoTotal = Number((Number(montoTotal) + Number(listaAplicables[i].montoTotal)).toFixed(2));            
            cantSel++;
        }
    }    
    //if($("#txtIdTipoPago_PRFS").val() === TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO || $("#txtIdTipoPago_PRFS").val()===TIPO_PAGO_RECIBO.PAGO_MIXTO){
    if(true){
        $("#txtTotalPagar_CPRFS").val(redondeaMonto(montoTotal));
        $("#lblMontoRedondeo_CPRFS").html("(" + obtenerRedondeo(montoTotal) + ")");
        $("#txtMontoRedondeo_CPRFS").val(obtenerRedondeo(montoTotal));        
    }else{
        $("#txtTotalPagar_CPRFS").val(montoTotal.toFixed(2));
        $("#lblMontoRedondeo_CPRFS").html("(0.00)");
        $("#txtMontoRedondeo_CPRFS").val(0);        
    }            
    calcularVuelto_CPRFS();    
}

function marcarTodosRecibos_CPRFS(flag) {
    var montoTotal = 0.00;
    var montoAplicar = getMontoTotalAplicar_CPRFS();
    var lista = $("#tbDetalle_CPRFS").getGridParam('data');
    if (flag) {
        for (var i in lista) {
            lista[i].chk_recibo = 'SI';
            montoTotal = parseFloat(montoTotal) + parseFloat(lista[i].montoTotal);
        }
        $("#ptbDetalle_CPRFS #last").click();
    } else {
        for (var j in lista) {
            lista[j].chk_recibo = 'NO';
        }
        $("#ptbDetalle_CPRFS #first").click();
    }
    $("#tbDetalle_CPRFS").trigger('reloadGrid');
    $("#txtTotalPagar_CPRFS").val(Number(montoTotal - montoAplicar).toFixed(2));
    calcularVuelto_CPRFS();
}

function marcarTodosRecibos2_CPRFS(flag){  //Mejora de funcion marcarTodosRecibos_PRFS, se usa actualizarImporteTotalPagar_PRFS como unica funcion de calculo de montos
    var lista = $("#tbDetalle_CPRFS").getGridParam('data');
    if (flag) {
        for (var i in lista) lista[i].chk_recibo = 'SI';                    
        $("#ptbDetalle_CPRFS #last").click();
    } else {
        for (var j in lista) lista[j].chk_recibo = 'NO';       
        $("#ptbDetalle_CPRFS #first").click();
    }
    $("#tbDetalle_CPRFS").trigger('reloadGrid');
    actualizarImporteTotalPagar_CPRFS();
}

function marcarTodosDocumentosAplicar_CPRFS(flag) {
    var montoTotal = 0.00;
    var montoRecibos = getMontoTotalRecibos_CPRFS();
    var lista = $("#tbDetalleAplicar_CPRFS").getGridParam('data');
    if (flag) {
        for (var i in lista) {
            lista[i].chk_recibo = 'SI';
            montoTotal = parseFloat(montoTotal) + parseFloat(lista[i].montoTotal);
        }
    } else {
        for (var j in lista) {
            lista[j].chk_recibo = 'NO';
        }
    }
    $("#tbDetalleAplicar_CPRFS").trigger('reloadGrid');    
    $("#txtTotalPagar_CPRFS").val(Number(montoRecibos + montoTotal).toFixed(2));
    calcularVuelto_CPRFS();
}

function marcarTodosDocumentosAplicar2_CPRFS(flag) {  //Mejora de funcion marcarTodosDocumentosAplicar_PRFS, se usa actualizarImporteTotalPagar_PRFS como unica funcion de calculo de montos  
    var lista = $("#tbDetalleAplicar_CPRFS").getGridParam('data');
    if (flag) {
        for (var i in lista) lista[i].chk_recibo = 'SI';
    } else {
        for (var j in lista) lista[j].chk_recibo = 'NO';        
    }    
    $("#tbDetalleAplicar_CPRFS").trigger('reloadGrid');
    actualizarImporteTotalPagar_CPRFS();
}

function verificarSeleccionarRecibo_CPRFS(recibo, opcion) {
    var listaRecibos = $("#tbDetalle_CPRFS").getGridParam('data');
    var mesRecibo = Number(recibo.periodoFacturacion.split("/")[0]);
    var anioRecibo = Number(recibo.periodoFacturacion.split("/")[1]);
    var mesReciboAux, anioReciboAux, flagPagoAux;
    $("#txtMesReciboSeleccionado_CPRFS").val(mesRecibo);
    $("#txtAnioReciboSeleccionado_CPRFS").val(anioRecibo);
    if (opcion == '1') {
        for (var i in listaRecibos) {
            mesReciboAux = Number(listaRecibos[i].periodoFacturacion.split("/")[0]);
            anioReciboAux = Number(listaRecibos[i].periodoFacturacion.split("/")[1]);
            flagPagoAux = listaRecibos[i].chk_recibo;
            if (anioRecibo > anioReciboAux) {
                if (flagPagoAux == "NO") {
                    return false;
                }
            } else if (anioRecibo == anioReciboAux) {
                if (mesRecibo > mesReciboAux) {
                    if (flagPagoAux == "NO") {
                        return false;
                    }
                }
            }
        }
    } else if (opcion == '0') {
        for (var j in listaRecibos) {
            mesReciboAux = Number(listaRecibos[j].periodoFacturacion.split("/")[0]);
            anioReciboAux = Number(listaRecibos[j].periodoFacturacion.split("/")[1]);
            flagPagoAux = listaRecibos[j].chk_recibo;
            if (anioRecibo < anioReciboAux) {
                if (flagPagoAux == 'SI') {
                    return false;
                }
            } else if (anioRecibo == anioReciboAux) {
                if (mesRecibo < mesReciboAux) {
                    if (flagPagoAux == 'SI') {
                        return false;
                    }
                }
            }
        }
    }
    return true;
}

function seleccionarRecibos_CPRFS(flag) {
    var mesRecibo = Number($("#txtMesReciboSeleccionado_CPRFS").val());
    var anioRecibo = Number($("#txtAnioReciboSeleccionado_CPRFS").val());
    var listaRecibos = $("#tbDetalle_CPRFS").getGridParam('data');
    var mesReciboAux, anioReciboAux, montoTotal, flagPagoAux;
    if (flag) {
        montoTotal = 0.00;
        for (var i in listaRecibos) {
            mesReciboAux = Number(listaRecibos[i].periodoFacturacion.split("/")[0]);
            anioReciboAux = Number(listaRecibos[i].periodoFacturacion.split("/")[1]);
            if (anioRecibo > anioReciboAux) {
                listaRecibos[i].chk_recibo = 'SI';
                montoTotal = parseFloat(montoTotal) + parseFloat(listaRecibos[i].montoTotal);
            } else if (anioRecibo == anioReciboAux) {
                if (mesRecibo >= mesReciboAux) {
                    listaRecibos[i].chk_recibo = 'SI';
                    montoTotal = parseFloat(montoTotal) + parseFloat(listaRecibos[i].montoTotal);
                }
            }
        }
        if (esUltimoRecibo_CPRFS())
            mdchChkPagarTodosRecibos_CPRFS(true);
    } else {
        montoTotal = parseFloat($("#txtTotalPagar_CPRFS").val());
        for (var j in listaRecibos) {
            mesReciboAux = Number(listaRecibos[j].periodoFacturacion.split("/")[0]);
            anioReciboAux = Number(listaRecibos[j].periodoFacturacion.split("/")[1]);
            flagPagoAux = listaRecibos[j].chk_recibo;
            if (anioRecibo < anioReciboAux) {
                if (flagPagoAux == 'SI') {
                    listaRecibos[j].chk_recibo = 'NO';
                    montoTotal = parseFloat(montoTotal) - parseFloat(listaRecibos[j].montoTotal);
                }
            } else if (anioRecibo == anioReciboAux) {
                if (mesRecibo <= mesReciboAux) {
                    if (flagPagoAux == 'SI') {
                        listaRecibos[j].chk_recibo = 'NO';
                        montoTotal = parseFloat(montoTotal) - parseFloat(listaRecibos[j].montoTotal);
                    }
                }
            }
        }
        mdchChkPagarTodosRecibos_CPRFS(false);
    }
    $("#tbDetalle_CPRFS").trigger('reloadGrid');
    $("#txtTotalPagar_CPRFS").val(Number(montoTotal).toFixed(2));
    calcularVuelto_CPRFS();
}

/*Deseleccionar el chechk PAGAR TODOS RECIBOS*/
function mdchChkPagarTodosRecibos_CPRFS(op) {
    mdch("#chkPagarTodosRecibos_CPRFS", op);
}

function mdchChkAplicarTodasRebajas_CPRFS(op) {
    mdch("#chkAplicarTodasRebajas_CPRFS", op);
}

function esUltimoRecibo_CPRFS() {
    var listaRecibos = $("#tbDetalle_CPRFS").getGridParam('data');
    var cantSeleccionados = 0;
    for (var i in listaRecibos) {
        if (listaRecibos[i].chk_recibo === 'SI')
            cantSeleccionados++;
    }
    return cantSeleccionados === listaRecibos.length;
}

function esUltimoRebaja_CPRFS() {
    var listaRebajas = $("#tbDetalleAplicar_CPRFS").getGridParam('data');
    var cantSeleccionados = 0;
    for (var i in listaRebajas) {
        if (listaRebajas[i].chk_recibo === 'SI')
            cantSeleccionados++;
    }
    return cantSeleccionados === listaRebajas.length;
}

function getMontoTotalAplicar_CPRFS() {
    var lDocAplicar = $("#tbDetalleAplicar_CPRFS").getGridParam('data');
    var tAplicar = 0.00;
    for (var i in lDocAplicar) {
        if (lDocAplicar[i].chk_recibo === 'SI') {
            tAplicar = parseFloat(tAplicar) - parseFloat(lDocAplicar[i].montoTotal);
        }
    }
    return tAplicar;
}

function getMontoTotalRecibos_CPRFS() {
    var lRecibos = $("#tbDetalle_CPRFS").getGridParam('data');
    var tRecibos = 0.00;
    for (var i in lRecibos) {
        if (lRecibos[i].chk_recibo === 'SI') {
            tRecibos = parseFloat(tRecibos) + parseFloat(lRecibos[i].montoTotal);
        }
    }
    return tRecibos;
}

function calcularVuelto_CPRFS() {
    $("#lblVueltoCalculado_CPRFS").html("");
    if (trim($("#txtImporteEntregado_CPRFS").val()).length !== 0)
    {
        var vuelto = $("#txtImporteEntregado_CPRFS").val() - $("#txtTotalPagar_CPRFS").val();
        if (vuelto >= 0) {
            $("#lblVueltoCalculado_CPRFS").html(redondea(vuelto, 2));
            setMensaje("#mensaje_CPRFS", "REVISE VUELTO", 2);
        } else {
            setMensaje("#mensaje_CPRFS", "IMPORTE ENTREGADO DEBE SER MAYOR AL TOTAL A PAGAR", 3);
            $("#txtImporteEntregado_CPRFS").focus();
        }
    }
}
