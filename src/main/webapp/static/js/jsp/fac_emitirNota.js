var editarTablaEN_Fac = false;
var tipoReciboEN_Fac = "";
var montoTotalOriginalReciboEN_Fac;
function inicializar_fac_emitirNota() {
    crearComponentesEN_Fac();
    asignarEventosEN_Fac();
    iniciarEN_Fac();
    habilitarComponentesEN_Fac(false);
    $("#txtNumSolicitudEN_Fac").focus();
}

function iniciarEN_Fac() {
    $("#txtReciboEN_Fac").html("");
    $("#txtNumSolicitudEN_Fac").html("");
    $("#txtNumInscripcionEN_Fac").html("");
    $("#txtPeriodoEN_Fac").html("");
    $("#txtClienteEN_Fac").html("");
    $("#txtDireccionEN_Fac").html("");    
    $("#listDetalleEN_Fac").clearGridData();
    setMensaje("#mensajeEN_Fac", ($("#btnBuscarSolicitudEN_Fac").attr("value") == "BUSCAR" ? "INGRESE N\xDAMERO DE SOLICITUD DE REGULARIZACI\xD3N INTERNA DE CATASTRO, COBRANZA, FACTURACI\xD3N O MEDICI\xD3N" : "INGRESE RECIBO " + (valch("#chkFacturacionEN_Fac") ? "FACTURACI\xD3N" : "COLATERAL")), MSG.INFO);
    adcoui("#btnEmitirNotaEN_Fac", false);
    $("#lblResultadoEN_Fac").hide();
    $("#txtSerieEN_Fac").focus();
}

function crearComponentesEN_Fac() {
    $("#btnBuscarReciboEN_Fac").button();
    $("#btnImprimirReciboNotaEN_Fac").button();
    $("#btnEmitirNotaEN_Fac").button();
    $("#btnBuscarSolicitudEN_Fac").button();
    estilizaBoton("#btnBuscarReciboEN_Fac", BTN.BUSCAR);
    estilizaBoton("#btnEmitirNotaEN_Fac", BTN.ACEPTAR);
    estilizaBoton("#btnImprimirReciboNotaEN_Fac", BTN.IMPRIMIR);
    estilizaBoton("#btnBuscarSolicitudEN_Fac", BTN.BUSCAR);
    $("#btnImprimirReciboNotaEN_Fac").hide();
    crearDialogMensajeConfirmacion("#dialog-ConfirmaEmitirEN_Fac", null, function () {
        emitirNotaEN_Fac();
    },
            null, "\u00BF DESEA EMITIR LA NOTA?");
    crearTablaEN_Fac();
}

function habilitarComponentesEN_Fac(habilitados) {
    adco("#chkFacturacionEN_Fac", habilitados);
    adco("#chkColateralEN_Fac", habilitados);
    adco("#txtSerieEN_Fac", habilitados);
    adco("#txtNumRecEN_Fac", habilitados);
    adco("#txtCodVerEN_Fac", habilitados);
    adcoui("#btnBuscarReciboEN_Fac", habilitados);
}

