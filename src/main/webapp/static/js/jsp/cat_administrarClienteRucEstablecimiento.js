function inicializar_cat_administrarClienteRucEstablecimiento_ACRE_Cat() {
    $("#btn_buscarRazonSocial_ACRE_Cat").click(function () {
        setMensaje("#mensajeACRE_Cat", "", "");

        if ($("#txt_suministroACRE_Cat").val().length == 0) {
            setMensaje("#mensajeACRE_Cat", "INGRESE N\xDAMERO DE SUMINISTRO", 3);
            $("#txt_suministroACRE_Cat").focus();
            return;
        } else {
            var data = {
                numSuministro: $.trim($("#txt_suministroACRE_Cat").val())
            };
            ajaxGeneral("buscarClienteRucEstablecimiento.htm", data, function () {
                $("#btn_buscarRazonSocial_ACRE_Cat").blur();
                $("#mensajeACRE_Cat").html("<span class='lbinfo'>BUSCANDO DATOS...</span>");
                $("#btn_buscarRazonSocial_ACRE_Cat").button("option", "disabled", true);
                limpiarCamposACRE_Cat();
                $("#btnGuardarRazonSocial_ACRE_Cat").button("option", "disabled", true);
                $("#txtRazonSocialACRE_Cat").attr("disabled", true);
            }, function (datar) {
                ejecutarSuccessDefault(datar, function (msg, datat) {
                    $("#mensajeACRE_Cat").html(msg);
                    var datap = JSON.parse(datat);
                    $("#txtSuministroACRE_Cat").val($("#txt_suministroACRE_Cat").val());
                    $("#txtRucACRE_Cat").val(datap.numRuc);
                    $("#txtRazonSocialACRE_Cat").val(datap.razonSocial);
                    $("#hddIdCRE_Cat").val(datap.idCorrClienteRucEstablecimiento);

                    $("#btnGuardarRazonSocial_ACRE_Cat").button("option", "disabled", false);
                    $("#txtRazonSocialACRE_Cat").attr("disabled", false);
                    $("#txtNombreClienteACRE_Cat").val(datap.nombre);
                    $("#txtDireccionPredioACRE_Cat").val(datap.direccion);
                    $("#txtCategoriaACRE_Cat").val(getDescripcionCategoriasFromListTO(datap.listaCategorias));
                    $("#txtCodCatastralACRE_Cat").val(datap.cod_catastral);
                    $("#txtHabilitadoACRE_Cat").val(datap.habilitado ? "HABILITADO" : "DESHABILITADO");
                    $("#txtRazonSocialACRE_Cat").focus();
                }, function (msg) {
                    $("#mensajeACRE_Cat").html(msg);
                    $("#txt_suministroACRE_Cat").focus();
                }, function (msg) {
                    $("#mensajeACRE_Cat").html(msg);
                });
            }, function () {
            }, function () {
                $("#btn_buscarRazonSocial_ACRE_Cat").button("option", "disabled", false);
            }, false);
        }
    });

    $("#btnGuardarRazonSocial_ACRE_Cat").click(function () {
        setMensaje("#mensajeACRE_Cat", "", "");

        if ($("#txtRazonSocialACRE_Cat").val().length == 0) {
            setMensaje("#mensajeACRE_Cat", "INGRESE RAZ&Oacute;N SOCIAL", 3);
            $("#txtRazonSocialACRE_Cat").focus();
            return;
        } else {
            $("#dialog-confirmarGuardarACRE_Cat").dialog("open");
        }
    });
}

function guardarRazonSocial_ACRE_Cat() {
    var data = {
        idCorrClienteRucEstablecimiento: $.trim($("#hddIdCRE_Cat").val()),
        numInscripcion: $.trim($("#txtSuministroACRE_Cat").val()),
        razonSocial: $.trim($("#txtRazonSocialACRE_Cat").val().toUpperCase())
    };
    ajaxGeneral("guardarClienteRucEstablecimiento.htm", data, function () {
        $("#btnGuardarRazonSocial_ACRE_Cat").blur();
        $("#mensajeACRE_Cat").html("<span class='lbinfo'>GUARDANDO...</span>");
        $("#btnGuardarRazonSocial_ACRE_Cat").button("option", "disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, datat) {
            $("#mensajeACRE_Cat").html(msg);
//            var datap = JSON.parse(datat);
        }, function (msg) {
            $("#mensajeACRE_Cat").html(msg);
        }, function (msg) {
            $("#mensajeACRE_Cat").html(msg);
        });
    }, function () {
    }, function () {
    }, false);
}
function limpiarCamposACRE_Cat() {
    $("#txtSuministroACRE_Cat").val("");
    $("#txtRucACRE_Cat").val("");
    $("#txtRazonSocialACRE_Cat").val("");
    $("#hddIdCRE_Cat").val("");
    $("#txtNombreClienteACRE_Cat").val("");
    $("#txtDireccionPredioACRE_Cat").val("");
    $("#txtCategoriaACRE_Cat").val("");
    $("#txtCodCatastralACRE_Cat").val("");
    $("#txtHabilitadoACRE_Cat").val("");
}
function mensajitoAP_Cat() {
    $("#mensajeACRE_Cat").html("<span class='lbFracaso'> PREDIO ANULADO</span>");
}

function after_ready_ACRE_Cat() {
    saltoSiguiente("#txt_suministroACRE_Cat", "#btn_buscarRazonSocial_ACRE_Cat");
    saltoSiguiente("#txtRazonSocialACRE_Cat", "#btnGuardarRazonSocial_ACRE_Cat");
    $("#btn_buscarRazonSocial_ACRE_Cat").button();
    $("#btnGuardarRazonSocial_ACRE_Cat").button();
    estilizaBoton("#btn_buscarRazonSocial_ACRE_Cat", BTN.BUSCAR);
    estilizaBoton("#btnGuardarRazonSocial_ACRE_Cat", BTN.GUARDAR);
    $("#btnGuardarRazonSocial_ACRE_Cat").button("option", "disabled", true);
    buscaEscogeSuministro({
        input: "#txt_suministroACRE_Cat",
        btn: "#btn_buscarRazonSocial_ACRE_Cat"
    });
    $("#txt_suministroACRE_Cat").focus();

    crearDialogMensajeConfirmacion("#dialog-confirmarGuardarACRE_Cat", null,
            function () {
                guardarRazonSocial_ACRE_Cat();
            },
            null, "&#191; DESEA GUARDAR RAZ&Oacute;N SOCIAL ?");
}
