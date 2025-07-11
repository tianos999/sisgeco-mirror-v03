/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var arrayComponentesGerReportes;
var arrParamGerReporte;
function after_ready_gerreportes(listaAnio, listaMes, zonal, listaTipoBusquedaEmpresarial, listaTipoNotaCreditoDebito, listaZonales, listaLocalidad, mydataReportesGerencial, listaServicios) {
    creaTablaListadoGerReportes(mydataReportesGerencial);
    asigna_eventos_gerreportes(listaAnio, listaMes, zonal, listaTipoBusquedaEmpresarial, listaTipoNotaCreditoDebito, listaZonales, listaLocalidad, listaServicios);
}
function asigna_eventos_gerreportes(listaAnio, listaMes, zonal, listaTipoBusquedaEmpresarial, listaTipoNotaCreditoDebito, listaZonales, listaLocalidad, listaServicios) {
    $("#btnGenerarGerReportes").button();
    cargaDataAutoComp(listaMes, "#txtIdMesGerReportes", "#txtDescMesGerReportes", "#txtIdAnioGerReportes", null, null, "20002");
    cargaDataAutoComp(listaAnio, "#txtIdAnioGerReportes", "#txtDescAnioGerReportes", "#btnGenerarGerReportes", null, null, "20001");
    cargaDataAutoComp(listaMes, "#txtIdMesInicialGerReportes", "#txtDescMesInicialGerReportes", "#txtIdAnioInicialGerReportes", null, null, "20002");
    cargaDataAutoComp(listaAnio, "#txtIdAnioInicialGerReportes", "#txtDescAnioInicialGerReportes", "#txtIdMesFinalGerReportes", null, null, "20001");
    cargaDataAutoComp(listaMes, "#txtIdMesFinalGerReportes", "#txtDescMesFinalGerReportes", "#txtIdAnioFinalGerReportes", null, null, "20002");
    cargaDataAutoComp(listaAnio, "#txtIdAnioFinalGerReportes", "#txtDescAnioFinalGerReportes", "#btnGenerarGerReportes", null, null, "20001");
    cargaDataAutoComp(listaTipoNotaCreditoDebito, "#txtIdTipoNotaGerReportes", "#txtDescTipoNotaGerReporte", "#txtIdTipoBusquedaEmpresarialGerReportes");
    cargaDataAutoComp(listaZonales, "#txtIdZonalGerReportes", "#txtDescZonalGerReporte", "#txtIdMesGerReportes");
    cargaDataAutoComp(listaLocalidad, "#txtIdLocalidadGerReportes", "#txtDescLocalidadGerReporte", "#txtIdMesGerReportes");
    cargaDataAutoComp(listaServicios, "#txtIdTipoServicioGerRep", "#txtDescTipoServicioGerRep", "#btnGenerarGerReportes");

    estilizaBoton("#btnGenerarGerReportes", BTN.GENERAR);
    $(".divGerReportes").each(function () {
        $(this).hide();
    });
    $("input[name=bGERREPORTES]").click(function () {
        $("#list48GerReportes").setSelection($(this).val());
    });

    $("#txtfechaSolaGerReportes").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy'
    });
    $("#txtfechaInicioGerReportes").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActualGerReportes,
        onSelect: function () {
            $("#txtfechaFinGerReportes").datepicker("option", "minDate", $("#txtfechaInicioGerReportes").val());
            setTimeout(function () {
                $("#txtfechaFinGerReportes").focus();
            }, 100);
        }
    });
    $("#txtfechaFinGerReportes").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActualGerReportes
    });
}

