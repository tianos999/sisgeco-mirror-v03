/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var tablaGCS_Mac = "#listGCS_Mac";
var tablaServiciosGCS_Mac = "#listServiciosGCS_Mac";
var prefijoCHK = "chkGCS1597563_";
var cantidadRecibosPendientes;
var facturacionServiciosDone=false;
var V_TAM_CONV_BD;
var V_TAM_CONV_CONSIDERAR;
function inicializar_mac_generarConvenio(listas, TAM, numInscripcion, tipoSolicitante) {
    crearComponentesGCS_Mac(listas);
    asignarEventosGCS_Mac();
    iniciarGCS_Mac(TAM);
    refrescarGCS_Mac(numInscripcion, tipoSolicitante);
}

function crearComponentesGCS_Mac(listas) {

    $("#btnConsultarGCS_Mac").button();
    $("#btnCancelarMontos_GCS_Mac").button();
    $("#btnObtenerImportesGCS_Mac").button();
    $("#btnObtenerImportesGCS_Mac").button();    
    $("#btnRecargarGCS_Mac").button();
    $("#btnRegistrarGCS_Mac").button();
    $("#btnDescargarGCS_Mac").button();
    $("#btnImprimirNotaGCS_Mac").button();
    $("#btnFacturarServiciosGCS_Mac").button();

    estilizaBoton("#btnConsultarGCS_Mac", BTN.BUSCAR);
    estilizaBoton("#btnCancelarMontos_GCS_Mac", BTN.CANCELAR);
    estilizaBoton("#btnRecargarGCS_Mac", BTN.ACTUALIZAR_RECARGAR);
    estilizaBoton("#btnRegistrarGCS_Mac", BTN.GUARDAR);
    estilizaBoton("#btnObtenerImportesGCS_Mac", BTN.GENERAR);
    estilizaBoton("#btnDescargarGCS_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnImprimirNotaGCS_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnFacturarServiciosGCS_Mac", BTN.GENERAR);
    saltoSiguiente("#txtNombresSoliGCS_Mac", "#txtApePatSoliGCS_Mac");
    saltoSiguiente("#txtApePatSoliGCS_Mac", "#txtApeMatSoliGCS_Mac");
    saltoSiguiente("#txtApeMatSoliGCS_Mac", "#txtTelCellSoliGCS_Mac");
    saltoSiguiente("#txtTelCellSoliGCS_Mac", "#txtTelFijoSoliGCS_Mac");
    saltoSiguiente("#txtTelFijoSoliGCS_Mac", "#txtIdTipoFiliacionSoliGCS_Mac");
    saltoSiguiente("#txtRazSocialSoliGCS_Mac", "#txtTelCellSoliGCS_Mac");
    saltoSiguiente("#txtOtroTipoFiliacionSoliGCS_Mac", "#txtMotivoGCS_Mac");
    saltoSiguiente("#txtMotivoGCS_Mac", "#txtCantCuotasGCS_Mac");
    saltoSiguiente("#txtOtroTipoCalidadSoliGCS_Mac", "#chk_cate_dom1GCS_Mac");
    //cargaDataAutoComp(listas.tipoConvenio, "#txtIdTipoConvenioGCS_Mac", "#txtDescTipoConvenioGCS_Mac", "#txtIdTipoSolicitanteGCS_Mac", null, 1, '8010', null);
    cargaDataAutoComp(listas.tipoSolicitante, "#txtIdTipoSolicitanteGCS_Mac", "#txtDescTipoSolicitanteGCS_Mac", "#btnConsultarGCS_Mac", null, 1, '8011', null);
    cargaDataAutoComp(listas.tipoFiliacion, "#txtIdTipoFiliacionSoliGCS_Mac", "#txtDescTipoFiliacionSoliGCS_Mac", "#txtMotivoGCS_Mac", function(idTipoFili) {
        if (idTipoFili == 5) {
            $(".tdEspecifique").show();
            $("#txtOtroTipoFiliacionSoliGCS_Mac").focus();
            saltoSiguiente("#txtIdTipoFiliacionSoliGCS_Mac", "#txtOtroTipoFiliacionSoliGCS_Mac");
            $("#txtOtroTipoFiliacionSoliGCS_Mac").attr("disabled", false);
        } else {
            $(".tdEspecifique").hide();
            saltoSiguiente("#txtIdTipoFiliacionSoliGCS_Mac", "#txtMotivoGCS_Mac");
            $("#txtOtroTipoFiliacionSoliGCS_Mac").attr("disabled", true);
        }
    }, 1, '8024', null);
    cargaDataAutoComp(listas.tipoCalidadSolicitante, "#txtIdTipoCalidadSoliGCS_Mac", "#txtDescTipoCalidadSoliGCS_Mac", "#chk_cate_dom1GCS_Mac", function(idTipoCaliSolicitante) {
        if (idTipoCaliSolicitante == 4) {
            $("#lblOtroTipoCalidadSoliGCS_Mac").show();
            $("#txtOtroTipoCalidadSoliGCS_Mac").show();
            $("#txtOtroTipoCalidadSoliGCS_Mac").focus();
        } else {
            $("#lblOtroTipoCalidadSoliGCS_Mac").hide();
            $("#txtOtroTipoCalidadSoliGCS_Mac").hide();
        }
    }, 1, '8025', null);
    crearDialogMensajeConfirmacion("#dialog-registrarConvenioGCS_Mac", null, function() {
        registrarConvenioGCS_Mac();
        $("#dialog-registrarConvenioGCS_Mac").dialog("close");
    }, null, "&#191; SEGURO QUE DESEA REGISTRAR EL CONVENIO?");
    $('#tabsGeneConveGCS_Mac').crearTabs({
        selects: [{
            index: 1,
            input: "#txtIdCategoriaGCS_Mac"
        }]
    });
    $('#tabsGeneConveGCS_Mac').tabs({
        disabled: [1, 2]
    });
    
    crearDialogMensajeConfirmacion("#dialog-facturarServiciosGCS_Mac", null, function() {
        facturarCorteReaperturaParaConvenioGCS_Mac();
        $("#dialog-facturarServiciosGCS_Mac").dialog("close");
    }, null, "&#191; SEGURO QUE DESEA FACTURAR LOS SERVICIOS SELECCIONADOS?");
    
    crearTablaServiciosGCS_Mac();
    crearTablaGCS_Mac();
}

