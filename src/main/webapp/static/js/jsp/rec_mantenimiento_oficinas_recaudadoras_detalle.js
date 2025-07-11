function inicializar_rec_mantenimiento_oficinas_recaudadoras_detalle(){  
    $("#btnGuardarMORD_Rec").click(function(){        
        var data = [
        {
            id:"#idProvinciaMORD_Rec",
            descripcion:"PROVINCIA"
        },

        {
            id:"#idDistritoMORD_Rec",
            descripcion:"DISTRITO"
        },

        {
            id:"#descripcionMORD_Rec",
            descripcion:"DESCRIPCION"
        }
        ]                           
        
        var mensaje = evaluarCamposVacios(data);
        if($.trim(mensaje).length!=0){  
            $("#mensajeMORD_Rec").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        }
        else{            
            $("#dialog-ConfirmaGuardarMORD_Rec").dialog("open");                         
        }
    });    
    
    $("#btnCancelarMORD_Rec").click(function(){
        cerrarPestania();
    });
    $("#btnRegresarMORD_Rec").click(function(){        
        cargaDinamicoComercial($("#idFlujoMORD_Rec").val(),"accionMostrarListaOficinas","#divPadreMOR_Rec",{});        
    });
    evaluarCHKHabilitadoMORD_Rec();
    
}
function cargarComponentesDistritoMORD_Rec(id_ofi,listaProvincias,usuarioProvincia,usuarioDistrito){
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#idProvinciaMORD_Rec",
        descCompProvincia : "#descProvinciaMORD_Rec",
        idCompDistrito : "#idDistritoMORD_Rec",
        descCompDistrito : "#descDistritoMORD_Rec",
        idCompSiguiente : "#descripcionMORD_Rec",
        clickIguales : true
        
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarMORD_Rec", null,
        function(){
            guardarOficinaRecaudacion();
        },null,"&#191; ESTA SEGURO QUE DESEA LA OFICINA DE RECAUDACION ?");
        
    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaDarBajaMORD_Rec", null,
        function(){
            darBajaOficinaRecaudacion();
        },null,"&#191;  ESTA SEGURO QUE DESEA DAR DE BAJA LA OFICINA DE RECAUDACION ?");
     
    $("#btnGuardarMORD_Rec").button();       
    $("#btnCancelarMORD_Rec").button();
    $("#btnRegresarMORD_Rec").button();
    estilizaBoton("#btnGuardarMORD_Rec", BTN.GUARDAR);
    estilizaBoton("#btnRegresarMORD_Rec", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnCancelarMORD_Rec", BTN.CANCELAR);
    if(id_ofi!='-1'){
        ajaxGeneral("buscar_OficinaRecaudacion.htm", {
            id_oficina:id_ofi
        }, function(){}, 
            function(datar){
                ejecutarSuccessDefault(datar,
                    function(msg,datat){
                        $("#mensajeMORD_Rec").html(msg);
                        var obj=JSON.parse(datat);
                       // asignarValorAC("#idProvinciaMORD_Rec", "#descProvinciaMORD_Rec",obj.id_provincia);
                       // obtenerDistritos(obj.id_provincia, obj.id_distrito, "#idDistritoMORD_Rec", "#descDistritoMORD_Rec", "#descripcionMORD_Rec", null,null,false);   
                       // asignarValorAC("#idDistritoMORD_Rec", "#descDistritoMORD_Rec",obj.id_distrito);   
                        $("#descripcionMORD_Rec").val(obj.descripcion);
                        $("#idOficinaMORD_Rec").val(obj.id);
                        mdch("#chkHabilitadoMORD_Rec", obj.flag_habilitado);                        
                        evaluarCHKHabilitadoMORD_Rec();
                    }, function(msg){
                        $("#mensajeMORD_Rec").html(msg);
                    }, function(msg){
                        $("#mensajeMORD_Rec").html(msg);
                    });
            
            }, function(){}, function(){},false);
    }else{
        $("#idOficinaMORD_Rec").val("POR GENERAR");        
    }
    saltoSiguiente("#descripcionMORD_Rec", "#chkHabilitadoMORD_Rec");
    saltoSiguiente("#chkHabilitadoMORD_Rec", "#btnGuardarMORD_Rec");   
}

function guardarOficinaRecaudacion(){    
    ajaxGeneral("registrar_actualizar_OficinaRecaudacion.htm", {        
        id:($("#idOficinaMORD_Rec").val()==="POR GENERAR")?"-1":$("#idOficinaMORD_Rec").val(),
        descripcion:$("#descripcionMORD_Rec").val(),
        id_provincia:$("#idProvinciaMORD_Rec").val(),
        id_distrito:$("#idDistritoMORD_Rec").val(),
        flag_habilitado:valch("#chkHabilitadoMORD_Rec")
    }, function(){
        adcoui("#btnGuardarMORD_Rec", false);
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(msg,datat){
                $("#idOficinaMORD_Rec").val(datat);
                $("#mensajeMORD_Rec").html(msg);
                setTimeout(function(){
                    $("#btnRegresarMORD_Rec").click();   
                },T_NORMAL);
                adcoui("#btnRegresarMORD_Rec",false);
            }, function(msg){
                $("#mensajeMORD_Rec").html(msg);
                adcoui("#btnGuardarMORD_Rec", true);
            },  function(msg){
                $("#mensajeMORD_Rec").html(msg);
                adcoui("#btnGuardarMORD_Rec", true);
            });        
    }, function(){
        adcoui("#btnGuardarMORD_Rec", true);
    }, function(){},false);
   
}

function darBajaOficinaRecaudacion(){    
    ajaxGeneral("dar_Baja_OficinaRecaudacion.htm", {        
        id:$("#idOficinaMORD_Rec").val()      
    }, function(){}, function(datar){
        ejecutarSuccessDefault(datar, 
            function(msg,datat){
                $("#mensajeMORD_Rec").html(msg);
                $("#btnGuardarMORD_Rec").button("option","disabled",true);
            }, function(msg){
                $("#mensajeMORD_Rec").html(msg);
            },  function(msg){
                $("#mensajeMORD_Rec").html(msg);
            });
        
    }, function(){}, function(){},false);   
}


function after_ready_rec_mantenimiento_oficinas_recaudadoras_detalle(id_oficina,listaProvincias, usuarioProvincia,usuarioDistrito){
    cargarComponentesDistritoMORD_Rec(id_oficina,listaProvincias,usuarioProvincia,usuarioDistrito);
}

function evaluarCHKHabilitadoMORD_Rec(){    
    var ischk = valch("#chkHabilitadoMORD_Rec");
    var mensaje = "NO";
    if(ischk === true){
        mensaje = "SI";
    }
    $("#idHabilitadoMORD_Rec").html(mensaje);
}

