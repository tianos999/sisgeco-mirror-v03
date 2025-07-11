/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var mac_listaLocalidadFiltrada={}
function inicializar_mac_mantenimientoLocalidadParametrosDetalle(listaLocalidad, listaIdLocalidad){    
    filtrarListaMLPD_Mac(listaLocalidad,listaIdLocalidad);
    crearComponentesMLPD_Mac();
    asignarEventosMLPD_Mac();    
}

function crearComponentesMLPD_Mac(){
    
    ( $("#txtIdLocalidadMLPD_Mac").is('[readonly]'))? $("#txtHorNeg01IniMLPD_Mac").focus():$("#txtIdLocalidadMLPD_Mac").focus();
    $("#btnGuardarMLPD_Mac").button();       
    $("#btnCancelarMLPD_Mac").button();
    $("#btnRegresarMLPD_Mac").button();
    estilizaBoton("#btnGuardarMLPD_Mac", BTN.GUARDAR);
    estilizaBoton("#btnRegresarMLPD_Mac", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnCancelarMLPD_Mac", BTN.CANCELAR);
    //    $("#txtHorNeg01IniMLPD_Mac").clockpick();
    //    $("#txtHorNeg01FinMLPD_Mac").clockpick();
    //    $("#txtHorNeg02IniMLPD_Mac").clockpick();
    //    $("#txtHorNeg02FinMLPD_Mac").clockpick();
    //    $("#txtHorIns01IniMLPD_Mac").clockpick();
    //    $("#txtHorIns01FinMLPD_Mac").clockpick();
    //    $("#txtHorIns02IniMLPD_Mac").clockpick();
    //    $("#txtHorIns02FinMLPD_Mac").clockpick();
    $("#txtHorNeg01IniMLPD_Mac").mask("Hn:Nn xy");
    $("#txtHorNeg01FinMLPD_Mac").mask("Hn:Nn xy");
    $("#txtHorNeg02IniMLPD_Mac").mask("Hn:Nn xy");
    $("#txtHorNeg02FinMLPD_Mac").mask("Hn:Nn xy");
    $("#txtHorIns01IniMLPD_Mac").mask("Hn:Nn xy");
    $("#txtHorIns01FinMLPD_Mac").mask("Hn:Nn xy");
    $("#txtHorIns02IniMLPD_Mac").mask("Hn:Nn xy");
    $("#txtHorIns02FinMLPD_Mac").mask("Hn:Nn xy");
    
    $("#txtHorNeg01IniMLPD_Mac").validar12horas();
    $("#txtHorNeg01FinMLPD_Mac").validar12horas();
    $("#txtHorNeg02IniMLPD_Mac").validar12horas();
    $("#txtHorNeg02FinMLPD_Mac").validar12horas();
    $("#txtHorIns01IniMLPD_Mac").validar12horas();
    $("#txtHorIns01FinMLPD_Mac").validar12horas();
    $("#txtHorIns02IniMLPD_Mac").validar12horas();
    $("#txtHorIns02FinMLPD_Mac").validar12horas();
        
    saltoSiguiente("#txtIntNegMLPD_Mac", "#txtIntInsMLPD_Mac");
    saltoSiguiente("#txtIntInsMLPD_Mac", "#btnGuardarMLPD_Mac");
    cargaDataAutoComp(mac_listaLocalidadFiltrada, "#txtIdLocalidadMLPD_Mac", "#txtDesLocalidadMLPD_Mac", "#txtHorNeg01IniMLPD_Mac");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarMLPD_Mac", null,
        function(){
            guardarLocalidadParametrosMLPD_Mac();
        },null,"&#191; DESEA GUARDAR LA LOCALIDAD PARAMETRO ?");
}

