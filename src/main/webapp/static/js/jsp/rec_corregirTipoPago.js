function iniciar_rec_corregirTipoPago(){
    crearComponentesCTP_Rec();
    asignarEventosCTP_Rec();
    iniciarCTP_Rec();
}

function crearComponentesCTP_Rec(){
    $("#btnBuscarCTP_Rec").button();
    estilizaBoton("#btnBuscarCTP_Rec", BTN.BUSCAR);
    $("#btnCorregirCTP_Rec").button();
    estilizaBoton("#btnCorregirCTP_Rec", BTN.ACEPTAR);
    cargaDataAutoComp(listasTO.tipoPagoRecibo, "#txtIdTipoPagoCTP_Rec", "#txtDescTipoPagoCTP_Rec", "#btnCorregirCTP_Rec", function(idTipoPago){
        if ($("#hddIdTipoPagoCTP_Rec").val() == idTipoPago && idTipoPago == TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO) {
            console.log("NO SE PERMITE CAMBIO");
            adcoui("#btnCorregirCTP_Rec", false);
        } else {
            adcoui("#btnCorregirCTP_Rec", true);
            mostrarCompTipoPagoCTP_Rec(idTipoPago);
        }
    }, 1, null, function() {
        obtenerTipoPagoRecibo("#txtIdTipoPagoCTP_Rec", "#txtDescTipoPagoCTP_Rec", "#btnCorregirCTP_Rec");
    });
    crearTablaListaPagoMixto('#tbListTiposPagosCTP_Rec', obtenerListaTipoPagosPagoMixto($.grep(listasTO.tipoPagoRecibo, function(tipoPago){
        return tipoPago.id.toString() !== TIPO_PAGO_RECIBO.PAGO_MIXTO.toString();
    })));
    crearDialogMensajeConfirmacion("#dialog-ConfirmaCorrecionCTP_Rec", null, function(){
        corregirTipoPagoEnTicketCTP_Rec();
    }, 
    null, "SE PROCEDER\xC1 A CORREGIR LOS DATOS DEL TICKET DE PAGO. \xBFEST\xC1 SEGURO DE CONTINUAR\x3F");
}

function iniciarCTP_Rec(){
    prepararComponentesCTP_Rec();
//    verificarUsuarioEsSupervisorCTP_Rec();
}

function prepararComponentesCTP_Rec() {
    $("#txtTicketPagoCTP_Rec").focus();
    $(".divTipoPagoCTP_Rec").hide();
    bloquearCompEditablesCTP_Rec(false);
    adcoui("#btnCorregirCTP_Rec",false);
}

function bloquearCompEditablesCTP_Rec(modo){
//    adcoui("#btnCorregirCTP_Rec", modo);
    adco("#txtIdTipoPagoCTP_Rec", modo);
}

function asignarEventosCTP_Rec(){
    saltoSiguiente("#txtTicketPagoCTP_Rec", "#btnBuscarCTP_Rec", "num");
    saltoSiguiente("#txtCodChequeCTP_Rec", "#btnCorregirCTP_Rec");
    saltoSiguiente("#txtCodTransferenciaCTP_Rec", "#btnCorregirCTP_Rec");
    saltoSiguiente("#txtNumOperacionPosCTP_Rec", "#btnCorregirCTP_Rec", "num");
    $("#btnBuscarCTP_Rec").click(function(){
        buscarTicketPagoCorregirCTP_Rec();
    });
    $("#btnCorregirCTP_Rec").click(function(){
        if(!hayCamposVaciosCorregirCTP_Rec()){
            $("#dialog-ConfirmaCorrecionCTP_Rec").dialog("open");
        }
    });
}

function verificarUsuarioEsSupervisorCTP_Rec(){
    if(isUsuarioSupervisor !== 'true'){
        setMensaje("#mensajeCTP_Rec", isUsuarioSupervisor, MSG.FRACASO);
        bloquearComponentesCTP_Rec(false);
    }
}

function bloquearComponentesCTP_Rec(modo){
    adco("#txtTicketPagoCTP_Rec", modo);
    adcoui("#btnBuscarCTP_Rec", modo);
}

