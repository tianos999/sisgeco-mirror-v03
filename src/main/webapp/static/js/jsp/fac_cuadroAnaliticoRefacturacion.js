function inicializar_cuadro_analitico_refacturacion_CAR_Fac(listaMes, listaAnio) {
    crearComponentesCAR_Fac(listaMes, listaAnio);
    iniciarEventosCAR_Fac();
}

function crearComponentesCAR_Fac(listaMes, listaAnio) {
    $("#btnVerCuadroAnaliticoCAR_Fac").button();
    $("#btnAgregarReciboCAR_Fac").button();
    $("#btnLimpiarCamposCAR_Fac").button();
    $("#btnBuscarRecibosByReclamoCAR_Fac").button();
    estilizaBoton("#btnVerCuadroAnaliticoCAR_Fac", BTN.GENERAR);
    estilizaBoton("#btnAgregarReciboCAR_Fac", BTN.AGREGAR);
    estilizaBoton("#btnLimpiarCamposCAR_Fac", BTN.NUEVO);
    estilizaBoton("#btnBuscarRecibosByReclamoCAR_Fac", BTN.BUSCAR);
    crearDialogMensajeConfirmacion("#dialog-ConfirmaNuevoCAR_Fac", null,
            function () {
                limpiarCamposCAR_Fac();
            },
            null, "&iquest;ESTA SEGURO QUE DESEA LIMPIAR LOS CAMPOS ?");
    crearTablaRecibosCAR_Fac();
    cargaDataAutoComp(listaMes, "#txtMesCAR_Fac", "#txtPeriodoCAR_Fac", "#txtAnioCAR_Fac");
    cargaDataAutoComp(listaAnio, "#txtAnioCAR_Fac", "#txtPeriodoCAR_Fac", "#txtSuministroCAR_Fac");
}

function crearTablaRecibosCAR_Fac() {
    $("#tablaCAR_Fac").html("<table id='listCAR_Fac'></table><div id='plistCAR_Fac'></div>");
    jQuery("#listCAR_Fac").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit: 'clientArray',
        height: "auto",
        width: 500,
        heigth: 125,
        rowNum: 10,
        rowList: [5, 10],
        colNames: ['idCorrRecfac', 'RECIBO', 'SUMINISTRO', 'PERIODO', 'ESTADO', '<img src=\u0027resources/imagenes/delete_icon.png\u0027/>'],
        colModel: [
            {
                name: 'idCorrRecfac',
                index: 'idCorrRecfac',
                hidden: true,
                key: true
            },
            {
                name: 'recibo',
                index: 'recibo',
                align: 'center',
                width: 125
            },
            {
                name: 'suministro',
                index: 'suministro',
                align: 'center',
                width: 95
            },
            {
                name: 'periodo',
                index: 'periodo',
                align: 'center',
                width: 125
            },
            {
                name: 'estado',
                index: 'estado',
                align: 'center',
                width: 125
            },
            {
                name: 'btnEliminar',
                index: 'btnEliminar',
                width: 20,
                align: 'center'
            }
        ],
        pager: "#plistCAR_Fac",
        viewrecords: true,
        caption: "RECIBOS FACTURADOS"
    });
}

function limpiarCamposCAR_Fac() {
    $("#txtNumReclamoCAR_Fac").val("");
    $("#txtMesCAR_Fac").val("");
    $("#txtAnioCAR_Fac").val("");
    $("#txtSuministroCAR_Fac").val("");
    $("#listCAR_Fac").clearGridData();
    if (valch("#chkPorNumReclamoCAR_Fac")) {
        $("#txtNumReclamoCAR_Fac").focus();
    } else {
        $("#txtMesCAR_Fac").focus();
    }
}

