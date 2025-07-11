/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var flagFacturacionAAF_Cob = false;
var tipoSuministroAAF_Cob;
var UNIFAMILIAR = 1;
var MULTIFAMILIAR_P = 2;
var MULTIFAMILIAR_AC = 3;
var MULTIFAMILIAR_S = 4;
function after_ready_anular_facturacion(){
    asigna_eventos_AAF_Cob();
    habilitarComponentesAAF_Cob(false);
}
function asigna_eventos_AAF_Cob(){
    $("#txtNumInscripcionAAF_Cob").focus();
    $("#btnBuscarAAF_Cob").button();
    $("#btnAnulaFacturacio0nAAF_Cob").button();
    estilizaBoton("#btnBuscarAAF_Cob", BTN.BUSCAR);
    estilizaBoton("#btnAnulaFacturacio0nAAF_Cob", BTN.ELIMINAR);    
   
    saltoSiguiente("#txtNumInscripcionAAF_Cob", "#btnBuscarAAF_Cob", 'num');
    saltoSiguiente("#txtObservacionesAAF_Cob", "#btnAnulaFacturacio0nAAF_Cob");
  
    $("#btnBuscarAAF_Cob").click(function(){
        var prueba = [{
            id:"#txtNumInscripcionAAF_Cob",
            descripcion:"N&uacute;mero_Inscripci&oacute;n"
        }];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeAAF_Cob").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            buscarSuministroAnularFacturacion();
        }
    });
    $("#btnAnulaFacturacio0nAAF_Cob").click(function(){
        if(isNotVacio($("#txtObservacionesAAF_Cob").val())){
            $("#dialog-ConfirmarAnularFacturacionAAF_Cob").dialog("open");        
        }else{
            setMensaje("#mensajeAAF_Cob", "FALTA INDICAR LAS OBSERVACIONES. POR FAVOR COMPLETE LOS DATOS.", MSG.FRACASO);
            $("#txtObservacionesAAF_Cob").focus();
        }        
    });
    buscaEscogeSuministro({
        input:'#txtNumInscripcionAAF_Cob',
        btn:'#btnBuscarAAF_Cob'
    });
    crearDialogMensajeConfirmacion("#dialog-ConfirmarAnularFacturacionAAF_Cob", null,
        function(){           
            modificaSuministroFlagFacturacion();      
        },
        null,
        "&#191; DESEA MODIFICAR FACTURACI&Oacute;N DEL SUMINISTRO?"); 
        
    buscaEscogeSuministro({
        input:'txtNumInscripcionAPJ_Cob',
        btn:'btnBuscarAAF_Cob'
    });
}

