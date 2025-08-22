var flag_mantener_busqueda_MPMYO_MAC = false, id_provinciaMPMYO_MAC = -1, id_distritoMPMYO_MAC = -1, desc_provinciaMPMYO_MAC = "", desc_distritoMPMYO_MAC = "", id_tipo_programaMPMYO_MAC = 0, id_estado_programaMPMYO_MAC = 0;
function inicializar_MAC_programaMantenimientoObras() {
    crearComponentesMPMYO_MAC();
    asignarEventosMPMYO_MAC();
}

function crearComponentesMPMYO_MAC() {
    $("#btnMostrarMPMYO_MAC").button();
    $("#btnNuevoMPMYO_MAC").button();
    estilizaBoton("#btnMostrarMPMYO_MAC", BTN.BUSCAR);
    estilizaBoton("#btnNuevoMPMYO_MAC", BTN.NUEVO);
    cargaDataAutoComp(datosMPMYO_MAC.listaProvincias, "#txtIdProvinciaMPMYO_MAC", "#txtDescProvinciaMPMYO_MAC", "#txtIdDistritoMPMYO_MAC",
            function (idProvincia) {
                obtenerDistritos(idProvincia, datosMPMYO_MAC.usuarioDistrito, "#txtIdDistritoMPMYO_MAC", "#txtDescDistritoMPMYO_MAC", "#btnMostrarMPMYO_MAC");
            });
    var dataAutoSeleccionaProvinciaDistritoMPMYO_MAC = {
        usuarioProvincia: datosMPMYO_MAC.usuarioProvincia,
        usuarioDistrito: datosMPMYO_MAC.usuarioDistrito,
        usuarioZonal: datosMPMYO_MAC.usuarioZonal,
        idCompProvincia: "#txtIdProvinciaMPMYO_MAC",
        descCompProvincia: "#txtDescProvinciaMPMYO_MAC",
        idCompDistrito: "#txtIdDistritoMPMYO_MAC",
        descCompDistrito: "#txtDescDistritoMPMYO_MAC",
        idCompSiguiente: "#btnMostrarMPMYO_MAC"
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistritoMPMYO_MAC);
    crearTablaMPMYO_MAC();
}

function asignarEventosMPMYO_MAC() {
    $("#btnMostrarMPMYO_MAC").click(function () {
        verificarCamposBuscarMPMYO_MAC();
    });
    $("#btnNuevoMPMYO_MAC").click(function () {
        cargarMPMYODetalles_MAC();
    });
    mdch("#rbtRadioAmbosMantenimientoObrasMPMYO_Mac", true);
    mdch("#rbtRadioAmbosEnProcesoConcluidoMPMYO_Mac", true);
}
function obtenerValorSeleccionadoTipoProgramaMPMYO_MAC() {
    var valor = 0;//para ambos
    if (valch("#rbtRadioMantenimientoMPMYO_Mac")) {
        valor = 1;
    } else if (valch("#rbtRadioObrasMPMYO_Mac")) {
        valor = 2;
    }
    return valor;
}
function obtenerValorSeleccionadoEstadoSituacionalProgramaMPMYO_MAC() {
    var valor = 0;//para ambos
    if (valch("#rbtRadioEnProcesoMPMYO_Mac")) {
        valor = 1;
    } else if (valch("#rbtRadioConcluidoMPMYO_Mac")) {
        valor = 2;
    }
    return valor;
}
function verificarCamposBuscarMPMYO_MAC() {
    var prueba = [
        {
            id: "#txtIdProvinciaMPMYO_MAC",
            descripcion: "PROVINCIA"
        },
        {
            id: "#txtIdDistritoMPMYO_MAC",
            descripcion: "DISTRITO"
        }
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if ($.trim(mensaje).length !== 0) {
        setMensaje("#divMensajeMPMYO_MAC", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
    } else {
        var idProvincia = $("#txtIdProvinciaMPMYO_MAC").val();
        var idDistrito = $("#txtIdDistritoMPMYO_MAC").val();
        obtenerProgramasMantenimientoObrasMPMYO_MAC(idProvincia, idDistrito, obtenerValorSeleccionadoTipoProgramaMPMYO_MAC(), obtenerValorSeleccionadoEstadoSituacionalProgramaMPMYO_MAC());
    }
}

function crearTablaMPMYO_MAC() {
    $("#tablaMPMYO_MAC").jqGrid({
        datatype: "local",
        height: 'auto',
        width: '700',
        rowNum: 15,
        rowList: [15],
        colNames: ['ID PROG.', 'NOMBRE O DESCRIPCI&Oacute;N', 'LOCALIZACI&Oacute;N', 'ESTADO', 'TIPO PROGRAMA'],
        colModel: [
            {
                name: 'idCorrPrograma',
                index: 'idCorrPrograma',
                width: 30,
                search: false,
                align: 'center'
            },
            {
                name: 'nombrePrograma',
                index: 'nombrePrograma',
                width: 200,
                align: 'left',
                search: true
            },
            {
                name: 'localizacion',
                index: 'localizacion',
                width: 270,
                align: 'left',
                search: true
            },
            {
                name: 'descEstado',
                index: 'descEstado',
                width: 100,
                align: 'center',
                search: true
            },
            {
                name: 'descTipo',
                index: 'descTipo',
                width: 100,
                align: 'center',
                search: true
            }
        ],
        pager: "#pTablaMPMYO_MAC",
        viewrecords: true,
        sortname: 'idPrograma',
        caption: "PROGRAMA DE MANTENIMIENTO Y OBRAS DE EPS SEDACUSCO S.A."
    });
    $.addBtnImprimir("#tablaMPMYO_MAC");
    $.addFuncBuscar("#tablaMPMYO_MAC");
}
var datosss1;
var datosss2;
function obtenerProgramasMantenimientoObrasMPMYO_MAC(idProvincia, idDistrito, tipoPrograma, estadoPrograma) {
    id_provinciaMPMYO_MAC = idProvincia;
    id_distritoMPMYO_MAC = idDistrito;
    desc_provinciaMPMYO_MAC = $("#txtDescProvinciaMPMYO_MAC").val();
    desc_distritoMPMYO_MAC = $("#txtDescDistritoMPMYO_MAC").val();
    id_tipo_programaMPMYO_MAC = tipoPrograma;
    id_estado_programaMPMYO_MAC = estadoPrograma;
    ajaxGeneral("obtenerProgramasDeMantenimientoyObrasByProvinciaDistritoTipoEstado.htm",
            {
                idProvincia: idProvincia,
                idDistrito: idDistrito,
                tipoPrograma: tipoPrograma,
                estadoPrograma: estadoPrograma
            }, function () {
        $("#btnMostrarMPMYO_MAC").blur();
        setMensaje("#divMensajeMPMYO_MAC", "BUSCANDO...", MSG.INFO);
        adcoui("#btnMostrarMPMYO_MAC", false);
        adcoui("#btnNuevoMPMYO_MAC", false);
        $("#tablaMPMYO_MAC").clearGridData();
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            //var datajson = JSON.parse(decodificaHtml(data));
            datosss1 = data.slice(0);
            var datos = JSON.parse(data);
            datosss2 = datos.slice(0);
            setMensaje("#divMensajeMPMYO_MAC", msg, MSG.INFO2);
            adcoui("#btnNuevoMPMYO_MAC", true);
            llenarTablaMPMYO_MAC(datos);
        }, function (msg) {
            setMensaje("#divMensajeMPMYO_MAC", msg, MSG.FRACASO);
            $("#tablaMPMYO_MAC").clearGridData();
        }, function (msg) {
            setMensaje("#divMensajeMPMYO_MAC", msg, MSG.EXCEPTION);
            $("#tablaMPMYO_MAC").clearGridData();
        });
    }, function () {
    }, function () {
        adcoui("#btnMostrarMPMYO_MAC", true);
        adcoui("#btnNuevoMPMYO_MAC", true);
    });
}

