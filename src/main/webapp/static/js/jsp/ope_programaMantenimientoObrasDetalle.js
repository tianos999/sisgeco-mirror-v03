function inicializa_OPE_porgramaMantenimientoObrasDetalle() {
    $("#btnRegresarPMYOD_OPE").button();
    $("#btnGuardarPrograma_PMYOD_OPE").button();
    $("#btnAgregarActividadPMYOD_OPE").button();
    $("#btnNuevoPrograma_PMYOD_OPE").button();

    estilizaBoton("#btnRegresarPMYOD_OPE", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnGuardarPrograma_PMYOD_OPE", BTN.GUARDAR);
    estilizaBoton("#btnAgregarActividadPMYOD_OPE", BTN.ACEPTAR);
    estilizaBoton("#btnNuevoPrograma_PMYOD_OPE", BTN.NUEVO);
    $("#btnRegresarPMYOD_OPE").click(function () {
        flag_mantener_busqueda_PMYO_OPE = true;
        cargaDinamicoComercial($("#id_flujo_mantenimientoPMYOD_OPE").val(), "accionAtrasProgramaMantenimientoObras", "#divProgramaMantenimientoObrasDetalleOPE", null);
    });
    crearTablaActividades();
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardar_PMYOD_OPE", null,
            function () {
                guardarPrograma_PMYOD_OPE($("#id_flujo_mantenimientoPMYOD_OPE").val());
            },
            null,
            "&#191;Seguro que desea guardar el Punto?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaNuevo_PMYOD_OPE", null,
            function () {
                cargaDinamicoComercial($("#id_flujo_mantenimientoPMYOD_OPE").val(), "accionRecargarProgramaMantenimientoObras", "#divProgramaMantenimientoObrasDetalleOPE", {idCorrPrograma: -1});
            },
            null, "&#191; DESEA RECARGAR PARA INGRESAR NUEVO PROGRAMA ?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarActividad_PMYOD_OPE", null,
            function () {
                guardarActividadPrograma_PMYOD_OPE();
            },
            null, "&#191; DESEA GUARDAR ACTIVIDAD ?");

    $("#btnGuardarPrograma_PMYOD_OPE").click(guardarPrograma_PMYOD_OPE_clic);
    $("#btnAgregarActividadPMYOD_OPE").click(guardarActividadPrograma_PMYOD_OPE_clic);
    $("#btnNuevoPrograma_PMYOD_OPE").click(function () {
        $("#dialog-ConfirmaNuevo_PMYOD_OPE").dialog("open");
    });


    //para inputs
    cargaDataAutoComp(datosPMYO_OPE.listaProvincias, "#txtIdProvincia_PMYOD_OPE", "#txtDescProvincia_PMYOD_OPE", "#txtIdDistrito_PMYOD_OPE",
            function (idProvincia) {
                obtenerDistritos(idProvincia, datosPMYO_OPE.usuarioDistrito, "#txtIdDistrito_PMYOD_OPE", "#txtDescDistrito_PMYOD_OPE", "#txtIdTipoPrograma_PMYOD_OPE", function () {
                    setTimeout(function () {
                        $("#txtIdTipoPrograma_PMYOD_OPE").focus();
                    }, 100);
                });
            });
    var dataAutoSeleccionaProvinciaDistritoPMYOD_OPE = {
        usuarioProvincia: datosPMYO_OPE.usuarioProvincia,
        usuarioDistrito: datosPMYO_OPE.usuarioDistrito,
        usuarioZonal: datosPMYO_OPE.usuarioZonal,
        idCompProvincia: "#txtIdProvincia_PMYOD_OPE",
        descCompProvincia: "#txtDescProvincia_PMYOD_OPE",
        idCompDistrito: "#txtIdDistrito_PMYOD_OPE",
        descCompDistrito: "#txtDescDistrito_PMYOD_OPE",
        idCompSiguiente: "#txtIdTipoPrograma_PMYOD_OPE"
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistritoPMYOD_OPE);

    $("#txtFechaInicial_PMYOD_OPE").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {
            setTimeout(function () {
                $("#txtFechaFinalPrevista_PMYOD_OPE").datepicker("option", "minDate", $("#txtFechaInicial_PMYOD_OPE").val());
                $("#txtFechaActividad_PMYOD_OPE").datepicker("option", "minDate", $("#txtFechaInicial_PMYOD_OPE").val());
                $("#txtFechaFinalPrevista_PMYOD_OPE").focus();
            }, 100);
        }
    });
    $("#txtFechaFinalPrevista_PMYOD_OPE").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {
            $("#txtConsecuencias_PMYOD_OPE").focus();
        }
    });
    $("#txtFechaActividad_PMYOD_OPE").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {
            setTimeout(function () {
                $("#txtFechaFinPrevistoActividad_PMYOD_OPE").datepicker("option", "minDate", $("#txtFechaActividad_PMYOD_OPE").val());
                $("#txtFechaFinalizadoActividad_PMYOD_OPE").datepicker("option", "minDate", $("#txtFechaActividad_PMYOD_OPE").val());
                $("#txtDescripcionActividad_PMYOD_OPE").focus();
            }, 100);
        }
    });
    $("#txtFechaFinPrevistoActividad_PMYOD_OPE").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {
            setTimeout(function () {
                $("#txtFechaFinalizadoActividad_PMYOD_OPE").focus();
            }, 100);
        }
    });
    $("#txtFechaFinalizadoActividad_PMYOD_OPE").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        //maxDate: fechaActual,
        onSelect: function () {
            setTimeout(function () {
                $("#txtObservacionesActividad_PMYOD_OPE").focus();
            }, 100);
        }
    });

    cargaDataAutoComp(listaTipoPrograma, "#txtIdTipoPrograma_PMYOD_OPE", "#txtDescTipoPrograma_PMYOD_OPE", "#txtIdEstadoPrograma_PMYOD_OPE", function () {
        $("#txtIdEstadoPrograma_PMYOD_OPE").focus();
    });

    cargaDataAutoComp(listaEstadosSituacionalesPrograma, "#txtIdEstadoPrograma_PMYOD_OPE", "#txtDescEstadoPrograma_PMYOD_OPE", "#txtNombrePrograma_PMYOD_OPE", function () {
        $("#txtNombrePrograma_PMYOD_OPE").focus();
    });

}

