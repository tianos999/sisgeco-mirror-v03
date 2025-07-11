function iniciar_rec_cambiarRecaudadorTicketPago(listaRecaudadores) {
    crearComponentesCRTP_Rec();
    asignarEventosCRTP_Rec();
    iniciarCRTP_Rec(listaRecaudadores);
}

function crearComponentesCRTP_Rec() {
    $("#btnBuscarCRTP_Rec").button();
    estilizaBoton("#btnBuscarCRTP_Rec", BTN.BUSCAR);
    $("#btnCambiarCRTP_Rec").button();
    estilizaBoton("#btnCambiarCRTP_Rec", BTN.ACEPTAR);
      adcoui("#btnCambiarCRTP_Rec", false);
}

function iniciarCRTP_Rec(listaRecaudadores) {
    $("#txtTicketPagoCRTP_Rec").focus();
    cargaDataAutoComp(listaRecaudadores, "#txt_DNIRecauCRTP_Rec", "#txt_NombresRecauCRTP_Rec", "#txtFechaInicioRep_Rec");
    crearTablapagoMixtoCRTP_Rec("#tbListTiposPagosCRTP_Rec");
    crearTablaRecibosPagadosCRTP_Rec("#tbListRecibosPagadosCRTP_Rec");
    $("#divPagoMixtoCRTP_Rec").hide();

    $("#txtTicketPagoCRTP_Rec").mask("**99-99999999-99", {
        placeholder: "0"
    });
    cargarDivBusqPorTicket_Cat('1');
}

function asignarEventosCRTP_Rec() {
    saltoSiguiente("#txtTicketPagoCRTP_Rec", "#btnBuscarCRTP_Rec");
    $("#btnBuscarCRTP_Rec").click(function () {
        buscarTicketPagoCRTP_Rec();
    });

    $("#btnCambiarCRTP_Rec").click(function () {
        if($("#txt_DNIRecauCRTP_Rec").val().length>1){
           cambiarRecaudadorTicketPagoCRTP_Rec(); 
        }else{
           setMensaje("#mensajeCRTP_Rec", "INGRESE DNI DEL RECAUDOR", MSG.FRACASO);
        }
        
    });
}

function bloquearComponentesCRTP_Rec(modo) {
    adco("#txtTicketPagoCRTP_Rec", modo);
    adcoui("#btnBuscarCRTP_Rec", modo);
}

