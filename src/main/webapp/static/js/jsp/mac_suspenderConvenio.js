
function inicializar_mac_suspenderConvenio(listas, numInscripcion, tipoSolicitante) {
    crearComponentesACS_Mac(listas);
    asignarEventosACS_Mac(listas.listaTipoDoc);
    $("#txtNumInscripcionACS_Mac").focus();
    adcoui("#btnBuscarClienteSoliACS_Mac", false);
}

function crearComponentesACS_Mac(listas) {

    $("#btnConsultarACS_Mac").button();
    $("#btnBuscarClienteSoliACS_Mac").button();
    $("#btnRegistrarACS_Mac").button();

    estilizaBoton("#btnConsultarACS_Mac", BTN.BUSCAR);
    estilizaBoton("#btnBuscarClienteSoliACS_Mac", BTN.BUSCAR);
    estilizaBoton("#btnRegistrarACS_Mac", BTN.GUARDAR);

    saltoSiguiente("#txtNumInscripcionACS_Mac", "#txtIdTipoSolicitanteACS_Mac");
    saltoSiguiente("#txtIdTipoSolicitanteACS_Mac", "#btnConsultarACS_Mac");
    saltoSiguiente("#txtIdTipoDocSoliACS_Mac", "#txtDocSoliACS_Mac");

    saltoSiguiente("#txtDocSoliACS_Mac", "#txtNombresSoliACS_Mac");
    saltoSiguiente("#txtNombresSoliACS_Mac", "#txtApePatSoliACS_Mac");
    saltoSiguiente("#txtApePatSoliACS_Mac", "#txtApeMatSoliACS_Mac");
    saltoSiguiente("#txtApeMatSoliACS_Mac", "#txtEmailSoliACS_Mac");
    saltoSiguiente("#txtEmailSoliACS_Mac", "#txtTelFijoSoliACS_Mac");
    saltoSiguiente("#txtTelFijoSoliACS_Mac", "#txtIdTipoFiliacionSoliACS_Mac");
    saltoSiguiente("#txtIdTipoFiliacionSoliACS_Mac", "#txtMotivoACS_Mac");
    saltoSiguiente("#txtMotivoACS_Mac", "#txtMotivoACS_Mac");

    saltoSiguiente("#txtNumMesesACS_Mac", "#txtObservacionACS_Mac");
    saltoSiguiente("#txtObservacionACS_Mac", "#btnRegistrarACS_Mac");

    saltoSiguiente("#txtOtroTipoFiliacionSoliACS_Mac", "#txtMotivoACS_Mac");

    cargaDataAutoComp(listas.tipoSolicitante, "#txtIdTipoSolicitanteACS_Mac", "#txtDescTipoSolicitanteACS_Mac", "#btnConsultarACS_Mac", function (idTipoSolicitante) {
        if (idTipoSolicitante == 1) {//cuando es titular
            $(".trParaDecJur01ACS_Mac").hide();
        } else {
            $(".trParaDecJur01ACS_Mac").show();
        }
    }, 1, '8011', null);
    cargaDataAutoComp(listas.tipoFiliacion, "#txtIdTipoFiliacionSoliACS_Mac", "#txtDescTipoFiliacionSoliACS_Mac", "#txtMotivoACS_Mac", function (idTipoFili) {
        if (idTipoFili == 5) {
            $(".tdEspecifique").show();
            $("#txtOtroTipoFiliacionSoliACS_Mac").focus();
            saltoSiguiente("#txtIdTipoFiliacionSoliACS_Mac", "#txtOtroTipoFiliacionSoliACS_Mac");
            $("#txtOtroTipoFiliacionSoliACS_Mac").attr("disabled", false);
        } else {
            $(".tdEspecifique").hide();
            saltoSiguiente("#txtIdTipoFiliacionSoliACS_Mac", "#txtMotivoACS_Mac");
            $("#txtOtroTipoFiliacionSoliACS_Mac").attr("disabled", true);
        }
    }, 1, '8024', null);
    crearDialogMensajeConfirmacion("#dialog-registrarSuspensionConvenioACS_Mac", null, function () {
        registrarSuspensionConvenioACS_Mac();
        $("#dialog-registrarSuspensionConvenioACS_Mac").dialog("close");
    }, null, "&#191; SEGURO QUE DESEA REGISTRAR SUSPENSI&Oacute;N DE CONVENIO?");
    $('#tabsSuspenderConveACS_Mac').crearTabs({
        selects: [{
                index: 1,
                input: "#txtIdTipoDocSoliACS_Mac"
            }]
    });
    $('#tabsSuspenderConveACS_Mac').tabs({
        disabled: [1]
    });

    crearTablaConveniosParaSuspenderACS_Mac();
}

