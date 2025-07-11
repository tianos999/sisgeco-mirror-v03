var arreglo_CCC_Cat = new Array();
var rowCCC_cat;
var distritoUsuarioSistema;
function inicializar_cat_cambiarCodigoCatastral(listaProvinciasPredio, usuarioProvincia, usuarioDistrito, fechaActual) {
    $("#btnCambiarCodigoCCC_Cat").button();
    estilizaBoton("#btnCambiarCodigoCCC_Cat", BTN.EDITAR);
    $("#btnCancelarCCC_Cat").button();
    estilizaBoton("#btnCancelarCCC_Cat", BTN.CANCELAR);
    $("#btnBuscarCCC_Cat").button();
    estilizaBoton("#btnBuscarCCC_Cat", BTN.BUSCAR);
    $("#btnReiniciarCCC_Cat").button();
    estilizaBoton("#btnReiniciarCCC_Cat", BTN.ACTUALIZAR_RECARGAR);
    $("#btnRepCCC_Cat").button();
    $("#btnImprimirReporte_CCC").button();
    estilizaBoton("#btnImprimirDocumento_CCC", BTN.IMPRIMIR);
    $("#btnImprimirDocumento_CCC").button();
    estilizaBoton("#btnImprimirReporte_CCC", BTN.IMPRIMIR);
    $("#btnNuevoCambiarCodigoCCC_Cat").button();
    estilizaBoton("#btnNuevoCambiarCodigoCCC_Cat", BTN.NUEVO);
    $("#btnResetDirRP_Cat").hide();
    $("#txtProvinciaCCC_Cat2").hide();
    $("#txtDistritoCCC_Cat2").hide();
    $("#txtSectorCCC_Cat2").hide();
    $("#txtManzanaCCC_Cat2").hide();
    $("#btnImprimirReporte_CCC").button("option", "disabled", true);
    $("#btnNuevoCambiarCodigoCCC_Cat").hide();
    $("#btnCambiarCodigoCCC_Cat").button("option", "disabled", true);
    $("#txtFechaCambioCCC_Cat").val(fechaActual);
    distritoUsuarioSistema = usuarioDistrito;
    carga_Prov_Dist_Sec_Manz_Busca(listaProvinciasPredio, usuarioProvincia, usuarioDistrito);

    saltoSiguiente("txtProvinciaCCC_Cat", "txtDistritoCCC_Cat", "");
    saltoSiguiente("txtDistritoCCC_Cat", "txtSectorCCC_Cat", "");
    saltoSiguiente("txtSectorCCC_Cat", "txtManzanaCCC_Cat", "");
    saltoSiguiente("txtManzanaCCC_Cat", "txtLoteCCC_Cat", "");
    saltoSiguiente("txtLoteCCC_Cat", "txtSubLoteCCC_Cat", "");
    saltoSiguiente("txtSubLoteCCC_Cat", "btnBuscarCCC_Cat", "");
    saltoSiguiente("#txtNroDocCambioCCC_Cat", "#txtMotivoCambioCCC_Cat");
    saltoSiguiente("#txtSubLoteNueCCC_Cat", "#txtNroDocCambioCCC_Cat");
    saltoSiguiente("#txtMotivoCambioCCC_Cat", "#btnCambiarCodigoCCC_Cat");
    saltoSiguiente("#txtLoteNueCCC_Cat", "#txtSubLoteNueCCC_Cat");
    crearDialogMensajeConfirmacion("#dialog-confirmaCancelarCC", null, function () {
        cerrarPestania();
    }, null, "&#191; SEGURO QUE DESEA SALIR DE LA VISTA DE CAMBIO DE C&Oacute;DIGO CATASTRAL ?");
    crearDialogMensajeConfirmacion("#dialog-confirmaNuevoCC", null, function () {
        cargaDinamicoComercial($("#idFlujoCCC_Cat").val(), "nuevoCodigoCatastral", "#divCambiarCodCatrastralCCC_Cat");
    }, null, "&#191; DESEA RECARGAR PARA REALIZAR NUEVA BUSQUEDA ?");
    crearDialog({
        div: "#dialog-alertaCambioCC",
        escape: true,
        autoOpen: false,
        alto: 185,
        ancho: 250,
        titulo: "ALERTA DE CAMBIO C\xD3DIGO CATASTRAL",
        funcionOpen: null,
        mostrarBotonClose: true,
        botones: [
            {
                text: "Aceptar",
                click: function () {
                    $(this).dialog("close");
                }
            }]
    });
    cargarTablaSuministros({});
    $("#radIndividualCCC_Cat").attr("disabled", true);
    $("#radMasivaCCC_Cat").attr("disabled", true);
    adco("#txtIdProvinciaNueCCC_Cat", false);
    adco("#txtIdDistritoNueCCC_Cat", false);

    $("#dialog-ActualizarCC").dialog({
        autoOpen: false,
        height: 140,
        width: 300,
        modal: true,
        resizable: false,
        buttons: {
            Actualizar: function () {
                actualizarCodCatrastal();
                $(this).dialog("close");
                return false;
            },
            Cancelar: function () {
                $(this).dialog("close");
            }
        }
    });
    $("#dialog-ListadoErroresCC").dialog({
        autoOpen: false,
        height: 400,
        width: 550,
        modal: true,
        resizable: false,
        buttons: {
            Cerrar: function () {
                $(this).dialog("close");
            }
        }
    });
    $("#txtManzanaCCC_Cat").keypress(function (event) {
        if (event.which === 13) {
            $("#txtLoteCCC_Cat").focus();
            return false;
        }
    });
    $("#txtSectorCCC_Cat").keypress(function (event) {
        if (event.which === 13) {
            $("#txtManzanaCCC_Cat").focus();
            return false;
        }
    });

    $("#txtLoteCCC_Cat").keypress(function (event) {
        if (event.which === 13) {
            $("#txtSubLoteCCC_Cat").focus();
            return false;
        }
    });
    $("#txtSubLoteCCC_Cat").keypress(function (event) {
        if (event.which === 13) {
            $("#btnBuscarCCC_Cat").focus();
            return false;
        }
    });

    $("#btnBuscarCCC_Cat").click(function () {
        $("#msjCambiarCodigoCatastral").text("");
        $("#mensaje_encontrados").text("");
        var compCodCat_CCC = [
            {
                id: "#txtProvinciaCCC_Cat",
                descripcion: "PROVINCIA"
            }, {
                id: "#txtDistritoCCC_Cat",
                descripcion: "DISTRITO"
            }, {
                id: "#txtSectorCCC_Cat",
                descripcion: "SECTOR"
            }
        ];
        var mensaje = evaluarCamposVacios(compCodCat_CCC);
        if ($.trim(mensaje).length !== 0) {
            $("#msjCambiarCodigoCatastral").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            var idProvB = $("#txtProvinciaCCC_Cat").val();
            var idDistB = $("#txtDistritoCCC_Cat").val();
            if ($.trim($("#txtManzanaCCC_Cat").val()).length < 1)
                $("#txtManzanaCCC_Cat").val('0');
            if ($.trim($("#txtLoteCCC_Cat").val()).length < 1)
                $("#txtLoteCCC_Cat").val('0');
            if ($.trim($("#txtSubLoteCCC_Cat").val()).length < 1)
                $("#txtSubLoteCCC_Cat").val('0');
            arreglo_CCC_Cat.splice(0, arreglo_CCC_Cat.length + 1);
            buscarSuministro_CodCast(arreglo_CCC_Cat);
            carga_Prov_Dist_Sec_Manz_Nuevo(listaProvinciasPredio, idProvB, idDistB);
            bloquearCasillaMasivoCC_Cat();
        }
    });
    $("#btnReiniciarCCC_Cat").click(function () {
        cargaDinamicoComercial($("#idFlujoCCC_Cat").val(), "nuevoCodigoCatastral", "#divCambiarCodCatrastralCCC_Cat");
    });

    $("#btnCambiarCodigoCCC_Cat").click(function () {
        var op = -1;
        if ($("#radIndividualCCC_Cat").is(":checked"))
            op = 1;
        if ($("#radMasivaCCC_Cat").is(":checked"))
            op = 2;

        if (op !== -1) {
            var compCodCat_CCC = [
                {
                    id: "#txtIdProvinciaNueCCC_Cat",
                    descripcion: "PROVINCIA"
                },
                {
                    id: "#txtIdDistritoNueCCC_Cat",
                    descripcion: "DISTRITO"
                },
                {
                    id: "#txtIdSectorNueCCC_Cat",
                    descripcion: "SECTOR"
                },
                {
                    id: "#txtIdManzanaNueCCC_Cat",
                    descripcion: "MANZANA"
                },
                {
                    id: "#txtLoteNueCCC_Cat",
                    descripcion: "LOTE"
                },
                {
                    id: "#txtSubLoteNueCCC_Cat",
                    descripcion: "SUBLOTE"
                },
                {
                    id: "#txtFechaCambioCCC_Cat",
                    descripcion: "FECHA_CAMBIO"
                },
                {
                    id: "#txtNroDocCambioCCC_Cat",
                    descripcion: "NRO_DOCUMENTO_CAMBIO"
                },
                {
                    id: "#txtMotivoCambioCCC_Cat",
                    descripcion: "MOTIVO_CAMBIO"
                }
            ];
            var mensaje = evaluarCamposVacios(compCodCat_CCC);
            if ($.trim(mensaje).length !== 0) {
                $("#msjCambiarCodigoCatastral").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
            }
            else {
                $("#txtNroDocCambioHidenCCC_Cat").val($("#txtNroDocCambioCCC_Cat").val());
                switch (op)
                {
                    case 1:
                        actualizarCodCat_Invidual();
                        break;
                    case 2:
                        actualizarCodCat_Masivo();
                        break;
                }
            }
        }
        else {
            setMensaje("#msjCambiarCodigoCatastral", "Seleccione modo individual o masivo", MSG.FRACASO);
            $("#radIndividualCCC_Cat").focus();
        }
    });
    $("#btnNuevoCambiarCodigoCCC_Cat").click(function () {
        $("#dialog-confirmaNuevoCC").dialog("open");
    });
    $("input:radio[name=radiotipoCCC_Cat]").change(function () {
        habilitarCajas_Indivual_Masivo_CCC_Cat($(this).val());
    });

    $("#btnCancelarCCC_Cat").click(function () {
        $("#dialog-confirmaCancelarCC").dialog("open");
    });
    $("#btnImprimirReporte_CCC").click(function () {
        generarReporteCatastroCambioCodCat();
    });

    $("#btnImprimirDocumento_CCC").click(function () {
        var compCodCat_CCC1 = [
            {
                id: "#txtNroDocCambioCCC_Cat",
                descripcion: "NRO_DOCUMENTO"
            }
        ];
        var mensaje = evaluarCamposVacios(compCodCat_CCC1);
        if ($.trim(mensaje).length !== 0) {
            $("#msjCambiarCodigoCatastral").html("<label class='lbFracaso'>INGRESE EL N&Uacute;MERO DE DOCUMENTO; PARA IMPRIMIR EL REPORTE</label>");
            gotoHead();
        } else {
            $.download('GenerarReporteCambioCodCatastral.htm', 'filename=reporte&format=pdf&numDocCambio=' + $("#txtNroDocCambioCCC_Cat").val(), "btnImprimirReporte_CCC", "msjCambiarCodigoCatastral");
            gotoHead();
        }
    });
}
function habilitarCajas_Indivual_Masivo_CCC_Cat(type) {
    if (type === 'INDIVIDUAL') {
        setMensaje("#msjCambiarCodigoCatastral", "Seleccione el Suministro A Modificar", MSG.INFO);
        $('#listSuministrosCCC_Cat').jqGrid('resetSelection');
        $("#txtIdSectorNueCCC_Cat").attr('disabled', false);
        $("#txtIdManzanaNueCCC_Cat").attr('disabled', false);
        $("#txtLoteNueCCC_Cat").attr('disabled', false);
        $("#txtSubLoteNueCCC_Cat").attr('disabled', false);
        $("#txtIdSectorNueCCC_Cat").val('');
        $("#txtIdManzanaNueCCC_Cat").val('');
        $("#txtLoteNueCCC_Cat").val('');
        $("#txtSubLoteNueCCC_Cat").val('');
        $("#txtDescSectorNueCCC_Cat").val('');
        $("#txtDescManzanaNueCCC_Cat").val('');
    }
    else {
        controlarCajasCCC();
        $("#msjCambiarCodigoCatastral").html("<span class='lbinfo'>Todos los Suministros encontrados en la Busqueda Seran Modificados</span>");
        if (type === 'MASIVA') {
            $('#cb_listSuministrosCCC_Cat').click();
            $('#cb_listSuministrosCCC_Cat').click();
            $('#cb_listSuministrosCCC_Cat').attr('checked', true);
        }
        llenarDatosNuevosMasivaCCC_Cat();
//            $('input:radio[name=chk_seleccion_CCC_Cat]').each(function(){
//                $(this).prop('checked', false);
//            });
    }
}
function generarReporteCatastroCambioCodCat() {
    if ($("#txtNroDocCambioCCC_Cat").val().length > 0) {
        $("#msjCambiarCodigoCatastral").text("");
        $.download('GenerarReporteCambioCodCatastral.htm', 'filename=reporte&format=pdf&numDocCambio=' + $("#txtNroDocCambioCCC_Cat").val(), "btnImprimirReporte_CCC", "msjCambiarCodigoCatastral");

    } else {
        $("#msjCambiarCodigoCatastral").html("<span class='lbFracaso'>CAMPOS FALTANTES: N&Uacute;MERO DOCUMENTO</span>");
    }

}
function controlarCajasCCC() {
    $("#txtIdSectorNueCCC_Cat").attr('disabled', false);
    $("#txtIdManzanaNueCCC_Cat").attr('disabled', false);
    $("#txtLoteNueCCC_Cat").attr('disabled', false);
    $("#txtSubLoteNueCCC_Cat").attr('disabled', false);
    $("#txtIdSectorNueCCC_Cat").val('');
    $("#txtIdManzanaNueCCC_Cat").val('');
    $("#txtLoteNueCCC_Cat").val('');
    $("#txtSubLoteNueCCC_Cat").val('');
    $("#txtDescSectorNueCCC_Cat").val('');
    $("#txtDescManzanaNueCCC_Cat").val('');
    $("#txtNroDocCambioCCC_Cat").val('');
    $("#txtMotivoCambioCCC_Cat").val('');
    if ($("#txtManzanaCCC_Cat").val() === '0') {
        $("#txtIdManzanaNueCCC_Cat").val('0');
        $("#txtDescManzanaNueCCC_Cat").val('TODAS LAS MANZANAS');
        $("#txtLoteNueCCC_Cat").val('0');
        $("#txtSubLoteNueCCC_Cat").val('0');
        $("#txtIdManzanaNueCCC_Cat").attr('disabled', true);
        $("#txtLoteNueCCC_Cat").attr('disabled', true);
        $("#txtSubLoteNueCCC_Cat").attr('disabled', true);
    } else if ($("#txtLoteCCC_Cat").val() === '0') {
        $("#txtLoteNueCCC_Cat").val('0');
        $("#txtSubLoteNueCCC_Cat").val('0');
        $("#txtLoteNueCCC_Cat").attr('disabled', true);
        $("#txtSubLoteNueCCC_Cat").attr('disabled', true);
    } else if ($("#txtSubLoteCCC_Cat").val() === '0') {
        $("#txtSubLoteNueCCC_Cat").val('0');
        $("#txtSubLoteNueCCC_Cat").attr('disabled', true);
    }
}
function llenarTablaSumin_Errores(datar) {
    $("#afectadosCCC").val(JSON.stringify(datar));//aki lo llenanos el hidden de los obj json

    $("#id_Tabla_erroresCCC").html("<br><br><table id='listSuministrosERRORCCC_Cat' align='center'></table><div id='plistSuministrosERRORCCC_Cat'></div>");
    jQuery("#listSuministrosERRORCCC_Cat").jqGrid({
        data: datar,
        datatype: "local",
        height: 'auto',
        width: 510,
        rowNum: 10,
        rowList: [5, 10, 15],
        colNames: ['Suministro', 'Motivo', 'Cod. Catastral'],
        colModel: [
            {
                name: 'numinscripcion',
                index: 'numinscripcion',
                width: 20, sorttype: "int",
                align: 'center'
            },
            {
                name: 'motivo',
                index: 'motivo',
                width: 30,
                align: 'center'
            },
            {
                name: 'nuevoCodigoCatastral',
                index: 'nuevoCodigoCatastral',
                width: 30,
                align: 'center'
            }
        ],
        pager: "#plistSuministrosERRORCCC_Cat",
        viewrecords: true,
        //sortname: 'num_inscripcion',
        caption: "Tabla Suministros que No Pudieron ser Actualizados"
    });
    $.addBtnImprimir("#listSuministrosERRORCCC_Cat");

}
function bloquearcajas_CCC_Cat(boo) {
    $("#txtProvinciaCCC_Cat").attr("disabled", boo);
    $("#txtDistritoCCC_Cat").attr("disabled", boo);
    $("#txtSectorCCC_Cat").attr("disabled", boo);
    $("#txtManzanaCCC_Cat").attr("disabled", boo);
    $("#txtLoteCCC_Cat").attr("disabled", boo);
    $("#txtSubLoteCCC_Cat").attr("disabled", boo);

}
function blanquearcajas_CCC_Cat() {
    $("#txtProvinciaCCC_Cat").val('');
    $("#txtDistritoCCC_Cat").val('');
    $("#txtSectorCCC_Cat").val('');
    $("#txtManzanaCCC_Cat").val('');
    $("#txtLoteCCC_Cat").val('');
    $("#txtSubLoteCCC_Cat").val('');

}
function actualizarCodCat_Invidual() {
    var predioSel = $("#listSuministrosCCC_Cat").getRowData($("#txtHPredioSelCCC_Cat").val());
    if (predioSel !== null && predioSel !== undefined && predioSel !== '') {
        if (parseInt($("#txtLoteNueCCC_Cat").val()) < 1 || parseInt($("#txtSubLoteNueCCC_Cat").val()) < 1) {
            $("#msjCambiarCodigoCatastral").html("<span class='lbFracaso'>El Lote o Sublote No pueden Tener valores menores a 1</span>");
        } else {
            if (hayCambiosEnPredioIndividual(predioSel)) {
                $("#id_dialog_confirmacion").html("&#191; Est&aacute; seguro de actualizar el c&oacute;digo catastral del predio " + predioSel.cod_catastral + " \x3F");
                $("#dialog-ActualizarCC").dialog("open");
            } else {
                setMensaje("#msjCambiarCodigoCatastral", "NO SE HA REALIZADO NING\xDAN CAMBIO, VERIFIQUE POR FAVOR.", MSG.FRACASO);
            }
        }
    } else {
        $("#msjCambiarCodigoCatastral").html("<span class='lbFracaso'>Seleccione el Suministro a Actualizar </span>");
    }
}

