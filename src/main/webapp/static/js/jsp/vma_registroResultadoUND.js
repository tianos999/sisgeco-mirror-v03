listaTipoMuestreo = [];
var tablaAnexo1 = "#tablasAnexo1RR_UND";
var tablaAnexo2 = "#tablasAnexo2RR_UND";
var dataAnexos = [];
var dataRangos = [];
var arrayComponentes_RRVMA;
function inicializarComponentesRegistroResultadoUND(listaTipoTomaMuestra) {
    $("#btnBuscarUND_VMA").button();
    $("#tipoMuestreo").select();
    $("#btnNuevoRR_VMA").button();
    $("#btnGuardarRR_VMA").button();
    $("#btnImprimirRR_VMA").button();
    estilizaBoton("#btnNuevoRR_VMA", BTN.NUEVO);
    estilizaBoton("#btnGuardarRR_VMA", BTN.GUARDAR);
    estilizaBoton("#btnImprimirRR_VMA", BTN.IMPRIMIR);
    saltoSiguiente("#txtIdCorrUND_VMA", "#btnBuscarUND_VMA", 'num');
    estilizaBoton("#btnBuscarUND_VMA", BTN.BUSCAR);
    $("#activarVentanaMuestra").hide();
    adco("#txt_tipo_toma_muestraRR_VMA", false);
    $("#btnImprimirRR_VMA").button('option', 'disabled', true);
    $("#btnBuscarUND_VMA").click(function () {
        $("#txt_tipo_toma_muestraRR_VMA")
        if ($("#txtIdCorrUND_VMA").val().length == 0) {
            limpiarCamposRR_VMA();
            $("#mensajeRRUND_Vma").html("<span class='lbFracaso'>DEBE INGRESAR EL NUMERO DE UND</span>");
        } else {
            buscarUsuarioPotencialRR_VMA();
        }

    });
    $("#btnImprimirRR_VMA").click(function () {
        imprimirRegistroResultadosTomaMuestraUnd();
    });
    $("#btnNuevoRR_VMA").click(function () {
        limpiarCamposRR_VMA();
        $("#btnBuscarUND_VMA").button('option', 'disabled', false);
        $("#btnGuardarRR_VMA").button('option', 'disabled', true);
        $("#btnImprimirRR_VMA").button('option', 'disabled', true);
        $("#txtIdCorrUND_VMA").val("");
    });
    $("#txtHoraInspeccionRR_VMA").mask("Hn:Nn xy");
    listaTipoTomaMuestra.splice(0, 1); //el 1 significa la cantidad :v
    listaTipoTomaMuestra.splice(1, 1);
    $("#activarVentanaMuestra").show();
    cargaDataAutoComp(listaTipoTomaMuestra, "#txt_tipo_toma_muestraRR_VMA", "#txt_tipo_toma_muestra_desc_desagueRR_VMA", "#txtLaboratorioAcreditadoRR_VMA", function (id) {
        var resultado = $("#txt_tipo_toma_muestraRR_VMA").val();
        cambiarTituloVentana(resultado);
    }, null, "9057");
    $("#btnGuardarRR_VMA").click(function () {
        var seguir = false;
        seguir = validar_anexo(tablaAnexo1);
//        if (seguir) {
//            seguir = validar_anexo(tablaAnexo2);
//        }
        if ($("#txt_tipo_toma_muestraRR_VMA").val() === "2") {
            completaValoresRRVMA([0, 1, 2, 3, 4, 5]);
        }
        if ($("#txt_tipo_toma_muestraRR_VMA").val() === "4") {
            completaValoresRRVMA([2, 3, 4, 5]);
        }
        var mensaje = evaluarCamposVacios(arrayComponentes_RRVMA, null, false);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeRRUND_Vma").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            if (seguir) {
                $("#mensajeRRUND_Vma").html("");
                $("#mensajeResultadoRR_VMA").html("");
                guardarInspeccionDesagueIndustrialNeo();
            }
            //metodo guardar
        }
    });
    $("#txtFechaMuestraRR_VMA").datepicker({
        firstDay: 1
    });
    $("#txtFechaComunicacionResultadosRR_VMA").datepicker({
        firstDay: 1
    });
    $("#tablasAnexo1RR_UND").on("keypress", function (e) {
        var code = (e.which) ? e.which : e.keyCode;
        if (code == 8 || code == 46) { // backspace.
            return true;
        } else if (code >= 48 && code <= 57) { // is a number.
            return true;
        } else { // other keys.
            return false;
        }
    });
    $("#tablasAnexo2RR_UND").on("keypress", function (e) {
        var code = (e.which) ? e.which : e.keyCode;
        if (code == 8 || code == 46) {
            return true;
        } else if (code >= 48 && code <= 57) {
            return true;
        } else {
            return false;
        }
    });
    crearTablaAnexo1();
    crearTablaAnexo2();
    obtenerAnexosVma();
    $('#camposFacturar').hide();
    $("#txt_tipo_toma_muestraRR_VMA").val("2");
    $("#txt_tipo_toma_muestra_desc_desagueRR_VMA").val("MONITOREO INOPINADO");
}