function buscarTicketPagoCorregirCTP_Rec(){
    if(!hayCamposVaciosBusqCTP_Rec()){
        var idCorrTicket = $("#txtTicketPagoCTP_Rec").val();
        var exito = false;
        ajaxGeneral("buscarTicketPagoCorregir.htm", {
            idCorrTicket: idCorrTicket
        }, function () {
            setMensaje("#mensajeCTP_Rec","BUSCANDO TICKET DE PAGO. ESPERE POR FAVOR...", MSG.INFO);
            adcoui("#btnBuscarCTP_Rec", false);
            mostrarCompTipoPagoCTP_Rec('0');
            limpiarDatosTicketPagoCTP_Rec();
            bloquearCompEditablesCTP_Rec(false);
            limpiarComponentesPagoMixto("#tbListTiposPagosCTP_Rec");
        }, function (data) {
            ejecutarSuccessDefault(data, function(mensaje, datar){                    
                    var data = JSON.parse(datar);
                    llenarDatosTicketPagoCTP_Rec(data);
                    setMensaje("#mensajeCTP_Rec", mensaje, MSG.INFO2);
                    exito = true;                    
                }, function(mensaje){
                    setMensaje("#mensajeCTP_Rec", mensaje, MSG.FRACASO);
                }, function(mensaje){
                    setMensaje("#mensajeCTP_Rec", mensaje, MSG.EXCEPTION);
                });
        }, null,
        function () {
            bloquearCompEditablesCTP_Rec(exito);
            adcoui("#btnBuscarCTP_Rec", true);
            if(exito){
                $("#txtIdTipoPagoCTP_Rec").focus();
            }else{
                $("#txtTicketPagoCTP_Rec").focus();
            }
        });
    }
}

function hayCamposVaciosBusqCTP_Rec(){
    var compCTP_Rec = [
        {
            id: "#txtTicketPagoCTP_Rec",
            descripcion: "TICKET_PAGO"
        }
    ];
    var mensaje = evaluarCamposVacios(compCTP_Rec);
    if(isNotVacio(mensaje)){
        setMensaje("#mensajeCTP_Rec","CAMPOS FALTANTES: "+mensaje, MSG.FRACASO);
        return true;
    }
    return false;
}

function limpiarDatosTicketPagoCTP_Rec(){
    $("#divDatosTicketPagoCTP_Rec input[type=text]").val("");
}

function llenarDatosTicketPagoCTP_Rec(ticket){
    $("#txtNumTicketPagoCTP_Rec").val(ticket.idCorrTicket);
    $("#txtMontoCTP_Rec").val("S/ " + ticket.monto.toFixed(2) + (ticket.montoRedondeoCobranza < 0 ? " (" + ticket.montoRedondeoCobranza.toFixed(2) + ")" : ""));
    montoTotal_CTP_Rec = ticket.monto + ticket.montoRedondeoCobranza;
    montoRedondeo_CTP_Rec = ticket.montoRedondeoCobranza;
    $("#txtHMontoCTP_Rec").val(ticket.monto);
    $("#txtNumInscripcionCTP_Rec").val(ticket.numInscripcion>0?ticket.numInscripcion:'---');
    $("#txtClienteCTP_Rec").val(ticket.idCliente+" - "+ticket.nombreCliente);
    $("#txtFechaHoraCTP_Rec").val(ticket.fechaHora);    
    $("#txtRecaudadorCTP_Rec").val(ticket.dniRecaudador+" - "+ticket.nombreRecaudador);    
    $("#txtOficinaCTP_Rec").val(ticket.idCorrOficina+" - "+ticket.descOficina);    
    asignarValorAC("#txtIdTipoPagoCTP_Rec", "#txtDescTipoPagoCTP_Rec", ticket.idTipoPago, function(idTipoPago){
        mostrarCompTipoPagoCTP_Rec(idTipoPago);
    });
    $("#hddIdTipoPagoCTP_Rec").val(ticket.idTipoPago);
    llenarDetallesTipoPagoCTP_Rec(ticket);
}

function mostrarCompTipoPagoCTP_Rec(idTipoPago){
    var compHtml = {
        clDivComplemento : ".divTipoPagoCTP_Rec",
        idDivComplTarjeta : "#divTarjetaCTP_Rec",
        idDivComplCheque : "#divChequeCTP_Rec",
        idDivComplTransferencia : "#divTransferenciaCTP_Rec",
        idDivComplPagoMixto : "#divPagoMixtoCTP_Rec",
        idTxtNumOperacion : "#txtNumOperacionPosCTP_Rec",
        idTxtCodCheque : "#txtCodChequeCTP_Rec",
        idTxtCodTransferencia : "#txtCodTransferenciaCTP_Rec"
    };
    mostrarComplementariosAlPagar(idTipoPago, compHtml);
}

