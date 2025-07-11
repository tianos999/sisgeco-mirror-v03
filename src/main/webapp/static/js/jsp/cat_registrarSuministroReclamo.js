function inicializar_cat_registrarSuministroReclamo(listaTipoDocSolicitante) {
    crearComponentesRSR_Cat();
    asignarEventosRSR_Cat(listaTipoDocSolicitante);
    iniciarRSR_Cat();
}

function crearComponentesRSR_Cat() {
    $("#tabsRSR_Cat").crearTabs();
    //$("#tabsRSR_Cat").tabs({disabled:[0,1]});
    $("#btnBuscarReclamoRSR_Cat").button();    
    $("#registrarSuministroRSR_Cat").button();
    $("#btnImprimirContratoRSR_Cat").button();
    //SOLICITANTEregistrarSuministroReclamo.htm
    $("#btnBuscarClienteSoliRSRT_Cat").button();
    $("#btnNuevoRSR_Cat").button();
    estilizaBoton("#btnNuevoRSR_Cat", BTN.NUEVO);
    estilizaBoton("#btnBuscarClienteSoliRSRT_Cat", BTN.BUSCAR);

    buscaEscogeDocumento({
        input: "#txtNumReclamoRSR_Cat",
        btn: "#btnBuscarReclamoRSR_Cat",
        tipo: TIPO_DOC_BED.RECLAMO
    });

    estilizaBoton("#registrarSuministroRSR_Cat", BTN.GENERAR);
    estilizaBoton("#btnImprimirContratoRSR_Cat", BTN.IMPRIMIR);
    estilizaBoton("#btnBuscarReclamoRSR_Cat", BTN.BUSCAR);  
    
    crearDialogMensajeConfirmacion("#dialog-registrarSuministroReclamoRSR_Cat", null,
        function () {
            $("#dialog-refacturar_importes_NotaReFacRe_fac").dialog("close");
            registrarSuministroRSR_Cat();
        },
        null, "&#191; EST&Aacute; SEGURO DE REGISTRAR NUEVO SUMINISTRO?");
        
    crearDialogMensajeConfirmacion("#dialog-NuevoSolicitudRSR_Cat" , null, 
        function(){
            cargaDinamicoComercial($("#idFlujoRSR_Cat").val(), "accionNuevoRegistroSuministroReclamo", "#divPadreRSR_Cat");
        }, null, "&#191; DESEA RECARGAR PARA INGRESAR NUEVO SUMINISTRO POR RECLAMO ?");
}

function asignarEventosRSR_Cat(listaTipoDocSolicitante) {

    saltoSiguiente("#txtNumReclamoRSR_Cat", "#btnBuscarReclamoRSR_Cat", 'num');

    $("#btnBuscarReclamoRSR_Cat").click(function () {
        var numReclamo = $("#txtNumReclamoRSR_Cat").val();
        if (numReclamo.length == 0) {
            if ($("#rdBuscarNumeroReclamoRSR_Cat").is(":checked")) {
                setMensaje("#mensajeRSR_Cat", "CAMPO FALTANTE: N&Uacute;MERO DE RECLAMO", 3);
            } else if ($("#rdBuscarNumeroSolicitudAplicacionRSR_Cat").is(":checked")) {
                setMensaje("#mensajeRSR_Cat", "CAMPO FALTANTE: N&Uacute;MERO DE SOLICITUD DE APLICACI&Oacute;N", 3);
            } else {
                setMensaje("#mensajeRSR_Cat", "CAMPO FALTANTE: N&Uacute;MERO DE RECURSO DE RECONSIDERACI&Oacute;N", 3);
            }

            $("#txtNumReclamoRSR_Cat").focus();
            return;
        }
        buscarReclamoRSR_Cat();
    });

    $("#registrarSuministroRSR_Cat").click(function () {
        $("#dialog-registrarSuministroReclamoRSR_Cat").dialog("open");
        
    });  
    $("#btnNuevoRSR_Cat").click(function(){
        $("#dialog-NuevoSolicitudRSR_Cat").dialog("open");
    }) ;
    $("#btnImprimirContratoRSR_Cat").click(function () {
        $.download('GenerarRep_Mac_ContratoSuministro.htm','filename=reporte&format=pdf&nro_contrato=' + $("#txtHNumContratoRSR_Cat").val(), "btnImprimirContratoRSR_Cat",
                    "mensajeRSR_Cat", "GENERANDO CONTRATO", "CONTRATO GENERADO SATISFACTORIAMENTE", "OCURRIO UN ERROR EL GENERAR CONTRATO");        
    });
    $("#rdBuscarNumeroReclamoRSR_Cat").click(function () {
        $("#txtNumReclamoRSR_Cat").focus();
        setMensaje("#mensajeRSR_Cat", "INGRESE N&Uacute;MERO DE RECLAMO", 1);
        buscaEscogeDocumento({
            input: "#txtNumReclamoRSR_Cat",
            btn: "#btnBuscarReclamoRSR_Cat",
            tipo: TIPO_DOC_BED.RECLAMO
        });
    });
    $("#rdBuscarNumeroSolicitudAplicacionRSR_Cat").click(function () {
        $("#txtNumReclamoRSR_Cat").focus();
        buscaEscogeDocumento({
            input: "#txtNumReclamoRSR_Cat",
            btn: "#btnBuscarReclamoRSR_Cat",
            tipo: TIPO_DOC_BED.APLICACION
        });
        setMensaje("#mensajeRSR_Cat", "INGRESE N&Uacute;MERO DE SOLICITUD DE APLICACI&Oacute;N", 1);
    });
    $("#rdBuscarNumeroRecursoReconsideracionRSR_Cat").click(function () {
        $("#txtNumReclamoRSR_Cat").focus();
        setMensaje("#mensajeRSR_Cat", "INGRESE N&Uacute;MERO DE RECURSO DE RECONSIDERACI&Oacute;N", 1);
        buscaEscogeDocumento({
            input: "#txtNumReclamoRSR_Cat",
            btn: "#btnBuscarReclamoRSR_Cat",
            tipo: TIPO_DOC_BED.RECONSIDERACION
        });
    });
    //BUSCAR CLIENTE
    buscarClienteRSR_Cat(listaTipoDocSolicitante);
    
}