function imprimirRegistroResultadosTomaMuestraUnd() {
    var idCorrDesagueIndustrialInspeccion = parseInt($("#idCorrDesagueIndustrialInspeccion").val());
    if (idCorrDesagueIndustrialInspeccion.length === 0) {
        setMensaje("#mensajeRRUND_Vma", "NO HAY INSPECCION UND QUE IMPRIMIR", 2);
        return;
    } else {
        setMensaje("#mensajeRRUND_Vma", "FORMATO TOMA DE MUESTRA IMPRESO CORRECTAMENTE", 2);
        $.download('imprimirRegistroResultadosTomaMuestraUnd.htm', 'filename=reporte&format=pdf&id_corr_desague_industrial_inspeccion=' + idCorrDesagueIndustrialInspeccion, "btnImprimirRI_VMA", "mensajeRRUND_Vma", "GENERANDO IMPRESION", "FORMATO TOMA DE MUESTRA IMPRESO CORRECTAMENTE", "TOMA DE MUESTRA");
    }
}

function crearTablaAnexo1() {
    var lastSel;
    var boo = false;
    var opciones = {
        datatype: "local",
        url: 'clientArray',
        editurl: 'clientArray',
        cellsubmit: 'clientArray',
        height: 'auto',
        width: '600',
        rowNum: 21,
        rowList: [20, 40],
        colNames: ['id', 'Parametro VMA', 'Resultado', 'Estado', 'Rango individual', 'valor rango', 'Factor ajuste', 'abreviatura', 'nameColumn'],
        colModel: [
            {name: 'id', index: 'id', width: 2, align: 'center', sorttype: "int", hidden: true, key: true},
            {name: 'parametroVma', index: 'id', width: 3, sorttype: "int", hidden: false, key: true},
            {name: 'resultado', index: 'resultado', width: 1, editable: true, align: 'center', sorttype: "int"},
            {name: 'estado', index: 'estado', width: 1, align: 'center'},
            {name: 'rangoIndividual', index: 'rangoIndividual', width: 1, sorttype: "int", hidden: false, align: 'center'},
            {name: 'nombreRango', index: 'nombreRango', width: 1, sorttype: "int", hidden: false, align: 'center'},
            {name: 'factor', index: 'factor', width: 1, sorttype: "int", hidden: false, align: 'center'},
            {name: 'abreviatura', index: 'abreviatura', width: 1, hidden: true, align: 'center'},
            {name: 'nameColumn', index: 'nameColumn', width: 1, sorttype: "int", hidden: true, align: 'center'}

        ],
        cellEdit: true,
        cellsubmit: "clientArray",
        onSelectRow: function (id) {
            if ((id && id !== lastSel) || !boo) {
                jQuery(tablaAnexo1).saveRow(lastSel, true, 'clientArray');
                jQuery(tablaAnexo1).editRow(id, true);
                boo = true;
                lastSel = id;
            }
        },
        afterSaveCell: function (rowid, cellname, value, iRow, iCol) {
            var rangoIndividual = parseFloat(jQuery(tablaAnexo1).jqGrid('getCell', rowid, 'rangoIndividual'));
            var resultado = parseFloat(jQuery(tablaAnexo1).jqGrid('getCell', rowid, 'resultado'));
            if (isNaN(resultado)) {
                jQuery(tablaAnexo1).jqGrid('setCell', rowid, 'estado', "POR EVALUAR", {
                    color: 'black', weightfont: 'bold', background: 'white'});
            } else if (resultado > rangoIndividual) {
                jQuery(tablaAnexo1).jqGrid('setCell', rowid, 'estado', "SUPERA", {
                    color: 'white', weightfont: 'bold', background: 'red'});
                verificarRango(rowid, resultado, jQuery(tablaAnexo1).jqGrid('getCell', rowid, 'id'));
            } else {
                jQuery(tablaAnexo1).jqGrid('setCell', rowid, 'estado', "NO SUPERA", {
                    color: 'white', weightfont: 'bold', background: 'green'});
                jQuery(tablaAnexo1).jqGrid('setCell', rowid, 'factor', ' ');
                jQuery(tablaAnexo1).jqGrid('setCell', rowid, 'nombreRango', ' ');
            }
            jQuery(tablaAnexo1).jqGrid();
            marcarCheckFacturacionRR();
        },
        viewrecords: true,
        grouping: true,
        pager: "#tablasAnexo1RR_UND",
        sortname: 'parametroVma',
        caption: "ANEXO 1"
    };
    tableToGrid(tablaAnexo1, opciones);
    //   $(tablaAnexo1).trigger('reloadGrid');
}

