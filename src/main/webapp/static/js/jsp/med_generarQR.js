var dataAutoSeleccionaProvinciaDistritoGENQR_Fac;
var intervalActiboGENQR_Fac = null;

function inicializar_med_generarQR(listaProvinciasUsuario, usuarioProvincia, usuarioDistrito) {
    crearComponentesGENQR_Fac(listaProvinciasUsuario, usuarioProvincia, usuarioDistrito);
    asignarEventosGENQR_Fac();
    iniciarGENQR_Fac();
}

function iniciarGENQR_Fac() {
    adcoui("#btnEnviarSolicitudGENQR_Fac", true);
    adcoui("#btnProcesarRespuestaGENQR_Fac", false);
    gotoHead();
    $("#txtFechaReciboGENQR_Fac").val($("#fechaActualGENQR_Fac").val());
    $("#cantRegistrosGENQR_Fac").val(0);
}

function crearComponentesGENQR_Fac(listaProvinciasUsuario, usuarioProvincia, usuarioDistrito) {
    $("#btnEnviarSolicitudGENQR_Fac").button();
    estilizaBoton("#btnEnviarSolicitudGENQR_Fac", BTN.ACEPTAR);
    $("#btnProcesarRespuestaGENQR_Fac").button();
    estilizaBoton("#btnProcesarRespuestaGENQR_Fac", BTN.GUARDAR);

    crearDialogMensajeConfirmacion("#dialog-registrarGENQR_Fac", null, function () {
        enviarPeticionQRGENQR();
    }, null, "\xBFEST\xC1 SEGURO DE ENVIAR SOLICITUD QR\x3F");
    crearDialogMensajeConfirmacion("#dialog-procesarRespuestaQRGENQR_Fac", null, function () {
        procesarRespuestaQRGENQR();
    }, null, "\xBFEST\xC1 SEGURO DE PROCESAR RESPUESTA \x3F");
    
    saltoSiguiente("#txtIdProvinciaGENQR_Fac", "#txtIdDistritoGENQR_Fac");
    saltoSiguiente("#txtIdDistritoGENQR_Fac", "#btnEnviarSolicitudGENQR_Fac");
    
//    cargaDataAutoComp(parametrosGENQR_Fac.listaMes, "#txtMesGENQR_Fac", "#txtMesGENQR_Fac", "#txtAnioGENQR_Fac", null, null, "20002");
//    cargaDataAutoComp(parametrosGENQR_Fac.listaAnio, "#txtAnioGENQR_Fac", "#txtAnioGENQR_Fac", "#txtIdProvinciaGENQR_Fac", null, null, "20001");
    crearPeriodo("#txtMesGENQR_Fac","#hdd_mesGENQR_Fac","#txtAnioGENQR_Fac", "#hdd_anioGENQR_Fac",parametrosGENQR_Fac, "#txtFechaReciboGENQR_Fac", true); 
    cargaDataAutoComp(listaProvinciasUsuario, "#txtIdProvinciaGENQR_Fac", "#txtDescProvinciaGENQR_Fac", "#txtIdDistritoGENQR_Fac", null, null, "");
    $("#txtFechaReciboGENQR_Fac").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {
            setTimeout(function () {
                $("#btnEnviarSolicitudGENQR_Fac").focus();
            }, 100);
        }
    });

    dataAutoSeleccionaProvinciaDistritoGENQR_Fac = {
        listaProvincias: listaProvinciasUsuario,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaGENQR_Fac",
        descCompProvincia: "#txtDescProvinciaGENQR_Fac",
        idCompDistrito: "#txtIdDistritoGENQR_Fac",
        descCompDistrito: "#txtDescDistritoGENQR_Fac",
        idCompSiguiente: "#btnEnviarSolicitudGENQR_Fac"
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistritoGENQR_Fac);

}

function asignarEventosGENQR_Fac() {

    $("#btnEnviarSolicitudGENQR_Fac").click(function () {
        var campos = [
            {
                id: "#txtMesGENQR_Fac",
                descripcion: "MES"
            },
            {
                id: "#txtAnioGENQR_Fac",
                descripcion: "A&Ntilde;O"
            },
            {
                id: "#txtFechaReciboGENQR_Fac",
                descripcion: "FECHA"
            }
        ];
        var mensaje = evaluarCamposVacios(campos);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeGENQR_Fac").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            $("#dialog-registrarGENQR_Fac").dialog("open");
        }
    });
    $("#btnProcesarRespuestaGENQR_Fac").click(function () {
        var campos = [
            {
                id: "#txtIdProcesoGENQR_Fac",
                descripcion: "ID_PROCESO"
            }
        ];
        var mensaje = evaluarCamposVacios(campos);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeGENQR_Fac").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            $("#dialog-procesarRespuestaQRGENQR_Fac").dialog("open");
        }
    });
    
    $("#chkIngresarIdProcessGENQR_Fac").click(function () {
        $("#txtIdProcesoGENQR_Fac").attr("readonly", !valch("#chkIngresarIdProcessGENQR_Fac"));
        if (valch("#chkIngresarIdProcessGENQR_Fac")) {
            $("#txtIdProcesoGENQR_Fac").select();
            $("#txtIdProcesoGENQR_Fac").focus();
        }
        adcoui("#btnEnviarSolicitudGENQR_Fac", !valch("#chkIngresarIdProcessGENQR_Fac"));
        adcoui("#btnProcesarRespuestaGENQR_Fac", (valch("#chkIngresarIdProcessGENQR_Fac") || $("#txtIdProcesoGENQR_Fac").val() !== ''));
    });

}

