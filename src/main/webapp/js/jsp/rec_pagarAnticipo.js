var realizoPagoPA_Rec = false;
function iniciarPagoAnticipo() {
    crearComponentesPA_Rec();
    asignarEventosPA_Rec();
}

function crearComponentesPA_Rec() {
    $("#btnBuscarPA_Rec").button();
    estilizaBoton("#btnBuscarPA_Rec", BTN.BUSCAR);
    $("#btnPagarAnticipoPA_Rec").button();
    estilizaBoton("#btnPagarAnticipoPA_Rec", BTN.ACEPTAR);
    $("#btnImprimirDuplicadoTicketPA_Rec").button();
    estilizaBoton("#btnImprimirDuplicadoTicketPA_Rec", BTN.IMPRIMIR);
    cargaDataAutoComp(datosPA_Rec.listaTipoPagoRecibo, "#txtIdTipoPagoPA_Rec", "#txtDescTipoPagoPA_Rec", "#txtTotalPagarPA_Rec", function (id) {
        var compHtml = {
            clDivComplemento: ".divComplementoTPPA_Rec",
            idTdComplemento: "#tdComplementariosPA_Rec",
            idDivComplTarjeta: "#divComplemTarjetaPA_Rec",
            idDivComplCheque: "#divComplemChequePA_Rec",
            idDivComplTransferencia: "#divComplemTransferenciaPA_Rec",
            idDivComplPagoMixto: "#divComplemPagoMixtoPA_Rec",
            idTxtNumOperacion: "#txtNumOperacionPosPA_Rec",
            idTxtCodCheque: "#txtCodChequePA_Rec",
            idTxtCodTransferencia: "#txtCodTransferenciaPA_Rec",
            idDivDialogPagoMixto: "#dialog-PagoMixtoPA_Rec",
            idTxtImporteEntregado: "#txtImporteEntregadoPA_Rec"
        };
        mostrarComplementariosAlPagar(id, compHtml);
    }, 1, null, function () {
        obtenerTipoPagoRecibo("#txtIdTipoPagoPA_Rec", "#txtDescTipoPagoPA_Rec", "#txtTotalPagarPA_Rec");
    });
    crearDialogMensajeConfirmacion("#dialog-ConfirmarReciboPagarPA_Rec", null, function () {
        realizarPagoAnticipoPA_Rec();
    }, null, "\u00BFDESEA REALIZAR EL PAGO ANTICIPO?");
    crearTablaListaPagoMixto('#tbListTiposPagosPMPA_Rec', obtenerListaTipoPagosPagoMixto($.grep(datosPA_Rec.listaTipoPagoRecibo, function (tipoPago) {
        return tipoPago.id.toString() !== TIPO_PAGO_RECIBO.PAGO_MIXTO.toString();
    })));
    crearDialogPagoMixto('#dialog-PagoMixtoPA_Rec', "#tbListTiposPagosPMPA_Rec", "#txtImporteEntregadoPA_Rec", "#mensajePMPA_Rec");
    $(".divComplementoTPPA_Rec").hide();
    crearTablaRecibosPA_Rec();
    $("#divRecibosPA_Rec").hide();
}

function asignarEventosPA_Rec() {
    saltoSiguiente("#txtSuminitroPA_Rec", "#btnBuscarPA_Rec", "num");
    saltoSiguiente("#txtTotalPagarPA_Rec", "#txtImporteEntregadoPA_Rec", "num", 2);
    saltoSiguiente("#txtImporteEntregadoPA_Rec", "#btnPagarAnticipoPA_Rec", "num", 2, function () {
        calcularVueltoPA_Rec();
    });
    saltoSiguiente("#txtNumOperacionPosPA_Rec", "#txtTotalPagarPA_Rec", 'num');
    saltoSiguiente("#txtCodChequePA_Rec", "#txtTotalPagarPA_Rec");
    saltoSiguiente("#txtCodTransferenciaPA_Rec", "#txtTotalPagarPA_Rec");
    buscaEscogeSuministro({
        input: '#txtSuminitroPA_Rec',
        btn: '#btnBuscarPA_Rec'
    });
    $("#btnBuscarPA_Rec").click(function () {
        buscarSuministroPA_Rec();
    });
    $("#btnPagarAnticipoPA_Rec").click(function () {
        evaluarComponentesEnvioPA_Rec();
    });
    $("#btnImprimirDuplicadoTicketPA_Rec").click(function () {
        imprimirDuplicadoTicketPA_Rec();
    });
    $("#btnVerDetallesPMPA_Rec").click(function () {
        $("#dialog-PagoMixtoPA_Rec").dialog("open");
    });
    $("#chkFlagRecibosPA_Rec").click(function () {
        if (valch("#chkFlagRecibosPA_Rec")) {
            $("#divRecibosPA_Rec").show('slow');
        } else {
            $("#divRecibosPA_Rec").hide('slow');
        }
    });
}

