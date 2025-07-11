var ultimo_seleccionado_de_tbDepPenRegistrarIPFC = 0;
function inicializar_cal_registrarInspeccionesPuntosFijos(listaPuntosCC) {
    crearComponentesRegistrarIPF();
    asignarEventosRegistrarIPF(listaPuntosCC);
    iniciarRegistrarIPF();
    $("#btnRegistrarIPF").button("option", "disabled", true);
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGenerarRegistrarIPFC", null,
            function () {
                $("#mensajeRegistrarIPF").html("<span class='lbinfo2'>GUARDANDO PROGRAMA DE INSPECCI&Oacute;N DE PUNTOS FIJOS...</span>");
                guardarDatosInspeccionProgramaControlCalidad_Cal();
            },
            null, "&#191; ESTA SEGURO QUE DESEA GUARDAR ?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaLimpiarRegistrarIPFC", null,
            function () {
                $("#mensajeRegistrarIPF").html("");
                buscarParametrosByFechaPunto();
            },
            null, "&#191; DESEA RESTAURAR LOS VALORES POR DEFECTO DE LOS PAR&Aacute;METROS ?");
//    setTimeout(function () {
//        $("#txt_fechaProgramadaRegistrarIPF").focus();
//    }, "slow");


}

function crearComponentesRegistrarIPF() {
    var lastSel;
    $("#btnBuscarRegistrarIPF").button();
    $("#btnRegistrarIPF").button();
    $("#btnLimpiarRegistrarIPF").button();
    estilizaBoton("#btnBuscarRegistrarIPF", BTN.BUSCAR);
    estilizaBoton("#btnRegistrarIPF", BTN.GENERAR);
    estilizaBoton("#btnLimpiarRegistrarIPF", BTN.NUEVO);
    $("#tbDepPenRegistrarIPFC").jqGrid({
        datatype: 'local',
        height: 'auto',
        width: 650,
        rowNum: 100,
        rowList: [100],
        colNames: ['id', 'CPARAM', 'PAR&Aacute;METRO', 'VALOR', 'UNIDAD', 'FECHA', 'HORA','OBSERVACI&Oacute;N'],
        colModel: [
            {
                name: 'idanalisis',
                width: 10,
                hidden: true
            },
            {
                name: 'codigoparametro',
                width: 10,
                sortable: false,
                align: 'center',
                key: true
            },
            {
                name: 'descripcion',
                width: 100,
                sortable: false,
                align: 'center',
                key: true
            },
            {
                name: 'valor',
                width: 50,
                align: 'left',
                sortable: false,
                editable: true,
                editoptions: {
                    size: 15,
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
                name: 'unidad',
                width: 50,
                align: 'center',
                sortable: false
            },
            {
                name: 'fecha',
                sortable: false,
                width: 50,
                editable: true,
                sorttype: "date",
                align: 'center',
                editoptions: {
                    size: 15,
                    maxlength: 10,
                    dataEvents: [
                        {
                            type: 'keydown',
                            fn: function (e) {
                                var p = permiteOnkeyDown(e, "all");
                                if (p && (e.keyCode ? e.keyCode : e.which) === 13) {
                                    //setTimeout(function () {
                                    $(e.target).datepicker("hide");
                                    //$('#' + lastSel + '_frecuencia').focus();
                                    //}, T_SMALL);
                                    return false;
                                }
                                return p;
                            }
                        }, {
                            type: 'focus',
                            fn: function (e) {
                                //setTimeout(function () {
                                $(e.target).datepicker("show");
                                //}, T_SMALL);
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
                    size: 15,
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
                                $("#tbDepPenRegistrarIPFC").saveRow(lastSel, false, 'clientArray');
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
        pager: "#p_tbDepPenRegistrarIPFC",
        viewrecords: true,
        caption: "COMPLETE TODOS LOS VALORES DE INSPECCI&Oacute;N DE PAR&Aacute;METROS",
        sortname: "descripcion",
        sororder: "asc",
        grouping: true,
        groupingView: {
            groupField: ['idanalisis'],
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
                $("#tbDepPenRegistrarIPFC").saveRow(lastSel, true, 'clientArray');
                $("#tbDepPenRegistrarIPFC").editRow(rowid, true, pickdates_RIPF);
                lastSel = rowid;
            }
            ultimo_seleccionado_de_tbDepPenRegistrarIPFC = rowid;
        }
    });
}

function asignarEventosRegistrarIPF(listaPuntosCC) {
    $("#btnBuscarRegistrarIPF").click(buscarParametrosByFechaPunto);
    $("#btnRegistrarIPF").click(function () {
        $("#btnRegistrarIPF").focus();
        setTimeout(function () {
            if (!hayDatosVaciosTablaPtosFijosRegistrarIPFC()) {
                console.log("listo para grabar");
                $("#mensajeRegistrarIPF").html("");
                $("#dialog-ConfirmaGenerarRegistrarIPFC").dialog("open");
            } else {
                console.log("Problemas!");
                //$("#mensajeRegistrarIPF").html("<span class='lbFracaso'>ERROR : DEBE COMPLETAR TODOS LOS DATOS</span>");
                gotoHead();
            }
        }, T_SMALL);
    });
    $("#btnLimpiarRegistrarIPF").click(function () {
        $("#dialog-ConfirmaLimpiarRegistrarIPFC").dialog("open");
    });
    saltoSiguiente("#txt_idProvinciaRegistrarIPF", "#txt_idDistritoRegistrarIPF");
    saltoSiguiente("#txt_idDistritoRegistrarIPF", "#txt_fechaProgramadaRegistrarIPF");
    // var datajson = JSON.parse(decodificaHtml(listaPuntosCC));
    var datos = JSON.parse(listaPuntosCC.data);
    cargaDataAutoComp(datos, "#txt_idPuntoRegistrarIPF", "#txt_descPuntoRegistrarIPF", "#txt_idPuntoRegistrarIPF", function () {
        $("#btnBuscarRegistrarIPF").focus();
//buscarParametrosByDistritoFechaPunto();
        //existe_programa_punto($("#txt_idPuntoRegistrarIPF").val());
    }, null, null);

    $("#txt_fechaProgramadaRegistrarIPF").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function () {
            $("#txt_idPuntoRegistrarIPF").focus();
        }

    });

    //cargarParametrosPorDefecto();
}

function iniciarRegistrarIPF() {
    $("#divRegistrarIPF").css("display", "inherit");
}

function buscarParametrosByFechaPunto() {
    var data = new Object();
    var fechaProgramada = esn($.trim($("#txt_fechaProgramadaRegistrarIPF").val()));
    var idCodigoPunto = esn($.trim($("#txt_idPuntoRegistrarIPF").val()));
    if (fechaProgramada != null && idCodigoPunto != null) {
        data.fechaProgramada = fechaProgramada;
        data.idCodigoPunto = idCodigoPunto;
        ajaxGeneral("buscarParametrosByFechaPunto.htm", data, function () {
            $("#mensajeRegistrarIPF").html("<span class='lbinfo2'>Buscando Par&aacute;metros...</span>");
            $("#btnRegistrarIPF").button('option', 'disabled', true);
            $("#btnBuscarRegistrarIPF").button('option', 'disabled', true);
            gotoHead();
            $(document.body).css({'cursor': 'wait'});
        }, function (datar) {
            ejecutarSuccessDefault(datar, function (msg, data) {
                var datajson = JSON.parse(decodificaHtml(datar));
                var datos = JSON.parse(datajson.data);
                $("#tbDepPenRegistrarIPFC").clearGridData();
                $("#tbDepPenRegistrarIPFC").setDataJQrid(datos);
                $("#tbDepPenRegistrarIPFC").trigger('reloadGrid');
                console.log("recargo jqgrid");
                if (datos != "") {
                    $("#btnRegistrarIPF").button("option", "disabled", false);
                    $("#txt_idPuntoRegistrarIPF").focus();
                    $("#mensajeRegistrarIPF").html("<span class='lbinfo'>SE CARGARON PAR&Aacute;METROS CORRECTAMENTE</span>");
                    //$("#")
                } else {
                    $("#txt_idTipoFuenteRegistrarIPF").focus();
                    $("#mensajeRegistrarIPF").html("<span class='lbFracaso'>" + datajson.mensaje + "</span>");
                    gotoHead();
                    $("#btnRegistrarIPF").button("option", "disabled", true);
                }
                //$("#btnRegistrarIPF").button('option', 'disabled', false);
                $("#btnBuscarRegistrarIPF").button('option', 'disabled', false);
                gotoHead();

            }, function (msg) {
                $("#mensajeRegistrarIPF").html(msg);
                $("#tbDepPenRegistrarIPFC").clearGridData();
                $("#btnRegistrarIPF").button("option", "disabled", true);//cambiar a tru
                $("#btnBuscarRegistrarIPF").button('option', 'disabled', false);

            }, function (msg) {
                $("#mensajeRegistrarIPF").html(msg);
                $("#tbDepPenRegistrarIPFC").clearGridData();
                $("#btnRegistrarIPF").button("option", "disabled", true);
                $("#btnBuscarRegistrarIPF").button('option', 'disabled', false);
            });
        }, function () {

        }, function () {
            $(document.body).css({'cursor': 'default'});
        });
    } else {
        $("#mensajeRegistrarIPF").html("<span class='lbFracaso'>DEBE COMPLETAR INGRESAR OBLIGATORIAMENTE FECHA PROGRAMADA Y PUNTO</span>");
    }

}

function pickdates_RIPF(id) {
    var fecha_programada = esn($.trim($("#txt_fechaProgramadaRegistrarIPF").val()));
    jQuery("#" + id + "_fecha", "#tbDepPenRegistrarIPFC").datepicker({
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

function guardarDatosInspeccionProgramaControlCalidad_Cal() {
    var data = new Object();
    data.idPunto = esn($.trim($("#txt_idPuntoRegistrarIPF").val()));
    data.fechaProgramacion = esn($.trim($("#txt_fechaProgramadaRegistrarIPF").val()));
    var array_parametros = new Array();
    var lista = $("#tbDepPenRegistrarIPFC").getGridParam('data');
    var pto;
    for (var i in lista) {
        var parametro = new Object();
        pto = lista[i];
        parametro.codigoparametro = pto.codigoparametro;
        parametro.valor = pto.valor;
        parametro.fecha = pto.fecha;
        parametro.hora = pto.hora;
        parametro.observacion = pto.observacion;
        array_parametros.push(parametro);
    }
    data.parametros = JSON.stringify(array_parametros);
    //desde aqui se envian datos
    ajaxGeneral("guardarDatosInspeccionProgramaControlCalidad.htm", data,
            function () {
                $("#btnRegistrarIPF").button('option', 'disabled', true);
                $("#btnBuscarRegistrarIPF").button('option', 'disabled', true);
                $("#btnLimpiarRegistrarIPF").button('option', 'disabled', true);
                $("#mensajeRegistrarIPF").html("<span class='lbinfo2'>GUARDANDO PROGRAMA DE INSPECCI&Oacute;N DE PUNTOS FIJOS, ESPERE POR FAVOR...</span>");
                gotoHead();
                $(document.body).css({'cursor': 'wait'});
            }, function (dataRecibida) {
        ejecutarSuccessDefault(dataRecibida, function (msg, data) {
            $("#mensajeRegistrarIPF").html(msg);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
            //$("#btnRegistrarIPF").button("option", "disabled", false);//descomentar esto
            $("#btnBuscarRegistrarIPF").button('option', 'disabled', false);
            $("#btnLimpiarRegistrarIPF").button('option', 'disabled', false);
        }, function (msg, dataFracaso) {
            $("#mensajeRegistrarIPF").html(msg);
            $("#btnRegistrarIPF").button("option", "disabled", false);
            $(document.body).css({'cursor': 'default'});
            $("#btnBuscarRegistrarIPF").button('option', 'disabled', false);
            $("#btnLimpiarRegistrarIPF").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajeRegistrarIPF").html(msg);
            $("#btnRegistrarIPF").button("option", "disabled", false);
            $(document.body).css({'cursor': 'default'});
            $("#btnBuscarRegistrarIPF").button('option', 'disabled', false);
            $("#btnLimpiarRegistrarIPF").button('option', 'disabled', false);
        });
    }, function () {
    }, function () {
    }
    );
    //fin de envio de datos
}

function hayDatosVaciosTablaPtosFijosRegistrarIPFC() {
    $("#tbDepPenRegistrarIPFC").saveRow(ultimo_seleccionado_de_tbDepPenRegistrarIPFC, true, 'clientArray');
    var lista = $("#tbDepPenRegistrarIPFC").getGridParam('data');
    var pto;
    for (var i in lista) {
        pto = lista[i];
        if (!isNotVacio(pto.valor) || !isNotVacio(pto.fecha) || !isNotVacio(pto.hora)) {
            $("#mensajeRegistrarIPF").html("<span class='lbFracaso'>DEBE COMPLETAR TODOS LOS DATOS DE INSPECCI&Oacute;N</span>");
            return true;
        }
    }
    return false;
}