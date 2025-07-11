function inicializar_cob_buscarChequeTransferencia(listaBancosEmpresa, listaTipoChequeTransferencia, listaBancosEmpresaCtaCte) {
    $("#btnBuscarBCHTR_Cob").button();
    $("#btnRecargarBCHTR_Cob").button();
    $("#btnRegresarBCHTR_Cob").button();
    $("#btnEditarBCHTR_Cob").button();
    $("#btnCancelarBCHTR_Cob").button();
    $("#btnGuardarBCHTR_Cob").button();
    $("#btnAnularBCHTR_Cob").button();
    $('#tabsBCHTR_Cob').crearTabs();
    estilizaBoton("#btnBuscarBCHTR_Cob", BTN.BUSCAR);
    estilizaBoton("#btnRecargarBCHTR_Cob", BTN.ACTUALIZAR_RECARGAR);
    estilizaBoton("#btnRegresarBCHTR_Cob", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnEditarBCHTR_Cob", BTN.EDITAR);
    estilizaBoton("#btnCancelarBCHTR_Cob", BTN.CANCELAR);
    estilizaBoton("#btnGuardarBCHTR_Cob", BTN.GUARDAR);
    estilizaBoton("#btnAnularBCHTR_Cob", BTN.ELIMINAR);
//    cargaDataAutoComp(listaBancosEmpresa,"#txtIdBancoBCHTR_Cob","#txtDescBancoEdicionBCHTR_Cob","#txtIdTipoChequeBCHTR_Cob");
    cargaDataAutoComp(listaTipoChequeTransferencia, "#txtIdTipoChequeBCHTR_Cob", "#txtDescTipoChequeBCHTR_Cob", "#txtNumeroChequeBCHTR_Cob");
    cargaDataAutoComp(listaBancosEmpresa, "#txtIdBancoEdicionBCHTR_Cob", "#txtDescBancoEdicionBCHTR_Cob", "#txtCodigoChequeBCHTR_Cob", function (idBanco) {
        cargarBancoEmpresaCtaCtePorBancoBCHTR_Cob(idBanco, listaBancosEmpresaCtaCte);
        maskInputNumOperacionBCHTR_Cob(idBanco, listaBancosEmpresa);
    }, 1, null, function () {
        getListaBancosEmpresa("#txtIdBancoEdicionBCHTR_Cob", "#txtDescBancoEdicionBCHTR_Cob", "#txtCodigoChequeBCHTR_Cob", function (idBanco) {
            cargarBancoEmpresaCtaCtePorBancoBCHTR_Cob(idBanco, listaBancosEmpresaCtaCte);
            maskInputNumOperacionBCHTR_Cob(idBanco, listaBancosEmpresa);
        });
    });
    $("#btnBuscarBCHTR_Cob").click(function () {
        var tipo_busq = 2;
        var compChequeTrasnferenciaBCHTR_Cob;
        compChequeTrasnferenciaBCHTR_Cob = [
            {
                id: "#txtNumeroCodigoGeneradoBCHTR_Cob",
                descripcion: "C\xD3DIGO"
            }];

        var mensaje = evaluarCamposVacios(compChequeTrasnferenciaBCHTR_Cob);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeBCHTR_Cob").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
            return;
        }
        var miData = {
            idBanco: $("#txtIdBancoBCHTR_Cob").val(),
            numCheque: $("#txtNumeroChequeBCHTR_Cob").val(),
            idTipoChequeTransferencia: $("#txtIdTipoChTrBCHTR_Cob").val(),
            codigoGenerado: $("#txtNumeroCodigoGeneradoBCHTR_Cob").val(),
            tipoBusqueda: tipo_busq
        };
        buscarChequeTransferenciaBCHTR_Cob(miData);
    });
    $("#btnRecargarBCHTR_Cob").click(function () {
        $("#dialog-nuevoBCHTR_Cob").dialog("open");
    });
    $("#btnRegresarBCHTR_Cob").click(function () {
        cargaDinamicoComercial($("#idFlujoBCHTR_Cob").val(), "atras", "#divMantChequeTransferenciaMChT_Cob", {
            tipoBusq: $("#txtHtipoBusqBCHTR_Cob").val(),
            codigoBusq: $("#txtHcodigoBusqBCHTR_Cob").val(),
            idTipoDocBusq: $("#txtHIdTipoDocBusqBCHTR_Cob").val(),
            idBancoBusq: $("#txtHIdBancoBusqBCHTR_Cob").val(),
            fechaBusq: $("#txtHfechaBusqBCHTR_Cob").val(),
            dniRecaudadorBusq: $("#txtHdniRecaudadorBusqBCHTR_Cob").val()
        });
    });
    crearDialogMensajeConfirmacion("#dialog-nuevoBCHTR_Cob", null, function () {
        $("#dialog-nuevoBCHTR_Cob").dialog("close");
        recargarRegistrarChequeTransferenciaBCHTR_Cob();
    }, null, "&#191; DESEA INGRESAR UN NUEVO CHEQUE/TRANSFERENCIA?");
    crearDialogMensajeConfirmacion("#dialog-guardarEdicionBCHTR_Cob", null, function () {
        $("#dialog-guardarEdicionBCHTR_Cob").dialog("close");
        guardarEdicionBCHTR_Cob();
    }, null, "&#191; DESEA GUARDAR LOS DATOS?");
    crearDialogMensajeConfirmacion("#dialog-anularBCHTR_Cob", null, function () {
        $("#dialog-anularBCHTR_Cob").dialog("close");
        anularBCHTR_Cob();
    }, null, "&#191; DESEA ANULAR CHEQUE/TRANSFERENCIA?");

    $("#rbtCodGeneradoBCHTR_Cob").click(function () {
        if ($("#rbtCodGeneradoBCHTR_Cob").is(":checked")) {
            $("#mensajeBCHTR_Cob").html("<span class='lbinfo'>INGRESE C&Oacute;DIGO GENERADO</span>");
            $(".busqBCHTR_Cob_1").hide();
            $(".datGeneBCHTR_Cob").val("");
            asignarValorAC("#txtIdBancoBCHTR_Cob", "#txtDescBancoEdicionBCHTR_Cob", "");//
            asignarValorAC("#txtIdBancoEdicionBCHTR_Cob", "#txtDescBancoEdicionBCHTR_Cob", "");
            asignarValorAC("#txtIdTipoChequeBCHTR_Cob", "#txtDescTipoChequeBCHTR_Cob", "");
            $("#txtNumeroChequeBCHTR_Cob").val("");
            $(".busqBCHTR_Cob_2").fadeIn();
            $("#txtNumeroCodigoGeneradoBCHTR_Cob").focus();
        }
    });
    $("#btnCancelarBCHTR_Cob").hide();
    $("#btnEditarBCHTR_Cob").hide();
    $("#btnGuardarBCHTR_Cob").hide();
    $("#btnAnularBCHTR_Cob").hide();

    $("#btnEditarBCHTR_Cob").click(function () {
        hacerCamposEditablesBCHTR_Cob(true);
    });
    $("#btnAnularBCHTR_Cob").click(function () {
        verificarAnularChequeBCHTR_Cob();
    });
    $("#btnCancelarBCHTR_Cob").click(function () {
        adcoui("#btnBuscarBCHTR_Cob", true);
        $("#btnBuscarBCHTR_Cob").click();
    });
    $("#btnGuardarBCHTR_Cob").click(function () {
        verificarGuardarEdicionBCHTR_Cob();
    });
    $("#txtFechaEmisionBCHTR_Cob").datepicker({
        firstDay: 1,
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });
}

