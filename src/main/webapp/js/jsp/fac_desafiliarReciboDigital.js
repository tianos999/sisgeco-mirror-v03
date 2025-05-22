function inicializar_fac_desafiliarReciboDigital() {
    crearComponentesDesafiReciDigital_FAC();
    asignarEventosDesafiReciDigital_FAC();
    iniciarDesafiReciDigital_FAC();
}
function crearComponentesDesafiReciDigital_FAC() {
    $("#btnRecargarDesafiReciDigital_FAC").button();
    $("#btnCerrarDesafiReciDigital_FAC").button();
    $("#btnBuscarDesafiReciDigital_FAC").button();
    $("#btnBuscarAvanzadaDesafiReciDigital_FAC").button();
    $("#btnRegistrarDesafiReciDigital_FAC").button();
    estilizaBoton("#btnBuscarDesafiReciDigital_FAC", BTN.BUSCAR);
    estilizaBoton("#btnBuscarAvanzadaDesafiReciDigital_FAC", BTN.BUSCAR);
    estilizaBoton("#btnRecargarDesafiReciDigital_FAC", BTN.ACTUALIZAR_RECARGAR);
    estilizaBoton("#btnRegistrarDesafiReciDigital_FAC", BTN.GUARDAR);
    estilizaBoton("#btnCerrarDesafiReciDigital_FAC", BTN.CANCELAR);
    $("#trHidden_DesafiReciDigital_FAC").hide();
    saltoSiguiente("#txtNumInscripcionDesafiReciDigital_FAC", "#btnBuscarDesafiReciDigital_FAC", 'num');
    saltoSiguiente("#txtMotivoDesafiReciDigital_FAC", "#btnRegistrarDesafiReciDigital_FAC");
    limitarCajaTexto("#txtMotivoDesafiReciDigital_FAC", 200);
    setNoComillasJQ("#txtMotivoDesafiReciDigital_FAC");
    buscaEscogeSuministro({
        input: '#txtNumInscripcionDesafiReciDigital_FAC',
        btn: '#btnBuscarDesafiReciDigital_FAC'
    });
    crearDialogMensajeConfirmacion("#dialog-cerrarDesafiReciDigital_FAC", null, function () {
        cerrarPestania();
    }, null, "&#191;DESEA CERRAR LA VENTANA DE DESAFILIAR DEL RECIBO DIGITAL?");
    
    crearDialogMensajeConfirmacion("#dialog-registrarDesafiReciDigital_FAC", null, function () {
        registrarDesafiliacionReciboDigital_FAC();
    }, null, "&#191;SEGURO DE REGISTRAR LA DESAFILIACI\xF3N DEL RECIBO DIGITAL?");
}

function asignarEventosDesafiReciDigital_FAC() {
    $("#btnRecargarDesafiReciDigital_FAC").click(function () {
        cargaDinamicoComercial($("#idFlujoDesafiReciDigital_FAC").val(), "recargar", "#divPadreDesafiReciDigital_FAC");
    });

    $("#btnCerrarDesafiReciDigital_FAC").click(function () {
        $("#dialog-cerrarDesafiReciDigital_FAC").dialog('open');
    });
    
    $("#btnBuscarDesafiReciDigital_FAC").click(function () {
        if ($.trim($("#txtNumInscripcionDesafiReciDigital_FAC").val()).length === 0) {
            $("#mensajeDesafiReciDigital_FAC").html("<span class='lbFracaso'>INGRESE N&Uacute;MERO DE SUMINISTRO</span>");
            $("#txtNumInscripcionDesafiReciDigital_FAC").focus();
            return;
        } else {
            buscarTbSuministroReciboDigitalParaDesafiliar_DesafiReciDigital_FAC($("#txtNumInscripcionDesafiReciDigital_FAC").val());
        }
    });
    $("#btnBuscarAvanzadaDesafiReciDigital_FAC").click(function () {
        $("#btnBuscarAvanzadaDesafiReciDigital_FAC").button('option', 'disabled', true);
        var comp = {
            input: '#txtNumInscripcionDesafiReciDigital_FAC',
            btn: '#btnBuscarDesafiReciDigital_FAC'
        };
        busquedaAvanzadaButton(comp);
        $("#btnBuscarAvanzadaDesafiReciDigital_FAC").button('option', 'disabled', false);
    });
    
    $("#btnRegistrarDesafiReciDigital_FAC").click(function () {
        if($.trim($("#lblIdAfiliacion_DesafiReciDigital_FAC").html()).length > 0) {
            var comp_derivarSolicitud = [
                {   id:"#txtMotivoDesafiReciDigital_FAC", descripcion:"MOTIVO" }
            ];
            var mensaje = evaluarCamposVacios(comp_derivarSolicitud);           
            if($.trim(mensaje).length!=0) {
                $("#mensajeDesafiReciDigital_FAC").html("<span class='lbFracaso'>CAMPO FALTANTE: "+mensaje+" </span>");
            } else{
                $("#mensajeDesafiReciDigital_FAC").html("");
                $("#dialog-registrarDesafiReciDigital_FAC").dialog('open');
            }
        }
    });
}

