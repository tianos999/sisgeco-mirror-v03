/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_parametros_criticas_MPC_Med(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito){
    crearComponentesMPC_Med(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito);
    asignaEventosMPC_Med();
}
function crearComponentesMPC_Med(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito){
    $("#btn_BuscarMPC_Med").button();
    $("#btn_GenerarCriticaMPC_Med").button();
    $("#btn_EliminarCriticaMPC_Med").button();  
    
    estilizaBoton("#btn_BuscarMPC_Med",BTN.BUSCAR);
    estilizaBoton("#btn_GenerarCriticaMPC_Med",BTN.GUARDAR);
    estilizaBoton("#btn_EliminarCriticaMPC_Med",BTN.ELIMINAR);
    
    carga_Prov_Dist_Sec_Busca_MPC_Med(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito); 
    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarMPC_Med",null,function(){
        guardarParametrosCriticaMPC_Med();
    }, null, "&#191;EST&Aacute; SEGURO DE REALIZAR GUARDAR LOS PAR&Aacute;METROS DE CR&Iacute;TICA?"); 
    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaEliminarMPC_Med",null,function(){
        eliminarParametrosCriticaMPC_Med()
    }, null, "&#191;EST&Aacute; SEGURO DE ELIMINAR GUARDAR LOS PAR&Aacute;METROS DE CR&Iacute;TICA?");  
    
}
function asignaEventosMPC_Med(){
    saltoSiguiente("#txtPorcD1_MPC_Med", "#txtPorcD2_MPC_Med", "num");
    saltoSiguiente("#txtPorcD2_MPC_Med", "#txtPorcCOM_MPC_Med", "num");
    saltoSiguiente("#txtPorcCOM_MPC_Med", "#txtPorcIN_MPC_Med", "num");
    saltoSiguiente("#txtPorcIN_MPC_Med", "#txtPorcES_MPC_Med", "num");
    saltoSiguiente("#txtPorcES_MPC_Med", "#txtPorcSOC_MPC_Med", "num");
    saltoSiguiente("#txtPorcSOC_MPC_Med", "#btn_GenerarCriticaMPC_Med", "num");

    $("#btn_BuscarMPC_Med").click(function(){
        var comCampos = [
        {
            id:"#txtIdProvinciaMPC_Med", 
            descripcion:"PROVINCIA"
        },

        {
            id:"#txtIdDistritoMPC_Med", 
            descripcion:"DISTRITO"
        },     

        {
            id:"#txtIdCicloMPC_Med", 
            descripcion:"CICLO"
        }

        ];
        var mensaje = evaluarCamposVacios(comCampos);
        if($.trim(mensaje).length!=0){
            setMensaje("#mensajeMPC_Med","CAMPOS FALTANTES: "+mensaje ,3);        
        }else{
            buscarParametrosCriticaMPC_Med();
        }
       
    });
    
    
    $("#btn_GenerarCriticaMPC_Med").click(function(){
        var comCampos = [
        {
            id:"#txtIdProvinciaMPC_Med", 
            descripcion:"PROVINCIA"
        },

        {
            id:"#txtIdDistritoMPC_Med", 
            descripcion:"DISTRITO"
        },     

        {
            id:"#txtIdCicloMPC_Med", 
            descripcion:"CICLO"
        },
        {
            id:"#txtPorcD1_MPC_Med", 
            descripcion:"DOMESTICA_I"
        },
        {
            id:"#txtPorcD2_MPC_Med", 
            descripcion:"DOMESTICA_II"
        },
        {
            id:"#txtPorcCOM_MPC_Med", 
            descripcion:"COMERCIAL"
        },
        {
            id:"#txtPorcIN_MPC_Med", 
            descripcion:"INDUSTRIAL"
        },
        {
            id:"#txtPorcES_MPC_Med", 
            descripcion:"ESTATAL"
        },
        {
            id:"#txtPorcSOC_MPC_Med", 
            descripcion:"SOCIAL"
        }
        ];
        var mensaje = evaluarCamposVacios(comCampos);
        if($.trim(mensaje).length!=0){
            setMensaje("#mensajeMPC_Med","CAMPOS FALTANTES: "+mensaje ,3);        
        }else{
            $("#dialog-ConfirmaGuardarMPC_Med").dialog("open");
        }
       
    });
    
    $("#btn_EliminarCriticaMPC_Med").click(function(){
        var comCampos = [
        {
            id:"#txtIdProvinciaMPC_Med", 
            descripcion:"PROVINCIA"
        },

        {
            id:"#txtIdDistritoMPC_Med", 
            descripcion:"DISTRITO"
        },     

        {
            id:"#txtIdCicloMPC_Med", 
            descripcion:"CICLO"
        }

        ];
        var mensaje = evaluarCamposVacios(comCampos);
        if($.trim(mensaje).length!=0){
            setMensaje("#mensajeMPC_Med","CAMPOS FALTANTES: "+mensaje ,3);        
        }else{
            $("#dialog-ConfirmaEliminarMPC_Med").dialog("open");
        }
       
    });
}
function carga_Prov_Dist_Sec_Busca_MPC_Med(generalListaProvincias,generalUsuarioProvincia,generalUsuarioDistrito) {    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : generalListaProvincias,
        usuarioProvincia : generalUsuarioProvincia,
        usuarioDistrito: generalUsuarioDistrito,
        idCompProvincia : "#txtIdProvinciaMPC_Med",
        descCompProvincia : "#txtDescProvinciaMPC_Med",
        idCompDistrito : "#txtIdDistritoMPC_Med",
        descCompDistrito : "#txtDescDistritoMPC_Med",         
        idCompSiguiente: "#txtIdCicloMPC_Med",
        funcionDistrito : funcionDistritoAutoCompMPC_Med
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionDistritoAutoCompMPC_Med(idProvincia){
    return function(idDistrito){                
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloMPC_Med", "#txtDescCicloMPC_Med", "#btn_BuscarMPC_Med",null, false);
    };
}
function buscarParametrosCriticaMPC_Med(){
    var data = {
        idProvincia : $("#txtIdProvinciaMPC_Med").val(),
        idDistrito : $("#txtIdDistritoMPC_Med").val(),
        idCiclo : $("#txtIdCicloMPC_Med").val()
    }
    ajaxGeneral("buscarParametrosCriticasDefault.htm",data,function(){
        $("#mensajeMPC_Med").html("<span class='lbinfo'>BUSCANDO PAR&Aacute;METROS DE CR&Iacute;TICA</span>");
        $("#btn_BuscarMPC_Med").button("option","disabled",true);
        $("#btn_BuscarMPC_Med").button("option","disabled",true);
        $("#btn_EliminarCriticaMPC_Med").button("option","disabled",true);  
        limpiaParametrosMPC_Med();
    },function(datar){
        ejecutarSuccessDefault(datar,function(msg,data){
            var datare = JSON.parse(data);
            $("#mensajeMPC_Med").html(msg);            
            $("#btn_EliminarCriticaMPC_Med").button("option","disabled",false);            
            $("#txtPorcD1_MPC_Med").val(datare.porcDomI);
            $("#txtPorcD2_MPC_Med").val(datare.porcDomII);
            $("#txtPorcCOM_MPC_Med").val(datare.porcComercial);
            $("#txtPorcIN_MPC_Med").val(datare.porcIndustrial);
            $("#txtPorcES_MPC_Med").val(datare.porcEstatal);
            $("#txtPorcSOC_MPC_Med").val(datare.porcSocial);
            
        },function(msg){
             
            setMensaje("#mensajeMPC_Med", "INGRESE LOS PAR&Aacute;METROS DE CR&Iacute;TICA", 1);
            
          
        },function(msg){
            $("#mensajeMPC_Med").html(msg);
        //gotoHead()
        })
    },function(){
        
        },function(){
            habilitaParametrosMPC_Med(true);
            $("#btn_BuscarMPC_Med").button("option","disabled",false);
            $("#btn_GenerarCriticaMPC_Med").button("option","disabled",false);
            $("#txtPorcD1_MPC_Med").focus();
        },true);
}

function guardarParametrosCriticaMPC_Med(){
    var data = {
        idProvincia : $("#txtIdProvinciaMPC_Med").val(),
        idDistrito : $("#txtIdDistritoMPC_Med").val(),
        idCiclo : $("#txtIdCicloMPC_Med").val(),
        porcDomI : $("#txtPorcD1_MPC_Med").val(),
        porcDomII : $("#txtPorcD2_MPC_Med").val(),
        porcComercial : $("#txtPorcCOM_MPC_Med").val(),
        porcIndustrial : $("#txtPorcIN_MPC_Med").val(),
        porcEstatal : $("#txtPorcES_MPC_Med").val(),
        porcSocial : $("#txtPorcSOC_MPC_Med").val()
    }
    ajaxGeneral("guardarParametrosCriticasDefault.htm",data,function(){
        $("#mensajeMPC_Med").html("<span class='lbinfo'>GUARDANDO PAR&Aacute;METROS DE CR&Iacute;TICA</span>");
        $("#btn_BuscarMPC_Med").button("option","disabled",true);
        $("#btn_GenerarCriticaMPC_Med").button("option","disabled",true);
        $("#btn_EliminarCriticaMPC_Med").button("option","disabled",true);
        
    },function(datar){
        ejecutarSuccessDefault(datar,function(msg,data){
            $("#mensajeMPC_Med").html(msg);        
            
        },function(msg){             
            $("#mensajeMPC_Med").html(msg);
            
          
        },function(msg){
            $("#mensajeMPC_Med").html(msg);
        //gotoHead()
        })
    },function(){},function(){
        $("#btn_BuscarMPC_Med").button("option","disabled",false);
        $("#btn_GenerarCriticaMPC_Med").button("option","disabled",false);
        $("#txtPorcD1_MPC_Med").focus();
    },true);
}
function eliminarParametrosCriticaMPC_Med(){
    var data = {
        idProvincia : $("#txtIdProvinciaMPC_Med").val(),
        idDistrito : $("#txtIdDistritoMPC_Med").val(),
        idCiclo : $("#txtIdCicloMPC_Med").val()
    }
    ajaxGeneral("eliminarParametrosCriticasDefault.htm",data,function(){
        $("#mensajeMPC_Med").html("<span class='lbinfo'>ELIMINANDO PAR&Aacute;METROS DE CR&Iacute;TICA</span>");
        $("#btn_BuscarMPC_Med").button("option","disabled",true);
        $("#btn_GenerarCriticaMPC_Med").button("option","disabled",true);
        $("#btn_EliminarCriticaMPC_Med").button("option","disabled",true);
        limpiaParametrosMPC_Med();
        habilitaParametrosMPC_Med(false);
    },function(datar){
        ejecutarSuccessDefault(datar,function(msg,data){
            $("#mensajeMPC_Med").html(msg);       
        },function(msg){             
            $("#mensajeMPC_Med").html(msg);           
          
        },function(msg){
            $("#mensajeMPC_Med").html(msg);
        //gotoHead()
        })
    },function(){},function(){
        $("#btn_BuscarMPC_Med").button("option","disabled",false);
    },true);
    
}
function habilitaParametrosMPC_Med(opt){
    $("#txtPorcD1_MPC_Med").attr("disabled",!opt);
    $("#txtPorcD2_MPC_Med").attr("disabled",!opt);
    $("#txtPorcCOM_MPC_Med").attr("disabled",!opt);
    $("#txtPorcIN_MPC_Med").attr("disabled",!opt);
    $("#txtPorcES_MPC_Med").attr("disabled",!opt);
    $("#txtPorcSOC_MPC_Med").attr("disabled",!opt);
}
function limpiaParametrosMPC_Med(){
    $("#txtPorcD1_MPC_Med").val("");
    $("#txtPorcD2_MPC_Med").val("");
    $("#txtPorcCOM_MPC_Med").val("");
    $("#txtPorcIN_MPC_Med").val("");
    $("#txtPorcES_MPC_Med").val("");
    $("#txtPorcSOC_MPC_Med").val("");
}
