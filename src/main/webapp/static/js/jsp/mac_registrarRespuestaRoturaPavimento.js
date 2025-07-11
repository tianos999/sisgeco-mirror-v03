/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
function inicializar_mac_registrarRespuestaRoturaPavimento(fechaActual, listaZonales){
    crearComponentesRRRP_Mac(fechaActual, listaZonales);
    asignarEventosRRRP_Mac();    
    iniciarRRRP_Mac();
}

function crearComponentesRRRP_Mac(fechaActual, listaZonales){
    $("#btnBuscarRRRP_Mac").button();
    estilizaBoton("#btnBuscarRRRP_Mac", BTN.BUSCAR);
    $("#btnGuardarRRRP_Mac").button();
    estilizaBoton("#btnGuardarRRRP_Mac", BTN.GUARDAR);
    $("#btnCerrarRRRP_Mac").button();
    estilizaBoton("#btnCerrarRRRP_Mac", BTN.CANCELAR);
    crearDialogMensajeConfirmacion("#dialog-confirmaRRRP_Mac",null,
        function(){
            registrarRespuestaRoturaPavimento_Mac();
        },
        null ,"&#191; DESEA GUARDAR LA RESPUESTA DE CARTA DE AUTORIZACI\xD3N DE ROTURA DE PAVIMENTO  ?" );        
    crearDialogMensajeConfirmacion("#dialog-CancelarRRRP_Mac", null, function(){
        cerrarPestania();
    }, null,"&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A REGISTRAR RESPUESTA DE ROTURA DE PAVIMENTO ?");  
    $("#txtFechaDocumentoMunicipalidadRRRP_Mac").datepicker({
        firstDay: 1, 
        maxDate: fechaActual
    });
    $("#txtNumCartaRRRP_Mac").mask("9999-9999",{
        placeholder:"0"
    });
    cargaDataAutoComp(listaZonales, "#txtIdCorrZonalRRRP_Mac", "#txtDescZonalRRRP_Mac", "#btnBuscarRRRP_Mac");
}

function asignarEventosRRRP_Mac(){
    $("#btnBuscarRRRP_Mac").click(function(){        
        setMensaje("#mensajeRRRP_Mac","","");
        var numCarta = trim($("#txtNumCartaRRRP_Mac").val()); 
        var corrCarta = numCarta.split("-")[0];
        var anioCarta = numCarta.split("-")[1];
        if(isNumeric(corrCarta) && isNumeric(anioCarta) && Number(corrCarta)>0 && Number(anioCarta)>0){
            var componentes = [{
                id:"#txtNumCartaRRRP_Mac",
                descripcion:"NUM_CARTA"
            },{
                id:"#txtIdCorrZonalRRRP_Mac",
                descripcion:"ZONAL"
            }];
            var mensaje = evaluarCamposVacios(componentes);
            if(isNotVacio(mensaje)){
                setMensaje("#mensajeRRRP_Mac","CAMPOS FALTANTES: "+mensaje,3);
                return;
            }
            var idCorrZonal = $("#txtIdCorrZonalRRRP_Mac").val();
            buscarCartaRoturaPavimentoRRRP_Mac(corrCarta, anioCarta, idCorrZonal);
        }else{
            setMensaje("#mensajeRRRP_Mac","N&Uacute;MERO DE CARTA INCORRECTO",3);
            $("#txtNumCartaRRRP_Mac").focus();
        }      
    });
    $("#btnGuardarRRRP_Mac").click(function(){
        var comp_registrarRespuestaRP = [
            {
                id: "#txtDocumentoMunicipalidadRRRP_Mac",
                descripcion: "N&Uacute;MERO_DOCUMENTO_MUNICIPALIDAD"
            },
            {
                id: "#txtFechaDocumentoMunicipalidadRRRP_Mac",
                descripcion: "FECHA_DOCUMENTO_MUNICIPALIDAD"
            }
        ];
        var mensaje = evaluarCamposVacios(comp_registrarRespuestaRP);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeRRRP_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + " </span>");
        } else {
            if($.trim($("#txtDocumentoMunicipalidadRRRP_Mac").val()).length===0){
                setMensaje("#mensajeRRRP_Mac","CAMPOS FALTANTES: N\xB0 DOCUMENTO MUNICIPALIDAD",3);
                $("#txtDocumentoMunicipalidadRRRP_Mac").focus();
            }else{
                $("#dialog-confirmaRRRP_Mac").dialog("open");
            }            
        }
    });
    $("#btnCerrarRRRP_Mac").click(function(){
        $("#dialog-CancelarRRRP_Mac").dialog("open");
    });
    $("#chkAutorizarRoturaPavimento").click(function(){
        $("#lblMensajeRRRP_Mac").removeClass();
        if($("#chkAutorizarRoturaPavimento").is(":checked")){
            $("#lblMensajeRRRP_Mac").html("LA MUNICIPALIDAD AUTORIZA LA ROTURA DE PAVIMENTO");
            $("#lblMensajeRRRP_Mac").addClass("lbinfo2");
        }else{
            $("#lblMensajeRRRP_Mac").html("LA MUNICIPALIDAD NO AUTORIZA LA ROTURA DE PAVIMENTO");
            $("#lblMensajeRRRP_Mac").addClass("lbFracaso");
        }
    });
    saltoSiguiente("#txtNumCartaRRRP_Mac","#txtIdCorrZonalRRRP_Mac");
    saltoSiguiente("#txtDocumentoMunicipalidadRRRP_Mac","#txtFechaDocumentoMunicipalidadRRRP_Mac");
    saltoSiguiente("#txtFechaDocumentoMunicipalidadRRRP_Mac","#txtObservacionRRRP_Mac");
    saltoSiguiente("#txtObservacionRRRP_Mac","#chkAutorizarRoturaPavimento");
    saltoSiguiente("#chkAutorizarRoturaPavimento","#btnGuardarRRRP_Mac");
}

