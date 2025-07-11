/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
function inicializar_rec_cierreCajaDiariaPorOficina(cerrado){
    crearComponentesCCDO_Rec(cerrado);
    asignarEventosCCDO_Rec();    
    iniciarCCDO_Rec();
}

function crearComponentesCCDO_Rec(cerrado){
    $("#btnCerrarCajaCCDO_Rec").button();
    $("#btnImprimirCCDO_Rec").button();
    $("#btnCancelarCCDO_Rec").button();
    $("#btnRecargarCCDO_Rec").button();
    $("#btnDetColCCDO_Rec").button();
    $("#btnDetNotaCCDO_Rec").button();
    $("#btnDetPenCCDO_Rec").button();    
    $("#btnDetRecSanCCDO_Rec").button();    
    $("#btnDetNotCobCCDO_Rec").button();    
    $("#btnDetComprElectrCCDO_Rec").button();    
    
    estilizaBoton("#btnCerrarCajaCCDO_Rec",BTN.GENERAR );
    estilizaBoton("#btnImprimirCCDO_Rec",BTN.IMPRIMIR );
    estilizaBoton("#btnCancelarCCDO_Rec",BTN.CANCELAR );
    estilizaBoton("#btnDetColCCDO_Rec",BTN.DESCARGAR_ARCHIVO );
    estilizaBoton("#btnDetNotaCCDO_Rec",BTN.DESCARGAR_ARCHIVO );
    estilizaBoton("#btnDetPenCCDO_Rec",BTN.DESCARGAR_ARCHIVO );
    estilizaBoton("#btnDetRecSanCCDO_Rec",BTN.DESCARGAR_ARCHIVO );
    estilizaBoton("#btnDetNotCobCCDO_Rec",BTN.DESCARGAR_ARCHIVO );
    estilizaBoton("#btnDetComprElectrCCDO_Rec",BTN.DESCARGAR_ARCHIVO );

    adcoui("#btnDetColCCDO_Rec", false);
    adcoui("#btnDetNotaCCDO_Rec", false);
    adcoui("#btnDetPenCCDO_Rec", false);
    adcoui("#btnDetRecSanCCDO_Rec", false);
    adcoui("#btnDetNotCobCCDO_Rec", false);
    adcoui("#btnDetComprElectrCCDO_Rec", false);

    if(cerrado===false){
        adcoui("#btnImprimirCCDO_Rec", false);
        adcoui("#btnDetColCCDO_Rec", true);
        adcoui("#btnDetNotaCCDO_Rec", true);
        adcoui("#btnDetPenCCDO_Rec", true);
        adcoui("#btnDetRecSanCCDO_Rec", true);
        adcoui("#btnDetNotCobCCDO_Rec", true);
        adcoui("#btnDetComprElectrCCDO_Rec", true);
    }
    
    crearDialogMensajeConfirmacion("#dialog-cerrarCajaDiariaCCDO_Rec", null,function(){
        registrarCierreCajaCCDO_Rec();
        
        $("#dialog-cerrarCajaDiariaCCDO_Rec").dialog("close");
    },null,"&#191;DESEA REALIZAR EL CIERRE DE CAJA, RECUERDE QUE SOLO SE PUEDE REALIZAR UNA VEZ POR DIA?");
    
    crearDialogMensajeConfirmacion("#dialog-cerrarVentanaCCDO_Rec", null,function(){
        cerrarPestania();
        $("#dialog-cerrarVentanaCCDO_Rec").dialog("close");
    },null,"&#191; DESEA SALIR DEL CIERRE DE CAJA?");
}

function cerrarPestaniasPagosCCDO_Rec(){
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

function registrarCierreCajaCCDO_Rec(){
    var exito = false;
    ajaxGeneral("cerrarCajaDiariaPorOficina.htm", {}, function(){
        adcoui("#btnCerrarCajaCCDO_Rec", false); 
        setMensaje("#mensajeCCDO_Rec", "REGISTRANDO CIERRE DE CAJA...", 1);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            exito = true;
            cerrarPestaniasPagosCCDO_Rec();
            adcoui("#btnImprimirCCDO_Rec", true); 
            adcoui("#btnDetColCCDO_Rec", false);
            adcoui("#btnDetNotaCCDO_Rec", false);
            adcoui("#btnDetPenCCDO_Rec", false);
            adcoui("#btnDetRecSanCCDO_Rec", false);
            adcoui("#btnDetNotCobCCDO_Rec", false);            
            adcoui("#btnDetComprElectrCCDO_Rec", false);            
            setMensaje("#mensajeCCDO_Rec", mensaje, 2);            
        }, function(mensaje){
            setMensaje("#mensajeCCDO_Rec", mensaje, 3);
        }, function(mensaje){
            setMensaje("#mensajeCCDO_Rec", mensaje, 4);
        });         
    }, function(a,b,errorThrow){
        setMensaje("#mensajeCCDO_Rec", errorThrow, 4);
    }, function(){     
        adcoui("#btnCerrarCajaCCDO_Rec", !exito); 
    });   
}

