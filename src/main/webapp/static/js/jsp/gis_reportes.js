var listaAnioREP_GIS;
var listaMesREP_GIS;
var arrayChecks_GIS;
var msjarrayChecks_GIS;
var arrayComponentes_GIS;
var arrayParameters_GIS;
var funcionAutoCompProvincia_GISReportes;
function inicializar_gis_reportes() {
    $("input[name=bREP_GIS]").click(function () {
        $("#list48REP_GIS").setSelection($(this).val());
    });
}
function AsignarEventos_GIS(fechaActual) {
    $("#txt_fechaInicioRep_GIS").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function () {
            $("#txt_fechaFinRep_GIS").datepicker("option", "minDate", $("#txt_fechaInicioRep_GIS").val());
            if ($("#txt_fechaInicioRep_GIS").val() == fechaActual) {
                $("#txt_fechaFinRep_GIS").val(fechaActual);
            }
            setTimeout(function () {
                $("#txt_fechaFinRep_GIS").focus();
            }, 100);
        }
    });
    $("#txt_fechaInicioRep_GIS").mask("99/99/9999");
    $("#txt_fechaFinRep_GIS").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txt_fechaFinRep_GIS").mask("99/99/9999");
}
function seleccionarReporteREP_GIS(sel) {
    $("#msjReporte_GIS").text("");
//    var sel=$('input[name=bREP_GIS]:checked').attr('value');
    $(".divReporteGIS").find("input[type=text]").val("");
    adcoui("#btnGenerarREP_GIS", true);
    $(".divReporteGIS").each(function () {
        $(this).hide();
    });
    var componentes = {};
    switch (sel) {
        case '1':
        case '2':    
            $("#div_Rep_GIS_1").show();
            $("#divPD11").show();
            $("#divPD12").show();
            $("#div_Rep_GIS_3").show()
            $("#div_Rep_Excel").show();
            completaValores_GIS([1, 2, 5, 6]);
            arrayParameters_GIS = arrayComponentes_GIS;
            agregaComponentesNoObligatorios_GIS([1, 2, 5, 6]);
            autoSeleccionaProvinciaDistrito_GISReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_GIS", "#txtDescProvinciaRep_GIS", "#txtIdDistritoRep_GIS", "#txtDescDistritoRep_GIS", "#txt_id_mesRepConexNuevasInst_GIS", null, null, true);
            break;
    }
}

function autoSeleccionaProvinciaDistrito_GISReportes(listaProvincias, usuarioProvincia, usuarioDistrito, idCompProv, descCompProv, idCompDist,
        descCompDist, idCompSiguiente, opcParaFuncionDistrito, componentes, booTodos) {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: idCompProv, //"#txtIdProvinciaRep_GIS",
        descCompProvincia: descCompProv, //"#txtDescProvinciaRep_GIS",
        idCompDistrito: idCompDist, //"#txtIdDistritoRep_GIS",        
        descCompDistrito: descCompDist, //"#txtDescDistritoRep_GIS",
        idCompSiguiente: idCompSiguiente,
        //opcParaDistrito ---> 1: Caso General en la Mayoria de casos de reportes, 2: Caso Rango Inicial Rep. 1,  3: Caso Rango Final Rep. 1
        funcionDistrito: opcParaFuncionDistrito === '1' ? funcionAutoCompDistrito_GISReportes : opcParaFuncionDistrito === '2' ? funcionAutoCompDistrito_GISReportesRI : /*opcParaFuncionDistrito==='3'?funcionAutoCompDistrito_GISReportesRF:*/null,
        componentes: componentes,
        booTodos: booTodos
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}

