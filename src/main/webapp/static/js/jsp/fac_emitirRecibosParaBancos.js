function inicializar_fac_emitirRecibosParaBancos(listaProvincias, usuarioProvincia, usuarioDistrito, objPeriodo) {
    crearComponentesERBancos_Fac(objPeriodo);
    asignarEventosERBancos_Fac(listaProvincias, usuarioProvincia, usuarioDistrito);
}

function crearComponentesERBancos_Fac(objPeriodo) {
    crearPeriodo("#txtMesERBancos_Fac", "#txtHPeriodoERBancos_Fac", "#txtAnioERBancos_Fac", "#txtHPeriodoERBancos_Fac", objPeriodo, "#txtIdProvinciaERBancos_Fac");
    $("#btnEmitirRecibosERBancos_Fac").button();
    $("#btnSuminSinSecRepartoERBancos_Fac").button();
    estilizaBoton("#btnEmitirRecibosERBancos_Fac", BTN.DESCARGAR_ARCHIVO);
    estilizaBoton("#btnSuminSinSecRepartoERBancos_Fac", BTN.BUSCAR);
    $("#btnSuminSinSecRepartoERBancos_Fac").hide();
    crearDialogMensajeConfirmacion("#dialog-ConfirmaEmitirRecibosERBancos_Fac", null,
            function() {
                generarReporteERBancos_Fac();
                $("#dialog-ConfirmaEmitirRecibosERBancos_Fac").dialog("close");
            },
            null, "&#191; Seguro que desea Emitir REcibos ?");
    $("#btnEmitirRecibosERBancos_Fac").click(function() {
        verificarDatosERBancos_Fac();
    });
    $("#btnSuminSinSecRepartoERBancos_Fac").click(function() {
        obtenerSuminSinSecRepartoERBancos_Fac();
    });
    $("#dialog-SuministroSinSecuenciaRepartoERBancos_Fac").dialog("destroy");
    $("#dialog-SuministroSinSecuenciaRepartoERBancos_Fac").dialog({
        autoOpen: false,
        height: 300,
        width: 700,
        modal: true,
        resizable: false,
        buttons: {
            Cancelar: function() {
                $(this).dialog("close");
            }
        }
    });
}
function obtenerSuminSinSecRepartoERBancos_Fac() {
    var prueba = [
        {
            id: "#txtIdProvinciaERBancos_Fac",
            descripcion: "PROVINCIA"
        },
        {
            id: "#txtIdDistritoERBancos_Fac",
            descripcion: "DISTRITO"
        },
        {
            id: "#txtIdCicloERBancos_Fac",
            descripcion: "CICLO"
        }
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeReporteERBancos_Fac").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        $("#txtIdDistritoERBancos_Fac").focus();
    } else {
        traerSuministrosSinSecuenciaRepartoERBancos_Fac();
    }
}
function asignarEventosERBancos_Fac(listaProvincias, usuarioProvincia, usuarioDistrito) {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaERBancos_Fac",
        descCompProvincia: "#txtDescProvinciaERBancos_Fac",
        idCompDistrito: "#txtIdDistritoERBancos_Fac",
        descCompDistrito: "#txtDescDistritoERBancos_Fac",
        idCompSiguiente: "#txtIdCicloERBancos_Fac",
        funcionDistrito: funcionAutoCompDistritoERBancos_Fac

    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}


function funcionAutoCompDistritoERBancos_Fac(idProvincia) {
    return  function(idDistrito) {
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloERBancos_Fac", "#txtDescCicloERBancos_Fac", "#btnEmitirRecibosERBancos_Fac", null, false);
    }
}

function verificarDatosERBancos_Fac() {
    $("#mensajeReporteERBancos_Fac").html("");
    var compRegUniFam = [
        {
            id: "#txtMesERBancos_Fac",
            descripcion: "MES"
        }, {
            id: "#txtAnioERBancos_Fac",
            descripcion: "A&Ntilde;O"
        },
        {
            id: "#txtIdProvinciaERBancos_Fac",
            descripcion: "PROVINCIA"
        }, {
            id: "#txtIdDistritoERBancos_Fac",
            descripcion: "DISTRITO"
        },
        {
            id: "#txtIdCicloERBancos_Fac",
            descripcion: "CICLO"
        }
    ];
    var mensaje = evaluarCamposVacios(compRegUniFam);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeReporteERBancos_Fac").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    }
    else {
        $("#mensajeReporteERBancos_Fac").html("");
        $("#dialog-ConfirmaEmitirRecibosERBancos_Fac").dialog("open");
    }
}