function crearTablaAnexo2() {
    var lastSel;
    var boo = false;
    var opciones = {
        datatype: "local",
        url: 'clientArray',
        editurl: 'clientArray',
        cellsubmit: 'clientArray',
        height: 'auto',
        width: '600',
        rowNum: 21,
        rowList: [20, 40],
        colNames: ['id', 'Parametro VMA', 'Resultado', 'Estado', 'Rango Individual', 'nameColumn'],
        colModel: [
            {name: 'id', index: 'id', width: 2, align: 'center', sorttype: "int", hidden: true, key: true},
            {name: 'parametroVma', index: 'id', width: 3, sorttype: "int", hidden: false, key: true},
            {name: 'resultado', index: 'resultado', width: 1, editable: true, align: 'center'},
            {name: 'estado', index: 'estado', width: 1, align: 'center'},
            {name: 'rangoIndividual', index: 'rangoIndividual', width: 1, sorttype: "int", hidden: true, align: 'center'},
            {name: 'nameColumn', index: 'nameColumn', width: 1, sorttype: "int", hidden: true, align: 'center'}
        ],
        cellEdit: true,
        cellsubmit: "clientArray",
        onSelectRow: function (id) {
            if ((id && id !== lastSel) || !boo) {
                jQuery(tablaAnexo2).saveRow(lastSel, true, 'clientArray');
                jQuery(tablaAnexo2).editRow(id, true);
                boo = true;
                lastSel = id;
            }
        },
        afterSaveCell: function (rowid, cellname, value, iRow, iCol) {
            var rangoIndividual = parseFloat(jQuery(tablaAnexo2).jqGrid('getCell', rowid, 'rangoIndividual'));
            var resultado = parseFloat(jQuery(tablaAnexo2).jqGrid('getCell', rowid, 'resultado'));

            if (isNaN(resultado)) {
                jQuery(tablaAnexo2).jqGrid('setCell', rowid, 'estado', "POR EVALUAR", {
                    color: 'black', weightfont: 'bold', background: 'white'});
            } else if (rowid == PARAMETROS_UND_GENERAL.ANEXO2_POTENCIAL_DE_HIDROGENO && !(isNaN(resultado))) { //caso unico para Potencial de Hidrogeno (pH) 9 mg/L
                console.log(rangoIndividual + "---" + resultado);
                if (resultado >= 6 && resultado <= 9) {
                    jQuery(tablaAnexo2).jqGrid('setCell', rowid, 'estado', "NO SUPERA", {
                        color: 'white', weightfont: 'bold', background: 'green'});
                } else {
                    jQuery(tablaAnexo2).jqGrid('setCell', rowid, 'estado', "SUPERA", {
                        color: 'white', weightfont: 'bold', background: 'red'});
                }
            } else if (rangoIndividual < resultado) {
                jQuery(tablaAnexo2).jqGrid('setCell', rowid, 'estado', "SUPERA", {
                    color: 'white', weightfont: 'bold', background: 'red'});
            } else {
                jQuery(tablaAnexo2).jqGrid('setCell', rowid, 'estado', "NO SUPERA", {
                    color: 'white', weightfont: 'bold', background: 'green'});
            }
            jQuery(tablaAnexo2).jqGrid();
            marcarCheckFacturacionRR();
        },
        viewrecords: true,
        grouping: true,
        pager: "#tablasAnexo2RR_UND",
        sortname: 'parametroVma',
        caption: "ANEXO 2"
    };
    tableToGrid(tablaAnexo2, opciones);
    //   $(tablaAnexo1).trigger('reloadGrid');
}

