function inicializar_ger_mantenimientoConsumosExtras(listaMes, listaAnio, listaProvincias, listaMotivoConsumo) {
    crearComponentesMCE_Ger(listaMes, listaAnio, listaProvincias, listaMotivoConsumo);
    asignarEventosMCE_Ger();
    iniciarMCE_Ger();
}

function crearComponentesMCE_Ger(listaMes, listaAnio, listaProvincias, listaMotivoConsumo) {
    $("#btnBuscarMCE_Ger").button();
    estilizaBoton("#btnBuscarMCE_Ger", BTN.BUSCAR);
    $("#btnNuevoMCE_Ger").button();
    estilizaBoton("#btnNuevoMCE_Ger", BTN.NUEVO);
    $("#btnEditarMCE_Ger").button();
    estilizaBoton("#btnEditarMCE_Ger", BTN.EDITAR);
    $("#btnGuardarMCE_Ger").button();
    estilizaBoton("#btnGuardarMCE_Ger", BTN.GUARDAR);
    $("#btnCancelarMCE_Ger").button();
    estilizaBoton("#btnCancelarMCE_Ger", BTN.CANCELAR);

    cargaDataAutoComp(listaMes, "#txtMes_MCE_GER", "#hddPeriodo_MCE_GER", "#txtAnio_MCE_GER");
    cargaDataAutoComp(listaAnio, "#txtAnio_MCE_GER", "#hddPeriodo_MCE_GER", "#txtIdProvincia_MCE_GER");
    cargaDataAutoComp(listaProvincias, "#txtIdProvincia_MCE_GER", "#txtDescProvincia_MCE_GER", "#txtIdMotivo_MCE_GER");
    cargaDataAutoComp(listaMotivoConsumo, "#txtIdMotivo_MCE_GER", "#txtDescMotivo_MCE_GER", "#btnBuscarMCE_Ger", null, null, '4024');
    crearTablaConsumosExtrasMCE_Ger();
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarMCE_Ger", null, function () {
        guardarConsumosExtrasMCE_Ger();
    },
            null, "SE PROCEDER\xC1 A ENVIAR LOS DATOS PARA SU RESPECTIVO PROCESO. \xBF DESEA CONTINUAR \x3F");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaRecargarMCE_Ger", null, function () {
        cargaDinamicoComercial($("#txtHIdFlujoMCE_Ger").val(), "recargar", "#divMantConsumosExtrasMCE_Ger", {});
    },
            null, "SE CARGAR\xC1 NUEVAMENTE LA PESTA\xD1A, \xBF DESEA CONTINUAR \x3F");
}

function asignarEventosMCE_Ger() {
    $("#btnBuscarMCE_Ger").click(function () {
        if (!hayCamposVaciosBusqMCE_Ger()) {
            buscarConsumosExtrasMCE_Ger(false);
        }
    });
    $("#btnNuevoMCE_Ger").click(function () {
        $("#dialog-ConfirmaRecargarMCE_Ger").dialog("open");
    });
    $("#btnEditarMCE_Ger").click(function () {
        prepararComponentesEdicionMCE_Ger(false);
    });
    $("#btnGuardarMCE_Ger").click(function () {
        verificarDatosEnviarMCE_Ger();
    });
    $("#btnCancelarMCE_Ger").click(function () {
        adcoui("#btnEditarMCE_Ger", true);
        adcoui("#btnBuscarMCE_Ger", true);
        adcoui("#btnGuardarMCE_Ger", false);
        habilitarCamposParametrosBusquedaMCE_Ger(true);
        llenarTablaConsumosExtrasMCE_Ger(clonarObjeto(datosConsumosExtrasMCE_Ger));
        habilitarCajasTablaMCE_Ger(false);
        $("#btnCancelarMCE_Ger").hide();
        setMensaje("#mensajeMCE_Ger", "REVISE LOS CONSUMOS EXTRAS PARA EL PERIODO " + $("#txtMes_MCE_GER").val() + "-" + $("#txtAnio_MCE_GER").val(), MSG.INFO);
    });
    saltoSiguiente("#txtMes_MCE_GER", "#txtAnio_MCE_GER");
    saltoSiguiente("#txtAnio_MCE_GER", "#txtIdProvincia_MCE_GER");
    saltoSiguiente("#txtIdProvincia_MCE_GER", "#txtIdMotivo_MCE_GER");
    saltoSiguiente("#txtIdMotivo_MCE_GER", "#btnBuscarMCE_Ger");
}

function iniciarMCE_Ger() {
    prepararComponentesMCE_Ger();
}

