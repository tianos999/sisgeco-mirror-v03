var ROW_TOTAL_DEPOSITO = '999';
var ROW_ID = 0;
function inicializar_rec_registrarVouchers() {
    crearComponentesRV_Rec();
    asignarEventosRV_Rec();
    iniciarRV_Rec();
}

function crearComponentesRV_Rec() {
    crearTablaVouchersRV_Rec();
    $("#btnNuevoVoucherRV_Rec").button();
    estilizaBoton("#btnNuevoVoucherRV_Rec", BTN.NUEVO);
    $("#btnGuardarRV_Rec").button();
    estilizaBoton("#btnGuardarRV_Rec", BTN.AGREGAR);
    $("#btnEliminarRV_Rec").button();
    estilizaBoton("#btnEliminarRV_Rec", BTN.ELIMINAR);
    $("#btnCerrarRV_Rec").button();
    estilizaBoton("#btnCerrarRV_Rec", BTN.CANCELAR);
    $("#btnRegresarRV_Rec").button();
    estilizaBoton("#btnRegresarRV_Rec", BTN.ATRAS_REGRESAR);
    $("#btnRegistrarRV_Rec").button();
    estilizaBoton("#btnRegistrarRV_Rec", BTN.GUARDAR);
    $("#btnImprimirRV_Rec").button();
    estilizaBoton("#btnImprimirRV_Rec", BTN.IMPRIMIR);
    $("#txtFechaDepositoRV_Rec").datepicker({
        firstDay: 1,
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txtFechaDepositoRV_Rec").mask("99/99/9999");
    $("#txtHoraDepositoRV_Rec").mask("Hn:Nn xy");
    cargaDataAutoComp(listasTORV_Rec.listaBancos, "#txtIdBancoRV_Rec", "#txtDescBancoRV_Rec", "#txtNumOperacionRV_Rec", function (idBanco) {
        cargarBancoCtaCtePorBancoRV_Rec(idBanco);
        maskInputNumOperacionRV_Rec(idBanco);
    }, 1, null, function () {
        getListaBancosEmpresa("#txtIdBancoRV_Rec", "#txtDescBancoRV_Rec", "#txtNumOperacionRV_Rec", function (idBanco) {
            cargarBancoCtaCtePorBancoRV_Rec(idBanco);
            maskInputNumOperacionRV_Rec(idBanco);
        });
    });
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarRV_Rec", null, function () {
        guardarVoucherRV_Rec();
    }, null, "\xBFEST\xC1 SEGURO DE AGREGAR LOS DATOS DEL VOUCHER A LA TABLA DE VOUCHERS DEL TICKET DE DEP\xD3SITO\x3F");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaRegistrarRV_Rec", null, function () {
        registrarVouchersRV_Rec();
    }, null, "\xBFEST\xC1 SEGURO DE REGISTRAR LOS VOUCHERS DE DEP\xD3SITOS\x3F");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaEliminarRV_Rec", null, function () {
        eliminarVoucherRV_Rec();
    }, null, "\xBFEST\xC1 SEGURO DE ELIMINAR EL VOUCHER DE DEP\xD3SITO SELECCIONADO\x3F");
}

function iniciarRV_Rec() {
    $("#divFormularioRegVoucherRV_Rec").show();
    $("#divRegistrarVouchersRV_Rec").css("display", "inherit");
    adcoui("#btnImprimirRV_Rec", false);
    adcoui("#btnNuevoVoucherRV_Rec", false);
    adcoui("#btnEliminarRV_Rec", false);
    mostrarCompChequeRV_Rec();
    agregarRowTotalRV_Rec();
    $("#txtIdBancoRV_Rec").focus();
}

function mostrarCompChequeRV_Rec() {
    var codCheque = $("#txtCodigoChequeRV_Rec").val();
    if (!isNotVacio(codCheque)) {
        $(".tdChequeRV_Rec").hide();
    }
}

function agregarRowTotalRV_Rec() {
    var toVoucher = {
        id: ROW_TOTAL_DEPOSITO,
        descBanco: 'TOTAL DEP\xD3SITO',
        montoDeposito: $("#txtMontoDepositoRV_Rec").val()
    };
    $("#tbListVouchersRV_Rec").addRowData(ROW_TOTAL_DEPOSITO, toVoucher);
}