function calcularNumeroDocumentoCRTP_Rec(numeroDocumento) {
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

function buscarTicketPagoCRTP_Rec() {
    if (!hayCamposVaciosBusqCRTP_Rec()) {
        var idTipoBusqueda = $("#hddIdTipoBusquedaVTP_Cat").val();
        var idCorrTicket = (idTipoBusqueda == '1' ? $("#txtTicketPagoCRTP_Rec").val() : null);
        var numDocumento = (idTipoBusqueda == '2' ? calcularNumeroDocumentoCRTP_Rec($("#txtTicketPagoCRTP_Rec").val()) : null);
        var exito = false;
        ajaxGeneral("buscarTicketPagoCambioRecaudador.htm", {
            idTipoBusqueda: idTipoBusqueda,
            idCorrTicket: idCorrTicket,
            numDocumento: numDocumento
        }, function () {
            setMensaje("#mensajeCRTP_Rec", "BUSCANDO TICKET DE PAGO. ESPERE POR FAVOR...", MSG.INFO);
            adcoui("#btnBuscarCRTP_Rec", false);
            limpiarDatosTicketPagoCRTP_Rec();
        }, function (data) {
            ejecutarSuccessDefault(data, function (mensaje, datar) {
                var data = JSON.parse(datar);
                llenarDatosTicketPagoCRTP_Rec(data);
                setMensaje("#mensajeCRTP_Rec", mensaje, MSG.INFO2);
                exito = true;
                  adcoui("#btnCambiarCRTP_Rec", true);
            }, function (mensaje) {
                setMensaje("#mensajeCRTP_Rec", mensaje, MSG.FRACASO);
            }, function (mensaje) {
                setMensaje("#mensajeCRTP_Rec", mensaje, MSG.EXCEPTION);
            });
        }, function () {
        }, function () {
            adcoui("#btnBuscarCRTP_Rec", true);
            if (exito) {
                $("#txtIdTipoPagoCRTP_Rec").focus();
            } else {
                $("#txtTicketPagoCRTP_Rec").focus();
            }
        });
    }
}

function cambiarRecaudadorTicketPagoCRTP_Rec() {
    var idCorrTicket = $("#txtTicketPagoCRTP_Rec").val();
    var dniRecaudador = $("#txt_DNIRecauCRTP_Rec").val();
    ajaxGeneral("cambiarTicketPagoCambioRecaudador.htm", {
        idCorrTicket: idCorrTicket,
        dniRecaudador: dniRecaudador
    }, function () {
        setMensaje("#mensajeCRTP_Rec", "CAMBIANDO RECAUDADOR ESPERE POR FAVOR...", MSG.INFO);
        adcoui("#btnCambiarCRTP_Rec", false);
    }, function (data) {
        ejecutarSuccessDefault(data, function (mensaje, datar) {
            setMensaje("#mensajeCRTP_Rec", mensaje, MSG.INFO2);
            exito = true;
        }, function (mensaje) {
            setMensaje("#mensajeCRTP_Rec", mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensajeCRTP_Rec", mensaje, MSG.EXCEPTION);
        });
    }, function () {
    }, function () {
        adcoui("#btnCambiarCRTP_Rec", true);
        if (exito) {
            $("#txtIdTipoPagoCRTP_Rec").focus();
        } else {
            $("#txtTicketPagoCRTP_Rec").focus();
        }
    });
}

function hayCamposVaciosBusqCRTP_Rec() {
    var compCRTP_Rec = [
        {
            id: "#txtTicketPagoCRTP_Rec",
            descripcion: "TICKET_PAGO"
        }
    ];
    var mensaje = evaluarCamposVacios(compCRTP_Rec);
    if (isNotVacio(mensaje)) {
        setMensaje("#mensajeCRTP_Rec", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
        return true;
    }
    return false;
}

function limpiarDatosTicketPagoCRTP_Rec() {
    $("#divDatosTicketPagoCRTP_Rec input[type=text]").val("");
    $("#lblNumOperacionCRTP_Rec").html("");
    $("#tbListTiposPagosCRTP_Rec").clearGridData();
    $("#tbListRecibosPagadosCRTP_Rec").clearGridData();
    $("#divPagoMixtoCRTP_Rec").hide();
}

function llenarDatosTicketPagoCRTP_Rec(ticket) {
    $("#txtNumTicketPagoCRTP_Rec").val(ticket.idCorrTicket);
    $("#txtMontoCRTP_Rec").val("S/ " + ticket.monto.toFixed(2));
    $("#txtHMontoCRTP_Rec").val(ticket.monto);
    $("#txtNumInscripcionCRTP_Rec").val(ticket.numInscripcion > 0 ? ticket.numInscripcion : '---');
    $("#txtClienteCRTP_Rec").val(ticket.idCliente + " - " + ticket.nombreCliente);
    $("#txtFechaHoraCRTP_Rec").val(ticket.fechaHora);
    $("#txtRecaudadorCRTP_Rec").val(ticket.dniRecaudador + " - " + ticket.nombreRecaudador);
    $("#txtOficinaCRTP_Rec").val(ticket.idCorrOficina + " - " + ticket.descOficina);
    $("#txtIdCierreCajeroCRTP_Rec").val(ticket.idCierreCajero == "0" ? "SIN CIERRE" : ticket.idCierreCajero);
    $("#txtIdCorrDepositoComercialCRTP_Rec").val(ticket.idDeposito == "0" ? "SIN DEP\xD3SITO" : ticket.idDeposito);
    $("#txtIdTipoPagoCRTP_Rec").val(ticket.idTipoPago + " - " + ticket.descTipoPago);
    llenarDetallesTipoPagoCRTP_Rec(ticket);
    llenarRecibosPagadosCRTP_Rec(ticket.listRecibosPagados);
}

function llenarDetallesTipoPagoCRTP_Rec(datosTicket) {
    var idTipoPago = datosTicket.idTipoPago.toString();
    var pagoRecibo = datosTicket.pagoRecibo;
    switch (idTipoPago) {
        case TIPO_PAGO_RECIBO.CHEQUE:
            $("#lblNumOperacionCRTP_Rec").html("C\xF3d. cheque");
            $("#txtNumOperacionCRTP_Rec").val(pagoRecibo.codCheque);
            break;
        case TIPO_PAGO_RECIBO.TRANSFERENCIA_ELECTRONICA:
            $("#lblNumOperacionCRTP_Rec").html("C\xF3d. transferencia");
            $("#txtNumOperacionCRTP_Rec").val(pagoRecibo.codCheque);
            break;
        case TIPO_PAGO_RECIBO.TARJETA_VISA:
        case TIPO_PAGO_RECIBO.TARJETA_MASTERCARD:
            $("#lblNumOperacionCRTP_Rec").html("Num. operaci\xF3n");
            $("#txtNumOperacionCRTP_Rec").val(pagoRecibo.numOperacionPos);
            break;
        case TIPO_PAGO_RECIBO.PAGO_MIXTO:
            llenarDetallesPagoMixtoCRTP_Rec(pagoRecibo.listaDetallesRecaudacion);
            break;
    }
}

function llenarRecibosPagadosCRTP_Rec(listaRecibosPagados) {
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
    $("#tbListRecibosPagadosCRTP_Rec").jqGrid('setGridParam', {
        data: listaRP
    });
    $("#tbListRecibosPagadosCRTP_Rec").trigger('reloadGrid');
}

function llenarDetallesPagoMixtoCRTP_Rec(listaDetalles) {
    $("#tbListTiposPagosCRTP_Rec").clearGridData();
    $("#divPagoMixtoCRTP_Rec").show();
    var montoTotal = 0;
    var lista = new Array();
    for (var i in listaDetalles) {
        montoTotal = montoTotal + listaDetalles[i].monto;
        lista.push(obtenerDetallePagoMixtoEnTablaCRTP_Rec(listaDetalles[i]));
    }
    var total = new Object();
    total.id = 999;
    total.id_tipo_pago = "";
    total.descripcion = "TOTAL";
    total.monto = montoTotal.toFixed(2);
    total.desc_detalle = "";
    total.detalle = "";
    lista.push(total);
    $("#tbListTiposPagosCRTP_Rec").jqGrid('setGridParam', {
        data: lista
    });
    $("#tbListTiposPagosCRTP_Rec").trigger('reloadGrid');
}

function obtenerDetallePagoMixtoEnTablaCRTP_Rec(pago) {
    var o = new Object();
    o.id = pago.idTipoPago;
    o.id_tipo_pago = pago.idTipoPago;
    o.descripcion = buscarDescripcionDeListaById(listasTO_CRTP_Rec.tipoPagoRecibo, pago.idTipoPago);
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

function crearTablapagoMixtoCRTP_Rec(tabla) {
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

function crearTablaRecibosPagadosCRTP_Rec(tabla) {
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
    $("#txtTicketPagoCRTP_Rec").unmask();
    $("#txtTicketPagoCRTP_Rec").val("");
    switch (tipoBusq) {
        case '2':
            $("#txtTicketPagoCRTP_Rec").mask("**99-99999999-99", {
                placeholder: "0"
            });
            break;
    }
    $("#txtTicketPagoCRTP_Rec").focus();
}