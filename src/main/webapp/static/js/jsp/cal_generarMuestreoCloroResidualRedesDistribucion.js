var id_row_selected_GMCRRD = 0;
var array_puntos_seleccionados_GMCRRD = [];
var dataPuntosParaGridModal = new Array();
var cantidad_generado_guardado_GMCRRD = 0;
var cantidad_por_generar_guardar_GMCRRD = 1;
var mensajeGenerarTodos_GMCRRD = "&#191; DESEA GENERAR (SIN GUARDAR) TODOS LAS INSPECCIONES INGRESADAS ?";
var mensajeGuardarTodos_GMCRRD = "&#191; DESEA GUARDAR LAS INSPECCIONES INGRESADAS ?"
var mensaje_generarMasCien_GMCRRD = "<br><strong style='color:#e0410a;'>&#161; TENGA EN CUENTA ! SE GENERAR&Aacute;N M&Aacute;S DE CIEN (100) FECHAS, &Eacute;STO PUEDE TARDAR UNOS MINUTOS</strong>";
var mensaje_guardarMasCien_GMCRRD = "<br><strong style='color:#e0410a;'>&#161; TENGA EN CUENTA ! SE GUARDAR&Aacute;N M&Aacute;S DE CIEN (100) FECHAS, &Eacute;STO PUEDE TARDAR UNOS MINUTOS</strong>";
function inicializar_cal_generarMuestreoCloroResidualRedesDistribucion(listaProvincias) {
    crearComponentesGMCRRD();
    asignarEventosGMCRRD(listaProvincias);
    iniciarGMCRRD();
    crearDialogMensajeConfirmacionTresOpciones("#dialog-ElegirTipoGeneradoGMCRRDC", null,
            function () {
                $("#mensajeGMCRRD").html("");
                generarGMCRRD(id_row_selected_GMCRRD, 1, '');
            },
            function () {
                generarGMCRRD(id_row_selected_GMCRRD, 2, '');
            }, "&#191; QU&Eacute; TIPO DE GENERACI&Oacute;N DESEA REALIZAR ?", null, null, "SOLO GENERAR", "GENERAR Y GUARDAR", null, "SELECCIONE TIPO DE GENERACI&Oacute;N", null, null);
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGenerarTodosMCRRDC", null,
            function () {
                $("#mensajeGMCRRD").html("");
                generarTodosGMCRRD();
            }, null, "&#191; DESEA GENERAR (SIN GUARDAR) TODOS LAS INSPECCIONES INGRESADAS ?", null, null, null, null, null, "CONFIRME GENERACI&Oacute;N");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarGMCRRDC", null,
            function () {
                $("#mensajeGMCRRD").html("");
                guardarGMCRRD();
            }, null, "&#191; DESEA GUARDAR LAS INSPECCIONES INGRESADAS ?", null, null, null, null, null, "CONFIRME GUARDADO DE PROGRAMA");
    $("#btnTodosGMCRRD").button('option', 'disabled', true);
    $("#btnGuardarGMCRRD").button('option', 'disabled', true);
    crearDialogMensajeConfirmacion("#dialog-AsignarMuestrasDefectoGMCRRDC", function () {
        $("#dialog-AsignarMuestrasDefectoGMCRRDC").html("<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>&#191; DESEA ESTABLECER UNA CANTIDAD DE MUESTRAS POR DEFECTO ?<br><input type='text' id='valorDefectoGMCRRD' onkeydown=\"return permiteOnkeyDown(event, \'num\')\" /></span></strong></p>");
        $("#valorDefectoGMCRRD").val(1);
        $("#valorDefectoGMCRRD").select();
        $("#valorDefectoGMCRRD").focus();
    }, function () {
        $("#mensajeGMCRRD").html("");
        var valor_defecto = $("#valorDefectoGMCRRD").val();
        buscarGMCRRD(valor_defecto);
    }, function () {
        buscarGMCRRD(0);
    }, "", null, null, "ESTABLECER", "NO", null, "ESTABLECER UN VALOR POR DEFECTO ");
    crearDialogInformacion("#puntosGMCRRDC", function () {
        cargarDataGridModalGMCRRD(JSON.parse(dataPuntosParaGridModal.toString()));
    }, 750, 500, "CERRAR", "PUNTOS");
    crearGridModalGMCRRD();
    $("#txt_idZonalGMCRRD").focus();
}

