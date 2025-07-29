/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_mac_registrarNotificacion(){
    crearComponentesRN_Mac();
    asignarEventosRN_Mac();    
    iniciarRN_Mac();
}

function crearComponentesRN_Mac(){    
    $("#btnBuscarRN_Mac").button();
    estilizaBoton("#btnBuscarRN_Mac", BTN.BUSCAR);
    $("#btnRegistrarRN_Mac").button();
    estilizaBoton("#btnRegistrarRN_Mac", BTN.ACEPTAR);
    $("#btnCerrarRN_Mac").button();
    estilizaBoton("#btnCerrarRN_Mac", BTN.CANCELAR);
    $("#btnImprimirDocumentoNotificadoRN_Mac").button();
    estilizaBoton("#btnImprimirDocumentoNotificadoRN_Mac", BTN.IMPRIMIR);        
    $("#btnImprimirCedulaNotificacionRN_Mac").button();
    estilizaBoton("#btnImprimirCedulaNotificacionRN_Mac", BTN.IMPRIMIR);        
    $("#btnNuevoRN_Mac").button();
    estilizaBoton("#btnNuevoRN_Mac", BTN.NUEVO);
    $("#btnAgregarNotificacionRN_Mac").button();
    estilizaBoton("#btnAgregarNotificacionRN_Mac", BTN.AGREGAR);
//    $("#txtFechaNotificacionRN_Mac").datepicker({
//        showWeek: false,
//        firstDay: 1,
//        dateFormat: 'dd/mm/yy',        
//        onSelect: function (dateText, inst) {
//        }
//    });
    
    $("#txtFechaNotificacionRN_Mac").datepicker({
        showWeek: false,
        changeMonth: true,
        changeYear: true,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        maxDate: new Date(),
        onSelect: function (dateText, inst) {
            setTimeout(function () {
                $("#txtHoraNotificacionRN_Mac").focus();
            }, 100);
        }
    });
    $("#txtHoraNotificacionRN_Mac").mask("Hn:Nn xy");
    $("#txtHoraNotificacionRN_Mac").validar12horas();
    $("#txtFechaProgramadaInspeccionRN_Mac").datepicker({
        showWeek: false,
        changeMonth: true,
        changeYear: true,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        minDate: $("#txtFechaNotificacionRN_Mac").val(),
        onSelect: function (dateText, inst) {
            setTimeout(function () {
                $("#txtHoraProgramadaInspeccionRN_Mac").focus();
            }, 100);
        }
    });
    $("#txtHoraProgramadaInspeccionRN_Mac").mask("Hn:Nn xy");
    $("#txtHoraProgramadaInspeccionRN_Mac").validar12horas();
    
    crearDialogMensajeConfirmacion("#dialog-confirmarRN_Mac",null, function(){ registrarNotificacionRN_Mac();}, null ,"&#191; DESEA REGISTRAR NOTIFICACI\xD3N ?" );
    crearDialogMensajeConfirmacion("#dialog-cancelarRN_Mac", null, function(){ cerrarPestania();}, null,"&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A REGISTRAR NOTIFICACI\xD3N DE RESOLUCI\xD3N ?");        
    crearTablaNotificaciones();    
    cargaDataAutoComp(listaDocumentoNotificar, "#txtIdTipoDocumentoNotificarTRN_Mac", "#txtDesDocumentoNotificarRN_Mac", "#txtNumDocumentoRN_Mac", 
            function (idDocumento) {
                $(".consumoAtipicoRNMac").hide();
                $(".normalRNMac").hide();
                saltoSiguiente("#txtIdTipoDocumentoNotificarTRN_Mac", "#txtNumDocumentoRN_Mac");
                saltoSiguiente("#txtNumeroCedulaNotificacionRN_Mac", "#txtCaracteristicaFachadaRN_Mac");
                $("#divReclamoReconsideracionRN_Mac").hide();
                $("#divFactibilidadRN_Mac").hide();
                $("#divConsumoAtipicoRN_Mac").hide();
                switch (idDocumento) {
                    case DOCUMENTO_NOTIFICAR.RESOLUCION_NEGOCIACION_RECLAMO:
                    case DOCUMENTO_NOTIFICAR.RESOLUCION_NEGOCIACION_RECONSIDERACION:
                        saltoSiguiente("#txtFechaNotificacionRN_Mac", "#txtHoraNotificacionRN_Mac");
                        saltoSiguiente("#txtIdClienteRecepcionNotificacionRN_Mac", "#txtNombreClienteRecepcionNotificacionRN_Mac");
                        $("#divReclamoReconsideracionRN_Mac").show();
                        $(".normalRNMac").show();
                        $(".ocultoAtipico").show();
                        break;
                    case DOCUMENTO_NOTIFICAR.INSPECCION_INTERNA_EXTERNA_CONSUMO_ATIPICO:
                    case DOCUMENTO_NOTIFICAR.REPARACION_FUGA_CONSUMO_ATIPICO:
                        saltoSiguiente("#txtIdTipoDocumentoNotificarTRN_Mac", "#txtIdMesRN_Mac");
                        saltoSiguiente("#txtNumeroCedulaNotificacionRN_Mac", "#txtFechaProgramadaInspeccionRN_Mac");
                        saltoSiguiente("#txtFechaNotificacionRN_Mac", "#txtIdTipoEntregaNotificacionRN_Mac");
                        saltoSiguiente("#txtIdTipoEntregaNotificacionRN_Mac", "#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac");
                        $(".consumoAtipicoRNMac").show();
                        $("#divConsumoAtipicoRN_Mac").show();
                        $(".ocultoAtipico").hide();
                        break;
                    case DOCUMENTO_NOTIFICAR.CUADRO_ANALITICO:
                    case DOCUMENTO_NOTIFICAR.RESPUESTA_SOLICITUD_FACTIBILIDAD:
                    case DOCUMENTO_NOTIFICAR.ENTREGA_RECIBO:
                    case DOCUMENTO_NOTIFICAR.CARTA_CLIENTE:
                        console.log("Logica aun no implemententada para idDocumento = " + idDocumento);
                        break;
                }

            }, null, "9048");
    //AL inicio se cargan todos los notifaciones, al buscar se filtra por provincia
    cargaDataAutoComp(listaNotificador, "#txtIdUsuarioNotificacionRN_Mac", "#txtNombreUsuarioNotificacionRN_Mac", "#txtIdTipoEntregaNotificacionRN_Mac", null, null, null,
         function(){
            getListaNotificador("#txtIdUsuarioNotificacionRN_Mac", "#txtNombreUsuarioNotificacionRN_Mac", "#txtIdTipoEntregaNotificacionRN_Mac");
        }
    );
    //cargaDataAutoComp(listaTipoEntregaNotificacion, "#txtIdTipoEntregaNotificacionRN_Mac", "#txtDesTipoEntregaNotificacionRN_Mac", "#txtIdClienteRecepcionNotificacionRN_Mac", null, null, "9028");
    
    cargarListaTipoEntregaNotificacionRN_Mac(0,5, true);
    
    cargaDataAutoComp(listaTipoFiliacion, "#txtIdTipoFiliacionTRN_Mac", "#txtDesTipoFiliacionRN_Mac", "#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac", 
        function(idTipoFiliacion) {
            $("#txtDesTipoFiliacionAuxRN_Mac").val($("#txtDesTipoFiliacionRN_Mac").val());
            if (idTipoFiliacion === TIPO_FILIACION.OTROS) {
               $("#txtDesTipoFiliacionAuxRN_Mac").val("");
               $("#txtDesTipoFiliacionAuxRN_Mac").show();
               saltoSiguiente("#txtIdTipoFiliacionTRN_Mac","#txtDesTipoFiliacionAuxRN_Mac");
            } else {
               $("#txtDesTipoFiliacionAuxRN_Mac").hide();
               saltoSiguiente("#txtIdTipoFiliacionTRN_Mac","#txtDesTipoFiliacionAuxRN_Mac");
            }            
    }
    , null, "8024", null);
    
    //listaTipoDocumento.splice(1,1);
    //listaTipoDocumento.splice(2,1);
    cargaDataAutoComp([listaTipoDocumento[0], listaTipoDocumento[2]], "#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac", "#txtDesTipoDocumentoClienteRecepcionNotificacionTRN_Mac", "#txtIdClienteRecepcionNotificacionRN_Mac", 
        function (id) {
            console.log("Se cambio tipo documento");
            maxlengthTipoDocCliente($("#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac").val(), "#txtIdClienteRecepcionNotificacionRN_Mac");
        }, 1);
    cargaDataAutoComp(listaMes, "#txtIdMesRN_Mac", "#txtDescMesRN_Mac", "#txtIdAnioRN_Mac", null, null, "20002");
    cargaDataAutoComp(listaAnio, "#txtIdAnioRN_Mac", "#txtDescAnioRN_Mac", "#txtNumDocumentoRN_Mac", null, null, "20001");
                  
    verificarCambiosAC("#txtIdProvinciaRN_Mac", ["#txtDescProvinciaRN_Mac","#txtIdDistritoRN_Mac", "#txtDescDistritoRN_Mac"]);
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaRN_Mac",
        descCompProvincia : "#txtDescProvinciaRN_Mac",
        idCompDistrito : "#txtIdDistritoRN_Mac",
        descCompDistrito : "#txtDescDistritoRN_Mac",
        idCompSiguiente : "#rdReclamoRN_Mac",
        clickIguales : true
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}