function obtenerDataAEnviarGCS_Mac() {
    var tipoDoc = $("#txtIdTipoDocSoliGCS_Mac").val();
    var dataToJSON = {
        idTipoConvenio: $("#txtHIdTipoConvenioGCS_Mac").val(),
        idTipoSolicitanteConvenio: $("#txtHIdTipoSolicitanteGCS_Mac").val(),
        idsRec: JSON.stringify(getSelRecGCS_Mac()),
        numInscripcion: $("#txtHNumInscripcionGCS_Mac").html(),
        objConvenioCuota: JSON.stringify({
            cuotaInicial: $("#lblMontoInicialGCS_Mac").html(),
            montoPlazo: $("#lblSaldoGCS_Mac").html(),
            cuotaMensual: $("#lblMontoCuotaGCS_Mac").html(),
            cantidadCuotas: $("#lblNumCuotasGCS_Mac").html(),
            tasaInteresContrato: V_TAM_CONV_CONSIDERAR
        }),
        objSolicitante: JSON.stringify({
            idCliente: $("#txtDocSoliGCS_Mac").val(),
            idTipoDocumentoT: $("#txtIdTipoDocSoliGCS_Mac").val(),
            apellidoPaterno: esn($("#txtApePatSoliGCS_Mac").val()),
            apellidoMaterno: esn($("#txtApeMatSoliGCS_Mac").val()),
            nombreCliente: tipoDoc == 2 ? esn($("#txtRazSocialSoliGCS_Mac").val()) : esn($("#txtNombresSoliGCS_Mac").val()),
            emailCliente: null,
            telefonoCliente: esn($("#txtTelCellSoliGCS_Mac").val()),
            celularCliente: esn($("#txtTelFijoSoliGCS_Mac").val()),
            idTipoFiliacion: esn($("#txtIdTipoFiliacionSoliGCS_Mac").val()),
            especifiqueOther: esn($("#txtOtroTipoFiliacionSoliGCS_Mac").val()),
            motivo: esn($("#txtMotivoGCS_Mac").val()),
            idTipoCalidad: esn($("#txtIdTipoCalidadSoliGCS_Mac").val()),
            especifiqueOtherTipoCalidad: esn($("#txtOtroTipoCalidadSoliGCS_Mac").val()),
            flagCateDomI: $("#chk_cate_dom1GCS_Mac").is(":checked"),
            flagCateDomII: $("#chk_cate_dom2GCS_Mac").is(":checked"),
            flagCateCome: $("#chk_cate_comerGCS_Mac").is(":checked"),
            flagCateEsta: $("#chk_cate_estaGCS_Mac").is(":checked"),
            flagCateIndr: $("#chk_cate_induGCS_Mac").is(":checked"),
            flagCateSoci: $("#chk_cate_sociGCS_Mac").is(":checked")
        })
    };
    return dataToJSON;
}

function getSelRecGCS_Mac() {
    var data = $(tablaGCS_Mac).getGridParam('data');
    var idsRecFac = [];
    var idsRecNota = [];
    var idsRecCol = [];
    var idsRecNotaCobranza = [];
    for (var i in data) {
        if (data[i].sel.toString() === "SI" && data[i].reciboPreferencia.toString() === TIPO_DOCUMENTO_PAGO.RECIBO_FACTURACION) {
            idsRecFac.push(
                data[i].id
                );
        }
        if (data[i].sel.toString() === "SI" && data[i].reciboPreferencia.toString() === TIPO_DOCUMENTO_PAGO.NOTA) {
            idsRecNota.push(data[i].id
                );
        }
        if (data[i].sel.toString() === "SI" && data[i].reciboPreferencia.toString() === TIPO_DOCUMENTO_PAGO.RECIBO_COLATERAL) {
            idsRecCol.push(data[i].id
                );
        }
        if (data[i].sel.toString() === "SI" && data[i].reciboPreferencia.toString() === TIPO_DOCUMENTO_PAGO.NOTA_COBRANZA) {
            idsRecNotaCobranza.push(data[i].id
                );
        }
    }
    return {
        idsRecFac: idsRecFac,
        idsRecNota: idsRecNota,
        idsRecCol: idsRecCol,
        idsRecNotaCobranza: idsRecNotaCobranza
    };
}

function tieneElementosSeleccGCS_Mac() {
    return true;
//    var data = $(tablaGCS_Mac).getGridParam('data');    
//    var array = [];    
//    for(var i in data){
//        if(data[i].sel == "SI"){
//            array.push(data[i].id);
//        }
//    }
//    if(array.length >0){
//        return true;
//    }
//    else {
//        return false;
//    }
}

function registrarConvenioGCS_Mac() {
    var dataPost = obtenerDataAEnviarGCS_Mac();
    ajaxGeneral("registrarConvenio.htm", dataPost, function() {
        setMensaje("#mensajeGCS_Mac", "REGISTRANDO CONVENIO...", 1);
        adcoui("#btnRegistrarGCS_Mac", false);
    }, function(datar) {
        ejecutarSuccessDefault(datar, function(mensaje, data) {
            setMensaje("#mensajeGCS_Mac", mensaje, 2);
            var split = data.split(",");
            $("#txtHNumConvenioGCS_Mac").html(split[0]);
            $("#txtHHNumConvenioGCS_Mac").val(split[0]);
            $("#txtHHNumCorrNotaGCS_Mac").val(split[1]);
            adcoui("#btnDescargarGCS_Mac", true);
            adcoui("#btnImprimirNotaGCS_Mac", true);
        }, function(mensaje) {
            setMensaje("#mensajeGCS_Mac", mensaje, 3);
            adcoui("#btnRegistrarGCS_Mac", true);
        }, function(mensaje) {
            setMensaje("#mensajeGCS_Mac", mensaje, 3);
            adcoui("#btnRegistrarGCS_Mac", true);
        });
    }, function(a, b, error) {
        setMensaje("#mensajeGCS_Mac", error, 4);
        adcoui("#btnRegistrarGCS_Mac", true);
    }, function() {
        });
}