function cargarDatosPrograma_PMYOD_OPE(idCorrPrograma) {
    if (idCorrPrograma > 0) {
        ajaxGeneral("obtenerProgramaDeMantenimientoObrasByIdCorrPrograma.htm",
                {idCorrPrograma: idCorrPrograma}, function () {
            $("#tablaActividadesPMYOD_OPE").clearGridData();
        }, function (datar) {
            ejecutarSuccessDefault(datar, function (msg, data) {
                var datos = JSON.parse(data);
                console.log("datos = " + datos[0].id_provincia);
                $("#txtIdPrograma_PMYOD_OPE").val(idCorrPrograma);
                $("#txtIdProvincia_PMYOD_OPE").val($.trim(datos[0].id_provincia));
                $("#txtDescProvincia_PMYOD_OPE").val($.trim(datos[0].desc_provincia));
                $("#txtIdDistrito_PMYOD_OPE").val($.trim(datos[0].id_distrito));
                $("#txtDescDistrito_PMYOD_OPE").val($.trim(datos[0].desc_distrito));
                $("#txtIdTipoPrograma_PMYOD_OPE").val($.trim(datos[0].id_tipo_pm));
                $("#txtDescTipoPrograma_PMYOD_OPE").val(buscarDescripcionDeListaById(listaTipoPrograma, $.trim(datos[0].id_tipo_pm)));
                $("#txtIdEstadoPrograma_PMYOD_OPE").val($.trim(datos[0].id_estado_pm));
                $("#txtDescEstadoPrograma_PMYOD_OPE").val(buscarDescripcionDeListaById(listaEstadosSituacionalesPrograma, $.trim(datos[0].id_estado_pm)));
                $("#txtNombrePrograma_PMYOD_OPE").val($.trim(datos[0].nombre_programa));
                $("#txtLocalizacionPrograma_PMYOD_OPE").val($.trim(datos[0].direccion));
                //$("#txtDescripcionEstadoPrograma_PMYOD_OPE").val($.trim(datos[0].idCorrPrograma));
                $("#txtFechaInicial_PMYOD_OPE").val($.trim(datos[0].fecha_inicio));
                 $("#txtFechaActividad_PMYOD_OPE").datepicker("option", "minDate", $("#txtFechaInicial_PMYOD_OPE").val());
                $("#txtFechaFinalPrevista_PMYOD_OPE").val($.trim(datos[0].fecha_fin));
                $("#txtConsecuencias_PMYOD_OPE").val($.trim(datos[0].consecuencias));
                // $("#txtDescripcionEstadoPrograma_PMYOD_OPE").val($.trim(datos.idCorrPrograma));
                
                setMensaje("#mensajePMYOD_OPE", msg, MSG.INFO2);
                adcoui("#btnNuevoPMYOD_OPE", true);
                //llenarTablaPMYOD_OPE(datos);
            }, function (msg) {
                setMensaje("#mensajePMYOD_OPE", msg, MSG.FRACASO);
                $("#tablaPMYOD_OPE").jqGrid('setGridParam', {data: ""});
                $("#tablaPMYOD_OPE").trigger('reloadGrid');
            }, function (msg) {
                setMensaje("#mensajePMYOD_OPE", msg, MSG.EXCEPTION);
                $("#tablaPMYOD_OPE").jqGrid('setGridParam', {data: ""});
                $("#tablaPMYOD_OPE").trigger('reloadGrid');
            });
        }, function () {
        }, function () {
            adcoui("#btnMostrarPMYOD_OPE", true);
            adcoui("#btnNuevoPMYOD_OPE", true);
        });
        cargarActividadesPrograma_PMYOD_OPE(idCorrPrograma, true);
        $("#btnNuevoPrograma_PMYOD_OPE").hide();
    } else {
        $("#txtIdPrograma_PMYOD_OPE").val("POR GENERAR");
        $("#txtFechaInicial_PMYOD_OPE").prop("readonly", false);
        $("#txtFechaInicial_PMYOD_OPE").prop("disabled", false);
        $("#txtFechaFinalPrevista_PMYOD_OPE").prop("readonly", false);
        $("#txtFechaFinalPrevista_PMYOD_OPE").prop("disabled", false);
        //reiniciar valores de actividades
//        id_provinciaPMYO_OPE = -1;
//        id_distritoPMYO_OPE = -1;
//        desc_provinciaPMYO_OPE = "";
//        desc_distritoPMYO_OPE = "";
//        id_tipo_programaPMYO_OPE = 0;
//        id_estado_programaPMYO_OPE = 0;
        actividades_programa = [];
    }

}
function editarActividad_PMYOD_OPE(indice) {
    //$("#txtIdCorrVistaActividad_PMYOD_OPE").val(indice + 1);
    $("#txtIdCorrActividad_PMYOD_OPE").val(actividades_programa[indice].id);
    $("#txtFechaActividad_PMYOD_OPE").val(actividades_programa[indice].fecha);
    $("#txtFechaFinPrevistoActividad_PMYOD_OPE").datepicker("option", "minDate", $("#txtFechaActividad_PMYOD_OPE").val());
    $("#txtFechaFinalizadoActividad_PMYOD_OPE").datepicker("option", "minDate", $("#txtFechaActividad_PMYOD_OPE").val());
    $("#txtDescripcionActividad_PMYOD_OPE").val(actividades_programa[indice].descripcion);
    $("#txtFechaFinPrevistoActividad_PMYOD_OPE").val(actividades_programa[indice].fecha_prevista_fin);
    $("#txtFechaFinalizadoActividad_PMYOD_OPE").val(actividades_programa[indice].fecha_fin);
    $("#txtObservacionesActividad_PMYOD_OPE").val(actividades_programa[indice].observaciones);
    actividades_programa.splice(indice, 1);
    llenarTablaActividades_PMYO_OPE(actividades_programa);
    adcoui(".btnEditar_PMYOD_OPE", false);
    adcoui("#btnGuardarPrograma_PMYOD_OPE", false);

}
function llenarTablaActividades_PMYO_OPE(data) {
    $("#tablaActividadesPMYOD_OPE").clearGridData();
    for (var i in data) {
        //console.log(data[i].fecha_fin);
        if (data[i].fecha_fin == undefined) {
            data[i].fecha_fin = "";
        }
        data[i].opcion = '<button onclick="editarActividad_PMYOD_OPE(' + i + ');" class="btnEditar_PMYOD_OPE">EDITAR</button>';
    }
    $("#tablaActividadesPMYOD_OPE").jqGrid('setGridParam', {
        data: data
    });
    $("#tablaActividadesPMYOD_OPE").trigger('reloadGrid');

    $(".btnEditar_PMYOD_OPE").button();
    estilizaBoton(".btnEditar_PMYOD_OPE", BTN.EDITAR);
}
var actividades_programa = [];