function hacerCamposEditablesBCHTR_Cob(valor) {
    if (valor) {//hacemos editables
        var tipoDoc = $("#txtIdTipoChTrBCHTR_Cob").val();
        switch (tipoDoc) {
            case "1"://cheque
                $("#txtCodigoChequeBCHTR_Cob").removeClass("txtLabel");
                saltoSiguiente("#txtIdBancoEdicionBCHTR_Cob", "#txtCodigoChequeBCHTR_Cob");
                saltoSiguiente("#txtCodigoChequeBCHTR_Cob", "#txtMontoBCHTR_Cob");
                saltoSiguiente("#txtMontoBCHTR_Cob", "#txtFechaEmisionBCHTR_Cob", "num", 2, function () {
                    if (Number($("#txtMontoBCHTR_Cob").val()) < Number($("#txtMontoUtilizadoBCHTR_Cob").val())) {
                        $("#txtMontoBCHTR_Cob").focus();
                        $("#txtMontoBCHTR_Cob").select();
                        setMensaje("#mensajeBCHTR_Cob", "EL MONTO NO PUEDE SER MENOR QUE EL MONTO UTILIZADO", MSG.FRACASO);
                    } else {
                        setMensaje("#mensajeBCHTR_Cob", "", MSG.FRACASO);
                    }
                    $("#txtMontoDisponibleBCHTR_Cob").val((Number($("#txtMontoBCHTR_Cob").val()) - Number($("#txtMontoUtilizadoBCHTR_Cob").val())).toFixed(2));
                });
                break;
            case "2"://transferencia
                $("#txtNumOperacionBCHTR_Cob").removeClass("txtLabel");
                $("#txtIdBancoEmpresaCtaCteBCHTR_Cob").show();
                $("#txtBancoEmpresaCtaCteBCHTR_Cob").removeClass("txtLabel").addClass("autocomp");
                saltoSiguiente("#txtIdBancoEdicionBCHTR_Cob", "#txtNumOperacionBCHTR_Cob");
                saltoSiguiente("#txtNumOperacionBCHTR_Cob", "#txtMontoBCHTR_Cob");
                saltoSiguiente("#txtMontoBCHTR_Cob", "#txtIdBancoEmpresaCtaCteBCHTR_Cob", "num", 2, function () {
                    if (Number($("#txtMontoBCHTR_Cob").val()) < Number($("#txtMontoUtilizadoBCHTR_Cob").val())) {
                        $("#txtMontoBCHTR_Cob").focus();
                        $("#txtMontoBCHTR_Cob").select();
                        setMensaje("#mensajeBCHTR_Cob", "EL MONTO NO PUEDE SER MENOR QUE EL MONTO UTILIZADO", MSG.FRACASO);
                    } else {
                        setMensaje("#mensajeBCHTR_Cob", "", MSG.FRACASO);
                    }
                    $("#txtMontoDisponibleBCHTR_Cob").val((Number($("#txtMontoBCHTR_Cob").val()) - Number($("#txtMontoUtilizadoBCHTR_Cob").val())).toFixed(2));
                });
                saltoSiguiente("#txtIdBancoEmpresaCtaCteBCHTR_Cob", "#txtFechaEmisionBCHTR_Cob");
                break;
            default :
        }
        $("#txtIdBancoEdicionBCHTR_Cob").show();
        $("#txtDescBancoEdicionBCHTR_Cob").removeClass("txtLabel").addClass("autocomp");
        $("#txtMontoBCHTR_Cob").removeClass("txtLabel");
        $("#txtFechaEmisionBCHTR_Cob").removeClass("txtLabel");
        adco(".permiteEdicionBCHTR_Cob", true);
        $("#btnCancelarBCHTR_Cob").show();
        $("#btnGuardarBCHTR_Cob").show();
        adcoui("#btnEditarBCHTR_Cob", false);
        adcoui("#btnAnularBCHTR_Cob", false);
        setTimeout(function () {
            $("#txtIdBancoEdicionBCHTR_Cob").focus();
        }, 300);
    } else {
        $("#txtIdBancoEdicionBCHTR_Cob").hide();
        $("#txtDescBancoEdicionBCHTR_Cob").addClass("txtLabel").removeClass("autocomp");
        $("#txtMontoBCHTR_Cob").addClass("txtLabel");
        $("#txtNumOperacionBCHTR_Cob").addClass("txtLabel");
        $("#txtIdBancoEmpresaCtaCteBCHTR_Cob").hide();
        $("#txtBancoEmpresaCtaCteBCHTR_Cob").addClass("txtLabel").removeClass("autocomp");
        $("#txtFechaEmisionBCHTR_Cob").addClass("txtLabel");
        $("#txtCodigoChequeBCHTR_Cob").addClass("txtLabel");
        $("#txtIdBancoEmpresaCtaCteBCHTR_Cob").hide();
        adco(".permiteEdicionBCHTR_Cob", false);
    }
    adco("#txtNumeroCodigoGeneradoBCHTR_Cob", !valor);
    adcoui("#btnBuscarBCHTR_Cob", !valor);
    adcoui("#btnRecargarBCHTR_Cob", !valor);
    adcoui("#btnRegresarBCHTR_Cob", !valor);
    adcoui("#btnCancelarBCHTR_Cob", valor);
    adcoui("#btnGuardarBCHTR_Cob", valor);
}

