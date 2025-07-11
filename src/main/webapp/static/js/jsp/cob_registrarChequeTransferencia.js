var recargarRCHTR_Cob = false;
function inicializar_cob_registrarChequeTransferencia() {
    crearComponentesRCHTR_Cob();
    asignarEventosRCHTR_Cob();
}
function recargarRegistrarChequeTransferenciaRCHTR_Cob() {
    cargaDinamicoComercial($("#idFlujoRCHTR_Cob").val(), "recargar", "#divPadreRCHTR_Cob",{
        idTipoChtT: $("#txtHIdTipoChequeRCHTR_Cob").val()
    });
    /*
    recargarRCHTR_Cob = true;
    limpiarCompBusqRCHTR_Cob();
    limpiarComponentesRCHTR_Cob();
    console.log("tipoRegimen: "+$("#hddTipoRegimenRCHTR_Cob").val());
    console.log("chkEsJudicialRCHTR_Cob: "+valch("#chkEsJudicialRCHTR_Cob"));
    habilitarCompBusqRCHTR_Cob(true);
    habilitarCompRCHTR_Cob(false);
    habilitarBotonesRCHTR_Cob(true);
    setMensaje("#mensajeRCHTR_Cob", "SELECCIONE LOS PAR\xC1METROS PARA REGISTRAR EL TIPO DE PAGO", MSG.INFO);
    inputFocusBusqRCHTR_Cob($("#txtHIdTipoChequeRCHTR_Cob").val());
    adco(".rbtLblTipoRegimenRCHTR_Cob", true);
    habilitarTipoRegimenRCHTR_Cob(false);
    */
}

function buscarChequeTransferenciaRCHTR_Cob() {
    var miData = getDatosBusqRCHTR_Cob();
    var exito = false;
    ajaxGeneral("busquedaPreliminarChequeTransferenciaRCHTR_Cob.htm", miData, function () {
        $("#btnBuscarRCHTR_Cob").blur();
        setMensaje("#mensajeRCHTR_Cob", "VERIFICANDO SI EXISTE REGISTRO. ESPERE POR FAVOR...", MSG.INFO);
        habilitarCompBusqRCHTR_Cob(false);
        limpiarComponentesRCHTR_Cob();
        habilitarCompRCHTR_Cob(false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, datat) {
            exito = true;
            setMensaje("#mensajeRCHTR_Cob", msg, MSG.INFO2);
        }, function (msg) {
            setMensaje("#mensajeRCHTR_Cob", msg, MSG.FRACASO);
        }, function (msg) {
            setMensaje("#mensajeRCHTR_Cob", msg, MSG.EXCEPTION);
        });
    }, function () {}, function () {
        habilitarCompBusqRCHTR_Cob(!exito);
        habilitarCompRCHTR_Cob(exito);
        habilitarTipoRegimenRCHTR_Cob(exito);
        if (exito) {
            $("#txtMontoRCHTR_Cob").focus();
        } else {
            inputFocusBusqRCHTR_Cob(miData.idTipoChequeTransferencia);
            habilitarBotonesRCHTR_Cob(true);
        }
    }, false);
}

function habilitarCompBusqRCHTR_Cob(modo) {
    adcoui("#btnBuscarRCHTR_Cob", modo);
    adco("#txtIdBancoChequeRCHTR_Cob", modo);
    adco("#txtNumeroChequeRCHTR_Cob", modo);
    radco("#txtNumeroChequeRCHTR_Cob", !modo);
    adco("#txtIdBancoTransfRCHTR_Cob", modo);
    adco("#txtNumOperacionRCHTR_Cob", modo);
    radco("#txtNumOperacionRCHTR_Cob", !modo);
    adco("#txtFechaOperacRCHTR_Cob", modo);
    radco("#txtFechaOperacRCHTR_Cob", !modo);

}

function limpiarComponentesRCHTR_Cob() {
    $("#tablaDatosGeneralesRCHTR_Cob input").val("");
    $("#tablaDatosGeneralesRCHTR_Cob textarea").val("");
}

function limpiarCompBusqRCHTR_Cob() {
    $(".divComponentesRCHTR_Cob input").val("");
}