function crearTablaRecibosPA_Rec() {
    var lastSel;
    $("#tblRecibosPA_Rec").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 650,
        rowNum: 10,
        rowList: [5, 15, 25],
        colNames: ['Id', 'Recibo Fact.', 'Nota', 'Estado', 'Judicial','Periodo', 'Fecha Venc.', 'Monto', 'Monto Pend.', 'VolumenFacturado','&iquest;Select?'],
        colModel: [
            {name: 'id', index: 'id', width: 2, align: 'center', sortable: false, hidden: true, key: true},
            {name: 'reciboFact', index: 'reciboFact', width: 3, align: 'center', sortable: false},
            {name: 'reciboNota', index: 'reciboNota', width: 4, align: 'left', sortable: false, hidden: true},
            {name: 'estado', index: 'estado', width: 4, align: 'left', sortable: false},
            {name: 'judicial', index: 'judicial', width: 2, align: 'center', sortable: false},
            {name: 'periodoFact', index: 'periodoFact', width: 3, align: 'center', sortable: false},
            {name: 'fechaVencimiento', index: 'fechaVencimiento', width: 2, align: 'center', sortable: false},
            {name: 'montoTotal', index: 'montoTotal', width: 2, align: 'center', sortable: false},
            {name: 'montoPendiente', index: 'montoPendiente', width: 2, align: 'center', sortable: false, hidden: true},
            {name: 'volumenFacturado', index: 'volumenFacturado', width: 2, align: 'center', sortable: false, hidden: true},
            {name: 'sel', index: 'sel', width: 2, align: 'center', sortable: false, editable: true, edittype: "checkbox",
                editoptions: {
                    value: "SI:NO",
                    dataEvents: [dataEventsChkJqgrid("#tblRecibosPA_Rec", {
                            'id': '0',
                            'reciboPreferencia': '',
                            'reciboFact': '',
                            'reciboNota': '',
                            'estado': '',
                            'periodoFact': '',
                            'fechaVencimiento': '',
                            'montoTotal': '',
                            'montoPendiente': '',
                            'volumenFacturado': '',
                            'sel': ''
                        }, function () {
                            verificarSeleccionadoPA_Rec();
                        })]
                }
            }
        ],
        pager: "#pTblRecibosPA_Rec",
        viewrecords: true,
        hidegrid: false,
        caption: "RECIBOS EN RECLAMO Y EN JUDICIAL",
        sortname: 'id',
        sortorder: 'desc',
        onSelectRow: function (id) {
            if (id && id !== lastSel && !realizoPagoPA_Rec) {
                jQuery($("#tblRecibosPA_Rec")).saveRow(lastSel, true, 'clientArray');
                jQuery($("#tblRecibosPA_Rec")).editRow(id, true);
            }
            lastSel = id;
        }
    });

    $("#tblRecibosPA_Rec .ui-jqgrid .ui-jqgrid-bdiv").css({
        "position": "relative",
        "margin": "0em",
        padding: "0",
        "overflow-x": "hidden",
        "overflow-y": "visible",
        "text-align": "left"
    });
}

function verificarSeleccionadoPA_Rec() {
    var listaRecibos = $("#tblRecibosPA_Rec").getGridParam('data');
    var cantSel = 0;
    var idCorrRecFac;
    for (var i in listaRecibos) {
        if (listaRecibos[i].sel === "SI") {
            idCorrRecFac = listaRecibos[i].id;
            cantSel++;
        }
    }
    if (cantSel > 1) {
        setMensaje("#mensajePA_Rec", "SOLO DEBE SELECCIONAR UN RECIBO", MSG.FRACASO);
    } else {
        setMensaje("#mensajePA_Rec", "INGRESE EL IMPORTE DE PAGO A CUENTA", MSG.INFO);
        $("#txtTotalPagarPA_Rec").focus();
    }
    $("#hddIdCorrRecFacPA_Rec").val(idCorrRecFac);
    adcoui("#btnPagoACuentaPA_Rec", (cantSel <= 1));
}