function asignarEventosRV_Rec() {
    $("#btnRegresarRV_Rec").click(function () {
        regresarFormInicicialRV_Rec();
    });
    $("#btnCerrarRV_Rec").click(function () {
        cerrarFormRegVoucherRV_Rec();
    });
    $("#btnNuevoVoucherRV_Rec").click(function () {
        if (esPermitidoAgregarVoucherChequeRV_Rec()) {
            actualizarMontoTicketRV_Rec();
            abrirFormRegVoucherRV_Rec();
        } else {
            setMensaje("#mensajeRV_Rec", "POR TRATARSE DEL VOUCHER DE UN CHEQUE, ES PERMITIDO S\xD3LO UN DEP\xD3SITO", MSG.FRACASO);
        }
    });
    $("#btnGuardarRV_Rec").click(function () {
        if (!hayCamposVaciosVoucherRV_Rec()) {
            $("#dialog-ConfirmaGuardarRV_Rec").dialog('open');
        }
    });
    $("#btnRegistrarRV_Rec").click(function () {
        if (hayVouchersAgregadosRV_Rec()) {
            if (esMontoValidoTotalVouchersRV_Rec()) {
                $("#dialog-ConfirmaRegistrarRV_Rec").dialog('open');
            } else {
                setMensaje("#mensajeRV_Rec", "LA SUMATORIA DE LOS VOUCHERS NO DEBE SER MENOR AL TOTAL DEPOSITADO, VERIFIQUE POR FAVOR", MSG.FRACASO);
            }
        } else {
            setMensaje("#mensajeRV_Rec", "NO HA AGREGADO NING\xDAN VOUCHER PARA REGISTRAR. POR FAVOR DEBE AL MENOS AGREGAR UN VOUCHER PARA CONTINUAR", MSG.FRACASO);
            $("#txtIdBancoRV_Rec").focus();
        }
    });
    $("#btnImprimirRV_Rec").click(function () {
        imprimirComprobantesVoucheresRV_Rec();
    });
    $("#btnEliminarRV_Rec").click(function () {
        var idRow = $("#txtHIdTablaVoucherRV_Rec").val();
        if (isNotVacio(idRow)) {
            $("#dialog-ConfirmaEliminarRV_Rec").dialog('open');
        } else {
            setMensaje("#mensajeRV_Rec", "PARA ELIMINAR UN VOUCHER AGREGADO DEBE SELECCIONAR UN REGISTRO DE LA TABLA", MSG.FRACASO);
        }
    });
    saltoSiguiente("#txtNumOperacionRV_Rec", "#txtIdBancoCtaCteRV_Rec");
    saltoSiguiente("#txtFechaDepositoRV_Rec", "#txtHoraDepositoRV_Rec");
    saltoSiguiente("#txtHoraDepositoRV_Rec", "#txtMontoDepositoRV_Rec");
    saltoSiguiente("#txtMontoDepositoRV_Rec", "#btnGuardarRV_Rec", "num", "2");
}

