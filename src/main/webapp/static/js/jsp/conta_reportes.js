var arrayComponentes_CONTA;
var arrayParameters_CONTA;
function inicializar_conta_reportes() {
    $("input[name=bREP_CONTA]").click(function () {
        $("#list48REP_CONTA").setSelection($(this).val());
    });
    $("#btnGenerarREP_CONTA").click(function () {
        generarReporteContabilidad();
    });
    buscaEscogeSuministro({
        input: '#txt_numInscripcionREP_CONTA',
        btn: null,
        next: "#txt_id_mesInic_CONTA"
    });
    $("#txt_fechaInicioRep_Conta").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        //maxDate: fechaActual
        onSelect: function () {
            $("#txt_fechaFinRep_Conta").datepicker("option", "minDate", $("#txt_fechaInicioRep_Conta").val());
            if ($('input[name=bREP_CONTA]:checked').attr('value') === '5') {
                var fecha = $("#txt_fechaInicioRep_Conta").datepicker("getDate");
                fecha.setDate(fecha.getDate() + 30);
                convierteFormatoFecha(fecha, 'dd/mm/yyyy')
                $("#txt_fechaFinRep_Conta").datepicker("option", "maxDate", convierteFormatoFecha(fecha, 'dd/mm/yyyy'));
            } else {
                $("#txt_fechaFinRep_Conta").datepicker("option", "maxDate", '');
            }
            setTimeout(function () {
                $("#txt_fechaFinRep_Conta").focus();
            }, 100);
        }
    });
    $("#txt_fechaInicioRep_Conta").mask("99/99/9999");
    $("#txt_fechaFinRep_Conta").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy'
    });
    $("#txt_fechaFinRep_Conta").mask("99/99/9999");
}
function seleccionarReporteREP_CONTA(sel) {
    $("#msjREP_CONTA").text("");
    $("#btnGenerarREP_CONTA").button("option", "disabled", false);
//    var sel=$('input[name=bREP_CONTA]:checked').attr('value');
    $(".divReporteConta").each(function () {
        $(this).hide();
    });
    $(".divReporteConta").find("input[type=text]").val("");
    var componentes = {};
    switch (sel) {
        case '1':
            asignarValorAC("#txtIdCicloREP_CONTA", "#txtDescCicloREP_CONTA", "");
            asignarValorAC("#txt_id_mesREP_CONTA", "#txt_desc_mesREP_CONTA", "");
            asignarValorAC("#txt_id_anioREP_CONTA", "#txt_desc_anioREP_CONTA", "");
            $("#div_REP_CONTA_7").show();
            $("#div_Provincia_CONTA").show();
            $("#div_Distrito_CONTA").show();
            $("#div_Ciclo_CONTA").show();
            $("#div_Sector_CONTA").show();
            $("#div_Mes_Ano_CONTA").show();
            $("#div_TipoMomentoAsientosContablesREP_CONTA").show();
            completaValores_CONTA([1, 2, 9, 4, 3, 14]);
            componentes = {
                idCompProvincia: "#txtIdProvinciaREP_CONTA",
                descCompProvincia: "#txtDescProvinciaREP_CONTA",
                idCompDistrito: "#txtIdDistritoREP_CONTA",
                descCompDistrito: "#txtDescDistritoREP_CONTA",
                idCompCiclo: "#txtIdCicloREP_CONTA",
                descCompCiclo: "#txtDescCicloREP_CONTA",
                idCompSigCiclo: "#txt_id_mesREP_CONTA"
            };
            autoSeleccionaProvinciaDistrito_CONTAReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdCicloREP_CONTA", componentes);
            saltoSiguiente("#txt_id_anioREP_CONTA", "#txtIdMomentoAsientoContableREP_CONTA");
            break;
        case '2':
            $("#div_TipoDocumentoPagoREP_CONTA").show();
            $("#div_DocumentoBuscarREP_CONTA").show();
            $("#div_TipoMomentoAsientosContablesREP_CONTA").show();
            $("#txtIdDocumentoPagoREP_CONTA").focus();
            saltoSiguiente("#txtSerieReciboREP_CONTA", "#txtNumeroReciboREP_CONTA");
            saltoSiguiente("#txtNumeroReciboREP_CONTA", "#txtVerReciboREP_CONTA");
            saltoSiguiente("#txtVerReciboREP_CONTA", "#txtIdMomentoAsientoContableREP_CONTA");
            completaValores_CONTA([14, 15, 16]);
            break;
        case '3':
            asignarValorAC("#txt_id_mesREP_CONTA", "#txt_desc_mesREP_CONTA", "");
            asignarValorAC("#txt_id_anioREP_CONTA", "#txt_desc_anioREP_CONTA", "");
            $("#div_Mes_Ano_CONTA").show();
            $("#div_TipoMovimientoAsientosContablesREP_CONTA").show();
            $("#txt_id_mesREP_CONTA").focus();
            saltoSiguiente("#txt_id_anioREP_CONTA", "#txtIdMovimientoAsientoContableREP_CONTA");
            completaValores_CONTA([3, 4, 17]);
            break;
        case '4':
            $("#div_Mes_Ano_CONTA").show();
            $("#div_Rep_ExportarExcel_REP_CONTA").show();
            $("#txt_id_mesREP_CONTA").focus();
            saltoSiguiente("#txt_id_anioREP_CONTA", "#btnGenerarREP_CONTA");
            completaValores_CONTA([3, 4]);
            break;
        case '5':
        case '6':
            $("#div_Fechas_Rep_Conta").show();
//            $("#div_Rep_ExportarCSV_REP_CONTA").show();
            saltoSiguiente("#txt_fechaInicioRep_Conta", "#txt_fechaFinRep_Conta");
            saltoSiguiente("#txt_fechaFinRep_Conta", "#btnGenerarREP_CONTA");
            completaValores_CONTA([18, 19]);
            if (sel == '6') {
                $("#div_Rep_ExportarExcel_REP_CONTA").show();
            }
            break;
        case '7':
            $("#div_Rep_ExportarExcel_REP_CONTA").show();
            completaValores_CONTA([]);
            break;
        case '8':
            $("#divLocalidadRepConta").show();
            $("#div_Fechas_Rep_Conta").show();
            $("#div_Rep_ExportarExcel_REP_CONTA").show();
            $("#txtIdLocalidadRepConta").focus();
            completaValores_CONTA([20,18,19]);
            break;
        case '9':
            $("#div_Mes_Ano_CONTA").show();
            $("#div_Rep_ExportarExcel_REP_CONTA").show();
            $("#div_Rep_SoloConSuministro_REP_CONTA").show();
            $("#txt_id_mesREP_CONTA").focus();
            saltoSiguiente("#txt_id_anioREP_CONTA", "#btnGenerarREP_CONTA");
            completaValores_CONTA([3, 4]);
            break;
    }
}
function habilitarREP_CONTA() {
    $("#msjREP_CONTA").text("");
    $("#btnGenerarREP_CONTA").button("option", "disabled", false);
}
function completaValores_CONTA(arrComponentes) {
    arrayComponentes_CONTA = [];
    for (var i in arrComponentes) {
        switch (arrComponentes[i]) {
            case 0:
                arrayComponentes_CONTA = arrayComponentes_CONTA.concat([{
                        "id": "#txt_numInscripcionREP_CONTA",
                        "descripcion": "SUMINISTRO"
                    }]);
                break;
            case 1:
                arrayComponentes_CONTA = arrayComponentes_CONTA.concat([{
                        "id": "#txtIdProvinciaREP_CONTA",
                        "descripcion": "PROVINCIA"
                    }]);
                break;
            case 2:
                arrayComponentes_CONTA = arrayComponentes_CONTA.concat([{
                        "id": "#txtIdDistritoREP_CONTA",
                        "descripcion": "DISTRITO"
                    }]);
                break;
            case 3:
                arrayComponentes_CONTA = arrayComponentes_CONTA.concat([{
                        "id": "#txt_id_anioREP_CONTA",
                        "descripcion": "A&Ntilde;O"
                    }]);
                break;
            case 4:
                arrayComponentes_CONTA = arrayComponentes_CONTA.concat([{
                        "id": "#txt_id_mesREP_CONTA",
                        "descripcion": "MES"
                    }]);
                break;
            case 5:
                arrayComponentes_CONTA = arrayComponentes_CONTA.concat([{
                        "id": "#txt_id_mesInic_CONTA",
                        "descripcion": "MES_INICIAL"
                    }]);
                break;
            case 6:
                arrayComponentes_CONTA = arrayComponentes_CONTA.concat([{
                        "id": "#txt_id_anioInic_CONTA",
                        "descripcion": "A&Ntilde;O_INICIAL"
                    }]);
                break;
            case 7:
                arrayComponentes_CONTA = arrayComponentes_CONTA.concat([{
                        "id": "#txt_id_mesFin_CONTA",
                        "descripcion": "MES_FINAL"
                    }]);
                break;
            case 8:
                arrayComponentes_CONTA = arrayComponentes_CONTA.concat([{
                        "id": "#txt_id_anioFin_CONTA",
                        "descripcion": "A&Ntilde;O_FINAL"
                    }]);
                break;
            case 9:
                arrayComponentes_CONTA = arrayComponentes_CONTA.concat([{
                        "id": "#txtIdCicloREP_CONTA",
                        "descripcion": "CICLO"
                    }]);
                break;
            case 10:
                arrayComponentes_CONTA = arrayComponentes_CONTA.concat([{
                        "id": "#txtIdGrupo_CONTA",
                        "descripcion": "GRUPO"
                    }]);
                break;
            case 11:
                arrayComponentes_CONTA = arrayComponentes_CONTA.concat([{
                        "id": "#txtIdSectorREP_CONTA",
                        "descripcion": "SECTOR"
                    }]);
                break;
            case 12:
                arrayComponentes_CONTA = arrayComponentes_CONTA.concat([{
                        "id": "#txtIdRutaREP_CONTA",
                        "descripcion": "RUTA"
                    }]);
                break;
            case 13:
                arrayComponentes_CONTA = arrayComponentes_CONTA.concat([{
                        "id": "#txtIdOrigenConsumoREP_CONTA",
                        "descripcion": "TIPO_FACTURACI&Oacute;N"
                    }]);
                break;
            case 14:
                arrayComponentes_CONTA = arrayComponentes_CONTA.concat([{
                        "id": "#txtIdMomentoAsientoContableREP_CONTA",
                        "descripcion": "TIPO_MOMENTO_ASIENTO_CONTABLE"
                    }]);
                break;
            case 15:
                arrayComponentes_CONTA = arrayComponentes_CONTA.concat([{
                        "id": "#txtIdDocumentoPagoREP_CONTA",
                        "descripcion": "TIPO_DOCUMENTO"
                    }]);
                break;
            case 16:
                arrayComponentes_CONTA = arrayComponentes_CONTA.concat([{
                        "id": "#txtSerieReciboREP_CONTA",
                        "descripcion": "SERIE_DOCUMENTO"
                    }, {
                        "id": "#txtNumeroReciboREP_CONTA",
                        "descripcion": "N\xDAMERO_DOCUMENTO"
                    }, {
                        "id": "#txtVerReciboREP_CONTA",
                        "descripcion": "VERIFICACI\xD3N_DOCUMENTO"
                    }]);
                break;
            case 17:
                arrayComponentes_CONTA = arrayComponentes_CONTA.concat([{
                        "id": "#txtIdMovimientoAsientoContableREP_CONTA",
                        "descripcion": "TIPO_MOVIMIENTO_CONTABLE"
                    }]);
                break;
            case 18:
                arrayComponentes_CONTA = arrayComponentes_CONTA.concat([{
                        "id": "#txt_fechaInicioRep_Conta",
                        "descripcion": "fecha_inicio"
                    }]);
                break;
            case 19:
                arrayComponentes_CONTA = arrayComponentes_CONTA.concat([{
                        "id": "#txt_fechaFinRep_Conta",
                        "descripcion": "fecha_fin"
                    }]);
                break;
            case 20:
                arrayComponentes_CONTA = arrayComponentes_CONTA.concat([{
                        "id": "#txtIdLocalidadRepConta",
                        "descripcion": "localidad"
                    }]);
                break;
        }
    }
}
function autoSeleccionaProvinciaDistrito_CONTAReportes(listaProvincias, usuarioProvincia, usuarioDistrito, idCompSiguiente, componentes) {

    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: componentes.idCompProvincia, //"#txtIdProvinciaREP_CONTA",
        descCompProvincia: componentes.descCompProvincia, //"#txtDescProvinciaREP_CONTA",
        idCompDistrito: componentes.idCompDistrito, //"#txtIdDistritoREP_CONTA",
        descCompDistrito: componentes.descCompDistrito, //"#txtDescDistritoREP_CONTA",
        idCompSiguiente: idCompSiguiente,
        funcionDistrito: funcionAutoCompDistrito_CONTAReportes,
        componentes: componentes
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function after_ready_conta_reportes(listaAnio, listaMes, fechaActual, listaTipoConsumo, listaTipoMomentoAsientosContables, listaTipoDocumento, listaTipoMovimientoAsientoContable, mydataReportesCONTA, listaLocalidad) {
    cargaDataAutoComp(listaMes, "#txt_id_mesREP_CONTA", "#txt_desc_mesREP_CONTA", "#txt_id_anioREP_CONTA", null, null, "20002");
    cargaDataAutoComp(listaAnio, "#txt_id_anioREP_CONTA", "#txt_desc_anioREP_CONTA", "#btnGenerarREP_CONTA", null, null, "20001");
    cargaDataAutoComp(listaMes, "#txt_id_mesInic_CONTA", "#txt_desc_mesInic_CONTA", "#txt_id_anioInic_CONTA", null, null, "20002");
    cargaDataAutoComp(listaAnio, "#txt_id_anioInic_CONTA", "#txt_desc_anioInic_CONTA", "#txt_id_mesFin_CONTA", null, null, "20001");
    cargaDataAutoComp(listaMes, "#txt_id_mesFin_CONTA", "#txt_desc_mesFin_CONTA", "#txt_id_anioFin_CONTA", null, null, "20002");
    cargaDataAutoComp(listaAnio, "#txt_id_anioFin_CONTA", "#txt_desc_anioFin_CONTA", "#btnGenerarREP_CONTA", function (id) {
        var a1 = (eval($("#txt_id_mesInic_CONTA").val()) + eval($("#txt_id_anioInic_CONTA").val()) * 12);
        var a2 = (eval($("#txt_id_mesFin_CONTA").val()) + eval(id) * 12);
        if (a1 > a2) {
            $("#msjREP_CONTA").html("<span class='lbFracaso'>RANGOS INCORRECTOS,LA PERIODO INICIAL DEBE SER MENOR</span>");
        } else {
            $("#msjREP_CONTA").html("<span class='lbFracaso'></span>");
        }

    });
    cargaDataAutoComp(listaTipoConsumo, "#txtIdOrigenConsumoREP_CONTA", "#txtDescOrigenConsumoREP_CONTA", "#btnGenerarREP_CONTA", null, null, "4002");
    cargaDataAutoComp(listaTipoMomentoAsientosContables, "#txtIdMomentoAsientoContableREP_CONTA", "#txtDescMomentoAsientoContableREP_CONTA", "#btnGenerarREP_CONTA");
    cargaDataAutoComp(listaTipoDocumento, "#txtIdDocumentoPagoREP_CONTA", "#txtDescDocumentoPagoREP_CONTA", "#txtSerieReciboREP_CONTA");
    cargaDataAutoComp(listaTipoMovimientoAsientoContable, "#txtIdMovimientoAsientoContableREP_CONTA", "#txtDescMovimientoAsientoContableREP_CONTA", "#btnGenerarREP_CONTA");
    listaLocalidad.push({
        id: "0",
        descripcion: "TODAS"
    });
    listaLocalidad.sort(sortById);
    cargaDataAutoComp(listaLocalidad, "#txtIdLocalidadRepConta", "#txtDescLocalidadRepConta", "#txt_fechaInicioRep_Conta");
    jQuery("#list48REP_CONTA").jqGrid({
        data: mydataReportesCONTA,
        datatype: "local",
        height: 'auto',
        width: 'auto',
        rowList: [15],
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
                width: 500,
                align: 'left',
                classes: 'textUpper'
            },
            {
                name: 'name',
                index: 'name',
                width: 100,
                align: 'center',
                editable: true
            }
        ],
        pager: "#plist48REP_CONTA",
        viewrecords: true,
        sortname: 'id',
        groupingView: {
            groupField: ['name']
        },
        onSelectRow: function (rowid, status, e) {
//            var idInput = $.trim($("#listDuplicados_Mac").getCell(rowid,'duplicado')).split('"')[1];            
            var idRadio = $("#list48REP_CONTA input[value='" + rowid + "']").attr("id");
            if (status) {
                mdch("#" + idRadio, true);
                seleccionarReporteREP_CONTA(rowid);
            }
        }
    });
    $.addBtnImprimir("#list48REP_CONTA");
    $("#btnGenerarREP_CONTA").button();
    $("#btnGenerarREP_CONTA").button("option", "disabled", true);

    estilizaBoton("#btnGenerarREP_CONTA", BTN.GENERAR);
    $(".divReporteConta").each(function () {
        $(this).hide();
    });
}
var todosSectoresRep_CONTA = true;
function funcionAutoCompDistrito_CONTAReportes(idProvincia, componentes) {
    return function (idDistrito) {
        if (componentes.idCompSector !== undefined && componentes.idCompSector !== null)
            obtenerSectorComercial(idProvincia, idDistrito, componentes.idCompSector, componentes.descCompSector, componentes.idCompSigSector,
                    function (idSectorComercial) {
                        var sel = $('input[name=bREP_CONTA]:checked').attr('value');
                        if (sel === 11 && idSectorComercial !== 0)
                            todosSectoresRep_CONTA = false;
                        else
                            todosSectoresRep_CONTA = true;
                        if (componentes.idCompRuta !== undefined && componentes.idCompRuta !== null)
                            obtenerRutasReparto(idProvincia, idDistrito, idSectorComercial, componentes.idCompRuta, componentes.descCompRuta, componentes.idCompSigRuta, function () {}, todosSectoresRep_CONTA);
                    },
                    true, false);
        if (componentes.idCompCiclo !== undefined && componentes.idCompCiclo !== null)
            obtenerCiclos(idProvincia, idDistrito, componentes.idCompCiclo, componentes.descCompCiclo, componentes.idCompSigCiclo, null, false, false);

    };
}
function habilitarREP_CONTA() {
    $("#msjREP_CONTA").text("");
    $("#btnGenerarREP_CONTA").button("option", "disabled", false);
}
function generarReporteContabilidad() {
    $("#msjREP_CONTA").text("");
    var formatoExceloPDF_CONTA_REPORTES = false;
    var formatoCSV_CONTA_REPORTES = false;
    switch ($('input[name=bREP_CONTA]:checked').attr('value')) {
        case '4':
        case '6':
        case '7':
        case '8':
        case '9':
            formatoExceloPDF_CONTA_REPORTES = true;
            break;
        case '5':
            formatoCSV_CONTA_REPORTES = true;
            break;
    }
    var formatoElegido = (formatoCSV_CONTA_REPORTES ? "csv" : (formatoExceloPDF_CONTA_REPORTES ? ($("#chkExcelRep_CONTA").is(":checked") ? "xls" : "pdf") : "pdf"));
    var mensaje = evaluarCamposVacios(arrayComponentes_CONTA, null, true);
    if ($.trim(mensaje).length !== 0 || ($('input[name=bREP_CONTA]:checked').attr('value') === '3' && $("#txtIdRutaREP_CONTA").val() === 0))
    {
        if ($.trim(mensaje).length !== 0)
            $("#msjREP_CONTA").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        else
            $("#msjREP_CONTA").html("<span class='lbFracaso'>NO DISPONIBLE PARA: TODAS LAS RUTAS DE LECTURA. SELECCIONE UNA RUTA ESPECIFICA. " + mensaje + "</span>");
    } else
    {
        $("#chkCriticada_REP_CONTA").is(":checked") ? $("#chkValorREP_CONTA").val(1) : $("#chkValorREP_CONTA").val(0);
        $("#rdbValorREP_CONTA").val($('input:radio[name=rbREP_CONTA]:checked').val());
        $("#chkConSuministroREP_CONTA").val(valch("#chkSuministroRep_CONTA"));
        $("#btnGenerarREP_CONTA").button("option", "disabled", true);
        $("#txtIdProvinciaREP_CONTA_H").val($("#txtIdProvinciaREP_CONTA").val());
        $("#txtIdDistritoREP_CONTA_H").val($("#txtIdDistritoREP_CONTA").val());
        var enio = $("#formREP_CONTA").serialize();
        $.download('GenerarReporteContabilidad.htm', 'filename=reporte&format=' + formatoElegido + '&' + enio, "btnGenerarREP_CONTA", "msjREP_CONTA", "GENERANDO REPORTE",
                "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
        $("#btnGenerarREP_CONTA").button("option", "disabled", true);
    }
}