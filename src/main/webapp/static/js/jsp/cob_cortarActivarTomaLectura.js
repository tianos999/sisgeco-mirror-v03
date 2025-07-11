/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var flagTomaLecturaCATL_Cob = false;
var tipoSuministroCATL_Cob;
var UNIFAMILIAR = 1;
var MULTIFAMILIAR_P = 2;
var MULTIFAMILIAR_AC = 3;
var MULTIFAMILIAR_S = 4;
function after_ready_cortar_anular_toma_lectura(){
    asigna_eventos_CATL_Cob();
}
function asigna_eventos_CATL_Cob(){
    $("#txtNumInscripcionCATL_Cob").focus();
    $("#btnBuscarCATL_Cob").button();
    $("#btnCortarActivarTomaLecturaCATL_Cob").button();
    $("#btnCortarActivarTomaLecturaCATL_Cob").button("option","disabled",true);
    adco("#txtMotivoCATL_Cob", false);
    estilizaBoton("#btnBuscarCATL_Cob", BTN.BUSCAR);
    estilizaBoton("#btnCortarActivarTomaLecturaCATL_Cob", BTN.ELIMINAR);    
   
    saltoSiguiente("#txtNumInscripcionCATL_Cob", "#btnBuscarCATL_Cob", 'num');
    saltoSiguiente("#txtMotivoCATL_Cob", "#btnCortarActivarTomaLecturaCATL_Cob");
    
    buscaEscogeSuministro({
        input:'#txtNumInscripcionCATL_Cob',
        btn:'#btnBuscarCATL_Cob'
    });
    
    $("#btnBuscarCATL_Cob").click(function(){
        var prueba = [{
            id:"#txtNumInscripcionCATL_Cob",
            descripcion:"N&uacute;mero_Inscripci&oacute;n"
        }];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeCATL_Cob").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            buscarSuministroCATL_Cob();
        }
    });
    $("#btnCortarActivarTomaLecturaCATL_Cob").click(function () {
        if (isNotVacio($("#txtMotivoCATL_Cob").val())) {
            $("#dialog-ConfirmarCATL_Cob").dialog("open");
        } else {
            setMensaje("#mensajeMFPCATL_Cob", "FALTA INDICAR EL MOTIVO DE " + (flagTomaLecturaCATL_Cob ? "ACTIVACI\xD3N" : "CORTE") + " DE TOMA DE LECTURA", MSG.FRACASO);
            $("#txtMotivoCATL_Cob").focus();
        }
    });
    
    crearDialogMensajeConfirmacion("#dialog-ConfirmarCATL_Cob", null,
        function(){           
            modificaSuministroFlagTomaLectura();      
        },
        null,
        "&#191; DESEA MODIFICAR FACTURACI&Oacute;N DEL SUMINISTRO?"); 
}