function asignarEventosRN_Mac(){
    
    $("#btnBuscarRN_Mac").click(function(){
        setMensaje("#mensajeRN_Mac","","");
        var campos = [
            {
                id: "#txtIdTipoDocumentoNotificarTRN_Mac",
                descripcion: "DOCUMENTO_NOTIFICAR"
            }
        ];
        var idTipoDocumentoNotificar = $("#txtIdTipoDocumentoNotificarTRN_Mac").val();
        if (idTipoDocumentoNotificar == DOCUMENTO_NOTIFICAR.INSPECCION_INTERNA_EXTERNA_CONSUMO_ATIPICO || idTipoDocumentoNotificar == DOCUMENTO_NOTIFICAR.REPARACION_FUGA_CONSUMO_ATIPICO) {
            campos.push({
                id: "#txtIdMesRN_Mac",
                descripcion: "MES"
            }, {
                id: "#txtIdAnioRN_Mac",
                descripcion: "A\xD1O"
            }, {
                id: "#txtNumDocumentoRN_Mac",
                descripcion: "SUMINISTRO"
            });
        } else {
            campos.push({
                id: "#txtNumDocumentoRN_Mac",
                descripcion: "N&Uacute;MERO_DOCUMENTO"
            });
        }
        var mensaje = evaluarCamposVacios(campos);
        if ($.trim(mensaje).length !== 0) {
            setMensaje("#mensajeRN_Mac", "CAMPOS FALTANTES " + mensaje, 3);
            return;
        } else {
            switch (idTipoDocumentoNotificar) {
                case DOCUMENTO_NOTIFICAR.RESOLUCION_NEGOCIACION_RECLAMO:
                case DOCUMENTO_NOTIFICAR.RESOLUCION_NEGOCIACION_RECONSIDERACION:
                    buscarDatosDocumentoNotificar();
                    break;
                case DOCUMENTO_NOTIFICAR.INSPECCION_INTERNA_EXTERNA_CONSUMO_ATIPICO:
                case DOCUMENTO_NOTIFICAR.REPARACION_FUGA_CONSUMO_ATIPICO:
                    buscarDataConsumoAtipicoNotificar();
                    break;
            }
        }      
    });
    
    buscaEscogeSuministro({
        input:"#txtNumDocumentoRN_Mac",
        btn:"#btnBuscarRN_Mac"
    });
    
    $("#btnCerrarRN_Mac").click(function(){$("#dialog-cancelarRN_Mac").dialog("open");});
    $("#btnAgregarNotificacionRN_Mac").click(function () {agregarNotificacionResolucion();});
    $("#btnRegistrarRN_Mac").click(function () {validarRegistroNotificacionResolucion();});            
    $("#chkFlagNotificacionEnSedeRN_Mac").click(function () {       
        if($("#chkFlagNotificacionEnSedeRN_Mac").is(":checked")){
                verificaCheckSedeRN_Mac(true, true);                
                //cargaDataAutoComp(listaTipoEntregaNotificacion, "#txtIdTipoEntregaNotificacionRN_Mac", "#txtDesTipoEntregaNotificacionRN_Mac", "#txtIdClienteRecepcionNotificacionRN_Mac", null, null, "9028");
            }else{
                verificaCheckSedeRN_Mac(false, true);                
                //cargaDataAutoComp(listaTipoEntregaNotificacion, "#txtIdTipoEntregaNotificacionRN_Mac", "#txtDesTipoEntregaNotificacionRN_Mac", "#txtIdClienteRecepcionNotificacionRN_Mac", null, null, "9028");
            }
        });
    
    
    $("#chkFlagPredioDesocupadoRN_Mac, #chkFlagPredioEquivocadoRN_Mac, #chkFlagPredioInexistenteRN_Mac").click(function () {
        if($(this).is(":checked")){
            verificaCheckPredioRN_Mac(true);        
        }else{
            verificaCheckPredioRN_Mac(false);
        }
    });

    checkChangeAutoExcluyentes("#chkFlagNotificacionEnSedeRN_Mac","#chkFlagPredioDesocupadoRN_Mac");
    checkChangeAutoExcluyentes("#chkFlagNotificacionEnSedeRN_Mac","#chkFlagPredioEquivocadoRN_Mac");
    checkChangeAutoExcluyentes("#chkFlagNotificacionEnSedeRN_Mac","#chkFlagPredioInexistenteRN_Mac");
    
    checkChangeAutoExcluyentes("#chkFlagPredioDesocupadoRN_Mac","#chkFlagPredioEquivocadoRN_Mac");    
    checkChangeAutoExcluyentes("#chkFlagPredioDesocupadoRN_Mac","#chkFlagPredioInexistenteRN_Mac");    
    checkChangeAutoExcluyentes("#chkFlagPredioEquivocadoRN_Mac","#chkFlagPredioInexistenteRN_Mac");
    
    saltoSiguiente("#txtNumDocumentoRN_Mac","#btnBuscarRN_Mac", 'num');
    saltoSiguiente("#chkFlagNotificacionEnSedeRN_Mac","#chkFlagPredioDesocupadoRN_Mac");
    saltoSiguiente("#chkFlagPredioDesocupadoRN_Mac","#chkFlagPredioEquivocadoRN_Mac");
    saltoSiguiente("#chkFlagPredioEquivocadoRN_Mac","#chkFlagPredioInexistenteRN_Mac");
    saltoSiguiente("#chkFlagPredioInexistenteRN_Mac","#txtFechaNotificacionRN_Mac");
    saltoSiguiente("#txtFechaNotificacionRN_Mac","#txtHoraNotificacionRN_Mac");
    saltoSiguiente("#txtHoraNotificacionRN_Mac","#txtIdUsuarioNotificacionRN_Mac");
    saltoSiguiente("#txtIdUsuarioNotificacionRN_Mac","#txtIdTipoEntregaNotificacionRN_Mac");
//    saltoSiguiente("#txtNombreUsuarioNotificacionRN_Mac","#txtIdTipoEntregaNotificacionRN_Mac");
    saltoSiguiente("#txtIdTipoEntregaNotificacionRN_Mac","#txtIdTipoFiliacionTRN_Mac");
    saltoSiguiente("#txtIdTipoFiliacionTRN_Mac","#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac");
//    saltoSiguiente("#txtDesTipoFiliacionAuxRN_Mac","#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac");
    saltoSiguiente("#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac","#txtIdClienteRecepcionNotificacionRN_Mac");
    saltoSiguiente("#txtIdClienteRecepcionNotificacionRN_Mac","#txtNombreClienteRecepcionNotificacionRN_Mac");
    saltoSiguiente("#txtNombreClienteRecepcionNotificacionRN_Mac","#txtNumeroCedulaNotificacionRN_Mac");
    saltoSiguiente("#txtNumeroCedulaNotificacionRN_Mac","#txtCaracteristicaFachadaRN_Mac");
    saltoSiguiente("#txtCaracteristicaFachadaRN_Mac","#txtNumSuministroEnergiaElectricaRN_Mac");
    saltoSiguiente("#txtNumSuministroEnergiaElectricaRN_Mac","#txtObservacionNotificacionRN_Mac");
    saltoSiguiente("#txtFechaProgramadaInspeccionRN_Mac", "#txtHoraProgramadaInspeccionRN_Mac");
    saltoSiguiente("#txtHoraProgramadaInspeccionRN_Mac", "#btnAgregarNotificacionRN_Mac");        
    
    $("#btnImprimirCedulaNotificacionRN_Mac").click(function(){        
        imprimirCedulaRN_Mac();
    });
    
    $("#btnImprimirDocumentoNotificadoRN_Mac").click(function(){        
        imprimirDocumentoNotificadoRN_Mac();
    });    
    
}

function verificaCheckPredioRN_Mac(activado){
        
    if(activado){               
        $("#txtFechaNotificacionRN_Mac").val("");
        $("#txtHoraNotificacionRN_Mac").val(""); 
        $("#txtFechaNotificacionRN_Mac").attr("disabled", false);
        $("#txtHoraNotificacionRN_Mac").attr("disabled", false);
        asignarValorAC("#txtIdTipoFiliacionTRN_Mac", "#txtDesTipoFiliacionRN_Mac", "");
        $("#txtIdTipoFiliacionTRN_Mac").attr("disabled", true);
        $("#txtDesTipoFiliacionAuxRN_Mac").val("");
        $("#txtDesTipoFiliacionAuxRN_Mac").hide();
        asignarValorAC("#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac", "#txtDesTipoDocumentoClienteRecepcionNotificacionTRN_Mac", "");
        $("#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac").attr("disabled", true);
        $("#txtIdClienteRecepcionNotificacionRN_Mac").val("");
        $("#txtIdClienteRecepcionNotificacionRN_Mac").attr("disabled", true);
        $("#txtNombreClienteRecepcionNotificacionRN_Mac").val("");        
        $("#txtNombreClienteRecepcionNotificacionRN_Mac").attr("disabled", true);
        $("#txtNumeroCedulaNotificacionRN_Mac").attr("disabled", false);
//        saltoSiguiente("#chkFlagPredioInexistenteRN_Mac","#txtFechaNotificacionRN_Mac");
        saltoSiguiente("#txtIdUsuarioNotificacionRN_Mac","#txtNumeroCedulaNotificacionRN_Mac");

        cargarListaTipoEntregaNotificacionRN_Mac(0,5, true);
        asignarValorAC("#txtIdTipoEntregaNotificacionRN_Mac", "#txtDesTipoEntregaNotificacionRN_Mac", TIPO_ENTREGA_NOTIFICACION.SIN_NOTIFICAR);        
        $("#txtIdTipoEntregaNotificacionRN_Mac").attr("disabled", true);   
        
        
    }
    else{
        asignarValorAC("#txtIdTipoEntregaNotificacionRN_Mac", "#txtDesTipoEntregaNotificacionRN_Mac", "");
        $("#txtIdTipoEntregaNotificacionRN_Mac").attr("disabled", false);
        $("#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac").attr("disabled", false);
        $("#txtIdClienteRecepcionNotificacionRN_Mac").attr("disabled", false);
        $("#txtIdClienteRecepcionNotificacionRN_Mac").attr("disabled", false);
        $("#txtNombreClienteRecepcionNotificacionRN_Mac").attr("disabled", false);
        asignarValorAC("#txtIdTipoEntregaNotificacionRN_Mac", "#txtDesTipoEntregaNotificacionRN_Mac", "");
        saltoSiguiente("#txtIdUsuarioNotificacionRN_Mac","#txtIdTipoEntregaNotificacionRN_Mac");        
    }
    
    $("#txtIdUsuarioNotificacionRN_Mac").attr("disabled", false);
    asignarValorAC("#txtIdUsuarioNotificacionRN_Mac", "#txtNombreUsuarioNotificacionRN_Mac", "");
}