function llenarTablaRecibosPA_Rec(recibos) {
    for (var i in recibos) {
        recibos[i].id = recibos[i].idCorrRecFac;
        recibos[i].montoTotal = Number(recibos[i].montoTotal).toFixed(2);
        recibos[i].montoPendiente = Number(recibos[i].montoPendiente).toFixed(2);
        recibos[i].reciboFact = recibos[i].codigoRecibo;
        recibos[i].reciboNota = "";
        recibos[i].estado = recibos[i].descEstadoReciboT;
        recibos[i].judicial = (recibos[i].flagJudicial ? "SI" : "");
        recibos[i].periodoFact = recibos[i].anioFacturacion + "-" + (recibos[i].mesFacturacion < 10 ? "0" + recibos[i].mesFacturacion : recibos[i].mesFacturacion);
        recibos[i].sel = "NO";
    }
    $("#tblRecibosPA_Rec").clearGridData();
    $("#tblRecibosPA_Rec").setDataJQrid(recibos);
    $("#tblRecibosPA_Rec").trigger('reloadGrid');
}

function buscarSuministroPA_Rec() {
    if (!hayCamposBusquedaVaciosPA_Rec()) {
        var exito = false;
        var suministro = $("#txtSuminitroPA_Rec").val();
        ajaxGeneral("buscarSuministroPagoAnticipo.htm", {
            suministro: suministro
        },
                function () {
                    $("#btnBuscarPA_Rec").blur();
                    setMensaje("#mensajePA_Rec", "BUSCANDO SUMINISTRO...", MSG.INFO);
                    $("#idCorrTicketParaDuplicadoPA_Rec").val("");
                    $("#btnImprimirDuplicadoTicketPA_Rec").hide();
                    $(".divComplementoTPPA_Rec").hide();
                    limpiarCamposSuministroPA_Rec();
                    habilitarCompBusqPA_Rec(false);
                    habilitarComponentesPA_Rec(false);
                    limpiarComponentesPagoMixto("#tbListTiposPagosPMPA_Rec", "#mensajePMPA_Rec");
                    $("#tblRecibosPA_Rec").clearGridData();
                    realizoPagoPA_Rec = false;
                }, function (datar) {
            ejecutarSuccessDefault(datar,
                    function (mensaje, data) {
                        setMensaje("#mensajePA_Rec", mensaje, MSG.INFO2);
                        var datare = JSON.parse(data);
                        llenarDatosSuministroPA_Rec(datare.suministroHeader);
                        llenarTablaRecibosPA_Rec(datare.listaRecibosPendientesFacturacion);
                        exito = true;
                    }, function (mensaje) {
                setMensaje("#mensajePA_Rec", mensaje, MSG.FRACASO);
            }, function (mensaje) {
                setMensaje("#mensajePA_Rec", mensaje, MSG.EXCEPTION);
            });
        }, function () {
        }, function () {
            habilitarComponentesPA_Rec(exito);
            habilitarCompBusqPA_Rec(true);
            if (exito) {
                asignarValorAC("#txtIdTipoPagoPA_Rec", "#txtDescTipoPagoPA_Rec", TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO);
                $("#txtIdTipoPagoPA_Rec").focus();
            } else {
                $("#txtSuminitroPA_Rec").focus();
            }
        });
    }
}

function hayCamposBusquedaVaciosPA_Rec() {
    var compBusq = [
        {
            id: "#txtSuminitroPA_Rec",
            descripcion: "SUMINISTRO"
        }
    ];
    var msje = evaluarCamposVacios(compBusq);
    if (isNotVacio(msje.trim())) {
        setMensaje("#mensajePA_Rec", "CAMPOS FALTANTES: " + msje, MSG.FRACASO);
        return true;
    }
    return false;
}

function llenarDatosSuministroPA_Rec(toSuministro) {
    $("#lblNumSuministroPA_Rec").val(toSuministro.numInscripcion);
    $("#lblNumClientePA_Rec").val(toSuministro.nombreCliente);
    $("#lblNumDireccionPA_Rec").val(toSuministro.direccionPredio);
    $("#lblcodCatastralPA_Rec").val(toSuministro.codCatastral);
}