function asignarEventosGCS_Mac() {
    saltoSiguiente("#txtNumInscripcionGCS_Mac", "#txtIdTipoSolicitanteGCS_Mac", 'num');
    saltoSiguiente("#txtIdTipoSolicitanteGCS_Mac", "#btnObtenerImportesGCS_Mac", 'num');
    saltoSiguiente("#txtCantCuotasGCS_Mac", "#btnObtenerImportesGCS_Mac", 'num');
    saltoSiguiente("#txtMontoInicialGCS_Mac", "#txtNumCuotasGCS_Mac", 'num', 2, evaluarCambioCuotaInicial);
    saltoSiguiente("#txtNumCuotasGCS_Mac", "#txtNumCuotasGCS_Mac", 'num', 0, evaluarCambioNumeroCuotas);
    saltoSiguiente("#txtCuotaFijaGCS_Mac", null, 'num', 2, evaluarCambioCuotaFija);
    buscaEscogeSuministro({
        input: "#txtNumInscripcionGCS_Mac",
        next: "#txtIdTipoSolicitanteGCS_Mac"
    });

    //nuevo
    $("#btnRecargarGCS_Mac").click(function() {
        //iniciarGCS_Mac();
        cargaDinamicoComercial($("#idFlujoGCS_Mac").val(), "recargar", "#divPadreGCS_Mac");
    });
    //registrar
    $("#btnRegistrarGCS_Mac").click(function() {
        
        verificarDatosGCS_Mac();
    });
    //consultar
    $("#btnConsultarGCS_Mac").click(function() {
        consultarConvenioGCS_Mac();
    });

    $("#btnObtenerImportesGCS_Mac").click(function() {
        var idCat = $("#txtDescCategoriaGCS_Mac").val();
        if (idCat.length > 0) {
            setMensaje("#mensajeParametrosGCS_Mac", "", 1);
            generarInicialGCS_Mac();
        } else {
            setMensaje("#mensajeGCS_Mac", "SELECCIONE UNA CATEGORIA DEL SUMINISTRO", 3);
            limpiarDatosParametrosGCS_Mac();
            habilitarParametrosGCS_Mac(false);
            $("#txtIdCategoriaGCS_Mac").focus();
            gotoHead();
        }
    });

    $("#btnCancelarMontos_GCS_Mac").click(function() {
        limpiarDatosParametrosGCS_Mac();
        habilitarParametrosGCS_Mac(false);
    });
    //descargar
    $("#btnDescargarGCS_Mac").click(function() {
        var numConvenio = $("#txtHHNumConvenioGCS_Mac").val();
        $.download('GenerarRepMacConvenio.htm', 'filename=reporte&format=pdf&idCorrConvenio=' + numConvenio + '&idTipoConvenio=' + TIPO_CONVENIO.POR_DEUDA, "btnDescargarGCS_Mac", "mensajeGCS_Mac", "GENERANDO REPORTE CONVENIO",
            "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
    });

    $("#btnImprimirNotaGCS_Mac").click(function() {
        var idCorrNota = $("#txtHHNumCorrNotaGCS_Mac").val();
        $.download('GenerarRep_Fact_Nota.htm', 'filename=reporte&format=pdf&id_corr_nota=' + idCorrNota, "btnImprimirNotaGCS_Mac", "mensajeGCS_Mac", "GENERANDO NOTA PARA CUOTA INICIAL",
            "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
    });
    
    $("#btnFacturarServiciosGCS_Mac").click(function() { 
        if(existenServiciosSelAFacturarGCS_Mac()){
            $("#dialog-facturarServiciosGCS_Mac").dialog("open");
        }else{
            setMensaje("#mensajeGCS_Mac", "NO HAY SERVICIOS SELECCIONADOS PARA FACTURAR. REVISE POR FAVOR", MSG.FRACASO);
        }        
    });
}

function verificarDatosGCS_Mac() {
    setMensaje("#mensajeGCS_Mac", "", 3, true);
    var campos = [];
    campos = [
    {
        id: "#txtIdTipoDocSoliGCS_Mac",
        descripcion: "TIPO_DOCUMENTO"
    },
    {
        id: "#txtDocSoliGCS_Mac",
        descripcion: "DOCUMENTO"
    }
    ];
    var salida = evaluarCamposVacios(campos);
    if ($.trim(salida).length != 0) {
        setMensaje("#mensajeGCS_Mac", "CAMPOS FALTANTES EN SOLICITANTE: " + salida, 3);
        return;
    }
    var tipoDoc = $("#txtIdTipoDocSoliGCS_Mac").val();
    if (tipoDoc == 2) {
        campos = [
        {
            id: "#txtRazSocialSoliGCS_Mac",
            descripcion: "RAZON SOCIAL"
        }
        ];
    } else {
        campos = [
        {
            id: "#txtNombresSoliGCS_Mac",
            descripcion: "NOMBRES"
        },
        {
            id: "#txtApePatSoliGCS_Mac",
            descripcion: "APELLIDO_PATERNO"
        },
        {
            id: "#txtApeMatSoliGCS_Mac",
            descripcion: "APELLIDO_MATERNO"
        }
        ];
    }
    var idTipoSolicitanteConvenio = $("#txtIdTipoSolicitanteGCS_Mac").val();
    if (idTipoSolicitanteConvenio != 1) {
        campos.push({
            id: "#txtIdTipoFiliacionSoliGCS_Mac",
            descripcion: "FILIACI&Oacute;N_SOLICITANTE"
        },
        {
            id: "#txtMotivoGCS_Mac",
            descripcion: "MOTIVO"
        });
        var idTipoFiliacion = $("#txtIdTipoFiliacionSoliGCS_Mac").val();
        if (idTipoFiliacion == 4) {
            campos.push({
                id: "#txtOtroTipoFiliacionSoliGCS_Mac",
                descripcion: "ESPECIFIQUE_OTRO_TIPO_FILIACI&Oacute;N"
            });
        }
    }
    if (cantidadRecibosPendientes > 0) {
        campos.push({
            id: "#txtIdTipoCalidadSoliGCS_Mac",
            descripcion: "CALIDAD_SOLICITANTE"
        });
        var idTipoCalidadSolicitante = $("#txtIdTipoCalidadSoliGCS_Mac").val();
    //        if(idTipoCalidadSolicitante==4){
    //            campos.push({
    //                id:"#txtOtroTipoCalidadSoliGCS_Mac", 
    //                descripcion:"ESPECIFIQUE_OTRO_CALIDAD_SOLICITANTE"
    //            });
    //        }
    }
    salida = evaluarCamposVacios(campos);
    if ($.trim(salida).length != 0) {
        setMensaje("#mensajeGCS_Mac", "CAMPOS FALTANTES EN SOLICITANTE: " + salida, 3);
        return;
    }
    var tieneSeleccionados = tieneElementosSeleccGCS_Mac();
    if (tieneSeleccionados == false) {
        setMensaje("#mensajeGCS_Mac", "DEBE SELECCIONAR AL MENOS UN RECIBO DE LA TABLA Y CALCULAR LOS MONTOS A CANCELAR ", 3);
        return;
    }

    if (!$(".checkCateGCS_Mac").is(":checked")) {
        gotoHead();
        $("#mensajeGCS_Mac").html("<span class='lbFracaso'> DEBE SELECCIONAR AL MENOS UNA CATEGOR&Iacute;A</span>");
        return;
    }
    var valeInicial = isNumeric($("#lblSaldoGCS_Mac").html());
    if (valeInicial === false) {
        setMensaje("#mensajeGCS_Mac", "DEBE CALCULAR IMPORTES", 3);
        return;
    }

    var flagAutorizaCuotaInicial = $("#txtHHFlagAutorizaCuotaInicialGCS_Mac").val() === "true" ? true : false;
    var flagAutorizaNumeroCuotas = $("#txtHHFlagAutorizaNumeroCuotasGCS_Mac").val() === "true" ? true : false;
    var montoInicialMinimo = Number($("#lblMinInicialGCS_Mac").html());
    var montoInicial = Number($("#txtMontoInicialGCS_Mac").val());
    var cantidadMaxCuotas = Number($("#lblMaxCuotasGCS_Mac").html());
    var cantidadCuotas = Number($("#lblNumCuotasGCS_Mac").html());
    var msje = "", campoFoco = "";
    if (!flagAutorizaCuotaInicial) {
        if (montoInicial < montoInicialMinimo) {
            msje = "CUOTA INICIAL " + $("#txtMontoInicialGCS_Mac").val();
            campoFoco = "#txtMontoInicialGCS_Mac";
        }
    }
    if (!flagAutorizaNumeroCuotas) {
        if (cantidadMaxCuotas < cantidadCuotas) {
            msje += msje == "" ? "N\xDAMERO DE CUOTAS " + cantidadCuotas : " Y N\xDAMERO DE CUOTAS " + cantidadCuotas;
            campoFoco = campoFoco == "" ? "#txtNumCuotasGCS_Mac" : campoFoco;
        }
    }
    if ($.trim(msje).length > 0) {
        setMensaje("#mensajeGCS_Mac", "NO EST\xC1 AUTORIZADO PARA GENERAR CONVENIO CON " + msje, 3);
        $(campoFoco).focus();
        return;
    }

    if(existenServiciosSelAFacturarGCS_Mac()){
        console.log("EXISTEN SERVICIOS A FACTURAR");
        if(facturacionServiciosDone===false){
            $("#tabsGeneConveGCS_Mac").tabs({
                selected :1
            });
            setMensaje("#mensajeGCS_Mac", "FACTURE PRIMERO LOS SERVICIOS", 3);
            return;
        }        
    } 
            
    $("#dialog-registrarConvenioGCS_Mac").dialog("open");
}

function generarInicialGCS_Mac() {
    var tieneSeleccionados = tieneElementosSeleccGCS_Mac();
    $("#btnObtenerImportesGCS_Mac").blur();
    if (tieneSeleccionados == true) {
        obtenerParametrosGCS_Mac();
    //            cantCuotas = Number(cantCuotas);
    //            var monto = Number($("#txtMontoAConvenirTGCS_Mac").html());
    //            var plazo = monto - 10;
    //            var cuota = Number(plazo / cantCuotas).toFixed(2);
    //            $("#txtInicialGCS_Mac").html("10.00");
    //            $("#txtPlazoGCS_Mac").html(plazo);  
    //            $("#txtCuotasGCS_Mac").html(cantCuotas);
    //            $("#txtMontoCuotaGCS_Mac").html(cuota); 
    //            setMensaje("#mensajeGCS_Mac", "", 1);

    } else {
        setMensaje("#mensajeGCS_Mac", "DEBE SELECCIONAR AL MENOS UN RECIBO DE LA TABLA", 3);

    }
}

function obtenerParametrosGCS_Mac() {
    var dataPost = {
        id_categoria: $("#txtIdCategoriaGCS_Mac").val(),
        nro_recbos: $("#lblCantRecibosGCS_Mac").html(),
        flag_permite_un_recibo: $("#txtHHFlagPermiteUnReciboGCS_Mac").val() == "true" ? true : false,
        total_deuda: $("#lblMontoAConvenirTGCS_Mac").html()
    };
    var exito = false;
    ajaxGeneral("buscarDetalleCartera.htm", dataPost, function() {
        setMensaje("#mensajeGCS_Mac", "CALCULANDO IMPORTES...", 1);
        adcoui("#btnObtenerImportesGCS_Mac", false);
    }, function(datar) {
        ejecutarSuccessDefault(datar, function(mensaje, data) {
            var datare = JSON.parse(data);
            exito = true;
            setMensaje("#mensajeGCS_Mac", mensaje, 2);
            asignarParametrosGCS_Mac(datare);
            adcoui("#btnRegistrarGCS_Mac", true);

        }, function(mensaje) {
            setMensaje("#mensajeGCS_Mac", mensaje, 3);
        }, function(mensaje) {
            setMensaje("#mensajeGCS_Mac", mensaje, 3);
        });
    }, function(a, b, error) {
        setMensaje("#mensajeGCS_Mac", error, 4);
    }, function() {
        adcoui("#btnObtenerImportesGCS_Mac", true);
        habilitarParametrosGCS_Mac(exito);
        if (exito == true) {
            $("#txtMontoInicialGCS_Mac").focus();
        }
    });
}

function evaluarCambioCuotaInicial() {
    setMensaje("#mensajeParametrosGCS_Mac", "", 1);
    var flagAutorizaCuotaInicial = $("#txtHHFlagAutorizaCuotaInicialGCS_Mac").val() === "true" ? true : false;
    var montoInicialMinimo = $("#lblMinInicialGCS_Mac").html();
    var totalRecibos = $("#lblMontoAConvenirTGCS_Mac").html();
    var montoInicial = Number($("#txtMontoInicialGCS_Mac").val());
    if (montoInicialMinimo.length == 0) {
        setMensaje("#mensajeParametrosGCS_Mac", "DEBE INGRESAR EL MONTO INICIAL", 3, true);
        limpiarDatosGeneradosGCS_Mac();
        return;
    }
    montoInicialMinimo = Number(montoInicialMinimo);
    totalRecibos = Number(totalRecibos);

    if (flagAutorizaCuotaInicial) {
        if (montoInicial <= 0) {
            setMensaje("#mensajeParametrosGCS_Mac", "MONTO INICIAL DEBE SER MAYOR QUE CERO", 3, true);
            return;
        }
    } else {
        if (montoInicialMinimo - montoInicial > 0) {
            setMensaje("#mensajeParametrosGCS_Mac", "RESPETAR EL MONTO MINIMO DE INICIAL", 3, true);
        }
    }

    if ((totalRecibos - montoInicial) < 0) {
        setMensaje("#mensajeParametrosGCS_Mac", "EL MONTO INICIAL DEBE SER MENOR A " + totalRecibos.toFixed(2), 3, true);
        limpiarDatosGeneradosGCS_Mac();
        return;
    }
    $("#txtMontoInicialGCS_Mac").val(montoInicial.toFixed(2));
    calcularEvaluarMontosGCS_Mac(false);
}

function evaluarCambioNumeroCuotas() {
    setMensaje("#mensajeParametrosGCS_Mac", "", 1);
    var flagAutorizaNumeroCuotas = $("#txtHHFlagAutorizaNumeroCuotasGCS_Mac").val() === "true" ? true : false;
    var cantidadMaxCuotas = $("#lblMaxCuotasGCS_Mac").html();
    if (cantidadMaxCuotas.length == 0) {
        setMensaje("#mensajeParametrosGCS_Mac", "DEBE INGRESAR LA CANTIDAD DE CUOTAS", 3, true);
        limpiarDatosGeneradosGCS_Mac();
        return;
    }

    var cantidadCuotas = Number($("#txtNumCuotasGCS_Mac").val());

    if (flagAutorizaNumeroCuotas) {
        if (cantidadCuotas <= 0) {
            setMensaje("#mensajeParametrosGCS_Mac", "CANTIDAD DE CUOTAS DEBE SER MAYOR QUE CERO", 3, true);
            return;
        }
    } else {
        if ((cantidadMaxCuotas - cantidadCuotas) < 0) {
            setMensaje("#mensajeParametrosGCS_Mac", "RESPETAR LA CANTIDAD DE CUOTAS", 3, true);
        } else {
            if (cantidadCuotas <= 0) {
                setMensaje("#mensajeParametrosGCS_Mac", "CANTIDAD DE CUOTAS DEBE SER MAYOR QUE CERO", 3, true);
                $("#txtNumCuotasGCS_Mac").val("");
                return;
            }
        }
    }
    calcularEvaluarMontosGCS_Mac(false);
}
function evaluarCambioCuotaFija() {
    var flagAutorizaCuotaInicial = $("#txtHHFlagAutorizaCuotaInicialGCS_Mac").val() === "true" ? true : false;
    var montoInicialMinimo = $("#lblMinInicialGCS_Mac").html();
    var totalRecibos = $("#lblMontoAConvenirTGCS_Mac").html();
    var montoInicial = Number($("#txtMontoInicialGCS_Mac").val());
    if (montoInicialMinimo.length == 0) {
        setMensaje("#mensajeParametrosGCS_Mac", "DEBE INGRESAR EL MONTO INICIAL", 3, true);
        limpiarDatosGeneradosGCS_Mac();
        return;
    }
    montoInicialMinimo = Number(montoInicialMinimo);
    totalRecibos = Number(totalRecibos);

    if (flagAutorizaCuotaInicial) {
        if (montoInicial <= 0) {
            setMensaje("#mensajeParametrosGCS_Mac", "MONTO INICIAL DEBE SER MAYOR QUE CERO", 3, true);
            return;
        }
    } else {
        if (montoInicialMinimo - montoInicial > 0) {
            setMensaje("#mensajeParametrosGCS_Mac", "RESPETAR EL MONTO MINIMO DE INICIAL", 3, true);
        }
    }

    if ((totalRecibos - montoInicial) < 0) {
        setMensaje("#mensajeParametrosGCS_Mac", "EL MONTO INICIAL DEBE SER MENOR A " + totalRecibos.toFixed(2), 3, true);
        limpiarDatosGeneradosGCS_Mac();
        return;
    }
    var sinValor = 0.00;
    if (!isNaN($("#txtCuotaFijaGCS_Mac").val()) && $("#txtCuotaFijaGCS_Mac").val() > sinValor) {
        var cuotaFija = Number($("#txtCuotaFijaGCS_Mac").val());
        $("#txtCuotaFijaGCS_Mac").val(cuotaFija.toFixed(2));
        calcularEvaluarMontosGCS_Mac(true);
    }

}
function calcularEvaluarMontosGCS_Mac(flag) {
    var montoAConvenir = Number($("#lblMontoAConvenirTGCS_Mac").html());
    var cuotaInicial = Number($("#txtMontoInicialGCS_Mac").val());
    var saldo = Number(montoAConvenir - cuotaInicial);
    if (flag) { //CALCULA NUMERO DE CUOTAS A PARTIR DE  CUOTA FIJA
        var cuotaFija = Number($("#txtCuotaFijaGCS_Mac").val());        
        var numCuotasCalcular = redondea(calcularNumCuotasConvenio_SISGECO(saldo, Number(cuotaFija), Number(V_TAM_CONV_CONSIDERAR)), 2);

        $("#lblMontoInicialGCS_Mac").html(cuotaInicial.toFixed(2));
        $("#lblSaldoGCS_Mac").html(saldo.toFixed(2));
        $("#lblNumCuotasGCS_Mac").html(numCuotasCalcular);
        $("#lblMontoCuotaGCS_Mac").html(cuotaFija.toFixed(2));
    } else {// CALCULA CUOTA FIJA
        var numCuotas = Number($("#txtNumCuotasGCS_Mac").val());
        var montoCuotas = Number(redondea(calcularCuotaFijaConvenio_SISGECO(saldo, Number(numCuotas), Number(V_TAM_CONV_CONSIDERAR)), 2));//Number(saldo/numCuotas);

        $("#lblMontoInicialGCS_Mac").html(cuotaInicial.toFixed(2));
        $("#lblSaldoGCS_Mac").html(saldo.toFixed(2));
        $("#lblNumCuotasGCS_Mac").html(numCuotas);
        $("#lblMontoCuotaGCS_Mac").html(montoCuotas.toFixed(2));
    }


}

function limpiarDatosGeneradosGCS_Mac() {
    $("#lblSaldoGCS_Mac").html("POR GENERAR");
    $("#lblMontoInicialGCS_Mac").html("POR GENERAR");
    $("#lblNumCuotasGCS_Mac").html("POR GENERAR");
    $("#lblMontoCuotaGCS_Mac").html("POR GENERAR");
}

function limpiarDatosParametrosGCS_Mac() {
    setMensaje("#mensajeParametrosGCS_Mac", "", 1);
    $("#lblTasaGCS_Mac").html("POR GENERAR");
    $("#lblMinInicialGCS_Mac").html("POR GENERAR");
    $("#lblMaxCuotasGCS_Mac").html("POR GENERAR");
    $("#txtMontoInicialGCS_Mac").val("0.00");
    $("#txtNumCuotasGCS_Mac").val("0");
    limpiarDatosGeneradosGCS_Mac();
}

function habilitarParametrosGCS_Mac(habilitado) {
    adco("#txtMontoInicialGCS_Mac", habilitado);
    adco("#txtNumCuotasGCS_Mac", habilitado);
    var v = $(tablaGCS_Mac).getColProp('sel');
    v.editable = !habilitado;
    v.disabled = habilitado;
    $(tablaGCS_Mac).setColProp('sel', {
        editoptions: v
    });
//    editoptions
//    adcoui("#btnCancelarMontos_GCS_Mac", habilitado);
//    adcoui("#btnObtenerImportesGCS_Mac", !habilitado);
}

function asignarParametrosGCS_Mac(datare) {
    var montoAConvenir = Number($("#lblMontoAConvenirTGCS_Mac").html());
    var tasa = Number(V_TAM_CONV_BD*100).toFixed(2);
    var cuotaInicialMinima = datare.cuotaInicialMinima;
    var numeroCuotasMaximo = datare.numeroCuotasMaximo;
    var minInicial = Number(cuotaInicialMinima * montoAConvenir).toFixed(2);
    $("#lblTasaGCS_Mac").html(tasa+"%");
    $("#lblMinInicialGCS_Mac").html(minInicial);
    $("#lblMaxCuotasGCS_Mac").html(numeroCuotasMaximo);
    $("#txtMontoInicialGCS_Mac").val(minInicial);
    $("#txtNumCuotasGCS_Mac").val(numeroCuotasMaximo);
}

function consultarConvenioGCS_Mac() {
    if ($.trim($("#btnConsultarGCS_Mac").attr("value")) == "NUEVO") {
        $(".claseCajasConsultaGCS_Mac").attr("disabled", false);
        $(".claseCajasConsultaGCS_Mac").val("");
        adcoui("#btnRegistrarGCS_Mac", false);
        $("#btnConsultarGCS_Mac").button({
            label: "CONSULTAR"
        });
        $("#btnConsultarGCS_Mac").attr("value", "CONSULTAR");
        limpiarValoresGCS_Mac();
        $('#tabsGeneConveGCS_Mac').tabs({
            selected: 0
        });
        $('#tabsGeneConveGCS_Mac').tabs({
            disabled: [1, 2]
        });
        $("#txtNumInscripcionGCS_Mac").focus();
        return;
    } else {
        var numInscripcion = $("#txtNumInscripcionGCS_Mac").val();
        var idTipoConvenio = $("#txtHIdTipoConvenioGCS_Mac").val();
        var idTipoSolicitanteConvenio = $("#txtIdTipoSolicitanteGCS_Mac").val();
        var eval = evaluarCamposVacios([
        {
            id: "#txtNumInscripcionGCS_Mac",
            descripcion: "N&Uacute;MERO_DE_INSCRIPCI&Oacute;N"
        }, {
            id: "#txtIdTipoSolicitanteGCS_Mac",
            descripcion: "TIPO_SOLICITANTE"
        }
        ]);

        if (eval.length != 0) {
            setMensaje("#mensajeGCS_Mac", "FALTAN CAMPOS: " + eval, 3);
            return;
        }


        $(".claseCajasConsultaGCS_Mac").attr("disabled", true);
        $("#btnConsultarGCS_Mac").button({
            label: "NUEVO"
        });
        $("#btnConsultarGCS_Mac").attr("value", "NUEVO");
        evaluarConvenioGCS_Mac(numInscripcion, idTipoConvenio, idTipoSolicitanteConvenio);
    }

}

function establecerDivTitularGCS_Mac(idTipoSolicitanteConvenio, cliente) {
    if (idTipoSolicitanteConvenio == 1 && cliente != null) {
        var tipoDoc = cliente.tbClientePK.idTipoDocumentoT;
        var numDoc = cliente.tbClientePK.idCliente;
        verificarTipoDocCliente(tipoDoc, "#txtDocSoliGCS_Mac", ".trPersonaSoliGCS_Mac", ".trInstitucionSoliGCS_Mac");
        asignarValorAC("#txtIdTipoDocSoliGCS_Mac", "#txtDescTipoDocSoliGCS_Mac", tipoDoc);
        $("#txtDocSoliGCS_Mac").val(numDoc);
        llenarDatosClienteGCS_Mac(cliente, tipoDoc);
        $(".clDocCliSoliISS_GCS_Mac").attr("disabled", true);
        $(".clDatCliSoliISS_GCS_Mac").attr("disabled", true);
        $("#txtNumInscripcionGCS_Mac").focus();
    } else {
        adcoui("#btnBuscarClienteSoliGCS_Mac", true);
        $(".clDocCliSoliISS_GCS_Mac").attr("disabled", false);
        $("#txtIdTipoFiliacionSoliGCS_Mac").attr("disabled", false);
        $("#txtMotivoGCS_Mac").attr("disabled", false);
        $("#txtIdTipoDocSoliGCS_Mac").focus();
    //saltoSiguiente("#btnBuscarClienteSoliGCS_Mac", "#txtIdTipoFiliacionSoliGCS_Mac");
    }
}

function evaluarConvenioGCS_Mac(numInscripcion, idTipoConvenio, idTipoSolicitanteConvenio) {
    var dataPost = {
        numInscripcion: numInscripcion,
        idTipoSolicitanteConvenio: idTipoSolicitanteConvenio
    };
    var exito = false;
    var url = "verificarDisponibilidadConvenio.htm";
    ajaxGeneral(url, dataPost, function() {
        adcoui("#btnConsultarGCS_Mac", false);
        adcoui("#btnRegistrarGCS_Mac", false);
        $(".trParaDecJur01").hide();
        $(".tdEspecifique").hide();
        $(".trParaDecJur02").hide();
        $("#lblOtroTipoCalidadSoliGCS_Mac").hide();
        $("#txtOtroTipoCalidadSoliGCS_Mac").hide();
        setMensaje("#mensajeGCS_Mac", "VERIFICANDO DISPONIBILIDAD...", 1);
        $(tablaServiciosGCS_Mac).clearGridData();
    }, function(datar) {
        ejecutarSuccessDefault(datar, function(mensaje, data) {
            exito = true;
            setMensaje("#mensajeGCS_Mac", mensaje, 2);
            var dat = JSON.parse(data);
            var header = dat.suministroHeader;
            var listaReciboFacturacion = dat.listaReciboFacturacion;
            var listaServiciosCortes = dat.listaServiciosCortes;
            var suministroCorte = dat.suministroHeader.toSuministroCorte;
            cantidadRecibosPendientes = listaReciboFacturacion.length;
            $('#tabsGeneConveGCS_Mac').tabs({
                disabled: false
            });
            $(".trParaDecJur02").show();
            if (idTipoSolicitanteConvenio != 1) {
                $(".trParaDecJur01").show();
                $(".clParaDecJur01").attr("disabled", true);
            }
            var cliente = dat.cliente;
            llenarCabeceraGCS_Mac(header);
            llenarTablasGCS(listaReciboFacturacion,suministroCorte,listaServiciosCortes);
            establecerDivTitularGCS_Mac(idTipoSolicitanteConvenio, cliente);
            actualizarMontoGCS_Mac();
            actualizarParametrosConvenioPorDeuda(dat.flagAutorizaCuotaInicial, dat.flagAutorizaNumeroCuotas, dat.flagPermiteUnRecibo);
            if (listaReciboFacturacion.length == 0) {
                setMensaje("#mensajeGCS_Mac", "SUMINISTRO NO PRESENTA RECIBOS PENDIENTES", 3);
            } else {
                llenarParametrosConvenioGCS_Mac(dat, idTipoConvenio, idTipoSolicitanteConvenio);
                adcoui("#btnObtenerImportesGCS_Mac", true);
            }
        }, function(mensaje) {
            setMensaje("#mensajeGCS_Mac", mensaje, 3);
        }, function(mensaje) {
            setMensaje("#mensajeGCS_Mac", mensaje, 4);
        });
    }, function(a, b, errorThrow) {
        setMensaje("#mensajeGCS_Mac", errorThrow, 4);
    }, function() {
        adcoui("#btnConsultarGCS_Mac", true);
        $("#txtNumInscripcionGCS_Mac").focus();
    });
}

function llenarParametrosConvenioGCS_Mac(data, idTipoConvenio, idTipoSolicitanteConvenio) {
    cargaDataAutoComp(data.listCategorias, "#txtIdCategoriaGCS_Mac", "#txtDescCategoriaGCS_Mac", "#btnObtenerImportesGCS_Mac");
    V_TAM_CONV_CONSIDERAR = V_TAM_CONV_BD;//asignarTAM_SegunCategoria(data.listCategorias, V_TAM_CONV_BD);//V_TAM_CONV_BD;
    if (data.listCategorias.length == 1) {
        asignarValorAC("#txtIdCategoriaGCS_Mac", "#txtDescCategoriaGCS_Mac", data.listCategorias[0].id, function(c) {
            adcoui("#btnObtenerImportesGCS_Mac", true);
            $("#btnObtenerImportesGCS_Mac").focus();
            $("#btnObtenerImportesGCS_Mac").click();
        });
    } else {
        $("#txtIdCategoriaGCS_Mac").focus();
    }
    asignarValorAC("#txtIdTipoCalidadSoliGCS_Mac", "#txtDescTipoCalidadSoliGCS_Mac", $("#txtIdTipoSolicitanteGCS_Mac").val());
    checkCategoriasSuministroGCS_Mac(data.listCategorias);
    $("#txtHIdTipoConvenioGCS_Mac").val(idTipoConvenio);
    $("#txtHIdTipoSolicitanteGCS_Mac").val(idTipoSolicitanteConvenio);
}
function checkCategoriasSuministroGCS_Mac(listCategorias) {
    for (var i in listCategorias) {
        var idCategoria = listCategorias[i].id.toString();
        switch (idCategoria) {
            case CATEGORIA.DOMESTICA_1:
                $("#chk_cate_dom1GCS_Mac").attr("checked", true);
                break;
            case CATEGORIA.DOMESTICA_2:
                $("#chk_cate_dom2GCS_Mac").attr("checked", true);
                break;
            case CATEGORIA.COMERCIAL:
                $("#chk_cate_comerGCS_Mac").attr("checked", true);
                break;
            case CATEGORIA.INDUSTRIAL:
                $("#chk_cate_induGCS_Mac").attr("checked", true);
                break;
            case CATEGORIA.ESTATAL:
                $("#chk_cate_estaGCS_Mac").attr("checked", true);
                break;
            case CATEGORIA.SOCIAL:
                $("#chk_cate_sociGCS_Mac").attr("checked", true);
                break;
        }
    }
}
function llenarTablasGCS(recibos, suministroCorte, listaServiciosCortes) {
    //Tabla de Recibos
    for (var i in recibos) {
//        if (recibos[i].reciboPreferencia == "1" || recibos[i].reciboPreferencia == "2"|| recibos[i].reciboPreferencia == "4") {//rf o rc o nota de cobranza
            recibos[i].id = recibos[i].idCorrRecFac;
            recibos[i].montoTotal = Number(recibos[i].montoTotal).toFixed(2);
            recibos[i].montoPendiente = Number(recibos[i].montoPendiente).toFixed(2);
//        } else if (recibos[i].reciboPreferencia == "3") { //nota
//            recibos[i].id = recibos[i].idCorrRecFac;
//            recibos[i].montoTotal = Number(recibos[i].montoTotalNota).toFixed(2);
//            recibos[i].montoPendiente = Number(recibos[i].montoPendienteNota).toFixed(2);
//        }
        recibos[i].estado = recibos[i].descEstadoReciboT;
        recibos[i].periodoFact = recibos[i].anioFacturacion + "-" + (recibos[i].mesFacturacion < 10 ? "0" + recibos[i].mesFacturacion : recibos[i].mesFacturacion);
        recibos[i].sel = "SI";
    }
    var cant = recibos.length - 1;
    $(tablaGCS_Mac).setDataJQrid(recibos);
    $(tablaGCS_Mac).setSelection(cant, true);
    //Tabla de cargos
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
                    objetoServiciosCortes.sel = "SI" ;
                    break;                    
                case SERVICIOS.SERVICIO_REAPERTURA_CONEXION_AGUA_POTABLE:
                    objetoServiciosCortes.sel =  "NO";
                    break;
                default:
                    objetoServiciosCortes.sel =  "SI";
            }       
            serviciosCortesACobrar.push(objetoServiciosCortes);
        }
        $(tablaServiciosGCS_Mac).setDataJQrid(serviciosCortesACobrar);        
        $(tablaServiciosGCS_Mac).attr('disabled', true); 
        $("#btnFacturarServiciosGCS_Mac").button('option','disabled',false);
    }else{
        $("#btnFacturarServiciosGCS_Mac").button('option','disabled',true);
    }   
}