function asignarEventosEN_Fac() {
    saltoSiguiente("#txtSerieEN_Fac", "#txtNumRecEN_Fac", 'num_car');
    saltoSiguiente("#txtNumRecEN_Fac", "#txtCodVerEN_Fac", 'num');
    saltoSiguiente("#txtCodVerEN_Fac", "#btnBuscarReciboEN_Fac", 'num');
    saltoSiguiente("#txtNumSolicitudEN_Fac", "#btnBuscarSolicitudEN_Fac");
    $("#chkColateralEN_Fac").click(function () {
        iniciarEN_Fac();
    });
    $("#chkFacturacionEN_Fac").click(function () {
        iniciarEN_Fac();
    });

    $("#btnBuscarReciboEN_Fac").click(function () {
        detallarReciboEN_Fac();
    });
    $("#btnEmitirNotaEN_Fac").click(function () {
        if ($.trim($("#txtNumInscripcionEN_Fac").html()) != $.trim($("#numInscripcionEN_Fac").val())) {
            setMensaje("#mensajeEN_Fac", "EL N\xDAMERO DE SUMINISTRO DE SOLICITUD NO COINCIDE CON N\xDAMERO DE SUMINISTRO DEL RECIBO", MSG.FRACASO);
            return;
        } else {
            var dataTmp = eval($("#listDetalleEN_Fac").getGridParam('data'));
            var hayDiferencia = false;
            $.each(dataTmp, function () {
                if (this.numServicio == P_TOT) {
                    hayDiferencia = (this.montoNota == "0.00" ? false : true);
                    return false;
                }
            });            
            if ($("#txtHResultadoNotaEN_Fac").val() === "2" && $("#hddFlagSolicitudDevolucionPago").val() === "true" ){
                setMensaje("#mensajeEN_Fac", "LA SOLICITUD " + $("#txtNumSolicitudEN_Fac").val() + " ES DE DEVOLUCION, LA NOTA A GENERAR DEBE SER NOTA DE CREDITO.", MSG.FRACASO);
                return;
            }
            var tieneContenidoMixto = contenidoMixtoParaNota(dataTmp);
            if (!hayDiferencia) {
                setMensaje("#mensajeEN_Fac", "EL MONTO TOTAL DE NOTA DEBE SER DIFERENTE DE 0 (CERO)", MSG.FRACASO);
                return;
            } else if (tieneContenidoMixto) {
                setMensaje("#mensajeEN_Fac", "LA NOTA NO PUEDE SER MIXTA. DEBE SER DE CR\xC9DITO O D\xC9BITO.", MSG.FRACASO);
                return;
            } else {
                setMensaje("#mensajeEN_Fac", "", MSG.INFO2);
                $("#dialog-ConfirmaEmitirEN_Fac").dialog("open");
            }                            
        }
    });
    $("#btnImprimirReciboNotaEN_Fac").click(function () {
        $("#mensajeEN_Fac").text("");
        var idCorrNota = $("#hddIdCorrNota").val();
        var idCorrNotaDevolucion = $("#hddIdCorrNotaDevolucion").val();
        if(idCorrNotaDevolucion === "") $.download('GenerarRep_Fact_Nota.htm', 'filename=reporte&format=pdf&id_corr_nota=' + idCorrNota, "btnImprimirReciboNotaEN_Fac", "mensajeEN_Fac", "GENERANDO NOTA ", "NOTA GENERADA SATISFACTORIAMENTE", "OCURRI&Oacute; UN ERROR EL GENERAR NOTA");
        else{
            var urlsData = [{url: 'GenerarRep_Fact_Nota.htm', data: 'filename=reporte&format=pdf&id_corr_nota=' + idCorrNotaDevolucion}, {url: 'GenerarRep_Fact_Nota.htm', data: 'filename=reporte&format=pdf&id_corr_nota=' + idCorrNota}];
            $.downloadVarios(urlsData, "btnImprimirReciboNotaEN_Fac", "mensajeEN_Fac", "GENERANDO NOTA ", "NOTA GENERADA SATISFACTORIAMENTE", "OCURRI&Oacute; UN ERROR EL GENERAR NOTA");
        }        
    });
    $("#btnBuscarSolicitudEN_Fac").click(function () {
        if ($("#btnBuscarSolicitudEN_Fac").attr("value") == "BUSCAR") {
            setMensaje("#mensajeEN_Fac", "", "");
            if ($("#txtNumSolicitudEN_Fac").val().length == 0) {
                setMensaje("#mensajeEN_Fac", "INGRESE N\xDAMERO DE SOLICITUD", 3);
                $("#txtNumSolicitudEN_Fac").focus();
                return;
            } else {
                buscarSolicitudEN_Fac();
            }
        } else {
            habilitarBusquedaSolicitudEN_Fac(true);
            iniciarEN_Fac();
            habilitarComponentesEN_Fac(false);
            $("#txtNumSolicitudEN_Fac").select();
            $("#txtNumSolicitudEN_Fac").focus();
            $("#txtFechaCanceladoEN_Fac").html("");
            $("#txtServicioSolicitadoEN_Fac").html("");
            setMensaje("#mensajeEN_Fac", "INGRESE N\xDAMERO DE SOLICITUD DE REGULARIZACI\xD3N INTERNA DE CATASTRO, COBRANZA, FACTURACI\xD3N O MEDICI\xD3N", MSG.INFO);
        }
    });
}