function generarReporteERBancos_Fac() {
    $("#mensajeReporteERBancos_Fac").text("");
    $("#btnEmitirRecibosERBancos_Fac").button("option", "disabled", true);
    var midatita = {
        idProvincia: $("#txtIdProvinciaERBancos_Fac").val(),
        idDistrito: $("#txtIdDistritoERBancos_Fac").val(),
        idCiclo: $("#txtIdCicloERBancos_Fac").val(),
        mes: $("#txtMesERBancos_Fac").val(),
        anio: $("#txtAnioERBancos_Fac").val()
    };
    var param = $.param(midatita);
    ajaxGeneral("buscarEstadoDistritoPeriodo.htm", midatita, function() {
        $("#btnSuminSinSecRepartoERBancos_Fac").hide();
    }, function(datar) {
        ejecutarSuccessDefault(datar, function(msg, miData) {
            ajaxGeneral("obtenerCantidadSuministros_SinSecuenciaReparto.htm", midatita, function() {
            },
                    function(datare) {
                        ejecutarSuccessDefault(datare, function(msg1, data1) {
                            $.download('emitirRecibosBancos.htm', 'filename=reporte&format=tar&' + param, "btnEmitirRecibosERBancos_Fac", "mensajeReporteERBancos_Fac",
                                    "GENERANDO RECIBOS...", "RECIBOS GENERADOS CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR RECIBOS");
                        }, function(msg1) {
                            $("#mensajeReporteERBancos_Fac").html(msg1);
                            $("#btnEmitirRecibosERBancos_Fac").button("option", "disabled", false);
                            $("#btnSuminSinSecRepartoERBancos_Fac").show();
                        }, function(msg1) {
                            $("#mensajeReporteERBancos_Fac").html(msg1);
                            $("#btnEmitirRecibosERBancos_Fac").button("option", "disabled", false);
                        });
                    }, function() {
            }, function() {
            });
        }, function(msg) {
            $("#mensajeReporteERBancos_Fac").html(msg);
            $("#btnEmitirRecibosERBancos_Fac").button("option", "disabled", false);
        }, function(msg) {
            $("#mensajeReporteERBancos_Fac").html(msg);
            $("#btnEmitirRecibosERBancos_Fac").button("option", "disabled", false);
        });
    }, function() {
    }, function() {
    });


}
function traerSuministrosSinSecuenciaRepartoERBancos_Fac() {
    var data = new Object();
    data.idProvincia = $("#txtIdProvinciaERBancos_Fac").val();
    data.idDistrito = $("#txtIdDistritoERBancos_Fac").val();
    data.idCiclo = $("#txtIdCicloERBancos_Fac").val();
    ajaxGeneral("buscarSuministros_SinSecuenciaReparto.htm", data, function() {
        $("#btnSuminSinSecRepartoERBancos_Fac").button("option", "disabled", true);
        $("#mensajeReporteERBancos_Fac").html("<span class='lbinfo'>OBTENIENDO SUMINISTROS SIN SECUENCIA DE REPARTO...</span>");
    }, function(datar) {
        ejecutarSuccessDefault(datar, function(msg, data) {
            var datat = JSON.parse(data);
            llenaTablaSuministrosSinSecuenciaRepartoERBancos_Fac(datat);
            $("#dialog-SuministroSinSecuenciaRepartoERBancos_Fac").dialog("open");
            $("#mensajeReporteERBancos_Fac").html(msg);
            $("#btnSuminSinSecRepartoERBancos_Fac").button("option", "disabled", false);
        }, function(msg) {
            $("#mensajeReporteERBancos_Fac").html(msg);
        }, function(msg) {
            $("#mensajeReporteERBancos_Fac").html(msg);
        });
    }, function() {
    }, function() {
    });
}
function llenaTablaSuministrosSinSecuenciaRepartoERBancos_Fac(datar) {
    var lastSel1;
    $("#id_Tabla_SuministrosSinSecuenciaRepartoERBancos_Fac").html("<br><br><table  width='80%' align='center' id='list_Tabla_SuministrosSinSecRepartoERBancos_Fac'></table><div id='plist_Tabla_SuministrosSinSecRepartoERBancos_Fac'></div>");
    jQuery("#list_Tabla_SuministrosSinSecRepartoERBancos_Fac").jqGrid({
        data: datar,
        datatype: "local",
        height: "auto",
        url: "clientArray1",
        width: '650',
        rowNum: 10,
        rowList: [10, 15],
        colNames: ['Suministro', 'Cod. Catastral', 'Direccion'],
        cellsubmit: 'clientArray1',
        editurl: 'clientArray1',
        colModel: [
            {
                name: 'num_inscripcion',
                index: 'num_inscripcion',
                width: 15,
                sorttype: "int",
                align: 'center',
                search: false

            },
            {
                name: 'cod_catastral',
                index: 'cod_catastral',
                width: 20,
                align: 'center',
                key: true,
                search: true
            },
            {
                name: 'direccion',
                index: 'direccion',
                width: 60,
                align: 'center',
                search: true
            }
        ],
        pager: "#plist_Tabla_SuministrosSinSecRepartoERBancos_Fac",
        viewrecords: true,
        sortname: 'num_inscripcion',
        caption: "Tabla Suministros Asociados a una Ruta"
    });
    $("#list_Tabla_SuministrosSinSecRepartoERBancos_Fac").jqGrid('filterToolbar', {
        stringResult: true,
        searchOnEnter: true,
        defaultSearch: 'cn'
    });
    $("#list_Tabla_SuministrosSinSecRepartoERBancos_Fac")[0].triggerToolbar();
    $.addBtnImprimir("#list_Tabla_SuministrosSinSecRepartoERBancos_Fac");
}