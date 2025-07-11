function inicializar_ger_mantenimientoPeriodoDetalle(){
    saltoSiguiente("#txtTasaInteresMantDetaPeriodos","#chk_PeriodoCerrado",'num',4);
    saltoSiguiente("#chk_PeriodoCerrado","#btnGuardaPeriodos");
    
    $("#btnGuardaPeriodos").click(function(){
        var prueba = [
        {
            id:"#txtMesMPD_GER",
            descripcion:"MES"
        },            

        {
            id:"#txtAnioMPD_GER",
            descripcion:"A\xD1O"
        },

        {
            id:"#txtTasaInteresMantDetaPeriodos",
            descripcion:"TASA_DE_INTER\xC9S"
        }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensaParameMantDetaPeriodos").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            $("#txtIdParameMantDetaPeriodo").focus();
        }else{
            $("#dialog-guardarPeriodos").dialog("open");
        }
    });
    
    
    $("#btnCancelarPeriodos").click(function (){
        cargaDinamicoComercial($("#id_flujo_AdmPeriodos").val(),"accionAtrasMantPeriodos","#div_Det_Tabla_Periodos");        
    });
    
    
    $("#btnNuevoPeriodos").click(function(){
        $( "#dialog-ConfirmaNuevoPeriodo" ).dialog("open");
    }); 
}
function after_ready_ger_mantenimientoPeriodoDetalle(anio,mes,tasa,cerrado,objPeriodo){
    $("#btnGuardaPeriodos").button();
    $("#btnCancelarPeriodos").button();
    $("#btnNuevoPeriodos").button();
    estilizaBoton("#btnGuardaPeriodos", BTN.GUARDAR);
    estilizaBoton("#btnCancelarPeriodos", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnNuevoPeriodos",BTN.NUEVO);
    crearPeriodo("#txtMesMPD_GER", "#txtHPeriodoMPD_GER", "#txtAnioMPD_GER", "#txtHPeriodoMPD_GER", objPeriodo,"#txtTasaInteresMantDetaPeriodos");
    $("#txtTasaInteresMantDetaPeriodos").val(tasa);
    var isCerrado = cerrado;
    if(isCerrado == 'true'){
        $("#chk_PeriodoCerrado").attr("checked",true);
         adcoui("#btnGuardaPeriodos", false);
         $("#chk_PeriodoCerrado").attr("disabled",true);
    }
    if( mes == '' || anio == ''){
        $("#tituloMPD_GER").html("NUEVO PERIODO");
        $("#txtMesMPD_GER").attr('disabled',false);
        $("#txtAnioMPD_GER").attr('disabled',false);
        $("#txtMesMPD_GER").focus();
    }else{
        var mesParametro =  parseInt(mes) >= 10 ? mes :  "0"+mes;
        asignarValorAC("#txtMesMPD_GER","#txtHPeriodoMPD_GER",mesParametro);
        asignarValorAC("#txtAnioMPD_GER","#txtAnioMPD_GER",anio);
        $("#txtMesMPD_GER").attr('disabled',true);
        $("#txtAnioMPD_GER").attr('disabled',true);
        $("#btnNuevoPeriodos").hide();
    }
    
    crearDialogMensajeConfirmacion("#dialog-guardarPeriodos", null,
        function(){
            actualizar_PeriodosAjax($("#id_flujo_AdmPeriodos").val());
            $("#dialog-guardarPeriodos").dialog("close");
        },
        null,
        "&#191;Seguro que desea guardar el Periodo?");        
    crearDialogMensajeConfirmacion("#dialog-ConfirmaNuevoPeriodo" ,null,
        function(){  
            var data = new Object();
            data.idArea = $("#id_area_ofinmantenimientoParaDetalle").val();
            cargaDinamicoComercial($("#id_flujo_AdmPeriodos").val(),"accionNuevoMantPeriodos","#div_Det_Tabla_Periodos",data);
        }, 
        null, "&#191; DESEA RECARGAR PARA INGRESAR NUEVO PAR&Aacute;METRO ?");
}
function funcion_ajax_eliminar_Periodos(urlflow){
    var data=new Object();
    data.idPeriodo = $.trim($("#txtIdParameMantDetaPeriodo").val()).toUpperCase();
    ajaxGeneral("eliminarPeriodo.htm", data, function(){
        $("#mensaParameMantDetaPeriodos").html("<span class='lbinfo'>Eliminando ... </span>");
        $("#btnGuardaPeriodos").button('option','disabled',true);
    }, function(datar){            
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensaParameMantDetaPeriodos").html(msg+"<span class='lbinfo2'>, REDIRECCIONANDO...</span>");                
            setTimeout(function(){
                $("#btnGuardaPeriodos").button('option','disabled',false);
                var miData = new Object();
                miData.idArea = $("#id_area_ofinmantenimientoParaDetalle").val();
                cargaDinamicoComercial(urlflow,"accionAtrasMantPeriodos","#div_Det_Tabla_Periodos",miData);
            },T_NORMAL);
        }, function(msg){
            $("#mensaParameMantDetaPeriodos").html(msg);
        }, function(msg){
            $("#mensaParameMantDetaPeriodos").html(msg);
        });            
    }, function(){
        
        }, function(){
            
        });
}
function actualizar_PeriodosAjax(urlflow){
    var data=new Object();
    data.idMes = $("#txtMesMPD_GER").val();
    data.idAnio = $("#txtAnioMPD_GER").val();
    data.tasaInteres= $("#txtTasaInteresMantDetaPeriodos").val();
    data.cerrado= $("#chk_PeriodoCerrado").is(":checked")?true:false;
    ajaxGeneral("guardarPeriodos.htm", data,function(){
        $("#mensaParameMantDetaPeriodos").html("<span class='lbinfo'>Guardando...</span>");
        $("#btnGuardaPeriodos").button('option','disabled',true);
        adcoui("#btnCancelarPeriodos", false);
    }, function(datar){            
        ejecutarSuccessDefault(datar, function(msg,data){
           $("#mensaParameMantDetaPeriodos").html(msg);
        }, function(msg){
            $("#mensaParameMantDetaPeriodos").html(msg);
            $("#btnGuardaPeriodos").button("option","disabled",false);
        }, function(msg){
            $("#mensaParameMantDetaPeriodos").html(msg);
            $("#btnGuardaPeriodos").button("option","disabled",false);            
        });            
    }, function(){
            
        }, function(){
            adcoui("#btnCancelarPeriodos", true);
        });
}

