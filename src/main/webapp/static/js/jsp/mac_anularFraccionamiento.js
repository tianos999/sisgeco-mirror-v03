function inicializar_anular_fraccionamiento() {
    $("#anular_AFMac").button();
    $("#cerrar_AFMac").button();
    $("#buscar_AFMac").button();
    estilizaBoton("#anular_AFMac", BTN.ACEPTAR);
    estilizaBoton("#cerrar_AFMac", BTN.CANCELAR);
    estilizaBoton("#buscar_AFMac", BTN.BUSCAR);
    adcoui("#anular_AFMac", false);
    crearDialogMensajeConfirmacion("#dialog-AnularFraccionamiento", null,
            function () {
                anularFraccionamientoAFMac();
            }, null, "&#191; DESEA ANULAR EL FRACCIONAMIENTO ?");
    cargarUsuarios_AFMac();
    $("#txtnum_fraccionamiento_AFMac").focus();
    $("#anular_AFMac").click(function () {
        $("#dialog-AnularFraccionamiento").dialog("open");
    });
    $("#buscar_AFMac").click(function () {
        console.log('prueba');
        buscarConvenioPorFraccionamiento();
    });
}

function buscarConvenioPorFraccionamiento() {
    var numConvenio = $("#txtnum_fraccionamiento_AFMac").val();
    var dataPost = {
        numConvenio: numConvenio
    };
    $(".txtLabeAFMac").val("");
    ajaxGeneral("obtenerDatosConvenio.htm", dataPost, function () {
        adcoui("#buscar_AFMac", false);
        setMensaje("#mensaje_AFMac", "BUSCANDO FRACCIONAMIENTO...", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            //exito = true;
            var dat = JSON.parse(data);
            $("#txtnumFracAFMac").val(dat.numConvenio);
            $("#txtestFracAFMac").val(dat.estadoConvenio.descripcion);
            $("#txtnumCuotasFracAFMac").val(dat.numeroCuotas);
            $("#txtFechaFracAFMac").val(dat.fechaFinanciamiento);
            $("#txtSuministroAFMac").val(dat.numInscripcion);
            $("#txtTitularAFMac").val(dat.nombreCliente);
            $("#txtUbicacionPredioAFMac").val(dat.direccionPredio);
            setMensaje("#mensaje_AFMac", mensaje, 1);
            adcoui("#anular_AFMac", true);
        }, function (mensaje) {
            setMensaje("#mensaje_AFMac", mensaje, 3);
            adcoui("#anular_AFMac", false);
        }, function (mensaje) {
            setMensaje("#mensaje_AFMac", mensaje, 4);
            adcoui("#anular_AFMac", false);
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensaje_AFMac", errorThrow, 4);
    }, function () {
        adcoui("#mensaje_AFMac", true);
        adcoui("#buscar_AFMac", true);
    });
}

function cargarUsuarios_AFMac() {
    obtenerUsuariosSistema("#txtDNI_AFMac", "#txtHDNI_AFMac", "#txtMEN_AFMac", "#mensaje_AFMac");
}

function maximalongitud(area, max, evento) {
    if ($(area).val().length + 1 > max) {
        $(area).val($(area).val().substr(0, max));
        if (evento.which != 13) {
            evento.preventDefault();
            $("#anular_AFMac").focus();
        } else if (evento.which != 13 && evento.which != 8) {
            evento.preventDefault();
        } else {
            maximalongitud2(area, max);
        }
    }
}
function maximalongitud2(area, max) {
    $(area).val($(area).val().substr(0, max));
}
function anularFraccionamientoAFMac() {
    if ($("#txtDNI_AFMac").val().trim() != "" && $("#txtMEN_AFMac").val().trim() != "") {
        var motivo = $("#txtMEN_AFMac").val();       
        $("#txtMEN_AFMac").val('');
        $("#mensaje_AFMac").html("<span class='lbinfo'>ANULANDO FRACCIONAMIENTO ...</span>");
        ajaxGeneral("anularFraccionamiento.htm",
                {
                    dni_usuario_anulacion: $("#txtDNI_AFMac").val().trim(),
                    nombre_usuario_anulacion:$("#txtHDNI_AFMac").val().trim(),
                    motivo_anulacion: motivo,
                    numConvenio:$("#txtnumFracAFMac").val().trim()
                },
                function () {},
                function (data) {
                    ejecutarSuccessDefault(data, function (mensaje, data) {
                        $("#mensaje_AFMac").html(mensaje);
                        adcoui("#anular_AFMac",false);
                    }, function (mensaje) {
                        $("#mensaje_AFMac").html(mensaje);
                    }, function (mensaje) {
                        $("#mensaje_AFMac").html(mensaje);
                    })
                }, function () {}, function () {}, true);
    } else {
        $("#mensaje_AFMac").html("<span class='lbFracaso'>Completar datos</span>");
    }
}