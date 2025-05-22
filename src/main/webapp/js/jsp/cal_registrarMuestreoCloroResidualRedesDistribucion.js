var ultimo_seleccionado_de_tbDepPenRegistrarMCRRD = 0;
function inicializar_cal_registrarMCRRD(listaProvincias) {
    crearComponentesRegistrarMCRRD();
    asignarEventosRegistrarMCRRD();
    iniciarRegistrarMCRRD(listaProvincias);
    //$("#btnBuscarRegistrarMCRRD").button("option", "disabled", true);
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGenerarRegistrarMCRRD", null,
            function () {
                $("#mensajeRegistrarIPF").html("<span class='lbinfo2'>GUARDANDO PROGRAMA DE INSPECCI&Oacute;N DE PUNTOS FIJOS...</span>");
                guardarDatosInspeccionRedesDistribucionProgramaControlCalidad_Cal();
            },
            null, "&#191; ESTA SEGURO QUE DESEA GUARDAR ?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaLimpiarRegistrarMCRRD", null,
            function () {
                $("#mensajeRegistrarIPF").html("");
                buscarInspeccionesCloroEnFechaProgramadaProvinciaDistrito_RMCRRD();
            },
            null, "&#191; DESEA RESTAURAR LOS VALORES POR DEFECTO DE LOS PUNTOS ?");

    $("#txt_idProvinciaRMCRRD_Cal").focus();



}

function crearComponentesRegistrarMCRRD() {
    var lastSel;
    $("#btnBuscarRegistrarMCRRD").button();
    $("#btnRegistrarMCRRD").button();
    $("#btnLimpiarRegistrarMCRRD").button();
    estilizaBoton("#btnBuscarRegistrarMCRRD", BTN.BUSCAR);
    estilizaBoton("#btnRegistrarMCRRD", BTN.GENERAR);
    estilizaBoton("#btnLimpiarRegistrarMCRRD", BTN.NUEVO);
    $("#tbDepPenRegistrarMCRRD").jqGrid({
        datatype: 'local',
        height: 'auto',
        width: 750,
        rowNum: 100,
        rowList: [100],
        colNames: ['id', 'SUMINSTRO', 'USUARIO', 'DIRECCI&Oacute;N', 'CLORO RES.','TURBIEDAD','PH', 'HORA','OBSERVACI&Oacute;N'],
        colModel: [
            {
                name: 'sector',
                width: 10,
                hidden: true
            },
            {
                name: 'suministro',
                width: 70,
                sortable: false,
                align: 'center',
                key: true
            },
            {
                name: 'usuario',
                width: 170,
                sortable: false,
                align: 'center',
                key: true
            },
            {
                name: 'direccion',
                width: 220,
                sortable: false,
                align: 'center',
                key: true
            },
            {
                name: 'cloro_residual',
                width: 50,
                align: 'left',
                sortable: false,
                editable: true,
                editoptions: {
                    size: 10,
                    maxlength: 10,
                    dataEvents: [
                        {
                            type: 'keydown',
                            fn: function (e) {
                                var p = permiteOnkeyDown(e, "num");
                                if (p && (e.keyCode ? e.keyCode : e.which) === 13) {
                                    return false;
                                }
                                return p;
                            }
                        }, {
                            type: 'focus',
                            fn: function (e) {
                                $(e.target).select();
                            }
                        }
                    ]
                }
            },
            {
                name: 'turbiedad',
                width: 50,
                align: 'left',
                sortable: false,
                editable: true,
                editoptions: {
                    size: 10,
                    maxlength: 10,
                    dataEvents: [
                        {
                            type: 'keydown',
                            fn: function (e) {
                                var p = permiteOnkeyDown(e, "num");
                                if (p && (e.keyCode ? e.keyCode : e.which) === 13) {
                                    return false;
                                }
                                return p;
                            }
                        }, {
                            type: 'focus',
                            fn: function (e) {
                                $(e.target).select();
                            }
                        }
                    ]
                }
            },
            {
                name: 'ph',
                width: 50,
                align: 'left',
                sortable: false,
                editable: true,
                editoptions: {
                    size: 10,
                    maxlength: 10,
                    dataEvents: [
                        {
                            type: 'keydown',
                            fn: function (e) {
                                var p = permiteOnkeyDown(e, "num");
                                if (p && (e.keyCode ? e.keyCode : e.which) === 13) {
                                    return false;
                                }
                                return p;
                            }
                        }, {
                            type: 'focus',
                            fn: function (e) {
                                $(e.target).select();
                            }
                        }
                    ]
                }
            },
            {
                name: 'hora',
                width: 50,
                align: 'left',
                sortable: false,
                editable: true,
                editoptions: {
                    size: 10,
                    maxlength: 10,
                    dataEvents: [
                        {
                            type: 'keydown',
                            fn: function (e) {
                                var p = permiteOnkeyDown(e, "all");
                                if (p && (e.keyCode ? e.keyCode : e.which) === 13) {
                                    return false;
                                }
                                return p;
                            }
                        }, {
                            type: 'focus',
                            fn: function (e) {
                                $(e.target).mask("Hn:Nn xy");
                            }
                        },
                        {
                            type: 'blur',
                            fn: function (e) {
                                $("#tbDepPenRegistrarMCRRD").saveRow(lastSel, false, 'clientArray');
                                console.log("blur:::" + lastSel);
                            }
                        }
                    ]
                }
            },            
            {
                name: 'observacion',
                sortable: false,
                width: 160,
                editable: true,
                align: 'center',
                editoptions: {
                    size: 200,
                    maxlength: 200
                }
            }
        ],
        pager: "#p_tbDepPenRegistrarMCRRD",
        viewrecords: true,
        caption: "COMPLETE TODOS LOS VALORES DE INSPECCI&Oacute;N DE CLORO RESIDUAL(mg/l), TURBIEDAD(UNT) Y PH",
        sortname: "descripcion",
        sororder: "asc",
        grouping: true,
        groupingView: {
            groupField: ['sector'],
            groupColumnShow: [false],
            groupCollapse: false,
            groupOrder: ['asc']
        },
        gridComplete: function () {
            $(".btnx120g").button();
            $(".btnx120d").button();
        },
        onSelectRow: function (rowid, status, e) {
            if (status) {
                $("#tbDepPenRegistrarMCRRD").saveRow(lastSel, true, 'clientArray');
                $("#tbDepPenRegistrarMCRRD").editRow(rowid, true, pickdates_RMCRRD);
                lastSel = rowid;
            }
            ultimo_seleccionado_de_tbDepPenRegistrarMCRRD = rowid;
        }
    });
}