function limpiarCamposSuministroPA_Rec() {
    $("#lblNumSuministroPA_Rec").val("");
    $("#lblNumClientePA_Rec").val("");
    $("#lblNumDireccionPA_Rec").val("");
    $("#lblcodCatastralPA_Rec").val("");
    $("#txtTotalPagarPA_Rec").val("");
    $("#txtImporteEntregadoPA_Rec").val("");
    $("#lblVueltoCalculadoPA_Rec").html("");
    asignarValorAC("#txtIdTipoPagoPA_Rec", "#txtDescTipoPagoPA_Rec", "");
}

function calcularVueltoPA_Rec() {
    $("#lblVueltoCalculadoPA_Rec").html("");
    if ($("#txtImporteEntregadoPA_Rec").val().trim().length !== 0)
    {
        var vuelto = $("#txtImporteEntregadoPA_Rec").val() - $("#txtTotalPagarPA_Rec").val();
        if (vuelto >= 0) {
            $("#lblVueltoCalculadoPA_Rec").html(redondea(vuelto, 2));
            adcoui("#btnPagarAnticipoPA_Rec", true);
            setMensaje("#mensajePA_Rec", "REVISE VUELTO", MSG.INFO2);
        } else {
            setMensaje("#mensajePA_Rec", "IMPORTE ENTREGADO DEBE SER MAYOR AL TOTAL A PAGAR", MSG.FRACASO);
            adcoui("#btnPagarAnticipoPA_Rec", false);
            $("#txtImporteEntregadoPA_Rec").focus();
        }
    } else {
        adcoui("#btnPagarAnticipoPA_Rec", true);
        setMensaje("#mensajePA_Rec", "PROCEDA A REALIZAR EL PAGO", MSG.INFO2);
    }
}

function habilitarComponentesPA_Rec(modo) {
    adco("#txtTotalPagarPA_Rec", modo);
    adco("#txtImporteEntregadoPA_Rec", modo);
    adcoui("#btnPagarAnticipoPA_Rec", modo);
    adco("#txtIdTipoPagoPA_Rec", modo);
}

function habilitarCompBusqPA_Rec(modo) {
    adco("#txtSuminitroPA_Rec", modo);
    adcoui("#btnBuscarPA_Rec", modo);
}

function afterReadyPagoAnticipo() {
    habilitarComponentesPA_Rec(false);
    validarSituacionRecaudadoryCajaPA_Rec();
    $("#txtSuminitroPA_Rec").focus();
    $("#btnImprimirDuplicadoTicketPA_Rec").hide();
}

function validarSituacionRecaudadoryCajaPA_Rec() {
    if (datosPA_Rec.isCajeroCerrado) {
        setMensaje("#mensajePA_Rec", "YA SE EFECTU&Oacute; CIERRE DE CAJA", MSG.FRACASO);
        habilitarCompBusqPA_Rec(false);
    } else {
        if (datosPA_Rec.isUsuarioEsRecaudador !== "true") {
            setMensaje("#mensajePA_Rec", datosPA_Rec.isUsuarioEsRecaudador, MSG.FRACASO);
            habilitarCompBusqPA_Rec(false);
        } else {
            if (datosPA_Rec.isCajaDiaAnteriorCerrada !== "true") {
                setMensaje("#mensajePA_Rec", datosPA_Rec.isCajaDiaAnteriorCerrada, MSG.FRACASO);
                habilitarCompBusqPA_Rec(false);
            }
        }
    }
}

function evaluarComponentesEnvioPA_Rec() {
    if (!hayCamposEnvioVaciosPA_Rec()) {
        $("#dialog-ConfirmarReciboPagarPA_Rec").dialog("open");
    }
}