function cargarActividadesPrograma_PMYOD_OPE(idCorrPrograma, permite_edicion) {
    if (idCorrPrograma > 0) {
        ajaxGeneral("obtenerActividadesProgramaDeMantenimientoyObrasByIdCorrPrograma.htm",
                {idCorrPrograma: idCorrPrograma}, function () {
            setMensaje("#mensajeActividadesPMYOD_OPE", "BUSCANDO ACTIVIDADES...", MSG.INFO);
            $("#tablaActividadesPMYOD_OPE").clearGridData();
        }, function (datar) {
            ejecutarSuccessDefault(datar, function (msg, data) {
                var datos = JSON.parse(data);
                for (var i in datos) {
                    if (datos[i].observaciones == undefined) {
                        datos[i].observaciones = "";
                    }
                }
                actividades_programa = datos;
                setMensaje("#mensajeActividadesPMYOD_OPE", msg, MSG.INFO2);
                adcoui("#btnNuevoPMYOD_OPE", true);
                llenarTablaActividades_PMYO_OPE(datos);
                if (!permite_edicion) {
                    adcoui(".btnEditar_PMYOD_OPE", false);
                }
                gotoHead();
            }, function (msg) {
                setMensaje("#mensajeActividadesPMYOD_OPE", msg, MSG.FRACASO);
                actividades_programa = [];
            }, function (msg) {
                setMensaje("#mensajeActividadesPMYOD_OPE", msg, MSG.EXCEPTION);
                actividades_programa = [];
            });
        }, function () {
        }, function () {
            adcoui("#btnMostrarPMYOD_OPE", true);
            adcoui("#btnNuevoPMYOD_OPE", true);
        });
    } else {
        $("#txtIdPrograma_PMYOD_OPE").val("POR GENERAR");
        $("#txtFechaInicial_PMYOD_OPE").prop("readonly", false);
        $("#txtFechaInicial_PMYOD_OPE").prop("disabled", false);
        $("#txtFechaFinalPrevista_PMYOD_OPE").prop("readonly", false);
        $("#txtFechaFinalPrevista_PMYOD_OPE").prop("disabled", false);
    }
}
function guardarPrograma_PMYOD_OPE_clic() {
    var campos = [
        {
            id: "#txtIdProvincia_PMYOD_OPE",
            descripcion: "PROVINCIA"
        },
        {
            id: "#txtIdDistrito_PMYOD_OPE",
            descripcion: "DISTRITO"
        },
        {
            id: "#txtIdTipoPrograma_PMYOD_OPE",
            descripcion: "TIPO_PROGRAMA"
        },
        {
            id: "#txtIdEstadoPrograma_PMYOD_OPE",
            descripcion: "ESTADO_PROGRAMA"
        },
        {
            id: "#txtNombrePrograma_PMYOD_OPE",
            descripcion: "NOMBRE_PROGRAMA"
        },
        {
            id: "#txtLocalizacionPrograma_PMYOD_OPE",
            descripcion: "LOCALIZACI&Oacute;N"
        }
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length != 0) {
        $("#mensajePMYOD_OPE").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        // $("#txtDesc_mantCCPD_Cal").focus();
    } else {
        $("#dialog-ConfirmaGuardar_PMYOD_OPE").dialog("open");
    }
}
function guardarActividadPrograma_PMYOD_OPE_clic() {
    var campos = [
        {
            id: "#txtFechaActividad_PMYOD_OPE",
            descripcion: "FECHA"
        },
        {
            id: "#txtDescripcionActividad_PMYOD_OPE",
            descripcion: "DESCRIPCION"
        },
        {
            id: "#txtFechaFinPrevistoActividad_PMYOD_OPE",
            descripcion: "FECHA_PREVISTA_FIN"
        },
        {
            id: "#txtObservacionesActividad_PMYOD_OPE",
            descripcion: "OBSERVACIONES"
        }
    ];
    var mensaje = evaluarCamposVacios(campos, null, true);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeActividadesPMYOD_OPE").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        $("#dialog-ConfirmaGuardarActividad_PMYOD_OPE").dialog("open");
    }
}
function guardarPrograma_PMYOD_OPE(urlFlow) {
    var datosPrograma = new Object();
    datosPrograma.idCorrPrograma = esn($.trim($("#txtIdPrograma_PMYOD_OPE").val()));
    if (datosPrograma.idCorrPrograma == "POR GENERAR") {
        datosPrograma.idCorrPrograma = -1;
    }
    datosPrograma.idProvincia = esn($.trim($("#txtIdProvincia_PMYOD_OPE").val()));
    datosPrograma.idDistrito = esn($.trim($("#txtIdDistrito_PMYOD_OPE").val()));
    datosPrograma.idTipoPrograma = esn($.trim($("#txtIdTipoPrograma_PMYOD_OPE").val()));
    datosPrograma.idEstadoPrograma = esn($.trim($("#txtIdEstadoPrograma_PMYOD_OPE").val()));
    datosPrograma.nombrePrograma = esn($.trim($("#txtNombrePrograma_PMYOD_OPE").val()));
    datosPrograma.localizacion = esn($.trim($("#txtLocalizacionPrograma_PMYOD_OPE").val()));
    datosPrograma.fechaIncial = esn($.trim($("#txtFechaInicial_PMYOD_OPE").val()));
    datosPrograma.fechaFinal = esn($.trim($("#txtFechaFinalPrevista_PMYOD_OPE").val()));
    datosPrograma.consecuencias = esn($.trim($("#txtConsecuencias_PMYOD_OPE").val()));
    datosPrograma.idUsuarioRegistro = esn($.trim($("#Dni_Usuario").val()));
    datosPrograma.actividades = JSON.stringify(actividades_programa);

    ajaxGeneral("guardarProgramaDeMantenimientoyObrasEPS.htm",
            datosPrograma, function () {
                setMensaje("#mensajePMYOD_OPE", "GUARDANDO PROGRAMA...", MSG.INFO);
                $("#tablaActividadesPMYOD_OPE").clearGridData();
                adcoui("#btnGuardarPrograma_PMYOD_OPE", false);
                gotoHead();
            }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            $("#txtIdPrograma_PMYOD_OPE").val(data)
            setMensaje("#mensajePMYOD_OPE", msg, MSG.INFO2);
            cargarActividadesPrograma_PMYOD_OPE(esn($.trim($("#txtIdPrograma_PMYOD_OPE").val())), false);
            adcoui("#btnGuardarPrograma_PMYOD_OPE", false);
            adcoui("#btnAgregarActividadPMYOD_OPE", false);
        }, function (msg) {
            setMensaje("#mensajePMYOD_OPE", msg, MSG.FRACASO);
            adcoui("#btnGuardarPrograma_PMYOD_OPE", true);
            adcoui("#btnAgregarActividadPMYOD_OPE", true);
            adcoui(".btnEditar_PMYOD_OPE", true);
        }, function (msg) {
            setMensaje("#mensajePMYOD_OPE", msg, MSG.EXCEPTION);
            adcoui("#btnGuardarPrograma_PMYOD_OPE", true);
            adcoui("#btnAgregarActividadPMYOD_OPE", true);
            adcoui(".btnEditar_PMYOD_OPE", true);
        });
    }, function () {
    }, function () {
        adcoui("#btnMostrarPMYOD_OPE", true);
        adcoui("#btnNuevoPMYOD_OPE", true);
    });
}

