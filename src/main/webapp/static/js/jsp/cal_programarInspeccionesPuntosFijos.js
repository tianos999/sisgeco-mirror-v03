var frecuencias = "1:DIARIO;7:SEMANAL;15:QUINCENAL;30:MENSUAL;60:BIMESTRAL;90:TRIMESTRAL;180:SEMESTRAL;365:ANUAL";
var frecuencias_array = [[1, "DIARIO"], [7, "SEMANAL"], [15, "QUINCENAL"], [30, "MENSUAL"], [60, "BIMESTRAL"], [90, "TRIMESTRAL"], [180, "SEMESTRAL"], [365, "ANUAL"]];

function inicializar_cal_programarInspeccionesPuntosFijos(listaProvincias, listatipofuentes) {
    crearComponentesPIPF();
    asignarEventosPIPF(listaProvincias, listatipofuentes);
    iniciarPIPF();
    $("#btnGenerarPIPF").button("option", "disabled", true);
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGenerarPIPFC", null,
            function () {
                $("#mensajePIPF").html("<span class='lbinfo2'>GUARDANDO PROGRAMA DE INSPECCI&Oacute;N DE PUNTOS FIJOS...</span>");
                guardarProgramaControlCalidad_Cal();
            },
            null, "&#191; DESEA GENERAR EL PROGRAMA ?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaLimpiarPIPFC", null,
            function () {
                $("#mensajePIPF").html("");
                cargarParametrosPorDefecto();
            },
            null, "&#191; DESEA RESTAURAR LOS VALORES POR DEFECTO DE LOS PAR&Aacute;METROS ?");
    $("#txt_idZonalPIPF").focus();
    //para dialog de asignar todos

    crearDialogMensajeConfirmacion("#dialog-AsignarFrecuenciaTodosPIPFC", function () {
        $("#dialog-AsignarFrecuenciaTodosPIPFC").html("<p align='center'><strong><span class='textUpper' style='font-size:9px'>&#191; DESEA ESTABLECER UN VALOR DE FRECUENCIA POR DEFECTO ?<br><select id='valorDefectoPIPFC1'></select></span></strong></p>");
        for (var i = 0; i < frecuencias_array.length; i++) {
            $("#valorDefectoPIPFC1").append("<option value=" + frecuencias_array[i][0] + ">" + frecuencias_array[i][1] + "</option>");
        }
        $("#valorDefectoPIPFC1").focus();
    }, function () {
        $("#mensajePIPF").html("");
        var valor_defecto = $("#valorDefectoPIPFC1").val();
        asignarFrecuenciaDefectoPIPFC(valor_defecto);
    }, null, "", null, null, "ESTABLECER FRECUENCIA", "CANCELAR", null, "ESTABLECER UN VALOR POR DEFECTO ");

    crearDialogMensajeConfirmacion("#dialog-AsignarFechaInicioTodosPIPFC", function () {
        $("#dialog-AsignarFechaInicioTodosPIPFC").html("<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>&#191; DESEA ESTABLECER UNA FECHA DE INICIO POR DEFECTO ?<br><br><input type='text' id='valorDefectoPIPFC2' /></span></strong></p>");
        $("#valorDefectoPIPFC2").datepicker({
            firstDay: 1,
            changeMonth: true,
            changeYear: true,
            dateFormat: 'dd/mm/yy'
        });
        $("#valorDefectoPIPFC2").focus();
    }, function () {
        $("#mensajePIPF").html("");
        var valor_defecto = $("#valorDefectoPIPFC2").val();
        asignarFechaIncioDefectoPIPFC(valor_defecto);
    }, null, "", null, null, "ESTABLECER", "CANCELAR", null, "ESTABLECER UN VALOR POR DEFECTO ");

}

