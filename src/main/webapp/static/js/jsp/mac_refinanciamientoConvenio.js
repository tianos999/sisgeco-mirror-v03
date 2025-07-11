var tablaRCS_Mac = "#listRCS_Mac";
var tablaServiciosRCS_Mac = "#listServiciosRCS_Mac";
var tablaListaConvenioRCS_Mac = "#listaConvenioRCS_Mac";
var facturacionServiciosDone_RCS_Mac;
var V_TAM_CONV_BD_RCS_Mac;
var V_TAM_CONV_CONSIDERAR_RCS_Mac;
var continuarRefRCS_Mac;
var ultimoSuministroFacturado_RCS_Mac;
function inicializar_mac_refinanciamientoConvenio(listas, TAM, numInscripcion, tipoSolicitante) {
    crearComponentesRCS_Mac(listas);
    asignarEventosRCS_Mac();
    iniciarRCS_Mac(TAM);
    refrescarRCS_Mac(numInscripcion, tipoSolicitante);
}

function crearComponentesRCS_Mac(listas) {
    $("#btnConsultarRCS_Mac").button();
    $("#btnObtenerImportesRCS_Mac").button();
    $("#btnRegistrarRCS_Mac").button();
    $("#btnDescargarRCS_Mac").button();
    $("#btnImprimirNotaRCS_Mac").button();
    $("#btnFacturarServiciosRCS_Mac").button();

    estilizaBoton("#btnConsultarRCS_Mac", BTN.BUSCAR);
    estilizaBoton("#btnRegistrarRCS_Mac", BTN.GUARDAR);
    estilizaBoton("#btnObtenerImportesRCS_Mac", BTN.GENERAR);
    estilizaBoton("#btnDescargarRCS_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnImprimirNotaRCS_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnFacturarServiciosRCS_Mac", BTN.GENERAR);
    saltoSiguiente("#txtNombresSoliRCS_Mac", "#txtApePatSoliRCS_Mac");
    saltoSiguiente("#txtApePatSoliRCS_Mac", "#txtApeMatSoliRCS_Mac");
    saltoSiguiente("#txtApeMatSoliRCS_Mac", "#txtTelCellSoliRCS_Mac");
    saltoSiguiente("#txtTelCellSoliRCS_Mac", "#txtTelFijoSoliRCS_Mac");
    saltoSiguiente("#txtTelFijoSoliRCS_Mac", "#txtIdTipoFiliacionSoliRCS_Mac");
    saltoSiguiente("#txtRazSocialSoliRCS_Mac", "#txtTelCellSoliRCS_Mac");
    saltoSiguiente("#txtOtroTipoFiliacionSoliRCS_Mac", "#txtMotivoRCS_Mac");
    saltoSiguiente("#txtMotivoRCS_Mac", "#txtCantCuotasRCS_Mac");
    cargaDataAutoComp(listas.tipoSolicitante, "#txtIdTipoSolicitanteRCS_Mac", "#txtDescTipoSolicitanteRCS_Mac", "#btnConsultarRCS_Mac", null, 1, '8011', null);
    cargaDataAutoComp(listas.tipoFiliacion, "#txtIdTipoFiliacionSoliRCS_Mac", "#txtDescTipoFiliacionSoliRCS_Mac", "#txtMotivoRCS_Mac", function(idTipoFili) {
        if (idTipoFili === TIPO_FILIACION.OTROS) {
            $(".tdEspecifique_RCS_Mac").show();
            $("#txtOtroTipoFiliacionSoliRCS_Mac").focus();
            saltoSiguiente("#txtIdTipoFiliacionSoliRCS_Mac", "#txtOtroTipoFiliacionSoliRCS_Mac");
            $("#txtOtroTipoFiliacionSoliRCS_Mac").attr("disabled", false);
        } else {
            $(".tdEspecifique_RCS_Mac").hide();
            saltoSiguiente("#txtIdTipoFiliacionSoliRCS_Mac", "#txtMotivoRCS_Mac");
            $("#txtOtroTipoFiliacionSoliRCS_Mac").attr("disabled", true);
        }
    }, 1, '8024', null);    
    $('#tabsGeneConveRCS_Mac').crearTabs({
        selects: [{
            index: 1,
            input: "#txtIdCategoriaRCS_Mac"
        }]
    });
    $('#tabsGeneConveRCS_Mac').tabs({
        disabled: [1, 2]
    });
    crearDialogosRCS_Mac();
    crearTablaServiciosRCS_Mac();
    crearTablaConveniosRCS_Mac();
    crearTablaRCS_Mac();
}

function crearDialogosRCS_Mac() {
    crearDialogMensajeConfirmacion("#dialog-registrarConvenioRCS_Mac", null, function() {
        registrarConvenioRCS_Mac();
        $("#dialog-registrarConvenioRCS_Mac").dialog("close");
    }, null, "&#191; SEGURO QUE DESEA REGISTRAR EL CONVENIO?");
    crearDialogMensajeConfirmacion("#dialog-facturarServiciosRCS_Mac", null, function() {
        facturarCorteReaperturaParaConvenioRCS_Mac();
        $("#dialog-facturarServiciosRCS_Mac").dialog("close");
    }, null, "&#191; SEGURO QUE DESEA FACTURAR LOS SERVICIOS SELECCIONADOS?");
    crearDialogMensajeConfirmacion("#dialog-alertaDiferenciaRCS_Mac", function () {
        adButtonDialog({
            dialog: "#dialog-alertaDiferenciaRCS_Mac",
            buttonText: "CONTINUAR",
            habilitado: true
        });
    }, continuarRefinanciamientoRCS_Mac, continuarRefinanciamientoRCS_Mac, null, 550, 350, "CONTINUAR", "CERRAR", true, "ALERTA POR DIFERENCIA");
}

function obtenerDataAEnviarRCS_Mac() {
    var tipoDoc = $("#txtIdTipoDocSoliRCS_Mac").val();
    var dataToJSON = {
        idTipoConvenio: $("#txtHIdTipoConvenioRCS_Mac").val(),
        idTipoSolicitanteConvenio: $("#txtHIdTipoSolicitanteRCS_Mac").val(),
        idsRec: JSON.stringify(getSelRecRCS_Mac()),
        listaConvenios: JSON.stringify(getConveniosRCS_Mac()),
        numInscripcion: $("#txtHNumInscripcionRCS_Mac").html(),
        objConvenioCuota: JSON.stringify({
            cuotaInicial: $("#lblMontoInicialRCS_Mac").html(),
            montoPlazo: $("#lblSaldoRCS_Mac").html(),
            cuotaMensual: $("#lblMontoCuotaRCS_Mac").html(),
            cantidadCuotas: $("#lblNumCuotasRCS_Mac").html(),
            tasaInteresContrato: V_TAM_CONV_CONSIDERAR_RCS_Mac
        }),
        objSolicitante: JSON.stringify({
            idCliente: $("#txtDocSoliRCS_Mac").val(),
            idTipoDocumentoT: $("#txtIdTipoDocSoliRCS_Mac").val(),
            apellidoPaterno: esn($("#txtApePatSoliRCS_Mac").val()),
            apellidoMaterno: esn($("#txtApeMatSoliRCS_Mac").val()),
            nombreCliente: tipoDoc === TIPO_DOCUMENTO.RUC ? esn($("#txtRazSocialSoliRCS_Mac").val()) : esn($("#txtNombresSoliRCS_Mac").val()),
            emailCliente: null,
            telefonoCliente: esn($("#txtTelCellSoliRCS_Mac").val()),
            celularCliente: esn($("#txtTelFijoSoliRCS_Mac").val()),
            idTipoFiliacion: esn($("#txtIdTipoFiliacionSoliRCS_Mac").val()),
            especifiqueOther: esn($("#txtOtroTipoFiliacionSoliRCS_Mac").val()),
            motivo: esn($("#txtMotivoRCS_Mac").val()),
            flagCateDomI: $("#chk_cate_dom1RCS_Mac").is(":checked"),
            flagCateDomII: $("#chk_cate_dom2RCS_Mac").is(":checked"),
            flagCateCome: $("#chk_cate_comerRCS_Mac").is(":checked"),
            flagCateEsta: $("#chk_cate_estaRCS_Mac").is(":checked"),
            flagCateIndr: $("#chk_cate_induRCS_Mac").is(":checked"),
            flagCateSoci: $("#chk_cate_sociRCS_Mac").is(":checked")
        })
    };
    return dataToJSON;
}

