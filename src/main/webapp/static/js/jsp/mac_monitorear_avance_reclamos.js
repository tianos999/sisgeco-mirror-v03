var tipoBusqueda_MAR_Mac = 0;
var checkboxMarcadoTodasAreas_MAR_Mac = false;
function inicializar_mac_monitorear_avance_reclamos(idArea) {
    crearComponentesMAR_Mac();
    asignarEventosMAR_Mac();
    iniciarMAR_Mac();
    autoSeleccionaProvinciaDistrito_MAR_Mac(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvincia_MAR_Mac", "#txtDescProvincia_MAR_Mac", "#txtIdDistrito_MAR_Mac", "#txtDescDistrito_MAR_Mac", "#txtFechaInicial_MAR_Mac", null, null, true);
    $("#txtFechaInicial_MAR_Mac").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        //maxDate: fechaActual
        onSelect: function () {
            $("#txtFechaFinal_MAR_Mac").datepicker("option", "minDate", $("#txtFechaInicial_MAR_Mac").val());
            setTimeout(function () {
                $("#txtFechaFinal_MAR_Mac").focus();
            }, 100);
        }
    });
    $("#txtFechaFinal_MAR_Mac").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy'
    });
    saltoSiguiente("#txtFechaFinal_MAR_Mac", "#btnBuscarTodosMAR_Mac");
    var estadoProblema = [{
            id: "0",
            descripcion: "TODOS"
        }, {
            id: "1",
            descripcion: "PENDIENTES"
        }, {
            id: "2",
            descripcion: "CON CONFORMIDAD"
        }];
    saltoSiguiente("#txtFechaFinal_MAR_Mac", "#txtIdEstadoAtencionProb_Mar_Mac");
    //cargaDataAutoComp(estadoProblema, "#txtIdEstadoAtencionProb_Mar_Mac", "#txtDescEstadoAtencionProb_Mar_Mac", "#btnBuscarTodosMAR_Mac", null, 1);
    cargaDataAutoComp(listaEstadoProblema, "#txtIdEstadoAtencionProb_Mar_Mac", "#txtDescEstadoAtencionProb_Mar_Mac", "#btnBuscarTodosMAR_Mac", null, 1);
    if (checkboxMarcadoTodasAreas_MAR_Mac) {
        mdch("#chkBuscarTodasAreasMAR_MAc", true);
    } else {
        mdch("#chkBuscarTodasAreasMAR_MAc", false);
    }
    if ($("#txtHIdProvinciaMAR_Mac").val() != "" && $("#txtHIdDistritoMAR_Mac").val() != "") {
        var tipoDoc = getTipoDocMAR_Mac();
        var idArea = getIdAreaMAR_Mac();
        if (tipoBusqueda_MAR_Mac == 1) {
            $("#txtNumSolMAS_Com").val($("#txtHnumSolMAS_Com").val());
            buscarDocPen_Mac($("#txtHNumDocMAR_Mac").val(), tipoDoc, idArea, 0, 0, "", "", valch("#chkBuscarTodasAreasMAR_MAc"));
        } else if (tipoBusqueda_MAR_Mac == 2) {
            $("#txtNumSolMAS_Com").val("");
            buscarDocPen_Mac(-1, tipoDoc, idArea, $("#txtHIdProvinciaMAR_Mac").val(), $("#txtHIdDistritoMAR_Mac").val(), $("#txtHfechaInicialMAR_Mac").val(), $("#txtHfechaFinalMAR_Mac").val(), valch("#chkBuscarTodasAreasMAR_MAc"));
        }
        $("#txtIdProvincia_MAR_Mac").val($("#txtHIdProvinciaMAR_Mac").val());
        $("#txtDescProvincia_MAR_Mac").val($("#txtHdescProvinciaMAR_Mac").val());
        $("#txtIdDistrito_MAR_Mac").val($("#txtHIdDistritoMAR_Mac").val());
        $("#txtDescDistrito_MAR_Mac").val($("#txtHdescDistritoMAR_Mac").val());
        $("#txtFechaInicial_MAR_Mac").val($("#txtHfechaInicialMAR_Mac").val());
        $("#txtFechaFinal_MAR_Mac").val($("#txtHfechaFinalMAR_Mac").val());

    }
}
function autoSeleccionaProvinciaDistrito_MAR_Mac(listaProvincias, usuarioProvincia, usuarioDistrito, idCompProv, descCompProv, idCompDist,
        descCompDist, idCompSiguiente, opcParaFuncionDistrito, componentes, booTodos) {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: idCompProv, //"#txtIdProvinciaRep_Cat",
        descCompProvincia: descCompProv, //"#txtDescProvinciaRep_Cat",
        idCompDistrito: idCompDist, //"#txtIdDistritoRep_Cat",        
        descCompDistrito: descCompDist, //"#txtDescDistritoRep_Cat",
        idCompSiguiente: idCompSiguiente,
        //opcParaDistrito ---> 1: Caso General en la Mayoria de casos de reportes, 2: Caso Rango Inicial Rep. 1,  3: Caso Rango Final Rep. 1
        //funcionDistrito: opcParaFuncionDistrito === '1' ? funcionAutoCompDistrito_CatReportes : opcParaFuncionDistrito === '2' ? funcionAutoCompDistrito_CatReportesRI : /*opcParaFuncionDistrito==='3'?funcionAutoCompDistrito_CatReportesRF:*/null,
        componentes: componentes,
        booTodos: booTodos
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function crearComponentesMAR_Mac() {
    $("#btnBuscarMAR_Mac").button();
    $("#btnBuscarTodosMAR_Mac").button();
    $("#btnImprimirMAR_Mac").button();
    estilizaBoton("#btnBuscarMAR_Mac", BTN.BUSCAR);
    estilizaBoton("#btnBuscarTodosMAR_Mac", BTN.BUSCAR);
    estilizaBoton("#btnImprimirMAR_Mac", BTN.IMPRIMIR);
    crearTablaMAR_Mac("#listDocsPen_Mac", "#plistDocsPen_Mac")
//    crearTablaMAR_Mac("#listSolPen_Com","#plistSolPen_Com");
}

function iniciarMAR_Mac() {
    var numDoc = $("#txtHNumDocMAR_Mac").val();
    var tipDoc = Number($("#txtHTipDocMAR_Mac").val());
    var todos = $("#txtHTodosMAR_Mac").val() == "true";
    if (numDoc.length == 0) {
        $('#txtNumMAR_Mac').focus();
        mdch("#rdoProblemaMAR_Mac", true);
        $("#rdoProblemaMAR_Mac").click();
        adcoui("#btnImprimirMAR_Mac",false);
        adco("#chkExcelMAR_Mac",false);
    } else {
        setTipoDocMAR_Mac(tipDoc);
        if (todos) {
            $("#btnBuscarTodosMAR_Mac").click();
        } else {
            $("#txtNumMAR_Mac").val(numDoc);
            $("#btnBuscarMAR_Mac").click();
        }
    }
}

function asignarEventosMAR_Mac() {
    saltoSiguiente("#txtNumMAR_Mac", "#btnBuscarMAR_Mac", 'num');
    $("#btnBuscarMAR_Mac").click(function () {
        var numDoc = $.trim($('#txtNumMAR_Mac').val());
        if (!isNumeric($.trim(numDoc))) {
            $("#txtNumMAR_Mac").val("");
            setMensaje("#mensajeMAR_Mac", "INGRESAR UN N&Uacute;MERO DE DOCUMENTO", 3);
            $("#txtNumMAR_Mac").focus();
            return;
        }
        var tipoDoc = getTipoDocMAR_Mac();
        var idArea = getIdAreaMAR_Mac();
        tipoBusqueda_MAR_Mac = 1;
        buscarDocPen_Mac(numDoc, tipoDoc, idArea, 0, 0, "", "",  $("#txtIdEstadoAtencionProb_Mar_Mac").val(), valch("#chkBuscarTodasAreasMAR_MAc"));//solo usa num Doc, tipoDoc e idArea
    });
    $("#btnImprimirMAR_Mac").click(function (){
        imprimirMonitoreoReclamosMAR_Mac();
    });

    $("#btnBuscarTodosMAR_Mac").click(function () {
        var tipoDoc = getTipoDocMAR_Mac();
        var idArea = getIdAreaMAR_Mac();
        var idProvincia = $("#txtIdProvincia_MAR_Mac").val();
        var idDistrito = $("#txtIdDistrito_MAR_Mac").val();
        var fechaInicial = $("#txtFechaInicial_MAR_Mac").val();
        var fechaFinal = $("#txtFechaFinal_MAR_Mac").val();
        var estadoProblema = $("#txtIdEstadoAtencionProb_Mar_Mac").val();
        tipoBusqueda_MAR_Mac = 2;
        ///
        var campos = [
            {
                id: "#txtIdProvincia_MAR_Mac",
                descripcion: "PROVINCIA"
            },
            {
                id: "#txtIdDistrito_MAR_Mac",
                descripcion: "DISTRITO"
            }
        ];
        var mensaje;
        
        if ($("#rdoProblemaMAR_Mac").is("::checked")) {
            var campoProblema = [
                {
                    id: "#txtIdProvincia_MAR_Mac",
                    descripcion: "PROVINCIA"
                },
                {
                    id: "#txtIdDistrito_MAR_Mac",
                    descripcion: "DISTRITO"
                },
                {
                    id:"#txtIdEstadoAtencionProb_Mar_Mac",
                    descripcion:"ESTADO"
                }
            ];
            mensaje = evaluarCamposVacios(campoProblema);
        } else {
            mensaje = evaluarCamposVacios(campos);
        }
        
        
        if ($.trim(mensaje).length != 0) {
            $("#mensajeMAR_Mac").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
            //$("#txtDesc_mantCCPD_Cal").focus();
        } else {
            buscarDocPen_Mac(-1, tipoDoc, idArea, idProvincia, idDistrito, fechaInicial, fechaFinal, estadoProblema, valch("#chkBuscarTodasAreasMAR_MAc"));
        }
        ///

    });
    $("#rdoReclamoMAR_Mac").click(function () {
        $("#listDocsPen_Mac").jqGrid('setCaption', 'Reclamos Pendientes');
        $("#txtNumMAR_Mac").focus();
        limpiarEstado();
        buscaEscogeDocumento({
            input: "#txtNumMAR_Mac",
            btn: "#btnBuscarMAR_Mac",
            tipo: TIPO_DOC_BED.RECLAMO
        });
    });
    $("#rdoReconsideracionMAR_Mac").click(function () {
        $("#listDocsPen_Mac").jqGrid('setCaption', 'Reconsideraciones Pendientes');
        $("#txtNumMAR_Mac").focus();
        limpiarEstado();
        buscaEscogeDocumento({
            input: "#txtNumMAR_Mac",
            btn: "#btnBuscarMAR_Mac",
            tipo: TIPO_DOC_BED.RECONSIDERACION
        });
    });
    $("#rdoApelacionMAR_Mac").click(function () {
        $("#listDocsPen_Mac").jqGrid('setCaption', 'Apelaciones Pendientes');
        $("#txtNumMAR_Mac").focus();
        limpiarEstado();
        buscaEscogeDocumento({
            input: "#txtNumMAR_Mac",
            btn: "#btnBuscarMAR_Mac",
            tipo: TIPO_DOC_BED.APELACION
        });
    });
    $("#rdoProblemaMAR_Mac").click(function () {
        $("#listDocsPen_Mac").jqGrid('setCaption', 'Problemas Pendientes');
        $("#txtNumMAR_Mac").focus();
        $("#idEstadoProblema").show();
        $("#idEstadoProblema2").show();
        buscaEscogeDocumento({
            input: "#txtNumMAR_Mac",
            btn: "#btnBuscarMAR_Mac",
            tipo: TIPO_DOC_BED.PROBLEMA
        });
    });
}

function limpiarEstado() {
    $("#idEstadoProblema").hide();
    $("#idEstadoProblema2").hide();
    $("#txtDescEstadoAtencionProb_Mar_Mac").val('');
    $("#txtIdEstadoAtencionProb_Mar_Mac").val('');

}

function getTipoDocMAR_Mac() {
    if (valch("#rdoReclamoMAR_Mac") === true) {
        return 0;
    } else if (valch("#rdoReconsideracionMAR_Mac") === true) {
        return 1;
    } else if (valch("#rdoApelacionMAR_Mac") === true) {
        return 2;
    } else if (valch("#rdoProblemaMAR_Mac") === true) {
        return 3;
    } else {
        throw "ELEGIR TIPO DE DOCUMENTO";
    }
}

function setTipoDocMAR_Mac(tipDoc) {
    if (tipDoc == 0) {
        mdch("#rdoReclamoMAR_Mac", true);
    } else if (tipDoc == 1) {
        mdch("#rdoReconsideracionMAR_Mac", true);
    } else if (tipDoc == 2) {
        mdch("#rdoApelacionMAR_Mac", true);
    } else if (tipDoc == 3) {
        mdch("#rdoProblemaMAR_Mac", true);
    } else {
        throw "ERROR AL REGRESAR";
    }
}

function siguienteMAR_Mac(numDoc, tipoDoc) {
    checkboxMarcadoTodasAreas_MAR_Mac = valch("#chkBuscarTodasAreasMAR_MAc");
    cargaDinamicoComercial($("#txtHFlujoMAR_Mac").val(), "accionCargaReclamoRecorrido", "#divPadreMAR_Mac", {
        numDoc: numDoc,
        idTipoDoc: tipoDoc,
        idArea: getIdAreaMAR_Mac(),
        todos: $("#listDocsPen_Mac").getRowData().length > 1,
        idProvincia: $("#txtIdProvincia_MAR_Mac").val(),
        descProvincia: $("#txtDescProvincia_MAR_Mac").val(),
        idDistrito: $("#txtIdDistrito_MAR_Mac").val(),
        descDistrito: $("#txtDescDistrito_MAR_Mac").val(),
        fechaInicial: $("#txtFechaInicial_MAR_Mac").val(),
        fechaFinal: $("#txtFechaFinal_MAR_Mac").val()
    });
}

function getIdAreaMAR_Mac() {
    return $("#txtHIdAreaMAR_Mac").val();
}

function atenderMAR_Mac(numDoc, tipoDoc) {
    var idArea = getIdAreaMAR_Mac();
    var accion = "";
    var titulo = "";
    var botonBuscarDoc = "";
    var textNumDoc = "";
    globalReconsideracionAtender = null;
    globalReclamoAtender = null;
    globalApelacionAtender = null;
    globalProblemaAtender = null;
    switch (tipoDoc) {
        case 0:
            accion = "accionDerivarReclamos";
            titulo = "DERIVAR RECLAMOS";
            botonBuscarDoc = "#btnBuscarReclamoAR_Mac";
            textNumDoc = "#txtNumReclamoBuscarAR_Mac";
            globalReclamoAtender = numDoc;
            break;
        case 1:
            accion = "accionDerivarRecursoReconsideracion";
            titulo = "DERIVAR RECONSIDERACION";
            botonBuscarDoc = "#btnBuscarReconsideracionARR_Mac";
            textNumDoc = "#txtNumReconsideracionBuscarARR_Mac";
            globalReconsideracionAtender = numDoc;
            break;
        case 2:
            accion = "accionDerivarRecursoApelacion";
            titulo = "DERIVAR APELACION";
            botonBuscarDoc = "#btnBuscarApelacionARA_Mac";
            textNumDoc = "#txtNumApelacionBuscarARA_Mac";
            globalApelacionAtender = numDoc;
            break;
        case 3:
            accion = "accionDerivarProblemas";
            titulo = "DERIVAR PROBLEMAS";
            botonBuscarDoc = "#btnBuscarProblemaAPR_Mac";
            textNumDoc = "#txtNumProblemaBuscarAPR_Mac";
            globalProblemaAtender = numDoc;
            break;
        default:
            break;
    }

    if (!crearTabNuevo(accion, titulo, idArea)) {
        var arr = $("a:contains(" + titulo + ")");
        if (arr !== undefined && arr != null && arr.length != 0) {
            $(textNumDoc).val(numDoc);
            setTimeout(function () {
                $(botonBuscarDoc).click();
            }, T_SMALL);
            $(arr[0]).click();
        }
    }
}

function imprimirMonitoreoReclamosMAR_Mac() {
    var numDoc;
    var tipoDoc = getTipoDocMAR_Mac();
    var idAreaSig = getIdAreaMAR_Mac();
    var idProvincia;
    var idDistrito;
    var fechaInicial;
    var fechaFinal;
    var todos;
    var estadoProblema;
    if (tipoBusqueda_MAR_Mac == 1) {
        numDoc = $("#txtNumMAR_Mac").val();
        idProvincia = 0;
        idDistrito = 0;
        fechaInicial = "";
        fechaFinal = "";
        todos = valch("#chkBuscarTodasAreasMAR_MAc");
        estadoProblema = $("#txtIdEstadoAtencionProb_Mar_Mac").val();
    } else if (tipoBusqueda_MAR_Mac == 2) {
        numDoc = -1;
        idProvincia = $("#txtIdProvincia_MAR_Mac").val();
        idDistrito = $("#txtIdDistrito_MAR_Mac").val();
        fechaInicial = $("#txtFechaInicial_MAR_Mac").val();
        fechaFinal = $("#txtFechaFinal_MAR_Mac").val();
        todos = valch("#chkBuscarTodasAreasMAR_MAc");
        estadoProblema = $("#txtIdEstadoAtencionProb_Mar_Mac").val();
    }
    $.download('imprimirMonitoreoReclamos.htm', 'filename=reporte&format=' + (valch("#chkExcelMAR_Mac") ? "xls" : "pdf") + '&numDoc=' + numDoc + '&tipoDoc=' + tipoDoc + '&idAreaSig=' + idAreaSig +
            "&idProvincia=" + idProvincia + "&idDistrito=" + idDistrito + "&fechaInicial=" + fechaInicial + "&fechaFinal=" + fechaFinal + "&todos=" + todos + "&estadoProblema=" + estadoProblema, "btnImprimirMAR_Mac", "mensajeMAR_Mac", "DESCARGANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL DESCARGAR REPORTE");
}

function buscarDocPen_Mac(numDoc, tipoDoc, idAreaSig, idProvincia, idDistrito, fechaInicial, fechaFinal, estadoProblema, todos) {
    
    var url = "listarReclamosPendientes.htm";
    var dataToSend = {
        numDoc: numDoc,
        tipoDoc: tipoDoc,
        idAreaSig: idAreaSig,
        idProvincia: idProvincia,
        idDistrito: idDistrito,
        fechaInicial: fechaInicial,
        fechaFinal: fechaFinal,
        estadoProblema: estadoProblema,
        todos: todos
    }
    ajaxGeneral(url, dataToSend,
            function () {
                $("#btnBuscarMAR_Mac").button("option", "disabled", true);
                $("#btnBuscarTodosMAR_Mac").button("option", "disabled", true);
                $("#listDocsPen_Mac").clearGridData();
                $("#listDocsPen_Mac").trigger('reloadGrid');
                setMensaje("#mensajeMAR_Mac", "CARGANDO RECLAMOS ...", 1);
                adcoui("#btnImprimirMAR_Mac", false);
                adco("#chkExcelMAR_Mac", false);
            }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    var dataJson = JSON.parse(data);

                    for (var i in dataJson) {
                        var id = "000000000000" + dataJson[i].idCorrDocumento;
                        id = id.substr(id.length - 12, 12);
                        //Codigo de colores: 1-btnTr azul normal, 2-btnTr4 verde por acabar, 3-btnTr5 rojo acabado
                        var estilo = (dataJson[i].idEstadoTiempoAtencion == 3) ? "btnTr5" : (dataJson[i].idEstadoTiempoAtencion == 2) ? "btnTr4" : "btnTr";
                        dataJson[i].acc = "<button id=\u0027btnDetalleMAR_Mac_" + id + "\u0027 type=\u0027button\u0027 class=\u0027" + estilo + " lblBold\u0027 title=\x27VER SEGUIMIENTO DE " + $("label[for=" + $("input[name=rdosReclamoMAR_Mac]:checked").attr("id") + "]").html() + " " + dataJson[i].idCorrDocumento + "\x27 onclick=\u0027siguienteMAR_Mac(" + dataJson[i].idCorrDocumento + "," + tipoDoc + ");\u0027>" + dataJson[i].idCorrDocumento + "</button>";
                        dataJson[i].codigo = "<button id=\u0027btnAtenderMAR_Mac_" + id + "\u0027 type=\u0027button\u0027 class=\u0027btnatend\u0027 onclick=\u0027atenderMAR_Mac(" + dataJson[i].idCorrDocumento + "," + tipoDoc + ");\u0027 ><img src=\u0027resources/imagenes/page-next.png\u0027/></button>";
                        dataJson[i].id = dataJson[i].idCorrDocumento;
                        dataJson[i].descripcionTipoReclamoProblema = dataJson[i].descripcionTipoReclamoProblema.toUpperCase();
                        dataJson[i].tareaAreaSiguienteCompleto = dataJson[i].tareaAreaSiguiente;
                        dataJson[i].tareaAreaSiguiente = recortarTexto(dataJson[i].tareaAreaSiguiente, 60);

                        dataJson[i].finalizado = ((dataJson[i].finalizado == true) ? ("SI") : ("NO"));
//                        dataJson[i].estadoTiempoAtencion=dataJson[i].idCorrDocumento;                        
                        dataJson[i].estadoTiempoAtencion = "<span class=" + ((dataJson[i].idEstadoTiempoAtencion == 3) ? "'btnTr5'>ACABADOS" : (dataJson[i].idEstadoTiempoAtencion == 2) ? "'btnTr4'>POR ACABAR" : "'btnTr'>NORMAL") + "</span>";
                    }
                    $("#listDocsPen_Mac").setDataJQrid(dataJson);
//                    if (valch("#rdoApelacionMAR_Mac")) {
//                        $("#listDocsPen_Mac").hideCol("codigo");
//                    } else {
//                        $("#listDocsPen_Mac").showCol("codigo");
//                    }
                    changeTitleEnDias(dataJson);
                    $("#mensajeMAR_Mac").html(mensaje);
                    checkboxMarcadoTodasAreas_MAR_Mac = false;
                    if (dataJson.length > 0) {
                        adcoui("#btnImprimirMAR_Mac", true);
                        adco("#chkExcelMAR_Mac", true);
                    }
                },
                function (mensaje) {
                    $("#mensajeMAR_Mac").html(mensaje);
                },
                function (mensaje) {
                    $("#mensajeMAR_Mac").html(mensaje);
                }
        );
    }, function (a, b, errorThrow) {
        $("#mensajeMAR_Mac").html(errorThrow);
    }, function () {
        $("#btnBuscarMAR_Mac").button("option", "disabled", false);
        $("#btnBuscarTodosMAR_Mac").button("option", "disabled", false);
        $("#txtNumMAR_Mac").focus();
        $("#listDocsPen_Mac").setSelection($("#txtHNumDocMAR_Mac").val(), true);
    });
}

