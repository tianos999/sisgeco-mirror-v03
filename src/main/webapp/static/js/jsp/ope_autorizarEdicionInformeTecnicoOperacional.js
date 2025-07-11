/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_ope_autorizarEdicionInformeTecnicoOperacional(){
    crearComponentesAIO_Ope();
    asignarEventosAIO_Ope();    
    iniciarAIO_Ope();
}

function crearComponentesAIO_Ope(){
    $("#btnBuscarAIO_Ope").button();
    estilizaBoton("#btnBuscarAIO_Ope", BTN.BUSCAR);
    $("#btnAutorizarAIO_Ope").button();
    estilizaBoton("#btnAutorizarAIO_Ope", BTN.ACEPTAR);
    $("#btnCerrarAIO_Ope").button();
    estilizaBoton("#btnCerrarAIO_Ope", BTN.CANCELAR);
    $("#btnNuevoAIO_Ope").button();
    estilizaBoton("#btnNuevoAIO_Ope", BTN.NUEVO);
    crearDialogMensajeConfirmacion("#dialog-confirmarAIO_Ope",null,
        function(){
            confirmarParametrosAIO_Ope();
        },
        null ,"&#191; DESEA AUTORIZAR LA EDICI\xD3N DE LA NEGOCIACI\xD3N ?" );
        
    crearDialogMensajeConfirmacion("#dialog-cancelarAIO_Ope", null, function(){
        cerrarPestania();
    }, null,"&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A AUTORIZAR EDICI\xD3N DE NEGOCIACI\xD3N ?");    
}

function asignarEventosAIO_Ope(){
    
    $("#btnBuscarAIO_Ope").click(function(){        
        setMensaje("#mensajeAIO_Ope","","");
        if($("#txtNumInformeTecAIO_Ope").val().length==0){
            setMensaje("#mensajeAIO_Ope","INGRESE N\xDAMERO DE DOCUMENTO",3);
            $("#txtNumInformeTecAIO_Ope").focus();
            return;
        }else{
            buscarInformeTecOpeAIO_Ope();            
        }      
    });
    $("#btnAutorizarAIO_Ope").click(function(){
        evaluarConfirmacionParametrosAIO_Ope();
    });
    
    $("#btnCerrarAIO_Ope").click(function(){
        $("#dialog-cancelarAIO_Ope").dialog("open");
    });
    
    $("#btnNuevoAIO_Ope").click(function(){
        cargaDinamicoComercial($("#txtHFlujoAIO_Ope").val(), 'recargar', '#divPadreAIO_Ope');
    });
    
    saltoSiguiente("#txtNumInformeTecAIO_Ope","#btnBuscarAIO_Ope", 'num');
    
    buscaEscogeSuministro({
        input:"#txtNumInformeTecAIO_Ope",
        btn:"#btnBuscarAIO_Ope"
    });
    
    checkChangeAutoIncluyentes("#chkReciboAIO_Ope","#chkActaAIO_Ope",false);
    checkChangeAutoIncluyentes("#chkReciboAIO_Ope","#chkResolucionAIO_Ope",false,true); // SIEMPRE DEBE EDITARSE RECIBO CON ACTA Y RESOLUCION
    if($("#chkActaAIO_Ope").click(function(){ //No debe seleccionarse solo check recibos
        if(!$("#chkActaAIO_Ope").is(":checked")) $("#chkReciboAIO_Ope").attr("checked",false);
    }));    
    
}

function buscarInformeTecOpeAIO_Ope(){
    var exito = false;
    ajaxGeneral("buscarInformeTecnicoOperacional.htm",{
        idCorrInformeTec: $("#txtNumInformeTecAIO_Ope").val()
    },function(){
        limpiarDatosAIO_Ope();
        setMensaje("#mensajeAIO_Ope","BUSCANDO INFORME TÉCNICO OPERACIONAL...",1);        
        adcoui("#btnBuscarAIO_Ope", false);
        adcoui("#btnAutorizarAIO_Ope", false);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajeAIO_Ope").html(mensaje);
            var objetoInforme = JSON.parse(datare); 
            if(objetoInforme==null){
                setMensaje("#mensajeAIO_Ope","NO SE ENCONTRO INFORME TÉCNICO OPERACIONAL...",1);  
            }
            llenarDatosAIO_Ope(objetoInforme);
            exito = true;
        },function(mensaje){
            $("#mensajeAIO_Ope").html(mensaje);
        },function(mensaje){
            $("#mensajeAIO_Ope").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeAIO_Ope").html(mensaje);
    },function(){
        adcoui("#btnBuscarAIO_Ope", true);        
        adcoui("#btnAutorizarAIO_Ope", exito);        
        $("#txtNumInformeTecAIO_Ope").focus();
    });
}

