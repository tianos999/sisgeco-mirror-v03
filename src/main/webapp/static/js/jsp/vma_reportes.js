var listaAnioREP_VMA;
var listaMesREP_VMA;
var arrayChecks_VMA;
var msjarrayChecks_VMA;
var arrayComponentes_VMA;
var arrayParameters_VMA;
var funcionAutoCompProvincia_VMAReportes;
function inicializar_vma_reportes() {
    $("input[name=bREP_VMA]").click(function () {
        $("#list48REP_VMA").setSelection($(this).val());
    });
}
function AsignarEventos_VMA(fechaActual) {
    $("#txt_fechaInicioRep_Vma").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActualRepVma,
        onSelect: function () {
            $("#txt_fechaFinRep_Vma").datepicker("option", "minDate", $("#txt_fechaInicioRep_Vma").val());
            if ($("#txt_fechaInicioRep_Vma").val() == fechaActualRepVma) {
                $("#txt_fechaFinRep_Vma").val(fechaActualRepVma);
            }
            setTimeout(function () {
                $("#txt_fechaFinRep_Vma").focus();
            }, 100);
        }
    });
    $("#txt_fechaInicioRep_Vma").mask("99/99/9999");
    $("#txt_fechaFinRep_Vma").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActualRepVma
    });
    $("#txt_fechaFinRep_Vma").mask("99/99/9999");
}
function seleccionarReporteREP_VMA(sel) {
    $("#msjReporte_VMA").text("");
//    var sel=$('input[name=bREP_VMA]:checked').attr('value');
    $(".divReporteVMA").find("input[type=text]").val("");
    adcoui("#btnGenerarREP_VMA", true);
    $(".divReporteVMA").each(function () {
        $(this).hide();
    });
    var componentes = {};
    switch (sel) {
        case '1':
            $("#div_Rep_VMA_1").show();
            $("#divPD11").show();
            $("#divPD12").show();
            $("#divRepConexNuevasInst_VMA").show();
            $("#div_Rep_Excel").show();
            completaValores_VMA([1, 2, 3]);
            arrayParameters_VMA = arrayComponentes_VMA;
            agregaComponentesNoObligatorios_VMA([1, 2]);
            autoSeleccionaProvinciaDistrito_VMAReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_VMA", "#txtDescProvinciaRep_VMA", "#txtIdDistritoRep_VMA", "#txtDescDistritoRep_VMA", "#txt_id_mesRepConexNuevasInst_VMA", null, null, true);
            break;
        case '2':
            $("#div_Rep_VMA_1").show();
            $("#divPD11").show();
            $("#divPD12").show();
            $("#divCategoria_VMA_Rep").show();
            $("#div_Rep_Excel").show();
            completaValores_VMA([1, 2, 4]);
            arrayParameters_VMA = arrayComponentes_VMA;
            autoSeleccionaProvinciaDistrito_VMAReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_VMA", "#txtDescProvinciaRep_VMA", "#txtIdDistritoRep_VMA", "#txtDescDistritoRep_VMA", "#txtIdCategoriaRep_VMA", null, null, true);
            break;
        case '3': 
            $("#div_Rep_VMA_3").show();
            $("#div_Rep_Excel").show();
            completaValores_VMA([5, 6]);
            arrayParameters_VMA = arrayComponentes_VMA;
            autoSeleccionaProvinciaDistrito_VMAReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_VMA", "#txtDescProvinciaRep_VMA", "#txtIdDistritoRep_VMA", "#txtDescDistritoRep_VMA", "#txtIdCategoriaRep_VMA", null, null, true);
            break;
        case '4':
            $("#div_Rep_VMA_1").show();
            $("#divPD11").show();
            $("#divPD12").show();
            $("#divCategoria_VMA_Rep").show();
            $("#divEstadoPotencialUnd_VMA_Rep").show();
            $("#div_Rep_VMA_3").show();
            $("#div_Rep_Excel").show();
            completaValores_VMA([1, 2, 4, 7, 5, 6]);
            arrayParameters_VMA = arrayComponentes_VMA;
            autoSeleccionaProvinciaDistrito_VMAReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_VMA", "#txtDescProvinciaRep_VMA", "#txtIdDistritoRep_VMA", "#txtDescDistritoRep_VMA", "#txtIdCategoriaRep_VMA", null, null, true);
            break;
        case '5':
        case '6':
        case '8':   
            $("#div_Rep_VMA_3").show();
            $("#div_Rep_VMA_1").hide();
            completaValores_VMA([5, 6]);
            $("#div_Rep_Excel").show();
            arrayParameters_VMA = arrayComponentes_VMA;
            break;
        case '7':
           $("#divCajaNumInscripcion").show();
            completaValores_VMA([8]);
            arrayParameters_VMA = arrayComponentes_VMA;
            break;
    }
}

