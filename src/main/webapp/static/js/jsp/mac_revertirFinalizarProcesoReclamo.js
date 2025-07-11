/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_mac_revertirFinalizarProcesoReclamo(){
    crearComponentesRFPR_Mac();
    asignarEventosRFPR_Mac();    
    iniciarRFPR_Mac();
}

function crearComponentesRFPR_Mac(){
    $("#btnBuscarRFPR_Mac").button();
    estilizaBoton("#btnBuscarRFPR_Mac", BTN.BUSCAR);
    $("#btnRevertirFinalizarRFPR_Mac").button();
    estilizaBoton("#btnRevertirFinalizarRFPR_Mac", BTN.ACEPTAR);
    $("#btnCerrarRFPR_Mac").button();
    estilizaBoton("#btnCerrarRFPR_Mac", BTN.CANCELAR);
    $("#btnNuevoRFPR_Mac").button();
    estilizaBoton("#btnNuevoRFPR_Mac", BTN.NUEVO);
    
    crearDialogMensajeConfirmacion("#dialog-confirmarRFPR_Mac",null,
        function(){
            confirmarParametrosRFPR_Mac();
        },
        null ,"&#191; DESEA REVERTIR LA FINALIZACI\xD3N DEL PROCESO DE RECLAMO ?" );
        
    crearDialogMensajeConfirmacion("#dialog-cancelarRFPR_Mac", null, function(){
        cerrarPestania();
    }, null,"&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A DE REVERSI\xD3N DE FINALIZACI\xD3N DEL PROCESO DE RECLAMO ?");    
}

function asignarEventosRFPR_Mac(){
    
    $("#btnBuscarRFPR_Mac").click(function(){        
        setMensaje("#mensajeRFPR_Mac","","");
        if($("#txtNumReclamoRFPR_Mac").val().length==0){
            setMensaje("#mensajeRFPR_Mac","INGRESE N\xDAMERO DE RECLAMO",3);
            $("#txtNumReclamoRFPR_Mac").focus();
            return;
        }else{
            buscarReclamoRFPR_Mac();            
        }      
    });
    $("#btnRevertirFinalizarRFPR_Mac").click(function(){
        evaluarConfirmacionParametrosRFPR_Mac();
    });
    
    $("#btnCerrarRFPR_Mac").click(function(){
        $("#dialog-cancelarRFPR_Mac").dialog("open");
    });
    
    $("#btnNuevoRFPR_Mac").click(function(){
        cargaDinamicoComercial($("#txtHFlujoRFPR_Mac").val(), 'recargar', '#divPadreRFPR_Mac');
    });
    
    saltoSiguiente("#txtNumReclamoRFPR_Mac","#btnBuscarRFPR_Mac", 'num');       
}

function buscarReclamoRFPR_Mac(){
    var exito = false;
    ajaxGeneral("buscarReclamoParaRevertirFinalizacion.htm",{        
        numReclamo: $("#txtNumReclamoRFPR_Mac").val()
    },function(){
        limpiarDatosRFPR_Mac();
        setMensaje("#mensajeRFPR_Mac","BUSCANDO RECLAMO...",1);        
        adcoui("#btnBuscarRFPR_Mac", false);
        adcoui("#btnRevertirFinalizarRFPR_Mac", false);
        $("#txtHNumReclamoRFPR_Mac").val("");
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajeRFPR_Mac").html(mensaje);
            var objetoReclamo = JSON.parse(datare);            
            llenarDatosRFPR_Mac(objetoReclamo);
            exito = true;
        },function(mensaje){
            $("#mensajeRFPR_Mac").html(mensaje);
        },function(mensaje){
            $("#mensajeRFPR_Mac").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeRFPR_Mac").html(mensaje);
    },function(){
        adcoui("#btnBuscarRFPR_Mac", true);        
        adcoui("#btnRevertirFinalizarRFPR_Mac", exito);        
        $("#txtNumReclamoRFPR_Mac").focus();
    });
}

function limpiarDatosRFPR_Mac(){
}

function iniciarRFPR_Mac(){
    $("#txtNumReclamoRFPR_Mac").focus();
    adcoui("#btnRevertirFinalizarRFPR_Mac", false);    
}