function limpiarDatosAIO_Ope(){
    mdch("#chkResolucionAIO_Ope", false);
    mdch("#chkActaAIO_Ope", false);
    mdch("#chkReciboAIO_Ope", false);
    $("#txtObservacionAIO_Ope").val("");
}

function iniciarAIO_Ope(){
    $("#txtNumInformeTecAIO_Ope").focus();
    adcoui("#btnAutorizarAIO_Ope", false);

}

function llenarDatosAIO_Ope(objetoInforme){    
    $("#lblNumInformeAIO_Ope").html($("#txtNumInformeTecAIO_Ope").val());       
    $("#lblFechaInformeAIO_Ope").html(objetoInforme.fechaInforme);          
    $("#lblNumReclamoAIO_Ope").html(objetoInforme.idCorrReclamo);
    $("#lblFlagVpaZonaAIO_Ope").html(objetoInforme.flagVpaZona?"SI":"NO");
    $("#lblFlagVpaOperativoAIO_Ope").html(objetoInforme.flagVpaOperativo?"SI":"NO");
    $("#lblFlagVpaPlanoCurvoAIO_Ope").html(objetoInforme.flagVpaPlanoCurvo?"SI":"NO");
    $("#lblFlagReporteInterrupcionesAIO_Ope").html(objetoInforme.flagReporteInterrupciones?"SI":"NO");
    $("#lblFlagInterrupcionAbastecimientoAIO_Ope").html(objetoInforme.flagInterrupcionAbastecimiento?"SI":"NO");
    $("#lblReportePresionAIO_Ope").html(objetoInforme.reportePresion);
    $("#lblConclusionesAbastecimientoAIO_Ope").html(objetoInforme.conclusiones);
    $("#lblObservacionesAIO_Ope").html(objetoInforme.observaciones);
    $("#lblIdUsuarioRegistroAIO_Ope").html(objetoInforme.idUsuarioRegistro);
    $("#lblNombreUsuarioRegistroAIO_Ope").html(objetoInforme.nombreUsuario);
}

function evaluarConfirmacionParametrosAIO_Ope(){
    var campos = [
        {
            id: "#txtObservacionAIO_Ope",
            descripcion: "OBSERVACI&Oacute;N"
        }
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeAIO_Ope").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        $("#dialog-confirmarAIO_Ope").dialog("open");
    }
}

function confirmarParametrosAIO_Ope(){    
    var exito = false;
    ajaxGeneral("autorizarEdicionInformeTecnicoOperacional.htm",{        
        id_corr_informe_tec: $("#txtNumInformeTecAIO_Ope").val(),
        idCorrReclamo:$("#lblNumReclamoAIO_Ope").text(),
        flagInterrupcionAbastecimiento:($("#lblFlagInterrupcionAbastecimientoAIO_Ope").text()==="SI"?true:false),
        flagReporteInterrupciones:($("#lblFlagVpaZonaAIO_Ope").text()==="SI"?true:false),
        flagVpaZona:($("#lblFlagVpaZonaAIO_Ope").text()==="SI"?true:false),
        flagVpaOperativo:($("#lblFlagVpaOperativoAIO_Ope").text()==="SI"?true:false),
        flagVpaPlanoCurvo:($("#lblFlagVpaPlanoCurvoAIO_Ope").text()==="SI"?true:false),
        reportePresion:$("#lblReportePresionAIO_Ope").text(),
        conclusiones:$("#lblConclusionesAbastecimientoAIO_Ope").text(),
        observaciones:$("#lblObservacionesAIO_Ope").text(),
        fechaInforme:$("#lblFechaInformeAIO_Ope").text(),
        idUsuarioEdicion:$("#lblIdUsuarioRegistroAIO_Ope").text(),
        nombreUsuarioEdicion:$("#lblNombreUsuarioRegistroAIO_Ope").text(),
        observacionAutorizacion: $("#txtObservacionAIO_Ope").val()
    },function(){
        setMensaje("#mensajeAIO_Ope","AUTORIZANDO LA EDICI\xD3N...",1);        
        adcoui("#btnBuscarAIO_Ope", false);
        adcoui("#btnAutorizarAIO_Ope", false);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajeAIO_Ope").html(mensaje);            
            exito = true;
        },function(mensaje){
            $("#mensajeAIO_Ope").html(mensaje);
        },function(mensaje){
            $("#mensajeAIO_Ope").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeAIO_Ope").html(mensaje);
    },function(){                
        $("#txtNumInformeTecAIO_Ope").focus();
        adcoui("#btnBuscarAIO_Ope", true);
        adcoui("#btnAutorizarAIO_Ope", !exito);
    });
}