function buscarSuministroAnularFacturacion(){
    var data = {
        num_inscripcion : $("#txtNumInscripcionAAF_Cob").val()
    };
    var exito = false;
    ajaxGeneral("buscarSuministroActivarDesactivarFacturacion.htm", data, function(){
        setMensaje("#mensajeAAF_Cob","BUSCANDO...",1);
        $("#btnBuscarAAF_Cob").button("option","disabled",true);        
        $("#txtNumInscripcionAAF_Cob").attr("disabled", true);
        $("#btnBuscarAAF_Cob").blur();
        limpiarDatosAAF_Cob();
        estilizaBoton("#btnAnulaFacturacio0nAAF_Cob", BTN.ELIMINAR); 
        $("#btnAnulaFacturacio0nAAF_Cob span").text("CORTAR/ACTIVAR FACTURACI&Oacute;N");
        habilitarComponentesAAF_Cob(false);
    }, function(datar){                    
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data);   
            var dataSuministroHeader = datat.toSuministroHeader;
            llenarDatosHeaderAAF_Cob(dataSuministroHeader);
            flagFacturacionAAF_Cob = datat.flagFacturacion;            
            $("#mensajeAAF_Cob").html(msg);  
            $("#btnBuscarAAF_Cob").button("option","disabled",false);
            $("#btnAnulaFacturacio0nAAF_Cob").button("option","disabled",false);
            if(flagFacturacionAAF_Cob){
                estilizaBoton("#btnAnulaFacturacio0nAAF_Cob", BTN.ELIMINAR); 
                $("#btnAnulaFacturacio0nAAF_Cob span").text("CORTAR FACTURACION");
                setMensaje("#txtTipoFacturacionAAF_Cob", "ACTIVADA", 1);
                if(dataSuministroHeader.idTipoSuministro == MULTIFAMILIAR_P){
                    $("#mensajeMFPAAF_Cob").html(estableceMensajeModificaPrincipal("CORTA"));  
                }
            }else{
                estilizaBoton("#btnAnulaFacturacio0nAAF_Cob", BTN.ACEPTAR); 
                $("#btnAnulaFacturacio0nAAF_Cob span").text("ACTIVAR FACTURACION");
                setMensaje("#txtTipoFacturacionAAF_Cob", "CORTADA", 3);
                if(dataSuministroHeader.idTipoSuministro == MULTIFAMILIAR_P){
                    $("#mensajeMFPAAF_Cob").html(estableceMensajeModificaPrincipal("ACTIVA"));  
                }
            }
            $("#txtNumInscripcionAAF_Cob").attr("disabled", false);              
            exito = true;
        }, function(msg){
            $("#mensajeAAF_Cob").html(msg);           
            $("#txtNumInscripcionAAF_Cob").attr("disabled", false);            
        }, function(msg){
            $("#mensajeAAF_Cob").html(msg);    
            $("#txtNumInscripcionAAF_Cob").attr("disabled", true);
        });        
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensajeAAF_Cob").html("<span class='lbFracaso'> "+textStatus+"</span>");
    }, function(){
        $("#btnBuscarAAF_Cob").button("option","disabled",false);
        habilitarComponentesAAF_Cob(exito);
        if(exito){
            $("#txtObservacionesAAF_Cob").focus();
        }else{
            $("#txtNumInscripcionAAF_Cob").focus();
        }
    });
}
function estableceMensajeModificaPrincipal(tipoAccion){
    return "EL SUMINISTRO ES MULTIFAMILIAR PRINCIPAL, SI "+tipoAccion+" LA FACTURACI&Oacute;N ESTO TAMBI&Eacute;N AFECTAR&Aacute; A LOS SUMINISTROS SECUNDARIOS.";
}
function modificaSuministroFlagFacturacion(){
    var data = {
        num_inscripcion : $("#txtNumInscripAAF_Cob").val(),
        flag_facturacion : flagFacturacionAAF_Cob,
        observaciones: $("#txtObservacionesAAF_Cob").val().trim()
    };
    ajaxGeneral("modificaSuministroFlagFacturacion.htm", data, function(){
        setMensaje("#mensajeAAF_Cob","MODIFICANDO...",1);
        $("#btnBuscarAAF_Cob").button("option","disabled",true);        
        $("#txtNumInscripcionAAF_Cob").attr("disabled", true);
        $("#btnBuscarAAF_Cob").blur();
        habilitarComponentesAAF_Cob(false);
    }, function(datar){                    
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensajeAAF_Cob").html(msg);
            $("#txtNumInscripcionAAF_Cob").attr("disabled", false);
            $("#txtNumInscripcionAAF_Cob").focus();  
            $("#btnBuscarAAF_Cob").button("option","disabled",false);
            estilizaBoton("#btnAnulaFacturacio0nAAF_Cob", BTN.ELIMINAR); 
            $("#btnAnulaFacturacio0nAAF_Cob span").text("CORTAR/ACTIVAR FACTURACI&Oacute;N");
        }, function(msg){
            $("#mensajeAAF_Cob").html(msg);           
            $("#txtNumInscripcionAAF_Cob").attr("disabled", false);
            $("#txtNumInscripcionAAF_Cob").focus();  
        }, function(msg){
            $("#mensajeAAF_Cob").html(msg);  
            $("#txtNumInscripcionAAF_Cob").attr("disabled", true);
        });        
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensajeAAF_Cob").html("<span class='lbFracaso'> "+textStatus+"</span>");
    }, function(){
        $("#btnBuscarAAF_Cob").button("option","disabled",false);
    });
}
function llenarDatosHeaderAAF_Cob(dataHeader){
    $("#txtNumInscripAAF_Cob").val(dataHeader.numInscripcion);
    $("#txtNombreAAF_Cob").val(dataHeader.nombreCliente);
    $("#txtDirAAF_Cob").val(dataHeader.direccionPredio);
    $("#txtCodCatAAF_Cob").val(dataHeader.codCatastral);    
    $("#txtTipoSuministroAAF_Cob").val(dataHeader.descTipoSuministro);
}
function limpiarDatosAAF_Cob(){
    $("#mensajeMFPAAF_Cob").html("");
    $("#txtNumInscripAAF_Cob").val('');
    $("#txtNombreAAF_Cob").val('');
    $("#txtDirAAF_Cob").val('');
    $("#txtCodCatSC_Cob").val('');
    $("#txtCodCatAAF_Cob").val('');
    $("#txtTipoFacturacionAAF_Cob").html("");
    $("#txtTipoSuministroAAF_Cob").val("");
    $("#txtObservacionesAAF_Cob").val("");  
}

function habilitarComponentesAAF_Cob(modo){
    adco("#txtObservacionesAAF_Cob", modo);
    adcoui("#btnAnulaFacturacio0nAAF_Cob", modo);
}