function actualizarMontoGCS_Mac() {
    var montoTotal = 0.00;
    var listaRecibos = $(tablaGCS_Mac).getGridParam('data');
    var cantSel = 0;

    for (var i in listaRecibos) {
        if (listaRecibos[i].sel == "SI") {
            montoTotal = parseFloat(montoTotal) + parseFloat(listaRecibos[i].montoPendiente);
            cantSel++;
        }
    }
    montoTotal = Number(montoTotal).toFixed(2);
    $("#txtMontoAConvenirGCS_Mac").html(montoTotal);
    $("#lblMontoAConvenirTGCS_Mac").html(montoTotal);
    $("#lblCantRecibosGCS_Mac").html(cantSel);
}
function actualizarMontoPorCargoGCS_Mac() {
    var montoTotal = $("#txtMontoAConvenirGCS_Mac").html();
    var listaCargos = $(tablaServiciosGCS_Mac).getGridParam('data');

    for (var i in listaCargos) {
        if (listaCargos[i].sel == "SI")
            montoTotal = parseFloat(montoTotal) + parseFloat(listaCargos[i].monto);
    }
    montoTotal = Number(montoTotal).toFixed(2);
    $("#txtMontoAConvenirGCS_Mac").html(montoTotal);
    $("#lblMontoAConvenirTGCS_Mac").html(montoTotal);
}

