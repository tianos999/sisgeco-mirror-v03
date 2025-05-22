/* 
 * @autor pk
 */
function inicializar_mac_mantenimientoServicioDetalle(){    
    saltoSiguiente("#txtDescripcionMSD_Mac", "#txtIdConceptoMSD_Mac");
    saltoSiguiente("#txtIdConceptoMSD_Mac", "#txtIdAreaResponsableMSD_Mac");
    saltoSiguiente("#txtIdAreaResponsableMSD_Mac", "#txtIdTipoClienteMSD_Mac");
    saltoSiguiente("#txtIdTipoClienteMSD_Mac", "#txtIdClaseActividadMSD_Mac");
    saltoSiguiente("#txtIdClaseActividadMSD_Mac", "#txtIdTipoServicioMSD_Mac");
    saltoSiguiente("#txtIdTipoServicioMSD_Mac", "#txtTiempoMSD_Mac");
    saltoSiguiente("#txtTiempoMSD_Mac", "#txtIdUnidMedidaMSD_Mac",'num');
    saltoSiguiente("#txtIdUnidMedidaMSD_Mac", "#txtPrecioMSD_Mac");
    saltoSiguiente("#txtPrecioMSD_Mac", "#chkPagoMSD_Mac",'num',2);    
    saltoSiguiente("#chkPagoMSD_Mac", "#chkInscripcionMSD_Mac");
    saltoSiguiente("#chkInscripcionMSD_Mac", "#chkSolicitudMSD_Mac");
    saltoSiguiente("#chkSolicitudMSD_Mac", "#chkFactibilidadMSD_Mac");
    saltoSiguiente("#chkFactibilidadMSD_Mac", "#chkPresupuestoMSD_Mac");
    saltoSiguiente("#chkPresupuestoMSD_Mac", "#chkSolicitudSimpleMSD_Mac");
    saltoSiguiente("#chkSolicitudSimpleMSD_Mac", "#btnGuardarMSD_Mac");
    
    
    
    $("#btnGuardarMSD_Mac").button();
    $("#btnEliminarMSD_Mac").button();
    $("#btnRegresarMSD_Mac").button();
    estilizaBoton("#btnGuardarMSD_Mac", BTN.GUARDAR);
    estilizaBoton("#btnEliminarMSD_Mac", BTN.ELIMINAR);
    estilizaBoton("#btnRegresarMSD_Mac", BTN.ATRAS_REGRESAR);
    
    $("#btnRegresarMSD_Mac").click(function(){
        cargaDinamicoComercial($("#idFlujoMSD_Mac").val(), "accionAdministrarServicioAtras", "#divPadreMS_Mac", null);
    });
    
    $("#btnGuardarMSD_Mac").click(function(){
        verificarServicioMSD_Mac();
    });
    $("#btnEliminarMSD_Mac").click(function(){
        $("#dialog-ConfirmaEliminarServicioMSD_Mac").dialog("open");
    });
}
function after_ready_mac_mantenimientoServicioDetalle(servicio,lista,servicios){
    cargaDataAutoComp(lista.listaTipoAreaSolicitud, "#txtIdAreaResponsableMSD_Mac", "#txtDescAreaResponsableMSD_Mac","#txtIdTipoClienteMSD_Mac",null, null, "3032");        
    cargaDataAutoComp(lista.listaTipoCliente, "#txtIdTipoClienteMSD_Mac", "#txtDescTipoClienteMSD_Mac","#txtIdClaseActividadMSD_Mac",null, null, "8005");
    cargaDataAutoComp(lista.listaTipoServicio, "#txtIdTipoServicioMSD_Mac", "#txtDescTipoServicioMSD_Mac","#txtTiempoMSD_Mac", null,null, "3006");
    cargaDataAutoComp(lista.listaTipoUnidadMedida, "#txtIdUnidMedidaMSD_Mac", "#txtDescUnidMedidaMSD_Mac","#txtPrecioMSD_Mac",null, null, "3039");
    cargaDataAutoComp(lista.listaTipoClaseActividadServicio, "#txtIdClaseActividadMSD_Mac", "#txtDescClaseActividadMSD_Mac","#txtIdTipoServicioMSD_Mac", 
    function(idTipoClaseActividadServicio) { 
        if(idTipoClaseActividadServicio == "2"){//servicio con costo.
            $("#txtPrecioMSD_Mac").val("-1");
            $("#txtPrecioMSD_Mac").attr("disabled", true);
        }else{
            $("#txtPrecioMSD_Mac").attr("disabled", false);
            $("#txtPrecioMSD_Mac").val("");
        }                
        }
    ,null, "3006");
    cargarListaConceptoMSD_Mac(lista.listaConceptos);
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarServicioMSD_Mac",null,function(){
        guardarServicioMSD_Mac()
    },null, "&#191; ESTA SEGURO QUE DESEA GUARDAR EL SERVICIO ?");    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaEliminarServicioMSD_Mac",null,function(){
        eliminarServicioMSD_Mac()
    }, null, "&#191; ESTA SEGURO QUE DESEA ELIMINAR EL SERVICIO ?");
    if(servicio == ""){
        $("#btnEliminarMSD_Mac").button('option','disabled',true);
    //alert('n');
    }else{
        //alert('nn');
        asignarValorAC("#txtIdAreaResponsableMSD_Mac", "#txtDescAreaResponsableMSD_Mac",servicios.idAreaReponsableT);
        asignarValorAC("#txtIdTipoClienteMSD_Mac", "#txtDescTipoClienteMSD_Mac", servicios.idTipoClienteT);
        asignarValorAC("#txtIdTipoServicioMSD_Mac", "#txtDescTipoServicioMSD_Mac",servicios.idTipoServicioT);
        asignarValorAC("#txtIdUnidMedidaMSD_Mac", "#txtDescUnidMedidaMSD_Mac", servicios.idUnidadMedidaT);
        asignarValorAC("#txtIdClaseActividadMSD_Mac", "#txtDescClaseActividadMSD_Mac", servicios.idClaseActividadT);
//        $("#txtIdUnidMedidaMSD_Mac").val(servicios. idUnidadMedidaT);
        if($.trim(servicios.idConcepto).length!=0)
            asignarValorAC("#txtIdConceptoMSD_Mac", "#txtDescConceptoMSD_Mac", servicios.idConcepto);
    }
    $("#txtDescripcionMSD_Mac").focus();
}

