/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_mac_finalizarProcesoReclamo(){
    crearComponentesFPR_Mac();
    asignarEventosFPR_Mac();    
    iniciarFPR_Mac();
}

function crearComponentesFPR_Mac(){
    $("#btnBuscarFPR_Mac").button();
    estilizaBoton("#btnBuscarFPR_Mac", BTN.BUSCAR); 
    $("#btnFinalizarFPR_Mac").button();
    estilizaBoton("#btnFinalizarFPR_Mac", BTN.ACEPTAR);
    $("#btnCerrarFPR_Mac").button();
    estilizaBoton("#btnCerrarFPR_Mac", BTN.CANCELAR);
    $("#btnNuevoFPR_Mac").button();
    estilizaBoton("#btnNuevoFPR_Mac", BTN.NUEVO);
    
    crearDialogMensajeConfirmacion("#dialog-confirmarFPR_Mac",null,
        function(){
            finalizarProcesoReclamoFPR_Mac();
        },
        null ,"&#191; DESEA FINALIZAR PROCESO DE RECLAMO ?" );
        
    crearDialogMensajeConfirmacion("#dialog-cancelarFPR_Mac", null, function(){
        cerrarPestania();
    }, null,"&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A FINALIZAR PROCESO DE RECLAMO ?");    
}

function asignarEventosFPR_Mac(){
    
    $("#btnBuscarFPR_Mac").click(function(){        
        setMensaje("#mensajeFPR_Mac","",0);
        $(".clDatosFPR_Mac").html("");
        if($("#txtNumReclamoFPR_Mac").val().length === 0){
            setMensaje("#mensajeFPR_Mac","INGRESE N\xDAMERO DE RECLAMO",3);
            $("#txtNumReclamoFPR_Mac").focus();
            return;
        }else{
            buscarReclamoFPR_Mac();            
        }      
    });
    $("#btnFinalizarFPR_Mac").click(function(){
        evaluarCamposFPR_Mac();
    });
    
    $("#btnCerrarFPR_Mac").click(function(){
        $("#dialog-cancelarFPR_Mac").dialog("open");
    });
    
    $("#btnNuevoFPR_Mac").click(function(){
        cargaDinamicoComercial($("#txtHFlujoFPR_Mac").val(), 'recargar', '#divPadreFPR_Mac');
    });
    
    saltoSiguiente("#txtNumReclamoFPR_Mac","#btnBuscarFPR_Mac", 'num');       
}

function buscarReclamoFPR_Mac(){
    var exito = false;
    ajaxGeneral("buscarReclamo.htm",{        
        numReclamo: $("#txtNumReclamoFPR_Mac").val()
    },function(){
        limpiarDatosFPR_Mac();
        setMensaje("#mensajeFPR_Mac","BUSCANDO RECLAMO...",1);        
        adcoui("#btnBuscarFPR_Mac", false);
        adcoui("#btnFinalizarFPR_Mac", false);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajeFPR_Mac").html(mensaje);
            var objetoReclamo = JSON.parse(datare);            
            llenarDatosFPR_Mac(objetoReclamo);            
            exito = true;
        },function(mensaje){
            $("#mensajeFPR_Mac").html(mensaje);
        },function(mensaje){
            $("#mensajeFPR_Mac").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeFPR_Mac").html(mensaje);
    },function(){
        adcoui("#btnBuscarFPR_Mac", true);        
        $("#txtNumReclamoFPR_Mac").focus();
    });
}

function limpiarDatosFPR_Mac(){
}

function iniciarFPR_Mac(){
    $("#txtNumReclamoFPR_Mac").focus();
    adcoui("#btnFinalizarFPR_Mac", false);    
}

