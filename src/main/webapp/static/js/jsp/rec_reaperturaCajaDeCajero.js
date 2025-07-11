function inicializar_rec_reaperturaCajaDiariaPorCajero(isCajaCerrada){
    crearComponentesRCDCAJERO_Rec(isCajaCerrada);
    asignarEventosRCDCAJERO_Rec();    
}

function crearComponentesRCDCAJERO_Rec(isCajaCerrada){
    $("#btnReaperturarCajaRCDCAJERO_Rec").button();
    $("#btnCancelarRCDCAJERO_Rec").button();
    $("#btnRecargarRCDCAJERO_Rec").button();
    $("#btnDetColRCDCAJERO_Rec").button();
    $("#btnDetNotaRCDCAJERO_Rec").button();
    $("#btnDetPenRCDCAJERO_Rec").button();    
    $("#btnDetRecSanRCDCAJERO_Rec").button();    
    $("#btnDetNotCobRCDCAJERO_Rec").button();    
    $("#btnDetComprobElectrRCDCAJERO_Rec").button();    
    
    estilizaBoton("#btnReaperturarCajaRCDCAJERO_Rec",BTN.GENERAR );
    estilizaBoton("#btnCancelarRCDCAJERO_Rec",BTN.CANCELAR );
    estilizaBoton("#btnDetColRCDCAJERO_Rec",BTN.DESCARGAR_ARCHIVO );
    estilizaBoton("#btnDetNotaRCDCAJERO_Rec",BTN.DESCARGAR_ARCHIVO );
    estilizaBoton("#btnDetPenRCDCAJERO_Rec",BTN.DESCARGAR_ARCHIVO );
    estilizaBoton("#btnDetRecSanRCDCAJERO_Rec",BTN.DESCARGAR_ARCHIVO );
    estilizaBoton("#btnDetNotCobRCDCAJERO_Rec",BTN.DESCARGAR_ARCHIVO );
    estilizaBoton("#btnDetComprobElectrRCDCAJERO_Rec",BTN.DESCARGAR_ARCHIVO );
    adcoui("#btnDetColRCDCAJERO_Rec",false);
    adcoui("#btnDetNotaRCDCAJERO_Rec",false);
    adcoui("#btnDetPenRCDCAJERO_Rec",false);
    adcoui("#btnDetRecSanRCDCAJERO_Rec",false);
    adcoui("#btnDetNotCobRCDCAJERO_Rec",false);
    adcoui("#btnDetComprobElectrRCDCAJERO_Rec",false);
        
    if(isCajaCerrada===false){
        adcoui("#btnDetColRCDCAJERO_Rec",true);
        adcoui("#btnDetNotaRCDCAJERO_Rec",true);
        adcoui("#btnDetPenRCDCAJERO_Rec",true);
        adcoui("#btnDetRecSanRCDCAJERO_Rec",true);
        adcoui("#btnDetNotCobRCDCAJERO_Rec",true);
        adcoui("#btnDetComprobElectrRCDCAJERO_Rec",true);
    }
    
    crearDialogMensajeConfirmacion("#dialog-reaperturarCajaDiariaRCDCAJERO_Rec_Rec", null,function(){
        registrarReaperturaCajaRCDCAJERO_Rec();
        
        $("#dialog-reaperturarCajaDiariaRCDCAJERO_Rec_Rec").dialog("close");
    },null,"&#191;DESEA REALIZAR LA REAPERTURA DE CAJA?");
    
    crearDialogMensajeConfirmacion("#dialog-cerrarVentanaRCDCAJERO_Rec", null,function(){
        cerrarPestania();
        $("#dialog-cerrarVentanaRCDCAJERO_Rec").dialog("close");
    },null,"&#191; DESEA SALIR DE LA REAPERTURA DE CAJA?");
}

