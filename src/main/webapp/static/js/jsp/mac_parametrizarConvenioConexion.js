/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_mac_parametrizarConvenioConexion(){
    crearComponentesPCC_Mac();
    asignarEventosPCC_Mac();    
    iniciarPCC_Mac();
}

function crearComponentesPCC_Mac(){
    $("#btnBuscarPCC_Mac").button();
    estilizaBoton("#btnBuscarPCC_Mac", BTN.BUSCAR);
    $("#btnAceptaPCC_Mac").button();
    estilizaBoton("#btnAceptaPCC_Mac", BTN.ACEPTAR);
    $("#btnCerrarPCC_Mac").button();
    estilizaBoton("#btnCerrarPCC_Mac", BTN.CANCELAR);
    $("#btnNuevoPCC_Mac").button();
    estilizaBoton("#btnNuevoPCC_Mac", BTN.NUEVO);
    
    crearDialogMensajeConfirmacion("#dialog-confirmaParametrosPCC_Mac",null,
        function(){
            confirmarParametrosPCC_Mac();
        },
        null ,"&#191; DESA AUTORIZAR LA MODIFICACION DE PARAMETROS PARA CONVENIO POR NUEVA CONEXION ?" );
        
}

function asignarEventosPCC_Mac(){
    $("#btnBuscarPCC_Mac").click(function(){        
        setMensaje("#mensajePCC_Mac","","");
        if($("#txtContratoPCC_Mac").val().length===0){
            setMensaje("#mensajePCC_Mac","INGRESE NUMERO DE CONTRATO",3);
            return;
        }else{
            buscarContratoPCC_Mac();            
        }      
    });
    $("#btnAceptaPCC_Mac").click(function(){
        $("#dialog-confirmaParametrosPCC_Mac").dialog("open");
    });
    $("#btnCerrarPCC_Mac").click(function(){
        cerrarPestania();
    });
    
    
    
    saltoSiguiente("#txtContratoPCC_Mac","#btnBuscarPCC_Mac", 'num');
    
    buscaEscogeContrato({
        input:"#txtContratoPCC_Mac",
        btn:"#btnBuscarPCC_Mac"
    });
}

function confirmarParametrosPCC_Mac(){
    var numContrato = $("#txtNumContratoPCC_Mac").html();
    var exito = false;
    ajaxGeneral("parametrizarContratoConvenio.htm",{
        numContrato: numContrato,
        autorizaInicial: valch("#rdoInicialPCC_Mac"),
        autorizaCuotas: valch("#rdoCuotasPCC_Mac")
    },function(){
        limpiarDatosPCC_Mac();
        setMensaje("#mensajePCC_Mac","AUTORIZANDO LOS CAMBIOS...",1);        
        adcoui("#btnBuscarPCC_Mac", false);
        adcoui("#btnAceptaPCC_Mac", false);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajePCC_Mac").html(mensaje);            
            exito = true;
        },function(mensaje){
            $("#mensajePCC_Mac").html(mensaje);
        },function(mensaje){
            $("#mensajePCC_Mac").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajePCC_Mac").html(mensaje);
    },function(){                
        $("#txtContratoPCC_Mac").focus();
        adcoui("#btnBuscarPCC_Mac", true);
        adcoui("#btnAceptaPCC_Mac", !exito);
    });
}

function limpiarDatosPCC_Mac(){
    $("#txtNumContratoPCC_Mac").html("");
//    $("#txtFechaPCC_Mac").html("");
    $("#txtNombrePCC_Mac").html("");
    mdch("#rdoInicialPCC_Mac", false);
    mdch("#rdoCuotasPCC_Mac", false);
}

function llenarDatosPCC_Mac(data){
    $("#txtNumContratoPCC_Mac").html(data.numeroContrato);
//    $("#txtFechaPCC_Mac").html(data.estadoSolicitud.descripcion);
    $("#txtNombrePCC_Mac").html(data.nombreCliente);
    mdch("#rdoInicialPCC_Mac", data.autorizaInicial);
    mdch("#rdoCuotasPCC_Mac", data.autorizaCuotas);
}

function buscarContratoPCC_Mac(){
    var exito = false;
    var numContrato = $("#txtContratoPCC_Mac").val();
    ajaxGeneral("buscarContratoParametrizarConvenio.htm",{
        numContrato: numContrato
    },function(){
        limpiarDatosPCC_Mac();
        setMensaje("#mensajePCC_Mac","BUSCANDO CONTRATO...",1);        
        adcoui("#btnBuscarPCC_Mac", false);
        adcoui("#btnAceptaPCC_Mac", false);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajePCC_Mac").html(mensaje);
            var data = JSON.parse(datare);            
            llenarDatosPCC_Mac(data);
            exito = true;            
            
        },function(mensaje){
            $("#mensajePCC_Mac").html(mensaje);
        },function(mensaje){
            $("#mensajePCC_Mac").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajePCC_Mac").html(mensaje);
    },function(){
        adcoui("#btnBuscarPCC_Mac", true);        
        adcoui("#btnAceptaPCC_Mac", exito);
        $("#txtContratoPCC_Mac").focus();
    });
}

function iniciarPCC_Mac(){
    $("#txtContratoPCC_Mac").focus();
    adcoui("#btnAceptaPCC_Mac", false);
}
