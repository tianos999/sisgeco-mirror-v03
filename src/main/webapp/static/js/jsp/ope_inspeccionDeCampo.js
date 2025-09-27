var tablaRecibosIDC_MAC = "#listaRecibosIDC_MAC";
var tablaPruebasIDC_MAC = "#listaPruebasIDC_MAC";
var flagIdReclamoCargadoOk;
var listasTipoSolicitante = [];
var listasTipoSolicitanteAux = [];
var tipoDocumento_DNI = "1";
var idTipoProblemaReclamo_RF = "2";
var datosProblemaRRDP;
var botonEnEstadoVerificar = true;
function inicializar_mac_inspeccionDeCampo() {
    $("#tabsIDC_MAC").tabs('select', 0);
    $('#tabsIDC_MAC').tabs({
    });
    crearTablaActividadesEstimadasIDC_MAC();
    $("#btnBuscarProblemaIDC_MAC").button();
    $("#btnNuevoIDC_MAC").button();
    $("#btnGuardarIDC_MAC").button();
    $("#btnImprimirIDC_MAC").button();
    $("#btnAgregarActividadIDC_MAC").button();
    $(".btnEliminarActividadIDC_MAC").button();
    estilizaBoton("#btnBuscarProblemaIDC_MAC", BTN.BUSCAR);
    estilizaBoton("#btnNuevoIDC_MAC", BTN.ACTUALIZAR_RECARGAR);
    estilizaBoton("#btnGuardarIDC_MAC", BTN.GUARDAR);
    estilizaBoton("#btnImprimirIDC_MAC", BTN.DESCARGAR_ARCHIVO);
    estilizaBoton("#btnAgregarActividadIDC_MAC", BTN.AGREGAR);
    $("#txt_horaInspeccionIDC_MAC").mask("Hn:Nn xy");
    mdch("#chk_interrupcionServicioAgua_IDC_MAC", false);
    discontinuidad(false);

    crearDialogMensajeConfirmacion("#dialog-ConfirmaEliminarActividadEstimada_IDC_MAC", null,
            function () {
                eliminarActividadEstimada_IDC_MAC();
            },
            null, "&#191; DESEA AGREGAR ACTIVIDAD ESTIMADA?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarInspeccionDeCampo_IDC_MAC", null,
            function () {
                guardarInspeccionDeCampo_IDC_MAC();
            },
            null, "&#191; DESEA GUARDAR INSPECCI&Oacute;N DE CAMPO?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaNuevoIspeccionDeCampo_IDC_MAC", null,
            function () {
                recargarInspeccionDeCampo();
            },
            null, "&#191; DESEA CREAR NUEVA INSPECCI&Oacute;N DE CAMPO?");
    $("#btnGuardarIDC_MAC").click(null);
    $("#btnAgregarActividadIDC_MAC").click(cargarAgregarActividadEstimada);
    $("#btnNuevoIDC_MAC").click(function () {
        $("#dialog-ConfirmaNuevoIspeccionDeCampo_IDC_MAC").dialog("open");
    });
    
    $("#btnBuscarProblemaIDC_MAC").click(function () {
        buscarProblemaIDC_MAC();
    });
    $("#txt_fechaInspeccionIDC_MAC").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        //maxDate: fechaActual
        onSelect: function () {
            setTimeout(function () {
                $("#txt_horaInspeccionIDC_MAC").focus();
            }, 100);
        }
    });
    $("#txt_fechaPrevistoInicioIDC_MAC").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        //maxDate: fechaActual
        onSelect: function () {
            setTimeout(function () {
                $("#txt_fechaPrevistoFinalIDC_MAC").focus();
            }, 100);
        }
    });
    $("#txt_fechaPrevistoFinalIDC_MAC").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        //maxDate: fechaActual
        onSelect: function () {
            setTimeout(function () {
                $("#txt_materialesActividadesEstimadasIDC_MAC").focus();
            }, 100);
        }
    });
    $("#txt_fechaInicioIDC_MAC").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        //maxDate: fechaActual
        onSelect: function () {
            setTimeout(function () {
                $("#txt_fechaFinIDC_MAC").focus();
            }, 100);
        }
    });
    $("#txt_fechaFinIDC_MAC").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        //maxDate: fechaActual
        onSelect: function () {
            setTimeout(function () {
                $("#txt_horaInicioIDC_MAC").focus();
            }, 100);
        }
    });
    $("#txt_horaInicioIDC_MAC").mask("Hn:Nn xy");
    $("#txt_horaFinIDC_MAC").mask("Hn:Nn xy");
    habilitarPrestanas_IDC_MAC(false);
    adcoui("#btnGuardarIDC_MAC", false);
    adcoui("#btnImprimirIDC_MAC", false);
    adco("#txt_fechaInspeccionIDC_MAC", false);
    adco("#txt_horaInspeccionIDC_MAC", false);
    limpiarCampos_IDC_MAC();
    saltosSiguientes_IDC_MAC();
    $("#formularioDiscontinuidad_IDC_MAC").hide();
    $("#txtNumProblemaIDC_MAC").focus();
}