function verificarRango(fila, valor, id) {  //verificar
    for (var i in dataRangos) {
        if ((dataRangos[i].idCorrDesagueIndustrial) == id) {
            if (valor >= dataRangos[i].rangoMinimo && valor <= dataRangos[i].rangoMaximo) {
                jQuery(tablaAnexo1).jqGrid('setCell', fila, 'nombreRango', dataRangos[i].nombreRango);
                jQuery(tablaAnexo1).jqGrid('setCell', fila, 'factor', dataRangos[i].factorAjuste);
                jQuery(tablaAnexo1).jqGrid('setCell', fila, 'estado', "SUPERA", {
                    color: 'white', weightfont: 'bold', background: 'red'});
                break;
            } else if (valor >= dataRangos[i].rangoMinimo && valor <= dataRangos[i].rangoMaximo) {
                jQuery(tablaAnexo1).jqGrid('setCell', fila, 'nombreRango', dataRangos[i].factorAjuste);
                jQuery(tablaAnexo1).jqGrid('setCell', fila, 'factor', dataRangos[i].factorAjuste);
                jQuery(tablaAnexo1).jqGrid('setCell', fila, 'estado', "SUPERA", {
                    color: 'white', weightfont: 'bold', background: 'red'});
                break;
            } else if (valor >= dataRangos[i].rangoMinimo && valor <= dataRangos[i].rangoMaximo) {
                jQuery(tablaAnexo1).jqGrid('setCell', fila, 'nombreRango', dataRangos[i].nombreRango);
                jQuery(tablaAnexo1).jqGrid('setCell', fila, 'factor', dataRangos[i].factorAjuste);
                jQuery(tablaAnexo1).jqGrid('setCell', fila, 'estado', "SUPERA", {
                    color: 'white', weightfont: 'bold', background: 'red'});
                break;
            } else if (valor >= dataRangos[i].rangoMinimo && valor <= dataRangos[i].rangoMaximo) {
                jQuery(tablaAnexo1).jqGrid('setCell', fila, 'nombreRango', dataRangos[i].nombreRango);
                jQuery(tablaAnexo1).jqGrid('setCell', fila, 'factor', dataRangos[i].factorAjuste);
                jQuery(tablaAnexo1).jqGrid('setCell', fila, 'estado', "SUPERA", {
                    color: 'white', weightfont: 'bold', background: 'red'});
                break;
            } else if (parseFloat(valor) < parseFloat(dataRangos[i].rangoMinimo)) {
                jQuery(tablaAnexo1).jqGrid('setCell', fila, 'estado', "NO SUPERA", {
                    color: 'white', weightfont: 'bold', background: 'green'});
                jQuery(tablaAnexo1).jqGrid('setCell', fila, 'nombreRango', " ");
                jQuery(tablaAnexo1).jqGrid('setCell', fila, 'factor', " ");
                break;
            } else if (valor == 0) {
                jQuery(tablaAnexo1).jqGrid('setCell', fila, 'estado', "NO SUPERA", {
                    color: 'white', weightfont: 'bold', background: 'green'});
                jQuery(tablaAnexo1).jqGrid('setCell', fila, 'nombreRango', " ");
                jQuery(tablaAnexo1).jqGrid('setCell', fila, 'factor', " ");
                break;
            }
        }
        ;
    }
}


function cambiarTituloVentana(resultado) {
    $("#activarVentanaMuestra").show();
    if (resultado == "4") {
        $('#titulo_ventana').html("RESULTADOS DE LA TOMA DE MUESTRA DE PARTE");
        $("#txtLaboratorioAcreditadoRR_VMA").val("");
        $('#muestreo_inopinado').hide();
        $("#txt_tipo_toma_muestraRR_VMA").val("4");
        $("#txt_tipo_toma_muestra_desc_desagueRR_VMA").val("MUESTREO DE PARTE");
    } else {
        $('#titulo_ventana').html("RESULTADOS DE LA TOMA DE MUESTRA INOPINADA");
        $('#muestreo_inopinado').show();
        $("#txt_tipo_toma_muestraRR_VMA").val("2");
        $("#txt_tipo_toma_muestra_desc_desagueRR_VMA").val("MONITOREO INOPINADO");
    }
}

