var IdTipoDocumentoSustento_COB_ASF = new Array();
IdTipoDocumentoSustento_COB_ASF[1] = "R Fact.";
IdTipoDocumentoSustento_COB_ASF[2] = "R Col.";
IdTipoDocumentoSustento_COB_ASF[3] = "N Cred.";
IdTipoDocumentoSustento_COB_ASF[4] = "N Deb.";
IdTipoDocumentoSustento_COB_ASF[5] = "N Pago.";
IdTipoDocumentoSustento_COB_ASF[6] = "N Cob.";

function inicia_rec_Cob_AnalisisSaldoAFavor() {
    $("#btnBuscarRecibo_COB_ASF").button();
    estilizaBoton("#btnBuscarRecibo_COB_ASF", BTN.BUSCAR);
    $("#txtImporteEntregado_COB_ASF").attr("disabled", true);
    $("#btnPagarRecibo_COB_ASF").button();
    estilizaBoton("#btnPagarRecibo_COB_ASF", BTN.ACEPTAR);
    $("#btnPagarRecibo_COB_ASF").button('option', 'disabled', true);
    creaTabla_COB_ASF();
    creaTablaAplicar_COB_ASF();
    $.addBtnImprimir("#tbDetalle_COB_ASF");

    crearDialogMensajeConfirmacion("#dialog-ConfirmarSeleccionReciboPagar_COB_ASF", null, function () {
        seleccionarRecibos_COB_ASF(true);//marcar los recibos anteriores
    },
            null, "NO PUEDE SELECCIONAR ESTE RECIBO, DEBE SELECCIONAR El(LOS) RECIBO(S) ANTERIOR(ES). \u00BFDESEA REALIZAR DICHA OPERACI\xD3N?");

    crearDialogMensajeConfirmacion("#dialog-ConfirmarDeseleccionReciboPagar_COB_ASF", null, function () {
        seleccionarRecibos_COB_ASF(false);//desmarcar los recibos posteriores
    },
            null, "NO PUEDE DESELECCIONAR ESTE RECIBO, DEBE DESELECCIONAR El(LOS) RECIBO(S) POSTERIOR(ES). \u00BFDESEA REALIZAR DICHA OPERACI\xD3N?");
    
    
    saltoSiguiente("#txtSuminitro_COB_ASF", "#btnBuscarRecibo_COB_ASF", "num");
    saltoSiguiente("#txtImporteEntregado_COB_ASF", null, "num", 2, function () {
        calcularVuelto_COB_ASF();
    });

    $("#btnBuscarRecibo_COB_ASF").click(function () {
        buscarRecibosPendientesSuministro_COB_ASF();
    });
    
    $("#btnPagarRecibo_COB_ASF").click(function () {
        alert("\u00BFNECESITAS AYUDA?");
    });
    
    $("#txtSuminitro_COB_ASF").focus();
    
    buscaEscogeSuministro({
        input: '#txtSuminitro_COB_ASF',
        btn: '#btnBuscarRecibo_COB_ASF'
    });

    $("#chkPagarTodosRecibos_COB_ASF").click(function () {
        marcarTodosRecibos_COB_ASF($(this).is(":checked"));
    });
    
    $(".divComplementoTP_COB_ASF").hide();
}