function iniciarRRRP_Mac(){
    $("#txtNumCartaRRRP_Mac").focus();
    adcoui("#btnGuardarRRRP_Mac", false);
}

function buscarCartaRoturaPavimentoRRRP_Mac(numCarta, anioCarta, idCorrZonal){
    var exito = false;
    ajaxGeneral("buscarCartaRoturaPavimento.htm",{
        corrCartaMunicipalidadRoturaPavimento: numCarta,
        cartaAnio: anioCarta,
        idCorrZonal: idCorrZonal
    },function(){
        limpiarDatosRRRP_Mac();
        setMensaje("#mensajeRRRP_Mac","BUSCANDO CARTA ...",1);        
        adcoui("#btnBuscarRRRP_Mac", false);
        adcoui("#btnGuardarRRRP_Mac", false);
        $("#lblMensajeRRRP_Mac").html("");
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajeRRRP_Mac").html(mensaje);
            var data = JSON.parse(datare);            
            llenarDatosRRRP_Mac(data);
            exito = true;            
        },function(mensaje){
            $("#mensajeRRRP_Mac").html(mensaje);
        },function(mensaje){
            $("#mensajeRRRP_Mac").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeRRRP_Mac").html(mensaje);
    },function(){
        adcoui("#btnBuscarRRRP_Mac", true);        
        adcoui("#btnGuardarRRRP_Mac", exito);
        adco("#txtDocumentoMunicipalidadRRRP_Mac", exito);
        adco("#txtFechaDocumentoMunicipalidadRRRP_Mac", exito);
        adco("#chkAutorizarRoturaPavimento", exito);
        if(exito)$("#txtDocumentoMunicipalidadRRRP_Mac").focus(); else $("#txtNumCartaRRRP_Mac").focus();
    });
}

