/* 
 * @autor pk
 */
var arrayComponentes_Rec;
var arrayParametros_Rec;

function after_ready_rec_reportes(fechaActual, mydataReportesRecaudacion) {
    creaComponentesREP_REC(mydataReportesRecaudacion);
    saltoSiguiente("#txt_DNIRecauRep_REC", "#btnGenerarREP_REC");
    saltoSiguiente("#txt_fechaProcesoRep_REC", "#btnGenerarREP_REC");
    saltoSiguiente("#txtFechaRecaudacionRep_Rec", "#btnGenerarREP_REC");
    saltoSiguiente("#txtFechaPlanillaRep_Rec", "#btnGenerarREP_REC");
    saltoSiguiente("#txtSuministroRep_Rec", "#txtFechaInicioRep_Rec");
    saltoSiguiente("#txtFechaFinRep_Rec", "#btnGenerarREP_REC");
    saltoSiguiente("#txtTicketDepositoRep_Rec", "#btnGenerarREP_REC");
    saltoSiguiente("#txtCodigoGeneradoRep_Rec", "#btnGenerarREP_REC", null, null, function () {
        if (!campoRegExp("#txtCodigoGeneradoRep_Rec", "^(TR|CH)\\d{1,6}$")) {
            $("#mensaje_REC_REP").html("<span class='lbFracaso' >C\xD3DIGO NO V\xC1LIDO</span>")
            $("#txtCodigoGeneradoRep_Rec").select();
            $("#txtCodigoGeneradoRep_Rec").focus();
        } else {
            setMensaje("#mensaje_REC_REP", "", MSG.INFO);
        }
    });

    $("#btnGenerarREP_REC").button("option", "disabled", true);
    $(".divReporteRec").each(function () {
        $(this).hide();
    });
    $("#divCompHtmlReporteRep_Rec").hide();

    $("#txt_fechaInicioRep_REC").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });

    $("#txt_fechaProcesoRep_REC").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });

    $("#txtFechaRecaudacionRep_Rec").datepicker({
        firstDay: 1,
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txtFechaRecaudacionRep_Rec").mask("99/99/9999");
    $("#txtFechaPlanillaRep_Rec").datepicker({
        firstDay: 1,
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txtFechaPlanillaRep_Rec").mask("99/99/9999");
    $("#txtFechaInicioRep_Rec").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function () {
            $("#txtFechaFinRep_Rec").datepicker("option", "minDate", $("#txtFechaInicioRep_Rec").val());
            if ($('input[name=bREP_REC]:checked').attr('value') === '18') {
                var fecha = $("#txtFechaInicioRep_Rec").datepicker("getDate");
                fecha.setDate(fecha.getDate() + 30);
                convierteFormatoFecha(fecha, 'dd/mm/yyyy');
                $("#txtFechaFinRep_Rec").datepicker("option", "maxDate", convierteFormatoFecha(fecha, 'dd/mm/yyyy'));
            } else {
                $("#txtFechaFinRep_Rec").datepicker("option", "maxDate", '');
            }
            setTimeout(function () {
                $("#txtFechaFinRep_Rec").focus();
            }, 100);
        }
    });
    $("#txtFechaInicioRep_Rec").mask("99/99/9999");
    $("#txtFechaFinRep_Rec").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txtFechaFinRep_Rec").mask("99/99/9999");


    cargaDataAutoComp(listaMes, "#txtIdMesRep_Rec", "#txtDescMesRep_Rec", "#txtIdAnioRep_Rec", null, null, "20002");
    cargaDataAutoComp(listaAnio, "#txtIdAnioRep_Rec", "#txtDescAnioRep_Rec", "#btnGenerarREP_REC", null, null, "20001");
    cargaDataAutoComp(listaEstVouchers, "#txtIdEstVoucherRep_Rec", "#txtDescEstVoucherRep_Rec", "#txtIdMesRep_Rec", null, null, "5006");
    cargaDataAutoComp(listaBancos, "#txtIdEntFinancieraRep_Rec", "#txtDescEntFinancieraRep_Rec", "#txtFechaPlanillaRep_Rec", null, 1, '5002');
    cargaDataAutoComp(listaMes, "#txtIdMesNuevoRep_Rec", "#txtDescMesNuevoRep_Rec", "#txtIdAnioNuevoRep_Rec", null, null, "20002");
    cargaDataAutoComp(listaAnio, "#txtIdAnioNuevoRep_Rec", "#txtDescAnioNuevoRep_Rec", "#txtIdEntFinancieraNuevoRep_Rec", null, null, "20001");
    cargaDataAutoComp(listaBancos, "#txtIdEntFinancieraNuevoRep_Rec", "#txtDescEntFinancieraNuevoRep_Rec", "#btnGenerarREP_REC", null, 1, '5002');
    cargaDataAutoComp(listaOperacionFinanciera, "#txtIdOperacionFinancieraRep_Rec", "#txtDescOperacionFinancieraRep_Rec", "#txtSuministroRep_Rec", null, 1, '9051');
    cargaDataAutoComp(listaOperacionFinanciera, "#txtIdAccionRep_Rec", "#txtDescAccionRep_Rec", "#txtFechaInicioRep_Rec", null, 1, '9051');
    cargaDataAutoComp(listaRecaudadores, "#txt_DNIRecauRep_REC", "#txt_NombresRecauRep_REC", "#txtFechaInicioRep_Rec");
    cargaDataAutoComp(agregaItemTodos(listaEstadoAfiliacionVisanet).sort(sortById), "#txtIdEstadoAfiliacionRep_Rec", "#txtDescEstadoAfiliacionRep_Rec", "#btnGenerarREP_REC", null, 1, '9089');
    $("#txtCodigoGeneradoRep_Rec").focus(function () {
        $("#txtCodigoGeneradoRep_Rec").select();
    });
    buscaEscogeSuministro({
        input: "#txtSuministroRep_Rec",
        next: "#txtFechaInicioRep_Rec",
        btn: ""
    });
}

function autoSeleccionaProvinciaDistrito_RecReportes(listaProvincias, usuarioProvincia, usuarioDistrito, idCompSiguiente, componentes) {
    console.log(listaProvincias);
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: componentes.idCompProvincia, //"#txtIdProvinciaRep_Med",
        descCompProvincia: componentes.descCompProvincia, //"#txtDescProvinciaRep_Med",
        idCompDistrito: componentes.idCompDistrito, //"#txtIdDistritoRep_Med",        
        descCompDistrito: componentes.descCompDistrito, //"#txtDescDistritoRep_Med",
        idCompSiguiente: idCompSiguiente,
        funcionDistrito: funcionAutoCompDistrito_RecReportes,
        booTodos: (componentes.booTodos == true ? componentes.booTodos : false),
        componentes: componentes
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}

function funcionAutoCompDistrito_RecReportes(idProvincia, componentes) {
    return function (idDistrito) {
        if (componentes.idCompSector !== undefined && componentes.idCompSector !== null)
            obtenerSectorComercial(idProvincia, idDistrito, componentes.idCompSector, componentes.descCompSector, componentes.idCompSigSector,
                    function (idSectorComercial) {
                        var sel = $('input[name=bREP_REC]:checked').attr('value');
                        if (sel == 11 && idSectorComercial != 0)
                            todosSectores = false;
                        else
                            todosSectores = true;
                        if (componentes.idCompRuta !== undefined && componentes.idCompRuta !== null)
                            obtenerRutasLectura(idProvincia, idDistrito, idSectorComercial, componentes.idCompRuta, componentes.descCompRuta, componentes.idCompSigRuta, function () {
                            }, todosSectores);
                    },
                    true);
        if (componentes.idCompCiclo !== undefined && componentes.idCompCiclo !== null)
            obtenerCiclos(idProvincia, idDistrito, componentes.idCompCiclo, componentes.descCompCiclo, componentes.idCompSigCiclo, null, true);

    };
}

function cargarOficinaDataAutoCompRep_Rec(booTodos, funcionExe) {
    var lOficinas = (booTodos !== undefined && booTodos !== null && booTodos) ? agregaItemTodos(listaOficinas) : listaOficinas;
    cargaDataAutoComp(lOficinas.sort(sortById), "#txtIdOficinaRep_Rec", "#txtDescOficinaRep_Rec", "#txtIdCarRep_Rec", funcionExe, 2, null, function () {
        getListaOficinasRecaudacionHabilitadas("#txtIdOficinaRep_Rec", "#txtDescOficinaRep_Rec", "#txtIdCarRep_Rec", booTodos, funcionExe);
    });
}

function cargarOficinaDataAutoCompRep_Rec_2(booTodos, funcionExe) {
    var lOficinas = (booTodos !== undefined && booTodos !== null && booTodos) ? agregaItemTodos(listaOficinas) : listaOficinas;
    cargaDataAutoComp(lOficinas.sort(sortById), "#txt_IdOficinaRep_REC", "#txt_DesOficinaRep_REC", "#txtIdCarRep_Rec", funcionExe, 2, null, function () {
        getListaOficinasRecaudacionHabilitadas("#txt_IdOficinaRep_REC", "#txt_DesOficinaRep_REC", "#txtIdCarRep_Rec", booTodos, funcionExe);
    });
}

function obtenerCarsPorOficinaRep_Rec() {
    return function (idCorrOficina) {
        obtenerCarsPorOficina(idCorrOficina, "#txtIdCarRep_Rec", "#txtDescCarRep_Rec", "#txtIdMesRep_Rec");
    };
}

function autoSeleccionaProvinciaDistrito_RecReportes(listaProvincias, usuarioProvincia, usuarioDistrito, idCompSiguiente) {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaRep_REC",
        descCompProvincia: "#txtDescProvinciaRep_REC",
        idCompDistrito: "#txtIdDistritoRep_REC",
        descCompDistrito: "#txtDescDistritoRep_REC",
        idCompSiguiente: idCompSiguiente,
        funcionDistrito: funcionAutoCompListaOficinas_RecReportes
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionAutoCompListaOficinas_RecReportes(idProvincia) {
    return function (idDistrito) {
        //obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloRep_Rec", "#txtDescCicloRep_Rec", "#txtIdEstadoPredioRep_Rec");
        getListaOficinasRecaudacionRec(idProvincia, idDistrito);
    };
}

function getListaOficinasRecaudacionRec(idProvincia, idDistrito) {
    ajaxGeneral("cargarListaOficinasProvDist.htm", {
        prov: idProvincia,
        dist: idDistrito
    }, function () {
    },
            function (datar) {
                ejecutarSuccessDefault(datar, function (msg, datat) {
                    var dat = JSON.parse(datat);
                    var lista_oficinas = dat;
                    cargaDataAutoComp(lista_oficinas, "#txtIdOficinaRep_REC", "#txt_DesOficinaRep_REC", "#btnGenerarREP_REC", null, 1, null, function (idProvincia, idDistrito) {
                        getListaOficinasRecaudacionRec(idProvincia, idDistrito);
                    }, null);

                }, function (msg) {
                }, function (msg) {
                });
            }, function () {
    }, function () {
    }, false);

}
function creaComponentesREP_REC(mydataReportesRecaudacion) {
    $("#btnGenerarREP_REC").button();
    estilizaBoton("#btnGenerarREP_REC", BTN.GENERAR);
    creaTablaRep_REC(mydataReportesRecaudacion);
    $("input[name=bREP_REC]").click(function () {
        $("#list48REP_REC").setSelection($(this).val());
    });
}

function seleccionarReporteREP_Rec(sel) {
    $("#btnGenerarREP_REC").button("option", "disabled", false);
//    var sel=$('input[name=bREP_REC]:checked').attr('value');
    adcoui("#btnGenerarREP_REC", true);
    $(".divReporteRec").each(function () {
        $(this).hide();
    });
    $("#mensaje_REC_REP").html("");
    $(".divReporteRec").find("input[type=text]").val("");
    var componentes = {};
    switch (sel) {
        case '1':
            $("#div_Rep_Rec_2").show();
            $("#divRR20").show();
            $("#divRR21").show();
            saltoSiguiente("#txt_fechaInicioRep_REC", "#txt_DNIRecauRep_REC");
            completaValores_Rec([2, 3]);
            arrayParametros_Rec = arrayComponentes_Rec;
            $("#txt_fechaInicioRep_REC").focus();
            break;
        case '2':
            $("#div_Rep_Rec_2").show();
            $("#divRR20").show();
            $("#divRR23").show();
            cargarOficinaDataAutoCompRep_Rec_2(false, null);
            completaValores_Rec([2, 4]);
            arrayParametros_Rec = arrayComponentes_Rec;
            saltoSiguiente("#txt_fechaInicioRep_REC", "#txt_IdOficinaRep_REC");
            saltoSiguiente("#txt_IdOficinaRep_REC", "#btnGenerarREP_REC");
            $("#txt_fechaInicioRep_REC").focus();
            break;
        case '3':
            $("#div_Rep_Rec_3").show();
            completaValores_Rec([5]);
            arrayParametros_Rec = arrayComponentes_Rec;
            break;
        case '4':
            $("#div_Rep_Rec_4").show();
            $("#div_Rep_Rec_5").show();
            $(".divComplementoOficRep_Rec").hide();
            $("#divCarRep_Rec").show();
            cargarOficinaDataAutoCompRep_Rec(false, obtenerCarsPorOficinaRep_Rec());
            completaValores_Rec([6, 7, 8, 9]);
            arrayParametros_Rec = arrayComponentes_Rec;
            agregaComponentesNoObligatoriosREP_REC([0, 1]);
            saltoSiguiente("#txtIdOficinaRep_Rec", "#txtIdCarRep_Rec");
            $("#txtIdOficinaRep_Rec").focus();
            break;
        case '5':
            $("#div_Rep_Rec_4").show();
            $("#div_Rep_Rec_5").show();
            $(".divComplementoOficRep_Rec").hide();
            $("#divEstadoVoucherRep_Rec").show();
            cargarOficinaDataAutoCompRep_Rec(false, null);
            completaValores_Rec([6, 8, 9, 10]);
            arrayParametros_Rec = arrayComponentes_Rec;
            agregaComponentesNoObligatoriosREP_REC([1, 2, 3]);
            saltoSiguiente("#txtIdOficinaRep_Rec", "#txtIdEstVoucherRep_Rec");
            $("#txtIdOficinaRep_Rec").focus();
            break;
        case '6':
            $("#div_Rep_Rec_4").show();
            $(".divComplementoOficRep_Rec").hide();
            $("#divFechaRecaudacionRep_Rec").show();
            cargarOficinaDataAutoCompRep_Rec(sel === '9', null);
            completaValores_Rec([6, 11]);
            arrayParametros_Rec = arrayComponentes_Rec;
            agregaComponentesNoObligatoriosREP_REC([3]);
            saltoSiguiente("#txtIdOficinaRep_Rec", "#txtFechaRecaudacionRep_Rec");
            $("#txtIdOficinaRep_Rec").focus();
            break;
        case '7':
            $("#div_Rep_Rec_7").show();
            $("#div_IdEntFinancieraRep_Rec").show();
            $("#div_FechaPlanillaRep_Rec").show();
            completaValores_Rec([12, 21]);
            arrayParametros_Rec = arrayComponentes_Rec;
            agregaComponentesNoObligatoriosREP_REC([4]);
            $("#txtIdEntFinancieraRep_Rec").focus();
            break;
        case '8':
            $("#div_Rep_Rec_8").show();
            completaValores_Rec([13, 14, 15]);
            arrayParametros_Rec = arrayComponentes_Rec;
            agregaComponentesNoObligatoriosREP_REC([5, 6]);
            $("#txtIdMesNuevoRep_Rec").focus();
            break;
        case '9':
            $("#div_Rep_Rec_4").show();
            $("#div_Rep_Rec_Fechas").show();
            $(".divComplementoOficRep_Rec").hide();
            $("#div_Rep_Rec_Excel").show();
            cargarOficinaDataAutoCompRep_Rec(false, null);
            completaValores_Rec([6, 17, 18]);
            arrayParametros_Rec = arrayComponentes_Rec;
            agregaComponentesNoObligatoriosREP_REC([3]);
            saltoSiguiente("#txtIdOficinaRep_Rec", "#txtFechaInicioRep_Rec");
            $("#txtIdOficinaRep_Rec").focus();
            break;
        case '10':
            $("#div_Rep_Rec_9").show();
            completaValores_Rec([16]);
            arrayParametros_Rec = arrayComponentes_Rec;
            $("#txtCodigoGeneradoRep_Rec").focus();
            break;
        case '11':
            $("#div_Rep_Rec_Fechas").show();
            $("#divChkMontoDisponibleRep_Rec").show();
            completaValores_Rec([17, 18]);
            arrayParametros_Rec = arrayComponentes_Rec;
            agregaComponentesNoObligatoriosREP_REC([7]);
            break;
        case '12':
            $("#div_Rep_Rec_OperacionFinaciera").show();
            $("#div_Rep_Rec_Fechas").show();
            $("#div_Rep_Rec_Excel").show();
            $("#txtIdOperacionFinancieraRep_Rec").focus();
            completaValores_Rec([19, 20, 17, 18]);
            arrayParametros_Rec = arrayComponentes_Rec;
            agregaComponentesNoObligatoriosREP_REC([8]);
            break;
        case '13':
            $("#div_Rep_Rec_7").show();
            $("#div_IdEntFinancieraRep_Rec").show();
            $("#div_Rep_Rec_Fechas").show();
            completaValores_Rec([12, 17, 18]);
            arrayParametros_Rec = arrayComponentes_Rec;
            $("#txtIdEntFinancieraRep_Rec").focus();
            break;
        case '14':
            $("#div_Rep_Rec_TicketDeposito").show();
            completaValores_Rec([22]);
//            $("#div_Rep_Rec_Excel").show();
            arrayParametros_Rec = arrayComponentes_Rec;
            $("#txtTicketDepositoRep_Rec").focus();
            break;
        case '15':
            $("#div_Rep_Rec_EstadoAfiliacion").show();
            $("#divEstadoAfiliacionRep_Rec").show();
            completaValores_Rec([23]);
            arrayParametros_Rec = arrayComponentes_Rec;
            $("#div_Rep_Rec_Excel").show();
            $("#txtIdEstadoAfiliacionRep_Rec").focus();
            break;
        case '16':
            $("#div_Rep_Rec_Fechas").show();
            $("#div_Rep_Rec_2").show();
            $("#divRR21").show();
            saltoSiguiente("#txt_DNIRecauRep_REC", "#txtFechaInicioRep_Rec");
            completaValores_Rec([3, 17, 18]);
            arrayParametros_Rec = arrayComponentes_Rec;
            $("#div_Rep_Rec_Excel").show();
            $("#txt_DNIRecauRep_REC").focus();
            break;
        case '17':
            $("#div_Rep_Rec_Accion").show();
            $("#div_Rep_Rec_Fechas").show();
            $("#div_Rep_Rec_Excel").show();
            $("#txtIdAccionRep_Rec").focus();
            completaValores_Rec([17, 18, 24]);
            arrayParametros_Rec = arrayComponentes_Rec;
            agregaComponentesNoObligatoriosREP_REC([9]);
            break;
        case '18':
            $("#div_Rep_Rec_Fechas").show();
            $("#div_Rep_Rec_Excel").show();
            $("#txtFechaInicioRep_Rec").focus();
            completaValores_Rec([17, 18]);
            arrayParametros_Rec = arrayComponentes_Rec;
            break;
        case '19':
            $("#div_Rep_Rec_Fechas").show();
            $("#div_Rep_Rec_Excel").show();
            $("#txtFechaInicioRep_Rec").focus();
            completaValores_Rec([17, 18]);
            arrayParametros_Rec = arrayComponentes_Rec;
            break;
        case '20':
            $("#div_Rep_Rec_5").show();
            completaValores_Rec([8, 9]);
            arrayParametros_Rec = arrayComponentes_Rec;
            break;
        case '21':
            $("#div_Rep_Rec_1").show();
            $("#div_Rep_Rec_Fechas").show();
            $("#div_Rep_Rec_Excel").show();
            completaValores_Rec([0, 1, 17, 18]);
            arrayParametros_Rec = arrayComponentes_Rec;
            componentes = {
                idCompProvincia: "#txtIdProvinciaRep_Med",
                descCompProvincia: "#txtDescProvinciaRep_Med",
                idCompDistrito: "#txtIdDistritoRep_Med",
                descCompDistrito: "#txtDescDistritoRep_Med"
            };
            autoSeleccionaProvinciaDistrito_RecReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtFechaInicioRep_Rec", componentes);
            break;

            break;
        case '22':
            $("#div_Rep_Rec_Fechas").show();
            completaValores_Rec([17, 18]);
            arrayParametros_Rec = arrayComponentes_Rec;
            break;
    }
}

function creaTablaRep_REC(mydataReportesRecaudacion) {
    jQuery("#list48REP_REC").jqGrid({
        data: mydataReportesRecaudacion,
        datatype: "local",
        height: 'auto',
        width: 'auto',
        rowList: [20],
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
        pager: "#plist48REP_REC",
        viewrecords: true,
        sortname: 'id',
        groupingView: {
            groupField: ['name']
        },
        onSelectRow: function (rowid, status, e) {
//            var idInput = $.trim($("#listDuplicados_Mac").getCell(rowid,'duplicado')).split('"')[1];
            var idRadio = $("#list48REP_REC input[value='" + rowid + "']").attr("id");
            if (status) {
                mdch("#" + idRadio, true);
                seleccionarReporteREP_Rec(rowid);
            }
        }
    });
    $.addBtnImprimir("#list48REP_REC");
}
function completaValores_Rec(arrComponentes) {
    arrayComponentes_Rec = [];
    for (var i in arrComponentes) {
        switch (arrComponentes[i]) {
            case 0:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        "id": "#txtIdProvinciaRep_REC",
                        "descripcion": "PROVINCIA",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_provincia"
                    }]);
                break;
            case 1:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        "id": "#txtIdDistritoRep_REC",
                        "descripcion": "DISTRITO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_distrito"
                    }]);
                break;
            case 2:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        "id": "#txt_fechaInicioRep_REC",
                        "descripcion": "FECHA_INICIO",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha_recaudacion"
                    }]);
                break;
            case 3:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        "id": "#txt_DNIRecauRep_REC",
                        "descripcion": "DNI_RECAUDADOR",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "id_usuario"
                    }
                ]);
                break;
            case 4:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        "id": "#txt_IdOficinaRep_REC",
                        "descripcion": "OFICINA_RECAUDACION",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_oficina"
                    }
                ]);
                break;
            case 5:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        "id": "#txt_fechaProcesoRep_REC",
                        "descripcion": "FECHA_PROCESO",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha_procesado"
                    }
                ]);
                break;
            case 6:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        "id": "#txtIdOficinaRep_Rec",
                        "descripcion": "OFICINA",
                        "tipoDato": TIPO_DATO.LONG,
                        "key": "id_oficina"
                    }
                ]);
                break;
            case 7:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        "id": "#txtIdCarRep_Rec",
                        "descripcion": "CAR",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_car"
                    }
                ]);
                break;
            case 8:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        "id": "#txtIdMesRep_Rec",
                        "descripcion": "MES",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "mes"
                    }
                ]);
                break;
            case 9:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        "id": "#txtIdAnioRep_Rec",
                        "descripcion": "A\xD1O",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "anio"
                    }
                ]);
                break;
            case 10:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        "id": "#txtIdEstVoucherRep_Rec",
                        "descripcion": "ESTADO_VOUCHER",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "id_est_voucher_t"
                    }
                ]);
                break;
            case 11:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        "id": "#txtFechaRecaudacionRep_Rec",
                        "descripcion": "FECHA_RECAUDACI\xD3N",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha"
                    }
                ]);
                break;
            case 12:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        id: "#txtIdEntFinancieraRep_Rec",
                        descripcion: "ENTIDAD_FINANCIERA",
                        tipoDato: TIPO_DATO.STRING,
                        key: "id_entidad_financiera_t"
                    }
                ]);
                break;
            case 13:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        "id": "#txtIdMesNuevoRep_Rec",
                        "descripcion": "MES",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "mes"
                    }
                ]);
                break;
            case 14:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        "id": "#txtIdAnioNuevoRep_Rec",
                        "descripcion": "AN\xD1",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "anio"
                    }
                ]);
                break;
            case 15:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        "id": "#txtIdEntFinancieraNuevoRep_Rec",
                        "descripcion": "ENTIDAD_FINANCIERA",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_entidad"
                    }
                ]);
                break;
            case 16:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        "id": "#txtCodigoGeneradoRep_Rec",
                        "descripcion": "C\xD3DIGO_GENERADO",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "codigo_generado"
                    }
                ]);
                break;
            case 17:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        "id": "#txtFechaInicioRep_Rec",
                        "descripcion": "FECHA_INICIO",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha_inicio"
                    }
                ]);
                break;
            case 18:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        "id": "#txtFechaFinRep_Rec",
                        "descripcion": "FECHA_FIN",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha_fin"
                    }
                ]);
                break;
            case 19:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        "id": "#txtIdOperacionFinancieraRep_Rec",
                        "descripcion": "OPERACI\xD3N",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_operacion_finaciera"
                    }
                ]);
                break;
            case 20:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        "id": "#txtSuministroRep_Rec",
                        "descripcion": "SUMINISTRO",
                        "tipoDato": TIPO_DATO.LONG,
                        "key": "suministro"
                    }
                ]);
                break;
            case 21:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        id: "#txtFechaPlanillaRep_Rec",
                        descripcion: "FECHA_PLANILLA",
                        tipoDato: TIPO_DATO.DATE,
                        key: "fecha_planilla"
                    }
                ]);
                break;
            case 22:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        id: "#txtTicketDepositoRep_Rec",
                        descripcion: "TICKET_DEP\xD3SITO",
                        tipoDato: TIPO_DATO.LONG,
                        key: "id_corr_ticket_deposito"
                    }
                ]);
                break;
            case 23:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        id: "#txtIdEstadoAfiliacionRep_Rec",
                        descripcion: "ESTADO_AFILIACI\xD3N",
                        tipoDato: TIPO_DATO.STRING,
                        key: "id_estado_afiliacion"
                    }
                ]);
                break;
            case 24:
                arrayComponentes_Rec = arrayComponentes_Rec.concat([{
                        "id": "#txtIdAccionRep_Rec",
                        "descripcion": "ACCI\xD3N",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_accion"
                    }
                ]);
                break;
        }
    }
}
function habilitar_REC() {
    $("#msjReporte").text("");
    $("#btnGenerarREP_REC").button("option", "disabled", false);
}
function limpia_espacios(id) {
    return $.trim(id);
}