function buscarProblemaIDC_MAC() {
    var numProblema = $.trim($('#txtNumProblemaIDC_MAC').val());
    var solonum = /[^0-9]/;
    if ($.trim(numProblema) == '' || numProblema.match(solonum) || $.trim(numProblema) == '-1') {
        $("#txtNumProblemaIDC_MAC").focus();
        return;
    }
	
    var dataPost = {
        numProblema: numProblema
    };
    var exito = false;
    ajaxGeneral("buscarDatosProblemaOperacionalAlcanceGeneral.htm", dataPost, function () {
        adcoui("#btnBuscarProblemaIDC_MAC", false);
        setMensaje("#mensajeIDC_MAC", "BUSCANDO PROBLEMA...", 1);
        limpiarCampos_IDC_MAC();
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            exito = true;
            var datajson = JSON.parse(data);
            var dataProblema = datajson[0];
            var id_mensaje = dataProblema.id_mensaje;
            if (id_mensaje == 0) {
                setMensaje("#mensajeIDC_MAC", dataProblema.mensajeProblema, 3);
                habilitarPrestanas_IDC_MAC(false);
            } else if (id_mensaje == 1) {
                setMensaje("#mensajeIDC_MAC", dataProblema.mensajeProblema, 1);
                $("#lbl_codigoProblemaIDC_MAC").html(dataProblema.idProblema);
                $("#lbl_suministroIDC_MAC").html(dataProblema.numInscripcion);
                $("#lbl_fechaRegistroProblemaIDC_MAC").html(dataProblema.fechaProblema);
                $("#lbl_solicitanteIDC_MAC").html(dataProblema.solicitante);
                $("#lbl_direccionIDC_MAC").html(dataProblema.direccion);
                $("#lbl_titularSuministroIDC_MAC").html(dataProblema.titular);
                $("#lbl_tipoProblemaIDC_MAC").html(dataProblema.tipoProblema);
                $("#txt_zonalInspeccionIDC_MAC").val(dataProblema.zonal);
                $("#txt_provinciaInspeccionIDC_MAC").val(dataProblema.provincia);
                $("#txt_distritoInspeccionIDC_MAC").val(dataProblema.distrito);
                $("#txt_descripcionProblema_IDC_MAC").val(dataProblema.descripcionProblema);
                habilitarPrestanas_IDC_MAC(true);
                adcoui("#btnGuardarIDC_MAC", true);
                adco("#txt_fechaInspeccionIDC_MAC", true);
                adco("#txt_horaInspeccionIDC_MAC", true);
            } else if (id_mensaje == 2) {
                setMensaje("#mensajeIDC_MAC", dataProblema.mensajeProblema, 3);
                habilitarPrestanas_IDC_MAC(false);
            }

        }, function (mensaje) {
            setMensaje("#mensajeIDC_MAC", mensaje, 3);
            habilitarPrestanas_IDC_MAC(false);
        }, function (mensaje) {
            setMensaje("#mensajeIDC_MAC", mensaje, 4);
            habilitarPrestanas_IDC_MAC(false);
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeIDC_MAC", errorThrow, 4);
        habilitarPrestanas_IDC_MAC(false);
    }, function () {
        adcoui("#btnBuscarProblemaIDC_MAC", true);
    });
}

