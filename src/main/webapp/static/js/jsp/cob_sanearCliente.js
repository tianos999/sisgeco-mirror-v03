/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var tablaSC_Cob = "#listaSC_Cob";
var listarRecibosSC_Cob;
var listaCodigosNotasSC_Cob;
function after_ready_sanear_cliente(fecha){
    asigna_eventos_SC_Cob(fecha);    
}
function asigna_eventos_SC_Cob(fecha){
    $("#txtNumInscripcionSC_Cob").focus();
    $("#btnBuscarSC_Cob").button();
    $("#btnSanearSC_Cob").button();
    $("#btnImprimirNotasSC_Cob").button();
    $("#btnSanearSC_Cob").button("option","disabled",true);
    $("#txtNumeroResolucionSC_Cob").attr("disabled", true);
    $("#btnImprimirNotasSC_Cob").button("option","disabled", true);
    estilizaBoton("#btnBuscarSC_Cob", BTN.BUSCAR);
    estilizaBoton("#btnSanearSC_Cob", BTN.ACEPTAR);
    estilizaBoton("#btnImprimirNotasSC_Cob", BTN.IMPRIMIR);    
    saltoSiguiente("#txtNumInscripcionSC_Cob", "#btnBuscarSC_Cob", 'num');
    buscaEscogeSuministro({
        input:'#txtNumInscripcionSC_Cob',
        btn:'#btnBuscarSC_Cob'
    });
    saltoSiguiente("#txtNumeroResolucionSC_Cob", "#txtFechaResolucionSC_Cob");
    saltoSiguiente("#txtFechaResolucionSC_Cob", "#btnSanearSC_Cob");
   
    crearTablaSC_Cob();
    $("#btnBuscarSC_Cob").click(function(){
        var prueba = [{
            id:"#txtNumInscripcionSC_Cob",
            descripcion:"N&uacute;mero_Inscripci&oacute;n"
        }];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeSC_Cob").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            buscarReciboSanearCliente_SC_Cob();
        }
    });
    $("#btnImprimirNotasSC_Cob").click(function(){
        imprimirNotasSanearCliente_SC_Cob();
    });
    $("#btnSanearSC_Cob").click(function(){
        var prueba = [{
            id:"#txtNumeroResolucionSC_Cob",
            descripcion:"N&uacute;mero_Resoluci&oacute;n"
        },
        {
            id:"#txtFechaResolucionSC_Cob",
            descripcion:"Fecha_Resoluci&oacute;n"
        }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeSC_Cob").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            $("#dialog-ConfirmaGuardarSC_COB").dialog("open");
        }
    });
    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarSC_COB", null,
        function(){           
            guardarReciboSanearCliente_SC_Cob();      
        },
        null,
        "&#191; DESEA SANEAR AL CLIENTE?"); 
        
    $("#txtFechaResolucionSC_Cob").datepicker({
        changeMonth: true, 
        changeYear: true,
        dateFormat:'dd/mm/yy',
        maxDate: fecha
        
    });
   $("#btnImprimirNotasSC_Cob").hide();
}
function buscarReciboSanearCliente_SC_Cob(){
    var data = {
        num_inscripcion : $.trim($("#txtNumInscripcionSC_Cob").val())
    }    
    ajaxGeneral("buscarUsuarioaSanear.htm", data, function(){
        setMensaje("#mensajeSC_Cob","BUSCANDO...",1);
        $("#btnBuscarSC_Cob").button("option","disabled",true);
        $("#btnImprimirNotasSC_Cob").button("option","disabled", true);
        $("#btnBuscarSC_Cob").blur();
        limpiarDatosCob_SC();
        $(tablaSC_Cob).clearGridData();
    }, function(datar){                    
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data);                       
            llenarDatosHeaderCob_SC(datat.recibos.suministroHeader);            
            completaDatosTablaSC_Cob(datat.recibos.listaRecibosFacturacion);
            if(datat.saneados){               
                $("#mensajeSC_Cob").html(msg);  
                $("#btnBuscarSC_Cob").button("option","disabled",false);
                $("#btnSanearSC_Cob").button("option","disabled",false);
                $("#txtNumeroResolucionSC_Cob").attr("disabled", false);
                $("#txtNumeroResolucionSC_Cob").focus();
            }else{                                
                setMensaje("#mensajeSC_Cob", msg, 3);     
                $("#btnSanearSC_Cob").button("option","disabled",true);
                $("#txtNumeroResolucionSC_Cob").attr("disabled", true);
                $("#txtNumInscripcionSC_Cob").focus();
            }
            
        }, function(msg){
            $("#mensajeSC_Cob").html(msg); 
            $("#btnSanearSC_Cob").button("option","disabled",true);
            $("#txtNumeroResolucionSC_Cob").attr("disabled", true);
        }, function(msg){
            $("#mensajeSC_Cob").html(msg);       
            $("#btnSanearSC_Cob").button("option","disabled",true);
            $("#txtNumeroResolucionSC_Cob").attr("disabled", true);
        });        
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensajeSC_Cob").html("<span class='lbFracaso'> "+textStatus+"</span>");
    }, function(){
        $("#btnBuscarSC_Cob").button("option","disabled",false);
        $("#txtNumInscripcionSC_Cob").focus();
    });
}
function guardarReciboSanearCliente_SC_Cob(){
    var data = {
        num_inscripcion : $("#txtNumInscripcionSC_Cob").val(),
        num_resolucion : $("#txtNumeroResolucionSC_Cob").val().toUpperCase(),
        monto_total : $("#txtTotalSanearSC_Cob").val(),
        fecha_resolucion : $("#txtFechaResolucionSC_Cob").val()
    }    
    ajaxGeneral("sanearCliente.htm", data, function(){
        setMensaje("#mensajeSC_Cob","GUARDANDO...",1);
        $("#btnBuscarSC_Cob").button("option","disabled",true);
        $("#btnSanearSC_Cob").button("option","disabled",true);
        $("#txtNumeroResolucionSC_Cob").attr("disabled", true);
        $("#btnImprimirNotasSC_Cob").button("option","disabled", true);
        $("#btnBuscarSC_Cob").blur();
    }, function(datar){                    
        ejecutarSuccessDefault(datar, function(msg,data){    
//            var datat = JSON.parse(data);
//            listaCodigosNotasSC_Cob = "";
//            for(var i in datat){
//                listaCodigosNotasSC_Cob += datat[i].codigoRuta+",";
//            }
//            listaCodigosNotasSC_Cob = listaCodigosNotasSC_Cob.substring(0, listaCodigosNotasSC_Cob.length-1);

            $("#mensajeSC_Cob").html(msg);   
            //$("#btnImprimirNotasSC_Cob").button("option","disabled", false);
        }, function(msg){
            $("#mensajeSC_Cob").html(msg); 
            $("#btnBuscarSC_Cob").button("option","disabled",false);
            $("#btnSanearSC_Cob").button("option","disabled",false);
            $("#txtNumeroResolucionSC_Cob").attr("disabled", false);            
        }, function(msg){
            $("#mensajeSC_Cob").html(msg);       
            $("#btnSanearSC_Cob").button("option","disabled",true);
            $("#txtNumeroResolucionSC_Cob").attr("disabled", true);
        });        
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensajeSC_Cob").html("<span class='lbFracaso'> "+textStatus+"</span>");
    }, function(){
        $("#btnBuscarSC_Cob").button("option","disabled",false);
        
    });
}
function imprimirNotasSanearCliente_SC_Cob(){       
    $.download('imprimirNotasSanearCliente.htm','filename=reporte&format=pdf&codigosNotas='+listaCodigosNotasSC_Cob,"btnImprimirNotasSC_Cob","msjCambiarCodigoCatastral");
}
function llenarDatosHeaderCob_SC(dataHeader){
    $("#txtNumInscripSC_Cob").val(dataHeader.numInscripcion);
    $("#txtNombreSC_Cob").val(dataHeader.nombreCliente);
    $("#txtDirSC_Cob").val(dataHeader.direccionPredio);
    $("#txtCodCatSC_Cob").val(dataHeader.codCatastral);    
}
function limpiarDatosCob_SC(){
    $("#txtNumInscripSC_Cob").val('');
    $("#txtNombreSC_Cob").val('');
    $("#txtDirSC_Cob").val('');
    $("#txtCodCatSC_Cob").val('');
    $("#txtTotalSanearSC_Cob").val('');
    $("#txtFechaResolucionSC_Cob").val('');   
    $("#txtNumeroResolucionSC_Cob").val("");
}
function completaDatosTablaSC_Cob(data){
    var totalSanear = 0;
    for(var i in data){     
        if(data[i].codigoNota!=""){ 
            totalSanear += data[i].montoPendienteNota;
            data[i].totalPendiente = eval(data[i].montoPendienteNota).toFixed(2);            
        }
        else{
            totalSanear += data[i].montoPendiente;
            data[i].totalPendiente = eval(data[i].montoPendiente).toFixed(2);            
        }        
    }
    listarRecibosSC_Cob = data;
    $(tablaSC_Cob).setGridParam({
        data: data
    });
    $(tablaSC_Cob).trigger('reloadGrid');
    $("#txtTotalSanearSC_Cob").val(redondeaMonto(totalSanear));
}
function crearTablaSC_Cob(){ 
    jQuery(tablaSC_Cob).jqGrid({
        data: [],
        datatype: "local",
        height: 'auto',
        rowNum: 15,
        width:600,
        rowList: [15],        
        url:"clientArray",
        cellsubmit:'clientArray',
        editurl:'clientArray',
        caption: 'RECIBOS PARA SANEAMIENTO',
        colNames:['Codigo Recibo','Codigo Nota','Fecha Emision','Fecha Vencimiento','Estado de Recibo','Total Pendiente'],
        colModel:[
        {
            name:'codigoRecibo',
            index:'codigoRecibo', 
            width:2,
            align:'center'
        } ,
{
            name:'codigoNota',
            index:'codigoNota', 
            key:true,
            width:2,
            align:'center'
        },
        {
            name:'fechaEmision',
            index:'fechaEmision', 
            width:1,
            align:'center'
        },
        {
            name:'fechaVencimiento',
            index:'fechaVencimiento', 
            width:1,
            align:'center'
        },
        {
            name:'descEstadoReciboT' ,
            index:'descEstadoReciboT',
            width:2,
            align:'center'
        },
        {
            name:'totalPendiente',
            index:'totalPendiente', 
            width:1,
            align:'right'
        }
        ],
        pager: "#plistaSC_Cob",
        viewrecords: true,      
        caption: "RECIBOS PARA SANEAMIENTO"
    });
}