function iniciarEventosCAR_Fac() {
    $("#txtNumReclamoCAR_Fac").focus();
    saltoSiguiente("#txtNumReclamoCAR_Fac", "#btnVerCuadroAnaliticoCAR_Fac");
    saltoSiguiente("#txtMesCAR_Fac", "#txtAnioCAR_Fac");
    saltoSiguiente("#txtAnioCAR_Fac", "#txtSuministroCAR_Fac");
    saltoSiguiente("#txtSuministroCAR_Fac", "#btnAgregarReciboCAR_Fac");
    saltoSiguiente("#txtNumReclamoCAR_Fac", "#btnBuscarRecibosByReclamoCAR_Fac");
    $("#btnVerCuadroAnaliticoCAR_Fac").click(function () {
        var recibos = $("#listCAR_Fac").getGridParam('data');
        if (recibos.length > 0) {
            var mesesFacturados = "";
            for (var i in recibos) {
                if (i == 0) {
                    mesesFacturados = "" + recibos[i].idCorrRecfac;
                } else {
                    mesesFacturados = mesesFacturados + "-" + recibos[i].idCorrRecfac;
                }
            }
            $.download('generarCuadroAnaliticoRefacturacion.htm', 'filename=reporte&format=' + (valch("#chkExcelCAR_Fac") ? "xls" : "pdf") + '&tipoBusqueda=2&mesesFacturados=' + mesesFacturados, "btnVerCuadroAnaliticoCAR_Fac", "mensajeCAR_Fac", "GENERANDO REPORTE",
                    "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
        } else {
            setMensaje("#mensajeCAR_Fac", "DEBE TENER POR LO MENOS UN RECIBO EN LA LISTA", MSG.FRACASO);
        }
    });

    $("#chkPorNumReclamoCAR_Fac").click(function () {
        iniciarBusquedaPorReclamoCAR_Fac();
    });
    $("#chkPorRecibosCAR_Fac").click(function () {
        iniciarBusquedaPorRecibosCAR_Fac();
    });
    iniciarBusquedaPorReclamoCAR_Fac();
    $("#btnLimpiarCamposCAR_Fac").click(function () {
        $("#dialog-ConfirmaNuevoCAR_Fac").dialog("open");
    });
    $("#btnAgregarReciboCAR_Fac").click(function () {
        var mes = $.trim($("#txtMesCAR_Fac").val());
        var anio = $.trim($("#txtAnioCAR_Fac").val());
        var suministro = $.trim($("#txtSuministroCAR_Fac").val());
        var componentes = [
            {
                id: "#txtMesCAR_Fac",
                descripcion: "MES"
            },
            {
                id: "#txtAnioCAR_Fac",
                descripcion: "A&ntilde;O"
            },
            {
                id: "#txtSuministroCAR_Fac",
                descripcion: "SUMINISTRO"
            }
        ];
        var mensaje = evaluarCamposVacios(componentes);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeCAR_Fac").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
            return;
        }
        buscarReciboParaCuadroAnaliticoCAR_Fac(mes, anio, suministro);
    });
    
    $("#btnBuscarRecibosByReclamoCAR_Fac").click(function () {
        var numReclamo = $.trim($("#txtNumReclamoCAR_Fac").val());
        var componentes = [
            {
                id: "#txtNumReclamoCAR_Fac",
                descripcion: "N\xB0_RECLAMO"
            }
        ];
        var mensaje = evaluarCamposVacios(componentes);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeCAR_Fac").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
            return;
        }
        buscarRecibosByReclamoCAR_Fac(numReclamo);
    });
       
    $("#txtMesCAR_Fac").focus(function () {
        $("#txtMesCAR_Fac").select();
    });
    $("#txtAnioCAR_Fac").focus(function () {
        $("#txtAnioCAR_Fac").select();
    });
    $("#txtSuministroCAR_Fac").focus(function () {
        $("#txtSuministroCAR_Fac").select();
    });
    $("#txtNumReclamoCAR_Fac").focus(function () {
        $("#txtNumReclamoCAR_Fac").select();
    });
    buscaEscogeSuministro({
        input: '#txtSuministroCAR_Fac',
        btn: '#btnAgregarReciboCAR_Fac'
    });
    
}

function iniciarBusquedaPorReclamoCAR_Fac() {
    $("#divPorNumReclamoCAR_Fac").show();
    $("#divPorRecibosCAR_Fac").hide();
    $("#txtNumReclamoCAR_Fac").focus();
}

function iniciarBusquedaPorRecibosCAR_Fac() {
    $("#divPorNumReclamoCAR_Fac").hide();
    $("#divPorRecibosCAR_Fac").show();
    $("#txtMesCAR_Fac").focus();
}

function buscarReciboParaCuadroAnaliticoCAR_Fac(mes, anio, suministro) {
    ajaxGeneral("verificarExistenciaReciboFacturacion.htm", {
        mes: mes,
        anio: anio,
        suministro: suministro
    }, function () {
        $("#btnAgregarReciboCAR_Fac").blur();
        adcoui("#btnAgregarReciboCAR_Fac", false);
        setMensaje("#mensajeCAR_Fac", "BUSCANDO RECIBO DE FACTURACI&Oacute;N...", 1);
    }, function (datare) {
        ejecutarSuccessDefault(datare, function (mensaje, datar) {
            $("#mensajeCAR_Fac").html(mensaje);
            var recibo = JSON.parse(datar);
            if (!existeReciboEnTablaCAR_Fac(recibo.idCorrRecfac)) {
                agregarReciboEnTablaCAR_Fac(recibo);
                setMensaje("#mensajeCAR_Fac", "RECIBO AGREGADO CORRECTAMENTE A LISTA", MSG.INFO);
            } else {
                setMensaje("#mensajeCAR_Fac", "NO SE ADMITEN RECIBOS REPETIDOS", MSG.FRACASO);
            }
        }, function (mensaje) {
            $("#mensajeCAR_Fac").html(mensaje);
        }, function (mensaje) {
            $("#mensajeCAR_Fac").html(mensaje);
        });
    }, function () {
    }, function () {
        adcoui("#btnAgregarReciboCAR_Fac", true);
        $("#txtMesCAR_Fac").focus();
    });
}