function llenarDatosClienteACS_Mac(cliente, tipoDoc) {
    $("#txtEmailSoliACS_Mac").val(cliente.emailCliente);
    $("#txtTelFijoSoliACS_Mac").val(cliente.telefonoCliente);
    if (tipoDoc == "2") {
        $("#txtRazSocialSoliACS_Mac").val(cliente.nombreCliente);
        $("#txtRazSocialSoliACS_Mac").focus();
    }
    else {
        $("#txtNombresSoliACS_Mac").val(cliente.nombreCliente);
        $("#txtApePatSoliACS_Mac").val(cliente.apellidoPaterno);
        $("#txtApeMatSoliACS_Mac").val(cliente.apellidoMaterno);
        $("#txtIdCompRegACS_Mac").focus();
    }
}

function asignarEventosACS_Mac(listaTipoDoc) {
    var listaTipoDocSinRuc = [listaTipoDoc[0], listaTipoDoc[2], listaTipoDoc[3]];
    cargaDatosCliente(listaTipoDocSinRuc, "#txtIdTipoDocSoliACS_Mac", "#txtDescTipoDocSoliACS_Mac", "#txtDocSoliACS_Mac", "#btnBuscarClienteSoliACS_Mac", "#mensajeACS_Mac", ".clDocSuspenderConvenioSoli_ACS_Mac", ".clDatSuspenderConvenioSoli_ACS_Mac",
            function () {
            },
            function (cliente, tipoDoc) {
                llenarDatosClienteACS_Mac(cliente, tipoDoc);
                $("#tabsSuspenderConveACS_Mac").tabs({
                    disabled: []
                });
                radco("#txtNombresSoliACS_Mac", true);
                radco("#txtApePatSoliACS_Mac", true);
                radco("#txtApeMatSoliACS_Mac", true);
            },
            function (tipoDoc) {

                var estado = tipoDoc == 2;
                $("#txtNombresSoliACS_Mac").attr("disabled", estado);
                $("#txtApePatSoliACS_Mac").attr("disabled", estado);
                $("#txtApeMatSoliACS_Mac").attr("disabled", estado);
                $("#txtRazSocialSoliACS_Mac").attr("disabled", !estado);
                if (estado) {
                    $("#txtRazSocialSoliACS_Mac").focus();
                } else {
                    $("#txtNombresSoliACS_Mac").focus();
                }
                $(".clParaDecJur01").attr("disabled", false);
                $(".clCamposClienteACS_Mac").val("");
//                $("#txtApePatSoliACS_Mac").val("");
//                $("#txtApeMatSoliACS_Mac").val("");
                radco("#txtNombresSoliACS_Mac", false);
                radco("#txtApePatSoliACS_Mac", false);
                radco("#txtApeMatSoliACS_Mac", false);
            }, ".trPersonaSoliACS_Mac", ".trInstitucionSoliACS_Mac");


    buscaEscogeSuministro({
        input: "#txtNumInscripcionACS_Mac",
        next: "#txtIdTipoSolicitanteACS_Mac"
    });
    //pendiente
    $("#btnRecargarACS_Mac").click(function () {
        //
        cargaDinamicoComercial($("#idFlujoACS_Mac").val(), "recargar", "#divPadreACS_Mac");
    });
    //registrar
    $("#btnRegistrarACS_Mac").click(function () {
        verificarDatosACS_Mac();
    });
    //consultar
    $("#btnConsultarACS_Mac").click(function () {
        consultarConvenioACS_Mac();
    });
    $(".trParaDecJur01ACS_Mac").hide();
    habilitarDatosSolicitanteACS_Mac(false);
    $("#divElementosSuspensionACS_Mac").hide();
    adcoui("#btnRegistrarACS_Mac", false);
    
    

}

