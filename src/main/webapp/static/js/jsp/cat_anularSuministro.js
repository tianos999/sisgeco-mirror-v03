function inicializar_cat_anularSuministro(){
    $("#btnAnularSuministro").button();
    estilizaBoton("#btnAnularSuministro", BTN.ELIMINAR);
    $("#btnBuscar_AnularSumin").button();
    estilizaBoton("#btnBuscar_AnularSumin", BTN.BUSCAR);
    $("#btnAnularSuministro").button("option","disabled", true);
    $("#txtNumInscrip_AnularSumin").blur(function(){
        setSoloNumerosJQ(this);
    });
    
    saltoSiguiente("#txtNumInscrip_AnularSumin", "#btnBuscar_AnularSumin" );
    saltoSiguiente("#txtObservacionesANS_Cat", "#btnAnularSuministro" );
    buscaEscogeSuministro({
        input:'#txtNumInscrip_AnularSumin',
        btn:'#btnBuscar_AnularSumin'
    });
    $("#btnAnularSuministro").click(function (){
        if(isNotVacio($("#txtObservacionesANS_Cat").val())){
            $( "#dialog-AnularSuministro_Cat" ).dialog("open");
        }else{
            setMensaje("#mensajeAnularSuminAS_Cat", "FALTA INDICAR LAS OBSERVACIONES. POR FAVOR COMPLETE LOS DATOS.", MSG.FRACASO);
            $("#txtObservacionesANS_Cat").focus();
        }
    });
    
    $("#btnBuscar_AnularSumin").click(function(){
        funcion_ajax_carga_datos_Anularsuministro($("#txtNumInscrip_AnularSumin").val());        
    });
}
function funcion_ajax_carga_datos_Anularsuministro(numInscripcion){
    if($.trim(numInscripcion).length<1){
        $("#txtNumInscrip_AnularSumin").focus();
        return;
    }
    
    ajaxGeneral("cargarDatos_AnularSuministro.htm", { numInscripcion:numInscripcion },
    function(){
        deshabilitarComponentesAnS_Cat(true);
        setMensaje("#mensajeAnularSuminAS_Cat","BUSCANDO...",1);
        setMensaje("#msjPredioAS_Cat","",1);
    },
    function(data){            
        ejecutarSuccessDefault(data, 
        function(mensaje, data){
            var datar = JSON.parse(data);
            deshabilitarComponentesAnS_Cat(false);
            $("#mensajeAnularSuminAS_Cat").html(mensaje);               
            $("#numInscrip_AnularSumim").val(numInscripcion);
            $("#nomClienteUlt_AnularSumin").val(datar.dni_cliente+" - "+datar.nombreCliente);
            $("#codCatastral_AnularSumim").val(datar.codCatastral);
            $("#direccionUlt_AnularSumim").val(datar.direccionPredio); 
            $("#txtDescTipoSuministroAnS_Cat").val(datar.descTipoSuministro);
            if (datar.flagCompartePredio) {
                setMensaje("#msjPredioAS_Cat", "( PREDIO N\xB0 " + datar.numPredio + " NO PUEDE SER ANULADO PORQUE EST\xC1 VINCULADO A SUMINISTRO" + (datar.otrosSuministrosConPredio.length > 1 ? "S " : " ") + datar.otrosSuministrosConPredio + " )", MSG.INFO);
                adco("#chkAnularPredioAS_Cat", !datar.flagCompartePredio);
            }
            if(datar.idTipoSuministro === TIPOSUMINISTRO.MULTIFAMILIAR_PRINCIPAL)  $("#trAnularSumHijoAS_Cat").show();
            else   $("#trAnularSumHijoAS_Cat").hide();                
        }, 
        function(mensaje){ $("#mensajeAnularSuminAS_Cat").html(mensaje);  },
        function(mensaje){ $("#mensajeAnularSuminAS_Cat").html(mensaje); });

    },
    function(){
        $("#btnBuscar_AnularSumin").button('option','disabled',false);
    },
    function(){
        $("#btnBuscar_AnularSumin").button('option','disabled',false);
        $("#txtNumInscrip_AnularSumin").focus();
    });
}
function anular_suministroAS_Cat(){
    var dataPost = {  
        idSuministro:$("#numInscrip_AnularSumim").val(),
        opAnularPredio : $("#chkAnularPredioAS_Cat").is(":checked")? true: false,
        opAnularSuministroHijo: $("#chkAnularSuministrosHijosAS_Cat").is(":checked")? true: false,
        observaciones: $("#txtObservacionesANS_Cat").val().trim()
    };

    ajaxGeneral("anularSuministro.htm", dataPost, function(){
        $("#btnAnularSuministro").button("option","disabled",false);        
        adcoui("#btnBuscar_AnularSumin",false);
        adco("#txtObservacionesANS_Cat", true);
        $("#mensajeAnularSuminAS_Cat").html("<span class='lbinfo'>EJECUTANDO OPERACI&Oacute;N ... </span>");        
    }, function(datar){
        ejecutarSuccessDefault(datar, 
        function(mensaje, data){
            $("#mensajeAnularSuminAS_Cat").html(mensaje);
            deshabilitarComponentesAnS_Cat(true);
        },
        function(mensaje){
            $("#mensajeAnularSuminAS_Cat").html(mensaje); 
        },
        function(mensaje){ $("#mensajeAnularSuminAS_Cat").html(mensaje);}
    );

    }, function(){

    }, function(){
        $("#btnAnularSuministro").button("option","disabled",true);
        adcoui("#btnBuscar_AnularSumin",true);
        adco("#txtObservacionesANS_Cat", false);
    });
}

function deshabilitarComponentesAnS_Cat(valor)
{
    $(".rstAnularSuministroAS_Cat").each(function(){ $(this).val(""); });
    $("#trAnularSumHijoAS_Cat").hide();
    $("#chkAnularPredioAS_Cat").attr("disabled",valor);$("#chkAnularSuministrosHijosAS_Cat").attr("disabled",valor); 
    $("#chkAnularPredioAS_Cat").attr("checked",false);$("#chkAnularSuministrosHijosAS_Cat").attr("checked",false); 
    $("#btnAnularSuministro").button("option","disabled",valor);
    adco("#txtObservacionesANS_Cat", !valor);
    $("#txtNumInscrip_AnularSumin").val("");
    $("#txtObservacionesANS_Cat").val("");
}

function verificarCheckAS_Cat(){
    var mensaje = "";
    if($("#chkAnularPredioAS_Cat").is(":checked")) mensaje +=", <u>ANULAR PREDIO </u>";
    if($("#chkAnularSuministrosHijosAS_Cat").is(":checked")) mensaje +=", <u>ANULAR SUMINISTROS HIJOS</u>";
    $("#mensajeConfirmaAnularAS_Cat").html(mensaje);
}
function after_ready_cat_anularSuministro(){
    $("#trAnularSumHijoAS_Cat").hide();
    crearDialogMensajeConfirmacion("#dialog-AnularSuministro_Cat",function(){ verificarCheckAS_Cat(); },
    function(){ anular_suministroAS_Cat(); $("#txtNumInscrip_AnularSumin").focus();},
    null ,"\xbf EST\xc1 SEGURO DE ANULAR EL SUMINISTO ?");
    $("#txtNumInscrip_AnularSumin").focus();
    adco("#txtObservacionesANS_Cat", false);
}