function validar_anexo(anexo) {
    var data = jQuery(anexo).getRowData();
    var mensaje = "";
    var seguir = false;
    for (var i in data) {
        if (data[i].estado == "POR EVALUAR") {
            $("#mensajeResultadoRR_VMA").html("<span class='lbFracaso'>DEBE COMPLETAR LOS DATOS DEL " + ((anexo == "#tablasAnexo1RR_UND") ? "ANEXO 1" : "ANEXO 2") + "</span>");
            seguir = false;
            break;
        } else {
            seguir = true;
            $("#mensajeResultadoRR_VMA").html("");
        }
    }
    return seguir;
}

function buscarUsuarioPotencialRR_VMA() {
    ajaxGeneral("verificarUsuarioPotencialVMA.htm", {
        idCorrUsuarioPotencial: $("#txtIdCorrUND_VMA").val(),
        idEstadoUsuarioPotencial: 4
    },
            function () {
                $("#btnBuscarUND_VMA").blur();
                $("#btnBuscarUND_VMA").button('option', 'disabled', true);
                setMensaje("#mensajeRRUND_Vma", "BUSCANDO...", 1);
            }, function (datare) {
        ejecutarSuccessDefault(datare,
                function (mensaje, datare) {
                    var data = JSON.parse(datare);
                    if (data.idEstadoUsuarioVma == ESTADO_USUARIO_POTENCIAL_VMA.UND_REGISTRADO || data.idEstadoUsuarioVma == ESTADO_USUARIO_POTENCIAL_VMA.MONITOREADO) {
                        $("#mensajeRRUND_Vma").html(mensaje);
                        $("#btnBuscarUND_VMA").button('option', 'disabled', true);
                        llenarDatosRegistroResultadosRR(data);
                        adco("#txt_tipo_toma_muestraRR_VMA", true);
                        $("#btnGuardarRR_VMA").button('option', 'disabled', false);
                    } else {
                        limpiarCamposRR_VMA();
                        setMensaje("#mensajeRRUND_Vma", "NO SE PUEDEN REGISTRAR LOS RESULTADOS UND NUMERO " + $("#txtIdCorrUND_VMA").val() + " PORQUE SU ESTADO ES: " + data.descEstadoUsuarioVma, 3);
                        //$("#activarVentanaMuestra").hide();
                    }

                }, function (mensaje) {
            limpiarCamposRR_VMA();
            $("#mensajeRRUND_Vma").html(mensaje);
        }, function (mensaje) {
            limpiarCamposRR_VMA();
            $("#mensajeRRUND_Vma").html(mensaje);

        });
    },
            function (jqXHR, textStatus, mensaje) {
                $("#mensajeRRUND_Vma").html(mensaje);
            },
            function () {
                // $("#btnBuscarUND_VMA").button("option", "disabled", false);
            });
}

function guardarInspeccionDesagueIndustrialNeo() {
    var data = {
        idCorrUsuarioPotencialUnd: $("#idCorrUsuarioPotencialUnd").val(),
        numInscripcion: $("#lblSuministroRR_VMA").val(),
        idTipoTomaMuestra: $("#txt_tipo_toma_muestraRR_VMA").val(),
        laboratorioAcreditado: $("#txtLaboratorioAcreditadoRR_VMA").val(),
        fechaInspeccion: $("#txtFechaMuestraRR_VMA").val(),
        horaInspeccion: $("#txtHoraInspeccionRR_VMA").val(),
        fechaComunicacionResultados: $("#txtFechaComunicacionResultadosRR_VMA").val(),
        numInformeEnsayo: $("#txtNumInformeEnsayoRR_VMA").val(),
        costoInspeccionInopinada: ($("#txt_tipo_toma_muestraRR_VMA").val() == "2" ? ($("#txtCostoInsInopinadaRR_VMA").val()) : 0.00),
        anexo1: JSON.stringify(obtenerDataAnexoParaRegistro(tablaAnexo1)),
        anexo2: JSON.stringify(obtenerDataAnexoParaRegistro(tablaAnexo2)),
        facturarInmediato: valch("#chkFacturarInmediatoRR_VMA"),
        excedeAnexo1: valch("#chkExcedeA1RR_VMA"),
        excedeAnexo2: valch("#chkExcedeA2RR_VMA")

    };
    ajaxGeneral("guardarInspeccionDesagueIndustrialNeo.htm", data, function () {
        $("#mensajeRRUND_Vma").html("<span class='lbinfo'>GUARDANDO INSPECCION DE DESAGUE INDUSTRIAL...</span>");
        $("#btnGuardarRR_VMA").button("option", "disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            $("#mensajeRRUND_Vma").html("<span class='lbFracaso'>" + msg + "</span>");
            $("#btnGuardarRR_VMA").button("option", "disabled", true);
            var inspeccion = JSON.parse(data);
            $("#idCorrDesagueIndustrialInspeccion").val(inspeccion.idInspeccion);
            $("#btnImprimirRR_VMA").button('option', 'disabled', false);

            gotoHead();
        }, function (msg) {
            $("#mensajeRRUND_Vma").html(msg);
            $("#btnGuardarRR_VMA").button("option", "disabled", false);
            // gotoHead();
        }, function (msg) {
            $("#mensajeRRUND_Vma").html(msg);
            $("#btnGuardarRR_VMA").button("option", "disabled", false);
            //gotoHead()
        });
    }, function () {}, function () {});
}