function habilitarBusquedaSolicitudEN_Fac(habilitar) {
    adco("#txtNumSolicitudEN_Fac", habilitar);
    $("#btnBuscarSolicitudEN_Fac").attr("value", (habilitar ? "BUSCAR" : "NUEVO"));
}

function buscarSolicitudEN_Fac() {
    var exito = false;
    ajaxGeneral("buscarSolicitudServicioByNumSolicitud.htm", {
        numSolicitud: $.trim($("#txtNumSolicitudEN_Fac").val())
    }, function () {
        setMensaje("#mensajeEN_Fac", "BUSCANDO SOLICITUD N\xB0 " + $("#txtNumSolicitudEN_Fac").val() + " ...", 1);
        adcoui("#btnBuscarSolicitudEN_Fac", false);
        habilitarComponentesEN_Fac(false);
        $("#numInscripcionEN_Fac").val("");
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            exito = true;
            $("#mensajeEN_Fac").html(mensaje);
            var objetoSolicitud = JSON.parse(datare);
            $("#numInscripcionEN_Fac").val(objetoSolicitud.numInscripcion);            
            setMensaje("#mensajeEN_Fac", "INGRESE RECIBO " + (valch("#chkFacturacionEN_Fac") ? "FACTURACI\xD3N" : "COLATERAL"), MSG.INFO);
            $("#txtServicioSolicitadoEN_Fac").html(objetoSolicitud.servicioSolicitado);            
            $("#hddFlagSolicitudDevolucionPago").val(objetoSolicitud.flagSolicitudDevolucionPago);
        }, function (mensaje) {
            $("#mensajeEN_Fac").html(mensaje);
            $("#txtNumSolicitudEN_Fac").focus();
        }, function (mensaje) {
            $("#mensajeEN_Fac").html(mensaje);
            $("#txtNumSolicitudEN_Fac").focus();
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeEN_Fac").html(mensaje);
    }, function () {
        adcoui("#btnBuscarSolicitudEN_Fac", true);
        habilitarComponentesEN_Fac(exito);
        habilitarBusquedaSolicitudEN_Fac(!exito);
    });
}