function cargarListaConceptoMSD_Mac(listaConceptos){
    cargaDataAutoComp(listaConceptos, "#txtIdConceptoMSD_Mac", "#txtDescConceptoMSD_Mac","txtIdAreaResponsableMSD_Mac",null, null, null, 
        function(){
        obtenerConceptos("#txtIdConceptoMSD_Mac", "#txtDescConceptoMSD_Mac","txtIdAreaResponsableMSD_Mac");              
    }
    );
}

function eliminarServicioMSD_Mac(){
    var data={
        numServicio:$("#txtNumServicioMSD_Mac").val()
    };
    ajaxGeneral("eliminarServicio.htm", data, function(){
        $("#btnGuardarMSD_Mac").button('option','disabled',true);
        $("#btnEliminarMSD_Mac").button('option','disabled',true);
        $("#btnRegresarMSD_Mac").button('option','disabled',true);
        setMensaje("#mensajeMSD_Mac", "ELIMINANDO...", 1);
    }, function(datar){
        ejecutarSuccessDefault(datar,
            function(mensaje , datar){
                $("#mensajeMSD_Mac").html(mensaje);
                setTimeout(function(){
                    $("#btnRegresarMSD_Mac").click()
                }, T_NORMAL);
            },
            function(mensaje){
                $("#mensajeMSD_Mac").html(mensaje);
            },
            function(mensaje){
                $("#mensajeMSD_Mac").html(mensaje);
            });            
    }, null, function(){
        $("#btnRegresarMSD_Mac").button('option','disabled',false);
    }, false);
}
    