function crearTablaMAR_Mac(tabla, pie) {

    var c = ['N\u00B0 Doc', 'Estado Tiempo Atencion', 'Provincia', 'Distrito', 'N\u00B0 Doc', 'Suministro', 'Tiempo de atencion', 'Tipo Reclamo Problema', 'Area Anterior', 'Fecha Registro', 'Fecha Seguimiento', 'Area Actual', 'Tarea Pendiente', 'Tarea Pendiente Completo', 'Estado', 'Fin', 'Derivar'];
    var cm = [{
            name: 'id',
            index: 'id',
            width: 1.5,
            align: 'center',
            hidden: true,
            search: false,
            key: true
        }, {
            name: 'estadoTiempoAtencion',
            index: 'estadoTiempoAtencion',
            width: 2,
            align: 'center',
            hidden: true,
            search: false
        }, {
            name: 'desProvincia',
            index: 'desProvincia',
            width: 50,
            align: 'center'                    
        }, {
            name: 'desDistrito',
            index: 'desDistrito',
            width: 50,
            align: 'center'        
        }, {
            name: 'acc',
            index: 'acc',
            width: 40,
            align: 'center'
        }, {
            name: 'numInscripcion',
            index: 'numInscripcion',
            sorttype: "int",
            width: 60,
            align: 'center'
        }, {
            name: 'tiempoAtencionCola',
            index: 'tiempoAtencionCola',
            width: 40,
            align: 'center'
        }, {
            name: 'descripcionTipoReclamoProblema',
            index: 'descripcionTipoReclamoProblema',
            width: 150,
            align: 'center'
        }, {
            name: 'descAreaAnterior',
            index: 'descAreaAnterior',
            width: 80,
            align: 'center'
        }, {
            name: 'fechaRegistro',
            index: 'fechaRegistro',
            width: 60,
            align: 'center'
        }, {
            name: 'fechaSeguimientoUltimo',
            index: 'fechaSeguimientoUltimo',
            width: 60,
            align: 'center'
        }, {
            name: 'descAreaActual',
            index: 'descAreaActual',
            width: 80,
            align: 'center'
        },
        {
            name: 'tareaAreaSiguiente',
            index: 'tareaAreaSiguiente',
            width: 80,
            align: 'center'
        }, {
            name: 'tareaAreaSiguienteCompleto',
            index: 'tareaAreaSiguienteCompleto',
            width: 66,
            hidden: true
        }, {
            name: 'descEstadoDocumento',
            index: 'descEstadoDocumento',
            width: 70,
            align: 'center'
        }, {
            name: 'finalizado',
            index: 'finalizado',
            width: 20,
            align: 'center'
        }, {
            name: 'codigo',
            index: 'codigo',
            width: 30,
            align: 'center',
            search: false
        }];

    var pSearch = {multipleSearch: false, recreateFilter: true};
    jQuery(tabla).jqGrid({        
        colNames: c,
        colModel: cm,
        width: 750,
        caption: 'Documentos ',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 30,
        rowList: [30, 50, 100],
        viewrecords: true,
        viewGrid: true,
        hidegrid: false,
        sortname: 'tiempoAtencionCola',
        sortorder: 'desc',
        pager: pie,
        grouping: true,
        shrinkToFit: false,
        groupingView: {
            groupField: ['estadoTiempoAtencion'],
            groupColumnShow: [false],
            groupText: ['<b>{0} - {1} Documento(s)</b>'],
            groupOrder: ['desc']
        },
        gridComplete: function () {
            cambiarTitle($("#listDocsPen_Mac").jqGrid('getGridParam', 'data'), 'listDocsPen_Mac', 'id', 'tareaAreaSiguiente', 'tareaAreaSiguienteCompleto');
        }
        //toolbar: [true,"bottom"]
    }).jqGrid('navGrid', '#pager', {edit: false, add: false, del: false, refresh: true, view: false}, {}, {}, {}, pSearch);


    $.addFuncBuscar(tabla);
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla, false);
    $(tabla)[0].triggerToolbar();

    $("#plistDocsPen_Mac table.navtable tbody tr").append('\
    <td>&nbsp;Tiempo de atencion:&nbsp;</td>\n\
    <td><div><input type="text" size="3" style="font-size:3px;BACKGROUND-COLOR: blue; border-style: none" disabled="true"/>&nbsp;Normal&nbsp;</div></td>\n\
    <td><div><input type="text" size="3" style="font-size:3px;BACKGROUND-COLOR: green; border-style: none" disabled="true"/>&nbsp;Por Acabar&nbsp;</div></td>\n\
    <td><div><input type="text" size="3" style="font-size:3px;BACKGROUND-COLOR: red; border-style: none" disabled="true"/>&nbsp;Acabado&nbsp;</div></td>');
}
function changeTitleEnDias(data) {
    for (var i in data) {
        $("#listDocsPen_Mac").setCell(data[i].id, "tiempoAtencionCola", data[i].tiempoAtencionCola, null, {title: data[i].mensajeDias})
    }
}
