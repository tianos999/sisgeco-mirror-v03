function iniciar_rec_verTicketPago() {
    crearComponentesVTP_Rec();
    asignarEventosVTP_Rec();
    iniciarVTP_Rec();
}

function crearComponentesVTP_Rec() {
    $("#btnBuscarVTP_Rec").button();
    estilizaBoton("#btnBuscarVTP_Rec", BTN.BUSCAR);
}

function iniciarVTP_Rec() {
    $("#txtTicketPagoVTP_Rec").focus();
    crearTablapagoMixtoVTP_Rec("#tbListTiposPagosVTP_Rec");
    crearTablaRecibosPagadosVTP_Rec("#tbListRecibosPagadosVTP_Rec");
    $("#divPagoMixtoVTP_Rec").hide();

    $("#txtTicketPagoVTP_Rec").mask("**99-99999999-99", {
        placeholder: "0"
    });
    cargarDivBusqPorTicket_Cat('1');
}

function asignarEventosVTP_Rec() {
    saltoSiguiente("#txtTicketPagoVTP_Rec", "#btnBuscarVTP_Rec");
    $("#btnBuscarVTP_Rec").click(function () {
        buscarTicketPagoVTP_Rec();
    });
}

function bloquearComponentesVTP_Rec(modo) {
    adco("#txtTicketPagoVTP_Rec", modo);
    adcoui("#btnBuscarVTP_Rec", modo);
}

function calcularNumeroDocumentoVTP_Rec(numeroDocumento) {
    var numNota = numeroDocumento.toUpperCase();
    var serie = numNota.split("-")[0];
    if (serie.indexOf("S") !== 0 && serie.indexOf("F") !== 0) {
        numNota = numNota.substring(1);
    }
    return numNota;
    /*var nr_numNota=Number(numNota.split("-")[1]);
     var nr_verificacion=Number(numNota.split("-")[2]);
     if(isNaN(nr_numNota) || isNaN(nr_verificacion) || nr_numNota==0 || nr_verificacion==0){
     setMensaje("#mensajeCNP_Mac","N&Uacute;MERO DE NOTA INCORRECTO", 3);
     $("#txtNumNotaCNP_Mac").focus();
     return;
     }*/
}

function buscarTicketPagoVTP_Rec() {
    if (!hayCamposVaciosBusqVTP_Rec()) {
        var idTipoBusqueda = $("#hddIdTipoBusquedaVTP_Cat").val();
        var idCorrTicket = (idTipoBusqueda == '1' ? $("#txtTicketPagoVTP_Rec").val() : null);
        var numDocumento = (idTipoBusqueda == '2' ? calcularNumeroDocumentoVTP_Rec($("#txtTicketPagoVTP_Rec").val()) : null);
        var exito = false;
        ajaxGeneral("buscarTicketPago.htm", {
            idTipoBusqueda: idTipoBusqueda,
            idCorrTicket: idCorrTicket,
            numDocumento: numDocumento
        }, function () {
            setMensaje("#mensajeVTP_Rec", "BUSCANDO TICKET DE PAGO. ESPERE POR FAVOR...", MSG.INFO);
            adcoui("#btnBuscarVTP_Rec", false);
            limpiarDatosTicketPagoVTP_Rec();
        }, function (data) {
            ejecutarSuccessDefault(data, function (mensaje, datar) {
                var data = JSON.parse(datar);
                llenarDatosTicketPagoVTP_Rec(data);
                setMensaje("#mensajeVTP_Rec", mensaje, MSG.INFO2);
                exito = true;
            }, function (mensaje) {
                setMensaje("#mensajeVTP_Rec", mensaje, MSG.FRACASO);
            }, function (mensaje) {
                setMensaje("#mensajeVTP_Rec", mensaje, MSG.EXCEPTION);
            });
        }, function () {
        }, function () {
            adcoui("#btnBuscarVTP_Rec", true);
            if (exito) {
                $("#txtIdTipoPagoVTP_Rec").focus();
            } else {
                $("#txtTicketPagoVTP_Rec").focus();
            }
        });
    }
}