function guardarLocalidadParametrosMLPD_Mac(){
    
    ajaxGeneral("registrarLocalidadParametros.htm", {
        idCorrLocalidadParametro: ($("#idCorrLocalidadMLPD_Mac").val()=="POR GENERAR")?"-1":$("#idCorrLocalidadMLPD_Mac").val(),
        idCorrLocalidad : $("#txtIdLocalidadMLPD_Mac").val(),
        horarioNegociacion01Inicio : $("#txtHorNeg01IniMLPD_Mac").val().toUpperCase(),
        horarioNegociacion01Fin : $("#txtHorNeg01FinMLPD_Mac").val().toUpperCase(),
        horarioNegociacion02Inicio : $("#txtHorNeg02IniMLPD_Mac").val().toUpperCase(),
        horarioNegociacion02Fin : $("#txtHorNeg02FinMLPD_Mac").val().toUpperCase(),
        horarioInspeccion01Inicio : $("#txtHorIns01IniMLPD_Mac").val().toUpperCase(),
        horarioInspeccion01Fin : $("#txtHorIns01FinMLPD_Mac").val().toUpperCase(),
        horarioInspeccion02Inicio : $("#txtHorIns02IniMLPD_Mac").val().toUpperCase(),
        horarioInspeccion02Fin : $("#txtHorIns02FinMLPD_Mac").val().toUpperCase(),
        intervaloNegociaciones : $("#txtIntNegMLPD_Mac").val(),
        intervaloInspecciones : $("#txtIntInsMLPD_Mac").val()
    }, function(){
        adcoui("#btnGuardarMLPD_Mac", false);
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(msg,datat){
                $("#idCorrLocalidadMLPD_Mac").val(datat);
                $("#mensajeMLPD_Mac").html(msg);
                setTimeout(function(){
                    $("#btnRegresarMLPD_Mac").click();   
                },T_NORMAL);
            }, function(msg){
                $("#mensajeMLPD_Mac").html(msg);
                adcoui("#btnGuardarMLPD_Mac", true);
            },  function(msg){
                $("#mensajeMLPD_Mac").html(msg);
                adcoui("#btnGuardarMLPD_Mac", true);
            });        
    }, function(){
        adcoui("#btnGuardarMLPD_Mac", true);
    }, function(){},false);
}

function fechaSonCorrectasMLPD_Mac(){
    var timeIni = $("#txtHorNeg01IniMLPD_Mac").getTiempoEnMinutos();    
    var timeFin = $("#txtHorNeg01FinMLPD_Mac").getTiempoEnMinutos();
    if((timeIni - timeFin >= 0)){
        $("#txtHorNeg01IniMLPD_Mac").focus();
        return false;
    }    
    timeIni = $("#txtHorNeg02IniMLPD_Mac").getTiempoEnMinutos();    
    timeFin = $("#txtHorNeg02FinMLPD_Mac").getTiempoEnMinutos();
    if((timeIni - timeFin >= 0)){  
        $("#txtHorNeg02IniMLPD_Mac").focus();
        return false;
    }    
    timeIni = $("#txtHorIns01IniMLPD_Mac").getTiempoEnMinutos();    
    timeFin = $("#txtHorIns01FinMLPD_Mac").getTiempoEnMinutos();
    if((timeIni - timeFin >= 0)){ 
        $("#txtHorIns01IniMLPD_Mac").focus();
        return false;
    }
    timeIni = $("#txtHorIns02IniMLPD_Mac").getTiempoEnMinutos();    
    timeFin = $("#txtHorIns02FinMLPD_Mac").getTiempoEnMinutos();
    if((timeIni - timeFin >= 0)){  
        $("#txtHorIns02IniMLPD_Mac").focus();
        return false;
    }    
    return true;
}

