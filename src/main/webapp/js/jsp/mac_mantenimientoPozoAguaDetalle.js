function inicializar_mac_mantenimientoPozoAguaDetalle(){  
    $("#btnGuardarMPAD_Mac").click(function(){        
        var data = [
        {
            id:"#idProvinciaMPAD_Mac",
            descripcion:"PROVINCIA"
        },

        {
            id:"#idDistritoMPAD_Mac",
            descripcion:"DISTRITO"
        },

        {
            id:"#descripcionMPAD_Mac",
            descripcion:"DESCRIPCION"
        }
        ]                           
        
        var mensaje = evaluarCamposVacios(data);
        if($.trim(mensaje).length!=0){  
            $("#mensajeMPAD_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        }
        else{            
            $("#dialog-ConfirmaGuardarMPAD_Mac").dialog("open");                         
        }
    });    
    
    $("#btnCancelarMPAD_Mac").click(function(){
        cerrarPestania();
    });
    $("#btnRegresarMPAD_Mac").click(function(){        
        cargaDinamicoComercial($("#idFlujoMPAD_Mac").val(),"accionMantenimientoPozoAgua","#divMPAD_Mac",{});        
    });
    evaluarCHKHabilitadoMPAD_Mac();
    
}
function cargarComponentesDistritoMPAD_Mac(idPozo,usuarioProvincia,usuarioDistrito,listaProvincias){
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#idProvinciaMPAD_Mac",
        descCompProvincia : "#descProvinciaMPAD_Mac",
        idCompDistrito : "#idDistritoMPAD_Mac",
        descCompDistrito : "#descDistritoMPAD_Mac",
        idCompSiguiente : "#descripcionMPAD_Mac",
        clickIguales : true
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarMPAD_Mac", null,
        function(){
            guardarPozoAgua();
        },null,"&#191; DESEA GUARDAR LOS CAMBIOS AL POZO ?");
        
    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaDarBajaMPAD_Mac", null,
        function(){
            darBajaOficinaRecaudacion();
        },null,"&#191;  DESEA DAR DE BAJA AL POZO DE AGUA ?");
     
    $("#btnGuardarMPAD_Mac").button();       
    $("#btnCancelarMPAD_Mac").button();
    $("#btnRegresarMPAD_Mac").button();
    estilizaBoton("#btnGuardarMPAD_Mac", BTN.GUARDAR);
    estilizaBoton("#btnRegresarMPAD_Mac", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnCancelarMPAD_Mac", BTN.CANCELAR);
    
    
    
    if(idPozo!='-1'){
        ajaxGeneral("buscarPozo.htm", {
            idPozo:idPozo
        }, function(){}, 
            function(datar){
                ejecutarSuccessDefault(datar,
                    function(msg,datat){
                        $("#mensajeMPAD_Mac").html(msg);
                        var obj=JSON.parse(datat);
                        asignarValorAC("#idProvinciaMPAD_Mac", "#descProvinciaMPAD_Mac",obj.id_provincia);
                        obtenerDistritos(obj.id_provincia, usuarioDistrito, "#idDistritoMPAD_Mac", "#descDistritoMPAD_Mac", "#descripcionMPAD_Mac", null,null,false);   
                        asignarValorAC("#idDistritoMPAD_Mac", "#descDistritoMPAD_Mac",obj.id_distrito);   
                        $("#descripcionMPAD_Mac").val(obj.descripcion);
                        $("#idPozoMPAD_Mac").val(obj.id);
                        mdch("#chkHabilitadoMPAD_Mac", obj.habilitado);                        
                        evaluarCHKHabilitadoMPAD_Mac();
                    }, function(msg){
                        $("#mensajeMPAD_Mac").html(msg);
                    }, function(msg){
                        $("#mensajeMPAD_Mac").html(msg);
                    });
            
            }, function(){}, function(){},false);
    }else{
        $("#idPozoMPAD_Mac").val("POR GENERAR");        
    }
    
    
    saltoSiguiente("#descripcionMPAD_Mac", "#chkHabilitadoMPAD_Mac");
    saltoSiguiente("#chkHabilitadoMPAD_Mac", "#btnGuardarMPAD_Mac");   
}

function guardarPozoAgua(){    
    ajaxGeneral("guardarPozo.htm", {        
        idPozo:($("#idPozoMPAD_Mac").val()=="POR GENERAR")?"-1":$("#idPozoMPAD_Mac").val(),
        descripcion:$("#descripcionMPAD_Mac").val(),
        id_provincia:$("#idProvinciaMPAD_Mac").val(),
        id_distrito:$("#idDistritoMPAD_Mac").val(),
        habilitado:valch("#chkHabilitadoMPAD_Mac")
    }, function(){
        adcoui("#btnGuardarMPAD_Mac", false);
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(msg,datat){
                $("#idPozoMPAD_Mac").val(datat);
                $("#mensajeMPAD_Mac").html(msg);
                setTimeout(function(){
                    $("#btnRegresarMPAD_Mac").click();   
                },T_NORMAL);
            }, function(msg){
                $("#mensajeMPAD_Mac").html(msg);
                adcoui("#btnGuardarMPAD_Mac", true);
            },  function(msg){
                $("#mensajeMPAD_Mac").html(msg);
                adcoui("#btnGuardarMPAD_Mac", true);
            });        
    }, function(){
        adcoui("#btnGuardarMPAD_Mac", true);
    }, function(){},false);
   
}

function darBajaOficinaRecaudacion(){    
    ajaxGeneral("dar_Baja_OficinaRecaudacion.htm", {        
        id:$("#idPozoMPAD_Mac").val()      
    }, function(){}, function(datar){
        ejecutarSuccessDefault(datar, 
            function(msg,datat){
                $("#mensajeMPAD_Mac").html(msg);
                $("#btnGuardarMPAD_Mac").button("option","disabled",true);
            }, function(msg){
                $("#mensajeMPAD_Mac").html(msg);
            },  function(msg){
                $("#mensajeMPAD_Mac").html(msg);
            });
        
    }, function(){}, function(){},false);   
}


function after_ready_mac_mantenimientoPozoAguaDetalle(idPozo,usuarioProvincia,usuarioDistrito,listaProvincias){
    cargarComponentesDistritoMPAD_Mac(idPozo,usuarioProvincia,usuarioDistrito,listaProvincias);
}

function evaluarCHKHabilitadoMPAD_Mac(){    
    var ischk = valch("#chkHabilitadoMPAD_Mac");
    var mensaje = "NO";
    if(ischk === true){
        mensaje = "SI";
    }
    $("#idHabilitadoMPAD_Mac").html(mensaje);
}