var generalListaProvinciasEPLDispositivosRF_Med;
var generalUsuarioProvinciaEPLDispositivosRF_Med;
var generalUsuarioDistritoEPLDispositivosRF_Med;
function inicializar_med_EmitirPadronLecturasDispRF(listaProvinciasGenCarg, usuarioProvincia, usuarioDistrito, objPeriodo, isAbiertoPeriodoActual) {
    crearComponentesEPLDispositivosRF_Med(listaProvinciasGenCarg, usuarioProvincia, usuarioDistrito, objPeriodo, isAbiertoPeriodoActual);
    asignarEventosEPLDispositivosRF_Med();
    iniciarEPLDispositivosRF_Med();
}

function crearComponentesEPLDispositivosRF_Med(listaProvinciasGenCarg, usuarioProvincia, usuarioDistrito, objPeriodo, isAbiertoPeriodoActual) {
    saltoSiguiente("#txtIdDistritoEPLDispositivosRF_Med", "#txtIdCicloEPLDispositivosRF_Med");
    saltoSiguiente("#txtIdCicloEPLDispositivosRF_Med", "#btnDescargarPadronEPLDispositivosRF_Med");
    $("#btnDescargarPadronEPLDispositivosRF_Med").button();
    estilizaBoton("#btnDescargarPadronEPLDispositivosRF_Med", BTN.DESCARGAR_ARCHIVO);

    var idSiguientePeriodo = usuarioProvincia == 0 ? "#txtIdProvinciaEPLDispositivosRF_Med" : usuarioDistrito == 0 ? "#txtIdDistritoEPLDispositivosRF_Med" : "#txtIdCicloEPLDispositivosRF_Med";
    if (isAbiertoPeriodoActual) {
        crearPeriodo("#txtMesEPLDispositivosRF_Med", "#txtHPeriodoEPLDispositivosRF_Med", "#txtAnioEPLDispositivosRF_Med", "#txtHPeriodoEPLDispositivosRF_Med", objPeriodo, idSiguientePeriodo);
    } else {
        $("#btnDescargarPadronEPLDispositivosRF_Med").button('option', 'disabled', true);
        setMensaje("#mensajeEPLDispositivosRF_Med", "NO SE HA ENCONTRADO UN PERIODO ABIERTO", 3);
    }
    generalListaProvinciasEPLDispositivosRF_Med = listaProvinciasGenCarg;
    generalUsuarioProvinciaEPLDispositivosRF_Med = usuarioProvincia;
    generalUsuarioDistritoEPLDispositivosRF_Med = usuarioDistrito;
    carga_Prov_Dist_Sec_EPLDispositivosRF_Med();
}
function carga_Prov_Dist_Sec_EPLDispositivosRF_Med() {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: generalListaProvinciasEPLDispositivosRF_Med,
        usuarioProvincia: generalUsuarioProvinciaEPLDispositivosRF_Med,
        usuarioDistrito: generalUsuarioDistritoEPLDispositivosRF_Med,
        idCompProvincia: "#txtIdProvinciaEPLDispositivosRF_Med",
        descCompProvincia: "#txtDescProvinciaEPLDispositivosRF_Med",
        idCompDistrito: "#txtIdDistritoEPLDispositivosRF_Med",
        descCompDistrito: "#txtDescDistritoEPLDispositivosRF_Med",
        idCompSiguiente: "#txtIdCicloEPLDispositivosRF_Med",
        funcionDistrito: funcionAutoCompDistritoEPLDispositivosRF_Med
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function asignarEventosEPLDispositivosRF_Med() {
    $("#btnDescargarPadronEPLDispositivosRF_Med").click(function () {
        var campos = [
            {
                id: "#txtMesEPLDispositivosRF_Med",
                descripcion: "MES"
            },
            {
                id: "#txtAnioEPLDispositivosRF_Med",
                descripcion: "A&Ntilde;O"
            },
            {
                id: "#txtIdProvinciaEPLDispositivosRF_Med",
                descripcion: "PROVINCIA"
            },
            {
                id: "#txtIdDistritoEPLDispositivosRF_Med",
                descripcion: "DISTRITO"
            },
            {
                id: "#txtIdCicloEPLDispositivosRF_Med",
                descripcion: "CICLO"
            }
        ];
        var mensaje = evaluarCamposVacios(campos);
        if ($.trim(mensaje).length != 0) {
            setMensaje("#mensajeEPLDispositivosRF_Med", "CAMPOS FALTANTES: " + mensaje, 3);
        }
        else
        {
            emitirPadronEPLDispositivosRF_Med();
        }
    });
}

function emitirPadronEPLDispositivosRF_Med() {
    var exito = false;
    var data = {
        mes: $("#txtMesEPLDispositivosRF_Med").val(),
        anio: $("#txtAnioEPLDispositivosRF_Med").val(),
        idProvincia: $("#txtIdProvinciaEPLDispositivosRF_Med").val(),
        idDistrito: $("#txtIdDistritoEPLDispositivosRF_Med").val(),
        idCiclo: $("#txtIdCicloEPLDispositivosRF_Med").val()
    };
    ajaxGeneral("verificarArchivoPadronLecturaDispRF.htm", data,
            function () {
                setMensaje("#mensajeEPLDispositivosRF_Med", "OBTENIENDO REPORTE ...(ESPERE POR FAVOR)", 1);
                adcoui("#btnDescargarPadronEPLDispositivosRF_Med", false);
            },
            function (datar) {
                ejecutarSuccessDefault(datar,
                        function (msg, datat) {
                            setMensaje("#mensajeEPLDispositivosRF_Med", msg, 1);
                            exito = true;
                            $.download('generarArchivoPadronLecturaDispRF.htm', 'filename=reporte&format=xls&' + $.param(data), "btnDescargarPadronEPLDispositivosRF_Med", "mensajeEPLDispositivosRF_Med");
                        },
                        function (msg) {
                            setMensaje("#mensajeEPLDispositivosRF_Med", msg, 0);
                            adcoui("#btnDescargarPadronEPLDispositivosRF_Med", true);
                        },
                        function (msg) {
                            setMensaje("#mensajeEPLDispositivosRF_Med", msg, 0);
                            adcoui("#btnDescargarPadronEPLDispositivosRF_Med", true);
                        });
            }, function (a, b, msg) {
        setMensaje("#mensajeEPLDispositivosRF_Med", msg, 0);
        adcoui("#btnDescargarPadronEPLDispositivosRF_Med", true);
    }, function () {
        adcoui("#btnDescargarPadronEPLDispositivosRF_Med", !exito);
    }, false);
}

function iniciarEPLDispositivosRF_Med() {
    $("#btnGenerarEPLDispositivosRF_Med").button("option", "disabled", true);
    $("#ColumnaRutaLecturaEPLDispositivosRF_Med").hide();
    $("#txtMesEPLDispositivosRF_Med").focus();
}

function funcionAutoCompDistritoEPLDispositivosRF_Med(idProvincia) {
    return  function (idDistrito) {
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloEPLDispositivosRF_Med", "#txtDescCicloEPLDispositivosRF_Med", "#btnDescargarPadronEPLDispositivosRF_Med", null, false, false);
    };
}