function seleccionar_herramienta_PIPFC() {
    if ($("#select_herramientas_PIPFC").val() > 0) {
        console.log($("#select_herramientas_PIPFC").val());
        switch ($("#select_herramientas_PIPFC").val()) {
            case '1':
                console.log($("#select_herramientas_PIPFC").val());
                document.getElementById('select_herramientas_PIPFC').getElementsByTagName('option')[0].selected = 'selected';
                $("#dialog-AsignarFrecuenciaTodosPIPFC").dialog("open");
                break;
            case '2':
                console.log($("#select_herramientas_PIPFC").val());
                document.getElementById('select_herramientas_PIPFC').getElementsByTagName('option')[0].selected = 'selected';
                $("#dialog-AsignarFechaInicioTodosPIPFC").dialog("open");
                break;
        }
    }
}
function asignarFrecuenciaDefectoPIPFC(valor) {
    var dataGrid = $("#tbDepPenPIPFC").getGridParam('data');
    var data_de_grid = [];
    for (var i in dataGrid) {
        var obj = new Object();
        obj.idanalisis = dataGrid[i].idanalisis;
        obj.codigoparametro = dataGrid[i].codigoparametro;
        obj.descripcion = dataGrid[i].descripcion;
        obj.frecuencia = valor;
        obj.fechaini = dataGrid[i].fechaini;
        data_de_grid.push(obj);
    }
    $("#tbDepPenPIPFC").clearGridData();
    $("#tbDepPenPIPFC").setDataJQrid(data_de_grid);
    $("#tbDepPenPIPFC").trigger('reloadGrid');
}
function asignarFechaIncioDefectoPIPFC(valor) {
    var dataGrid = $("#tbDepPenPIPFC").getGridParam('data');
    var data_de_grid = [];
    for (var i in dataGrid) {
        var obj = new Object();
        obj.idanalisis = dataGrid[i].idanalisis;
        obj.codigoparametro = dataGrid[i].codigoparametro;
        obj.descripcion = dataGrid[i].descripcion;
        obj.frecuencia = dataGrid[i].frecuencia;
        obj.fechaini = valor;
        data_de_grid.push(obj);
    }
    $("#tbDepPenPIPFC").clearGridData();
    $("#tbDepPenPIPFC").setDataJQrid(data_de_grid);
    $("#tbDepPenPIPFC").trigger('reloadGrid');
}
function crearComponentesPIPF() {
    var lastSel;
    $("#btnBuscarPIPF").button();
    $("#btnGenerarPIPF").button();
    $("#btnLimpiarPIPF").button();
    estilizaBoton("#btnBuscarPIPF", BTN.BUSCAR);
    estilizaBoton("#btnGenerarPIPF", BTN.GENERAR);
    estilizaBoton("#btnLimpiarPIPF", BTN.NUEVO);
    $("#tbDepPenPIPFC").jqGrid({
        datatype: 'local',
        height: 'auto',
        width: 610,
        rowNum: 100,
        rowList: [100],
        colNames: ['id', 'CPARAM', 'PARAMETRO', 'Fq (DIAS)', 'FECHA INICIO'],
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
                width: 40,
                align: 'left',
                sortable: false
            },
            {
                name: 'frecuencia',
                width: 20,
                align: 'center',
                sortable: false,
                editable: true,
                edittype: "select",
                formatter: 'select',
                editoptions: {
                    value: frecuencias,
                    size: 10,
                    maxlength: 5,
                    dataEvents: [
                        {
                            type: 'keydown',
                            fn: function (e) {
                                var p = permiteOnkeyDown(e, "num");
                                if (p && (e.keyCode ? e.keyCode : e.which) === 13) {
                                    setSoloNumerosJQ(e.target);
                                    $("#tbDepPenPIPFC").saveRow(lastSel, false, 'clientArray');
                                    return false;
                                }
                                console.log("keydown:::" + lastSel + "::" + p);
                                return p;
                            }
                        }, {
                            type: 'blur',
                            fn: function (e) {
                                $("#tbDepPenPIPFC").saveRow(lastSel, false, 'clientArray');
                                setSoloNumerosJQ(e.target);
                                console.log("blur:::" + lastSel);
                            }
                        }
                    ]
                }
            },
            {
                name: 'fechaini',
                sortable: false,
                width: 20,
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
                                    setTimeout(function () {
                                        $(e.target).datepicker("hide");
                                        $('#' + lastSel + '_frecuencia').focus();
                                    }, T_SMALL);
                                    return false;
                                }
                                return p;
                            }
                        }, {
                            type: 'focus',
                            fn: function (e) {
                                setTimeout(function () {
                                    $(e.target).datepicker("show");
                                }, T_SMALL);
                            }
                        },
                        {
                            type: 'blur',
                            fn: function (e) {
//                                setTimeout(function () {
//                                    $("#tbDepPenPIPFC").saveRow(lastSel, false, 'clientArray');
                                //                                }, T_SMALL);
                                console.log("blur:::" + lastSel);
                            }
                        }
                    ]
                }
            }
        ],
        pager: "#p_tbDepPenPIPFC",
        viewrecords: true,
        caption: "COMPLETE TODOS LOS PARAMETROS",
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
                $("#tbDepPenPIPFC").saveRow(lastSel, true, 'clientArray');
                $("#tbDepPenPIPFC").editRow(rowid, true, pickdates);
                lastSel = rowid;
            }
        }
    });
    $("#divPIPFC .ui-jqgrid-titlebar-close").hide();
}

