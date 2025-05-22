var componentesDUP_Rec = [];
function inicializar_rec_duplicados(){
    $("#btnImprimirDUP_Rec").button();
    $("#txtNumTicketDUP_Rec").focus();
    saltoSiguiente("#txtNumTicketDUP_Rec", "#btnImprimirDUP_Rec","num");
    estilizaBoton("#btnImprimirDUP_Rec",BTN.IMPRIMIR);
    saltoSiguiente("#txtTicketDepositoDUP_PDRec", "#txtDniRecaudadorDUP_PDRec");
    saltoSiguiente("#txtDniRecaudadorDUP_PDRec", "#btnImprimirDUP_Rec");
    saltoSiguiente("#txtTicketDepositoDUP_PRRec", "#txtIdOficinaDUP_PRRec");
    saltoSiguiente("#txtFechaDUP_CORec", "#txtIdOficinaDUP_CORec");
    saltoSiguiente("#txt_fechaInicioDUP_Rec", "#txt_DniRecaudadorDUP_Rec");
}

function after_ready_rec_duplicados(fechaActual){
    $("#btnImprimirDUP_Rec").click(function(){
        buscarDuplicados_Rec();            
    });
    crearTablaDuplicados_Rec("#listDuplicados_Rec");
    $("#listDuplicados_Rec").setSelection(1);
    $("#txt_fechaInicioDUP_Rec").datepicker({
        changeMonth: true, 
        changeYear: true,
        dateFormat:'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txt_fechaInicioDUP_Rec").mask("99/99/9999");
    $("#txtFechaDUP_CORec").datepicker({
        changeMonth: true, 
        changeYear: true,
        dateFormat:'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txtFechaDUP_CORec").mask("99/99/9999");
    
    $("input[name=radDuplicados_Rec]").click(function(){
        if($("#hddOpcionDUP_Rec").val()!=$(this).val())$("#listDuplicados_Rec").setSelection($(this).val());        
    });
    
    cargaDataAutoComp(listasTO.oficinasRecaudacion, "#txtIdOficinaDUP_PRRec", "#txtDescOficinaDUP_PRRec", "#btnImprimirDUP_Rec", null, 2, null, function(){
        getListaOficinasRecaudacionHabilitadas("#txtIdOficinaDUP_PRRec", "#txtDescOficinaDUP_PRRec", "#btnImprimirDUP_Rec");
    });
    cargaDataAutoComp(listasTO.oficinasRecaudacion, "#txtIdOficinaDUP_CORec", "#txtDescOficinaDUP_CORec", "#btnImprimirDUP_Rec", null, 2, null, function(){
        getListaOficinasRecaudacionHabilitadas("#txtIdOficinaDUP_CORec", "#txtDescOficinaDUP_CORec", "#btnImprimirDUP_Rec");
    });
}

function buscarDuplicados_Rec(){
    var mensaje="",numDuplicado="";
    var opcionDuplicado=$("#hddOpcionDUP_Rec").val();
    switch(opcionDuplicado){
        case '1':
            componentesDUP_Rec = [{
                id:"#txtNumTicketDUP_Rec",
                descripcion:"NUMERO_TICKET"
            }];
            break;
        case '2':
            componentesDUP_Rec = [
                {
                  id:"#txt_fechaInicioDUP_Rec",
                  descripcion:"FECHA"
                },
                {
                  id:"#txt_DniRecaudadorDUP_Rec",
                  descripcion:"DNI_RECAUDADOR"
                }
                
            ];
            break;
        case '3':
            componentesDUP_Rec = [
                {
                    id: "#txtFechaDUP_CORec",
                    descripcion: "FECHA_RECAUDACI\xD3ON"
                },
                {
                    id: "#txtIdOficinaDUP_CORec",
                    descripcion: "OFICINA_RECAUDACI\xD3N"
                }
            ];
            break;
        case '4':
            componentesDUP_Rec = [
                {
                    id: "#txtTicketDepositoDUP_PDRec",
                    descripcion: "TICKET_DEP\xD3SITO"
                },
                {
                    id: "#txtDniRecaudadorDUP_PDRec",
                    descripcion: "DNI_RECAUDADOR"
                }
            ];
            break;
        case '5':
        case '6':
            componentesDUP_Rec = [
                {
                    id: "#txtTicketDepositoDUP_PRRec",
                    descripcion: "TICKET_DEP\xD3SITO"
                },
                {
                    id: "#txtIdOficinaDUP_PRRec",
                    descripcion: "OFICINA_RECAUDACI\xD3N"
                }
            ];
            break;
    };
    mensaje = mensaje==""?evaluarCamposVacios(componentesDUP_Rec):mensaje;
    if($.trim(mensaje).length!=0){
        setMensaje("#msjDuplicados_Rec", "CAMPOS FALTANTES: "+mensaje, 3, true);
        return;
    }
    if(numDuplicado==""){
        for(var i in componentesDUP_Rec){
            numDuplicado+=$.trim($(componentesDUP_Rec[i].id).val())+"-";
        }
        numDuplicado=numDuplicado.substr(0, numDuplicado.length-1);        
    }
    ajaxGeneral("buscarDuplicadoRec.htm", {
        numDuplicado:numDuplicado,
        opcionDuplicado: opcionDuplicado
    },
    function(){
        $("#txtNumTicketDUP_Rec").blur();                    
        setMensaje("#msjDuplicados_Rec","BUSCANDO...",1);                    
    }, function(datare){
        ejecutarSuccessDefault(datare, function(mensaje, datar){
            $("#msjDuplicados_Rec").html(mensaje);                
            $("#hddNumDup_Rec").val(datar);
            imprimirDuplicado_DUP_Rec(datar);
        }, function(mensaje){
            $("#msjDuplicados_Rec").html(mensaje);
            $(componentesDUP_Rec[0].id).focus();
        }, function(mensaje){
            $("#msjDuplicados_Rec").html(mensaje);
            $(componentesDUP_Rec[0].id).focus();
        });
    }, function(){
        $(componentesDUP_Rec[0].id).focus();
    }, function(){
        $(componentesDUP_Rec[0].id).focus();
    });    
}

function crearTablaDuplicados_Rec(tabla){

    var c = ['id','Duplicados'];
    var cm = [
    {
        name:'id',
        index:'id', 
        key:true, 
        hidden:true,        
        align:'center', 
        sortable:false        
    },{
        name:'duplicado',
        index:'duplicado', 
        width:300, 
        align:'left', 
        sortable:false
         
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:300,
        caption: 'Duplicados',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 16, 
        rowList: [16], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        align:'center',
        cmTemplate: {
            title: false
        },
        onSelectRow:function(rowid,status,e){
            var idInput = $("#listDuplicados_Rec input[value='"+rowid+"']").attr("id");
            if(status && $("#hddOpcionDUP_Rec").val()!=rowid.toString()){
                mdch("#"+idInput,true);
                seleccionarReporteDUP_Rec(rowid);
            }
        }
    });
    var grid = tabla.split("#", tabla.length)[1];
    $("#gview_"+grid +" > .ui-jqgrid-titlebar").hide();
    $(tabla).trigger('reloadGrid');        
    $.addBtnImprimir(tabla);
}

function seleccionarReporteDUP_Rec(numDuplicado){
    var msje="";
    $(".divReporteRecDuplicados").each(function(){
        $(this).hide();
    });
    $("#hddOpcionDUP_Rec").val(numDuplicado);
    $(".divReporteRecDuplicados").find("input[type=text]").val("");
    switch(Number(numDuplicado)){
        case 1:
            $("#divTicket").show();            
            $("#txtNumTicketDUP_Rec").focus();
            msje="INGRESE N&Uacute;MERO DE TICKET PARA IMPRIMIR DUPLICADO";
            break;
        case 2:
            $("#div_RepRecDuplicados").show();
            $("#txt_fechaInicioDUP_Rec").focus();
            saltoSiguiente("#txt_fechaInicioDUP_Rec","#txt_DniRecaudadorDUP_Rec");
            saltoSiguiente("#txt_DniRecaudadorDUP_Rec","#btnImprimirDUP_Rec");
            msje="INGRESE LOS PAR\xC1METROS PARA OBTENER EL DUPLICADO DEL REPORTE";
            break;
        case 3:
            $("#divCierreOficinaDUP_Rec").show();
            $("#txtFechaDUP_CORec").focus();
            msje="INDIQUE LA OFICINA DE RECAUDACI\xD3N PARA GENERAR DUPLICADO";
            break;
        case 4:
            $("#divPlanillaDepositoDUP_Rec").show();
            $("#txtTicketDepositoDUP_PDRec").focus();
            msje="INDIQUE EL TICKET DE DEP\xD3SITO Y EL RECAUDADOR PARA GENERAR DUPLICADO";
            break;
        case 5:
        case 6:
            $("#divPlanillaRemitoDUP_Rec").show();
            $("#txtTicketDepositoDUP_PRRec").focus();
            msje="INDIQUE EL TICKET DE DEP\xD3SITO Y LA OFICINA PARA GENERAR DUPLICADO";
            break;        
    }    
    setMensaje("#msjDuplicados_Rec", msje, MSG.INFO,true);
}

function imprimirDuplicado_DUP_Rec(datar){
    var numDup = datar;    
    var checkPorImpresora=$("#chkPorTicketeraDUP_Rec").is(':checked');
    switch( $("#hddOpcionDUP_Rec").val()){
        case '1':{
                if(checkPorImpresora===true)imprimirTicket(numDup,true);
                else if(checkPorImpresora===false)
                    $.downloadReporte("ticket.htm",'idCorrTicket='+numDup+'&duplicado=true',true);
                break;
            }
        case '2':
            $.download('GenerarRepRepCierreCaja.htm','filename=reporte&format=pdf&fecha='+$(componentesDUP_Rec[0].id).val()
                    +'&dniRecaudador=' + $(componentesDUP_Rec[1].id).val()+"&duplicado=true","btnImprimirDUP_Rec","msjDuplicados_Rec", "GENERANDO REPORTE...",
                        "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
            break;
        case '3':
            $.download('GenerarRepRepCierreOficina.htm','filename=reporte&format=pdf&fecha='+$(componentesDUP_Rec[0].id).val()
                    +'&idOficina=' + $(componentesDUP_Rec[1].id).val()+"&duplicado=true","btnImprimirDUP_Rec","msjDuplicados_Rec", "GENERANDO REPORTE...",
                        "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
            break;
        case '4':
            $.download('generarPlanillasDepositoCajero.htm','filename=reporte&format=pdf&idsTickets='+$(componentesDUP_Rec[0].id).val()+"&dniUsuario="+$(componentesDUP_Rec[1].id).val()+"&duplicado=true",
                "btnImprimirDUP_Rec","msjDuplicados_Rec","GENERANDO DUPLICADO DE PLANILLA DE DEP\xD3SITO. ESPERE POR FAVOR ...",
                "DUPLICADO DE PLANILLA DE DEP\xD3SITO GENERADO CORRECTAMENTE","OCURRI\xD3 UN ERROR AL GENERAR DUPLICADO DE PLANILLA DE DEP\xD3SITO");
            break;
        case '5':
            $.download('generarPlanillasRemitoSupervisor.htm','filename=reporte&format=pdf&idsTickets='+$(componentesDUP_Rec[0].id).val()+"&duplicado=true","btnImprimirDUP_Rec","msjDuplicados_Rec",
                "GENERANDO DUPLICADO DE PLANILLA DE REMITO. ESPERE POR FAVOR ...","DUPLICADO DE PLANILLA DE REMITO GENERADO CORRECTAMENTE",
                "OCURRI\xD3 UN ERROR AL GENERAR DUPLICADO DE PLANILLA DE REMITO");
            break;
        case '6':
            $.download('generarComprobantesVouchers.htm','filename=reporte&format=pdf&idCorrTicket='+$(componentesDUP_Rec[0].id).val()+"&idCorrCheque=-1&duplicado=true","btnImprimirDUP_Rec","msjDuplicados_Rec",
                "GENERANDO DUPLICADO DE COMPROBANTE DE VOUCHER. ESPERE POR FAVOR ...", "DUPLICADO DE COMPROBANTE DE VOUCHER GENERADO CORRECTAMENTE",
                "OCURRI\xD3 UN ERROR AL GENERAR DUPLICADO DE COMPROBANTE DE VOUCHER");
            break;
    };
}