function recargarRegistrarChequeTransferenciaBCHTR_Cob() {
    cargaDinamicoComercial($("#idFlujoBCHTR_Cob").val(), "recargar", "#divPadreBCHTR_Cob");
}

function buscarChequeTransferenciaBCHTR_Cob(miData) {
    ajaxGeneral("buscarChequeTransferencia.htm", miData, function () {
        $("#btnBuscarBCHTR_Cob").blur();
        $("#mensajeBCHTR_Cob").html("<span class='lbinfo'>BUSCANDO...</span>");
        $("#btnBuscarBCHTR_Cob").button("option", "disabled", true);
        $(".datGeneBCHTR_Cob").val("");
        $("#btnCancelarBCHTR_Cob").hide();
        $("#btnGuardarBCHTR_Cob").hide();
        $("#btnEditarBCHTR_Cob").hide();
        $("#btnAnularBCHTR_Cob").hide();
        adcoui("#btnEditarBCHTR_Cob", true);
        adcoui("#btnAnularBCHTR_Cob", true);
        hacerCamposEditablesBCHTR_Cob(false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, datat) {
            var datosChequeTransferencia = JSON.parse(datat);
            $("#mensajeBCHTR_Cob").html(msg);
            $("#txtHidCorrChequeBCHTR_Cob").val(datosChequeTransferencia.idCorrCheque);
            $("#txtCodigoGeneradoBCHTR_Cob").val(datosChequeTransferencia.codigoGenerado);
            $("#txtIdTipoChTrBCHTR_Cob").val(datosChequeTransferencia.idTipoChequeTransferencia);
            $("#txtDescTipoChTrBCHTR_Cob").val(datosChequeTransferencia.descTipoChtT);
            cargarCuentasyMskNumOperacionBCHTR_Cob(datosChequeTransferencia.idCorrBancoEmpresa);
            asignarValorAC("#txtIdBancoEdicionBCHTR_Cob", "#txtDescBancoEdicionBCHTR_Cob", datosChequeTransferencia.idCorrBancoEmpresa);
            $("#txtDescBancoEdicionBCHTR_Cob").val(datosChequeTransferencia.descBanco);
            $("#txtCodigoChequeBCHTR_Cob").val(datosChequeTransferencia.codigoCheque);
            $("#txtNumOperacionBCHTR_Cob").val(datosChequeTransferencia.numOperacion);
            $("#txtMontoBCHTR_Cob").val(Number(datosChequeTransferencia.monto).toFixed(2));
            $("#txtFechaEmisionBCHTR_Cob").val(datosChequeTransferencia.fechaEmision);
            $("#txtFechaRegistroBCHTR_Cob").val(datosChequeTransferencia.fechaRegistro);
            $("#txtUsuarioRegistroBCHTR_Cob").val(datosChequeTransferencia.datosUsuarioRegistro);
            asignarValorAC("#txtIdBancoEmpresaCtaCteBCHTR_Cob", "#txtBancoEmpresaCtaCteBCHTR_Cob", buscarIdDeListaByDescripcion(convierteObjetoTipoListaBancoEmpresaCtaCteBCHTR_Cob(listasBCHTR.listaBancosEmpresaCtaCte), datosChequeTransferencia.numCuentaBancoCtaCte));
            $("#txtBancoEmpresaCtaCteBCHTR_Cob").removeClass("autocomp");
            $("#txtMontoUtilizadoBCHTR_Cob").val(Number(datosChequeTransferencia.montoUtilizado).toFixed(2));
            $("#txtMontoDisponibleBCHTR_Cob").val(Number(datosChequeTransferencia.montoDisponible).toFixed(2));
            $("#txtEstadoChequeBCHTR_Cob").val(datosChequeTransferencia.descEstadoChequeT);
            adco(".datBusquedaBCHTR_Cob", true);
            mostrarComponentesBCHTR_Cob(datosChequeTransferencia.idTipoChequeTransferencia);
            if (datosChequeTransferencia.idEstadoChequeT == 1) {
                $("#btnEditarBCHTR_Cob").show();
                $("#btnAnularBCHTR_Cob").show();
            }
        }, function (msg) {
            $("#mensajeBCHTR_Cob").html(msg);
        }, function (msg) {
            $("#mensajeBCHTR_Cob").html(msg);
        });
    }, function () {}, function () {
        $("#btnBuscarBCHTR_Cob").button("option", "disabled", false);
        $("#txtNumeroCodigoGeneradoBCHTR_Cob").focus();
    }, false);
}