function limpiarCampos_IDC_MAC() {
    $("#lbl_codigoProblemaIDC_MAC").html("");
    $("#lbl_suministroIDC_MAC").html("");
    $("#lbl_fechaRegistroProblemaIDC_MAC").html("");
    $("#lbl_solicitanteIDC_MAC").html("");
    $("#lbl_direccionIDC_MAC").html("");
    $("#lbl_titularSuministroIDC_MAC").html("");
    $("#lbl_tipoProblemaIDC_MAC").html("");

    $("#txt_fechaInspeccionIDC_MAC").val("");
    $("#txt_horaInspeccionIDC_MAC").val("");
    $("#txt_zonalInspeccionIDC_MAC").val("");
    $("#txt_provinciaInspeccionIDC_MAC").val("");
    $("#txt_distritoInspeccionIDC_MAC").val("");

    $("#txt_urbanizacionesAfectadosProblema_IDC_MAC").val("");
    $("#txt_descripcionProblema_IDC_MAC").val("");
    mdch("#chk_agua_IDC_MAC", false);
    mdch("#chk_desague_IDC_MAC", false);
    $("#txt_descripcionProblema_IDC_MAC").val("");
    $("#txt_usuariosAfectadosProblema_IDC_MAC").val("");
    $("#txt_causasProblema_IDC_MAC").val("");
    $("#txt_idEstadoProblema_IDC_MAC").val("");
    $("#txt_descEstadoProblema_IDC_MAC").val("");

    $("#txt_fechaPrevistoInicioIDC_MAC").val("");
    $("#txt_fechaPrevistoFinalIDC_MAC").val("");
    $("#txt_idActividadEstimada").val("");
    $("#txt_materialesActividadesEstimadasIDC_MAC").val("");
    $("#txt_idTipoActividadesEstimadasIDC_MAC").val("");
    $("#txt_descTipoActividadesEstimadasIDC_MAC").val("");
    $("#txt_reposicionReparacionActividadesEstimadasIDC_MAC").val("");
    $("#txt_cantidadActividadesEstimadasIDC_MAC").val("");
    $("#txt_unidadActividadesEstimadasIDC_MAC").val("");
    $("#txt_profundidadActividadesEstimadasIDC_MAC").val("");
    $("#txt_diametroActividadesEstimadasIDC_MAC").val("");
    $("#txt_georreferenciadoActividadesEstimadasIDC_MAC").val("");
    $("#tbActividadesEstimadasIDC_MAC").clearGridData();
    actividadesEstimadasIDC_MAC = [];
    $("#tbActividadesEstimadasIDC_MAC").trigger('reloadGrid');
    $("#txt_observacionesActividadesEstimadasIDC_MAC").val("");

    discontinuidad(false);
    limpiarFormularioDiscontinuidad_IDC_MAC();

    $("#txt_accionesInmediatasProblemaIDC_MAC").val("");
    $("#txt_nombreInspectorProblemaIDC_MAC").val("");
    $("#txt_zonalEquipoProblemaIDC_MAC").val("");
    $("#txt_dniInspectorProblemaIDC_MAC").val("");
    $("#txt_celularInspectorProblemaIDC_MAC").val("");
    $("#txt_codigoInspectorProblemaIDC_MAC").val("");
}
function limpiarFormularioDiscontinuidad_IDC_MAC() {
    mdch("#chk_interrupcionServicioAgua_IDC_MAC", false);
    mdch("#chk_afectadosUrbanizaciones_IDC_MAC", false);
    mdch("#chk_afectadosEstablecimientos_IDC_MAC", false);
    $("#txt_descripcionAfectadosIDC_MAC").val("");
    $("#txt_presionPsiIDC_MAC").val("");
    $("#txt_mcaIDC_MAC").val("");
    $("#txt_horasAntesIDC_MAC").val("");
    $("#txt_horasActualIDC_MAC").val("");
    mdch("#rd_interrupcionImprevistaIDC_MAC", false);
    mdch("#rd_interrupcionProgramadaIDC_MAC", false);
    $("#txt_fechaInicioIDC_MAC").val("");
    $("#txt_fechaFinIDC_MAC").val("");
    $("#txt_horaInicioIDC_MAC").val("");
    $("#txt_horaFinIDC_MAC").val("");
    $("#txt_periodoIDC_MAC").val("");
    mdch("#rd_interrupcionMasSeisHorasIDC_MAC", false);
    mdch("#rd_interrupcionMasDieciochoHorasIDC_MAC", false);
    $("#txt_m3diaIDC_MAC").val("");
    $("#txt_numeroCisternasIDC_MAC").val("");
    $("#txt_capacidadCisternasIDC_MAC").val("");
}
function crearTablaActividadesEstimadasIDC_MAC() {
    $("#tbActividadesEstimadasIDC_MAC").jqGrid({
        datatype: "local",
        height: 'auto',
        width: '680',
        rownumbers: true,
        rowNum: 15,
        rowList: [15],
        colNames: ['ID', 'Materiales/Equipo*', 'Id Tipo', 'Tipo', 'Trabajo', 'Cantidad', 'Unidad', 'Profundidad', 'Di&aacute;metro', 'Georreferenciado', 'Eliminar'],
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
                name: 'materiales',
                index: 'materiales',
                width: 120,
                align: 'left',
                search: true
            },
            {
                name: 'idTipo',
                index: 'idTipo',
                width: 65,
                align: 'left',
                search: true,
                hidden: true
            },
            {
                name: 'descripcionTipo',
                index: 'descripcionTipo',
                width: 65,
                align: 'left',
                search: true
            },
            {
                name: 'trabajo',
                index: 'trabajo',
                width: 55,
                align: 'left',
                search: true
            },
            {
                name: 'cantidad',
                index: 'cantidad',
                width: 55,
                align: 'left',
                search: true
            },
            {
                name: 'unidad',
                index: 'unidad',
                width: 65,
                align: 'left',
                search: true
            },
            {
                name: 'profundidad',
                index: 'profundidad',
                width: 65,
                align: 'left',
                search: true
            },
            {
                name: 'diametro',
                index: 'diametro',
                width: 65,
                align: 'left',
                search: true
            },
            {
                name: 'georreferenciado',
                index: 'georreferenciado',
                width: 65,
                align: 'left',
                search: true
            },
            {
                name: 'eliminar',
                index: 'eliminar',
                width: 40,
                align: 'center',
                search: false
            }
        ],
        pager: "#p_tbActividadesEstimadasIDC_MAC",
        viewrecords: true,
        caption: "DETALLE DE ACTIVIDADES ESTIMADAS PARA SOLUCI&Oacute;N DE PROBLEMA   *(Tuber&iacute;as de v&aacute;lvulas, buzones, otros)"
    });
    $.addBtnImprimir("#tbActividadesEstimadasIDC_MAC");
}
function cargarAgregarActividadEstimada() {
    var campos = [
        {
            id: "#txt_materialesActividadesEstimadasIDC_MAC",
            descripcion: "MATERIALES"
        },
        {
            id: "#txt_idTipoActividadesEstimadasIDC_MAC",
            descripcion: "TIPO"
        },
        {
            id: "#txt_reposicionReparacionActividadesEstimadasIDC_MAC",
            descripcion: "REPOSICI&Oacute;N_O_REPARACI&Oacute;N"
        },
        {
            id: "#txt_cantidadActividadesEstimadasIDC_MAC",
            descripcion: "CANTIDAD"
        },
        {
            id: "#txt_unidadActividadesEstimadasIDC_MAC",
            descripcion: "UNIDAD"
        },
        {
            id: "#txt_profundidadActividadesEstimadasIDC_MAC",
            descripcion: "PROFUNDIDAD"
        },
        {
            id: "#txt_diametroActividadesEstimadasIDC_MAC",
            descripcion: "DI&Aacute;METRO"
        },
        {
            id: "#txt_georreferenciadoActividadesEstimadasIDC_MAC",
            descripcion: "GEORREFRENCIADO"
        }
    ];
    var mensaje = evaluarCamposVacios(campos, null, true);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeIDC_MAC").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        gotoHead();
    } else {
        agregarActividadEstimada_IDC_MAC();
    }
}
var actividadesEstimadasIDC_MAC = [];
function agregarActividadEstimada_IDC_MAC() {
    var nuevaActividadEstimada = new Object();
    if ($("#txt_idActividadEstimada").val() == "" || $("#txt_idActividadEstimada").val() == undefined) {
        nuevaActividadEstimada.id = -1; //
    } else {
        nuevaActividadEstimada.id = $("#txt_idActividadEstimada").val();
    }
    nuevaActividadEstimada.materiales = esn($.trim($("#txt_materialesActividadesEstimadasIDC_MAC").val()));
    nuevaActividadEstimada.idTipo = esn($.trim($("#txt_idTipoActividadesEstimadasIDC_MAC").val()));
    nuevaActividadEstimada.descripcionTipo = esn($.trim($("#txt_descTipoActividadesEstimadasIDC_MAC").val()));
    nuevaActividadEstimada.trabajo = esn($.trim($("#txt_reposicionReparacionActividadesEstimadasIDC_MAC").val()));
    nuevaActividadEstimada.cantidad = esn($.trim($("#txt_cantidadActividadesEstimadasIDC_MAC").val()));
    nuevaActividadEstimada.unidad = esn($.trim($("#txt_unidadActividadesEstimadasIDC_MAC").val()));
    nuevaActividadEstimada.profundidad = esn($.trim($("#txt_profundidadActividadesEstimadasIDC_MAC").val()));
    nuevaActividadEstimada.diametro = esn($.trim($("#txt_diametroActividadesEstimadasIDC_MAC").val()));
    nuevaActividadEstimada.georreferenciado = esn($.trim($("#txt_georreferenciadoActividadesEstimadasIDC_MAC").val()));
    actividadesEstimadasIDC_MAC.push(nuevaActividadEstimada);
    agregarNuevaActividadEnTabla_IDC_MAC(actividadesEstimadasIDC_MAC);
    $("#mensajeIDC_MAC").html("");
    limpiarFormularioActividadEstimada_IDC_MAC();
    adcoui("#btnGuardarIDC_MAC", true);
}
function limpiarFormularioActividadEstimada_IDC_MAC() {
    $("#txt_idActividadEstimada").val("");
    $("#txt_materialesActividadesEstimadasIDC_MAC").val("");
    $("#txt_idTipoActividadesEstimadasIDC_MAC").val("");
    $("#txt_descTipoActividadesEstimadasIDC_MAC").val("");
    $("#txt_reposicionReparacionActividadesEstimadasIDC_MAC").val("");
    $("#txt_cantidadActividadesEstimadasIDC_MAC").val("");
    $("#txt_unidadActividadesEstimadasIDC_MAC").val("");
    $("#txt_profundidadActividadesEstimadasIDC_MAC").val("");
    $("#txt_diametroActividadesEstimadasIDC_MAC").val("");
    $("#txt_georreferenciadoActividadesEstimadasIDC_MAC").val("");
}
function agregarNuevaActividadEnTabla_IDC_MAC(data) {
    $("#tbActividadesEstimadasIDC_MAC").clearGridData();
    for (var i in data) {
        data[i].eliminar = '<button onclick="eliminarActividadEstimada_IDC_MAC(' + i + ');" class="btnEliminarActividadIDC_MAC"><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>';
    }
    $("#tbActividadesEstimadasIDC_MAC").jqGrid('setGridParam', {
        data: data
    });
    $("#tbActividadesEstimadasIDC_MAC").trigger('reloadGrid');
    $(".btnEliminarActividadIDC_MAC").button();
    $("#txt_materialesActividadesEstimadasIDC_MAC").focus();
}

