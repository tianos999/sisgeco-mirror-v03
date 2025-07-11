var dataAutoSeleccionaProvinciaDistritoCONSUCT_CAS;
function inicializar_cas_consultarCargaTrabajo(listaProvinciasGenCarg, usuarioProvincia, usuarioDistrito, objPeriodo, listaSistemasCAS, fechaActual, listaAccionesOcurrenciasCAS, listaTipoServiceCAS) {
    crearComponentesCONSUCT_CAS(listaProvinciasGenCarg, usuarioProvincia, usuarioDistrito, objPeriodo, listaSistemasCAS, fechaActual, listaAccionesOcurrenciasCAS, listaTipoServiceCAS);
    asignarEventosCONSUCT_CAS();
    iniciarCONSUCT_CAS();
}
function crearComponentesCONSUCT_CAS(listaProvinciasGenCarg, usuarioProvincia, usuarioDistrito, objPeriodo, listaSistemasCAS, fechaActual, listaAccionesOcurrenciasCAS, listaTipoServiceCAS) {
    $("#btnGenerarPrevioCONSUCT_CAS").button();
    $("#btnReiniciarPrevioCONSUCT_CAS").button();
    $("#btnDImprimirCONSUCT_CAS").button();
    $("#btnSuminSinSecCONSUCT_CAS").button();
    $("#btnCerrarCONSUCT_CAS").button();
    estilizaBoton("#btnGenerarPrevioCONSUCT_CAS", BTN.GENERAR);
    estilizaBoton("#btnReiniciarPrevioCONSUCT_CAS", BTN.ACTUALIZAR_RECARGAR);
    estilizaBoton("#btnCerrarCONSUCT_CAS", BTN.CANCELAR);
    estilizaBoton("#btnDImprimirCONSUCT_CAS", BTN.DESCARGAR_ARCHIVO);
    
    dataAutoSeleccionaProvinciaDistritoCONSUCT_CAS = {
        listaProvincias: listaProvinciasGenCarg,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaCONSUCT_CAS",
        descCompProvincia: "#txtDescProvinciaCONSUCT_CAS",
        idCompDistrito: "#txtIdDistritoCONSUCT_CAS",
        descCompDistrito: "#txtDescDistritoCONSUCT_CAS",
        funcionDistrito: funcionAutoComDistritosCONSUCT_CAS
    };
    var idSiguientePeriodo = usuarioProvincia == 0 ? "#txtIdProvinciaCONSUCT_CAS" : usuarioDistrito == 0 ? "#txtIdDistritoCONSUCT_CAS" : "#txtIdCicloCONSUCT_CAS";
    crearPeriodo("#txtMesCONSUCT_CAS", "#txtHPeriodoCONSUCT_CAS", "#txtAnioCONSUCT_CAS", "#txtHPeriodoCONSUCT_CAS", objPeriodo, idSiguientePeriodo);

    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistritoCONSUCT_CAS);
    cargaDataAutoComp(listaTipoServiceCAS, "#txtIdTipoServiceCONSUCT_CAS", "#txtDescTipoServiceCONSUCT_CAS", "#txtIdAreaCONSUCT_CAS", null, null, "9011");
    cargaDataAutoComp(listaSistemasCAS, "#txtIdAreaCONSUCT_CAS", "#txtDescAreaCONSUCT_CAS", "#txtIdAccionCONSUCT_CAS", function () {
        var idArea = $("#txtIdAreaCONSUCT_CAS").val();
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
        $("#txtIdAccionCONSUCT_CAS").autocomplete("destroy");
        $("#txtIdAccionCONSUCT_CAS").val("");
        cargaDataAutoComp(listaAcciones, "#txtIdAccionCONSUCT_CAS", "#txtDescAccionCONSUCT_CAS", "#btnGenerarPrevioCONSUCT_CAS", null, null, null, true);
    });
    $("#txtFechaCONSUCT_CAS").datepicker({
        firstDay: 1,
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txtFechaCONSUCT_CAS").mask("99/99/9999");
    crearTablaResumenCargaTrabajoCONSUCT_CAS();
    crearTablaPrevioCargaTrabajoCONSUCT_CAS();
}
function funcionAutoComDistritosCONSUCT_CAS(idProvincia) {
    return function (idDistrito) {
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloCONSUCT_CAS", "#txtDescCicloCONSUCT_CAS", "#txtIdTipoServiceCONSUCT_CAS",null,true);
    };
}
function asignarEventosCONSUCT_CAS() {
    saltoSiguiente("#txtIdProvinciaCONSUCT_CAS", "#txtIdDistritoCONSUCT_CAS");
    saltoSiguiente("#txtIdDistritoCONSUCT_CAS", "#txtIdCicloCONSUCT_CAS");
    saltoSiguiente("#txtIdCicloCONSUCT_CAS", "#txtIdTipoServiceCONSUCT_CAS");
    saltoSiguiente("#txtIdTipoServiceCONSUCT_CAS", "#txtIdAreaCONSUCT_CAS");
    saltoSiguiente("#txtIdAreaCONSUCT_CAS", "#txtFechaCONSUCT_CAS");
    saltoSiguiente("#txtFechaCONSUCT_CAS", "#txtIdAccionCONSUCT_CAS");
    $("#btnReiniciarPrevioCONSUCT_CAS").click(function () {
        cargaDinamicoComercial($("#id_flujo_ConsultarCargaTrabajoCAS").val(), "accionReiniciarPrevioCargaTRabajo", $("#consultarCargaTrabajo_CAS"), {});
    });
    $("#btnGenerarPrevioCONSUCT_CAS").click(function () {
        vdPrevioCONSUCT_CAS();
    });
    
    $("#btnDImprimirCONSUCT_CAS").click(function () {
        generarReporteCargaTrabajoCONSUCT_CAS();
    });
}
function generarReporteCargaTrabajoCONSUCT_CAS() {
    var idMuestreo = $("#idNumMuestreoGeneradoCONSUCT_CAS").val();
    $.download('emitirMuestreo.htm', 'filename=reporte&format=xls&idMuestreo=' + idMuestreo, "btnDImprimirCONSUCT_CAS", "mensa1CONSUCT_CAS");
    $("#btnDImprimirCONSUCT_CAS").button("option", "disabled", true);
}
function iniciarCONSUCT_CAS() {    
    mostrarComponentesResultadoCONSUCT_CAS(false);
}

function mostrarComponentesResultadoCONSUCT_CAS(modo){
    if(modo){
//        $("#btnDImprimirCONSUCT_CAS").show();
        $("#btnCerrarCONSUCT_CAS").show();
        $("#div_Tabla_PrevioCargaTrabajo_CONSUCT_CAS").show();
        $("#divTablaResumenCTCONSUCT_CAS").show();
    }else{
        $("#btnDImprimirCONSUCT_CAS").hide();
        $("#btnCerrarCONSUCT_CAS").hide();
        $("#div_Tabla_PrevioCargaTrabajo_CONSUCT_CAS").hide();
        $("#divTablaResumenCTCONSUCT_CAS").hide();
    }
}

function vdPrevioCONSUCT_CAS() {
    var prueba = [
        {
            id: "#txtMesCONSUCT_CAS",
            descripcion: "MES"
        },
        {
            id: "#txtAnioCONSUCT_CAS",
            descripcion: "A&Ntilde;O"
        },
        {
            id: "#txtIdProvinciaCONSUCT_CAS",
            descripcion: "PROVINCIA"
        },
        {
            id: "#txtIdDistritoCONSUCT_CAS",
            descripcion: "DISTRITO"
        },
        {
            id: "#txtIdCicloCONSUCT_CAS",
            descripcion: "CICLO"
        },
        {
            id: "#txtIdTipoServiceCONSUCT_CAS",
            descripcion: "SERVICE"
        },
        {
            id: "#txtIdAreaCONSUCT_CAS",
            descripcion: "&Aacute;REA"
        },
        {
            id: "#txtFechaCONSUCT_CAS",
            descripcion: "FECHA"
        }
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if ($.trim(mensaje).length != 0) {
        $("#mensa1CONSUCT_CAS").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        $("#txtIdProvinciaCONSUCT_CAS").focus();
    } else {
        generarPrevioCONSUCT_CAS();
    }
}
function generarPrevioCONSUCT_CAS() {
    var data = new Object();
    data.mes = $("#txtMesCONSUCT_CAS").val();
    data.anio = $("#txtAnioCONSUCT_CAS").val();
    data.idProvincia = $("#txtIdProvinciaCONSUCT_CAS").val();
    data.idDistrito = $("#txtIdDistritoCONSUCT_CAS").val();
    data.idCiclo = $("#txtIdCicloCONSUCT_CAS").val();
    data.idSistema = $("#txtIdAreaCONSUCT_CAS").val();
    data.fechaRegistro = $("#txtFechaCONSUCT_CAS").val();
    data.codTipoAccion = $("#txtIdAccionCONSUCT_CAS").val();
    data.idTipoService = $("#txtIdTipoServiceCONSUCT_CAS").val();
    ajaxGeneral("consultarListaCargaTrabajo.htm", data, function () {
        $("#btnGenerarPrevioCONSUCT_CAS").button("option", "disabled", true);
        $("#btnReiniciarPrevioCONSUCT_CAS").button("option", "disabled", true);
        $("#btnCerrarCONSUCT_CAS").button("option", "disabled", true);
        $("#mensa1CONSUCT_CAS").html("<span class='lbinfo'>OBTENIENDO ACCIONES...</span>");
        $("#list_tabla_PrevioCargaTrabajoCONSUCT_CAS").clearGridData();
        $("#tbResumenCargaTrabajoCONSUCT_CAS").clearGridData();
        bloqueaContenedor($("#consultarCargaTrabajo_CAS"));
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            var datat = JSON.parse(data);
            var toResumen = datat.toResumenCargaTrabajo;
            datat = datat.listaAcciones;
            $("#btnCerrarCONSUCT_CAS").show();
            $("#mensa1CONSUCT_CAS").html(msg);
            for (var i in datat) {
                datat[i].flagEnviada = datat[i].enviada;
                if (datat[i].enviada) {
                    datat[i].enviada = "<input type='checkbox' name= 'check_rol5' id=chk_" + i + "  checked onClick='this.checked= !this.checked'>";
                } else {
                    datat[i].enviada = "<input type='checkbox' name= 'check_rol5' id=chk_" + i + "  onClick='this.checked= !this.checked' >";
                }
            }
            llenaTablaPrevioCargaTrabajoCONSUCT_CAS(datat);
            llenarTablaResumenCTCONSUCT_CAS(toResumen);
            mostrarComponentesResultadoCONSUCT_CAS(true);
        }, function (msg) {
            $("#mensa1CONSUCT_CAS").html(msg);
        }, function (msg) {
            $("#mensa1CONSUCT_CAS").html(msg);
        });
    }, function () {
        desbloqueaContenedor($("#consultarCargaTrabajo_CAS"));
    }, function () {
        $("#btnGenerarPrevioCONSUCT_CAS").button("option", "disabled", false);
        $("#btnReiniciarPrevioCONSUCT_CAS").button("option", "disabled", false);
        $("#btnCerrarCONSUCT_CAS").button("option", "disabled", false);
        $("#btnReiniciarPrevioCONSUCT_CAS").focus();
        desbloqueaContenedor($("#consultarCargaTrabajo_CAS"));
    });
}
function crearTablaPrevioCargaTrabajoCONSUCT_CAS() {
    $("#div_Tabla_PrevioCargaTrabajo_CONSUCT_CAS").html("<table id='list_tabla_PrevioCargaTrabajoCONSUCT_CAS'></table><div id='plist_tabla_PrevioCargaTrabajoCONSUCT_CAS'></div>");
    jQuery("#list_tabla_PrevioCargaTrabajoCONSUCT_CAS").jqGrid({
        datatype: "local",
        height: 'auto',
        rowNum: 12,
        width: 720,
        rowList: [12],
        colNames: ['Id Acci&oacute;n', 'Suministro', 'Nombre', 'Direcci&oacute;n', 'Cod Tipo Acci&oacute;n', 'Descripci&oacute;n', 'Programa Corte', 'Fecha Registro', 'Fecha Envio', 'Enviada', 'Flag Enviada'],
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
        pager: "#plist_tabla_PrevioCargaTrabajoCONSUCT_CAS",
        viewrecords: true,
        sortname: 'idAccion',
        caption: "Relaci&oacute;n de Acciones Registradas "
    });
    $.addBtnImprimir("#list_tabla_PrevioCargaTrabajoCONSUCT_CAS");
    $.addFuncBuscar("#list_tabla_PrevioCargaTrabajoCONSUCT_CAS");

}

