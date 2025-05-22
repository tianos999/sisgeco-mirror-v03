var reiniciaBusquedaMDCA_Med;
var generalListaProvincias;
var generalUsuarioProvincia;
var generalUsuarioDistrito;


function inicializar_med_DeterminarConsumoAtipico(listaProvinciasGenCarg, usuarioProvincia, usuarioDistrito, objPeriodo, isPeriodoAbierto) {
    reiniciaBusquedaMDCA_Med = false;
    crearComponentesDCA_Med(listaProvinciasGenCarg, usuarioProvincia, usuarioDistrito, objPeriodo, isPeriodoAbierto);
    asignarEventosDCA_Med();
    iniciarDCA_Med();
}

function crearComponentesDCA_Med(listaProvinciasGenCarg, usuarioProvincia, usuarioDistrito, objPeriodo, isPeriodoAbierto) {
    generalListaProvincias = listaProvinciasGenCarg;
    generalUsuarioProvincia = usuarioProvincia;
    generalUsuarioDistrito = usuarioDistrito;

    $("#btn_BuscarDCA_Med").button();
    $("#btnDescargarListaAtipicos_PDFDCA_Med").button();
    $("#btnDescargarListaAtipicos_XLSDCA_Med").button();
    $("#btnGenerarListaAtipicosDCA_Med").button();
    estilizaBoton("#btn_BuscarDCA_Med", BTN.BUSCAR);
    estilizaBoton("#btnDescargarListaAtipicos_PDFDCA_Med", BTN.DESCARGAR_ARCHIVO);
    estilizaBoton("#btnDescargarListaAtipicos_XLSDCA_Med", BTN.DESCARGAR_ARCHIVO);
    estilizaBoton("#btnGenerarListaAtipicosDCA_Med", BTN.GENERAR);
    saltoSiguiente("#txtIdDistritoDCA_Med", "#txtIdCicloDCA_Med");
    saltoSiguiente("#txtIdCicloDCA_Med", "#txtIdSectorDCA_Med");
    saltoSiguiente("#txtIdSectorDCA_Med", "#btn_BuscarDCA_Med");
    var idSiguientePeriodo = usuarioProvincia == 0 ? "#txtIdProvinciaDCA_Med" : usuarioDistrito == 0 ? "#txtIdDistritoDCA_Med" : "#txtIdCicloDCA_Med";
    if (isPeriodoAbierto) {
        crearPeriodo("#txtMesDCA_Med", "#txtHPeriodoDCA_Med", "#txtAnioDCA_Med", "#txtHPeriodoDCA_Med", objPeriodo, idSiguientePeriodo);


    } else {
        $("#btn_BuscarDCA_Med").button('option', 'disabled', true);
        setMensaje("#mensajeDCA_Med", "NO SE HA ENCONTRADO UN PERIODO ABIERTO", 3);
    }
    carga_Prov_Dist_Sec_BuscaDCA_Med();
//    llenarTablaRutasDCA_Med({});

    crearDialogMensajeConfirmacion("#dialog-ConfirmaGenerarListaAtipicasDCA_Med", null, function () {
        generarListaAtipicasDCA_Med();
    }, null, "SE GENERARA LISTA DE LECTURAS AT\xEDPICAS");
}

function iniciarDCA_Med() {
    adcoui("#btnGenerarListaAtipicosDCA_Med", false);
    adcoui("#btnDescargarListaAtipicos_PDFDCA_Med", false);
    adcoui("#btnDescargarListaAtipicos_XLSDCA_Med", false);
    $("#txtMesDCA_Med").focus();
}

