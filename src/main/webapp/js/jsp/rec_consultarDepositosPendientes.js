function inicializar_rec_consultarDepositosPendientes(){
    crearComponentesCDP_Rec();
    asignarEventosCDP_Rec();
    iniciarCDP_Rec();
}

function iniciarCDP_Rec(){
    verificarUsuarioEsSupervisorCDP_Rec();
    tieneAccesoAnularTicketCDP_Rec();
}

function crearComponentesCDP_Rec(){
    $("#btnGenerarCDP_Rec").button();
    estilizaBoton("#btnGenerarCDP_Rec", BTN.GENERAR);    
    $("#btnAnularCDP_Rec").button();
    estilizaBoton("#btnAnularCDP_Rec", BTN.ELIMINAR);    
    crearTablaDepositosCDP_Rec();
    crearDialogMensajeConfirmacion("#dialog-ConfirmarAnularCDP_Rec", null, function() {
        anularTicketsDepositoCDP_Rec();
    },null, "SE PROCEDER\xC1 A ANULAR LOS TICKETS DE DEP\xD3SITOS SELECCIONADOS. \xBFEST\xC1 SEGURO DE CONTINUAR\x3F");
}

function crearTablaDepositosCDP_Rec(){
    var lastSel;
    $("#tbDepositosCDP_Rec").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 700,
        rowNum: 10,
        rowList: [10, 20],
        colNames: ['Ticket', 'F.Recaudaci\xF3n','F.Generaci\xF3n', 'Generado Por', 'Oficina/CARS', '\xBFAnular\x3F'],
        colModel: [
            {name: 'idCorrTicketDeposito', index: 'idCorrTicketDeposito', width: 60, align: 'center', key: true},
            {name: 'fechaRecaudacion', index: 'fechaRecaudacion', width: 80, align: 'center'},
            {name: 'fechaGeneracion', index: 'fechaGeneracion', width: 120, align: 'center'},
            {name: 'usuarioGeneracion', index: 'usuarioGeneracion', width: 250, align: 'left'},
            {name: 'oficinaCars', index: 'oficinaCars', width: 150, align: 'left'},          
            {name: 'flagAnular', index: 'btnAnular', width: 40, align: 'center', editable: true, edittype: "checkbox",
                editoptions: {
                    value: "SI:NO",
                    dataEvents: [
                            {
                                type:'blur',
                                fn:function(e) {
                                    $("#tbDepositosCDP_Rec").saveRow(lastSel,true,'clientArray');
                                }
                            }]
                },
                search: false}          
        ],
        onSelectRow: function (rowid, status, e) {
            $("#tbDepositosCDP_Rec").saveRow(lastSel,true,'clientArray');
            if(status){                
                $("#tbDepositosCDP_Rec").editRow(rowid, true);
            }                
            lastSel = rowid;            
        },
        pager: "#pTbDepositosCDP_Rec",
        viewrecords: true,
        hidegrid: false,
        caption: "LISTA DE DEP&Oacute;SITOS PENDIENTES"
    });
    $.addFuncBuscar("#tbDepositosCDP_Rec");
}

function llenarTablaDepositosPendientesCDP_Rec(){
    setListaTicketsGeneradosCDP_Rec();
    if(lTicketGenerados !== null && lTicketGenerados !== undefined){
        $("#tbDepositosCDP_Rec").jqGrid('setGridParam',{
            data: lTicketGenerados
        });
        $("#tbDepositosCDP_Rec").trigger('reloadGrid');
    }
}

function setListaTicketsGeneradosCDP_Rec(){
    for(var i in lTicketGenerados){
        lTicketGenerados[i].usuarioGeneracion = lTicketGenerados[i].idUsuarioGeneracion+' - '+lTicketGenerados[i].usuarioGeneracion;
        lTicketGenerados[i].flagAnular = "NO";
    }
}

function verificarUsuarioEsSupervisorCDP_Rec(){
    if(isUsuarioSupervisor !== 'true'){
        setMensaje("#mensajeCDP_Rec", isUsuarioSupervisor, MSG.FRACASO);
        bloquearComponenetesCDP_Rec(false);
    }else{
        llenarTablaDepositosPendientesCDP_Rec();
    }
}

function bloquearComponenetesCDP_Rec(modo){
    adcoui("#btnGenerarCDP_Rec",modo);
}

function asignarEventosCDP_Rec(){
    $("#btnGenerarCDP_Rec").click(function(){
        cargaDinamicoComercial($("#idFlujoCDP_Rec").val(),"nuevo", $("#divConsDepositosPendCDP_Rec"), { });
    });
    $("#btnAnularCDP_Rec").click(function(){
        if(hayTicketsAAnularCDP_Rec()){
            $("#dialog-ConfirmarAnularCDP_Rec").dialog('open');
        }else{
            setMensaje("#mensajeCDP_Rec", "NO HAY TICKETS DE DEP\xD3SITO SELECCIONADOS PARA ANULAR. DEBE SELECCIONARLOS EN LA COLUMNA '\xBFANULAR\x3F'", MSG.FRACASO);
        }
    });
}

function tieneAccesoAnularTicketCDP_Rec(){
    if(!accesoAnular){
        $("#tbDepositosCDP_Rec").hideCol('flagAnular');
    }
}

function hayTicketsAAnularCDP_Rec(){
    var tickets = $("#tbDepositosCDP_Rec").getGridParam('data');
    for(var i in tickets){
        if(tickets[i].flagAnular === 'SI'){
            return true;
        }       
    }
    return false;
}

function anularTicketsDepositoCDP_Rec(){
    var listaTickets = getTicketsDepositosAnularCDP_Rec();
    var exito = false;
    ajaxGeneral("anularTicketsDeposito.htm", {
        listaTickets: listaTickets
    },
    function() {
        setMensaje("#mensajeCDP_Rec", "ANULANDO TICKETS DE DEP\xD3SITOS. ESPERE POR FAVOR...", MSG.INFO);
        adcoui("#btnGenerarCDP_Rec",false);
        adcoui("#btnAnularCDP_Rec",false);
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    setMensaje("#mensajeCDP_Rec", mensaje, MSG.INFO2);
                    setTimeout(function(){
                        recargarFormConsDepositosPendCDP_Rec();
                    }, T_NORMAL);
                    exito = true;
                }, function(mensaje) {
                    setMensaje("#mensajeCDP_Rec", mensaje, MSG.FRACASO);
                }, function(mensaje) {
                    setMensaje("#mensajeCDP_Rec", mensaje, MSG.EXCEPTION);                        
        });
    }, function() {
    }, function() {
        if(!exito){
            adcoui("#btnGenerarCDP_Rec", true);
            adcoui("#btnAnularCDP_Rec", true);
        }        
    });    
}

function getTicketsDepositosAnularCDP_Rec(){
    var tickets = $("#tbDepositosCDP_Rec").getGridParam('data');
    var lista = [];
    for(var i in tickets){
        if(tickets[i].flagAnular === 'SI'){
            lista.push(tickets[i].idCorrTicketDeposito); 
        }               
    }
    return JSON.stringify(lista);
}

function recargarFormConsDepositosPendCDP_Rec(){
    cargaDinamicoComercial($("#idFlujoCDP_Rec").val(),"recargar", $("#divConsDepositosPendCDP_Rec"), { });
}