function creaTabla_COB_ASF() {
    var lastSel;
    jQuery("#tbDetalle_COB_ASF").jqGrid({
        datatype: "local",
        height: '250px',
        width: 'auto',
        rowNum: 15,
        rowList: [15],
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
                    dataEvents: [dataEventsChkJqgrid("#tbDetalle_COB_ASF", {
                            'id': '0',
                            'codigoRecibo': '',
                            'fechaVencimiento': '',
                            'montoTotal': '0.00',
                            'chk_recibo': ''
                        }, function (e) {
                            if (!$(e.target).is(':checked')) {
                                mdchChkPagarTodosRecibos_COB_ASF(false);
                            } else {
                                if (esUltimoRecibo_COB_ASF())
                                    mdchChkPagarTodosRecibos_COB_ASF(true);
                            }
                            actualizarImporteTotalPagar_COB_ASF();
                        })]
                },
                search: false
            }
        ],
        onSelectRow: function (id) {
            if (id && id !== lastSel) {
                $("#tbDetalle_COB_ASF").saveRow(lastSel, true, 'clientArray');
                lastSel = id;
            }
            $("#tbDetalle_COB_ASF").editRow(id, true);
            /*
            var recibo = $("#tbDetalle_COB_ASF").getRowData(id);
            if (recibo.chk_recibo == 'NO') {
                if (verificarSeleccionarRecibo_COB_ASF(recibo, '1')) {//1: Seleccionar
                    $("#tbDetalle_COB_ASF").editRow(id, true);
                } else {
                    $("#dialog-ConfirmarSeleccionReciboPagar_COB_ASF").dialog("open");
                }
            } else if (recibo.chk_recibo == 'SI') {
                if (verificarSeleccionarRecibo_COB_ASF(recibo, '0')) {//0: Deseleccionar
                    $("#tbDetalle_COB_ASF").editRow(id, true);
                } else {
                    $("#dialog-ConfirmarDeseleccionReciboPagar_COB_ASF").dialog("open");
                }
            }
            */
        },
        viewrecords: true,
        pager: '#ptbDetalle_COB_ASF',
        loadtext: 'cargando',
        emptyrecords: 'No hay resultados',
        caption: "DOCUMENTOS PENDIENTES DE PAGO"
    });
}
function creaTablaAplicar_COB_ASF() {
    var lastSel;
    jQuery("#tbDetalleAplicar_COB_ASF").jqGrid({
        datatype: "local",
        height: '250px',
        width: 'auto',
        rowNum: 15,
        rowList: [15],
        colNames: ['ID', 'TIPO', 'N\u00B0 Recibo','Periodo', 'Monto', '\xBFAplicar?'],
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
                    dataEvents: [dataEventsChkJqgrid("#tbDetalleAplicar_COB_ASF", {
                            'id': '0',
                            'codigoRecibo': '',
                            'fechaVencimiento': '',
                            'montoTotal': '0.00',
                            'chk_recibo': ''
                        }, function (e) {
                            actualizarImporteTotalPagar_COB_ASF();
                        })]
                },
                search: false
            }
        ],
        onSelectRow: function (id) {
            if (id && id !== lastSel) {
                $("#tbDetalleAplicar_COB_ASF").saveRow(lastSel, true, 'clientArray');
                lastSel = id;
            }
            var recibo = $("#tbDetalleAplicar_COB_ASF").getRowData(id);
            if (recibo.chk_recibo == 'NO') {
//                if (verificarSeleccionarRecibo_COB_ASF(recibo, '1')) {//1: Seleccionar
                $("#tbDetalleAplicar_COB_ASF").editRow(id, true);
//                } else {
                //$("#dialog-ConfirmarSeleccionReciboPagar_COB_ASF").dialog("open");
//                }
            } else if (recibo.chk_recibo == 'SI') {
//                if (verificarSeleccionarRecibo_COB_ASF(recibo, '0')) {//0: Deseleccionar
                $("#tbDetalleAplicar_COB_ASF").editRow(id, true);
//                } else {
                //$("#dialog-ConfirmarDeseleccionReciboPagar_COB_ASF").dialog("open");
//                }
            }
        },
        viewrecords: true,
        pager: '#ptbDetalleAplicar_COB_ASF',
        loadtext: 'cargando',
        emptyrecords: 'No hay resultados',
        caption: "DOCUMENTOS DE APLICACI\xD3N"
    });
}
function buscarRecibosPendientesSuministro_COB_ASF() {
    $("#lblNumCliente_COB_ASF").val("");
    $("#lblNumSuministro_COB_ASF").val("");
    $("#lblNumDireccion_COB_ASF").val("");
    $("#lblcodCatastral_COB_ASF").val("");
    $("#lblCategoriasSuministro_COB_ASF").val("");
    $("#txtImporteEntregado_COB_ASF").val("");
    $("#lblVueltoCalculado_COB_ASF").html("");
    $("#tbDetalle_COB_ASF").clearGridData();
    $("#tbDetalleAplicar_COB_ASF").clearGridData();
    var numSuministro = $("#txtSuminitro_COB_ASF").val();
    var camposObligatorios = [];
    camposObligatorios.push({
        id: "#txtSuminitro_COB_ASF",
        descripcion: "SUMINISTRO"
    });
    var mensaje = evaluarCamposVacios(camposObligatorios);
    if ($.trim(mensaje).length != 0) {
        $("#mensaje_COB_ASF").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        $("#txtSuminitro_COB_ASF").focusSelAll();
        return;
    }

    ajaxGeneral("consultaBuscarRecibosFacturacionPendientesSuministro.htm", {
        numSuministro: numSuministro
    },
    function () {
        $("#btnBuscarRecibo_COB_ASF").blur();
        $("#btnBuscarRecibo_COB_ASF").button("option", "disabled", true);
        adco("#txtImporteEntregado_COB_ASF", false);
        adco("#chkPagarTodosRecibos_COB_ASF", false);
        mdch("#chkPagarTodosRecibos_COB_ASF", false);
        adcoui("#btnBuscarRecibo_COB_ASF", false);
        adcoui("#btnPagarRecibo_COB_ASF", false);
        $("#txtTotalPagar_COB_ASF").val("");
        $("#mensaje_COB_ASF").html('<span class="lbinfo">BUSCANDO RECIBO...</span>');
        $(".divComplementoTP_COB_ASF").hide();
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    setMensaje("#mensaje_COB_ASF", mensaje, 2);
                    var datare = JSON.parse(data);
                    var dataHeader = datare.suministroHeader;
                    var listaDocumentosNegocioPendientes = new Array();
                    var listaDocumentosNegocioAplicables = new Array();
                    llenarDatosHeader_COB_ASF(dataHeader);

                    $("#btnBuscarRecibo_COB_ASF").button("option", "disabled", false);
                    for (var i in datare.listaDocumentosNegocioPendientes) {
                        if (parseInt(datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento) === 1
                                || parseInt(datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento) === 4
                                || (parseInt(datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento) === 6 && Number(datare.listaDocumentosNegocioPendientes[i].monto) > 0)
                                ) {
                            datare.listaDocumentosNegocioPendientes[i].id = datare.listaDocumentosNegocioPendientes[i].idCorr;
                            datare.listaDocumentosNegocioPendientes[i].tipoDocumentoPagar = datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento;
                            datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento = IdTipoDocumentoSustento_COB_ASF[datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento];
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
                            datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento = IdTipoDocumentoSustento_COB_ASF[datare.listaDocumentosNegocioPendientes[i].tipoDocumentoSustento];
                            datare.listaDocumentosNegocioPendientes[i].codigoRecibo = datare.listaDocumentosNegocioPendientes[i].serie + "-" + datare.listaDocumentosNegocioPendientes[i].numero + "-" + datare.listaDocumentosNegocioPendientes[i].verificacion;
                            datare.listaDocumentosNegocioPendientes[i].periodoFacturacion = datare.listaDocumentosNegocioPendientes[i].mes + "/" + datare.listaDocumentosNegocioPendientes[i].anio;
                            datare.listaDocumentosNegocioPendientes[i].chk_recibo = 'NO';
                            datare.listaDocumentosNegocioPendientes[i].montoTotal = Number(datare.listaDocumentosNegocioPendientes[i].monto).toFixed(2);
                            listaDocumentosNegocioAplicables.push(datare.listaDocumentosNegocioPendientes[i]);
                        }
                    }
                    $("#tbDetalle_COB_ASF").jqGrid('setGridParam', {
                        data: listaDocumentosNegocioPendientes
                    });
                    $("#tbDetalleAplicar_COB_ASF").jqGrid('setGridParam', {
                        data: listaDocumentosNegocioAplicables
                    });
                    $("#tbDetalle_COB_ASF").trigger('reloadGrid');
                    $("#tbDetalleAplicar_COB_ASF").trigger('reloadGrid');
                    adcoui("#btnPagarRecibo_COB_ASF", true);
                    adco("#txtImporteEntregado_COB_ASF", true);
                    radco("#txtImporteEntregado_COB_ASF", false);
                    adco("#chkPagarTodosRecibos_COB_ASF", true);

                    var montoTotal = 0.00;
                    $("#txtTotalPagar_COB_ASF").val(Number(montoTotal).toFixed(2));
                    $("#chkPagarTodosRecibos_COB_ASF").attr('checked', 'true');
                    marcarTodosRecibos_COB_ASF($("#chkPagarTodosRecibos_COB_ASF").is(":checked"));

                }, function (mensaje) {
            $("#mensaje_COB_ASF").html(mensaje);
            $("#txtSuminitro_COB_ASF").focus();
        }, function (mensaje) {
            $("#mensaje_COB_ASF").html(mensaje);
            $("#txtSuminitro_COB_ASF").focus();
        });
    }, function () {
    }, function () {
        $("#btnBuscarRecibo_COB_ASF").button("option", "disabled", false);
    });
}
function llenarDatosHeader_COB_ASF(dataHeader) {
    $("#lblNumSuministro_COB_ASF").val(dataHeader.numInscripcion);
    $("#lblNumCliente_COB_ASF").val(dataHeader.nombreCliente);
    $("#lblNumDireccion_COB_ASF").val(dataHeader.direccionPredio);
    $("#lblcodCatastral_COB_ASF").val(dataHeader.codCatastral);
    $("#lblCategoriasSuministro_COB_ASF").val(dataHeader.cadenaCategoriasAbreviatVigente);
}
function actualizarImporteTotalPagar_COB_ASF() {
    var montoTotal = 0.00;
    var listaRecibos = $("#tbDetalle_COB_ASF").getGridParam('data');
    var listaAplicables = $("#tbDetalleAplicar_COB_ASF").getGridParam('data');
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
    $("#txtTotalPagar_COB_ASF").val(montoTotal);
    calcularVuelto_COB_ASF();
}