function generarReporteREC() {
    $("#mensaje_REC_REP").text("");
    var mensaje = evaluarCamposVacios(arrayComponentes_Rec, null, true);
    $("#txtIdProvinciaRep_REC_H").val($("#txtIdProvinciaRep_REC").val());
    $("#txtIdDistritoRep_REC_H").val($("#txtIdDistritoRep_REC").val());
    $("#Usuario_Zonal_Rec").val($("#txtDescDistritoRep_REC").val());
    var nroReporte = $('input[name=bREP_REC]:checked').attr('value');
    if ($.trim(mensaje).length != 0)
    {
        $("#mensaje_REC_REP").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        var data = {
            nro_reporte: nroReporte,
            fecha: $("#txt_fechaInicioRep_REC").val(),
            id_provincia: $("#txtIdProvinciaRep_REC_H").val(),
            id_distrito: $("#txtIdDistritoRep_REC_H").val(),
            dni_recaudador: $("#txt_DNIRecauRep_REC").val(),
            id_oficina: (nroReporte === '2' ? $("#txt_IdOficinaRep_REC").val() : $("#txtIdOficinaRep_REC").val()),
            codigo_generado: $("#txtCodigoGeneradoRep_Rec").val().toUpperCase()
        };
        var formatoExceloPDF_Rep_Rec = false;
        switch (nroReporte) {
            case '10'://se verifica que tenga el formato valido
                if (!campoRegExp("#txtCodigoGeneradoRep_Rec", "^(TR|CH)\\d{1,6}$")) {
                    $("#mensaje_REC_REP").html("<span class='lbFracaso' >C\xD3DIGO NO V\xC1LIDO</span>")
                    $("#txtCodigoGeneradoRep_Rec").select();
                    $("#txtCodigoGeneradoRep_Rec").focus();
                    return false;
                } else {
                    setMensaje("#mensaje_REC_REP", "", MSG.INFO);
                }
                break;
            case '9':
            case '12':
            case '15':
            case '16':
            case '17':
            case '18':
            case '19':
            case '20':
            case '21':
            case '22':    
                formatoExceloPDF_Rep_Rec = true;
                break;
        }
        ajaxGeneral("verificarReportesRecaudacion.htm", data,
                function () {
                    $("#btnGenerarREP_REC").button("option", "disabled", true);
                },
                function (datar) {
                    var numero_reporte = $('input[name=bREP_REC]:checked').attr('value');
                    ejecutarSuccessDefault(datar, function (msg, datat) {
                        $("#mensaje_REC_REP").html(msg);
                        var dataReport = {
                            filename: "reporte",
                            format: (formatoExceloPDF_Rep_Rec ? ($("#chkExcelRep_Rec").is(":checked") ? "xls" : "pdf") : "pdf"), //Se valida de acuerdo al reporte
                            nro_rep: numero_reporte,
                            parametros: serializeParametrosRequest(arrayParametros_Rec)
                        };
                        $.download('GenerarReporteRecaudacion.htm', $.param(dataReport), "btnGenerarREP_REC", "mensaje_REC_REP", "GENERANDO REPORTE",
                                "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
                    }, function (msg) {
                        $("#mensaje_REC_REP").html(msg);
                        $("#btnGenerarREP_REC").button("option", "disabled", false);
                    }, function (msg) {
                        $("#mensaje_REC_REP").html(msg);
                        $("#btnGenerarREP_REC").button("option", "disabled", false);
                    });
                }, function () {
        }, function () {
        }, true);
    }

}

function agregaComponentesNoObligatoriosREP_REC(arrComponentes) {
    for (var i in arrComponentes) {
        switch (arrComponentes[i]) {
            case 0:
                arrayParametros_Rec = arrayParametros_Rec.concat([{
                        id: "#txtDescCarRep_Rec",
                        tipoDato: TIPO_DATO.STRING,
                        key: "desc_car"
                    }]);
                break;
            case 1:
                arrayParametros_Rec = arrayParametros_Rec.concat([{
                        "id": "#txtDescMesRep_Rec",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_mes"
                    }]);
                break;
            case 2:
                arrayParametros_Rec = arrayParametros_Rec.concat([{
                        "id": "#txtDescEstVoucherRep_Rec",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_est_voucher_t"
                    }]);
                break;
            case 3:
                arrayParametros_Rec = arrayParametros_Rec.concat([{
                        "id": "#txtDescOficinaRep_Rec",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_oficina"
                    }]);
                break;
            case 4:
                arrayParametros_Rec = arrayParametros_Rec.concat([{
                        id: "#txtDescEntFinancieraRep_Rec",
                        tipoDato: TIPO_DATO.STRING,
                        key: "desc_entidad_financiera_t"
                    }]);
                break;
            case 5:
                arrayParametros_Rec = arrayParametros_Rec.concat([{
                        id: "#txtDescEntFinancieraNuevoRep_Rec",
                        tipoDato: TIPO_DATO.STRING,
                        key: "desc_entidad"
                    }]);
                break;
            case 6:
                arrayParametros_Rec = arrayParametros_Rec.concat([{
                        id: "#txtDescMesNuevoRep_Rec",
                        tipoDato: TIPO_DATO.STRING,
                        key: "desc_mes"
                    }]);
                break;
            case 7:
                arrayParametros_Rec = arrayParametros_Rec.concat([{
                        "id": "#chkSoloConMontoDisponibleRep_Rec",
                        "tipoDato": TIPO_DATO.BOOLEAN,
                        "key": "flag_disponible",
                        "tipoComp": "checkbox"
                    }
                ]);
                break;
            case 8:
                arrayParametros_Rec = arrayParametros_Rec.concat([{
                        "id": "#txtDescOperacionFinancieraRep_Rec",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_operacion_financiera"
                    }
                ]);
                break;
            case 9:
                arrayParametros_Rec = arrayParametros_Rec.concat([{
                        "id": "#txtDescAccionRep_Rec",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_accion"
                    }]);
                break;
        }
    }
}
