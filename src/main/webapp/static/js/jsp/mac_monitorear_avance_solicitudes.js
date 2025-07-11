/* 
 * @autor pk
 */
function inicializar_mac_monitorear_avance_solicitudes() {
    $("#btnBusSolMAS_MAC").button();
    $("#btnRegresarMAS_MAC").button();
    $("#btnBuscarAvanzadaMAS_MAC").button();
    saltoSiguiente("#txtCodSolMAS_MAC", "#btnBusSolMAS_MAC", 'num');
    buscaEscogeDocumento({
        input: "#txtCodSolMAS_MAC",
        btn: "#btnBusSolMAS_MAC",
        tipo: TIPO_DOC_BED.SOLICITUD
    });
    estilizaBoton("#btnBusSolMAS_MAC", BTN.BUSCAR);
    estilizaBoton("#btnBuscarAvanzadaMAS_MAC", BTN.BUSCAR);
    $("#btnBusSolMAS_MAC").click(function () {
        buscarSolMASMAC($.trim($('#txtCodSolMAS_MAC').val()));
    });

    $("#btnBuscarAvanzadaMAS_MAC").click(function () {
        $("#btnBuscarAvanzadaMAS_MAC").button('option', 'disabled', true);
        var comp = {
            input: '#txtCodSolMAS_MAC',
            btn: '#btnBusSolMAS_MAC',
            tipo: TIPO_DOC_BED.SOLICITUD
        };
        busquedaAvanzadaDocumentoButton(comp);
        $("#btnBuscarAvanzadaMAS_MAC").button('option', 'disabled', false);
    });
    $(".tdOculto").hide();
}
function after_ready_mac_monitorear_avance_solicitudes() {
    creartablaMAS();
    $("#txtCodSolMAS_MAC").focus();
}
function buscarSolMASMAC(numSol) {
    var solonum = /^[0-9]/;
    var serviSep = "";
    if ($.trim(numSol) == '' || !numSol.match(solonum) || $.trim(numSol) == '-1') {
        $("#txtCodSolMAS_MAC").focus();
        return;
    }
    $("#btnBusSolMAS_MAC").button('option', 'disabled', true);
    $("#mensaMonSolMAC").html("<span class='lbinfo'>Cargando Recorrido de Solicitud...</span>");
    ajaxGeneral("listarecorsol.htm", {
        numSol: numSol
    },
    function () {
        $("#btnBusSolMAS_MAC").blur();
        $("#tabla_recorr_sol_MAC").clearGridData();
        $("#txtServiciosSolicitudMAS_Mac").html("");
        $("#divDatosMAS_Mac").find(":input").val("");
        $("#btnBuscarAvanzadaMAS_MAC").button('option', 'disabled', true);
        $("#mensaMonSolMAC").html("<span class='lbinfo'>Buscando Recorrido de la solicitud...</span>");
    },
            function (datar) {
                ejecutarSuccessDefault(datar,
                        function (mensaje, datar) {
                            var data = JSON.parse(datar);
                            $("#txtFechaSolicitudMAS_Mac").val(data.fechaSolicitud);
                            $("#txtEstadoSolicitudMAS_Mac").val(data.estadoSolicitud.descripcion);
                            $("#txtFechaVencimientoSolicitudMAS_Mac").val(data.fechaVencimientoSolicitud);
                            $("#txtNombreClienteMAS_Mac").val(data.codigoCliente + " - " + data.nombreCliente);
                            $("#txtDireccionClienteMAS_Mac").val(data.direccion);
                            $("#txtSuministroMAS_Mac").val(data.numInscripcion > 0 ? data.numInscripcion : "");
                            if (data.estadoSolicitud.id === ESTADO_SOLICITUD.ATENDIDO) {
                                $(".tdOculto").show();
                                $("#txtNumDiasAtendidoMAS_Mac").val(data.numDiasAtendido + " D\xcdA(S)");
                                $("#txtFechaAtencionMAS_Mac").val(data.fechaAtencion);
                            } else {
                                $(".tdOculto").hide();
                            }
                            var desSer = JSON.parse(data.servicios);
                            serviSep = "";

                            try {
                                for (var i = 0; i < desSer.length; i++) {
                                    serviSep = serviSep + desSer[i].ds + "<br/>";
                                }
                                $("#txtServiciosSolicitudMAS_Mac").html(serviSep);
                            }
                            catch (e) {
                                $("#txtServiciosSolicitudMAS_Mac").val(data.servicios);
                            }
//                $("#txtServiciosSolicitudMAS_Mac").html(desSer); 
                            $("#mensaMonSolMAC").html(mensaje);
                            $("#tabla_recorr_sol_MAC").jqGrid('setGridParam', {
                                data: data.listSeguimientoSolicitud
                            });
                            $("#tabla_recorr_sol_MAC").trigger('reloadGrid');
                        },
                        function (mensaje) {
                            $("#mensaMonSolMAC").html(mensaje);
                        },
                        function (mensaje) {
                            $("#mensaMonSolMAC").html(mensaje);
                        });


            }, function () {
    }, function () {
        $("#btnBusSolMAS_MAC").button('option', 'disabled', false);
        $("#btnBuscarAvanzadaMAS_MAC").button('option', 'disabled', false);
        $("#txtCodSolMAS_MAC").focus();

    });
}


