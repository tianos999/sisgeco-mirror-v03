function iniciar_rec_verpedidoPagoWeb() {
    crearComponentesVPPW_Rec();
    asignarEventosVPPW_Rec();
    iniciarVPPW_Rec();
}

function crearComponentesVPPW_Rec() {
    $("#btnBuscarPedidoVPPW_Rec").button();
    estilizaBoton("#btnBuscarPedidoVPPW_Rec", BTN.BUSCAR);
    $("#btnCerrarVPPW_Rec").button();
    estilizaBoton("#btnCerrarVPPW_Rec", BTN.CANCELAR);

    crearDialogMensajeConfirmacion("#dialog-cancelarVPPW_Rec", null, function () {
        cerrarPestania();
    }, null, "&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A VER PEDIDO DE PAGO POR WEB?");
}

function iniciarVPPW_Rec() {
    $("#txtPedidoVPPW_Rec").focus();
}

function asignarEventosVPPW_Rec() {
    saltoSiguiente("#txtPedidoVPPW_Rec", "#btnBuscarPedidoVPPW_Rec", "num");
    $("#btnBuscarPedidoVPPW_Rec").click(function () {
        buscarPedidoVPPW_Rec();
    });

    $("#btnCerrarVPPW_Rec").click(function () {
        $("#dialog-cancelarVPPW_Rec").dialog("open");
    });
    
    $("#txtNumInscripcionVPPW_Rec").click(function () {
        $("#txtNumInscripcionVPPW_Rec").select();
    });

}

function bloquearComponentesVPPW_Rec(modo) {
    adco("#txtPedidoVPPW_Rec", modo);
    adcoui("#btnBuscarPedidoVPPW_Rec", modo);
}
function buscarPedidoVPPW_Rec() {
    if (!hayCamposVaciosBusqVPPW_Rec()) {
        var numPedido = $("#txtPedidoVPPW_Rec").val();
        var exito = false;
        ajaxGeneral("buscarPedidoPagoWeb.htm", {
            numPedido: numPedido
        }, function () {
            setMensaje("#mensajeVPPW_Rec", "BUSCANDO PEDIDO DE PAGO POR WEB N\xBA " + numPedido + ". ESPERE POR FAVOR...", MSG.INFO);
            adcoui("#btnBuscarPedidoVPPW_Rec", false);
            limpiarDatosPedidoVPPW_Rec();
        }, function (data) {
            ejecutarSuccessDefault(data, function (mensaje, datar) {
                var data = JSON.parse(datar);
                llenarDatosPedidoVPPW_Rec(data);
                setMensaje("#mensajeVPPW_Rec", mensaje, MSG.INFO2);
                exito = true;
            }, function (mensaje) {
                setMensaje("#mensajeVPPW_Rec", mensaje, MSG.FRACASO);
            }, function (mensaje) {
                setMensaje("#mensajeVPPW_Rec", mensaje, MSG.EXCEPTION);
            });
        }, function () {
        }, function () {
            adcoui("#btnBuscarPedidoVPPW_Rec", true);
            $("#txtPedidoVPPW_Rec").focus();
            $("#txtPedidoVPPW_Rec").select();
        });
    }
}

function hayCamposVaciosBusqVPPW_Rec() {
    var compVPPW_Rec = [
        {
            id: "#txtPedidoVPPW_Rec",
            descripcion: "NUM_PEDIDO"
        }
    ];
    var mensaje = evaluarCamposVacios(compVPPW_Rec);
    if (isNotVacio(mensaje)) {
        setMensaje("#mensajeVPPW_Rec", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
        return true;
    }
    return false;
}

function limpiarDatosPedidoVPPW_Rec() {
    $(".datosPedidoVPPW_Rec").val("");
}

function llenarDatosPedidoVPPW_Rec(pedido) {
    $("#txtNumPedidoVPPW_Rec").val(pedido.numPedido);
    $("#txtNumInscripcionVPPW_Rec").val(pedido.numInscripcion);
    $("#txtDeudaVPPW_Rec").val(pedido.deuda);
    $("#txtFechaInicioSesionVPPW_Rec").val(pedido.fechaInicioSesion);
    $("#txtSesionFinalizadaVPPW_Rec").val(pedido.sesionFinalizada);
    $("#txtPagoRealizadoVPPW_Rec").val(pedido.pagoRealizado);
    $("#txtFechaPagoRealizadoVPPW_Rec").val(pedido.fechaPago);
}
