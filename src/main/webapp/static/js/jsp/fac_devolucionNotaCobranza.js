function inicializar_fac_devolucionNotaCobranza(){
    crearComponentesDNC_Fac();
    asignarEventosDNC_Fac();    
    iniciarDNC_Fac();
    habilitarComponentesDNC_Fac(false);
}

function crearComponentesDNC_Fac(){        
    $("#btnBuscarSolicitudDNC_Fac").button();    
    estilizaBoton("#btnBuscarSolicitudDNC_Fac", BTN.BUSCAR);
    $("#btnVerificarNotaCobranzaDNC_Fac").button();    
    estilizaBoton("#btnVerificarNotaCobranzaDNC_Fac", BTN.BUSCAR);            
    $("#btnGenerarDevolucionDNC_Fac").button();    
    estilizaBoton("#btnGenerarDevolucionDNC_Fac", BTN.GENERAR);        
    crearDialogMensajeConfirmacion("#dialog-ConfirmarDevolucionNotaCobranzaDNC_Fac", null,
        function(){
            generarDevolucionNotaCobranzaDNC_Fac();
            $("#dialog-ConfirmarDevolucionNotaCobranzaDNC_Fac").dialog("close");
        },
        null, "&#191;CONFIRMAR LA DEVOLUCION?");    
}

function asignarEventosDNC_Fac(){        
    $("#btnGenerarDevolucionDNC_Fac").click(function(){
        verificarCamposDNC_Fac();
    });        
    $("#btnBuscarSolicitudDNC_Fac").click(function () {
        if ($("#btnBuscarSolicitudDNC_Fac").attr("value") == "BUSCAR") {
            setMensaje("#mensajeDNC_Fac", "", "");
            if ($("#txtNumSolicitudDNC_Fac").val().length == 0) {
                setMensaje("#mensajeDNC_Fac", "INGRESE N\xDAMERO DE SOLICITUD", 3);
                $("#txtNumSolicitudDNC_Fac").focus();
                return;
            } else {
                buscarSolicitudDNC_Fac();
            }
        } else {
            iniciarDNC_Fac();
            habilitarBusquedaSolicitudDNC_Fac(true);            
            habilitarComponentesDNC_Fac(false);
            $("#txtNumSolicitudDNC_Fac").select();
            $("#txtNumSolicitudDNC_Fac").focus();            
            setMensaje("#mensajeDNC_Fac", "INGRESE N\xDAMERO DE SOLICITUD DE DEVOLUCION", MSG.INFO);
        }
    });
    $("#btnVerificarNotaCobranzaDNC_Fac").click(function () {
        buscarNotaCobranzaParaDevolucion();
    });
    saltoSiguiente("#txtNumSolicitudDNC_Fac", "#btnBuscarSolicitudDNC_Fac");
    saltoSiguiente("#txtNumNotaCobranzaDNC_Fac", "#btnGenerarDevolucionDNC_Fac");
}

function iniciarDNC_Fac() {
    $(".clDatNotaCobranza").html("");   
    setMensaje("#mensajeDNC_Fac", ($("#btnBuscarSolicitudDNC_Fac").attr("value") == "BUSCAR" ? "INGRESE N\xDAMERO DE SOLICITUD DE DEVOLUCION" : "INGRESE NOMERO DE NOTA DE COBRANZA"), MSG.INFO);
    adcoui("#btnGenerarDevolucionDNC_Fac", false);    
    $("#txtNumNotaCobranzaDNC_Fac").val("");
    $("#txtNumSolicitudDNC_Fac").focus();
//    $("#txtNumNotaCobranzaDNC_Fac").mask("999-99999999-99");
}

function habilitarComponentesDNC_Fac(habilitar) {    
    adco("#txtNumNotaCobranzaDNC_Fac", habilitar);
    adcoui("#btnVerificarNotaCobranzaDNC_Fac", habilitar);
}

function habilitarBusquedaSolicitudDNC_Fac(habilitar) {
    adco("#txtNumSolicitudDNC_Fac", habilitar);
    $("#btnBuscarSolicitudDNC_Fac").attr("value", (habilitar ? "BUSCAR" : "NUEVO"));
}

