
function inicializar_med_cargarAvanceLecturas(isSave, isProcesado, mensajeGuardado, mensajeArchivoProcesado) {
    $("#mensLecturasCAL_Med").hide();
    $("#btnCerrarCAL_Med").hide();
    $("#btnCargarCAL_Med").button();
    estilizaBoton("#btnCargarCAL_Med", BTN.SUBIR_ARCHIVO);
    $("#btnMostrarCodigosCAL_Med").button();
    estilizaBoton("#btnMostrarCodigosCAL_Med", BTN.BUSCAR);
    $("#btnCargarCAL_Med").click(function () {
        $("#mensArchiSaveCAL_Med").html("");
        $("#mensArchiProcesadoCAL_Med").html("");
        $("#mensLecturasCAL_Med").html("");
        $("#tablaInconsistenciasCAL_Med").clearGridData();
        $("#tablaFormatoCAL_Med").clearGridData();
        var prueba = [
            {
                id: "#archivoSubirFicheroAvanceLecturas",
                descripcion: "RUTA_ARCHIVO"
            }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        $("#mensArchiProcesadoCAL_Med").html("");
        $("#mensArchiSaveCAL_Med").html("");
        if ($.trim(mensaje).length != 0) {
            $("#mensajeInfoCAL_Med").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
            $("#archivoSubirFicheroAvanceLecturas").focus();

        } else {
            var nombreArchivo = $("#archivoSubirFicheroAvanceLecturas").val();
            var formatoArchivo = nombreArchivo.substring(nombreArchivo.lastIndexOf(".") + 1, nombreArchivo.length);
            if (formatoArchivo.toUpperCase() == "XLS") {
                $("#divDialogCAL_Med").dialog("destroy");
                $("#divDialogCAL_Med").remove();
                uploadFicheroAvanceLecturas();
            } else {
                $("#mensajeInfoCAL_Med").html("<span class='lbFracaso'> FORMATO DE ARCHIVO INCORRECTO</span>");
            }
        }
    });
    $("#btnMostrarCodigosCAL_Med").click(function () {
        crearTabNuevo('accionConsultarCodLect', 'C\xd3DIGOS DE LECTURA');
    });
    estilizaFileInput($("#archivoSubirFicheroAvanceLecturas"));
    verMensajeSaveProcesadoCargarAvanceLecturas(isSave, isProcesado, mensajeGuardado, mensajeArchivoProcesado);
}

function uploadFicheroAvanceLecturas() {
    $("#btnCargarCAL_Med").button("option", "disabled", true);
    var flujo = $("#flujoCAL_Med").val();
    setMensaje("#mensajeInfoCAL_Med", "PROCESANDO ARCHIVO...", 1);
    $.ajax_postup({
        url: flujo + "&_eventId=uploading",
        file_ele_ids: ['archivoSubirFicheroAvanceLecturas'],
        success: function (datar) {
            $("#divCAL_Med").html('');
            $("#divCAL_Med").html(datar);

        }
    });
}

function crearTablaInconsistenciaCAL_Med(data) {
    var tabla = "#tablaInconsistenciasCAL_Med";
    var pie = "#ptablaInconsistenciasCAL_Med";
    var c = ['Id Lectura', 'Num Inscripci&oacute;n', 'Error'];
    var cm = [{
            name: 'id',
            index: 'id',
            width: 2,
            key: true,
            align: 'center'
        }, {
            name: 'numInscripcion',
            index: 'numInscripcion',
            width: 2, sorttype: "int",
            align: 'center'
        }, {
            name: 'error',
            index: 'error',
            width: 10,
            align: 'left'
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        data: data,
        width: 650,
        caption: 'Registros con errores de inconsistencia',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [10, 15, 20],
        viewrecords: true,
        viewGrid: true,
        hidegrid: false,
        pager: pie,
        rownumbers: true
    });
    $(tabla).navGrid(pie, {
        search: true,
        edit: false,
        add: false,
        del: false,
        searchtext: "Buscar"
    });
    $.addFuncBuscar(tabla);
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla);
}

function crearTablaFormatoCAL_Med(data) {
    var tabla = "#tablaFormatoCAL_Med";
    var pie = "#ptablaFormatoCAL_Med";
    var c = ['Fila', 'Columna', 'Contenido', 'Debe ser'];
    var cm = [{
            name: 'fila',
            index: 'fila',
            width: 1,
            key: true,
            align: 'center'
        }, {
            name: 'columna',
            index: 'columna',
            width: 2,
            key: true,
            align: 'center'
        }, {
            name: 'contenido',
            index: 'contenido',
            width: 5,
            align: 'center'
        }, {
            name: 'tipo',
            index: 'tipo',
            width: 2,
            align: 'center'
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        data: data,
        width: 450,
        caption: 'Registros con errores de formato',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [10, 15, 20],
        viewrecords: true,
        viewGrid: true,
        hidegrid: false,
        pager: pie,
        rownumbers: true
    });
    $(tabla).navGrid(pie, {
        search: true,
        edit: false,
        add: false,
        del: false,
        searchtext: "Buscar"
    });
    $.addFuncBuscar(tabla);
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla);
}

function verMensajeSaveProcesadoCargarAvanceLecturas(isSave, isProcesado, mensajeGuardado, mensajeArchivoProcesado) {
    if (isSave) {
        $("#mensArchiSaveCAL_Med").html("<span class='lbinfo2'>" + mensajeGuardado + "</span>");
    } else {
        $("#mensArchiSaveCAL_Med").html("<span class='lbFracaso'>" + mensajeGuardado + "</span>");
    }
    if (isProcesado) {
        $("#mensArchiProcesadoCAL_Med").html("<span class='lbinfo2'>" + mensajeArchivoProcesado + "</span>");
    } else {
        $("#mensArchiProcesadoCAL_Med").html("<span class='lbFracaso'>" + mensajeArchivoProcesado + "</span>");
    }
}

function limpiarMensajesProcesadoCargarAvanceLecturas() {
    $("#mensArchiSaveCAL_Med").html("");
    $("#mensArchiProcesadoCAL_Med").html("");
}

function setDataTablaFormatoCAL_Med(lecturasMalFormato, mapaNombreColumnas) {
    for (var i in lecturasMalFormato) {
        lecturasMalFormato[i].columna = mapaNombreColumnas[lecturasMalFormato[i].columna];
    }
    return lecturasMalFormato;
}

function setDataTablaInconsistenciaCAL_Med(lecturasRechazadas, mapaMensajes) {
    for (var i in lecturasRechazadas) {
        lecturasRechazadas[i].error = mapaMensajes[lecturasRechazadas[i].error];
    }
    return lecturasRechazadas;
}