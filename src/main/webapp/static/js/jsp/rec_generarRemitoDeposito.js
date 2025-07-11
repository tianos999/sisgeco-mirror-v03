function inicializar_rec_generarRemitoDeposito(){
    crearComponentesGRD_Rec();
    asignarEventosGRD_Rec();    
    iniciarGRD_Rec();
}

function iniciarGRD_Rec(){
    verificarUsuarioDebeGenerarRemitoGRD_Rec();       
    adcoui("#btnImprimirGRD_Rec", false);
    $("#divGenerarRemitoDepositoGRD_Rec").css("display","inherit");
}

function verificarUsuarioDebeGenerarRemitoGRD_Rec(){
    if(isUsuarioAdminCars !== 'true' && isUsuarioAdminCars !== 'false'){
        setMensaje("#mensajeGRD_Rec", isUsuarioAdminCars, MSG.FRACASO);
        adcoui("#btnGenerarRemitoGRD_Rec", false);
        adcoui("#btnActualizarGRD_Rec", false);
        return;
    }
    if(isUsuarioAdminCars === 'false' && isUsuarioSupervisor !== 'true'){
        setMensaje("#mensajeGRD_Rec", isUsuarioSupervisor, MSG.FRACASO);
        adcoui("#btnGenerarRemitoGRD_Rec", false);
        adcoui("#btnActualizarGRD_Rec", false);
        return;
    }
    llenarTablaRecaudacionGRD_Rec();
}

function crearComponentesGRD_Rec(){
    crearTablaRecaudacionGRD_Rec();
    $("#btnActualizarGRD_Rec").button();
    estilizaBoton("#btnActualizarGRD_Rec", BTN.ACTUALIZAR_RECARGAR);
    $("#btnGenerarRemitoGRD_Rec").button();
    estilizaBoton("#btnGenerarRemitoGRD_Rec", BTN.GENERAR);
    $("#btnImprimirGRD_Rec").button();
    estilizaBoton("#btnImprimirGRD_Rec", BTN.IMPRIMIR);
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGenerarGRD_Rec", null, function(){
        generarRemitoDeDepositoGRD_Rec();
    }, 
    null, "\xBFEST\xC1 SEGURO DE GENERAR REMITO DE DEP\xD3SITO\x3F");
    crearDialogoDetallesRemitoGRD_Rec();
    crearTablaDetallesRemitoGRD_Rec();
}

function asignarEventosGRD_Rec(){
    $("#btnActualizarGRD_Rec").click(function(){
        actualizarRecaudacionParaRemitoGRD_Rec();
    });
    $("#btnGenerarRemitoGRD_Rec").click(function(){
        if(hayRecaudacionParaRemitoGRD_Rec()){
            if(hayTicketsMarcadosParaRemitirGRD_Rec()){
                $("#dialog-ConfirmaGenerarGRD_Rec").dialog("open");
            }else{
                setMensaje("#mensajeGRD_Rec", "PARA GENERAR REMITO AL MENOS DEBE MARCAR UN TICKET DE DEP\xD3SITO. POR FAVOR REVISE.", MSG.FRACASO);
            }
        }else{
            setMensaje("#mensajeGRD_Rec", "NO EXISTE RECAUDACI\xD3N PARA GENERAR REMITO DE DEP\xD3SITO", MSG.FRACASO);
        }        
    });
    $("#btnImprimirGRD_Rec").click(function(){
        imprimirPlanillasRemitoGRD_Rec();
    });
}