function llenarDetallesTipoPagoCTP_Rec(datosTicket){
    var idTipoPago = datosTicket.idTipoPago.toString();
    var pagoRecibo = datosTicket.pagoRecibo;
    switch (idTipoPago){
        case TIPO_PAGO_RECIBO.CHEQUE:
            $("#txtCodChequeCTP_Rec").val(pagoRecibo.codCheque);
            break;
        case TIPO_PAGO_RECIBO.TRANSFERENCIA_ELECTRONICA:
            $("#txtCodTransferenciaCTP_Rec").val(pagoRecibo.codCheque);
            break;
        case TIPO_PAGO_RECIBO.TARJETA_VISA:
        case TIPO_PAGO_RECIBO.TARJETA_MASTERCARD:
            $("#txtNumOperacionPosCTP_Rec").val(pagoRecibo.numOperacionPos);
            break;
        case TIPO_PAGO_RECIBO.PAGO_MIXTO:
            llenarDetallesPagoMixtoCTP_Rec(pagoRecibo.listaDetallesRecaudacion);
            break;
    }
}

function llenarDetallesPagoMixtoCTP_Rec(listaDetalles) {
    for (var i in listaDetalles) {
        llenarDetallePagoMixtoEnTablaCTP_Rec(listaDetalles[i], "tbListTiposPagosCTP_Rec");
    }
}

function llenarDetallePagoMixtoEnTablaCTP_Rec(pago, idTabla) {
    var lista = $("#" + idTabla).getGridParam('data');
    var contTipo = 0;
    for (var i in lista) {
        if (lista[i].idTipoPago == pago.idTipoPago && lista[i].monto > 0) {
            contTipo++;
        }
    }
    var nuevoTipo = new Object();
    var descripcion;
    var label;
    var cadena;
    switch (pago.idTipoPago.toString()) {
        case TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO:
            cadena = ("0" + pago.idTipoPago) + contTipo;
            break;
        case TIPO_PAGO_RECIBO.CHEQUE:
            descripcion = 'CHEQUE';
            label = '<b>Cod. Cheque</b>';
            cadena = ("0" + pago.idTipoPago) + contTipo;
            break;
        case TIPO_PAGO_RECIBO.TRANSFERENCIA_ELECTRONICA:
            label = '<b>Cod. Transferencia</b>';
            descripcion = 'TRANFERENCIA ELECTRONICA';
            cadena = ("0" + pago.idTipoPago) + contTipo;
            break;
        case TIPO_PAGO_RECIBO.TARJETA_VISA:
            label = '<b>Num. Operaci\xF3n</b>';
            descripcion = 'TARJETA VISA';
            cadena = ("" + pago.idTipoPago) + contTipo;
            break;
        case TIPO_PAGO_RECIBO.TARJETA_MASTERCARD:
            label = '<b>Num. Operaci\xF3n</b>';
            descripcion = 'TARJETA MASTERCARD';
            cadena = ("" + pago.idTipoPago) + contTipo;
            break;
    }
    if (contTipo > 0) { //Tipo ya existe, se agrega nuevo
        nuevoTipo.id = cadena;
        nuevoTipo.idTipoPago = pago.idTipoPago;
        nuevoTipo.descTipoPago = descripcion;
        nuevoTipo.label = label;
        nuevoTipo.monto = pago.monto;
        nuevoTipo.detalle = pago.detalle;
        lista.push(nuevoTipo);
        nuevoTipo.opcion = '<button class="btnPagoMixto" onclick="eliminarTipoPagoPM(\'' + nuevoTipo.id + '\', this);" title="Clic para eliminar" ><img src=\u0027resources/imagenes/delete_icon.png\u0027/ width=\u002714px\u0027 height=\u002714px\u0027 ></button>';
        $("#" + idTabla).setDataJQrid(lista);
        $("#" + idTabla).trigger('reloadGrid');
    } else {
        $("#" + idTabla).setCell(cadena, 'monto', pago.monto);
        $("#" + idTabla).setCell(cadena, 'detalle', pago.detalle);
    }
    $(".btnPagoMixto").button();
    actualizarTotalPagoMixto("#" + idTabla);
}