function llenarDatosFPR_Mac(objetoReclamo){
    
    $("#lblNumReclamoFPR_Mac").html(objetoReclamo.num_reclamo);    
    $("#lblEstadoReclamoFPR_Mac").html(objetoReclamo.estado_reclamo);       
    $("#lblFechaReclamoFPR_Mac").html(objetoReclamo.fecha_reclamo);
    
    $("#lblNumNegociacionReclamoFPR_Mac").html(objetoReclamo.num_negociacion_reclamo);
    $("#lblNumResolucionReclamoFPR_Mac").html(objetoReclamo.num_resolucion_reclamo);
    $("#lblFechaNegociacionReclamoFPR_Mac").html(objetoReclamo.fecha_negociacion_reclamo);
    
    $("#lblResultadoNegociacionReclamoFPR_Mac").html(objetoReclamo.resultado_negociacion_reclamo);
    $("#lblNotificadoResolucionNegociacionReclamoFPR_Mac").html(objetoReclamo.notificado_resolucion_reclamo);
    $("#lblFechaNotificacionResolucionNegociacionReclamoFPR_Mac").html(objetoReclamo.fecha_notificacion_resolucion_reclamo);
    
    $("#lblNumReconsideracionFPR_Mac").html(objetoReclamo.num_reconsideracion);
    $("#lblEstadoReconsideracionFPR_Mac").html(objetoReclamo.estado_reconsideracion);
    $("#lblFechaReconsideracionFPR_Mac").html(objetoReclamo.fecha_recurso_reconsideracion);
    
    $("#lblNumNegociacionReconsideracionFPR_Mac").html(objetoReclamo.num_negociacion_reconsideracion);
    $("#lblNumResolucionReconsideracionFPR_Mac").html(objetoReclamo.num_resolucion_reconsideracion);
    $("#lblFechaNegociacionReconsideracionFPR_Mac").html(objetoReclamo.fecha_negociacion_reconsideracion);
    
    $("#lblResultadoNegociacionReconsideracionFPR_Mac").html(objetoReclamo.resultado_negociacion_reconsideracion);
    $("#lblNotificadoResolucionNegociacionReconsideracionFPR_Mac").html(objetoReclamo.notificado_resolucion_reconsideracion);
    $("#lblFechaNotificacionResolucionNegociacionReconsideracionFPR_Mac").html(objetoReclamo.fecha_notificacion_resolucion_reconsideracion);
    
    $("#lblNumApelacionFPR_Mac").html(objetoReclamo.num_apelacion);
    $("#lblEstadoApelacionFPR_Mac").html(objetoReclamo.estado_apelacion);
    $("#lblFechaApelacionFPR_Mac").html(objetoReclamo.fecha_recurso_apelacion);
    
    $("#lblTipoReclamoFPR_Mac").html(objetoReclamo.id_corr_tipo_reclamo_problema +" - "+ objetoReclamo.descripcion_tipo_reclamo_problema);
    $("#lblNumInscripcionFPR_Mac").html(objetoReclamo.num_inscripcion);
    
    $("#lblSolicitanteFPR_Mac").html(objetoReclamo.descripcion_tipo_documento_solicitante + " - " + objetoReclamo.numero_documento_solicitante + " - " + objetoReclamo.nombre_solicitante);    
    $("#lblAreaActualFPR_Mac").html(objetoReclamo.area_actual_reclamo);    
    
    $("#lblProvinciaFPR_Mac").html(objetoReclamo.provincia);
    $("#lblDistritoFPR_Mac").html(objetoReclamo.distrito);
    $("#lblDiasTranscurridosNotificacionUltimaResolucionFPR_Mac").html(objetoReclamo.dias_transcurridos_notificacion_ultima_resolucion);
    
    $("#lblCantidadRecibosReclamadosFPR_Mac").html(objetoReclamo.cantidad_recibos_reclamados);
    $("#lblMontoRecibosReclamadosFPR_Mac").html(objetoReclamo.monto_recibos_reclamados);
    $("#lblCantidadRecibosEnOtroReclamoFPR_Mac").html(objetoReclamo.cantidad_recibos_en_otros_reclamos);
    
    $("#lblRecibosFPR_Mac").html(objetoReclamo.meses_recibos);
    $("#lblFechaReclamoFinalizadoFPR_Mac").html(objetoReclamo.fecha_reclamo_finalizado);
    
    $("#txtHNumReclamoFPR_Mac").val(objetoReclamo.num_reclamo);
    $("#txtHFlagReclamoParaFinalizarFPR_Mac").val(objetoReclamo.flag_reclamo_para_finalizar);
    $("#txtHDiasTranscurridosNotificacionUltimaResolucionFPR_Mac").val(objetoReclamo.dias_transcurridos_notificacion_ultima_resolucion);
    
    //LOGICA FINALIZACION
    console.log("objetoReclamo.flag_reclamo_finalizado: " +  objetoReclamo.flag_reclamo_finalizado);
    console.log("objetoReclamo.flag_reclamo_para_finalizar: " + objetoReclamo.flag_reclamo_para_finalizar);
    if(objetoReclamo.flag_reclamo_finalizado === true){
        console.log("1");
        $("#btnFinalizarFPR_Mac").button("option", "disabled", true);
        setMensaje("#mensajeFPR_Mac", "SE ENCONTR\xd3 RECLAMO " + objetoReclamo.num_reclamo + " PERO SE FINALIZ\xd3 SU PROCESO EL D\xcdA " + objetoReclamo.fecha_reclamo_finalizado, 3);
    }
    else {
        if(objetoReclamo.flag_reclamo_para_finalizar === true){
            setMensaje("#mensajeFPR_Mac", "HAN TRANSCURRIDO " + objetoReclamo.dias_transcurridos_notificacion_ultima_resolucion + " D\xcdAS DESDE LA NOTIFICACI\xd3N DE LA \xdaLTIMA RESOLUCI\xd3N. PLAZO (15 D\xcdAS) VENCIDO. RECLAMO PUEDE FINALIZARSE." , 2);
            $("#btnFinalizarFPR_Mac").button("option", "disabled", false);
        }else{
            setMensaje("#mensajeFPR_Mac", "SE ENCONTR\xd3 RECLAMO " + objetoReclamo.num_reclamo + " PERO NO CUMPLE CONDICIONES PARA QUE EL PROCESO SEA FINALIZADO ", 3);
            $("#btnFinalizarFPR_Mac").button("option", "disabled", true);
        }
    }
}

