function inicializar_mac_enviarRecursoApelacionASunass(){
    $("#btnEnviarApelacionASunassEAS_Mac").button();
    estilizaBoton("#btnEnviarApelacionASunassEAS_Mac", BTN.ATENDER_ENVIAR);    
    $("#btnBuscarEAS_Mac").button();
    estilizaBoton("#btnBuscarEAS_Mac", BTN.BUSCAR);       
    
    saltoSiguiente("#txtNumApelacionBuscarEAS_Mac", "#btnBuscarEAS_Mac");
    
    buscaEscogeDocumento({
        input:"#txtNumApelacionBuscarEAS_Mac",
        btn:"#btnBuscarEAS_Mac",
        tipo:TIPO_DOC_BED.APELACION
    });
    
    crearDialogMensajeConfirmacion("#dialog-EnviarApelacionASunassEAS_Mac" , null, 
        function(){
            enviarRecursoApelacionASunassEAS_Mac();
        }, null, "&#191; Est&aacute; Seguro de enviar apelaci&oacute;n a SUNASS ?");

    $("#btnBuscarEAS_Mac").click(function(){        
        $("#mensajeEAS_Mac").text("");
        if($("#txtNumApelacionBuscarEAS_Mac").val()!=''){
            buscarDatosApelacionEAS_Mac($("#txtNumApelacionBuscarEAS_Mac").val());
        }
        else{
            $("#mensajeEAS_Mac").html("<span class='lbFracaso'>INGRESE el N\u00B0 de APELACI&Oacute;N</span>"); 
            $("#txtNumApelacionBuscarEAS_Mac").focus();
        }        
    });
    $("#btnEnviarApelacionASunassEAS_Mac").click(function(){        
        $("#mensajeEAS_Mac").text("");
        if($("#txtNumApelacionEAS_Mac").val()!=''){
            if($("#txtFechaEAS_Mac").val().length === 0) $("#mensajeEAS_Mac").html("<span class='lbFracaso'>DEBE INDICAR UNA FECHA DE ENVIO</span>"); 
            else
                $("#dialog-EnviarApelacionASunassEAS_Mac" ).dialog("open");
        }
        else{
            $("#mensajeEAS_Mac").html("<span class='lbFracaso'>NO SE HA REALIZADO LA B\xDASQUEDA DE LA APELACI\xD3ON</span>"); 
            $("#txtNumApelacionBuscarEAS_Mac").focus();
        }        
    });
    
    $("#txtFechaEAS_Mac").datepicker({
        showWeek: false,
        changeMonth: true,
        changeYear: true,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        maxDate: new Date(),
        onSelect: function (dateText, inst) {
            setTimeout(function () {
                $("#btnEnviarApelacionASunassEAS_Mac").focus();
            }, 100);
        }
    });
}
function buscarDatosApelacionEAS_Mac(numApelacion){
    ajaxGeneral( "buscarDatosApelacion.htm", {
        numApelacion:numApelacion
    }, function(){
        setMensaje("#mensajeEAS_Mac","BUSCANDO...",1);                    
        adcoui("#btnBuscarEAS_Mac",false);
        adcoui("#btnEnviarApelacionASunassEAS_Mac",false);
        limpiarDatosEAS_Mac();
    }, function(data){
        ejecutarSuccessDefault(data, 
            function(mensaje, datar){
                var datare = JSON.parse(datar);
                $("#mensajeEAS_Mac").html(mensaje);
                $("#txtNumApelacionEAS_Mac").val(numApelacion);
                $("#codCatastralEAS_Mac").val(datare.codCatastral);
                $("#nomClienteEAS_Mac").val(datare.nombreCliente);
                $("#desApelacionEAS_Mac").val(datare.desReclamo);
                $("#direccionEAS_Mac").val(datare.direccion);                 
                $("#txtNumReclamoEAS_Mac").val(datare.numReclamo);                 
                $("#txtNumInscripcionEAS_Mac").val(datare.numInscripcion);                 
                adcoui("#btnBuscarEAS_Mac",true);              
                adcoui("#btnEnviarApelacionASunassEAS_Mac",true);
                $("#txtFechaEAS_Mac").attr("disabled", false);
            }, function(mensaje){
                $("#mensajeEAS_Mac").html(mensaje);
                $("#txtNumApelacionBuscarEAS_Mac").focus();
                adcoui("#btnBuscarEAS_Mac",true);
                $("#txtFechaEAS_Mac").attr("disabled", true);
            }, function(mensaje){
                $("#mensajeEAS_Mac").html(mensaje);
                $("#txtNumApelacionBuscarEAS_Mac").focus();
                adcoui("#btnBuscarEAS_Mac",true);
                $("#txtFechaEAS_Mac").attr("disabled", true);
            });
    },   
    function(){
        $("#txtNumApelacionBuscarEAS_Mac").focus();
        adcoui("#btnBuscarEAS_Mac",true);
    },function(){});
}
function limpiarDatosEAS_Mac(){
    $("#txtNumApelacionEAS_Mac").val("");
    $("#codCatastralEAS_Mac").val("");
    $("#nomClienteEAS_Mac").val("");
    $("#desApelacionEAS_Mac").val("");
    $("#direccionEAS_Mac").val(""); 
}
function enviarRecursoApelacionASunassEAS_Mac(){
    var numApelacion=$("#txtNumApelacionEAS_Mac").val();
    var idAreaActual=$("#hddIdAreaEAS_Mac").val();
    ajaxGeneral( "enviarRecursoApelacionASunass.htm", {
        numApelacion:numApelacion,
        idAreaActual:idAreaActual,
        fechaEnvio:$("#txtFechaEAS_Mac").val()
    }, function(){
        setMensaje("#mensajeEAS_Mac","ENVIANDO...",1);                    
        adcoui("#btnBuscarEAS_Mac",false);
        adcoui("#btnEnviarApelacionASunassEAS_Mac",false);
    }, function(data){
        ejecutarSuccessDefault(data, 
            function(mensaje, datar){
                $("#mensajeEAS_Mac").html(mensaje);
                adcoui("#btnBuscarEAS_Mac",true);
            }, function(mensaje){
                $("#mensajeEAS_Mac").html(mensaje);
                $("#txtNumApelacionBuscarEAS_Mac").focus();
                adcoui("#btnBuscarEAS_Mac",true);
            }, function(mensaje){
                $("#mensajeEAS_Mac").html(mensaje);
                $("#txtNumApelacionBuscarEAS_Mac").focus();
                adcoui("#btnBuscarEAS_Mac",true);
            });
    },   
    function(){
        $("#txtNumApelacionBuscarEAS_Mac").focus();
        adcoui("#btnBuscarEAS_Mac",true);
    },function(){});
}