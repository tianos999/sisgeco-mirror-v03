/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_cat_anularSuministroSubsidiado() {
    crearComponentesAnularSS_Cat();
    asignarEventosAnularSS_Cat();
    iniciarAnularSS_Cat();
}

function crearComponentesAnularSS_Cat() {
    $("#btnBuscarAnularSS_Cat").button();
    estilizaBoton("#btnBuscarAnularSS_Cat", BTN.BUSCAR);
    $("#btnAnularAnularSS_Cat").button();
    estilizaBoton("#btnAnularAnularSS_Cat", BTN.ACEPTAR);
    $("#btnCerrarAnularSS_Cat").button();
    estilizaBoton("#btnCerrarAnularSS_Cat", BTN.CANCELAR);
    $("#btnNuevoAnularSS_Cat").button();
    estilizaBoton("#btnNuevoAnularSS_Cat", BTN.NUEVO);

    crearDialogMensajeConfirmacion("#dialog-confirmarAnularSS_Cat", null,
            function () {
                confirmarParametrosAnularSS_Cat();
            },
            null, "&#191; DESEA ANULAR SUMINISTRO SUBSIDIADO ?");

    crearDialogMensajeConfirmacion("#dialog-cancelarAnularSS_Cat", null, function () {
        cerrarPestania();
    }, null, "&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A ANULAR SUMINISTRO SUBSIDIADO ?");
}

function asignarEventosAnularSS_Cat() {

    $("#btnBuscarAnularSS_Cat").click(function () {
        setMensaje("#mensajeAnularSS_Cat", "", "");
        if ($("#txtNumInscripcionAnularSS_Cat").val().length == 0) {
            setMensaje("#mensajeAnularSS_Cat", "INGRESE N\xDAMERO DE DOCUMENTO", 3);
            $("#txtNumInscripcionAnularSS_Cat").focus();
            return;
        } else {
            buscarSuministroSubsidiadoAnularSS_Cat();
        }
    });
    $("#btnAnularAnularSS_Cat").click(function () {
        evaluarConfirmacionParametrosAnularSS_Cat();
    });

    $("#btnCerrarAnularSS_Cat").click(function () {
        $("#dialog-cancelarAnularSS_Cat").dialog("open");
    });

    saltoSiguiente("#txtNumInscripcionAnularSS_Cat", "#btnBuscarAnularSS_Cat", 'num');
    saltoSiguiente("#txtObservacionAnularSS_Cat", "#btnAnularAnularSS_Cat");

    buscaEscogeDocumento({
        input: "#txtNumInscripcionAnularSS_Cat",
        btn: "#btnBuscarAnularSS_Cat",
        tipo: TIPO_DOC_BED.SOLICITUD
    });

    $("#txtNumInscripcionAnularSS_Cat").on("focus", function () {
        $("#txtNumInscripcionAnularSS_Cat").select();
    });

}