function asignarEventosMLPD_Mac(){
    //saltoSiguiente("#descripcionMLPD_Mac","#btnGuardarMLPD_Mac");   
    
    $("#btnGuardarMLPD_Mac").click(function(){        
        var data = [
        {
            id: "#txtIdLocalidadMLPD_Mac",
            descripcion: "LOCALIDAD"
        },
            
        {   
            id:"#txtHorNeg01IniMLPD_Mac",
            descripcion:"HORARIO_DE_NEGOCIACION_01_INICIO"
        },
        {
            id:"#txtHorNeg01FinMLPD_Mac",
            descripcion:"HORARIO_DE_NEGOCIACION_01_FIN"
        },
        {
            id:"#txtHorNeg02IniMLPD_Mac",
            descripcion:"HORARIO_DE_NEGOCIACION_02_INICIO"
        },
        {
            id:"#txtHorNeg02FinMLPD_Mac",
            descripcion:"HORARIO_DE_NEGOCIACION_02_FIN"
        },
        {
            id:"#txtHorIns01IniMLPD_Mac",
            descripcion:"HORARIO_DE_INSPECCION_01_INICIO"
        },
        {
            id:"#txtHorIns01FinMLPD_Mac",
            descripcion:"HORARIO_DE_INSPECCION_01_FIN"
        },
        {
            id:"#txtHorIns02IniMLPD_Mac",
            descripcion:"HORARIO_DE_INSPECCION_02_INICIO"
        },
        {
            id:"#txtHorIns02FinMLPD_Mac",
            descripcion:"HORARIO_DE_INSPECCION_02_FIN"
        },
        {
            id:"#txtIntNegMLPD_Mac",
            descripcion:"INTERVALO_NEGOCIACIONES"
        },
        {
            id:"#txtIntInsMLPD_Mac",
            descripcion:"INTERVALO_INSPECCIONES"
        }
        
        ];
        
        var mensaje = evaluarCamposVacios(data);
        if($.trim(mensaje).length!==0){  
            $("#mensajeMLPD_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
            gotoHead();
            return;
        }
        if(fechaSonCorrectasMLPD_Mac()=== false){
            $("#mensajeMLPD_Mac").html("<span class='lbFracaso'>VERIFIQUE QUE QUE LA HORA DE FIN SEA MAYOR QUE LA HORA INICIO</span>");
            gotoHead();
            return;
        }       
           
        $("#dialog-ConfirmaGuardarMLPD_Mac").dialog("open");
       
    });    
    
    $("#btnCancelarMLPD_Mac").click(function(){
        cerrarPestania();
    });
    $("#btnRegresarMLPD_Mac").click(function(){        
        cargaDinamicoComercial($("#idFlujoMLPD_Mac").val(),"accionMantenimientoLocalidadParametros","#divPadreMLP_Mac",{});        
    });
    
    asignaEventoKeyPress("#txtHorNeg01IniMLPD_Mac","#txtHorNeg01FinMLPD_Mac","#mensajeMLPD_Mac","#txtHorNeg02IniMLPD_Mac");
    asignaEventoKeyPress("#txtHorNeg02IniMLPD_Mac","#txtHorNeg02FinMLPD_Mac","#mensajeMLPD_Mac","#txtHorIns01IniMLPD_Mac");
    asignaEventoKeyPress("#txtHorIns01IniMLPD_Mac","#txtHorIns01FinMLPD_Mac","#mensajeMLPD_Mac","#txtHorIns02IniMLPD_Mac");
    asignaEventoKeyPress("#txtHorIns02IniMLPD_Mac","#txtHorIns02FinMLPD_Mac","#mensajeMLPD_Mac","#txtIntNegMLPD_Mac");
   
}

function asignaEventoKeyPress(txtHoraInicio,txtHoraFin,comMensaje,comSiguiente){
    saltoSiguiente(txtHoraInicio, txtHoraFin, null, null, function(){
        setMensaje(comMensaje, "", 3);
        if($(txtHoraInicio).val().length==0){
            setMensaje(comMensaje, "MAL FORMATO DE HORA", 3);
            return;
        }        
    });
    saltoSiguiente(txtHoraFin, comSiguiente, null, null, function(){
        setMensaje(comMensaje, "", 3);
        if($(txtHoraFin).val().length==0){
            setMensaje(comMensaje, "MAL FORMATO DE HORA", 3);
            return;
        }
        validarHorasMLPD_Mac(txtHoraInicio,txtHoraFin,comMensaje,comSiguiente);
    });
//    $(txtHoraInicio).keypress(function(event){
//        if(event.which==13 || event.keyCode==9){
//            if(validaHora(this,this.value,comMensaje)){
//                $(txtHoraFin).attr('disabled', false);
//                $(txtHoraFin).focus();
//            }else{
//                $(txtHoraInicio).focus();
//                $(txtHoraFin).attr('disabled', true);
//            }
//            return false;
//        }
//    });
//    
//    $(txtHoraFin).keypress(function(event){
//        if(event.which==13 || event.keyCode==9){
//            if(validaHora(this,this.value,comMensaje)){
//                
//            }else{
//                $(txtHoraFin).focus();
//            }            
//            return false;
//        }
//    });
}

function validarHorasMLPD_Mac(txtHoraInicio,txtHoraFin,comMensaje, comSiguiente){
    var timeIni = $(txtHoraInicio).getTiempoEnMinutos();    
    var timeFin = $(txtHoraFin).getTiempoEnMinutos();
    if((timeIni - timeFin >= 0)){
        setMensaje(comMensaje, "HORA DE INICIO NO PUEDE SER MAYOR A HORA DE FIN", 3);  
        $(txtHoraFin).val('');
        gotoHead();
        return false;
    }
    if(comSiguiente != undefined && comSiguiente != null){
        $(comSiguiente).focus();    
    }
    
    return true;
//    var horaIni = $.trim($(txtHoraInicio).val()).toUpperCase().split(":");
//    var horaFin = $.trim($(txtHoraFin).val()).toUpperCase().split(":");
//    var hhIni = parseInt(horaIni[0],10);
//    var mmIni = parseInt(horaIni[1],10);
//    var hhFin = parseInt(horaFin[0],10);
//    var mmFin = parseInt(horaFin[1],10);        
//    var amPmIni = $.trim($(txtHoraInicio).val()).toUpperCase().split(" ")[1];
//    var amPmFin = $.trim($(txtHoraFin).val()).toUpperCase().split(" ")[1];        
//    if((hhFin>=hhIni) &&((amPmFin==amPmIni) || (amPmFin="PM"))){
//        if(hhFin==hhIni){
//            if(mmFin<=mmIni){                    
//                
//            }else{
//                
//            //$(comMensaje).html("<p class='lbinfo'>Los Campos con Asterisco(*) son Obligatorios</p>");
//            }
//        }else{
//            $(comSiguiente).focus();
//        //$(comMensaje).html("<p class='lbinfo'>Los Campos con Asterisco(*) son Obligatorios</p>");
//        }
//    }else{
//        if((amPmFin=="PM" && amPmIni=="AM")){
//            //$(comMensaje).html("<p class='lbinfo'>Los Campos con Asterisco(*) son Obligatorios</p>");
//            $(comSiguiente).focus();
//        }else{
//            $(comMensaje).html("<span class='lbFracaso'>HORA DE INICIO NO PUEDE SER MAYOR A HORA DE FIN</span>");
//            gotoHead();
//            return false;
//        }            
//    }

}

function filtrarListaMLPD_Mac(listaLocalidad,listaIdLocalidad){
    mac_listaLocalidadFiltrada={};
    var k=0;
    for(var i in listaLocalidad){
        var flag=true;
        for(var j in listaIdLocalidad){
            flag=(listaLocalidad[i].id==listaIdLocalidad[j])?true:false;
            if(flag)break;
        }
        if(!flag){
            mac_listaLocalidadFiltrada[k]=listaLocalidad[i];
            k++;
        }
    }

}