function prepararComponentesMCE_Ger() {
    adcoui("#btnNuevoMCE_Ger", false);
    adcoui("#btnEditarMCE_Ger", false);
    adcoui("#btnGuardarMCE_Ger", false);
    $("#txtMes_MCE_GER").focus();
    $("#btnCancelarMCE_Ger").hide();
}

function crearTablaConsumosExtrasMCE_Ger() {
    $("#tbConsumosExtrasMCE_Ger").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 550,
        rowNum: 10,
        rowList: [10, 20],
        colNames: ['idProv', 'DescProv', 'Id Distrito', 'Distrito', 'Cantidad', '\xBFGuardado?'],
        colModel: [
            {name: 'idProvincia', index: 'idProvincia', hidden: true},
            {name: 'descProvincia', index: 'descProvincia', hidden: true},
            {name: 'idDistrito', index: 'idDistrito', width: 2, align: 'center', key: true},
            {name: 'descDistrito', index: 'descDistrito', width: 5, align: 'left'},
            {name: 'cantidad', index: 'cantidad', width: 3, align: 'right', editable: true, editoptions: {
                    size: 20,
                    maxlength: 10,
                    dataEvents: [
                        {
                            type: 'keydown',
                            fn: function (e) {
                                var p = permiteOnkeyDown(e, "num");
                                if (p && (e.keyCode ? e.keyCode : e.which) === 13) {
                                    return false;
                                }
                                return p;
                            }
                        }
                    ]
                }},
            {name: 'guardado', index: 'guardado', width: 3, align: 'center'}
        ],
        pager: "#pTbConsumosExtrasMCE_Ger",
        viewrecords: true,
        hidegrid: false,
        sortable: false,
        caption: "CONSUMOS EXTRAS"
    });
}

function hayCamposVaciosBusqMCE_Ger() {
    var componentes = [{
            id: "#txtMes_MCE_GER",
            descripcion: "MES"
        }, {
            id: "#txtAnio_MCE_GER",
            descripcion: "A\xD1O"
        }, {
            id: "#txtIdProvincia_MCE_GER",
            descripcion: "PROVINCIA"
        }, {
            id: "#txtIdMotivo_MCE_GER",
            descripcion: "MOTIVO_CONSUMO"
        }];
    var mensaje = evaluarCamposVacios(componentes);
    if (isNotVacio(mensaje)) {
        setMensaje("#mensajeMCE_Ger", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
        return true;
    }
    return false;
}
var datosConsumosExtrasMCE_Ger = null;
function buscarConsumosExtrasMCE_Ger(searchAfterSave) {
    datosConsumosExtrasMCE_Ger = null;
    var mes = $("#txtMes_MCE_GER").val();
    var anio = $("#txtAnio_MCE_GER").val();
    var idProvincia = $("#txtIdProvincia_MCE_GER").val();
    var idMotivoConsumo = $("#txtIdMotivo_MCE_GER").val();
    ajaxGeneral("buscarConsumosExtras.htm", {
        mes: mes,
        anio: anio,
        idProvincia: idProvincia,
        idMotivoConsumo: idMotivoConsumo
    },
            function () {
                setMensaje("#mensajeMCE_Ger", "BUSCANDO CONSUMOS EXTRAS PARA EL PERIODO " + mes + "-" + anio + ". ESPERE POR FAVOR ...", MSG.INFO);
                $("#tbConsumosExtrasMCE_Ger").clearGridData();
                adcoui("#btnBuscarMCE_Ger", false);
                adcoui("#btnNuevoMCE_Ger", false);
                adcoui("#btnEditarMCE_Ger", false);
                adcoui("#btnGuardarMCE_Ger", false);
            }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    setMensaje("#mensajeMCE_Ger", (searchAfterSave ? "GUARDADO CORRECTAMENTE" : mensaje), MSG.INFO2);
                    datosConsumosExtrasMCE_Ger = JSON.parse(data);
                    llenarTablaConsumosExtrasMCE_Ger(clonarObjeto(datosConsumosExtrasMCE_Ger));
                    adcoui("#btnEditarMCE_Ger", true);
                }, function (mensaje) {
            setMensaje("#mensajeMCE_Ger", mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensajeMCE_Ger", mensaje, MSG.EXCEPTION);
        });
    }, function () {
    }, function () {
        adcoui("#btnBuscarMCE_Ger", true);
        adcoui("#btnNuevoMCE_Ger", true);
        habilitarCamposParametrosBusquedaMCE_Ger(true);
        $("#txtMes_MCE_GER").focus();
    });
}

function habilitarCamposParametrosBusquedaMCE_Ger(valor) {
    adco("#txtMes_MCE_GER", valor);
    adco("#txtAnio_MCE_GER", valor);
    adco("#txtIdProvincia_MCE_GER", valor);
    adco("#txtIdMotivo_MCE_GER", valor);
}