function crearTablaRecaudacionGRD_Rec(){
    var lastSel;
    $("#tbRecRemitoGRD_Rec").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 590,
        colNames: ['Ticket Dep\xF3sito','Fec. Recaudaci\xF3n', 'Total Efectivo', 'Total Cheque', 'Total Remito', 'Detalles', '\xBFRemitir\x3F'],
        colModel: [
            {name: 'idCorrTicket', index: 'idCorrTicket',width: 4, align: 'center', sortable: false, key: true},
            {name: 'fechaRecaudacion',index: 'fechaRecaudacion', width: 3, align: 'center', sortable: false},
            {name: 'totalEfectivo',index: 'totalEfectivo', width: 4,align: 'right', formatter: 'number'},
            {name: 'totalCheque',index: 'totalCheque',width: 4,align: 'right', formatter: 'number'},
            {name: 'totalRemito',index: 'totalRemito',width: 4, align: 'right', formatter: 'number'},
            {name: 'btnVer',index: 'btnVer', width: 3, align: 'center'},
            {name: 'flagRemitir',index: 'flagRemitir', width: 3, align: 'center',editable: true, edittype: "checkbox",
                editoptions: {
                    value: "SI:NO",
                    dataEvents: [
                            {
                                type:'blur',
                                fn:function(e) {
                                    $("#tbRecRemitoGRD_Rec").saveRow(lastSel,true,'clientArray');
                                }
                            }]
                },
                search: false
            }
        ],
        pager: "#pTbRecRemitoGRD_Rec",
        viewrecords: true,
        hidegrid: false,
        sortable: false,
        rowNum: 10,
        rowList: [10, 20],
        onSelectRow: function (rowid, status, e) {
            $("#tbRecRemitoGRD_Rec").saveRow(lastSel,true,'clientArray');
            if(status){                
                $("#tbRecRemitoGRD_Rec").editRow(rowid, true);
            }                
            lastSel = rowid;            
        },
        caption: "LISTA DE RECAUDACI\xD3N PARA REMITO"
    });
    $.addBtnImprimir("#tbRecRemitoGRD_Rec");
}

function llenarTablaRecaudacionGRD_Rec(){    
    $("#tbRecRemitoGRD_Rec").clearGridData();
    if(lRecRemito !== null && lRecRemito !== undefined && lRecRemito.length > 0){                
        setListaRemitoGRD_Rec();
        $("#tbRecRemitoGRD_Rec").jqGrid('setGridParam',{
            data: lRecRemito
        });
        $("#tbRecRemitoGRD_Rec").trigger('reloadGrid');        
        adcoui("#btnGenerarRemitoGRD_Rec", true);
    }else{
        setMensaje("#mensajeGRD_Rec","NO HAY RECAUDACI\xD3N PARA REMITIR",MSG.FRACASO);
        adcoui("#btnGenerarRemitoGRD_Rec", false);
    }
}

function actualizarRecaudacionParaRemitoGRD_Rec(){
    ajaxGeneral("obtenerRecaudacionParaRemito.htm", {},
    function() {
        setMensaje("#mensajeGRD_Rec", "ACTUALIZANDO RECAUDACI\xD3N A GENERAR REMITO DE DEP\xD3SITO... ESPERE POR FAVOR", MSG.INFO);
        adcoui("#btnActualizarGRD_Rec",false);
        adcoui("#btnGenerarRemitoGRD_Rec",false);
        adcoui("#btnImprimirGRD_Rec", false);
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    var datar = JSON.parse(data);                                        
                    setMensaje("#mensajeGRD_Rec", mensaje, MSG.INFO2);
                    lRecRemito = datar;
                    llenarTablaRecaudacionGRD_Rec();
                }, function(mensaje) {
                    setMensaje("#mensajeGRD_Rec", mensaje, MSG.FRACASO);
                }, function(mensaje) {
                    setMensaje("#mensajeGRD_Rec", mensaje, MSG.EXCEPTION);                        
        });
    }, function() {
    }, function() {
        adcoui("#btnActualizarGRD_Rec", true);
    });
}