function buscarRecibosByReclamoCAR_Fac(numReclamo) {
    ajaxGeneral("buscarRecibosFacturacionByReclamo.htm", {
        numReclamo: numReclamo
    }, function () {
        $("#btnBuscarRecibosByReclamoCAR_Fac").blur();
        adcoui("#btnBuscarRecibosByReclamoCAR_Fac", false);
        setMensaje("#mensajeCAR_Fac", "BUSCANDO RECIBOS DE FACTURACI&Oacute;N DE RECLAMO N\xB0 " + numReclamo + "...", 1);
    }, function (datare) {
        ejecutarSuccessDefault(datare, function (mensaje, datar) {
            $("#mensajeCAR_Fac").html(mensaje);
           var recibosFac = JSON.parse(datar);
            llenarDatosRecibosByReclamoCAR_Fac(numReclamo,recibosFac);
        }, function (mensaje) {
            $("#mensajeCAR_Fac").html(mensaje);
        }, function (mensaje) {
            $("#mensajeCAR_Fac").html(mensaje);
        });
    }, function () {
    }, function () {
        adcoui("#btnBuscarRecibosByReclamoCAR_Fac", true);
        $("#txtNumReclamoCAR_Fac").focus();
    });
}

function llenarDatosRecibosByReclamoCAR_Fac(numReclamo,recibos) {
    var recibosNuevos = 0;
    var recibosEnLista;
    for (var i in recibos) {
        if (!(existeReciboEnTablaCAR_Fac(recibos[i].idCorrRecfac))) {
            agregarReciboEnTablaCAR_Fac(recibos[i]);
            recibosNuevos++;
        }
    }
    if (recibosNuevos > 0) {
        recibosEnLista = (recibos.length - recibosNuevos);//cantidad de recibos que ya habia en lista
        setMensaje("#mensajeCAR_Fac", "SE AGREG\xD3 CORRECTAMENTE " + recibosNuevos + " RECIBO" + (recibosNuevos > 1 ? "S" : "") + " A LA LISTA" + (recibosEnLista > 0 ? ", HAB\xCDA " + recibosEnLista + " RECIBO" + (recibosEnLista > 1 ? "S" : "") + " AGREGADO" + (recibosEnLista > 1 ? "S" : "") + " DEL RECLAMO N\xB0 " + numReclamo : ""), MSG.INFO);
    } else {
        setMensaje("#mensajeCAR_Fac", "NO SE ADMITEN RECIBOS REPETIDOS", MSG.FRACASO);
    }
}

function existeReciboEnTablaCAR_Fac(idCorrRecFac) {
    var existe = false;
    var recibos = $("#listCAR_Fac").getGridParam('data');
    for (var i in recibos) {
        if (recibos[i].idCorrRecfac == idCorrRecFac) {
            return true;
        }
    }
    return existe;
}
function agregarReciboEnTablaCAR_Fac(recibo) {
    recibo.recibo = lpad(recibo.serie, 3) + "-" + lpad(recibo.codigo, 8) + "-" + lpad(recibo.verificacion, 2);
    recibo.btnEliminar = "<button class=\u0027btnatend\u0027 type=\u0027button\u0027 id='btnDelCAR_Mac" + recibo.idCorrRecfac + "' onclick='eliminarReciboEnTablaCAR_Fac(" + recibo.idCorrRecfac + ")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
    $("#listCAR_Fac").addRowData(0, recibo, "first");
    $("#listCAR_Fac").trigger('reloadGrid');
}

function eliminarReciboEnTablaCAR_Fac(id) {
    $("#listCAR_Fac").delRowData(id);
    $("#listCAR_Fac").trigger('reloadGrid');
}

//function buscarReclamoCAR_Fac(idCorrReclamo) {
//    ajaxGeneral("buscarDuplicado.htm", {
//        numDuplicado: idCorrReclamo,
//        opcionDuplicado: 13//, 13 = reclamo
//    }, function () {
//        $("#btnVerCuadroAnaliticoCAR_Fac").blur();
//        adcoui("#btnVerCuadroAnaliticoCAR_Fac", false);
//        setMensaje("#mensajeCAR_Fac", "BUSCANDO RECLAMO...", 1);
//    }, function (datare) {
//        ejecutarSuccessDefault(datare, function (mensaje, datar) {
//            $("#mensajeCAR_Fac").html(mensaje);
//            $.download('generarCuadroAnaliticoRefacturacion.htm', 'filename=reporte&format=' + (valch("#chkExcelCAR_Fac") ? "xls" : "pdf") + '&numReclamo=' + idCorrReclamo + '&tipoBusqueda=' + (valch("#chkPorNumReclamoCAR_Fac") ? 1 : 2), "btnVerCuadroAnaliticoCAR_Fac", "mensajeCAR_Fac", "GENERANDO REPORTE",
//                    "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
//
//        }, function (mensaje) {
//            $("#mensajeCAR_Fac").html(mensaje);
//        }, function (mensaje) {
//            $("#mensajeCAR_Fac").html(mensaje);
//        });
//    }, function () {
//    }, function () {
//        adcoui("#btnVerCuadroAnaliticoCAR_Fac", true);
//    });
//}