function evaluarCamposFPR_Mac(){
//  var campos = [{id: "#txtObservacionFPR_Mac", descripcion: "OBSERVACI&Oacute;N"}];
    var mensaje = evaluarCamposVacios([]);
    if ($.trim(mensaje).length !== 0) {
        $("#mensajeFPR_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        if($("#txtHFlagReclamoParaFinalizarFPR_Mac").val() === "true") $("#dialog-confirmarFPR_Mac").dialog("open");
        else $("#mensajeFPR_Mac").html("<span class='lbFracaso'>RECLAMO NO CUMPLE CONDICIONES PARA SER FINALIZADO.</span>");                            
    }    
}

function finalizarProcesoReclamoFPR_Mac(){    
    var exito = false;
    ajaxGeneral("finalizarProcesoReclamo.htm",{        
        numReclamo: $("#txtHNumReclamoFPR_Mac").val(),
        diasTrancurridosDesdeUltimaNotificacionResolucion : $("#txtHDiasTranscurridosNotificacionUltimaResolucionFPR_Mac").val()
    },function(){
        setMensaje("#mensajeFPR_Mac","FINALIZANDO PROCESO DE RECLAMO...",1);        
        adcoui("#btnBuscarFPR_Mac", false);
        adcoui("#btnFinalizarFPR_Mac", false);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajeFPR_Mac").html(mensaje);            
            exito = true;
        },function(mensaje){
            $("#mensajeFPR_Mac").html(mensaje);
        },function(mensaje){
            $("#mensajeFPR_Mac").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeFPR_Mac").html(mensaje);
    },function(){                
        $("#txtNumReclamoFPR_Mac").focus();
        adcoui("#btnBuscarFPR_Mac", true);
        adcoui("#btnFinalizarFPR_Mac", !exito);
    });
}
