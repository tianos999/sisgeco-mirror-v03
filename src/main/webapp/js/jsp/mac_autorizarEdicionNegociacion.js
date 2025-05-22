/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_mac_autorizarEdicionNegociacion(){
    crearComponentesAEN_Mac();
    asignarEventosAEN_Mac();    
    iniciarAEN_Mac();
}

function crearComponentesAEN_Mac(){
    $("#btnBuscarAEN_Mac").button();
    estilizaBoton("#btnBuscarAEN_Mac", BTN.BUSCAR);
    $("#btnAutorizarAEN_Mac").button();
    estilizaBoton("#btnAutorizarAEN_Mac", BTN.ACEPTAR);
    $("#btnCerrarAEN_Mac").button();
    estilizaBoton("#btnCerrarAEN_Mac", BTN.CANCELAR);
    $("#btnNuevoAEN_Mac").button();
    estilizaBoton("#btnNuevoAEN_Mac", BTN.NUEVO);
    
    crearDialogMensajeConfirmacion("#dialog-confirmarAEN_Mac",null,
        function(){
            confirmarParametrosAEN_Mac();
        },
        null ,"&#191; DESEA AUTORIZAR LA EDICI\xD3N DE LA NEGOCIACI\xD3N ?" );
        
    crearDialogMensajeConfirmacion("#dialog-cancelarAEN_Mac", null, function(){
        cerrarPestania();
    }, null,"&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A AUTORIZAR EDICI\xD3N DE NEGOCIACI\xD3N ?");    
}

function asignarEventosAEN_Mac(){
    
    $("#btnBuscarAEN_Mac").click(function(){        
        setMensaje("#mensajeAEN_Mac","","");
        if($("#txtNumDocumentoAEN_Mac").val().length==0){
            setMensaje("#mensajeAEN_Mac","INGRESE N\xDAMERO DE DOCUMENTO",3);
            $("#txtNumDocumentoAEN_Mac").focus();
            return;
        }else{
            buscarNegociacionAEN_Mac();            
        }      
    });
    $("#btnAutorizarAEN_Mac").click(function(){
        evaluarConfirmacionParametrosAEN_Mac();
    });
    
    $("#btnCerrarAEN_Mac").click(function(){
        $("#dialog-cancelarAEN_Mac").dialog("open");
    });
    
    $("#btnNuevoAEN_Mac").click(function(){
        console.log("click nuevo");
        cargaDinamicoComercial($("#txtHFlujoAEN_Mac").val(), 'recargar', '#divPadreAEN_Mac');
    });
    
    saltoSiguiente("#txtNumDocumentoAEN_Mac","#btnBuscarAEN_Mac", 'num');
    
    buscaEscogeSuministro({
        input:"#txtNumDocumentoAEN_Mac",
        btn:"#btnBuscarAEN_Mac"
    });
    
    checkChangeAutoIncluyentes("#chkReciboAEN_Mac","#chkActaAEN_Mac",false);
    checkChangeAutoIncluyentes("#chkReciboAEN_Mac","#chkResolucionAEN_Mac",false,true); // SIEMPRE DEBE EDITARSE RECIBO CON ACTA Y RESOLUCION
    if($("#chkActaAEN_Mac").click(function(){ //No debe seleccionarse solo check recibos
        if(!$("#chkActaAEN_Mac").is(":checked")) $("#chkReciboAEN_Mac").attr("checked",false);
    }));    
    
}

function buscarNegociacionAEN_Mac(){
    var exito = false;
    ajaxGeneral("buscarNegociacion.htm",{
        idTipoDocumento: $("#rdReclamoAEN_Mac").is(":checked")?1:2,
        numDocumento: $("#txtNumDocumentoAEN_Mac").val(),
        caso: 1
    },function(){
        limpiarDatosAEN_Mac();
        setMensaje("#mensajeAEN_Mac","BUSCANDO SUMINISTRO...",1);        
        adcoui("#btnBuscarAEN_Mac", false);
        adcoui("#btnAutorizarAEN_Mac", false);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajeAEN_Mac").html(mensaje);
            var objetoNegociacion = JSON.parse(datare);            
            llenarDatosAEN_Mac(objetoNegociacion);
            exito = true;
        },function(mensaje){
            $("#mensajeAEN_Mac").html(mensaje);
        },function(mensaje){
            $("#mensajeAEN_Mac").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeAEN_Mac").html(mensaje);
    },function(){
        adcoui("#btnBuscarAEN_Mac", true);        
        adcoui("#btnAutorizarAEN_Mac", exito);        
        $("#txtNumDocumentoAEN_Mac").focus();
    });
}

function limpiarDatosAEN_Mac(){
    mdch("#chkResolucionAEN_Mac", false);
    mdch("#chkActaAEN_Mac", false);
    mdch("#chkReciboAEN_Mac", false);
    $("#txtObservacionAEN_Mac").val("");
}

