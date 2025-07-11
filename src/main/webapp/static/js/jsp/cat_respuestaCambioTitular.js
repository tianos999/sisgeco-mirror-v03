/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
function iniciar_cat_respuestaCambioTitular(){    
    crearComponentesRCT_Cat();
    asignarEventosRCT_Cat();    
    iniciarVistaRCT_Cat();    
}

function crearComponentesRCT_Cat(){   
    $("#btnBuscarSolicitudRCT_Cat").button();
    $("#btnNuevoRCT_Cat").button();
    $("#btnCambiarRCT_Cat").button();
    $("#btnAceptarRCT_Cat").button();    
    $("#btnSalirRCT_Cat").button();
    $("#btnAtenderSolicitudRCT_Cat").button();    
    $("#divRdosRCT_Cat").hide();
    $("#trHEstSoliRCT_Cat").hide();    
    $("#btnCambiarRCT_Cat").hide(); 
    $("#btnAtenderSolicitudRCT_Cat").hide(); //AHORA SE HARÁ AUTOMÁTICO
    
    buscaEscogeDocumento({
        input:"#txtNumSolicitudRCT_Cat",
        btn:"#btnBuscarSolicitudRCT_Cat",
        tipo:TIPO_DOC_BED.SOLICITUD
    });
    
    adcoui("#btnAceptarRCT_Cat", false);   
    adcoui("#btnAtenderSolicitudRCT_Cat", false);   
    
    estilizaBoton("#btnBuscarSolicitudRCT_Cat", BTN.BUSCAR);
    estilizaBoton("#btnNuevoRCT_Cat", BTN.NUEVO);
    estilizaBoton("#btnSalirRCT_Cat", BTN.CANCELAR);
    estilizaBoton("#btnAceptarRCT_Cat", BTN.GUARDAR);
    estilizaBoton("#btnCambiarRCT_Cat", BTN.GUARDAR);    
    estilizaBoton("#btnAtenderSolicitudRCT_Cat", BTN.ATENDER_ENVIAR);
    crearDialogMensajeConfirmacion("#dialog-GuardarRCT_Cat", null,
        function(){
            darRespuestaCambioTitularRCT_Cat();
        },
        null,'\u00BFDESEA RESPONDER LA SOLICITUD DE SERVICIO?');
    crearDialogMensajeConfirmacion("#dialog-GuardarCambioRCT_Cat", null,
        function(){
            realizarCambioTitularRCT_Cat();
        },
        null,'\u00BFDESEA REALIZAR EL CAMBIO DE NOMBRE Y RAZON SOCIAL SUMINISTRO?');    
        
        
}

function asignarEventosRCT_Cat(){
    saltoSiguiente("#txtNumSolicitudRCT_Cat", "#btnBuscarSolicitudRCT_Cat", 'num');    
    
    $("#btnBuscarSolicitudRCT_Cat").click(function(){        
        if($("#txtNumSolicitudRCT_Cat").val().length===0 || !isNumeric($("#txtNumSolicitudRCT_Cat").val())){
            $("#txtNumSolicitudRCT_Cat").focus();
            setMensaje("#mensajeRCT_Cat", "SOLO N&Uacute;MEROS EN EL CAMPO N&Uacute;MERO DE SOLICITUD", MSG.FRACASO);
            return;
        }
        buscarSolicitudRCT_Cat();
    });
    
    $("#btnNuevoRCT_Cat").click(function(){        
        cargaDinamicoComercial($("#idFlujoRCT_Cat").val(), "recargar", "#divpadreRCT_Cat", {});
    });
    
    $("#btnSalirRCT_Cat").click(function(){        
        cerrarPestania();
    });
   
    
    $("#btnAceptarRCT_Cat").click(function(){
        var evaluar = evaluarPaginaRCT_Cat();
        if(evaluar.length !== 0){
            setMensaje("#mensajeRCT_Cat",evaluar, 3 );
            return;
        }else{
            setMensaje("#mensajeRCT_Cat","",0);
            $("#dialog-GuardarRCT_Cat").dialog('open');
        }
    });
    
    $("#btnCambiarRCT_Cat").click(function(){
        setMensaje("#mensajeRCT_Cat","",0);
        $("#dialog-GuardarCambioRCT_Cat").dialog('open');
    });
    
    $("#btnAtenderSolicitudRCT_Cat").click(function(){
        atenderSolicitudRCT_Cat();
    });
    
    $("#rdoAceptarSolicitudRCT_Cat").click(function(){
        $("#txtRazonRCT_Cat").val("CUMPLE LOS REQUISITOS");
    });
    
    $("#rdoDenegarSolicitudRCT_Cat").click(function(){
        $("#txtRazonRCT_Cat").val("");
    });
}