function verificaCheckSedeRN_Mac(activado, haceClick){
    
    if(activado){
        if(haceClick){
            if($("#tablaNotificacionesRN_Mac").getGridParam("data").length > 0) {
                setMensaje("#mensajeNotRN_Mac","PARA NOTIFICAR POR SEDE SOLO DEBE SER LA &Uacute;NICA NOTIFICACI&Oacute;N A REGISTRAR.", 3);
                $("#chkFlagNotificacionEnSedeRN_Mac").attr('checked', false);
                //adcoui(("#btnAgregarNotificacionRN_Mac"), false);
                return;
            }else setMensaje("#mensajeNotRN_Mac","SOLO PUEDE REGISTRAR UNA NOTIFICACI&Oacute;N EN SEDE UNA SOLA VEZ.", 1);                   
        }        
        $("#txtFechaNotificacionRN_Mac").attr("disabled", true);
        $("#txtFechaNotificacionRN_Mac").val(FechaActual());
        $("#txtHoraNotificacionRN_Mac").val(horaActual());
        $("#txtFechaNotificacionRN_Mac").attr("disabled", true);
        $("#txtHoraNotificacionRN_Mac").attr("disabled", true);            
        $("#txtNumeroCedulaNotificacionRN_Mac").val("");
        $("#txtNumeroCedulaNotificacionRN_Mac").attr("disabled", true);
        
        cargarListaTipoEntregaNotificacionRN_Mac(0,2, false);
        asignarValorAC("#txtIdUsuarioNotificacionRN_Mac", "#txtNombreUsuarioNotificacionRN_Mac", usuarioLogueadoDNI);
        $("#txtIdUsuarioNotificacionRN_Mac").attr("disabled", true);
        
        saltoSiguiente("#txtNombreClienteRecepcionNotificacionRN_Mac","#txtCaracteristicaFachadaRN_Mac");                
        saltoSiguiente("#chkFlagNotificacionEnSedeRN_Mac","#txtIdTipoEntregaNotificacionRN_Mac");
        
    }else{
        
        $("#txtFechaNotificacionRN_Mac").attr("disabled", false);
        $("#txtFechaNotificacionRN_Mac").val("");
        $("#txtHoraNotificacionRN_Mac").val("");
        $("#txtFechaNotificacionRN_Mac").attr("disabled", false);
        $("#txtHoraNotificacionRN_Mac").attr("disabled", false);
        $("#txtNumeroCedulaNotificacionRN_Mac").val("");
        $("#txtNumeroCedulaNotificacionRN_Mac").attr("disabled", false);
        
        cargarListaTipoEntregaNotificacionRN_Mac(0,5, true);
        asignarValorAC("#txtIdUsuarioNotificacionRN_Mac", "#txtNombreUsuarioNotificacionRN_Mac", "");
        $("#txtIdUsuarioNotificacionRN_Mac").attr("disabled", false);
        saltoSiguiente("#txtNombreClienteRecepcionNotificacionRN_Mac","#txtNumeroCedulaNotificacionRN_Mac");                
        //saltoSiguiente("#chkFlagPredioInexistenteRN_Mac","#txtFechaNotificacionRN_Mac");
        saltoSiguiente("#chkFlagNotificacionEnSedeRN_Mac","#chkFlagPredioDesocupadoRN_Mac");
    }
    
    asignarValorAC("#txtIdTipoEntregaNotificacionRN_Mac", "#txtDesTipoEntregaNotificacionRN_Mac", "");
    $("#txtIdTipoEntregaNotificacionRN_Mac").attr("disabled", false);
    $("#txtIdTipoFiliacionTRN_Mac").attr("disabled", false);
    $("#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac").attr("disabled", false);
    $("#txtIdClienteRecepcionNotificacionRN_Mac").val("");
    $("#txtIdClienteRecepcionNotificacionRN_Mac").attr("disabled", false);    
    $("#txtNombreClienteRecepcionNotificacionRN_Mac").val("");
    $("#txtNombreClienteRecepcionNotificacionRN_Mac").attr("disabled", false);
}

function buscarDataConsumoAtipicoNotificar() {
    ajaxGeneral("buscarDataConsumoAtipicoNotificar.htm", {
        idTipoDocumentoNotificarT: $("#txtIdTipoDocumentoNotificarTRN_Mac").val(),
        idTipoInformeT: 1,
        idAreaResponsableT: '4',
        numInscripcion: $("#txtNumDocumentoRN_Mac").val(),
        mes: $("#txtIdMesRN_Mac").val(),
        anio: $("#txtIdAnioRN_Mac").val()
    }, function () {
        limpiarDatosRN_Mac();
        setMensaje("#mensajeRN_Mac", "BUSCANDO...", 1);
        adcoui("#btnBuscarRN_Mac", false);
        adcoui("#btnRegistrarRN_Mac", false);
        adcoui("#btnImprimirCedulaNotificacionRN_Mac", false);
        setMensaje("#mensajeNotRN_Mac", "", MSG.INFO);
        $("#txtHFlagEnSedeRN_Mac").val("");
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeRN_Mac").html(mensaje);
            var datosDocumentoNotificar = JSON.parse(datare);
            llenarDatosConsumoAtipicoRN_Mac(datosDocumentoNotificar);
            $("#btnAgregarNotificacionRN_Mac").button("option", "disabled", false);
            obtenerNotificacionesRNR($("#txtIdTipoDocumentoNotificarTRN_Mac").val(), $("#txtNumDocumentoRN_Mac").val(), $("#txtIdMesRN_Mac").val(), $("#txtIdAnioRN_Mac").val());
        }, function (mensaje) {
            $("#mensajeRN_Mac").html(mensaje);
        }, function (mensaje) {
            $("#mensajeRN_Mac").html(mensaje);
        });
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeRN_Mac").html(mensaje);
    }, function () {
        adcoui("#btnBuscarRN_Mac", true);
    });
}

function buscarDatosDocumentoNotificar() {
    var exito = false;
    //ajaxGeneral("buscarNegociacion.htm",{
    ajaxGeneral("buscarDatosDocumentoNotificar.htm", {
        idTipoDocumentoNotificarT: $("#txtIdTipoDocumentoNotificarTRN_Mac").val(), //$("#rdReclamoRN_Mac").is(":checked")?1:2,
        numDocumento: $("#txtNumDocumentoRN_Mac").val(),
        caso: 2 // caso 1: autorizar edici�n, caso 2: registrar notificacion
    }, function () {
        limpiarDatosRN_Mac();
        setMensaje("#mensajeRN_Mac", "BUSCANDO...", 1);
        adcoui("#btnBuscarRN_Mac", false);
        adcoui("#btnRegistrarRN_Mac", false);
        adcoui("#btnImprimirCedulaNotificacionRN_Mac", false);
        setMensaje("#mensajeNotRN_Mac", "",MSG.INFO);
        $("#txtHFlagEnSedeRN_Mac").val("");
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeRN_Mac").html(mensaje);
            var datosDocumentoNotificar = JSON.parse(datare);
            llenarDatosRN_Mac(datosDocumentoNotificar.objetoNegociacion);
            $("#btnAgregarNotificacionRN_Mac").button("option", "disabled", false);
            $("#btnImprimirDocumentoNotificadoRN_Mac").button("option", "disabled", false);
            obtenerNotificacionesRNR($("#txtIdTipoDocumentoNotificarTRN_Mac").val(), datosDocumentoNotificar.objetoNegociacion.toReclamosResoluciones.idCorrReclamoResolucion);
        }, function (mensaje) {
            $("#mensajeRN_Mac").html(mensaje);
        }, function (mensaje) {
            $("#mensajeRN_Mac").html(mensaje);
        });
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeRN_Mac").html(mensaje);
    }, function () {
        adcoui("#btnBuscarRN_Mac", true);
    });
}

function limpiarDatosRN_Mac() {
    $("#txtFechaNotificacionRN_Mac").datepicker("option", "minDate", '');
    $(".clDatNot").val("");
    $(".clDatNot").html("");
    $(".clDatNot").attr("disabled", false);
    $(".clDatNot").attr("checked", false);
    $("#txtDesTipoFiliacionAuxRN_Mac").hide();
//    $("#txtNumeroCedulaNotificacionRN_Mac").attr("readonly", false);    
    $("#tablaNotificacionesRN_Mac").clearGridData();
}

function iniciarRN_Mac(){    
    adcoui("#btnAgregarNotificacionRN_Mac", false);
    adcoui("#btnImprimirDocumentoNotificadoRN_Mac", false);
    adcoui("#btnImprimirCedulaNotificacionRN_Mac", false);
    $(".clRegistrarNotificacion").each(function (){
       $(this).hide(); 
    });
    $("#txtIdTipoDocumentoNotificarTRN_Mac").focus();  
    $(".consumoAtipicoRNMac").hide();
}