function llenarTablaConsumosExtrasMCE_Ger(lista) {
    for (var i in lista) {
        lista[i].guardado = (lista[i].guardado == true ? "SI" : "NO");
    }
    $("#tbConsumosExtrasMCE_Ger").setDataJQrid(lista);
    $("#tbConsumosExtrasMCE_Ger").trigger('reloadGrid');
}

function prepararComponentesEdicionMCE_Ger(flagNuevo) {
    if (hayCamposVaciosBusqMCE_Ger()) {
        setMensaje("#mensajeMCE_Ger", flagNuevo ? "DEBE INDICAR EL PERIODO PARA INGRESAR LOS NUEVOS CONSUMOS"
                : "DEBE INDICAR EL PERIODO PARA EDITAR LOS CONSUMOS", MSG.FRACASO);
    } else {
        setMensaje("#mensajeMCE_Ger", flagNuevo ? "INGRESE LOS CONSUMOS PARA EL PERIODO " + $("#txtMes_MCE_GER").val() + "-" + $("#txtAnio_MCE_GER").val() + ", LUEGO PRESIONE EL BOT\xD3N GUARDAR"
                : "PROCEDA A ACTUALIZAR LOS CONSUMOS PARA EL PERIODO " + $("#txtMes_MCE_GER").val() + "-" + $("#txtAnio_MCE_GER").val() + ", LUEGO PRESIONE EL BOT\xD3N GUARDAR", MSG.INFO);
        habilitarCamposParametrosBusquedaMCE_Ger(false);
        adcoui("#btnBuscarMCE_Ger", false);
        adcoui("#btnGuardarMCE_Ger", true);
        adcoui("#btnEditarMCE_Ger", false);
        $("#btnCancelarMCE_Ger").show();
        habilitarCajasTablaMCE_Ger(true);
    }
}

function habilitarCajasTablaMCE_Ger(modo) {
    var lista = $("#tbConsumosExtrasMCE_Ger").getGridParam('data');
    for (var i in lista) {
        if (modo) {
            $("#tbConsumosExtrasMCE_Ger").editRow(lista[i].idDistrito, false);
        } else {
            $("#tbConsumosExtrasMCE_Ger").saveRow(lista[i].idDistrito, true, 'clientArray');
        }
    }
}

function verificarDatosEnviarMCE_Ger() {
    habilitarCajasTablaMCE_Ger(false);
    $("#dialog-ConfirmaGuardarMCE_Ger").dialog("open");
}

function guardarConsumosExtrasMCE_Ger() {
    var exito = false;
    var mes = $("#txtMes_MCE_GER").val();
    var anio = $("#txtAnio_MCE_GER").val();
    var idProvincia = $("#txtIdProvincia_MCE_GER").val();
    var idMotivoConsumo = $("#txtIdMotivo_MCE_GER").val();
    var lConsumosExtras = getConsumosExtrasMCE_Ger();
    ajaxGeneral("guardarConsumosExtras.htm", {
        mes: mes,
        anio: anio,
        idProvincia: idProvincia,
        idMotivoConsumo: idMotivoConsumo,
        lConsumosExtras: lConsumosExtras
    },
            function () {
                setMensaje("#mensajeMCE_Ger", "REGISTRANDO CONSUMOS EXTRAS... ESPERE POR FAVOR", MSG.INFO);
                adcoui("#btnGuardarMCE_Ger", false);
                adcoui("#btnNuevoMCE_Ger", false);
            }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    setMensaje("#mensajeMCE_Ger", mensaje, MSG.INFO2);
                    exito = true;
                }, function (mensaje) {
            setMensaje("#mensajeMCE_Ger", mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensajeMCE_Ger", mensaje, MSG.EXCEPTION);
        });
    }, function () {
    }, function () {
        adcoui("#btnGuardarMCE_Ger", !exito);
        adcoui("#btnNuevoMCE_Ger", true);
        if (exito) {
            buscarConsumosExtrasMCE_Ger(true);
            $("#btnCancelarMCE_Ger").hide();
        }
    });
}

function getConsumosExtrasMCE_Ger() {
    var lConsumos = $("#tbConsumosExtrasMCE_Ger").getGridParam('data');
    var lista = [];
    for (var i in lConsumos) {
        lista.push({
            idProvincia: lConsumos[i].idProvincia,
            descProvincia: lConsumos[i].descProvincia,
            idDistrito: lConsumos[i].idDistrito,
            descDistrito: lConsumos[i].descDistrito,
            cantidad: lConsumos[i].cantidad,
            guardado: (lConsumos[i].guardado == "SI" ? true : false)
        });
    }
    return JSON.stringify(lista);
}