function actualizarCodCat_Masivo() {
    if (hayCambiosEnPredioMasivo()) {
        var idManzB = $("#txtManzanaCCC_Cat").val();
        var msje = idManzB === '0' ? 'LOS SUMINISTROS SELECCIONADOS SER\xC1N CAMBIADOS DE SECTOR.' : 'LOS SUMINISTROS SELECCIONADOS SER\xC1N CAMBIADOS DE MANZANA.';
        $("#id_dialog_confirmacion").html(msje + " &#191; Est&aacute; seguro de actualizar el codigo catastral de los " + arreglo_CCC_Cat.length + " Suministros seleccionados ?");
        $("#dialog-ActualizarCC").dialog("open");
    } else {
        setMensaje("#msjCambiarCodigoCatastral", "NO SE HA REALIZADO NING\xDAN CAMBIO, VERIFIQUE POR FAVOR.", MSG.FRACASO);
    }
}

function seleccionarSuministro_CCC_Cat(num, codCatastral, id_sec, id_maz, lote, sublote) {
    $("#radIndividualCCC_Cat").attr("checked", true);
    $("#hdd_num_inscripcion").val(num);
    $("#txtHPredioSelCCC_Cat").val(codCatastral);
    $("#txtLoteNueCCC_Cat").val(lote);
    $("#txtSubLoteNueCCC_Cat").val(sublote);
    asignarValorAC("#txtIdSectorNueCCC_Cat", "#txtDescSectorNueCCC_Cat", id_sec, function () {
        obtenerManzanas($("#txtIdProvinciaNueCCC_Cat").val(), $("#txtIdDistritoNueCCC_Cat").val(), $("#txtIdSectorNueCCC_Cat").val(), "#txtIdManzanaNueCCC_Cat", "#txtDescManzanaNueCCC_Cat", "#txtLoteNueCCC_Cat", null, null, false);
        $("#txtIdSectorNueCCC_Cat").focus();
    });
    asignarValorAC("#txtIdManzanaNueCCC_Cat", "#txtDescManzanaNueCCC_Cat", id_maz);
    $("#txtIdSectorNueCCC_Cat").attr('disabled', false);
    $("#txtIdManzanaNueCCC_Cat").attr('disabled', false);
    $("#txtLoteNueCCC_Cat").attr('disabled', false);
    $("#txtSubLoteNueCCC_Cat").attr('disabled', false);
}