function creartablaMAS() {
    $("#div_tabla_recorr_sol_MAC").html("<table id='tabla_recorr_sol_MAC'></table><div id='tabla_recorr_sol2_MAC'></div>");

    $("#tabla_recorr_sol_MAC").jqGrid({
        datatype: "local",
        caption: 'Recorrido de Solicitud',
        height: 'auto',
        width: 730,
        rowNum: 10,
        rowList: [10, 20, 30],
        viewrecords: true,
        view: true,
        colNames: ['numSeguimiento','Fecha Seg.', 'Area Anterior', 'Tarea Actual', 'Fecha Ate.', 'Area Actual', 'Tarea Siguiente', 'Usuario'],
        colModel: [
            {
                name: 'numSeguimiento',
                index: 'numSeguimiento',
                key: true,
                hidden: true
            },
            {
                name: 'fechaSeguimiento',
                index: 'fechaSeguimiento',
                width: 60,
                align: 'center'
            },
            {
                name: 'idAreaActualTDesc',
                index: 'idAreaActualTDesc',
                width: 80,
                align: 'center'
            },
            {
                name: 'tareaAreaActual',
                index: 'tareaAreaActual',
                width: 200,
                align: 'left'
            },
            {
                name: 'fechaTareaRealizada',
                index: 'fechaTareaRealizada',
                width: 60,
                align: 'center'
            },
            {
                name: 'idAreaSiguienteTDesc',
                index: 'idAreaSiguienteTDesc',
                width: 80,
                align: 'center'
            },
            {
                name: 'tareaAreaSiguiente',
                index: 'tareaAreaSiguiente',
                width: 200,
                align: 'left'
            },
            {
                name: 'idUsuario',
                index: 'idUsuario',
                width: 50,
                align: 'left'
            }],
        pager: "#tabla_recorr_sol2_MAC",
        gridComplete: function () {
            cambiarTitle($("#tabla_recorr_sol_MAC").jqGrid('getGridParam', 'data'), 'tabla_recorr_sol_MAC', 'numSeguimiento', 'idUsuario', 'desUsuario');
        }

    }).navGrid("#tabla_recorr_sol2_MAC", {
        view: true,
        edit: false,
        add: false,
        search: false,
        del: false,
        refresh: false
    }, {}, {}, {}, {}, {
        jqModal: false,
        width: 600,
        overlay: false
    });
    $.addBtnImprimir("#tabla_recorr_sol_MAC", null, "#divDatosMAS_Mac");
}