function llenaTablaPrevioCargaTrabajoCONSUCT_CAS(datar){
     $("#list_tabla_PrevioCargaTrabajoCONSUCT_CAS").jqGrid('setGridParam',{
        data: datar
    });
    $("#list_tabla_PrevioCargaTrabajoCONSUCT_CAS").trigger('reloadGrid');
}

function crearTablaResumenCargaTrabajoCONSUCT_CAS() {
    jQuery("#tbResumenCargaTrabajoCONSUCT_CAS").jqGrid({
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

function checkearEnviadoCONSUCT_CAS(dataObtenida, fechaEnvio) {
    for (var i in dataObtenida) {
        if (!dataObtenida[i].flagEnviada) {
            dataObtenida[i].enviada = "<input type='checkbox' name= 'check_rol5' id=chk_" + i + "  checked onClick='this.checked= !this.checked'>";
            dataObtenida[i].flagEnviada = true;
            dataObtenida[i].fechaEnvio = fechaEnvio;
        }
    }
    llenaTablaPrevioCargaTrabajoCONSUCT_CAS(dataObtenida);
}

function llenarTablaResumenCTCONSUCT_CAS(toResumen){
    $("#tbResumenCargaTrabajoCONSUCT_CAS").jqGrid('setGridParam',{
        data: toResumen
    });
    $("#tbResumenCargaTrabajoCONSUCT_CAS").trigger('reloadGrid');
}

function hayAccionesParaGenerarCargaCONSUCT_CAS(){
    var lista = $("#list_tabla_PrevioCargaTrabajoCONSUCT_CAS").getGridParam('data');
    for(var i in lista){
        if(!lista[i].flagEnviada)return true;
    }
    return false;
}