
var nuevoOTMOD = false;
var idTablaOTMOD = 0;
function inicia_sis_mantenimientoTablas(area) {
    cargarTablaTipoMT_Sis("#listMT_Sis", "#plistMT_Sis", area);
}

function cargarTablaTipoMT_Sis(tabla, pie, area) {
    var c = ['ID', 'ID', 'DESCRIPCI&Oacute;N', 'CAMPO'];
    var cm = [{
            name: 'id',
            index: 'id',
            width: 2,
            align: 'center',
            hidden: true,
            search: false
        }, {
            name: 'acc',
            index: 'acc',
            width: 2,
            align: 'center',
            search: false
        }, {
            name: 'desc',
            index: 'desc',
            width: 10,
            align: 'center',
            search: true
        }, {
            name: 'descCampo',
            index: 'descCampo',
            width: 10,
            align: 'center',
            search: true
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 650,
        caption: 'Mantenimiento Tablas de ' + area,
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [10, 15, 20],
        viewrecords: true,
        viewGrid: true,
        pager: pie
    });
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla);
    $.addFuncBuscar(tabla);
}

function cargarDetalleTablaTipoMT_Sis(idTabla, descTabla) {
    cargaDinamicoComercial($("#idFlujoMT_Sis").val(), "cargarDetalleTablaTipo", $("#div_Det_Tabla"), {
        idTabla: idTabla,
        descTabla: descTabla
    });
}

function inicia_sis_mantenimientoListaDetalle(tituloTabla) {
    $("#btnNuevoMLD_Sis").button();
    $("#btnCancelarMLD_Sis").button();
    estilizaBoton("#btnNuevoMLD_Sis", BTN.NUEVO);
    estilizaBoton("#btnCancelarMLD_Sis", BTN.ATRAS_REGRESAR);
    $("#btnNuevoMLD_Sis").click(function () {
        registrarDetalleMLD_Sis();
    });
    $("#btnCancelarMLD_Sis").click(function () {
        cancelarDetalleMLD_Sis();
    });
    cargarTablaDetalleMLD_Sis("#listMLD_Sis", "#plistMLD_Sis", tituloTabla);
}

function cargarTablaDetalleMLD_Sis(tabla, pie, tituloTabla) {
    var c = ['Id', 'Id', 'Descripci\u00F3n', 'Tabla', 'Abreviatura'];
    var cm = [{
            name: 'id',
            index: 'id',
            width: 2,
            align: 'center',
            hidden: true,
            search: false
        }, {
            name: 'acc',
            index: 'acc',
            width: 2,
            align: 'center',
            search: false
        }, {
            name: 'descCampo',
            index: 'descCampo',
            width: 10,
            align: 'center',
            search: true
        }, {
            name: 'idTabla',
            index: 'idTabla',
            width: 10,
            align: 'center',
            search: false
        }, {
            name: 'abrev',
            index: 'abrev',
            width: 5,
            align: 'center',
            search: false
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 650,
        caption: 'Mantenimiento Detalle de ' + tituloTabla,
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [10, 15, 20],
        viewrecords: true,
        viewGrid: true,
        pager: pie
    });
    $(tabla).trigger('reloadGrid');
    $(tabla).setGridParam({
        ignoreCase: true
    });
    $(tabla).jqGrid('filterToolbar', {
        stringResult: true,
        searchOnEnter: true,
        defaultSearch: 'cn'
    });
    $.addBtnImprimir(tabla);
}

function actualizarDetalleMLD_Sis(id_obj) {
    cargaDinamicoComercial($("#idFlujoMLD_Sis").val(), "actualizarDetalleTablaTipo", $("#div_Det_Tabla"), {
        idObjeto: id_obj
    });
}
function registrarDetalleMLD_Sis() {
    cargaDinamicoComercial($("#idFlujoMLD_Sis").val(), "registrarDetalleTablaTipo", $("#div_Det_Tabla"), {});
}
function cancelarDetalleMLD_Sis() {
    cargaDinamicoComercial($("#idFlujoMLD_Sis").val(), "regresar", $("#div_Det_Tabla"), {});
}