function realizarPagoAnticipoPA_Rec() {
    var exito = false;
    var compHtml = {
        idTxtTipoPago: "#txtIdTipoPagoPA_Rec",
        idTxtMontoEntregado: "#txtImporteEntregadoPA_Rec",
        idLblMontoVuelto: "#lblVueltoCalculadoPA_Rec",
        idTxtNumOperacion: "#txtNumOperacionPosPA_Rec",
        idTxtCodCheque: "#txtCodChequePA_Rec",
        idTxtCodTransferencia: "#txtCodTransferenciaPA_Rec",
        idTxtTotalPagar: "#txtTotalPagarPA_Rec",
        idTablaPagoMixto: "#tbListTiposPagosPMPA_Rec"
    };
    var datosPago = getDatosComponentesComplementariosAlPagar(compHtml);
    datosPago.num_inscripcion = $("#lblNumSuministroPA_Rec").val();
    datosPago.idCorrRecFac = $("#hddIdCorrRecFacPA_Rec").val();
    ajaxGeneral("realizarPagoAnticipo.htm", {
        data: JSON.stringify(datosPago)
    },
            function () {
                $("#btnPagarAnticipoPA_Rec").blur();
                setMensaje("#mensajePA_Rec", "REALIZANDO PAGO ANTICIPO...", MSG.INFO);
                $("#idCorrTicketParaDuplicadoPA_Rec").val("");
                $("#btnImprimirDuplicadoTicketPA_Rec").hide();
                habilitarCompBusqPA_Rec(false);
                habilitarComponentesPA_Rec(false);
                realizoPagoPA_Rec = false;
            }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    setMensaje("#mensajePA_Rec", mensaje, MSG.INFO2);
                    var datare = JSON.parse(data);
                    $("#idCorrTicketParaDuplicadoPA_Rec").val(datare.idCorrTicket);
                    imprimirTicket(datare.idCorrTicket, false);
                    $("#btnImprimirDuplicadoTicketPA_Rec").show();
                    exito = true;
                    if (flagPendienteMarcacionMARD_Rec) {
                        $("#btnContinuarMARD_Rec").click();
                    }
                }, function (mensaje) {
            setMensaje("#mensajePA_Rec", mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensajePA_Rec", mensaje, MSG.EXCEPTION);
        });
    }, function () {
    }, function () {
        habilitarComponentesPA_Rec(!exito);
        realizoPagoPA_Rec = exito;
        habilitarCompBusqPA_Rec(true);
        $("#txtSuminitroPA_Rec").focus();
    });
}

function hayCamposEnvioVaciosPA_Rec() {
    if (!isNotVacio($("#lblNumSuministroPA_Rec").val().trim())) {
        setMensaje("#mensajePA_Rec", "NO HA REALIZADO LA B\xDASQUEDA DEL SUMINISTRO", MSG.FRACASO);
        $("#txtSuminitroPA_Rec").focus();
        return true;
    }
    var compEnvPA_Rec = [
        {
            id: "#txtIdTipoPagoPA_Rec",
            descripcion: "TIPO_DE_PAGO"
        }
    ];
    var compHtml = {
        idTxtTipoPago: "#txtIdTipoPagoPA_Rec",
        idTxtNumOperacion: "#txtNumOperacionPosPA_Rec",
        idTxtCodCheque: "#txtCodChequePA_Rec",
        idTxtCodTransferencia: "#txtCodTransferenciaPA_Rec",
        idTxtImporteEntregado: "#txtImporteEntregadoPA_Rec"
    };
    addComponentesComplementariosAlPagar(compEnvPA_Rec, compHtml);
    compEnvPA_Rec.push({
        id: "#txtTotalPagarPA_Rec",
        descripcion: "IMPORTE_PAGO_ANTICIPO"
    });
    var msjeCompEnv = evaluarCamposVacios(compEnvPA_Rec);
    if (isNotVacio(msjeCompEnv.trim())) {
        setMensaje("#mensajePA_Rec", "CAMPOS FALTANTES: " + msjeCompEnv, MSG.FRACASO);
        return true;
    }
    return false;
}

function imprimirDuplicadoTicketPA_Rec() {
    adcoui("#btnImprimirDuplicadoTicketPA_Rec", false);
    var idCorrTicketPA_Rec = $("#idCorrTicketParaDuplicadoPA_Rec").val();
    setMensaje("#mensajePA_Rec", "IMPRIMIENDO DUPLICADO DE TICKET N\xB0 " + idCorrTicketPA_Rec, MSG.INFO);
    imprimirTicket(idCorrTicketPA_Rec, true);
    setMensaje("#mensajePA_Rec", "DUPLICADO DE TICKET N\xB0 " + idCorrTicketPA_Rec, MSG.INFO2);
    adcoui("#btnImprimirDuplicadoTicketPA_Rec", true);
}
