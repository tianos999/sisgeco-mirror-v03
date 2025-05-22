/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
function inicializar_rec_cierreCajaDiariaPorCajero(cerrado){
    crearComponentesCCDC_Rec(cerrado);
    asignarEventosCCDC_Rec();    
    iniciarCCDC_Rec();
}

function crearComponentesCCDC_Rec(cerrado){
    $("#btnCerrarCajaCCDC_Rec").button();
    $("#btnImprimirCCDC_Rec").button();
    $("#btnCancelarCCDC_Rec").button();
    $("#btnRecargarCCDC_Rec").button();
    $("#btnDetColCCDC_Rec").button();
    $("#btnDetNotaCCDC_Rec").button();
    $("#btnDetPenCCDC_Rec").button();    
    $("#btnDetRecSanCCDC_Rec").button();    
    $("#btnDetNotCobCCDC_Rec").button();    
    $("#btnDetComprobElectrCCDC_Rec").button();    
    
    estilizaBoton("#btnCerrarCajaCCDC_Rec",BTN.GENERAR );
    estilizaBoton("#btnImprimirCCDC_Rec",BTN.IMPRIMIR );
    estilizaBoton("#btnCancelarCCDC_Rec",BTN.CANCELAR );
    estilizaBoton("#btnDetColCCDC_Rec",BTN.DESCARGAR_ARCHIVO );
    estilizaBoton("#btnDetNotaCCDC_Rec",BTN.DESCARGAR_ARCHIVO );
    estilizaBoton("#btnDetPenCCDC_Rec",BTN.DESCARGAR_ARCHIVO );
    estilizaBoton("#btnDetRecSanCCDC_Rec",BTN.DESCARGAR_ARCHIVO );
    estilizaBoton("#btnDetNotCobCCDC_Rec",BTN.DESCARGAR_ARCHIVO );
    estilizaBoton("#btnDetComprobElectrCCDC_Rec",BTN.DESCARGAR_ARCHIVO );
    adcoui("#btnDetColCCDC_Rec",false);
    adcoui("#btnDetNotaCCDC_Rec",false);
    adcoui("#btnDetPenCCDC_Rec",false);
    adcoui("#btnDetRecSanCCDC_Rec",false);
    adcoui("#btnDetNotCobCCDC_Rec",false);
    adcoui("#btnDetComprobElectrCCDC_Rec",false);
        
    if(cerrado===false){//si caja no esta cerrada
        adcoui("#btnImprimirCCDC_Rec", false);
        adcoui("#btnDetColCCDC_Rec",true);
        adcoui("#btnDetNotaCCDC_Rec",true);
        adcoui("#btnDetPenCCDC_Rec",true);
        adcoui("#btnDetRecSanCCDC_Rec",true);
        adcoui("#btnDetNotCobCCDC_Rec",true);
        adcoui("#btnDetComprobElectrCCDC_Rec",true);
    }
    
    crearDialogMensajeConfirmacion("#dialog-cerrarCajaDiariaCCDC_Rec", null,function(){
        registrarCierreCajaCCDC_Rec();
        
        $("#dialog-cerrarCajaDiariaCCDC_Rec").dialog("close");
    },null,"&#191;DESEA REALIZAR EL CIERRE DE CAJA, RECUERDE QUE SOLO SE PUEDE REALIZAR UNA VEZ POR DIA?");
    
    crearDialogMensajeConfirmacion("#dialog-cerrarVentanaCCDC_Rec", null,function(){
        cerrarPestania();
        $("#dialog-cerrarVentanaCCDC_Rec").dialog("close");
    },null,"&#191; DESEA SALIR DEL CIERRE DE CAJA?");
}

function cerrarPestaniasPagosCCDC_Rec(){
    try{
        var pestanias = ["RECIBO FACTURACI\xd3N","RECIBOS FACTURACI\xd3N SUMINISTRO","RECIBO FACTURACI\xd3N CHEQUE","RECIBO COLATERAL","NOTA"];
        var $tabs = $("#tabs_procesos").tabs();
        i = 0;
        $('#tabs_procesos ul li a').each(function(i) {
            for(var j in pestanias){
                if (this.text === pestanias[j]) {
                    $tabs.tabs('select',this.hash);                        
                    cerrarPestania();
                }
            }        
        });
    }catch(e){
    }
}

