/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_rec_autorizarPagoEspecialRecibos(){
    crearComponentesAPER_Rec();
    asignarEventosAPER_Rec();    
    iniciarAPER_Rec();
}

function crearComponentesAPER_Rec(){
    $("#btnBuscarAPER_Rec").button();
    estilizaBoton("#btnBuscarAPER_Rec", BTN.BUSCAR);
    $("#btnAutorizarAPER_Rec").button();
    estilizaBoton("#btnAutorizarAPER_Rec", BTN.ACEPTAR);
    $("#btnCerrarAPER_Rec").button();
    estilizaBoton("#btnCerrarAPER_Rec", BTN.CANCELAR);
    $("#btnNuevoAPER_Rec").button();
    estilizaBoton("#btnNuevoAPER_Rec", BTN.NUEVO);
    
    crearDialogMensajeConfirmacion("#dialog-confirmarAPER_Rec",null,
        function(){
            confirmarParametrosAPER_Rec();
        },
        null ,"&#191; DESEA AUTORIZAR PAGO ESPECIAL DE RECIBOS ?" );
        
    crearDialogMensajeConfirmacion("#dialog-cancelarAPER_Rec", null, function(){
        cerrarPestania();
    }, null,"&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A AUTORIZAR PAGO ESPECIAL DE RECIBOS DE SUMINISTRO ?");    
}

function asignarEventosAPER_Rec(){
    $("#btnNuevoAPER_Rec").click(function(){
        cargaDinamicoComercial($("#txtHFlujoAPER_Rec").val(), 'recargar', '#divPadreAPER_Rec');
    });
    
    $("#btnBuscarAPER_Rec").click(function(){        
        setMensaje("#mensajeAPER_Rec","","");
        if($("#txtNumInscripcionAPER_Rec").val().length==0){
            setMensaje("#mensajeAPER_Rec","INGRESE N\xDAMERO SUMINISTRO",3);
            $("#txtNumDocumentoAPER_Rec").focus();
            return;
        }else{
            buscarSumnistroAPER_Rec();            
        }      
    });
    $("#btnAutorizarAPER_Rec").click(function(){
        evaluarConfirmacionParametrosAPER_Rec();
    });
    
    $("#btnCerrarAPER_Rec").click(function(){
        $("#dialog-cancelarAPER_Rec").dialog("open");
    });
    
    saltoSiguiente("#txtNumInscripcionAPER_Rec","#btnBuscarAPER_Rec", 'num');
    
    buscaEscogeSuministro({
        input:"#txtNumInscripcionAPER_Rec",
        btn:"#btnBuscarAPER_Rec"
    });       
    
}

function buscarSumnistroAPER_Rec(){
    var exito = false;
    ajaxGeneral("buscarSuministroAutorizarPagoEspecialRecibos.htm",{        
        numInscripcion: $("#txtNumInscripcionAPER_Rec").val()
    },function(){
        limpiarDatosAPER_Rec();
        setMensaje("#mensajeAPER_Rec","BUSCANDO SUMINISTRO...",1);        
        adcoui("#btnBuscarAPER_Rec", false);
        adcoui("#btnAutorizarAPER_Rec", false);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){            
            var datosSuministro = JSON.parse(datare);
            $("#mensajeAPER_Rec").html(mensaje);
            $("#txtHNumInscripcionAPER_Rec").html($("#txtNumInscripcionAPER_Rec").val());
            llenarDatosAPER_Rec(datosSuministro);
            exito = true;
        },function(mensaje){
            $("#mensajeAPER_Rec").html(mensaje);
        },function(mensaje){
            $("#mensajeAPER_Rec").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeAPER_Rec").html(mensaje);
    },function(){
        adcoui("#btnBuscarAPER_Rec", true);        
        adcoui("#btnAutorizarAPER_Rec", exito);
        $("#txtNumDocumentoAPER_Rec").focus();
    });
}

function limpiarDatosAPER_Rec(){     
    mdch("#chkPagarCualquierReciboAPER_Rec", false);    
    $("#txtObservacionAPER_Rec").val("");
}

function iniciarAPER_Rec(){
    $("#txtNumInscripcionAPER_Rec").focus();
    adcoui("#btnAutorizarAPER_Rec", false);
    adco("#chkPagarCualquierReciboAPER_Rec", true);                
}

function llenarDatosAPER_Rec(datosSuministro){        
    $("#lblNumInscripcionAPER_Rec").html(datosSuministro.num_inscrip);       
    $("#lblCodigoCatastralAPER_Rec").html(datosSuministro.cod_catastral);       
    $("#lblEstadoSuministroAPER_Rec").html(datosSuministro.habilitado); 
    $("#lblNombreClienteAPER_Rec").html(datosSuministro.tipo_documento + " - " + datosSuministro.nro_cliente + " - " + datosSuministro.nombre);    
    $("#lblVolumenPromedioAPER_Rec").html(datosSuministro.volumenPromedio);
    $("#lblDireccionPredioAPER_Rec").html(datosSuministro.direccion);
    $("#lblEstadoFacturacionAPER_Rec").html(datosSuministro.estadoFacturacion);
    $("#lblEstadoPredioAPER_Rec").html(datosSuministro.estadoPredio);
    $("#lblEstadoConexionAguaAPER_Rec").html(datosSuministro.situConeAgua);      
    $("#lblEstadoConexionDesagueAPER_Rec").html(datosSuministro.situConeDesague);    
}

function evaluarConfirmacionParametrosAPER_Rec(){
    var campos = [
        {
            id: "#txtObservacionAPER_Rec",
            descripcion: "OBSERVACI&Oacute;N"
        }
    ];
    var mensaje = evaluarCamposVacios(campos);
    //if (!$("#chkPagarCualquierReciboAPER_Rec").is(":checked")) { //para cuando quieran ponerse más parametrs, ahora solo uno
    if (false) {
        setMensaje("#mensajeAPER_Rec", "DEBE SELECCIONAR EL PAR\xC1METRO", 3);
        $("#chkPagarCualquierReciboAPER_Rec").focus();
    } else if ($.trim(mensaje).length != 0) {
        $("#mensajeAPER_Rec").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        $("#dialog-confirmarAPER_Rec").dialog("open");
    }
}

function confirmarParametrosAPER_Rec(){    
    var exito = false;    
    ajaxGeneral("autorizarPagoEspecialRecibos.htm",{        
        numInscripcion: $("#txtHNumInscripcionAPER_Rec").html(),        
        observacion: esn($("#txtObservacionAPER_Rec").val())
    },function(){
        setMensaje("#mensajeAPER_Rec","AUTORIZANDO LA EDICI\xD3N...",1);        
        adcoui("#btnBuscarAPER_Rec", false);
        adcoui("#btnAutorizarAPER_Rec", false);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajeAPER_Rec").html(mensaje);            
            exito = true;
        },function(mensaje){
            $("#mensajeAPER_Rec").html(mensaje);
        },function(mensaje){
            $("#mensajeAPER_Rec").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeAPER_Rec").html(mensaje);
    },function(){                
        $("#txtNumDocumentoAPER_Rec").focus();
        adcoui("#btnBuscarAPER_Rec", true);
        adcoui("#btnAutorizarAPER_Rec", !exito);
    });
}