function asignarEventosRegistrarMCRRD() {
    $("#btnBuscarRegistrarMCRRD").click(buscarInspeccionesCloroEnFechaProgramadaProvinciaDistrito_RMCRRD);
    $("#btnRegistrarMCRRD").click(function () {
        $("#btnRegistrarMCRRD").focus();
        setTimeout(function () {
            if (!hayDatosVaciosTablaPtosFijosRegistrarMCRRD()) {
                console.log("listo para grabar");
                $("#mensajeRegistrarMCRRD").html("");
                $("#dialog-ConfirmaGenerarRegistrarMCRRD").dialog("open");
            } else {
                console.log("Problemas!");
                //$("#mensajeRegistrarIPF").html("<span class='lbFracaso'>ERROR : DEBE COMPLETAR TODOS LOS DATOS</span>");
                gotoHead();
            }
        }, T_SMALL);
    });
    $("#btnLimpiarRegistrarMCRRD").click(function () {
        $("#dialog-ConfirmaLimpiarRegistrarMCRRD").dialog("open");
    });
    saltoSiguiente("#txt_idProvinciaRMCRRD_Cal", "#txt_idDistritoRMCRRD_Cal");
    saltoSiguiente("#txt_idDistritoRMCRRD_Cal", "#txt_fechaProgramadaRegistrarMCRRD");


    $("#txt_fechaProgramadaRegistrarMCRRD").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function () {
            $("#btnBuscarRegistrarMCRRD").focus();
        }
    });

    //cargarParametrosPorDefecto();
}

