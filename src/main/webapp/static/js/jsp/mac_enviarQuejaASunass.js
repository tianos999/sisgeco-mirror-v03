function inicializar_mac_enviarQuejaASunass(fechaActual){
    $("#btnEnviarQuejaASunassEQS_Mac").button();
    estilizaBoton("#btnEnviarQuejaASunassEQS_Mac", BTN.ATENDER_ENVIAR);    
    $("#btnBuscarEQS_Mac").button();
    estilizaBoton("#btnBuscarEQS_Mac", BTN.BUSCAR);       
    
    saltoSiguiente("#txtNumQuejaBuscarEQS_Mac", "#btnBuscarEQS_Mac");
        
    crearDialogMensajeConfirmacion("#dialog-EnviarQuejaASunassEQS_Mac" , null, 
        function(){
            enviarQuejaASunassEQS_Mac();
        }, null, "&#191; Est&aacute; Seguro de enviar la queja a SUNASS ?");

    $("#btnBuscarEQS_Mac").click(function(){        
        $("#mensajeEQS_Mac").text("");
        if($("#txtNumQuejaBuscarEQS_Mac").val()!=''){
            buscarDatosQuejaEQS_Mac($("#txtNumQuejaBuscarEQS_Mac").val());
        }
        else{
            $("#mensajeEQS_Mac").html("<span class='lbFracaso'>INGRESE EL N\u00B0 DE QUEJA</span>"); 
            $("#txtNumQuejaBuscarEQS_Mac").focus();
        }        
    });
    $("#btnEnviarQuejaASunassEQS_Mac").click(function(){        
        $("#mensajeEQS_Mac").text("");
        if($("#txtNumQuejaBuscarEQS_Mac").val()!='' && $("#txt_fechaEnvioEQS_Mac").val()!=''){
            $("#dialog-EnviarQuejaASunassEQS_Mac" ).dialog("open");
        }else if($("#txt_fechaEnvioEQS_Mac").val()==''){
            $("#mensajeEQS_Mac").html("<span class='lbFracaso'>FALTA INGRESAR LA FECHA DE ENVIO A SUNNAS</span>"); 
            $("#txt_fechaEnvioEQS_Mac").focus();
        }
        else{
            $("#mensajeEQS_Mac").html("<span class='lbFracaso'>NO SE HA REALIZADO LA B\xDASQUEDA DE QUEJA</span>"); 
            $("#txtNumQuejaBuscarEQS_Mac").focus();
        }        
    });
    $("#txt_fechaEnvioEQS_Mac").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });
}
function buscarDatosQuejaEQS_Mac(numQueja){
    ajaxGeneral( "buscarDatosQueja.htm", {
        numQueja:numQueja
    }, function(){
        setMensaje("#mensajeEQS_Mac","BUSCANDO...",1);                    
        adcoui("#btnBuscarEQS_Mac",false);
        adcoui("#btnEnviarQuejaASunassEQS_Mac",false);
       // limpiarDatosEQS_Mac();
    }, function(data){
        ejecutarSuccessDefault(data, 
            function(mensaje, datar){
                var datare = JSON.parse(datar);
                $("#mensajeEQS_Mac").html(mensaje);
                $("#txtNumQuejaEQS_Mac").val(datare.numQueja);
                $("#txtNumReclamoProblemaEQS_Mac").val(datare.numReclamoProblema);
                $("#txtNumInscripcionEQS_Mac").val(datare.numInscripcion);
                $("#argumentoEQS_Mac").val(datare.argumento);
                $("#desReclamoProblemaEQS_Mac").val(datare.descripcionRecPro);                 
                $("#nomClienteEQS_Mac").val(datare.cliente);                 
                $("#direccionClienteEQS_Mac").val(datare.direccionCliente);
                (datare.tipoDocumentoQueja=='1')?cambiarEtiquetas('PROBLEMA'):cambiarEtiquetas('RECLAMO');  
                adcoui("#btnBuscarEQS_Mac",true);
                adcoui("#btnEnviarQuejaASunassEQS_Mac",true);
            }, function(mensaje){
                $("#mensajeEQS_Mac").html(mensaje);
                $("#txtNumQuejaBuscarEQS_Mac").focus();
                adcoui("#btnBuscarEQS_Mac",true);
                $(".txtLabel").val('');
            }, function(mensaje){
                $("#mensajeEQS_Mac").html(mensaje);
                $("#txtNumQuejaBuscarEQS_Mac").focus();
                adcoui("#btnBuscarEQS_Mac",true);

            });
    },   
    function(){
        $("#txtNumQuejaBuscarEQS_Mac").focus();
        adcoui("#btnBuscarEQS_Mac",true);
    },function(){});
}
function cambiarEtiquetas(valor){
     setMensaje("#txtNumRecPro", "N&#176 DE "+valor, 4);
     setMensaje("#txtDesRecPro", "DESCRIPCI&Oacute;N DE "+valor, 4);
}
function limpiarDatosEQS_Mac(){
    $("#txtNumApelacionEQS_Mac").val("");
    $("#codCatastralEQS_Mac").val("");
    $("#nomClienteEQS_Mac").val("");
    $("#desApelacionEQS_Mac").val("");
    $("#direccionEQS_Mac").val(""); 
}
function enviarQuejaASunassEQS_Mac(){
    var numQueja=$("#txtNumQuejaEQS_Mac").val();
    var idAreaActual=$("#hddIdAreaEQS_Mac").val();
    var numRecPro=$("#txtNumReclamoProblemaEQS_Mac").val();
    var fechaEnvio=$("#txt_fechaEnvioEQS_Mac").val();
    ajaxGeneral( "enviarQuejaASunass.htm", {
        numQueja:numQueja,
        idAreaActual:idAreaActual,
        numRecPro:numRecPro,
        fechaEnvio:fechaEnvio
    }, function(){
        setMensaje("#mensajeEQS_Mac","ENVIANDO...",1);                    
        adcoui("#btnBuscarEQS_Mac",false);
        adcoui("#btnEnviarQuejaASunassEQS_Mac",false);
    }, function(data){
        ejecutarSuccessDefault(data, 
            function(mensaje, datar){
                $("#mensajeEQS_Mac").html(mensaje);
                adcoui("#btnBuscarEQS_Mac",true);
            }, function(mensaje){
                $("#mensajeEQS_Mac").html(mensaje);
                $("#txtNumQuejaBuscarEQS_Mac").focus();
                adcoui("#btnBuscarEQS_Mac",true);
            }, function(mensaje){
                $("#mensajeEQS_Mac").html(mensaje);
                $("#txtNumQuejaBuscarEQS_Mac").focus();
                adcoui("#btnBuscarEQS_Mac",true);
            });
    },   
    function(){
        $("#txtNumQuejaBuscarEQS_Mac").focus();
        adcoui("#btnBuscarEQS_Mac",true);
    },function(){});
}