function autoSeleccionaProvinciaDistrito_VMAReportes(listaProvincias, usuarioProvincia, usuarioDistrito, idCompProv, descCompProv, idCompDist,
        descCompDist, idCompSiguiente, opcParaFuncionDistrito, componentes, booTodos) {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: idCompProv, //"#txtIdProvinciaRep_VMA",
        descCompProvincia: descCompProv, //"#txtDescProvinciaRep_VMA",
        idCompDistrito: idCompDist, //"#txtIdDistritoRep_VMA",        
        descCompDistrito: descCompDist, //"#txtDescDistritoRep_VMA",
        idCompSiguiente: idCompSiguiente,
        //opcParaDistrito ---> 1: Caso General en la Mayoria de casos de reportes, 2: Caso Rango Inicial Rep. 1,  3: Caso Rango Final Rep. 1
        funcionDistrito: opcParaFuncionDistrito === '1' ? funcionAutoCompDistrito_VMAReportes : opcParaFuncionDistrito === '2' ? funcionAutoCompDistrito_VMAReportesRI : /*opcParaFuncionDistrito==='3'?funcionAutoCompDistrito_VMAReportesRF:*/null,
        componentes: componentes,
        booTodos: booTodos
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}

function after_ready_vma_reportes(listaEstadoPredio, listaTipoSuministro,
        listaSituacionAgua, parListaAnio, parListaMes, listaOrigenConexionFisica, fecha, listaTipoDocumento,
        listaSituacionDatComp, listaCategorias, listaDiametroCoagua, listaDiametroCodesa, listaServicios, listaTipoSolicitudFactibilidad, mydataReportesVMA, listaEstadoUsuariosPotencialesUND) {
    listaAnioREP_VMA = parListaAnio;
    listaMesREP_VMA = parListaMes;

    AsignarEventos_VMA(fecha);
    saltoSiguiente("#txtIdLoteRep_VMA", "#txtIdSubLoteRep_VMA");
    saltoSiguiente("#chkConexCortada_VMA", "#btnGenerarREP_VMA");

    cargaDataAutoComp(agregaItemTodos(listaCategorias), "#txtIdCategoriaRep_VMA", "#txtDescCategoriaRep_VMA", "#btnGenerarREP_VMA");
    cargaDataAutoComp(getMesesRep_VMA(), "#txt_id_mesRepConexNuevasInst_VMA", "#txt_desc_mesRepConexNuevasInst_VMA", "#txt_id_anioRepConexNuevasInst_VMA", null, null, "20002");
    cargaDataAutoComp(getAniosRep_VMA(), "#txt_id_anioRepConexNuevasInst_VMA", "#txt_desc_anioRepConexNuevasInst_VMA", "#btnGenerarREP_VMA", null, null, "20001");

    listaEstadoUsuariosPotencialesUND.push({
        id: "-1",
        descripcion: "TODOS"
    });
    listaEstadoUsuariosPotencialesUND.sort(sortById);
    cargaDataAutoComp(listaEstadoUsuariosPotencialesUND, "#txtIdEstadoUsuarioPotecialRep_VMA", "#txtdescEstadoUsuarioPotecialRep_VMA", "#chkExcel_VMA", null, null, "9114");


    jQuery("#list48REP_VMA").jqGrid({
        data: mydataReportesVMA,
        datatype: "local",
        height: 'auto',
        rowNum: 32,
        width: 'auto',
        rowList: [32],
        colNames: ['No', 'Id', 'Tipo de Reporte', 'Reporte'],
        colModel: [
            {
                name: 'num',
                index: 'num',
                width: 25,
                sorttype: "int",
                align: 'center'
            },
            {
                name: 'id',
                index: 'id',
                width: 25,
                sorttype: "int",
                align: 'center',
                hidden: true
            },
            {
                name: 'invdate',
                index: 'invdate',
                width: 400,
                align: 'left',
                classes: 'textUpper'
            },
            {
                name: 'name',
                index: 'name',
                width: 200,
                align: 'center',
                editable: true
            }
        ],
        viewrecords: true,
        sortname: 'num',
        groupingView: {
            groupField: ['name']
        },
        onSelectRow: function (rowid, status, e) {
//            var idInput = $.trim($("#listDuplicados_Mac").getCell(rowid,'duplicado')).split('"')[1];
            var idRadio = $("#list48REP_VMA input[value='" + rowid + "']").attr("id");
            if (status) {
                mdch("#" + idRadio, true);
                seleccionarReporteREP_VMA(rowid);
            }
        }
    });
    $.addBtnImprimir("#list48REP_VMA");


    $("#btnGenerarREP_VMA").button();
    estilizaBoton("#btnGenerarREP_VMA", BTN.GENERAR);
    $(".divReporteVMA").each(function () {
        $(this).hide();
    });


    setMensaje("#msjReporte_VMA", "", 1);
//    $("#chkSoloUsuariosHabilitadosRep_VMA").on("change", function () {
//        obtenerUsuariosSistemaFlagHabilitados("#txtIdUsuarioRegistroRep_VMA", "#txtDescUsuarioRegistroRep_VMA", "#btnGenerarREP_VMA", "#msjReporte_VMA",valch("#chkSoloUsuariosHabilitadosRep_VMA"));
//    });
}
function getMesesRep_VMA() {
    var meses = listaMesREP_VMA;
    return meses;
}