function iniciarRegistrarMCRRD(listaProvincias) {
    $("#divRegistrarMCRRD").css("display", "inherit");
    cargaDataAutoComp(listaProvincias, "#txt_idProvinciaRMCRRD_Cal", "#txt_descProvinciaRMCRRD_Cal", "#txt_idDistritoRMCRRD_Cal",
            function (idProvincia) {
                obtenerDistritos(idProvincia, 0, "#txt_idDistritoRMCRRD_Cal", "#txt_descDistritoRMCRRD_Cal", "#txt_fechaProgramadaRegistrarMCRRD", function () {
                    setTimeout(function () {
                        $("#txt_fechaProgramadaRegistrarMCRRD").focus();
                    }, 100);
                }, false);
            }
    );
}
//trabajar aqui
function buscarInspeccionesCloroEnFechaProgramadaProvinciaDistrito_RMCRRD() {
    //buscarParametrosByFechaPunto
    var data = new Object();
    var fechaProgramada = esn($.trim($("#txt_fechaProgramadaRegistrarMCRRD").val()));
    var provincia = esn($.trim($("#txt_idProvinciaRMCRRD_Cal").val()));
    var distrito = esn($.trim($("#txt_idDistritoRMCRRD_Cal").val()));
    if (fechaProgramada != null && distrito != null) {
        data.fechaProgramada = fechaProgramada;
        data.provincia = provincia;
        data.distrito = distrito;
        ajaxGeneral("buscarInspeccionesCloroRedesDistribucionByProvinciaDistritoFecha.htm", data, function () {
            $("#mensajeRegistrarMCRRD").html("<span class='lbinfo2'>BUSCANDO SUMINISTROS...</span>");
            $("#btnRegistrarMCRRD").button('option', 'disabled', true);
            $("#btnBuscarRegistrarMCRRD").button('option', 'disabled', true);
            gotoHead();
            $(document.body).css({'cursor': 'wait'});
        }, function (datar) {
            ejecutarSuccessDefault(datar, function (msg, data) {
                var datajson = JSON.parse(decodificaHtml(datar));
                var datos = JSON.parse(datajson.data);
                $("#tbDepPenRegistrarMCRRD").clearGridData();
                $("#tbDepPenRegistrarMCRRD").setDataJQrid(datos);
                $("#tbDepPenRegistrarMCRRD").trigger('reloadGrid');
                if (datos != "") {
                    $("#btnRegistrarMCRRD").button("option", "disabled", false);
                    //$("#txt_fechaProgramadaRegistrarMCRRD").focus();
                    $("#mensajeRegistrarMCRRD").html("<span class='lbinfo'>SE CARGARON SUMINISTROS CORRECTAMENTE</span>");
                    //$("#")
                } else {
                    $("#txt_fechaProgramadaRegistrarMCRRD").focus();
                    $("#mensajeRegistrarIPF").html("<span class='lbFracaso'>" + datajson.mensaje + "</span>");
                    gotoHead();
                    $("#mensajeRegistrarMCRRD").button("option", "disabled", true);
                }
                //$("#btnRegistrarIPF").button('option', 'disabled', false);
                $("#btnBuscarRegistrarMCRRD").button('option', 'disabled', false);
                gotoHead();

            }, function (msg) {
                $("#mensajeRegistrarMCRRD").html(msg);
                $("#tbDepPenRegistrarMCRRD").clearGridData();
                $("#btnRegistrarMCRRD").button("option", "disabled", true);//cambiar a tru
                $("#btnBuscarRegistrarMCRRD").button('option', 'disabled', false);

            }, function (msg) {
                $("#mensajeRegistrarMCRRD").html(msg);
                $("#tbDepPenRegistrarMCRRD").clearGridData();
                $("#btnRegistrarMCRRD").button("option", "disabled", true);
                $("#btnBuscarRegistrarMCRRD").button('option', 'disabled', false);
            });
        }, function () {

        }, function () {
            $(document.body).css({'cursor': 'default'});
        });
    } else {
        $("#mensajeRegistrarMCRRD").html("<span class='lbFracaso'>DEBE COMPLETAR INGRESAR OBLIGATORIAMENTE PROVINCIA, DISTRITO Y FECHA PROGRAMADA</span>");
    }

}