function llenarCabeceraGCS_Mac(header) {
    $("#txtHNumInscripcionGCS_Mac").html(header.numInscripcion);
    $("#txtHDescTipoConvenioGCS_Mac").html("POR DEUDA");
    $("#txtHDescTipoSolicitanteGCS_Mac").html($("#txtDescTipoSolicitanteGCS_Mac").val());
    $("#txtHNombreGCS_Mac").html(header.nombreCliente);
    $("#txtHDirGCS_Mac").html(header.direccionPredio);
    $("#txtHCodCatGCS_Mac").html(header.codCatastral);
    $("#txtCorteProgramadoGCS_Mac").html(getValSiNo(header.toSuministroCorte.programadoACorte));
    $("#txtCorteEjecutadoGCS_Mac").html(getValSiNo(header.toSuministroCorte.corteEjecutado));
    $("#txtCorteFechaGCS_Mac").html(header.toSuministroCorte.fechaCorteEjecucion);
    $("#txtCorteSolicitaGCS_Mac").html(getValSiNo(header.toSuministroCorte.solicitudReapertura));

}

function getValSiNo(boo) {
    return boo === true ? "SI" : "NO";
}

function llenarDatosClienteGCS_Mac(cliente, tipoDoc) {
    $("#txtTelCellSoliGCS_Mac").val(cliente.celularCliente);
    $("#txtTelFijoSoliGCS_Mac").val(cliente.telefonoCliente);
    if (tipoDoc == "2") {
        $("#txtRazSocialSoliGCS_Mac").val(cliente.nombreCliente);
        $("#txtRazSocialSoliGCS_Mac").focus();
    }
    else {
        $("#txtNombresSoliGCS_Mac").val(cliente.nombreCliente);
        $("#txtApePatSoliGCS_Mac").val(cliente.apellidoPaterno);
        $("#txtApeMatSoliGCS_Mac").val(cliente.apellidoMaterno);
        $("#txtIdCompRegGCS_Mac").focus();
    }
}
function limpiarValoresGCS_Mac() {
    $(".clDocCliSoliISS_GCS_Mac").val("");
    $(".clDatCliSoliISS_GCS_Mac").val("");
    $(".clParaDecJur01").val("");
    $(".clDatCabecera_GCS_Mac").html("");        
    asignarValorAC("#txtIdTipoFiliacionSoliGCS_Mac", "#txtDescTipoFiliacionSoliGCS_Mac", "");
    $(".trParaDecJur01").hide();   
    $(tablaGCS_Mac).clearGridData();

}
function iniciarGCS_Mac(TAM) {
    $("#jspDatosAdicionalesGCS_Mac").hide();
    adcoui("#btnRegistrarGCS_Mac", false);
    adcoui("#btnDescargarGCS_Mac", false);
    adcoui("#btnImprimirNotaGCS_Mac", false);
    adcoui("#btnObtenerImportesGCS_Mac", false);
    adcoui("#btnCancelarMontos_GCS_Mac", false);
    adcoui("#btnConsultarGCS_Mac", true);
    adcoui("#btnBuscarClienteSoliGCS_Mac", false);
    $(".clDocCliSoliISS_GCS_Mac").attr("disabled", false);

    $("#txtNumInscripcionGCS_Mac").val("");
    $("#txtIdTipoConvenioGCS_Mac").val("1");
    $("#txtDescTipoConvenioGCS_Mac").val("");
    $("#txtIdTipoSolicitanteGCS_Mac").val("");
    $("#txtDescTipoSolicitanteGCS_Mac").val("");
    $(".clDocCliSoliISS_GCS_Mac").val("");
    $(".clDatCliSoliISS_GCS_Mac").val("");

    $(".trParaDecJur01").hide();
    $(".trParaDecJur02").hide();
    $(".tdEspecifique").hide();
    $("#lblOtroTipoCalidadSoliGCS_Mac").hide();
    $("#txtOtroTipoCalidadSoliGCS_Mac").hide();

    $("#txtHIdTipoConvenioGCS_Mac").val("1");
    $("#txtHIdTipoSolicitanteGCS_Mac").val("");
    $("#txtIdCategoriaGCS_Mac").val("");

    $("#txtHNumInscripcionGCS_Mac").html("");
    $("#txtHCodCatGCS_Mac").html("");
    $("#txtHNombreGCS_Mac").html("");
    $("#txtHDirGCS_Mac").html("");
    $("#txtHDescTipoConvenioGCS_Mac").html("");
    $("#txtHDescTipoSolicitanteGCS_Mac").html("");

    $("#txtDescCategoriaGCS_Mac").html("");
    $("#lblCantRecibosGCS_Mac").html("0");
    $("#txtMontoAConvenirGCS_Mac").html("0.00");
    $("#lblTasaGCS_Mac").html("POR GENERAR");

    limpiarDatosParametrosGCS_Mac();
    adco("#txtMontoInicialGCS_Mac", false);
    adco("#txtNumCuotasGCS_Mac", false);

    $("#txtHHNumConvenioGCS_Mac").val("");
    $(tablaGCS_Mac).clearGridData();
    gotoHead();
    V_TAM_CONV_BD = TAM;
    setMensaje("#mensajeGCS_Mac", "INGRESE NUMERO DE INSCRIPCION, TIPO DE CONVENIO Y SOLICITANTE", 1);
    $("#txtNumInscripcionGCS_Mac").focus();
}
function crearTablaServiciosGCS_Mac(){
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
        align:'center', 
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
            dataEvents:[dataEventsChkJqgrid(tablaServiciosGCS_Mac,{
                'cargo':'0',
                'descripcion':'',
                'monto':'',    
                'sel':''
            }, function(){
                //actualizarMontoPorCargoGCS_Mac()
                //                        $(tablaServiciosGCS_Mac).trigger('reloadGrid');
                ;
                }
                )]
        }
    }];
    var lastSel;
    jQuery(tablaServiciosGCS_Mac).jqGrid({        
        datatype: "local",
        url:"clientArray",
        cellsubmit:'clientArray',
        editurl:'clientArray',
        height: 'auto',
        width:520,
        rowNum:10,
        //rownumbers: true,
        colNames:c,
        scrollrows : true,
        colModel:cm,
        //pager: "#pListServiciosGCS_Mac",
        viewrecords: true,
        sortname: 'cargo',
        sortorder: 'asc',
        caption:"SERVICIOS A FACTURAR",
        onSelectRow: function(id){
            if(id && id!==lastSel){
                jQuery(tablaServiciosGCS_Mac).saveRow(lastSel,true,'clientArray');   
                jQuery(tablaServiciosGCS_Mac).editRow(id,true);
            }  
            lastSel=id;
        },
        beforeSelectRow: function(id, e) {
            //Para que no sea editable
            var corteEjecutado = $("#txtCorteEjecutadoGCS_Mac").html()==='SI';
            var esReapertura = id!==SERVICIOS.SERVICIO_CIERRE_SIMPLE_CONEXION_AGUA_POTABLE;
            console.log(esReapertura);
            return !esReapertura?!corteEjecutado:true;
        },
        shrinkToFit:false,
        pgbuttons: false,
        forceFit:false,
        pgtext: null    
    });         
    $(tablaServiciosGCS_Mac +" .ui-jqgrid .ui-jqgrid-bdiv").css({
        "position": "relative", 
        "margin": "0em" , 
        padding:"0" ,  
        "overflow-x":"hidden",  
        "overflow-y":"visible", 
        "text-align":"left"
    });
    $(tablaServiciosGCS_Mac).setSelection(9, false);
    $(tablaServiciosGCS_Mac).resetSelection(9);
    $.addBtnImprimir(tablaServiciosGCS_Mac);