function verificarServicioMSD_Mac(){
    var compServicioMSD_Mac = [
    {
        id:"#txtDescripcionMSD_Mac" , 
        descripcion : "DESCRIPCI&Oacute;N"
    },

    {
        id:"#txtIdConceptoMSD_Mac" , 
        descripcion : "CONCEPTO"
    },
    {
        id:"#txtIdAreaResponsableMSD_Mac" , 
        descripcion : "AREA_RESPONSABLE"
    },
    {
        id:"#txtPrecioMSD_Mac" , 
        descripcion : "PRECIO_SERVICIO"
    },

    {
        id:"#txtTiempoMSD_Mac" , 
        descripcion : "TIEMPO"
    },

    {
        id:"#txtIdTipoClienteMSD_Mac" , 
        descripcion : "TIPO_CLIENTE"
    },

    {
        id:"#txtIdTipoServicioMSD_Mac" , 
        descripcion : "TIPO_SERVICIO"
    },
    {
        id:"#txtIdClaseActividadMSD_Mac" , 
        descripcion : "CLASE_ACTIVIDAD"
    }
    ];
    var mensaje = evaluarCamposVacios(compServicioMSD_Mac);
    if($.trim(mensaje).length!=0)            
        $("#mensajeMSD_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
    else
    {
        if($("#chkPagoMSD_Mac").is(":checked")){
            if($("#txtIdClaseActividadMSD_Mac").val()!= "2"){
                if( $("#txtPrecioMSD_Mac").val()>0){
                    $("#dialog-ConfirmaGuardarServicioMSD_Mac").dialog("open");
                }else{
                    $("#mensajeMSD_Mac").html("<span class='lbFracaso'>EL PRECIO DEBE SER MAYOR A CERO</span>");  
                }
            }else $("#dialog-ConfirmaGuardarServicioMSD_Mac").dialog("open");
        }else{
            $("#dialog-ConfirmaGuardarServicioMSD_Mac").dialog("open");
        }
    }
        
}
    
function guardarServicioMSD_Mac(){        
    var data={
        numServicio:$("#txtHNumServicioMSD_Mac").val(),
        descripcion:$("#txtDescripcionMSD_Mac").val(),        
        precio:$("#txtPrecioMSD_Mac").val(),
        tiempoAtencion:$("#txtTiempoMSD_Mac").val(),
        idConcepto:$("#txtIdConceptoMSD_Mac").val(),
        idAreaReponsableT:$("#txtIdAreaResponsableMSD_Mac").val(),        
        idTipoClienteT:$("#txtIdTipoClienteMSD_Mac").val(),
        idTipoServicioT:$("#txtIdTipoServicioMSD_Mac").val(),
        idUnidadMedidaT:$("#txtIdUnidMedidaMSD_Mac").val(),
        idClaseActividadT:$("#txtIdClaseActividadMSD_Mac").val(),
        flagPago:$("#chkPagoMSD_Mac").is(':checked'),
        flagSolicitud:$("#chkSolicitudMSD_Mac").is(':checked'),
        flagSolicitudSimple:$("#chkSolicitudSimpleMSD_Mac").is(':checked'), //Si es una solicitud que se resgistrara por MAC
        flagInscripcion:$("#chkInscripcionMSD_Mac").is(':checked'),
        generaFactibilidad:$("#chkFactibilidadMSD_Mac").is(':checked'),
        generaPpto:$("#chkPresupuestoMSD_Mac").is(':checked'),
        requiereCantidad:$("#chkCantidadMSD_Mac").is(':checked')
    };
    ajaxGeneral("guardarServicio.htm", data, function(){
        $("#btnGuardarMSD_Mac").button('option','disabled',true);
        $("#btnEliminarMSD_Mac").button('option','disabled',true);
        $("#btnRegresarMSD_Mac").button('option','disabled',true);     
        setMensaje("#mensajeMSD_Mac", "GUARDANDO...", 1);
    }, function(datar){
        ejecutarSuccessDefault(datar,
            function(mensaje , datar){
                $("#mensajeMSD_Mac").html(mensaje);
                var dat=JSON.parse(datar)
                $("#txtNumServicioMSD_Mac").val(dat.numServicio);
                $("#txtHNumServicioMSD_Mac").val(dat.numServicio);                
            },
            function(mensaje){
                $("#mensajeMSD_Mac").html(mensaje);
            },
            function(mensaje){
                $("#mensajeMSD_Mac").html(mensaje);
            }
            );
    }, function(){},function(){
        $("#btnGuardarMSD_Mac").button('option','disabled',false);
        $("#btnEliminarMSD_Mac").button('option','disabled',false);
        $("#btnRegresarMSD_Mac").button('option','disabled',false);
    }, false);        
}
        