function limpiarDatosRRRP_Mac(){
    $("#txtCorrCartaRRRP_Mac").val("");
    $("#txtHCorrCartaRRRP_Mac").val("");
    $("#txtNumOficioRRRP_Mac").val("");
    $("#txtServiciosSolicitadosRRRP_Mac").val("");
    $("#txtNumSolicitudRRRP_Mac").val("");
    $("#txtSolicitanteRRRP_Mac").val("");
    $("#txtDireccionPredioRRRP_Mac").val("");    
    $("#txtHOficioNumeroRRRP_Mac").val("");
    $("#txtHOficioAnioRRRP_Mac").val("");
    $("#txtDocumentoMunicipalidadRRRP_Mac").val("");
    $("#txtFechaDocumentoMunicipalidadRRRP_Mac").val("");
    $("#txtObservacionRRRP_Mac").val("");
    mdch("#chkAutorizarRoturaPavimento", false);
}

function llenarDatosRRRP_Mac(data){
    $("#txtHCorrCartaRRRP_Mac").val(data.corrCartaMunicipalidadRoturaPavimento);
    $("#txtCorrCartaRRRP_Mac").val(data.numCarta);
    $("#txtNumOficioRRRP_Mac").val(data.numOficio);
    $("#txtSolicitanteRRRP_Mac").val(data.solicitante);
    $("#txtDireccionPredioRRRP_Mac").val(data.direccionPredio);
    $("#txtServiciosSolicitadosRRRP_Mac").val(data.idTipoServicioT+" - "+data.descTipoServicio);
    $("#txtNumSolicitudRRRP_Mac").val(data.numSolicitud);
    $("#txtHOficioNumeroRRRP_Mac").val(data.oficioNumero);
    $("#txtHOficioAnioRRRP_Mac").val(data.oficioAnio);
    $("#txtDocumentoMunicipalidadRRRP_Mac").val($.trim(data.documentoMunicipalidadRoturaPavimento));
    $("#txtFechaDocumentoMunicipalidadRRRP_Mac").val(data.fechaDocumentoMunicipalidad);
    $("#txtObservacionRRRP_Mac").val(data.observacion);
    mdch("#chkAutorizarRoturaPavimento", data.flagAutorizaRoturaPavimento);
}

function registrarRespuestaRoturaPavimento_Mac(){
    var corrCartaMunicipalidadRoturaPavimento = $("#txtHCorrCartaRRRP_Mac").val();
    var oficioNumero = $("#txtHOficioNumeroRRRP_Mac").val();
    var oficioAnio = $("#txtHOficioAnioRRRP_Mac").val();
    var flagAutorizaRoturaPavimento = valch("#chkAutorizarRoturaPavimento");
    var documentoMunicipalidadRoturaPavimento = $.trim($("#txtDocumentoMunicipalidadRRRP_Mac").val());
    var fechaDocumentoMunicipalidad = $("#txtFechaDocumentoMunicipalidadRRRP_Mac").val();
    var observacion = $("#txtObservacionRRRP_Mac").val().toUpperCase();
    var exito = false;
    ajaxGeneral("registrarRespuestaRoturaPavimento.htm",{
        corrCartaMunicipalidadRoturaPavimento: corrCartaMunicipalidadRoturaPavimento,
        oficioNumero: oficioNumero,
        oficioAnio: oficioAnio,
        flagAutorizaRoturaPavimento: flagAutorizaRoturaPavimento,
        documentoMunicipalidadRoturaPavimento: documentoMunicipalidadRoturaPavimento,
        fechaDocumentoMunicipalidad: fechaDocumentoMunicipalidad,
        observacion: observacion
    },function(){
        setMensaje("#mensajeRRRP_Mac","REGISTRANDO RESPUESTA DE MUNICIPALIDAD DE ROTURA DE PAVIMENTO...",1);        
        adcoui("#btnBuscarRRRP_Mac", false);
        adcoui("#btnGuardarRRRP_Mac", false);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajeRRRP_Mac").html(mensaje);            
            exito = true;
        },function(mensaje){
            $("#mensajeRRRP_Mac").html(mensaje);
        },function(mensaje){
            $("#mensajeRRRP_Mac").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeRRRP_Mac").html(mensaje);
    },function(){                
        $("#txtNumCartaRRRP_Mac").focus();
        adcoui("#btnBuscarRRRP_Mac", true);
        adcoui("#btnGuardarRRRP_Mac", !exito);
    });
}