function llenarDatosRN_Mac(objetoNegociacion){    
    $("#lblNumDocumentoRN_Mac").html($("#txtNumDocumentoRN_Mac").val());       
    $("#lblNumInscripcionRN_Mac").html(objetoNegociacion.toNegociacion.numInscripcion);       
    $("#lblNumNegociacionRN_Mac").html(objetoNegociacion.toNegociacion.idCorrNegociacion);       
    $("#lblEstadoReclamoRN_Mac").html(objetoNegociacion.toReclamo.desEstadoReclamoT); 
    $("#lblFechaReclamoRN_Mac").html(objetoNegociacion.toReclamo.fechaReclamo);    
    $("#lblFechaNegociacionRN_Mac").html(objetoNegociacion.toNegociacion.fechaNegociacion);
    $("#lblTipoReclamoRN_Mac").html(objetoNegociacion.toReclamo.idCorrTipoReclamoProblema +" - "+ objetoNegociacion.toReclamo.desCorrTipoReclamoProblema);    
    $("#lblSolicitanteRN_Mac").html(objetoNegociacion.toReclamo.desTipoDocumentoClienteReclamo + " - " + objetoNegociacion.toReclamo.idClienteReclamo + " - " + objetoNegociacion.toReclamo.nombreClienteReclamo);
    $("#lblNumResolucionRN_Mac").html(objetoNegociacion.toReclamosResoluciones.idCorrReclamoResolucion === null ? "NO TIENE" : objetoNegociacion.toReclamosResoluciones.idCorrReclamoResolucion);
    $("#lblFechaResolucionRN_Mac").html(objetoNegociacion.toReclamosResoluciones.idCorrReclamoResolucion === null ? "" : objetoNegociacion.toReclamosResoluciones.fechaProceso);
    $("#lblUltimaAutorizacionRN_Mac").html(objetoNegociacion.negociacionEdicionAutorizada.fechaAutorizacion);            
    $("#txtFechaNotificacionRN_Mac").datepicker("option", "minDate", objetoNegociacion.toReclamosResoluciones.idCorrReclamoResolucion === null ? $("#txtFechaNotificacionRN_Mac").datepicker("option", "minDate") : objetoNegociacion.toReclamosResoluciones.fechaProceso);    
    $("#txtHIdProvinciaRN_Mac").val(objetoNegociacion.toReclamo.idProvinciaSuministro);
    $("#txtHIdDistritoRN_Mac").val(objetoNegociacion.toReclamo.idDistritoSuministro);
    $("#txtHIdTipoDocumentoNotificarTRN_Mac").val($("#txtIdTipoDocumentoNotificarTRN_Mac").val());
    $("#txtHIdCorrDocumentoNotificarTRN_Mac").val(objetoNegociacion.toReclamosResoluciones.idCorrReclamoResolucion);    
    $("#txtHIdTipoDocumentoClienteReclamoRN_Mac").val(objetoNegociacion.toReclamo.idTipoDocumentoClienteReclamo);    
    $("#txtHIdClienteReclamoRN_Mac").val(objetoNegociacion.toReclamo.idClienteReclamo);    
    $("#txtHNombreClienteReclamoRN_Mac").val(objetoNegociacion.toReclamo.nombreClienteReclamo);    
    filtrarNotificadoresPorProvinciaRN_Mac(objetoNegociacion.toReclamo.idProvinciaSuministro);
}

function llenarDatosConsumoAtipicoRN_Mac(datosDocumentoNotificar) {
    $("#lblSuministroRN_Mac").html($("#txtNumDocumentoRN_Mac").val());
    $("#lblMesAnioRN_Mac").html(datosDocumentoNotificar.descPeriodoMes + " " + datosDocumentoNotificar.idPeriodoAnio);
    $("#hddIdMesConsumoAtipicoRN_Mac").html(datosDocumentoNotificar.idPeriodoMes);
    $("#hddIdAnioConsumoAtipicoRN_Mac").html(datosDocumentoNotificar.idPeriodoAnio);
    $("#lblDniCeRN_Mac").html(datosDocumentoNotificar.numeroDocumento);
    $("#lblNombreUsuarioRN_Mac").html(datosDocumentoNotificar.nombreUsuario);
    $("#lblDireccionRN_Mac").html(datosDocumentoNotificar.direccion);
    $("#lblFechaDeterminacionRN_Mac").html(datosDocumentoNotificar.fechaDeterminacionConsumoAtipico);
    $("#lblFechaVerificacionRN_Mac").html(datosDocumentoNotificar.fechaVerificacionConsumoAtipico);
    $("#hddIdTipoDocumentoRN_Mac").html(datosDocumentoNotificar.idTipoDocumentoT);
    $("#hddDescTipoDocumentoRN_Mac").html(datosDocumentoNotificar.tipoDocumento);
    $("#txtFechaNotificacionRN_Mac").datepicker("option", "minDate", datosDocumentoNotificar.fechaDeterminacionConsumoAtipico);
    $("#txtHIdTipoDocumentoNotificarTRN_Mac").val($("#txtIdTipoDocumentoNotificarTRN_Mac").val());
    $("#txtHIdCorrDocumentoNotificarTRN_Mac").val($("#txtNumDocumentoRN_Mac").val());    
}

function registrarNotificacionRN_Mac(){
    var exito = false;
    var listaNotificacion = JSON.stringify(getDatosTablaNotificacion("tablaNotificacionesRN_Mac"));    
    var data = {
        idTipoDocumentoNotificarT: $("#txtHIdTipoDocumentoNotificarTRN_Mac").val(),
        idCorrDocumentoNotificarT: $("#txtHIdCorrDocumentoNotificarTRN_Mac").val(),
        idPeriodoMes: $("#hddIdMesConsumoAtipicoRN_Mac").html(),
        idPeriodoAnio: $("#hddIdAnioConsumoAtipicoRN_Mac").html(),
        listaNotificacion: listaNotificacion       
    };
    ajaxGeneral("registrarNotificacion.htm",
        data
    ,function(){
        setMensaje("#mensajeRN_Mac","REGISTRANDO NOTIFICACI\xD3N...",1);        
        adcoui("#btnBuscarRN_Mac", false);
        adcoui("#btnRegistrarRN_Mac", false);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){            
            exito = true;
            adcoui("#btnImprimirCedulaNotificacionRN_Mac", true);
            //if($("#txtHFlagNotificacionEnSedeRN_Mac").val() === "true") adcoui("#btnImprimirCedulaNotificacionRN_Mac", true); No solo las noitifaciones en sede se podr�n imprimir
            $("#mensajeRN_Mac").html(mensaje);
        },function(mensaje){
            $("#mensajeRN_Mac").html(mensaje);
        },function(mensaje){
            $("#mensajeRN_Mac").html(mensaje);
        });  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeRN_Mac").html(mensaje);
    },function(){                
        $("#txtNumDocumentoRN_Mac").focus();
        adcoui("#btnBuscarRN_Mac", true);
        adcoui("#btnRegistrarRN_Mac", !exito);
    });        
}

function crearTablaNotificaciones() {
    
    jQuery("#tablaNotificacionesRN_Mac").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit: 'clientArray',
        height: 'auto',
        //rownumbers: true,
        width: 730,
        rowNum: 10,
        rowList: [10, 20, 30],
        caption: "LISTA DE NOTIFICACIONES",
        colNames: ['Id', 'N\xBA', 'Sede', 'Predio desocupado', 'Predio equivocado', 'Predio inexistente', 'Fecha', 'Hora', 'Id Usu Not.', 'Nom. Usu. Not.', 'Id Tipo Not.', 'Tipo Not.', 'Id Tipo Filiacion', 'Tipo Filiacion', 'Id Tipo documento', 'Id Cli. Rec.', 'Nom. Cli. Rec.', 'Num. Ced. Not.', 'Car. Fachada', 'N� suministro energia electrica', 'Obs.', 'Fecha Prog.', 'Hora Prog.', 'Eli.'],
        colModel: [
            {
                name: 'id',
                index: 'id',                               
                align: 'center',
                hidden: true
            },            
            {
                name: 'numero_visita',
                index: 'numero_visita',
                width: 5,                
                align: 'center'                
            },
            {
                name: 'flag_notificacion_sede',
                index: 'flag_notificacion_sede',
                width: 5,                
                align: 'center'                
            },
            {
                name: 'flag_predio_desocupado',
                index: 'flag_predio_desocupado',
                width: 5,                
                align: 'center',
                hidden: true
            },
            {
                name: 'flag_predio_equivocado',
                index: 'flag_predio_equivocado',
                width: 5,                
                align: 'center',
                hidden: true
            },
            {
                name: 'flag_predio_inexistente',
                index: 'flag_predio_inexistente',
                width: 5,                
                align: 'center',
                hidden: true
            },
            {
                name: 'fecha_notificacion',
                index: 'fecha_notificacion',
                width: 15,
                align: 'center'
            },
            {
                name: 'hora_notificacion',
                index: 'hora_notificacion',
                width: 15,
                align: 'center'
            },
            {
                name: 'id_usuario_notificacion',
                index: 'id_usuario_notificacion',
                width: 20,
                align: 'left',
                hidden: true                
            },
            {
                name: 'nombre_usuario_notificacion',
                index: 'nombre_usuario_notificacion',
                width: 30,
                align: 'left',
                hidden: true
            },
            {
                name: 'id_tipo_entrega_notificacion_t',
                index: 'id_tipo_entrega_notificacion_t',
                width: 15,
                hidden: true
            },
            {
                name: 'des_tipo_entrega_notificacion_resolucion_t',
                index: 'des_tipo_entrega_notificacion_resolucion_t',
                width: 15,
                align: 'center'
            },
            {
                name: 'id_tipo_filiacion_t',
                index: 'id_tipo_filiacion_t',
                width: 15,
                align: 'center',
                hidden: true
            },
            {
                name: 'des_tipo_filiacion_t',
                index: 'des_tipo_filiacion_t',
                width: 15,
                align: 'center',
                hidden: true
            },
            {
                name: 'id_tipo_documento_cliente_recepcion_notificacion_t',
                index: 'id_tipo_documento_cliente_recepcion_notificacion_t',
                width: 15,
                align: 'center',
                hidden: true
            },            
            {
                name: 'id_cliente_recepcion_notificacion',
                index: 'id_cliente_recepcion_notificacion',
                width: 20,
                align: 'center'
            },
            {
                name: 'nombre_cliente_recepcion_notificacion',
                index: 'nombre_cliente_recepcion_notificacion',
                width: 30,
                align: 'left'
            },
            {
                name: 'numero_cedula_notificacion',
                index: 'numero_cedula_notificacion',
                width: 20,
                align: 'center',
                hidden: true
            },
            {
                name: 'caracteristicas_fachada',
                index: 'caracteristicas_fachada',
                width: 20,
                align: 'center',
                hidden: true
            },
            {
                name: 'numero_suministro_energia_electrica',
                index: 'numero_suministro_energia_electrica',
                width: 20,
                align: 'center',
                hidden: true
            },
            {
                name: 'observacion_notificacion',
                index: 'observacion_notificacion',
                width: 70,
                align: 'left'
            },
            {
                name: 'fecha_programada',
                index: 'fecha_programada',
                width: 50,
                align: 'left',
                hidden: true
            },
            {
                name: 'hora_programada',
                index: 'hora_programada',
                width: 50,
                align: 'left',
                hidden: true
            },
            {
                name:'eliminar',
                index:'eliminar',
                width:10,
                align:'center'
            }                
        ],
        onSelectRow:                
                function(id){ 
                    cargarFilaSeleccionadaRN_Mac();
                }                
        ,
        pager: "#pTablaNotificacionesRN_Mac",
        viewrecords: true
    });
}