function crearTablaEN_Fac() {
    var lastSel;
    var boo = false;
    var tabla = "#listDetalleEN_Fac";
    jQuery(tabla).jqGrid({
        datatype: "local",
        height: 'auto',
        width: '700',
        rowNum: 500,
        rowList: [500],
        colNames: ['Id Concepto', 'Id Concepto', 'Descripcion', 'Descripcion', 'Monto Original', 'Nuevo Monto', 'IMPONIBLE', 'idCorrRecFac', 'Monto Nota'],
        colModel: [
            {name: 'idConcepto', index: 'idConcepto', width: 1, align: "center", sorttype: "int", sortable: false},
            {name: 'numServicio', index: 'numServicio', width: 1, sorttype: "int", align: "center", sortable: false, key: true, hidden: true},
            {name: 'descripcionConcepto', index: 'descripcionConcepto', width: 3, align: "left", sortable: false, hidden: true},
            {name: 'descripcionServicio', index: 'descripcionServicio', width: 3, align: "left", sortable: false},            
            {name: 'monto', index: 'monto', width: 1, align: "right", sortable: false, formatter: 'number'},
            {name: 'nuevoMonto', index: 'nuevoMonto', width: 1, align: "right", sortable: false, editable: true,
                editrules: {
                    number: true,
                    required: true,
                    integer: false,
                    minValue: 0
                },
                editoptions: {
                    dataEvents: [
                        {
                            type: 'keydown',
                            fn: function (e) {
                                var p = permiteOnkeyDown(e, "num");
                                if (p && (e.keyCode ? e.keyCode : e.which) === 13) {
                                    jQuery(tabla).saveRow(lastSel, true, 'clientArray');
                                    actualizarMontosEN_Fac();
                                }
                                return p;
                            }
                        }, {
                            type: 'blur',
                            fn: function (e) {
                                jQuery(tabla).saveRow(lastSel, true, 'clientArray');
                                actualizarMontosEN_Fac();
                            }
                        }
                    ]
                },
                formatter: 'number'
            },
            {name: 'imponible', index: 'imponible', sortable: false, width: 1, align: "right", hidden: true},
            {name: 'idCorrRecFac', index: 'idCorrRecFac', hidden: true},
            {name: 'montoNota', index: 'montoNota', width: 1, align: "right", sortable: false, formatter: 'number'}
        ],
        viewrecords: true,
        loadtext: 'cargando',
        emptyrecords: 'No hay resultados',
        onSelectRow: function (id) {
            var idConceptoSeleccionado = jQuery('#listDetalleEN_Fac').getCell(id, "idConcepto");
            idConceptoSeleccionado = idConceptoSeleccionado>0 ? idConceptoSeleccionado : id;
            //console.log("onSelectRow ==> id: " +id+ ", editarTablaEN_Fac: " + editarTablaEN_Fac +", idConceptoSeleccionado: " +idConceptoSeleccionado);            
            if (!editarTablaEN_Fac) {
                return;
            }
//            var servicios = $(tabla).getGridParam("data");            
//            for(var i in servicios){                                  
//                if(id==servicios[i].numServicio && !esConceptoParaRefacturar(servicios[i].numServicio)){            
            if (!esConceptoParaRefacturar(idConceptoSeleccionado) && (tipoReciboEN_Fac === "FACTURACION" || (tipoReciboEN_Fac === "COLATERAL" && idConceptoSeleccionado !== 3))) {
                return;
            }            
            //console.log("id: " + id + ". "+ " rowdata: " + rowdata.idConcepto);
            if ((id && id !== lastSel) || !boo) {
                jQuery(tabla).saveRow(lastSel, true, 'clientArray');
                jQuery(tabla).editRow(id, true);
                boo = false;
            }
            lastSel = id;
        },
        afterInsertRow: function (rowid, rowdata, rowelem) {
            //console.log("afterInsertRow ==> " + "rowid: " + rowid + " rowdata: " + rowdata.idConcepto);
            var idConceptoInsert = rowdata.idConcepto>0 ? rowdata.idConcepto : rowid;
            if (!esConceptoParaRefacturar(idConceptoInsert)) {
                //console.log("!esConceptoParaRefacturar");
                var color = 'rgb(255,255,120)';
                if (rowid === P_DIF) {
                    color = 'rgb(119,187,255)';
                    $("#" + rowid).find('td').each(function (i) {
                        $(this).css('display', 'none');
                    });
                }
                if (rowid === P_TOT) {
                    color = 'rgb(119,187,255)';
                    $("#" + rowid).find('td').each(function (i) {
                        switch (i) {
                            case 3:
                            case 4:
                            case 7:
                                $(this).css('font-weight', 'bold');
                                $(this).css('font-size', '13px');
                                break;
                        }
                    });
                }
                $("#" + rowid).find('td').each(function (i) {
                    $(this).parent().css('background', color);
                });
            }
        },
        caption: "DETALLES DEL RECIBO"
    });
    $.addBtnImprimir(tabla);
}

function ordenarDataEN_Fac(conceptos) {
    conceptos.sort(compareDetalleRecibo_Fac);
    $("#listDetalleEN_Fac").jqGrid('setGridParam', {
        data: conceptos
    });
    $("#listDetalleEN_Fac").trigger('reloadGrid');
}