function carga_Prov_Dist_Sec_Manz_Nuevo(listaProvinciasPredio, usuarioProvincia, usuarioDistrito) {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvinciasPredio,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaNueCCC_Cat",
        descCompProvincia: "#txtDescProvinciaNueCCC_Cat",
        idCompDistrito: "#txtIdDistritoNueCCC_Cat",
        descCompDistrito: "#txtDescDistritoNueCCC_Cat",
        idCompSiguiente: "#txtIdSectorNueCCC_Cat",
        funcionDistrito: funcionAutoCompDistrito_CCC

    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionAutoCompDistrito_CCC(idProvincia) {
    return function (idDistrito) {
        obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorNueCCC_Cat", "#txtDescSectorNueCCC_Cat", "#txtIdManzanaNueCCC_Cat", function (idSectorComercial) {
            if (valch("#radIndividualCCC_Cat") || (valch("#radMasivaCCC_Cat") && $("#txtManzanaCCC_Cat").val() !== '0')) {
                obtenerManzanas(idProvincia, idDistrito, idSectorComercial, "#txtIdManzanaNueCCC_Cat", "#txtDescManzanaNueCCC_Cat", "#txtLoteNueCCC_Cat");
            }
        }, null, false);
    };
}

function carga_Prov_Dist_Sec_Manz_Busca(listaProvinciasPredio, usuarioProvincia, usuarioDistrito) {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvinciasPredio,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtProvinciaCCC_Cat",
        descCompProvincia: "#txtProvinciaCCC_Cat2",
        idCompDistrito: "#txtDistritoCCC_Cat",
        descCompDistrito: "#txtDistritoCCC_Cat2",
        idCompSiguiente: "#txtSectorCCC_Cat",
        funcionDistrito: funcionAutoCompDistrito_CCC_Sec_Manz_Busca
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}