function iniciarAEN_Mac(){
    $("#txtNumDocumentoAEN_Mac").focus();
    adcoui("#btnAutorizarAEN_Mac", false);
    adco("#chkResolucionAEN_Mac", false);
    adco("#chkActaAEN_Mac", false);
    adco("#chkReciboAEN_Mac", false);
        
    $(".clChkResolucionAEN_Mac").attr("hidden", (paramResolucion == 0 ? true : false));
    $(".clChkActaAEN_Mac").attr("hidden", (paramActa == 0 ? true : false));
    $(".clChkRecibosAEN_Mac").attr("hidden", (paramRecibo == 0 ? true : false));    
}

function llenarDatosAEN_Mac(objetoNegociacion){    
    $("#lblNumDocumentoAEN_Mac").html($("#txtNumDocumentoAEN_Mac").val());       
    $("#lblNumInscripcionAEN_Mac").html(objetoNegociacion.toNegociacion.numInscripcion);       
    $("#lblNumNegociacionAEN_Mac").html(objetoNegociacion.toNegociacion.idCorrNegociacion);       
    $("#lblEstadoReclamoAEN_Mac").html(objetoNegociacion.toReclamo.desEstadoReclamoT); 
    $("#lblFechaReclamoAEN_Mac").html(objetoNegociacion.toReclamo.fechaReclamo);    
    $("#lblFechaNegociacionAEN_Mac").html(objetoNegociacion.toNegociacion.fechaNegociacion);
    $("#lblTipoReclamoAEN_Mac").html(objetoNegociacion.toReclamo.idCorrTipoReclamoProblema +" - "+ objetoNegociacion.toReclamo.desCorrTipoReclamoProblema);    
    $("#lblSolicitanteAEN_Mac").html(objetoNegociacion.toReclamo.desTipoDocumentoClienteReclamo + " - " + objetoNegociacion.toReclamo.idClienteReclamo + " - " + objetoNegociacion.toReclamo.nombreClienteReclamo);
    $("#lblNumResolucionAEN_Mac").html(objetoNegociacion.toReclamosResoluciones.idCorrReclamoResolucion === null ? "NO TIENE" : objetoNegociacion.toReclamosResoluciones.idCorrReclamoResolucion);
    $("#lblUltimaAutorizacionAEN_Mac").html(objetoNegociacion.negociacionEdicionAutorizada.fechaAutorizacion);    
    $("#txtHNumNegociacionAEN_Mac").val(objetoNegociacion.toNegociacion.idCorrNegociacion);
    adco("#chkResolucionAEN_Mac", objetoNegociacion.toNegociacion.flagTieneResolucion);
    adco("#chkActaAEN_Mac", true);
    adco("#chkReciboAEN_Mac", objetoNegociacion.toNegociacion.flagFundado);
}

function evaluarConfirmacionParametrosAEN_Mac(){
    var campos = [
        {
            id: "#txtObservacionAEN_Mac",
            descripcion: "OBSERVACI&Oacute;N"
        }
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ((!$("#chkResolucionAEN_Mac").is(":checked") || $("#chkResolucionAEN_Mac").is(":disabled")) && (!$("#chkActaAEN_Mac").is(":checked") || $("#chkActaAEN_Mac").is(":disabled")) && (!$("#chkReciboAEN_Mac").is(":checked") || $("#chkReciboAEN_Mac").is(":disabled"))) {
        setMensaje("#mensajeAEN_Mac", "DEBE SELECCIONAR AL MENOS UN PAR\xC1METRO", 3);

    } else if ($.trim(mensaje).length != 0) {
        $("#mensajeAEN_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        $("#dialog-confirmarAEN_Mac").dialog("open");
    }
}

function confirmarParametrosAEN_Mac(){    
    var exito = false;
    ajaxGeneral("autorizarEdicionNegociacion.htm",{        
        numNegociacion: $("#txtHNumNegociacionAEN_Mac").val(),
        flagEdicionResolucion: ($("#chkResolucionAEN_Mac").is(":disabled")||$("#chkResolucionAEN_Mac").is(":hidden")) ? false : valch("#chkResolucionAEN_Mac"),
        flagEdicionActa: ($("#chkActaAEN_Mac").is(":disabled")||$("#chkActaAEN_Mac").is(":hidden")) ? false : valch("#chkActaAEN_Mac"),
        flagEdicionRecibo: ($("#chkReciboAEN_Mac").is(":disabled")||$("#chkReciboAEN_Mac").is(":hidden")) ? false : valch("#chkReciboAEN_Mac"),
        observacion: esn($("#txtObservacionAEN_Mac").val())
    },function(){
        setMensaje("#mensajeAEN_Mac","AUTORIZANDO LA EDICI\xD3N...",1);        
        adcoui("#btnBuscarAEN_Mac", false);
        adcoui("#btnAutorizarAEN_Mac", false);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajeAEN_Mac").html(mensaje);            
            exito = true;
        },function(mensaje){
            $("#mensajeAEN_Mac").html(mensaje);
        },function(mensaje){
            $("#mensajeAEN_Mac").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeAEN_Mac").html(mensaje);
    },function(){                
        $("#txtNumDocumentoAEN_Mac").focus();
        adcoui("#btnBuscarAEN_Mac", true);
        adcoui("#btnAutorizarAEN_Mac", !exito);
    });
}