function hayCamposVaciosBusqVTP_Rec() {
    var compVTP_Rec = [
        {
            id: "#txtTicketPagoVTP_Rec",
            descripcion: "TICKET_PAGO"
        }
    ];
    var mensaje = evaluarCamposVacios(compVTP_Rec);
    if (isNotVacio(mensaje)) {
        setMensaje("#mensajeVTP_Rec", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
        return true;
    }
    return false;
}

function limpiarDatosTicketPagoVTP_Rec() {
    $("#divDatosTicketPagoVTP_Rec input[type=text]").val("");
    $("#lblNumOperacionVTP_Rec").html("");
    $("#tbListTiposPagosVTP_Rec").clearGridData();
    $("#tbListRecibosPagadosVTP_Rec").clearGridData();
    $("#divPagoMixtoVTP_Rec").hide();
}

function llenarDatosTicketPagoVTP_Rec(ticket) {
    $("#txtNumTicketPagoVTP_Rec").val(ticket.idCorrTicket);
    $("#txtMontoVTP_Rec").val("S/ " + ticket.monto.toFixed(2));
    $("#txtHMontoVTP_Rec").val(ticket.monto);
    $("#txtNumInscripcionVTP_Rec").val(ticket.numInscripcion > 0 ? ticket.numInscripcion : '---');
    $("#txtClienteVTP_Rec").val(ticket.idCliente + " - " + ticket.nombreCliente);
    $("#txtFechaHoraVTP_Rec").val(ticket.fechaHora);
    $("#txtRecaudadorVTP_Rec").val(ticket.dniRecaudador + " - " + ticket.nombreRecaudador);
    $("#txtOficinaVTP_Rec").val(ticket.idCorrOficina + " - " + ticket.descOficina);
    $("#txtIdCierreCajeroVTP_Rec").val(ticket.idCierreCajero == "0" ? "SIN CIERRE" : ticket.idCierreCajero);
    $("#txtIdCorrDepositoComercialVTP_Rec").val(ticket.idDeposito == "0" ? "SIN DEP\xD3SITO" : ticket.idDeposito);
    $("#txtIdTipoPagoVTP_Rec").val(ticket.idTipoPago + " - " + ticket.descTipoPago);
    llenarDetallesTipoPagoVTP_Rec(ticket);
    llenarRecibosPagadosVTP_Rec(ticket.listRecibosPagados);
}

function llenarDetallesTipoPagoVTP_Rec(datosTicket) {
    var idTipoPago = datosTicket.idTipoPago.toString();
    var pagoRecibo = datosTicket.pagoRecibo;
    switch (idTipoPago) {
        case TIPO_PAGO_RECIBO.CHEQUE:
            $("#lblNumOperacionVTP_Rec").html("C\xF3d. cheque");
            $("#txtNumOperacionVTP_Rec").val(pagoRecibo.codCheque);
            break;
        case TIPO_PAGO_RECIBO.TRANSFERENCIA_ELECTRONICA:
            $("#lblNumOperacionVTP_Rec").html("C\xF3d. transferencia");
            $("#txtNumOperacionVTP_Rec").val(pagoRecibo.codCheque);
            break;
        case TIPO_PAGO_RECIBO.TARJETA_VISA:
        case TIPO_PAGO_RECIBO.TARJETA_MASTERCARD:
            $("#lblNumOperacionVTP_Rec").html("Num. operaci\xF3n");
            $("#txtNumOperacionVTP_Rec").val(pagoRecibo.numOperacionPos);
            break;
        case TIPO_PAGO_RECIBO.PAGO_MIXTO:
            llenarDetallesPagoMixtoVTP_Rec(pagoRecibo.listaDetallesRecaudacion);
            break;
    }
}

function llenarRecibosPagadosVTP_Rec(listaRecibosPagados) {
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
    $("#tbListRecibosPagadosVTP_Rec").jqGrid('setGridParam', {
        data: listaRP
    });
    $("#tbListRecibosPagadosVTP_Rec").trigger('reloadGrid');
}

function llenarDetallesPagoMixtoVTP_Rec(listaDetalles) {
    $("#tbListTiposPagosVTP_Rec").clearGridData();
    $("#divPagoMixtoVTP_Rec").show();
    var montoTotal = 0;
    var lista = new Array();
    for (var i in listaDetalles) {
        montoTotal = montoTotal + listaDetalles[i].monto;
        lista.push(obtenerDetallePagoMixtoEnTablaVTP_Rec(listaDetalles[i]));
    }
    var total = new Object();
    total.id = 999;
    total.id_tipo_pago = "";
    total.descripcion = "TOTAL";
    total.monto = montoTotal.toFixed(2);
    total.desc_detalle = "";
    total.detalle = "";
    lista.push(total);
    $("#tbListTiposPagosVTP_Rec").jqGrid('setGridParam', {
        data: lista
    });
    $("#tbListTiposPagosVTP_Rec").trigger('reloadGrid');
}

function obtenerDetallePagoMixtoEnTablaVTP_Rec(pago) {
    var o = new Object();
    o.id = pago.idTipoPago;
    o.id_tipo_pago = pago.idTipoPago;
    o.descripcion = buscarDescripcionDeListaById(listasTO_VTP_Rec.tipoPagoRecibo, pago.idTipoPago);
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

function crearTablapagoMixtoVTP_Rec(tabla) {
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

function crearTablaRecibosPagadosVTP_Rec(tabla) {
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
        rowNum: 100,
        rowList: [100, 150, 200],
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

function cargarDivBusqPorTicket_Cat(tipoBusq) {
    $("#hddIdTipoBusquedaVTP_Cat").val(tipoBusq);
    $("#txtTicketPagoVTP_Rec").unmask();
    $("#txtTicketPagoVTP_Rec").val("");
    switch (tipoBusq) {
        case '2':
            $("#txtTicketPagoVTP_Rec").mask("**99-99999999-99", {
                placeholder: "0"
            });
            break;
    }
    $("#txtTicketPagoVTP_Rec").focus();
}