function generarRemitoDeDepositoGRD_Rec(){
    var exito = false;
    var listRecRemito = getRecaudacionParaRemitoGRD_Rec();
    ajaxGeneral("generarRemitoDeDeposito.htm", {
        listRecRemito: listRecRemito
    },
    function() {
        setMensaje("#mensajeGRD_Rec", "GENERANDO REMITO DE DEP\xD3SITO... ESPERE POR FAVOR", MSG.INFO);
        adcoui("#btnActualizarGRD_Rec",false);
        adcoui("#btnGenerarRemitoGRD_Rec",false);
        adcoui("#btnImprimirGRD_Rec", false);
        $("#txtHIdsTicketsGRD_Rec").val("");
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    setMensaje("#mensajeGRD_Rec", mensaje, MSG.INFO2);
                    exito = true;
                    $("#txtHIdsTicketsGRD_Rec").val(data);
                }, function(mensaje) {
                    setMensaje("#mensajeGRD_Rec", mensaje, MSG.FRACASO);
                }, function(mensaje) {
                    setMensaje("#mensajeGRD_Rec", mensaje, MSG.EXCEPTION);                        
        });
    }, function() {
    }, function() {
        adcoui("#btnActualizarGRD_Rec", true);
        adcoui("#btnGenerarRemitoGRD_Rec", !exito);
        adcoui("#btnImprimirGRD_Rec", exito);
    });    
}

function hayRecaudacionParaRemitoGRD_Rec(){
    return (lRecRemito !== null && lRecRemito !== undefined && lRecRemito.length > 0);
}

function getRecaudacionParaRemitoGRD_Rec(){
    var recRemito;
    var toRecRemito;
    var listRecRemito = [];
    var lista = $("#tbRecRemitoGRD_Rec").getGridParam('data');
    for(var i in lista){
        recRemito = lista[i];
        if(recRemito.flagRemitir === 'SI'){
            toRecRemito = {
                idCorrTicket: recRemito.idCorrTicket,
                totalRemito: recRemito.totalRemito.toString()
            };
            listRecRemito.push(toRecRemito);
        }
    }
    return JSON.stringify(listRecRemito);
}

function imprimirPlanillasRemitoGRD_Rec(){
    var idsTickets = $.trim($("#txtHIdsTicketsGRD_Rec").val());
    if(hayRecaudacionParaRemitoGRD_Rec()){
        if(isNotVacio(idsTickets)){
            var dataReport={
                filename: "reporte",
                format: "pdf",
                idsTickets: idsTickets
            };
            $.download('generarPlanillasRemitoSupervisor.htm',$.param(dataReport),"btnImprimirGRD_Rec","mensajeGRD_Rec",
                "GENERANDO PLANILLAS DE REMITO. ESPERE POR FAVOR ...","PLANILLAS DE REMITO GENERADO CORRECTAMENTE","OCURRI\xD3 UN ERROR AL GENERAR PLANILLAS DE REMITO");
        }else{
            setMensaje("#mensajeGRD_Rec","NO SE PUEDE IMPRIMIR PLANILLAS, LA RECAUDACI\xD3N A\xDAN NO TIENE DEP\xD3SITOS REMITIDOS", MSG.FRACASO);
        }
    }else{
        setMensaje("#mensajeGRD_Rec","NO SE PUEDE IMPRIMIR PLANILLAS, NO EXISTE RECAUDACI\xD3N PARA REMITO", MSG.FRACASO);
    }    
}

function setListaRemitoGRD_Rec(){
    for(var i in lRecRemito){
        lRecRemito[i].flagRemitir = 'NO';
        lRecRemito[i].btnVer = '<input type="button" class="btnTr" value="Ver" onclick="mostrarDetallesRemitoGRD_Rec(\''+lRecRemito[i].idCorrTicket+'\')"/>';
    }
}

