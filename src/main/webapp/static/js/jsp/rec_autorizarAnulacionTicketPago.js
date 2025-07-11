function iniciar_rec_autorizarAnulacionTicketPago() {
    crearComponentesAATP_Rec();
    asignarEventosAATP_Rec();
    iniciarAATP_Rec();
}

function crearComponentesAATP_Rec() {
    $("#btnBuscarAATP_Rec").button();
    estilizaBoton("#btnBuscarAATP_Rec", BTN.BUSCAR);
    $("#btnAutorizarAATP_Rec").button();
    estilizaBoton("#btnAutorizarAATP_Rec", BTN.ACEPTAR);
    $("#btnCerrarAATP_Rec").button();
    estilizaBoton("#btnCerrarAATP_Rec", BTN.CANCELAR);
    $("#btnNuevoAATP_Rec").button();
    estilizaBoton("#btnNuevoAATP_Rec", BTN.NUEVO);
    crearDialogMensajeConfirmacion("#dialog-confirmarAATP_Rec", null,
            function () {
                confirmarParametrosAATP_Rec();
            },
            null, "&#191; DESEA AUTORIZAR LA ANULACI\xD3N DE TICKET DE PAGO?");

    crearDialogMensajeConfirmacion("#dialog-cancelarAATP_Rec", null, function () {
        cerrarPestania();
    }, null, "&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A AUTORIZAR ANULACI\xD3N DE TICKET DE PAGO?");
}