function agregarNotificacionResolucion() {
    
    var camposNoNecesariosAtipicos = [
        {
            id: "#txtHoraNotificacionRN_Mac",
            descripcion: "HORA_NOTIFICACION"
        },
        {
            id: "#txtIdUsuarioNotificacionRN_Mac",
            descripcion: "ID_USUARIO_NOTIFICACION"
        },
        {
            id: "#txtNombreUsuarioNotificacionRN_Mac",
            descripcion: "NOMBRE_USUARIO_NOTIFICACION"
        }
    ];
    
    var campos = [
//        {
//            id: "#txtNumeroVisitaRN_Mac",
//            descripcion: "NUMERO_VISITA"
//        },
        {
            id: "#txtFechaNotificacionRN_Mac",
            descripcion: "FECHA_NOTIFICACION"
        },
        {
            id: "#txtIdTipoEntregaNotificacionRN_Mac",
            descripcion: "ID_TIPO_NOTIFICACION_RESOLUCION"        
        },
        {
            id: "#txtDesTipoEntregaNotificacionRN_Mac",
            descripcion: "DESCRIPCION_TIPO_NOTIFICACION_RESOLUCION"
        }
    ];
    var hayClienteRecepcion;
    
    if($("#txtIdTipoEntregaNotificacionRN_Mac").val() === TIPO_ENTREGA_NOTIFICACION.PERSONAL || $("#txtIdTipoEntregaNotificacionRN_Mac").val() === TIPO_ENTREGA_NOTIFICACION.TERCERO || $("#txtIdTipoEntregaNotificacionRN_Mac").val() === TIPO_ENTREGA_NOTIFICACION.EMAIL){
        hayClienteRecepcion = true;
        var idTipoDocumentoNotificar = $("#txtIdTipoDocumentoNotificarTRN_Mac").val();
        if ($("#txtIdTipoEntregaNotificacionRN_Mac").val() === TIPO_ENTREGA_NOTIFICACION.TERCERO && !(idTipoDocumentoNotificar == DOCUMENTO_NOTIFICAR.INSPECCION_INTERNA_EXTERNA_CONSUMO_ATIPICO || idTipoDocumentoNotificar == DOCUMENTO_NOTIFICAR.REPARACION_FUGA_CONSUMO_ATIPICO)) {
            campos.push(
                    {
                        id: "#txtIdTipoFiliacionTRN_Mac",
                        descripcion: "ID_TIPO_FILIACION"
                    },
                    {
                        id: "#txtDesTipoFiliacionRN_Mac",
                        descripcion: "DESCRIPCION_TIPO_FILIACION"
                    }
            );
        }
        
        campos.push(
            {
                id: "#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac",
                descripcion: "ID_TIPO_DOCUMENTO"
            },
            {
                id: "#txtDesTipoDocumentoClienteRecepcionNotificacionTRN_Mac",
                descripcion: "DESCRIPCION_TIPO_DOCUMENTO"
            },
            {
                id: "#txtIdClienteRecepcionNotificacionRN_Mac",
                descripcion: "ID_CLIENTE_RECEPCION"
            },
            {
                id: "#txtNombreClienteRecepcionNotificacionRN_Mac",
                descripcion: "NOMBRE_CLIENTE_RECEPCION"                 
            }                  
        );

        if(!$("#chkFlagNotificacionEnSedeRN_Mac").is(":checked"))
            campos.push(
                {
                    id: "#txtNumeroCedulaNotificacionRN_Mac",
                    descripcion: "NUMERO_CEDULA_NOTIFICACION"
                }
            );
    }    
    
    if($("#txtIdTipoEntregaNotificacionRN_Mac").val() === TIPO_ENTREGA_NOTIFICACION.BAJO_PUERTA){
        hayClienteRecepcion = false;
        if(!$("#chkFlagNotificacionEnSedeRN_Mac").is(":checked"))
            campos.push(
                {
                    id: "#txtNumeroCedulaNotificacionRN_Mac",
                    descripcion: "NUMERO_CEDULA_NOTIFICACION"
                }
            );
    }
    
    if($("#txtIdTipoEntregaNotificacionRN_Mac").val() === TIPO_ENTREGA_NOTIFICACION.SIN_NOTIFICAR){
        hayClienteRecepcion = false;        
    }        
    
    var idTipoDocNot = $("#txtIdTipoDocumentoNotificarTRN_Mac").val();
    if (idTipoDocNot == DOCUMENTO_NOTIFICAR.INSPECCION_INTERNA_EXTERNA_CONSUMO_ATIPICO || idTipoDocNot == DOCUMENTO_NOTIFICAR.REPARACION_FUGA_CONSUMO_ATIPICO) {
       campos.push(
                {
                    id: "#txtNumeroCedulaNotificacionRN_Mac",
                    descripcion: "NUMERO_CEDULA_NOTIFICACION"
                },  {
                    id: "#txtFechaProgramadaInspeccionRN_Mac",
                    descripcion: "FECHA_PROGRAMADA"
                },  {
                    id: "#txtHoraProgramadaInspeccionRN_Mac",
                    descripcion: "HORA_PROGRAMADA"
                });
    } else {
        campos.concat(camposNoNecesariosAtipicos);
    }
    
    var mensaje = evaluarCamposVacios(campos, null, true);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeNotRN_Mac").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        return;
    }
    if (!(idTipoDocNot == DOCUMENTO_NOTIFICAR.INSPECCION_INTERNA_EXTERNA_CONSUMO_ATIPICO || idTipoDocNot == DOCUMENTO_NOTIFICAR.REPARACION_FUGA_CONSUMO_ATIPICO)) {
        if(!campoTieneLongitudCorrectaCampo("#txtIdUsuarioNotificacionRN_Mac")) {$("#mensajeNotRN_Mac").html("<span class='lbFracaso'>N&Uacute;MERO DOCUMENTO DE USUARIO INV&Aacute;LIDO, DEBE TENER 8 D&Iacute;GITOS</span>"); $("#txtIdUsuarioNotificacionRN_Mac").focus();return;}    
    }
    if (hayClienteRecepcion) {
        maxlengthTipoDocCliente($("#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac").val(), "#txtIdClienteRecepcionNotificacionRN_Mac");
        var longitudCorrecta = tamanioTipoDocCliente($("#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac").val());
        console.log("longitudCorrecta = " + longitudCorrecta);
        if (!campoTieneLongitudCorrectaCampo("#txtIdClienteRecepcionNotificacionRN_Mac")) {
            $("#mensajeNotRN_Mac").html("<span class='lbFracaso'>N&Uacute;MERO DOCUMENTO DE CLIENTE INV&Aacute;LIDO, DEBE TENER " + longitudCorrecta + " D&Iacute;GITOS</span>");
            $("#txtIdClienteRecepcionNotificacionRN_Mac").focus();
            return;
        }
    }
    
    var data = $("#tablaNotificacionesRN_Mac").getGridParam('data');        
    var nextIndex = 1+data.length;
    var btnEliminar="<button id='btnEliminarNotificacion"+nextIndex+"RN_Mac' class=\u0027btnatend\u0027 type=\u0027button\u0027 onclick='eliminarNotificacionResolucionRN_Mac("+nextIndex+")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
    var flagNotificacionSede="<input id='chkFlagNotificadoSede"+nextIndex+"RN_Mac' type='checkbox' "+ ($("#chkFlagNotificacionEnSedeRN_Mac").is(":checked")?"checked='checked'":"") +" disabled='true'>";
    var flagPredioDesocupado="<input id='chkFlagPredioDesocupado"+nextIndex+"RN_Mac' type='checkbox' "+ ($("#chkFlagPredioDesocupadoRN_Mac").is(":checked")?"checked='checked'":"") +" disabled='true'>";
    var flagPredioEquivocado="<input id='chkFlagPredioEquivocado"+nextIndex+"RN_Mac' type='checkbox' "+ ($("#chkFlagPredioEquivocadoRN_Mac").is(":checked")?"checked='checked'":"") +" disabled='true'>";
    var flagPredioInexistente="<input id='chkFlagPredioInexistente"+nextIndex+"RN_Mac' type='checkbox' "+ ($("#chkFlagPredioInexistenteRN_Mac").is(":checked")?"checked='checked'":"") +" disabled='true'>";
    var obj = {
        id:nextIndex,        
        numero_visita:nextIndex,//esn($.trim($("#txtNumeroVisitaRN_Mac").val())),
        flag_notificacion_sede:flagNotificacionSede,
        flag_predio_desocupado:flagPredioDesocupado,
        flag_predio_equivocado:flagPredioEquivocado,
        flag_predio_inexistente:flagPredioInexistente,
        fecha_notificacion:esn($.trim($("#txtFechaNotificacionRN_Mac").val())),
        hora_notificacion:esn($.trim($("#txtHoraNotificacionRN_Mac").val())),
        id_usuario_notificacion:esn($.trim($("#txtIdUsuarioNotificacionRN_Mac").val())),
        nombre_usuario_notificacion:esn($.trim($("#txtNombreUsuarioNotificacionRN_Mac").val())),
        id_tipo_entrega_notificacion_t:esn($.trim($("#txtIdTipoEntregaNotificacionRN_Mac").val())),
        des_tipo_entrega_notificacion_resolucion_t:esn($.trim($("#txtDesTipoEntregaNotificacionRN_Mac").val())),
        id_tipo_filiacion_t:esn($.trim($("#txtIdTipoFiliacionTRN_Mac").val())),
        des_tipo_filiacion_t:esn($.trim($("#txtDesTipoFiliacionAuxRN_Mac").val())),        
        id_tipo_documento_cliente_recepcion_notificacion_t:esn($.trim($("#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac").val())),
        id_cliente_recepcion_notificacion:esn($.trim($("#txtIdClienteRecepcionNotificacionRN_Mac").val())),
        nombre_cliente_recepcion_notificacion:esn($.trim($("#txtNombreClienteRecepcionNotificacionRN_Mac").val())),
        numero_cedula_notificacion:esn($.trim($("#txtNumeroCedulaNotificacionRN_Mac").val())),
        caracteristicas_fachada:esn($.trim($("#txtCaracteristicaFachadaRN_Mac").val())),
        numero_suministro_energia_electrica:esn($.trim($("#txtNumSuministroEnergiaElectricaRN_Mac").val())),
        observacion_notificacion:esn($.trim($("#txtObservacionNotificacionRN_Mac").val())),        
        fecha_programada: esn($.trim($("#txtFechaProgramadaInspeccionRN_Mac").val())),
        hora_programada: esn($.trim($("#txtHoraProgramadaInspeccionRN_Mac").val())),        
        eliminar:btnEliminar
    };
    data.push(obj);
    $("#tablaNotificacionesRN_Mac").setDataJQrid(data);
    //$("#tablaNotificacionesRN_Mac").addRowData($("#tablaNotificacionesRN_Mac").getGridParam('records'),obj,"last");