function asignarEventosCCDO_Rec(){
    var idOficina = $("#txtHIdOficinaCCDO_Rec").val();
    var fecha = $("#txtHFechaCCDO_Rec").val();
    $("#btnCerrarCajaCCDO_Rec").click(function(){
        $("#dialog-cerrarCajaDiariaCCDO_Rec").dialog('open');
    });
    $("#btnImprimirCCDO_Rec").click(function(){
        var idTipoDocPago = 0;    
        $.download('GenerarRepRepCierreOficina.htm','filename=reporte&format=pdf&fecha='+fecha+'&idTipoDocPago=' + idTipoDocPago+'&idOficina='+idOficina,"btnImprimirCCDO_Rec","mensajeCCDO_Rec", "GENERANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");   
    });
    $("#btnCancelarCCDO_Rec").click(function(){
        $("#dialog-cerrarVentanaCCDO_Rec").dialog('open');
    });
    $("#btnDetColCCDO_Rec").click(function(){
        var idTipoDocPago = 2;
        $.download('GenerarRepRepCierreOficina.htm','filename=reporte&format=pdf&fecha='+fecha+'&idTipoDocPago=' + idTipoDocPago+'&idOficina='+idOficina,"btnDetColCCDO_Rec","mensajeCCDO_Rec", "GENERANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");   
    });
    $("#btnDetNotaCCDO_Rec").click(function(){
        var idTipoDocPago = 3;
        $.download('GenerarRepRepCierreOficina.htm','filename=reporte&format=pdf&fecha='+fecha+'&idTipoDocPago=' + idTipoDocPago+'&idOficina='+idOficina,"btnDetNotaCCDO_Rec","mensajeCCDO_Rec", "GENERANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");   
    });

    $("#btnDetRecSanCCDO_Rec").click(function(){
        var idTipoDocPago = 1;
        var saneados = true;
        $.download('GenerarRepRepCierreOficina.htm','filename=reporte&format=pdf&fecha='+fecha+'&idTipoDocPago=' + idTipoDocPago+'&idOficina='+idOficina+'&saneados='+saneados,"btnDetRecSanCCDO_Rec","mensajeCCDO_Rec", "GENERANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");   
    });
    $("#btnDetNotCobCCDO_Rec").click(function(){
        var idTipoDocPago = TIPO_DOCUMENTO_PAGO.NOTA_COBRANZA;
        $.download('GenerarRepRepCierreOficina.htm','filename=reporte&format=pdf&fecha='+fecha+'&idTipoDocPago=' + idTipoDocPago+'&idOficina='+idOficina,"btnDetNotCobCCDO_Rec","mensajeCCDO_Rec", "GENERANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");   
    });
    $("#btnDetComprElectrCCDO_Rec").click(function(){
        var idTipoDocPago = TIPO_DOCUMENTO_PAGO.COMPROBANTE_ELECTRONICO;
        $.download('GenerarRepRepCierreOficina.htm','filename=reporte&format=pdf&fecha='+fecha+'&idTipoDocPago=' + idTipoDocPago+'&idOficina='+idOficina,"btnDetComprElectrCCDO_Rec","mensajeCCDO_Rec", "GENERANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");   
    });
    $("#btnDetPenCCDO_Rec").click(function(){
        var idTipoDocPago = 1;
        $.download('GenerarRepRepCierreOficina.htm','filename=reporte&fecha='+fecha+'&format=pdf&idTipoDocPago=' + idTipoDocPago+'&idOficina='+idOficina,"btnDetPenCCDO_Rec","mensajeCCDO_Rec", "GENERANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");   
    });
}

function iniciarCCDO_Rec(){
    
}