function registrarCierreCajaCCDC_Rec(){
    var exito = false;
    ajaxGeneral("cerrarCajaDiariaPorRecaudador.htm", {}, function(){
        adcoui("#btnCerrarCajaCCDC_Rec", false); 
        setMensaje("#mensajeCCDC_Rec", "REGISTRANDO CIERRE DE CAJA...", 1);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            exito = true;
            cerrarPestaniasPagosCCDC_Rec();
            adcoui("#btnImprimirCCDC_Rec", true); 
            adcoui("#btnDetColCCDC_Rec",false);
            adcoui("#btnDetNotaCCDC_Rec",false);
            adcoui("#btnDetPenCCDC_Rec",false);
            adcoui("#btnDetRecSanCCDC_Rec",false);
            adcoui("#btnDetNotCobCCDC_Rec",false);
            adcoui("#btnDetComprobElectrCCDC_Rec",false);
            setMensaje("#mensajeCCDC_Rec", mensaje, 2);            
        }, function(mensaje){
            setMensaje("#mensajeCCDC_Rec", mensaje, 3);
        }, function(mensaje){
            setMensaje("#mensajeCCDC_Rec", mensaje, 4);
        });         
    }, function(a,b,errorThrow){
        setMensaje("#mensajeCCDC_Rec", errorThrow, 4);
    }, function(){     
        adcoui("#btnCerrarCajaCCDC_Rec", !exito); 
    });   
}

function asignarEventosCCDC_Rec(){
    var fecha = $("#txtHFechaCCDC_Rec").val();
    $("#btnCerrarCajaCCDC_Rec").click(function(){
        $("#dialog-cerrarCajaDiariaCCDC_Rec").dialog('open');
    });
    $("#btnImprimirCCDC_Rec").click(function(){
        var idTipoRep = 0;
        $.download('GenerarRepRepCierreCaja.htm','filename=reporte&format=pdf&fecha='+fecha+'&idTipoRep=' + idTipoRep,"btnImprimirCCDC_Rec","mensajeCCDC_Rec", "GENERANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");   
    });
    $("#btnCancelarCCDC_Rec").click(function(){
        $("#dialog-cerrarVentanaCCDC_Rec").dialog('open');
    });
    $("#btnDetColCCDC_Rec").click(function(){
        var idTipoRep = 2;
        $.download('GenerarRepRepCierreCaja.htm','filename=reporte&format=pdf&fecha='+fecha+'&idTipoRep=' + idTipoRep,"btnDetColCCDC_Rec","mensajeCCDC_Rec", "GENERANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");   
    });
    $("#btnDetNotaCCDC_Rec").click(function(){
        var idTipoRep = 3;
        $.download('GenerarRepRepCierreCaja.htm','filename=reporte&format=pdf&fecha='+fecha+'&idTipoRep=' + idTipoRep,"btnDetNotaCCDC_Rec","mensajeCCDC_Rec", "GENERANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");   
    });
    $("#btnDetRecSanCCDC_Rec").click(function(){
        var idTipoRep = 1;
        var saneados = true;
        $.download('GenerarRepRepCierreCaja.htm','filename=reporte&format=pdf&fecha='+fecha+'&idTipoRep=' + idTipoRep+'&saneados='+saneados ,"btnDetRecSanCCDC_Rec","mensajeCCDC_Rec", "GENERANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");   
    });
    $("#btnDetPenCCDC_Rec").click(function(){
        var idTipoRep = 1;
        $.download('GenerarRepRepCierreCaja.htm','filename=reporte&format=pdf&fecha='+fecha+'&idTipoRep=' + idTipoRep,"btnDetPenCCDC_Rec","mensajeCCDC_Rec", "GENERANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");   
    });
    $("#btnDetNotCobCCDC_Rec").click(function(){
        var idTipoRep = TIPO_DOCUMENTO_PAGO.NOTA_COBRANZA;
        $.download('GenerarRepRepCierreCaja.htm','filename=reporte&format=pdf&fecha='+fecha+'&idTipoRep=' + idTipoRep,"btnDetNotCobCCDC_Rec","mensajeCCDC_Rec", "GENERANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");   
    });
    $("#btnDetComprobElectrCCDC_Rec").click(function(){
        var idTipoRep = TIPO_DOCUMENTO_PAGO.COMPROBANTE_ELECTRONICO;
        $.download('GenerarRepRepCierreCaja.htm','filename=reporte&format=pdf&fecha='+fecha+'&idTipoRep=' + idTipoRep,"btnDetComprobElectrCCDC_Rec","mensajeCCDC_Rec", "GENERANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");   
    });
}

function iniciarCCDC_Rec(){
    
}