function seleccionarReporteGerReportes(sel) {
    adcoui("#btnGenerarGerReportes", true);
    $(".divGerReportes").each(function () {
        $(this).hide();
    });
    $(".divGerReportes").find("input[type=text]").val("");
    $("#msjGerReportes").html("");
    $("p.pFlotante").remove();
    switch (sel) {
        case '4':
        case '10':
            $("#divGerReportesAnioMes").before("<p class=pFlotante></p>");
            $("#divGerReportesAnioMes").show();
            completaValoresGerReportes([2]);
            arrParamGerReporte = arrayComponentesGerReportes;
            addCompNoObligatGerReportes([3]);
            $("#txtIdMesGerReportes").focus();
            break;
        case '5':
        case '6':
        case '11':
        case '15':
        case '13':
        case '18':
            $("#divGerReportesAnioMes").after("<p class=pFlotante></p>");
            $("#divGerReportesAnioMes").show();
            $("#divGerReportesExcel").show();
            completaValoresGerReportes([2]);
            arrParamGerReporte = arrayComponentesGerReportes;
            addCompNoObligatGerReportes([3]);
            $("#txtIdMesGerReportes").focus();
            break;
        case '7':
        case '14':
            $("#divGerReportesAnioMesRango").before("<p class=pFlotante></p>");
            $("#divGerReportesAnioMesRango").show();
            completaValoresGerReportes([7]);
            arrParamGerReporte = arrayComponentesGerReportes;
            $("#txtIdMesInicialGerReportes").focus();
            if (sel == '14') {
                $("#divGerReportesExcel").show();
            }
            break;
        case '8':
            setMensaje("#msjGerReportes", "ESTE REPORTE LO ENCUENTRAS EN EL ESTAD\xEDSTICO N\xB0 26", MSG.INFO);
            break;
        case '9':
            $("#divGerReportesProvinciaDistrito").show();
            $("#divPD11_GerReportes").show();
            $("#divPD12_GerReportes").show();
            $("#divGerReportesFechaSola").show();
            $("#txtfechaSolaGerReportes").show();
            $("#divGerReportesExcel").show();
            completaValoresGerReportes([0, 1, 9, 10]);
            arrParamGerReporte = arrayComponentesGerReportes;
            addCompNoObligatGerReportes([0, 1]);
            var lista_provincias_sin_todas = ((listaProvincias[0].id == 0) ? ((listaProvincias.slice()).splice(1, listaProvincias.length)) : (listaProvincias));
            autoSeleccionaProvinciaDistrito_GerReportes(lista_provincias_sin_todas, usuarioProvincia, usuarioDistrito, "#txtfechaSolaGerReportes", false);
            saltoSiguiente("#txtfechaSolaGerReportes", "#btnGenerarGerReportes");
            break;
        case '12':
            $("#divGerReportesTipoServ").show();
            $("#txtIdTipoServicioGerRep").focus();
            completaValoresGerReportes([11]);
            arrParamGerReporte = arrayComponentesGerReportes;
            addCompNoObligatGerReportes([4]);
            break;
        case '16':
        case '17':
        case '19': 
        case '20':    
            $("#divGerReportesFechas").show();
            $("#divGerReportesFechas").focus();
            $("#divGerReportesExcel").show();
            saltoSiguiente("#txtfechaFinGerReportes", "#btnGenerarGerReportes");
            completaValoresGerReportes([12, 13]);
            arrParamGerReporte = arrayComponentesGerReportes;
            if (sel === '16') {
                $("#divGerReportesSinFonavi").show();
                addCompNoObligatGerReportes([5]);
            }
            break;
        default:
            $("#divGerReportesProvinciaDistrito").show();
            $("#divPD11_GerReportes").show();
            $("#divPD12_GerReportes").show();
            $("#divGerReportesAnioMes").before("<p class=pFlotante></p>");
            $("#divGerReportesAnioMes").show();
            completaValoresGerReportes([0, 1, 2]);
            arrParamGerReporte = arrayComponentesGerReportes;
            addCompNoObligatGerReportes([0, 1, 3]);
            autoSeleccionaProvinciaDistrito_GerReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdMesGerReportes", true);
            break;
    }
}