function actualizarMontosEN_Fac(totalesIguales) {
    var tabla = "#listDetalleEN_Fac";
    var servicios = $(tabla).getGridParam("data");
    var montoImponibleOriginal = Number(0);
    var montoImponible = Number(0);
    var montoNoImponible = Number(0);
    var igvUtilizado = Number(0);
    var montoIGV = Number(0);
    var redondeoOriginal = Number(0);

    for (var i in servicios) {
        if (servicios[i].numServicio === P_TOT || !servicios[i].imponible) {
            if (servicios[i].numServicio === P_IGV) {
                montoIGV = Number(servicios[i].monto);
                continue;
            }
            if (servicios[i].numServicio === P_RED) {
                redondeoOriginal = Number(servicios[i].monto);
                continue;
            }
            continue;
        }
        montoImponibleOriginal += Number(servicios[i].monto);
    }
    
    if(montoImponibleOriginal > 0) {
        igvUtilizado = Number((montoIGV / montoImponibleOriginal) * 100).toFixed(0);
    } else {
        igvUtilizado = igvUtilizado.toFixed(0);
    }
    
    for (var i in servicios) {
        if (servicios[i].numServicio === P_TOT || !servicios[i].imponible) {
            if (servicios[i].numServicio !== P_DIF && servicios[i].numServicio !== P_IGV && servicios[i].numServicio !== P_RED && servicios[i].numServicio !== P_TOT) {
                montoNoImponible += Number(servicios[i].nuevoMonto);
                continue;
            }
            continue;
        }
        montoImponible += Number(servicios[i].nuevoMonto);
    }
    montoImponible = montoImponible.toFixed(2);
    montoNoImponible = montoNoImponible.toFixed(2);
    montoIGV = Number(montoImponible * igvUtilizado / 100).toFixed(2);
    

    var totalFull = Number(parseFloat(montoNoImponible.valueOf()) + parseFloat(montoImponible.valueOf()) + parseFloat(montoIGV.valueOf())).toFixed(2);
    var montoTotalFueRedondeadoConCircularAnterior = esMontoTotalConRedondeoAnterior(montoTotalOriginalReciboEN_Fac);
    var total;
    if(montoTotalFueRedondeadoConCircularAnterior){
        total = redondeaMontoCircularAnterior(totalFull);
    }else{
        total = redondeaMonto(totalFull);
    }
    var redondeo = Number(totalFull - total).toFixed(2);
    $(tabla).setCell(P_IGV, 'nuevoMonto', montoIGV);
    $(tabla).setCell(P_RED, 'nuevoMonto', isNumeric(redondeo) ? redondeo : 0);//Para cuando no tiene montos imponibles
    $(tabla).setCell(P_TOT, 'nuevoMonto', total);
    if (totalesIguales !== undefined && totalesIguales) {
        $(tabla).setCell(P_TOT, 'monto', total);
        $(tabla).setCell(P_RED, 'monto', Math.abs(redondeoOriginal));
        $(tabla).setCell(P_DIF, 'nuevoMonto', 0);
        $(tabla).setCell(P_DIF, 'monto', null, 0);
    }
    var totalOriginal = $(tabla).getCell(P_TOT, 'monto');
    var dif = Number(total - totalOriginal).toFixed(2);
    $("#lblResultadoEN_Fac").html("SE GENERAR&Aacute; UNA ");
    if (dif > 0) {
        $("#lblResultadoEN_Fac").show();
        $("#lblResultadoNotaEN_Fac").html("NOTA DE DEBITO");
        $("#txtHResultadoNotaEN_Fac").val("2");
        $(tabla).setCell(P_DIF, 'nuevoMonto', dif);
    } else if (dif < 0) {
        $("#lblResultadoEN_Fac").show();
        $("#lblResultadoNotaEN_Fac").html("NOTA DE CREDITO");
        $("#txtHResultadoNotaEN_Fac").val("1");
        $(tabla).setCell(P_DIF, 'nuevoMonto', dif);
    } else {
        $("#lblResultadoEN_Fac").show();
        $("#txtHResultadoNotaEN_Fac").val("0");
        $("#lblResultadoNotaEN_Fac").html("---");
        $(tabla).setCell(P_DIF, 'nuevoMonto', 0);
    }
    // AGREGANDO CALCULO PARA LA NUEVA COLUMNA MONTO NOTA
    var sumaMontosNotaSinRedondeo = Number(0);
    for (var i in servicios) {
        if (servicios[i].numServicio !== P_RED && servicios[i].numServicio !== P_TOT && servicios[i].numServicio !== P_DIF) {
            servicios[i].montoNota = Math.abs(Number(servicios[i].monto) - Number(servicios[i].nuevoMonto));
            sumaMontosNotaSinRedondeo += Number(servicios[i].montoNota);
        }
    }
    var montoTotalFueRedondeadoConCircularAnterior = esMontoTotalConRedondeoAnterior(montoTotalOriginalReciboEN_Fac);
    var totalMontoNotaRedondeado;
    if(montoTotalFueRedondeadoConCircularAnterior) totalMontoNotaRedondeado = redondeaMontoCircularAnterior(sumaMontosNotaSinRedondeo.toFixed(2));
    else totalMontoNotaRedondeado = redondeaMonto(sumaMontosNotaSinRedondeo.toFixed(2));    
    var redondeoMontoNota = Number(sumaMontosNotaSinRedondeo - totalMontoNotaRedondeado).toFixed(2);
    for (var i in servicios) {
        if (servicios[i].numServicio === P_RED) servicios[i].montoNota = redondeoMontoNota;        
        if (servicios[i].numServicio === P_TOT) servicios[i].montoNota = totalMontoNotaRedondeado;        
    }
    $(tabla).trigger("reloadGrid");
} 