function verificarDatosACS_Mac() {
    setMensaje("#mensajeACS_Mac", "", 3, true);
    var campos = [];
    campos = [
        {
            id: "#txtIdTipoDocSoliACS_Mac",
            descripcion: "TIPO_DOCUMENTO"
        },
        {
            id: "#txtDocSoliACS_Mac",
            descripcion: "DOCUMENTO"
        }
    ];
    var salida = evaluarCamposVacios(campos);
    if ($.trim(salida).length != 0) {
        setMensaje("#mensajeACS_Mac", "CAMPOS FALTANTES EN SOLICITANTE: " + salida, 3);
        return;
    }
    var tipoDoc = $("#txtIdTipoDocSoliACS_Mac").val();
    if (tipoDoc == 2) {
        campos = [
            {
                id: "#txtRazSocialSoliACS_Mac",
                descripcion: "RAZON SOCIAL"
            }
        ];
    } else {
        campos = [
            {
                id: "#txtNombresSoliACS_Mac",
                descripcion: "NOMBRES"
            },
            {
                id: "#txtApePatSoliACS_Mac",
                descripcion: "APELLIDO_PATERNO"
            },
            {
                id: "#txtApeMatSoliACS_Mac",
                descripcion: "APELLIDO_MATERNO"
            }
        ];
    }
    var idTipoSolicitanteConvenio = $("#txtIdTipoSolicitanteACS_Mac").val();
    if (idTipoSolicitanteConvenio != 1) {
        campos.push({
            id: "#txtIdTipoFiliacionSoliACS_Mac",
            descripcion: "FILIACI&Oacute;N_SOLICITANTE"
        },
        {
            id: "#txtMotivoACS_Mac",
            descripcion: "MOTIVO"
        });
        var idTipoFiliacion = $("#txtIdTipoFiliacionSoliACS_Mac").val();
        if (idTipoFiliacion == 5) {
            campos.push({
                id: "#txtOtroTipoFiliacionSoliACS_Mac",
                descripcion: "ESPECIFIQUE_OTRO_TIPO_FILIACI&Oacute;N"
            });
        }
    }

    salida = evaluarCamposVacios(campos);
    if ($.trim(salida).length != 0) {
        setMensaje("#mensajeACS_Mac", "CAMPOS FALTANTES EN SOLICITANTE: " + salida, 3);
        return;
    }
    var tieneSeleccionados = tieneElementosSeleccACS_Mac();
    if (tieneSeleccionados == false) {
        setMensaje("#mensajeACS_Mac", "DEBE SELECCIONAR AL MENOS UN CONVENIO ACTIVO PARA SUSPENDER", 3);
        return;
    }

//para meses y observacion
    var data = $("#listaConvenioParaSuspenderACS_Mac").getGridParam('data');

    for (var i in data) {
        var valor = Number(Number(i) + 1);
        var conv = jQuery("#listaConvenioParaSuspenderACS_Mac").jqGrid('getRowData', valor++);
        if (conv.idEstadoConvenioT == "1" && conv.sel == "SI") {
            var valorMeses = Number($("#txtNMConveACS_Mac" + conv.idCorrConvenios).val());
            if (valorMeses < 1 || valorMeses > 6) {
                setMensaje("#mensajeACS_Mac", "CANTIDAD DE MESES DEBE ESTAR EN RANGO DE 1 A 6 ", 3);
                $("#txtNMConveACS_Mac" + conv.idCorrConvenios).focus();
                $("#txtNMConveACS_Mac" + conv.idCorrConvenios).select();
                return;
            }
            campos.push(
                    {
                        id: "#txtNMConveACS_Mac" + conv.idCorrConvenios,
                        descripcion: "CANTIDAD_DE_MESES_EN_CONVENIO_" + conv.idCorrConvenios
                    });
        }
    }

    campos.push(
            {
                id: "#txtObservacionACS_Mac",
                descripcion: "OBSERVACI&Oacute;N"
            });
    salida = evaluarCamposVacios(campos);
    if ($.trim(salida).length != 0) {
        setMensaje("#mensajeACS_Mac", "CAMPOS FALTANTES: " + salida, 3);
        return;
    }

    $("#dialog-registrarSuspensionConvenioACS_Mac").dialog("open");
}

function tieneElementosSeleccACS_Mac() {
    var data = $("#listaConvenioParaSuspenderACS_Mac").getGridParam('data');
    var tieneSeleccionado = false;
    for (var i in data) {
        var valor = Number(Number(i) + 1);
        var convenio = jQuery("#listaConvenioParaSuspenderACS_Mac").jqGrid('getRowData', valor++);
        if (convenio.idEstadoConvenioT == "1" && convenio.sel == "SI") {
            tieneSeleccionado = true;
            break;
        }
    }
    return tieneSeleccionado;
}

