function inicializa_MAC_mantenimientoPorgramaMantenimientoyObrasDetalle() {
    $("#btnRegresarMPMYOD_MAC").button();
    $("#btnGuardarPrograma_MPMYOD_MAC").button();
    $("#btnAgregarActividadMPNYOP_MAC").button();
    $("#btnNuevoPrograma_MPMYOD_MAC").button();

    estilizaBoton("#btnRegresarMPMYOD_MAC", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnGuardarPrograma_MPMYOD_MAC", BTN.GUARDAR);
    estilizaBoton("#btnAgregarActividadMPNYOP_MAC", BTN.ACEPTAR);
    estilizaBoton("#btnNuevoPrograma_MPMYOD_MAC", BTN.NUEVO);
    $("#btnRegresarMPMYOD_MAC").click(function () {
        flag_mantener_busqueda_MPMYO_MAC = true;
        cargaDinamicoComercial($("#id_flujo_mantenimientoPMYOD_MAC").val(), "accionAtrasMantenimientoProgramaMantenimientoyObras", "#divMantProgramaMantenimientoyObrasDetalleMAC", null);
    });
    crearTablaActividades();
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardar_PMYOD_MAC", null,
            function () {
                guardarPrograma_MPMYOD_MAC($("#id_flujo_mantenimientoPMYOD_MAC").val());
            },
            null,
            "&#191;Seguro que desea guardar el Punto?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaNuevo_PMYOD_MAC", null,
            function () {
                cargaDinamicoComercial($("#id_flujo_mantenimientoPMYOD_MAC").val(), "accionRecargarMantenimientoProgramaDetalle", "#divMantProgramaMantenimientoyObrasDetalleMAC", {idCorrPrograma: -1});
            },
            null, "&#191; DESEA RECARGAR PARA INGRESAR NUEVO PROGRAMA ?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarActividad_PMYOD_MAC", null,
            function () {
                guardarActividadPrograma_MPMYOD_MAC();
            },
            null, "&#191; DESEA GUARDAR ACTIVIDAD ?");

    $("#btnGuardarPrograma_MPMYOD_MAC").click(guardarPrograma_MPMYOD_MAC_clic);
    $("#btnAgregarActividadMPNYOP_MAC").click(guardarActividadPrograma_MPMYOD_MAC_clic);
    $("#btnNuevoPrograma_MPMYOD_MAC").click(function () {
        $("#dialog-ConfirmaNuevo_PMYOD_MAC").dialog("open");
    });


    //para inputs
    cargaDataAutoComp(datosMPMYO_MAC.listaProvincias, "#txtIdProvincia_MPMYOD_MAC", "#txtDescProvincia_MPMYOD_MAC", "#txtIdDistrito_MPMYOD_MAC",
            function (idProvincia) {
                obtenerDistritos(idProvincia, datosMPMYO_MAC.usuarioDistrito, "#txtIdDistrito_MPMYOD_MAC", "#txtDescDistrito_MPMYD_MAC", "#txtIdTipoPrograma_MPMYOD_MAC", function () {
                    setTimeout(function () {
                        $("#txtIdTipoPrograma_MPMYOD_MAC").focus();
                    }, 100);
                });
            });
    var dataAutoSeleccionaProvinciaDistritoMPMYOD_MAC = {
        usuarioProvincia: datosMPMYO_MAC.usuarioProvincia,
        usuarioDistrito: datosMPMYO_MAC.usuarioDistrito,
        usuarioZonal: datosMPMYO_MAC.usuarioZonal,
        idCompProvincia: "#txtIdProvincia_MPMYOD_MAC",
        descCompProvincia: "#txtDescProvincia_MPMYOD_MAC",
        idCompDistrito: "#txtDescDistrito_MPMYD_MAC",
        descCompDistrito: "#txtDescDistrito_MPMYD_MAC",
        idCompSiguiente: "#txtIdTipoPrograma_MPMYOD_MAC"
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistritoMPMYOD_MAC);

    $("#txtFechaInicial_MPMYOD_MAC").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {
            setTimeout(function () {
                $("#txtFechaFinalPrevista_MPMYOD_MAC").datepicker("option", "minDate", $("#txtFechaInicial_MPMYOD_MAC").val());
                $("#txtFechaFinalPrevista_MPMYOD_MAC").focus();
            }, 100);
        }
    });
    $("#txtFechaFinalPrevista_MPMYOD_MAC").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {
            $("#txtConsecuencias_MPMYOD_MAC").focus();
        }
    });
    $("#txtFechaActividad_MPMYOD_MAC").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {
            setTimeout(function () {
                $("#txtFechaFinPrevistoActividad_MPMYOD_MAC").datepicker("option", "minDate", $("#txtFechaActividad_MPMYOD_MAC").val());
                $("#txtFechaFinalizadoActividad_MPMYOD_MAC").datepicker("option", "minDate", $("#txtFechaActividad_MPMYOD_MAC").val());
                $("#txtDescripcionActividad_MPMYOD_MAC").focus();
            }, 100);
        }
    });
    $("#txtFechaFinPrevistoActividad_MPMYOD_MAC").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {
            setTimeout(function () {
                $("#txtFechaFinalizadoActividad_MPMYOD_MAC").focus();
            }, 100);
        }
    });
    $("#txtFechaFinalizadoActividad_MPMYOD_MAC").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        //maxDate: fechaActual,
        onSelect: function () {
            setTimeout(function () {
                $("#txtObservacionesActividad_MPMYOD_MAC").focus();
            }, 100);
        }
    });

    cargaDataAutoComp(listaTipoPrograma, "#txtIdTipoPrograma_MPMYOD_MAC", "#txtDescTipoPrograma_MPMYOD_MAC", "#txtIdEstadoPrograma_MPMYOD_MAC", function () {
        $("#txtIdEstadoPrograma_MPMYOD_MAC").focus();
    });

    cargaDataAutoComp(listaEstadosSituacionalesPrograma, "#txtIdEstadoPrograma_MPMYOD_MAC", "#txtDescEstadoPrograma_MPMYOD_MAC", "#txtNombrePrograma_MPMYOD_MAC", function () {
        $("#txtNombrePrograma_MPMYOD_MAC").focus();
    });

}