function crearGridModalGMCRRD() {
    $("#tbpuntosGMCRRDC").jqGrid({
        datatype: "local",
        height: "auto",
        width: 730,
        rowNum: 10,
        rowList: [5, 10, 15],
        colNames: ['SUMINISTRO', 'NOMBRE CLIENTE', 'DIRECCI&Oacute;N', 'ID SECTOR AGUA','SECTOR AGUA','ID SECTOR COMERCIAL'],
        colModel: [
            {
                name: 'ni',
                index: 'ni',
                sortable: false,
                align: 'center',
                width: 80
            },
            {
                name: 'nombre',
                index: 'nombre',
                width: 250,
                sortable: false,
                align: 'center'
            },
            {
                name: 'direccion',
                index: 'direccion',
                width: 400,
                align: 'center',
                sortable: false
            },
            {
                name: 'idSectorAgua',
                index: 'idSectorAgua',
                hidden: true
            },
            {
                name: 'sectorAgua',
                index: 'sectorAgua',
                hidden: true
            },
            {
                name: 'idSectorComercial',
                index: 'idSectorComercial',
                hidden: true
            }
        ],
        pager: "#p_tbpuntosGMCRRDC",
        viewrecords: true,
        caption: "LISTA DE PUNTOS",
        hidegrid: false,
        grouping: true,
        groupingView: {
            groupField: ['sectorAgua'],
            groupColumnShow: [false],
            groupCollapse: false,
            groupOrder: ['asc']
        }
    });
}
function cargarDataGridModalGMCRRD(data) {
    $("#tbpuntosGMCRRDC").clearGridData();
    $("#tbpuntosGMCRRDC").setDataJQrid(data);
    $("#tbpuntosGMCRRDC").trigger('reloadGrid');
}
function crearComponentesGMCRRD() {
    $("#btnBuscarGMCRRD").button();
    $("#btnTodosGMCRRD").button();
    $("#btnGuardarGMCRRD").button();
    estilizaBoton("#btnBuscarGMCRRD", BTN.BUSCAR);
    estilizaBoton("#btnTodosGMCRRD", BTN.GENERAR);
    estilizaBoton("#btnGuardarGMCRRD", BTN.GENERAR);
    $("#txt_FechaInicioGMCRRD").datepicker({
        firstDay: 1,
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {
            $("#txt_FechaFinGMCRRD").datepicker("option", "minDate", $("#txt_FechaInicioGMCRRD").val());
            setTimeout(function () {
                $("#txt_FechaFinGMCRRD").focus();
            }, 100);
        }
    });
    $("#txt_FechaFinGMCRRD").datepicker({
        firstDay: 1,
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {
            setTimeout(function () {
                $("#btnBuscarGMCRRD").focus();
            }, 100);
        }
    });
    $("#tbDepPenGMCRRDC").jqGrid({
        datatype: "local",
        height: 300,
        width: 650,
        rowNum: 10,
        rowList: [5, 10, 15],
        colNames: ['id', 'Fecha', 'Cantidad Muestras', '', 'N&deg; Programa', '', ''],
        colModel: [
            {
                name: 'id',
                hidden: true
            },
            {
                name: 'fecha',
                index: 'fecha',
                width: 100,
                sortable: false,
                align: 'center'
            },
            {
                name: 'cantidad',
                index: 'cantidad',
                width: 100,
                align: 'center',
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
                name: 'estado',
                sortable: false,
                align: 'center',
                width: 100
            },
            {
                name: 'puntos',
                index: 'puntos',
                width: 100,
                align: 'center',
                sortable: false,
                hidden: true
            },
            {
                name: 'btnGenerar',
                index: 'btnGenerar',
                width: 150,
                align: 'center',
                sortable: false
            },
            {
                name: 'btnDetalle',
                index: 'btnDetalle',
                width: 100,
                align: 'center',
                sortable: false
            }
        ],
        pager: "#p_tbDepPenGMCRRDC",
        viewrecords: true,
        caption: "D&Iacute;AS PARA GENERAR",
        hidegrid: false,
        gridComplete: function () {
            $(".btnx120g").button();
            $(".btnx120d").button();
        }
    });
}