function guardarActividadPrograma_PMYOD_OPE(urlFlow) {
    var nuevaActividad = new Object();
    if ($("#txtIdCorrActividad_PMYOD_OPE").val() == "" || $("#txtIdCorrActividad_PMYOD_OPE").val() == undefined) {
        nuevaActividad.id = -1;//
    } else {
        nuevaActividad.id = $("#txtIdCorrActividad_PMYOD_OPE").val();
    }
    nuevaActividad.fecha = esn($.trim($("#txtFechaActividad_PMYOD_OPE").val()));
    nuevaActividad.descripcion = esn($.trim($("#txtDescripcionActividad_PMYOD_OPE").val()));
    nuevaActividad.fecha_prevista_fin = esn($.trim($("#txtFechaFinPrevistoActividad_PMYOD_OPE").val()));
    nuevaActividad.fecha_fin = esn($.trim($("#txtFechaFinalizadoActividad_PMYOD_OPE").val()));
    nuevaActividad.observaciones = esn($.trim($("#txtObservacionesActividad_PMYOD_OPE").val()));
    actividades_programa.push(nuevaActividad);
    llenarTablaActividades_PMYO_OPE(actividades_programa);
    $("#mensajeActividadesPMYOD_OPE").html("");
    limpiarFormularioActividadPrograma_PMYOD_OPE();
    adcoui("#btnGuardarPrograma_PMYOD_OPE", true);
}

