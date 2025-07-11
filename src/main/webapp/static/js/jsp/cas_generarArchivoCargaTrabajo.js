var dataAutoSeleccionaProvinciaDistritoGACT_CAS;
function inicializar_cas_generarArchivoCargaTrabajo(listaProvinciasGenCarg, usuarioProvincia, usuarioDistrito, objPeriodo, listaSistemasCAS, fechaActual, listaAccionesOcurrenciasCAS, listaTipoServiceCAS) {
    crearComponentesGACT_CAS(listaProvinciasGenCarg, usuarioProvincia, usuarioDistrito, objPeriodo, listaSistemasCAS, fechaActual, listaAccionesOcurrenciasCAS, listaTipoServiceCAS);
    asignarEventosGACT_CAS();
    iniciarGACT_CAS();
}
function crearComponentesGACT_CAS(listaProvinciasGenCarg, usuarioProvincia, usuarioDistrito, objPeriodo, listaSistemasCAS, fechaActual, listaAccionesOcurrenciasCAS, listaTipoServiceCAS) {
    $("#btnGenerarPrevioGACT_CAS").button();
    $("#btnReiniciarPrevioGACT_CAS").button();
    $("#btnDImprimirGACT_CAS").button();
    $("#btnGenerarGACT_CAS").button();
    $("#btnSuminSinSecGACT_CAS").button();
    $("#btnCerrarGACT_CAS").button();
    estilizaBoton("#btnGenerarPrevioGACT_CAS", BTN.GENERAR);
    estilizaBoton("#btnGenerarGACT_CAS", BTN.GENERAR);
    estilizaBoton("#btnReiniciarPrevioGACT_CAS", BTN.ACTUALIZAR_RECARGAR);
    estilizaBoton("#btnCerrarGACT_CAS", BTN.CANCELAR);
    estilizaBoton("#btnDImprimirGACT_CAS", BTN.DESCARGAR_ARCHIVO);
    crearDialogMensajeConfirmacion("#dialog-generarArchivoCargaTrabajo_CAS", null,function () {
        generarArchivoCargaTrabajoGACT_CAS();
        $("#dialog-generarArchivoCargaTrabajo_CAS").dialog("close");
    }, null, "&#191;Seguro que desea Generar Carga de Trabajo?");

    dataAutoSeleccionaProvinciaDistritoGACT_CAS = {
        listaProvincias: listaProvinciasGenCarg,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaGACT_CAS",
        descCompProvincia: "#txtDescProvinciaGACT_CAS",
        idCompDistrito: "#txtIdDistritoGACT_CAS",
        descCompDistrito: "#txtDescDistritoGACT_CAS",
        booTodos: true,
        funcionDistrito: funcionAutoComDistritosGACT_CAS
    };
    var idSiguientePeriodo = usuarioProvincia == 0 ? "#txtIdProvinciaGACT_CAS" : usuarioDistrito == 0 ? "#txtIdDistritoGACT_CAS" : "#txtIdCicloGACT_CAS";
    crearPeriodo("#txtMesGACT_CAS", "#txtHPeriodoGACT_CAS", "#txtAnioGACT_CAS", "#txtHPeriodoGACT_CAS", objPeriodo, idSiguientePeriodo);

    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistritoGACT_CAS);
    cargaDataAutoComp(listaTipoServiceCAS, "#txtIdTipoServiceGACT_CAS", "#txtDescTipoServiceGACT_CAS", "#txtIdAreaGACT_CAS", null, null, "9011");
    cargaDataAutoComp(listaSistemasCAS, "#txtIdAreaGACT_CAS", "#txtDescAreaGACT_CAS", "#txtIdAccionGACT_CAS", function () {
        var idArea = $("#txtIdAreaGACT_CAS").val();
        var listaAccionesTmp = JSON.parse(listaAccionesOcurrenciasCAS);
        var listaAcciones = new Array();
        for (var i in listaAccionesTmp) {
            listaAccionesTmp[i].descripcion = decodificaHtml(listaAccionesTmp[i].descripcion);
            if (listaAccionesTmp[i].idSis == idArea) {
                var ob = new Object();
                ob.id = listaAccionesTmp[i].id;
                ob.descripcion = listaAccionesTmp[i].descripcion;
                ob.otroCampo = listaAccionesTmp[i].req_sumi;
                listaAcciones.push(ob);
            }
        }
        $("#txtIdAccionGACT_CAS").autocomplete("destroy");
        $("#txtIdAccionGACT_CAS").val("");
        cargaDataAutoComp(listaAcciones, "#txtIdAccionGACT_CAS", "#txtDescAccionGACT_CAS", "#btnGenerarPrevioGACT_CAS", null, null, null, true);
    });
    $("#txtFechaGACT_CAS").datepicker({
        firstDay: 1,
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txtFechaGACT_CAS").mask("99/99/9999");
    crearTablaResumenCargaTrabajoGACT_CAS();
    crearTablaPrevioCargaTrabajoGACT_CAS();
}
function funcionAutoComDistritosGACT_CAS(idProvincia) {
    return function (idDistrito) {
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloGACT_CAS", "#txtDescCicloGACT_CAS", "#txtIdTipoServiceGACT_CAS",null,true);
    };
}
function asignarEventosGACT_CAS() {
    saltoSiguiente("#txtIdProvinciaGACT_CAS", "#txtIdDistritoGACT_CAS");
    saltoSiguiente("#txtIdDistritoGACT_CAS", "#txtIdCicloGACT_CAS");
    saltoSiguiente("#txtIdCicloGACT_CAS", "#txtIdTipoServiceGACT_CAS");
    saltoSiguiente("#txtIdTipoServiceGACT_CAS", "#txtIdAreaGACT_CAS");
    saltoSiguiente("#txtIdAreaGACT_CAS", "#txtFechaGACT_CAS");
    saltoSiguiente("#txtFechaGACT_CAS", "#txtIdAccionGACT_CAS");
    $("#btnReiniciarPrevioGACT_CAS").click(function () {
        cargaDinamicoComercial($("#id_flujo_GeneraArchivoCargaTrabajoCAS").val(), "accionReiniciarPrevioCargaTRabajo", $("#div_generarArchivoCargaTrabajo_CAS"), {});
    });
    $("#btnGenerarPrevioGACT_CAS").click(function () {
        vdPrevioGACT_CAS();
    });

    $("#btnGenerarGACT_CAS").click(function () {
        if(hayAccionesParaGenerarCargaGACT_CAS()){
            $("#dialog-generarArchivoCargaTrabajo_CAS").dialog("open");
        }else{
            setMensaje("#mensa1GACT_CAS", "NO HAY ACCIONES SIN ENVIAR PARA GENERAR CARGA DE TRABAJO", MSG.FRACASO);
        }        
    });

    $("#btnDImprimirGACT_CAS").click(function () {
        generarReporteCargaTrabajoGACT_CAS();
    });
}
function generarReporteCargaTrabajoGACT_CAS() {
    var idMuestreo = $("#idNumMuestreoGeneradoGACT_CAS").val();
    $.download('emitirMuestreo.htm', 'filename=reporte&format=xls&idMuestreo=' + idMuestreo, "btnDImprimirGACT_CAS", "mensa1GACT_CAS");
    $("#btnDImprimirGACT_CAS").button("option", "disabled", true);
}
function iniciarGACT_CAS() {
    adcoui("#btnGenerarGACT_CAS", false);    
    mostrarComponentesResultadoGACT_CAS(false);
}

function mostrarComponentesResultadoGACT_CAS(modo){
    if(modo){
        $("#btnGenerarGACT_CAS").show();
//        $("#btnDImprimirGACT_CAS").show();
        $("#btnCerrarGACT_CAS").show();
        $("#div_Tabla_PrevioCargaTrabajo_GACT_CAS").show();
        $("#divTablaResumenCTGACT_CAS").show();
    }else{
        $("#btnGenerarGACT_CAS").hide();
        $("#btnDImprimirGACT_CAS").hide();
        $("#btnCerrarGACT_CAS").hide();
        $("#div_Tabla_PrevioCargaTrabajo_GACT_CAS").hide();
        $("#divTablaResumenCTGACT_CAS").hide();
    }
}

function vdPrevioGACT_CAS() {
    var prueba = [
        {
            id: "#txtMesGACT_CAS",
            descripcion: "MES"
        },
        {
            id: "#txtAnioGACT_CAS",
            descripcion: "A&Ntilde;O"
        },
        {
            id: "#txtIdProvinciaGACT_CAS",
            descripcion: "PROVINCIA"
        },
        {
            id: "#txtIdDistritoGACT_CAS",
            descripcion: "DISTRITO"
        },
        {
            id: "#txtIdCicloGACT_CAS",
            descripcion: "CICLO"
        },
        {
            id: "#txtIdTipoServiceGACT_CAS",
            descripcion: "SERVICE"
        },
        {
            id: "#txtIdAreaGACT_CAS",
            descripcion: "&Aacute;REA"
        },
        {
            id: "#txtFechaGACT_CAS",
            descripcion: "FECHA"
        }
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if ($.trim(mensaje).length != 0) {
        $("#mensa1GACT_CAS").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        $("#txtIdProvinciaGACT_CAS").focus();
    } else {
        generarPrevioGACT_CAS();
    }
}
function generarPrevioGACT_CAS() {
    var data = new Object();
    data.mes = $("#txtMesGACT_CAS").val();
    data.anio = $("#txtAnioGACT_CAS").val();
    data.idProvincia = $("#txtIdProvinciaGACT_CAS").val();
    data.idDistrito = $("#txtIdDistritoGACT_CAS").val();
    data.idCiclo = $("#txtIdCicloGACT_CAS").val();
    data.idSistema = $("#txtIdAreaGACT_CAS").val();
    data.fechaRegistro = $("#txtFechaGACT_CAS").val();
    data.codTipoAccion = $("#txtIdAccionGACT_CAS").val();
    data.idTipoService = $("#txtIdTipoServiceGACT_CAS").val();
    ajaxGeneral("mostrarListaAccionesEnviar.htm", data, function () {
        $("#btnGenerarPrevioGACT_CAS").button("option", "disabled", true);
        $("#btnGenerarGACT_CAS").button("option", "disabled", true);
        $("#btnReiniciarPrevioGACT_CAS").button("option", "disabled", true);
        $("#btnCerrarGACT_CAS").button("option", "disabled", true);
        $("#mensa1GACT_CAS").html("<span class='lbinfo'>OBTENIENDO ACCIONES...</span>");
        $("#list_tabla_PrevioCargaTrabajoGACT_CAS").clearGridData();
        $("#tbResumenCargaTrabajoGACT_CAS").clearGridData();
        bloqueaContenedor($("#div_generarArchivoCargaTrabajo_CAS"));
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            var datat = JSON.parse(data);
            var toResumen = datat.toResumenCargaTrabajo;
            datat = datat.listaAcciones;
            $("#btnGenerarGACT_CAS").show();
            $("#btnCerrarGACT_CAS").show();
            $("#btnGenerarGACT_CAS").button("option", "disabled", false);
            $("#mensa1GACT_CAS").html(msg);
            for (var i in datat) {
                datat[i].flagEnviada = datat[i].enviada;
                if (datat[i].enviada) {
                    datat[i].enviada = "<input type='checkbox' name= 'check_rol5' id=chk_" + i + "  checked onClick='this.checked= !this.checked'>";
                } else {
                    datat[i].enviada = "<input type='checkbox' name= 'check_rol5' id=chk_" + i + "  onClick='this.checked= !this.checked' >";
                }
            }
            llenaTablaPrevioCargaTrabajoGACT_CAS(datat);
            llenarTablaResumenCTGACT_CAS(toResumen);
            mostrarComponentesResultadoGACT_CAS(true);
        }, function (msg) {
            $("#mensa1GACT_CAS").html(msg);
        }, function (msg) {
            $("#mensa1GACT_CAS").html(msg);
        });
    }, function () {
        desbloqueaContenedor($("#div_generarArchivoCargaTrabajo_CAS"));
    }, function () {
        $("#btnGenerarPrevioGACT_CAS").button("option", "disabled", false);
        $("#btnReiniciarPrevioGACT_CAS").button("option", "disabled", false);
        $("#btnCerrarGACT_CAS").button("option", "disabled", false);
        $("#btnReiniciarPrevioGACT_CAS").focus();
        desbloqueaContenedor($("#div_generarArchivoCargaTrabajo_CAS"));
    });
}
function crearTablaPrevioCargaTrabajoGACT_CAS() {
    $("#div_Tabla_PrevioCargaTrabajo_GACT_CAS").html("<table id='list_tabla_PrevioCargaTrabajoGACT_CAS'></table><div id='plist_tabla_PrevioCargaTrabajoGACT_CAS'></div>");
    jQuery("#list_tabla_PrevioCargaTrabajoGACT_CAS").jqGrid({
        datatype: "local",
        height: 'auto',
        rowNum: 12,
        width: 720,
        rowList: [12],
        colNames: ['Id Acci&oacute;n', 'Suministro', 'Nombre', 'Direcci&oacute;n', 'Cod Tipo Acci&oacute;n', 'Descripci&oacute;n', 'Programa Corte/Levantamiento', 'Fecha Registro', 'Fecha Envio', 'Enviada', 'Flag Enviada'],
        colModel: [
            {name: 'idAccion', index: 'idAccion', align: 'center', hidden: true, key: true},
            {name: 'numInscripcion', index: 'numInscripcion', sorttype: "int", width: 20},
            {name: 'nombreCliente', index: 'nombreCliente', width: 55, align: 'center'},
            {name: 'direccionCliente', index: 'direccionCliente', width: 60, align: 'center'},
            {name: 'codTipoAccion', index: 'codTipoAccion', width: 20, align: 'center', hidden: true},
            {name: 'descTipoAccion', index: 'descTipoAccion', width: 50, align: 'center'},
            {name: 'numProgramaCorte', index: 'numProgramaCorte', width: 15, align: 'center'},
            {name: 'fechaRegistro', index: 'fechaRegistro', width: 25, align: 'center'},
            {name: 'fechaEnvio', index: 'fechaEnvio', width: 25, align: 'center'},
            {name: 'enviada', index: 'enviada', width: 15, align: 'center', search: false},
            {name: 'flagEnviada', index: 'flagEnviada', align: 'center', hidden: true}
        ],
        pager: "#plist_tabla_PrevioCargaTrabajoGACT_CAS",
        viewrecords: true,
        sortname: 'idAccion',
        caption: "Relaci&oacute;n de Acciones Registradas "
    });
    $.addBtnImprimir("#list_tabla_PrevioCargaTrabajoGACT_CAS");
    $.addFuncBuscar("#list_tabla_PrevioCargaTrabajoGACT_CAS");

}

