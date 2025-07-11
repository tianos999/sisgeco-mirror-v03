
var arrayComponentesCR_VMA;
function inicializarComponentesCorteReaperturaUND(tipoAccion) {

    $("#btnBuscarCR_VMA").button();
    $("#btnNuevoCR_VMA").button();
    $("#btnRegistrarCR_VMA").button();
    estilizaBoton("#btnBuscarCR_VMA", BTN.BUSCAR);
    estilizaBoton("#btnNuevoCR_VMA", BTN.NUEVO);
    estilizaBoton("#btnRegistrarCR_VMA", BTN.GUARDAR);
    adco("#rdCorteSimpleCR_VMA", true);
    adco("#rdCorteDrasticoCR_VMA", true);
    cargaDataAutoComp(tipoAccion, "#txtIdTipoAccionCR_VMA", "#txtDescTipoAccionCR_VMA", "#txtObservacionCR_VMA", function (id) {
        if (id == 3) {
            adco("#rdCorteSimpleCR_VMA", false);
            adco("#rdCorteDrasticoCR_VMA", false);
            document.getElementById("rdCorteSimpleCR_VMA").checked = false;
            document.getElementById("rdCorteDrasticoCR_VMA").checked = false;
        } else {
            adco("#rdCorteSimpleCR_VMA", true);
            adco("#rdCorteDrasticoCR_VMA", true);
        }
        console.log("entro===>" + id);
    }, 1, "9133");
    $("#btnBuscarCR_VMA").click(function () {
        buscarUsuarioPotencialCR_VMA();
    });
    $("#btnRegistrarCR_VMA").click(function () {
        if (validarCamposCorteReapertura()) {
            $("#dialog-ConfirmarRegistrarCorteReapertura_VMA").dialog("open");
        }
    });
    $("#btnNuevoCR_VMA").click(function () {
        limpiarCamposCRVMA();
    });
    
    crearDialogMensajeConfirmacion("#dialog-ConfirmarRegistrarCorteReapertura_VMA", null, function () {
        registrarCorteReaperturaUnd();
    }, null, "&#191;DESEA REGISTRAR EL CORTE Y/O REAPERTURA;");

}


function validarCamposCorteReapertura() {
    //campos generales
    var compCorteReapertura_VMA = [

        {
            id: "#txtIdTipoAccionCR_VMA",
            descripcion: "TIPO_ACCION"
        },
        {
            id: "#txtObservacionCR_VMA",
            descripcion: "OBSERVACION"
        }
    ];
    var mensaje = evaluarCamposVacios(compCorteReapertura_VMA);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeCR_VMA").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        return false;
    } else {
        return true;
    }
}

function buscarUsuarioPotencialCR_VMA() {
    ajaxGeneral("verificarUsuarioUndCorteReapertura.htm", {
        idCorrUsuarioPotencial: $("#txtIdCorrCR_VMA").val(),
        tipoControl: ($("#rdControlDocumentacionCR_VMA").is(":checked")) ? 1 : ($("#rdAdecuacionCR_VMA").is(":checked") ? 2 : 3)
    },
            function () {
                $("#btnBuscarCR_VMA").blur();
                $("#btnBuscarCR_VMA").button('option', 'disabled', false);
                limpiarCamposCRVMA(false);
                setMensaje("#mensajeCR_VMA", "BUSCANDO...", 1);
            }, function (datare) {
        ejecutarSuccessDefault(datare,
                function (mensaje, datare) {
                    var data = JSON.parse(datare);
                    $("#btnBuscarCR_VMA").button("option", "disabled", true);
                    $("#btnRegistrarCR_VMA").button("option", "disabled", false);
                    llenarDatosUsuarioUndCR(data);
                    $("#mensajeCR_VMA").html(mensaje);
                }, function (mensaje) {
            $("#mensajeCR_VMA").html(mensaje);
        }, function (mensaje) {
            console.log('-----------1');
            limpiarCamposCRVMA(false);
            $("#mensajeCR_VMA").html(mensaje);
            $("#btnRegistrarCR_VMA").button("option", "disabled", true);
            $("#btnBuscarCR_VMA").button("option", "disabled", false);
        });
    },
            function (jqXHR, textStatus, mensaje) {
                console.log('-----------3');
                limpiarCamposCRVMA(false);
                $("#mensajeCR_VMA").html(mensaje);
                $("#btnRegistrarCR_VMA").button("option", "disabled", true);
                $("#btnBuscarCR_VMA").button("option", "disabled", false);
            },
            function () {
                $("#btnBuscarCR_VMA").button("option", "disabled", false);
            });
}

function llenarDatosUsuarioUndCR(data) {
    console.log(data);
    $("#lblSuministroCR_VMA").val(data.numInscripcion);
    $("#lblCategoriaCR_VMA").val(data.descCategoria);
    $("#lblTitularCR_VMA").val(data.titularSuministro);
    $("#lblDireccionCR_VMA").val(data.direccionSuministro);
    $("#lblDescEstadoCR_VMA").val(data.descEstadoUnd);
    $("#lblCiiuCR_VMA").val(data.ciiuUnd);
    $("#lblNumUndCR_VMA").val(data.idCorrUsuarioPotencial);
    $("#lblCategoriaCR_VMA").val(data.categoria);
    $("#txtHidCorrCorteReaperturaCR_VMA").val(data.idCorrUsuarioPotencial);
    $("#txtHidTipoServicioCR_VMA").val(data.idTipoServicio);
}

function registrarCorteReaperturaUnd() {
    console.log('pepe');
    var data = {
        idTipoControlVMA: ($("#rdControlDocumentacionCR_VMA").is(":checked")) ? 1 : ($("#rdAdecuacionCR_VMA").is(":checked") ? 2 : 3),
        idCorrUsuarioPotencialUnd: $("#txtHidCorrCorteReaperturaCR_VMA").val(),
        numInscripcion: $("#lblSuministroCR_VMA").val(),
        tipoAccion: $("#txtIdTipoAccionCR_VMA").val(),
        isAccionDrastica: $("#rdCorteDrasticoCR_VMA").is(":checked") ? true : false,
        idTipoServicio: $("#txtHidTipoServicioCR_VMA").val(),
        observacion: $("#txtObservacionCR_VMA").val()
    };
    ajaxGeneral("cierreReaperturaDeServiciosVMA.htm", data, function () {
        $("#mensajeCR_VMA").html("<span class='lbinfo'>GUARDANDO CORTE Y/O REAPERTURA...</span>");
        $("#btnRegistrarCR_VMA").button("option", "disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            $("#mensajeCR_VMA").html(msg);
            $("#btnRegistrarCR_VMA").button("option", "disabled", true);
        }, function (msg) {
            $("#mensajeCR_VMA").html(msg);
            $("#btnRegistrarCR_VMA").button("option", "disabled", false);
            // gotoHead();
        }, function (msg) {
            $("#mensajeCR_VMA").html(msg);
            $("#btnRegistrarCR_VMA").button("option", "disabled", false);
            //gotoHead()
        });
    }, function () {}, function () {});
}

function limpiarCamposCRVMA(valor) {
    $("#btnRegistrarCR_VMA").button("option", "disabled", true);
    $("#btnBuscarCR_VMA").button("option", "disabled", false);
    $(".fieldCR").val("");
    $(".txtAP").val("");
    if(valor){
            setMensaje("#mensajeCR_VMA", "INGRESE NUM UND", 1);
    }
}