function inicia_sis_mantenimientoObjetoDetalle(nuevo, idTabla) {
    $("#btnGuardarMOD_Sis").button();
    $("#btnEliminarMOD_Sis").button();
    $("#btnCancelarMOD_Sis").button();

    estilizaBoton("#btnGuardarMOD_Sis", BTN.GUARDAR);
    estilizaBoton("#btnEliminarMOD_Sis", BTN.ELIMINAR);
    estilizaBoton("#btnCancelarMOD_Sis", BTN.ATRAS_REGRESAR);

    saltoSiguiente("#txtIdMOD_Sis", "#txtDescMOD_Sis");
    cambiarComillaSimple("#txtDescMOD_Sis");
    saltoSiguiente("#txtDescMOD_Sis", "#txtAbrevMOD_Sis");
    cambiarComillaSimple("#txtAbrevMOD_Sis");
    saltoSiguiente("#txtAbrevMOD_Sis", "#btnGuardarMOD_Sis");

    limitarCajaTexto("#txtDescMOD_Sis", 100);
    nuevoOTMOD = nuevo;
    idTablaOTMOD = idTabla;
    if (idTablaOTMOD == 101) {
        $("#txtDescMOD_Sis").removeClass("textUpper");
    } else {
        $("#txtDescMOD_Sis").addClass("textUpper");
    }

    crearDialogMensajeConfirmacion("#dialog-eliminarMOD_Sis", null,
            function () {
                eliminarOTMOD_Sis();
                $("#dialog-eliminarMOD_Sis").dialog("close");
            },
            null, "\u00BF Seguro que desea eliminar el detalle del objeto ?");

    crearDialogMensajeConfirmacion("#dialog-guardarMOD_Sis", null,
            function () {
                guardarOTMOD_Sis();
            },
            null, "\u00BF Seguro que desea guardar el detalle del objeto ?");

    $("#btnCancelarMOD_Sis").click(function () {
        regresarMOD_Sis();
    });
    if (nuevo === true) {
        adcoui("#btnEliminarMOD_Sis", false);
        $("#btnEliminarMOD_Sis").unbind();
    } else {
        $("#btnEliminarMOD_Sis").click(function () {
            if ($("#txtIdObj").val() != '') {
                $("#dialog-eliminarMOD_Sis").dialog("open");
            } else {
                setMensaje("#mensajeMOD_Sis", "CAMPO FALTANTE : ID", 3);
            }
        });
    }
    $("#btnGuardarMOD_Sis").click(function () {
        var prueba = [
            {
                id: "#txtIdMOD_Sis",
                descripcion: "ID"
            },
            {
                id: "#txtDescMOD_Sis",
                descripcion: "VALOR"
            }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if ($.trim(mensaje).length != 0) {
            setMensaje("#mensajeMOD_Sis", "CAMPOS FALTANTES: " + mensaje, 3);
        }
        else {
            $("#dialog-guardarMOD_Sis").dialog("open");
        }
    });

    if (nuevo === true) {
        $("#txtIdMOD_Sis").focusEnd();
        $("#tituloMOD_SIS").html("Nuevo detalle de tabla tipo");
    } else {
        $("#txtDescMOD_Sis").focusEnd();
    }
}

function regresarMOD_Sis() {
    cargaDinamicoComercial($("#idFlujoMOD_Sis").val(), "regresar", $("#div_Det_Tabla"), {});
}

function guardarOTMOD_Sis() {
    var data = new Object();
    data.idTabla = idTablaOTMOD;
    data.nuevo = nuevoOTMOD;
    data.idObjetoTipo = $("#txtIdMOD_Sis").val();
    data.descripcion = idTablaOTMOD == 101 ? $("#txtDescMOD_Sis").val() : $("#txtDescMOD_Sis").val().toUpperCase();
    data.abreviatura = $("#txtAbrevMOD_Sis").val();
    var exito = false;
    ajaxGeneral("guardarObjetoTipo.htm", data,
            function () {
                adcoui("#btnGuardarMOD_Sis", false);
                adcoui("#btnEliminarMOD_Sis", false);
                adcoui("#btnCancelarMOD_Sis", false);
                setMensaje("#mensajeMOD_Sis", "GUARDANDO...", 1);
            }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            exito = true;
            setMensaje("#mensajeMOD_Sis", mensaje + " REDIRECCIONANDO...", 2);
            setTimeout(function () {
                regresarMOD_Sis();
            }, T_NORMAL);
        }, function (mensaje) {
            setMensaje("#mensajeMOD_Sis", mensaje, 0);
        }, function (mensaje) {
            setMensaje("#mensajeMOD_Sis", mensaje, 0);
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeMOD_Sis", errorThrow, 0);
    }, function () {
        adcoui("#btnCancelarMOD_Sis", !exito);
        adcoui("#btnGuardarMOD_Sis", !exito);
        adcoui("#btnEliminarMOD_Sis", !nuevoOTMOD && !exito);
    }
    );
}

function eliminarOTMOD_Sis() {
    var data = new Object();
    data.idTablaTipo = idTablaOTMOD;
    data.idObjetoTipo = $("#txtIdMOD_Sis").val();
    var exito = false;
    ajaxGeneral("eliminarObjetoTipo.htm", data, function () {
        adcoui("#btnGuardarMOD_Sis", false);
        adcoui("#btnEliminarMOD_Sis", false);
        adcoui("#btnCancelarMOD_Sis", false);
        setMensaje("#mensajeMOD_Sis", "ELIMINANDO...", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            exito = true;
            setMensaje("#mensajeMOD_Sis", mensaje + " REDIRECCIONANDO...", 2);
            setTimeout(function () {
                regresarMOD_Sis();
            }, T_NORMAL);
        }, function (mensaje) {
            setMensaje("#mensajeMOD_Sis", mensaje, 0);
        }, function (mensaje) {
            setMensaje("#mensajeMOD_Sis", mensaje, 0);
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeMOD_Sis", errorThrow, 0);
    }, function () {
        adcoui("#btnCancelarMOD_Sis", !exito);
        adcoui("#btnGuardarMOD_Sis", !exito);
        adcoui("#btnEliminarMOD_Sis", !exito);
    });
}