function after_ready_gis_reportes(parListaAnio, parListaMes, mydataReportesVMA, fechaActual) {
    listaAnioREP_GIS = parListaAnio;
    listaMesREP_GIS = parListaMes;

    console.log('entro');

    saltoSiguiente("#txtIdLoteRep_GIS", "#txtIdSubLoteRep_GIS");
    saltoSiguiente("#chkConexCortada_GIS", "#btnGenerarREP_GIS");
    AsignarEventos_GIS(fechaActual);
    cargaDataAutoComp(getMesesRep_GIS(), "#txt_id_mesRepConexNuevasInst_GIS", "#txt_desc_mesRepConexNuevasInst_GIS", "#txt_id_anioRepConexNuevasInst_GIS", null, null, "20002");
    cargaDataAutoComp(getAniosRep_GIS(), "#txt_id_anioRepConexNuevasInst_GIS", "#txt_desc_anioRepConexNuevasInst_GIS", "#btnGenerarREP_GIS", null, null, "20001");

    jQuery("#list48REP_GIS").jqGrid({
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
            var idRadio = $("#list48REP_GIS input[value='" + rowid + "']").attr("id");
            if (status) {
                mdch("#" + idRadio, true);
                seleccionarReporteREP_GIS(rowid);
            }
        }
    });
    $.addBtnImprimir("#list48REP_GIS");


    $("#btnGenerarREP_GIS").button();
    estilizaBoton("#btnGenerarREP_GIS", BTN.GENERAR);
    $(".divReporteGIS").each(function () {
        $(this).hide();
    });


    setMensaje("#msjReporte_GIS", "", 1);
//    $("#chkSoloUsuariosHabilitadosRep_GIS").on("change", function () {
//        obtenerUsuariosSistemaFlagHabilitados("#txtIdUsuarioRegistroRep_GIS", "#txtDescUsuarioRegistroRep_GIS", "#btnGenerarREP_GIS", "#msjReporte_GIS",valch("#chkSoloUsuariosHabilitadosRep_GIS"));
//    });
}
function getMesesRep_GIS() {
    var meses = listaMesREP_GIS;
    return meses;
}

function getAniosRep_GIS() {
    var anios = listaAnioREP_GIS;
    return anios;
}

//Se agrego los valores tipoDato y key para fines de serializar los parametros
function completaValores_GIS(arrComponentes) {
    arrayComponentes_GIS = [];
    arrayChecks_GIS = [];
    for (var i in arrComponentes) {
        switch (arrComponentes[i]) {
            case 1:
                arrayComponentes_GIS = arrayComponentes_GIS.concat([{
                        "id": "#txtIdProvinciaRep_GIS",
                        "descripcion": "PROVINCIA",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_provincia"
                    }]);
                break;
            case 2:
                arrayComponentes_GIS = arrayComponentes_GIS.concat([{
                        "id": "#txtIdDistritoRep_GIS",
                        "descripcion": "DISTRITO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_distrito"
                    }]);
                break;
            case 3:
                arrayComponentes_GIS = arrayComponentes_GIS.concat([{
                        "id": "#txt_id_mesRepConexNuevasInst_GIS",
                        "descripcion": "MES",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "v_mes"
                    },
                    {
                        "id": "#txt_id_anioRepConexNuevasInst_GIS",
                        "descripcion": "A\xd1O",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "v_anio"
                    }]);
                break;
            case 4:
                arrayComponentes_GIS = arrayComponentes_GIS.concat([{
                        "id": "#txtIdCategoriaRep_GIS",
                        "descripcion": "CATEGOR\xCDA",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_categoria"
                    }]);
                break;
            case 5:
                arrayComponentes_GIS = arrayComponentes_GIS.concat([{
                        "id": "#txt_fechaInicioRep_GIS",
                        "descripcion": "FECHA_INICIO",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha_inicio"
                    }]);
                break;
            case 6:
                arrayComponentes_GIS = arrayComponentes_GIS.concat([{
                        "id": "#txt_fechaFinRep_GIS",
                        "descripcion": "FECHA_FIN",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha_fin"
                    }]);
                break;
            case 7:
                arrayComponentes_GIS = arrayComponentes_GIS.concat([{
                        "id": "#txtIdEstadoUsuarioPotecialRep_GIS",
                        "descripcion": "Estado",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_estado"
                    }]);
                break;
            case 8:
                arrayComponentes_GIS = arrayComponentes_GIS.concat([{
                        "id": "#txt_numInscripcionRep_GIS",
                        "descripcion": "Suministro",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "num_inscripcion"
                    }]);
                break;
        }
    }
}
function limpiarfechasReporte_GIS() {
    $("#txt_fechaInicioREP_GIS").val("");
    $("#txt_fechaFinREP_GIS").val("");
}