function asignarEventosPIPF(listaProvincias, listatipofuentes) {
    $("#btnBuscarPIPF").click(buscarPIPF);
    $("#btnGenerarPIPF").click(function () {
        $("#btnGenerarPIPF").focus();
        setTimeout(function () {
            if (!hayDatosVaciosTablaPtosFijosPIPFC()) {
                console.log("listo para grabar");
                $("#mensajePIPF").html("");
                $("#dialog-ConfirmaGenerarPIPFC").dialog("open");
            } else {
                console.log("Problemas!");
                //$("#mensajePIPF").html("<span class='lbFracaso'>ERROR : DEBE COMPLETAR TODOS LOS DATOS</span>");
                gotoHead();
            }
        }, T_SMALL);
    });
    $("#btnLimpiarPIPF").click(function () {
        $("#dialog-ConfirmaLimpiarPIPFC").dialog("open");
    });
    saltoSiguiente("#txt_idZonalPIPF", "#txt_idLocalidadPIPF");
    saltoSiguiente("#txt_idLocalidadPIPF", "#txt_idTipoFuentePIPF");

    cargaDataAutoComp(listatipofuentes, "#txt_idTipoFuentePIPF", "#txt_descTipoFuentePIPF", "#btnBuscarPIPF", null, null, '9020');

    cargaDataAutoComp(listaProvincias, "#txt_idZonalPIPF", "#txt_descZonalPIPF", "#txt_idLocalidadPIPF",
            function (idProvincia) {
                obtenerDistritos(idProvincia, 0, "#txt_idLocalidadPIPF", "#txt_descLocalidadPIPF", "#txt_idTipoFuentePIPF", function () {
                    setTimeout(function () {
                        $("#txt_idTipoFuentePIPF").focus();
                    }, 100);
                }, false);
            }, null, null, null);

    cargarParametrosPorDefecto();
}

function iniciarPIPF() {
    $("#divPIPF").css("display", "inherit");
}