function consultarConvenioACS_Mac() {
    if ($.trim($("#btnConsultarACS_Mac").attr("value")) == "NUEVO") {
        $(".claseCajasConsultaACS_Mac").attr("disabled", false);
        $(".claseCajasConsultaACS_Mac").val("");
        adcoui("#btnRegistrarACS_Mac", false);
        $("#btnConsultarACS_Mac").button({
            label: "CONSULTAR"
        });
        $("#btnConsultarACS_Mac").attr("value", "CONSULTAR");
        limpiarValoresACS_Mac();
        $('#tabsSuspenderConveACS_Mac').tabs({
            selected: 0
        });
        $('#tabsSuspenderConveACS_Mac').tabs({
            disabled: [1, 2]
        });
        $("#txtNumInscripcionACS_Mac").focus();
        return;
    } else {
        var numInscripcion = $("#txtNumInscripcionACS_Mac").val();
        var idTipoConvenio = $("#txtHIdTipoConvenioACS_Mac").val();
        var idTipoSolicitanteConvenio = $("#txtIdTipoSolicitanteACS_Mac").val();
        var eval = evaluarCamposVacios([
            {
                id: "#txtNumInscripcionACS_Mac",
                descripcion: "N&Uacute;MERO_DE_INSCRIPCI&Oacute;N"
            }, {
                id: "#txtIdTipoSolicitanteACS_Mac",
                descripcion: "TIPO_SOLICITANTE"
            }
        ]);

        if (eval.length != 0) {
            setMensaje("#mensajeACS_Mac", "FALTAN CAMPOS: " + eval, 3);
            return;
        }


        $(".claseCajasConsultaACS_Mac").attr("disabled", true);
        $("#btnConsultarACS_Mac").button({
            label: "NUEVO"
        });
        $("#btnConsultarACS_Mac").attr("value", "NUEVO");
        obtenerConveniosACS_Mac(numInscripcion, idTipoSolicitanteConvenio);
    }

}

var objetoSuspension = null;
function obtenerConveniosACS_Mac(numInscripcion, idTipoSolicitanteConvenio) {

    ajaxGeneral("obtenerConveniosPorSuministroCliente.htm", {
        numInscripcion: numInscripcion,
        idTipoSolicitanteConvenio: idTipoSolicitanteConvenio
    }, function () {
        //$("#tablaConveniosPorSuspender").clearGridData();
        setMensaje("#mensajeACS_Mac", "BUSCANDO CONVENIOS DE SUMINISTRO " + numInscripcion, 1);
        adcoui("#btnConsultarACS_Mac", false);
        adcoui("#btnRegistrarACS_Mac", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            setMensaje("#mensajeACS_Mac", mensaje, 1);
            var objetoSuspensionConvenios = JSON.parse(datare);
            llenarDatosConveniosACS_Mac(objetoSuspensionConvenios);

            objetoSuspension = objetoSuspensionConvenios;
            $("#tabsSuspenderConveACS_Mac").tabs({
                disabled: []
            });
        }, function (mensaje) {
            $("#mensajeACS_Mac").html(mensaje);
        }, function (mensaje) {
            $("#mensajeACS_Mac").html(mensaje);
        });
        adcoui("#btnConsultarACS_Mac", true);
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeACS_Mac").html(mensaje);
        adcoui("#btnConsultarACS_Mac", true);
    }, function () {
        adcoui("#btnConsultarACS_Mac", true);
    });
}

function llenarDatosConveniosACS_Mac(datos) {
    $("#txtHNumInscripcionACS_Mac").html(datos.numInscripcion);
    $("#txtHEstadoSuministroACS_Mac").html((datos.habilitado) ? "HABILITADO" : "DESHABILITADO");
    $("#txtHNombreACS_Mac").html(datos.nombreCliente);
    $("#txtHDirACS_Mac").html(datos.direccionPredio);
    $("#txtHServiciosACS_Mac").html(datos.servicios);
    verificarTipoSolicitanteACS_Mac(datos.cliente);
    cargarConveniosACS_Mac(datos.listaDataConvenio);
}