function crearTablaVouchersRV_Rec() {
    $("#tbListVouchersRV_Rec").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 680,
        rowNum: 100,
        colNames: ['Id', 'N\xB0 Operac.', 'IdCheque', 'IdBanco', 'Banco', 'IdCuenta', 'Cuenta', 'Fec. Dep\xF3sito', 'Hora', 'Monto Voucher'],
        colModel: [
            {name: 'id', index: 'id', hidden: true, key: true},
            {name: 'numOperacion', index: 'numOperacion', width: 2, align: 'center', classes: 'btnTr'},
            {name: 'idCorrCheque', index: 'idCorrCheque', hidden: true},
            {name: 'idCorrBanco', index: 'idCorrBanco', hidden: true},
            {name: 'descBanco', index: 'descBanco', width: 4, align: 'left'},
            {name: 'idCtaCte', index: 'idCtaCte', hidden: true},
            {name: 'numCtaCte', index: 'numCtaCte', width: 3, align: 'center'},
            {name: 'fechaDeposito', index: 'fechaDeposito', width: 2, align: 'center'},
            {name: 'horaDeposito', index: 'horaDeposito', width: 2, align: 'center'},
            {name: 'montoDeposito', index: 'montoDeposito', width: 2, align: 'right'}
        ],
        onCellSelect: function (rowid, iCol, cellcontent, e) {
            cargarFormularioRegVoucherRV_Rec(rowid, iCol, cellcontent);
        },
        afterInsertRow: function (rowid, rowdata, rowelem) {
            if (rowid === ROW_TOTAL_DEPOSITO) {
                var color = 'rgb(119,187,255)';
                $("#tbListVouchersRV_Rec").setCell(rowid, 'numOperacion', rowdata.numOperacion, {'background': color, 'font-weight': 'bold', 'font-size': '12px'});
                $("#tbListVouchersRV_Rec").setCell(rowid, 'descBanco', rowdata.descBanco, {'background': color, 'font-weight': 'bold', 'font-size': '12px'});
                $("#tbListVouchersRV_Rec").setCell(rowid, 'numCtaCte', rowdata.numCtaCte, {'background': color, 'font-weight': 'bold', 'font-size': '12px'});
                $("#tbListVouchersRV_Rec").setCell(rowid, 'fechaDeposito', rowdata.fechaDeposito, {'background': color, 'font-weight': 'bold', 'font-size': '12px'});
                $("#tbListVouchersRV_Rec").setCell(rowid, 'horaDeposito', rowdata.horaDeposito, {'background': color, 'font-weight': 'bold', 'font-size': '12px'});
                $("#tbListVouchersRV_Rec").setCell(rowid, 'montoDeposito', rowdata.montoDeposito, {'background': color, 'font-weight': 'bold', 'font-size': '12px'});
            }
        },
        viewrecords: true,
        hidegrid: false,
        caption: "LISTA DE VOUCHERS"
    });
}

function cargarFormularioRegVoucherRV_Rec(iRow, iCol, cellcontent) {
    if (iCol === 1) {
        var toVoucher = $("#tbListVouchersRV_Rec").getRowData(iRow);
        $("#txtNumOperacionRV_Rec").val(toVoucher.numOperacion);
        $("#txtFechaDepositoRV_Rec").val(toVoucher.fechaDeposito);
        $("#txtHoraDepositoRV_Rec").val(toVoucher.horaDeposito);
        if (toVoucher.idCorrCheque !== '' && toVoucher.idCorrCheque.toString() !== '0') {
            $("#txtIdCorrChequeRV_Rec").val(toVoucher.idCorrCheque);
            $(".tdChequeRV_Rec").show();
        } else {
            $(".tdChequeRV_Rec").hide();
        }
        asignarValorAC("#txtIdBancoCtaCteRV_Rec", "#txtDescBancoCtaCteRV_Rec", "");
        asignarValorAC("#txtIdBancoRV_Rec", "#txtDescBancoRV_Rec", toVoucher.idCorrBanco, function () {
            if (toVoucher.idCorrBanco !== null && toVoucher.idCorrBanco !== undefined && toVoucher.idCorrBanco !== '') {
                cargarBancoCtaCtePorBancoRV_Rec(toVoucher.idCorrBanco);
            }
            asignarValorAC("#txtIdBancoCtaCteRV_Rec", "#txtDescBancoCtaCteRV_Rec", toVoucher.idCtaCte);
        });
        $("#txtMontoDepositoRV_Rec").val(toVoucher.montoDeposito);
        $("#txtHIdTablaVoucherRV_Rec").val(iRow);
        abrirFormRegVoucherRV_Rec();
    }
}

function cargarBancoCtaCtePorBancoRV_Rec(idBanco) {
    asignarValorAC("#txtIdBancoCtaCteRV_Rec", "#txtDescBancoCtaCteRV_Rec", "");
    cargaDataAutoComp(convierteListaBancoCtaCteATORV_Rec(
            $.grep(listasTORV_Rec.listaBancosCtaCte, function (banco) {
                return banco.idBancoEmpresa.toString() === idBanco.toString();
            })
            ), "#txtIdBancoCtaCteRV_Rec", "#txtDescBancoCtaCteRV_Rec", "#txtFechaDepositoRV_Rec");
}

