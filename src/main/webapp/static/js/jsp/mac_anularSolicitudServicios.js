/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */         
function inicializar_mac_anularSolicitudServicios(){
    crearComponentesASS_Mac();
    asignarEventosASS_Mac();    
    iniciarASS_Mac();
}

function crearComponentesASS_Mac(){
    $("#btnBuscarASS_Mac").button();
    estilizaBoton("#btnBuscarASS_Mac", BTN.BUSCAR);
    $("#btnAnularASS_Mac").button();
    estilizaBoton("#btnAnularASS_Mac", BTN.ELIMINAR);
    $("#btnNuevoASS_Mac").button();
    estilizaBoton("#btnNuevoASS_Mac", BTN.NUEVO);
    $("#btnCerrarASS_Mac").button();
    estilizaBoton("#btnCerrarASS_Mac", BTN.CANCELAR);
    limitarCajaTexto("#txtMotivoASS_Mac", 512);   
    buscaEscogeDocumento({
        input:"#txtNumSolicitudASS_Mac",
        btn:"#btnBuscarASS_Mac",
        tipo:TIPO_DOC_BED.SOLICITUD
    });
    
    crearDialogMensajeConfirmacion("#dialog-cerrarASS_Mac", null, 
        function(){
            cerrarASS_Mac();
        }, null, "&#191; DESEA SALIR DE ANULAR SOLICITUD ?");        
    crearDialogMensajeConfirmacion("#dialog-nuevoASS_Mac", null, 
        function(){
            recargarASS_Mac();
        }, null, "&#191; DESEA INICIAR UNA NUEVA B&Uacute;SQUEDA ?");        
    crearDialogMensajeConfirmacion("#dialog-anularASS_Mac", null, 
        function(){
            anularASS_Mac();
        }, null, "&#191; DESEA ANULAR LA SOLICITUD ?");
}

function recargarASS_Mac(){
    cargaDinamicoComercial($("#txtHFlujoASS_Mac").val(), 'recargar', '#divPadreASS_Mac');
}
function cerrarASS_Mac(){
    cerrarPestania();
}
function anularASS_Mac(){
    var url = "anularSolicitudServicio.htm";
    ajaxGeneral(url,    {
        numSolicitud:$("#txtNumSolicitudASS_Mac").val(),
        motivo:$("#txtMotivoASS_Mac").val()
    },    function(){
        adcoui("#btnBuscarASS_Mac", false);        
        adcoui("#btnAnularASS_Mac", false);        
        setMensaje("#mensajeASS_Mac", "BUSCANDO...", 2);
    },
    function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){            
            setMensaje("#mensajeASS_Mac", mensaje, 2);
        }, function(mensaje){
            setMensaje("#mensajeASS_Mac", mensaje, 3);
            adcoui("#btnAnularASS_Mac", true);        
        },function(mensaje){
            setMensaje("#mensajeASS_Mac", mensaje, 4);
            adcoui("#btnAnularASS_Mac", true);       
        });
    },function(){
        adcoui("#btnAnularASS_Mac", true);        
    },function(){ 
        adcoui("#btnBuscarASS_Mac", true);
        $("#txtNumSolicitudASS_Mac").focus();
    });
}

function asignarEventosASS_Mac(){
    saltoSiguiente("#txtNumSolicitudASS_Mac", "#btnBuscarASS_Mac", 'num');
    saltoSiguiente("#txtMotivoASS_Mac", "#btnAnularASS_Mac");
    
    $("#btnCerrarASS_Mac").click(function (){
        $("#dialog-cerrarASS_Mac").dialog('open'); 
    });
    $("#btnNuevoASS_Mac").click(function (){
        $("#dialog-nuevoASS_Mac").dialog('open'); 
    });
    $("#btnAnularASS_Mac").click(function (){
        var motivo = $("#txtMotivoASS_Mac").val();
        if(motivo.length==0){
            setMensaje("#mensajeASS_Mac", "INGRESE MOTIVO DE ANUALCION", 3);
            $("#txtMotivoASS_Mac").focus();
            return;
        }        
        $("#dialog-anularASS_Mac").dialog('open'); 
    });
    $("#btnBuscarASS_Mac").click(function (){
        var solicitud = $("#txtNumSolicitudASS_Mac").val();
        limpiarDatosASS_Mac();
        if(solicitud.length ==0){            
            setMensaje("#mensajeASS_Mac", "INGRESE UN NUMERO DE SOLICITUD", 3);
            $("#txtNumSolicitudASS_Mac").focus();
            return;
        }
        buscarASS_Mac();
    });
}

function buscarASS_Mac(){
    var url = "buscarSolicitudServicioAnular.htm";
    ajaxGeneral(url,    {
        numSolicitud:$("#txtNumSolicitudASS_Mac").val()
    },    function(){
        adcoui("#btnBuscarASS_Mac", false);        
        setMensaje("#mensajeASS_Mac", "BUSCANDO...", 2);
    },
    function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            data= JSON.parse(data);
            llenarDatosASS_Mac(data);
            setMensaje("#mensajeASS_Mac", mensaje, 2);
            $("#txtMotivoASS_Mac").focus();
        }, function(mensaje){
            setMensaje("#mensajeASS_Mac", mensaje, 3);
            $("#txtNumSolicitudASS_Mac").focus();
        },function(mensaje){
            setMensaje("#mensajeASS_Mac", mensaje, 4);
            $("#txtNumSolicitudASS_Mac").focus();
        });
    },function(){
        $("#txtNumSolicitudASS_Mac").focus();
    },function(){ 
        adcoui("#btnBuscarASS_Mac", true);        
    });
}

function llenarDatosASS_Mac(data){

    $("#lblNumSolicitudASS_Mac").html(data.numSolicitud);
    $("#lblEstadoSolicitudASS_Mac").html(data.estadoSolicitud.descripcion);
    $("#lblFechaSolicitudASS_Mac").html(data.fechaEmision);
    if(data.reciboColateral==""){
        $("#lblReciboColateralASS_Mac").html("---");
        $("#lblEstadoReciboASS_Mac").html("---");
        $("#lblFechaReciboASS_Mac").html("---");   
    }else{
        $("#lblReciboColateralASS_Mac").html(data.reciboColateral);
        $("#lblEstadoReciboASS_Mac").html(data.estadoRecibo.descripcion);
        $("#lblFechaReciboASS_Mac").html(data.fechaVencimientoRecibo);   
    }    
    $("#lblSolicitanteASS_Mac").html(data.numDocSolicitante+" - "+data.nombreSolicitante);
    $("#lblDirSolicitanteASS_Mac").html(data.direccionSolicitante);
    adcoui("#btnAnularASS_Mac", true);

}

function iniciarASS_Mac(){
    adcoui("#btnBuscarASS_Mac", true);
    adcoui("#btnAnularASS_Mac", false);
    $("#txtNumSolicitudASS_Mac").focus();    
    setMensaje("#mensajeASS_Mac", "INGRESE UN N&Uacute;MERO DE SOLICITUD", 1);
}

function limpiarDatosASS_Mac(){
    adcoui("#btnAnularASS_Mac", false);
    setMensaje("#mensajeASS_Mac", "", 0);
    $("#divDatosASS_Mac label").html("");
    $("#txtMotivoASS_Mac").val("");
}
