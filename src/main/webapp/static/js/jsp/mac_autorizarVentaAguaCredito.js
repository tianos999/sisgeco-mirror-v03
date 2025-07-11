/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
function inicializar_mac_autorizarVentaAguaCredito(){
    crearComponentesAVAC_Mac();
    asignarEventosAVAC_Mac();    
    iniciarAVAC_Mac();
}

function crearComponentesAVAC_Mac(){
    $("#btnBuscarAVAC_Mac").button();
    estilizaBoton("#btnBuscarAVAC_Mac", BTN.BUSCAR);
    $("#btnAceptaAVAC_Mac").button();
    estilizaBoton("#btnAceptaAVAC_Mac", BTN.ACEPTAR);
    $("#btnCerrarAVAC_Mac").button();
    estilizaBoton("#btnCerrarAVAC_Mac", BTN.CANCELAR);
    $("#btnNuevoAVAC_Mac").button();
    estilizaBoton("#btnNuevoAVAC_Mac", BTN.NUEVO);
    crearDialogMensajeConfirmacion("#dialog-confirmaAVAC_Mac",null,
        function(){
            autorizarVentaAguaAlCreditoAVAC_Mac();
        },
        null ,"&#191; DESEA AUTORIZAR LA VENTA DE AGUA AL CR\xC9DITO DEL SUMINISTRO  ?" );        
    crearDialogMensajeConfirmacion("#dialog-CancelarAVAC_Mac", null, function(){
        cerrarPestania();
    }, null,"&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A AUTORIZAR VENTA DE AGUA AL CR\xC9DITO ?");    
}

function asignarEventosAVAC_Mac(){
    $("#btnBuscarAVAC_Mac").click(function(){        
        setMensaje("#mensajeAVAC_Mac","","");
        if($("#txtNumInscripAVAC_Mac").val().length==0){
            setMensaje("#mensajeAVAC_Mac","INGRESE N\xDAMERO DE INSCRIPCI\xD3N",3);
            $("#txtNumInscripAVAC_Mac").focus();
            return;
        }else{
            buscarSuministroAVAC_Mac();
        }      
    });
    $("#btnAceptaAVAC_Mac").click(function(){
        var numInscripcion =$("#txtNumInscripcionAVAC_Mac").val();
        if(numInscripcion.length===0){
            setMensaje("#mensajeAVAC_Mac","DEBE REALIZAR LA B\xDASQUEDA DEL SUMINISTRO",3);
            return;
        }
        
        if($("#chkAutorizarCreditoVentaAgua").is(":checked")){
            var volMin =$("#txtVolMinAVAC_Mac").val();
            if(volMin.length===0){
                setMensaje("#mensajeAVAC_Mac","DEBE INGRESAR VOLUMEN M\xCDNIMO",3);
                $("#txtVolMinAVAC_Mac").focus();
                return;
            }

            var volMax =$("#txtVolMaxAVAC_Mac").val();
            if(volMax.length===0){
                setMensaje("#mensajeAVAC_Mac","DEBE INGRESAR VOLUMEN M\xC1XIMO",3);
                $("#txtVolMaxAVAC_Mac").focus();
                return;
            }


            if(Number(volMin)>Number(volMax)){
                setMensaje("#mensajeAVAC_Mac","VOLUMEN M\xCDNIMO DEBE SER MENOR AL VOLUMEN M\xC1XIMO",3);
                $("#txtVolMinAVAC_Mac").focus();
                return;
            } 
        }
        $("#dialog-confirmaAVAC_Mac").dialog("open");
        
    });
    $("#btnCerrarAVAC_Mac").click(function(){
        $("#dialog-CancelarAVAC_Mac").dialog("open");
    });
    $("#chkAutorizarCreditoVentaAgua").click(function(){
        $("#lblMensajeAVAC_Mac").removeClass();
        if($("#chkAutorizarCreditoVentaAgua").is(":checked")){
            $("#lblMensajeAVAC_Mac").html("EST\xC1 AUTORIZANDO LA VENTA DE AGUA AL SUMINISTRO");
            adco("#txtVolMinAVAC_Mac", true);
            adco("#txtVolMaxAVAC_Mac", true);
            $("#txtVolMinAVAC_Mac").focus();
            $("#lblMensajeAVAC_Mac").addClass("lbinfo2");
            $("#txtObservacionesAVAC_Mac").attr('title', 'SE\xD1ALE LAS OBSERVACIONES DE AUTORIZAR LA VENTA DE AGUA AL CR\xC9DITO');
            saltoSiguiente("#chkAutorizarCreditoVentaAgua","#txtVolMinAVAC_Mac");
        }else{
            $("#lblMensajeAVAC_Mac").html("EST\xC1 DESAUTORIZANDO LA VENTA DE AGUA AL SUMINISTRO");
            $("#txtVolMinAVAC_Mac").val("");
            $("#txtVolMaxAVAC_Mac").val("");
            adco("#txtVolMinAVAC_Mac", false);
            adco("#txtVolMaxAVAC_Mac", false);
            $("#lblMensajeAVAC_Mac").addClass("lbFracaso");
            $("#txtObservacionesAVAC_Mac").attr('title', 'SE\xD1ALE LAS OBSERVACIONES DE NO AUTORIZAR LA VENTA DE AGUA AL CR\xC9DITO');
            saltoSiguiente("#chkAutorizarCreditoVentaAgua","#txtObservacionesAVAC_Mac");
        }
    });
    saltoSiguiente("#txtNumInscripAVAC_Mac","#btnBuscarAVAC_Mac", 'num');
    saltoSiguiente("#chkAutorizarCreditoVentaAgua","#txtObservacionesAVAC_Mac");
    saltoSiguiente("#txtVolMinAVAC_Mac","#txtVolMaxAVAC_Mac", 'num');
    saltoSiguiente("#txtVolMaxAVAC_Mac","#txtObservacionesAVAC_Mac", 'num');
    
    buscaEscogeSuministro({
        input:"#txtNumInscripAVAC_Mac",
        btn:"#btnBuscarAVAC_Mac"
    });
}