function convierteListaBancoCtaCteATORV_Rec(listaBancoCtaCte) {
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

function guardarVoucherRV_Rec() {
    var idRow = $("#txtHIdTablaVoucherRV_Rec").val();
    setMensaje("#mensajeRV_Rec", "AGREGANDO EL VOUCHER A LA TABLA", MSG.INFO);
    var toVoucher = {
        id: ROW_ID,
        idCorrCheque: $("#txtIdCorrChequeRV_Rec").val(),
        numOperacion: $("#txtNumOperacionRV_Rec").val(),
        fechaDeposito: $("#txtFechaDepositoRV_Rec").val(),
        horaDeposito: $("#txtHoraDepositoRV_Rec").val(),
        idCorrBanco: $("#txtIdBancoRV_Rec").val(),
        descBanco: $("#txtDescBancoRV_Rec").val(),
        idCtaCte: $("#txtIdBancoCtaCteRV_Rec").val(),
        numCtaCte: $("#txtDescBancoCtaCteRV_Rec").val(),
        montoDeposito: $("#txtMontoDepositoRV_Rec").val()
    };
    if (isNotVacio(idRow)) {
        $("#tbListVouchersRV_Rec").setRowData(idRow, toVoucher);
    } else {
        $("#tbListVouchersRV_Rec").addRowData(ROW_ID, toVoucher, 'first');
        ROW_ID++;
    }
    setMensaje("#mensajeRV_Rec", "SE AGREG\xD3 EL VOUCHER SATISFACTORIAMENTE. EN CASO EL DEP\xD3SITO TIENE M\xC1S VOUCHERS PROCEDA A AGREGARLOS", MSG.INFO2);
    cerrarFormRegVoucherRV_Rec();
}

function hayCamposVaciosVoucherRV_Rec() {
    var componentes = [{
            id: "#txtIdCorrTicketRV_Rec",
            descripcion: "TICKET_DEP\xD3SITO"
        }, {
            id: "#txtIdBancoRV_Rec",
            descripcion: "BANCO"
        }, {
            id: "#txtNumOperacionRV_Rec",
            descripcion: "N\xB0_OPERACI\xD3N"
        }, {
            id: "#txtIdBancoCtaCteRV_Rec",
            descripcion: "CUENTA_CORRIENTE"
        }, {
            id: "#txtFechaDepositoRV_Rec",
            descripcion: "FECHA_DEP\xD3SITO"
        }, {
            id: "#txtHoraDepositoRV_Rec",
            descripcion: "HORA_DEP\xD3SITO"
        }, {
            id: "#txtMontoDepositoRV_Rec",
            descripcion: "MONTO_DEP\xD3SITO"
        }];
    if ($(".tdChequeRV_Rec").is(":visible")) {
        componentes.push({
            id: "#txtIdCorrChequeRV_Rec",
            descripcion: "CHEQUE"
        });
    }
    var mensaje = evaluarCamposVacios(componentes);
    if (isNotVacio(mensaje)) {
        setMensaje("#mensajeRV_Rec", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
        return true;
    }
    return false;
}

function registrarVouchersRV_Rec() {
    var exito = false;
    var idCorrTicket = $("#txtIdCorrTicketRV_Rec").val();
    var codigoCheque = $("#txtCodigoChequeRV_Rec").val();
    var lVouchers = getVouchersRegistrarRV_Rec();
    ajaxGeneral("registrarVouchersDeposito.htm", {
        idCorrTicket: idCorrTicket,
        codigoCheque: codigoCheque,
        lVouchers: lVouchers
    }, function () {
        setMensaje("#mensajeRV_Rec", "REGISTRANDO VOUCHERS DE DEP\xD3SITOS...", MSG.INFO);
        adcoui("#btnNuevoVoucherRV_Rec", false);
        adcoui("#btnRegistrarRV_Rec", false);
        adcoui("#btnImprimirRV_Rec", false);
        adcoui("#btnRegresarRV_Rec", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    setMensaje("#mensajeRV_Rec", mensaje, MSG.INFO2);
                    exito = true;
                }, function (mensaje) {
            setMensaje("#mensajeRV_Rec", mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensajeRV_Rec", mensaje, MSG.EXCEPTION);
        });
    }, function () {
    }, function () {
        adcoui("#btnNuevoVoucherRV_Rec", !exito);
        adcoui("#btnRegistrarRV_Rec", !exito);
        adcoui("#btnImprimirRV_Rec", exito);
        adcoui("#btnRegresarRV_Rec", true);
    });
}

function getVouchersRegistrarRV_Rec() {
    var lista = $("#tbListVouchersRV_Rec").getGridParam('data');
    var lVouchers = [];
    var toVoucher;
    for (var i in lista) {
        toVoucher = lista[i];
        if (toVoucher.id !== ROW_TOTAL_DEPOSITO) {
            lVouchers.push({
                idCorrCheque: toVoucher.idCorrCheque,
                numOperacion: replaceAll(toVoucher.numOperacion, '.', ''),
                fechaDeposito: toVoucher.fechaDeposito,
                horaDeposito: toVoucher.horaDeposito,
                idCorrBanco: toVoucher.idCorrBanco,
                numCtaCte: toVoucher.numCtaCte,
                montoDeposito: toVoucher.montoDeposito
            });
        }
    }
    return JSON.stringify(lVouchers);
}

function limpiarCamposRV_Rec() {
    asignarValorAC("#txtIdBancoRV_Rec", "#txtDescBancoRV_Rec", '');
    asignarValorAC("#txtIdBancoCtaCteRV_Rec", "#txtDescBancoCtaCteRV_Rec", '');
    $("#txtNumOperacionRV_Rec").val('');
    $("#txtFechaDepositoRV_Rec").val('');
    $("#txtHoraDepositoRV_Rec").val('');
}

function imprimirComprobantesVoucheresRV_Rec() {
    var idCorrTicket = $.trim($("#txtIdCorrTicketRV_Rec").val());
    var idCorrCheque = $.trim($("#txtIdCorrChequeRV_Rec").val());
    if (isNotVacio(idCorrTicket)) {
        $.download('generarComprobantesVouchers.htm', 'filename=reporte&format=pdf&idCorrTicket=' + idCorrTicket + '&idCorrCheque=' + idCorrCheque, "btnImprimirRV_Rec", "mensajeRV_Rec",
                "GENERANDO COMPROBANTES DE VOUCHERS. ESPERE POR FAVOR ...", "COMPROBANTES DE VOUCHERS GENERADOS CORRECTAMENTE", "OCURRI\xD3 UN ERROR AL GENERAR COMPROBANTES DE VOUCHERS");
    } else {
        setMensaje("#mensajeRV_Rec", "NO SE PUEDE IMPRIMIR COMPROBANTES DE VOUCHER, NING\xDAN VOUCHER HA SIDO REGISTRADO", MSG.FRACASO);
    }
}

function maskInputNumOperacionRV_Rec(idBanco) {
    var mask = '';
    var lista = listasTORV_Rec.listaBancos;
    for (var i in lista) {
        if (lista[i].id.toString() === idBanco.toString()) {
            mask = lista[i].mask;
            break;
        }
    }
    $("#txtNumOperacionRV_Rec").unmask();
    if (isNotVacio(mask)) {
        $("#txtNumOperacionRV_Rec").mask(mask);
    }
    $("#txtNumOperacionRV_Rec").val('');
    $("#txtNumOperacionRV_Rec").attr('placeholder', mask);
}

function regresarFormInicicialRV_Rec() {
    cargaDinamicoComercial($("#idFlujoRV_Rec").val(), "regresar", $("#divRegVouchersIniRVI_Rec"), {
        fecRecaudacion: $("#txtHFecRecaudacionRV_Rec").val()
    });
}

function cerrarFormRegVoucherRV_Rec() {
    $("#divFormularioRegVoucherRV_Rec").hide("slow");
    $("#txtHIdTablaVoucherRV_Rec").val("");
    adcoui("#btnNuevoVoucherRV_Rec", true);
    limpiarCamposRV_Rec();
    setMensaje("#mensajeRV_Rec", "PARA CARGAR EL FORMULARIO DE REGISTRO DE VOUCHERS, DAR CLICK EN NUEVO VOUCHER", MSG.INFO);
}

function abrirFormRegVoucherRV_Rec() {
    var esNuevo = !isNotVacio($.trim($("#txtHIdTablaVoucherRV_Rec").val()));
    $("#divFormularioRegVoucherRV_Rec").show("slow");
    adcoui("#btnNuevoVoucherRV_Rec", false);
    setMensaje("#mensajeRV_Rec", "INGRESE LOS DATOS DEL VOUCHER Y LUEGO AGREGUE EN LA LISTA DE VOUCHERS", MSG.INFO);
    $("#txtIdBancoRV_Rec").focus();
    adcoui("#btnEliminarRV_Rec", !esNuevo);
    if (esNuevo) {
        $("#btnGuardarRV_Rec").button("option", "label", "AGREGAR");
        estilizaBoton("#btnGuardarRV_Rec", BTN.AGREGAR);
    } else {
        $("#btnGuardarRV_Rec").button("option", "label", "ACTUALIZAR");
        estilizaBoton("#btnGuardarRV_Rec", BTN.ACTUALIZAR_RECARGAR);
    }
}

function actualizarMontoTicketRV_Rec() {
    var montoTicket = Number($("#tbListVouchersRV_Rec").getRowData(ROW_TOTAL_DEPOSITO).montoDeposito);
    var lista = $("#tbListVouchersRV_Rec").getGridParam('data');
    var totVouchers = 0;
    var voucher;
    for (var i in lista) {
        voucher = lista[i];
        if (voucher.id !== ROW_TOTAL_DEPOSITO) {
            totVouchers += Number(voucher.montoDeposito);
        }
    }
    $("#txtMontoDepositoRV_Rec").val((montoTicket - totVouchers).toFixed(2));
}

function hayVouchersAgregadosRV_Rec() {
    var lista = $("#tbListVouchersRV_Rec").getGridParam('data');
    var voucher;
    for (var i in lista) {
        voucher = lista[i];
        if (voucher.id !== ROW_TOTAL_DEPOSITO) {
            return true;
        }
    }
    return false;
}

function esMontoValidoTotalVouchersRV_Rec() {
    var montoTicket = Number($("#tbListVouchersRV_Rec").getRowData(ROW_TOTAL_DEPOSITO).montoDeposito);
    var lista = $("#tbListVouchersRV_Rec").getGridParam('data');
    var totVouchers = 0;
    var voucher;
    for (var i in lista) {
        voucher = lista[i];
        if (voucher.id !== ROW_TOTAL_DEPOSITO) {
            totVouchers += Number(voucher.montoDeposito);
        }
    }
    return totVouchers.toFixed(2) >= montoTicket.toFixed(2);
}

function esPermitidoAgregarVoucherChequeRV_Rec() {
    var codCheque = $("#txtCodigoChequeRV_Rec").val();
    var lista, voucher, cantVouchers = 0;
    if (isNotVacio(codCheque)) {
        lista = $("#tbListVouchersRV_Rec").getGridParam('data');
        for (var i in lista) {
            voucher = lista[i];
            if (voucher.id !== ROW_TOTAL_DEPOSITO) {
                cantVouchers++;
            }
        }
        return cantVouchers === 0;
    }
    return true;
}

function eliminarVoucherRV_Rec() {
    var idRow = $("#txtHIdTablaVoucherRV_Rec").val();
    if (isNotVacio(idRow)) {
        setMensaje("#mensajeRV_Rec", "ELIMINANDO VOUCHER SELECCIONADO, ESPERE POR FAVOR...", MSG.INFO);
        $("#tbListVouchersRV_Rec").delRowData(idRow);
        setMensaje("#mensajeRV_Rec", "VOUCHER ELIMINADO SATISFACTORIAMENTE DE LA TABLA DE VOUCHERS BANCARIOS", MSG.INFO);
        cerrarFormRegVoucherRV_Rec();
    } else {
        setMensaje("#mensajeRV_Rec", "PARA ELIMINAR UN VOUCHER AGREGADO DEBE SELECCIONAR UN REGISTRO DE LA TABLA", MSG.FRACASO);
    }
}