function cargarDatosPrograma_MPMYOD_MAC(idCorrPrograma) {
    if (idCorrPrograma > 0) {
        ajaxGeneral("obtenerProgramaDeMantenimientoyObrasByIdCorrPrograma.htm",
                {idCorrPrograma: idCorrPrograma}, function () {
            $("#tablaActividadesMPMYOPD_MAC").clearGridData();
        }, function (datar) {
            ejecutarSuccessDefault(datar, function (msg, data) {
                var datos = JSON.parse(data);
                console.log("datos = " + datos[0].id_provincia);
                $("#txtIdPrograma_MPMYOD_MAC").val(idCorrPrograma);
                $("#txtIdProvincia_MPMYOD_MAC").val($.trim(datos[0].id_provincia));
                $("#txtDescProvincia_MPMYOD_MAC").val($.trim(datos[0].desc_provincia));
                $("#txtIdDistrito_MPMYOD_MAC").val($.trim(datos[0].id_distrito));
                $("#txtDescDistrito_MPMYD_MAC").val($.trim(datos[0].desc_distrito));
                $("#txtIdTipoPrograma_MPMYOD_MAC").val($.trim(datos[0].id_tipo_pm));
                $("#txtDescTipoPrograma_MPMYOD_MAC").val(buscarDescripcionDeListaById(listaTipoPrograma, $.trim(datos[0].id_tipo_pm)));
                $("#txtIdEstadoPrograma_MPMYOD_MAC").val($.trim(datos[0].id_estado_pm));
                $("#txtDescEstadoPrograma_MPMYOD_MAC").val(buscarDescripcionDeListaById(listaEstadosSituacionalesPrograma, $.trim(datos[0].id_estado_pm)));
                $("#txtNombrePrograma_MPMYOD_MAC").val($.trim(datos[0].nombre_programa));
                $("#txtLocalizacionPrograma_MPMYOD_MAC").val($.trim(datos[0].direccion));
                //$("#txtDescripcionEstadoPrograma_MPMYOD_MAC").val($.trim(datos[0].idCorrPrograma));
                $("#txtFechaInicial_MPMYOD_MAC").val($.trim(datos[0].fecha_inicio));
                $("#txtFechaActividad_MPMYOD_MAC").datepicker("option", "minDate", $("#txtFechaInicial_MPMYOD_MAC").val());
                $("#txtFechaFinalPrevista_MPMYOD_MAC").val($.trim(datos[0].fecha_fin));
                $("#txtConsecuencias_MPMYOD_MAC").val($.trim(datos[0].consecuencias));
                // $("#txtDescripcionEstadoPrograma_MPMYOD_MAC").val($.trim(datos.idCorrPrograma));
                datosss22 = datos.slice(0);
                setMensaje("#mensajeMPMYOD_MAC", msg, MSG.INFO2);
                adcoui("#btnNuevoMPMYOD_MAC", true);
                //llenarTablaMPMYOD_MAC(datos);
            }, function (msg) {
                setMensaje("#mensajeMPMYOD_MAC", msg, MSG.FRACASO);
                $("#tablaMPMYOD_MAC").jqGrid('setGridParam', {data: ""});
                $("#tablaMPMYOD_MAC").trigger('reloadGrid');
            }, function (msg) {
                setMensaje("#mensajeMPMYOD_MAC", msg, MSG.EXCEPTION);
                $("#tablaMPMYOD_MAC").jqGrid('setGridParam', {data: ""});
                $("#tablaMPMYOD_MAC").trigger('reloadGrid');
            });
        }, function () {
        }, function () {
            adcoui("#btnMostrarMPMYOD_MAC", true);
            adcoui("#btnNuevoMPMYOD_MAC", true);
        });
        cargarActividadesPrograma_MPMYOD_MAC(idCorrPrograma, true);
        $("#btnNuevoPrograma_MPMYOD_MAC").hide();
    } else {
        $("#txtIdPrograma_MPMYOD_MAC").val("POR GENERAR");
        $("#txtFechaInicial_MPMYOD_MAC").prop("readonly", false);
        $("#txtFechaInicial_MPMYOD_MAC").prop("disabled", false);
        $("#txtFechaFinalPrevista_MPMYOD_MAC").prop("readonly", false);
        $("#txtFechaFinalPrevista_MPMYOD_MAC").prop("disabled", false);
        //reiniciar valores de actividades
//        id_provinciaMPMYO_MAC = -1;
//        id_distritoMPMYO_MAC = -1;
//        desc_provinciaMPMYO_MAC = "";
//        desc_distritoMPMYO_MAC = "";
//        id_tipo_programaMPMYO_MAC = 0;
//        id_estado_programaMPMYO_MAC = 0;
        actividades_programa = [];
    }

}
function editarActividad_MPMYOD_MAC(indice) {
    //$("#txtIdCorrVistaActividad_MPMYOD_MAC").val(indice + 1);
    $("#txtIdCorrActividad_MPMYOD_MAC").val(actividades_programa[indice].id);
    $("#txtFechaActividad_MPMYOD_MAC").val(actividades_programa[indice].fecha);
    $("#txtFechaFinPrevistoActividad_MPMYOD_MAC").datepicker("option", "minDate", $("#txtFechaActividad_MPMYOD_MAC").val());
    $("#txtFechaFinalizadoActividad_MPMYOD_MAC").datepicker("option", "minDate", $("#txtFechaActividad_MPMYOD_MAC").val());
    $("#txtDescripcionActividad_MPMYOD_MAC").val(actividades_programa[indice].descripcion);
    $("#txtFechaFinPrevistoActividad_MPMYOD_MAC").val(actividades_programa[indice].fecha_prevista_fin);
    $("#txtFechaFinalizadoActividad_MPMYOD_MAC").val(actividades_programa[indice].fecha_fin);
    $("#txtObservacionesActividad_MPMYOD_MAC").val(actividades_programa[indice].observaciones);
    actividades_programa.splice(indice, 1);
    llenarTablaActividades_MPMYO_MAC(actividades_programa);
    adcoui(".btnEditar_MPMYOD_MAC", false);
    adcoui("#btnGuardarPrograma_MPMYOD_MAC", false);

}
function llenarTablaActividades_MPMYO_MAC(data) {
    $("#tablaActividadesMPMYOPD_MAC").clearGridData();
    for (var i in data) {
        //console.log(data[i].fecha_fin);
        if (data[i].fecha_fin == undefined) {
            data[i].fecha_fin = "";
        }
        data[i].opcion = '<button onclick="editarActividad_MPMYOD_MAC(' + i + ');" class="btnEditar_MPMYOD_MAC">EDITAR</button>';
    }
    $("#tablaActividadesMPMYOPD_MAC").jqGrid('setGridParam', {
        data: data
    });
    $("#tablaActividadesMPMYOPD_MAC").trigger('reloadGrid');

    $(".btnEditar_MPMYOD_MAC").button();
    estilizaBoton(".btnEditar_MPMYOD_MAC", BTN.EDITAR);
}
var actividades_programa = [];