function llenaTablaPrevioCargaTrabajoGACT_CAS(datar){
     $("#list_tabla_PrevioCargaTrabajoGACT_CAS").jqGrid('setGridParam',{
        data: datar
    });
    $("#list_tabla_PrevioCargaTrabajoGACT_CAS").trigger('reloadGrid');
}

function crearTablaResumenCargaTrabajoGACT_CAS() {
    jQuery("#tbResumenCargaTrabajoGACT_CAS").jqGrid({
        datatype: "local",
        height: 'auto',
        rowNum: 12,
        width: 500,
        rowList: [12],
        colNames: ['Estado','Usuario', 'Nombre Usuario', 'Cantidad'],
        colModel: [
            {name: 'descEstado', index: 'descEstado', align: 'center', width: 3},
            {name: 'idUsuario', index: 'idUsuario', align: 'center', width: 3, key: true},
            {name: 'nombreUsuario', index: 'nombreUsuario', width: 5, align: 'left'},
            {name: 'cantAcciones', index: 'cantAcciones', sorttype: "number", width: 2, align: 'right', summaryType:'sum'/*, summaryTpl:'<b>{0}</b>'*/}
        ],
        viewrecords: true,
        hidegrid: false,
        sortable: false,
        grouping:true,         
        groupingView : { 
            groupField : ['descEstado'], 
            groupColumnShow : [false], 
            groupText : ['<b>{0}</b>'], 
            groupCollapse : false, 
            groupOrder: ['asc'], 
            groupSummary : [false]
        },
        caption: "Resumen Carga de Trabajo"
    });
}
function generarArchivoCargaTrabajoGACT_CAS() {
    var data = new Object();
    var accionParaGenerarArchivoSoloPendientes = [];
    var dataObtenida = $("#list_tabla_PrevioCargaTrabajoGACT_CAS").getGridParam('data');
    for (var i in dataObtenida) { //ENVIO TODAS
        if (!dataObtenida[i].flagEnviada) {
            accionParaGenerarArchivoSoloPendientes.push({
                idAccion: dataObtenida[i].idAccion
            });
        }
    }
    var dataReport = {
        filename: "reporte",
        format: "xls",
        accionesEnviar: JSON.stringify(accionParaGenerarArchivoSoloPendientes),
        mes: $("#txtMesGACT_CAS").val(),
        anio: $("#txtAnioGACT_CAS").val(),
        idProvincia: $("#txtIdProvinciaGACT_CAS").val(),
        idDistrito: $("#txtIdDistritoGACT_CAS").val(),
        idCiclo: $("#txtIdCicloGACT_CAS").val(),
        idSistema: $("#txtIdAreaGACT_CAS").val(),
        fechaRegistro: $("#txtFechaGACT_CAS").val(),
        idTipoService: $("#txtIdTipoServiceGACT_CAS").val()
    };
    data.accionParaActualizar = JSON.stringify(accionParaGenerarArchivoSoloPendientes);
    ajaxGeneral("enviarCargaTrabajoCas.htm", data, function () {
        $("#btnGenerarGACT_CAS").button("option", "disabled", true);
        $("#btnReiniciarPrevioGACT_CAS").button("option", "disabled", true);
        $("#btnCerrarGACT_CAS").button("option", "disabled", true);
        $("#mensa1GACT_CAS").html("<span class='lbinfo'>GENERANDO CARGA TRABAJO...</span>");
        $("#btnDImprimirGACT_CAS").hide();
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, datare) {
            $("#mensa1GACT_CAS").html(msg);
            checkearEnviadoGACT_CAS(dataObtenida, datare);
            $.downloadPOST('generarArchivoCargaTrabajoGACT_CAS.htm',dataReport, "btnGenerarGACT_CAS", "mensa1GACT_CAS", "GENERANDO ARCHIVO CARGA DE TRABAJO");
            setTimeout(function(){
                adcoui("#btnGenerarGACT_CAS", false);
            }, T_LONG);
        }, function (msg) {
            $("#mensa1GACT_CAS").html(msg);
            $("#btnGenerarGACT_CAS").button("option", "disabled", false);
        }, function (msg) {
            $("#mensa1GACT_CAS").html(msg);
            $("#btnGenerarGACT_CAS").button("option", "disabled", false);
        });
    }, function () {
    }, function () {
        $("#btnReiniciarPrevioGACT_CAS").button("option", "disabled", false);
        $("#btnCerrarGACT_CAS").button("option", "disabled", false);
        $("#btnReiniciarPrevioGACT_CAS").focus();
    });
}
function checkearEnviadoGACT_CAS(dataObtenida, fechaEnvio) {
    for (var i in dataObtenida) {
        if (!dataObtenida[i].flagEnviada) {
            dataObtenida[i].enviada = "<input type='checkbox' name= 'check_rol5' id=chk_" + i + "  checked onClick='this.checked= !this.checked'>";
            dataObtenida[i].flagEnviada = true;
            dataObtenida[i].fechaEnvio = fechaEnvio;
        }
    }
    llenaTablaPrevioCargaTrabajoGACT_CAS(dataObtenida);
}

function llenarTablaResumenCTGACT_CAS(toResumen){
    $("#tbResumenCargaTrabajoGACT_CAS").jqGrid('setGridParam',{
        data: toResumen
    });
    $("#tbResumenCargaTrabajoGACT_CAS").trigger('reloadGrid');
}

function hayAccionesParaGenerarCargaGACT_CAS(){
    var lista = $("#list_tabla_PrevioCargaTrabajoGACT_CAS").getGridParam('data');
    for(var i in lista){
        if(!lista[i].flagEnviada)return true;
    }
    return false;
}