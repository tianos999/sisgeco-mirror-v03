/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

var tablaRecibosIDC_MAC = "#listaRecibosIDC_MAC";
var tablaPruebasIDC_MAC = "#listaPruebasIDC_MAC";
//var listaTipoReclamoParticularComercialRF=[];
//var listaTipoReclamoParticularComercialNRF=[];
var flagIdReclamoCargadoOk;
var listasTipoSolicitante = [];
var listasTipoSolicitanteAux = [];
var tipoDocumento_DNI = "1";
var idTipoProblemaReclamo_RF = "2";
var datosProblemaRRDP;
var botonEnEstadoVerificar = true;
function inicializar_mac_inspeccionDeCampo() {
    /*crearComponentesIDC_MAC(listas);
     asignarEventosIDC_MAC();
     formReady();
     
     buscaEscogeDocumento({
     input:"#txtNumProblemaIDC_MAC",
     btn:"#btnBuscarProblemaIDC_MAC",
     tipo:TIPO_DOC_BED.PROBLEMA
     });
     
     buscaEscogeSuministro({
     input:"#txtNumInsRRDPS_Mac",
     btn:"#btnBuscarSuministroRRDPS_Mac"
     });*/
    $("#tabsIDC_MAC").tabs('select', 0);
    $('#tabsIDC_MAC').tabs({
        //enabled: [1,2,3,4,5]
        // disabled: [1,2,3,4,5]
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
    //estilizaBoton(".btnEliminarActividadIDC_MAC", BTN.ELIMINAR);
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
//limpiarDatosRRDP_Mac();
    var dataPost = {
        numProblema: numProblema
    };
    var exito = false;
    ajaxGeneral("buscarDatosProblemaOperacionalAlcanceGeneral.htm", dataPost, function () {
        //limpiarDatosIDC_MAC();
        //$("#txtHHNumProblemaIDC_MAC").val("");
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

            /*
             var suministroHeader = dataProblema.suministroHeader;
             var problema = dataProblema.problema;
             var predioSuministro = dataProblema.predioSuministro;
             var recibos = dataProblema.listaReciboFacturacion;
             var categorias = dataProblema.listaCategorias;
             var categoriaSuministro = getCategoriasFromListTO(categorias);
             llenarCabeceraReclamoIDC_MAC(suministroHeader, problema.dniSolicitante);
             llenarFichaReclamoIDC_MAC(problema);
             llenarFichaSolicitanteIDC_MAC(problema, suministroHeader);
             if (predioSuministro != null)
             llenarFichaPredioSuministroIDC_MAC(predioSuministro);
             if (predioSuministro != null)
             llenarFichaDomicilioProcesalIDC_MAC(predioSuministro);
             //llenarFichaPruebasIDC_MAC(suministroHeader); no hay nada que llenar
             llenarFichaRecibosIDC_MAC(recibos);
             $("#txtHHIdDocumentoTitularSumiIDC_MAC").val((suministroHeader != null) ? suministroHeader.dni_cliente : "");
             $("#txtHHFlagRequiereInspeccion").val(problema.flagRequiereInspeccion);
             $("#txtDescCategoriaIDC_MAC").html(categoriaSuministro);
             $(".infoReclamo_RRDPI_Mac").attr("disabled", false);
             //adcoui("#btnBuscarClienteSoliRRDPS_Mac",false);
             $('#tabsIDC_MAC').tabs({
             disabled: false
             });
             if (flagIdReclamoCargadoOk === true) {
             setMensaje("#mensajeIDC_MAC", mensaje, 2);
             adcoui("#btnRegistrarIDC_MAC", true);
             $("#txtFundamentoReclamo_RRDPI_Mac").focus();
             } else
             $("#txtNumProblemaIDC_MAC").focus();*/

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
    // $.addFuncBuscar("#tbActividadesEstimadasIDC_MAC");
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
        //$("#dialog-ConfirmaAgregarActividadEstimada_IDC_MAC").dialog("open");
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
//console.log(data[i].fecha_fin);
        /*if (data[i].fecha_fin == undefined) {
         data[i].fecha_fin = "";
         }*/
        data[i].eliminar = '<button onclick="eliminarActividadEstimada_IDC_MAC(' + i + ');" class="btnEliminarActividadIDC_MAC"><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>';
    }
    $("#tbActividadesEstimadasIDC_MAC").jqGrid('setGridParam', {
        data: data
    });
    $("#tbActividadesEstimadasIDC_MAC").trigger('reloadGrid');
    $(".btnEliminarActividadIDC_MAC").button();
    //estilizaBoton(".btnEliminarActividadIDC_MAC", BTN.ELIMINAR);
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
    //estilizaBoton(".btnEliminarActividadIDC_MAC", BTN.ELIMINAR);
}
function editarActividadEstimada_IDC_MAC(indice) {
//$("#txtIdCorrVistaActividad_PMYOD_OPE").val(indice + 1);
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
/*
 //abajo no se usa aun
 function crearComponentesIDC_MAC(listas) {
 //listasTipoReclamoComercialRF=listas.tipoReclamoComercialRF;
 //listasTipoReclamoComercialNRF=listas.tipoReclamoComercialNRF;
 listasTipoSolicitante = listas.tipoSolicitante;
 listasTipoSolicitanteAux = listasTipoSolicitante.slice();
 listasTipoSolicitanteAux.shift();
 
 $("#btnBuscarProblemaIDC_MAC").button();
 $("#btnRecargarIDC_MAC").button();
 $("#btnRegistrarIDC_MAC").button();
 $("#btnDescargarIDC_MAC").button();
 $("#btnAceptarDirRRDPDOPR_Mac").button();
 $("#btnAgregarIDC_MAC").button();
 $("#btnBuscarClienteSoliRRDPS_Mac").button();
 $("#btnBuscarSuministroRRDPS_Mac").button();
 
 estilizaBoton("#btnBuscarProblemaIDC_MAC", BTN.BUSCAR);
 estilizaBoton("#btnRecargarIDC_MAC", BTN.ACTUALIZAR_RECARGAR);
 estilizaBoton("#btnRegistrarIDC_MAC", BTN.GUARDAR);
 estilizaBoton("#btnDescargarIDC_MAC", BTN.DESCARGAR_ARCHIVO);
 estilizaBoton("#btnAceptarDirRRDPDOPR_Mac", BTN.ACEPTAR);
 estilizaBoton("#btnAgregarIDC_MAC", BTN.AGREGAR);
 estilizaBoton("#btnBuscarClienteSoliRRDPS_Mac", BTN.BUSCAR);
 estilizaBoton("#btnBuscarSuministroRRDPS_Mac", BTN.BUSCAR);
 
 saltoSiguiente("#txtNombresSoliRRDPS_Mac", "#txtApePatSoliRRDPS_Mac");
 saltoSiguiente("#txtApePatSoliRRDPS_Mac", "#txtApeMatSoliRRDPS_Mac");
 saltoSiguiente("#txtApeMatSoliRRDPS_Mac", "#txtTelCellSoliRRDPS_Mac");
 saltoSiguiente("#txtTelCellSoliRRDPS_Mac", "#txtTelFijoSoliRRDPS_Mac");
 saltoSiguiente("#txtTelFijoSoliRRDPS_Mac", "#txtEmailRRDPS_Mac");
 saltoSiguiente("#txtEmailRRDPS_Mac", "#tPredioSuministroIDC_MAC", null, null, function () {
 if (!valida_email($("#txtEmailRRDPS_Mac").val())) {
 $("#lblMsjeEmailRRDPS_Mac").html("EMAIL NO V&Aacute;LIDO");
 $("#txtEmailRRDPS_Mac").focus();
 return;
 } else {
 $("#lblMsjeEmailRRDPS_Mac").html("");
 }
 });
 saltoSiguiente("#txtRazSocialSoliRRDPS_Mac", "#txtTelCellSoliRRDPS_Mac");
 
 saltoSiguiente("#txtNumInsRRDPS_Mac", "#btnBuscarSuministroRRDPS_Mac");
 saltoSiguiente("#txtPruebaIDC_MAC", "#btnAgregarIDC_MAC");
 
 //    saltoSiguiente("#txtPruebaIDC_MAC", "#btnAgregarIDC_MAC");
 saltoSiguiente("#txtIdTipoSolicitanteRRDPS_Mac", "#txtIdTipoDocSoliRRDPS_Mac");
 //saltoSiguiente("#txtIdTipoDocSoliRRDPS_Mac", "#txtDocSoliRRDPS_Mac");
 //saltoSiguiente("#txtDocSoliRRDPS_Mac", "#txtDocSoliRRDPS_Mac");
 /*
 saltoSiguiente("#txtNombresSoliRRDPS_Mac", "#txtApePatSoliRRDPS_Mac");
 saltoSiguiente("#txtApePatSoliRRDPS_Mac", "#txtApeMatSoliRRDPS_Mac");
 saltoSiguiente("#txtApeMatSoliRRDPS_Mac", "#txtTelCellSoliRRDPS_Mac");
 saltoSiguiente("#txtTelCellSoliRRDPS_Mac", "#txtTelFijoSoliRRDPS_Mac");
 saltoSiguiente("#txtTelFijoSoliRRDPS_Mac", "#txtEmailRRDPS_Mac");
 saltoSiguiente("#txtRazSocialSoliRRDPS_Mac", "#txtTelCellSoliRRDPS_Mac");*/
/*
 saltoSiguiente("#txtOtroTipoFiliacionSoliRR_Mac", "#txtMotivoRR_Mac");
 saltoSiguiente("#txtMotivoRR_Mac", "#txtCantCuotasRR_Mac");
 saltoSiguiente("#txtOtroTipoCalidadSoliRR_Mac", "#chk_cate_dom1RR_Mac");
 saltoSiguiente("#txtIdTipReclamo_RRI", "#txtIdModAtencion_RR");
 saltoSiguiente("#txtMznRRDOPR_Mac","#txtLoteRRDOPR_Mac");
 saltoSiguiente("#txtLoteRRDOPR_Mac","#txtNumeroRRDOPR_Mac");
 saltoSiguiente("#txtNumeroRRDOPR_Mac","#btnAceptarDirRRDOPR_Mac");
 saltoSiguiente("#txtPruebaReclPrue_Mac", "#btnAgregarPrbReclPrue_Mac");
 saltoSiguiente("#txtFundamentoReclamo_RR", "#chkCartilla_RR");
 saltoSiguiente("#chkCartilla_RR", "#chkRequiereContrastacion_RR");
 saltoSiguiente("#chkRequiereContrastacion_RR","#btnRecargarRR_Mac");
 */
/*
 limitarCajaTexto("#txtFundamentoReclamo_RRDPI_Mac", 1024);
 
 crearDialogMensajeConfirmacion("#dialog-registrarIDC_MAC", null, function () {
 registrarReclamoIDC_MAC();
 $("#dialog-registrarIDC_MAC").dialog("close");
 }, null, "&#191; SEGURO QUE DESEA REGISTRAR EL RECLAMO?");
 
 //cargaDataAutoCompTipoSolicitante(listas.tipoSolicitante);
 
 cargaDatosCliente([listas.tipoDocSolicitante[0]], "#txtIdTipoDocSoliRRDPS_Mac", "#txtDescTipoDocSoliRRDPS_Mac", "#txtDocSoliRRDPS_Mac", "#btnBuscarClienteSoliRRDPS_Mac", "#mensajeIDC_MAC", ".clDocCliSoliISS_RRDPS_Mac", ".clDatCliSoliISS_RRDPS_Mac",
 function () {
 },
 function (cliente, tipoDoc) {
 cliente.nombresSolicitante = cliente.nombreCliente;
 cliente.celularSolicitante = cliente.celularCliente;
 cliente.telefonoSolicitante = cliente.telefonoCliente;
 cliente.emailSolicitante = cliente.emailCliente;
 llenarDatosSolicitanteIDC_MAC(cliente, tipoDoc);
 },
 function (tipoDoc) {
 var estado = tipoDoc == 2;
 $("#txtNombresSoliRRDPS_Mac").attr("disabled", estado);
 $("#txtApePatSoliRRDPS_Mac").attr("disabled", estado);
 $("#txtApeMatSoliRRDPS_Mac").attr("disabled", estado);
 $("#txtRazSocialSoliRRDPS_Mac").attr("disabled", !estado);
 if (estado) {
 $("#txtRazSocialSoliRRDPS_Mac").focus();
 } else {
 $("#txtNombresSoliRRDPS_Mac").focus();
 }
 }, ".trPersonaSoliRRDPS_Mac", ".trInstitucionSoliRRDPS_Mac");
 $("#tabsIDC_MAC").tabs('select', 0);
 $('#tabsIDC_MAC').tabs({
 //enabled: [1,2,3,4,5]
 // disabled: [1,2,3,4,5]
 });
 cargaDataAutoComp(listas.listaTipoProblema, "#txtIdTipoProblema_RRDPI_Mac", "#txtDesTipoProblema_RRDPI_Mac", "#txtIdProblema_RRDPI_Mac",
 function (idTipoProblema) {
 getListaReclamoProblemaPorTipo(RECLAMO_PROBLEMA.PROBLEMA, idTipoProblema, "#txtIdProblema_RRDPI_Mac", "#txtDesProblema_RRDPI_Mac", "#txtIdModAtencion_RRDPI_Mac", null);
 }, 1, '9010'
 );
 crearTablaRecibosIDC_MAC();
 crearTablaPruebasIDC_MAC();
 }
 function asignarEventosIDC_MAC() {
 saltoSiguiente("#txtNumProblemaIDC_MAC", "#btnBuscarProblemaIDC_MAC", 'num');
 $("#btnBuscarProblemaIDC_MAC").click(function () {
 buscarProblemaIDC_MAC();
 });
 $("#btnRecargarIDC_MAC").click(function () {
 cargaDinamicoComercial($("#idFlujoIDC_MAC").val(), "recargar", "#divPadreIDC_MAC");
 });
 $("#btnRegistrarIDC_MAC").click(function () {
 verificarDatosIDC_MAC();
 });
 
 $("#chkMismaProvDistRRDPDOPR_Mac").change(function () {
 evaluarCambioChkPDPredRRDPDOPR_Mac();
 });
 $("#btnAceptarDirRRDPDOPR_Mac").click(function () {
 var comp = [{
 id: "#txtNumZonaRRDPDOPR_Mac",
 descripcion: "ZONA"
 }, {
 id: "#txtNumViaRRDPDOPR_Mac",
 descripcion: "V&Iacute;A"
 }];
 var mensaje = evaluarCamposVacios(comp);
 if ($.trim(mensaje).length != 0) {
 $("#mensajeIDC_MAC").html("<span class='lbFracaso'>CAMPOS FALTANTES EN PREDIO: " + mensaje + "</span>");
 }
 else
 {
 var rptaDir = evaluaDireccion($("#txtTipoZonaRRDPDOPR_Mac").val(), $("#txtDescZonaRRDPDOPR_Mac").val(), $("#txtTipoViaRRDPDOPR_Mac").val(),
 $("#txtDescViaRRDPDOPR_Mac").val(), $("#txtMznRRDPDOPR_Mac").val(), $("#txtLoteRRDPDOPR_Mac").val(), $("#txtNumeroRRDPDOPR_Mac").val());
 if (rptaDir.error != null) {
 $("#mensajeIDC_MAC").html("<span class='lbFracaso'>PREDIO:  " + rptaDir.error + "</span>");
 $("#txtDirRRDPDOPR_Mac").val("");
 } else {
 if (rptaDir.dir != null) {
 $("#mensajeIDC_MAC").html("");
 $("#txtDirRRDPDOPR_Mac").val(rptaDir.dir);
 }
 }
 }
 });
 $("#btnAgregarIDC_MAC").click(function () {
 agregarPruebaIDC_MAC();
 });
 $("#btnBuscarSuministroRRDPS_Mac").click(function () {
 if (!botonEnEstadoVerificar) {
 $("#txtNumInsRRDPS_Mac").attr("readonly", false);
 $("#txtNumInsRRDPS_Mac").focus();
 $("#btnBuscarSuministroRRDPS_Mac").attr("value", "Verificar");
 botonEnEstadoVerificar = true;
 }
 else
 verificarNumSuministroIDC_MAC();
 });
 $("#btnDescargarIDC_MAC").click(function () {
 var numReclamo = $("#txtHHNumReclamoIDC_MAC").val();
 //Desde la impresion de reporte se consultara los parametros
 //var flagRequiereInspeccion=$("#txtHHFlagRequiereInspeccion").val();
 //(var flagReclamoRelativoFacturacion = getReclamoRelativoFacturacionIDC_MAC();
 $.download('GenerarRepMacReclamo.htm', 'filename=reporte&format=pdf&idCorrReclamo=' + numReclamo, "btnDescargarIDC_MAC", "mensajeIDC_MAC", "GENERANDO REPORTE RECLAMO",
 "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
 });
 
 cargaDataListAuto(getListaManzanasMunicipalesIDC_MAC(), "#datalistManzanasMuniIDC_MAC", "#txtMznRRDPDOPR_Mac", "#txtLoteRRDPDOPR_Mac", "8054", function () {
 verificarCambiosAC("#txtMznRRDPDOPR_Mac", ["#txtDirRRDPDOPR_Mac"]);
 });
 }
 function formReady() {
 $("#txtNumProblemaIDC_MAC").focus();
 adcoui("#btnBuscarProblemaIDC_MAC", true);
 adcoui("#btnRegistrarIDC_MAC", false);
 adcoui("#btnDescargarIDC_MAC", false);
 adcoui("#btnBuscarClienteSoliRRDPS_Mac", false);
 $(".css_contrastacion_IDC_MAC").hide();
 $("#txtDesTipoProblema_RRDPI_Mac").val("");
 $("#txtDesProblema_RRDPI_Mac").val("");
 $("#txtDesModAtencion_RRDPI_Mac").val("");
 $(".infoReclamo_RRDPI_Mac").val("");
 $(".clDocCliSoliISS_RRDPS_Mac").attr("disabled", false);
 $(".clDocCliSoliISS_RRDPS_Mac").val("");
 $(".clDatCliSoliISS_RRDPS_Mac").val("");
 $(".clDirPredioSuministroRRDPDP_Mac").val("");
 $(".clDirPredioSuministroIDC_MAC").val("");
 $("#txtIdTipoSolicitanteRRDPS_Mac").val("");
 $("#txtDescTipoSolicitanteRRDPD_Mac").val("");
 $("#txtNumInsRRDPS_Mac").val("");
 adcoui("#btnBuscarSuministroRRDPS_Mac", false);
 //$(".infoReclamo_RRDPI_Mac").attr("disabled", true);//datos solo cargados
 $("#txtHNumInscripcionIDC_MAC").html("");
 $("#txtHCodCatIDC_MAC").html("");
 $("#txtHNombreIDC_MAC").html("");
 $("#txtHDirIDC_MAC").html("");
 $("#txtHDescTiposervicioIDC_MAC").html("");
 $("#txtHDescTipoSolicitanteIDC_MAC").html("");
 $("#txtMontoAReclamarIDC_MAC").html("0.00");
 $("#txtMontoAConvenirTIDC_MAC").html("0.00");
 $("#txtCantRecibosIDC_MAC").html("0");
 $("#txtHNumReclamoIDC_MAC").html("POR GENERAR");
 $("#txtHHNumReclamoIDC_MAC").val("");
 $("#txtPruebaIDC_MAC").val("");
 gotoHead();
 setMensaje("#mensajeIDC_MAC", "INGRESE NUMERO DE PROBLEMA", 1);
 $(tablaRecibosIDC_MAC).clearGridData();
 $(tablaPruebasIDC_MAC).clearGridData();
 }
 function buscarProblemaIDC_MACsss() {
 var numProblema = $.trim($('#txtNumProblemaIDC_MAC').val());
 var solonum = /[^0-9]/;
 if ($.trim(numProblema) == '' || numProblema.match(solonum) || $.trim(numProblema) == '-1') {
 $("#txtNumProblemaIDC_MAC").focus();
 return;
 }
 limpiarDatosIDC_MAC();
 formReady();
 
 
 }
 function llenarCabeceraReclamoIDC_MAC(suministroHeader, dniSolicitante) {
 if (suministroHeader != null) {
 $("#txtHNumInscripcionIDC_MAC").html(suministroHeader.numInscripcion);
 $("#txtHDescTiposervicioIDC_MAC").html(suministroHeader.descTipoServicio);
 $("#txtHDescTipoSolicitanteIDC_MAC").html(esElTitular(suministroHeader.dni_cliente, dniSolicitante) ? "TITULAR" : "NO TITULAR");
 $("#txtHNombreIDC_MAC").html(suministroHeader.nombreCliente);
 $("#txtHCodCatIDC_MAC").html(suministroHeader.codCatastral);
 $("#txtHDirIDC_MAC").html(suministroHeader.direccionPredio);
 } else {
 $("#txtHNumInscripcionIDC_MAC").html("S/N");
 $("#txtHDescTipoSolicitanteIDC_MAC").html("SIN TITULAR");
 }
 }
 function llenarFichaReclamoIDC_MAC(problema) {
 //idTipoReclamoT 1) Comercial NRF 2) Comercial RF 3) Operacional 4) General
 $("#txtHHNumProblemaIDC_MAC").val(problema.idCorrTbProblemas);
 //$("#txtIdTipoProblema_RRDPI_Mac").val(problema.idTipoReclamoT);
 //$("#txtDesTipoProblema_RRDPI_Mac").val(problema.descripcionTipoReclamoT);        
 asignarValorAC("#txtIdTipoProblema_RRDPI_Mac", "#txtDesTipoProblema_RRDPI_Mac", problema.idTipoProblemaT,
 function (idTipoProblema) {
 getListaReclamoProblemaPorTipo(RECLAMO_PROBLEMA.PROBLEMA, idTipoProblema, "#txtIdProblema_RRDPI_Mac", "#txtDesProblema_RRDPI_Mac", "#txtFundamentoReclamo_RRDPI_Mac", null, null,
 function () {
 asignarValorAC("#txtIdProblema_RRDPI_Mac", "#txtDesProblema_RRDPI_Mac", problema.idCorrTipoReclamoProblema);
 //DEspues de llenar el problema verificar si esta dentro de la nueva clasificacion
 if ($("#txtIdProblema_RRDPI_Mac").val() == "") {
 $("#btnRegistrarIDC_MAC").button("option", "disabled", true);
 setMensaje("#mensajeIDC_MAC", "NO EXISTE ID PROBLEMA " + problema.idCorrTipoReclamoProblema + " PARA EL TIPO " + problema.idTipoProblemaT, 3);
 flagIdReclamoCargadoOk = false;
 } else {
 $("#btnRegistrarIDC_MAC").button("option", "disabled", false);
 setMensaje("#mensajeIDC_MAC", "", 3);
 flagIdReclamoCargadoOk = true;
 }
 });
 });
 $("#lblPlazoAtencion_RRDPI_Mac").html(problema.plazoAtencionComoProblema + " " + problema.descTipoDiasTProblema);
 $("#lblCaracteristica_RRDPI_Mac").html(problema.flagRequiereInspeccion === true ? "GENERAR&Aacute; INSPECCI&Oacute;N" : "");
 //$("#txtIdProblema_RRDPI_Mac").val(problema.idCorrTipoReclamoProblema);
 //$("#txtDesProblema_RRDPI_Mac").val(problema.descripcionCorrTipoReclamoProblema);
 $("#txtIdModAtencion_RRDPI_Mac").val(problema.idModalidadProblemaReclamoT);
 $("#txtDesModAtencion_RRDPI_Mac").val(problema.descripcionModalidadProblemaReclamo);
 $("#txtFundamentoReclamo_RRDPI_Mac").val(problema.descripcionProblema);
 console.log(ID_TIPO_RECLAMO_PROBLEMA.CONSUMO_MEDIDO);
 if (problema.idCorrTipoReclamoProblema == ID_TIPO_RECLAMO_PROBLEMA.CONSUMO_MEDIDO || problema.idSubtipoFacturacion === ID_SUBTIPO_FACTURACION.CONSUMO_MEDIDO) {
 $(".css_contrastacion_IDC_MAC").show();
 
 } else {
 $("#chkSolicitaContrastacion_RRDPI_Mac").attr("checked", false);
 $(".css_contrastacion_IDC_MAC").hide();
 }
 if ($("#txtIdTipoProblema_RRDPI_Mac").val() == "1") {
 $("#listaRecibos_IDC_MAC").hide();
 } else {
 $("#listaRecibos_IDC_MAC").show();
 }
 
 }
 function llenarFichaSolicitanteIDC_MAC(problema, suministroHeader) {
 var tipoDoc = tipoDocumento_DNI;
 var idTipoSolicitante = "";
 var dniCliente = "";
 $(".clDocCliSoliISS_RRDPS_Mac").attr("disabled", true);
 $(".clDatCliSoliISS_RRDPS_Mac").attr("disabled", true);
 
 if (suministroHeader == null) {
 $("#txtNumInsRRDPS_Mac").val("");
 $("#txtNumInsRRDPS_Mac").attr("readonly", false);
 $("#txtNumInsRRDPS_Mac").focus();
 adcoui("#btnBuscarSuministroRRDPS_Mac", true);
 cargaDataAutoCompTipoSolicitante(listasTipoSolicitanteAux);
 } else {
 dniCliente = suministroHeader.dni_cliente;
 $("#txtNumInsRRDPS_Mac").val(suministroHeader.numInscripcion);
 $("#txtNumInsRRDPS_Mac").attr("readonly", true);
 $("#txtIdTipoSolicitanteRRDPS_Mac").focus();
 adcoui("#btnBuscarSuministroRRDPS_Mac", false);
 cargaDataAutoCompTipoSolicitante(listasTipoSolicitante);
 }
 if (esElTitular(dniCliente, problema.dniSolicitante)) {
 idTipoSolicitante = "1";
 datosProblemaRRDP = problema;
 } else {
 idTipoSolicitante = "";
 datosProblemaRRDP = null;
 //adcoui("#btnBuscarClienteSoliRRDPS_Mac", true);
 $("#txtIdTipoDocSoliRRDPS_Mac").focus();
 //$(".clDatCliSoliISS_RRDPS_Mac").attr("disabled",false);
 }
 $("#txtDocSoliRRDPS_Mac").val(problema.dniSolicitante);
 if ($.trim(problema.razonSocial).length != 0) {
 $(".trInstitucionSoliRRDPS_Mac").show();
 $("#txtRazSocialSoliRRDPS_Mac").val(problema.razonSocial);
 
 }
 verificarTipoDocCliente(tipoDoc, "#txtDocSoliRRDPS_Mac", ".trPersonaSoliRRDPS_Mac", ".trInstitucionSoliRRDPS_Mac");
 asignarValorAC("#txtIdTipoSolicitanteRRDPS_Mac", "#txtDescTipoSolicitanteRRDPD_Mac", idTipoSolicitante);
 asignarValorAC("#txtIdTipoDocSoliRRDPS_Mac", "#txtDescTipoDocSoliRRDPS_Mac", tipoDoc);
 llenarDatosSolicitanteIDC_MAC(problema)
 }
 function llenarDatosSolicitanteIDC_MAC(solicitante) {
 $("#txtNombresSoliRRDPS_Mac").val(solicitante.nombresSolicitante);
 $("#txtApePatSoliRRDPS_Mac").val(solicitante.apellidoPaterno);
 $("#txtApeMatSoliRRDPS_Mac").val(solicitante.apellidoMaterno);
 $("#txtRazSocialSoliRRDPS_Mac").val(solicitante.razonSocial);
 $("#txtTelCellSoliRRDPS_Mac").val(solicitante.telefonoSolicitante);
 $("#txtTelFijoSoliRRDPS_Mac").val(solicitante.telefonoSolicitante);
 $("#txtEmailRRDPS_Mac").val(solicitante.emailSolicitante);
 }
 function llenarFichaPredioSuministroIDC_MAC(predioSuministro) {
 $("#txtIdProvinciaRRDPDP_Mac").val(predioSuministro.idProvincia);
 $("#txtDescProvinciaRRDPDP_Mac").val(predioSuministro.descripcionProvincia);
 $("#txtIdDistritoRRDPDP_Mac").val(predioSuministro.idDistrito);
 $("#txtDescDistritoRRDPDP_Mac").val(predioSuministro.descripcionDistrito);
 $("#txtMznRRDPDP_Mac").val(predioSuministro.manzana);
 $("#txtLoteRRDPDP_Mac").val(predioSuministro.loteD);
 $("#txtNumZonaRRDPDP_Mac").val(predioSuministro.numZona);
 $("#txtTipoZonaRRDPDP_Mac").val(predioSuministro.idTipoZonaT);
 $("#txtDescZonaRRDPDP_Mac").val(predioSuministro.descripcionZona);
 $("#txtNumeroRRDPDP_Mac").val(predioSuministro.numeroMunicipal == 0 ? "" : predioSuministro.numeroMunicipal);
 $("#txtNumViaRRDPDP_Mac").val(predioSuministro.numVia);
 $("#txtTipoViaRRDPDP_Mac").val(predioSuministro.idTipoViaT);
 $("#txtDescViaRRDPDP_Mac").val(predioSuministro.descripcionVia);
 $("#txtDirRRDPDP_Mac").val(predioSuministro.direccion);
 }
 function llenarFichaDomicilioProcesalIDC_MAC(predioSuministro) {
 //Domicilio Procesal
 $("#txtIdProvinciaRRDPDOPR_Mac").val(predioSuministro.idProvincia);
 $("#txtDescProvinciaRRDPDOPR_Mac").val(predioSuministro.descripcionProvincia);
 $("#txtIdDistritoRRDPDOPR_Mac").val(predioSuministro.idDistrito);
 $("#txtDescDistritoRRDPDOPR_Mac").val(predioSuministro.descripcionDistrito);
 var idProvincia = $("#txtIdProvinciaRRDPDOPR_Mac").val();
 var idDistrito = $("#txtIdDistritoRRDPDOPR_Mac").val();
 obtenerZonas(idProvincia, idDistrito, "#txtNumZonaRRDPDOPR_Mac", "#txtTipoZonaRRDPDOPR_Mac", "#txtDescZonaRRDPDOPR_Mac", "#txtNumViaRRDPDOPR_Mac");
 obtenerVias(idProvincia, idDistrito, "#txtNumViaRRDPDOPR_Mac", "#txtTipoViaRRDPDOPR_Mac", "#txtDescViaRRDPDOPR_Mac", "#txtMznRRDPDOPR_Mac");
 }
 function llenarFichaPruebasIDC_MAC(suministroHeader) {
 
 }
 function llenarFichaRecibosIDC_MAC(recibos) {
 for (var i in recibos) {
 if (recibos[i].reciboPreferencia == "1") {//rf
 recibos[i].id = recibos[i].idCorrRecFac;
 recibos[i].montoTotal = Number(recibos[i].montoTotal).toFixed(2);
 recibos[i].montoPendiente = Number(recibos[i].montoPendiente).toFixed(2);
 recibos[i].reciboFact = recibos[i].codigoRecibo;
 recibos[i].reciboNota = "";
 } else if (recibos[i].reciboPreferencia == "3") { //nota
 recibos[i].id = recibos[i].idCorrNota;
 recibos[i].montoTotal = Number(recibos[i].montoTotalNota).toFixed(2);
 recibos[i].montoPendiente = Number(recibos[i].montoPendienteNota).toFixed(2);
 recibos[i].reciboFact = recibos[i].codigoRecibo;
 recibos[i].reciboNota = recibos[i].codigoNota;
 }
 recibos[i].estado = recibos[i].descEstadoReciboT;
 recibos[i].periodoFact = recibos[i].anioFacturacion + "-" + (recibos[i].mesFacturacion < 10 ? "0" + recibos[i].mesFacturacion : recibos[i].mesFacturacion);
 recibos[i].sel = "NO";
 }
 var cant = recibos.length - 1;
 $(tablaRecibosIDC_MAC).setDataJQrid(recibos);
 $(tablaRecibosIDC_MAC).setSelection(cant, true);
 }
 function esElTitular(dniCliente, dniSolicitante) {
 return dniCliente == dniSolicitante;
 }
 function limpiarDatosIDC_MAC() {
 
 $("#txtHHIdDocumentoTitularSumiIDC_MAC").val("");
 $(".infoReclamo_RRDPI_Mac").attr("disabled", true);
 //    $(".trParaDecJur01").hide();
 //    $(".tdEspecifique").hide();
 //    $(".trParaDecJur02").hide();
 //    $(".tdEspecifiqueCalidad").hide();
 $(".css_contrastacion_IDC_MAC").hide();
 //    $('#tabsIDC_MAC').tabs({
 //        disabled: true
 //    });
 $("#chkMismaProvDistRRDPDOPR_Mac").attr("checked", false);
 evaluarCambioChkPDPredRRDPDOPR_Mac();
 }
 function evaluarCambioChkPDPredRRDPDOPR_Mac() {
 if ($("#chkMismaProvDistRRDPDOPR_Mac").is(":checked")) {
 $(".clDirDomicilioProcesalRRDPDOPR_Mac").attr("disabled", true);
 $("#txtNumZonaRRDPDOPR_Mac").val($("#txtNumZonaRRDPDP_Mac").val());
 $("#txtTipoZonaRRDPDOPR_Mac").val($("#txtTipoZonaRRDPDP_Mac").val());
 $("#txtDescZonaRRDPDOPR_Mac").val($("#txtDescZonaRRDPDP_Mac").val());
 $("#txtNumViaRRDPDOPR_Mac").val($("#txtNumViaRRDPDP_Mac").val());
 $("#txtTipoViaRRDPDOPR_Mac").val($("#txtTipoViaRRDPDP_Mac").val());
 $("#txtDescViaRRDPDOPR_Mac").val($("#txtDescViaRRDPDP_Mac").val());
 $("#txtMznRRDPDOPR_Mac").val($("#txtMznRRDPDP_Mac").val());
 $("#txtLoteRRDPDOPR_Mac").val($("#txtLoteRRDPDP_Mac").val());
 $("#txtNumeroRRDPDOPR_Mac").val($("#txtNumeroRRDPDP_Mac").val());
 $("#txtDirRRDPDOPR_Mac").val($("#txtDirRRDPDP_Mac").val());
 $("#btnAceptarDirRRDPDOPR_Mac").button("option", "disabled", true);
 } else {
 $(".clDirDomicilioProcesalRRDPDOPR_Mac").attr("disabled", false);
 $(".clDirDomicilioProcesalRRDPDOPR_Mac").val("");
 $("#btnAceptarDirRRDPDOPR_Mac").button("option", "disabled", false);
 $("#txtNumZonaRRDPDOPR_Mac").focus();
 }
 }
 function delPruebaIDC_MAC(id) {
 $(tablaPruebasIDC_MAC).delRowData(id);
 $(tablaPruebasIDC_MAC).trigger('reloadGrid');
 $("#txtPruebaIDC_MAC").focus();
 }
 function agregarPruebaIDC_MAC() {
 var prueba = $("#txtPruebaIDC_MAC").val();
 if (prueba.length == 0) {
 setMensaje("#mensajeIDC_MAC", "INGRESE PRUEBA", 3);
 $("#txtPruebaIDC_MAC").focus();
 return;
 }
 
 var data = $(tablaPruebasIDC_MAC).getGridParam('data');
 var nextIndex = 1 + data.length;
 var btnEliminar = "<button class=\u0027btnatend\u0027 type=\u0027button\u0027 onclick='delPruebaIDC_MAC(" + nextIndex + ")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
 var obj = {
 id: nextIndex,
 descripcion: prueba.toUpperCase(),
 eliminar: btnEliminar
 };
 data.push(obj);
 $(tablaPruebasIDC_MAC).setDataJQrid(data);
 $("#txtPruebaIDC_MAC").val("");
 $("#txtPruebaIDC_MAC").focus();
 }
 function verificarDatosIDC_MAC() {
 var campos = [];
 campos = [
 {
 id: "#txtIdTipoDocSoliRRDPS_Mac",
 descripcion: "TIPO_DOCUMENTO"
 },
 {
 id: "#txtDocSoliRRDPS_Mac",
 descripcion: "DOCUMENTO"
 }
 ];
 var salida = evaluarCamposVacios(campos);
 if ($.trim(salida).length != 0) {
 setMensaje("#mensajeIDC_MAC", "CAMPOS FALTANTES EN SOLICITANTE: " + salida, 3);
 return;
 }
 campos = [
 {
 id: "#txtIdProblema_RRDPI_Mac",
 descripcion: "TIPO_RECLAMO"
 }, {
 id: "#txtFundamentoReclamo_RRDPI_Mac",
 descripcion: "FUNDAMENTO_RECLAMO"
 }, {
 id: "#txtIdModAtencion_RRDPI_Mac",
 descripcion: "MODO_ATENCI&Oacute;N"
 }
 ];
 salida = evaluarCamposVacios(campos);
 if ($.trim(salida).length != 0) {
 setMensaje("#mensajeIDC_MAC", "CAMPOS FALTANTES EN RECLAMO: " + salida, 3);
 return;
 }
 var tipoDoc = $("#txtIdTipoDocSoliRRDPS_Mac").val();
 if (tipoDoc === "2") {
 campos = [
 {
 id: "#txtRazSocialSoliRRDPS_Mac",
 descripcion: "RAZON SOCIAL"
 }
 ];
 } else {
 campos = [
 {
 id: "#txtNombresSoliRRDPS_Mac",
 descripcion: "NOMBRES"
 },
 {
 id: "#txtApePatSoliRRDPS_Mac",
 descripcion: "APELLIDO_PATERNO"
 },
 {
 id: "#txtApeMatSoliRRDPS_Mac",
 descripcion: "APELLIDO_MATERNO"
 }
 ];
 }
 var emailIsObligatorio = false;
 if ($("#txtIdModAtencion_RRDPI_Mac").val() == 3) {
 emailIsObligatorio = true;
 campos.push({
 id: "#txtEmailRRDPS_Mac",
 descripcion: "CORREO_ELECTRONICO"
 });
 }
 salida = evaluarCamposVacios(campos);
 
 if ($.trim(salida).length != 0) {
 setMensaje("#mensajeIDC_MAC", "CAMPOS FALTANTES EN SOLICITANTE: " + salida, 3);
 return;
 }
 if (emailIsObligatorio || ($.trim($("#txtEmailRRDPS_Mac").val()).length > 0)) {
 if (!valida_email($("#txtEmailRRDPS_Mac").val())) {
 salida = "";
 salida = salida + "CORREO ELECTR&Oacute;NICO NO V&Aacute;LIDO";
 $("#txtEmailRRDPS_Mac").focus();
 gotoHead();
 $("#mensajeIDC_MAC").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + salida + " </span>");
 return;
 }
 }
 campos = [{
 id: "#txtDirRRDPDOPR_Mac",
 descripcion: "DOMICILIO_PROCESAL_(LLENE_LOS_CAMPOS_NECESARIOS_Y_ACEPTE_DIRECCI&Oacute;N)"
 }];
 salida = evaluarCamposVacios(campos);
 if ($.trim(salida).length != 0) {
 setMensaje("#mensajeIDC_MAC", "CAMPOS FALTANTES EN DOMICILIO PROCESAL: " + salida, 3);
 return;
 }
 campos = [{
 id: "#txtIdTipoSolicitanteRRDPS_Mac",
 descripcion: "SOLICITANTE"
 }]
 salida = evaluarCamposVacios(campos);
 if ($.trim(salida).length != 0) {
 setMensaje("#mensajeIDC_MAC", "CAMPOS FALTANTES: " + salida, 3);
 return;
 }
 //if($("#rdoRelativoFactu_RRI").is(":checked")){
 if ($("#txtIdTipoProblema_RRDPI_Mac").val() == idTipoProblemaReclamo_RF) {
 var tieneSeleccionados = tieneElementosSeleccIDC_MAC();
 if (tieneSeleccionados == false) {
 setMensaje("#mensajeIDC_MAC", "DEBE SELECCIONAR AL MENOS UN RECIBO DE LA TABLA", 3);
 return;
 }
 }
 
 var dataList = $(tablaPruebasIDC_MAC).getGridParam('data');
 if (dataList.length === 0) {
 setMensaje("#mensajeIDC_MAC", "DEBE INGRESAR AL MENOS UNA PRUEBA", 3);
 $("#tabsIDC_MAC").tabs({
 selected: 4
 });
 $("#txtPruebaIDC_MAC").focus();
 return;
 }
 
 $("#dialog-registrarIDC_MAC").dialog("open");
 }
 function tieneElementosSeleccIDC_MAC() {
 var data = $(tablaRecibosIDC_MAC).getGridParam('data');
 var array = [];
 for (var i in data) {
 if (data[i].sel == "SI") {
 array.push(data[i].id);
 }
 }
 if (array.length > 0) {
 return true;
 }
 else {
 return false;
 }
 }
 function actualizarMontoIDC_MAC() {
 var montoTotal = 0.00;
 var listaRecibos = $(tablaRecibosIDC_MAC).getGridParam('data');
 var cantSel = 0;
 
 for (var i in listaRecibos) {
 if (listaRecibos[i].sel == "SI") {
 montoTotal = parseFloat(montoTotal) + parseFloat(listaRecibos[i].montoTotal);
 cantSel++;
 }
 }
 montoTotal = Number(montoTotal).toFixed(2);
 $("#txtMontoAReclamarIDC_MAC").html(montoTotal);
 $("#txtMontoAConvenirTIDC_MAC").html(montoTotal);
 $("#txtCantRecibosIDC_MAC").html(cantSel);
 }
 function registrarReclamoIDC_MAC() {
 var dataPost = obtenerDataAEnviarIDC_MAC();
 ajaxGeneral("registrarReclamo.htm", dataPost, function () {
 setMensaje("#mensajeIDC_MAC", "REGISTRANDO RECLAMO...", 1);
 adcoui("#btnRegistrarIDC_MAC", false);
 }, function (datar) {
 ejecutarSuccessDefault(datar, function (mensaje, data) {
 setMensaje("#mensajeIDC_MAC", mensaje, 2);
 $("#txtHNumReclamoIDC_MAC").html(data);
 $("#txtHHNumReclamoIDC_MAC").val(data);
 adcoui("#btnDescargarIDC_MAC", true);
 }, function (mensaje) {
 setMensaje("#mensajeIDC_MAC", mensaje, 3);
 adcoui("#btnRegistrarIDC_MAC", true);
 }, function (mensaje) {
 setMensaje("#mensajeIDC_MAC", mensaje, 3);
 adcoui("#btnRegistrarIDC_MAC", true);
 });
 }, function (a, b, error) {
 setMensaje("#mensajeIDC_MAC", error, 4);
 adcoui("#btnRegistrarIDC_MAC", true);
 }, function () {
 });
 }
 function obtenerDataAEnviarIDC_MAC() {
 
 var tipoDoc = $("#txtIdTipoDocSoliRRDPS_Mac").val();
 var dataListCompleta = $(tablaPruebasIDC_MAC).getGridParam('data');
 var dataList = [];
 for (var i in dataListCompleta) {
 var miObjetoPrueba = {};
 miObjetoPrueba.descripcion = dataListCompleta[i].descripcion
 dataList.push(miObjetoPrueba);
 }
 var listaRecibosFactu = $(tablaRecibosIDC_MAC).getGridParam('data');
 var recibosSelecc = [];
 if ($("#txtIdTipoProblema_RRDPI_Mac").val() == idTipoProblemaReclamo_RF) {//$("#rdoRelativoFactu_RRI").is(":checked")
 for (var i in listaRecibosFactu) {
 if (listaRecibosFactu[i].sel === "SI") {
 var miObjetoRecibo = {};
 miObjetoRecibo.id = listaRecibosFactu[i].id;
 miObjetoRecibo.reciboPreferencia = listaRecibosFactu[i].reciboPreferencia;
 miObjetoRecibo.reciboFact = listaRecibosFactu[i].reciboFact;
 miObjetoRecibo.reciboNota = listaRecibosFactu[i].reciboNota;
 miObjetoRecibo.idEstadoReciboT = listaRecibosFactu[i].idEstadoReciboT;
 miObjetoRecibo.estado = listaRecibosFactu[i].estado;
 miObjetoRecibo.periodoFact = listaRecibosFactu[i].periodoFact;
 miObjetoRecibo.fechaVencimiento = listaRecibosFactu[i].fechaVencimiento;
 miObjetoRecibo.montoTotal = listaRecibosFactu[i].montoTotal;
 miObjetoRecibo.volumenFacturado = listaRecibosFactu[i].volumenFacturado;
 recibosSelecc.push(miObjetoRecibo);
 }
 }
 }
 console.log("txtHHFlagRequiereInspeccion: " + $("#txtHHFlagRequiereInspeccion").val());
 var dataToJSON = {
 idCorrProblemaOriginal: $("#txtHHNumProblemaIDC_MAC").val(),
 idTipoReclamo: $("#txtIdProblema_RRDPI_Mac").val(),
 flag_soli_contrastacion: $("#chkSolicitaContrastacion_RRDPI_Mac").is(":checked"),
 flag_entrega_cartilla: $("#chkCartilla_RRDPI_Mac").is(":checked"),
 fundamento_reclamo: esn($("#txtFundamentoReclamo_RRDPI_Mac").val()),
 id_docu_ident_titular: $("#txtHHIdDocumentoTitularSumiIDC_MAC").val(),
 idTipoSolicitanteReclamo: $("#txtIdTipoSolicitanteIDC_MAC").val(),
 numInscripcion: $("#txtHNumInscripcionIDC_MAC").html(),
 requiereInspeccion: $("#txtHHFlagRequiereInspeccion").val(),
 objSolicitante: JSON.stringify({
 idCliente: $("#txtDocSoliRRDPS_Mac").val(),
 idTipoDocumentoT: $("#txtIdTipoDocSoliRRDPS_Mac").val(),
 apellidoPaterno: esn($("#txtApePatSoliRRDPS_Mac").val()),
 apellidoMaterno: esn($("#txtApeMatSoliRRDPS_Mac").val()),
 nombreCliente: tipoDoc == 2 ? esn($("#txtRazSocialSoliRRDPS_Mac").val()) : esn($("#txtNombresSoliRRDPS_Mac").val()),
 razon_social: tipoDoc == 2 ? esn($("#txtRazSocialSoliRRDPS_Mac").val()) : null,
 emailCliente: esn($("#txtEmailRRDPS_Mac").val(), true),
 telefonoCliente: esn($("#txtTelFijoSoliRRDPS_Mac").val()),
 celularCliente: esn($("#txtTelCellSoliRRDPS_Mac").val()),
 id_provincia: $("#txtIdProvinciaRRDPDP_Mac").val(),
 id_distrito: $("#txtIdDistritoRRDPDP_Mac").val(),
 via: ($("#txtTipoViaRRDPDP_Mac").val() + " " + $("#txtDescViaRRDPDP_Mac").val()),
 zona: ($("#txtTipoZonaRRDPDP_Mac").val() + " " + $("#txtDescZonaRRDPDP_Mac").val()),
 manzana: esn($("#txtMznRRDPDP_Mac").val()),
 lote: esn($("#txtLoteRRDPDP_Mac").val()),
 numero: esn($("#txtNumeroRRDPDP_Mac").val()),
 id_provincia_procesal: $("#txtIdProvinciaRRDPDOPR_Mac").val(),
 id_distrito_procesal: $("#txtIdDistritoRRDPDOPR_Mac").val(),
 via_procesal: ($("#txtTipoViaRRDPDOPR_Mac").val() + " " + $("#txtDescViaRRDPDOPR_Mac").val()),
 zona_procesal: ($("#txtTipoZonaRRDPDOPR_Mac").val() + " " + $("#txtDescZonaRRDPDOPR_Mac").val()),
 manzana_procesal: esn($("#txtMznRRDPDOPR_Mac").val()),
 lote_procesal: esn($("#txtLoteRRDPDOPR_Mac").val()),
 numero_procesal: esn($("#txtNumeroRRDPDOPR_Mac").val()),
 email_procesal: esn($("#txtEmailRRDPS_Mac").val(), true),
 celular_procesal: esn($("#txtTelCellSoliRRDPS_Mac").val()),
 idTipoSolicitanteReclamoT: $("#txtIdTipoSolicitanteRRDPS_Mac").val()
 }),
 pruebas: JSON.stringify(dataList),
 recibosSele: JSON.stringify(recibosSelecc)
 };
 return dataToJSON;
 }
 /*flagRequiereInspeccion lo seteamos al traer los datos
 function getFlagRequiereInspeccionIDC_MAC(){
 var ri = ($("#txtIdTipoProblema_RRDPI_Mac")==idTipoProblemaReclamo_RF)? flagRequiereInspeccion($("#txtIdProblema_RRDPI_Mac").val(), listaTipoReclamoParticularComercialRF):flagRequiereInspeccion($("#txtIdProblema_RRDPI_Mac").val(), listaTipoReclamoParticularComercialNRF);
 return ri;
 }*/
/*
 function getReclamoRelativoFacturacionIDC_MAC() {
 if ($("#txtIdTipoProblema_RRDPI_Mac").val() == idTipoProblemaReclamo_RF) {//$("#rdoRelativoFactu_RRI").is(":checked")
 return true;
 }
 return false;
 }
 function tieneElementosSeleccIDC_MAC() {
 var data = $(tablaRecibosIDC_MAC).getGridParam('data');
 var array = [];
 for (var i in data) {
 if (data[i].sel == "SI") {
 array.push(data[i].id);
 }
 }
 if (array.length > 0) {
 return true;
 }
 else {
 return false;
 }
 }
 function agregarPruebaRRPD_Mac() {
 var prueba = $("#txtPruebaIDC_MAC").val();
 if (prueba.length == 0) {
 setMensaje("#mensajeRRPD_Mac", "INGRESE PRUEBA", 3);
 $("#txtPruebaIDC_MAC").focus();
 return;
 }
 
 var data = $(tablaPruebasRRPD_Mac).getGridParam('data');
 var nextIndex = 1 + data.length;
 var btnEliminar = "<button class=\u0027btnatend\u0027 type=\u0027button\u0027 onclick='delPruebaRRPD_Mac(" + nextIndex + ")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
 var obj = {
 id: nextIndex,
 descripcion: prueba.toUpperCase(),
 eliminar: btnEliminar
 }
 data.push(obj);
 $(tablaPruebasRRPD_Mac).setDataJQrid(data);
 $("#txtPruebaIDC_MAC").val("");
 $("#txtPruebaIDC_MAC").focus();
 }
 function delPruebaRRPD_Mac(id) {
 $(tablaPruebasRRPD_Mac).delRowData(id);
 $(tablaPruebasRRPD_Mac).trigger('reloadGrid');
 $("#txtPruebaIDC_MAC").focus();
 }
 function verificarNumSuministroIDC_MAC() {
 
 if ($.trim($("#txtNumInsRRDPS_Mac").val()) != "") {
 setMensaje("#mensajeIDC_MAC", "", 0)
 ajaxGeneral("verificarNumSuministro.htm", {
 numSuministro: ($("#txtNumInsRRDPS_Mac")).val()
 },
 function () {
 adcoui("#btnBuscarSuministroRRDPS_Mac", false);
 setMensaje("#mensajeIDC_MAC", "BUSCANDO SUMINISTRO...", 1);
 },
 function (datar) {
 ejecutarSuccessDefault(datar, function (msg, data) {
 //setMensaje("#mensajeVerificarNumSuministro_SAP", msg, 0);
 var predioSuministro = JSON.parse(data);
 llenarFichaPredioSuministroIDC_MAC(predioSuministro);
 llenarFichaDomicilioProcesalIDC_MAC(predioSuministro)
 $("#mensajeIDC_MAC").html(msg);
 $("#txtNumInsRRDPS_Mac").attr("readonly", true);
 $("#txtIdTipoSolicitanteRRDPS_Mac").focus();
 $("#btnBuscarSuministroRRDPS_Mac").attr("value", "otro")
 botonEnEstadoVerificar = false;
 },
 function (msg) {
 setMensaje("#mensajeIDC_MAC", msg, 0);
 $("#txtNumInsRRDPS_Mac").focus();
 botonEnEstadoVerificar = true;
 },
 function (msg) {
 setMensaje("#mensajeIDC_MAC", msg, 0);
 $("#txtNumInsRRDPS_Mac").focus();
 botonEnEstadoVerificar = true
 });
 },
 function (a, b, errorThrow) {
 setMensaje("#mensajeIDC_MAC", errorThrow, 0);
 },
 function () {
 adcoui("#btnBuscarSuministroRRDPS_Mac", true);
 });
 
 } else {
 setMensaje("#mensajeIDC_MAC", "INGRESE UN NUMERO DE INSCRIPCION", 3)
 $("#txtNumInsRRDPS_Mac").focus();
 }
 }
 function cargaDataAutoCompTipoSolicitante(listaTipoSolicitante) {
 cargaDataAutoComp(listaTipoSolicitante, "#txtIdTipoSolicitanteRRDPS_Mac", "#txtDescTipoSolicitanteRRDPD_Mac", "#txtIdTipoSolicitanteRRDPS_Mac",
 function () {
 if ($("#txtIdTipoSolicitanteRRDPS_Mac").val() != 1) {
 $(".clDocCliSoliISS_RRDPS_Mac").attr("disabled", false);
 $(".clDatCliSoliISS_RRDPS_Mac").attr("disabled", false);
 $(".clDocCliSoliISS_RRDPS_Mac").val("");
 $(".clDatCliSoliISS_RRDPS_Mac").val("");
 $("#txtIdTipoDocSoliRRDPS_Mac").focus();
 adcoui("#btnBuscarClienteSoliRRDPS_Mac", true);
 } else {
 $(".clDocCliSoliISS_RRDPS_Mac").attr("disabled", true);
 $(".clDatCliSoliISS_RRDPS_Mac").attr("disabled", true);
 adcoui("#btnBuscarClienteSoliRRDPS_Mac", false);
 asignarValorAC("#txtIdTipoDocSoliRRDPS_Mac", "#txtDescTipoDocSoliRRDPS_Mac", tipoDocumento_DNI);
 if (datosProblemaRRDP != null) {
 $("#txtDocSoliRRDPS_Mac").val(datosProblemaRRDP.dniSolicitante);
 $("#txtNombresSoliRRDPS_Mac").val(datosProblemaRRDP.nombresSolicitante);
 $("#txtApePatSoliRRDPS_Mac").val(datosProblemaRRDP.apellidoPaterno);
 $("#txtApeMatSoliRRDPS_Mac").val(datosProblemaRRDP.apellidoMaterno);
 $("#txtRazSocialSoliRRDPS_Mac").val(datosProblemaRRDP.razonSocial);
 $("#txtTelCellSoliRRDPS_Mac").val(datosProblemaRRDP.telefonoSolicitante);
 $("#txtTelFijoSoliRRDPS_Mac").val(datosProblemaRRDP.telefonoSolicitante);
 $("#txtEmailRRDPS_Mac").val(datosProblemaRRDP.emailSolicitante);
 //$("#txtIdTipoSolicitanteRRDPS_Mac").focus();
 }
 }
 }, 1, '8011', null);
 }
 function crearTablaRecibosIDC_MAC() {
 var c = ['id', 'preferencia', 'Recibo Fact.', 'Nota', 'Estado', 'Periodo', 'Fecha Venc.', 'Monto', 'Monto Pend.', 'Volumen', '&iquest;Select?'];
 var cm = [
 {
 name: 'id',
 index: 'id',
 width: 80,
 align: 'center',
 sortable: false,
 hidden: true,
 key: true
 },
 {
 name: 'reciboPreferencia',
 index: 'reciboPreferencia',
 width: 80,
 align: 'center',
 sortable: false,
 hidden: true,
 key: true
 }, {
 name: 'reciboFact',
 index: 'reciboFact',
 width: 130,
 align: 'center',
 sortable: false
 }, {
 name: 'reciboNota',
 index: 'reciboNota',
 width: 80,
 align: 'center',
 sortable: false,
 hidden: true // NO SE VA A MOSTRAR EN LA TABLA POR QUE SOLO ENTRAN LOS RECIBOS DE FACTURACION  NO PAGAGADOS
 },
 {
 name: 'estado',
 index: 'estado',
 width: 130, //90
 align: 'center',
 sortable: false
 },
 {
 name: 'periodoFact',
 index: 'periodoFact',
 width: 90, //60
 align: 'center',
 sortable: false
 },
 {
 name: 'fechaVencimiento',
 index: 'fechaVencimiento',
 width: 90, //70
 align: 'center',
 sortable: false
 },
 {
 name: 'montoTotal',
 index: 'montoTotal',
 width: 70,
 align: 'right',
 sortable: false
 },
 {
 name: 'montoPendiente',
 index: 'montoPendiente',
 width: 70,
 align: 'right',
 sortable: false,
 hidden: true // NO SE VA A MOSTRAR EN LA TABLA POR QUE SOLO ENTRAN LOS RECIBOS DE FACTURACION  NO PAGAGADOS
 },
 {
 name: 'volumenFacturado',
 index: 'volumenFacturado',
 width: 70,
 align: 'right',
 sortable: false
 }, {
 name: 'sel',
 index: 'sel',
 width: 50,
 align: 'center',
 editable: true,
 sortable: false,
 edittype: "checkbox",
 editoptions: {
 value: "SI:NO",
 dataEvents: [dataEventsChkJqgrid(tablaRecibosIDC_MAC, {
 'id': '0',
 'reciboPreferencia': '',
 'reciboFact': '',
 'reciboNota': '',
 'estado': '',
 'periodoFact': '',
 'fechaVencimiento': '',
 'montoTotal': '',
 'montoPendiente': '',
 'sel': ''
 }, function () {
 actualizarMontoIDC_MAC();
 })]
 }
 }];
 var data = [];
 var lastSel;
 jQuery(tablaRecibosIDC_MAC).jqGrid({
 data: data,
 datatype: "local",
 url: "clientArray",
 cellsubmit: 'clientArray',
 editurl: 'clientArray',
 height: '140px',
 width: 685,
 rowNum: 100000,
 //        rownumbers: true,
 colNames: c,
 scrollrows: true,
 colModel: cm,
 pager: "#pListaRecibosIDC_MAC",
 viewrecords: true,
 sortname: 'periodoFact',
 sortorder: 'desc',
 caption: "LISTADO DE RECIBOS",
 onSelectRow: function (id) {
 if (id && id !== lastSel) {
 jQuery(tablaRecibosIDC_MAC).saveRow(lastSel, true, 'clientArray');
 jQuery(tablaRecibosIDC_MAC).editRow(id, true);
 }
 lastSel = id
 },
 groupingView: {
 groupField: ['numAuto']
 },
 shrinkToFit: false,
 pgbuttons: false,
 forceFit: false,
 pgtext: null
 });
 $(tablaRecibosIDC_MAC + " .ui-jqgrid .ui-jqgrid-bdiv").css({
 "position": "relative",
 "margin": "0em",
 padding: "0",
 "overflow-x": "hidden",
 "overflow-y": "visible",
 "text-align": "left"
 });
 $(tablaRecibosIDC_MAC).setSelection(9, false);
 $(tablaRecibosIDC_MAC).resetSelection(9);
 $.addBtnImprimir(tablaRecibosIDC_MAC);
 $("#gbox_listIDC_MAC").addClass("centro");
 }
 function crearTablaPruebasIDC_MAC() {
 jQuery(tablaPruebasIDC_MAC).jqGrid({
 datatype: "local",
 url: 'clientArray',
 cellsubmit: 'clientArray',
 height: 'auto',
 rownumbers: true,
 width: 650,
 rowNum: 5,
 rowList: [5, 10],
 caption: "LISTA DE PRUEBAS",
 colNames: ['Numero', 'Descripcion', 'Eliminar'],
 colModel: [
 {
 name: 'id',
 index: 'id',
 width: 2,
 sorttype: "int",
 align: 'center',
 hidden: true
 },
 {
 name: 'descripcion',
 index: 'descripcion',
 width: 20,
 align: 'left'
 },
 {
 name: 'eliminar',
 index: 'eliminar',
 width: 2,
 align: 'center'
 }
 ],
 pager: "#pListaPruebasIDC_MAC",
 viewrecords: true
 });
 }
 */