//$("#gbox_listGCS_Mac").addClass("centro");
}
function crearTablaGCS_Mac() {
    var c = ['id', 'preferencia', 'Recibo', 'Tipo Documento', 'Estado', 'Periodo', 'Fecha Venc.', 'Monto', 'Monto Pend.', '&iquest;Select?'];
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
        align: 'left',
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
    }, {
        name: 'sel',
        index: 'sel',
        width: 50,
        align: 'center',
        editable: true,
        sortable: false,
        hidden: true,
        edittype: "checkbox",
        editoptions: {
            value: "SI:NO",
            dataEvents: [dataEventsChkJqgrid(tablaGCS_Mac, {
                'id': '0',
                'recibo': '',
                'estado': '',
                'periodoFact': '',
                'fechaVencimiento': '',
                'montoTotal': '',
                'montoPendiente': '',
                'sel': ''
            }, function() {
                actualizarMontoGCS_Mac();
            })]
        }
    }];
    var data = [];
    var lastSel;
    jQuery(tablaGCS_Mac).jqGrid({
        data: data,
        datatype: "local",
        url: "clientArray",
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        height: '140px',
        width: 685,
        rowNum: 100000,
        //        rownumbers: true,
        colNames: c,
        scrollrows: true,
        colModel: cm,
        pager: "#pListGCS_Mac",
        viewrecords: true,
        sortname: 'periodoFact',
        sortorder: 'asc',
        caption: "LISTADO DE RECIBOS",
        onSelectRow: function(id) {
            if (id && id !== lastSel) {
                jQuery(tablaGCS_Mac).saveRow(lastSel, true, 'clientArray');
                jQuery(tablaGCS_Mac).editRow(id, true);
            }
            lastSel = id;
        },
        shrinkToFit: false,
        pgbuttons: false,
        forceFit: false,
        pgtext: null
    });
    $(tablaGCS_Mac + " .ui-jqgrid .ui-jqgrid-bdiv").css({
        "position": "relative",
        "margin": "0em",
        padding: "0",
        "overflow-x": "hidden",
        "overflow-y": "visible",
        "text-align": "left"
    });
    $(tablaGCS_Mac).setSelection(9, false);
    $(tablaGCS_Mac).resetSelection(9);
    $.addBtnImprimir(tablaGCS_Mac);
    $("#gbox_listGCS_Mac").addClass("centro");
}
function actualizarParametrosConvenioPorDeuda(flagAutorizaCuotaInicial, flagAutorizaNumeroCuotas, flagPermiteUnRecibo) {
    $("#txtHHFlagAutorizaCuotaInicialGCS_Mac").val(flagAutorizaCuotaInicial);
    $("#txtHHFlagAutorizaNumeroCuotasGCS_Mac").val(flagAutorizaNumeroCuotas);
    $("#txtHHFlagPermiteUnReciboGCS_Mac").val(flagPermiteUnRecibo);
}