function funcionAutoCompDistrito_CCC_Sec_Manz_Busca(idProvincia) {
    return function (idDistrito) {
        obtenerSectorComercial(idProvincia, idDistrito, "#txtSectorCCC_Cat", "#txtSectorCCC_Cat2", "#txtManzanaCCC_Cat", function (idSectorComercial) {
            obtenerManzanas(idProvincia, idDistrito, idSectorComercial, "#txtManzanaCCC_Cat", "#txtManzanaCCC_Cat2", "#txtLoteCCC_Cat", null, true);
        }, false);
    };
}

function mostrarAlertaCambiarCodCatMultipleCCC_Cat(codCat) {
    if (valch("#radIndividualCCC_Cat")) {
        if (esPredioMultipleCCC_Cat(codCat)) {
            $("#dialog-alertaCambioCC").dialog('open');
        }
    }
}

function esPredioMultipleCCC_Cat(codCat) {
    var lista = $("#listSuministrosCCC_Cat").getRowData();
    var cont = 0;
    for (var i in lista) {
        if (lista[i].cod_catastral === codCat)
            cont++;
    }
    return cont++ > 1;
}

function llenarDatosNuevosMasivaCCC_Cat() {
    var idSectB = $("#txtSectorCCC_Cat").val();
    var idManzB = $("#txtManzanaCCC_Cat").val();
    asignarValorAC("#txtIdSectorNueCCC_Cat", "#txtDescSectorNueCCC_Cat", idSectB, function (idSector) {
        if (idManzB !== '0') {
            obtenerManzanas($("#txtIdProvinciaNueCCC_Cat").val(), $("#txtIdDistritoNueCCC_Cat").val(), idSector, "#txtIdManzanaNueCCC_Cat", "#txtDescManzanaNueCCC_Cat", "#txtLoteNueCCC_Cat", null, null, false);
        }
        $("#txtIdSectorNueCCC_Cat").focus();
    });
    if (idManzB !== '0') {
        asignarValorAC("#txtIdManzanaNueCCC_Cat", "#txtDescManzanaNueCCC_Cat", idManzB);
    }
}