function limpiarFormularioActividadPrograma_PMYOD_OPE() {
    $("#txtIdCorrActividad_PMYOD_OPE").val("");
    $("#txtFechaActividad_PMYOD_OPE").val("");
    $("#txtDescripcionActividad_PMYOD_OPE").val("");
    $("#txtFechaFinPrevistoActividad_PMYOD_OPE").val("");
    $("#txtFechaFinalizadoActividad_PMYOD_OPE").val("");
    $("#txtObservacionesActividad_PMYOD_OPE").val("");
    $("#txtIdCorrVistaActividad_PMYOD_OPE").val("");
}

function crearTablaActividades() {
    jQuery("#tablaActividadesPMYOD_OPE").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit: 'clientArray',
        height: 'auto',
        rownumbers: true,
        width: 680,
        rowNum: 10,
        rowList: [10, 20, 30],
        caption: "LISTA DE ACTIVIDADES DE PROGRAMA DE MANTENIMIENTO Y OBRAS ",
        colNames: ['ID', 'FECHA INICIO', 'DESCRIPCI&Oacute;N', 'FECHA FIN PREV.', 'FECHA FINALIZ.', 'OBSERVACIONES', ''],
        colModel: [
            {
                name: 'id',
                index: 'id',
                width: 30,
                sorttype: "int",
                align: 'center',
                hidden: true
            },
            {
                name: 'fecha',
                index: 'fecha',
                width: 80,
                align: 'left'
            },
            {
                name: 'descripcion',
                index: 'descripcion',
                width: 170,
                align: 'left'
            },
            {
                name: 'fecha_prevista_fin',
                index: 'fecha_prevista_fin',
                width: 80,
                align: 'left'
            },
            {
                name: 'fecha_fin',
                index: 'fecha_fin',
                width: 80,
                align: 'center'
            },
            {
                name: 'observaciones',
                index: 'observaciones',
                width: 170,
                align: 'center'
            },
            {
                name: 'opcion',
                index: 'opcion',
                width: 70,
                align: 'center'
            }
        ],
        pager: "#pTablaActividadesPMYOD_OPE",
        viewrecords: true
    });

}