function confirmarParametrosAATP_Rec() {
    var exito = false;
    ajaxGeneral("autorizarAnulacionPagoTicketRecaudacion.htm", {
        idCorrTicket: $("#txtHNumTicketPagoAATP_Rec").val(),
        observacion: $("#txtObservacionAATP_Rec").val().toUpperCase()
    }, function () {
        setMensaje("#mensajeAATP_Rec", "GENERANDO AUTORIZACI\xD3N DE ANULACI\xD3N DE TICKET DE PAGO...", 1);
        adcoui("#btnBuscarAATP_Rec", false);
        adcoui("#btnAutorizarAATP_Rec", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeAATP_Rec").html(mensaje);
            exito = true;
        }, function (mensaje) {
            $("#mensajeAATP_Rec").html(mensaje);
        }, function (mensaje) {
            $("#mensajeAATP_Rec").html(mensaje);
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeAATP_Rec").html(mensaje);
    }, function () {
        adcoui("#btnBuscarAATP_Rec", true);
        adcoui("#btnAutorizarAATP_Rec", !exito);
        $("#txtNumSolicitudAATP_Rec").focus();
    });
}

function iniciarAATP_Rec() {
    $("#txtTicketPagoAATP_Rec").focus();
    crearTablapagoMixtoAATP_Rec("#tbListTiposPagosAATP_Rec");
    crearTablaRecibosPagadosAATP_Rec("#tbListRecibosPagadosAATP_Rec");
    $("#divPagoMixtoAATP_Rec").hide();
    adcoui("#btnAutorizarAATP_Rec", false);
}

function asignarEventosAATP_Rec() {
    saltoSiguiente("#txtTicketPagoAATP_Rec", "#btnBuscarAATP_Rec", "num");
    $("#btnBuscarAATP_Rec").click(function () {
        buscarTicketPagoAATP_Rec();
    });
    $("#btnAutorizarAATP_Rec").click(function () {
        evaluarConfirmacionParametrosAATP_Rec();
    });
    $("#btnCerrarAATP_Rec").click(function () {
        $("#dialog-cancelarAATP_Rec").dialog("open");
    });
    $("#btnNuevoAATP_Rec").click(function () {
        cargaDinamicoComercial($("#txtHFlujoAATP_Rec").val(), 'recargar', '#divAutorizarAnulacionTicketPagoAATP_Rec');
    });
}
function evaluarConfirmacionParametrosAATP_Rec() {
    var campos = [
        {
            id: "#txtObservacionAATP_Rec",
            descripcion: "OBSERVACI&Oacute;N"
        }
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeAATP_Rec").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        $("#dialog-confirmarAATP_Rec").dialog("open");
    }
}
function bloquearComponentesAATP_Rec(modo) {
    adco("#txtTicketPagoAATP_Rec", modo);
    adcoui("#btnBuscarAATP_Rec", modo);
}
function buscarTicketPagoAATP_Rec() {
    if (!hayCamposVaciosBusqAATP_Rec()) {
        var idCorrTicket = $("#txtTicketPagoAATP_Rec").val();
        var exito = false;
        ajaxGeneral("buscarTicketPagoParaAutorizarAnulacion.htm", {
            idCorrTicket: idCorrTicket
        }, function () {
            setMensaje("#mensajeAATP_Rec", "BUSCANDO TICKET DE PAGO. ESPERE POR FAVOR...", MSG.INFO);
            adcoui("#btnBuscarAATP_Rec", false);
            adcoui("#btnAutorizarAATP_Rec", false);
            limpiarDatosTicketPagoAATP_Rec();
        }, function (data) {
            ejecutarSuccessDefault(data, function (mensaje, datar) {
                var data = JSON.parse(datar);
                llenarDatosTicketPagoAATP_Rec(data);
                setMensaje("#mensajeAATP_Rec", mensaje, MSG.INFO2);
                exito = true;
            }, function (mensaje) {
                setMensaje("#mensajeAATP_Rec", mensaje, MSG.FRACASO);
            }, function (mensaje) {
                setMensaje("#mensajeAATP_Rec", mensaje, MSG.EXCEPTION);
            });
        }, function () {
        }, function () {
            adcoui("#btnBuscarAATP_Rec", true);
            adcoui("#btnAutorizarAATP_Rec", exito);
            if (exito) {
                $("#txtIdTipoPagoAATP_Rec").focus();
            } else {
                $("#txtTicketPagoAATP_Rec").focus();
            }
        });
    }
}

function hayCamposVaciosBusqAATP_Rec() {
    var compAATP_Rec = [
        {
            id: "#txtTicketPagoAATP_Rec",
            descripcion: "TICKET_PAGO"
        }
    ];
    var mensaje = evaluarCamposVacios(compAATP_Rec);
    if (isNotVacio(mensaje)) {
        setMensaje("#mensajeAATP_Rec", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
        return true;
    }
    return false;
}

function limpiarDatosTicketPagoAATP_Rec() {
    $("#divDatosTicketPagoAATP_Rec input[type=text]").val("");
    $("#lblNumOperacionAATP_Rec").html("");
    $("#tbListTiposPagosAATP_Rec").clearGridData();
    $("#tbListRecibosPagadosAATP_Rec").clearGridData();
    $("#divPagoMixtoAATP_Rec").hide();
    $("#txtHNumTicketPagoAATP_Rec").val("");
}

function llenarDatosTicketPagoAATP_Rec(ticket) {
    $("#txtNumTicketPagoAATP_Rec").val(ticket.idCorrTicket);
    $("#txtHNumTicketPagoAATP_Rec").val(ticket.idCorrTicket);
    $("#txtMontoAATP_Rec").val("S/ " + ticket.monto.toFixed(2));
    $("#txtHMontoAATP_Rec").val(ticket.monto);
    $("#txtNumInscripcionAATP_Rec").val(ticket.numInscripcion > 0 ? ticket.numInscripcion : '---');
    $("#txtClienteAATP_Rec").val(ticket.idCliente + " - " + ticket.nombreCliente);
    $("#txtFechaHoraAATP_Rec").val(ticket.fechaHora);
    $("#txtRecaudadorAATP_Rec").val(ticket.dniRecaudador + " - " + ticket.nombreRecaudador);
    $("#txtOficinaAATP_Rec").val(ticket.idCorrOficina + " - " + ticket.descOficina);
    $("#txtIdCierreCajeroAATP_Rec").val(ticket.idCierreCajero == "0" ? "SIN CIERRE" : ticket.idCierreCajero);
    $("#txtIdCorrDepositoComercialAATP_Rec").val(ticket.idDeposito == "0" ? "SIN DEP\xD3SITO" : ticket.idDeposito);
    $("#txtIdTipoPagoAATP_Rec").val(ticket.idTipoPago + " - " + ticket.descTipoPago);
    llenarDetallesTipoPagoAATP_Rec(ticket);
    llenarRecibosPagadosAATP_Rec(ticket.listRecibosPagados);
}

function llenarDetallesTipoPagoAATP_Rec(datosTicket) {
    var idTipoPago = datosTicket.idTipoPago.toString();
    var pagoRecibo = datosTicket.pagoRecibo;
    switch (idTipoPago) {
        case TIPO_PAGO_RECIBO.CHEQUE:
            $("#lblNumOperacionAATP_Rec").html("C\xF3d. cheque");
            $("#txtNumOperacionAATP_Rec").val(pagoRecibo.codCheque);
            break;
        case TIPO_PAGO_RECIBO.TRANSFERENCIA_ELECTRONICA:
            $("#lblNumOperacionAATP_Rec").html("C\xF3d. transferencia");
            $("#txtNumOperacionAATP_Rec").val(pagoRecibo.codCheque);
            break;
        case TIPO_PAGO_RECIBO.TARJETA_VISA:
        case TIPO_PAGO_RECIBO.TARJETA_MASTERCARD:
            $("#lblNumOperacionAATP_Rec").html("Num. operaci\xF3n");
            $("#txtNumOperacionAATP_Rec").val(pagoRecibo.numOperacionPos);
            break;
        case TIPO_PAGO_RECIBO.PAGO_MIXTO:
            llenarDetallesPagoMixtoAATP_Rec(pagoRecibo.listaDetallesRecaudacion);
            break;
    }
}

function llenarRecibosPagadosAATP_Rec(listaRecibosPagados) {
    var listaRP = new Array();
    var montoTotal = 0;
    for (var i in listaRecibosPagados) {
        listaRecibosPagados[i].importeRecibo = listaRecibosPagados[i].importeRecibo.toFixed(2);
        listaRP.push(listaRecibosPagados[i]);
        montoTotal = montoTotal + Number(listaRecibosPagados[i].importeRecibo);
    }
    var total = new Object();
    total.id = 999999999;
    total.codigoRecibo = 'TOTAL';
    total.tipoDocumento = '';
    total.periodoRecibo = '';
    total.importeRecibo = montoTotal.toFixed(2);

    listaRP.push(total);
    $("#tbListRecibosPagadosAATP_Rec").jqGrid('setGridParam', {
        data: listaRP
    });
    $("#tbListRecibosPagadosAATP_Rec").trigger('reloadGrid');
}

function llenarDetallesPagoMixtoAATP_Rec(listaDetalles) {
    $("#tbListTiposPagosAATP_Rec").clearGridData();
    $("#divPagoMixtoAATP_Rec").show();
    var montoTotal = 0;
    var lista = new Array();
    for (var i in listaDetalles) {
        montoTotal = montoTotal + listaDetalles[i].monto;
        lista.push(obtenerDetallePagoMixtoEnTablaAATP_Rec(listaDetalles[i]));
    }
    var total = new Object();
    total.id = 999;
    total.id_tipo_pago = "";
    total.descripcion = "TOTAL";
    total.monto = montoTotal.toFixed(2);
    total.desc_detalle = "";
    total.detalle = "";
    lista.push(total);
    $("#tbListTiposPagosAATP_Rec").jqGrid('setGridParam', {
        data: lista
    });
    $("#tbListTiposPagosAATP_Rec").trigger('reloadGrid');
}

function obtenerDetallePagoMixtoEnTablaAATP_Rec(pago) {
    var o = new Object();
    o.id = pago.idTipoPago;
    o.id_tipo_pago = pago.idTipoPago;
    o.descripcion = buscarDescripcionDeListaById(listasTO_AATP_Rec.tipoPagoRecibo, pago.idTipoPago);
    o.monto = pago.monto.toFixed(2);
    o.desc_detalle = "";
    o.detalle = pago.detalle;
    switch (pago.idTipoPago.toString()) {
        case TIPO_PAGO_RECIBO.CHEQUE:
            o.desc_detalle = "C\xD3D. CHEQUE";
            break;
        case TIPO_PAGO_RECIBO.TRANSFERENCIA_ELECTRONICA:
            o.desc_detalle = "C\xD3D. TRANSFERENCIA";
            break;
        case TIPO_PAGO_RECIBO.TARJETA_VISA:
        case TIPO_PAGO_RECIBO.TARJETA_MASTERCARD:
            o.desc_detalle = "N\xDAM. OPERACI\xD3N";
            break;
    }
    return o;
}

function crearTablapagoMixtoAATP_Rec(tabla) {
    var c = ['ID', 'TIPO', 'DESCRIPCI&Oacute;N TIPO DE PAGO', 'MONTO', '', 'DETALLE'];
    var cm = [{
            name: 'id',
            index: 'id',
            width: 3,
            align: 'center',
            hidden: true

        }, {
            name: 'id_tipo_pago',
            index: 'id_tipo_pago',
            width: 40,
            align: 'center',
            sorttype: 'int'

        }, {
            name: 'descripcion',
            index: 'descripcion',
            width: 180,
            align: 'center'
        },
        {
            name: 'monto',
            index: 'monto',
            width: 100,
            align: 'center'
        },
        {
            name: 'desc_detalle',
            index: 'desc_detalle',
            width: 100,
            align: 'center'
        },
        {
            name: 'detalle',
            index: 'detalle',
            width: 80,
            align: 'center'
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 500,
        caption: 'DETALLE PAGO MIXTO',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [10, 15, 20],
        viewrecords: true,
        viewGrid: true,
        sortname: 'id',
        hidegrid: false,
        afterInsertRow: function (rowid, rowdata, rowelem) {
            if (rowid === 999) {
                var color = 'rgb(119,187,255)';
                $("#" + rowid).find('td').each(function (i) {
                    $(this).css('font-weight', 'bold');
                    $(this).css('font-size', '13px');
                });
                $("#" + rowid).find('td').each(function (i) {
                    $(this).parent().css('background', color);
                });
            }
        }
    });
    $(tabla).trigger('reloadGrid');
}

function crearTablaRecibosPagadosAATP_Rec(tabla) {
    var c = ['ID', 'RECIBO', 'TIPO DOCUMENTO', 'PER&Iacute;ODO', 'MONTO'];
    var cm = [{
            name: 'id',
            index: 'id',
            width: 3,
            align: 'center',
            hidden: true

        }, {
            name: 'codigoRecibo',
            index: 'codigoRecibo',
            width: 150,
            align: 'center'
        }, {
            name: 'tipoDocumento',
            index: 'tipoDocumento',
            width: 150,
            align: 'center'

        }, {
            name: 'periodoRecibo',
            index: 'periodoRecibo',
            width: 80,
            align: 'center'
        },
        {
            name: 'importeRecibo',
            index: 'importeRecibo',
            width: 70,
            align: 'right'
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 500,
        caption: 'DOCUMENTOS INCLUIDOS EN TICKET',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [10, 15, 20],
        viewrecords: true,
        viewGrid: true,
        sortname: 'id',
        hidegrid: false,
        afterInsertRow: function (rowid, rowdata, rowelem) {
            if (rowid === 999999999) {
                var color = 'rgb(119,187,255)';
                $("#" + rowid).find('td').each(function (i) {
                    $(this).css('font-weight', 'bold');
                    $(this).css('font-size', '13px');
                });
                $("#" + rowid).find('td').each(function (i) {
                    $(this).parent().css('background', color);
                });
            }
        }
    });
    $(tabla).trigger('reloadGrid');
}