function after_ready_cob_buscarChequeTransferencia() {
    $("#txtNumeroCodigoGeneradoBCHTR_Cob").focus();
    saltoSiguiente("#txtNumeroChequeBCHTR_Cob", "#btnBuscarBCHTR_Cob");
    saltoSiguiente("#txtNumeroCodigoGeneradoBCHTR_Cob", "#btnBuscarBCHTR_Cob");

    saltoSiguiente("#txtFechaEmisionBCHTR_Cob", "#btnGuardarBCHTR_Cob");
    adco(".datGeneBCHTR_Cob", false);
    $(".busqBCHTR_Cob_1").hide();
    if ($("#txtNumeroCodigoGeneradoBCHTR_Cob").val() != "") {
        $("#btnBuscarBCHTR_Cob").click();
    }
    hacerCamposEditablesBCHTR_Cob(false);
}

function mostrarComponentesBCHTR_Cob(idTipoChtT) {
    switch (idTipoChtT) {
        case TIPOCHEQUETRANSFERENCIA.CHEQUE:
            $(".datosChequeBCHTR_Cob").show();
            $(".datosTransferenciaBCHTR_Cob").hide();
            break;
        case TIPOCHEQUETRANSFERENCIA.TRANSFERENCIA:
            $(".datosChequeBCHTR_Cob").hide();
            $(".datosTransferenciaBCHTR_Cob").show();
            break;
    }
}

