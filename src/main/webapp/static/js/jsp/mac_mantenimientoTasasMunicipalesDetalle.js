/* 
 * @autor Luis Gabriel
 */

function inicializar_mac_mantenimientoTasasMunicipalesDetalle() {
    $("#btnGuardarTasaMunDetalleAdmin").button();
    $("#btnCancelTasaMunDetalleAdmin").button();
    estilizaBoton("#btnGuardarTasaMunDetalleAdmin", BTN.GUARDAR);
    estilizaBoton("#btnCancelTasaMunDetalleAdmin", BTN.ATRAS_REGRESAR);
    saltoSiguiente("#txtDescripcionTasaMunicipalDetalle_Mac", "#txtPrecioTasaMunicipalDetalle_Mac");
    saltoSiguiente("#txtPrecioTasaMunicipalDetalle_Mac", "#chkHabilitado_TasaMunicipalDetalle_Mac", 'num', 2);
    saltoSiguiente("#chkHabilitado_TasaMunicipalDetalle_Mac", "#btnGuardarTasaMunDetalleAdmin");

    $("#btnCancelTasaMunDetalleAdmin").click(function () {
        var miData = new Object();
        miData.idProvincia = $("#txtIdProvinciaTasaMunicipalDetalle_Mac").val();
        miData.idDistrito = $("#txtIdDistritoTasaMunicipalDetalle_Mac").val();
        miData.descProvincia = $("#txtdescProviTasaMunicipalDetalle_Mac").val();
        miData.descDistrito = $("#txtdescDistriTasaMunicipalDetalle_Mac").val();
        cargaDinamicoComercial($("#id_flujo_TasaMunDetalleAdmin").val(), "accionMantenimientoTasasMunicipales", "#saveTasaMunDetalleAdmin", miData);
    });
    $("#btnGuardarTasaMunDetalleAdmin").click(function () {
        var datos = [
            {
                id: "#txtDescripcionTasaMunicipalDetalle_Mac",
                descripcion: "DESCRIPCION"
            },
            {
                id: "#txtPrecioTasaMunicipalDetalle_Mac",
                descripcion: "PRECIO"
            }
        ];
        var mensaje = evaluarCamposVacios(datos);
        if ($.trim(mensaje).length !== 0) {
            $("#mensaSaveTasaMunDetalleAdmin_Mac").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            $("#dialog-guardarTasaMunicipalDetalle").dialog("open");
        }

    });
}

function after_ready_mac_mantenimientoTasasMunicipalesDetalle(idCorrTasaMunicipal, idProvincia, descProvincia, idDistrito, descDistrito, descripcion, precio, habilitado) {
    crearDialogMensajeConfirmacion("#dialog-guardarTasaMunicipalDetalle", null,
            function () {
                guardarTasaMunicipalDetalle();
            },
            null,
            "&#191;EST&Aacute; SEGURO DE GUARDAR TASA MUNICIPAL?");

    $("#txtDescripcionTasaMunicipalDetalle_Mac").focus();
    if (idCorrTasaMunicipal > 0) {
        $("#txtIdCorrTasaMunicipalDetalle_Mac").val(idCorrTasaMunicipal);
        $("#txtIdProvinciaTasaMunicipalDetalle_Mac").val(idProvincia);
        $("#txtdescProviTasaMunicipalDetalle_Mac").val(descProvincia);
        $("#txtIdDistritoTasaMunicipalDetalle_Mac").val(idDistrito);
        $("#txtdescDistriTasaMunicipalDetalle_Mac").val(descDistrito);
        $("#txtDescripcionTasaMunicipalDetalle_Mac").val(descripcion);
        $("#txtPrecioTasaMunicipalDetalle_Mac").val(precio);
        mdch("#chkHabilitado_TasaMunicipalDetalle_Mac", (habilitado === 'true'));
        adco("#chkHabilitado_TasaMunicipalDetalle_Mac", true);
    } else {
        $("#tituloMantTasaMunicipal_Mac").html("NUEVA TASA MUNICIPAL");
        $("#txtIdCorrTasaMunicipalDetalle_Mac").val(idCorrTasaMunicipal);
        $("#txtIdProvinciaTasaMunicipalDetalle_Mac").val(idProvincia);
        $("#txtdescProviTasaMunicipalDetalle_Mac").val(descProvincia);
        $("#txtIdDistritoTasaMunicipalDetalle_Mac").val(idDistrito);
        $("#txtdescDistriTasaMunicipalDetalle_Mac").val(descDistrito);
        $("#txtDescripcionTasaMunicipalDetalle_Mac").focus();
        mdch("#chkHabilitado_TasaMunicipalDetalle_Mac", true);
        adco("#chkHabilitado_TasaMunicipalDetalle_Mac", false);
    }
}

function guardarTasaMunicipalDetalle() {
    var data = new Object();
    data.idProvincia = $("#txtIdProvinciaTasaMunicipalDetalle_Mac").val();
    data.idDistrito = $("#txtIdDistritoTasaMunicipalDetalle_Mac").val();
    data.idCorrTasaMunicipal = $("#txtIdCorrTasaMunicipalDetalle_Mac").val();
    data.descripcion = $("#txtDescripcionTasaMunicipalDetalle_Mac").val().toUpperCase();
    data.precio = $("#txtPrecioTasaMunicipalDetalle_Mac").val();
    data.isUpdate = $("#txtIdCorrTasaMunicipalDetalle_Mac").val() > 0 ? true : false;
    data.flagHabilitado = valch("#chkHabilitado_TasaMunicipalDetalle_Mac");

    ajaxGeneral("guardarTbTasaMunicipal.htm", data, function () {
        $("#mensaSaveTasaMunDetalleAdmin_Mac").html("<span class='lbinfo2'>Guardando...</span>");
        $("#btnGuardarTasaMunDetalleAdmin").button('option', 'disabled', true);
        adcoui("#btnCancelTasaMunDetalleAdmin", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            $("#mensaSaveTasaMunDetalleAdmin_Mac").html(msg + "<span class='lbinfo2'>, REDIRECCIONANDO...</span>");
            $("#txtNumTasaMunicipalDetalle_Mac").val(data);
            setTimeout(function () {
                $("#btnGuardarTasaMunDetalleAdmin").button('option', 'disabled', false);
                var miData = new Object();
                miData.idProvincia = $("#txtIdProvinciaTasaMunicipalDetalle_Mac").val();
                miData.idDistrito = $("#txtIdDistritoTasaMunicipalDetalle_Mac").val();
                miData.descProvincia = $("#txtdescProviTasaMunicipalDetalle_Mac").val();
                miData.descDistrito = $("#txtdescDistriTasaMunicipalDetalle_Mac").val();
                cargaDinamicoComercial($("#id_flujo_TasaMunDetalleAdmin").val(), "accionMantenimientoTasasMunicipales", "#saveTasaMunDetalleAdmin", miData);
            }, T_NORMAL);
        }, function (msg) {
            $("#mensaSaveTasaMunDetalleAdmin_Mac").html(msg);
            $("#btnGuardarTasaMunDetalleAdmin").button("option", "disabled", false);
            adcoui("#btnCancelTasaMunDetalleAdmin", true);
        }, function (msg) {
            $("#mensaSaveTasaMunDetalleAdmin_Mac").html(msg);
            $("#btnGuardarTasaMunDetalleAdmin").button("option", "disabled", false);
            adcoui("#btnCancelTasaMunDetalleAdmin", true);
        });
    }, function () {

    }, function () {
    });
}

