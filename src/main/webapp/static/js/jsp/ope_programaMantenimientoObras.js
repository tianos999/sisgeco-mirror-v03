var flag_mantener_busqueda_PMYO_OPE = false, id_provinciaPMYO_OPE = -1, id_distritoPMYO_OPE = -1, desc_provinciaPMYO_OPE = "", desc_distritoPMYO_OPE = "", id_tipo_programaPMYO_OPE = 0, id_estado_programaPMYO_OPE = 0;
function inicializar_OPE_programaMantenimientoObras() {
    crearComponentesPMYO_OPE();
    asignarEventosPMYO_OPE();
}

function crearComponentesPMYO_OPE() {
    $("#btnMostrarPMYO_OPE").button();
    $("#btnNuevoPMYO_OPE").button();
    estilizaBoton("#btnMostrarPMYO_OPE", BTN.BUSCAR);
    estilizaBoton("#btnNuevoPMYO_OPE", BTN.NUEVO);
    cargaDataAutoComp(datosPMYO_OPE.listaProvincias, "#txtIdProvinciaPMYO_OPE", "#txtDescProvinciaPMYO_OPE", "#txtIdDistritoPMYO_OPE",
            function (idProvincia) {
                obtenerDistritos(idProvincia, datosPMYO_OPE.usuarioDistrito, "#txtIdDistritoPMYO_OPE", "#txtDescDistritoPMYO_OPE", "#btnMostrarPMYO_OPE");
            });
    var dataAutoSeleccionaProvinciaDistritoPMYO_OPE = {
        usuarioProvincia: datosPMYO_OPE.usuarioProvincia,
        usuarioDistrito: datosPMYO_OPE.usuarioDistrito,
        usuarioZonal: datosPMYO_OPE.usuarioZonal,
        idCompProvincia: "#txtIdProvinciaPMYO_OPE",
        descCompProvincia: "#txtDescProvinciaPMYO_OPE",
        idCompDistrito: "#txtIdDistritoPMYO_OPE",
        descCompDistrito: "#txtDescDistritoPMYO_OPE",
        idCompSiguiente: "#btnMostrarPMYO_OPE"
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistritoPMYO_OPE);
    crearTablaPMYO_OPE();
}

function asignarEventosPMYO_OPE() {
    $("#btnMostrarPMYO_OPE").click(function () {
        verificarCamposBuscarPMYO_OPE();
    });
    $("#btnNuevoPMYO_OPE").click(function () {
        cargarPMYODetalles_OPE();
    });
    mdch("#rbtRadioAmbosMantenimientoObrasPMYO_OPE", true);
    mdch("#rbtRadioAmbosEnProcesoConcluidoPMYO_OPE", true);
}
function obtenerValorSeleccionadoTipoProgramaPMYO_OPE() {
    var valor = 0;//para ambos
    if (valch("#rbtRadioMantenimientoPMYO_OPE")) {
        valor = 1;
    } else if (valch("#rbtRadioObrasPMYO_OPE")) {
        valor = 2;
    }
    return valor;
}
function obtenerValorSeleccionadoEstadoSituacionalProgramaPMYO_OPE() {
    var valor = 0;//para ambos
    if (valch("#rbtRadioEnProcesoPMYO_OPE")) {
        valor = 1;
    } else if (valch("#rbtRadioConcluidoPMYO_OPE")) {
        valor = 2;
    }
    return valor;
}
function verificarCamposBuscarPMYO_OPE() {
    var prueba = [
        {
            id: "#txtIdProvinciaPMYO_OPE",
            descripcion: "PROVINCIA"
        },
        {
            id: "#txtIdDistritoPMYO_OPE",
            descripcion: "DISTRITO"
        }
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if ($.trim(mensaje).length !== 0) {
        setMensaje("#divMensajePMYO_OPE", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
    } else {
        var idProvincia = $("#txtIdProvinciaPMYO_OPE").val();
        var idDistrito = $("#txtIdDistritoPMYO_OPE").val();
        obtenerProgramasMantenimientoObrasPMYO_OPE(idProvincia, idDistrito, obtenerValorSeleccionadoTipoProgramaPMYO_OPE(), obtenerValorSeleccionadoEstadoSituacionalProgramaPMYO_OPE());
    }
}

function crearTablaPMYO_OPE() {
    $("#tablaPMYO_OPE").jqGrid({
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
        pager: "#pTablaPMYO_OPE",
        viewrecords: true,
        sortname: 'idPrograma',
        caption: "PROGRAMA DE MANTENIMIENTO Y OBRAS DE EPS SEDACUSCO S.A."
    });
    $.addBtnImprimir("#tablaPMYO_OPE");
    $.addFuncBuscar("#tablaPMYO_OPE");
}
var datosss1;
var datosss2;
function obtenerProgramasMantenimientoObrasPMYO_OPE(idProvincia, idDistrito, tipoPrograma, estadoPrograma) {
    id_provinciaPMYO_OPE = idProvincia;
    id_distritoPMYO_OPE = idDistrito;
    desc_provinciaPMYO_OPE = $("#txtDescProvinciaPMYO_OPE").val();
    desc_distritoPMYO_OPE = $("#txtDescDistritoPMYO_OPE").val();
    id_tipo_programaPMYO_OPE = tipoPrograma;
    id_estado_programaPMYO_OPE = estadoPrograma;
    ajaxGeneral("obtenerProgramasDeMantenimientoyObrasByProvinciaDistritoTipoEstado.htm",
            {
                idProvincia: idProvincia,
                idDistrito: idDistrito,
                tipoPrograma: tipoPrograma,
                estadoPrograma: estadoPrograma
            }, function () {
        $("#btnMostrarPMYO_OPE").blur();
        setMensaje("#divMensajePMYO_OPE", "BUSCANDO...", MSG.INFO);
        adcoui("#btnMostrarPMYO_OPE", false);
        adcoui("#btnNuevoPMYO_OPE", false);
        $("#tablaPMYO_OPE").clearGridData();
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            //var datajson = JSON.parse(decodificaHtml(data));
            datosss1 = data.slice(0);
            var datos = JSON.parse(data);
            datosss2 = datos.slice(0);
            setMensaje("#divMensajePMYO_OPE", msg, MSG.INFO2);
            adcoui("#btnNuevoPMYO_OPE", true);
            llenarTablaPMYO_OPE(datos);
        }, function (msg) {
            setMensaje("#divMensajePMYO_OPE", msg, MSG.FRACASO);
            $("#tablaPMYO_OPE").clearGridData();
        }, function (msg) {
            setMensaje("#divMensajePMYO_OPE", msg, MSG.EXCEPTION);
            $("#tablaPMYO_OPE").clearGridData();
        });
    }, function () {
    }, function () {
        adcoui("#btnMostrarPMYO_OPE", true);
        adcoui("#btnNuevoPMYO_OPE", true);
    });
}

