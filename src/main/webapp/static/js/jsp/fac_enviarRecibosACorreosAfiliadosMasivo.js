var dataAutoSeleccionaProvinciaDistritoERCorreoAfiliadosMasivo;
var intervalActivoERCorreoAfiliadosMasivo = null;

function inicializar_fac_enviarRecibosACorreosAfiliadosMasivo(listaProvinciasUsuario, usuarioProvincia, usuarioDistrito) {
    crearComponentesERCorreoAfiliadosMasivo(listaProvinciasUsuario, usuarioProvincia, usuarioDistrito);
    asignarEventosERCorreoAfiliadosMasivo();
    iniciarERCorreoAfiliadosMasivo();
}

function iniciarERCorreoAfiliadosMasivo() {
    adcoui("#btnEnviarRecibos_ERCorreoAfiliadosMasivo", true);
    adcoui("#btnCerrarRespuestaERCorreoAfiliadosMasivo", true);
    gotoHead();
    $("#txtFechaReciboERCorreoAfiliadosMasivo").val($("#fechaActualERCorreoAfiliadosMasivo").val());
    $("#cantRegistrosERCorreoAfiliadosMasivo").val(0);
}

function crearComponentesERCorreoAfiliadosMasivo(listaProvinciasUsuario, usuarioProvincia, usuarioDistrito) {
    $("#btnEnviarRecibos_ERCorreoAfiliadosMasivo").button();
    estilizaBoton("#btnEnviarRecibos_ERCorreoAfiliadosMasivo", BTN.ACEPTAR);
    $("#btnCerrarRespuestaERCorreoAfiliadosMasivo").button();
    estilizaBoton("#btnCerrarRespuestaERCorreoAfiliadosMasivo", BTN.CANCELAR);

    crearDialogMensajeConfirmacion("#dialog-enviarRecibos_ERCorreoAfiliadosMasivo", null, function () {
        enviarRecibos_ERCorreoAfiliadosMasivo();
    }, null, "\xBFEST\xC1 SEGURO DE ENVIAR RECIBOS DE PENSIONES A CORREOS ELECTR\xF3NICOS DE CLIENTES\x3F");
    $("#columaCantidad_ERCorreoAfiliadosMasivo").hide();
    saltoSiguiente("#txtIdProvinciaERCorreoAfiliadosMasivo", "#txtIdDistritoERCorreoAfiliadosMasivo");
    saltoSiguiente("#txtIdDistritoERCorreoAfiliadosMasivo", "#btnEnviarRecibos_ERCorreoAfiliadosMasivo");
    crearPeriodo("#txtMesERCorreoAfiliadosMasivo","#hdd_mesERCorreoAfiliadosMasivo","#txtAnioERCorreoAfiliadosMasivo", "#hdd_anioERCorreoAfiliadosMasivo",parametrosERCorreoAfiliadosMasivo, "#txtFechaReciboERCorreoAfiliadosMasivo", true); 
    cargaDataAutoComp(listaProvinciasUsuario, "#txtIdProvinciaERCorreoAfiliadosMasivo", "#txtDescProvinciaERCorreoAfiliadosMasivo", "#txtIdDistritoERCorreoAfiliadosMasivo", null, null, "");
    $("#txtFechaReciboERCorreoAfiliadosMasivo").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {
            setTimeout(function () {
                $("#btnEnviarRecibos_ERCorreoAfiliadosMasivo").focus();
            }, 100);
        }
    });

    dataAutoSeleccionaProvinciaDistritoERCorreoAfiliadosMasivo = {
        listaProvincias: listaProvinciasUsuario,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaERCorreoAfiliadosMasivo",
        descCompProvincia: "#txtDescProvinciaERCorreoAfiliadosMasivo",
        idCompDistrito: "#txtIdDistritoERCorreoAfiliadosMasivo",
        descCompDistrito: "#txtDescDistritoERCorreoAfiliadosMasivo",
        idCompSiguiente: "#btnEnviarRecibos_ERCorreoAfiliadosMasivo"
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistritoERCorreoAfiliadosMasivo);
}