function buscarPIPF() {
    $("#btnGenerarPIPF").button("option", "disabled", true);
    cargarParametrosPorDefecto();
    /*metodosJava.obtenerListadoPuntosPorDistrito(1, $("#txt_idZonalPIPF").val(), $("#txt_idLocalidadPIPF").val(), 0, $("#txt_idTipoFuentePIPF").val(), {
        callback: function (data) {
            var datajson = JSON.parse(decodificaHtml(data));
            var datos = JSON.parse(datajson.data);
            cargaDataAutoComp(datos, "#txt_idPuntoPIPF", "#txt_descPuntoPIPF", "#txt_idPuntoPIPF", function () {
                cargarParametrosPorDefecto();
                existe_programa_punto($("#txt_idPuntoPIPF").val());
            }, null, null);
            $("#txt_idPuntoPIPF").val('');
            $("#txt_descPuntoPIPF").val('');
            if (datos != "") {
                //                $("#btnGenerarPIPF").button("option", "disabled", true);
                $("#txt_idPuntoPIPF").focus();
                $("#mensajePIPF").html("<span class='lbinfo'>SE CARGARON PUNTOS CORRECTAMENTE</span>");
            } else {
                $("#txt_idTipoFuentePIPF").focus();
                $("#mensajePIPF").html("<span class='lbFracaso'>ERROR : NO SE ENCONTRARON PUNTOS</span>");
                gotoHead();
            }
        }, async: false
    });*/
	
	function obtenerListadoPuntosPorDistrito(data) {
	            var datajson = JSON.parse(decodificaHtml(data));
	            var datos = JSON.parse(datajson.data);
	            cargaDataAutoComp(datos, "#txt_idPuntoPIPF", "#txt_descPuntoPIPF", "#txt_idPuntoPIPF", function () {
	                cargarParametrosPorDefecto();
	                existe_programa_punto($("#txt_idPuntoPIPF").val());
	            }, null, null);
	            $("#txt_idPuntoPIPF").val('');
	            $("#txt_descPuntoPIPF").val('');
	            if (datos != "") {
	                //                $("#btnGenerarPIPF").button("option", "disabled", true);
	                $("#txt_idPuntoPIPF").focus();
	                $("#mensajePIPF").html("<span class='lbinfo'>SE CARGARON PUNTOS CORRECTAMENTE</span>");
	            } else {
	                $("#txt_idTipoFuentePIPF").focus();
	                $("#mensajePIPF").html("<span class='lbFracaso'>ERROR : NO SE ENCONTRARON PUNTOS</span>");
	                gotoHead();
	            }
	}
	const params = new URLSearchParams({
				tipoBusqueda:1, 
				idProvincia:$("#txt_idZonalPIPF").val(), 
				idDistrito:$("#txt_idLocalidadPIPF").val(), 
				idZonal:0, 
				categoriaPunto:$("#txt_idTipoFuentePIPF").val()
			  });

			  fetch(`/SistemaComercialEPS/api/metodos/listado-puntos-distrito?${params}`)
			    .then(response => {
			      if (!response.ok) {
			        throw new Error(`HTTP error! status: ${response.status}`);
			      }
			      return response.json();
			    })
			    .then(data => {
			      console.log('Resultado:', data);
				  obtenerListadoPuntosPorDistrito(data);
			    })
			    .catch(error => {
			      console.error('Error al hacer fetch:', error);
			    });
}

function existe_programa_punto(idPunto) {
    var data = new Object();
    data.idPunto = esn($.trim(idPunto));
    ajaxGeneral("buscarPuntoProgramaAnual.htm", data,
            function () {
                $("#btnGenerarPIPF").button('option', 'disabled', true);
                $("#mensajePIPF").html("<span class='lbinfo2'>BUSCANDO PUNTO EN PROGRAMA DE INSPECCI&Oacute;N DE PUNTOS FIJOS ACTUAL...</span>");
            }, function (dataRecibida) {
        ejecutarSuccessDefault(dataRecibida, function (msg, data) {
            $("#mensajePIPF").html("<span class='lbinfo'>PUNTO HABILITADO PARA GENERAR PROGRAMA ANUAL DE INSPECCI&Oacute;N DE PUNTOS FIJOS</span>");
            $("#btnGenerarPIPF").button("option", "disabled", false);
        }, function (msg, dataFracaso) {
            $("#mensajePIPF").html(msg);
            $("#btnGenerarPIPF").button("option", "disabled", true);
        }, function (msg) {
            $("#mensajePIPF").html(msg);
            $("#btnGenerarPIPF").button("option", "disabled", true);
        });

    }, function () {
    }, function () {
    }
    );
}
function cargarParametrosPorDefecto() {
    /*metodosJava.obtenerParametrosPruebas({
        callback: function (data2) {
            var datajson2 = JSON.parse(decodificaHtml(data2));
            var datos2 = JSON.parse(datajson2.data);
            for (var i in datos2) {
                //datos2[i].frecuencia = '';
                datos2[i].fechaini = '';
            }
            $("#tbDepPenPIPFC").clearGridData();
            $("#tbDepPenPIPFC").setDataJQrid(datos2);
            $("#tbDepPenPIPFC").trigger('reloadGrid');
        }, async: true
    });*/
	function obtenerParametrosPruebas(data2) {
	            var datajson2 = JSON.parse(decodificaHtml(data2));
	            var datos2 = JSON.parse(datajson2.data);
	            for (var i in datos2) {
	                //datos2[i].frecuencia = '';
	                datos2[i].fechaini = '';
	            }
	            $("#tbDepPenPIPFC").clearGridData();
	            $("#tbDepPenPIPFC").setDataJQrid(datos2);
	            $("#tbDepPenPIPFC").trigger('reloadGrid');
	}

  fetch(`/SistemaComercialEPS/api/metodos/obtener-parametros-pruebas`)
    .then(response => {
      if (!response.ok) {
        throw new Error(`HTTP error! status: ${response.status}`);
      }
      return response.json();
    })
    .then(data => {
      console.log('Resultado:', data);
	  obtenerParametrosPruebas(data);
    })
    .catch(error => {
      console.error('Error al hacer fetch:', error);
    });

}