function registrarChequeTransferenciaRCHTR_Cob() {
    var exito = false;
    ajaxGeneral("registrarChequeTransferenciaRCHTR_Cob.htm", {
        toChequeTransf: getDatosChequeTransfRCHTR_Cob()
    }, function () {
        $("#btnRegistrarChequeTransferenciaRCHTR_Cob").blur();
        setMensaje("#mensajeRCHTR_Cob", "REGISTRANDO LOS DATOS. ESPERE POR FAVOR...", MSG.INFO);
        $("#btnRegistrarChequeTransferenciaRCHTR_Cob").button("option", "disabled", true);
        habilitarCompRCHTR_Cob(false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, datat) {
            exito = true;
            setMensaje("#mensajeRCHTR_Cob", msg, MSG.INFO2);
        }, function (msg) {
            setMensaje("#mensajeRCHTR_Cob", msg, MSG.FRACASO);
        }, function (msg) {
            setMensaje("#mensajeRCHTR_Cob", msg, MSG.EXCEPTION);
        });
    }, function () {}, function () {
        habilitarCompRCHTR_Cob(!exito);
        if (exito) {
            habilitarBotonesRCHTR_Cob(true);
        } else {
            $("#txtMontoRCHTR_Cob").focus();
        }
    }, false);
}

function cargarBancoEmpresaCtaCtePorBancoRCHTR_Cob(idBanco, listaBancoEmpresaCtaCte) {
    var nuevaListaBancoEmpresaCtaCte;
    nuevaListaBancoEmpresaCtaCte = $.grep(listaBancoEmpresaCtaCte, function (bancoEmpresaCtaCte) {
        return bancoEmpresaCtaCte.idBancoEmpresa.toString() === idBanco.toString();
    });
    cargaDataAutoComp(convierteObjetoTipoListaBancoEmpresaCtaCteRCHTR_Cob(nuevaListaBancoEmpresaCtaCte), "#txtIdBancoEmpresaCtaCteRCHTR_Cob", "#txtDescBancoEmpresaCtaCteRCHTR_Cob", "#btnBuscarRCHTR_Cob");
}
function convierteObjetoTipoListaBancoEmpresaCtaCteRCHTR_Cob(listaBancoEmpresaCtaCte) {
    var lista = [];
    for (var i in listaBancoEmpresaCtaCte) {
        var objeto = {};
        objeto.id = listaBancoEmpresaCtaCte[i].idBancoEmpresaCtaCte;
        objeto.descripcion = listaBancoEmpresaCtaCte[i].numeroCtaCte;
        objeto.otroCampo = listaBancoEmpresaCtaCte[i].idBancoEmpresa;
        lista.push(objeto);
    }
    return lista;
}
function after_ready_cob_registrarChequeTransferencia() {
    adcoui("#btnRegistrarChequeTransferenciaRCHTR_Cob", false);
    $(".divComponentesRCHTR_Cob").hide();
    $(".compRegistroRCHTR_Cob").hide();
    cargarFormularioRegistroRCHTR_Cob();
}

