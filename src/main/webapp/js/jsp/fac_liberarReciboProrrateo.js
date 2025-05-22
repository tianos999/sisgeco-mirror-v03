var tablaRecibosRR_Fac = "#listRecibosRR_Fac";

function inicializar_fac_liberarReciboProrrateo(){
    $("#liberar_LRP_FAC").button();
    $("#cerrar_LRP_FAC").button();
    estilizaBoton("#btnBuscarLRP_Fac",BTN.BUSCAR);
    estilizaBoton("#liberar_LRP_FAC",BTN.ATENDER_ENVIAR);
    estilizaBoton("#cerrar_LRP_FAC",BTN.CANCELAR);
    crearDialogMensajeConfirmacion("#dialog-ConfirmaLiberarRecibo", null, 
        function(){
            liberarReciboProrrateo_FAC();
        }, null, "&#191; DESEA LIBERAR RECIBO ?");    
    $("#txtNumInscripcionLRP_FAC").focus();
    $("#btnBuscarLRP_Fac").click(function(){
          var compPaginaJSP = [
        {
            id:"#txtNumInscripcionLRP_FAC",
            descripcion:"NUM_SUMINISTRO"
        }
        ];
        var mensaje = evaluarCamposVacios(compPaginaJSP);
        if($.trim(mensaje).length!=0) {
            $("#mensaje_LRP_FAC").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
        }
        else{
            buscarReciboConNota();
        }  
    });
      $("#liberar_LRP_FAC").click(function(){ 
       var tieneSeleccionados = tieneRecibosSeleccionados_Fac();
        if(tieneSeleccionados === false) {
             setMensaje("#mensaje_LRP_FAC", "DEBE SELECCIONAR AL MENOS UN RECIBO DE LA TABLA", 3);
        }
        else{
            $("#dialog-ConfirmaLiberarRecibo").dialog("open");
        } 
    });  
    crearTablaRecibosRR_Fac();
}