function asignarEventosDCA_Med() {
    $("#btn_BuscarDCA_Med").click(function () {
        if (!reiniciaBusquedaMDCA_Med) {
            var compRutaCrit_MTSD = [
                {
                    id: "#txtMesDCA_Med",
                    descripcion: "MES"
                },
                {
                    id: "#txtAnioDCA_Med",
                    descripcion: "A&Ntilde;O"
                }, {
                    id: "#txtIdProvinciaDCA_Med",
                    descripcion: "ID_PROVINCIA"
                },
                {
                    id: "#txtIdDistritoDCA_Med",
                    descripcion: "ID_DISTRITO"
                },
                {
                    id: "#txtIdSectorDCA_Med",
                    descripcion: "ID_SECTOR"
                },
                {
                    id: "#txtIdCicloDCA_Med",
                    descripcion: "ID_CICLO"
                }
            ];
            var mensaje = evaluarCamposVacios(compRutaCrit_MTSD);
            if ($.trim(mensaje).length != 0) {
                $("#mensajeDCA_Med").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
            } else {
                verificarDeterminacionConsumosAtipicosDCA_Med();
                $("#btn_BuscarDCA_Med").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>NUEVO</span>");
            }
        } else {
            bloquearParametrosCriticaDCA_Med(false);
            $("#btnGenerarListaAtipicosDCA_Med").button('option', 'disabled', true);
            $("#btnDescargarListaAtipicos_PDFDCA_Med").button('option', 'disabled', true);
            $("#btnDescargarListaAtipicos_XLSDCA_Med").button('option', 'disabled', true);
            $("#txtIdProvinciaDCA_Med").focus();
            $("#mensajeDCA_Med").html("");
            reiniciaBusquedaMDCA_Med = false;
            $("#btn_BuscarDCA_Med").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>VERIFICAR</span>");
        }
    });

    $("#btnDescargarListaAtipicos_PDFDCA_Med").click(function () {
        $("#mensajeDCA_Med").text("");
        $.download('imprimirListaConsumosAtipicos.htm', 'filename=reporte&format=pdf&idProvincia=' + $("#txtIdProvinciaDCA_Med").val() + '&idDistrito=' + $("#txtIdDistritoDCA_Med").val() + '&idSector=' + $("#txtIdSectorDCA_Med").val() + '&anio=' + $("#txtAnioDCA_Med").val() + '&mes=' + $("#txtMesDCA_Med").val() + '&idCiclo=' + $("#txtIdCicloDCA_Med").val(), 'btnDescargarListaAtipicos_PDFDCA_Med', 'mensajeDCA_Med');
    });
    $("#btnDescargarListaAtipicos_XLSDCA_Med").click(function () {
        $.download('imprimirListaConsumosAtipicos.htm', 'filename=reporte&format=xls&idProvincia=' + $("#txtIdProvinciaDCA_Med").val() + '&idDistrito=' + $("#txtIdDistritoDCA_Med").val() + '&idSector=' + $("#txtIdSectorDCA_Med").val() + '&anio=' + $("#txtAnioDCA_Med").val() + '&mes=' + $("#txtMesDCA_Med").val() + '&idCiclo=' + $("#txtIdCicloDCA_Med").val(), 'btnDescargarListaAtipicos_XLSDCA_Med', 'mensajeDCA_Med');
    });
    $("#btnGenerarListaAtipicosDCA_Med").click(function () {
        $("#dialog-ConfirmaGenerarListaAtipicasDCA_Med").dialog("open");
    });

}

function generarListaAtipicasDCA_Med() {
    var data = new Object();
    data.anio = $("#txtAnioDCA_Med").val();
    data.mes = $("#txtMesDCA_Med").val();
    data.idProvincia = $("#txtIdProvinciaDCA_Med").val();
    data.idDistrito = $("#txtIdDistritoDCA_Med").val();
    data.idSector = $("#txtIdSectorDCA_Med").val();
    data.idCiclo = $("#txtIdCicloDCA_Med").val();
    ajaxGeneral("generarListaAtipicosPorCicloSector.htm", data, function () {
        $("#mensajeDCA_Med").html("<span class='lbinfo'>GENERANDO LISTA DE LECTURAS AT\xCDPICAS. ESPERE POR FAVOR...</span>");
        $("#btn_BuscarDCA_Med").button("option", "disabled", true);
        $("#btnGenerarListaAtipicosDCA_Med").button("option", "disabled", true);
        $("#btnDescargarListaAtipicos_PDFDCA_Med").button("option", "disabled", true);
        $("#btnDescargarListaAtipicos_XLSDCA_Med").button("option", "disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            $("#mensajeDCA_Med").html("<span class='lbFracaso'>" + msg + "</span>");
            $("#btn_BuscarDCA_Med").button("option", "disabled", false);
            $("#btnDescargarListaAtipicos_PDFDCA_Med").button("option", "disabled", false);
            $("#btnDescargarListaAtipicos_XLSDCA_Med").button("option", "disabled", false);
        }, function (msg) {
            $("#mensajeDCA_Med").html(msg);
            $("#btn_BuscarDCA_Med").button("option", "disabled", false);
            $("#btnGenerarListaAtipicosDCA_Med").button("option", "disabled", false);
            $("#btnDescargarListaAtipicos_PDFDCA_Med").button("option", "disabled", true);
            $("#btnDescargarListaAtipicos_XLSDCA_Med").button("option", "disabled", true);
            gotoHead();
        }, function (msg) {
            $("#mensajeDCA_Med").html(msg);
            //gotoHead()
        });
    }, function () {}, function () {});
}