function llenarDatosRFPR_Mac(objetoReclamo){
    $("#txtHNumReclamoRFPR_Mac").val(objetoReclamo.num_reclamo);
    $("#lblNumReclamoRFPR_Mac").html(objetoReclamo.num_reclamo);       
    $("#lblEstadoReclamoRFPR_Mac").html(objetoReclamo.estado_reclamo);       
    $("#lblFechaReclamoRFPR_Mac").html(objetoReclamo.fecha_reclamo);
    
    $("#lblNumNegociacionReclamoRFPR_Mac").html(objetoReclamo.num_negociacion_reclamo);
    $("#lblNumResolucionReclamoRFPR_Mac").html(objetoReclamo.num_resolucion_reclamo);
    $("#lblFechaNegociacionReclamoRFPR_Mac").html(objetoReclamo.fecha_negociacion_reclamo);
    
    $("#lblResultadoNegociacionReclamoRFPR_Mac").html(objetoReclamo.resultado_negociacion_reclamo);
    $("#lblNotificadoResolucionNegociacionReclamoRFPR_Mac").html(objetoReclamo.notificado_resolucion_reclamo);
    $("#lblFechaNotificacionResolucionNegociacionReclamoRFPR_Mac").html(objetoReclamo.fecha_notificacion_resolucion_reclamo);
    
    $("#lblNumReconsideracionRFPR_Mac").html(objetoReclamo.num_reconsideracion);
    $("#lblEstadoReconsideracionRFPR_Mac").html(objetoReclamo.estado_reconsideracion);
    $("#lblFechaReconsideracionRFPR_Mac").html(objetoReclamo.fecha_recurso_reconsideracion);
    
    $("#lblNumNegociacionReconsideracionRFPR_Mac").html(objetoReclamo.num_negociacion_reconsideracion);
    $("#lblNumResolucionReconsideracionRFPR_Mac").html(objetoReclamo.num_resolucion_reconsideracion);
    $("#lblFechaNegociacionReconsideracionRFPR_Mac").html(objetoReclamo.fecha_negociacion_reconsideracion);
    
    $("#lblResultadoNegociacionReconsideracionRFPR_Mac").html(objetoReclamo.resultado_negociacion_reconsideracion);
    $("#lblNotificadoResolucionNegociacionReconsideracionRFPR_Mac").html(objetoReclamo.notificado_resolucion_reconsideracion);
    $("#lblFechaNotificacionResolucionNegociacionReconsideracionRFPR_Mac").html(objetoReclamo.fecha_notificacion_resolucion_reconsideracion);
    
    $("#lblTipoReclamoRFPR_Mac").html(objetoReclamo.id_corr_tipo_reclamo_problema +" - "+ objetoReclamo.descripcion_tipo_reclamo_problema);
    $("#lblNumInscripcionRFPR_Mac").html(objetoReclamo.num_inscripcion);
    
    $("#lblSolicitanteRFPR_Mac").html(objetoReclamo.descripcion_tipo_documento_solicitante + " - " + objetoReclamo.numero_documento_solicitante + " - " + objetoReclamo.nombre_solicitante);    
    $("#lblAreaActualRFPR_Mac").html(objetoReclamo.area_actual_reclamo);
    
    $("#lblProvinciaRFPR_Mac").html(objetoReclamo.provincia);
    $("#lblDistritoRFPR_Mac").html(objetoReclamo.distrito);
    $("#lblTiempoTranscurridoRFPR_Mac").html(objetoReclamo.dias_transcurridos_notificacion_ultima_resolucion);
    
    $("#lblRecibosRFPR_Mac").html(objetoReclamo.meses_recibos);
    
    $("#lblTipoFinalizacionRFPR_Mac").html(objetoReclamo.id_tipo_finalizacion_reclamo_t + " - " + objetoReclamo.descripcion_tipo_finalizacion_reclamo_t);
}

function evaluarConfirmacionParametrosRFPR_Mac(){
    var mensaje = evaluarCamposVacios([]);
    if ($.trim(mensaje).length !== 0) {
        $("#mensajeRFPR_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        $("#dialog-confirmarRFPR_Mac").dialog("open");
    }
}

function confirmarParametrosRFPR_Mac(){    
    var exito = false;
    ajaxGeneral("revertirFinalizacionProcesoReclamo.htm",{        
        numReclamo: $("#txtHNumReclamoRFPR_Mac").val()        
    },function(){
        setMensaje("#mensajeRFPR_Mac","REVIRTIENDO FINALIZACI\xD3N DEL PROCESO DE RECLAMO...",1);        
        adcoui("#btnBuscarRFPR_Mac", false);
        adcoui("#btnRevertirFinalizarRFPR_Mac", false);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajeRFPR_Mac").html(mensaje);            
            exito = true;
        },function(mensaje){
            $("#mensajeRFPR_Mac").html(mensaje);
        },function(mensaje){
            $("#mensajeRFPR_Mac").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeRFPR_Mac").html(mensaje);
    },function(){                
        $("#txtNumReclamoRFPR_Mac").focus();
        adcoui("#btnBuscarRFPR_Mac", true);
        adcoui("#btnRevertirFinalizarRFPR_Mac", !exito);
    });
}