function getSelRecRCS_Mac() {
    var data = $(tablaRCS_Mac).getGridParam('data');
    var idsRecFac = [];
    var idsRecNota = [];
    var idsRecCol = [];
    var idsRecNotaCobranza = [];
    for (var i in data) {
        if (data[i].reciboPreferencia.toString() === TIPO_DOCUMENTO_PAGO.RECIBO_FACTURACION) {
            idsRecFac.push(data[i].id);
        }
        if (data[i].reciboPreferencia.toString() === TIPO_DOCUMENTO_PAGO.NOTA) {
            idsRecNota.push(data[i].id);
        }
        if (data[i].reciboPreferencia.toString() === TIPO_DOCUMENTO_PAGO.RECIBO_COLATERAL) {
            idsRecCol.push(data[i].id);
        }
        if (data[i].reciboPreferencia.toString() === TIPO_DOCUMENTO_PAGO.NOTA_COBRANZA) {
            idsRecNotaCobranza.push(data[i].id);
        }
    }
    return {
        idsRecFac: idsRecFac,
        idsRecNota: idsRecNota,
        idsRecCol: idsRecCol,
        idsRecNotaCobranza: idsRecNotaCobranza
    };
}

function getConveniosRCS_Mac() {
    var data = $(tablaListaConvenioRCS_Mac).getGridParam('data');
    var listConvenios = [];
    for (var i in data){
        listConvenios.push(data[i].numConvenio);
    }
    return listConvenios;
}

function registrarConvenioRCS_Mac() {
    var dataPost = obtenerDataAEnviarRCS_Mac();
    ajaxGeneral("registrarConvenio.htm", dataPost, function() {
        setMensaje("#mensajeRCS_Mac", "REGISTRANDO CONVENIO. ESPERE POR FAVOR ...", 1);
        adcoui("#btnRegistrarRCS_Mac", false);
    }, function(datar) {
        ejecutarSuccessDefault(datar, function(mensaje, data) {
            setMensaje("#mensajeRCS_Mac", mensaje, 2);
            var split = data.split(",");
            $("#txtHNumConvenioRCS_Mac").html(split[0]);
            $("#txtHHNumConvenioRCS_Mac").val(split[0]);
            $("#txtHHNumCorrNotaRCS_Mac").val(split[1]);
            adcoui("#btnDescargarRCS_Mac", true);
            adcoui("#btnImprimirNotaRCS_Mac", true);
        }, function(mensaje) {
            setMensaje("#mensajeRCS_Mac", mensaje, 3);
            adcoui("#btnRegistrarRCS_Mac", true);
        }, function(mensaje) {
            setMensaje("#mensajeRCS_Mac", mensaje, 3);
            adcoui("#btnRegistrarRCS_Mac", true);
        });
    }, function(a, b, error) {
        setMensaje("#mensajeRCS_Mac", error, 4);
        adcoui("#btnRegistrarRCS_Mac", true);
    }, function() {
        });
}