function cargarBancoEmpresaCtaCtePorBancoBCHTR_Cob(idBanco, listaBancoEmpresaCtaCte) {
    $("#txtIdBancoEmpresaCtaCteBCHTR_Cob").val("");
    $("#txtBancoEmpresaCtaCteBCHTR_Cob").val("");
    var nuevaListaBancoEmpresaCtaCte;
    nuevaListaBancoEmpresaCtaCte = $.grep(listaBancoEmpresaCtaCte, function (bancoEmpresaCtaCte) {
        return bancoEmpresaCtaCte.idBancoEmpresa.toString() === idBanco.toString();
    });
    cargaDataAutoComp(convierteObjetoTipoListaBancoEmpresaCtaCteBCHTR_Cob(nuevaListaBancoEmpresaCtaCte), "#txtIdBancoEmpresaCtaCteBCHTR_Cob", "#txtBancoEmpresaCtaCteBCHTR_Cob", "#txtFechaEmisionBCHTR_Cob");
}

function convierteObjetoTipoListaBancoEmpresaCtaCteBCHTR_Cob(listaBancoEmpresaCtaCte) {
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

function maskInputNumOperacionBCHTR_Cob(idBanco, listaBancosEmpresa) {
    var mask = '';
    var lista = listaBancosEmpresa;
    for (var i in lista) {
        if (lista[i].id.toString() === idBanco.toString()) {
            mask = lista[i].mask;
            break;
        }
    }
    $("#txtNumOperacionBCHTR_Cob").unmask();
    if (isNotVacio(mask)) {
        $("#txtNumOperacionBCHTR_Cob").mask(mask);
    }
    $("#txtNumOperacionBCHTR_Cob").val('');
    $("#txtNumOperacionBCHTR_Cob").attr('placeholder', mask);
}

function cargarCuentasyMskNumOperacionBCHTR_Cob(idBanco) {
    cargarBancoEmpresaCtaCtePorBancoBCHTR_Cob(idBanco, listasBCHTR.listaBancosEmpresaCtaCte);
    maskInputNumOperacionBCHTR_Cob(idBanco, listasBCHTR.listaBancosEmpresa);
}

function verificarGuardarEdicionBCHTR_Cob() {
    var tipoDoc = $("#txtIdTipoChTrBCHTR_Cob").val();
    var camposObligatorios = [];
    switch (tipoDoc) {
        case "1"://cheque
            camposObligatorios = [{
                    id: "#txtCodigoChequeBCHTR_Cob",
                    descripcion: "C\xD3DIGO_CHEQUE"
                }];
            break;
        case "2"://transferencia
            camposObligatorios = [{
                    id: "#txtNumOperacionBCHTR_Cob",
                    descripcion: "N\xDAMERO_OPERACI\xD3N"
                },
                {
                    id: "#txtIdBancoEmpresaCtaCteBCHTR_Cob",
                    descripcion: "CUENTA_CORRIENTE"
                }];
            break;
        default :
    }
    camposObligatorios = camposObligatorios.concat({
        id: "#txtIdBancoEdicionBCHTR_Cob",
        descripcion: "BANCO"
    }, {
        id: "#txtMontoBCHTR_Cob",
        descripcion: "MONTO"
    }, {
        id: "#txtFechaEmisionBCHTR_Cob",
        descripcion: "FECHA_EMISI\xD3N"

    });
    var mensaje = evaluarCamposVacios(camposObligatorios);
    if ($.trim(mensaje).length != 0) {
        setMensaje("#mensajeBCHTR_Cob", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
    } else if (Number($("#txtMontoBCHTR_Cob").val()) < Number($("#txtMontoUtilizadoBCHTR_Cob").val())) {
        $("#txtMontoBCHTR_Cob").focus();
        $("#txtMontoBCHTR_Cob").select();
        setMensaje("#mensajeBCHTR_Cob", "EL MONTO NO PUEDE SER MENOR QUE EL MONTO UTILIZADO", MSG.FRACASO);
    } else {
        $("#dialog-guardarEdicionBCHTR_Cob").dialog("open");
    }
}

function guardarEdicionBCHTR_Cob() {
    var data = {
        idCorrCheque: $("#txtHidCorrChequeBCHTR_Cob").val(),
        idBanco: $("#txtIdBancoEdicionBCHTR_Cob").val(),
        codigoCheque: $("#txtCodigoChequeBCHTR_Cob").val(),
        numOperacion: $("#txtNumOperacionBCHTR_Cob").val(),
        cuenta: $("#txtBancoEmpresaCtaCteBCHTR_Cob").val(),
        monto: $("#txtMontoBCHTR_Cob").val(),
        fechaEmision: $("#txtFechaEmisionBCHTR_Cob").val(),
        tipoDoc: $("#txtIdTipoChTrBCHTR_Cob").val()
    };
    var exito = false;
    ajaxGeneral("guardarEdicionChequeTransferencia.htm", data, function () {
        $("#btnGuardarBCHTR_Cob").blur();
        $("#mensajeBCHTR_Cob").html("<span class='lbinfo'>GUARDANDO...</span>");
        adcoui("#btnCancelarBCHTR_Cob", false);
        adcoui("#btnGuardarBCHTR_Cob", false);
        adcoui("#btnRecargarBCHTR_Cob", false);
        adcoui("#btnRegresarBCHTR_Cob", false);
        adco("#txtNumeroCodigoGeneradoBCHTR_Cob", false);
        adcoui("#btnBuscarBCHTR_Cob", false);
        hacerCamposEditablesBCHTR_Cob(false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, datat) {
            exito = true;
//            $("#btnEditarBCHTR_Cob").show();
            $("#mensajeBCHTR_Cob").html(msg);
        }, function (msg) {
            $("#mensajeBCHTR_Cob").html(msg);
        }, function (msg) {
            $("#mensajeBCHTR_Cob").html(msg);
        });
    }, function () {}, function () {
        hacerCamposEditablesBCHTR_Cob(!exito);
        adcoui("#btnEditarBCHTR_Cob", exito);
        adcoui("#btnAnularBCHTR_Cob", exito);
    }, false);
}

function verificarAnularChequeBCHTR_Cob() {
    if (Number($("#txtMontoUtilizadoBCHTR_Cob").val() > 0)) {
        setMensaje("#mensajeBCHTR_Cob", "NO SE PUEDE ANULAR DEBIDO A QUE TIENE MONTO UTILIZADO", MSG.FRACASO);
    } else {
        $("#dialog-anularBCHTR_Cob").dialog("open");
    }
}

function anularBCHTR_Cob() {
    var idCorrCheque = $("#txtHidCorrChequeBCHTR_Cob").val();
    var data = {
        idCorrCheque: idCorrCheque,
        tipoDoc: $("#txtIdTipoChTrBCHTR_Cob").val()
    };
    var exito = false;
    ajaxGeneral("anularChequeTransferencia.htm", data, function () {
        $("#btnAnularBCHTR_Cob").blur();
        $("#mensajeBCHTR_Cob").html("<span class='lbinfo'>ANULANDO " + (idCorrCheque == 1 ? "CHEQUE CH" + idCorrCheque : "TRANFERENCIA TR" + idCorrCheque) + "...</span>");
        adcoui("#btnAnularBCHTR_Cob", false);
        adcoui("#btnRecargarBCHTR_Cob", false);
        adcoui("#btnRegresarBCHTR_Cob", false);
        adco("#txtNumeroCodigoGeneradoBCHTR_Cob", false);
        adcoui("#btnBuscarBCHTR_Cob", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, datat) {
            exito = true;
//            $("#btnEditarBCHTR_Cob").show();
            $("#mensajeBCHTR_Cob").html(msg);
        }, function (msg) {
            $("#mensajeBCHTR_Cob").html(msg);
        }, function (msg) {
            $("#mensajeBCHTR_Cob").html(msg);
        });
    }, function () {}, function () {
        adcoui("#btnEditarBCHTR_Cob", !exito);
        adcoui("#btnAnularBCHTR_Cob", !exito);
        adco("#txtNumeroCodigoGeneradoBCHTR_Cob", true);
        adcoui("#btnBuscarBCHTR_Cob", true);
        adcoui("#btnRecargarBCHTR_Cob", true);
        adcoui("#btnRegresarBCHTR_Cob", true);
    }, false);
}