function cargarConveniosACS_Mac(convenios) {
    var fecha;
    for (var i in convenios) {
        if (convenios[i].idEstadoConvenioT === '4') {
            convenios[i].sel = 'SI';
            var aFecha = convenios[i].fechaSuspension.split('/');
            fecha = aFecha[2] + '/' + aFecha[1] + '/' + aFecha[0];
            fecha = new Date(fecha);
            fecha.setMonth(fecha.getMonth() + Number(convenios[i].cantMeses));
            convenios[i].finSuspension = buscarDescripcionDeListaById(listaMeses, fecha.getMonth() + 1) + ' ' + fecha.getFullYear();
        } else {
            convenios[i].sel = 'NO';
            convenios[i].cantMeses = '';
            convenios[i].finSuspension = "<label id=\"lblFinSuspension" + convenios[i].idCorrConvenios + "\"></label>";
        }
        convenios[i].idBtn = '<button id=\u0027btnCCSS_Mac' + convenios[i].idCorrConvenios + '\u0027 class=\u0027btnTr\u0027 type=\u0027button\u0027 onclick=\u0027abrirDetalleConvenioACS_Mac(' + convenios[i].idCorrConvenios + ');\u0027 >' + convenios[i].idCorrConvenios + '</button>';
    }
    $("#listaConvenioParaSuspenderACS_Mac").setDataJQrid(convenios);
    $("#listaConvenioParaSuspenderACS_Mac").trigger('reloadGrid');

}

function abrirDetalleConvenioACS_Mac(idConvenio) {
    globalConvenioBuscar = idConvenio;
    if (!crearTabNuevo('accionConsultasConvenio', 'CONSULTAR CONVENIO')) {
        var arr = $("a:contains('CONSULTAR CONVENIO')");
        if (arr !== undefined && arr != null && arr.length != 0) {
            $("#txtNumConvenioCCS_Mac").val(idConvenio);
            setTimeout(function () {
                $("#btnBuscarCCS_Mac").click();
            }, T_SMALL);
            $(arr[0]).click();
        }
    }
}

function habilitarDatosSolicitanteACS_Mac(valor) {
    $("#txtIdTipoDocSoliACS_Mac").attr("disabled", !valor);
    $("#txtDocSoliACS_Mac").attr("disabled", !valor);
    $("#txtNombresSoliACS_Mac").attr("disabled", !valor);
    $("#txtApePatSoliACS_Mac").attr("disabled", !valor);
    $("#txtApeMatSoliACS_Mac").attr("disabled", !valor);
    $("#txtEmailSoliACS_Mac").attr("disabled", !valor);
    $("#txtTelFijoSoliACS_Mac").attr("disabled", !valor);
    $("#txtIdTipoFiliacionSoliACS_Mac").attr("disabled", !valor);
    $("#txtOtroTipoFiliacionSoliACS_Mac").attr("disabled", !valor);
    $("#txtMotivoACS_Mac").attr("disabled", !valor);
}

function verificarTipoSolicitanteACS_Mac(cliente) {
    if ($("#txtIdTipoSolicitanteACS_Mac").val() == '1') {//llenamos y bloquemos campos
        asignarValorAC("#txtIdTipoDocSoliACS_Mac", "#txtDescTipoDocSoliACS_Mac", cliente.tbClientePK.idTipoDocumentoT);
        $("#txtDocSoliACS_Mac").val(cliente.tbClientePK.idCliente);
        $("#txtEmailSoliACS_Mac").val(cliente.emailCliente);
        $("#txtTelFijoSoliACS_Mac").val(cliente.celularCliente);
        $("#txtNombresSoliACS_Mac").val(cliente.nombreCliente);
        $("#txtApePatSoliACS_Mac").val(cliente.apellidoPaterno);
        $("#txtApeMatSoliACS_Mac").val(cliente.apellidoMaterno);
        habilitarDatosSolicitanteACS_Mac(false);
        $("#tabsSuspenderConveACS_Mac").tabs({
            disabled: []
        });
        $("#tabsSuspenderConveACS_Mac").tabs({
            selected: 1
        });
        adcoui("#btnBuscarClienteSoliACS_Mac", false);
    } else {//vaciamos y habilitamos campos
        habilitarDatosSolicitanteACS_Mac(true);
        $(".clDatCamposSuspenderConvenioSoli_ACS_Mac").val("");
        $("#tabsSuspenderConveACS_Mac").tabs({
            selected: 0
        });
        $("#txtIdTipoDocSoliACS_Mac").focus();
        adcoui("#btnBuscarClienteSoliACS_Mac", true);
        radco("#txtDocSoliACS_Mac", false);
        radco("#txtNombresSoliACS_Mac", true);
        radco("#txtApePatSoliACS_Mac", true);
        radco("#txtApeMatSoliACS_Mac", true);

    }
}