function asignarEventosRCS_Mac() {
    saltoSiguiente("#txtNumInscripcionRCS_Mac", "#txtIdTipoSolicitanteRCS_Mac", 'num');
    saltoSiguiente("#txtIdTipoSolicitanteRCS_Mac", "#btnObtenerImportesRCS_Mac", 'num');
    saltoSiguiente("#txtCantCuotasRCS_Mac", "#btnObtenerImportesRCS_Mac", 'num');
    saltoSiguiente("#txtMontoInicialRCS_Mac", "#txtNumCuotasRCS_Mac", 'num', 2, evaluarCambioCuotaInicial_RCS_Mac);
    saltoSiguiente("#txtNumCuotasRCS_Mac", "#txtNumCuotasRCS_Mac", 'num', 0, evaluarCambioNumeroCuotas_RCS_Mac);
    saltoSiguiente("#txtCuotaFijaRCS_Mac", null, 'num', 2, evaluarCambioCuotaFija_RCS_Mac);
    buscaEscogeSuministro({
        input: "#txtNumInscripcionRCS_Mac",
        next: "#txtIdTipoSolicitanteRCS_Mac"
    });

    //registrar
    $("#btnRegistrarRCS_Mac").click(function() {        
        verificarDatosRCS_Mac();
    });
    //consultar
    $("#btnConsultarRCS_Mac").click(function() {
        consultarConvenioRCS_Mac();
    });

    $("#btnObtenerImportesRCS_Mac").click(function() {
        var idCat = $("#txtDescCategoriaRCS_Mac").val();
        if (idCat.length > 0) {
            setMensaje("#mensajeParametrosRCS_Mac", "", MSG.INFO);
            generarInicialRCS_Mac();
        } else {
            setMensaje("#mensajeRCS_Mac", "SELECCIONE UNA CATEGORIA DEL SUMINISTRO", MSG.FRACASO);
            limpiarDatosParametrosRCS_Mac();
            habilitarParametrosRCS_Mac(false);
            $("#txtIdCategoriaRCS_Mac").focus();
            gotoHead();
        }
    });

    //descargar
    $("#btnDescargarRCS_Mac").click(function() {
        var numConvenio = $("#txtHHNumConvenioRCS_Mac").val();
        $.download('GenerarRepMacConvenio.htm', 'filename=reporte&format=pdf&idCorrConvenio=' + numConvenio + '&idTipoConvenio=' + TIPO_CONVENIO.POR_DEUDA, "btnDescargarRCS_Mac", "mensajeRCS_Mac", "GENERANDO REPORTE CONVENIO",
            "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
    });

    $("#btnImprimirNotaRCS_Mac").click(function() {
        var idCorrNota = $("#txtHHNumCorrNotaRCS_Mac").val();
        $.download('GenerarRep_Fact_Nota.htm', 'filename=reporte&format=pdf&id_corr_nota=' + idCorrNota, "btnImprimirNotaRCS_Mac", "mensajeRCS_Mac", "GENERANDO NOTA PARA CUOTA INICIAL",
            "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
    });
    
    $("#btnFacturarServiciosRCS_Mac").click(function() { 
        if(existenServiciosSelAFacturarRCS_Mac()){
            $("#dialog-facturarServiciosRCS_Mac").dialog("open");
        }else{
            setMensaje("#mensajeRCS_Mac", "NO HAY SERVICIOS SELECCIONADOS PARA FACTURAR. REVISE POR FAVOR", MSG.FRACASO);
        }        
    });
}

function verificarDatosRCS_Mac() {
    setMensaje("#mensajeRCS_Mac", "", MSG.INFO, true);
    var campos = [];
    campos = [
    {
        id: "#txtIdTipoDocSoliRCS_Mac",
        descripcion: "TIPO_DOCUMENTO"
    },
    {
        id: "#txtDocSoliRCS_Mac",
        descripcion: "DOCUMENTO"
    }
    ];
    var salida = evaluarCamposVacios(campos);
    if ($.trim(salida).length !== 0) {
        setMensaje("#mensajeRCS_Mac", "CAMPOS FALTANTES EN SOLICITANTE: " + salida, MSG.FRACASO);
        return;
    }
    var tipoDoc = $("#txtIdTipoDocSoliRCS_Mac").val();
    if (tipoDoc === TIPO_DOCUMENTO.RUC) {
        campos = [
        {
            id: "#txtRazSocialSoliRCS_Mac",
            descripcion: "RAZON SOCIAL"
        }
        ];
    } else {
        campos = [
        {
            id: "#txtNombresSoliRCS_Mac",
            descripcion: "NOMBRES"
        },
        {
            id: "#txtApePatSoliRCS_Mac",
            descripcion: "APELLIDO_PATERNO"
        },
        {
            id: "#txtApeMatSoliRCS_Mac",
            descripcion: "APELLIDO_MATERNO"
        }
        ];
    }
    var idTipoSolicitanteConvenio = $("#txtIdTipoSolicitanteRCS_Mac").val();
    if (idTipoSolicitanteConvenio === TIPO_SOLICITANTE_CONVENIO.OTRO) {
        campos.push({
            id: "#txtIdTipoFiliacionSoliRCS_Mac",
            descripcion: "FILIACI&Oacute;N_SOLICITANTE"
        },
        {
            id: "#txtMotivoRCS_Mac",
            descripcion: "MOTIVO"
        });
        var idTipoFiliacion = $("#txtIdTipoFiliacionSoliRCS_Mac").val();
        if (idTipoFiliacion === TIPO_FILIACION.OTROS) {
            campos.push({
                id: "#txtOtroTipoFiliacionSoliRCS_Mac",
                descripcion: "ESPECIFIQUE_OTRO_TIPO_FILIACI&Oacute;N"
            });
        }
    }
    salida = evaluarCamposVacios(campos);
    if ($.trim(salida).length !== 0) {
        setMensaje("#mensajeRCS_Mac", "CAMPOS FALTANTES EN SOLICITANTE: " + salida, MSG.FRACASO);
        return;
    }
    var valeInicial = isNumeric($("#lblSaldoRCS_Mac").html());
    if (valeInicial === false) {
        setMensaje("#mensajeRCS_Mac", "DEBE CALCULAR IMPORTES", 3);
        return;
    }

    var flagAutorizaCuotaInicial = $("#txtHHFlagAutorizaCuotaInicialRCS_Mac").val() === "true";
    var flagAutorizaNumeroCuotas = $("#txtHHFlagAutorizaNumeroCuotasRCS_Mac").val() === "true";
    var montoInicialMinimo = Number($("#lblMinInicialRCS_Mac").html());
    var montoInicial = Number($("#txtMontoInicialRCS_Mac").val());
    var cantidadMaxCuotas = Number($("#lblMaxCuotasRCS_Mac").html());
    var cantidadCuotas = Number($("#lblNumCuotasRCS_Mac").html());
    var msje = "", campoFoco = "";
    if (!flagAutorizaCuotaInicial) {
        if (montoInicial < montoInicialMinimo) {
            msje = "CUOTA INICIAL " + $("#txtMontoInicialRCS_Mac").val();
            campoFoco = "#txtMontoInicialRCS_Mac";
        }
    }
    if (!flagAutorizaNumeroCuotas) {
        if (cantidadMaxCuotas < cantidadCuotas) {
            msje += msje === "" ? "N\xDAMERO DE CUOTAS " + cantidadCuotas : " Y N\xDAMERO DE CUOTAS " + cantidadCuotas;
            campoFoco = campoFoco === "" ? "#txtNumCuotasRCS_Mac" : campoFoco;
        }
    }
    if ($.trim(msje).length > 0) {
        setMensaje("#mensajeRCS_Mac", "NO EST\xC1 AUTORIZADO PARA GENERAR CONVENIO CON " + msje, MSG.FRACASO);
        $(campoFoco).focus();
        return;
    }

    if(existenServiciosSelAFacturarRCS_Mac()){
        if(facturacionServiciosDone_RCS_Mac===false){
            $("#tabsGeneConveRCS_Mac").tabs({
                selected :1
            });
            setMensaje("#mensajeRCS_Mac", "FACTURE PRIMERO LOS SERVICIOS", MSG.FRACASO);
            return;
        }        
    }   
    $("#dialog-registrarConvenioRCS_Mac").dialog("open");
}

function generarInicialRCS_Mac() {
    $("#btnObtenerImportesRCS_Mac").blur();
    obtenerParametrosRCS_Mac();
}

function obtenerParametrosRCS_Mac() {
    var dataPost = {
        id_categoria: $("#txtIdCategoriaRCS_Mac").val(),
        nro_recbos: $("#lblCantRecibosRCS_Mac").html(),
        flag_permite_un_recibo: $("#txtHHFlagPermiteUnReciboRCS_Mac").val() === "true",
        total_deuda: $("#lblMontoAConvenirTRCS_Mac").html()
    };
    var exito = false;
    ajaxGeneral("buscarDetalleCartera.htm", dataPost, function() {
        setMensaje("#mensajeRCS_Mac", "CALCULANDO IMPORTES...", MSG.INFO);
        adcoui("#btnObtenerImportesRCS_Mac", false);
    }, function(datar) {
        ejecutarSuccessDefault(datar, function(mensaje, data) {
            var miDatare = JSON.parse(data);
            exito = true;
            setMensaje("#mensajeRCS_Mac", mensaje, MSG.INFO2);
            asignarParametrosRCS_Mac(miDatare);
            adcoui("#btnRegistrarRCS_Mac", true);
        }, function(mensaje) {
            setMensaje("#mensajeRCS_Mac", mensaje, MSG.FRACASO);
        }, function(mensaje) {
            setMensaje("#mensajeRCS_Mac", mensaje, MSG.FRACASO);
        });
    }, function(a, b, error) {
        setMensaje("#mensajeRCS_Mac", error, MSG.EXCEPTION);
    }, function() {
        adcoui("#btnObtenerImportesRCS_Mac", true);
        habilitarParametrosRCS_Mac(exito);
        if (exito) {
            $("#txtMontoInicialRCS_Mac").focus();
        }
    });
}

function evaluarCambioCuotaInicial_RCS_Mac() {
    setMensaje("#mensajeParametrosRCS_Mac", "", 1);
    var flagAutorizaCuotaInicial = $("#txtHHFlagAutorizaCuotaInicialRCS_Mac").val() === "true";
    var montoInicialMinimo = $("#lblMinInicialRCS_Mac").html();
    var totalRecibos = $("#lblMontoAConvenirTRCS_Mac").html();
    var montoInicial = Number($("#txtMontoInicialRCS_Mac").val());
    if (montoInicialMinimo.length === 0) {
        setMensaje("#mensajeParametrosRCS_Mac", "DEBE INGRESAR EL MONTO INICIAL", MSG.FRACASO, true);
        limpiarDatosGeneradosRCS_Mac();
        return;
    }
    montoInicialMinimo = Number(montoInicialMinimo);
    totalRecibos = Number(totalRecibos);

    if (flagAutorizaCuotaInicial) {
        if (montoInicial <= 0) {
            setMensaje("#mensajeParametrosRCS_Mac", "MONTO INICIAL DEBE SER MAYOR QUE CERO", MSG.FRACASO, true);
            return;
        }
    } else {
        if (montoInicialMinimo - montoInicial > 0) {
            setMensaje("#mensajeParametrosRCS_Mac", "RESPETAR EL MONTO MINIMO DE INICIAL", MSG.FRACASO, true);
        }
    }

    if ((totalRecibos - montoInicial) < 0) {
        setMensaje("#mensajeParametrosRCS_Mac", "EL MONTO INICIAL DEBE SER MENOR A " + totalRecibos.toFixed(2), MSG.FRACASO, true);
        limpiarDatosGeneradosRCS_Mac();
        return;
    }
    $("#txtMontoInicialRCS_Mac").val(montoInicial.toFixed(2));
    calcularEvaluarMontosRCS_Mac(false);
}

function evaluarCambioNumeroCuotas_RCS_Mac() {
    setMensaje("#mensajeParametrosRCS_Mac", "", MSG.INFO);
    var flagAutorizaNumeroCuotas = $("#txtHHFlagAutorizaNumeroCuotasRCS_Mac").val() === "true";
    var cantidadMaxCuotas = $("#lblMaxCuotasRCS_Mac").html();
    if (cantidadMaxCuotas.length === 0) {
        setMensaje("#mensajeParametrosRCS_Mac", "DEBE INGRESAR LA CANTIDAD DE CUOTAS", MSG.FRACASO, true);
        limpiarDatosGeneradosRCS_Mac();
        return;
    }

    var cantidadCuotas = Number($("#txtNumCuotasRCS_Mac").val());

    if (flagAutorizaNumeroCuotas) {
        if (cantidadCuotas <= 0) {
            setMensaje("#mensajeParametrosRCS_Mac", "CANTIDAD DE CUOTAS DEBE SER MAYOR QUE CERO", MSG.FRACASO, true);
            return;
        }
    } else {
        if ((cantidadMaxCuotas - cantidadCuotas) < 0) {
            setMensaje("#mensajeParametrosRCS_Mac", "RESPETAR LA CANTIDAD DE CUOTAS", MSG.FRACASO, true);
        } else {
            if (cantidadCuotas <= 0) {
                setMensaje("#mensajeParametrosRCS_Mac", "CANTIDAD DE CUOTAS DEBE SER MAYOR QUE CERO", MSG.FRACASO, true);
                $("#txtNumCuotasRCS_Mac").val("");
                return;
            }
        }
    }
    calcularEvaluarMontosRCS_Mac(false);
}
function evaluarCambioCuotaFija_RCS_Mac() {
    var flagAutorizaCuotaInicial = $("#txtHHFlagAutorizaCuotaInicialRCS_Mac").val() === "true" ? true : false;
    var montoInicialMinimo = $("#lblMinInicialRCS_Mac").html();
    var totalRecibos = $("#lblMontoAConvenirTRCS_Mac").html();
    var montoInicial = Number($("#txtMontoInicialRCS_Mac").val());
    if (montoInicialMinimo.length === 0) {
        setMensaje("#mensajeParametrosRCS_Mac", "DEBE INGRESAR EL MONTO INICIAL", MSG.FRACASO, true);
        limpiarDatosGeneradosRCS_Mac();
        return;
    }
    montoInicialMinimo = Number(montoInicialMinimo);
    totalRecibos = Number(totalRecibos);

    if (flagAutorizaCuotaInicial) {
        if (montoInicial <= 0) {
            setMensaje("#mensajeParametrosRCS_Mac", "MONTO INICIAL DEBE SER MAYOR QUE CERO", MSG.FRACASO, true);
            return;
        }
    } else {
        if (montoInicialMinimo - montoInicial > 0) {
            setMensaje("#mensajeParametrosRCS_Mac", "RESPETAR EL MONTO MINIMO DE INICIAL", MSG.FRACASO, true);
        }
    }

    if ((totalRecibos - montoInicial) < 0) {
        setMensaje("#mensajeParametrosRCS_Mac", "EL MONTO INICIAL DEBE SER MENOR A " + totalRecibos.toFixed(2), MSG.FRACASO, true);
        limpiarDatosGeneradosRCS_Mac();
        return;
    }
    var sinValor = 0.00;
    if (!isNaN($("#txtCuotaFijaRCS_Mac").val()) && $("#txtCuotaFijaRCS_Mac").val() > sinValor) {
        var cuotaFija = Number($("#txtCuotaFijaRCS_Mac").val());
        $("#txtCuotaFijaRCS_Mac").val(cuotaFija.toFixed(2));
        calcularEvaluarMontosRCS_Mac(true);
    }

}
function calcularEvaluarMontosRCS_Mac(flag) {
    var montoAConvenir = Number($("#lblMontoAConvenirTRCS_Mac").html());
    var cuotaInicial = Number($("#txtMontoInicialRCS_Mac").val());
    var saldo = Number(montoAConvenir - cuotaInicial);
    if (flag) { //CALCULA NUMERO DE CUOTAS A PARTIR DE  CUOTA FIJA
        var cuotaFija = Number($("#txtCuotaFijaRCS_Mac").val());
        var numCuotasCalcular = redondea(calcularNumCuotasConvenio_SISGECO(saldo, Number(cuotaFija), Number(V_TAM_CONV_CONSIDERAR_RCS_Mac)), 2);

        $("#lblMontoInicialRCS_Mac").html(cuotaInicial.toFixed(2));
        $("#lblSaldoRCS_Mac").html(saldo.toFixed(2));
        $("#lblNumCuotasRCS_Mac").html(numCuotasCalcular);
        $("#lblMontoCuotaRCS_Mac").html(cuotaFija.toFixed(2));
    } else {// CALCULA CUOTA FIJA
        var numCuotas = Number($("#txtNumCuotasRCS_Mac").val());
        var montoCuotas = Number(redondea(calcularCuotaFijaConvenio_SISGECO(saldo, Number(numCuotas), Number(V_TAM_CONV_CONSIDERAR_RCS_Mac)), 2));//Number(saldo/numCuotas);

        $("#lblMontoInicialRCS_Mac").html(cuotaInicial.toFixed(2));
        $("#lblSaldoRCS_Mac").html(saldo.toFixed(2));
        $("#lblNumCuotasRCS_Mac").html(numCuotas);
        $("#lblMontoCuotaRCS_Mac").html(montoCuotas.toFixed(2));
    }
}

function limpiarDatosGeneradosRCS_Mac() {
    $("#lblSaldoRCS_Mac").html("POR GENERAR");
    $("#lblMontoInicialRCS_Mac").html("POR GENERAR");
    $("#lblNumCuotasRCS_Mac").html("POR GENERAR");
    $("#lblMontoCuotaRCS_Mac").html("POR GENERAR");
}

function limpiarDatosParametrosRCS_Mac() {
    setMensaje("#mensajeParametrosRCS_Mac", "", 1);
    $("#lblTasaRCS_Mac").html("POR GENERAR");
    $("#lblMinInicialRCS_Mac").html("POR GENERAR");
    $("#lblMaxCuotasRCS_Mac").html("POR GENERAR");
    $("#txtMontoInicialRCS_Mac").val("0.00");
    $("#txtNumCuotasRCS_Mac").val("0");
    limpiarDatosGeneradosRCS_Mac();
}
function limpiarDatosIntereMorarotioRCS_Mac() {
    $("#lblMoraCalculadaRCS_Mac").html("");
    $("#lblMoraIncluidaRCS_Mac").html("");
}

function habilitarParametrosRCS_Mac(habilitado) {
    adco("#txtMontoInicialRCS_Mac", habilitado);
    adco("#txtNumCuotasRCS_Mac", habilitado);
    adco("#txtCuotaFijaRCS_Mac", habilitado);
    adco("#txtIdCategoriaRCS_Mac", habilitado);
    adcoui("#btnObtenerImportesRCS_Mac", habilitado);
}

function asignarParametrosRCS_Mac(datare) {
    var montoAConvenir = Number($("#lblMontoAConvenirTRCS_Mac").html());
    var tasa = Number(V_TAM_CONV_CONSIDERAR_RCS_Mac*100).toFixed(2);
    var porcentajeCuotaInicialMinima = datare.porcentajeCuotaInicialMinima;
    var numeroCuotasMaximo = datare.numeroCuotasMaximo;
    var minInicial = Number(porcentajeCuotaInicialMinima * montoAConvenir).toFixed(2);
    var montoCuotaInicialMinima = Number(datare.montoCuotaInicialMinima).toFixed(2);    
    $("#lblTasaRCS_Mac").html(tasa+"%");
    $("#lblMinInicialRCS_Mac").html(minInicial);
    $("#lblMaxCuotasRCS_Mac").html(numeroCuotasMaximo);
    $("#txtMontoInicialRCS_Mac").val(minInicial);
    $("#txtNumCuotasRCS_Mac").val(numeroCuotasMaximo);
    //calcularEvaluarMontosRCS_Mac(false);
}

function consultarConvenioRCS_Mac() {
    if ($.trim($("#btnConsultarRCS_Mac").attr("value")) === "NUEVO") {
        $(".claseCajasConsultaRCS_Mac").attr("disabled", false);
        //$(".claseCajasConsultaRCS_Mac").val("");
        adcoui("#btnRegistrarRCS_Mac", false);
        adcoui("#btnDescargarRCS_Mac", false);
        adcoui("#btnImprimirNotaRCS_Mac", false);
        $("#btnConsultarRCS_Mac").button({
            label: "CONSULTAR"
        });
        $("#btnConsultarRCS_Mac").attr("value", "CONSULTAR");
        limpiarValoresRCS_Mac();
        limpiarDatosParametrosRCS_Mac();
        limpiarDatosIntereMorarotioRCS_Mac();
        $('#tabsGeneConveRCS_Mac').tabs({
            selected: 0
        });
        $('#tabsGeneConveRCS_Mac').tabs({
            disabled: [1, 2]
        });
        setMensaje("#mensajeRCS_Mac", "", MSG.INFO);
        $("#txtNumInscripcionRCS_Mac").focus();
        return;
    } else {
        var numInscripcion = $("#txtNumInscripcionRCS_Mac").val();
        facturacionServiciosDone_RCS_Mac = (numInscripcion == ultimoSuministroFacturado_RCS_Mac && facturacionServiciosDone_RCS_Mac);
        var idTipoConvenio = $("#txtHIdTipoConvenioRCS_Mac").val();
        var idTipoSolicitanteConvenio = $("#txtIdTipoSolicitanteRCS_Mac").val();
        var eval = evaluarCamposVacios([
        {
            id: "#txtNumInscripcionRCS_Mac",
            descripcion: "N&Uacute;MERO_DE_INSCRIPCI&Oacute;N"
        }, {
            id: "#txtIdTipoSolicitanteRCS_Mac",
            descripcion: "TIPO_SOLICITANTE"
        }
        ]);

        if (eval.length !== 0) {
            setMensaje("#mensajeRCS_Mac", "FALTAN CAMPOS: " + eval, MSG.FRACASO);
            return;
        }

        $(".claseCajasConsultaRCS_Mac").attr("disabled", true);
        $("#btnConsultarRCS_Mac").button({
            label: "NUEVO"
        });
        $("#btnConsultarRCS_Mac").attr("value", "NUEVO");
        evaluarConvenioRCS_Mac(numInscripcion, idTipoConvenio, idTipoSolicitanteConvenio);
    }
}

function establecerDivTitularRCS_Mac(idTipoSolicitanteConvenio, cliente) {
    if (idTipoSolicitanteConvenio === TIPO_SOLICITANTE_CONVENIO.TITULAR && cliente !== null) {
        var tipoDoc = cliente.tbClientePK.idTipoDocumentoT;
        var numDoc = cliente.tbClientePK.idCliente;
        verificarTipoDocCliente(tipoDoc, "#txtDocSoliRCS_Mac", ".trPersonaSoliRCS_Mac", ".trInstitucionSoliRCS_Mac");
        asignarValorAC("#txtIdTipoDocSoliRCS_Mac", "#txtDescTipoDocSoliRCS_Mac", tipoDoc);
        $("#txtDocSoliRCS_Mac").val(numDoc);
        llenarDatosClienteRCS_Mac(cliente, tipoDoc);
        $(".clDocCliSoliISS_RCS_Mac").attr("disabled", true);
        $(".clDatCliSoliISS_RCS_Mac").attr("disabled", true);
        $("#txtNumInscripcionRCS_Mac").focus();
    } else {
        adcoui("#btnBuscarClienteSoliRCS_Mac", true);
        $(".clDocCliSoliISS_RCS_Mac").attr("disabled", false);
        $("#txtIdTipoFiliacionSoliRCS_Mac").attr("disabled", false);
        $("#txtMotivoRCS_Mac").attr("disabled", false);
        $("#txtIdTipoDocSoliRCS_Mac").focus();
    }
}

function evaluarConvenioRCS_Mac(numInscripcion, idTipoConvenio, idTipoSolicitanteConvenio) {
    var dataPost = {
        numInscripcion: numInscripcion,
        idTipoSolicitanteConvenio: idTipoSolicitanteConvenio
    };
    var url = "verificarDisponibilidadRefinanciamientoConvenio.htm";
    ajaxGeneral(url, dataPost, function() {
        adcoui("#btnConsultarRCS_Mac", false);
        adcoui("#btnRegistrarRCS_Mac", false);
        $(".trParaDecJur01_RCS_Mac").hide();
        $(".tdEspecifique_RCS_Mac").hide();
        $("#lblOtroTipoCalidadSoliRCS_Mac").hide();
        $("#divInteresMoratorioRCS_Mac").hide();
        setMensaje("#mensajeRCS_Mac", "VERIFICANDO DISPONIBILIDAD...", MSG.INFO);
        $(tablaServiciosRCS_Mac).clearGridData();
        $(tablaListaConvenioRCS_Mac).clearGridData();
        habilitarParametrosRCS_Mac(false);
    }, function(datar) {
        ejecutarSuccessDefault(datar, function(mensaje, data) {
            setMensaje("#mensajeRCS_Mac", mensaje, MSG.INFO2);
            var dat = JSON.parse(data);
            var header = dat.suministroHeader;
            var listaReciboFacturacion = dat.listaReciboFacturacion;
            var listaServiciosCortes = dat.listaServiciosCortes;
            var listaConveniosActivos = dat.listaConveniosActivos;
            $('#tabsGeneConveRCS_Mac').tabs({disabled: false});
            if (idTipoSolicitanteConvenio === TIPO_SOLICITANTE_CONVENIO.OTRO) {
                $(".trParaDecJur01_RCS_Mac").show();
                $(".clParaDecJur01_RCS_Mac").attr("disabled", true);
            }
            var cliente = dat.cliente;
            llenarCabeceraRCS_Mac(header);
            llenarTablas_RCS_Mac(listaReciboFacturacion,listaServiciosCortes,listaConveniosActivos);
            establecerDivTitularRCS_Mac(idTipoSolicitanteConvenio, cliente);
            actualizarMontoRCS_Mac();
            actualizarParametrosConvenioPorDeudaRCS_Mac(dat.flagAutorizaCuotaInicial, dat.flagAutorizaNumeroCuotas, dat.flagPermiteUnRecibo);
            //LAS VERIFICACIONES DE ABAJO SE HARAN EN JAVA verificarDisponibilidadRefinanciamientoConvenio_POR_DEUDA
            /*
            if (listaReciboFacturacion.length === 0 && listaConveniosActivos.length === 0) {
                console.log("NO PRESENTA RECIBOS PENDIENTES O CONVENIOS ACTIVOS");
                setMensaje("#mensajeRCS_Mac", "SUMINISTRO NO PRESENTA RECIBOS PENDIENTES O CONVENIOS ACTIVOS", MSG.FRACASO);
            } else if (dat.totalDeuda <= 0){
                console.log("PARA REFINANCIAR UN CONVENIO EL TOTAL DE LA DEUDA DEBE SER MAYOR A CERO. SUMINISTRO TIENE SALDO");
                setMensaje("#mensajeRCS_Mac", "PARA REFINANCIAR UN CONVENIO EL TOTAL DE LA DEUDA DEBE SER MAYOR A CERO. SUMINISTRO TIENE SALDO "+dat.totalDeuda.toFixed(2), MSG.FRACASO);
            } else {
                llenarParametrosConvenioRCS_Mac(dat, idTipoConvenio, idTipoSolicitanteConvenio);
                adcoui("#btnObtenerImportesRCS_Mac", true);
            }
            if (existeDifenciaRefinanciarConvenioRCS_Mac(dat.diferenciaSaldoDeuda)){
                mostrarDialogDiferenciaConvenioRCS_Mac(dat.diferenciaSaldoDeuda, dat.totalDeuda, dat.saldoSuministro);
            }
            */
            var parametroCarteraDetalle = dat.parametroCarteraDetalle;
            llenarParametrosConvenioRCS_Mac(dat, idTipoConvenio, idTipoSolicitanteConvenio, parametroCarteraDetalle);
            adcoui("#btnObtenerImportesRCS_Mac", true);
            var categoriaPrincipalSuministro = header.idCorrCategoria.toString();
            switch (categoriaPrincipalSuministro) {
                case CATEGORIA.DOMESTICA_1:
                case CATEGORIA.DOMESTICA_2:
                case CATEGORIA.COMERCIAL:
                case CATEGORIA.SOCIAL:
                    interesMoratorioSuministroRCS_Mac(dat);
                    $("#divInteresMoratorioRCS_Mac").show();
                    break;
            }
            
            
        }, function(mensaje) {
            setMensaje("#mensajeRCS_Mac", mensaje, MSG.FRACASO);
        }, function(mensaje) {
            setMensaje("#mensajeRCS_Mac", mensaje, MSG.EXCEPTION);
        });
    }, function(a, b, errorThrow) {
        setMensaje("#mensajeRCS_Mac", errorThrow, MSG.EXCEPTION);
    }, function() {
        adcoui("#btnConsultarRCS_Mac", true);
        $("#txtNumInscripcionRCS_Mac").focus();
    });
}

function llenarParametrosConvenioRCS_Mac(data, idTipoConvenio, idTipoSolicitanteConvenio, parametroCarteraDetalle) {
    cargaDataAutoComp(data.listCategorias, "#txtIdCategoriaRCS_Mac", "#txtDescCategoriaRCS_Mac", "#btnObtenerImportesRCS_Mac");
    console.log("V_TAM_CONV_BD_RCS_Mac: " + V_TAM_CONV_BD_RCS_Mac);
    if(!data.flagEsInstitucionEducativa) {
        V_TAM_CONV_CONSIDERAR_RCS_Mac = V_TAM_CONV_BD_RCS_Mac;//asignarTAM_SegunCategoria(data.listCategorias, V_TAM_CONV_BD_RCS_Mac);//V_TAM_CONV_BD_RCS_Mac;
    } else {
        V_TAM_CONV_CONSIDERAR_RCS_Mac = Number(0.00).toFixed(2);
    }
    
    if (data.listCategorias.length === 1) {
        asignarValorAC("#txtIdCategoriaRCS_Mac", "#txtDescCategoriaRCS_Mac", data.listCategorias[0].id, function (c) {
            adcoui("#btnObtenerImportesRCS_Mac", true);
            $("#btnObtenerImportesRCS_Mac").focus();            
            //$("#btnObtenerImportesRCS_Mac").click(); //Cuando se consulte el suministro para convenio ya no se llama al metodo de cargar cartera sino que se traen los datos de una vez
            asignarParametrosRCS_Mac(parametroCarteraDetalle);              
        });
    } else {
        habilitarParametrosRCS_Mac(true);
        $("#txtIdCategoriaRCS_Mac").focus();
    }
//    checkCategoriasSuministroRCS_Mac(data.listCategorias);
    $("#txtHIdTipoConvenioRCS_Mac").val(idTipoConvenio);
    $("#txtHIdTipoSolicitanteRCS_Mac").val(idTipoSolicitanteConvenio);
}
function checkCategoriasSuministroRCS_Mac(listCategorias) {
    for (var i in listCategorias) {
        var idCategoria = listCategorias[i].id.toString();
        switch (idCategoria) {
            case CATEGORIA.DOMESTICA_1:
                $("#chk_cate_dom1RCS_Mac").attr("checked", true);
                break;
            case CATEGORIA.DOMESTICA_2:
                $("#chk_cate_dom2RCS_Mac").attr("checked", true);
                break;
            case CATEGORIA.COMERCIAL:
                $("#chk_cate_comerRCS_Mac").attr("checked", true);
                break;
            case CATEGORIA.INDUSTRIAL:
                $("#chk_cate_induRCS_Mac").attr("checked", true);
                break;
            case CATEGORIA.ESTATAL:
                $("#chk_cate_estaRCS_Mac").attr("checked", true);
                break;
            case CATEGORIA.SOCIAL:
                $("#chk_cate_sociRCS_Mac").attr("checked", true);
                break;
        }
    }
}
function llenarTablas_RCS_Mac(recibos, listaServiciosCortes, listaConveniosActivos) {
    /*Tabla de Recibos*/
    for (var i in recibos) {
        recibos[i].id = recibos[i].idCorrRecFac;
        recibos[i].montoTotal = Number(recibos[i].montoTotal).toFixed(2);
        recibos[i].montoPendiente = Number(recibos[i].montoPendiente).toFixed(2);
        recibos[i].estado = recibos[i].descEstadoReciboT;
        recibos[i].periodoFact = recibos[i].anioFacturacion + "-" + (recibos[i].mesFacturacion < 10 ? "0" + recibos[i].mesFacturacion : recibos[i].mesFacturacion);
    }
    var cant = recibos.length - 1;
    $(tablaRCS_Mac).setDataJQrid(recibos);
    $(tablaRCS_Mac).setSelection(cant, true);
    
    /*Tabla de cargos*/
    if(listaServiciosCortes.length>0){
        var serviciosCortesACobrar = []; 
        //SERVICIO_PARAMETROS.IGV
        for(var j in listaServiciosCortes){
            var objetoServiciosCortes = {};
            objetoServiciosCortes.id=listaServiciosCortes[j].id;
            objetoServiciosCortes.cargo=listaServiciosCortes[j].id;
            objetoServiciosCortes.descripcion=listaServiciosCortes[j].descripcion;
            objetoServiciosCortes.monto=((listaServiciosCortes[j].precio)*(1+parseFloat(SERVICIO_PARAMETROS.IGV))).toFixed(2);
            var idServiciosCortes = (listaServiciosCortes[j].id).toString();
            switch(idServiciosCortes){
                case SERVICIOS.SERVICIO_CIERRE_SIMPLE_CONEXION_AGUA_POTABLE:
                case SERVICIOS.SERVICIO_CIERRE_DRASTICO_CONEXION_AGUA_POTABLE:
                    objetoServiciosCortes.sel = "SI" ;
                    break;                    
                case SERVICIOS.SERVICIO_REAPERTURA_CONEXION_AGUA_POTABLE:
                case SERVICIOS.SERVICIO_REAPERTURA_DRASTICO_CONEXION_AGUA_POTABLE:
                    objetoServiciosCortes.sel =  "NO";
                    break;
                default:
                    objetoServiciosCortes.sel =  "SI";
            }       
            serviciosCortesACobrar.push(objetoServiciosCortes);
        }
        $(tablaServiciosRCS_Mac).setDataJQrid(serviciosCortesACobrar);        
        $(tablaServiciosRCS_Mac).attr('disabled', true);
        $("#btnFacturarServiciosRCS_Mac").button('option','disabled',false);
    }else{
        $("#btnFacturarServiciosRCS_Mac").button('option','disabled',true);
    }
    
    /*TABLA CONVENIOS ACTIVOS*/
    for(var i in listaConveniosActivos) {
        listaConveniosActivos[i].montoPendiente = Number(listaConveniosActivos[i].montoPendiente).toFixed(2);
    }    
    $(tablaListaConvenioRCS_Mac).setDataJQrid(listaConveniosActivos);
}

function actualizarMontoRCS_Mac() {
    var montoTotal = 0.00;
    var listaRecibos = $(tablaRCS_Mac).getGridParam('data');
    var listaConvenios = $(tablaListaConvenioRCS_Mac).getGridParam('data');
    var cantSel = 0;

    for (var i in listaRecibos) {
        montoTotal = parseFloat(montoTotal) + parseFloat(listaRecibos[i].montoPendiente);
        cantSel++;
    }
    for (var i in listaConvenios) {
        montoTotal = parseFloat(montoTotal) + parseFloat(listaConvenios[i].montoPendiente);
        cantSel++;
    }
    montoTotal = Number(montoTotal).toFixed(2);
    $("#txtMontoAConvenirRCS_Mac").html(montoTotal);
    $("#lblMontoAConvenirTRCS_Mac").html(montoTotal);
    $("#lblCantRecibosRCS_Mac").html(cantSel);
}

function actualizarMontoPorCargoRCS_Mac() {
    var montoTotal = $("#txtMontoAConvenirRCS_Mac").html();
    var listaCargos = $(tablaServiciosRCS_Mac).getGridParam('data');

    for (var i in listaCargos) {
        if (listaCargos[i].sel === "SI")
            montoTotal = parseFloat(montoTotal) + parseFloat(listaCargos[i].monto);
    }
    montoTotal = Number(montoTotal).toFixed(2);
    $("#txtMontoAConvenirRCS_Mac").html(montoTotal);
    $("#lblMontoAConvenirTRCS_Mac").html(montoTotal);
}

function llenarCabeceraRCS_Mac(header) {
    $("#txtHNumInscripcionRCS_Mac").html(header.numInscripcion);
    $("#txtHDescTipoConvenioRCS_Mac").html("POR DEUDA");
    $("#txtHDescTipoSolicitanteRCS_Mac").html($("#txtDescTipoSolicitanteRCS_Mac").val());
    $("#txtHNombreRCS_Mac").html(header.nombreCliente);
    $("#txtHDirRCS_Mac").html(header.direccionPredio);
    $("#txtHCodCatRCS_Mac").html(header.codCatastral);
    $("#txtCorteProgramadoRCS_Mac").html(getValSiNo_RCS_Mac(header.toSuministroCorte.programadoACorte));
    $("#txtCorteEjecutadoRCS_Mac").html(getValSiNo_RCS_Mac(header.toSuministroCorte.corteEjecutado));
    $("#txtCorteFechaRCS_Mac").html(header.toSuministroCorte.fechaCorteEjecucion);
    $("#txtCorteSolicitaRCS_Mac").html(getValSiNo_RCS_Mac(header.toSuministroCorte.solicitudReapertura));
    $("#txtCorteDrasticoRCS_Mac").html(getValSiNo_RCS_Mac(header.toSuministroCorte.corteDrastico));

}

function getValSiNo_RCS_Mac(boo) {
    return boo === true ? "SI" : "NO";
}

function llenarDatosClienteRCS_Mac(cliente, tipoDoc) {
    $("#txtTelCellSoliRCS_Mac").val(cliente.celularCliente);
    $("#txtTelFijoSoliRCS_Mac").val(cliente.telefonoCliente);
    if (tipoDoc === TIPO_DOCUMENTO.RUC) {
        $("#txtRazSocialSoliRCS_Mac").val(cliente.nombreCliente);
        $("#txtRazSocialSoliRCS_Mac").focus();
    }
    else {
        $("#txtNombresSoliRCS_Mac").val(cliente.nombreCliente);
        $("#txtApePatSoliRCS_Mac").val(cliente.apellidoPaterno);
        $("#txtApeMatSoliRCS_Mac").val(cliente.apellidoMaterno);
        $("#txtIdCompRegRCS_Mac").focus();
    }
}
function limpiarValoresRCS_Mac() {
    $(".clDocCliSoliISS_RCS_Mac").val("");
    $(".clDatCliSoliISS_RCS_Mac").val("");
    $(".clParaDecJur01_RCS_Mac").val("");
    $(".clDatCabecera_RCS_Mac").html("");
    asignarValorAC("#txtIdTipoFiliacionSoliRCS_Mac", "#txtDescTipoFiliacionSoliRCS_Mac", "");
    $(".trParaDecJur01_RCS_Mac").hide();
    $(tablaRCS_Mac).clearGridData();
    $(tablaListaConvenioRCS_Mac).clearGridData();
}
function iniciarRCS_Mac(TAM) {
    adcoui("#btnRegistrarRCS_Mac", false);
    adcoui("#btnDescargarRCS_Mac", false);
    adcoui("#btnImprimirNotaRCS_Mac", false);
    adcoui("#btnObtenerImportesRCS_Mac", false);
    adcoui("#btnConsultarRCS_Mac", true);
    adcoui("#btnBuscarClienteSoliRCS_Mac", false);
    $(".clDocCliSoliISS_RCS_Mac").attr("disabled", false);

    $("#txtNumInscripcionRCS_Mac").val("");
    $("#txtDescTipoConvenioRCS_Mac").val("");
    $("#txtIdTipoSolicitanteRCS_Mac").val("");
    $("#txtDescTipoSolicitanteRCS_Mac").val("");
    $(".clDocCliSoliISS_RCS_Mac").val("");
    $(".clDatCliSoliISS_RCS_Mac").val("");

    $(".trParaDecJur01_RCS_Mac").hide();
    $(".tdEspecifique_RCS_Mac").hide();
    $("#lblOtroTipoCalidadSoliRCS_Mac").hide();

    $("#txtHIdTipoConvenioRCS_Mac").val(TIPO_CONVENIO.POR_DEUDA);
    $("#txtHIdTipoSolicitanteRCS_Mac").val("");
    $("#txtIdCategoriaRCS_Mac").val("");

    $("#txtHNumInscripcionRCS_Mac").html("");
    $("#txtHCodCatRCS_Mac").html("");
    $("#txtHNombreRCS_Mac").html("");
    $("#txtHDirRCS_Mac").html("");
    $("#txtHDescTipoConvenioRCS_Mac").html("");
    $("#txtHDescTipoSolicitanteRCS_Mac").html("");

    $("#txtDescCategoriaRCS_Mac").html("");
    $("#lblCantRecibosRCS_Mac").html("0");
    $("#txtMontoAConvenirRCS_Mac").html("0.00");
    $("#lblTasaRCS_Mac").html("POR GENERAR");

    limpiarDatosParametrosRCS_Mac();
    limpiarDatosIntereMorarotioRCS_Mac();
    adco("#txtMontoInicialRCS_Mac", false);
    adco("#txtNumCuotasRCS_Mac", false);

    $("#txtHHNumConvenioRCS_Mac").val("");
    $(tablaRCS_Mac).clearGridData();
    $(tablaListaConvenioRCS_Mac).clearGridData();
    gotoHead();
    V_TAM_CONV_BD_RCS_Mac = TAM;
    setMensaje("#mensajeRCS_Mac", "INGRESE NUMERO DE INSCRIPCION, TIPO DE CONVENIO Y SOLICITANTE", 1);
    $("#txtNumInscripcionRCS_Mac").focus();
    //La variable debe iniciar nuevamente en false
    continuarRefRCS_Mac = false;
}
function crearTablaServiciosRCS_Mac(){
    var c = ['ID','Cargo','Descripci\xf3n','Monto(con IGV)', '&iquest;Select?'];
    var cm = [
    {
        name:"id",
        index:"id",
        hidden:true
    },
    {
        name:'cargo',
        index:'cargo', 
        width:50, 
        align:'center', 
        sortable:false
    },
    {
        name:'descripcion',
        index:'descripcion', 
        width:300, 
        align:'left', 
        sortable:false
    },
    {
        name:'monto',
        index:'monto', 
        width:100, 
        align:'center', 
        sortable:false
    },        
    {
        name:'sel',
        index:'sel', 
        width:50,
        align:'center', 
        editable:true, 
        sortable:false,
        edittype:"checkbox", 
        editoptions: {
            value:"SI:NO",
            dataEvents:[dataEventsChkJqgrid(tablaServiciosRCS_Mac,{
                    'cargo':'0',
                    'descripcion':'',
                    'monto':'',    
                    'sel':''
                }, function(){}
            )]
        }
    }];
    var lastSel;
    jQuery(tablaServiciosRCS_Mac).jqGrid({        
        datatype: "local",
        url:"clientArray",
        cellsubmit:'clientArray',
        editurl:'clientArray',
        height: 'auto',
        width:520,
        rowNum:10,
        colNames:c,
        scrollrows : true,
        colModel:cm,
        viewrecords: true,
        sortname: 'cargo',
        sortorder: 'asc',
        caption:"SERVICIOS A FACTURAR",
        onSelectRow: function(id){
            if(id && id!==lastSel){
                jQuery(tablaServiciosRCS_Mac).saveRow(lastSel,true,'clientArray');   
                jQuery(tablaServiciosRCS_Mac).editRow(id,true);
            }  
            lastSel=id;
        },
        beforeSelectRow: function(id, e) {
            //Para que no sea editable
            var corteEjecutado = $("#txtCorteEjecutadoRCS_Mac").html()==='SI';
            var esReapertura = id===SERVICIOS.SERVICIO_REAPERTURA_CONEXION_AGUA_POTABLE || id=== SERVICIOS.SERVICIO_REAPERTURA_DRASTICO_CONEXION_AGUA_POTABLE;
            return !esReapertura?!corteEjecutado:true;
        },
        shrinkToFit:false,
        pgbuttons: false,
        forceFit:false,
        pgtext: null    
    });         
}
function crearTablaConveniosRCS_Mac(){
    var c = ['Num. Convenio', 'Tipo Convenio', 'Estado', 'Monto Pend.'];
    var cm = [
    {
        name: 'numConvenio',
        index: 'numConvenio',
        width: 100,
        align: 'center',
        sortable: false,
        key: true
    }, {
        name: 'tipoConvenio',
        index: 'tipoConvenio',
        width: 170,
        align: 'center',
        sortable: false
    }, {
        name: 'estadoConvenio',
        index: 'estadoConvenio',
        width: 170,
        align: 'center',
        sortable: false
    },
    {
        name: 'montoPendiente',
        index: 'montoPendiente',
        width: 80,
        align: 'right',
        sortable: false
    }];
    var data = [];
    jQuery(tablaListaConvenioRCS_Mac).jqGrid({
        data: data,
        datatype: "local",
        url: "clientArray",
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        height: 'auto',
        width: 600,
        rowNum: 100000,
        colNames: c,
        scrollrows: true,
        colModel: cm,
        pager: "#plistaConvenioRCS_Mac",
        viewrecords: true,
        sortname: 'periodoFact',
        sortorder: 'asc',
        caption: "LISTADO DE CONVENIOS",
        shrinkToFit: false,
        pgbuttons: false,
        forceFit: false,
        pgtext: null
    });
    $(tablaListaConvenioRCS_Mac + " .ui-jqgrid .ui-jqgrid-bdiv").css({
        "position": "relative",
        "margin": "0em",
        padding: "0",
        "overflow-x": "hidden",
        "overflow-y": "visible",
        "text-align": "left"
    });
    $(tablaListaConvenioRCS_Mac).setSelection(9, false);
    $(tablaListaConvenioRCS_Mac).resetSelection(9);
    $.addBtnImprimir(tablaListaConvenioRCS_Mac);
}
function crearTablaRCS_Mac() {
    var c = ['id', 'preferencia', 'Recibo', 'Tipo Documento', 'Estado', 'Periodo', 'Fecha Venc.', 'Monto', 'Monto Pend.'];
    var cm = [
    {
        name: 'id',
        index: 'id',
        width: 100,
        align: 'center',
        sortable: false,
        hidden: true,
        sortype: 'int',
        key: true
    },
    {
        name: 'reciboPreferencia',
        index: 'reciboPreferencia',
        width: 100,
        align: 'center',
        sortable: false,
        hidden: true,
        key: true
    }, {
        name: 'codigoRecibo',
        index: 'codigoRecibo',
        width: 100,
        align: 'center',
        sortable: false
    }, {
        name: 'descTipoDocumentoSustentoT',
        index: 'descTipoDocumentoSustentoT',
        width: 70,
        align: 'center',
        sortable: false
    },
    {
        name: 'estado',
        index: 'estado',
        width: 170,
        align: 'left',
        sortable: false
    },
    {
        name: 'periodoFact',
        index: 'periodoFact',
        width: 60,
        align: 'center',
        sortable: false
    },
    {
        name: 'fechaVencimiento',
        index: 'fechaVencimiento',
        width: 70,
        align: 'center',
        sortable: false
    },
    {
        name: 'montoTotal',
        index: 'montoTotal',
        width: 80,
        align: 'right',
        sortable: false
    },
    {
        name: 'montoPendiente',
        index: 'montoPendiente',
        width: 80,
        align: 'right',
        sortable: false
    }];
    var data = [];
    jQuery(tablaRCS_Mac).jqGrid({
        data: data,
        datatype: "local",
        url: "clientArray",
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        height: 'auto',
        width: 685,
        rowNum: 100000,
        colNames: c,
        scrollrows: true,
        colModel: cm,
        pager: "#pListRCS_Mac",
        viewrecords: true,
        sortname: 'periodoFact',
        sortorder: 'asc',
        caption: "LISTADO DE RECIBOS",
        shrinkToFit: false,
        pgbuttons: false,
        forceFit: false,
        pgtext: null
    });
    $(tablaRCS_Mac + " .ui-jqgrid .ui-jqgrid-bdiv").css({
        "position": "relative",
        "margin": "0em",
        padding: "0",
        "overflow-x": "hidden",
        "overflow-y": "visible",
        "text-align": "left"
    });
    $(tablaRCS_Mac).setSelection(9, false);
    $(tablaRCS_Mac).resetSelection(9);
    $.addBtnImprimir(tablaRCS_Mac);
    $("#gbox_listRCS_Mac").addClass("centro");
}

function actualizarParametrosConvenioPorDeudaRCS_Mac(flagAutorizaCuotaInicial, flagAutorizaNumeroCuotas, flagPermiteUnRecibo) {
    $("#txtHHFlagAutorizaCuotaInicialRCS_Mac").val(flagAutorizaCuotaInicial);
    $("#txtHHFlagAutorizaNumeroCuotasRCS_Mac").val(flagAutorizaNumeroCuotas);
    $("#txtHHFlagPermiteUnReciboRCS_Mac").val(flagPermiteUnRecibo);
}

function facturarCorteReaperturaParaConvenioRCS_Mac(){
    var dataPost = getServiciosAFacturarRCS_Mac();
    ajaxGeneral("facturarCorteReaperturaParaConvenio.htm", dataPost, function() {
        setMensaje("#mensajeRCS_Mac", "FACTURANDO CARGOS...", MSG.INFO);
        adcoui("#btnFacturarServiciosRCS_Mac", false);       
    }, function(datar) {
        ejecutarSuccessDefault(datar, function(mensaje, data) {
            setMensaje("#mensajeRCS_Mac", mensaje, MSG.INFO2);            
            facturacionServiciosDone_RCS_Mac=true;
            actualizarMontoPorCargoRCS_Mac();
            adcoui("#btnRegistrarRCS_Mac", true);
            ultimoSuministroFacturado_RCS_Mac = $("#txtNumInscripcionRCS_Mac").val();
            cargaDinamicoComercial($("#idFlujoRCS_Mac").val(), "recargar", "#divPadreRCS_Mac",{
                numInscripcion:$("#txtNumInscripcionRCS_Mac").val(),
                tipoSolicitante:$("#txtIdTipoSolicitanteRCS_Mac").val()
            });  
        }, function(mensaje) {
            setMensaje("#mensajeRCS_Mac", mensaje, MSG.FRACASO);
            adcoui("#btnFacturarServiciosRCS_Mac", true);
            adcoui("#btnRegistrarRCS_Mac", false);
            facturacionServiciosDone_RCS_Mac=false;
        }, function(mensaje) {
            setMensaje("#mensajeRCS_Mac", mensaje, MSG.FRACASO);
            adcoui("#btnFacturarServiciosRCS_Mac", true);
            adcoui("#btnRegistrarRCS_Mac", false);
            facturacionServiciosDone_RCS_Mac=false;
        });
    }, function(a, b, error) {
        setMensaje("#mensajeRCS_Mac", error, MSG.EXCEPTION);
        adcoui("#btnFacturarServiciosRCS_Mac", true);
        adcoui("#btnRegistrarRCS_Mac", false);
        facturacionServiciosDone_RCS_Mac=false;
    }, function() {
        });
}

function getServiciosAFacturarRCS_Mac(){
    return {
        numInscripcion: $("#txtNumInscripcionRCS_Mac").val(),
        servicios: JSON.stringify(getListaServiciosAFacturarRCS_Mac())
    };
}

function getListaServiciosAFacturarRCS_Mac(){
    var listaServicios = $(tablaServiciosRCS_Mac).getGridParam('data');
    var array = [];
    for (var i in listaServicios) {
        if (listaServicios[i].sel === "SI") {
            var servicio = {};
            servicio.id = listaServicios[i].cargo;
            array.push(servicio);
        }
    }
    return array;
}

function refrescarRCS_Mac(numInscripcion, tipoSolicitante){
    if($.trim(numInscripcion)!=='' && $.trim(tipoSolicitante)!==''){
        $("#txtNumInscripcionRCS_Mac").val(numInscripcion);
        asignarValorAC("#txtIdTipoSolicitanteRCS_Mac", "#txtDescTipoSolicitanteRCS_Mac",tipoSolicitante);
        $("#btnConsultarRCS_Mac").click();
        $("#tabsGeneConveRCS_Mac").tabs({
            selected: 1
        });
        $("#btnConsultarRCS_Mac").focus();
    }else{
        console.log("numInscripcion y/o tipoSolicitante vacios");
    }
}

function existenServiciosSelAFacturarRCS_Mac(){
    var servicios = $(tablaServiciosRCS_Mac).getGridParam('data');
    for(var i in servicios){
        if(servicios[i].sel === 'SI'){
            return true;
        }
    }
    return false;
}

function existeDifenciaRefinanciarConvenioRCS_Mac(diferencia) {
    return diferencia > 0;
}

function mostrarDialogDiferenciaConvenioRCS_Mac(diferencia, totalDeuda, saldoSuministro) {
    var mensaje;
    if (diferencia < 1){
        mensaje = "<span style='font-size:15pt;color:blue;'>EXISTE UNA DIFERENCIA ENTRE EL TOTAL DE DEUDA DE RECIBOS Y EL SALDO DEL SUMINISTRO POR "+ diferencia.toFixed(2) + ", DICHA DIFERENCIA ES MENOR A UNO."
            + " EL SISTEMA PERMITE CONTINUAR CON EL REFINANCIAMIENTO, PERO DEBER\xCDA REVISAR EN CASO PUEDA SOLUCIONARSE. DEUDA EN RECIBOS: "
            + totalDeuda.toFixed(2) + " - SALDO DEL SUMINISTRO: " + saldoSuministro.toFixed(2) + "</span>";
        continuarRefRCS_Mac = true;
    } else {
        mensaje = "<span style='font-size:15pt;color:red;'>EXISTE UNA DIFERENCIA ENTRE EL TOTAL DE DEUDA DE RECIBOS Y EL SALDO DEL SUMINISTRO POR "+ diferencia.toFixed(2) + ", DICHA DIFERENCIA ES MAYOR A UNO."
            + " EL SISTEMA NO PERMITE CONTINUAR CON EL REFINANCIAMIENTO, DEBER\xCDA REVISAR EL PROBLEMA PARA SOLUCIONARLO O COMUNICARSE CON EL \xC1REA RESPONSABLE." 
            + " DEUDA EN RECIBOS: " + totalDeuda.toFixed(2) + " - SALDO DEL SUMINISTRO: " + saldoSuministro.toFixed(2) + "</span>";
        continuarRefRCS_Mac = false;
    }
    $("#dialog-alertaDiferenciaRCS_Mac").html(mensaje);
    $("#dialog-alertaDiferenciaRCS_Mac").dialog('open');
}

function continuarRefinanciamientoRCS_Mac(){
    habilitarParametrosRCS_Mac(continuarRefRCS_Mac);
    adcoui("#btnRegistrarRCS_Mac", continuarRefRCS_Mac);
}

function interesMoratorioSuministroRCS_Mac(data) {
    $("#lblMoraCalculadaRCS_Mac").html(Number(data.montoInteresMoratorioCalculadoSuministro).toFixed(2));
    $("#lblMoraIncluidaRCS_Mac").html(Number(data.montoInteresMoratorioIncluidoSuministro).toFixed(2));
}