function eliminarActividadEstimada_IDC_MAC(indice) {
    actividadesEstimadasIDC_MAC.splice(indice, 1);
    $("#tbActividadesEstimadasIDC_MAC").clearGridData();
    //actualizar indice de eliminar actividades
    for (var i = 0; i < actividadesEstimadasIDC_MAC.length; i++) {
        actividadesEstimadasIDC_MAC[i].eliminar = '<button onclick="eliminarActividadEstimada_IDC_MAC(' + i + ');" class="btnEliminarActividadIDC_MAC"><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>';
    }
    $("#tbActividadesEstimadasIDC_MAC").setDataJQrid(actividadesEstimadasIDC_MAC);
    $("#tbActividadesEstimadasIDC_MAC").trigger('reloadGrid');
    $(".btnEliminarActividadIDC_MAC").button();
}
function editarActividadEstimada_IDC_MAC(indice) {
    $("#txt_idActividadEstimada").val(actividadesEstimadasIDC_MAC[indice].id);
    $("#txt_materialesActividadesEstimadasIDC_MAC").val(actividadesEstimadasIDC_MAC[indice].materiales);
    $("#txt_idTipoActividadesEstimadasIDC_MAC").val(actividadesEstimadasIDC_MAC[indice].idTipo);
    $("#txt_descTipoActividadesEstimadasIDC_MAC").val(actividadesEstimadasIDC_MAC[indice].descripcionTipo);
    $("#txt_reposicionReparacionActividadesEstimadasIDC_MAC").val(actividadesEstimadasIDC_MAC[indice].trabajo);
    $("#txt_cantidadActividadesEstimadasIDC_MAC").val(actividadesEstimadasIDC_MAC[indice].cantidad);
    $("#txt_unidadActividadesEstimadasIDC_MAC").val(actividadesEstimadasIDC_MAC[indice].unidad);
    $("#txt_profundidadActividadesEstimadasIDC_MAC").val(actividadesEstimadasIDC_MAC[indice].profundidad);
    $("#txt_diametroActividadesEstimadasIDC_MAC").val(actividadesEstimadasIDC_MAC[indice].diametro);
    $("#txt_georreferenciadoActividadesEstimadasIDC_MAC").val(actividadesEstimadasIDC_MAC[indice].georreferenciado);
    actividadesEstimadasIDC_MAC.splice(indice, 1);
    agregarNuevaActividadEnTabla_IDC_MAC(actividadesEstimadasIDC_MAC);
    adcoui(".btnEditar_IDC_MAC", false);
    adcoui("#btnGuardarIDC_MAC", false);
}

