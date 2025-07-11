function inicializar_facelec_registrarComprobantePagoInicial(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito){
    $("#btnSiguienteRCPE_FACELEC").button();
    estilizaBoton("#btnSiguienteRCPE_FACELEC", BTN.SIGUIENTE);
    saltoSiguiente("#txtNumSolicitudRCPE_FACELEC", "#btnSiguienteRCPE_FACELEC", "num");
    setMensaje("#msjErrorRCPE_FACELEC", "INGRESE PROVINCIA Y DISTRITO DONDE SER&Aacute; REGISTRADO EL COMPROBANTE", MSG.INFO);
    
    verificarCambiosAC("#txtIdProvinciaRCPE_FACELEC", ["#txtDescProvinciaRCPE_FACELEC","#txtIdDistritoRCPE_FACELEC", "#txtDescDistritoRCPE_FACELEC"]);
    
    cargaDataAutoComp(listaProvinciasGenCarg, "#txtIdProvinciaRCPE_FACELEC", "#txtDescProvinciaRCPE_FACELEC", "#txtIdDistritoRCPE_FACELEC", 
        function(idProvincia){
            obtenerDistritos(idProvincia, 0, "#txtIdDistritoRCPE_FACELEC","#txtDescDistritoRCPE_FACELEC", "#btnSiguienteRCPE_FACELEC", null);
        }, 1, null, null);
    
    buscaEscogeDocumento({
        input:"#txtNumSolicitudRCPE_FACELEC",
        btn:"#btnSiguienteRCPE_FACELEC",
        tipo:TIPO_DOC_BED.SOLICITUD
    });
    
    $("#btnSiguienteRCPE_FACELEC").click(function () {
        if ($("#rdoPorNumSol_RCPE_FACELEC").is(":checked")) {
            var numSol = $("#txtNumSolicitudRCPE_FACELEC").val();
            if (numSol.length == 0) {
                $("#msjErrorRCPE_FACELEC").html(" <span class='lbFracaso'>EL CAMPO NUMERO DE SOLICITUD EST&Aacute; VAC&Iacute;O</span>");
                $("#txtNumSolicitudRCPE_FACELEC").val("");
                $("#txtNumSolicitudRCPE_FACELEC").focus();
                return;
            }
            if (!isNumeric(numSol)) {
                $("#msjErrorRCPE_FACELEC").html(" <span class='lbFracaso'>EL CAMPO NUMERO DE SOLICITUD DEBE SER UN NUMERO</span>");
                $("#txtNumSolicitudRCPE_FACELEC").val("");
                $("#txtNumSolicitudRCPE_FACELEC").focus();
                return;
            }
            var exito = false;

            ajaxGeneral("obtenerServiciosFacturaFromSolicitud.htm",
                    {
                        numSolicitud: numSol
                    },
                    function () {
                        $("#msjErrorRCPE_FACELEC").html("<span class='lbinfo'>BUSCANDO DATOS DESDE NUMERO DE SOLICITUD...</span>");
                        $("#btnSiguienteRCPE_FACELEC").button("option", "disabled", true);
                    },
                    function (datar) {
                        ejecutarSuccessDefault(datar,
                                function (mensaje, datare) {
                                    var data = JSON.parse(datare);
                                    console.log(data);
                                    if (data !== null) {
                                        exito = true;
                                        $("#msjErrorRCPE_FACELEC").html(mensaje + "<span class='lbinfo2'>, UD. SERA REDIRIGIDO PARA REGISTRAR EL COMPROBANTE ELECTRONICO </span>");
                                        setTimeout(function () {
                                            var datos = new Object();
                                            datos.numSolicitud = data.numSolicitud;
                                            datos.idTipoDocumentoSol = data.idTipoDocumentoSol;
                                            datos.numDocumentoSol = data.numDocumentoSol;
                                            datos.id_provincia = data.idProvincia;
                                            datos.id_distrito = data.idDistrito;
                                            datos.provincia = data.descProvincia;
                                            datos.distrito = data.descDistrito;
                                            datos.suministro = (data.suministro == undefined ? "" : data.suministro);
                                            datos.servicios = JSON.stringify(data.toServiciosSolicitados);
                                            cargaDinamicoComercial($("#txtHFlujoRCPE_FACELEC").val(), "accionRegistrarComprobantePagoElectDesdeSolicitud", $("#registrarComprobantePagoPadre"), datos);
                                        }, T_SMALL);
                                    } else {
                                        exito = false;
                                        $("#msjErrorRCPE_FACELEC").html("<span class='lbFracaso'>EL NUMERO DE SOLICITUD YA TIENE GENERADO UN COMPROBANTE ELECTRONICO</span>");
                                    }
                                },
                                function (mensaje) {
                                    $("#msjErrorRCPE_FACELEC").html(mensaje);
                                },
                                function (mensaje) {
                                    $("#msjErrorRCPE_FACELEC").html(mensaje);
                                }
                        );
                    },
                    function (a, b, errorThrow) {
                        $("#msjErrorRCPE_FACELEC").html(errorThrow);
                    },
                    function () {
                        $("#txtNumSolicitudRCPE_FACELEC").focus();
                        $("#btnSiguienteRCPE_FACELEC").button("option", "disabled", exito);
                    }
            );
        } else {
            var prueba = [{
                    id: "#txtIdProvinciaRCPE_FACELEC",
                    descripcion: "PROVINCIA"
                }, {
                    id: "#txtIdDistritoRCPE_FACELEC",
                    descripcion: "DISTRITO"
                }];
            var mensaje = evaluarCamposVacios(prueba);
            if ($.trim(mensaje).length != 0) {
                setMensaje("#msjErrorRCPE_FACELEC", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
            } else {
                var data = new Object();
                data.id_provincia = $("#txtIdProvinciaRCPE_FACELEC").val();
                data.id_distrito = $("#txtIdDistritoRCPE_FACELEC").val();
                data.provincia = $("#txtDescProvinciaRCPE_FACELEC").val();
                data.distrito = $("#txtDescDistritoRCPE_FACELEC").val();
                cargaDinamicoComercial($("#txtHFlujoRCPE_FACELEC").val(), "accionRegistrarComprobantePagoElect", $("#registrarComprobantePagoPadre"), data);
            }
        }
    });

    $("#rdoPorNumSol_RCPE_FACELEC").click(function () {
        $("#msjErrorRCPE_FACELEC").html("<span class='lbinfo'>INGRESE NUMERO DE SOLICITUD</span>");
        $("#divPorPD_RCPE_FACELEC").hide(100, function () {
            $("#divPorNumSol_RCPE_FACELEC").fadeIn(100);
            $("#txtNumSolicitudRCPE_FACELEC").focus();
        });
    });
    
    $("#rdoPorPD_RCPE_FACELEC").click(function () {
        $("#msjErrorRCPE_FACELEC").html("<span class='lbinfo'>INGRESE PROVINCIA Y DISTRITO</span>");
        $("#divPorNumSol_RCPE_FACELEC").hide(100, function () {
            $("#divPorPD_RCPE_FACELEC").fadeIn(100);
            $("#txtIdProvinciaRCPE_FACELEC").focus();
        });
    }); 
    
}

function after_ready_facelec_registrarComprobantePagoInicial(){
    $("#txtIdProvinciaRCPE_FACELEC").focus();
    $("#divPorNumSol_RCPE_FACELEC").hide();
}