function elegirTipoGeneracion(fecha) {
    var cantidad = $("#txt" + fecha).val() || 0;
    if (cantidad > 0) {
        $("#mensajeGMCRRD").html("");
        id_row_selected_GMCRRD = fecha;
        $("#dialog-ElegirTipoGeneradoGMCRRDC").dialog("open");
    }
    else {
        $("#mensajeGMCRRD").html("<span class='lbFracaso'>EL TAMA&Nacute;O DE LA MUESTRA DEBE SER MAYOR A 0 CERO</span>");
    }
}
function elegirTipoGeneracionNuevamente(fecha) {
    $("#mensajeGMCRRD").html("");
    id_row_selected_GMCRRD = fecha;
    $("#dialog-ElegirTipoGeneradoGMCRRDC").dialog("open");
}
function asignarEventosGMCRRD(listaZonales) {
    $("#btnBuscarGMCRRD").click(function () {
        if ($("#txt_idZonalGMCRRD").val() != "" && $("#txt_idLocalidadGMCRRD").val() != "" && $("#txt_FechaInicioGMCRRD").val() != "" && $("#txt_FechaFinGMCRRD").val() != "") {
            var fechai = $("#txt_FechaInicioGMCRRD").val();
            var fechaf = $("#txt_FechaFinGMCRRD").val();
            if (cantidadFechas_GMCRRD(fechai, fechaf) >= 5) {//cantidad de fecha es >5
                $("#dialog-AsignarMuestrasDefectoGMCRRDC").dialog("open");
            } else {
                buscarGMCRRD(0);
            }
        } else {
            $("#mensajeGMCRRD").html("<span class='lbFracaso'>DEBE COMPLETAR TODOS LO CAMPOS</span>");
        }
    });
    saltoSiguiente("#txt_idZonalGMCRRD", "#txt_idLocalidadGMCRRD");
    saltoSiguiente("#txt_FechaInicioGMCRRD", "#txt_FechaFinGMCRRD");
    saltoSiguiente("#txt_FechaFinGMCRRD", "#btnBuscarGMCRRD");
    cargaDataAutoComp(listaZonales, "#txt_idZonalGMCRRD", "#txt_descZonalGMCRRD", "#txt_idLocalidadGMCRRD",
            function (idProvincia) {
//                $("#txt_idLocalidadGMCRRD").val("");
//                $("#txt_descLocalidadGMCRRD").val("");
                obtenerDistritos(idProvincia, 0, "#txt_idLocalidadGMCRRD", "#txt_descLocalidadGMCRRD", "#txt_FechaInicioGMCRRD", function () {
                    setTimeout(function () {
                        $("#txt_FechaInicioGMCRRD").focus();
                    }, 100);
                }, false);
            }
    );
    $("#btnTodosGMCRRD").click(function () {
        if (!existen_cantidades_vacios_o_ceros() && !estan_todos_generados_o_guardados()) {
            $("#mensajeGMCRRD").html("");
            $("#dialog-ConfirmaGenerarTodosMCRRDC").dialog("open");
            $("#dialog-ConfirmaGenerarTodosMCRRDC").html("<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>" + ((calcularCantidadDias($("#txt_FechaInicioGMCRRD").val(), $("#txt_FechaFinGMCRRD").val()) >= 100) ? (mensajeGenerarTodos_GMCRRD + mensaje_generarMasCien_GMCRRD) : (mensajeGenerarTodos_GMCRRD)) + "</span></strong></p>");
        } else {
            if (existen_cantidades_vacios_o_ceros()) {
                $("#mensajeGMCRRD").html("<span class='lbFracaso'>EL TAMA&Nacute;O DE LA MUESTRA DEBE SER MAYOR A 0 CERO</span>");
                $("#btnTodosGMCRRD").button('option', 'disabled', false);
            } else {
                $("#mensajeGMCRRD").html("<span class='lbFracaso'>TODAS LAS FECHAS YA HAN SIDO GENERADAS</span>");
            }

            gotoHead();
        }
    });
    $("#btnGuardarGMCRRD").click(function () {
        if (!existen_cantidades_vacios_o_ceros() && !estan_todos_generados_y_guardados()) {
            $("#mensajeGMCRRD").html("");
            $("#dialog-ConfirmaGuardarGMCRRDC").dialog("open");
            $("#dialog-ConfirmaGuardarGMCRRDC").html("<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>" + ((calcularCantidadDias($("#txt_FechaInicioGMCRRD").val(), $("#txt_FechaFinGMCRRD").val()) >= 100) ? (mensajeGuardarTodos_GMCRRD + mensaje_guardarMasCien_GMCRRD) : (mensajeGuardarTodos_GMCRRD)) + "</span></strong></p>");
        } else {
            if (existen_cantidades_vacios_o_ceros()) {
                $("#mensajeGMCRRD").html("<span class='lbFracaso'>EL TAMA&Nacute;O DE LA MUESTRA DEBE SER MAYOR A 0 CERO</span>");
                $("#btnGuardarGMCRRD").button('option', 'disabled', false);
            } else {
                $("#mensajeGMCRRD").html("<span class='lbFracaso'>TODAS LAS FECHAS YA HAN SIDO GENERADAS Y GUARDADAS</span>");
            }
            gotoHead();
        }
    });
}

function iniciarGMCRRD() {
    $("#divGMCRRD").css("display", "inherit");
}
function cantidadFechas_GMCRRD(fechai, fechaf) {
    var cantidadFechas = 0;
    var fechaAct = new Date(convertirDMAtoAMD_GMCRRD(fechai));
    var fechaMax = new Date(convertirDMAtoAMD_GMCRRD(fechaf));
    while (fechaAct <= fechaMax) {
        fechaAct = new Date(convertirDMAtoAMD_GMCRRD(sumaFecha(cantidadFechas + 1, new String(fechai))));
        cantidadFechas = cantidadFechas + 1;
    }
    return cantidadFechas;
}
function buscarGMCRRD(cantidad_defecto) {
    id_row_selected_GMCRRD = 0;
    cantidad_generado_guardado_GMCRRD = 0;
    cantidad_por_generar_guardar_GMCRRD = 1;
    dataPuntosParaGridModal = new Array();
    $("#tbDepPenGMCRRDC").clearGridData();
    $("#tbpuntosGMCRRDC").clearGridData();
    if ($("#txt_idZonalGMCRRD").val() != "" && $("#txt_idLocalidadGMCRRD").val() != "" && $("#txt_FechaInicioGMCRRD").val() != "" && $("#txt_FechaFinGMCRRD").val() != "") {
        if (cantidad_defecto <= 0) {
            $("#mensajeGMCRRD").html("<span class='lbinfo'>INGRESE CANTIDAD DE MUESTRAS</span>");
        }
        var i = 0;
        var fechas = new Array();
        var fechaActual = new Date(convertirDMAtoAMD_GMCRRD($("#txt_FechaInicioGMCRRD").val()));
        var fechaMaxima = new Date(convertirDMAtoAMD_GMCRRD($("#txt_FechaFinGMCRRD").val()));
        while (fechaActual <= fechaMaxima) {
            var registro = new Object();
            registro.fecha = sumaFecha(i, new String($("#txt_FechaInicioGMCRRD").val()));
            registro.id = obtenerIdDia(registro.fecha);
            registro.cantidad = '<input id="txt' + registro.id + '" style="text-align:center;" type="text" value="' + ((cantidad_defecto > 0) ? (cantidad_defecto) : ("")) + '" size="5">';
            registro.estado = "POR GENERAR";
            registro.puntos = "";
            registro.btnGenerar = '<button onclick="elegirTipoGeneracion(' + registro.id + ');" class="btnx120g">GENERAR</button>';
            registro.btnDetalle = '<button disabled onclick="verDetalleGMCRRD(' + registro.id + ');" class="btnx120d">VER DETALLE</button>';
            fechas.push(registro);
            //fechas.push(sumaFecha(i, new String($("#txt_FechaInicioGMCRRD").val())));
            fechaActual = new Date(convertirDMAtoAMD_GMCRRD(sumaFecha(i + 1, new String($("#txt_FechaInicioGMCRRD").val()))));
            i = i + 1;
        }
        $("#tbDepPenGMCRRDC").clearGridData();
        $("#tbDepPenGMCRRDC").setDataJQrid(fechas);
        $("#tbDepPenGMCRRDC").trigger('reloadGrid');
        $("#btnTodosGMCRRD").button('option', 'disabled', false);
        $("#btnGuardarGMCRRD").button('option', 'disabled', false);
    }
    else {
        $("#mensajeGMCRRD").html("<span class='lbFracaso'>DEBE COMPLETAR TODOS LO CAMPOS</span>");
    }
}

