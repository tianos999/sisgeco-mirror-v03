function inicia_cmed_mantenimientoAdminModelo(idMarca,idModelo,descr){
    $("#btnGuardaModelo").button();
    $("#btnEliminarModelo").button();
    $("#btnCancelarModelo").button();
    estilizaBoton("#btnGuardaModelo", BTN.GUARDAR);
    estilizaBoton("#btnEliminarModelo", BTN.ELIMINAR);
    estilizaBoton("#btnCancelarModelo",BTN.ATRAS_REGRESAR);    
    saltoSiguiente("#txtIdModelo","#txtDescModelo")
    //###############################################
    $("#txtIdModelo").val(idModelo);
    $("#txtIdMarcaMod").val(idMarca);
    var desc =(descr != "null" )? descr :"" ;
    $("#txtDescModelo").val(desc);
    if($("#txtIdModelo").val()==''){
        $("#btnEliminarModelo").button('option','disabled',true);
        $("#txtIdModelo").attr('disabled',false);
        $("#txtIdModelo").focus();
    }
    crearDialogMensajeConfirmacion("#dialog-eliminarObjModelo", null,
        function(){  
            funcion_ajax_eliminar_Modelo($("#id_flujo_AMod").val()); 
            $("#dialog-eliminarObjModelo").dialog("close");
        },
        null, "\u00BF Seguro que desea eliminar el objeto modelo ?");
        
    crearDialogMensajeConfirmacion("#dialog-guardarObjModelo", null,
        function(){  
            actualizar_ModeloAjax($("#id_flujo_AMod").val(),$("#isNuevoMod").val());
            $("#dialog-guardarObjModelo").dialog("close");
        },
        null, "\u00BF Seguro que desea guardar el objeto modelo ?");
    $("#btnEliminarModelo").click(function (){
        if($("#txtIdMarcaMod").val() != "" && $("#txtIdModelo").val()!= "")
            $("#dialog-eliminarObjModelo").dialog("open");
        else
            $("#mensaModelo").html("<span class='lbFracaso'> CAMPOS FALTANTES </span>");
    });
    
    $("#btnGuardaModelo").click(function (){
        var prueba = [
        {
            id:"#txtIdModelo",
            descripcion:"ID"
        },            

        {
            id:"#txtDescModelo",
            descripcion:"DESCRIPCI&Oacute;N"
        }            
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensaModelo").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            $("#txtIdModelo").focus();
        }else{
            $("#dialog-guardarObjModelo").dialog("open");
        }
    });
    
    $("#btnCancelarModelo").click(function(){
        cargaDinamicoComercial($("#id_flujo_AMod").val(),"accionAtrasMantModelo","#div_Det_Tabla_Modelo",{
            idMarca:$("#txtIdMarcaMod").val()
        });
    });
}
function funcion_ajax_cancelar_objeto_tipo(){
    cargaDinamicoComercial($("#id_flujo_AMod").val(),"regresarDetalleTablaTipo","#div_Det_Tabla",{
        idTabla:$("#txtIdTabla").val()
    });
}
function actualizar_Modelo(){
    var prueba = [
    {
        id:"#txtIdModelo",
        descripcion:"ID"
    },            

    {
        id:"#txtDescModelo",
        descripcion:"DESCRIPCI&Oacute;N"
    }            
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if($.trim(mensaje).length!=0){
        $("#mensaModelo").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        $("#txtIdModelo").focus();
    }else{
        $("#btnGuardaModelo").button("option","disabled",true);            
        actualizar_ModeloAjax($("#id_flujo_AMod").val(),$("#isNuevoMod").val());
    }
}
function funcion_ajax_eliminar_Modelo(urlflow){
    var data=new Object();
    data.idMarca=$("#txtIdMarcaMod").val();
    data.idModelo=$("#txtIdModelo").val();
    ajaxGeneral("eliminarModelo.htm", data, function(){
        $("#mensaMarca").html("<span class='lbinfo2'>Eliminando...</span>");
        $("#btnGuardaModelo").button("option","disabled",true);
        $("#btnEliminarModelo").button("option","disabled",true);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensaModelo").html(msg+"<span class='lbinfo2'>, REDIRECCIONANDO...</span>");
            setTimeout(function(){
                $("#btnGuardaModelo").button("option","disabled",false);
                $("#btnEliminarModelo").button("option","disabled",false);
                cargaDinamicoComercial(urlflow,"accionAtrasMantModelo","#div_Det_Tabla_Modelo",{
                    idMarca:$("#txtIdMarcaMod").val()
                    });
            },T_NORMAL);
        }, function(msg){
            $("#mensaModelo").html(msg);
            $("#btnEliminarModelo").button("option","disabled",false);
        }, function(msg){
            $("#mensaModelo").html(msg);
            $("#btnEliminarModelo").button("option","disabled",false);
        });            
    }, function(){
        
        }, function(){
            
        });
}
function actualizar_ModeloAjax(urlflow,isNuevo){
    var data=new Object();
    data.idMarca=esn($("#txtIdMarcaMod").val());
    data.idModelo=esn($("#txtIdModelo").val());
    data.desc=esn($("#txtDescModelo").val());
    data.isNuevo=isNuevo;
    ajaxGeneral("actualizaModelo.htm", data,function(){
        $("#btnGuardaModelo").button("option","disabled",true);
        $("#btnEliminarModelo").button("option","disabled",true);
        $("#mensaModelo").html("<span class='lbinfo2'>Guardando...</span>");
            
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensaModelo").html(msg + "<span class='lbinfo2'>, REDIRECCIONANDO...</span>");                
            setTimeout(function(){
                $("#btnGuardaModelo").button("option","disabled",false);
                $("#btnEliminarModelo").button("option","disabled",false);
                cargaDinamicoComercial(urlflow,"accionAtrasMantModelo","#div_Det_Tabla_Modelo",{
                    idMarca:$("#txtIdMarcaMod").val()
                    });
            },T_NORMAL);
        }, function(msg){
            $("#mensaModelo").html(msg);
            $("#btnGuardaModelo").button("option","disabled",false);
        }, function(msg){
            $("#mensaModelo").html(msg);
            $("#btnGuardaModelo").button("option","disabled",false);
        });            
    }, function(){
            
        }, function(){
             
        });
}