function marcarTodosRecibos_COB_ASF(flag) {
    var montoTotal = 0.00;
    var montoAplicar = getMontoTotalAplicar_COB_ASF();
    var lista = $("#tbDetalle_COB_ASF").getGridParam('data');
    if (flag) {
        for (var i in lista) {
            lista[i].chk_recibo = 'SI';
            montoTotal = parseFloat(montoTotal) + parseFloat(lista[i].montoTotal);
        }
        $("#ptbDetalle_COB_ASF #last").click();
    } else {
        for (var j in lista) {
            lista[j].chk_recibo = 'NO';
        }
        $("#ptbDetalle_COB_ASF #first").click();
    }
    $("#tbDetalle_COB_ASF").trigger('reloadGrid');
    $("#txtTotalPagar_COB_ASF").val(Number(montoTotal - montoAplicar).toFixed(2));
    calcularVuelto_COB_ASF();
}

function verificarSeleccionarRecibo_COB_ASF(recibo, opcion) {
    var listaRecibos = $("#tbDetalle_COB_ASF").getGridParam('data');
    var mesRecibo = Number(recibo.periodoFacturacion.split("/")[0]);
    var anioRecibo = Number(recibo.periodoFacturacion.split("/")[1]);
    var mesReciboAux, anioReciboAux, flagPagoAux;
    $("#txtMesReciboSeleccionado_COB_ASF").val(mesRecibo);
    $("#txtAnioReciboSeleccionado_COB_ASF").val(anioRecibo);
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

function seleccionarRecibos_COB_ASF(flag) {
    var mesRecibo = Number($("#txtMesReciboSeleccionado_COB_ASF").val());
    var anioRecibo = Number($("#txtAnioReciboSeleccionado_COB_ASF").val());
    var listaRecibos = $("#tbDetalle_COB_ASF").getGridParam('data');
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
        if (esUltimoRecibo_COB_ASF())
            mdchChkPagarTodosRecibos_COB_ASF(true);
    } else {
        montoTotal = parseFloat($("#txtTotalPagar_COB_ASF").val());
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
        mdchChkPagarTodosRecibos_COB_ASF(false);
    }
    $("#tbDetalle_COB_ASF").trigger('reloadGrid');
    $("#txtTotalPagar_COB_ASF").val(Number(montoTotal).toFixed(2));
    calcularVuelto_COB_ASF();
}