function buscarSuministroCATL_Cob(){
    var data = {
        num_inscripcion : $("#txtNumInscripcionCATL_Cob").val()
    }    
    ajaxGeneral("buscarSuministroCortarActivarTomaLectura.htm", data, function(){
        setMensaje("#mensajeCATL_Cob","BUSCANDO...",1);
        $("#btnBuscarCATL_Cob").button("option","disabled",true);
        $("#btnCortarActivarTomaLecturaCATL_Cob").button("option","disabled",true);
        adco("#txtMotivoCATL_Cob", false);
        $("#txtNumInscripcionCATL_Cob").attr("disabled", true);
        $("#btnBuscarCATL_Cob").blur();
        limpiarDatosCATL_Cob();
        estilizaBoton("#btnCortarActivarTomaLecturaCATL_Cob", BTN.ELIMINAR); 
        $("#btnCortarActivarTomaLecturaCATL_Cob span").text("CORTAR/ACTIVAR TOMA LECTURA");
    }, function(datar){                    
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data);   
            var dataSuministroHeader = datat.toSuministroHeader;
            llenarDatosHeaderCATL_Cob(dataSuministroHeader);
            flagTomaLecturaCATL_Cob = datat.flagTomaLectura;            
            $("#mensajeCATL_Cob").html(msg);  
            $("#btnBuscarCATL_Cob").button("option","disabled",false);
            $("#btnCortarActivarTomaLecturaCATL_Cob").button("option","disabled",false);
            adco("#txtMotivoCATL_Cob", true);
            if(!flagTomaLecturaCATL_Cob){
                estilizaBoton("#btnCortarActivarTomaLecturaCATL_Cob", BTN.ELIMINAR); 
                $("#btnCortarActivarTomaLecturaCATL_Cob span").text("CORTAR TOMA LECTURA");
                setMensaje("#txtTipoFacturacionCATL_Cob", "ACTIVADA", 1);
                $("#txtTipoFacturacionCATL_Cob")
                if(dataSuministroHeader.idTipoSuministro == MULTIFAMILIAR_P){
                    $("#mensajeMFPCATL_Cob").html(estableceMensajeModificaPrincipal_CATL_Cob("CORTA"));  
                }
                $("#desc_lblMotivoCATL_Cob").html("(*) MOTIVO DE CORTE");
            }else{
                estilizaBoton("#btnCortarActivarTomaLecturaCATL_Cob", BTN.ACEPTAR); 
                $("#btnCortarActivarTomaLecturaCATL_Cob span").text("ACTIVAR TOMA LECTURA");
                setMensaje("#txtTipoFacturacionCATL_Cob", "CORTADA", 3);
                if(dataSuministroHeader.idTipoSuministro == MULTIFAMILIAR_P){
                    $("#mensajeMFPCATL_Cob").html(estableceMensajeModificaPrincipal_CATL_Cob("ACTIVA"));  
                }
                $("#desc_lblMotivoCATL_Cob").html("(*) MOTIVO DE ACTIVACI&Oacute;N");
            }
            $("#txtNumInscripcionCATL_Cob").attr("disabled", false);
            $("#txtMotivoCATL_Cob").focus();  
            
        }, function(msg){
            $("#mensajeCATL_Cob").html(msg);           
            $("#txtNumInscripcionCATL_Cob").attr("disabled", false);
            $("#txtNumInscripcionCATL_Cob").focus();  
        }, function(msg){
            $("#mensajeCATL_Cob").html(msg);    
            $("#txtNumInscripcionCATL_Cob").attr("disabled", true);
        });        
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensajeCATL_Cob").html("<span class='lbFracaso'> "+textStatus+"</span>");
    }, function(){
        $("#btnBuscarCATL_Cob").button("option","disabled",false);
    });
}
function estableceMensajeModificaPrincipal_CATL_Cob(tipoAccion){
    return "EL SUMINISTRO ES MULTIFAMILIAR PRINCIPAL, SI "+tipoAccion+" LA FACTURACI&Oacute;N ESTO TAMBI&Eacute;N AFECTAR&Aacute; A LOS SUMINISTROS SECUNDARIOS..";
}
function modificaSuministroFlagTomaLectura(){
    var data = {
        num_inscripcion : $("#txtNumInscripCATL_Cob").val(),
        flagTomaLectura : !flagTomaLecturaCATL_Cob,
        motivo: $("#txtMotivoCATL_Cob").val()
    };
    ajaxGeneral("modificaSuministroFlagTomaLectura.htm", data, function(){
        setMensaje("#mensajeCATL_Cob","MODIFICANDO...",1);
        $("#btnBuscarCATL_Cob").button("option","disabled",true);
        $("#btnCortarActivarTomaLecturaCATL_Cob").button("option","disabled",true);
        adco("#txtMotivoCATL_Cob", false);
        $("#txtNumInscripcionCATL_Cob").attr("disabled", true);
        $("#btnBuscarCATL_Cob").blur();
    }, function(datar){                    
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensajeCATL_Cob").html(msg);
            $("#txtNumInscripcionCATL_Cob").attr("disabled", false);
            $("#txtNumInscripcionCATL_Cob").focus();  
            $("#btnBuscarCATL_Cob").button("option","disabled",false);
            estilizaBoton("#btnCortarActivarTomaLecturaCATL_Cob", BTN.ELIMINAR); 
            $("#btnCortarActivarTomaLecturaCATL_Cob span").text("CORTAR/ACTIVAR TOMA LECTURA");
        }, function(msg){
            $("#mensajeCATL_Cob").html(msg);           
            $("#txtNumInscripcionCATL_Cob").attr("disabled", false);
            $("#txtNumInscripcionCATL_Cob").focus();  
        }, function(msg){
            $("#mensajeCATL_Cob").html(msg);  
            $("#txtNumInscripcionCATL_Cob").attr("disabled", true);
        });        
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensajeCATL_Cob").html("<span class='lbFracaso'> "+textStatus+"</span>");
    }, function(){
        $("#btnBuscarCATL_Cob").button("option","disabled",false);
    });
}
function llenarDatosHeaderCATL_Cob(dataHeader){
    $("#txtNumInscripCATL_Cob").val(dataHeader.numInscripcion);
    $("#txtNombreCATL_Cob").val(dataHeader.nombreCliente);
    $("#txtDirCATL_Cob").val(dataHeader.direccionPredio);
    $("#txtCodCatCATL_Cob").val(dataHeader.codCatastral);    
    $("#txtTipoSuministroCATL_Cob").val(dataHeader.descTipoSuministro);
}
function limpiarDatosCATL_Cob(){
    $("#mensajeMFPCATL_Cob").html("");
    $("#txtNumInscripCATL_Cob").val('');
    $("#txtNombreCATL_Cob").val('');
    $("#txtDirCATL_Cob").val('');
    $("#txtCodCatSC_Cob").val('');
    $("#txtCodCatCATL_Cob").val('');
    $("#txtTipoFacturacionCATL_Cob").html("");
    $("#txtTipoSuministroCATL_Cob").val("");
    $("#txtMotivoCATL_Cob").val(""); 
}