function habilitarPrestanas_IDC_MAC(opcion) {
    if (opcion) {
        $('#tabsIDC_MAC').tabs({disabled: false});
    }
    else {
        $('#tabsIDC_MAC').tabs({disabled: [1, 2, 3, 4, 5, 6]});
    }
}
function saltosSiguientes_IDC_MAC() {
    saltoSiguiente("#txt_fechaInspeccionIDC_MAC", "#txt_horaInspeccionIDC_MAC");
    saltoSiguiente("#txt_fechaPrevistoInicioIDC_MAC", "#txt_fechaPrevistoFinalIDC_MAC");
    saltoSiguiente("#txt_fechaPrevistoFinalIDC_MAC", "#txt_materialesActividadesEstimadasIDC_MAC");
    
    saltoSiguiente("#txt_materialesActividadesEstimadasIDC_MAC", "#txt_idTipoActividadesEstimadasIDC_MAC");
    saltoSiguiente("#txt_idTipoActividadesEstimadasIDC_MAC", "#txt_reposicionReparacionActividadesEstimadasIDC_MAC");
    saltoSiguiente("#txt_reposicionReparacionActividadesEstimadasIDC_MAC", "#txt_cantidadActividadesEstimadasIDC_MAC");
    saltoSiguiente("#txt_cantidadActividadesEstimadasIDC_MAC", "#txt_unidadActividadesEstimadasIDC_MAC");
    saltoSiguiente("#txt_unidadActividadesEstimadasIDC_MAC", "#txt_profundidadActividadesEstimadasIDC_MAC");
    saltoSiguiente("#txt_profundidadActividadesEstimadasIDC_MAC", "#txt_diametroActividadesEstimadasIDC_MAC");
    saltoSiguiente("#txt_diametroActividadesEstimadasIDC_MAC", "#txt_georreferenciadoActividadesEstimadasIDC_MAC");
    saltoSiguiente("#txt_georreferenciadoActividadesEstimadasIDC_MAC", "#btnAgregarActividadIDC_MAC");
    saltoSiguiente("#txtNumProblemaIDC_MAC", "#btnBuscarProblemaIDC_MAC", 'num');
    
    saltoSiguiente("#txt_presionPsiIDC_MAC", "#txt_mcaIDC_MAC");
    saltoSiguiente("#txt_mcaIDC_MAC", "#txt_horasAntesIDC_MAC");
    saltoSiguiente("#txt_horasAntesIDC_MAC", "#txt_horasActualIDC_MAC");
    saltoSiguiente("#txt_horasActualIDC_MAC", "#rd_interrupcionImprevistaIDC_MAC");
    saltoSiguiente("#rd_interrupcionImprevistaIDC_MAC", "#txt_fechaInicioIDC_MAC");
    saltoSiguiente("#txt_fechaInicioIDC_MAC", "#txt_fechaFinIDC_MAC");
    saltoSiguiente("#txt_fechaFinIDC_MAC", "#txt_horaInicioIDC_MAC");
    saltoSiguiente("#txt_horaInicioIDC_MAC", "#txt_horaFinIDC_MAC");
    saltoSiguiente("#txt_horaFinIDC_MAC", "#txt_periodoIDC_MAC");
    saltoSiguiente("#txt_periodoIDC_MAC", "#rd_interrupcionMasSeisHorasIDC_MAC");
    saltoSiguiente("#rd_interrupcionMasSeisHorasIDC_MAC", "#txt_m3diaIDC_MAC");
    saltoSiguiente("#txt_m3diaIDC_MAC", "#txt_numeroCisternasIDC_MAC");
    saltoSiguiente("#txt_numeroCisternasIDC_MAC", "#txt_capacidadCisternasIDC_MAC");
}
