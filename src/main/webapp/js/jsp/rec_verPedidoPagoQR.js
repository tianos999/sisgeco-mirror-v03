function iniciar_rec_verpedidoPagoQR() {
    crearComponentesVPPQR_Rec();
    asignarEventosVPPQR_Rec();
    iniciarVPPQR_Rec();
}

function crearComponentesVPPQR_Rec() {
    $("#btnBuscarPedidoVPPQR_Rec").button();
    estilizaBoton("#btnBuscarPedidoVPPQR_Rec", BTN.BUSCAR);
    $("#btnCerrarVPPQR_Rec").button();
    estilizaBoton("#btnCerrarVPPQR_Rec", BTN.CANCELAR);

    crearDialogMensajeConfirmacion("#dialog-cancelarVPPQR_Rec", null, function () {
        cerrarPestania();
    }, null, "&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A VER PEDIDO DE PAGO POR QR?");
}

function iniciarVPPQR_Rec() {
    $("#txtPedidoVPPQR_Rec").focus();
}

function asignarEventosVPPQR_Rec() {
    saltoSiguiente("#txtPedidoVPPQR_Rec", "#btnBuscarPedidoVPPQR_Rec", "num");
    $("#btnBuscarPedidoVPPQR_Rec").click(function () {
        buscarPedidoVPPQR_Rec();
    });

    $("#btnCerrarVPPQR_Rec").click(function () {
        $("#dialog-cancelarVPPQR_Rec").dialog("open");
    });
    
    $("#txtNumInscripcionVPPQR_Rec").click(function () {
        $("#txtNumInscripcionVPPQR_Rec").select();
    });

}

function bloquearComponentesVPPQR_Rec(modo) {
    adco("#txtPedidoVPPQR_Rec", modo);
    adcoui("#btnBuscarPedidoVPPQR_Rec", modo);
}
function buscarPedidoVPPQR_Rec() {
    if (!hayCamposVaciosBusqVPPQR_Rec()) {
        var numPedido = $("#txtPedidoVPPQR_Rec").val();
        var exito = false;
        ajaxGeneral("buscarPedidoPagoQR.htm", {
            numPedido: numPedido
        }, function () {
            setMensaje("#mensajeVPPQR_Rec", "BUSCANDO PEDIDO DE PAGO POR QR N\xBA " + numPedido + ". ESPERE POR FAVOR...", MSG.INFO);
            adcoui("#btnBuscarPedidoVPPQR_Rec", false);
            limpiarDatosPedidoVPPQR_Rec();
        }, function (data) {
            ejecutarSuccessDefault(data, function (mensaje, datar) {
                var data = JSON.parse(datar);
                llenarDatosPedidoVPPQR_Rec(data);
                setMensaje("#mensajeVPPQR_Rec", mensaje, MSG.INFO2);
                exito = true;
            }, function (mensaje) {
                setMensaje("#mensajeVPPQR_Rec", mensaje, MSG.FRACASO);
            }, function (mensaje) {
                setMensaje("#mensajeVPPQR_Rec", mensaje, MSG.EXCEPTION);
            });
        }, function () {
        }, function () {
            adcoui("#btnBuscarPedidoVPPQR_Rec", true);
            $("#txtPedidoVPPQR_Rec").focus();
            $("#txtPedidoVPPQR_Rec").select();
        });
    }
}

function hayCamposVaciosBusqVPPQR_Rec() {
    var compVPPQR_Rec = [
        {
            id: "#txtPedidoVPPQR_Rec",
            descripcion: "NUM_PEDIDO"
        }
    ];
    var mensaje = evaluarCamposVacios(compVPPQR_Rec);
    if (isNotVacio(mensaje)) {
        setMensaje("#mensajeVPPQR_Rec", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
        return true;
    }
    return false;
}

function limpiarDatosPedidoVPPQR_Rec() {
    $(".datosPedidoVPPQR_Rec").val("");
}

function llenarDatosPedidoVPPQR_Rec(pedido) {
    $("#txtNumPedidoVPPQR_Rec").val(pedido.numPedido);
    $("#txtNumInscripcionVPPQR_Rec").val(pedido.numInscripcion);
    $("#txtDeudaVPPQR_Rec").val(pedido.deuda);
    $("#txtReciboVPPQR_Rec").val(pedido.recibo);
    $("#txtFechaEmisionReciboVPPQR_Rec").val(pedido.fechaEmisionRecibo);
    $("#txtPagoRealizadoVPPQR_Rec").val(pedido.pagoRealizado);
    $("#txtFechaPagoRealizadoVPPQR_Rec").val(pedido.fechaPago);
    $("#txtTicketPagoVPPQR_Rec").val(pedido.ticketPago);
    $("#txtRecaudadorVPPQR_Rec").val(pedido.recaudador);
    $("#txtTipoPagoVPPQR_Rec").val(pedido.tipoPago);
}