function facturarCorteReaperturaParaConvenioGCS_Mac(){
    var dataPost = getServiciosAFacturarGCS_Mac();
    ajaxGeneral("facturarCorteReaperturaParaConvenio.htm", dataPost, function() {
        setMensaje("#mensajeGCS_Mac", "FACTURANDO CARGOS...", 1);
        adcoui("#btnFacturarServiciosGCS_Mac", false);       
    }, function(datar) {
        ejecutarSuccessDefault(datar, function(mensaje, data) {
            setMensaje("#mensajeGCS_Mac", mensaje, 2);            
            facturacionServiciosDone=true;
            actualizarMontoPorCargoGCS_Mac();
            adcoui("#btnRegistrarGCS_Mac", true);
            cargaDinamicoComercial($("#idFlujoGCS_Mac").val(), "recargar", "#divPadreGCS_Mac",{
                numInscripcion:$("#txtNumInscripcionGCS_Mac").val(),
                tipoSolicitante:$("#txtIdTipoSolicitanteGCS_Mac").val()
            });
            
        }, function(mensaje) {
            setMensaje("#mensajeGCS_Mac", mensaje, 3);
            adcoui("#btnFacturarServiciosGCS_Mac", true);
            adcoui("#btnRegistrarGCS_Mac", false);
            facturacionServiciosDone=false;
        }, function(mensaje) {
            setMensaje("#mensajeGCS_Mac", mensaje, 3);
            adcoui("#btnFacturarServiciosGCS_Mac", true);
            adcoui("#btnRegistrarGCS_Mac", false);
            facturacionServiciosDone=false;
        });
    }, function(a, b, error) {
        setMensaje("#mensajeGCS_Mac", error, 4);
        adcoui("#btnFacturarServiciosGCS_Mac", true);
        adcoui("#btnRegistrarGCS_Mac", false);
        facturacionServiciosDone=false;
    }, function() {
        });
}