function crearComponentesRCHTR_Cob() {
    $("#btnBuscarRCHTR_Cob").button();
    $("#btnRegistrarChequeTransferenciaRCHTR_Cob").button();
    $("#btnRecargarRCHTR_Cob").button();
    $("#btnRegresarRCHTR_Cob").button();
    estilizaBoton("#btnBuscarRCHTR_Cob", BTN.BUSCAR);
    estilizaBoton("#btnRegistrarChequeTransferenciaRCHTR_Cob", BTN.GUARDAR);
    estilizaBoton("#btnRegresarRCHTR_Cob", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnRecargarRCHTR_Cob", BTN.NUEVO);
    $('#tabsRCHTR_Cob').crearTabs();
    cargaDataAutoComp(listasTORCHTR_Cob.listaBancosEmpresa, "#txtIdBancoChequeRCHTR_Cob", "#txtDescBancoChequeRCHTR_Cob", "#txtNumeroChequeRCHTR_Cob");
    cargaDataAutoComp(listasTORCHTR_Cob.listaBancosEmpresa, "#txtIdBancoTransfRCHTR_Cob", "#txtDescBancoTransfRCHTR_Cob", "#txtNumOperacionRCHTR_Cob", function (idBanco) {
        cargarBancoEmpresaCtaCtePorBancoRCHTR_Cob(idBanco, listasTORCHTR_Cob.listaBancosEmpresaCtaCte);
        maskInputNumOperacionRCHTR_Cob(idBanco);
    }, 1, null, function () {
        getListaBancosEmpresa("#txtIdBancoTransfRCHTR_Cob", "#txtDescBancoTransfRCHTR_Cob", "#txtNumOperacionRCHTR_Cob", function (idBanco) {
            cargarBancoEmpresaCtaCtePorBancoRCHTR_Cob(idBanco, listasTORCHTR_Cob.listaBancosEmpresaCtaCte);
            maskInputNumOperacionRCHTR_Cob(idBanco);
        });
    });
    crearDialogMensajeConfirmacion("#dialog-nuevoRCHTR_Cob", null, function () {
        $("#dialog-nuevoRCHTR_Cob").dialog("close");
        recargarRegistrarChequeTransferenciaRCHTR_Cob();
    }, null, "&#191; DESEA INGRESAR UN NUEVO CHEQUE/TRANSFERENCIA?");
    crearDialogMensajeConfirmacion("#dialog-registrarChequeTransferenciaRCHTR_Cob", null, function () {
        registrarChequeTransferenciaRCHTR_Cob();
    }, null, "&#191; DESEA REGISTRAR CHEQUE/TRANSFERENCIA?");
    $("#txtFechaOperacRCHTR_Cob").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txtFechaOperacRCHTR_Cob").mask("99/99/9999");
    $("#txtFechaEmisionRCHTR_Cob").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txtFechaEmisionRCHTR_Cob").mask("99/99/9999");
    $("#hddTipoRegimenRCHTR_Cob").val('0');
}

function asignarEventosRCHTR_Cob() {
    saltoSiguiente("#txtNumeroChequeRCHTR_Cob", "#btnBuscarRCHTR_Cob");
    saltoSiguiente("#txtFechaOperacRCHTR_Cob", "#btnBuscarRCHTR_Cob");
    saltoSiguiente("#txtFechaEmisionRCHTR_Cob", "#txtObservacionesRCHTR_Cob");
    saltoSiguiente("#txtNumOperacionRCHTR_Cob", "#txtFechaOperacRCHTR_Cob");
    saltoSiguiente("#txtIdBancoEmpresaCtaCteRCHTR_Cob", "#txtObservacionesRCHTR_Cob");
    saltoSiguiente("#txtObservacionesRCHTR_Cob", "#btnRegistrarChequeTransferenciaRCHTR_Cob");
    saltoSiguiente("#chkEsJudicialRCHTR_Cob", "#txtNumeroExpedienteRCHTR_Cob");
    saltoSiguiente("#txtNumeroExpedienteRCHTR_Cob", "#txtMontoRCHTR_Cob");
    saltoSiguiente("#txtNumeroDocRCHTR_Cob", "#txtMontoRCHTR_Cob");
    $("#btnBuscarRCHTR_Cob").click(function () {
        if (!hayCamposBusqVaciosRCHTR_Cob()) {
            buscarChequeTransferenciaRCHTR_Cob();
        }
    });
    $("#btnRecargarRCHTR_Cob").click(function () {
        $("#dialog-nuevoRCHTR_Cob").dialog("open");
    });
    $("#btnRegistrarChequeTransferenciaRCHTR_Cob").click(function () {
        if (!hayCamposVaciosEnvioRCHTR_Cob()) {
            $("#dialog-registrarChequeTransferenciaRCHTR_Cob").dialog("open");
        }
    });
    $("#btnRegresarRCHTR_Cob").click(function () {
        irFormularioInicioRCHTR_Cob();
    });
    $(".regimenRCHTR_Cob").hide();
    $("#chkEsJudicialRCHTR_Cob").click(function () {
        if (valch("#chkEsJudicialRCHTR_Cob")) {
            $(".judicialRCHTR_Cob").show();
            $("#txtNumeroExpedienteRCHTR_Cob").focus();
            $("#txtDescBancoEmpresaCtaCteRCHTR_Cob").attr("disabled", false);
            $("#txtDescBancoEmpresaCtaCteRCHTR_Cob").attr("readonly", false);
            saltoSiguiente("#txtMontoRCHTR_Cob", "#txtDescBancoEmpresaCtaCteRCHTR_Cob");
            saltoSiguiente("#txtDescBancoEmpresaCtaCteRCHTR_Cob", "#txtObservacionesRCHTR_Cob");
        } else {
            $(".judicialRCHTR_Cob").hide();
            $("#txtDescBancoEmpresaCtaCteRCHTR_Cob").attr("disabled", true);
            $("#txtDescBancoEmpresaCtaCteRCHTR_Cob").attr("readonly", true);
            $("#txtDescBancoEmpresaCtaCteRCHTR_Cob").val("4011111011");
        }
    });
}

function cargar_div_tipoTransferencia_RCHTR_Cob(sel) {

    switch (sel) {
        case '0':
            asignarValorAC("#txtIdBancoTransfRCHTR_Cob", "#txtDescBancoTransfRCHTR_Cob", "");
            adco("#txtIdBancoTransfRCHTR_Cob", true);
            $("#txtIdBancoTransfRCHTR_Cob").focus();
            break;
        case '1':
        case '2':
            asignarValorAC("#txtIdBancoTransfRCHTR_Cob", "#txtDescBancoTransfRCHTR_Cob", 4);
            adco("#txtIdBancoTransfRCHTR_Cob", false);
            $("#txtNumOperacionRCHTR_Cob").unmask();
            $("#txtNumOperacionRCHTR_Cob").attr('placeholder', '');
            $("#txtNumOperacionRCHTR_Cob").focus();
            break;

    }
    $("#hddTipoRegimenRCHTR_Cob").val(sel);
}

function hayCamposBusqVaciosRCHTR_Cob() {
    var compChequeTrasnferenciaRCHTR_Cob;
    compChequeTrasnferenciaRCHTR_Cob = [
        {
            id: "#txtHIdTipoChequeRCHTR_Cob",
            descripcion: "TIPO"
        }
    ];
    var tipoChequeTransferencia = $("#txtHIdTipoChequeRCHTR_Cob").val();
    switch (tipoChequeTransferencia) {
        case TIPOCHEQUETRANSFERENCIA.CHEQUE:
            compChequeTrasnferenciaRCHTR_Cob.push({
                id: "#txtIdBancoChequeRCHTR_Cob",
                descripcion: "BANCO"
            }, {
                id: "#txtNumeroChequeRCHTR_Cob",
                descripcion: "C\xD3DIGO_CHEQUE"
            });
            break;
        case TIPOCHEQUETRANSFERENCIA.TRANSFERENCIA:
            compChequeTrasnferenciaRCHTR_Cob.push({
                id: "#txtIdBancoTransfRCHTR_Cob",
                descripcion: "BANCO"
            }, {
                id: "#txtNumOperacionRCHTR_Cob",
                descripcion: "N\xDAMERO_OPERACI\xD3N"
            }, {
                id: "#txtFechaOperacRCHTR_Cob",
                descripcion: "FECHA_OPERACI\xD3N"
            });
            break;
    }
    var mensaje = evaluarCamposVacios(compChequeTrasnferenciaRCHTR_Cob);
    if (isNotVacio(mensaje)) {
        $("#mensajeRCHTR_Cob").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        return true;
    }
    return false;
}

function hayCamposVaciosEnvioRCHTR_Cob() {
    var compAEnviar = [{
            id: "#txtHIdTipoChequeRCHTR_Cob",
            descripcion: "TIPO"
        }];
    var tipoChequeTransferencia = $("#txtHIdTipoChequeRCHTR_Cob").val();
    switch (tipoChequeTransferencia) {
        case TIPOCHEQUETRANSFERENCIA.CHEQUE:
            compAEnviar.push({
                id: "#txtIdBancoChequeRCHTR_Cob",
                descripcion: "BANCO"
            }, {
                id: "#txtNumeroChequeRCHTR_Cob",
                descripcion: "C\xD3DIGO_CHEQUE"
            }, {
                id: "#txtMontoRCHTR_Cob",
                descripcion: "MONTO_CHEQUE"
            }, {
                id: "#txtFechaEmisionRCHTR_Cob",
                descripcion: "FECHA_EMISI\xD3N_CHEQUE"
            });
            break;
        case TIPOCHEQUETRANSFERENCIA.TRANSFERENCIA:
            compAEnviar.push({
                id: "#txtMontoRCHTR_Cob",
                descripcion: "MONTO"
            }, {
                id: "#txtIdBancoEmpresaCtaCteRCHTR_Cob",
                descripcion: "CUENTA"
            });
            if ($("#hddTipoRegimenRCHTR_Cob").val() == '2') {
                compAEnviar.push({
                    id: "#txtNumeroDocRCHTR_Cob",
                    descripcion: "NRO_DOCUMENTO"
                });
            }
            if ($("#hddTipoRegimenRCHTR_Cob").val() == '2' && valch("#chkEsJudicialRCHTR_Cob")) {
                compAEnviar.push({
                    id: "#txtNumeroExpedienteRCHTR_Cob",
                    descripcion: "NRO_EXPEDIENTE"
                }, {
                    id: "#txtDescBancoEmpresaCtaCteRCHTR_Cob",
                    descripcion: "CUENTA_CONTABLE"
                });
            }
            break;
    }
    var mensaje = evaluarCamposVacios(compAEnviar);
    if (isNotVacio(mensaje)) {
        $("#mensajeRCHTR_Cob").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        return true;
    }
    return false;
}

function cargarFormularioRegistroRCHTR_Cob() {
    var idTipoChequeTransferencia = $("#txtHIdTipoChequeRCHTR_Cob").val();
    $(".divComponentesRCHTR_Cob").hide();
    $(".compRegistroRCHTR_Cob").hide();
    $("#divFormRegistroRCHTR_Cob").show();
    $("#tbFormRegistroRCHTR_Cob").removeClass();
    habilitarCompBusqRCHTR_Cob(true);
    habilitarCompRCHTR_Cob(false);
    habilitarBotonesRCHTR_Cob(true);
    limpiarCompBusqRCHTR_Cob();
    limpiarComponentesRCHTR_Cob();
    switch (idTipoChequeTransferencia) {
        case TIPOCHEQUETRANSFERENCIA.CHEQUE:
            $("#divCompChequeRCHTR_Cob").show();
            $(".compChequeRCHTR_Cob").show();
            $("#tbFormRegistroRCHTR_Cob").addClass('w70');
            $("#divPadreRCHTR_Cob .titulo1").html("REGISTRO DE CHEQUE");
            setMensaje("#mensajeRCHTR_Cob", "SELECCIONE LOS PAR\xC1METROS PARA REGISTRAR EL CHEQUE", MSG.INFO);
            saltoSiguiente("#txtMontoRCHTR_Cob", "#txtFechaEmisionRCHTR_Cob", 'num', 2);
            $("#txtIdBancoChequeRCHTR_Cob").focus();
            break;
        case TIPOCHEQUETRANSFERENCIA.TRANSFERENCIA:
            $("#divCompTransferenciaRCHTR_Cob").show();
            $(".compTrasferenciaRCHTR_Cob").show();
            $("#tbFormRegistroRCHTR_Cob").addClass('w80');
            $("#divPadreRCHTR_Cob .titulo1").html("REGISTRO DE TRANSFERENCIA");
            setMensaje("#mensajeRCHTR_Cob", "SELECCIONE LOS PAR\xC1METROS PARA REGISTRAR LA TRANSFERENCIA", MSG.INFO);
            saltoSiguiente("#txtMontoRCHTR_Cob", "#txtIdBancoEmpresaCtaCteRCHTR_Cob", 'num', 2);
            $("#txtIdBancoTransfRCHTR_Cob").focus();
            $("#hddTipoRegimenRCHTR_Cob").val('0');
            break;
    }
}

function irFormularioInicioRCHTR_Cob() {
    cargaDinamicoComercial($("#idFlujoRCHTR_Cob").val(), "atras", "#divMantChequeTransferenciaMChT_Cob");
}

function maskInputNumOperacionRCHTR_Cob(idBanco) {
    var mask = '';
    var lista = listasTORCHTR_Cob.listaBancosEmpresa;
    for (var i in lista) {
        if (lista[i].id.toString() === idBanco.toString()) {
            mask = lista[i].mask;
            break;
        }
    }
    $("#txtNumOperacionRCHTR_Cob").unmask();
    if (isNotVacio(mask)) {
        $("#txtNumOperacionRCHTR_Cob").mask(mask);
    }
    $("#txtNumOperacionRCHTR_Cob").val('');
    $("#txtNumOperacionRCHTR_Cob").attr('placeholder', mask);
}

function habilitarCompRCHTR_Cob(modo) {
    adco("#txtMontoRCHTR_Cob", modo);
    adco("#txtFechaEmisionRCHTR_Cob", modo);
    adco("#txtIdBancoEmpresaCtaCteRCHTR_Cob", modo);
    adco("#txtObservacionesRCHTR_Cob", modo);
    adcoui("#btnRecargarRCHTR_Cob", modo);
    adcoui("#btnRegistrarChequeTransferenciaRCHTR_Cob", modo);
    adcoui("#btnRegresarRCHTR_Cob", modo);
    adco("#txtNumeroDocRCHTR_Cob", modo);
    adco("#txtNumeroExpedienteRCHTR_Cob", modo);
    adco("#chkEsJudicialRCHTR_Cob", modo);
    if (!modo && valch("#chkEsJudicialRCHTR_Cob") && $("#hddTipoRegimenRCHTR_Cob").val() == '2') {
        $("#txtDescBancoEmpresaCtaCteRCHTR_Cob").attr("disabled", true);
        $("#txtDescBancoEmpresaCtaCteRCHTR_Cob").attr("readonly", true);
    }
}

function habilitarTipoRegimenRCHTR_Cob(modo) {
    var idTipoRegimenT = $("#hddTipoRegimenRCHTR_Cob").val();
    if (modo) { //se activa el formulario 2 (Debajo)
        adco(".rbtLblTipoRegimenRCHTR_Cob", false);
        $(".judicialRCHTR_Cob").hide();
        mdch("#chkEsJudicialRCHTR_Cob", false);
        switch (idTipoRegimenT) {
            case '0':
                $("#txtIdBancoEmpresaCtaCteRCHTR_Cob").show();
                break;
            case '1'://detraccion
                $(".retencionRCHTR_Cob").hide();
                adco("#txtIdBancoEmpresaCtaCteRCHTR_Cob", false);
                $("#txtIdBancoEmpresaCtaCteRCHTR_Cob").val("10");
                $("#txtDescBancoEmpresaCtaCteRCHTR_Cob").val("0631-060382");
                saltoSiguiente("#txtMontoRCHTR_Cob", "#txtObservacionesRCHTR_Cob");
                break;
            case '2'://retencion
                setTimeout(function () {
                    $("#txtNumeroDocRCHTR_Cob").focus();
                }, 500);
                $(".regimenRCHTR_Cob").show();
                $(".retencionRCHTR_Cob").show();
                saltoSiguiente("#txtNumeroDocRCHTR_Cob", "#chkEsJudicialRCHTR_Cob");
                $("#txtIdBancoEmpresaCtaCteRCHTR_Cob").hide();
                $("#txtIdBancoEmpresaCtaCteRCHTR_Cob").val("10");
                $("#txtDescBancoEmpresaCtaCteRCHTR_Cob").val("4011111011");
                break;
            default :
                console.log("No es transferencia");
                break;
        }
    } else {//No se activa el formulario 2 (Debajo)
        if (idTipoRegimenT != "" && !recargarRCHTR_Cob) {
            switch (idTipoRegimenT) {
                case '0':
                    mdch("#rbtRadioTipoTransf_Normal_RCHTR_Cob", true);
                    cargar_div_tipoTransferencia_RCHTR_Cob('0');
                    break;
                case '1':
                    mdch("#rbtRadioTipoTransf_Detraccion_RCHTR_Cob", true);
                    cargar_div_tipoTransferencia_RCHTR_Cob('1');
                    break;
                case '2':
                    mdch("#rbtRadioTipoTransf_Retencion_RCHTR_Cob", true);
                    cargar_div_tipoTransferencia_RCHTR_Cob('2');
                    break;
            }
        } else {
            mdch("#rbtRadioTipoTransf_Normal_RCHTR_Cob", true);
            cargar_div_tipoTransferencia_RCHTR_Cob('0');
            recargarRCHTR_Cob = false;
        }
        $(".regimenRCHTR_Cob").hide();
    }
}

function getDatosChequeTransfRCHTR_Cob() {
    var datos = getDatosBusqRCHTR_Cob();
    datos.montoChequeTransferencia = $("#txtMontoRCHTR_Cob").val();
    datos.idCorrBancoEmpresaCTACTE = $("#txtIdBancoEmpresaCtaCteRCHTR_Cob").val();
    datos.numCuentaBancoCtaCte = $("#txtDescBancoEmpresaCtaCteRCHTR_Cob").val();
    datos.fechaEmision = isNotVacio(datos.fechaEmision) ? datos.fechaEmision : $("#txtFechaEmisionRCHTR_Cob").val();
    datos.observaciones = $("#txtObservacionesRCHTR_Cob").val();
    datos.numDocumento = ($("#hddTipoRegimenRCHTR_Cob").val() == '2' ? $("#txtNumeroDocRCHTR_Cob").val() : null);
    datos.numExpediente = ((valch("#chkEsJudicialRCHTR_Cob") && $("#hddTipoRegimenRCHTR_Cob").val() == '2') ? $("#txtNumeroExpedienteRCHTR_Cob").val() : null);
    datos.flagJudicial = valch("#chkEsJudicialRCHTR_Cob");
    datos.cuentaContable = ($("#hddTipoRegimenRCHTR_Cob").val() == '2' ? $("#txtDescBancoEmpresaCtaCteRCHTR_Cob").val() : null);
    return JSON.stringify(datos);
}

function getDatosBusqRCHTR_Cob() {
    var idTipoChequeTransferencia = $("#txtHIdTipoChequeRCHTR_Cob").val();
    var datos = {idTipoChequeTransferencia: idTipoChequeTransferencia};
    switch (idTipoChequeTransferencia) {
        case TIPOCHEQUETRANSFERENCIA.CHEQUE:
            datos.idBanco = $("#txtIdBancoChequeRCHTR_Cob").val();
            datos.numCheque = $("#txtNumeroChequeRCHTR_Cob").val();
            break;
        case TIPOCHEQUETRANSFERENCIA.TRANSFERENCIA:
            datos.idBanco = $("#txtIdBancoTransfRCHTR_Cob").val();
            datos.numOperacion = replaceAll($("#txtNumOperacionRCHTR_Cob").val(), '.', '');
            datos.fechaEmision = $("#txtFechaOperacRCHTR_Cob").val();
            datos.idTipoRegimenT = ($("#hddTipoRegimenRCHTR_Cob").val() == '0' ? null : $("#hddTipoRegimenRCHTR_Cob").val());
            break;
    }
    return datos;
}

function habilitarBotonesRCHTR_Cob(modo) {
    adcoui("#btnRecargarRCHTR_Cob", modo);
    adcoui("#btnRegistrarChequeTransferenciaRCHTR_Cob", !modo);
    adcoui("#btnRegresarRCHTR_Cob", modo);
}

function inputFocusBusqRCHTR_Cob(idTipo) {
    switch (idTipo) {
        case TIPOCHEQUETRANSFERENCIA.CHEQUE:
            $("#txtIdBancoChequeRCHTR_Cob").focus();
            break;
        case TIPOCHEQUETRANSFERENCIA.TRANSFERENCIA:
            $("#txtIdBancoTransfRCHTR_Cob").focus();
            break;
    }
}