sumaFecha = function (d, fecha)
{
    var aFecha = fecha.split('/');
    fecha = aFecha[2] + '/' + aFecha[1] + '/' + aFecha[0];
    fecha = new Date(fecha);
    fecha.setDate(fecha.getDate() + parseInt(d));
    var anno = fecha.getFullYear();
    var mes = fecha.getMonth() + 1;
    var dia = fecha.getDate();
    mes = (mes < 10) ? ("0" + mes) : mes;
    dia = (dia < 10) ? ("0" + dia) : dia;
    var fechaFinal = dia + "/" + mes + "/" + anno;
    return (fechaFinal);
}

//de JS dd/mm/aaaa to aaaa/mm/dd ó aaaa/mm/dd to dd/mm/aaaa 
function convertirDMAtoAMD_GMCRRD(fecha) {
    var aFecha = fecha.split('/');
    fecha = aFecha[2] + '/' + aFecha[1] + '/' + aFecha[0];
    return fecha;
}

obtenerIdDia = function (fecha) {
    var aFecha = fecha.split('/');
    fecha = aFecha[2] + '/' + aFecha[1] + '/' + aFecha[0];
    fecha = new Date(fecha);
    var anno = fecha.getFullYear();
    var mes = fecha.getMonth() + 1;
    var dia = fecha.getDate();
    return "" + anno + ((mes < 10) ? ("0" + mes) : (mes)) + ((dia < 10) ? ("0" + dia) : (dia));
}

