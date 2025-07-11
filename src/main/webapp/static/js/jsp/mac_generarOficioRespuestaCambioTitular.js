/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
function iniciar_mac_generarOficioRespuestaCambioTitular(){
    crearComponentesGORCT_Mac();
    asignarEventosGORCT_Mac();    
    iniciarVistaGORCT_Mac();    
}

function crearComponentesGORCT_Mac(){   
    $("#btnBuscarSolicitudGORCT_Mac").button();
    $("#btnNuevoGORCT_Mac").button();
    $("#btnAceptarGORCT_Mac").button();
    $("#btnSalirGORCT_Mac").button();
    $("#btnAtenderSolicitudGORCT_Mac").button();  
    $("#btnImprimirGORCT_Mac").button();
    
    adcoui("#btnAceptarGORCT_Mac", false);   
    adcoui("#btnImprimirGORCT_Mac", false);   
    adcoui("#btnAtenderSolicitudGORCT_Mac", false);   
    
    $("#btnAtenderSolicitudGORCT_Mac").hide();
    
    buscaEscogeDocumento({
        input:"#txtNumSolicitudGORCT_Mac",
        btn:"#btnBuscarSolicitudGORCT_Mac",
        tipo:TIPO_DOC_BED.SOLICITUD
    });
    
    limitarCajaTexto("#txtObservacionesGORCT_Mac", 200);
    
    estilizaBoton("#btnBuscarSolicitudGORCT_Mac", BTN.BUSCAR);
    estilizaBoton("#btnNuevoGORCT_Mac", BTN.NUEVO);
    estilizaBoton("#btnSalirGORCT_Mac", BTN.CANCELAR);
    estilizaBoton("#btnAceptarGORCT_Mac", BTN.GUARDAR);
    estilizaBoton("#btnAtenderSolicitudGORCT_Mac", BTN.ATENDER_ENVIAR);
    estilizaBoton("#btnImprimirGORCT_Mac",BTN.IMPRIMIR);
    crearDialogMensajeConfirmacion("#dialog-GuardarGORCT_Mac", null,
        function(){
            generarOficioRespuestaCambioTitularGORCT_Mac();
        },
        null,'\u00BFDESEA GENERAR EL OFICIO DE RESPUESTA?');
}

function asignarEventosGORCT_Mac(){
    saltoSiguiente("#txtNumSolicitudGORCT_Mac", "#btnBuscarSolicitudGORCT_Mac", 'num');    
    saltoSiguiente("#txtObservacionesGORCT_Mac", "#btnAceptarGORCT_Mac", 'num_car');    
    
    $("#btnBuscarSolicitudGORCT_Mac").click(function(){        
        if($("#txtNumSolicitudGORCT_Mac").val().length==0 || !isNumeric($("#txtNumSolicitudGORCT_Mac").val())){
            $("#txtNumSolicitudGORCT_Mac").focus();
            setMensaje("#mensajeGORCT_Mac", "SOLO N&Uacute;MEROS EN EL CAMPO N&Uacute;MERO DE INSCRIPCI&Oacute;N", 3);
            return;
        }
        buscarSolicitudGORCT_Mac();
    });
    
    $("#btnNuevoGORCT_Mac").click(function(){        
        cargaDinamicoComercial($("#idFlujoGORCT_Mac").val(), "recargar", "#divpadreGORCT_Mac", {});
    });
    
    $("#btnSalirGORCT_Mac").click(function(){        
        cerrarPestania();
    });
   
    
    $("#btnAceptarGORCT_Mac").click(function(){
        var evaluar = evaluarPaginaGORCT_Mac();
        if(evaluar.length !== 0){
            setMensaje("#mensajeGORCT_Mac",evaluar, 3 );
            return;
        }else{
            setMensaje("#mensajeGORCT_Mac","",0);
            $("#dialog-GuardarGORCT_Mac").dialog('open');
        }
    });
    
    $("#btnAtenderSolicitudGORCT_Mac").click(function(){
        atenderSolicitudGORCT_Mac();
    });
    
    $("#btnImprimirGORCT_Mac").click(function(){
        imprimirGORCT_Mac();
    });
}

function atenderSolicitudGORCT_Mac(){
    var numsol = $("#txtHNumSolicitudGORCT_Mac").val();
    globalSolicitudAtender=numsol;
    if(!crearTabNuevo('accionDerivarSolicitudes','DERIVAR SOLICITUDES','1')){
        var arr= $("a:contains('DERIVAR SOLICITUDES')");
        if(arr!==undefined && arr!=null && arr.length!=0){
            $("#txtNumBuscarSolicitud_AS").val(numsol);
            setTimeout(function(){
                $("#btnBuscarSolicitud_AS").click();
            },T_SMALL);
            $(arr[0]).click();
        }   
    }             
}   


function evaluarPaginaGORCT_Mac(){
   
    return "";        
}

function iniciarVistaGORCT_Mac(){
    $("#txtNumSolicitudGORCT_Mac").focus();
}