function pickdates_RMCRRD(id) {
    var fecha_programada = esn($.trim($("#txt_fechaProgramadaRegistrarMCRRD").val()));
    jQuery("#" + id + "_fecha", "#tbDepPenRegistrarMCRRD").datepicker({
        firstDay: 1,
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual,
        minDate: fecha_programada,
        onSelect: function () {
            $("#" + id + "_hora").focus();
        }
    });
}
function getParametroPorCodigoParametro(codigo,suministro){
    var parametro = new Object();
    parametro.suministro = suministro.suministro;
    parametro.observacion = suministro.observacion;
    parametro.hora = suministro.hora;
    parametro.codigo = String(codigo);
    switch(codigo){
        case 1 : parametro.valor = suministro.cloro_residual; break;
        case 2 : parametro.valor = suministro.ph; break;
        case 3 : parametro.valor = suministro.turbiedad; break;
        default : break;
    }
    
    return parametro;
}
function guardarDatosInspeccionRedesDistribucionProgramaControlCalidad_Cal() {
    var data = new Object();
    data.idProvincia = esn($.trim($("#txt_idProvinciaRMCRRD_Cal").val()));
    data.idDistrito = esn($.trim($("#txt_idDistritoRMCRRD_Cal").val()));
    data.fechaProgramacion = esn($.trim($("#txt_fechaProgramadaRegistrarMCRRD").val()));
    var array_parametros = new Array();
    var lista = $("#tbDepPenRegistrarMCRRD").getGridParam('data');
    var suministro;
    for (var i in lista) {
        suministro = lista[i];
        array_parametros.push(getParametroPorCodigoParametro(1,suministro));
        array_parametros.push(getParametroPorCodigoParametro(2,suministro));
        array_parametros.push(getParametroPorCodigoParametro(3,suministro));
    }
    data.parametros = JSON.stringify(array_parametros);
    //desde aqui se envian datos
    ajaxGeneral("guardarDatosInspeccionRedesDistribucionProgramaControlCalidad.htm", data,
            function () {
                $("#btnRegistrarMCRRD").button('option', 'disabled', true);
                $("#btnBuscarRegistrarMCRRD").button('option', 'disabled', true);
                $("#btnLimpiarRegistrarMCRRD").button('option', 'disabled', true);
                $("#mensajeRegistrarIPF").html("<span class='lbinfo2'>GUARDANDO DATOS DE INSPECCI&Oacute;N EN REDES DE DISTRIBUCI&Oaacute;N, ESPERE POR FAVOR...</span>");
                gotoHead();
                $(document.body).css({'cursor': 'wait'});
            }, function (dataRecibida) {
        ejecutarSuccessDefault(dataRecibida, function (msg, data) {
            $("#mensajeRegistrarMCRRD").html(msg);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
            //$("#btnRegistrarIPF").button("option", "disabled", false);//descomentar esto
            $("#btnBuscarRegistrarMCRRD").button('option', 'disabled', false);
            $("#btnLimpiarRegistrarMCRRD").button('option', 'disabled', false);
        }, function (msg, dataFracaso) {
            $("#mensajeRegistrarMCRRD").html(msg);
            $("#btnRegistrarMCRRD").button("option", "disabled", false);
            $(document.body).css({'cursor': 'default'});
            $("#btnBuscarRegistrarMCRRD").button('option', 'disabled', false);
            $("#btnLimpiarRegistrarMCRRD").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajeRegistrarMCRRD").html(msg);
            $("#btnRegistrarMCRRD").button("option", "disabled", false);
            $(document.body).css({'cursor': 'default'});
            $("#btnBuscarRegistrarMCRRD").button('option', 'disabled', false);
            $("#btnLimpiarRegistrarMCRRD").button('option', 'disabled', false)
        });
    }, function () {
    }, function () {
    }
    );
    //fin de envio de datos
}

function hayDatosVaciosTablaPtosFijosRegistrarMCRRD() {
    $("#tbDepPenRegistrarMCRRD").saveRow(ultimo_seleccionado_de_tbDepPenRegistrarMCRRD, true, 'clientArray');
    var lista = $("#tbDepPenRegistrarMCRRD").getGridParam('data');
    var suministro;
    for (var i in lista) {
        suministro = lista[i];
        if (!isNotVacio(suministro.cloro_residual) || !isNotVacio(suministro.turbiedad) || !isNotVacio(suministro.ph) || !isNotVacio(suministro.hora)) {
            $("#mensajeRegistrarMCRRD").html("<span class='lbFracaso'>DEBE COMPLETAR TODOS LOS DATOS DE INSPECCI&Oacute;N</span>");
            return true;
        }
    }
    return false;
}