function corregirTipoPagoEnTicketCTP_Rec(){
    var exito = false;
    var compHtml = {
        idTxtTipoPago : "#txtIdTipoPagoCTP_Rec",
        idTxtNumOperacion : "#txtNumOperacionPosCTP_Rec",
        idTxtCodCheque : "#txtCodChequeCTP_Rec",
        idTxtCodTransferencia : "#txtCodTransferenciaCTP_Rec",
        idTxtTotalPagar: "#txtHMontoCTP_Rec",
        idTablaPagoMixto: "#tbListTiposPagosCTP_Rec"        
    };
    var pagoRecibo = getDatosComponentesComplementariosAlPagar(compHtml);
    pagoRecibo.idCorrTicket= $("#txtNumTicketPagoCTP_Rec").val();
    ajaxGeneral("corregirTipoPagoEnTicket.htm", {
        pagoRecibo: JSON.stringify(pagoRecibo)
    },
    function() {
        $("#btnCorregirCTP_Rec").blur();        
        setMensaje("#mensajeCTP_Rec", "REALIZANDO LA CORRECI\xD3N DEL TIPO DE PAGO EN EL TICKET. ESPERE POR FAVOR...", MSG.INFO);
        bloquearComponentesCTP_Rec(false);
        bloquearCompEditablesCTP_Rec(false);
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    setMensaje("#mensajeCTP_Rec", mensaje, MSG.INFO2);   
                    exito = true;
                    if (flagPendienteMarcacionMARD_Rec) {
                        $("#btnContinuarMARD_Rec").click();
                    }
                }, function(mensaje) {
                    setMensaje("#mensajeCTP_Rec", mensaje, MSG.FRACASO);
                }, function(mensaje) {
                    setMensaje("#mensajeCTP_Rec", mensaje, MSG.EXCEPTION);
        });
    }, function() {
    }, function() {
        bloquearComponentesCTP_Rec(true);
        bloquearCompEditablesCTP_Rec(!exito);
        if(exito){
            $("#txtTicketPagoCTP_Rec").focus();
        }else{
            $("#txtIdTipoPagoCTP_Rec").focus();
        }
    });
}

function hayCamposVaciosCorregirCTP_Rec(){
    if(!isNotVacio($("#txtNumTicketPagoCTP_Rec").val().trim())){
        setMensaje("#mensajeCTP_Rec", "NO HA REALIZADO LA B\xDASQUEDA DEL TICKET DE PAGO", MSG.FRACASO);
        $("#txtTicketPagoCTP_Rec").focus();
        return true;
    }
    var compEnvCTP_Rec = [
        {
            id: "#txtIdTipoPagoCTP_Rec",
            descripcion: "TIPO_DE_PAGO"
        }
    ];
    if($("#txtIdTipoPagoCTP_Rec").val()===TIPO_PAGO_RECIBO.PAGO_MIXTO.toString()){        
        if(hayComponentesObligatoriosVaciosPagoMixto("#tbListTiposPagosCTP_Rec")){
            setMensaje("#mensajeCTP_Rec", "FALTA INGRESAR DETALLE PARA ALGUNOS TIPOS DE PAGO CUYO MONTO INGRESADO ES MAYOR A CERO", MSG.FRACASO);
            return true;
        }else{
            confirmarTotalPagoMixto("", "#tbListTiposPagosCTP_Rec", "#txtHMontoPagoMixtoCTP_Rec", "#mensajeCTP_Rec");
            var totalPM = Number($("#txtHMontoPagoMixtoCTP_Rec").val());
            var montoTicket = Number($("#txtHMontoCTP_Rec").val());
            if(totalPM !== montoTicket){
                setMensaje("#mensajeCTP_Rec", "EL MONTO DEL PAGO MIXTO ES DIFERENTE AL MONTO DEL TICKET DE PAGO", MSG.FRACASO);
                return true;
            }
        }
    }    
    var compHtml = {
        idTxtTipoPago: "#txtIdTipoPagoCTP_Rec",
        idTxtNumOperacion : "#txtNumOperacionPosCTP_Rec",
        idTxtCodCheque : "#txtCodChequeCTP_Rec",
        idTxtCodTransferencia : "#txtCodTransferenciaCTP_Rec",
        idTxtImporteEntregado : "#txtHMontoPagoMixtoCTP_Rec"
    };
    addComponentesComplementariosAlPagar(compEnvCTP_Rec, compHtml);  
    var msjeCompEnv = evaluarCamposVacios(compEnvCTP_Rec);
    if(isNotVacio(msjeCompEnv.trim())){
        setMensaje("#mensajeCTP_Rec", "CAMPOS FALTANTES: "+msjeCompEnv, MSG.FRACASO);
        return true;
    }
    return false;
}