function crearTablaRecibosRR_Fac() {
    var c = ['id_corr_recfac','nroInscripcion','Recibo Fact.', 'Estado', 'Periodo', 'Fecha Venc.',  'Monto.', '&iquest;Select?'];
    var cm = [
        { name: 'id', index: 'id', width: 100, align: 'center', sortable: false, hidden: true, key: true },
        { name: 'nroInscripcion', index: 'nroInscripcion', width: 100, align: 'center', sortable: false, hidden: true, key: true },
        { name: 'reciboFact', index: 'reciboFact', width: 150, align: 'center', sortable: false }, 
        { name: 'estado', index: 'estado', width: 150, /*90*/ align: 'center', sortable: false },
        { name: 'periodo', index: 'periodoFact', width: 100, /*60*/ align: 'center', sortable: false },
        { name: 'fechaVencimiento', index: 'fechaVencimiento', width: 100, /*70*/ align: 'center', sortable: false },
        { name: 'montoPendiente', index: 'montoPendiente', width: 80, align: 'right', sortable: false,  }, // NO SE VA A MOSTRAR EN LA TABLA POR QUE SOLO ENTRAN LOS RECIBOS DE FACTURACION  NO PAGAGADOS
        { name: 'sel', index: 'sel', width: 50, align: 'center', editable: true, sortable: false, edittype: "checkbox",
            editoptions: {
                value: "SI:NO",
                dataEvents: [dataEventsChkJqgrid(tablaRecibosRR_Fac, {
                        'id': '0',
                        'nroInscripcion':'0',
                        'reciboFact': '',
                        'estado': '',
                        'periodo': '',
                        'fechaVencimiento': '',
                        'montoTotal': '',
                        'montoPendiente': '',
                        'sel': ''
                    }, function () {
                        actualizarMontoRR_Fac();
                    })]
            }
        }];
    var data = [];
    var lastSel;
    jQuery(tablaRecibosRR_Fac).jqGrid({
        data: data,
        datatype: "local",
        url: "clientArray",
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        height: '180px',
        width: 670,
        rowNum: 100000,
        //        rownumbers: true,
        colNames: c,
        scrollrows: true,
        colModel: cm,
        pager: "#pListRecibosRR_Fac",
        viewrecords: true,
        sortname: 'periodoFact',
        sortorder: 'desc',
        caption: "LISTADO DE RECIBOS",
        onSelectRow: function (id) {
            if (id && id !== lastSel) {
                jQuery(tablaRecibosRR_Fac).saveRow(lastSel, true, 'clientArray');
                jQuery(tablaRecibosRR_Fac).editRow(id, true);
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
    $(tablaRecibosRR_Fac + " .ui-jqgrid .ui-jqgrid-bdiv").css({
        "position": "relative",
        "margin": "0em",
        padding: "0",
        "overflow-x": "hidden",
        "overflow-y": "visible",
        "text-align": "left"
    });
    $(tablaRecibosRR_Fac).setSelection(9, false);
    $(tablaRecibosRR_Fac).resetSelection(9);
    $.addBtnImprimir(tablaRecibosRR_Fac);
    $("#gbox_listRR_Mac").addClass("centro");
}

function buscarReciboConNota(){
     $("#mensaje_LRP_FAC").html("<span class='lbinfo'>BUSCANDO RECIBOS ...</span>");
        ajaxGeneral("consultar_recibos_suministros_con_notas.htm",
        {
            nro_inscripcion:$("#txtNumInscripcionLRP_FAC").val().trim()
        },
        function(){},
            function(data){
                ejecutarSuccessDefault(data, function(mensaje, data){
                    var datar=JSON.parse(data);
                    llenartablaRecibosRR_Fac(datar.data);
                    $("#mensaje_LRP_FAC").html(mensaje);
                }, function(mensaje){
                    $("#mensaje_LRP_FAC").html(mensaje);
                },function(mensaje){
                    $("#mensaje_LRP_FAC").html(mensaje);
                });
            },function(){},function(){},true);
    
}
function liberarReciboProrrateo_FAC(){
        var dataPost =obtenerRecibosSeleccionados();
        $("#mensaje_LRP_FAC").html("<span class='lbinfo'>LIBERANDO RECIBO ...</span>");
        ajaxGeneral("liberarReciboProrrateo.htm",{
            recibosSeleccionados:JSON.stringify(dataPost)
        }, function(){},
            function(data){
                ejecutarSuccessDefault(data, function(mensaje, data){
                    adcoui("#liberar_LRP_FAC",false);
                    $("#mensaje_LRP_FAC").html(mensaje);
                }, function(mensaje){
                    $("#mensaje_LRP_FAC").html(mensaje);
                },function(mensaje){
                    $("#mensaje_LRP_FAC").html(mensaje);
                });
            },function(){},function(){},true);
    
}

function llenartablaRecibosRR_Fac(recibos) {
    $(tablaRecibosRR_Fac).clearGridData();
    $("#txtMontoAReclamarRR_Fac").html("0.0");
    $("#txtCantRecibosRR_Fac").html("0");
    for (var i in recibos) {
            recibos[i].id = recibos[i].id;
            recibos[i].nroInscripcion=$("#txtNumInscripcionLRP_FAC").val().trim();
            recibos[i].montoPendiente = Number(recibos[i].montoPendiente).toFixed(2);
            recibos[i].reciboFact = recibos[i].codigo;
            recibos[i].estado = recibos[i].estadoRecibo;
            recibos[i].periodo =  recibos[i].periodoRecibo;
            recibos[i].sel = "NO";
    }
    var cant = recibos.length - 1;
    $(tablaRecibosRR_Fac).setDataJQrid(recibos);
    $(tablaRecibosRR_Fac).setSelection(cant, true);
    adcoui("#liberar_LRP_FAC",true);
}

function actualizarMontoRR_Fac() {
    var montoPendiente = 0.00;
    var listaRecibos = $(tablaRecibosRR_Fac).getGridParam('data');
    var cantSel = 0;

    for (var i in listaRecibos) {
        if (listaRecibos[i].sel == "SI") {
            montoPendiente = parseFloat(montoPendiente) + parseFloat(listaRecibos[i].montoPendiente);
            cantSel++;
        }
    }
    montoTotal = Number(montoPendiente).toFixed(2);
    $("#txtMontoAReclamarRR_Fac").html(montoPendiente);
    $("#txtCantRecibosRR_Fac").html(cantSel);
}

function tieneRecibosSeleccionados_Fac() {
    var data = $(tablaRecibosRR_Fac).getGridParam('data');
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
function obtenerRecibosSeleccionados(){
        var recibosSelecc = [];
        var listaRecibosFactu = $(tablaRecibosRR_Fac).getGridParam('data');
         for (var j in listaRecibosFactu) {
            if (listaRecibosFactu[j].sel == "SI") {
                var miObjetoRecibo = {};
                miObjetoRecibo.id = listaRecibosFactu[j].id;
                miObjetoRecibo.nroInscripcion=listaRecibosFactu[j].nroInscripcion;
                miObjetoRecibo.reciboFact = listaRecibosFactu[j].reciboFact;
                recibosSelecc.push(miObjetoRecibo);
            }
        }
        return recibosSelecc;
}
