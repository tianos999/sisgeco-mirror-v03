function inicializar_mac_mantenimientoBasesVentaDetalle(){  
    $("#btnGuardarMBVD_Mac").click(function(){        
        var data = [
        {
            id:"#txtDescripcionMBVD_Mac",
            descripcion:"DESCRIPCI\xD3N"
        },

        {
            id:"#txtPrecioMBVD_Mac",
            descripcion:"Costo"
        }
        ];
        
        var mensaje = evaluarCamposVacios(data);
        if($.trim(mensaje).length!=0){  
            $("#mensajeMBVD_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        }
        else{            
            $("#dialog-ConfirmaGuardarMBVD_Mac").dialog("open");                         
        }
    });    
    
    $("#btnCancelarMBVD_Mac").click(function(){
        cerrarPestania();
    });
    $("#btnRegresarMBVD_Mac").click(function(){        
        cargaDinamicoComercial($("#idFlujoMBVD_Mac").val(),"atras","#divMBVD_Mac",{});        
    });
    evaluarCHKHabilitadoMBVD_Mac();
    
}
function cargarComponentesMBVD_Mac(){
    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarMBVD_Mac", null,
        function(){
            guardarBaseVentaMBVD_Mac();
        },null,"&#191; DESEA GUARDAR LA BASE EN VENTA ?");

    $("#btnGuardarMBVD_Mac").button();       
    $("#btnCancelarMBVD_Mac").button();
    $("#btnRegresarMBVD_Mac").button();
    estilizaBoton("#btnGuardarMBVD_Mac", BTN.GUARDAR);
    estilizaBoton("#btnRegresarMBVD_Mac", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnCancelarMBVD_Mac", BTN.CANCELAR);    
   
    saltoSiguiente("#txtDescripcionMBVD_Mac", "#txtPrecioMBVD_Mac");
    saltoSiguiente("#txtPrecioMBVD_Mac", "#chkHabilitadoMBVD_Mac",'num',2);
    saltoSiguiente("#chkHabilitadoMBVD_Mac", "#btnGuardarMBVD_Mac");   
}

function guardarBaseVentaMBVD_Mac(){    
    ajaxGeneral("guardarBaseVenta.htm", {        
        idBase:($("#txtIdBaseMBVD_Mac").val()=="POR GENERAR")?"-1":$("#txtIdBaseMBVD_Mac").val(),
        descripcion:$("#txtDescripcionMBVD_Mac").val().toUpperCase(),
        costo:$("#txtPrecioMBVD_Mac").val(),
        habilitado:valch("#chkHabilitadoMBVD_Mac")
    }, function(){
        adcoui("#btnGuardarMBVD_Mac", false);
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(msg,datat){
                $("#txtIdBaseMBVD_Mac").val(datat);
                $("#mensajeMBVD_Mac").html(msg);
                setTimeout(function(){
                    $("#btnRegresarMBVD_Mac").click();   
                },T_NORMAL);
            }, function(msg){
                $("#mensajeMBVD_Mac").html(msg);
                adcoui("#btnGuardarMBVD_Mac", true);
            },  function(msg){
                $("#mensajeMBVD_Mac").html(msg);
                adcoui("#btnGuardarMBVD_Mac", true);
            });        
    }, function(){
        adcoui("#btnGuardarMBVD_Mac", true);
    }, function(){},false);
   
}

function after_ready_mac_mantenimientoBasesVentaDetalle(){
    cargarComponentesMBVD_Mac();
}

function evaluarCHKHabilitadoMBVD_Mac(){    
    var ischk = valch("#chkHabilitadoMBVD_Mac");
    var mensaje = "NO";
    if(ischk === true){
        mensaje = "SI";
    }
    $("#idHabilitadoMBVD_Mac").html(mensaje);
}