function emitirNotaEN_Fac() {
    var codrec = $("#txtReciboEN_Fac").html();
    var exito = false;
    var dataTmp = eval($("#listDetalleEN_Fac").getGridParam('data'));
    var datar = [];
    $.each(dataTmp, function () {
        datar.push({
            numServicio: this.idConcepto,
            idConcepto: (this.numServicio.toString()).split("_")[0],
            descripcionConcepto: this.descripcionConcepto,
            idCorrRecFac: this.idCorrRecFac,
            monto: this.nuevoMonto
        });
    });
    var estado = $("#txtHResultadoNotaEN_Fac").val();
    var servconcs = JSON.stringify(datar);
    var numSolicitud = $("#txtNumSolicitudEN_Fac").val();
    var dataToSend = {
        codrec: codrec,
        servconcs: servconcs,
        estado: estado,
        numSolicitud: numSolicitud,
        montoOriginal : $("#listDetalleEN_Fac").getCell(P_TOT, 'monto'),
        montoNuevo: $("#listDetalleEN_Fac").getCell(P_TOT, 'nuevoMonto')
    };
    var url = $("#chkColateralEN_Fac").is(":checked") ? "emitirNotaReciboColateral.htm" : ($("#chkFacturacionEN_Fac").is(":checked") ? "emitirNotaReciboFacturacion.htm" : "xD.htm");

    ajaxGeneral(url, dataToSend, function () {
        adcoui("#btnEmitirNotaEN_Fac", false);
        setMensaje("#mensajeEN_Fac", "GENERANDO NOTA... ", MSG.INFO);
    },
            function (datar) {
                ejecutarSuccessDefault(datar,
                        function (mensaje, datar) {
                            $("#mensajeEN_Fac").html(mensaje);
                            exito = true;
                            $("#lblResultadoEN_Fac").html("SE GENER&Oacute; ");
                            var obj = JSON.parse(datar);
                            $("#hddIdCorrNota").val(obj.idCorrTbNota);
                            $("#hddIdCorrNotaDevolucion").val(obj.idCorrTbNotaDevolucion);
                            $("#btnImprimirReciboNotaEN_Fac").show();
                        }, function (mensaje) {
                    setMensaje("#mensajeEN_Fac", mensaje, 0);
                }, function (mensaje) {
                    setMensaje("#mensajeEN_Fac", mensaje, 0);
                });
            }, function (a, b, errorThrow) {
        setMensaje("#mensajeEN_Fac", errorThrow, 0);
    }, function () {
        adcoui("#btnEmitirNotaEN_Fac", !exito);
    });
}

function llenarDatosReciboEN_Fac(dataRecibo) {
    $("#txtClienteEN_Fac").html(dataRecibo.nombreCliente);
    $("#txtDireccionEN_Fac").html(dataRecibo.clienteDireccion);
    $("#txtReciboEN_Fac").html(dataRecibo.serie + "-" + dataRecibo.codigo + "-" + dataRecibo.verificacion);
    $("#txtNumSolicitudEN_Fac").html(dataRecibo.numSolicitud > 0 ? dataRecibo.numSolicitud : '---');
    $("#txtPeriodoEN_Fac").html(dataRecibo.periodo);
    $("#txtNumInscripcionEN_Fac").html(dataRecibo.numInscripcion);
    $("#txtFechaCanceladoEN_Fac").html(dataRecibo.fechaCancelado);
    tipoReciboEN_Fac = dataRecibo.tipoRecibo;
    montoTotalOriginalReciboEN_Fac = dataRecibo.total;
}