function getAniosRep_VMA() {
    var anios = listaAnioREP_VMA;
    return anios;
}

//Se agrego los valores tipoDato y key para fines de serializar los parametros
function completaValores_VMA(arrComponentes) {
    arrayComponentes_VMA = [];
    arrayChecks_VMA = [];
    for (var i in arrComponentes) {
        switch (arrComponentes[i]) {
            case 1:
                arrayComponentes_VMA = arrayComponentes_VMA.concat([{
                        "id": "#txtIdProvinciaRep_VMA",
                        "descripcion": "PROVINCIA",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_provincia"
                    }]);
                break;
            case 2:
                arrayComponentes_VMA = arrayComponentes_VMA.concat([{
                        "id": "#txtIdDistritoRep_VMA",
                        "descripcion": "DISTRITO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_distrito"
                    }]);
                break;
            case 3:
                arrayComponentes_VMA = arrayComponentes_VMA.concat([{
                        "id": "#txt_id_mesRepConexNuevasInst_VMA",
                        "descripcion": "MES",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "v_mes"
                    },
                    {
                        "id": "#txt_id_anioRepConexNuevasInst_VMA",
                        "descripcion": "A\xd1O",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "v_anio"
                    }]);
                break;
            case 4:
                arrayComponentes_VMA = arrayComponentes_VMA.concat([{
                        "id": "#txtIdCategoriaRep_VMA",
                        "descripcion": "CATEGOR\xCDA",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_categoria"
                    }]);
                break;
            case 5:
                arrayComponentes_VMA = arrayComponentes_VMA.concat([{
                        "id": "#txt_fechaInicioRep_Vma",
                        "descripcion": "FECHA_INICIO",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha_inicio"
                    }]);
                break;
            case 6:
                arrayComponentes_VMA = arrayComponentes_VMA.concat([{
                        "id": "#txt_fechaFinRep_Vma",
                        "descripcion": "FECHA_FIN",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha_fin"
                    }]);
                break;
            case 7:
                arrayComponentes_VMA = arrayComponentes_VMA.concat([{
                        "id": "#txtIdEstadoUsuarioPotecialRep_VMA",
                        "descripcion": "Estado",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_estado"
                    }]);
                break;
            case 8:
                arrayComponentes_VMA = arrayComponentes_VMA.concat([{
                        "id": "#txt_numInscripcionRep_Vma",
                        "descripcion": "Suministro",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "num_inscripcion"
                    }]);
                break;    
        }
    }
}
function limpiarfechasReporte_VMA() {
    $("#txt_fechaInicioREP_VMA").val("");
    $("#txt_fechaFinREP_VMA").val("");
}