function llenarTablaMPMYO_MAC(data) {
    for (var i in data) {
        data[i].idCorrPrograma = "<input type=\u0027button\u0027 id=\u0027btnIdCorrProgramaMPMYO_MAC" + i + "\u0027 class=\u0027btnTr\u0027 "
                + "onclick=\u0027mostrarDetalleProgramaSeleccionadoMPMYO_MAC(" + data[i].idCorrPrograma + ")\u0027 "
                + "value=\u0027" + data[i].idCorrPrograma + "\u0027>";
    }
    $("#tablaMPMYO_MAC").jqGrid('setGridParam', {
        data: data
    });
    $("#tablaMPMYO_MAC").trigger('reloadGrid');
}

function after_ready_MAC_programaMantenimientoObras() {
    
    if (desc_distritoMPMYO_MAC != "" && flag_mantener_busqueda_MPMYO_MAC) {
        $("#txtIdProvinciaMPMYO_MAC").val(id_provinciaMPMYO_MAC);
        $("#txtDescProvinciaMPMYO_MAC").val(desc_provinciaMPMYO_MAC);
        $("#txtIdDistritoMPMYO_MAC").val(id_distritoMPMYO_MAC);
        $("#txtDescDistritoMPMYO_MAC").val(desc_distritoMPMYO_MAC);
        obtenerProgramasMantenimientoObrasMPMYO_MAC(id_provinciaMPMYO_MAC, id_distritoMPMYO_MAC, id_tipo_programaMPMYO_MAC, id_estado_programaMPMYO_MAC);
        switch (id_tipo_programaMPMYO_MAC) {
            case 0:
                mdch("#rbtRadioAmbosMantenimientoObrasMPMYO_Mac", true);
                break;
            case 1:
                mdch("#rbtRadioMantenimientoMPMYO_Mac", true);
                break;
            case 2:
                mdch("#rbtRadioObrasMPMYO_Mac", true);
                break;
        }
        switch (id_estado_programaMPMYO_MAC) {
            case 0:
                mdch("#rbtRadioAmbosEnProcesoConcluidoMPMYO_Mac", true);
                break;
            case 1:
                mdch("#rbtRadioEnProcesoMPMYO_Mac", true);
                break;
            case 2:
                mdch("#rbtRadioConcluidoMPMYO_Mac", true);
                break;
        }


    }
    flag_mantener_busqueda_MPMYO_MAC = false;

}

function cargarMPMYODetalles_MAC() {
    var data = {
        idCorrPrograma: $("#txtHIdMPMYO_MAC").val()
    };
    cargaDinamicoComercial($("#idFlujoMPMYO_MAC").val(), "accionProgramaMantenimientoObrasDetalle", "#divProgramaMantenimientoObrasMAC", data);
}

function mostrarDetalleProgramaSeleccionadoMPMYO_MAC(idCorrPrograma) {
    $("#txtHIdMPMYO_MAC").val(idCorrPrograma);
    cargarMPMYODetalles_MAC();
}