function crearDialogoDetallesRemitoGRD_Rec(){
    crearDialog({
        div: "#dialog-DetallesRemitoGRD_Rec",
        escape: true,
        titulo: "DETALLES DE REMITO DE DEP\xD3SITO",
        funcionOpen: function(){
            obtenerDetallesRemitoGRD_Rec();
        },
        ancho: 600,
        alto: 440,
        mostrarBotonClose: true,
        botones: [
            {
                text: "CERRAR",
                click: function() {
                    $("#dialog-DetallesRemitoGRD_Rec").dialog("close");
                }
            }]
    });
}

function mostrarDetallesRemitoGRD_Rec(idCorrTicket){
    $("#txtHIdCorrTicketGRD_Rec").val(idCorrTicket);
    $("#dialog-DetallesRemitoGRD_Rec").dialog("open");
}

function obtenerDetallesRemitoGRD_Rec(){
    var idCorrTicket = $.trim($("#txtHIdCorrTicketGRD_Rec").val());
    ajaxGeneral("obtenerDetallesRemitoPorTicket.htm", {
        idCorrTicket: idCorrTicket
    },
    function() {
        setMensaje("#mensajeGRD_Rec", "OBTENIENDO DETALLES DEL REMITO DE TICKET "+idCorrTicket+". ESPERE POR FAVOR ...", MSG.INFO);
        $("#tbListaDetallesRemitoGRD_Rec").clearGridData();
        setMensaje("#mensajeDetallesRemitoGRD_Rec", "", MSG.INFO);
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    setMensaje("#mensajeDetallesRemitoGRD_Rec", mensaje, MSG.INFO2);
                    var datare = JSON.parse(data);
                    llenarTablaDetallesRemitoGRD_Rec(datare);
                }, function(mensaje) {
                    setMensaje("#mensajeDetallesRemitoGRD_Rec", mensaje, MSG.FRACASO);
                }, function(mensaje) {
                    setMensaje("#mensajeDetallesRemitoGRD_Rec", mensaje, MSG.EXCEPTION);                        
        });
    }, function() {
    }, function() {
        setMensaje("#mensajeGRD_Rec", "", MSG.INFO);
    });
}

function crearTablaDetallesRemitoGRD_Rec(){
    $("#tbListaDetallesRemitoGRD_Rec").jqGrid({
        datatype: "local",
        height: 220,
        width: 550,
        rowNum: 150,
        rowList: [150, 200],
        colNames: ['Recaudador','Tipo Pago','Moneda/Cheque', 'Cantidad', 'Monto'],
        colModel: [
            {name: 'dniRecaudador',index: 'dniRecaudador', width: 4, align: 'center'},
            {name: 'tipoPago',index: 'tipoPago',width: 5,align: 'center'},
            {name: 'denominacionMoneda',index: 'denominacionMoneda',width: 4,align: 'center'},
            {name: 'cantidad',index: 'cantidad',width: 3,align: 'center'},
            {name: 'monto',index: 'monto',width: 3,align: 'right', formatter:'number',sortable: false, summaryType:'sum', summaryTpl:'<b>{0}</b>'}
        ],
        pager: "#pTbListaDetallesRemitoGRD_Rec",
        viewrecords: true,
        hidegrid: false,
        grouping:true,  
        groupingView : { 
            groupField : ['dniRecaudador'], 
            groupColumnShow : [false], 
            groupText : ['<b>{0}</b>'], 
            groupCollapse : true, 
            groupOrder: ['asc'], 
            groupSummary : [true]
        },
        caption: "LISTA DE DETALLES DE REMITO"
    });
}

function llenarTablaDetallesRemitoGRD_Rec(lista){
    $("#tbListaDetallesRemitoGRD_Rec").jqGrid('setGridParam',{
        data: lista
    });
    $("#tbListaDetallesRemitoGRD_Rec").trigger('reloadGrid');
}

function hayTicketsMarcadosParaRemitirGRD_Rec(){
    var lista = $("#tbRecRemitoGRD_Rec").getGridParam('data');
    for(var i in lista){
        if(lista[i].flagRemitir === 'SI'){
            return true;
        }
    }
    return false;
}