function crearTablaConveniosParaSuspenderACS_Mac() {
    var lastSel;
    var c = ['Id', 'Id', 'Fecha Celebraci&oacute;n', 'Fecha Suspensi&oacute;n', 'Fecha Termino', 'idTipo', 'Tipo', 'idEstado', 'Estado', '&iquest;Select?', 'Cant. Meses', 'Fin Suspensi&oacute;n'];
    var cm = [
        {
            name: 'idBtn',
            index: 'idBtn',
            width: 50,
            align: 'center'
        },
        {
            name: 'idCorrConvenios',
            index: 'idCorrConvenios',
            width: 1,
            align: 'center',
            hidden: true
        },
        {
            name: 'fechaCelebracion',
            index: 'fechaCelebracion',
            width: 95,
            align: 'center',
            sortable: false
        },
        {
            name: 'fechaSuspension',
            index: 'fechaSuspension',
            width: 95,
            align: 'center',
            sortable: false
        },
        {
            name: 'fechaTermino',
            index: 'fechaTermino',
            width: 1,
            align: 'center',
            hidden: true
        },
        {
            name: 'idTipoConvenioT',
            index: 'idTipoConvenioT',
            width: 1,
            align: 'center',
            hidden: true
        },
        {
            name: 'tipoConvenioT',
            index: 'tipoConvenioT',
            width: 110,
            align: 'center',
            sortable: false
        },
        {
            name: 'idEstadoConvenioT',
            index: 'idEstadoConvenioT',
            width: 1,
            align: 'center',
            hidden: true
        },
        {
            name: 'estadoConvenioT',
            index: 'estadoConvenioT',
            width: 80,
            align: 'center',
            sortable: false
        },
        {
            name: 'sel',
            index: 'sel',
            width: 50,
            align: 'center',
            editable: true,
            sortable: false,
            edittype: "checkbox",
            editoptions: {
                value: "SI:NO",
                dataEvents: [dataEventsChkJqgrid("#listaConvenioParaSuspenderACS_Mac", {
                        'id': '0',
                        'fechaCelebracion': '',
                        'fechaTermino': '',
                        'tipo': '',
                        'estado': '',
                        'sel': ''
                    }, function () {
                        actualizarSeleccionConvenioACS_Mac();
                    })]
            }
        }, {
            name: 'cantMeses',
            index: 'cantMeses',
            width: 70,
            align: "center",
            sortable: false
        }, {
            name: 'finSuspension',
            index: 'finSuspension',
            width: 95,
            align: "center",
            sortable: false
        }

    ];

    jQuery("#listaConvenioParaSuspenderACS_Mac").jqGrid({
        datatype: "local",
        url: "clientArray",
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        height: 'auto',
        width: 685,
        rowNum: 10,
        //rownumbers: true,
        colNames: c,
        scrollrows: true,
        colModel: cm,
        //pager: "#pListServiciosACS_Mac",
        viewrecords: true,
        sortname: 'idCorrConvenios',
        sortorder: 'asc',
        caption: "LISTA DE CONVENIOS ACTIVOS Y SUSPENDIDOS",
        onSelectRow: function (id) {
            if (id && id !== lastSel) {
                jQuery("#listaConvenioParaSuspenderACS_Mac").saveRow(lastSel, true, 'clientArray');
                jQuery("#listaConvenioParaSuspenderACS_Mac").editRow(id, true);
            }
            lastSel = id;
        },
        beforeSelectRow: function (id, e) {
            //Para que no sea editable
            var convenio = jQuery("#listaConvenioParaSuspenderACS_Mac").jqGrid('getRowData', id);
            if (convenio.idEstadoConvenioT == 4)//convenio suspendido
                return false;
            else
                return true;
        },
        afterInsertRow: function (rowid, rowdata, rowelem) {
            if (rowdata.idEstadoConvenioT == '4') {
                var color = 'rgb(153,204,255)';
                $("#" + rowid).find('td').each(function (i) {
                    $(this).parent().css('background', color);
                });
            }
        },
        shrinkToFit: false,
        pgbuttons: false,
        forceFit: false,
        pgtext: null
    });
    $("#listaConvenioParaSuspenderACS_Mac" + " .ui-jqgrid .ui-jqgrid-bdiv").css({
        "position": "relative",
        "margin": "0em",
        padding: "0",
        "overflow-x": "hidden",
        "overflow-y": "visible",
        "text-align": "left"
    });
}