function iniciarRSR_Cat(){
    $("#registrarSuministroRSR_Cat").button("option", "disabled", true);
    $("#btnImprimirContratoRSR_Cat").button("option", "disabled", true); 
    $("#txtNumReclamoRSR_Cat").focus();
}
function buscarClienteRSR_Cat(listaTipoDocSolicitante){
    var listaTipoDoc = JSON.parse(listaTipoDocSolicitante);        
    var listaTipoDocSoloDNI=[listaTipoDoc[0]];
    cargaDatosCliente(listaTipoDocSoloDNI, "#txtIdTipoDocSoliRSRT_Cat","#txtDescTipoDocSoliRSRT_Cat","#txtDocSoliRSRT_Cat","#btnBuscarClienteSoliRSRT_Cat","#mensajeRSR_Cat",".clDocCliSoliISS_RSRT_Cat",".clDatCliSoliISS_RSRT_Cat",
    function(){$(
                "#txtHClienteEncontradoRSR_Cat").val(false);
                $("#registrarSuministroRSR_Cat").button("option","disabled", true);
    }, //si no enccuentra cliente
    function(cliente,tipoDoc){
        llenarDatosClienteRSRT_Cat(cliente, tipoDoc);
        $("#registrarSuministroRSR_Cat").button("option","disabled", false);
    },        
    function(tipoDoc){
        var estado =tipoDoc===2;
        $("#txtNombresSoliRSRT_Cat").attr("disabled",estado);
        $("#txtApePatSoliRSRT_Cat").attr("disabled",estado);
        $("#txtApeMatSoliRSRT_Cat").attr("disabled",estado);
        $("#txtRazSocialSoliRSRT_Cat").attr("disabled",!estado);
        if(estado){
            $("#txtRazSocialSoliRSRT_Cat").focus();
        }else{
            $("#txtNombresSoliRSRT_Cat").focus();
        }            
        $(".clDatCliSoliISS_RSRT_Cat").attr("disabled", true);
        $("#registrarSuministroRSR_Cat").button("option","disabled", true);
        $("#btnBuscarClienteSoliRSRT_Cat").focus();
        
    },".trPersonaSoliRSRT_Cat",".trInstitucionSoliRSRT_Cat");
}
function llenarDatosClienteRSRT_Cat(cliente, tipoDoc) {
    $("#txtTelCellSoliRSRT_Cat").val(cliente.celularCliente);
    $("#txtTelFijoSoliRSRT_Cat").val(cliente.telefonoCliente);
    if (tipoDoc === "2") {
        $("#txtRazSocialSoliRSRT_Cat").val(cliente.nombreCliente);
        $("#txtRazSocialSoliRSRT_Cat").focus();
    }
    else {
        $("#txtNombresSoliRSRT_Cat").val(cliente.nombreCliente);
        $("#txtApePatSoliRSRT_Cat").val(cliente.apellidoPaterno);
        $("#txtApeMatSoliRSRT_Cat").val(cliente.apellidoMaterno);        
    }
    $("#txtHClienteEncontradoRSR_Cat").val(true);
}
function buscarReclamoRSR_Cat() {
    
    var url = "buscarDocumentoParaRegistrarSuministro.htm";
    var tipoDocumentoReclamo = -1;
    if ($("#rdBuscarNumeroReclamoRSR_Cat").is(":checked")) {
        tipoDocumentoReclamo = 1;
    } else if ($("#rdBuscarNumeroRecursoReconsideracionRSR_Cat").is(":checked")) {
        tipoDocumentoReclamo = 2;
    } else {
        tipoDocumentoReclamo = 3;
    }
    var numDocumentoReclamo = $("#txtNumReclamoRSR_Cat").val();
    var data = {
        numDocumentoReclamo: numDocumentoReclamo,
        tipoDocumentoReclamo: tipoDocumentoReclamo
    };
    ajaxGeneral(url, data, function () {
        adcoui("#btnBuscarReclamoRSR_Cat", false);
        setMensaje("#mensajeRSR_Cat", "BUSCANDO DOCUMENTO...", 1);
        $(".lblRSR_Cat").text("");        
        $("#txtHNumDocumentoRSR_Cat").val("");
        $("#registrarSuministroRSR_Cat").button("option", "disabled", true);
        $("#btnImprimirReciboNotaReFacRe_fac").hide();
        $("#chkClienteImpugnaGNRR_Mac").attr("checked", false);
        $("#chkClienteImpugnaGNRR_Mac").attr("disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            var datosReclamoRegistrarSuministro = JSON.parse(data);
            var datosSuministroRegistrarSuministro = datosReclamoRegistrarSuministro.datosSuministroRegistrarSuministro;
            $("#txtHNumDocumentoRSR_Cat").val(numDocumentoReclamo);
            $("#txtHTipoDocumentoRSR_Cat").val(tipoDocumentoReclamo);            
            $("#txtHNumInscripcionRSR_Cat").val(datosReclamoRegistrarSuministro.numInscripcion);
            asignarDatosCabeceraRSR_Cat(datosReclamoRegistrarSuministro);            
            asignarDatosSuministroRSR_Cat(datosSuministroRegistrarSuministro);            
            
            setMensaje("#mensajeRSR_Cat", mensaje, 2);            
        }, function (mensaje) {
            setMensaje("#mensajeRSR_Cat", mensaje, 3);
        }, function (mensaje) {
            setMensaje("#mensajeRSR_Cat", mensaje, 4);
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeRSR_Cat", errorThrow, 4);
    }, function () {
        adcoui("#btnBuscarReclamoRSR_Cat", true);
    });
}
function asignarDatosCabeceraRSR_Cat(data) {
    $("#lblNumNegociacionRSR_Cat").html(data.numNegociacion);
    $("#lblNumInscripcionRSR_Cat").html(data.numInscripcion);
    $("#lblHoraNegociacionInicialRSR_Cat").html(data.horaIniNegociacion);
    $("#lblNumReclamoRSR_Cat").html(data.numReclamo);
    $("#lblFundamentoReclamoRSR_Cat").html(data.fundamentoReclamo);
    $("#lblFechaReclamoRSR_Cat").html(data.fechaReclamo);
    $("#lblFechaNegociacionRSR_Cat").html(data.fechaNegociacion);
    $("#lblHoraReclamo_Mac").html(data.horaReclamo);
    $("#lblEstadoReclamoRSR_Cat").html(data.descEstadoReclamo);
    $("#lblTipoProblemaRSR_Cat").html(data.idTipoReclamoProblema + " - " + data.descTipoReclamoProblema);
    if (data.idTipoDocumentoT === "1") {
        $("#lblReclamanteRSR_Cat").html(data.idCliente + " - " + data.nombres + " " + data.apPaterno + " " + data.apMaterno);
    } else if (data.idTipoDocumentoT === "2") {
        $("#lblReclamanteRSR_Cat").html(data.idCliente + " - " + data.razonSocial);
    }
}

function asignarDatosSuministroRSR_Cat(datos) {
    console.log("entra" + datos.numInscripcion);
    $("#txtNumInscripcionRSRS_Cat").html(datos.numInscripcion);
    $("#VerMapaRSRS_Cat").html('(<a target="_blank" title="CLICK PARA VISUALIZAR MAPA EN GIS" href="http://162.248.54.232:7777/?nro_suministro='+datos.numInscripcion+'">Mapa</a>)');
    $("#txtCodCatRSRS_Cat").html(datos.codCatastral);
    $("#txtNumContratoRSRS_Cat").html(datos.numContrato);
    $("#txtTipoServicioRSRS_Cat").html(datos.tipoServicio);
    $("#txtEstadoRSRS_Cat").html(datos.servicioActivo);
    $("#txtSituacionRSRS_Cat").html(datos.habilitado);
    $("#txtNombreRSRS_Cat").html(datos.tipoDocumento + " - " + datos.idCliente + " - " + datos.nombre);    
    $("#txtVolPromRSRS_Cat").html(datos.volumenPromedio === -1 ? "SIN VOL.PROM." : Number(datos.volumenPromedio).toFixed(2));
    $("#txtDireccionRSRS_Cat").html(datos.direccion);    
    $("#txtEstadoFacturacionRSRS_Cat").html(datos.estadoFacturacion);
    $("#txtEstadoTomaLecturaRSRS_Cat").html(datos.estadoTomaLectura);
    $("#txtSituConeAguaRSRS_Cat").html(datos.situacionConAgua);
    $("#txtSituConeDesaRSRS_Cat").html(datos.situacionConDesague);
    $("#txtNumMedidorRSRS_Cat").html(datos.numMedidor);
    $("#txtCategoriasRSRS_Cat").html(datos.categorias);
    $("#txtEstadoPredioRSRS_Cat").html(datos.estadoPredio);
    $("#txtTipoSuministroRSRS_Cat").html(datos.tipoSuministro);
    $("#txtCicloRSRS_Cat").html(datos.ciclo);
    /*NO SE MUESTRA
    if (!isNaN(datos.saldoFavor)) {
        $("#txtSaldoFavorCC_Mac").html(Number(datos.saldoFavor).toFixed(2));
    } else {
        $("#txtSaldoFavorCC_Mac").html(datos.saldoFavor);
    } 
    */
}

function registrarSuministroRSR_Cat() {
    //VAMOS A DUPLICAR EL SUMINISTRO
    var data = {
        numInscripcion: $("#txtHNumInscripcionRSR_Cat").val(),
        numDocumentoReclamo: $("#txtHNumDocumentoRSR_Cat").val(),
        tipoDocumentoReclamo: $("#txtHTipoDocumentoRSR_Cat").val(),
        idTipoDocumentoTitular: $("#txtIdTipoDocSoliRSRT_Cat").val(),
        numDocumentoTitular: $("#txtDocSoliRSRT_Cat").val()       
    };
    ajaxGeneral("registrarSuministroReclamo.htm", data,
            function () {
                $("#registrarSuministroRSR_Cat").button("option", "disabled", true);
                $("#btnImprimirContratoRSR_Cat").button("option", "disabled", true);
                $("#btnBuscarReclamoRSR_Cat").button("option", "disabled", true);
                $("#btnNuevoRSR_Cat").button("option", "disabled", true);
                $("#mensajeRSR_Cat").html("<span class='lbinfo'>REGISTRANDO SUMINISTRO...</span>");                
            },
            function (datar) {
                ejecutarSuccessDefault(datar,
                        function (msg, datare) {
                            var datos = JSON.parse(datare);
                            $("#mensajeRSR_Cat").html(msg);
                            $("#btnImprimirContratoRSR_Cat").button("option", "disabled", false);
                            $("#btnBuscarReclamoRSR_Cat").button("option", "disabled", false);
                            $("#txtHNumInscripcionGeneradoRSR_Cat").val(datos.numInscripcion);
                            $("#txtHNumContratoRSR_Cat").val(datos.numContrato);
                            $("#registrarSuministroRSR_Cat").button("option", "disabled", true);
                        }, function (msg) {
                            $("#mensajeRSR_Cat").html(msg);
                            $("#registrarSuministroRSR_Cat").button("option", "disabled", false);
                            $("#btnBuscarReclamoRSR_Cat").button("option", "disabled", false);
                            $("#btnImprimirContratoRSR_Cat").button("option", "disabled", true);
                }, function (msg) {
                    $("#mensajeRSR_Cat").html(msg);
                    $("#registrarSuministroRSR_Cat").button("option", "disabled", false);
                    $("#btnBuscarReclamoRSR_Cat").button("option", "disabled", false);
                    $("#btnImprimirContratoRSR_Cat").button("option", "disabled", true);
                    $("#registrarSuministroRSR_Cat").button("option", "disabled", true);
                });
            },
            function () {
            },
            function () {
                $("#btnNuevoRSR_Cat").button("option", "disabled", false);
            }, true);            
}