function llenarTablaPMYO_OPE(data) {
    for (var i in data) {
        data[i].idCorrPrograma = "<input type=\u0027button\u0027 id=\u0027btnIdCorrProgramaPMYO_OPE" + i + "\u0027 class=\u0027btnTr\u0027 "
                + "onclick=\u0027mostrarDetalleProgramaSeleccionadoPMYO_OPE(" + data[i].idCorrPrograma + ")\u0027 "
                + "value=\u0027" + data[i].idCorrPrograma + "\u0027>";
    }
    $("#tablaPMYO_OPE").jqGrid('setGridParam', {
        data: data
    });
    $("#tablaPMYO_OPE").trigger('reloadGrid');
}

function after_ready_OPE_programaMantenimientoObras() {
    
    if (desc_distritoPMYO_OPE != "" && flag_mantener_busqueda_PMYO_OPE) {
        $("#txtIdProvinciaPMYO_OPE").val(id_provinciaPMYO_OPE);
        $("#txtDescProvinciaPMYO_OPE").val(desc_provinciaPMYO_OPE);
        $("#txtIdDistritoPMYO_OPE").val(id_distritoPMYO_OPE);
        $("#txtDescDistritoPMYO_OPE").val(desc_distritoPMYO_OPE);
        obtenerProgramasMantenimientoObrasPMYO_OPE(id_provinciaPMYO_OPE, id_distritoPMYO_OPE, id_tipo_programaPMYO_OPE, id_estado_programaPMYO_OPE);
        switch (id_tipo_programaPMYO_OPE) {
            case 0:
                mdch("#rbtRadioAmbosMantenimientoObrasPMYO_OPE", true);
                break;
            case 1:
                mdch("#rbtRadioMantenimientoPMYO_OPE", true);
                break;
            case 2:
                mdch("#rbtRadioObrasPMYO_OPE", true);
                break;
        }
        switch (id_estado_programaPMYO_OPE) {
            case 0:
                mdch("#rbtRadioAmbosEnProcesoConcluidoPMYO_OPE", true);
                break;
            case 1:
                mdch("#rbtRadioEnProcesoPMYO_OPE", true);
                break;
            case 2:
                mdch("#rbtRadioConcluidoPMYO_OPE", true);
                break;
        }


    }
    flag_mantener_busqueda_PMYO_OPE = false;

}

function cargarPMYODetalles_OPE() {
    var data = {
        idCorrPrograma: $("#txtHIdPMYO_OPE").val()
    };
    cargaDinamicoComercial($("#idFlujoPMYO_OPE").val(), "accionProgramaMantenimientoObrasDetalle", "#divProgramaMantenimientoObrasOPE", data);
}

function mostrarDetalleProgramaSeleccionadoPMYO_OPE(idCorrPrograma) {
    $("#txtHIdPMYO_OPE").val(idCorrPrograma);
    cargarPMYODetalles_OPE();
}
