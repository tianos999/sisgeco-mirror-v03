
function inicializar_mac_conformidadIncidencia(fechaActual){
    crearComponentesCI_Mac(fechaActual);
    asignarEventosCI_Mac();    
    iniciarCI_Mac();
}

function crearComponentesCI_Mac(fechaActual){
    $("#btnBuscarCI_Mac").button();
    estilizaBoton("#btnBuscarCI_Mac", BTN.BUSCAR);
    $("#btnNotEmaCI_Mac").button();
    estilizaBoton("#btnNotEmaCI_Mac", BTN.ACEPTAR);
    $("#btnNuevoCI_Mac").button();
    estilizaBoton("#btnNuevoCI_Mac", BTN.NUEVO);
    $("#btnConformidadCI_Mac").button();
    estilizaBoton("#btnConformidadCI_Mac", BTN.ACEPTAR);
    $("#btnCancelarCI_Mac").button();
    estilizaBoton("#btnCancelarCI_Mac", BTN.CANCELAR);
    buscaEscogeDocumento({
        input:"#txtNumIncidenciaCI_Mac",
        btn:"#btnBuscarCI_Mac",
        tipo:TIPO_DOC_BED.PROBLEMA
    });
    crearDialogMensajeConfirmacion("#dialog-NuevoCI_Mac", null,function(){
        iniciarCI_Mac();
    },
    null,"&#191; DESEA REALIZAR NUEVA CONSULTA DE PROBLEMA ?");
    
    crearDialogMensajeConfirmacion("#dialog-CancelarCI_Mac", null,function(){
        cerrarPestania();
    },
    null,"&#191; DESEA SALIR DE DAR CONFORMIDAD PROBLEMA ?");
    
    crearDialogMensajeConfirmacion("#dialog-ConformidadCI_Mac", null,function(){
        darConformidadNotificarProblemaCI_Mac();
    },
    null,"&#191; DESEA DAR LA CONFORMIDAD/NOTIFICAR EL PROBLEMA ?");
    $("#txtFechaSolucionadoCI_Mac").datepicker({
        firstDay: 1, 
        maxDate: fechaActual
    });
    $("#txtHoraSolucionadoCI_Mac").mask("Hn:Nn xy");
}

function getDataPostCI_Mac(){
    return {
        numProblema :  $("#lblNumIncidenciaCI_Mac").html(),
        dni :  $("#txtDniCI_Mac").val(),
        nombre :  $("#txtNombreCI_Mac").val().trim(),
        fechaSolucionado :  $("#txtFechaSolucionadoCI_Mac").val().trim(),
        horaSolucionado :  $("#txtHoraSolucionadoCI_Mac").val().trim(),
        observacion :  $("#txtObservacionCI_Mac").val().trim(),
        codAccion : $("#codAccion_Mac").val(), //PARA SABER SI SE VA A ENVIAR CORREO O REGISTRAR SOLO CONFORMIDAD
        numOrdenServicio :  $("#txtNumOrdSerCI_Mac").val().trim(),
        causaIncumplimentoPlazo :  $("#txtCausaCI_Mac").val().trim(),
        justificacionIncumplimentoPlazo :  $("#txtJustificacionCI_Mac").val().trim()
    };
}

function darConformidadNotificarProblemaCI_Mac(){    
    var url = "darConformidadNotificarProblema.htm";
    var dataPost = getDataPostCI_Mac();    
    var exito = false;
    ajaxGeneral(url,dataPost, function(){
        adcoui("#btnConformidadCI_Mac", false);
        adcoui("#btnNotEmaCI_Mac", false);
        setMensaje("#mensajeCI_Mac", $("#codAccion_Mac").val() === CODIGO_ACCION_ATENCION_PROBLEMA.REGISTRAR_CONFORMIDAD ? "REGISTRANDO ATENCION DEL PROBLEMA...": "ENVIANDO EMAIL A CLIENTE INDICANDO ATENCION DEL PROBLEMA",1);        
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(mensaje, data){
                exito  = true;
                setMensaje("#mensajeCI_Mac", mensaje , 2);
            }, function(mensajeError){
                setMensaje("#mensajeCI_Mac", mensajeError , 3);
            }, function(mensajeError){
                setMensaje("#mensajeCI_Mac", mensajeError , 3);
            });
    }, function(a,b,mensajeError){
        setMensaje("#mensajeCI_Mac", mensajeError , 3);
    }, function(){        
        if(!exito){
            adcoui("#btnConformidadCI_Mac", true);
            adcoui("#btnNotEmaCI_Mac", true);
        }else{
            $("#btnNuevoCI_Mac").focus();
        }
    });
}