function pickdates(id) {
    jQuery("#" + id + "_fechaini", "#tbDepPenPIPFC").datepicker({
        firstDay: 1,
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
//        maxDate: fechaActual
        //        ,
        onSelect: function () {
            // $("#btnGenerarPIPF").focus();
            $("#tbDepPenPIPFC").saveRow(id, false, 'clientArray');
        }
    });
}

function guardarProgramaControlCalidad_Cal() {
    var data = new Object();
    data.idProvincia = esn($.trim($("#txt_idZonalPIPF").val()));
    data.idDistrito = esn($.trim($("#txt_idLocalidadPIPF").val()));
    data.idPunto = esn($.trim($("#txt_idPuntoPIPF").val()));
    var array_parametros = new Array();
    var lista = $("#tbDepPenPIPFC").getGridParam('data');
    var pto;
    for (var i in lista) {
        var parametro = new Object();
        pto = lista[i];
        parametro.codigoparametro = pto.codigoparametro;
        parametro.frecuencia = pto.frecuencia;
        parametro.fechaini = pto.fechaini;
        array_parametros.push(parametro);
    }
    data.parametros = JSON.stringify(array_parametros);
    //desde aqui se envian datos
    ajaxGeneral("guardarProgramaControlCalidad.htm", data,
            function () {
                $("#btnGenerarPIPF").button('option', 'disabled', true);
                $("#btnBuscarPIPF").button('option', 'disabled', true);
                $("#btnLimpiarPIPF").button('option', 'disabled', true);
                $("#mensajePIPF").html("<span class='lbinfo2'>GUARDANDO PROGRAMA DE INSPECCI&Oacute;N DE PUNTOS FIJOS, ESPERE POR FAVOR...</span>");
                gotoHead();
                $(document.body).css({'cursor': 'wait'});
            }, function (dataRecibida) {
        ejecutarSuccessDefault(dataRecibida, function (msg, data) {
            $("#mensajePIPF").html(msg);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
            $("#btnBuscarPIPF").button('option', 'disabled', false);
            $("#btnLimpiarPIPF").button('option', 'disabled', false);
//                buscarAccionAnular(false);
            //                $("#txtMotivoRegAnu_Accion_CAS").val("");
        }, function (msg, dataFracaso) {
            $("#mensajePIPF").html(msg);
            $("#btnGenerarPIPF").button("option", "disabled", false);
            $("#btnBuscarPIPF").button('option', 'disabled', false);
            $("#btnLimpiarPIPF").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajePIPF").html(msg);
            $("#btnGenerarPIPF").button("option", "disabled", false);
            $("#btnBuscarPIPF").button('option', 'disabled', false);
            $("#btnLimpiarPIPF").button('option', 'disabled', false);
        });

    }, function () {
    }, function () {
    }
    );
//fin de envio de datos
}

function hayDatosVaciosTablaPtosFijosPIPFC() {

    var lista = $("#tbDepPenPIPFC").getGridParam('data');
    var pto;
    for (var i in lista) {
        pto = lista[i];
        if (!isNotVacio(pto.fechaini) || !isNotVacio(pto.frecuencia)) {
            $("#mensajePIPF").html("<span class='lbFracaso'>FALTAN DATOS EN PAR&Aacute;METRO " + pto.codigoparametro + " - " + pto.descripcion + "</span>");
            return true;
        }
    }
    return false;
}