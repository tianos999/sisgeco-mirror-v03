var tieneFundado = 0;
var tieneInfundado_Nulidad = 0;
function  inicializa_mac_registrarRecursoApelacionResolucionSunass() {
    crearComponentesCSA_Mac();
    $("#btnBuscarMacResolApelada").button();
    $("#btnImprimirRARS_mac").button();
    estilizaBoton("#btnBuscarMacResolApelada", BTN.BUSCAR);
    estilizaBoton("#btnImprimirRARS_mac", BTN.IMPRIMIR);
    saltoSiguiente("#txtMacNumReclamoRARS_mac", "#btnBuscarMacResolApelada");
    setMensaje("#mensajeRARS_Mac", "INGRESE N&Uacute;MERO DE RECLAMO DE RESOLUCI&Oacute;N DE SUNASS", BTN.BUSCAR);
    $("#btnRegistrarRARS_mac").button();
    estilizaBoton("#btnAgregarSAD_Mac", BTN.AGREGAR);
    estilizaBoton("#btnRegistrarRARS_mac", BTN.GUARDAR);
    $("#btnRegistrarRARS_mac").click(function () {
        validarDatosResolucionApelada();
    });

    jQuery("#tablaDescripcionSA_Mac").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit: 'clientArray',
        height: 'auto',
        rownumbers: true,
        width: 650,
        rowNum: 5,
        rowList: [5, 10],
        caption: "LISTA DE DESCRIPCIONES",
        colNames: ['Numero', 'Articulo', 'Estado', 'Descripcion'],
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
                name: 'articulo',
                index: 'articulo',
                width: 30,
                align: 'left'
            },
            {
                name: 'estado',
                index: 'estado',
                width: 30,
                align: 'left'
            },
            {
                name: 'descripcion',
                index: 'descripcion',
                width: 20,
                align: 'left'
            }
        ],
        pager: "#ptablaDescripcionSA_Mac",
        viewrecords: true
    });

    //listAllEstadoArticulos_CSAS_Mac();
    //cargarEstadosArticulo_CSAS_Mac();
    $("#txtMacNumReclamoRARS_mac").focus();
    cargaDataAutoComp(listaSalasSunass, "#txtIdTipoSalaRAS_Mac", "#txtDescTipoSalaRAS_Mac", "#txtFechaEmisionRAS_Mac", function () {
        $("#txtFechaEmisionRAS_Mac").focus();
    }, 1, '9026');

}

/*function obtenerEstadosArticulo(txtIdCategoria, txtDescCategoria, txtIdSiguiente, funcion, booTodos){    
 ajaxGeneral("obtenerEstadosArticulo.htm", {        
 todos :(booTodos!== undefined && booTodos!== null)? booTodos :false   
 }, 
 function(){
 $(txtIdCategoria).autocomplete( "destroy" );
 $(txtDescCategoria).val("");
 $(txtIdCategoria).val("");
 }, function(datar){
 cargaDataAutoComp(JSON.parse(datar), txtIdCategoria, txtDescCategoria, txtIdSiguiente,
 function(idCategoria){
 if(funcion  !== undefined && funcion !== null && funcion  !== "") {
 funcion(idCategoria);
 }                
 }, null, null);
 }, function(){}, function(){}, false );
 }*/

function crearComponentesCSA_Mac() {
    $("#tabsCSA_Mac").crearTabs({
        selects: [{
                index: 1,
                input: "#txtNumeroSAS_Mac"
            }]
    });
}