function asignarEventosCI_Mac(){        
    saltoSiguiente("#txtNumOrdSerCI_Mac", "#txtFechaSolucionadoCI_Mac");
    saltoSiguiente("#txtFechaSolucionadoCI_Mac", "#txtHoraSolucionadoCI_Mac");
    saltoSiguiente("#txtHoraSolucionadoCI_Mac", "#txtDniCI_Mac");
    saltoSiguiente("#txtDniCI_Mac", "#txtNombreCI_Mac", 'doc');
    saltoSiguiente("#txtNombreCI_Mac", "#txtObservacionCI_Mac");
    saltoSiguiente("#txtObservacionCI_Mac", "#txtCausaCI_Mac");    
    saltoSiguiente("#txtCausaCI_Mac", "#txtJustificacionCI_Mac");    
    saltoSiguiente("#txtJustificacionCI_Mac", "#btnConformidadCI_Mac");   
    $("#btnBuscarCI_Mac").click(function(){
        verificarDatosBuscarCI_Mac(); 
    });
    $("#btnNuevoCI_Mac").click(function(){
        $("#dialog-NuevoCI_Mac").dialog('open');
    });
    $("#btnConformidadCI_Mac").click(function(){
        $("#codAccion_Mac").val(CODIGO_ACCION_ATENCION_PROBLEMA.REGISTRAR_CONFORMIDAD);
        verificarDatosConformidadCI_Mac();
    });
    $("#btnNotEmaCI_Mac").click(function(){
        $("#codAccion_Mac").val(CODIGO_ACCION_ATENCION_PROBLEMA.ENVIAR_NOTIFICACION_EMAIL);
        verificarDatosConformidadCI_Mac();
    });
    $("#btnCancelarCI_Mac").click(function(){
        $("#dialog-CancelarCI_Mac").dialog('open');
    });
}

function verificarDatosConformidadCI_Mac(){
    var mensaje = evaluarCamposVacios( [{
        id:"#txtFechaSolucionadoCI_Mac",
        descripcion:"FECHA"
    },{
        id:"#txtHoraSolucionadoCI_Mac",
        descripcion:"HORA"
    },{
        id:"#txtDniCI_Mac",
        descripcion:"DNI"
    },{
        id:"#txtNombreCI_Mac",
        descripcion:"NOMBRES"
    }]);
    if($.trim(mensaje).length!=0){
        setMensaje("#mensajeCI_Mac", "CAMPOS FALTANTES:"+ mensaje, 3);
        return;
    }
    var numProblema = $("#lblNumIncidenciaCI_Mac").html();
    if(numProblema.length==0){        
        setMensaje("#mensajeCI_Mac", "INGRESE UN PROBLEMA Y CONSULTE SU ESTADO", 3);
        $("#txtNumIncidenciaCI_Mac").focus();
        return;
    }
    var dni = $("#txtDniCI_Mac").val();
    if(dni.length!=8){
        setMensaje("#mensajeCI_Mac", "EL DNI DEBE TENER 8 DIGITOS", 3);
        return;
    } 
    $("#dialog-ConformidadCI_Mac").dialog('open');    
}

function verificarDatosBuscarCI_Mac(){
    var numProblema = $("#txtNumIncidenciaCI_Mac").val();
    if(numProblema.length==0){        
        setMensaje("#mensajeCI_Mac", "CAMPOS FALTANTES: NUMERO DE PROBLEMA", 3);
        $("#txtNumIncidenciaCI_Mac").focus();
        return;
    }
    buscarProblemaCI_Mac();    
}

function buscarProblemaCI_Mac(){
    var numProblema = $("#txtNumIncidenciaCI_Mac").val();
    var url = "buscarDatosProblemaParaConformidad.htm";
    var exito = false;
    var error = true;
    ajaxGeneral(url, {
        numProblema:numProblema
    }, function(){
        adcoui("#btnBuscarCI_Mac", false);
        setMensaje("#mensajeCI_Mac", "BUSCANDO PROBLEMA..." ,1);
        limpiarDataCI_Mac();
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(mensaje, data){
                var dataProblema = JSON.parse(data);
                error= false;
                llenarDataCI_Mac(dataProblema);
                if(dataProblema.flagHabilitaForm === false) setMensaje("#mensajeCI_Mac", mensaje , 2);
                else{                    
                    exito = true;
                    habilitarCamposCI_Mac(true);
                    activarBotonSegunCodigoAccionProblemaCI_Mac(dataProblema);
                    setMensaje("#mensajeCI_Mac", mensaje , 2);
                    $("#txtNumOrdSerCI_Mac").focus();
                }
            }, function(mensajeError){
                setMensaje("#mensajeCI_Mac", mensajeError , 3);
            }, function(mensajeError){
                setMensaje("#mensajeCI_Mac", mensajeError , 3);
            });
    }, function(a,b,mensajeError){
        setMensaje("#mensajeCI_Mac", mensajeError , 3);
    }, function(){
        if(exito === false){
            $("#txtNumIncidenciaCI_Mac").focus();
        }
        if(error === true){
            habilitarCamposCI_Mac(false);
        }
        adcoui("#btnBuscarCI_Mac", true);        
    });
}

