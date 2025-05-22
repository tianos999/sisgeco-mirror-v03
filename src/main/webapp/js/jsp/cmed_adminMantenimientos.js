function iniciar_cmed_adminMantenimientos(listaMantOperacion,listaTipoMantenimiento,MiMantenimiento,clMep,diMep,numInscrip,estMedp, fechaActual){
    $("#btnEliminarMante").button();
    $("#btnGuardarMante").button();
    $("#btnRegresarMante").button();
        
    estilizaBoton("#btnGuardarMante", BTN.GUARDAR);
    estilizaBoton("#btnEliminarMante", BTN.ELIMINAR);
    estilizaBoton("#btnRegresarMante", BTN.ATRAS_REGRESAR);
    $("#btnEliminarMante").button('option','disabled', true);
    $("#op").hide();
    $( "#txtFechaMante" ).datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });
    ejecutarAccionChangeComponente("#txtFechaMante", function(){
        $("#txtIdOperacionMante").focus()
    });
    crearDialogMensajeConfirmacion("#dialog-confirmaGuardarMantenimientoAM_Cmed",
    null,function(){
        guardarMantenimientoAM_Cmed();
        $("#dialog-confirmaGuardarMantenimientoAM_Cmed").dialog("close");
    }, null,"\u00BF Seguro que desea guardar el mantenimiento del medidor ?");
            
    crearDialogMensajeConfirmacion("#dialog-confirmaEliminarMantenimientoAM_Cmed",
    null,function(){
        eliminarMantenimientoAM_Cmed();
        $("#dialog-confirmaEliminarMantenimientoAM_Cmed").dialog("close");
    }, null,"\u00BF Seguro que desea eliminar el mantenimiento del medidor ?");
    cargaDataAutoComp(listaMantOperacion,"#txtIdOperacionMante","#txtDescOperacionMante", "#txtObserMante",null,null,"702");
    cargaDataAutoComp(listaTipoMantenimiento,"#txtIdMotivoMante","#txtDescMotivoMante", "#txtFechaMante",null,null,"701");
    
    if($("#lblMante").text().length>0){
        $("#btnGuardarMante").button('option','disabled', false);
        $("#btnEliminarMante").button('option','disabled',false);
            
        ajaxGeneral("listaCombosManten.htm", {
            numMant:$("#lblMante").text()
        }, function(){}, function(datar){
            asignarValorAC("#txtIdMotivoMante","#txtDescMotivoMante",$.trim(datar));
        }, function(){}, function(){}, false);
    }
    var v=MiMantenimiento;
    if(v!=''){
        var objTO=JSON.parse(MiMantenimiento);
        $("#lblCodMedi").text(objTO.nro_medidor);
        $("#lblMante").text(objTO.nro_mantenimiento);
        $("#lblNumMovi").text(objTO.nro_movimiento);
        $("#txtFechaMante").val(objTO.fech_mante);
        $("#txtObserMante").val(objTO.observa);
        asignarValorAC("#txtIdMotivoMante","#txtDescMotivoMante",objTO.motivo);
        asignarValorAC("#txtIdOperacionMante","#txtDescOperacionMante",objTO.ope_mant);
        $("#op").text("1");
    }else{
        $("#op").text("0");
    }
    
    $("#btnGuardarMante").click(function(){
        if($("#txtIdMotivoMante").val()!="-1" && $("#txtFechaMante").val().length>0){
            if($("#txtIdOperacionMante").val().length >0){
                $("#dialog-confirmaGuardarMantenimientoAM_Cmed").dialog("open");
            }
            else{
                $("#mensajeAMM_Cmed").html("<label class='lbFracaso'>Debe Seleccionar tipo Operacion</label>");
            }
        }else{
            $("#mensajeAMM_Cmed").html("<label class='lbFracaso'>Debe Seleccionar un motivo y fecha de Mantenimiento</label>");
        }
    });

    
    $("#btnEliminarMante").click(function(){
        $("#dialog-confirmaEliminarMantenimientoAM_Cmed").dialog("open");
    });
    $("#txtFechaMante").keypress(function(event){
        if(event.which==13){            
            $("#txtIdOperacionMante").focus();
            return false;
        }
    });

    $("#btnRegresarMante").click(function(){
        cargaDinamicoComercial($('#idFlujo_AdminMante').val(),"accionAtras","#administrarMedidorPadre",{
            id:$("#lblCodMedi").text(),
            clMe:clMep,
            diMe:addslashes(diMep),
            numInscri:numInscrip,
            numMoviMeMov:$("#lblNumMovi").text(),
            estMed:estMedp
        });
    });   
}
function guardarMantenimientoAM_Cmed(){        
    var data=new Object();
    data.numMovi = $("#lblNumMovi").text();
    data.idMante = $("#lblMante").text();
    data.Motivo = $("#txtIdMotivoMante").val();
    data.fecha = $("#txtFechaMante").val();
    data.Obser= $("#txtObserMante").val().toUpperCase();
    data.opeMan= $("#txtIdOperacionMante").val();
    data.ope= $("#op").text();
    data.codMedi= $("#lblCodMedi").text();
        
    ajaxGeneral("guardarMante.htm", data,function(){
        $("#mensajeAMM_Cmed").html("<span class='lbinfo2'>Guardando...</span>");
        $("#btnGuardarMante").button('option','disabled',true);
    }, function(datar){            
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensajeAMM_Cmed").html(msg);
            $("#idMante").html("<label id='lblMante'>"+data+"</label>");
                
            $("#btnGuardarMante").button('option','disabled', true);
            $("#btnEliminarMante").button('option','disabled', true);
            //cargaDinamico($('#idFlujo_AdminMante').val(),"accionAtras",$("#lblCodMedi").text(),"${clMe}",addslashes("${diMe}"),"${numInscri}",$("#lblNumMovi").text(),null,null,$("#administrarMedidorPadre"),null,null,null,null,null,null,"${estMed}");
                
        }, function(msg){
            $("#mensajeAMM_Cmed").html(msg);
            $("#btnGuardarMante").button("option","disabled",false);
        }, function(msg){
            $("#mensajeAMM_Cmed").html(msg);
            $("#btnGuardarMante").button("option","disabled",false);
        });            
    }, function(){
            
    }, function(){
            
    });
        
}
    