function buscarSolicitudGORCT_Mac(){ 
    var exito= false;
    ajaxGeneral("buscarInfoRptaSimpleSolicitudOficioRespuesta.htm", {
        numSolicitud:$("#txtNumSolicitudGORCT_Mac").val()
    }, 
    function(){
        $("#btnBuscarSolicitudGORCT_Mac").button("option","disabled",true);
        setMensaje("#mensajeGORCT_Mac","BUSCANDO SOLICITUD...",1);
    }, 
    function(datare){
        ejecutarSuccessDefault(datare, 
            function(mensaje,datar){   
                var datat = JSON.parse(datar);
                $("#txtNombreGORCT_Mac").val(datat.tipoDocumentoCliente + "-" + datat.documentoCliente + " " + datat.nombreCliente);
                $("#txtDirGORCT_Mac").val(decodificaHtml(datat.direccionPredio));
                $("#txtCodCatGORCT_Mac").val(datat.codigoCatastral);
                $("#txtNumInscripGORCT_Mac").val(datat.numInscripcion);
                $("#txtNumSolGORCT_Mac").val(datat.numSolicitud);
                $("#txtHNumSolicitudGORCT_Mac").val(datat.numSolicitud);
                $("#txtSolicitanteGORCT_Mac").val(datat.nombreSolicitante);
                $("#txtEstablecimientoGORCT_Mac").val(datat.establecimiento);
                $("#txtNumDocGORCT_Mac").val(datat.tipoDocumentoSolicitante + "-" + datat.documentoSolicitante);
                $("#txtObservacionesGORCT_Mac").removeAttr("disabled");
                $("#txtObservacionesGORCT_Mac").val(datat.tareaARealizar);
                if(datat.flagRespuestaSimple === true){
                    setMensaje("#lblRespuestaGORCT_Mac","EL &Aacute;REA DE CATASTRO ACEPTA LA SOLICITUD DEL CAMBIO DE TITULAR",2);
                }else{
                    setMensaje("#lblRespuestaGORCT_Mac","EL &Aacute;REA DE CATASTRO RECHAZA LA SOLICITUD DEL CAMBIO DE TITULAR",3);
                }       
                setMensaje("#mensajeGORCT_Mac",mensaje,0);
                adcoui("#btnAceptarGORCT_Mac", true);
                exito = true;
            }, 
            function(mensaje){
                setMensaje("#mensajeGORCT_Mac",mensaje,0);
            },
            function(mensaje){
                setMensaje("#mensajeGORCT_Mac",mensaje,0);
            });
    }, 
    function(a,b,errorThrow){
        setMensaje("#mensajeGORCT_Mac",errorThrow,0);
    }, 
    function(){
        $("#btnBuscarSolicitudGORCT_Mac").button("option","disabled",exito);
        $("#txtNumSolicitudGORCT_Mac").attr("disabled",exito);
        if(exito===true){
            $("#txtObservacionesGORCT_Mac").focus();
        }else{
            $("#txtNumSolicitudGORCT_Mac").focus();
        }
    }
    );
}   

function generarOficioRespuestaCambioTitularGORCT_Mac(){
    var data = {};        
    
    data.observaciones = $("#txtObservacionesGORCT_Mac").val();
    data.numSolicitud = $("#txtHNumSolicitudGORCT_Mac").val();
    var exito = false;
    ajaxGeneral("generarOficioRespuestaCambioTitular.htm", data, function(){
        setMensaje("#mensajeGORCT_Mac", "GUARDANDO...", 1);        
        adcoui("#btnAceptarGORCT_Mac", false);
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(mensaje, data){                
                exito=true;   
                var of = data.split("-");
                $("#txtHOficioNumeroGORCT_Mac").val(of[0]);
                $("#txtHOficioAnioGORCT_Mac").val(of[1]);
                adcoui("#btnAtenderSolicitudGORCT_Mac", true);  
                adcoui("#btnImprimirGORCT_Mac", true);
                setMensaje("#mensajeGORCT_Mac", mensaje, 0);                
            }, function(mensaje){
                setMensaje("#mensajeGORCT_Mac", mensaje, 0);                
            }, function(mensaje){
                setMensaje("#mensajeGORCT_Mac", mensaje, 0);
            });
    }, 
    function(a,b,errorThrow){
        setMensaje("#mensajeGORCT_Mac", errorThrow, 0);
    }, 
    function(){
        adcoui("#btnAceptarGORCT_Mac", !exito);
    }
    );
}

function imprimirGORCT_Mac(){
    $("#mensajeGORCT_Mac").html("");    
    var oficio = $("#txtHOficioNumeroGORCT_Mac").val();
    var anio = $("#txtHOficioAnioGORCT_Mac").val();
    var listDocAdjuntos=[{
       id:DOCUMENTOS_ADJUNTOS.MODELO_CONTRATO,
       docAdjunto:"MODELO DE CONTRATO",
       flagAdjunto: true
    }];
    var dataReport={
        filename:'reporte',
        format:'pdf',
        tipo_documento:'OFICIO',
        num_oficio:oficio,
        anio:anio,
        duplicado:false,
        listDocAdjuntos:JSON.stringify(listDocAdjuntos)
    };
    $.download('GenerarRep_Mac_OficioRpta.htm',
         $.param(dataReport),
        "btnImprimirGORCT_Mac","mensajeGORCT_Mac","GENERANDO OFICIO DE RESPUESTA",
        "OFICIO DE RESPUESTA GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR OFICIO DE RESPUESTA");

}