function iniciar_rec_anularTicketPago() {
    crearComponentesANULACIONTP_Rec();
    asignarEventosANULACIONTP_Rec();
    iniciarANULACIONTP_Rec();
}

function crearComponentesANULACIONTP_Rec() {
    $("#btnBuscarANULACIONTP_Rec").button();
    estilizaBoton("#btnBuscarANULACIONTP_Rec", BTN.BUSCAR);
    $("#btnAnularANULACIONTP_Rec").button();
    estilizaBoton("#btnAnularANULACIONTP_Rec", BTN.ACEPTAR);
    $("#btnCerrarANULACIONTP_Rec").button();
    estilizaBoton("#btnCerrarANULACIONTP_Rec", BTN.CANCELAR);
    $("#btnNuevoANULACIONTP_Rec").button();
    estilizaBoton("#btnNuevoANULACIONTP_Rec", BTN.NUEVO);
    crearDialogMensajeConfirmacion("#dialog-confirmarANULACIONTP_Rec", null,
            function () {
                confirmarParametrosANULACIONTP_Rec();
            },
            null, "&#191; DESEA ANULAR TICKET DE PAGO?");

    crearDialogMensajeConfirmacion("#dialog-cancelarANULACIONTP_Rec", null, function () {
        cerrarPestania();
    }, null, "&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A ANULAR TICKET DE PAGO?");
}
function confirmarParametrosANULACIONTP_Rec() {
    var exito = false;
    ajaxGeneral("anularPagoTicketRecaudacion.htm", {
        nroTicket: $("#txtHNumTicketPagoANULACIONTP_Rec").val(),
        motivoAnulacion: $("#txtObservacionANULACIONTP_Rec").val().toUpperCase()
    }, function () {
        setMensaje("#mensajeANULACIONTP_Rec", "ANULANDO TICKET DE PAGO...", 1);
        adcoui("#btnBuscarANULACIONTP_Rec", false);
        adcoui("#btnAnularANULACIONTP_Rec", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeANULACIONTP_Rec").html(mensaje);
            exito = true;
        }, function (mensaje) {
            $("#mensajeANULACIONTP_Rec").html(mensaje);
        }, function (mensaje) {
            $("#mensajeANULACIONTP_Rec").html(mensaje);
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeANULACIONTP_Rec").html(mensaje);
    }, function () {
        adcoui("#btnBuscarANULACIONTP_Rec", true);
        adcoui("#btnAnularANULACIONTP_Rec", !exito);
        $("#txtNumSolicitudANULACIONTP_Rec").focus();
    });
}
function iniciarANULACIONTP_Rec() {
    $("#txtTicketPagoANULACIONTP_Rec").focus();
    crearTablapagoMixtoANULACIONTP_Rec("#tbListTiposPagosANULACIONTP_Rec");
    crearTablaRecibosPagadosANULACIONTP_Rec("#tbListRecibosPagadosANULACIONTP_Rec");
    $("#divPagoMixtoANULACIONTP_Rec").hide();
    adcoui("#btnAnularANULACIONTP_Rec", false);
}

function asignarEventosANULACIONTP_Rec() {
    saltoSiguiente("#txtTicketPagoANULACIONTP_Rec", "#btnBuscarANULACIONTP_Rec", "num");
    $("#btnBuscarANULACIONTP_Rec").click(function () {
        buscarTicketPagoANULACIONTP_Rec();
    });
    $("#btnAnularANULACIONTP_Rec").click(function () {
        evaluarConfirmacionParametrosANULACIONTP_Rec();
    });
    $("#btnCerrarANULACIONTP_Rec").click(function () {
        $("#dialog-cancelarANULACIONTP_Rec").dialog("open");
    });
    $("#btnNuevoANULACIONTP_Rec").click(function () {
        cargaDinamicoComercial($("#txtHFlujoANULACIONTP_Rec").val(), 'recargar', '#divAnulacionTicketPagoANULACIONTP_Rec');
    });
}
function evaluarConfirmacionParametrosANULACIONTP_Rec() {
    var campos = [
        {
            id: "#txtObservacionANULACIONTP_Rec",
            descripcion: "OBSERVACI&Oacute;N"
        }
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeANULACIONTP_Rec").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        $("#dialog-confirmarANULACIONTP_Rec").dialog("open");
    }
}
function bloquearComponentesANULACIONTP_Rec(modo) {
    adco("#txtTicketPagoANULACIONTP_Rec", modo);
    adcoui("#btnBuscarANULACIONTP_Rec", modo);
}
function buscarTicketPagoANULACIONTP_Rec() {
    if (!hayCamposVaciosBusqANULACIONTP_Rec()) {
        var idCorrTicket = $("#txtTicketPagoANULACIONTP_Rec").val();
        var exito = false;
        ajaxGeneral("buscarTicketPagoParaAnulacion.htm", {
            idCorrTicket: idCorrTicket
        }, function () {
            setMensaje("#mensajeANULACIONTP_Rec", "BUSCANDO TICKET DE PAGO. ESPERE POR FAVOR...", MSG.INFO);
            adcoui("#btnBuscarANULACIONTP_Rec", false);
            adcoui("#btnAnularANULACIONTP_Rec", false);
            limpiarDatosTicketPagoANULACIONTP_Rec();
        }, function (data) {
            ejecutarSuccessDefault(data, function (mensaje, datar) {
                var data = JSON.parse(datar);
                llenarDatosTicketPagoANULACIONTP_Rec(data);
                setMensaje("#mensajeANULACIONTP_Rec", mensaje, MSG.INFO2);
                exito = true;
            }, function (mensaje) {
                setMensaje("#mensajeANULACIONTP_Rec", mensaje, MSG.FRACASO);
            }, function (mensaje) {
                setMensaje("#mensajeANULACIONTP_Rec", mensaje, MSG.EXCEPTION);
            });
        }, function () {
        }, function () {
            adcoui("#btnBuscarANULACIONTP_Rec", true);
            adcoui("#btnAnularANULACIONTP_Rec", exito);
            if (exito) {
                $("#txtIdTipoPagoANULACIONTP_Rec").focus();
            } else {
                $("#txtTicketPagoANULACIONTP_Rec").focus();
            }
        });
    }
}

function hayCamposVaciosBusqANULACIONTP_Rec() {
    var compANULACIONTP_Rec = [
        {
            id: "#txtTicketPagoANULACIONTP_Rec",
            descripcion: "TICKET_PAGO"
        }
    ];
    var mensaje = evaluarCamposVacios(compANULACIONTP_Rec);
    if (isNotVacio(mensaje)) {
        setMensaje("#mensajeANULACIONTP_Rec", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
        return true;
    }
    return false;
}

function limpiarDatosTicketPagoANULACIONTP_Rec() {
    $("#divDatosTicketPagoANULACIONTP_Rec input[type=text]").val("");
    $("#lblNumOperacionANULACIONTP_Rec").html("");
    $("#tbListTiposPagosANULACIONTP_Rec").clearGridData();
    $("#tbListRecibosPagadosANULACIONTP_Rec").clearGridData();
    $("#divPagoMixtoANULACIONTP_Rec").hide();
    $("#txtHNumTicketPagoANULACIONTP_Rec").val("");
}

function llenarDatosTicketPagoANULACIONTP_Rec(ticket) {
    $("#txtNumTicketPagoANULACIONTP_Rec").val(ticket.idCorrTicket);
    $("#txtHNumTicketPagoANULACIONTP_Rec").val(ticket.idCorrTicket);
    $("#txtMontoANULACIONTP_Rec").val("S/ " + ticket.monto.toFixed(2));
    $("#txtHMontoANULACIONTP_Rec").val(ticket.monto);
    $("#txtNumInscripcionANULACIONTP_Rec").val(ticket.numInscripcion > 0 ? ticket.numInscripcion : '---');
    $("#txtClienteANULACIONTP_Rec").val(ticket.idCliente + " - " + ticket.nombreCliente);
    $("#txtFechaHoraANULACIONTP_Rec").val(ticket.fechaHora);
    $("#txtRecaudadorANULACIONTP_Rec").val(ticket.dniRecaudador + " - " + ticket.nombreRecaudador);
    $("#txtOficinaANULACIONTP_Rec").val(ticket.idCorrOficina + " - " + ticket.descOficina);
    $("#txtIdCierreCajeroANULACIONTP_Rec").val(ticket.idCierreCajero == "0" ? "SIN CIERRE" : ticket.idCierreCajero);
    $("#txtIdCorrDepositoComercialANULACIONTP_Rec").val(ticket.idDeposito == "0" ? "SIN DEP\xD3SITO" : ticket.idDeposito);
    $("#txtIdTipoPagoANULACIONTP_Rec").val(ticket.idTipoPago + " - " + ticket.descTipoPago);
    llenarDetallesTipoPagoANULACIONTP_Rec(ticket);
    llenarRecibosPagadosANULACIONTP_Rec(ticket.listRecibosPagados);
}

function llenarDetallesTipoPagoANULACIONTP_Rec(datosTicket) {
    var idTipoPago = datosTicket.idTipoPago.toString();
    var pagoRecibo = datosTicket.pagoRecibo;
    switch (idTipoPago) {
        case TIPO_PAGO_RECIBO.CHEQUE:
            $("#lblNumOperacionANULACIONTP_Rec").html("C\xF3d. cheque");
            $("#txtNumOperacionANULACIONTP_Rec").val(pagoRecibo.codCheque);
            break;
        case TIPO_PAGO_RECIBO.TRANSFERENCIA_ELECTRONICA:
            $("#lblNumOperacionANULACIONTP_Rec").html("C\xF3d. transferencia");
            $("#txtNumOperacionANULACIONTP_Rec").val(pagoRecibo.codCheque);
            break;
        case TIPO_PAGO_RECIBO.TARJETA_VISA:
        case TIPO_PAGO_RECIBO.TARJETA_MASTERCARD:
            $("#lblNumOperacionANULACIONTP_Rec").html("Num. operaci\xF3n");
            $("#txtNumOperacionANULACIONTP_Rec").val(pagoRecibo.numOperacionPos);
            break;
        case TIPO_PAGO_RECIBO.PAGO_MIXTO:
            llenarDetallesPagoMixtoANULACIONTP_Rec(pagoRecibo.listaDetallesRecaudacion);
            break;
    }
}

function llenarRecibosPagadosANULACIONTP_Rec(listaRecibosPagados) {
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
    $("#tbListRecibosPagadosANULACIONTP_Rec").jqGrid('setGridParam', {
        data: listaRP
    });
    $("#tbListRecibosPagadosANULACIONTP_Rec").trigger('reloadGrid');
}

function llenarDetallesPagoMixtoANULACIONTP_Rec(listaDetalles) {
    $("#tbListTiposPagosANULACIONTP_Rec").clearGridData();
    $("#divPagoMixtoANULACIONTP_Rec").show();
    var montoTotal = 0;
    var lista = new Array();
    for (var i in listaDetalles) {
        montoTotal = montoTotal + listaDetalles[i].monto;
        lista.push(obtenerDetallePagoMixtoEnTablaANULACIONTP_Rec(listaDetalles[i]));
    }
    var total = new Object();
    total.id = 999;
    total.id_tipo_pago = "";
    total.descripcion = "TOTAL";
    total.monto = montoTotal.toFixed(2);
    total.desc_detalle = "";
    total.detalle = "";
    lista.push(total);
    $("#tbListTiposPagosANULACIONTP_Rec").jqGrid('setGridParam', {
        data: lista
    });
    $("#tbListTiposPagosANULACIONTP_Rec").trigger('reloadGrid');
}

function obtenerDetallePagoMixtoEnTablaANULACIONTP_Rec(pago) {
    var o = new Object();
    o.id = pago.idTipoPago;
    o.id_tipo_pago = pago.idTipoPago;
    o.descripcion = buscarDescripcionDeListaById(listasTO_ANULACIONTP_Rec.tipoPagoRecibo, pago.idTipoPago);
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

function crearTablapagoMixtoANULACIONTP_Rec(tabla) {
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

function crearTablaRecibosPagadosANULACIONTP_Rec(tabla) {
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