/*Deseleccionar el chechk PAGAR TODOS RECIBOS*/
function mdchChkPagarTodosRecibos_COB_ASF(op) {
    mdch("#chkPagarTodosRecibos_COB_ASF", op);
}

function esUltimoRecibo_COB_ASF() {
    var listaRecibos = $("#tbDetalle_COB_ASF").getGridParam('data');
    var cantSeleccionados = 0;
    for (var i in listaRecibos) {
        if (listaRecibos[i].chk_recibo === 'SI')
            cantSeleccionados++;
    }
    return cantSeleccionados === listaRecibos.length;
}

function getMontoTotalAplicar_COB_ASF() {
    var lDocAplicar = $("#tbDetalleAplicar_COB_ASF").getGridParam('data');
    var tAplicar = 0.00;
    for (var i in lDocAplicar) {
        if (lDocAplicar[i].chk_recibo === 'SI') {
            tAplicar = parseFloat(tAplicar) - parseFloat(lDocAplicar[i].montoTotal);
        }
    }
    return tAplicar;
}

function calcularVuelto_COB_ASF(){
    $("#lblVueltoCalculado_COB_ASF").html("");
    if (trim($("#txtImporteEntregado_COB_ASF").val()).length !== 0)
    {
        var vuelto = $("#txtImporteEntregado_COB_ASF").val() - $("#txtTotalPagar_COB_ASF").val();
        if (vuelto >= 0) {
            $("#lblVueltoCalculado_COB_ASF").html(redondea(vuelto, 2));
            setMensaje("#mensaje_COB_ASF", "REVISE VUELTO", 2);
        }else {
            setMensaje("#mensaje_COB_ASF", "IMPORTE ENTREGADO DEBE SER MAYOR AL TOTAL A PAGAR", 3);
            $("#txtImporteEntregado_COB_ASF").focus();
        }
    }
}