function cargarActividadesPrograma_MPMYOD_MAC(idCorrPrograma, permite_edicion) {
    if (idCorrPrograma > 0) {
        ajaxGeneral("obtenerActividadesProgramaDeMantenimientoyObrasByIdCorrPrograma.htm",
                {idCorrPrograma: idCorrPrograma}, function () {
//        $("#btnMostrarMPMYOD_MAC").blur();
            setMensaje("#mensajeActividadesMPMYOD_MAC", "BUSCANDO ACTIVIDADES...", MSG.INFO);
//        adcoui("#btnMostrarMPMYOD_MAC", false);
//        adcoui("#btnNuevoMPMYOD_MAC", false);
            $("#tablaActividadesMPMYOPD_MAC").clearGridData();
        }, function (datar) {
            ejecutarSuccessDefault(datar, function (msg, data) {
                var datos = JSON.parse(data);
                for (var i in datos) {
                    if (datos[i].observaciones == undefined) {
                        datos[i].observaciones = "";
                    }
                }
                actividades_programa = datos;
                console.log("datos de actividades =" + datos);
                setMensaje("#mensajeActividadesMPMYOD_MAC", msg, MSG.INFO2);
                adcoui("#btnNuevoMPMYOD_MAC", true);
                llenarTablaActividades_MPMYO_MAC(datos);
                if (!permite_edicion) {
                    adcoui(".btnEditar_MPMYOD_MAC", false);
                }
                gotoHead();
            }, function (msg) {
                setMensaje("#mensajeActividadesMPMYOD_MAC", msg, MSG.FRACASO);
                actividades_programa = [];
            }, function (msg) {
                setMensaje("#mensajeActividadesMPMYOD_MAC", msg, MSG.EXCEPTION);
                actividades_programa = [];
            });
        }, function () {
        }, function () {
            adcoui("#btnMostrarMPMYOD_MAC", true);
            adcoui("#btnNuevoMPMYOD_MAC", true);
        });
    } else {
        $("#txtIdPrograma_MPMYOD_MAC").val("POR GENERAR");
        $("#txtFechaInicial_MPMYOD_MAC").prop("readonly", false);
        $("#txtFechaInicial_MPMYOD_MAC").prop("disabled", false);
        $("#txtFechaFinalPrevista_MPMYOD_MAC").prop("readonly", false);
        $("#txtFechaFinalPrevista_MPMYOD_MAC").prop("disabled", false);
    }
}
function guardarPrograma_MPMYOD_MAC_clic() {
    var campos = [
        {
            id: "#txtIdProvincia_MPMYOD_MAC",
            descripcion: "PROVINCIA"
        },
        {
            id: "#txtIdDistrito_MPMYOD_MAC",
            descripcion: "DISTRITO"
        },
        {
            id: "#txtIdTipoPrograma_MPMYOD_MAC",
            descripcion: "TIPO_PROGRAMA"
        },
        {
            id: "#txtIdEstadoPrograma_MPMYOD_MAC",
            descripcion: "ESTADO_PROGRAMA"
        },
        {
            id: "#txtNombrePrograma_MPMYOD_MAC",
            descripcion: "NOMBRE_PROGRAMA"
        },
        {
            id: "#txtLocalizacionPrograma_MPMYOD_MAC",
            descripcion: "LOCALIZACI&Oacute;N"
        }
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeMPMYOD_MAC").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        // $("#txtDesc_mantCCPD_Cal").focus();
    } else {
        $("#dialog-ConfirmaGuardar_PMYOD_MAC").dialog("open");
    }
}
function guardarActividadPrograma_MPMYOD_MAC_clic() {
    var campos = [
        {
            id: "#txtFechaActividad_MPMYOD_MAC",
            descripcion: "FECHA"
        },
        {
            id: "#txtDescripcionActividad_MPMYOD_MAC",
            descripcion: "DESCRIPCION"
        },
        {
            id: "#txtFechaFinPrevistoActividad_MPMYOD_MAC",
            descripcion: "FECHA_PREVISTA_FIN"
        },
        {
            id: "#txtObservacionesActividad_MPMYOD_MAC",
            descripcion: "OBSERVACIONES"
        }
    ];
    var mensaje = evaluarCamposVacios(campos, null, true);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeActividadesMPMYOD_MAC").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        $("#dialog-ConfirmaGuardarActividad_PMYOD_MAC").dialog("open");
    }
}
function guardarPrograma_MPMYOD_MAC(urlFlow) {
    var datosPrograma = new Object();
    datosPrograma.idCorrPrograma = esn($.trim($("#txtIdPrograma_MPMYOD_MAC").val()));
    if (datosPrograma.idCorrPrograma == "POR GENERAR") {
        datosPrograma.idCorrPrograma = -1;
    }
    datosPrograma.idProvincia = esn($.trim($("#txtIdProvincia_MPMYOD_MAC").val()));
    datosPrograma.idDistrito = esn($.trim($("#txtIdDistrito_MPMYOD_MAC").val()));
    datosPrograma.idTipoPrograma = esn($.trim($("#txtIdTipoPrograma_MPMYOD_MAC").val()));
    datosPrograma.idEstadoPrograma = esn($.trim($("#txtIdEstadoPrograma_MPMYOD_MAC").val()));
    datosPrograma.nombrePrograma = esn($.trim($("#txtNombrePrograma_MPMYOD_MAC").val()));
    datosPrograma.localizacion = esn($.trim($("#txtLocalizacionPrograma_MPMYOD_MAC").val()));
    datosPrograma.fechaIncial = esn($.trim($("#txtFechaInicial_MPMYOD_MAC").val()));
    datosPrograma.fechaFinal = esn($.trim($("#txtFechaFinalPrevista_MPMYOD_MAC").val()));
    datosPrograma.consecuencias = esn($.trim($("#txtConsecuencias_MPMYOD_MAC").val()));
    datosPrograma.idUsuarioRegistro = esn($.trim($("#Dni_Usuario").val()));
    datosPrograma.actividades = JSON.stringify(actividades_programa);

    ajaxGeneral("guardarProgramaDeMantenimientoyObrasEPS.htm",
            datosPrograma, function () {
                setMensaje("#mensajeMPMYOD_MAC", "GUARDANDO PROGRAMA...", MSG.INFO);
                $("#tablaActividadesMPMYOPD_MAC").clearGridData();
                adcoui("#btnGuardarPrograma_MPMYOD_MAC", false);
                gotoHead();
            }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            $("#txtIdPrograma_MPMYOD_MAC").val(data)
            setMensaje("#mensajeMPMYOD_MAC", msg, MSG.INFO2);
            cargarActividadesPrograma_MPMYOD_MAC(esn($.trim($("#txtIdPrograma_MPMYOD_MAC").val())), false);
            adcoui("#btnGuardarPrograma_MPMYOD_MAC", false);
            adcoui("#btnAgregarActividadMPNYOP_MAC", false);
        }, function (msg) {
            setMensaje("#mensajeMPMYOD_MAC", msg, MSG.FRACASO);
            adcoui("#btnGuardarPrograma_MPMYOD_MAC", true);
            adcoui("#btnAgregarActividadMPNYOP_MAC", true);
            adcoui(".btnEditar_MPMYOD_MAC", true);
        }, function (msg) {
            setMensaje("#mensajeMPMYOD_MAC", msg, MSG.EXCEPTION);
            adcoui("#btnGuardarPrograma_MPMYOD_MAC", true);
            adcoui("#btnAgregarActividadMPNYOP_MAC", true);
            adcoui(".btnEditar_MPMYOD_MAC", true);
        });
    }, function () {
    }, function () {
        adcoui("#btnMostrarMPMYOD_MAC", true);
        adcoui("#btnNuevoMPMYOD_MAC", true);
    });
}