function obtenerDataAnexoParaRegistro(anexo) {
    var tabla = $(anexo).getRowData();
    var datos = [];
    for (var i in tabla) {
        var obj = {};
        if (tabla[i].estado != "POR EVALUAR") {
            obj.id = tabla[i].id;
            obj.resultado = tabla[i].resultado;
            obj.nameColumn = tabla[i].nameColumn;
            datos.push(obj);
        } else if (anexo == "#tablasAnexo2RR_UND") {
            obj.id = tabla[i].id;
            obj.resultado = 0;
            obj.nameColumn = tabla[i].nameColumn;
            datos.push(obj);
        }
    }
    return datos;
}

function marcarCheckFacturacionRR() {
    console.log('entro');
    $("#camposFacturar").show();
    var anexo1 = jQuery(tablaAnexo1).getRowData();
    for (var i in anexo1) {
        if (anexo1[i].estado == "SUPERA") {
            mdch("#chkFacturarRR_VMA", true);
            mdch("#chkExcedeA1RR_VMA", true);
            $('#facturar').show();
            $('#facturar_inmediato').show();
            $("#excede1").show();
            break;
        } else {
            jQuery(tablaAnexo1).jqGrid('setCell', i, 'nombreRango', "");
            jQuery(tablaAnexo1).jqGrid('setCell', i, 'factor', "");
            mdch("#chkFacturarRR_VMA", false);
            mdch("#chkExcedeA1RR_VMA", false);
            mdch("#chkFacturarInmediatoRR_VMA", false);
            $("#excede1").hide();
            $('#facturar').hide();
            $('#facturar_inmediato').hide();
        }
    }
    var anexo2 = jQuery(tablaAnexo2).getRowData();
    for (var i in anexo2) {
        if (anexo2[i].estado == "SUPERA") {
            mdch("#chkExcedeA2RR_VMA", true);
            $("#excede2").show();
            break;
        } else {
            mdch("#chkExcedeA2RR_VMA", false);
            $("#excede2").hide();
        }
    }
}

function obtenerAnexosVma() {
    ajaxGeneral("obtenerAnexosDesagueIndustrialVMA.htm", {
        valor: 1
    },
            function () {
                setMensaje("#mensajeResultadoRR_VMA", "Obteniendo anexos...", 1);
            }, function (datare) {
        ejecutarSuccessDefault(datare,
                function (mensaje, datare) {
                    dataAnexos = JSON.parse(datare);
                    dataRangos = dataAnexos.listaRangos;
                    llenarTablaAnexo(dataAnexos);
                    setMensaje("#mensajeResultadoRR_VMA", "SE CARGARON LOS ANEXOS CORRECTAMENTE", 2);
                }, function (mensaje) {
            $("#mensajeResultadoRR_VMA").html(mensaje);
        }, function (mensaje) {
            $("#mensajeResultadoRR_VMA").html(mensaje);
        });
    },
            function (jqXHR, textStatus, mensaje) {
                $("#mensajeRRUND_Vma").html(mensaje);
            },
            function () {
                // $("#btnBuscarUND_VMA").button("option", "disabled", false);
            });
}