//    $("#tablaNotificacionesRN_Mac").trigger('reloadGrid');
//    $("#txtNumeroVisitaRN_Mac").focus();
    verificarNotificacion($("#txtIdTipoEntregaNotificacionRN_Mac").val() !== TIPO_ENTREGA_NOTIFICACION.SIN_NOTIFICAR);
}

function eliminarNotificacionResolucionRN_Mac(id){
    $("#tablaNotificacionesRN_Mac").delRowData(id);
    $("#tablaNotificacionesRN_Mac").trigger('reloadGrid');
    var notificaciones = $("#tablaNotificacionesRN_Mac").getGridParam('data');
    for(var i in notificaciones){
        notificaciones[i].numero_visita= 1 + parseInt(i);
        notificaciones[i].eliminar = "<button id='btnEliminarNotificacion"+ (1 + parseInt(i))+"RN_Mac' class=\u0027btnatend\u0027 type=\u0027button\u0027 onclick='eliminarNotificacionResolucionRN_Mac("+(1 + parseInt(i))+")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
    }
    $("#tablaNotificacionesRN_Mac").jqGrid('setGridParam', { data: notificaciones });
    $("#tablaNotificacionesRN_Mac").trigger('reloadGrid');
    
    var notificaciones = $("#tablaNotificacionesRN_Mac").getGridParam('data');
    var flagNotificado = false;
    for(var i in notificaciones){        
        if( notificaciones[i].id_tipo_entrega_notificacion_t !== TIPO_ENTREGA_NOTIFICACION.SIN_NOTIFICAR){
            flagNotificado = true;
            break;
        }
    }    
    verificarNotificacion(flagNotificado);
}

function validarRegistroNotificacionResolucion(){
    var data = $("#tablaNotificacionesRN_Mac").getGridParam('data');    
    if (data.length !== 0) {
        $("#mensajeRARS_Mac").html("");
        $("#dialog-confirmarRN_Mac").dialog('open');        
    }else{
        $("#mensajeNotRN_Mac").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + "DEBE AGREGAR AL MENOS UNA NOTIFICACION" + "</span>");
        return;
    }
}

function getDatosTablaNotificacion(listTabla) {
    var listaNotificacion = $("#" + listTabla).getGridParam('data');
    var arrayNotificacion = new Array();
    var i = 0;
    for (var i in listaNotificacion) {
        arrayNotificacion[i] = new Object();        
        arrayNotificacion[i].numero_visita = listaNotificacion[i].numero_visita;
        arrayNotificacion[i].flag_notificacion_sede = (listaNotificacion[i].flag_notificacion_sede).indexOf("checked") !== -1;
        arrayNotificacion[i].flag_predio_desocupado = (listaNotificacion[i].flag_predio_desocupado).indexOf("checked") !== -1;
        arrayNotificacion[i].flag_predio_equivocado = (listaNotificacion[i].flag_predio_equivocado).indexOf("checked") !== -1;
        arrayNotificacion[i].flag_predio_inexistente = (listaNotificacion[i].flag_predio_inexistente).indexOf("checked") !== -1;
        arrayNotificacion[i].fecha_notificacion = listaNotificacion[i].fecha_notificacion;
        arrayNotificacion[i].hora_notificacion = (listaNotificacion[i].hora_notificacion != "__:__ __" ? listaNotificacion[i].hora_notificacion : "00:00 AM");
        arrayNotificacion[i].id_usuario_notificacion = listaNotificacion[i].id_usuario_notificacion;
        arrayNotificacion[i].nombre_usuario_notificacion = listaNotificacion[i].nombre_usuario_notificacion;
        arrayNotificacion[i].id_tipo_entrega_notificacion_t = listaNotificacion[i].id_tipo_entrega_notificacion_t;
        arrayNotificacion[i].id_tipo_filiacion_t = listaNotificacion[i].id_tipo_filiacion_t;
        arrayNotificacion[i].des_tipo_filiacion_t = listaNotificacion[i].des_tipo_filiacion_t;
        arrayNotificacion[i].id_tipo_documento_cliente_recepcion_notificacion_t = listaNotificacion[i].id_tipo_documento_cliente_recepcion_notificacion_t;
        arrayNotificacion[i].id_cliente_recepcion_notificacion = listaNotificacion[i].id_cliente_recepcion_notificacion;
        arrayNotificacion[i].nombre_cliente_recepcion_notificacion = listaNotificacion[i].nombre_cliente_recepcion_notificacion;
        arrayNotificacion[i].numero_cedula_notificacion = listaNotificacion[i].numero_cedula_notificacion;
        arrayNotificacion[i].caracteristicas_fachada = listaNotificacion[i].caracteristicas_fachada;
        arrayNotificacion[i].numero_suministro_energia_electrica = listaNotificacion[i].numero_suministro_energia_electrica;
        arrayNotificacion[i].observacion_notificacion = listaNotificacion[i].observacion_notificacion;
        arrayNotificacion[i].fecha_programada = listaNotificacion[i].fecha_programada;
        arrayNotificacion[i].hora_programada = listaNotificacion[i].hora_programada;
        
        $("#txtHFlagNotificacionEnSedeRN_Mac").val((listaNotificacion[i].flag_notificacion_sede).indexOf("checked") !== -1 ? true :  $("#txtHFlagNotificacionEnSedeRN_Mac").val());
    }        
    return arrayNotificacion.sort(function(a, b){return a.numero_visita-b.numero_visita;});
}

function verificarNumeroVisita(lista, valor) {
    for (var i in lista) {
        if ($.trim(lista[i].numero_visita) === $.trim(valor)) {
            return true;            
        }
    }
    return false;
}

function verificarNotificacion(flagNotificado) {
    //var fechaActual = new Date();    
    //var fechaActualFormateada = convierteFormatoFecha(fechaActual, 'dd/mm/yyyy');    
    if(flagNotificado){
        $("#btnAgregarNotificacionRN_Mac").button("option", "disabled", true);
        $("#btnRegistrarRN_Mac").button("option", "disabled", false);
        setMensaje("#mensajeNotRN_Mac", "NOTIFICACI\xD3N FINAL. NO PODR\xC1 AGREGAR M\xC1S.", MSG.INFO2);
        $("#btnRegistrarRN_Mac").focus();
        $(".clDatNot").attr("disabled", true);        
    }else{
        $("#btnAgregarNotificacionRN_Mac").button("option", "disabled", false);
        $("#btnRegistrarRN_Mac").button("option", "disabled", true);
        setMensaje("#mensajeNotRN_Mac", "PUEDE AGREGAR OTRA NOTIFICACI\xD3N", MSG.INFO2);
        $("#chkFlagNotificacionEnSedeRN_Mac").focus();
        $(".clDatNot").attr("disabled", false);
    }
    $(".clDatNot").val("");
    $(".clDatNot").attr("checked", false);
    
}