function cerrarPestaniasPagosRCDCAJERO_Rec(){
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

function registrarReaperturaCajaRCDCAJERO_Rec(){
    var exito = false;
    ajaxGeneral("reaperturandoCajaARecaudador.htm", {}, function(){
        adcoui("#btnReaperturarCajaRCDCAJERO_Rec", false); 
        setMensaje("#mensajeRCDCAJERO_Rec", "REAPERTURANDO CAJA...", 1);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            exito = true;
            cerrarPestaniasPagosRCDCAJERO_Rec();
            adcoui("#btnDetColRCDCAJERO_Rec",false);
            adcoui("#btnDetNotaRCDCAJERO_Rec",false);
            adcoui("#btnDetPenRCDCAJERO_Rec",false);
            adcoui("#btnDetRecSanRCDCAJERO_Rec",false);
            adcoui("#btnDetNotCobRCDCAJERO_Rec",false);
            adcoui("#btnDetComprobElectrRCDCAJERO_Rec",false);
            setMensaje("#mensajeRCDCAJERO_Rec", mensaje, 2);            
        }, function(mensaje){
            setMensaje("#mensajeRCDCAJERO_Rec", mensaje, 3);
        }, function(mensaje){
            setMensaje("#mensajeRCDCAJERO_Rec", mensaje, 4);
        });         
    }, function(a,b,errorThrow){
        setMensaje("#mensajeRCDCAJERO_Rec", errorThrow, 4);
    }, function(){     
        adcoui("#btnReaperturarCajaRCDCAJERO_Rec", !exito); 
    });   
}

function asignarEventosRCDCAJERO_Rec(){
    var fecha = $("#txtHFechaRCDCAJERO_Rec").val();
    $("#btnReaperturarCajaRCDCAJERO_Rec").click(function(){
        $("#dialog-reaperturarCajaDiariaRCDCAJERO_Rec_Rec").dialog('open');
    });
    $("#btnCancelarRCDCAJERO_Rec").click(function(){
        $("#dialog-cerrarVentanaRCDCAJERO_Rec").dialog('open');
    });
    $("#btnDetColRCDCAJERO_Rec").click(function(){
        var idTipoRep = 2;
        $.download('GenerarRepRepCierreCaja.htm','filename=reporte&format=pdf&fecha='+fecha+'&idTipoRep=' + idTipoRep,"btnDetColRCDCAJERO_Rec","mensajeRCDCAJERO_Rec", "GENERANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");   
    });
    $("#btnDetNotaRCDCAJERO_Rec").click(function(){
        var idTipoRep = 3;
        $.download('GenerarRepRepCierreCaja.htm','filename=reporte&format=pdf&fecha='+fecha+'&idTipoRep=' + idTipoRep,"btnDetNotaRCDCAJERO_Rec","mensajeRCDCAJERO_Rec", "GENERANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");   
    });
    $("#btnDetRecSanRCDCAJERO_Rec").click(function(){
        var idTipoRep = 1;
        var saneados = true;
        $.download('GenerarRepRepCierreCaja.htm','filename=reporte&format=pdf&fecha='+fecha+'&idTipoRep=' + idTipoRep+'&saneados='+saneados ,"btnDetRecSanRCDCAJERO_Rec","mensajeRCDCAJERO_Rec", "GENERANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");   
    });
    $("#btnDetPenRCDCAJERO_Rec").click(function(){
        var idTipoRep = 1;
        $.download('GenerarRepRepCierreCaja.htm','filename=reporte&format=pdf&fecha='+fecha+'&idTipoRep=' + idTipoRep,"btnDetPenRCDCAJERO_Rec","mensajeRCDCAJERO_Rec", "GENERANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");   
    });
    $("#btnDetNotCobRCDCAJERO_Rec").click(function(){
        var idTipoRep = TIPO_DOCUMENTO_PAGO.NOTA_COBRANZA;
        $.download('GenerarRepRepCierreCaja.htm','filename=reporte&format=pdf&fecha='+fecha+'&idTipoRep=' + idTipoRep,"btnDetNotCobRCDCAJERO_Rec","mensajeRCDCAJERO_Rec", "GENERANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");   
    });
    $("#btnDetComprobElectrRCDCAJERO_Rec").click(function(){
        var idTipoRep = TIPO_DOCUMENTO_PAGO.COMPROBANTE_ELECTRONICO;
        $.download('GenerarRepRepCierreCaja.htm','filename=reporte&format=pdf&fecha='+fecha+'&idTipoRep=' + idTipoRep,"btnDetComprobElectrRCDCAJERO_Rec","mensajeRCDCAJERO_Rec", "GENERANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");   
    });
}

