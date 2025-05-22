/* 
 * @autor pk
 */
function inicializar_cat_mantenimiento_grupo(){
    $("#btnGuardaGrupo").button();
    $("#btnCancelarGrupo").button();
    estilizaBoton("#btnGuardaGrupo",BTN.GUARDAR);
    estilizaBoton("#btnCancelarGrupo",BTN.ATRAS_REGRESAR );
    saltoSiguiente("#txtIdGrupoMG_Cat","#txtDescMG_Cat");
    saltoSiguiente("#txtDescMG_Cat","#btnGuardaGrupo");
    $("#txtDescMG_Cat").focus();
    
    $("#btnGuardaGrupo").click(function(){
        var prueba = [        
        {
            id:"#txtDescMG_Cat",
            descripcion:"DESCRIPCI&Oacute;N"
        }            
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensaGrupoMG_Cat").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            $("#txtIdGrupoMG_Cat").focus();
        }else{
            $("#dialog-guardarGrupo").dialog("open");
        }
    });
    
    $("#btnCancelarGrupo").click(function (){
        cargaDinamicoComercial($("#id_flujo_AGrupo").val(), "accionAtrasMantGrupo", "#div_Det_Tabla_Grupo", null); 
    });    
    
}
function after_ready_cat_mantenimiento_grupo(numGrupo, descripcion, flagHabilitado) {
    
    $("#txtIdGrupoMG_Cat").attr('disabled',true); 
    if ($.trim(numGrupo).length > 0) {
        var titulo = "MANTENIMIENTO DEL GRUPO N&Uacute;MERO: " + numGrupo;
        $("#tituloMG_Cat").html(titulo);
        $("#btnGuardaGrupo").attr('value', 'ACTUALIZAR');

        $("#txtDescMG_Cat").val(descripcion);
        $("#txtIdGrupoMG_Cat").val(numGrupo);
        $("#hddIdGrupoMG_Cat").val(numGrupo);
        $("#txtDescMG_Cat").focus();
        mdch("#chkHabilitadoMG_Cat", flagHabilitado == 'true');
        $("#lblGrupohabilitadoMG_Cat").html(flagHabilitado == 'true' ? "SI" : "NO");
    } else {
        mdch("#chkHabilitadoMG_Cat", true);
        $("#lblGrupohabilitadoMG_Cat").html("SI");
    }

    crearDialogMensajeConfirmacion("#dialog-guardarGrupo", null,
    function(){actualizar_guardar_grupoAjax($("#id_flujo_AGrupo").val());$("#dialog-guardarGrupo").dialog("close");},
    null,
    "&#191; Seguro que desea guardar el grupo ?");
   
}

function actualizar_guardar_grupoAjax(urlflow){
    var data=new Object();
    data.numGrupo = $.trim($("#txtIdGrupoMG_Cat").val());
    data.descripcion = $.trim($("#txtDescMG_Cat").val());
    data.flagHabilitado = valch("#chkHabilitadoMG_Cat");
        
    if(data.numGrupo.length==0){
        guardar_GrupoAjax(urlflow, data);
    }else{
        actualizar_grupoAjax(urlflow, data);
    }    
}

function actualizar_grupoAjax(urlflow, data){        
    ajaxGeneral("guardarGrupo.htm", data,function(){
        $("#mensaGrupoMG_Cat").html("<span class='lbinfo2'>Guardando...</span>");
        $("#btnGuardaGrupo").button('option','disabled',true);            
        $("#btnCancelarGrupo").button('option','disabled',true);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){                
            $("#mensaGrupoMG_Cat").html(msg + "<span class='lbinfo2'>, REDIRECCIONANDO...</span>");
            setTimeout(function(){                                        
                cargaDinamicoComercial(urlflow, "accionAtrasMantGrupo", "#div_Det_Tabla_Grupo", null);
            },T_NORMAL);
        }, function(msg){
            $("#mensaGrupoMG_Cat").html(msg);                
            $("#btnGuardaGrupo").button("option","disabled",false);
            $("#btnCancelarGrupo").button('option','disabled',false);
        }, function(msg){
            $("#mensaGrupoMG_Cat").html(msg);                
            $("#btnGuardaGrupo").button("option","disabled",false);
            $("#btnCancelarGrupo").button('option','disabled',false);
        });            
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensaGrupoMG_Cat").html(errorThrown);            
        $("#btnGuardaGrupo").button('option','disabled',false);
        $("#btnCancelarGrupo").button('option','disabled',false);
    }, function(){
            
        });
}
function guardar_GrupoAjax(urlflow, data){
        ajaxGeneral("guardarGrupo.htm", data,function(){
            $("#mensaGrupoMG_Cat").html("<span class='lbinfo2'>Guardando...</span>");
            $("#btnGuardaGrupo").button('option','disabled',true);
            $("#btnCancelarGrupo").button('option','disabled',true);
        }, function(datar){
            ejecutarSuccessDefault(datar, function(msg,data){
                $("#mensaGrupoMG_Cat").html(msg + "<span class='lbinfo2'>, REDIRECCIONANDO...</span>");
                setTimeout(function(){                    
                    cargaDinamicoComercial(urlflow, "accionAtrasMantGrupo", "#div_Det_Tabla_Grupo", null);
                },T_NORMAL);
            }, function(msg){
                $("#mensaGrupoMG_Cat").html(msg);                
                $("#btnGuardaGrupo").button("option","disabled",false);
                $("#btnCancelarGrupo").button('option','disabled',false);
            }, function(msg){
                $("#mensaGrupoMG_Cat").html(msg);                
                $("#btnGuardaGrupo").button("option","disabled",false);
                $("#btnCancelarGrupo").button('option','disabled',false);
            });            
        }, function(jqXHR, textStatus, errorThrown){
            $("#mensaGrupoMG_Cat").html(errorThrown);            
            $("#btnGuardaGrupo").button('option','disabled',false);
            $("#btnCancelarGrupo").button('option','disabled',false);
        }, function(){            
        });
    }

function evaluarCHKHabilitadoMG_Cat(){    
    var ischk = valch("#chkHabilitadoMG_Cat");
    var mensaje = "NO";
    if(ischk === true){
        mensaje = "SI";
    }
    $("#lblGrupohabilitadoMG_Cat").html(mensaje);
}