function obtenerNotificacionesRNR(idTipoDocumentoNotificarT, idCorrReclamoResolucion, mes, anio) {        
    var exito = false;
    ajaxGeneral("obtenerNotificaciones.htm", {
        idTipoDocumentoNotificarT: idTipoDocumentoNotificarT,
        idCorrDocumentoNotificar: idCorrReclamoResolucion,
        mes: mes,
        anio: anio
    }, 
    function () {
            setMensaje("#mensajeNotRN_Mac", "BUSCANDO NOTIFICACIONES ...", MSG.INFO);
            $("#tablaNotificacionesRN_Mac").clearGridData();
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            var notificaciones = JSON.parse(data);
            adcoui("#btnNuevoPMYOD_OPE", true);
            llenarTablaNotificacionesRN_Mac(notificaciones);
            if ($("#txtHFlagEnSedeRN_Mac").val() === "true" && (idTipoDocumentoNotificarT == DOCUMENTO_NOTIFICAR.RESOLUCION_NEGOCIACION_RECLAMO || idTipoDocumentoNotificarT == DOCUMENTO_NOTIFICAR.RESOLUCION_NEGOCIACION_RECONSIDERACION)) {
                adcoui("#btnImprimirCedulaNotificacionRN_Mac", true);
            } else {
                adcoui("#btnImprimirCedulaNotificacionRN_Mac", false);
            }
            setMensaje("#mensajeNotRN_Mac", msg, MSG.INFO2);
            $("#btnAgregarNotificacionRN_Mac").button("option", "disabled", true);
            $(".clDatNot").attr("disabled", true);
            exito = true;
        }, function (msg) {
            setMensaje("#mensajeNotRN_Mac", msg, MSG.FRACASO);
            $(".clDatNot").attr("disabled", false);
        }, function (msg) {
            setMensaje("#mensajeNotRN_Mac", msg, MSG.EXCEPTION);
            $(".clDatNot").attr("disabled", false);
        });
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeNotRN_Mac").html(mensaje);
        $(".clDatNot").attr("disabled", false);
    }, function () {
        $("#txtNumDocumentoRN_Mac").focus();
        adcoui("#btnBuscarRN_Mac", true);
        adcoui("#btnRegistrarRN_Mac", !exito);
    });
}

function llenarTablaNotificacionesRN_Mac(notificaciones){
    $("#tablaNotificacionesRN_Mac").clearGridData();
    //console.log("notificaciones: " + notificaciones.toSource());
    var idTipoDocumentoNotificar = $("#txtIdTipoDocumentoNotificarTRN_Mac").val();
       
    for (var i in notificaciones) {
        notificaciones[i].id = 1 + parseInt(i);
        if (!(idTipoDocumentoNotificar == DOCUMENTO_NOTIFICAR.INSPECCION_INTERNA_EXTERNA_CONSUMO_ATIPICO || idTipoDocumentoNotificar == DOCUMENTO_NOTIFICAR.REPARACION_FUGA_CONSUMO_ATIPICO)) {
            notificaciones[i].flag_predio_desocupado = "<input type='checkbox' " + (notificaciones[i].flag_predio_desocupado ? "checked='checked'" : "") + " disabled='true'>";
            notificaciones[i].flag_predio_equivocado = "<input type='checkbox' " + (notificaciones[i].flag_predio_equivocado ? "checked='checked'" : "") + " disabled='true'>";
            notificaciones[i].flag_predio_inexistente = "<input type='checkbox' " + (notificaciones[i].flag_predio_inexistente ? "checked='checked'" : "") + " disabled='true'>";
        }
        notificaciones[i].des_tipo_entrega_notificacion_resolucion_t = asignarDescripcionAutocompletablePorId("#txtIdTipoEntregaNotificacionRN_Mac", notificaciones[i].id_tipo_entrega_notificacion_t);
        notificaciones[i].flag_notificacion_sede = "<input type='checkbox' " + (notificaciones[i].flag_notificacion_sede ? "checked='checked'" : "") + " disabled='true'>";
        notificaciones[i].eliminar = "<button class=\u0027btnatend\u0027 type=\u0027button\u0027 disabled= 'true' onclick='eliminarNotificacionResolucionRN_Mac(" + (notificaciones[i].id) + ")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
        if (notificaciones[i].flag_notificacion_sede)
            $("#txtHFlagEnSedeRN_Mac").val(true);
    }
    $("#tablaNotificacionesRN_Mac").jqGrid('setGridParam', { data: notificaciones });
    $("#tablaNotificacionesRN_Mac").trigger('reloadGrid');
//    $(".btnEditar_PMYOD_OPE").button();
//    estilizaBoton(".btnEditar_PMYOD_OPE", BTN.EDITAR);   
}

function cargarFilaSeleccionadaRN_Mac(){
    var myGrid = $('#tablaNotificacionesRN_Mac');
    var selRowId  = myGrid.jqGrid('getGridParam','selrow');
    
//    $("#txtNumeroVisitaRN_Mac").val(myGrid.jqGrid('getCell', selRowId, 'numero_visita'));
    var checkFlagNotificacionEnSede = ($('#tablaNotificacionesRN_Mac').jqGrid('getCell', selRowId, 'flag_notificacion_sede')).indexOf("checked") !== -1;
    var checkFlagPredioDesocupado = ($('#tablaNotificacionesRN_Mac').jqGrid('getCell', selRowId, 'flag_predio_desocupado')).indexOf("checked") !== -1;
    var checkFlagPredioEquivocado = ($('#tablaNotificacionesRN_Mac').jqGrid('getCell', selRowId, 'flag_predio_equivocado')).indexOf("checked") !== -1;
    var checkFlagPredioInexistente = ($('#tablaNotificacionesRN_Mac').jqGrid('getCell', selRowId, 'flag_predio_inexistente')).indexOf("checked") !== -1;
    //if(checkFlagNotificacionEnSede) verificaCheckSedeRN_Mac(true, false);
    //if(checkFlagPredioDesocupado || checkFlagPredioEquivocado || checkFlagPredioInexistente) verificaCheckPredioRN_Mac(true);
    $(".clDatNot").attr("disabled", false);
    
    $("#chkFlagNotificacionEnSedeRN_Mac").attr('checked', checkFlagNotificacionEnSede);
    $("#chkFlagPredioDesocupadoRN_Mac").attr('checked', checkFlagPredioDesocupado);
    $("#chkFlagPredioEquivocadoRN_Mac").attr('checked', checkFlagPredioEquivocado);
    $("#chkFlagPredioInexistenteRN_Mac").attr('checked', checkFlagPredioInexistente);
    $("#txtFechaNotificacionRN_Mac").val(myGrid.jqGrid('getCell', selRowId, 'fecha_notificacion'));
    $("#txtHoraNotificacionRN_Mac").val(myGrid.jqGrid('getCell', selRowId, 'hora_notificacion'));
    $("#txtIdUsuarioNotificacionRN_Mac").val(myGrid.jqGrid('getCell', selRowId, 'id_usuario_notificacion'));
    $("#txtNombreUsuarioNotificacionRN_Mac").val(myGrid.jqGrid('getCell', selRowId, 'nombre_usuario_notificacion'));
    asignarValorAC("#txtIdTipoEntregaNotificacionRN_Mac", "#txtDesTipoEntregaNotificacionRN_Mac", myGrid.jqGrid('getCell', selRowId, 'id_tipo_entrega_notificacion_t'));
    asignarValorAC("#txtIdTipoFiliacionTRN_Mac", "#txtDesTipoFiliacionRN_Mac", myGrid.jqGrid('getCell', selRowId, 'id_tipo_filiacion_t'));
    $("#txtDesTipoFiliacionAuxRN_Mac").val(myGrid.jqGrid('getCell', selRowId, 'des_tipo_filiacion_t'));        
    asignarValorAC("#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac", "#txtDesTipoDocumentoClienteRecepcionNotificacionTRN_Mac", myGrid.jqGrid('getCell', selRowId, 'id_tipo_documento_cliente_recepcion_notificacion_t'));
    $("#txtIdClienteRecepcionNotificacionRN_Mac").val(myGrid.jqGrid('getCell', selRowId, 'id_cliente_recepcion_notificacion'));
    $("#txtNombreClienteRecepcionNotificacionRN_Mac").val(myGrid.jqGrid('getCell', selRowId, 'nombre_cliente_recepcion_notificacion'));
    $("#txtNumeroCedulaNotificacionRN_Mac").val(myGrid.jqGrid('getCell', selRowId, 'numero_cedula_notificacion'));
    $("#txtCaracteristicaFachadaRN_Mac").val(myGrid.jqGrid('getCell', selRowId, 'caracteristicas_fachada'));
    $("#txtNumSuministroEnergiaElectricaRN_Mac").val(myGrid.jqGrid('getCell', selRowId, 'numero_suministro_energia_electrica'));
    $("#txtObservacionNotificacionRN_Mac").val(myGrid.jqGrid('getCell', selRowId, 'observacion_notificacion'));    
    $("#txtFechaProgramadaInspeccionRN_Mac").val(myGrid.jqGrid('getCell', selRowId, 'fecha_programada'));    
    $("#txtHoraProgramadaInspeccionRN_Mac").val(myGrid.jqGrid('getCell', selRowId, 'hora_programada'));    
}

function filtrarNotificadoresPorProvinciaRN_Mac(idProvincia){    
    var listaNotificadorAuxiliar = [];
    if(listaNotificador.length > 0){
        for (var i in listaNotificador) {
            if(listaNotificador[i].otroCampo === idProvincia.toString()){
                listaNotificadorAuxiliar.push(listaNotificador[i]);
            }
        }        
        cargaDataAutoComp(listaNotificadorAuxiliar, "#txtIdUsuarioNotificacionRN_Mac", "#txtNombreUsuarioNotificacionRN_Mac", "#txtIdTipoEntregaNotificacionRN_Mac", null, null, null,
         function(){
                getListaNotificadorPorProvincia(idProvincia, "#txtIdUsuarioNotificacionRN_Mac", "#txtNombreUsuarioNotificacionRN_Mac", "#txtIdTipoEntregaNotificacionRN_Mac");
            }
        );
    }        
}