function enterTxtNMConvACS_Mac(id, event) {
    if (event.which == 13) {
        salirTxtNMConvACS_Mac(id);
    }
}

function entrarTxtNMConvACS_Mac(idCorrConvenios) {
    radco("#txtNMConveACS_Mac" + idCorrConvenios, false);
    adco("#txtNMConveACS_Mac" + idCorrConvenios, true);
    $("#txtNMConveACS_Mac" + idCorrConvenios).focus();
    $("#txtNMConveACS_Mac" + idCorrConvenios).select();
}

function calcularFinSuspensionEnTxtNMConvACS_Mac(idCorrConvenios) {
    var fecha = new Date();
    fecha.setMonth(fecha.getMonth() + Number($("#txtNMConveACS_Mac" + idCorrConvenios).val()));
    if (Number($("#txtNMConveACS_Mac" + idCorrConvenios).val()) > 0 && Number($("#txtNMConveACS_Mac" + idCorrConvenios).val()) < 7) {
        $("#lblFinSuspension" + idCorrConvenios).html(buscarDescripcionDeListaById(listaMeses, fecha.getMonth() + 1) + ' ' + fecha.getFullYear());
    } else {
        $("#lblFinSuspension" + idCorrConvenios).html("");
    }
}

function salirTxtNMConvACS_Mac(idCorrConvenios) {

    var valor = Number($("#txtNMConveACS_Mac" + idCorrConvenios).val());
    if (valor > 0 && valor < 7) {
        radco("#txtNMConveACS_Mac" + idCorrConvenios, true);
        $("#txtNMConveACS_Mac" + idCorrConvenios).attr('value', $("#txtNMConveACS_Mac" + idCorrConvenios).val());
        $("#listaConvenioParaSuspenderACS_Mac").setCell(idCorrConvenios, 'nuevoVolumen', $("#txtNMConveACS_Mac" + idCorrConvenios).prop("outerHTML"));
        setMensaje("#mensajeACS_Mac", "", 0);
    } else {
        setMensaje("#mensajeACS_Mac", "CANTIDAD DE MESES DEBE ESTAR EN EL RANGO DE 1 A 6 MESES", 3);
        $("#txtNMConveACS_Mac" + idCorrConvenios).focus();
        $("#txtNMConveACS_Mac" + idCorrConvenios).select();
    }
}

function actualizarSeleccionConvenioACS_Mac() {
    var data = $("#listaConvenioParaSuspenderACS_Mac").getGridParam('data');
    var array = [];
    for (var i in data) {
        var valor = Number(Number(i) + 1);
        var conv = jQuery("#listaConvenioParaSuspenderACS_Mac").jqGrid('getRowData', valor++);
        if (conv.idEstadoConvenioT == "1" && conv.sel == "SI") {
            var valorNumeroMeses = $("#txtNMConveACS_Mac" + conv.idCorrConvenios).val();
            if (valorNumeroMeses == undefined) {
                conv.cantMeses = "<input maxlength=\"1\" id=\"txtNMConveACS_Mac" + conv.idCorrConvenios + "\" value=\"\" name=\"txtNMConveACS_Mac" + conv.idCorrConvenios + "\" onclick=\"return entrarTxtNMConvACS_Mac(" + conv.idCorrConvenios + ");\" class=\"tdCent clCampoNumMeses\" size=\"6\" maxlength=\"6\" type=\"text\" onkeydown=\"return permiteOnkeyDown(event, \'num\') && enterTxtNMConvACS_Mac(" + conv.idCorrConvenios + ",event)\" onblur=\"return salirTxtNMConvACS_Mac(" + conv.idCorrConvenios + ");\" onkeyup=\"calcularFinSuspensionEnTxtNMConvACS_Mac(" + conv.idCorrConvenios + ");\"  />";
            } else {
                conv.cantMeses = "<input maxlength=\"1\" id=\"txtNMConveACS_Mac" + conv.idCorrConvenios + "\" value=\"" + valorNumeroMeses + "\" name=\"txtNMConveACS_Mac" + conv.idCorrConvenios + "\" onclick=\"return entrarTxtNMConvACS_Mac(" + conv.idCorrConvenios + ");\" class=\"tdCent clCampoNumMeses\" size=\"6\" maxlength=\"6\" type=\"text\" onkeydown=\"return permiteOnkeyDown(event, \'num\') && enterTxtNMConvACS_Mac(" + conv.idCorrConvenios + ",event)\" onblur=\"return salirTxtNMConvACS_Mac(" + conv.idCorrConvenios + ");\" onkeyup=\"calcularFinSuspensionEnTxtNMConvACS_Mac(" + conv.idCorrConvenios + ");\"  />";
            }

            adco("#txtNMConveACS_Mac" + conv.idCorrConvenios, true);
        } else if (conv.idEstadoConvenioT == "1" && conv.sel == "NO") {
            conv.cantMeses = '';
            conv.finSuspension = "<label id=\"lblFinSuspension" + conv.idCorrConvenios + "\"></label>";
            setMensaje("#mensajeACS_Mac", "", 0);
        }
        array.push(conv);
    }
    $("#listaConvenioParaSuspenderACS_Mac").setDataJQrid(array);
    //$("#listaConvenioParaSuspenderACS_Mac").trigger("reloadGrid");

    if (tieneElementosSeleccACS_Mac()) {
        $("#divElementosSuspensionACS_Mac").fadeIn();
        adcoui("#btnRegistrarACS_Mac", true);
    } else {//ocultamos campos, deshabilitamos boton
        $("#divElementosSuspensionACS_Mac").hide();
        adcoui("#btnRegistrarACS_Mac", false);
    }

}