function hayCambiosEnPredioIndividual(predioSel) {
    var codCatastral = predioSel.cod_catastral.split(".");
    var idSectS = codCatastral[2];
    var idManzS = codCatastral[3];
    var idLotS = codCatastral[4];
    var idSubLotS = codCatastral[5];
    var idSectN = $("#txtIdSectorNueCCC_Cat").val();
    var idManzN = $("#txtIdManzanaNueCCC_Cat").val();
    var idLotN = $("#txtLoteNueCCC_Cat").val();
    var idSubLotN = $("#txtSubLoteNueCCC_Cat").val();
    return !(idSectS === idSectN && idManzS === idManzN && idLotS === idLotN && idSubLotS === idSubLotN);
}

function hayCambiosEnPredioMasivo() {
    var idSectS = $("#txtSectorCCC_Cat").val();
    var idManzS = $("#txtManzanaCCC_Cat").val();
    var idSectN = $("#txtIdSectorNueCCC_Cat").val();
    var idManzN = $("#txtIdManzanaNueCCC_Cat").val();
    return !(idSectS === idSectN && idManzS === idManzN);
}

function bloquearCasillaMasivoCC_Cat() {
    var lotB = $("#txtLoteCCC_Cat").val();
    var subLotB = $("#txtSubLoteCCC_Cat").val();
    if (lotB !== '0' || subLotB !== '0') {
        adco("#radMasivaCCC_Cat", false);
        adco("#cb_listSuministrosCCC_Cat", false);
    }
}