function after_mac_registrarRecursoApelacionResolucionSunass() {
    $("#btnBuscarMacResolApelada").click(function () {
        buscarResolucionApelada();
    });
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarSAS_mac", null, function () {
        registrarRecursoApelacionResolucionSunass();
    }, null, "&#191; DESEA GUARDAR RESOLUCION DE SUNASS ?");

    $("#txtFechaEmisionRAS_Mac").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        onSelect: function (dateText, inst) {
        }
    });
    $("#txtFechaRecepcionRAS_Mac").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        onSelect: function (dateText, inst) {
        }
    });

    saltoSiguiente("#txtNumeroSAS_Mac", "#txtAnioSAS_Mac");
    saltoSiguiente("#txtAnioSAS_Mac", "#txtIdTipoSalaRAS_Mac");
    saltoSiguiente("#txtIdTipoSalaRAS_Mac", "#txtFechaEmisionRAS_Mac");
    saltoSiguiente("#txtFechaEmisionRAS_Mac", "#txtFechaRecepcionRAS_Mac");
    saltoSiguiente("#txtFechaRecepcionRAS_Mac", "#txtVistoRAS_Mac");
    saltoSiguiente("#txtVistoRAS_Mac", "#txtMateriaControvertidaRAS_Mac");
    saltoSiguiente("#txtMateriaControvertidaRAS_Mac", "#txtAnalisisRAS_Mac");
    saltoSiguiente("#txtAnalisisRAS_Mac", "#txtObservacionSAS_Mac");
    saltoSiguiente("#txtObservacionSAS_Mac", "#btnRegistrarRARS_mac");


    $("#btnImprimirRARS_mac").click(function () {
        var numReclamo = $("#txtMacNumReclamoRARS_mac").val();
        //Desde la impresion de reporte se consultara los parametros
        //var flagRequiereInspeccion = requiereInspeccionRR_Mac();
        //var flagReclamoRelativoFacturacion = getReclamoRelativoFacturacionRR_Mac();
        $.download('imprimirResolucionSunass.htm', 'filename=reporte&format=pdf&idCorrReclamo=' + numReclamo, "btnImprimirRARS_mac", "mensajeRARS_Mac", "DESCARGANDO RESOLUCI&Oacute;N DE SUNASS",
                "RESOLUCI&Oacute;N GENERADA CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL DESCARGAR RESOLUCION DE SUNASS");
    });
}

function buscarResolucionApelada() {
    var numReclamo = $("#txtMacNumReclamoRARS_mac").val();
    var eval = evaluarCamposVacios([
        {
            id: "#txtMacNumReclamoRARS_mac",
            descripcion: "Resoluci&oacute;n Apelada"
        }
    ]);

    if (eval.length != 0) {
        setMensaje("#mensajeRR_Mac", "FALTAN CAMPOS: " + eval, 3);
        $("#txtMacNumReclamoRARS_mac").focus();
        return;
    }
    busquedaResolucionApelada_Mac(numReclamo);
    //listAllEstadoArticulos_CSAS_Mac();
    //cargarEstadosArticulo_CSAS_Mac();
    $("#btnImprimirRARS_mac").button("option", "disabled", true);
}