function buscarSuministroSubsidiadoAnularSS_Cat() {
    var exito = false;
    ajaxGeneral("buscarSuministroSubsidiado.htm", {
        numInscripcion: $("#txtNumInscripcionAnularSS_Cat").val()
    }, function () {
        limpiarDatosAnularSS_Cat();
        setMensaje("#mensajeAnularSS_Cat", "BUSCANDO SUMINISTRO SUBSIDIADO NRO " + $("#txtNumInscripcionAnularSS_Cat").val() + " ...", 1);
        adcoui("#btnBuscarAnularSS_Cat", false);
        adcoui("#btnAnularAnularSS_Cat", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeAnularSS_Cat").html(mensaje);
            var objetoSuministroSubsidiado = JSON.parse(datare);
            console.log(objetoSuministroSubsidiado);
            if (objetoSuministroSubsidiado.subsidioVigente) {
                llenarDatosSubsidio(objetoSuministroSubsidiado);
                exito = true;
                $("#txtObservacionAnularSS_Cat").focus();
            }else{
                exito = false;
                $("#txtNumInscripcionAnularSS_Cat").focus();
                setMensaje("#mensajeAnularSS_Cat", "EL SUMINISTRO SUBSIDIADO YA NO SE ENCUENTRA VIGENTE", 2);
            }

            
        }, function (mensaje) {
            $("#mensajeAnularSS_Cat").html(mensaje);
            $("#txtNumInscripcionAnularSS_Cat").focus();
        }, function (mensaje) {
            $("#mensajeAnularSS_Cat").html(mensaje);
            $("#txtNumInscripcionAnularSS_Cat").focus();
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeAnularSS_Cat").html(mensaje);
    }, function () {
        adcoui("#btnBuscarAnularSS_Cat", true);
        adcoui("#btnAnularAnularSS_Cat", exito);
    });
}

function llenarDatosSubsidio(datos) {
    $("#lblNumSubsidioAnularSS_Cat").html(datos.idCorrSuministroSubsidiado);
    $("#lblFechaSubsidioSS_Catt").html(datos.fechaVigencia);
    $("#lblNumInscripcionSS_Catt").html($("#txtNumInscripcionAnularSS_Cat").val());
    $("#lblTitularAnularSS_Cat").html(datos.titular);
    $("#lblDireccionPredioAnularSS_Cat").html(datos.direccionPredio);
    $("#txtHFechaRegistroAnularSS_Cat").html(datos.fechaRegistro);
    console.log(datos.fechaRegistro);
}

function limpiarDatosAnularSS_Cat() {
    $("#lblNumSubsidioAnularSS_Cat").html("");
    $("#lblFechaSubsidioSS_Catt").html("");
    $("#lblNumInscripcionSS_Catt").html("");
    $("#lblTitularAnularSS_Cat").html("");
    $("#lblDireccionPredioAnularSS_Cat").html("");
    $("#txtObservacionAnularSS_Cat").val("");
}

function iniciarAnularSS_Cat() {
    $("#txtNumInscripcionAnularSS_Cat").focus();
    adcoui("#btnAnularAnularSS_Cat", false);
}

function evaluarConfirmacionParametrosAnularSS_Cat() {
    var campos = [
        {
            id: "#txtObservacionAnularSS_Cat",
            descripcion: "OBSERVACI&Oacute;N"
        }
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeAnularSS_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        $("#dialog-confirmarAnularSS_Cat").dialog("open");
    }
}

function confirmarParametrosAnularSS_Cat() {
    var exito = false;
    ajaxGeneral("anularSuministroSubsidiado.htm", {
        numSuministroSubsidiado: $("#lblNumSubsidioAnularSS_Cat").html(),
        numInscripcion: $("#lblNumInscripcionSS_Catt").html(),
        fechaRegistroSS:$("#txtHFechaRegistroAnularSS_Cat").html(),
        observacion: $("#txtObservacionAnularSS_Cat").val().toUpperCase()
    }, function () {
        setMensaje("#mensajeAnularSS_Cat", "ANULANDO SUMINISTRO SUBSIDIADO " + $("#lblNumSuministroSubsidiadoAnularSS_Cat").html() + " ...", 1);
        adcoui("#btnBuscarAnularSS_Cat", false);
        adcoui("#btnAnularAnularSS_Cat", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeAnularSS_Cat").html(mensaje);
            exito = true;
        }, function (mensaje) {
            $("#mensajeAnularSS_Cat").html(mensaje);
        }, function (mensaje) {
            $("#mensajeAnularSS_Cat").html(mensaje);
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeAnularSS_Cat").html(mensaje);
    }, function () {
        console.log("error");
        $("#txtNumInscripcionAnularSS_Cat").focus();
        adcoui("#btnBuscarAnularSS_Cat", true);
        adcoui("#btnAnularAnularSS_Cat", !exito);
    });
}