function limpiarValoresACS_Mac() {
    $(".clDatCamposSuspenderConvenioCab_ACS_Mac").html("");
    $(".clDatCamposSuspenderConvenioSoli_ACS_Mac").val("");
    $("#listaConvenioParaSuspenderACS_Mac").clearGridData();
}

function getListaConveniosSuspenderACS_Mac() {
    var data = $("#listaConvenioParaSuspenderACS_Mac").getGridParam('data');
    var array = [];
    for (var i in data) {
        var valor = Number(Number(i) + 1);
        var conv = jQuery("#listaConvenioParaSuspenderACS_Mac").jqGrid('getRowData', valor++);
        if (conv.idEstadoConvenioT == "1" && conv.sel == "SI") {
            var convenio = {};
            convenio.id = conv.idCorrConvenios;
            convenio.cantMeses = $("#txtNMConveACS_Mac" + conv.idCorrConvenios).val();
            array.push(convenio);
        }
    }
    return array;
}

function registrarSuspensionConvenioACS_Mac() {
    ajaxGeneral("guardarSuspensionDeConvenios.htm", {
        idTipoSolicitante: $("#txtIdTipoSolicitanteACS_Mac").val(),
        idTipoDocumento: $("#txtIdTipoDocSoliACS_Mac").val(),
        idSolicitante: $("#txtDocSoliACS_Mac").val(),
        apePatSolicitante: $("#txtApePatSoliACS_Mac").val().toUpperCase(),
        apeMatSolicitante: $("#txtApeMatSoliACS_Mac").val().toUpperCase(),
        nombreSolicitante: $("#txtNombresSoliACS_Mac").val().toUpperCase(),
        emailSolicitante: $("#txtEmailSoliACS_Mac").val(),
        telSolicitante: $("#txtTelFijoSoliACS_Mac").val(),
        tipoFiliacion: $("#txtIdTipoFiliacionSoliACS_Mac").val(),
        otroTipoFiliacion: $("#txtOtroTipoFiliacionSoliACS_Mac").val().toUpperCase(),
        motivo: $("#txtMotivoACS_Mac").val().toUpperCase(),
        observacion: $("#txtObservacionACS_Mac").val().toUpperCase(),
        convenios: JSON.stringify(getListaConveniosSuspenderACS_Mac())
    }, function () {
        //$("#tablaConveniosPorSuspender").clearGridData();
        setMensaje("#mensajeACS_Mac", "REGISTRANDO SUSPENSI&Oacute;N DE CONVENIO", 1);
        adcoui("#btnConsultarACS_Mac", false);
        adcoui("#btnRegistrarACS_Mac", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            setMensaje("#mensajeACS_Mac", mensaje, 1);
            adcoui("#btnRegistrarACS_Mac", false);
        }, function (mensaje) {
            $("#mensajeACS_Mac").html(mensaje);
        }, function (mensaje) {
            $("#mensajeACS_Mac").html(mensaje);
        });
        adcoui("#btnConsultarACS_Mac", true);
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeACS_Mac").html(mensaje);
        adcoui("#btnConsultarACS_Mac", true);
        adcoui("#btnRegistrarACS_Mac", true);
    }, function () {

    });
}