function guardarActividadPrograma_MPMYOD_MAC(urlFlow) {
    var nuevaActividad = new Object();
    if ($("#txtIdCorrActividad_MPMYOD_MAC").val() == "" || $("#txtIdCorrActividad_MPMYOD_MAC").val() == undefined) {
        nuevaActividad.id = -1;//
    } else {
        nuevaActividad.id = $("#txtIdCorrActividad_MPMYOD_MAC").val();
    }
    nuevaActividad.fecha = esn($.trim($("#txtFechaActividad_MPMYOD_MAC").val()));
    nuevaActividad.descripcion = esn($.trim($("#txtDescripcionActividad_MPMYOD_MAC").val()));
    nuevaActividad.fecha_prevista_fin = esn($.trim($("#txtFechaFinPrevistoActividad_MPMYOD_MAC").val()));
    nuevaActividad.fecha_fin = esn($.trim($("#txtFechaFinalizadoActividad_MPMYOD_MAC").val()));
    nuevaActividad.observaciones = esn($.trim($("#txtObservacionesActividad_MPMYOD_MAC").val()));
    actividades_programa.push(nuevaActividad);
    llenarTablaActividades_MPMYO_MAC(actividades_programa);
    $("#mensajeActividadesMPMYOD_MAC").html("");
    limpiarFormularioActividadPrograma_MPMYOD_MAC();
    adcoui("#btnGuardarPrograma_MPMYOD_MAC", true);
}

function limpiarFormularioActividadPrograma_MPMYOD_MAC() {
    $("#txtIdCorrActividad_MPMYOD_MAC").val("");
    $("#txtFechaActividad_MPMYOD_MAC").val("");
    $("#txtDescripcionActividad_MPMYOD_MAC").val("");
    $("#txtFechaFinPrevistoActividad_MPMYOD_MAC").val("");
    $("#txtFechaFinalizadoActividad_MPMYOD_MAC").val("");
    $("#txtObservacionesActividad_MPMYOD_MAC").val("");
    $("#txtIdCorrVistaActividad_MPMYOD_MAC").val("");
}

function crearTablaActividades() {
    jQuery("#tablaActividadesMPMYOPD_MAC").jqGrid({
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
        pager: "#pTablaActividadesMPMYOPD_MAC",
        viewrecords: true
    });

}