function llenarTablaAnexo(data) {
    $(tablaAnexo1).clearGridData();
    $(tablaAnexo2).clearGridData();
    var data_de_anexo1 = [];
    var data_de_anexo2 = [];
    var lista1 = data.listaAnexo1;
    var lista2 = data.listaAnexo2;
    for (var i in lista1) {
        var obj1 = new Object();
        obj1.id = lista1[i].idCorrDesagueIndustrial;
        obj1.parametroVma = lista1[i].descripcion + " (" + lista1[i].abreviatura + ")" + lista1[i].valorMaximoTolerable + " mg/L";
        obj1.rangoIndividual = lista1[i].valorMaximoTolerable;
        obj1.estado = "POR EVALUAR";
        //  obj1.resultado = "0";
        obj1.nameColumn = lista1[i].nameColumn;
        obj1.abreviatura = lista1[i].abreviatura;
        data_de_anexo1.push(obj1);
    }

    $(tablaAnexo1).setDataJQrid(data_de_anexo1);
    for (var i in lista2) {
        var obj2 = new Object();
        obj2.id = lista2[i].idCorrDesagueIndustrial;
        if (lista2[i].idCorrDesagueIndustrial == PARAMETROS_UND_GENERAL.ANEXO2_TEMPERATURA) {
            obj2.parametroVma = lista2[i].descripcion + " (" + lista2[i].abreviatura + ") <" + lista2[i].valorMaximoTolerable;
        } else if (lista2[i].idCorrDesagueIndustrial == PARAMETROS_UND_GENERAL.ANEXO2_POTENCIAL_DE_HIDROGENO) {
            obj2.parametroVma = lista2[i].descripcion + " (" + lista2[i].abreviatura + ") 6 - 9 ";
        } else {
            obj2.parametroVma = lista2[i].descripcion + " (" + lista2[i].abreviatura + ") " + lista2[i].valorMaximoTolerable + " mg/L";
        }
        obj2.rangoIndividual = lista2[i].valorMaximoTolerable;
        obj2.estado = "POR EVALUAR";
//        obj2.resultado = "0";
        obj2.nameColumn = lista2[i].nameColumn;
        data_de_anexo2.push(obj2);
    }

    $(tablaAnexo2).setDataJQrid(data_de_anexo2);
}


function llenarDatosRegistroResultadosRR(datos) {
    $("#idCorrUsuarioPotencialUnd").val(datos.idCorrUsuarioPotencialVMA);
    $("#lblSuministroRR_VMA").val(datos.numInscripcion);
    $("#lblCategoriaRR_VMA").val(datos.descCategoria);
    $("#lblTitularRR_VMA").val(datos.titular);
    $("#lblDireccionRR_VMA").val(datos.direccion);
    $("#lblCiiuRR_VMA").val(datos.codCiiu + "-" + datos.descCiiu);
    $("#lblDescEstadoUndRR_VMA").val(datos.descEstadoUsuarioVma);
    if ((datos.ultimaInspeccionDesagueIndustrialTO) != null) {
        var historioAnexo = datos.ultimaInspeccionDesagueIndustrialTO;
        var tabla = $(tablaAnexo1).getRowData();
        cambiarTituloVentana(historioAnexo.idTipoTomaMuestra);
        $("#txtFechaMuestraRR_VMA").val(historioAnexo.fechaInspeccion);
        $("#txtHoraInspeccionRR_VMA").val(historioAnexo.horaInspeccion);
        $("#txtFechaComunicacionResultadosRR_VMA").val(historioAnexo.fechaComunicacionResultados);
        $("#txtNumInformeEnsayoRR_VMA").val(historioAnexo.numInformeEnsayo);
        for (var i in tabla) {
            var rangoIndividual = parseFloat(jQuery(tablaAnexo1).jqGrid('getCell', tabla[i].id, 'rangoIndividual'));
            if (tabla[i].abreviatura == 'DBO') {
                jQuery(tablaAnexo1).jqGrid('setCell', tabla[i].id, 'resultado', historioAnexo.dbo);
                verificarRango(tabla[i].id, historioAnexo.dbo, tabla[i].id);
            } else if (tabla[i].abreviatura == 'DQO') {
                jQuery(tablaAnexo1).jqGrid('setCell', tabla[i].id, 'resultado', historioAnexo.dqo);
                verificarRango(tabla[i].id, historioAnexo.dqo, tabla[i].id);
            } else if (tabla[i].abreviatura == 'SST') {
                jQuery(tablaAnexo1).jqGrid('setCell', tabla[i].id, 'resultado', historioAnexo.sst);
                verificarRango(tabla[i].id, historioAnexo.sst, tabla[i].id);
            } else if (tabla[i].abreviatura == 'AyG') {
                jQuery(tablaAnexo1).jqGrid('setCell', tabla[i].id, 'resultado', historioAnexo.ayg);
                verificarRango(tabla[i].id, historioAnexo.ayg, tabla[i].id);
            }
        }
    }
    marcarCheckFacturacionRR();
}