function llenarTablaConceptosEN_Fac(dataConceptos) {
    //jQuery.each(dataConceptos, function (){console.log(this);});
    
    if (dataConceptos.length !== 0) {
        jQuery.each(dataConceptos, function () {
            var total = this.monto;
            this.monto = total;
            this.nuevoMonto = total;
            this.montoNota = 0;
            if(this.numServicio!==P_IGV && this.numServicio!==P_RED) {
                this.numServicio = this.numServicio + "_" + this.idConcepto;
            }
        });
        dataConceptos.push({
            nuevoMonto: 0,
            monto: 0,
            imponible: false,
            descripcionServicio: "<strong>TOTAL</strong>",
            descripcionConcepto: '',
            idConcepto: '0',
            numServicio: P_TOT,
            idCorrRecFac: '0',
            montoNota: '0'
        });
        dataConceptos.push({
            nuevoMonto: 0,
            monto: 0,
            imponible: false,
            descripcionServicio: "<strong>TOTAL DE LA NOTA(NUEVO MONTO - MONTO ORIGINAL)</strong>",
            descripcionConcepto: '',
            idConcepto: '0',
            numServicio: P_DIF,
            idCorrRecFac: '0',
            montoNota: '0'
        });
    }
    ordenarDataEN_Fac(dataConceptos);
    actualizarMontosEN_Fac(true);
}

function detallarReciboEN_Fac() {
    iniciarEN_Fac();
    var campos = [{
            id: "#txtSerieEN_Fac",
            descripcion: "SERIE"
        }, {
            id: "#txtNumRecEN_Fac",
            descripcion: "NUMERO_RECIBO"
        }, {
            id: "#txtCodVerEN_Fac",
            descripcion: "CODIGO_VERIFICACION"
        }];
    var prueba = evaluarCamposVacios(campos);
    if (prueba.length !== 0) {
        setMensaje("#mensajeEN_Fac", "CAMPOS FALTANTES: " + prueba, MSG.FRACASO);
        return;
    }
    var codrec = $.trim($("#txtSerieEN_Fac").val()) + "-" + $.trim($("#txtNumRecEN_Fac").val()) + "-" + $.trim($("#txtCodVerEN_Fac").val());
    var url = $("#chkColateralEN_Fac").is(":checked") ? "detalleReciboColateralNota.htm" : "detalleReciboFacturacionNota.htm";
    ajaxGeneral(url, {
        codrec: codrec,
        numSolicitud: $("#txtNumSolicitudEN_Fac").val()
    },
    function () {
        adcoui("#btnBuscarReciboEN_Fac", false);
        setMensaje("#mensajeEN_Fac", "BUSCANDO RECIBO... ", MSG.INFO);
        $("#hddIdCorrNota").val("");
        $("#hddIdCorrNotaDevolucion").val("");
        $("#btnImprimirReciboNotaEN_Fac").hide();
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, datar) {
                    var dataRecibo = JSON.parse(datar);
                    if (dataRecibo.numInscripcion == $("#numInscripcionEN_Fac").val()) {
                        var dataConceptos = dataRecibo.detalleServConcs;
                        llenarDatosReciboEN_Fac(dataRecibo);
                        llenarTablaConceptosEN_Fac(dataConceptos);
                        $("#btnEmitirNotaEN_Fac").focus();
                        if (dataRecibo.pagado !== true) {
                            adcoui("#btnEmitirNotaEN_Fac", true);
                            setMensaje("#mensajeEN_Fac", dataRecibo.mensaje, 2);
                            editarTablaEN_Fac = true;
                        } else {
                            setMensaje("#mensajeEN_Fac", dataRecibo.mensaje, 3);
                            editarTablaEN_Fac = false;
                        }
                    } else {
                        setMensaje("#mensajeEN_Fac", "SUMINISTRO DE SOLICITUD NO COINCIDE CON SUMINISTRO DE RECIBO", 3);
                    }
                }, function (mensaje) {
            setMensaje("#mensajeEN_Fac", mensaje, 0);
        }, function (mensaje) {
            setMensaje("#mensajeEN_Fac", mensaje, 0);
        }, true);
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeEN_Fac", errorThrow, 0);
    }, function () {
        adcoui("#btnBuscarReciboEN_Fac", true);
    });
}