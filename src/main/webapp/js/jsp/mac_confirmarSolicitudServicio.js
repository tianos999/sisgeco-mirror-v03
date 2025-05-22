/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var globalSolicitudConfirmar;
function inicializar_mac_confirmarSolicitudServicio(){
    crearComponentesCSS_Mac();
    asignarEventosCSS_Mac();    
    iniciarCSS_Mac();
}

function crearComponentesCSS_Mac(){
    $("#btnBuscarCSS_Mac").button();
    estilizaBoton("#btnBuscarCSS_Mac", BTN.BUSCAR);
    $("#btnConfirmaCSS_Mac").button();
    estilizaBoton("#btnConfirmaCSS_Mac", BTN.ACEPTAR);
    $("#btnCerrarCSS_Mac").button();
    estilizaBoton("#btnCerrarCSS_Mac", BTN.CANCELAR);
    $("#btnNuevoCSS_Mac").button();
    estilizaBoton("#btnNuevoCSS_Mac", BTN.NUEVO);
    $("#btnImpSolCSS_Mac").button();
    estilizaBoton("#btnImpSolCSS_Mac", BTN.IMPRIMIR);
    $("#btnImpRecCSS_Mac").button();
    estilizaBoton("#btnImpRecCSS_Mac", BTN.IMPRIMIR);
    
    buscaEscogeDocumento({
        input:"#txtNumSolicitudCSS_Mac",
        btn:"#btnBuscarCSS_Mac",
        tipo:TIPO_DOC_BED.SOLICITUD
    }); 
    
    
    crearDialogMensajeConfirmacion("#dialog-confirmaSolicitudServicioCSS_Mac",null,
        function(){
            confirmarSolicitudServicioCSS_Mac();
        },
        null ,"&#191; DESA CONFIRMAR LA SOLICITUD ?" );
}

function asignarEventosCSS_Mac(){
    $("#btnBuscarCSS_Mac").click(function(){
        globalSolicitudConfirmar='';
        setMensaje("#mensajeCSS_Mac","","");
        if($("#txtNumSolicitudCSS_Mac").val().length==0){
            setMensaje("#mensajeCSS_Mac","INGRESE NUMERO DE SOLICITUD",3)
            return;
        }else{
            buscarSolicitudCSS_Mac();            
        }      
    });
    $("#btnConfirmaCSS_Mac").click(function(){
        $("#dialog-confirmaSolicitudServicioCSS_Mac").dialog("open");
    });
    
    saltoSiguiente("#txtNumSolicitudCSS_Mac","#btnBuscarCSS_Mac", 'num');
    
    $("#btnImpSolCSS_Mac").click(function(){
        var tipo = $("#hidTipoSolicitudServicioAImprimir").val();
        var numSolicitud = $("#hidNumSolicitudConfirmar").val();
        $.download('GenerarRep_Mac_Solitud_Servicios_Jasper.htm','filename=SolicitudServicio&tipo='+tipo+'&format=pdf&duplicado=false&nro_solicitud=' + numSolicitud,"btnImpSolCSS_Mac","mensajeCSS_Mac", "GENERANDO SOLICITUD","SOLICITUD GENERADA CORRECTAMENTE","OCURRIO UN ERROR EL GENERAR RECIBO");
//            $.downloadReporte("solicitudAccesoServicios.htm", {
//                numSolicitud:$("#hidNumSolicitudConfirmar").val(),
//                tipo:$("#hidTipoSolicitudServicioAImprimir").val(),
//                duplicado:false
//            });        
    });
    
    $("#btnImpRecCSS_Mac").click(function(){  
        var numSolicitud = $("#hidNumSolicitudConfirmar").val();
        if(numSolicitud.length==0){
            $("#msjISS_Mac").html("<span class='lbinfo2'> NO HAY SOLICITUD POR IMPRIMIR</span>");
            return;
        }                    
        $("#mensajeCSS_Mac").html("");            
        $.download('GenerarRep_Mac_Recibo_Solitud.htm','filename=reporte&format=pdf&nro_solicitud=' + numSolicitud,"btnImpRcbISS_Mac","mensajeCSS_Mac","GENERANDO RECIBO","RECIBO GENERADO CORRECTAMENTE","OCURRIO UN ERROR AL GENERAR RECIBO");                
            
    });
}

