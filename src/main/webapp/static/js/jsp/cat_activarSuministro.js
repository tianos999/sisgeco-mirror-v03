function iniciar_activarSuministro_CAT(){
    $("#divOpcionesRSA_Cat").hide();
    crearDialogMensajeConfirmacion("#dialog-btnActivarSuministro_CAT",function(){
        verificarCheckActivarSumin_Cat();
    },
    function(){
        function_activarSuministro_Cat();
        $("#txtNumInscripActivarSumin_CAT").focus();
    },
    null ,null );
    $("#txtNumInscripActivarSumin_CAT").focus();
    $("#btnActivarSuministro_CAT").button();
    estilizaBoton("#btnActivarSuministro_CAT", BTN.ACTUALIZAR_RECARGAR);
    $("#btnBuscarActivarSumin_CAT").button();
    estilizaBoton("#btnBuscarActivarSumin_CAT", BTN.BUSCAR);
    $("#btnActivarSuministro_CAT").button("option","disabled", true);  
    adco("#txtObservacionesAS_Cat", false);
    saltoSiguiente("#txtNumInscripActivarSumin_CAT", "#btnBuscarActivarSumin_CAT","num" );
    saltoSiguiente("#txtObservacionesAS_Cat", "#btnActivarSuministro_CAT");
    buscaEscogeSuministro({
        input:'#txtNumInscripActivarSumin_CAT',
        btn:'#btnBuscarActivarSumin_CAT'
    });
    $("#btnBuscarActivarSumin_CAT").click(function(){
        var num_inscripcion = $("#txtNumInscripActivarSumin_CAT").val();
        if(num_inscripcion != "")
            funcion_ajax_carga_datos_ActivarSuministro(num_inscripcion); 
        else
            $("#mensajeactivarSumin_CAT").html("<span class='lbFracaso'> INGRESE N&Uacute;MERO DE INSCRIPCI&Oacute;N</span>");
    });  
    
    $("#btnActivarSuministro_CAT").click(function (){
        if(isNotVacio($("#txtObservacionesAS_Cat").val())){
            $("#dialog-btnActivarSuministro_CAT").dialog("open");     
        }else{
            setMensaje("#mensajeactivarSumin_CAT", "FALTA INDICAR LAS OBSERVACIONES. POR FAVOR COMPLETE LOS DATOS.", MSG.FRACASO);
            $("#txtObservacionesAS_Cat").focus();
        }  
    });
    $("#chkTitularActivarSumin_Cat").click(function (){        
        if(valch("#chkTitularActivarSumin_Cat")){
            $("#btnActivarSuministro_CAT").button("option","disabled", false);
            adco("#txtObservacionesAS_Cat", true);
        }else{
            $("#btnActivarSuministro_CAT").button("option","disabled", true);
            adco("#txtObservacionesAS_Cat", false);
        }
    });
}

    
function funcion_ajax_carga_datos_ActivarSuministro(num_incripcion){
    deshabilitarComponentesActivarSumi_Cat();
    ajaxGeneral("cargarDatos_ActivarSuministro.htm", {
        numInscripcion:num_incripcion
    },
    function(){
        setMensaje("#mensajeactivarSumin_CAT","BUSCANDO...", MSG.INFO);
        adcoui("#btnActivarSuministro_CAT", false);
        adco("#txtObservacionesAS_Cat", false);
    },
    function(data){            
        ejecutarSuccessDefault(data, 
            function(mensaje, data){
                var datar = JSON.parse(data);               
                $("#mensajeactivarSumin_CAT").html(mensaje);               
                $("#numInscripActivarSumin_CAT").val(num_incripcion);
                $("#nomClienteUltActivarSumin_CAT").val(datar.nombreCliente);
                $("#codCatastralActivarSumin_CAT").val(datar.codCatastral);
                $("#direccionUltActivarSumin_CAT").val(datar.direccionPredio); 
                $("#txtDescTipoSuministroActivarSumin_CAT").val(datar.descTipoSuministro);        
                $("#descTipoPredioActivarSumin_CAT").val(datar.descTipoPredio);            
                $("#divOpcionesRSA_Cat").show();
                if(datar.tipoSuministro === TIPOSUMINISTRO.MULTIFAMILIAR_PRINCIPAL){
                    $("#trActivarSumHijo_Cat").show();
                    $("#divActivarFacturacionRSA_Cat").hide();                    
                    mdch("#chkActivarFacturacionSumin_Cat", false);
                }else{
                    $("#trActivarSumHijo_Cat").hide();                    
                    $("#divActivarFacturacionRSA_Cat").show();
                    mdch("#chkActivarFacturacionSumin_Cat", datar.flagActivarFacturacion);
                } 
                $("#tipoPredioActivarSumim_CAT").val(datar.tipoPredio);                 
                if(datar.tipoPredio === ESTADO_PREDIO.ANULADO){
                    $("#descTipoPredioActivarSumin_CAT").css("font-weight","bold");
                    $("#trActivarPredioSum_Cat").show();
                }else{
                    $("#descTipoPredioActivarSumin_CAT").css("font-weight","normal"); 
                    $("#trActivarPredioSum_Cat").hide();
                }                
            }, 
            function(mensaje){
                $("#mensajeactivarSumin_CAT").html(mensaje);
            },
            function(mensaje){
                $("#mensajeactivarSumin_CAT").html(mensaje);
            });

    },
    function(){
        $("#btnBuscarActivarSumin_CAT").button('option','disabled',false);
    },
    function(){
        $("#btnBuscarActivarSumin_CAT").button('option','disabled',false);
        $("#txtNumInscripActivarSumin_CAT").focus();
    });
}
function  function_activarSuministro_Cat(){
    ajaxGeneral("activarSuministro.htm", {
        numInscripcion: $("#numInscripActivarSumin_CAT").val(),
        opActivarPredio: valch("#chkActivarSuministrosPredio_Cat"),
        opActivarSuministroHijo: valch("#chkActivarSuministrosHijos_Cat"),
        flagActivarFacturacion: valch("#chkActivarFacturacionSumin_Cat"),
        observaciones: $("#txtObservacionesAS_Cat").val().trim()
    },
    function(){
        $("#mensajeactivarSumin_CAT").html("<p class='lbinfo2'> Guardando...</p>");
        adcoui("#btnBuscarActivarSumin_CAT",false);
    },
    function(data){            
        ejecutarSuccessDefault(data, 
            function(mensaje, data){               
                $("#mensajeactivarSumin_CAT").html(mensaje); 
                deshabilitarComponentesActivarSumi_Cat();
            }, 
            function(mensaje){
                $("#mensajeactivarSumin_CAT").html(mensaje);
                $("#btnActivarSuministro_CAT").button('option','disabled',true);
                adco("#txtObservacionesAS_Cat", false);
            },
            function(mensaje){
                $("#mensajeactivarSumin_CAT").html(mensaje);
                $("#btnActivarSuministro_CAT").button('option','disabled',true);
                adco("#txtObservacionesAS_Cat", false);
            });
    },
    function(){
        $("#btnBuscarActivarSumin_CAT").button('option','disabled',false);
        $("#btnActivarSuministro_CAT").button('option','disabled',true);
        adco("#txtObservacionesAS_Cat", false);
    },
    function(){
        $("#btnActivarSuministro_CAT").button('option','disabled',true);        
        $("#txtNumInscripActivarSumin_CAT").focus();
        adcoui("#btnBuscarActivarSumin_CAT",true);
        adco("#txtObservacionesAS_Cat", false);
    });
}
function deshabilitarComponentesActivarSumi_Cat()
{
    $("#divOpcionesRSA_Cat").hide();
    $(".rstSuministroActivarSumi_Cat").each(function(){
        $(this).val("");
    });
    $("#txtObservacionesAS_Cat").val("");
    $("#btnBuscarActivarSumin_CAT").button("option","disabled",true);
    mdch("#chkTitularActivarSumin_Cat", false);        
}

function verificarCheckActivarSumin_Cat(){
    var mensaje = "";
    if(valch("#chkActivarSuministrosPredio_Cat")) mensaje +=", <u>ACTIVAR PREDIO </u>";
    if(valch("#chkActivarSuministrosHijos_Cat")) mensaje +=", <u>ACTIVAR SUMINISTROS HIJOS</u>";
    $("#mensajeConfirmarActivarSumin_CAT").html(mensaje);
}