function bloquearParametrosCriticaDCA_Med(boo) {
    $("#txtIdProvinciaDCA_Med").attr("disabled", boo);
    $("#txtIdDistritoDCA_Med").attr("disabled", boo);
    $("#txtIdSectorDCA_Med").attr("disabled", boo);
    $("#txtIdCicloDCA_Med").attr("disabled", boo);
    $("#txtDescProvinciaDCA_Med").attr("disabled", boo);
    $("#txtDescDistritoDCA_Med").attr("disabled", boo);
    $("#txtDescSectorDCA_Med").attr("disabled", boo);
    $("#txtDescCicloDCA_Med").attr("disabled", boo);
    if (boo == false) {
        $("#txtIdProvinciaDCA_Med").val('');
        $("#txtDescProvinciaDCA_Med").val('');
        $("#txtIdDistritoDCA_Med").val('');
        $("#txtDescDistritoDCA_Med").val('');
        $("#txtIdSectorDCA_Med").val('');
        $("#txtDescSectorDCA_Med").val('');
        $("#txtIdCicloDCA_Med").val('');
        $("#txtDescCicloDCA_Med").val('');
        carga_Prov_Dist_Sec_BuscaDCA_Med();
    }
}

function carga_Prov_Dist_Sec_BuscaDCA_Med() {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: generalListaProvincias,
        usuarioProvincia: generalUsuarioProvincia,
        usuarioDistrito: generalUsuarioDistrito,
        idCompProvincia: "#txtIdProvinciaDCA_Med",
        descCompProvincia: "#txtDescProvinciaDCA_Med",
        idCompDistrito: "#txtIdDistritoDCA_Med",
        descCompDistrito: "#txtDescDistritoDCA_Med",
        idCompSiguiente: "#txtIdCicloDCA_Med",
        funcionDistrito: funcionDistritoAutoCompMed_DCA
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionDistritoAutoCompMed_DCA(idProvincia) {
    return function (idDistrito) {
        obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorDCA_Med", "#txtDescSectorDCA_Med", "#btn_BuscarDCA_Med", null, false, false);
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloDCA_Med", "#txtDescCicloDCA_Med", "#txtIdSectorDCA_Med", null, false, false);
    };
}

function verificarDeterminacionConsumosAtipicosDCA_Med() {
    var exito = false;
    var data = {
        mes: $("#txtMesDCA_Med").val(),
        anio: $("#txtAnioDCA_Med").val(),
        idProvincia: $("#txtIdProvinciaDCA_Med").val(),
        idDistrito: $("#txtIdDistritoDCA_Med").val(),
        idCiclo: $("#txtIdCicloDCA_Med").val(),
        idSector: $("#txtIdSectorDCA_Med").val()
    };
    ajaxGeneral("buscarRutasDeterminarConsumoAtipico.htm", data, function () {
        $("#btn_BuscarDCA_Med").button('option', 'disabled', true);
        $("#chk_ImpedimentosDCA_Med").attr('checked', false);
        $("#btnDescargarListaAtipicos_PDFDCA_Med").button("option", "disabled", true);
        $("#btnDescargarListaAtipicos_XLSDCA_Med").button("option", "disabled", true);
        setMensaje("#mensajeDCA_Med", "VERIFICANDO QUE SE HAYAN LEVANTADO TODAS LAS CR\xCDTICAS, ESPERE POR FAVOR...", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, datar) {
            exito = true;
            bloquearParametrosCriticaDCA_Med(true);
            $("#mensajeDCA_Med").html(msg);
        }, function (msg, data) {
            if (data === 'imprimir') {
                $("#btnDescargarListaAtipicos_PDFDCA_Med").button("option", "disabled", false);
                $("#btnDescargarListaAtipicos_XLSDCA_Med").button("option", "disabled", false);
            }
            $("#btn_BuscarDCA_Med").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>VERIFICAR</span>");
            $("#mensajeDCA_Med").html(msg);
        }, function (msg) {
            $("#btn_BuscarDCA_Med").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>VERIFICAR</span>");
            $("#mensajeDCA_Med").html(msg);
        });
    }, null, function () {
        reiniciaBusquedaMDCA_Med = exito;
        $("#btn_BuscarDCA_Med").button('option', 'disabled', false);
        adcoui("#btnGenerarListaAtipicosDCA_Med", exito);
    });
}