function creaTablaListadoGerReportes(mydataReportesGerencial) {
    jQuery("#list48GerReportes").jqGrid({
        data: mydataReportesGerencial,
        datatype: "local",
        height: 'auto',
        width: 'auto',
        rowNum: 30,
        rowList: [30],
        colNames: ['No', 'Tipo de Reporte', 'Reporte'],
        colModel: [
            {
                name: 'id',
                index: 'id',
                width: 25,
                sorttype: "int",
                align: 'center'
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
        // pager: "#plist48REP_CAT",
        viewrecords: true,
        sortname: 'id',
        groupingView: {
            groupField: ['name']
        },
        onSelectRow: function (rowid, status, e) {
//            var idInput = $.trim($("#listDuplicados_Mac").getCell(rowid,'duplicado')).split('"')[1];
            var idRadio = $("#list48GerReportes input[value='" + rowid + "']").attr("id");
            if (status) {
                mdch("#" + idRadio, true);
                seleccionarReporteGerReportes(rowid);
            }
        }
    });
}
function autoSeleccionaProvinciaDistrito_GerReportes(listaProvincias, usuarioProvincia, usuarioDistrito, idCompSiguiente, booTodos, componentes) {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaGerReportes",
        descCompProvincia: "#txtDescProvinciaGerReportes",
        idCompDistrito: "#txtIdDistritoGerReportes",
        descCompDistrito: "#txtDescDistritoGerReportes",
        idCompSiguiente: idCompSiguiente,
        booTodos: booTodos,
        funcionDistrito: funcionAutoCompDistrito_GerReportes,
        componentes: componentes
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function completaValoresGerReportes(arrComponentes) {
    arrayComponentesGerReportes = [];
    for (var i in arrComponentes) {
        switch (arrComponentes[i]) {
            case 0:
                arrayComponentesGerReportes = arrayComponentesGerReportes.concat([{
                        id: "#txtIdProvinciaGerReportes",
                        descripcion: "PROVINCIA",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "id_provincia"
                    }]);
                break;
            case 1:
                arrayComponentesGerReportes = arrayComponentesGerReportes.concat([{
                        id: "#txtIdDistritoGerReportes",
                        descripcion: "DISTRITO",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "id_distrito"
                    }]);
                break;

            case 2:
                arrayComponentesGerReportes = arrayComponentesGerReportes.concat([{
                        id: "#txtIdMesGerReportes",
                        descripcion: "MES",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "mes"
                    }, {
                        id: "#txtIdAnioGerReportes",
                        descripcion: "A&NtildeO",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "anio"
                    }]);
                break;
            case 3:
                arrayComponentesGerReportes = arrayComponentesGerReportes.concat([{
                        id: "#txtIdTipoNotaGerReportes",
                        descripcion: "TIPO_NOTA",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "P_TIPO_NOTA"
                    }]);
                break;
            case 4:
                arrayComponentesGerReportes = arrayComponentesGerReportes.concat([{
                        id: "#txtIdZonalGerReportes",
                        descripcion: "ZONAL",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "P_ZONAL"
                    }]);
                break;
            case 5:
                arrayComponentesGerReportes = arrayComponentesGerReportes.concat([{
                        id: "#txtIdLocalidadGerReportes",
                        descripcion: "LOCALIDAD",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "P_LOCALIDAD"
                    }]);
                break;
            case 6:
                arrayComponentesGerReportes = arrayComponentesGerReportes.concat([{
                        id: "#txtIdTipoBusquedaEmpresarialGerReportes",
                        descripcion: "TIPO_B\xDASQUEDA",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "P_EMPRESA"
                    }]);
                break;
            case 7:
                arrayComponentesGerReportes = arrayComponentesGerReportes.concat([{
                        id: "#txtIdMesInicialGerReportes",
                        descripcion: "MES_INICIAL",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "mesInicial"
                    }, {
                        id: "#txtIdAnioInicialGerReportes",
                        descripcion: "A&NtildeO_INICIAL",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "anioInicial"
                    }, {
                        id: "#txtIdMesFinalGerReportes",
                        descripcion: "MES_FINAL",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "mesFinal"
                    }, {
                        id: "#txtIdAnioFinalGerReportes",
                        descripcion: "A&NtildeO_FINAL",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "anioFinal"
                    }]);
                break;
            case 8:
                arrayComponentesGerReportes = arrayComponentesGerReportes.concat([{
                        id: "#txtIdSectOperGerReportes_SE",
                        descripcion: "SECTOR_OPERACIONAL",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "id_sector_operacional"
                    }]);
                break;
            case 9:
                arrayComponentesGerReportes = arrayComponentesGerReportes.concat([{
                        id: "#txtfechaSolaGerReportes",
                        descripcion: "FECHA",
                        tipoDato: TIPO_DATO.DATE,
                        key: "fecha"
                    }]);
                break;
            case 10:
                arrayComponentesGerReportes = arrayComponentesGerReportes.concat([{
                        "id": "#chkExcelRep_Ger",
                        "descripcion": "EXPORTAR_A_EXCEL",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "exportar"
                    }]);
                break;
            case 11:
                arrayComponentesGerReportes = arrayComponentesGerReportes.concat([{
                        "id": "#txtIdTipoServicioGerRep",
                        "descripcion": "TIPO_CONEXI\xD3N",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_tipo_conexion"
                    }]);
                break;
            case 12:
                arrayComponentesGerReportes = arrayComponentesGerReportes.concat([{
                        id: "#txtfechaInicioGerReportes",
                        descripcion: "FECHA_INICIO",
                        tipoDato: TIPO_DATO.DATE,
                        key: "fecha_inicio"
                    }]);
                break;
            case 13:
                arrayComponentesGerReportes = arrayComponentesGerReportes.concat([{
                        id: "#txtfechaFinGerReportes",
                        descripcion: "FECHA_FIN",
                        tipoDato: TIPO_DATO.DATE,
                        key: "fecha_fin"
                    }]);
                break;
        }
    }
}
function habilitarGerReportes() {
    $("#msjGerReportes").text("");
    $("#btnGenerarGerReportes").button("option", "disabled", false);
}
function generarGerReportes() {
    $("#msjGerReportes").text("");
    var mensaje = evaluarCamposVacios(arrayComponentesGerReportes, null, true);
    if (isNotVacio(mensaje)) {
        setMensaje("#msjGerReportes", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
    } else {
        descargarGerReportes();
    }
}

function descargarGerReportes() {
    var numero_reporte = $('input[name=bGERREPORTES]:checked').attr('value');
    var formatoExceloPDF_GER_REPORTES = false;
    switch (numero_reporte) {
        case '9':
        case '5':
        case '6':
        case '11':
        case '13':
        case '14':
        case '15':
        case '16':
        case '17':
        case '18':
        case '19':
        case '20':     
            formatoExceloPDF_GER_REPORTES = true;
            break;
    }
    var dataReport = {
        filename: "reporte",
        format: (formatoExceloPDF_GER_REPORTES ? ($("#chkExcelRep_Ger").is(":checked") ? "xls" : "pdf") : "pdf"),
        nro_rep: numero_reporte,
        parametros: serializeParametrosRequest(arrParamGerReporte)
    };
    $.download('generarReporteGerencial.htm', $.param(dataReport), "btnGenerarGerReportes", "msjGerReportes", "GENERANDO REPORTE GERENCIAL",
            "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
}

function funcionAutoCompDistrito_GerReportes(idProvincia, componentes) {
    return function (idDistrito) {
        if (componentes !== null && componentes !== undefined && componentes.idCompSectOper !== undefined && componentes.idCompSectOper !== null)
            obtenerSectoresOperacionales(idProvincia, idDistrito, componentes.idCompSectOper, componentes.descCompSectOper, componentes.idCompSigSectOper, null, true);
    };
}

function addCompNoObligatGerReportes(arrComponentes) {
    for (var i in arrComponentes) {
        switch (arrComponentes[i]) {
            case 0:
                arrParamGerReporte = arrParamGerReporte.concat([{
                        id: "#txtDescProvinciaGerReportes",
                        tipoDato: TIPO_DATO.STRING,
                        key: "desc_provincia"
                    }]);
                break;
            case 1:
                arrParamGerReporte = arrParamGerReporte.concat([{
                        id: "#txtDescDistritoGerReportes",
                        tipoDato: TIPO_DATO.STRING,
                        key: "desc_distrito"
                    }]);
                break;
            case 2:
                arrParamGerReporte = arrParamGerReporte.concat([{
                        id: "#txtDescSectOperGerReportes_SE",
                        tipoDato: TIPO_DATO.STRING,
                        key: "desc_sector_operacional"
                    }]);
                break;
            case 3:
                arrParamGerReporte = arrParamGerReporte.concat([{
                        id: "#txtDescMesGerReportes",
                        tipoDato: TIPO_DATO.STRING,
                        key: "desc_mes"
                    }]);
                break;
            case 4:
                arrParamGerReporte = arrParamGerReporte.concat([{
                        id: "#txtDescTipoServicioGerRep",
                        tipoDato: TIPO_DATO.STRING,
                        key: "desc_tipo_conexion"
                    }]);
                break;
            case 5:
                arrParamGerReporte = arrParamGerReporte.concat([{
                        "id": "#chkSinFonaviRep_Ger",
                        "tipoDato": TIPO_DATO.BOOLEAN,
                        "key": "flag_fonavi",
                        "tipoComp": "checkbox"
                    }]);
                break;
        }
    }
}