function asignarEventosERCorreoAfiliadosMasivo() {
    $("#btnEnviarRecibos_ERCorreoAfiliadosMasivo").click(function () {
        var campos = [
            {
                id: "#txtMesERCorreoAfiliadosMasivo",
                descripcion: "MES"
            },
            {
                id: "#txtAnioERCorreoAfiliadosMasivo",
                descripcion: "A&Ntilde;O"
            },
            {
                id: "#txtFechaReciboERCorreoAfiliadosMasivo",
                descripcion: "FECHA"
            }
        ];
        var mensaje = evaluarCamposVacios(campos);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeERCorreoAfiliadosMasivo").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            $("#dialog-enviarRecibos_ERCorreoAfiliadosMasivo").dialog("open");
        }
    });
    $("#btnCerrarRespuestaERCorreoAfiliadosMasivo").click(function () {
        cerrarPestania();
    });
}

function enviarRecibos_ERCorreoAfiliadosMasivo() {
    var exito = false;
    var tipoEleccion=0;
    if($("#rbtAfiliados_ERCorreoAfiliadosMasivo").is(":checked")){
        tipoEleccion=1;
    }else{
       tipoEleccion=2;
    }
    var dataPost = {
        cantidad: $("#cantRegistrosERCorreoAfiliadosMasivo").val(),
        tipoEleccion: tipoEleccion
    };
    clearInterval_EnvioRecibo_ERCorreoAfiliadosMasivo();
    ejecutarAjax_MantenerSesionActiva_ERCorreoAfiliadosMasivo();
    ajaxGeneral("envioMasivoReciboDigitalACorreosElectronicosDeClientes.htm", dataPost,
            function () {
                setMensaje("#mensajeERCorreoAfiliadosMasivo", "ENVIANDO RECIBOS DE PENSIONES, ESPERE POR FAVOR...", MSG.INFO);
                adcoui("#btnEnviarRecibos_ERCorreoAfiliadosMasivo", false);
                adcoui("#btnCerrarRespuestaERCorreoAfiliadosMasivo", false);
                bloqueaContenedor($("#divPadreERCorreoAfiliadosMasivo"));
            }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    setMensaje("#mensajeERCorreoAfiliadosMasivo", mensaje, MSG.INFO2);
                    exito = true;
                }, function (mensaje) {
            setMensaje("#mensajeERCorreoAfiliadosMasivo", mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensajeERCorreoAfiliadosMasivo", mensaje, MSG.EXCEPTION);
        });
    }, function () {
        desbloqueaContenedor($("#divPadreERCorreoAfiliadosMasivo"));
    }, function () {
        adcoui("#btnEnviarRecibos_ERCorreoAfiliadosMasivo", true);
        adcoui("#btnCerrarRespuestaERCorreoAfiliadosMasivo", true);
        setTimeout(function(){
            clearInterval_EnvioRecibo_ERCorreoAfiliadosMasivo();
        },120000);
        desbloqueaContenedor($("#divPadreERCorreoAfiliadosMasivo"));
    });
}

function ejecutarAjax_MantenerSesionActiva_ERCorreoAfiliadosMasivo() {
    var opciones = {
        url: "seguridadComercial/manteniendoSesionActiva.htm",
        type: 'POST',
        data: {},
        success: function (data, textStatus, jqXHR) {
            console.log(data);
            var datas = JSON.parse(data);
        },
        error: function (jqXHR, textStatus, errorThrown) {
            console.log("OCURRIO UN ERROR");
        },
        complete: function () {
            
        }
    };

    intervalActivoERCorreoAfiliadosMasivo = setInterval(function () {
        $.ajax(opciones);
    }, 60000);
}

function clearInterval_EnvioRecibo_ERCorreoAfiliadosMasivo() {
    if (intervalActivoERCorreoAfiliadosMasivo != null) {
        clearInterval(intervalActivoERCorreoAfiliadosMasivo);
    }
}