function iniciarDesafiReciDigital_FAC() {
    adcoui("#btnRegistrarDesafiReciDigital_FAC", false);
    $("#txtNumInscripcionDesafiReciDigital_FAC").focus();
}

function buscarTbSuministroReciboDigitalParaDesafiliar_DesafiReciDigital_FAC(numSuministro) {
    ajaxGeneral("buscarTbSuministroParaDesafiliarReciboDigital.htm", {
        numInscripcion: numSuministro
    },
    function () {
        setMensaje("#mensajeDesafiReciDigital_FAC", "BUSCANDO SUMINISTRO AFILIADO AL RECIBO DIGITAL...", 1);
        $(".clDesafiReciboDigital_FAC").html("");
        $("#txtMotivoDesafiReciDigital_FAC").val("");
        adcoui("#btnBuscarDesafiReciDigital_FAC", false);
        adcoui("#btnBuscarAvanzadaDesafiReciDigital_FAC", false);
        adcoui("#btnRegistrarDesafiReciDigital_FAC", false);
        adco("#txtMotivoDesafiReciDigital_FAC", false);
    },
            function (datar) {
                ejecutarSuccessDefault(datar,
                        function (msg, datat) {
                            $("#mensajeDesafiReciDigital_FAC").html(msg);
                            $("#txtNumInscripDesafiReciDigital_FAC").val(numSuministro);
                            var datos = JSON.parse(datat);
                            llenarDatosDesafiReciDigital_FAC(datos);
                            adcoui("#btnRegistrarDesafiReciDigital_FAC", true);
                            adco("#txtMotivoDesafiReciDigital_FAC", true);
                            $("#txtMotivoDesafiReciDigital_FAC").focus();
                        },
                        function (msg) {
                            $("#mensajeDesafiReciDigital_FAC").html(msg);
                            $("#txtNumInscripcionDesafiReciDigital_FAC").focus();
                        },
                        function (msg) {
                            $("#mensajeDesafiReciDigital_FAC").html(msg);
                            $("#txtNumInscripcionDesafiReciDigital_FAC").focus();
                        });
            }, function () {
    }, function () {
        adcoui("#btnBuscarDesafiReciDigital_FAC", true);
        adcoui("#btnBuscarAvanzadaDesafiReciDigital_FAC", true);
    });

}

function llenarDatosDesafiReciDigital_FAC(datos) {
    $("#lblClienteDesafiReciDigital_FAC").html(datos.nombreTitularSuministro);
    $("#lblNumInscripcionDesafiReciDigital_FAC").html(datos.numSuministro);
    $("#lblDireccionDesafiReciDigital_FAC").html(datos.direccionSuministro);
    $("#lblSolicitanteDesafiReciDigital_FAC").html(datos.tipoDocumentoSolicitante + " N\xB0 " + datos.numeroDocumentoSolicitante + " - " + datos.solicitante);
    $("#lblTipoSolicitanteDesafiReciDigital_FAC").html(datos.tipoSolicitante + ((datos.descripcionOtroSolicitante !== null &&  datos.descripcionOtroSolicitante.length > 0)? " - " + datos.descripcionOtroSolicitante : ""));
    $("#lblFechaAfili_DesafiReciDigital_FAC").html(datos.fechaAfiliacion);
    $("#lblHoraAfili_DesafiReciDigital_FAC").html(datos.horaAfiliacion);
    $("#lblCorreoElec_DesafiReciDigital_FAC").html(datos.correoElectronico);
    $("#lblIdAfiliacion_DesafiReciDigital_FAC").html(datos.idSuministroReciboDigital);
    $("#lblTokenDesafiliacion_DesafiReciDigital_FAC").html(datos.tokenParaDesafiliacion);
}

function registrarDesafiliacionReciboDigital_FAC() {
    ajaxGeneral("desafiliarSuministroAlReciboDigital.htm", {
        idSuministroReciboDigital:$("#lblIdAfiliacion_DesafiReciDigital_FAC").html(),
        tokenParaDesafiliacion:$("#lblTokenDesafiliacion_DesafiReciDigital_FAC").html(),
        motivoDesafiliacion:$("#txtMotivoDesafiReciDigital_FAC").val()
    }, function(){        
        $("#mensajeDesafiReciDigital_FAC").html("<span class='lbinfo'>REGISTRANDO DESAFILIACI\xF3N...</span>");
        adcoui("#btnRegistrarDesafiReciDigital_FAC", false);
    }, function(datar){            
        ejecutarSuccessDefault(datar, function(msg,data){      
            $("#mensajeDesafiReciDigital_FAC").html(msg);            
        }, function(msg){
            $("#mensajeDesafiReciDigital_FAC").html(msg);
            adcoui("#btnRegistrarDesafiReciDigital_FAC", true);
        }, function(msg){
            $("#mensajeDesafiReciDigital_FAC").html(msg);
            adcoui("#btnRegistrarDesafiReciDigital_FAC", true);
        });            
    }, function(){
    }, function(){
    });
}