function generarGMCRRD(fecha, tipo_generado, array_suministros) {
    var datos = new Object();
    if (tipo_generado == 1) {
// datos.cantidad = $("#txt" + fecha).val() || 0;
        datos.cantidad = ((($("#txt" + fecha).val() || 0) != 0) ? ($("#txt" + fecha).val()) : ($("#tbDepPenGMCRRDC").getRowData(fecha).cantidad));
    } else if (tipo_generado == 2) {
        datos.cantidad = ((($("#txt" + fecha).val() || 0) != 0) ? ($("#txt" + fecha).val()) : ($("#tbDepPenGMCRRDC").getRowData(fecha).cantidad));
    }

    if (datos.cantidad > 0) {
        datos.zonal = $("#txt_idZonalGMCRRD").val();
        datos.localidad = $("#txt_idLocalidadGMCRRD").val();
        datos.inicio = $("#tbDepPenGMCRRDC").getRowData(fecha).fecha;//aqui
        datos.fin = $("#txt_FechaFinGMCRRD").val();
        datos.tipo_generado = tipo_generado;
        datos.array_suministros = array_suministros;
        if (cantidad_por_generar_guardar_GMCRRD == 1) {
            $("#mensajeGMCRRD").html("<span class='lbinfo2'>GUARDANDO PROGRAMA DE INSPECCI&Oacute;N DE " + datos.cantidad + " SUMINISTRO(S) POR SECTOR PARA FECHA " + datos.inicio + " </span>");
            bloqueaContenedorProgressBar("#divGMCRRD", "#divProgressBarGMCRRD");
        }
        gotoHead();
       /* metodosJava.generarMuestraAleatoriaCloroResidualRedesDeDistribucion(datos.zonal, datos.localidad, datos.inicio, datos.cantidad, datos.tipo_generado, datos.array_suministros, {
            callback: function (data) {
                var data_de_grid = [];
                var dataGrid = $("#tbDepPenGMCRRDC").getGridParam('data');
                for (var i in dataGrid) {
                    var objeto_row = new Object();
                    if (dataGrid[i].id == fecha) {
                        dataGrid[i].cantidad = datos.cantidad;
                        dataGrid[i].puntos = JSON.parse(data).data;
                        if (tipo_generado == 1) {
                            dataGrid[i].estado = "GENERADO";
                            dataGrid[i].btnGenerar = '<button onclick="elegirTipoGeneracionNuevamente(' + dataGrid[i].id + ');" class="btnx120g">VOLVER A GENERAR</button>';
                        } else if (tipo_generado == 2) {
                            dataGrid[i].estado = "GENERADO Y GUARDADO";
                            dataGrid[i].btnGenerar = "----";
                        }
                        objeto_row.btnGenerar = dataGrid[i].btnGenerar;
                        objeto_row.btnDetalle = '<button onclick="verDetalleGMCRRD(' + dataGrid[i].id + ');" class="btnx120d">VER DETALLE</button>';
                        objeto_row.cantidad = dataGrid[i].cantidad;
                        objeto_row.estado = dataGrid[i].estado;
                        objeto_row.fecha = dataGrid[i].fecha;
                        objeto_row.id = dataGrid[i].id;
                        objeto_row.puntos = dataGrid[i].puntos;
                        data_de_grid.push(objeto_row);
                    } else {
                        objeto_row.btnGenerar = dataGrid[i].btnGenerar;
                        objeto_row.btnDetalle = dataGrid[i].btnDetalle;
                        if ($("#txt" + dataGrid[i].id + "").val() != undefined) {
                            objeto_row.cantidad = '<input id="txt' + dataGrid[i].id + '" style="text-align:center;" value="' + $("#txt" + dataGrid[i].id + "").val() + '" type="text" size="5">'
                        } else {
                            objeto_row.cantidad = dataGrid[i].cantidad;
                        }
                        objeto_row.estado = dataGrid[i].estado;
                        objeto_row.fecha = dataGrid[i].fecha;
                        objeto_row.id = dataGrid[i].id;
                        objeto_row.puntos = dataGrid[i].puntos;
                        data_de_grid.push(objeto_row);
                    }
                }
                $("#tbDepPenGMCRRDC").setDataJQrid(data_de_grid);
                $("#tbDepPenGMCRRDC").trigger('reloadGrid');
                cantidad_generado_guardado_GMCRRD++;
                setValorMensajeProgressBar("#divProgressBarGMCRRD", (cantidad_generado_guardado_GMCRRD * 100) / cantidad_por_generar_guardar_GMCRRD);
                var datajson = JSON.parse(data);
                if (cantidad_generado_guardado_GMCRRD == cantidad_por_generar_guardar_GMCRRD) {
                    if (datajson.id == 1) {
                        $("#mensajeGMCRRD").html("<span class='lbinfo'>" + datajson.mensaje + "</span>");
                    } else if (datajson.id == 0 || datajson.id == 2) {
                        $("#mensajeGMCRRD").html("<span class='lbFracaso'>" + datajson.mensaje + "</span>");
                    } else if (datajson.id == 3) {
                        $("#mensajeGMCRRD").html("<span class='lbFracaso'>" + datajson.mensaje + "</span>");
                    }
                    cantidad_generado_guardado_GMCRRD = 0;
                    cantidad_por_generar_guardar_GMCRRD = 1;
                    desbloqueaContenedorProgressBar("#divGMCRRD");
                }
            }});*/
		function generarMuestraAleatoriaCloroResidualRedesDeDistribucion(data) {
			                var data_de_grid = [];
			                var dataGrid = $("#tbDepPenGMCRRDC").getGridParam('data');
			                for (var i in dataGrid) {
			                    var objeto_row = new Object();
			                    if (dataGrid[i].id == fecha) {
			                        dataGrid[i].cantidad = datos.cantidad;
			                        dataGrid[i].puntos = JSON.parse(data).data;
			                        if (tipo_generado == 1) {
			                            dataGrid[i].estado = "GENERADO";
			                            dataGrid[i].btnGenerar = '<button onclick="elegirTipoGeneracionNuevamente(' + dataGrid[i].id + ');" class="btnx120g">VOLVER A GENERAR</button>';
			                        } else if (tipo_generado == 2) {
			                            dataGrid[i].estado = "GENERADO Y GUARDADO";
			                            dataGrid[i].btnGenerar = "----";
			                        }
			                        objeto_row.btnGenerar = dataGrid[i].btnGenerar;
			                        objeto_row.btnDetalle = '<button onclick="verDetalleGMCRRD(' + dataGrid[i].id + ');" class="btnx120d">VER DETALLE</button>';
			                        objeto_row.cantidad = dataGrid[i].cantidad;
			                        objeto_row.estado = dataGrid[i].estado;
			                        objeto_row.fecha = dataGrid[i].fecha;
			                        objeto_row.id = dataGrid[i].id;
			                        objeto_row.puntos = dataGrid[i].puntos;
			                        data_de_grid.push(objeto_row);
			                    } else {
			                        objeto_row.btnGenerar = dataGrid[i].btnGenerar;
			                        objeto_row.btnDetalle = dataGrid[i].btnDetalle;
			                        if ($("#txt" + dataGrid[i].id + "").val() != undefined) {
			                            objeto_row.cantidad = '<input id="txt' + dataGrid[i].id + '" style="text-align:center;" value="' + $("#txt" + dataGrid[i].id + "").val() + '" type="text" size="5">'
			                        } else {
			                            objeto_row.cantidad = dataGrid[i].cantidad;
			                        }
			                        objeto_row.estado = dataGrid[i].estado;
			                        objeto_row.fecha = dataGrid[i].fecha;
			                        objeto_row.id = dataGrid[i].id;
			                        objeto_row.puntos = dataGrid[i].puntos;
			                        data_de_grid.push(objeto_row);
			                    }
			                }
			                $("#tbDepPenGMCRRDC").setDataJQrid(data_de_grid);
			                $("#tbDepPenGMCRRDC").trigger('reloadGrid');
			                cantidad_generado_guardado_GMCRRD++;
			                setValorMensajeProgressBar("#divProgressBarGMCRRD", (cantidad_generado_guardado_GMCRRD * 100) / cantidad_por_generar_guardar_GMCRRD);
			                var datajson = JSON.parse(data);
			                if (cantidad_generado_guardado_GMCRRD == cantidad_por_generar_guardar_GMCRRD) {
			                    if (datajson.id == 1) {
			                        $("#mensajeGMCRRD").html("<span class='lbinfo'>" + datajson.mensaje + "</span>");
			                    } else if (datajson.id == 0 || datajson.id == 2) {
			                        $("#mensajeGMCRRD").html("<span class='lbFracaso'>" + datajson.mensaje + "</span>");
			                    } else if (datajson.id == 3) {
			                        $("#mensajeGMCRRD").html("<span class='lbFracaso'>" + datajson.mensaje + "</span>");
			                    }
			                    cantidad_generado_guardado_GMCRRD = 0;
			                    cantidad_por_generar_guardar_GMCRRD = 1;
			                    desbloqueaContenedorProgressBar("#divGMCRRD");
			                }
		}
 
		  const params = new URLSearchParams({
			idZonal: datos.zonal, 
			idLocalidad: datos.localidad, 
			inicio: datos.inicio, 
			cantidadMuestras: datos.cantidad, 
			tipo_generado: datos.tipo_generado, 
			array_suministros: datos.array_suministros
		  });

		  fetch(`/SistemaComercialEPS/api/metodos/muestra-aleatoria-cloro?${params}`)
		    .then(response => {
		      if (!response.ok) {
		        throw new Error(`HTTP error! status: ${response.status}`);
		      }
		      return response.json();
		    })
		    .then(data => {
		      console.log('Resultado:', data);
			  generarMuestraAleatoriaCloroResidualRedesDeDistribucion(data);
		    })
		    .catch(error => {
		      console.error('Error al hacer fetch:', error);
		    });

		  
    } else {
        $("#mensajeGMCRRD").html("<span class='lbFracaso'>EL TAMA&Nacute;O DE LA MUESTRA DEBE SER MAYOR A 0 CERO</span>");
    }
}
function verDetalleGMCRRD(fecha) {
    var dataGrid = $("#tbDepPenGMCRRDC").getGridParam('data');
    for (var i in dataGrid) {
        if (dataGrid[i].id == fecha) {
            dataPuntosParaGridModal = dataGrid[i].puntos;
            break;
        }
    }
    $("#puntosGMCRRDC").dialog("open");
}
function existen_cantidades_vacios_o_ceros() {
    var existen_vacios = false;
    var dataGrid = $("#tbDepPenGMCRRDC").getGridParam('data');
    for (var i in dataGrid) {
        if (dataGrid[i].estado == "POR GENERAR") {
            if ($("#txt" + dataGrid[i].id + "").val() == "" || $("#txt" + dataGrid[i].id + "").val() == 0) {
                existen_vacios = true;
                break;
            }
        }
    }
    return existen_vacios;
}
function estan_todos_generados_o_guardados() {
    var estan = true;
    var dataGrid = $("#tbDepPenGMCRRDC").getGridParam('data');
    for (var i in dataGrid) {
        if (dataGrid[i].estado != "GENERADO" && dataGrid[i].estado != "GENERADO Y GUARDADO") {
            estan = false;
            break;
        }
    }
    return estan;
}
function estan_todos_generados_y_guardados() {
    var estan = true;
    var dataGrid = $("#tbDepPenGMCRRDC").getGridParam('data');
    for (var i in dataGrid) {
        if (dataGrid[i].estado != "GENERADO Y GUARDADO") {
            estan = false;
            break;
        }
    }
    return estan;
}
function actualizar_dataGridGMCRRD(cantidad) {
    var dataGrid = $("#tbDepPenGMCRRDC").getGridParam('data');
    var data_de_grid = [];
    for (var i in dataGrid) {
        var objeto_row = new Object();
        objeto_row.btnGenerar = dataGrid[i].btnGenerar;
        objeto_row.btnDetalle = dataGrid[i].btnDetalle;
        objeto_row.cantidad = (($("#txt" + dataGrid[i].id + "").val() != undefined) ? ('<input id="txt' + dataGrid[i].id + '" style="text-align:center;" type="text" value="' + $("#txt" + dataGrid[i].id + "").val() + '" size="5">') : (dataGrid[i].cantidad));
        objeto_row.estado = dataGrid[i].estado;
        objeto_row.fecha = dataGrid[i].fecha;
        objeto_row.id = dataGrid[i].id;
        objeto_row.puntos = dataGrid[i].puntos;
        data_de_grid.push(objeto_row);
    }
    $("#tbDepPenGMCRRDC").setDataJQrid(data_de_grid);
    $("#tbDepPenGMCRRDC").trigger('reloadGrid');
}
var opionesGMRC = null;
function generarTodosGMCRRD() { //aqui se debe crear array y ejecutar ajaxpool
    var dataGrid = $("#tbDepPenGMCRRDC").getGridParam('data');
    if (dataGrid.length < 5) {
        actualizar_dataGridGMCRRD();
    }
    dataGrid = $("#tbDepPenGMCRRDC").getGridParam('data');
    var pagina = $("#tbDepPenGMCRRDC").getGridParam('page');
    $("#tbDepPenGMCRRDC").setGridParam({rowNum: dataGrid.length});
    $("#tbDepPenGMCRRDC").setGridParam({page: 1});
    $("#tbDepPenGMCRRDC").setDataJQrid(dataGrid);
    $("#tbDepPenGMCRRDC").trigger('reloadGrid');
    cantidad_generado_guardado_GMCRRD = 0;
    cantidad_por_generar_guardar_GMCRRD = dataGrid.length;
    $("#mensajeGMCRRD").html("<span class='lbinfo2'>GENERANDO PROGRAMA DE INSPECCI&Oacute;N, ESPERE POR FAVOR...</span>");
    bloqueaContenedorProgressBar("#divGMCRRD", "#divProgressBarGMCRRD");
    gotoHead();
    console.log("se generaran " + cantidad_por_generar_guardar_GMCRRD);
    for (var i in dataGrid) {
        if (dataGrid[i].estado == "POR GENERAR") {
            var datos = new Object();
            datos.cantidad = ((($("#txt" + dataGrid[i].id).val() || 0) != 0) ? ($("#txt" + dataGrid[i].id).val()) : ($("#tbDepPenGMCRRDC").getRowData(dataGrid[i].id).cantidad));
            datos.idProvincia = $("#txt_idZonalGMCRRD").val();//provincia
            datos.idDistrito = $("#txt_idLocalidadGMCRRD").val();//distrito
            datos.inicio = $("#tbDepPenGMCRRDC").getRowData(dataGrid[i].id).fecha; //aqui
            datos.tipo_generado = 1;///porque es solo generado
            datos.array_suministros = '';
            datos.usuario_registro = $("#Dni_Usuario").val();
            //find e elctura de datos
            //generarGMCRRD(dataGrid[i].id, 1, ''); //aqui agregamos opciones a arrayPush
            agregarOpciones_GMCRRD(datos.idProvincia, datos.idDistrito, datos.inicio, datos.cantidad, datos.tipo_generado, datos.array_suministros, datos.usuario_registro);
        } else {
            cantidad_generado_guardado_GMCRRD++;
        }
    }
//ejecutamos
    setInterval(function () {
        if (ajaxPool_GMCRRDC.length < 1) {
            return;
        } else if (ajaxEjecutando_GMCRRDC == false) {
            ajaxEjecutando_GMCRRDC = true;
            ejecutarAjax(ajaxPool_GMCRRDC.shift());
        }
    }, 10);
//fin ejecucion
    var dataGrid = $("#tbDepPenGMCRRDC").getGridParam('data');
    $("#tbDepPenGMCRRDC").setGridParam({rowNum: 10});
    $("#tbDepPenGMCRRDC").setGridParam({page: pagina});
    $("#tbDepPenGMCRRDC").setDataJQrid(dataGrid);
    $("#tbDepPenGMCRRDC").trigger('reloadGrid');
    $("#btnTodosGMCRRD").button('option', 'disabled', true);
}
var ajaxPool_GMCRRDC = new Array();
var ajaxEjecutando_GMCRRDC = false;
function ejecutarAjax_GMCRRDC(opciones) {
    $.ajax(opciones);
}