function buscarSolicitudDNC_Fac() {
    var exito = false;
    ajaxGeneral("buscarSolicitudServicioByNumSolicitudParaDevolucionDeNotaCobranza.htm", {
        numSolicitud: $.trim($("#txtNumSolicitudDNC_Fac").val())
    }, function () {
        setMensaje("#mensajeDNC_Fac", "BUSCANDO SOLICITUD N\xB0 " + $("#txtNumSolicitudDNC_Fac").val() + " ...", 1);
        adcoui("#btnBuscarSolicitudDNC_Fac", false);
        habilitarComponentesDNC_Fac(false);
        $("#numInscripcionDNC_Fac").val("");
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            exito = true;
            $("#mensajeDNC_Fac").html(mensaje);
            var objetoSolicitud = JSON.parse(datare);
            $("#lblNumInscripcionDNC_Fac").html(objetoSolicitud.numInscripcion);            
            setMensaje("#mensajeDNC_Fac", "INGRESE NUMERO DE NOTA DE COBRANZA", MSG.INFO);
            $("#lblServicioSolicitadoDNC_Fac").html(objetoSolicitud.servicioSolicitado);
            $("#hddFlagSolicitudDevolucionPago").val(objetoSolicitud.flagSolicitudDevolucionPago);
            $("#txtNumNotaCobranzaDNC_Fac").focus();
        }, function (mensaje) {
            $("#mensajeDNC_Fac").html(mensaje);
            $("#txtNumSolicitudDNC_Fac").focus();
        }, function (mensaje) {
            $("#mensajeDNC_Fac").html(mensaje);
            $("#txtNumSolicitudDNC_Fac").focus();
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeDNC_Fac").html(mensaje);
    }, function () {
        adcoui("#btnBuscarSolicitudDNC_Fac", true);
        habilitarComponentesDNC_Fac(exito);
        habilitarBusquedaSolicitudDNC_Fac(!exito);
    });
}

function verificarCamposDNC_Fac(){    
    $("#mensajeDNC_Fac").html("");
    var compRegUniFam = [{ id:"#txtNumNotaCobranzaDNC_Fac", descripcion:"NUMERO_NOTA_COBRANZA" }];
    var mensaje = evaluarCamposVacios(compRegUniFam);
    if($.trim(mensaje).length!=0) {
        $("#mensajeDNC_Fac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
    }
    else{
        $("#mensajeDNC_Fac").html("");
        $("#dialog-ConfirmarDevolucionNotaCobranzaDNC_Fac").dialog("open");
    }
}

function buscarNotaCobranzaParaDevolucion() {
    //iniciarDNC_Fac();
    var numNotaCobranza = $.trim($("#txtNumNotaCobranzaDNC_Fac").val());
    if (numNotaCobranza.length == 0) {
        setMensaje("#mensajeDNC_Fac", "INGRESE NUMERO DE NOTA DE COBRANZA", MSG.FRACASO);
        return;
    }    
    ajaxGeneral("buscarNotaCobranzaParaDevolucion.htm", {
        numNotaCobranza: $.trim($("#txtNumNotaCobranzaDNC_Fac").val()),
        numSolicitud: $("#txtNumSolicitudDNC_Fac").val()
    },
    function () {
        adcoui("#btnVerificarNotaCobranzaDNC_Fac", false);
        setMensaje("#mensajeDNC_Fac", "BUSCANDO NOTA DE COBRANZA... ", MSG.INFO);                
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, datar) {
                var dataNotaCobranza = JSON.parse(datar);                        
                llenarDatosNotaCobranzaDNC_Fac(dataNotaCobranza);                
                adcoui("#btnGenerarDevolucionDNC_Fac", true);
                $("#btnGenerarDevolucionDNC_Fac").focus();
                setMensaje("#mensajeDNC_Fac", dataNotaCobranza.mensaje, 2);
                }, function (mensaje) {
            setMensaje("#mensajeDNC_Fac", mensaje, 0);
        }, function (mensaje) {
            setMensaje("#mensajeDNC_Fac", mensaje, 0);
        }, true);
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeDNC_Fac", errorThrow, 0);
    }, function () {
        adcoui("#btnVerificarNotaCobranzaDNC_Fac", true);
    });
}

function llenarDatosNotaCobranzaDNC_Fac(dataNotaCobranza) {
    $("#lblNotaCobranzaDNC_Fac").html(dataNotaCobranza.ncobSerie + "-" + dataNotaCobranza.ncobCodigo + "-" + dataNotaCobranza.ncobVerificacion);
    $("#lblTotalDNC_Fac").html(dataNotaCobranza.totalPendiente);
    $("#lblFechaEmisionDNC_Fac").html(dataNotaCobranza.fechaEmisionNC);
    $("#lblClienteDNC_Fac").html(dataNotaCobranza.nombreCompletoCliente);
    $("#lblDireccionDNC_Fac").html(dataNotaCobranza.direccionCompleta);           
}

function generarDevolucionNotaCobranzaDNC_Fac(){    
    ajaxGeneral("generarDevolucionNotaCobranza.htm", {numNotaCobranza:$("#txtNumNotaCobranzaDNC_Fac").val()}, function(){        
        $("#mensajeDNC_Fac").html("<span class='lbinfo'>GENERANDO DEVOLUCION...</span>");
    }, function(datar){            
        ejecutarSuccessDefault(datar, function(msg,data){
            //var datat = JSON.parse(data);                        
            $("#mensajeDNC_Fac").html(msg);            
        }, function(msg){
            $("#mensajeDNC_Fac").html(msg);
        }, function(msg){
            $("#mensajeDNC_Fac").html(msg);
        });            
    }, function(){
    }, function(){
    });
}