function activarBotonSegunCodigoAccionProblemaCI_Mac(dataProblema){
    if(dataProblema.codigoAccionAtenderProblema.toString() === CODIGO_ACCION_ATENCION_PROBLEMA.REGISTRAR_CONFORMIDAD) $("#btnConformidadCI_Mac").show();
    if(dataProblema.codigoAccionAtenderProblema.toString() === CODIGO_ACCION_ATENCION_PROBLEMA.ENVIAR_NOTIFICACION_EMAIL) $("#btnNotEmaCI_Mac").show();
    
}
function habilitarCamposCI_Mac(mod){
    if(mod === false){
        $("#txtDniCI_Mac").val("");
        $("#txtNombreCI_Mac").val("");
        $("#txtFechaSolucionadoCI_Mac").val("");
        $("#txtHoraSolucionadoCI_Mac").val("");
        $("#txtObservacionCI_Mac").val("");
        $("#btnConformidadCI_Mac").hide();
        $("#btnNotEmaCI_Mac").hide();
        $("#txtNumOrdSerCI_Mac").val("");
        $("#txtCausaCI_Mac").val("");
        $("#txtJustificacionCI_Mac").val("");        
    }
    
    adcoui("#btnConformidadCI_Mac", mod);
    adcoui("#btnNotEmaCI_Mac", mod);
    $("#txtDniCI_Mac").attr("disabled", !mod);
    $("#txtNombreCI_Mac").attr("disabled", !mod);
    $("#txtFechaSolucionadoCI_Mac").attr("disabled", !mod);
    $("#txtHoraSolucionadoCI_Mac").attr("disabled", !mod);
    $("#txtObservacionCI_Mac").attr("disabled", !mod);
    $("#txtNumOrdSerCI_Mac").attr("disabled", !mod);
    $("#txtCausaCI_Mac").attr("disabled", !mod);
    $("#txtJustificacionCI_Mac").attr("disabled", !mod);
}

function llenarDataCI_Mac(dataProblema){
    $("#lblDniCI_Mac").html(dataProblema.dniSolicitante);
    $("#lblNombreCI_Mac").html(dataProblema.nombreSolicitante);
    $("#lblDireccionCI_Mac").html(dataProblema.direccionSolicitante);
    $("#lblPendienteCI_Mac").html(dataProblema.pendiente===true?"SI":"NO");
    $("#lblModoReclamoCI_Mac").html(dataProblema.modalidadReclamo);
    $("#lblFechaCI_Mac").html(dataProblema.fecha);
    $("#lblPlazoCI_Mac").html(dataProblema.plazoAtencion);
    $("#lblNumSuministroCI_Mac").html(dataProblema.numInscripcion);    
    $("#lblDescripcionCI_Mac").html(dataProblema.descripcionProblema);
    $("#lblTipoReclamoCI_Mac").html(dataProblema.tipoReclamoProblema);
    $("#lblNumIncidenciaCI_Mac").html(dataProblema.idProblema);
    $("#txtFechaSolucionadoCI_Mac").val(dataProblema.fechaSolucionado);
    $("#txtHoraSolucionadoCI_Mac").val(dataProblema.horaSolucionado);
    $("#txtDniCI_Mac").val(dataProblema.dniOperador);
    $("#txtNombreCI_Mac").val(dataProblema.nombreOperador);
    $("#txtObservacionCI_Mac").val(dataProblema.observacion);    
    $("#txtRptCP_Cat").val(dataProblema.observacionSolicitante);
    $("#txtNumOrdSerCI_Mac").val(dataProblema.numOrdenServicio);
    $("#txtCausaCI_Mac").val(dataProblema.causaIncumplimentoPlazo);
    $("#txtJustificacionCI_Mac").val(dataProblema.justificacionIncumplimentoPlazo);
}

function limpiarDataCI_Mac(){
    $("#lblDniCI_Mac").html("");
    $("#lblNombreCI_Mac").html("");
    $("#lblDireccionCI_Mac").html("");
    $("#lblPendienteCI_Mac").html("");
    $("#lblModoReclamoCI_Mac").html("");
    $("#lblFechaCI_Mac").html("");
    $("#lblPlazoCI_Mac").html("");
    $("#lblNumSuministroCI_Mac").html("");    
    $("#lblDescripcionCI_Mac").html("");
    $("#lblTipoReclamoCI_Mac").html("");
    $("#lblNumIncidenciaCI_Mac").html("");    
    $("#txtObservacionCI_Mac").html("");    
    $("#txtNumOrdSerCI_Mac").html("");    
    $("#txtCausaCI_Mac").html("");    
    $("#txtJustificacionCI_Mac").html("");    
}

function iniciarCI_Mac(){
    $("#txtNumIncidenciaCI_Mac").val("");      
    habilitarCamposCI_Mac(false); 
    limpiarDataCI_Mac();
    setMensaje("#mensajeCI_Mac", "INGRESE NUMERO DE PROBLEMA A CONSULTAR", 1);
    $("#txtNumIncidenciaCI_Mac").focus();    
}