function iniciarAVAC_Mac(){
    $("#txtNumInscripAVAC_Mac").focus();
    adcoui("#btnAceptaAVAC_Mac", false);
}

function buscarSuministroAVAC_Mac(){
    var exito = false;
    var numInscripcion = $("#txtNumInscripAVAC_Mac").val();
    ajaxGeneral("buscarSuministroAutorizarVentaAguaCredito.htm",{
        numInscripcion: numInscripcion
    },function(){
        limpiarDatosAVAC_Mac();
        setMensaje("#mensajeAVAC_Mac","BUSCANDO SUMINISTRO...",1);        
        adcoui("#btnBuscarAVAC_Mac", false);
        adcoui("#btnAceptaAVAC_Mac", false);
        $("#lblMensajeAVAC_Mac").html("");
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajeAVAC_Mac").html(mensaje);
            var data = JSON.parse(datare);            
            llenarDatosAVAC_Mac(data);
            exito = true;            
        },function(mensaje){
            $("#mensajeAVAC_Mac").html(mensaje);
        },function(mensaje){
            $("#mensajeAVAC_Mac").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeAVAC_Mac").html(mensaje);
    },function(){
        adcoui("#btnBuscarAVAC_Mac", true);        
        adcoui("#btnAceptaAVAC_Mac", exito);
        adco("#chkAutorizarCreditoVentaAgua", exito);
        adco("#txtObservacionesAVAC_Mac", exito);
        $("#txtNumInscripAVAC_Mac").focus();
    });
}

function limpiarDatosAVAC_Mac(){
    $("#txtNumInscripcionAVAC_Mac").val("");
    $("#txtTitularSuministroAVAC_Mac").val("");
    $("#txtTipoSuministroAVAC_Mac").val("");
    $("#txtTipoServicioAVAC_Mac").val("");
    $("#txtDireccionPredioAVAC_Mac").val("");    
    mdch("#chkAutorizarCreditoVentaAgua", false);
    $("#txtObservacionesAVAC_Mac").val("");
}

function llenarDatosAVAC_Mac(data){
    $("#txtNumInscripcionAVAC_Mac").val(data.numInscripcion);
    $("#txtTitularSuministroAVAC_Mac").val(data.nombreCliente);
    $("#txtTipoSuministroAVAC_Mac").val(data.idTipoSuministro+" - "+data.descTipoSuministro);
    $("#txtDireccionPredioAVAC_Mac").val(data.direccionPredio);
    $("#txtTipoServicioAVAC_Mac").val(data.idTipoServicio+" - "+data.descTipoServicio);
    $("#txtVolMinAVAC_Mac").val(data.volumenMinimoVAC);
    $("#txtVolMaxAVAC_Mac").val(data.volumenMaximoVAC);
    mdch("#chkAutorizarCreditoVentaAgua", data.flagVentaAguaCredito);
    $("#txtObservacionesAVAC_Mac").val(data.observacionesVentaAguaCredito);
}

function autorizarVentaAguaAlCreditoAVAC_Mac(){
    
    var numInscripcion = $("#txtNumInscripcionAVAC_Mac").val();
    var flagVentaAguaCredito=valch("#chkAutorizarCreditoVentaAgua");
    var datosToSend = JSON.stringify({
        numInscripcion :numInscripcion,
        autorizado : flagVentaAguaCredito,
        volumenMinimo : Number($("#txtVolMinAVAC_Mac").val()),
        volumenMaximo : Number($("#txtVolMaxAVAC_Mac").val()),
        observaciones : $("#txtObservacionesAVAC_Mac").val()
    });    
    
    var exito = false;
    ajaxGeneral("autorizarVentaAguaAlCredito.htm",{
        datos: datosToSend
    },function(){
        setMensaje("#mensajeAVAC_Mac","AUTORIZANDO LA VENTA DE AGUA AL CR\xC9DITO ...",1);        
        adcoui("#btnBuscarAVAC_Mac", false);
        adcoui("#btnAceptaAVAC_Mac", false);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajeAVAC_Mac").html(mensaje);            
            exito = true;
        },function(mensaje){
            $("#mensajeAVAC_Mac").html(mensaje);
        },function(mensaje){
            $("#mensajeAVAC_Mac").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeAVAC_Mac").html(mensaje);
    },function(){                
        $("#txtNumInscripAVAC_Mac").focus();
        adcoui("#btnBuscarAVAC_Mac", true);
        adcoui("#btnAceptaAVAC_Mac", !exito);
    });
}