function limpiarCamposRR_VMA() {
    $("#txtFechaMuestraRR_VMA").val("");
    $("#txtNumInformeEnsayoRR_VMA").val("");
    $("#txtLaboratorioAcreditadoRR_VMA").val("");
    $("#txtIdCorrUND_VMA").val("");
    $("#txt_tipo_toma_muestraRR_VMA").val("");
    $("#txtHoraInspeccionRR_VMA").val("");
    $("#txt_tipo_toma_muestra_desc_desagueRR_VMA").val("");
    mdch("#chkFacturarRR_VMA", false);
    mdch("#chkFacturarInmediatoRR_VMA", false);
    adco("#txt_tipo_toma_muestraRR_VMA", true);
    $(".txtRR").val('');
    $("#camposFacturar").hide();
    $(tablaAnexo1).clearGridData();
    $(tablaAnexo2).clearGridData();
    setMensaje("#mensajeRRUND_Vma", "INGRESE EL NUMERO DE UND A CONSULTAR", 1);
    setMensaje("#mensajeResultadoRR_VMA", "SE CARGARON LOS ANEXOS CORRECTAMENTE", 2);
    llenarTablaAnexo(dataAnexos);
    $("#txt_tipo_toma_muestraRR_VMA").val("2");
    $("#txt_tipo_toma_muestra_desc_desagueRR_VMA").val("MONITOREO INOPINADO");
    gotoHead();
}

function completaValoresRRVMA(arrComponentes) {
    arrayComponentes_RRVMA = [];
    arrayChecks_cat = [];
    for (var i in arrComponentes) {
        switch (arrComponentes[i]) {
            case 0:
                arrayComponentes_RRVMA = arrayComponentes_RRVMA.concat([{
                        "id": "#txtCostoInsInopinadaRR_VMA",
                        "descripcion": "COSTO_INS_INOPINADA",
                        "tipoDato": TIPO_DATO.LONG,
                        "key": "txtCostoInsInopinadaRR_VMA"
                    }]);
                break;
            case 1:
                arrayComponentes_RRVMA = arrayComponentes_RRVMA.concat([{
                        "id": "#txtLaboratorioAcreditadoRR_VMA",
                        "descripcion": "LABORATORIO_ACREDITADO",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "txtLaboratorioAcreditadoRR_VMA"
                    }]);
                break;
            case 2:
                arrayComponentes_RRVMA = arrayComponentes_RRVMA.concat([{
                        "id": "#txtFechaMuestraRR_VMA",
                        "descripcion": "FECHA_MUESTRA",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "txtFechaMuestraRR_VMA"
                    }]);
                break;
            case 3:
                arrayComponentes_RRVMA = arrayComponentes_RRVMA.concat([{
                        "id": "#txtHoraInspeccionRR_VMA",
                        "descripcion": "HORA_INSPECCION",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "txtHoraInspeccionRR_VMA"
                    }]);
                break;
            case 4:
                arrayComponentes_RRVMA = arrayComponentes_RRVMA.concat([{
                        "id": "#txtFechaComunicacionResultadosRR_VMA",
                        "descripcion": "FECHA_COMUNICACION_RESULTADOS",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "txtFechaComunicacionResultadosRR_VMA"
                    }]);
                break;
            case 5:
                arrayComponentes_RRVMA = arrayComponentes_RRVMA.concat([{
                        "id": "#txtNumInformeEnsayoRR_VMA",
                        "descripcion": "NUM_INFORME_ENSAYO",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "txtNumInformeEnsayoRR_VMA"
                    }]);
                break;
        }
    }
}