function cargarListaTipoEntregaNotificacionRN_Mac(posicionInicialArreglo, posicionFinalArreglo, activaF4){
    
        $("#txtHActivaF4RN_Mac").val(activaF4);        
        cargaDataAutoComp(listaTipoEntregaNotificacion.slice(posicionInicialArreglo, posicionFinalArreglo), "#txtIdTipoEntregaNotificacionRN_Mac", "#txtDesTipoEntregaNotificacionRN_Mac", "#txtIdClienteRecepcionNotificacionRN_Mac", 
            function(idTipoEntregaNotificacion) {
                
                if (idTipoEntregaNotificacion === TIPO_ENTREGA_NOTIFICACION.PERSONAL || idTipoEntregaNotificacion === TIPO_ENTREGA_NOTIFICACION.EMAIL) {
                    var idCliente = '';
                    var nombreCliente = '';
                    switch ($("#txtIdTipoDocumentoNotificarTRN_Mac").val()) {
                        case DOCUMENTO_NOTIFICAR.RESOLUCION_NEGOCIACION_RECLAMO:
                        case DOCUMENTO_NOTIFICAR.RESOLUCION_NEGOCIACION_RECONSIDERACION:
                            idCliente = $("#txtHIdClienteReclamoRN_Mac").val();
                            nombreCliente = $("#txtHNombreClienteReclamoRN_Mac").val();
                            asignarValorAC("#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac","#txtDesTipoDocumentoClienteRecepcionNotificacionTRN_Mac",$("#txtHIdTipoDocumentoClienteReclamoRN_Mac").val());
                            break;
                        case DOCUMENTO_NOTIFICAR.INSPECCION_INTERNA_EXTERNA_CONSUMO_ATIPICO:
                        case DOCUMENTO_NOTIFICAR.REPARACION_FUGA_CONSUMO_ATIPICO:
                            idCliente = $("#lblDniCeRN_Mac").html();
                            nombreCliente = $("#lblNombreUsuarioRN_Mac").html();
                            $("#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac").val($("#hddIdTipoDocumentoRN_Mac").html());
                            $("#txtDesTipoDocumentoClienteRecepcionNotificacionTRN_Mac").val($("#hddDescTipoDocumentoRN_Mac").html());
                            break;
                    }
                    saltoSiguiente("#txtIdTipoEntregaNotificacionRN_Mac","#txtNumeroCedulaNotificacionRN_Mac");                    
                    asignarValorAC("#txtIdTipoFiliacionTRN_Mac","#txtDesTipoFiliacionRN_Mac","");
                    $("#txtDesTipoFiliacionAuxRN_Mac").val("");
                    $("#txtIdTipoFiliacionTRN_Mac").attr("disabled",true);
                    //asignarValorAC("#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac","#txtDesTipoDocumentoClienteRecepcionNotificacionTRN_Mac","");
                    $("#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac").attr("disabled",false);
                    //$("#txtIdClienteRecepcionNotificacionRN_Mac").val("");
                    //$("#txtNombreClienteRecepcionNotificacionRN_Mac").val("");
                    $("#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac").attr("disabled",true);                    
                    $("#txtIdClienteRecepcionNotificacionRN_Mac").val(idCliente);
                    $("#txtIdClienteRecepcionNotificacionRN_Mac").attr("disabled", true);
                    $("#txtNombreClienteRecepcionNotificacionRN_Mac").val(nombreCliente);
                    $("#txtNombreClienteRecepcionNotificacionRN_Mac").attr("disabled", true);
                    if(!$("#chkFlagNotificacionEnSedeRN_Mac").is(':checked')) $("#txtNumeroCedulaNotificacionRN_Mac").attr("disabled",false);                                        
                }
                //Agrupa todos nenos Tercero
                else{
                    asignarValorAC("#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac","#txtDesTipoDocumentoClienteRecepcionNotificacionTRN_Mac","");
                    $("#txtIdClienteRecepcionNotificacionRN_Mac").val("");
                    $("#txtIdClienteRecepcionNotificacionRN_Mac").attr("disabled", false);
                    $("#txtNombreClienteRecepcionNotificacionRN_Mac").val("");
                    $("#txtNombreClienteRecepcionNotificacionRN_Mac").attr("disabled", false);
                }
                
                if (idTipoEntregaNotificacion === TIPO_ENTREGA_NOTIFICACION.TERCERO) {
                    saltoSiguiente("#txtIdTipoEntregaNotificacionRN_Mac","#txtIdTipoFiliacionTRN_Mac");
                    asignarValorAC("#txtIdTipoFiliacionTRN_Mac","#txtDesTipoFiliacionRN_Mac","");
                    $("#txtDesTipoFiliacionAuxRN_Mac").val("");
                    $("#txtIdTipoFiliacionTRN_Mac").attr("disabled",false);
                    //asignarValorAC("#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac","#txtDesTipoDocumentoClienteRecepcionNotificacionTRN_Mac","");
                    $("#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac").attr("disabled",false);
                    //$("#txtIdClienteRecepcionNotificacionRN_Mac").val("");
                    //$("#txtNombreClienteRecepcionNotificacionRN_Mac").val("");
                    $("#txtIdClienteRecepcionNotificacionRN_Mac").attr("disabled",false);
                    $("#txtNombreClienteRecepcionNotificacionRN_Mac").attr("disabled",false);
                    if(!$("#chkFlagNotificacionEnSedeRN_Mac").is(':checked')) $("#txtNumeroCedulaNotificacionRN_Mac").attr("disabled",false);
                }                
                if (idTipoEntregaNotificacion === TIPO_ENTREGA_NOTIFICACION.BAJO_PUERTA) {
                    saltoSiguiente("#txtIdTipoEntregaNotificacionRN_Mac","#txtNumeroCedulaNotificacionRN_Mac");
                    asignarValorAC("#txtIdTipoFiliacionTRN_Mac","#txtDesTipoFiliacionRN_Mac","");
                    $("#txtDesTipoFiliacionAuxRN_Mac").val("");
                    $("#txtIdTipoFiliacionTRN_Mac").attr("disabled", true);
                    asignarValorAC("#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac","#txtDesTipoDocumentoClienteRecepcionNotificacionTRN_Mac","");
                    $("#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac").attr("disabled",true);
                    $("#txtIdClienteRecepcionNotificacionRN_Mac").val("");
                    $("#txtNombreClienteRecepcionNotificacionRN_Mac").val("");
                    $("#txtIdClienteRecepcionNotificacionRN_Mac").attr("disabled",true);
                    $("#txtNombreClienteRecepcionNotificacionRN_Mac").attr("disabled",true); 
                    if(!$("#chkFlagNotificacionEnSedeRN_Mac").is(':checked')) $("#txtNumeroCedulaNotificacionRN_Mac").attr("disabled",false);
                }            
                if (idTipoEntregaNotificacion === TIPO_ENTREGA_NOTIFICACION.SIN_NOTIFICAR) {
                    saltoSiguiente("#txtIdTipoEntregaNotificacionRN_Mac","#txtCaracteristicaFachadaRN_Mac");
                    asignarValorAC("#txtIdTipoFiliacionTRN_Mac","#txtDesTipoFiliacionRN_Mac","");
                    $("#txtDesTipoFiliacionAuxRN_Mac").val("");
                    $("#txtIdTipoFiliacionTRN_Mac").attr("disabled", true);
                    asignarValorAC("#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac","#txtDesTipoDocumentoClienteRecepcionNotificacionTRN_Mac","");
                    $("#txtIdTipoDocumentoClienteRecepcionNotificacionTRN_Mac").attr("disabled",true);
                    $("#txtIdClienteRecepcionNotificacionRN_Mac").val("");
                    $("#txtNombreClienteRecepcionNotificacionRN_Mac").val("");
                    $("#txtIdClienteRecepcionNotificacionRN_Mac").attr("disabled",true);
                    $("#txtNombreClienteRecepcionNotificacionRN_Mac").attr("disabled",true);                    
                    $("#txtNumeroCedulaNotificacionRN_Mac").attr("disabled",true);
                }            
            }
        , null, "9028", null, null, null, "#txtHActivaF4RN_Mac");
        
}

function imprimirCedulaRN_Mac(){    
    $.download('imprimirCedulaNotificacion.htm','filename=reporte&format=pdf&idTipoDocumentoNotificarT='+$("#txtHIdTipoDocumentoNotificarTRN_Mac").val()+"&idCorrDocumentoNotificarT=" + $("#txtHIdCorrDocumentoNotificarTRN_Mac").val() + "&duplicado=false","btnImprimirCedulaNotificacionRN_Mac","mensajeRN_Mac","IMPRIMIENDO C�DULA DE NOTIFICACI�N...","FORMATO IMPRESO CORRECTAMENTE", "OCURRIO UN ERROR");    
}

function imprimirDocumentoNotificacoRN_Mac(){    
    $.download('imprimirDocumentoNotificado.htm','filename=reporte&format=pdf&idTipoDocumentoNotificarT='+$("#txtHIdTipoDocumentoNotificarTRN_Mac").val()+"&idCorrDocumentoNotificarT=" + $("#txtHIdCorrDocumentoNotificarTRN_Mac").val(),"btnImprimirCedulaNotificacionRN_Mac","mensajeRN_Mac","IMPRIMIENDO C�DULA DE NOTIFICACI�N...","FORMATO IMPRESO CORRECTAMENTE", "OCURRIO UN ERROR");    
}