function enviarPeticionQRGENQR() {
    var exito = false;
    var dataPost = {
        mes: $("#txtMesGENQR_Fac").val(),
        anio: $("#txtAnioGENQR_Fac").val(),
        fechaEmision: $("#txtFechaReciboGENQR_Fac").val(),
        cantidad: ($("#cantRegistrosGENQR_Fac").val() == '' ? 0 : $("#cantRegistrosGENQR_Fac").val())
    };
    ajaxGeneral("enviarPeticionQR.htm", dataPost,
            function () {
                setMensaje("#mensajeGENQR_Fac", "GENERANDO SOLICITUD DE C\xD3DIGOS QR, ESPERE POR FAVOR...", MSG.INFO);
                adcoui("#btnEnviarSolicitudGENQR_Fac", false);
                $("#txtIdProcesoGENQR_Fac").val("");
                bloqueaContenedor($("#divPadreGENQR_Fac"));
            }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
//                    var datar = JSON.parse(data);
                    $("#txtIdProcesoGENQR_Fac").val(data);
                    setMensaje("#mensajeGENQR_Fac", mensaje, MSG.INFO2);
                    exito = true;
                }, function (mensaje) {
            setMensaje("#mensajeGENQR_Fac", mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensajeGENQR_Fac", mensaje, MSG.EXCEPTION);
        });
    }, function () {
        desbloqueaContenedor($("#divPadreGENQR_Fac"));
    }, function () {
//        adcoui("#btnEnviarSolicitudGENQR_Fac", !exito);
        adcoui("#btnEnviarSolicitudGENQR_Fac", true);
        adcoui("#btnProcesarRespuestaGENQR_Fac", exito);
        desbloqueaContenedor($("#divPadreGENQR_Fac"));
    });
}

function procesarRespuestaQRGENQR() {
    var exito = false;
    var dataPost = {
        idProceso: $("#txtIdProcesoGENQR_Fac").val(),
        cantidad: 0
    };
    clearInterval_GENQR();
    ejecutarAjax_GENQR();
    ajaxGeneral("procesarRespuestaQR.htm", dataPost,
            function () {
                setMensaje("#mensajeGENQR_Fac", "PROCESANDO C\xD3DIGOS QR, ESPERE POR FAVOR...", MSG.INFO);
                adcoui("#btnProcesarRespuestaGENQR_Fac", false);
                bloqueaContenedor($("#divPadreGENQR_Fac"));
            }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
//                    var datar = JSON.parse(data);
//                    $("#txtIdProcesoGENQR_Fac").val(data);
                    setMensaje("#mensajeGENQR_Fac", mensaje, MSG.INFO2);
                    exito = true;
                }, function (mensaje) {
            setMensaje("#mensajeGENQR_Fac", mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensajeGENQR_Fac", mensaje, MSG.EXCEPTION);
        });
    }, function () {
        desbloqueaContenedor($("#divPadreGENQR_Fac"));
    }, function () {
//        adcoui("#btnEnviarSolicitudGENQR_Fac", !exito);
//        adcoui("#btnEnviarSolicitudGENQR_Fac", true);
        //adcoui("#btnProcesarRespuestaGENQR_Fac", !exito);//Comentamos
        adcoui("#btnProcesarRespuestaGENQR_Fac", true);
        setTimeout(function(){
            clearInterval_GENQR();
        },120000);
        desbloqueaContenedor($("#divPadreGENQR_Fac"));
    });
    
}

function ejecutarAjax_GENQR() {
    var opciones = {
        url: "seguridadComercial/verificarProcesoQR.htm",
        type: 'POST',
        data: {},
        success: function (data, textStatus, jqXHR) {
            console.log(data);
            var datas = JSON.parse(data);
//            setMensaje("#mensajeGENQR_Fac", datas.mensaje, MSG.INFO);
        },
        error: function (jqXHR, textStatus, errorThrown) {
            console.log("OCURRIO UN ERROR");
//            setMensaje("#mensajeGENQR_Fac", "OCURRIO UN ERROR", MSG.FRACASO);
        },
        complete: function () {
            // setMensaje("#mensajeGMCRRD", "OCURRIO UN ERROR", MSG.FRACASO)
        }
    };

    intervalActiboGENQR_Fac = setInterval(function () {
        $.ajax(opciones);
    }, 60000);
}

function clearInterval_GENQR() {
    if (intervalActiboGENQR_Fac != null) {
        clearInterval(intervalActiboGENQR_Fac);
        console.log("se limpio interval clearInterval_GENQR...");
    } else {
        console.log("No se encontro interval clearInterval_GENQR...");
    }
}