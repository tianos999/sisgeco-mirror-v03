function inicializar_rec_confirmarVoucher(sufijo, listaBancos, listaBancosCtaCte, isUsuarioEsSupervisor) {
    crearComponentesCVDD_Rec(sufijo, listaBancos, listaBancosCtaCte);
    asignarEventosCVDD_Rec(sufijo);
    iniciarCVDD_Rec(sufijo, isUsuarioEsSupervisor);
    console.log(sufijo);
}

function crearComponentesCVDD_Rec(sufijo, listaBancos, listaBancosCtaCte) {
    $("#btnBuscar" + sufijo).button();
    estilizaBoton("#btnBuscar" + sufijo, BTN.BUSCAR);
    $("#btnConfirmar" + sufijo).button();
    estilizaBoton("#btnConfirmar" + sufijo, BTN.ACEPTAR);
    $("#btnCerrar" + sufijo).button();
    estilizaBoton("#btnCerrar" + sufijo, BTN.CANCELAR);
    $("#btnNuevoVoucher" + sufijo).button();
    estilizaBoton("#btnNuevoVoucher" + sufijo, BTN.NUEVO);
    $("#btnGuardarNuevoVoucher" + sufijo).button();
    estilizaBoton("#btnGuardarNuevoVoucher" + sufijo, BTN.GUARDAR);
    crearTablaVouchersCVDD_Rec(sufijo);
    $("#tablaComparacion" + sufijo + " .cheque").hide();
    $("#btnNuevoVoucher" + sufijo).hide();
    $("#btnGuardarNuevoVoucher" + sufijo).hide();
    cargaDataAutoComp(listaBancos, "#txtIdBanco" + sufijo, "#txtDescBanco" + sufijo, "#txtNumOperacion" + sufijo, function (idBanco) {
        cargarBancoCtaCtePorBancoCVDD_Rec(sufijo, listaBancosCtaCte, idBanco);
        maskInputNumOperacionCVDD_Rec(sufijo, listaBancos, idBanco);
    }, 1, null, function () {
        getListaBancosEmpresa("#txtIdBanco" + sufijo, "#txtDescBanco" + sufijo, "#txtNumOperacion" + sufijo, function (idBanco) {
            cargarBancoCtaCtePorBancoCVDD_Rec(sufijo, listaBancosCtaCte, idBanco);
            maskInputNumOperacionCVDD_Rec(sufijo, listaBancos, idBanco);
        });
    });
    crearDialogMensajeConfirmacion("#dialog-ConfirmaVoucher" + sufijo, null, function () {
        if (flagConfirmarCVDD) {
            confirmarVoucherDepositoCVDD_Rec(sufijo);
        } else {
            corregirVoucherDepositoCVDD_Rec(sufijo);
        }
    },
            null, "A CONTINUACI\xD3N SE PROCEDE A " + accionCVDD + " EL VOUCHER DE DEP\xD3SITO SELECCIONADO. \xBFEST\xC1 SEGURO DE CONTINUAR\x3F");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarNuevoVoucher" + sufijo, null, function () {
        if (getTipoAccionCV_Rec(sufijo) === "CORREGIR") {
            guardarNuevoVoucherCV_Rec(sufijo);
        }
    }, null, "A CONTINUACI\xD3N SE PROCEDE A AGREGAR UN NUEVO VOUCHER DE DEP\xD3SITO. \xBFEST\xC1 SEGURO DE CONTINUAR\x3F");
    $("#txtFechaDeposito" + sufijo).datepicker({
        firstDay: 1,
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txtFechaDeposito" + sufijo).mask("99/99/9999");
    $("#txtHoraDeposito" + sufijo).mask("Hn:Nn xy");
}

function asignarEventosCVDD_Rec(sufijo) {
    saltoSiguiente("#txtTicketDeposito" + sufijo, "#btnBuscar" + sufijo, "num");
    saltoSiguiente("#txtNumOperacion" + sufijo, "#txtIdBancoCtaCte" + sufijo);
    saltoSiguiente("#txtFechaDeposito" + sufijo, "#txtHoraDeposito" + sufijo);
    saltoSiguiente("#txtHoraDeposito" + sufijo, "#txtMontoDeposito" + sufijo);
    saltoSiguiente("#txtMontoDeposito" + sufijo, "#txtObservaciones" + sufijo, "num", "2", function () {
        actualizarDiferencialDepositoCVDD_Rec(sufijo);
    });
    saltoSiguiente("#txtObservaciones" + sufijo, "#btnConfirmar" + sufijo);
    $("#btnBuscar" + sufijo).click(function () {
        buscarVouchersAConfirmarCVDD_Rec(sufijo);
    });
    $("#btnConfirmar" + sufijo).click(function () {
        if (flagConfirmarCVDD) {
            if (!hayCompConfirmacionVaciosCVDD_Rec(sufijo)) {
                $("#dialog-ConfirmaVoucher" + sufijo).dialog("open");
            }
        } else {
            if (!hayCompCorreccionVaciosCVDD_Rec(sufijo)) {
                $("#dialog-ConfirmaVoucher" + sufijo).dialog("open");
            }
        }
    });
    
    $("#btnCerrar" + sufijo).click(function () {
        $("#divFormularioRegVoucher" + sufijo).hide("slow");
        $("#divBotones" + sufijo).show("slow");
        setMensaje("#mensaje" + sufijo, "", MSG.INFO);
        if (getTipoAccionCV_Rec(sufijo) === "CORREGIR") {
            if (Number($("#lblMontoDepEfe" + sufijo).html()) > 0) {
                $("#btnNuevoVoucher" + sufijo).show();
            }
        }
    });
    
    $("#btnNuevoVoucher" + sufijo).click(function () {
        if (getTipoAccionCV_Rec(sufijo)==="CORREGIR") {
            habilitarRegistroNuevoVoucher(sufijo);
        }
    });
    
    $("#btnGuardarNuevoVoucher" + sufijo).click(function () {
        if (getTipoAccionCV_Rec(sufijo)==="CORREGIR") {
            verificarGuardarNuevoVoucherCV_Rec(sufijo);
        }
    });
   
}

function iniciarCVDD_Rec(sufijo, isUsuarioEsSupervisor) {
    if (!flagConfirmarCVDD)
        verificarUsuarioEsSupervisorCVDD_Rec(sufijo, isUsuarioEsSupervisor);
    $("#divFormularioRegVoucher" + sufijo).hide();
    $("#txtTicketDeposito" + sufijo).focus();
}

function hayCompBusqVaciosCVDD_Rec(sufijo) {
    var compBusqCVDD_Rec = [
        {
            id: "#txtTicketDeposito" + sufijo,
            descripcion: "TICKET_DEP\xD3SITO"
        }
    ];
    var mensaje = evaluarCamposVacios(compBusqCVDD_Rec);
    if (isNotVacio(mensaje)) {
        setMensaje("#mensaje" + sufijo, "POR FAVOR DEBE INDICAR EL TICKET DE DEP\xD3SITO PARA BUSCAR VOUCHER", MSG.FRACASO);
        return true;
    }
    return false;
}

function hayCompConfirmacionVaciosCVDD_Rec(sufijo) {
    var compConfCVDD_Rec = [
        {
            id: "#txtHIdCorrVoucher" + sufijo,
            descripcion: "ID_VOUCHER"
        }
    ];
    var mensaje = evaluarCamposVacios(compConfCVDD_Rec);
    if (isNotVacio(mensaje)) {
        setMensaje("#mensaje" + sufijo, "NO PUEDE " + accionCVDD + " EL VOUCHER SELECCIONADO. POR FAVOR, DEBE VOLVER A REALIZAR LA B\xDASQUEDA", MSG.FRACASO);
        return true;
    }
    return false;
}

function hayCompCorreccionVaciosCVDD_Rec(sufijo) {
    var componentes = [{
            id: "#txtHIdCorrVoucher" + sufijo,
            descripcion: "ID_VOUCHER"
        }, {
            id: "#txtIdBanco" + sufijo,
            descripcion: "BANCO"
        }, {
            id: "#txtNumOperacion" + sufijo,
            descripcion: "N\xB0_OPERACI\xD3N"
        }, {
            id: "#txtIdBancoCtaCte" + sufijo,
            descripcion: "CUENTA_CORRIENTE"
        }, {
            id: "#txtFechaDeposito" + sufijo,
            descripcion: "FECHA_DEP\xD3SITO"
        }, {
            id: "#txtHoraDeposito" + sufijo,
            descripcion: "HORA_DEP\xD3SITO"
        }, {
            id: "#txtMontoDeposito" + sufijo,
            descripcion: "MONTO_DEP\xD3SITO"
        }];
    if ($(".tdCheque" + sufijo).is(":visible")) {
        componentes.push({
            id: "#txtIdCorrCheque" + sufijo,
            descripcion: "CHEQUE"
        });
    }
    var diferencialDeposito = Number($("#txtDiferencialDeposito" + sufijo).val());
    if (diferencialDeposito !== 0) {
        componentes.push({
            id: "#txtObservaciones" + sufijo,
            descripcion: "OBSERVACIONES_DEL_DIFERENCIAL"
        });
    }
    var mensaje = evaluarCamposVacios(componentes);
    if (isNotVacio(mensaje)) {
        setMensaje("#mensaje" + sufijo, "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
        return true;
    }
    return false;
}

function buscarVouchersAConfirmarCVDD_Rec(sufijo) {
    if (!hayCompBusqVaciosCVDD_Rec(sufijo)) {
        var ticketDeposito = $("#txtTicketDeposito" + sufijo).val();
        ajaxGeneral("obtenerVouchersAConfirmar.htm", {
            ticketDeposito: ticketDeposito
        }, function () {
            setMensaje("#mensaje" + sufijo, "BUSCANDO VOUCHERS DEL TICKET DE DEP\xD3SITO " + ticketDeposito + ". ESPERE POR FAVOR...", MSG.INFO);
            habilitarCompBusqCVDD_Rec(sufijo, false);
            limpiarTablaVouchersCVDD_Rec(sufijo);
            $("#divFormularioRegVoucher" + sufijo).hide();
            $("#lblMontoRecEfe" + sufijo).html("");
            $("#lblMontoRecChe" + sufijo).html("");
            $("#lblMontoDepEfe" + sufijo).html("");
            $("#lblMontoDepChe" + sufijo).html("");
            $("#tablaComparacion" + sufijo + " .cheque").hide();
            $("#btnNuevoVoucher" + sufijo).hide();
            $("#txtIdCorrDepositoComercialBuscado" + sufijo).val("");
            $("#lblIdVoucher" + sufijo).html("");
            adcoui("#btnGuardarNuevoVoucher" + sufijo, true);
        }, function (data) {
            ejecutarSuccessDefault(data, function (mensaje, datar) {
                setMensaje("#mensaje" + sufijo, mensaje, MSG.INFO2);
                var data = JSON.parse(datar);               
                if (getTipoAccionCV_Rec(sufijo) === "CORREGIR") {
                    if (Number(data.montos.montoDepositadoEfectivo) > 0) {
                        $("#btnNuevoVoucher" + sufijo).show();
                    }
                }
                if (Number(data.montos.montoDepositadoCheque) > 0) {
                    $("#tablaComparacion" + sufijo + " .cheque").show();
                }           
                $("#lblMontoRecEfe" + sufijo).html((data.montos.montoRecaudadoEfectivo).toFixed(2));
                $("#lblMontoRecChe" + sufijo).html((data.montos.montoRecaudadoCheque).toFixed(2));
                $("#lblMontoDepEfe" + sufijo).html((data.montos.montoDepositadoEfectivo).toFixed(2));
                $("#lblMontoDepChe" + sufijo).html((data.montos.montoDepositadoCheque).toFixed(2));
                $("#lblDiferenciaEfe" + sufijo).html((Number(data.montos.montoDepositadoEfectivo) - Number(data.montos.montoRecaudadoEfectivo)).toFixed(2));
                $("#lblDiferenciaChe" + sufijo).html((Number(data.montos.montoDepositadoCheque) - Number(data.montos.montoRecaudadoCheque)).toFixed(2));
                $("#txtIdCorrDepositoComercialBuscado" + sufijo).val($("#txtTicketDeposito" + sufijo).val());
                listaVouchersCVDD_Rec = data.lista;
                llenarTablaVouchersCVDD_Rec(sufijo, data.lista);
            }, function (mensaje) {
                setMensaje("#mensaje" + sufijo, mensaje, MSG.FRACASO);
            }, function (mensaje) {
                setMensaje("#mensaje" + sufijo, mensaje, MSG.EXCEPTION);
            });
        }, null, function () {
            habilitarCompBusqCVDD_Rec(sufijo, true);
            $("#txtTicketDeposito" + sufijo).focus();
        });
    }
}

function confirmarVoucherDepositoCVDD_Rec(sufijo) {
    var exito = false;
    var idCorrVoucher = $("#txtHIdCorrVoucher" + sufijo).val();
    ajaxGeneral("confirmarVoucherDeposito.htm", {
        idCorrVoucher: idCorrVoucher
    }, function () {
        setMensaje("#mensaje" + sufijo, "REALIZANDO CONFIRMACI\xD3N DEL VOUCHER DE DEP\xD3SITO. ESPERE POR FAVOR...", MSG.INFO);
        habilitarCompBusqCVDD_Rec(sufijo, false);
        habilitarBotonesCVDD_Rec(sufijo, false);
    }, function (data) {
        ejecutarSuccessDefault(data, function (mensaje, datar) {
            setMensaje("#mensaje" + sufijo, mensaje, MSG.INFO2);
            exito = true;
        }, function (mensaje) {
            setMensaje("#mensaje" + sufijo, mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensaje" + sufijo, mensaje, MSG.EXCEPTION);
        });
    }, null, function () {
        habilitarCompBusqCVDD_Rec(sufijo, true);
        adcoui("#btnConfirmar" + sufijo, !exito);
        adcoui("#btnCerrar" + sufijo, true);
        if (exito) {
            setTimeout(function () {
                $("#txtTicketDeposito" + sufijo).val($("#txtIdCorrTicket" + sufijo).val());
                $("#btnBuscar" + sufijo).click();
            }, T_NORMAL);
        }
    });
}

function corregirVoucherDepositoCVDD_Rec(sufijo) {
    var exito = false;
    var toVoucher = getVoucherDepositoCVDD_Rec(sufijo);
    ajaxGeneral("corregirVoucherDeposito.htm", {
        toVoucher: toVoucher
    }, function () {
        setMensaje("#mensaje" + sufijo, "REALIZANDO CORRECCI\xD3N DEL VOUCHER DE DEP\xD3SITO. ESPERE POR FAVOR...", MSG.INFO);
        habilitarCompBusqCVDD_Rec(sufijo, false);
        habilitarBotonesCVDD_Rec(sufijo, false);
        habilitarCompFormRegCVDD_Rec(sufijo, false);
    }, function (data) {
        ejecutarSuccessDefault(data, function (mensaje, datar) {
            setMensaje("#mensaje" + sufijo, mensaje, MSG.INFO2);
            exito = true;
        }, function (mensaje) {
            setMensaje("#mensaje" + sufijo, mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensaje" + sufijo, mensaje, MSG.EXCEPTION);
        });
    }, null, function () {
        habilitarCompBusqCVDD_Rec(sufijo, true);
        habilitarCompFormRegCVDD_Rec(sufijo, !exito);
        adcoui("#btnConfirmar" + sufijo, !exito);
        adcoui("#btnCerrar" + sufijo, true);
        if (exito) {
            setTimeout(function () {
                $("#txtTicketDeposito" + sufijo).val($("#txtIdCorrTicket" + sufijo).val());
                $("#btnBuscar" + sufijo).click();
            }, T_NORMAL);
        }
    });
}

function crearTablaVouchersCVDD_Rec(sufijo) {
    $("#listVouchers" + sufijo).jqGrid({
        datatype: "local",
        height: 'auto',
        width: 740,
        rowNum: 10,
        rowList: [10, 20],
        colNames: ['Id Voucher', 'N\xB0 Operaci\xF3n', 'Banco', 'Cod. Cheque', 'Oficina/CARS', 'Monto', 'Id Estado', 'Estado'],
        colModel: [
            {name: 'idCorrVoucher', index: 'idCorrVoucher', hidden: flagConfirmarCVDD, width: 2, key: true, classes: 'btnTr', align: 'center'},
            {name: 'numOperacion', index: 'numOperacion', width: 2, align: 'center'},
            {name: 'descBanco', index: 'descBanco', width: 3, align: 'left'},
            {name: 'codigoCheque', index: 'codigoCheque', width: 2, align: 'center'},
            {name: 'descOficinaCars', index: 'descOficinaCars', width: 4, align: 'left'},
            {name: 'montoDeposito', index: 'montoDeposito', width: 2, align: 'right'},
            {name: 'idEstadoVoucherT', index: 'idEstadoVoucherT', hidden: true},
            {name: 'descEstadoVoucherT', index: 'descEstadoVoucherT', width: 2, align: 'center', classes: 'btnTr'}
        ],
        pager: "#pListVouchers" + sufijo,
        viewrecords: true,
        hidegrid: false,
        caption: "LISTA DE VOUCHERS",
        onCellSelect: function (rowid, iCol, cellcontent, e) {
            if (iCol === 0 || (flagConfirmarCVDD && iCol === 7)) {
                cargarDatosVoucherCVDD_Rec(sufijo, rowid);
            }
        }
    });
}

function habilitarCompBusqCVDD_Rec(sufijo, modo) {
    adco("#txtTicketDeposito" + sufijo, modo);
    adcoui("#btnBuscar" + sufijo, modo);
}

function limpiarTablaVouchersCVDD_Rec(sufijo) {
    $("#listVouchers" + sufijo).clearGridData();
    listaVouchersCVDD_Rec = [];
}

function llenarTablaVouchersCVDD_Rec(sufijo, lista) {
    setListaVouchersCVDD_Rec(lista);
    $("#listVouchers" + sufijo).jqGrid('setGridParam', {
        data: lista
    });
    $("#listVouchers" + sufijo).trigger('reloadGrid');
}

function setListaVouchersCVDD_Rec(lista) {
    for (var i in lista) {
        lista[i].montoDeposito = lista[i].montoDeposito.toFixed(2);
        lista[i].descEstadoVoucherT = convertirEstadoEnIconCVDD_Rec(lista[i].idEstadoVoucherT, lista[i].descEstadoVoucherT);
    }
}

function convertirEstadoEnIconCVDD_Rec(idEstadoVoucherT, descEstadoVoucherT) {
    var htmlIcon = "";
    switch (idEstadoVoucherT) {
        case ESTADO_VOUCHER.SIN_CONFIRMAR:
            htmlIcon = "<img src=\"imagenes/eliminar.png\" title=\"" + descEstadoVoucherT + "\" ";
            break;
        case ESTADO_VOUCHER.CONFIRMADO:
            htmlIcon = "<img src=\"imagenes/check.png\" title=\"" + descEstadoVoucherT + "\" ";
            break;
    }
    return htmlIcon;
}

function cargarDatosVoucherCVDD_Rec(sufijo, idCorrVoucher) {
    
    if (getTipoAccionCV_Rec(sufijo) === "CORREGIR") {
        $("#btnConfirmar" + sufijo).show();
        $("#btnGuardarNuevoVoucher" + sufijo).hide();
        $("#btnNuevoVoucher" + sufijo).hide();
        $(".tdDirefencial" + sufijo).show();
        $(".tdObservaciones" + sufijo).show();
        saltoSiguiente("#txtMontoDeposito" + sufijo, "#txtObservaciones" + sufijo);
    }
    $("#lblIdVoucher" + sufijo).html("N\xB0 " + idCorrVoucher);
    var toVoucher = getVoucherFromListCVDD_Rec(idCorrVoucher);
    var operar = toVoucher.idEstadoVoucherT.toString() === ESTADO_VOUCHER.SIN_CONFIRMAR;
    limpiarCamposCVDD_Rec(sufijo);
    if (toVoucher !== null && toVoucher !== undefined && toVoucher !== '') {
        maskInputNumOperacionCVDD_Rec(sufijo, listaBancosCVDD, toVoucher.idCorrBanco);
        $("#txtIdCorrTicket" + sufijo).val(toVoucher.idCorrTicket);
        $("#txtNumOperacion" + sufijo).val(toVoucher.numOperacion);
        $("#txtFechaDeposito" + sufijo).val(toVoucher.fechaDeposito);
        $("#txtHoraDeposito" + sufijo).val(toVoucher.horaDeposito);
        if (toVoucher.idCorrCheque !== '' && toVoucher.idCorrCheque.toString() !== '0') {
            $("#txtIdCorrCheque" + sufijo).val(toVoucher.idCorrCheque);
            $("#txtCodigoCheque" + sufijo).val(toVoucher.codigoCheque);
            $(".tdCheque" + sufijo).show();
        } else {
            $("#txtCodigoCheque" + sufijo).val('');
            $(".tdCheque" + sufijo).hide();
        }
        asignarValorAC("#txtIdBanco" + sufijo, "#txtDescBanco" + sufijo, toVoucher.idCorrBanco, function () {
            if (toVoucher.idCorrBanco !== null && toVoucher.idCorrBanco !== undefined && toVoucher.idCorrBanco !== '') {
                cargarBancoCtaCtePorBancoCVDD_Rec(sufijo, listaBcosCtaCteCVDD, toVoucher.idCorrBanco);
                asignarValorAC("#txtIdBancoCtaCte" + sufijo, "#txtDescBancoCtaCte" + sufijo, getIdCtaCteBcoFromListCVDD_Rec(toVoucher.numCtaCte, toVoucher.idCorrBanco));
            }
        });
        $("#txtMontoDeposito" + sufijo).val(toVoucher.montoDeposito);
        $("#txtDiferencialDeposito" + sufijo).val(toVoucher.diferencialDeposito.toFixed(2));
        $("#txtMontoTicket" + sufijo).val(toVoucher.montoTicket.toFixed(2));
        $("#txtObservaciones" + sufijo).val(toVoucher.observaciones);
        $("#txtHIdCorrVoucher" + sufijo).val(toVoucher.idCorrVoucher);
        $("#divFormularioRegVoucher" + sufijo).show("slow");
        adcoui("#btnConfirmar" + sufijo, operar);
        setMensaje("#mensaje" + sufijo, "LOS DATOS DEL VOUCHER SE HAN CARGADO SATISFACTORIAMENTE", MSG.INFO);
        $("#txtIdBanco" + sufijo).focus();
    }
    habilitarCompFormRegCVDD_Rec(sufijo, flagConfirmarCVDD ? false : operar);
}

function getVoucherFromListCVDD_Rec(idCorrVoucher) {
    var lista = listaVouchersCVDD_Rec;
    for (var i in lista) {
        if (lista[i].idCorrVoucher.toString() === idCorrVoucher) {
            return lista[i];
        }
    }
    return null;
}

function limpiarCamposCVDD_Rec(sufijo) {
    $("#divFormularioRegVoucher" + sufijo + " input[type=text], #divFormularioRegVoucher" + sufijo + " input[type=hidden]").val('');
    $("#txtObservaciones" + sufijo).val("");
}

function cargarBancoCtaCtePorBancoCVDD_Rec(sufijo, listaBancosCtaCte, idBanco) {
    asignarValorAC("#txtIdBancoCtaCte" + sufijo, "#txtDescBancoCtaCte" + sufijo, "");
    cargaDataAutoComp(convierteListaBancoCtaCteATOCVDD_Rec(
            $.grep(listaBancosCtaCte, function (banco) {
                return banco.idBancoEmpresa.toString() === idBanco.toString();
            })
            ), "#txtIdBancoCtaCte" + sufijo, "#txtDescBancoCtaCte" + sufijo, "#txtFechaDeposito" + sufijo);
}

function convierteListaBancoCtaCteATOCVDD_Rec(listaBancoCtaCte) {
    var lista = [];
    for (var i in listaBancoCtaCte) {
        lista.push({
            id: listaBancoCtaCte[i].idBancoEmpresaCtaCte,
            descripcion: listaBancoCtaCte[i].numeroCtaCte,
            otroCampo: listaBancoCtaCte[i].idBancoEmpresa
        });
    }
    return lista;
}

function maskInputNumOperacionCVDD_Rec(sufijo, listaBancos, idBanco) {
    var mask = '';
    var lista = listaBancos;
    for (var i in lista) {
        if (lista[i].id.toString() === idBanco.toString()) {
            mask = lista[i].mask;
            break;
        }
    }
    $("#txtNumOperacion" + sufijo).unmask();
    if (isNotVacio(mask)) {
        $("#txtNumOperacion" + sufijo).mask(mask);
    }
    $("#txtNumOperacion" + sufijo).val('');
    $("#txtNumOperacion" + sufijo).attr('placeholder', mask);
}

function getIdCtaCteBcoFromListCVDD_Rec(numCtaCte, idBanco) {
    var lista = listaBcosCtaCteCVDD;
    for (var i in lista) {
        if (lista[i].numeroCtaCte === numCtaCte && lista[i].idBancoEmpresa === idBanco) {
            return lista[i].idBancoEmpresaCtaCte;
        }
    }
    return null;
}

function habilitarCompFormRegCVDD_Rec(sufijo, modo) {
    $("#divFormularioRegVoucher" + sufijo + " .datosCVDD_Rec").attr("disabled", !modo);
    $("#divFormularioRegVoucher" + sufijo + " .datosCVDD_Rec").attr("readonly", !modo);
    adco("#txtObservaciones" + sufijo, modo);
}

function habilitarBotonesCVDD_Rec(sufijo, modo) {
    adcoui("#btnConfirmar" + sufijo, modo);
    adcoui("#btnCerrar" + sufijo, modo);
}

function getVoucherDepositoCVDD_Rec(sufijo) {
    return JSON.stringify({
        idCorrVoucher: $("#txtHIdCorrVoucher" + sufijo).val(),
        numOperacion: replaceAll($("#txtNumOperacion" + sufijo).val(), '.', ''),
        fechaDeposito: $("#txtFechaDeposito" + sufijo).val(),
        horaDeposito: $("#txtHoraDeposito" + sufijo).val(),
        idCorrBanco: $("#txtIdBanco" + sufijo).val(),
        numCtaCte: $("#txtDescBancoCtaCte" + sufijo).val(),
        montoDeposito: $("#txtMontoDeposito" + sufijo).val(),
        diferencialDeposito: $("#txtDiferencialDeposito" + sufijo).val(),
        observaciones: $("#txtObservaciones" + sufijo).val()
    });
}

function actualizarDiferencialDepositoCVDD_Rec(sufijo) {
    var diferencial;
    var montoTicket = Number($("#txtMontoTicket" + sufijo).val());
    var montoVoucher = Number($("#txtMontoDeposito" + sufijo).val());
    diferencial = montoTicket - montoVoucher;
    $("#txtDiferencialDeposito" + sufijo).val(diferencial.toFixed(2));
}

function verificarUsuarioEsSupervisorCVDD_Rec(sufijo, isUsuarioSupervisor) {
    if (isUsuarioSupervisor !== 'true') {
        setMensaje("#mensaje" + sufijo, isUsuarioSupervisor, MSG.FRACASO);
        habilitarCompBusqCVDD_Rec(sufijo, false);
    }
}

function habilitarRegistroNuevoVoucher(sufijo) {
    var flagHabilitarCampos = $("#lblDiferenciaEfe" + sufijo).html() != 0;
    adcoui("#btnGuardarNuevoVoucher" + sufijo, flagHabilitarCampos);
    habilitarCompFormRegCVDD_Rec(sufijo, flagHabilitarCampos);
    $("#txtIdCorrTicket" + sufijo).val($("#txtIdCorrDepositoComercialBuscado" + sufijo).val());
    asignarValorAC("#txtIdBanco" + sufijo, "#txtDescBanco" + sufijo, '');
    asignarValorAC("#txtIdBancoCtaCte" + sufijo, "#txtDescBancoCtaCte" + sufijo, '');
    $("#txtFechaDeposito" + sufijo).val("");
    $("#txtNumOperacion" + sufijo).val("");
    $("#txtMontoDeposito" + sufijo).val("");
    $("#txtHoraDeposito" + sufijo).val("");
    $("#txtObservaciones" + sufijo).val("");
    $("#divFormularioRegVoucher" + sufijo).show("slow");
    $(".tdCheque" + sufijo).hide();
    $(".tdDirefencial" + sufijo).hide();
    $(".tdObservaciones" + sufijo).hide();
    $("#txtIdBanco" + sufijo).focus();
    saltoSiguiente("#txtMontoDeposito" + sufijo, "#btnGuardarNuevoVoucher" + sufijo);
    $("#btnConfirmar" + sufijo).hide();
    $("#btnGuardarNuevoVoucher" + sufijo).show();
    $("#btnNuevoVoucher" + sufijo).hide();
    $("#lblIdVoucher" + sufijo).html("POR REGISTRAR");
}

function getTipoAccionCV_Rec(sufijo){
    return $("#hddAccion"+sufijo).val();
}

function verificarGuardarNuevoVoucherCV_Rec(sufijo) {
    var componentes = [{
            id: "#txtIdBanco" + sufijo,
            descripcion: "BANCO"
        }, {
            id: "#txtNumOperacion" + sufijo,
            descripcion: "N\xB0_OPERACI\xD3N"
        }, {
            id: "#txtIdBancoCtaCte" + sufijo,
            descripcion: "CUENTA_CORRIENTE"
        }, {
            id: "#txtFechaDeposito" + sufijo,
            descripcion: "FECHA_DEP\xD3SITO"
        }, {
            id: "#txtHoraDeposito" + sufijo,
            descripcion: "HORA_DEP\xD3SITO"
        }, {
            id: "#txtMontoDeposito" + sufijo,
            descripcion: "MONTO_DEP\xD3SITO"
        }];

    var mensaje = evaluarCamposVacios(componentes);
    if (isNotVacio(mensaje)) {
        setMensaje("#mensaje" + sufijo, "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
    } else {
        var montoTicket = Number($("#txtMontoDeposito" + sufijo).val());
        var faltante = Number($("#lblDiferenciaEfe" + sufijo).html());
        if ((montoTicket + faltante) > 0) {
            setMensaje("#mensaje" + sufijo, "EL MONTO NO DEBE EXCEDER LO MARCADO ", MSG.FRACASO);
            $("#txtMontoDeposito" + sufijo).focus();
        } else {
            $("#dialog-ConfirmaGuardarNuevoVoucher" + sufijo).dialog("open");
        }
    }
}

function guardarNuevoVoucherCV_Rec(sufijo) {
    var exito = false;
    var idCorrTicket = $("#txtIdCorrTicket" + sufijo).val();
    var codigoCheque = "";
    var lVouchers = getVouchersRegistrarCV_Rec(sufijo);
    ajaxGeneral("registrarVouchersDepositoCorregir.htm", {
        idCorrTicket: idCorrTicket,
        codigoCheque: codigoCheque,
        lVouchers: lVouchers
    }, function () {
        setMensaje("#mensaje" + sufijo, "REGISTRANDO VOUCHER DE DEP\xD3SITO...", MSG.INFO);
        adcoui("#btnGuardarNuevoVoucher" + sufijo, false);
        adcoui("#btnCerrar" + sufijo, false);
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    setMensaje("#mensaje" + sufijo, mensaje, MSG.INFO2);
                    exito = true;
                }, function (mensaje) {
            setMensaje("#mensaje" + sufijo, mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensaje" + sufijo, mensaje, MSG.EXCEPTION);
        });
    }, function () {
    }, function () {
        adcoui("#btnGuardarNuevoVoucher" + sufijo, !exito);
        adcoui("#btnCerrar" + sufijo, true);
        if (exito) {
            setTimeout(function () {
                $("#idCorrTicket" + sufijo).val(idCorrTicket);
                $("#btnBuscar" + sufijo).click();
            }, 2000);
        }
    });
}

function getVouchersRegistrarCV_Rec(sufijo) {
    var lVouchers = [];
    lVouchers.push({
        idCorrCheque: null,
        numOperacion: replaceAll($("#txtNumOperacion" + sufijo).val(), '.', ''),
        fechaDeposito: $("#txtFechaDeposito" + sufijo).val(),
        horaDeposito: $("#txtHoraDeposito" + sufijo).val(),
        idCorrBanco: $("#txtIdBanco" + sufijo).val(),
        numCtaCte: $("#txtDescBancoCtaCte" + sufijo).val(),
        montoDeposito: $("#txtMontoDeposito" + sufijo).val()
    });
    return JSON.stringify(lVouchers);
}