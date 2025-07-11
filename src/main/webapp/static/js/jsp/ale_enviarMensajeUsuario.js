function inicializar_ale_enviarMensajeUsuario(){
    $("#enviar_ALEENVMEN").button();
    $("#cerrar_ALEENVMEN").button();
    estilizaBoton("#enviar_ALEENVMEN",BTN.ATENDER_ENVIAR);
    estilizaBoton("#cerrar_ALEENVMEN",BTN.CANCELAR);
    crearDialogMensajeConfirmacion("#dialog-ConfirmaEnviarMsj", null, 
        function(){
            enviarMensajeALEENVMEN();
        }, null, "&#191; DESEA ENVIAR EL MENSAJE ?");    
    cargarUsuarios_ALEENVMEN();
    $("#txtDNI_ALEENVMEN").focus();
    $("#enviar_ALEENVMEN").click(function(){
        $("#dialog-ConfirmaEnviarMsj").dialog("open");
    });
}

function cargarUsuarios_ALEENVMEN(){
    obtenerUsuariosSistema("#txtDNI_ALEENVMEN","#txtHDNI_ALEENVMEN","#txtMEN_ALEENVMEN", "#mensaje_ALEENVMEN");    
}

function maximalongitud(area,max,evento){
    if($(area).val().length+1>max){
        $(area).val($(area).val().substr(0, max));
        if(evento.which!=13){
            evento.preventDefault();
            $("#enviar_ALEENVMEN").focus();
        }
        else if(evento.which!=13 && evento.which!=8){
            evento.preventDefault();
        }else{
            maximalongitud2(area,max);                
        }
    }
}
function maximalongitud2(area,max){
    $(area).val($(area).val().substr(0, max));
}
function enviarMensajeALEENVMEN(){
    if($("#txtDNI_ALEENVMEN").val().trim()!="" && $("#txtMEN_ALEENVMEN").val().trim()!=""){
        var mensajee=$("#txtMEN_ALEENVMEN").val();
        $("#txtMEN_ALEENVMEN").val('');
        $("#mensaje_ALEENVMEN").html("<span class='lbinfo'>ENVIANDO MENSAJE ...</span>");
        ajaxGeneral("enviarMensajeUsuario.htm",
        {
            dni_usu_destino:$("#txtDNI_ALEENVMEN").val().trim(),
            mensaje:mensajee
        },
        function(){},
            function(data){
                ejecutarSuccessDefault(data, function(mensaje, data){
                    $("#mensaje_ALEENVMEN").html(mensaje);
                }, function(mensaje){
                    $("#mensaje_ALEENVMEN").html(mensaje);
                },function(mensaje){
                    $("#mensaje_ALEENVMEN").html(mensaje);
                })
            },function(){},function(){},true);
    }else{
        $("#mensaje_ALEENVMEN").html("<span class='lbFracaso'>Completar datos</span>");
    }
}