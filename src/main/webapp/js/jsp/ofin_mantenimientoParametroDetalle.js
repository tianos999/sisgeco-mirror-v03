/* 
 * @autor pk
 */
function inicializar_ofin_mantenimientoParametroDetalle(){
    saltoSiguiente("#txtIdParameMantDetaParametro","#txtDescMantDetaParametros");
    saltoSiguiente("#txtDescMantDetaParametros","#txtValorMantDetaParametros");
    saltoSiguiente("#txtValorMantDetaParametros","#chk_vigenteParametros");
    saltoSiguiente("#chk_vigenteParametros","#btnGuardaParametros");
    
    $("#btnGuardaParametros").click(function(){
        var prueba = [
        {
            id:"#txtIdParameMantDetaParametro",
            descripcion:"ID"
        },            

        {
            id:"#txtDescMantDetaParametros",
            descripcion:"DESCRIPCI&Oacute;N"
        },

        {
            id:"#txtValorMantDetaParametros",
            descripcion:"VALOR"
        }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensaParameMantDetaParametros").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            $("#txtIdParameMantDetaParametro").focus();
        }else{
            $("#dialog-guardarParametros").dialog("open");
        }
    });
    
    $("#btnEliminarParametros").click(function(){      
        if($("#txtIdParameMantDetaParametro").val() !='')
            $("#dialog-eliminarParametros").dialog("open");
        else
            $("#mensaParameMantDetaParametros").html("<span class='lbFracaso'>Campo Faltante : ID</span>")
    });
    
    $("#btnCancelarParametros").click(function (){
        var data=new Object();
        data.idArea = $("#id_area_ofinmantenimientoParaDetalle").val();
        cargaDinamicoComercial($("#id_flujo_AdmParametros").val(),"accionAtrasMantParametros","#div_Det_Tabla_Parametros",data);        
    });
    
    $("#btnEliminarParametros").click(function(){ 
        if($("#txtIdParameMantDetaParametro").val() != ''){
            $("#dialog-eliminarParametros").dialog("open");
        }else
            $("#mensaParameMantDetaParametros").html("<span class='lbFracaso'>Campo Faltante : ID</span>")
    });
    $("#btnNuevoParametros").click(function(){
        $( "#dialog-ConfirmaNuevoParametro" ).dialog("open");
    }); 
}
function after_ready_ofin_mantenimientoParametroDetalle(idParametro,descri,valor,vigente){
    $("#btnEliminarParametros").button();
    $("#btnGuardaParametros").button();
    $("#btnCancelarParametros").button();
    $("#btnNuevoParametros").button();
    estilizaBoton("#btnGuardaParametros", BTN.GUARDAR);
    estilizaBoton("#btnEliminarParametros", BTN.ELIMINAR);
    estilizaBoton("#btnCancelarParametros", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnNuevoParametros",BTN.NUEVO);
    $("#txtIdParameMantDetaParametro").val(idParametro);
    $("#hddIdCicloMantDetaParametros").val(idParametro);        
    $("#txtDescMantDetaParametros").val(descri);
    $("#txtValorMantDetaParametros").val(valor);
    var isVigente=vigente;
    if(isVigente=='true'){
        $("#chk_vigenteParametros").attr("checked",true);
    }
    if($("#txtIdParameMantDetaParametro").val()==''){
        $("#tituloMP_OFIN").html("NUEVO PAR&Aacute;METRO");
        $("#btnEliminarParametros").button('option','disabled',true);
        $("#txtIdParameMantDetaParametro").attr('disabled',false);            
        $("#txtIdParameMantDetaParametro").focus();
    }else{
        $("#btnNuevoParametros").hide();
    }
    crearDialogMensajeConfirmacion("#dialog-eliminarParametros", null,
        function(){
            funcion_ajax_eliminar_Parametros($("#id_flujo_AdmParametros").val());
            $("#dialog-eliminarParametros").dialog("close");
        },
        null,
        "&#191; Seguro que desea eliminar el par&aacute;metro ?");
        
    crearDialogMensajeConfirmacion("#dialog-guardarParametros", null,
        function(){
            actualizar_ParametrosAjax($("#id_flujo_AdmParametros").val());
            $("#dialog-guardarParametros").dialog("close");
        },
        null,
        "&#191;Seguro que desea guardar el Parametro?");        
    crearDialogMensajeConfirmacion("#dialog-ConfirmaNuevoParametro" ,null,
        function(){  
            var data = new Object();
            data.idArea = $("#id_area_ofinmantenimientoParaDetalle").val();
            cargaDinamicoComercial($("#id_flujo_AdmParametros").val(),"accionNuevoMantParametros","#div_Det_Tabla_Parametros",data);
        }, 
        null, "&#191; DESEA RECARGAR PARA INGRESAR NUEVO PAR&Aacute;METRO ?");
}
function funcion_ajax_eliminar_Parametros(urlflow){
    var data=new Object();
    data.idParametro = $.trim($("#txtIdParameMantDetaParametro").val()).toUpperCase();
    ajaxGeneral("eliminarParametro.htm", data, function(){
        $("#mensaParameMantDetaParametros").html("<span class='lbinfo'>Eliminando ... </span>");
        $("#btnGuardaParametros").button('option','disabled',true);
        $("#btnEliminarParametros").button('option','disabled',true);
    }, function(datar){            
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensaParameMantDetaParametros").html(msg+"<span class='lbinfo2'>, REDIRECCIONANDO...</span>");                
            setTimeout(function(){
                $("#btnGuardaParametros").button('option','disabled',false);
                $("#btnEliminarParametros").button('option','disabled',false);
                var miData = new Object();
                miData.idArea = $("#id_area_ofinmantenimientoParaDetalle").val();
                cargaDinamicoComercial(urlflow,"accionAtrasMantParametros","#div_Det_Tabla_Parametros",miData);
            },T_NORMAL);
        }, function(msg){
            $("#mensaParameMantDetaParametros").html(msg);
            $("#btnEliminarParametros").button('option','disabled',false);
        }, function(msg){
            $("#mensaParameMantDetaParametros").html(msg);
            $("#btnEliminarParametros").button('option','disabled',false);
        });            
    }, function(){
        
        }, function(){
            
        });
}
function actualizar_ParametrosAjax(urlflow){
    var data=new Object();
    data.idParametro = esn($.trim($("#txtIdParameMantDetaParametro").val()));        
    data.desc= esn($.trim($("#txtDescMantDetaParametros").val()));
    data.valor= esn($.trim($("#txtValorMantDetaParametros").val()));
    data.vigente= $("#chk_vigenteParametros").is(":checked")?true:false;
    var isUpdate = $.trim($("#hddIdCicloMantDetaParametros").val()).length>0?true:false;
    data.isUpdate = isUpdate;
    data.idArea = $("#id_area_ofinmantenimientoParaDetalle").val();
    ajaxGeneral("guardarParametros.htm", data,function(){
        $("#mensaParameMantDetaParametros").html("<span class='lbinfo'>Guardando...</span>");
        $("#btnGuardaParametros").button('option','disabled',true);
        $("#btnEliminarParametros").button('option','disabled',true);          
        adcoui("#btnCancelarParametros", false);
    }, function(datar){            
        ejecutarSuccessDefault(datar, function(msg,data){
                
            if(isUpdate){
                $("#mensaParameMantDetaParametros").html(msg + "<span class='lbinfo2'>, REDIRECCIONANDO...</span>");
                setTimeout(function(){
                    $("#btnGuardaParametros").button('option','disabled',false);
                    $("#btnEliminarParametros").button('option','disabled',false);
                    var miData = new Object();
                    miData.idArea = $("#id_area_ofinmantenimientoParaDetalle").val();
                    cargaDinamicoComercial(urlflow,"accionAtrasMantParametros","#div_Det_Tabla_Parametros",miData);                    
                },T_NORMAL);
            }else{
                $("#mensaParameMantDetaParametros").html(msg);
            }
        }, function(msg){
            $("#mensaParameMantDetaParametros").html(msg);
            $("#btnGuardaParametros").button("option","disabled",false);
        }, function(msg){
            $("#mensaParameMantDetaParametros").html(msg);
            $("#btnGuardaParametros").button("option","disabled",false);            
        });            
    }, function(){
            
        }, function(){
            adcoui("#btnCancelarParametros", true);
        });
}