function confirmarSolicitudServicioCSS_Mac(){
    var numSolicitud = $("#txtNumSolCSS_Mac").html();
    var exito = false;
    ajaxGeneral("confirmarSolicitudServicio.htm",{
        numSolicitud: numSolicitud
    },function(){
        limpiarDatosCSS_Mac();
        setMensaje("#mensajeCSS_Mac","CONFIRMANDO SOLICITUD...",1);        
        adcoui("#btnBuscarCSS_Mac", false);
        adcoui("#btnConfirmaCSS_Mac", false);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajeCSS_Mac").html(mensaje);
            var datos=JSON.parse(datare);
            $("#hidNumSolicitudConfirmar").val(datos.numSolicitud);
            $("#hidTipoSolicitudServicioAImprimir").val(datos.tipoSolicitud);
            var existeReciboColateral=datos.existeReciboColateral;
            exito = true;
            llenarDatosCSS_Mac(datos);
            adcoui("#btnImpSolCSS_Mac",true);
           // adcoui("#btnImpRecCSS_Mac",existeReciboColateral);
            adcoui("#btnImpRecCSS_Mac",true);
        },function(mensaje){
            $("#mensajeCSS_Mac").html(mensaje);
        },function(mensaje){
            $("#mensajeCSS_Mac").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeCSS_Mac").html(mensaje);
    },function(){                
        $("#txtNumSolicitudCSS_Mac").focus();
        adcoui("#btnBuscarCSS_Mac", true);
        adcoui("#btnConfirmaCSS_Mac", !exito);
    });
}

function limpiarDatosCSS_Mac(){
    $("#txtNumSolCSS_Mac").html("");
    $("#txtEstadoSolCSS_Mac").html("");
    $("#txtServicioCSS_Mac").html("");
}

function llenarDatosCSS_Mac(data){
    $("#txtNumSolCSS_Mac").html(data.numSolicitud);
    $("#txtEstadoSolCSS_Mac").html(data.estadoSolicitud.descripcion);
    $("#txtServicioCSS_Mac").html(data.servSolicitado);
}

function buscarSolicitudCSS_Mac(){
    var exito = false;
    var numSolicitud = $("#txtNumSolicitudCSS_Mac").val();
    ajaxGeneral("buscarSolicitudPorConfirmar.htm",{
        numSolicitud: numSolicitud
    },function(){
        limpiarDatosCSS_Mac();
        setMensaje("#mensajeCSS_Mac","BUSCANDO SOLICITUD...",1);        
        adcoui("#btnBuscarCSS_Mac", false);
        adcoui("#btnConfirmaCSS_Mac", false);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajeCSS_Mac").html(mensaje);
            var data = JSON.parse(datare);            
            llenarDatosCSS_Mac(data);
            exito = true;            
            
        },function(mensaje){
            $("#mensajeCSS_Mac").html(mensaje);
        },function(mensaje){
            $("#mensajeCSS_Mac").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeCSS_Mac").html(mensaje);
    },function(){
        adcoui("#btnBuscarCSS_Mac", true);        
        adcoui("#btnConfirmaCSS_Mac", exito);
        $("#txtNumSolicitudCSS_Mac").focus();
    });
}

function iniciarCSS_Mac(){
    if(globalSolicitudConfirmar!==undefined && globalSolicitudConfirmar!=null && globalSolicitudConfirmar!=''){
        $("#txtNumSolicitudCSS_Mac").val(globalSolicitudConfirmar);
        setTimeout(function(){
            $("#btnBuscarCSS_Mac").click()
        },T_SMALL);
        globalSolicitudConfirmar='';
    }
    
    $("#txtNumSolicitudCSS_Mac").focus();
    adcoui("#btnConfirmaCSS_Mac", false);
    adcoui("#btnImpSolCSS_Mac", false);
    adcoui("#btnImpRecCSS_Mac", false);
}
