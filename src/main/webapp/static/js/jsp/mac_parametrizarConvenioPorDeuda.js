/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_mac_parametrizarConvenioPorDeuda(){
    crearComponentesPCPD_Mac();
    asignarEventosPCPD_Mac();    
    iniciarPCPD_Mac();
}

function crearComponentesPCPD_Mac(){
    $("#btnBuscarPCPD_Mac").button();
    estilizaBoton("#btnBuscarPCPD_Mac", BTN.BUSCAR);
    $("#btnAceptaPCPD_Mac").button();
    estilizaBoton("#btnAceptaPCPD_Mac", BTN.ACEPTAR);
    $("#btnCerrarPCPD_Mac").button();
    estilizaBoton("#btnCerrarPCPD_Mac", BTN.CANCELAR);
    $("#btnNuevoPCPD_Mac").button();
    estilizaBoton("#btnNuevoPCPD_Mac", BTN.NUEVO);
    
    crearDialogMensajeConfirmacion("#dialog-confirmaParametrosPCPD_Mac",null,
        function(){
            confirmarParametrosPCPD_Mac();
        },
        null ,"&#191; DESA AUTORIZAR LA MODIFICACI\xD3N DE PARAMETROS PARA CONVENIO POR DEUDA ?" );
        
    crearDialogMensajeConfirmacion("#dialog-CancelarPCPD_Mac", null, function(){
        cerrarPestania();
    }, null,"&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A PARAMETRIZAR CONVENIO POR DEUDA ?");    
}

function asignarEventosPCPD_Mac(){
    $("#btnBuscarPCPD_Mac").click(function(){        
        setMensaje("#mensajePCPD_Mac","","");
        if($("#txtNumInscripcionPCPD_Mac").val().length==0){
            setMensaje("#mensajePCPD_Mac","INGRESE N\xDAMERO DE INSCRIPCI\xD3N",3);
            $("#txtNumInscripcionPCPD_Mac").focus();
            return;
        }else{
            buscarSuministroPCPD_Mac();            
        }      
    });
    $("#btnAceptaPCPD_Mac").click(function(){
        evaluarConfirmacionParametrosPCPD_Mac();
    });
    
    $("#btnCerrarPCPD_Mac").click(function(){
        $("#dialog-CancelarPCPD_Mac").dialog("open");
    });
    
    saltoSiguiente("#txtNumInscripcionPCPD_Mac","#btnBuscarPCPD_Mac", 'num');
    
    buscaEscogeSuministro({
        input:"#txtNumInscripcionPCPD_Mac",
        btn:"#btnBuscarPCPD_Mac"
    });
}

function buscarSuministroPCPD_Mac(){
    var exito = false;
    var numInscripcion = $("#txtNumInscripcionPCPD_Mac").val();
    ajaxGeneral("buscarSuministroParametrizarConvenioPorDeuda.htm",{
        numInscripcion: numInscripcion
    },function(){
        limpiarDatosPCPD_Mac();
        setMensaje("#mensajePCPD_Mac","BUSCANDO SUMINISTRO...",1);        
        adcoui("#btnBuscarPCPD_Mac", false);
        adcoui("#btnAceptaPCPD_Mac", false);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajePCPD_Mac").html(mensaje);
            var data = JSON.parse(datare);            
            llenarDatosPCPD_Mac(data);
            exito = true;            
        },function(mensaje){
            $("#mensajePCPD_Mac").html(mensaje);
        },function(mensaje){
            $("#mensajePCPD_Mac").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajePCPD_Mac").html(mensaje);
    },function(){
        adcoui("#btnBuscarPCPD_Mac", true);        
        adcoui("#btnAceptaPCPD_Mac", exito);
        adco("#rdoInicialPCPD_Mac", exito);
        adco("#rdoCuotasPCPD_Mac", exito);
        adco("#rdoUnReciboPCPD_Mac", exito);
        $("#txtNumInscripcionPCPD_Mac").focus();
    });
}

function limpiarDatosPCPD_Mac(){
//    $("#txtNumInscripcionPCPD_Mac").val("");
    $("#txtInscripcionPCPD_Mac").val("");
    $("#txtTitularSuministroPCPD_Mac").val("");
    $("#txtTipoSuministroPCPD_Mac").val("");
    mdch("#rdoInicialPCPD_Mac", false);
    mdch("#rdoCuotasPCPD_Mac", false);
    mdch("#rdoUnReciboPCPD_Mac", false);
}

function iniciarPCPD_Mac(){
    $("#txtNumInscripcionPCPD_Mac").focus();
    adcoui("#btnAceptaPCPD_Mac", false);
    adco("#rdoInicialPCPD_Mac", false);
    adco("#rdoCuotasPCPD_Mac", false);
    adco("#rdoUnReciboPCPD_Mac", false);
}

function llenarDatosPCPD_Mac(data){
    $("#txtInscripcionPCPD_Mac").val(data.numInscripcion);
    $("#txtTitularSuministroPCPD_Mac").val(data.titular);
    $("#txtTipoSuministroPCPD_Mac").val(data.tipoSuministro);
    mdch("#rdoInicialPCPD_Mac", data.flagAutorizaCuotaInicial);
    mdch("#rdoCuotasPCPD_Mac", data.flagAutorizaNumeroCuotas);
    mdch("#rdoUnReciboPCPD_Mac", data.flagPermiteUnRecibo);
}

function evaluarConfirmacionParametrosPCPD_Mac(){
    if(!$("#rdoInicialPCPD_Mac").is(":checked") && !$("#rdoCuotasPCPD_Mac").is(":checked") && !$("#rdoUnReciboPCPD_Mac").is(":checked")){
        setMensaje("#mensajePCPD_Mac","DEBE SELECCIONAR AL MENOS UN PAR\xC1METRO",3);
    }else{
        $("#dialog-confirmaParametrosPCPD_Mac").dialog("open");
    }
}

function confirmarParametrosPCPD_Mac(){
    var numInscripcion = $("#txtInscripcionPCPD_Mac").val();
    var exito = false;
    ajaxGeneral("parametrizarConvenioPorDeuda.htm",{
        numInscripcion: numInscripcion,
        flagAutorizaCuotaInicial: valch("#rdoInicialPCPD_Mac"),
        flagAutorizaNumeroCuotas: valch("#rdoCuotasPCPD_Mac"),
        flagPermiteUnRecibo: valch("#rdoUnReciboPCPD_Mac")
    },function(){
        setMensaje("#mensajePCPD_Mac","AUTORIZANDO LOS CAMBIOS...",1);        
        adcoui("#btnBuscarPCPD_Mac", false);
        adcoui("#btnAceptaPCPD_Mac", false);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajePCPD_Mac").html(mensaje);            
            exito = true;
        },function(mensaje){
            $("#mensajePCPD_Mac").html(mensaje);
        },function(mensaje){
            $("#mensajePCPD_Mac").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajePCPD_Mac").html(mensaje);
    },function(){                
        $("#txtNumInscripcionPCPD_Mac").focus();
        adcoui("#btnBuscarPCPD_Mac", true);
        adcoui("#btnAceptaPCPD_Mac", !exito);
    });
}