function atenderSolicitudRCT_Cat(){
    var numsol = $("#txtHNumSolicitudRCT_Cat").val();
    globalSolicitudAtender=numsol;
    if(!crearTabNuevo('accionDerivarSolicitudes','DERIVAR SOLICITUDES','3')){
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


function evaluarPaginaRCT_Cat(){      
    var mensaje = "";
    var aceptar = valch("#rdoAceptarSolicitudRCT_Cat");
    var denegar = valch("#rdoDenegarSolicitudRCT_Cat");    
    if(aceptar ===false && denegar === false){
        mensaje = "DEBE MARCAR UNA RESPUESTA ACEPTAR O DENEGAR.";
    }
    if(mensaje === "")
        if($.trim($("#txtRazonRCT_Cat").val()) === ""){
            mensaje = "FALTA COMPLETAR EL CAMPO RAZON.";
        }
    
    return mensaje;        
}

function iniciarVistaRCT_Cat(){
    $("#txtNumSolicitudRCT_Cat").focus();
}


function buscarSolicitudRCT_Cat(){ 
    var exito= false;
    ajaxGeneral("buscarInfoRptaSimpleSolicitud.htm", {
        numSolicitud:$("#txtNumSolicitudRCT_Cat").val()
    }, 
    function(){
        $("#btnBuscarSolicitudRCT_Cat").button("option","disabled",true);
        setMensaje("#mensajeRCT_Cat","BUSCANDO SOLICITUD...",1);
        adcoui("#btnNuevoRCT_Cat",false);
    }, 
    function(datare){
        ejecutarSuccessDefault(datare, 
            function(mensaje,datar){   
                var datat = JSON.parse(datar);
                $("#txtNombreRCT_Cat").val(datat.tipoDocumentoCliente + "-" + datat.documentoCliente + " " + datat.nombreCliente);
                $("#txtDirRCT_Cat").val(decodificaHtml(datat.direccionPredio));
                $("#txtCodCatRCT_Cat").val(datat.codigoCatastral);
                $("#txtNumInscripRCT_Cat").val(datat.numInscripcion);
                $("#txtNumSolRCT_Cat").val(datat.numSolicitud);
                $("#txtHNumSolicitudRCT_Cat").val(datat.numSolicitud);
                $("#txtSolicitanteRCT_Cat").val(datat.nombreSolicitante);
                $("#txtEstablecimientoRCT_Cat").val(datat.establecimiento);
                $("#txtNumDocRCT_Cat").val(datat.tipoDocumentoSolicitante+"-"+datat.documentoSolicitante);
                if($.trim(datat.establecimiento).length!==0){
                    $("#trHEstSoliRCT_Cat").show();                    
                }                
                if(Number(datat.oficioNumero)===0){
                    $("#rdoAceptarSolicitudRCT_Cat").removeAttr("disabled");
                    $("#rdoDenegarSolicitudRCT_Cat").removeAttr("disabled");
                    $("#btnCambiarRCT_Cat").hide();
                    $("#btnAceptarRCT_Cat").show();
                    $("#divRdosRCT_Cat").show();
                }else{
                    $("#divRdosRCT_Cat").hide();
                    $("#btnAceptarRCT_Cat").hide();
                    $("#btnCambiarRCT_Cat").show();
                }
                setMensaje("#mensajeRCT_Cat",mensaje,0);                
                adcoui("#btnAceptarRCT_Cat", true);
                exito = true;
            }, 
            function(mensaje){
                setMensaje("#mensajeRCT_Cat",mensaje,0);
            },
            function(mensaje){
                setMensaje("#mensajeRCT_Cat",mensaje,0);
            });
    }, 
    function(a,b,errorThrow){
        setMensaje("#mensajeRCT_Cat",errorThrow,0);
    }, 
    function(){
        $("#btnBuscarSolicitudRCT_Cat").button("option","disabled",exito);
        $("#txtNumSolicitudRCT_Cat").attr("disabled",exito);
        $("#txtNumSolicitudRCT_Cat").focus();
        adcoui("#btnNuevoRCT_Cat",true);
    }
    );
}   

function darRespuestaCambioTitularRCT_Cat(){
    var data = {};        
    var aceptar = valch("#rdoAceptarSolicitudRCT_Cat");    
    data.respuesta = aceptar;
    data.numSolicitud = $("#txtHNumSolicitudRCT_Cat").val();
    data.razon = $("#txtRazonRCT_Cat").val();
    var exito = false;
    ajaxGeneral("darRespuestaCambioTitular.htm", data, function(){
        setMensaje("#mensajeRCT_Cat", "RESPONDIENDO...", 1);        
        adcoui("#btnAceptarRCT_Cat", false);
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(mensaje, data){                
                exito=true;                       
                adcoui("#btnAtenderSolicitudRCT_Cat", true);   
                setMensaje("#mensajeRCT_Cat", mensaje, 0);                
            }, function(mensaje){
                setMensaje("#mensajeRCT_Cat", mensaje, 0);                
            }, function(mensaje){
                setMensaje("#mensajeRCT_Cat", mensaje, 0);
            });
    }, 
    function(a,b,errorThrow){
        setMensaje("#mensajeRCT_Cat", errorThrow, 0);
    }, 
    function(){
        adcoui("#btnAceptarRCT_Cat", !exito);
    }
    );
}

function realizarCambioTitularRCT_Cat(){
    var data = {};        
    data.numSolicitud = $("#txtHNumSolicitudRCT_Cat").val();
    var exito = false;
    ajaxGeneral("realizarCambioTitular.htm", data, function(){
        setMensaje("#mensajeRCT_Cat", "REALIZANDO CAMBIOS...", 1);        
        adcoui("#btnAceptarRCT_Cat", false);
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(mensaje, data){                
                exito=true;                       
                adcoui("#btnAtenderSolicitudRCT_Cat", true);   
                setMensaje("#mensajeRCT_Cat", mensaje, 0);                
            }, function(mensaje){
                setMensaje("#mensajeRCT_Cat", mensaje, 0);                
            }, function(mensaje){
                setMensaje("#mensajeRCT_Cat", mensaje, 0);
            });
    }, 
    function(a,b,errorThrow){
        setMensaje("#mensajeRCT_Cat", errorThrow, 0);
    }, 
    function(){
        adcoui("#btnAceptarRCT_Cat", !exito);
        adcoui("#btnCambiarRCT_Cat", !exito);
    }
    );
}