function getServiciosAFacturarGCS_Mac(){
    return {
        numInscripcion: $("#txtNumInscripcionGCS_Mac").val(),
        servicios: JSON.stringify(getListaServiciosAFacturarGCS_Mac())
    };
}

function getListaServiciosAFacturarGCS_Mac(){
    var listaServicios = $(tablaServiciosGCS_Mac).getGridParam('data');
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

function refrescarGCS_Mac(numInscripcion, tipoSolicitante){
    if($.trim(numInscripcion)!=''&&$.trim(tipoSolicitante)!=''){
        $("#txtNumInscripcionGCS_Mac").val(numInscripcion);
        asignarValorAC("#txtIdTipoSolicitanteGCS_Mac", "#txtDescTipoSolicitanteGCS_Mac",tipoSolicitante);
        $("#btnConsultarGCS_Mac").click();
        $("#tabsGeneConveGCS_Mac").tabs({
            selected: 1
        });
        $("#btnConsultarGCS_Mac").focus();
    }else{
        console.log("numInscripcion y/o tipoSolicitante vacios");
    }
}

function existenServiciosSelAFacturarGCS_Mac(){
    var servicios = $(tablaServiciosGCS_Mac).getGridParam('data');
    for(var i in servicios){
        if(servicios[i].sel === 'SI'){
            return true;
        }
    }
    return false;
}