function eliminarMantenimientoAM_Cmed(){
    var data=new Object();
    data.idMante = $("#lblMante").text();        
    ajaxGeneral("eliminaMantenimiento.htm", data,function(){
        $("#mensajeAMM_Cmed").html("<span class='lbinfo2'>Eliminando...</span>");
        $("#btnEliminarMante").button('option','disabled', true);
        $("#btnGuardarMante").attr('option','disabled',true);
    }, function(datar){            
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensajeAMM_Cmed").html(msg);
            setTimeout(function(){
                $("#btnGuardarMante").button('option','disabled', true);
                $("#btnEliminarMante").button('option','disabled', true);
                cargaDinamicoComercial($('#idFlujo_AdminMante').val(),"accionAtras","#administrarMedidorPadre",{
                    id:$("#lblCodMedi").text(),
                    clMe:"${clMe}",
                    diMe:addslashes("${diMe}"), 
                    numInscri:"${numInscri}",
                    numMoviMeMov:$("#lblNumMovi").text(),
                    estMed:"${estMed}"
                });
            },T_NORMAL);
        }, function(msg){
            $("#mensajeAMM_Cmed").html(msg);
            $("#btnGuardarMante").button("option","disabled",false);
        }, function(msg){
            $("#mensajeAMM_Cmed").html(msg);
            $("#btnGuardarMante").button("option","disabled",false);
        });            
    }, function(){
            
    }, function(){
            
    });
}