function busquedaResolucionApelada_Mac(numReclamo) {

    var dataPost = {
        numReclamo: numReclamo
    };
    var exito = false;
    ajaxGeneral("buscarRecursoApelacionPorReclamoParaRegistrarResolucionSunass.htm", dataPost, function () {
        limpiarDatosRARS_Mac();
        habilitarInputsRRARS_MAC(false);
        $("#btnRegistrarRARS_mac").button("option", "disabled", true);
        setMensaje("#mensajeRARS_Mac", "BUSCANDO RESOLUCION APELADA...", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            exito = true;
            setMensaje("#mensajeRARS_Mac", mensaje, 2);
            var dat = JSON.parse(data);
            var suministro = dat.suministro;
            var fechaReclamo = dat.fechaReclamo;
            var numeroReclamo = dat.numeroReclamo;
            var numeroRecursoApelacion = dat.numeroRecursoApelacion;
            var fechaRecursoApelacion = dat.fechaRecursoApelacion;
            var cliente = dat.cliente;
            var direccion = dat.direccion;
            var direccion_notificar = dat.direccion_notificar;
            var resolucionApelada = dat.resolucionApelada;
            var resolucionApeladaAnioZonal = dat.resolucionApeladaAnioZonal;

            $("#lblParteAccionanteSAS_Mac").text(":  " + cliente);
            $("#lblEmpPrestadoraSAS_Mac").text(":  EPS SEDACUSCO S.A.");
            $("#lblNumeroReclamoSAS_Mac").text(":  " + numeroReclamo);
            $("#lblFechaReclamoSAS_Mac").text(":  " + fechaReclamo);
            $("#lblNumeroApelacionSAS_Mac").text(":  " + numeroRecursoApelacion);
            $("#lblFechaRecursoApelacionSAS_Mac").text(":  " + fechaRecursoApelacion);
            $("#lblResolucionApeladaSAS_Mac").text(":  " + resolucionApeladaAnioZonal);
            $("#lblSuministroSAS_Mac").text(":  " + suministro);
            $("#lblUbicacionConexionSAS_Mac").text(":  " + direccion_notificar);
            $("#lblDireccionSAS_Mac").text(":  " + direccion);
            $("#hidResolucionApelada").val(resolucionApelada);

            $("#txtNumeroSAS_Mac").attr("disabled", false);
            $("#txtAnioSAS_Mac").attr("disabled", false);
            $("#txtAnalisisRAS_Mac").attr("disabled", false);
            $("#txtObservacionSAS_Mac").attr("disabled", false);
            $("#txtFechaEmisionRAS_Mac").attr("disabled", false);
            $("#txtFechaRecepcionRAS_Mac").attr("disabled", false);
            $("#txtVistoRAS_Mac").val("El Recurso de Apelaci\u00F3n interpuesto por la parte accionante el " + fechaRecursoApelacion.replace(/\//g, "."));
            $("#txtVistoRAS_Mac").attr("disabled", false);
            $("#txtMateriaControvertidaRAS_Mac").attr("disabled", false);
            $("#txtIdTipoSalaRAS_Mac").attr("disabled", false);

            $("#txtArticuloSAS_Mac").attr("disabled", false);
            $("#txtAreaDescripcionSAS_Mac").attr("disabled", false);
            $("#txtEstadoArticuloSAS_Mac").attr("disabled", false);
            $("#btnAgregarSAD_Mac").button("option", "disabled", !exito);
            $("#btnRegistrarRARS_mac").button("option", "disabled", !exito);
            $("#txtArticuloSAS_Mac").focus();
            $("#txtNumeroSAS_Mac").focus();
            $("#hidFechaHoraInicioAtencionRARS_mac").val(dat.fechaHoraInicioAtencion);
        }, function (mensaje) {
            setMensaje("#mensajeRARS_Mac", mensaje, 3);
            $("#txtMacNumReclamoRARS_mac").focus();
        }, function (mensaje) {
            setMensaje("#mensajeRARS_Mac", mensaje, 4);
            $("#txtMacNumReclamoRARS_mac").focus();
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeRARS_Mac", errorThrow, 4);
    }, function () {
        adcoui("#btnBuscarMacResolApelada", true);
    });

}

function limpiarDatosRARS_Mac() {
    $(".label_RRARS_MAC").text("");
    $(".input_text_RRARS_MAC").val("");
    $("#tablaDescripcionSA_Mac").clearGridData();
    tieneFundado=0;
    tieneInfundado_Nulidad=0;
    mdch("#chkRetornoReclamoSAS_Mac", false);
    $("#divRetornoReclamoSAS_Mac").hide();
}
function habilitarInputsRRARS_MAC(accion) {
    $(".input_text_RRARS_MAC").attr("disabled", !accion);
    $("#txtDescTipoSalaRAS_Mac").attr("disabled", true);
}
function getDatosTablaArticulo(listTabla) {
    var listaArticulos = $("#" + listTabla).getGridParam('data');
    var arrayArticulos = new Array();
    var i = 0;
    for (var i in listaArticulos) {
        arrayArticulos[i] = new Object();
        arrayArticulos[i].articulo = listaArticulos[i].articulo;
        arrayArticulos[i].estado = listaArticulos[i].estado;
        arrayArticulos[i].descripcion = listaArticulos[i].descripcion;
    }
    return arrayArticulos;
}

function validarDatosResolucionApelada() {

    var numArticulos = $("#tablaDescripcionSA_Mac").jqGrid('getGridParam', 'reccount');

    $("#hidNumArtSAS_Mac").val(numArticulos == 0 ? "" : numArticulos);

    var compCRS_Mac = [
        {
            id: "#txtMacNumReclamoRARS_mac",
            descripcion: "RESOLUCI&OACUTE;N APELADA"
        },
        {
            id: "#txtNumeroSAS_Mac",
            descripcion: "N&Uacute;MERO"
        },
        {
            id: "#txtAnioSAS_Mac",
            descripcion: "A&Ntilde;O"
        },
        {
            id: "#txtIdTipoSalaRAS_Mac",
            descripcion: "TIPO_SALA"
        },
        {
            id: "#txtFechaEmisionRAS_Mac",
            descripcion: "FECHA EMISION"
        },
        {
            id: "#txtFechaRecepcionRAS_Mac",
            descripcion: "FECHA_RECEPCI&Oacute;N"
        },
        {
            id: "#hidNumArtSAS_Mac",
            descripcion: "ARTICULOS"
        },
        {
            id: "#txtVistoRAS_Mac",
            descripcion: "VISTO"
        },
        {
            id: "#txtMateriaControvertidaRAS_Mac",
            descripcion: "MATERIA_CONTROVERTIDA"
        },
        {
            id: "#txtAnalisisRAS_Mac",
            descripcion: "AN&Aacute;LISIS"
        }
    ];



    var mensaje = evaluarCamposVacios(compCRS_Mac);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeRARS_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        $("#mensajeRARS_Mac").html("");
        $("#dialog-ConfirmaGuardarSAS_mac").dialog('open');
    }
}

function registrarRecursoApelacionResolucionSunass() {
    var listaArticulos = JSON.stringify(getDatosTablaArticulo("tablaDescripcionSA_Mac"));
    var numReclamo = $("#txtMacNumReclamoRARS_mac").val();
    var resolucionApelada = $("#hidResolucionApelada").val();
    var numero = $("#txtNumeroSAS_Mac").val();
    var anio = $("#txtAnioSAS_Mac").val();
    var idTipoSala = $("#txtIdTipoSalaRAS_Mac").val();
    var fechaEmision = $("#txtFechaEmisionRAS_Mac").val();
    var fechaRecepcion = $("#txtFechaRecepcionRAS_Mac").val();
    var visto = $("#txtVistoRAS_Mac").val();
    var materiaControvertida = $("#txtMateriaControvertidaRAS_Mac").val();
    var analisis = $("#txtAnalisisRAS_Mac").val();
    var observacion = $("#txtObservacionSAS_Mac").val();

    var data = {
        resolucionApelada: resolucionApelada,
        numero: numero,
        anio: anio,
        idTipoSala: idTipoSala,
        fechaEmision: fechaEmision,
        fechaRecepcion: fechaRecepcion,
        visto: visto,
        materiaControvertida: materiaControvertida,
        analisis: analisis,
        observacion: observacion,
        listaArticulos: listaArticulos,
        reingreso:valch("#chkRetornoReclamoSAS_Mac"),
        fechaHoraInicioAtencion: $("#hidFechaHoraInicioAtencionRARS_mac").val()
    };
    //(url, dataPost, funcionAntes, funcionSuccess, funcionError, funcionComplete, async, noghexception)    
    ajaxGeneral("registrarRecursoApelacionResolucionSunass.htm", data, function () {
        setMensaje("#mensajeRARS_Mac", "REGISTRANDO RESOLUCION APELADA...", 1);
        $("#btnRegistrarRARS_mac").button("option", "disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            console.log("mensaje: " + mensaje);
            exito = true;
            setMensaje("#mensajeRARS_Mac", mensaje, 2);
            $("#txtArticuloSAS_Mac").focus();
            $("#btnImprimirRARS_mac").button("option", "disabled", false);
        }, function (mensaje) {
            setMensaje("#mensajeRARS_Mac", mensaje, 3);
            $("#btnRegistrarRARS_mac").button("option", "disabled", false);
        }, function (mensaje) {
            setMensaje("#mensajeRARS_Mac", mensaje, 4);
            $("#btnRegistrarRARS_mac").button("option", "disabled", false);
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeRARS_Mac", errorThrow, 4);
    }, function (a, b, errorThrow) {
    }, true);
}
function listAllEstadoArticulos_CSAS_Mac() {
    ajaxGeneral("obtenerEstadosArticulo.htm", {}, function () {
        setMensaje("#mensajeISS_Mac", "Cargando Estados ...", 1);
        $("#tabsISS_MacDatosIniciales").block({message: "<span class=\"lbinfo\">Cargando Listas Necesarias</span>", css: {backgroundColor: '#B0C4DE', opacity: 0.4}});
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    getListaEstadoArticulo = function () {
                        return eval(data);
                    };
                },
                function (mensaje) {
                    setMensaje("#mensajeISS_Mac", mensaje, 3);
                }, function (mensaje) {
        });
    }, function () {
    }, function () {
    }, true);
}

function getListaEstadoArticulo() {
    return "";
}

function cargarEstadosArticulo_CSAS_Mac() {
    cargaDataAutoComp(getListaEstadoArticulo(), "#txtEstadoArticuloSAS_Mac", "#txtDescEstadoArticuloSAS_Mac", null, function (id) {
        //var tbServicio ={};
        getItemFromLisObjtWithID(getListaEstadoArticulo(), id);
        saltoSiguiente("#txtEstadoArticuloSAS_Mac", "#txtDescEstadoArticuloSAS_Mac");

    }, 2, null, function () {
    });
}