function generarReporteGIS() {
    $("#msjReporte_GIS").text("");
    var mensaje = evaluarCamposVacios(arrayComponentes_GIS, null, false);
    mensaje += evaluarChecksMarcados(arrayChecks_GIS, mensaje, msjarrayChecks_GIS);

    if ($.trim(mensaje).length !== 0)
    {
        $("#msjReporte_GIS").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else
    {
        if (!$("#txt_id_anioREP_GIS").is(":hidden") && !$("#txt_id_mesREP_GIS").is(":hidden") && $("#txt_id_anioREP_GIS").val() === -1 & $("#txt_id_mesREP_GIS").val() !== -1 & $('input[name=bREP_GIS]:checked').attr('value') === 4)
            $("#msjReporte_GIS").html("<span class='lbFracaso'>ES NECESARIO QUE INGRESE EL A&Ntilde;O DE REGISTRO, PARA BUSCAR POR MES DE REGISTRO</span>");
        else {
            if ($('input[name=bREP_GIS]:checked').attr('value') === 18 && (!verificarDocRep_GIS())) {
                return;
            } else {
                var formatoExceloPDF_GIS_REPORTES = false;
                switch ($('input[name=bREP_GIS]:checked').attr('value')) {
                    case '1':
                        formatoExceloPDF_GIS_REPORTES = true;
                        break;
                }
                var numero_reporte = $('input[name=bREP_GIS]:checked').attr('value');
                var dataReport = {
                    filename: "reporte",
                    format: ((formatoExceloPDF_GIS_REPORTES) ? ($("#chkExcel_GIS").is(":checked") ? "xls" : "pdf") : "pdf"),
                    nro_rep: numero_reporte,
                    parametros: serializeParametrosRequest(arrayParameters_GIS)
                };
                $.download('GenerarReporteGIS.htm', $.param(dataReport), "btnGenerarREP_GIS", "msjReporte_GIS", "GENERANDO REPORTE...",
                        "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
            }
        }

    }

}
function limpia_espacios(id) {
    return $.trim(id);
}
function habilitar_GIS() {
    $("#msjReporte_GIS").text("");
    $("#btnGenerarREP_GIS").button("option", "disabled", false);
}


function limpiaDatDoc() {
    $("#txtNroDoc_GIS").val("");
    $("#txtIdTipoDocRep_GIS").val("");
    $("#txtDescTipoDocRep_GIS").val("");
}

//Caso general en la mayoria de reportes
function funcionAutoCompDistrito_GISReportes(idProvincia, componentes) {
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
function funcionAutoCompDistrito_GISReportesRI(idProvincia, componentes) {
    return function (idDistrito) {
        obtenerCiclos(idProvincia, idDistrito, componentes.idCompCiclo, componentes.descCompCiclo, componentes.idCompSigCiclo, function () {
            //asignar valor de provincia, distrito y ciclo en el Rango final
            $("#txtIdProvinciaRFOpcRep_GIS").val(idProvincia);
            $("#txtIdDistritoRFOpcRep_GIS").val(idDistrito);
            $("#txtIdCicloRFOpcRep_GIS").val($(componentes.idCompCiclo).val());
            funcionAutoCompSectorMznasCatReportes(idProvincia, idDistrito);
            obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorRIOpcRep_GIS", "#txtDescSectorRIOpcRep_GIS", componentes.idCompSigSector,
                    function (idSectorComercial) {
                        $("#txtIdSectorRFOpcRep_GIS").val("");
                        $("#txtIdManzanaRFOpcRep_GIS").val("");
                        obtenerManzanas(idProvincia, idDistrito, idSectorComercial, componentes.idCompMzna, componentes.descCompMzna, componentes.idCompSigMzna, function () {
                            $("#txtIdManzanaRFOpcRep_GIS").val("");
                        }, false);
                    }, false);
//                asignarValorAC("#txtIdCicloRFOpcRep_GIS", "#txtDescCicloRFOpcRep_GIS", $(componentes.idCompCiclo).val());
        }, false);
        obtenerSectorComercial(idProvincia, idDistrito, componentes.idCompSector, componentes.descCompSector, componentes.idCompSigSector,
                function (idSectorComercial) {
                    obtenerManzanas(idProvincia, idDistrito, idSectorComercial, componentes.idCompMzna, componentes.descCompMzna, componentes.idCompSigMzna, null, false);
                }, false);
    };
}
//Para rango final
function funcionAutoCompDistrito_GISReportesRF(idProvincia, componentes) {
    return function (idDistrito) {
        obtenerCiclos(idProvincia, idDistrito, componentes.idCompCiclo, componentes.descCompCiclo, componentes.idCompSigCiclo, null, false);
        obtenerSectorComercial(idProvincia, idDistrito, componentes.idCompSector, componentes.descCompSector, componentes.idCompSigSector,
                function (idSectorComercial) {
                    var idSectorRI = $("#txtIdSectorRIOpcRep_GIS").val();
                    if (idSectorComercial >= idSectorRI)
                        obtenerManzanas(idProvincia, idDistrito, idSectorComercial, componentes.idCompMzna, componentes.descCompMzna, componentes.idCompSigMzna, function () {
                            var idManzanaRI = $("#txtIdManzanaRIOpcRep_GIS").val();
                            var idManzanaRF = $("#txtIdManzanaRFOpcRep_GIS").val();
                            if (idManzanaRI > idManzanaRF) {
                                setTimeout(function () {
                                    $("#txtIdManzanaRFOpcRep_GIS").val("");
                                }, T_SMALL);
                                return;
                            }
                        }, false);
                    else {
                        setTimeout(function () {
                            $("#txtIdSectorRFOpcRep_GIS").val("");
                        }, T_SMALL);
                        return;
                    }
                }, false);
    };
}
function funcionAutoCompSectorMznasCatReportes(idProvincia, idDistrito) {
    obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorRFOpcRep_GIS", "#txtDescSectorRIOpcRep_GIS", "#txtIdManzanaRFOpcRep_GIS",
            function (idSectorComercial) {
                var idSectorRI = Number($("#txtIdSectorRIOpcRep_GIS").val());
                if (Number(idSectorComercial) >= idSectorRI)
                    obtenerManzanas(idProvincia, idDistrito, idSectorComercial, "#txtIdManzanaRFOpcRep_GIS", "#txtDescManzanaRFOpcRep_GIS", "#btnGenerarREP_GIS", function (idManzana) {
                        var idManzanaRI = Number($("#txtIdManzanaRIOpcRep_GIS").val());
                        if (Number(idManzana) < idManzanaRI) {
                            setTimeout(function () {
                                $("#txtIdManzanaRFOpcRep_GIS").val("");
                            }, T_SMALL);
                            return;
                        }
                    }, false);
                else {
                    setTimeout(function () {
                        $("#txtIdSectorRFOpcRep_GIS").val("");
                    }, T_SMALL);
                    return;
                }
            }, false);
}
function verificarDocRep_GIS() {
    var longitud = $("#txtNroDoc_GIS").attr("maxlength");
    if ($("#txtNroDoc_GIS").val().length !== longitud) {
        $("#msjReporte_GIS").html("<span class='lbFracaso'>DOCUMENTO INV&Aacute;LIDO, DEBE TENER " + longitud + " D&Iacute;GITOS</span>");
        $("#txtNroDoc_GIS").focus();
        return false;
    }
    return true;
}

function agregaComponentesNoObligatorios_GIS(arrComponentes) {
    for (var i in arrComponentes) {
        switch (arrComponentes[i]) {
            case 1:
                arrayParameters_GIS = arrayParameters_GIS.concat([{
                        "id": "#txtDescProvinciaRep_GIS",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_provincia"
                    }, {
                        "id": "#txtDescDistritoRep_GIS",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_distrito"
                    }]);
                break;
            case 2:
                arrayParameters_GIS = arrayParameters_GIS.concat([{
                        "id": "#txt_desc_mesRepConexNuevasInst_GIS",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "v_desc_mes"
                    }]);
                break;
        }
    }
}
