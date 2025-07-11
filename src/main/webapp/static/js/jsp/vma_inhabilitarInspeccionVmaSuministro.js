

function inicializar_inhabilitacionSuministroVMA(listaTipoMotivoExclusion) {
    $("#btnBuscarIIVS_Cat").button();
    estilizaBoton("#btnBuscarIIVS_Cat", BTN.BUSCAR);
    $("#btnGuardarIIVS_Cat").button();
    estilizaBoton("#btnGuardarIIVS_Cat", BTN.GUARDAR);
    $("#btnCancelarIIVS_Cat").button();
    estilizaBoton("#btnCancelarIIVS_Cat", BTN.CANCELAR);
    buscaEscogeSuministro({
        input: "#txtNumInscripcIIVS_Cat",
        btn: "#btnBuscarIIVS_Cat"
    });
    $("#txtNumInscripcIIVS_Cat").focus();
    saltoSiguiente("#txtNumInscripcIIVS_Cat","#btnBuscarIIVS_Cat");
    adcoui("#btnGuardarIIVS_Cat", false);
    $("#btnCancelarIIVS_Cat").click(function () {
        cerrarPestania();
    });
    $("#btnGuardarIIVS_Cat").click(function () {
        validarDatos();
    });

    $("#btnBuscarIIVS_Cat").click(function () {
        if (isNotVacio($("#txtNumInscripcIIVS_Cat").val())) {
            buscarSuministroInhabilitarInspeccionVMA();
        } else {
            $("#txtNumInscripcIIVS_Cat").focus();
            setMensaje("#mensajeIIVS_Cat", "ERROR: INGRESE N\xDAMERO DE INSCRIPCI\xD3N", 3);
        }
    });
    crearDialogMensajeConfirmacion("#dialog-ConfirmarInhabilitarInspeccionVma", null,
            function () {
                inhabilitarInspeccionVma();
            }, null, "&#191; DESEA INHABILITAR INSPECCION VMA?");
    cargaDataAutoComp(listaTipoMotivoExclusion, "#txtidMotivoExclusionIIVS_Cat", "#txtDescMotivoExclusionIIVS_Cat", "#txtdescObservacionExclusionIIVS_Cat", null, 1, "9107");
    saltoSiguiente("#txtdescObservacionExclusionIIVS_Cat","#btnGuardarIIVS_Cat");
}

function validarDatos() {
    var datObligatorio = [
        {
            id: "#txtidMotivoExclusionIIVS_Cat",
            descripcion: "MOTIVO_EXCLUSION"
        },
        {
            id: "#txtdescObservacionExclusionIIVS_Cat",
            descripcion: "OBSERVACION_EXCLUSION"
        }];
    var mensaje = evaluarCamposVacios(datObligatorio);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeIIVS_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + " </span>");
        return;
    }
    $("#dialog-ConfirmarInhabilitarInspeccionVma").dialog("open");

}

function buscarSuministroInhabilitarInspeccionVMA() {
    ajaxGeneral("buscarInspeccionSuministroDesagueIndustrial.htm", {
        numInscripcion: $("#txtNumInscripcIIVS_Cat").val()
    },
            function () {
                adcoui("#btnBuscarIIVS_Cat", false);
                adcoui("#btnImprimirIIVS_Cat", false);
                $(".textInhabilitarInspeccionVMASuministro").val("");
                setMensaje("#mensajeIIVS_Cat", "BUSCANDO...", 1);
                adcoui("#btnGuardarIIVS_Cat", false);
            }, function (datare) {
        ejecutarSuccessDefault(datare,
                function (mensaje, datare) {
                    var datar = JSON.parse(datare);
                    var data1 = datar.data1;
                    var data2 = datar.data2;
                    $("#mensajeIIVS_Cat").html(mensaje);
                    $("#txtNumInscripcionIIVS_Cat").val(data1.numInscripcion);
                    $("#txtNombreTitularIIVS_Cat").val(data1.nombreCliente);
                    $("#txtTipoSuministroIIVS_Cat").val(data1.descTipoSuministro);
                    $("#txtNDireccionIIVS_Cat").val(data1.direccionPredio);
                    $("#txtTipoServicioIIVS_Cat").val(data1.descTipoServicio);
                    $("#txtIdCorrDesagueIndustrialIIVS_Cat").val(data2.idCorrDesagueIndustrialInspeccion);
                    $("#txtfechaInspeccionIIVS_Cat").val(data2.fechaInspeccion);
                    $("#txtEstadoInspeccionIIVS_Cat").val(data2.estadoInspeccion);
                    adcoui("#btnGuardarIIVS_Cat", true);
                    $("#txtidMotivoExclusionIIVS_Cat").focus();
                }, function (mensaje) {
            $("#txtNumInscripcIIVS_Cat").focus();
            $("#mensajeIIVS_Cat").html(mensaje);
        }, function (mensaje) {
            $("#txtNumInscripcIIVS_Cat").focus();
            $("#mensajeIIVS_Cat").html(mensaje);
        });
    },
            function (jqXHR, textStatus, mensaje) {
                $("#mensajeIIVS_Cat").html(mensaje);
            },
            function () {
                $("#btnBuscarIIVS_Cat").button("option", "disabled", false);
            });
}

function inhabilitarInspeccionVma() {
    var data = {
        idCorrDesagueIndustrialInspeccion: $.trim($("#txtIdCorrDesagueIndustrialIIVS_Cat").val()),
        idMotivoInhabilitacion: $.trim($("#txtidMotivoExclusionIIVS_Cat").val()),
        observacionInhabilitacion: $.trim($("#txtdescObservacionExclusionIIVS_Cat").val())
    };
    ajaxGeneral("inhabilitarInspeccionSuministroDesagueIndustrial.htm", data, function () {
        setMensaje("#mensajeIIVS_Cat", "REGISTRANDO INHABILITACION INSPECCION VMA...", 1);
        adcoui("#btnGuardarIIVS_Cat", false);
    },
            function (datar) {
              ejecutarSuccessDefault(datar, 
            function(msg,datat){    
                $("#mensajeIIVS_Cat").html(msg);
            }, function(msg){
                $("#mensajeIIVS_Cat").html(msg);
                adcoui("#btnGuardarIIVS_Cat", true);
            },  function(msg){
                $("#mensajeIIVS_Cat").html(msg);
                adcoui("#btnGuardarIIVS_Cat", true);
            });        
    }, function(){
        adcoui("#btnRegistrarITO_OPE", true);
    }, function(){},false);
}