function agregarOpciones_GMCRRD(idProvincia, idDistrito, fechaInicio, cantidadMuestras, tipo_generado, array_suministros, usuarioRegistro) {
    var opciones = {
        url: "seguridadComercial/generarMuestreoCloroResidualRedesDistribucion.htm",
        type: 'POST',
        data: {
            idProvincia: idProvincia,
            idDistrito: idDistrito,
            inicio: fechaInicio,
            cantidadMuestras: cantidadMuestras,
            tipo_generado: tipo_generado,
            array_suministros: array_suministros,
            usuarioRegistro: usuarioRegistro
        },
        success: function (data, textStatus, jqXHR) {
            var data_de_grid = [];
            var dataGrid = $("#tbDepPenGMCRRDC").getGridParam('data');
            for (var i in dataGrid) {
                var objeto_row = new Object();
                if (dataGrid[i].fecha == fechaInicio) {
                    dataGrid[i].cantidad = cantidadMuestras;
                    dataGrid[i].puntos = JSON.parse(data).data;
                    if (tipo_generado == 1) {
                        dataGrid[i].estado = "GENERADO";
                        dataGrid[i].btnGenerar = '<button onclick="elegirTipoGeneracionNuevamente(' + dataGrid[i].id + ');" class="btnx120g">VOLVER A GENERAR</button>';
                    } else if (tipo_generado == 2) {
                        dataGrid[i].estado = "GENERADO Y GUARDADO";
                        dataGrid[i].btnGenerar = "----";
                    }
                    objeto_row.btnGenerar = dataGrid[i].btnGenerar;
                    objeto_row.btnDetalle = '<button onclick="verDetalleGMCRRD(' + dataGrid[i].id + ');" class="btnx120d">VER DETALLE</button>';
                    objeto_row.cantidad = dataGrid[i].cantidad;
                    objeto_row.estado = dataGrid[i].estado;
                    objeto_row.fecha = dataGrid[i].fecha;
                    objeto_row.id = dataGrid[i].id;
                    objeto_row.puntos = dataGrid[i].puntos;
                    data_de_grid.push(objeto_row);
                } else {
                    objeto_row.btnGenerar = dataGrid[i].btnGenerar;
                    objeto_row.btnDetalle = dataGrid[i].btnDetalle;
                    if ($("#txt" + dataGrid[i].id + "").val() != undefined) {
                        objeto_row.cantidad = '<input id="txt' + dataGrid[i].id + '" style="text-align:center;" value="' + $("#txt" + dataGrid[i].id + "").val() + '" type="text" size="5">'
                    } else {
                        objeto_row.cantidad = dataGrid[i].cantidad;
                    }
                    objeto_row.estado = dataGrid[i].estado;
                    objeto_row.fecha = dataGrid[i].fecha;
                    objeto_row.id = dataGrid[i].id;
                    objeto_row.puntos = dataGrid[i].puntos;
                    data_de_grid.push(objeto_row);
                }
            }
            $("#tbDepPenGMCRRDC").setDataJQrid(data_de_grid);
            $("#tbDepPenGMCRRDC").trigger('reloadGrid');
            cantidad_generado_guardado_GMCRRD++;
            setValorMensajeProgressBar("#divProgressBarGMCRRD", (cantidad_generado_guardado_GMCRRD * 100) / cantidad_por_generar_guardar_GMCRRD, (tipo_generado == 1 ? "Generando d&iacute;a " : "Guardando d&iacute;a ") + fechaInicio);
            var datajson = JSON.parse(data);
            if (cantidad_generado_guardado_GMCRRD == cantidad_por_generar_guardar_GMCRRD) {
                if (datajson.id == 1) {
                    $("#mensajeGMCRRD").html("<span class='lbinfo'>" + datajson.mensaje + "</span>");
                } else if (datajson.id == 0) {
                    $("#mensajeGMCRRD").html("<span class='lbFracaso'>" + datajson.mensaje + "</span>");
                } else if (datajson.id == 3) {
                    $("#mensajeGMCRRD").html("<span class='lbFracaso'>" + datajson.mensaje + "</span>");
                }
                cantidad_generado_guardado_GMCRRD = 0;
                cantidad_por_generar_guardar_GMCRRD = 1;
                desbloqueaContenedorProgressBar("#divGMCRRD");
            }
        },
        error: function (jqXHR, textStatus, errorThrown) {
            ajaxEjecutando_GMCRRDC = false;
            setMensaje("#mensajeGMCRRD", "OCURRIO UN ERROR", MSG.FRACASO);
        },
        complete: function () {
            ajaxEjecutando_GMCRRDC = false;
        }
    };
    ajaxPool_GMCRRDC.push(opciones);
}
function guardarGMCRRD() {//aqui se debe crear array y ejecutar ajaxpool
    var dataGrid = $("#tbDepPenGMCRRDC").getGridParam('data');
    if (dataGrid.length < 5) {
        actualizar_dataGridGMCRRD();
    }
    dataGrid = $("#tbDepPenGMCRRDC").getGridParam('data');
    var pagina = $("#tbDepPenGMCRRDC").getGridParam('page');
    $("#tbDepPenGMCRRDC").setGridParam({rowNum: dataGrid.length});
    $("#tbDepPenGMCRRDC").setGridParam({page: 1});
    $("#tbDepPenGMCRRDC").setDataJQrid(dataGrid);
    $("#tbDepPenGMCRRDC").trigger('reloadGrid');
    cantidad_generado_guardado_GMCRRD = 0;
    cantidad_por_generar_guardar_GMCRRD = dataGrid.length;
    $("#mensajeGMCRRD").html("<span class='lbinfo2'>GUARDANDO PROGRAMA DE INSPECCI&Oacute;N, ESPERE POR FAVOR...</span>");
    bloqueaContenedorProgressBar("#divGMCRRD", "#divProgressBarGMCRRD");
    gotoHead();
    for (var i in dataGrid) {
        if (dataGrid[i].estado == "POR GENERAR" || dataGrid[i].estado == "GENERADO") {

            var datos = new Object();
            datos.cantidad = ((($("#txt" + dataGrid[i].id).val() || 0) != 0) ? ($("#txt" + dataGrid[i].id).val()) : ($("#tbDepPenGMCRRDC").getRowData(dataGrid[i].id).cantidad));
            datos.idProvincia = $("#txt_idZonalGMCRRD").val();//provincia
            datos.idDistrito = $("#txt_idLocalidadGMCRRD").val();//distrito
            datos.inicio = $("#tbDepPenGMCRRDC").getRowData(dataGrid[i].id).fecha; //aqui
            datos.tipo_generado = 2;///porque es guardado
            datos.array_suministros = dataGrid[i].puntos;
            datos.usuario_registro = $("#Dni_Usuario").val();
            agregarOpciones_GMCRRD(datos.idProvincia, datos.idDistrito, datos.inicio, datos.cantidad, datos.tipo_generado, datos.array_suministros, datos.usuario_registro);
            //generarGMCRRD(dataGrid[i].id, 2, dataGrid[i].puntos); //aqui guardamos array ajaxpool
        } else {
            cantidad_generado_guardado_GMCRRD++;
        }
    }
    //ejecutamos
    setInterval(function () {
        if (ajaxPool_GMCRRDC.length < 1) {
            return;
        } else if (ajaxEjecutando_GMCRRDC == false) {
            ajaxEjecutando_GMCRRDC = true;
            ejecutarAjax(ajaxPool_GMCRRDC.shift());
        }
    }, 10);
//fin ejecucion
    var dataGrid = $("#tbDepPenGMCRRDC").getGridParam('data');
    $("#tbDepPenGMCRRDC").setGridParam({rowNum: 10});
    $("#tbDepPenGMCRRDC").setGridParam({page: pagina});
    $("#tbDepPenGMCRRDC").setDataJQrid(dataGrid);
    $("#tbDepPenGMCRRDC").trigger('reloadGrid');
    $("#btnGuardarGMCRRD").button('option', 'disabled', true);
}
function mostrarDialogo(opciones) {
    var divId = "div" + Math.floor(Math.random() * 10000);
    $('<div id="' + divId + '" />').appendTo('body');
    crearDialog({
        div: "#" + divId,
        escape: opciones.escape || true,
        alto: opciones.alto || 200,
        ancho: opciones.ancho || 250,
        titulo: opciones.titulo || "",
        contenido: opciones.contenido || "",
        funcionOpen: opciones.open || null,
        funcionClose: opciones.close || null,
        funcionAceptar: opciones.aceptar || null,
        cerrarDespuesOK: opciones.after || null,
        botones: [
            {
                text: "Aceptar",
                click: function () {
                    $("#" + divId).dialog("close");
                    $("#" + divId).dialog("destroy");
                    $("#" + divId).remove();
                }
            }
        ]
    });
    $("#" + divId).dialog("open");
}