function generarReporteVMA() {
    $("#msjReporte_VMA").text("");
    var mensaje = evaluarCamposVacios(arrayComponentes_VMA, null, false);
    mensaje += evaluarChecksMarcados(arrayChecks_VMA, mensaje, msjarrayChecks_VMA);

    if ($.trim(mensaje).length !== 0)
    {
        $("#msjReporte_VMA").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else
    {
        if (!$("#txt_id_anioREP_VMA").is(":hidden") && !$("#txt_id_mesREP_VMA").is(":hidden") && $("#txt_id_anioREP_VMA").val() === -1 & $("#txt_id_mesREP_VMA").val() !== -1 & $('input[name=bREP_VMA]:checked').attr('value') === 4)
            $("#msjReporte_VMA").html("<span class='lbFracaso'>ES NECESARIO QUE INGRESE EL A&Ntilde;O DE REGISTRO, PARA BUSCAR POR MES DE REGISTRO</span>");
        else {
            if ($('input[name=bREP_VMA]:checked').attr('value') === 18 && (!verificarDocRep_VMA())) {
                return;
            } else {
                var formatoExceloPDF_VMA_REPORTES = false;
                switch ($('input[name=bREP_VMA]:checked').attr('value')) {
                    case '1':
                    case '2':
                    case '3':
                    case '4':
                    case '5':
                    case '6':
                    case '8':    
                        formatoExceloPDF_VMA_REPORTES = true;
                        break;
                }
                var numero_reporte = $('input[name=bREP_VMA]:checked').attr('value');
                var dataReport = {
                    filename: "reporte",
                    format: ((formatoExceloPDF_VMA_REPORTES) ? ($("#chkExcel_VMA").is(":checked") ? "xls" : "pdf") : "pdf"),
                    nro_rep: numero_reporte,
                    parametros: serializeParametrosRequest(arrayParameters_VMA)
                };
                $.download('GenerarReporteVMA.htm', $.param(dataReport), "btnGenerarREP_VMA", "msjReporte_VMA", "GENERANDO REPORTE...",
                        "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
            }
        }

    }

}
function limpia_espacios(id) {
    return $.trim(id);
}
function habilitar_VMA() {
    $("#msjReporte_VMA").text("");
    $("#btnGenerarREP_VMA").button("option", "disabled", false);
}


function limpiaDatDoc() {
    $("#txtNroDoc_VMA").val("");
    $("#txtIdTipoDocRep_VMA").val("");
    $("#txtDescTipoDocRep_VMA").val("");
}

//Caso general en la mayoria de reportes
function funcionAutoCompDistrito_VMAReportes(idProvincia, componentes) {
    return function (idDistrito) {
        if (componentes.idCompCiclo !== undefined && componentes.idCompCiclo !== null)
            obtenerCiclos(idProvincia, idDistrito, componentes.idCompCiclo, componentes.descCompCiclo, componentes.idCompSigCiclo, null, true);
        if (componentes.idCompSector !== undefined && componentes.idCompSector !== null)
            obtenerSectorComercial(idProvincia, idDistrito, componentes.idCompSector, componentes.descCompSector, componentes.idCompSigSector,
                    function (idSectorComercial) {
                        if (componentes.idCompMzna !== undefined && componentes.idCompMzna !== null)
                            obtenerManzanas(idProvincia, idDistrito, idSectorComercial, componentes.idCompMzna, componentes.descCompMzna, componentes.idCompSigMzna, null, true);
                    }
            , true);
    };
}
//Para rango inicial
function funcionAutoCompDistrito_VMAReportesRI(idProvincia, componentes) {
    return function (idDistrito) {
        obtenerCiclos(idProvincia, idDistrito, componentes.idCompCiclo, componentes.descCompCiclo, componentes.idCompSigCiclo, function () {
            //asignar valor de provincia, distrito y ciclo en el Rango final
            $("#txtIdProvinciaRFOpcRep_VMA").val(idProvincia);
            $("#txtIdDistritoRFOpcRep_VMA").val(idDistrito);
            $("#txtIdCicloRFOpcRep_VMA").val($(componentes.idCompCiclo).val());
            funcionAutoCompSectorMznasCatReportes(idProvincia, idDistrito);
            obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorRIOpcRep_VMA", "#txtDescSectorRIOpcRep_VMA", componentes.idCompSigSector,
                    function (idSectorComercial) {
                        $("#txtIdSectorRFOpcRep_VMA").val("");
                        $("#txtIdManzanaRFOpcRep_VMA").val("");
                        obtenerManzanas(idProvincia, idDistrito, idSectorComercial, componentes.idCompMzna, componentes.descCompMzna, componentes.idCompSigMzna, function () {
                            $("#txtIdManzanaRFOpcRep_VMA").val("");
                        }, false);
                    }, false);
//                asignarValorAC("#txtIdCicloRFOpcRep_VMA", "#txtDescCicloRFOpcRep_VMA", $(componentes.idCompCiclo).val());
        }, false);
        obtenerSectorComercial(idProvincia, idDistrito, componentes.idCompSector, componentes.descCompSector, componentes.idCompSigSector,
                function (idSectorComercial) {
                    obtenerManzanas(idProvincia, idDistrito, idSectorComercial, componentes.idCompMzna, componentes.descCompMzna, componentes.idCompSigMzna, null, false);
                }, false);
    };
}
//Para rango final
function funcionAutoCompDistrito_VMAReportesRF(idProvincia, componentes) {
    return function (idDistrito) {
        obtenerCiclos(idProvincia, idDistrito, componentes.idCompCiclo, componentes.descCompCiclo, componentes.idCompSigCiclo, null, false);
        obtenerSectorComercial(idProvincia, idDistrito, componentes.idCompSector, componentes.descCompSector, componentes.idCompSigSector,
                function (idSectorComercial) {
                    var idSectorRI = $("#txtIdSectorRIOpcRep_VMA").val();
                    if (idSectorComercial >= idSectorRI)
                        obtenerManzanas(idProvincia, idDistrito, idSectorComercial, componentes.idCompMzna, componentes.descCompMzna, componentes.idCompSigMzna, function () {
                            var idManzanaRI = $("#txtIdManzanaRIOpcRep_VMA").val();
                            var idManzanaRF = $("#txtIdManzanaRFOpcRep_VMA").val();
                            if (idManzanaRI > idManzanaRF) {
                                setTimeout(function () {
                                    $("#txtIdManzanaRFOpcRep_VMA").val("");
                                }, T_SMALL);
                                return;
                            }
                        }, false);
                    else {
                        setTimeout(function () {
                            $("#txtIdSectorRFOpcRep_VMA").val("");
                        }, T_SMALL);
                        return;
                    }
                }, false);
    };
}
function funcionAutoCompSectorMznasCatReportes(idProvincia, idDistrito) {
    obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorRFOpcRep_VMA", "#txtDescSectorRIOpcRep_VMA", "#txtIdManzanaRFOpcRep_VMA",
            function (idSectorComercial) {
                var idSectorRI = Number($("#txtIdSectorRIOpcRep_VMA").val());
                if (Number(idSectorComercial) >= idSectorRI)
                    obtenerManzanas(idProvincia, idDistrito, idSectorComercial, "#txtIdManzanaRFOpcRep_VMA", "#txtDescManzanaRFOpcRep_VMA", "#btnGenerarREP_VMA", function (idManzana) {
                        var idManzanaRI = Number($("#txtIdManzanaRIOpcRep_VMA").val());
                        if (Number(idManzana) < idManzanaRI) {
                            setTimeout(function () {
                                $("#txtIdManzanaRFOpcRep_VMA").val("");
                            }, T_SMALL);
                            return;
                        }
                    }, false);
                else {
                    setTimeout(function () {
                        $("#txtIdSectorRFOpcRep_VMA").val("");
                    }, T_SMALL);
                    return;
                }
            }, false);
}
function verificarDocRep_VMA() {
    var longitud = $("#txtNroDoc_VMA").attr("maxlength");
    if ($("#txtNroDoc_VMA").val().length !== longitud) {
        $("#msjReporte_VMA").html("<span class='lbFracaso'>DOCUMENTO INV&Aacute;LIDO, DEBE TENER " + longitud + " D&Iacute;GITOS</span>");
        $("#txtNroDoc_VMA").focus();
        return false;
    }
    return true;
}

function agregaComponentesNoObligatorios_VMA(arrComponentes) {
    for (var i in arrComponentes) {
        switch (arrComponentes[i]) {
            case 1:
                arrayParameters_VMA = arrayParameters_VMA.concat([{
                        "id": "#txtDescProvinciaRep_VMA",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_provincia"
                    }, {
                        "id": "#txtDescDistritoRep_VMA",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_distrito"
                    }]);
                break;
            case 2:
                arrayParameters_VMA = arrayParameters_VMA.concat([{
                        "id": "#txt_desc_mesRepConexNuevasInst_VMA",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "v_desc_mes"
                    }]);
                break;
        }
    }
}
