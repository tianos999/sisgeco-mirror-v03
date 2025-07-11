/* 
 * @autor pk
 */
var arrayComponentes_Cob;
var arrayParameters_Cob;
var lista_temporal;
var tabSelREP_Cob = 0;
//function after_ready_rec_reportes( listaProvincias,usuarioProvincia, usuarioDistrito,listaAnio,listaMes, fechaActual){
function after_ready_cob_reportes(listaTipoPagoRecibo, listaAnio, listaMes, fechaActual, listaGrupos, listaEstadoPredio, listaSituacionAgua, listaClaseCategoria, listaModoConvenio,mydataReportesCobranza) {
    crearTablaCobREP_Mac(mydataReportesCobranza);
    crearTablaSaneREP_Mac();
    $("#tabsREP_Cob").tabs({
        select: function (a, ui) {
            tabSelREP_Cob = ui.index;
            switch (ui.index) {
                case 0:
                    $("#txtIdTablaREP_COB").val("#listCobREP_COB");
                    break;
                case 1:
                    $("#txtIdTablaREP_COB").val("#listSaneaREP_COB");
                    break;
            }
            ocultarybloquearREP_Cob();
        }
    });
    $("#btnGenerarREP_COB").button();    
    estilizaBoton("#btnGenerarREP_COB", BTN.GENERAR);
    cargaDataAutoComp(listaMes, "#txt_id_mes_REP_COB", "#txt_desc_mes_REP_COB", "#txt_id_anio_REP_COB", null, null, "20002");
    cargaDataAutoComp(listaAnio, "#txt_id_anio_REP_COB", "#txt_desc_anio_REP_COB", "#txtIdTipoPago_REP_COB", null, null, "20001");
    cargarGrupoRep_Cob(listaGrupos);
    cargaDataAutoComp(agregaItemTodos(listaTipoPagoRecibo), "#txtIdTipoPago_REP_COB", "#txtDescTipoPago_REP_COB", "#btnGenerarREP_COB");
    cargaDataAutoComp((agregaItemTodos(listaEstadoPredio)).sort(sortById), "#txtIdEstadoPredioRep_Cob", "#txtDescEstadoPredioRep_Cob", "#txtIdSitAguaRep_Cob", null, null, "3002");    
    cargaDataAutoComp(agregaItemTodos(listaSituacionAgua).sort(sortById), "#txtIdSitAguaRep_Cob", "#txtDescSitAguaRep_Cob", "#txtIdClaseCategoriaRep_Cob", null, null, "3003");
    cargaDataAutoComp(agregaItemTodos(listaClaseCategoria).sort(sortById), "#txtIdClaseCategoriaRep_Cob", "#txtDesClaseCategoriaRep_Cob", "#txtIdModoConvenioRep_Cob", null, null, "9029");
    cargaDataAutoComp(listaModoConvenio, "#txtIdModoConvenioRep_Cob", "#txtDesModoConvenioRep_Cob", "#btnGenerarREP_COB", null, null, "9030");
    cargaDataAutoComp(listaAccionesCR_Rep_Cob, "#txtIdAccion_Rep_Cob", "#txtDescAccion_Rep_Cob", "#txtIdProvinciaRep_Cob", function () {
        $("#txtIdProvinciaRep_Cob").focus();
    }, null, null);
    cargaDataAutoComp(listaTipoDocumentoCR_Rep_Cob, "#txtIdTipoDocumento_REP_COB", "#txtDescTipoDocumento_REP_COB", "#txt_numeroDocumentoRep_Cob", function () {
        $("#txt_numeroDocumentoRep_Cob").focus();
    }, null, null);
    asignarValorAC("#txtIdTipoPago_REP_COB", "#txtDescTipoPago_REP_COB", '-1');

    $(".divReporteCob").each(function () {
        $(this).hide();
    });
    $("#btnGenerarREP_COB").button("option", "disabled", true);
    asignarEventosREP_Cob(fechaActual);
}

function asignarEventosREP_Cob(fechaActual) {

    var dates = $("#txt_fechaInicioRep_Cob, #txt_fechaFinRep_Cob").datepicker({
        changeMonth: true,
        changeYear: true,
        numberOfMonths: 1,
        dateFormat: 'dd/mm/yy',
        onSelect: function (selectedDate) {
            var option = this.id == "txt_fechaInicioRep_Cob" ? "minDate" : "maxDate",
                    instance = $(this).data("datepicker");
            var date = $.datepicker.parseDate(
                    instance.settings.dateFormat ||
                    $.datepicker._defaults.dateFormat,
                    selectedDate, instance.settings);
            dates.not(this).datepicker("option", option, date);
            if (this.id == "txt_fechaInicioRep_Cob") {
                var depart = $.datepicker.parseDate('dd/mm/yy', selectedDate);
                var sel = $('input[name=bREP_COB]:checked').attr('value');
                if (sel == '3' || sel == '4')
                {
                    depart.setDate(depart.getDate() + parseInt('35'));
                    dates.not(this).datepicker("option", "maxDate", depart);
                }
            }
        }
    });
    $("#txt_fechaInicioRep_Cob").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txt_fechaFinRep_Cob").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txt_fechaInicioRep_Cob").click(function () {
        $("#txt_fechaInicioRep_Cob").val("");
        $("#txt_fechaFinRep_Cob").val("");
    });

    $("input[name=bREP_COB]").click(function () {
        $($("#txtIdTablaREP_COB").val()).setSelection($(this).val());
    });
    buscaEscogeSuministro({
        input: '#txt_numInscripcionRep_Cob',
        btn: '#btnGenerarREP_COB'
    });

    $("#txtIdTablaREP_COB").val("#listCobREP_COB");
}

function seleccionarReporteREP_Cob(sel) {
    $("#btnGenerarREP_COB").button("option", "disabled", false);
    $("#mensaje_COB_REP").html("");
    $(".divReporteCob").each(function () {
        $(this).hide();
    });
    $(".divReporteCob").find("input[type=text]").val("");
    $(".divPD_CheckExcelCob").hide("slow");
    mdch("#chkExcel_cob", false);
    var componentes = {};
    switch (sel) {
        case '1':
            $("#div_Rep_Cob_1").show();
            $("#divPDCob11").show();
            $("#divPDCob12").show();
            $("#txt_id_mes_REP_COB").focus();
            completaValores_Cob([1, 0]);
            saltoSiguiente("#txt_id_anio_REP_COB", "#txtIdTipoPago_REP_COB");
            arrayParameters_Cob = arrayComponentes_Cob;
            break;
        case '2':
            $("#div_Rep_Cob_1").show();
            $("#divPDCob11").show();
            $("#div_Rep_Cob_2").show();
            $("#divPDCob21").show();
            $("#divPDCob22").show();
            completaValores_Cob([4, 5, 1]);
            arrayParameters_Cob = arrayComponentes_Cob;
            agregaComponentesNoObligatoriosCob([0, 1]);
            saltoSiguiente("#txt_id_anio_REP_COB", "#btnGenerarREP_COB");
            //autoSeleccionaProvinciaDistrito_CobReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_id_mes_REP_COB");            
            autoSeleccionaProvinciaDistrito_CobReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cob", "#txtDescProvinciaRep_Cob", "#txtIdDistritoRep_Cob", "#txtDescDistritoRep_Cob", "#txt_id_mes_REP_COB", null, null, null);
            break;
        case '6':
        case '15':
            $("#div_Rep_Cob_1").show();
            $("#divPDCob11").show();
            $("#div_Rep_Cob_2").show();
            $("#divPDCob21").show();
            $("#divPDCob22").show();
            $("#chkExcel_cob").attr('checked', false);
            $(".divPD_CheckExcelCob").fadeIn("slow");
            completaValores_Cob([4, 5, 1]);
            arrayParameters_Cob = arrayComponentes_Cob;
            agregaComponentesNoObligatoriosCob([0, 1, 3]);
            saltoSiguiente("#txt_id_anio_REP_COB", "#btnGenerarREP_COB");
            //autoSeleccionaProvinciaDistrito_CobReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_id_mes_REP_COB");
            autoSeleccionaProvinciaDistrito_CobReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cob", "#txtDescProvinciaRep_Cob", "#txtIdDistritoRep_Cob", "#txtDescDistritoRep_Cob", "#txt_id_mes_REP_COB", null, null, null);
            break;
        case '3':
            $("#div_Rep_Cob_1").show();
            $("#divPDCob11").show();
            $("#div_Rep_Cob_2").show();
            $("#divPDCob21").show();
            $("#divPDCob22").show();
            $("#divPDCob13").show();
            $("#chkExcel_cob").attr('checked', false);
            $(".divPD_CheckExcelCob").fadeIn("slow");
            $("#div_Rep_Cob_FacturacionSeisMeses").show();
            $("#chkFactSeisMeses_cob").attr('checked', false);
            completaValores_Cob([4, 5, 1, 6]);
            arrayParameters_Cob = arrayComponentes_Cob;
            agregaComponentesNoObligatoriosCob([0, 1, 2, 3, 4]);
            saltoSiguiente("#txt_id_anio_REP_COB", "#txtIdGrupo_REP_COB");
            //autoSeleccionaProvinciaDistrito_CobReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_id_mes_REP_COB");
            autoSeleccionaProvinciaDistrito_CobReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cob", "#txtDescProvinciaRep_Cob", "#txtIdDistritoRep_Cob", "#txtDescDistritoRep_Cob", "#txt_id_mes_REP_COB", null, null, null);
            break;
        case '4':
            $("#div_Rep_Cob_2").show();
            $("#divPDCob21").show();
            $("#divPDCob22").show();
            completaValores_Cob([4, 5]);
            arrayParameters_Cob = arrayComponentes_Cob;
            //autoSeleccionaProvinciaDistrito_CobReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#btnGenerarREP_COB");
            autoSeleccionaProvinciaDistrito_CobReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cob", "#txtDescProvinciaRep_Cob", "#txtIdDistritoRep_Cob", "#txtDescDistritoRep_Cob", "#btnGenerarREP_COB", null, null, null);
            break;
        case '5':
        case '12':
            $("#div_Rep_Cob_4").show();
            completaValores_Cob([7]);
            arrayParameters_Cob = arrayComponentes_Cob;
            saltoSiguiente("#txt_numInscripcionRep_Cob", "#btnGenerarREP_COB");
            $("#txt_numInscripcionRep_Cob").focus();
            break;
        case '7':
            $("#div_Rep_Cob_5").show();
            $("#chkExcel_cob").attr('checked', false);
            $(".divPD_CheckExcelCob").fadeIn("slow");
            completaValores_Cob([8]);
            arrayParameters_Cob = arrayComponentes_Cob;
            agregaComponentesNoObligatoriosCob([3]);
            saltoSiguiente("#txt_numProgCorteRep_Cob", "#btnGenerarREP_COB");
            $("#txt_numProgCorteRep_Cob").focus();
            break;
        case '8':
        case '13':
            $("#div_Rep_Cob_2").show();
            $("#divPDCob21").show();
            $("#divPDCob22").show();
            $("#div_Rep_Cob_3").show();
            $("#chkExcel_cob").attr('checked', false);
            $(".divPD_CheckExcelCob").fadeIn("slow");
            completaValores_Cob([4, 5, 2, 3]);
            saltoSiguiente("#txt_fechaInicioRep_Cob", "#txt_fechaFinRep_Cob");
            saltoSiguiente("#txt_fechaFinRep_Cob", "#btnGenerarREP_COB");
            //autoSeleccionaProvinciaDistrito_CobReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_fechaInicioRep_Cob");
            autoSeleccionaProvinciaDistrito_CobReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cob", "#txtDescProvinciaRep_Cob", "#txtIdDistritoRep_Cob", "#txtDescDistritoRep_Cob", "#txt_fechaInicioRep_Cob", null, null, true);
            if (sel == '13') {
                $("#divRepAcciones_Rep_Cob").show();
                $("#txtIdAccion_Rep_Cob").focus();
                saltoSiguiente("#txtIdAccion_Rep_Cob", "#txtIdProvinciaRep_Cob");
                completaValores_Cob([4, 5, 16, 17, 18]);
            }
            arrayParameters_Cob = arrayComponentes_Cob;
            agregaComponentesNoObligatoriosCob([3]);
            break;
        case '9':
            $("#div_Rep_Cob_2").show();
            $("#divPDCob21").show();
            $("#divPDCob22").show();
            $("#chkExcel_cob").attr('checked', false);
            $(".divPD_CheckExcelCob").fadeIn("slow");
            completaValores_Cob([4, 5]);
            arrayParameters_Cob = arrayComponentes_Cob;
            agregaComponentesNoObligatoriosCob([3]);
            //autoSeleccionaProvinciaDistrito_CobReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#btnGenerarREP_COB");
            autoSeleccionaProvinciaDistrito_CobReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cob", "#txtDescProvinciaRep_Cob", "#txtIdDistritoRep_Cob", "#txtDescDistritoRep_Cob", "#btnGenerarREP_COB", null, null, null);
            break;
        case '10':
            $("#div_Rep_Cob_1").show();
            $("#divPDCob11").show();
            $("#div_Rep_Cob_2").show();
            $("#divPDCob21").show();
            $("#divPDCob22").show();
            $("#divPDCob24").show();
            $("#chkExcel_cob").attr('checked', false);
            $(".divPD_CheckExcelCob").fadeIn("slow");
            completaValores_Cob([4, 5, 10, 1]);
            arrayParameters_Cob = arrayComponentes_Cob;
            agregaComponentesNoObligatoriosCob([3]);
            saltoSiguiente("#txt_id_anio_REP_COB", "#btnGenerarREP_COB");
            var lista_provincias_sin_todas = ((listaProvincias[0].id == 0) ? ((listaProvincias.slice()).splice(1, listaProvincias.length)) : (listaProvincias));
            //autoSeleccionaProvinciaDistritoCiclos_CobReportes(lista_provincias_sin_todas, usuarioProvincia, usuarioDistrito, "#txt_id_mes_REP_COB");
            autoSeleccionaProvinciaDistrito_CobReportes(lista_provincias_sin_todas, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cob", "#txtDescProvinciaRep_Cob", "#txtIdDistritoRep_Cob", "#txtDescDistritoRep_Cob", "#txt_id_mes_REP_COB", funcionAutoCompDistrito_CobReportes, null, null);
            break;
        case '11':
            $("#div_Rep_Cob_1").show();
            $("#divPDCob11").show();
            $("#div_Rep_Cob_2").show();
            $("#divPDCob21").show();
            $("#chkExcel_cob").attr('checked', false);
            $(".divPD_CheckExcelCob").fadeIn("slow");
            completaValores_Cob([4, 1]);
            arrayParameters_Cob = arrayComponentes_Cob;
            agregaComponentesNoObligatoriosCob([3]);
            saltoSiguiente("#txt_id_anio_REP_COB", "#btnGenerarREP_COB");
            var lista_provincias_sin_todas = ((listaProvincias[0].id == 0) ? ((listaProvincias.slice()).splice(1, listaProvincias.length)) : (listaProvincias));
            //autoSeleccionaProvinciaDistrito_CobReportes(lista_provincias_sin_todas, usuarioProvincia, usuarioDistrito, "#txt_id_mes_REP_COB");
            autoSeleccionaProvinciaDistrito_CobReportes(lista_provincias_sin_todas, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cob", "#txtDescProvinciaRep_Cob", "#txtIdDistritoRep_Cob", "#txtDescDistritoRep_Cob", "#txt_id_mes_REP_COB", null, null, null);
            saltoSiguiente("#txtIdProvinciaRep_Cob", "#txt_id_mes_REP_COB");
            break;
        case '14':
            $("#div_Rep_Cob_1").show();
            $("#divPDCob11").show();
            $("#div_Rep_Cob_2").show();
            $("#divPDCob21").show();
            $("#divPDCob22").show();
            $("#divRepImpedimentos_Rep_Cob").show();
            $("#chkExcel_cob").attr('checked', false);
            $(".divPD_CheckExcelCob").fadeIn("slow");
            autoSeleccionaProvinciaDistrito_CobReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cob", "#txtDescProvinciaRep_Cob", "#txtIdDistritoRep_Cob", "#txtDescDistritoRep_Cob", "#txt_id_mes_REP_COB", null, null, null);
            cargaDataAutoComp(listaImpedimentosTemporales_Rep_Cob, "#txtIdTipoImpedimento_Rep_Cob", "#txtDescTipoImpedimento_Rep_Cob", "#btnGenerarREP_COB", function(){});
            saltoSiguiente("#txt_id_anio_REP_COB", "#txtIdTipoImpedimento_Rep_Cob");
            saltoSiguiente("#txtIdTipoImpedimento_Rep_Cob", "#btnGenerarREP_COB");
            completaValores_Cob([1, 4, 5]);
            arrayParameters_Cob = arrayComponentes_Cob;
            agregaComponentesNoObligatoriosCob([0, 1, 3, 5, 6]);
            break;
        case '101':
            $("#div_Rep_Cob_2").show();
            $("#divPDCob21").show();
            $("#divPDCob22").show();
            $("#div_Rep_Cob_3").show();
            completaValores_Cob([4, 5, 2, 3]);
            arrayParameters_Cob = arrayComponentes_Cob;
            agregaComponentesNoObligatoriosCob([3]);
            saltoSiguiente("#txt_fechaInicioRep_Cob", "#txt_fechaFinRep_Cob");
            saltoSiguiente("#txt_fechaFinRep_Cob", "#btnGenerarREP_COB");
            //autoSeleccionaProvinciaDistrito_CobReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_fechaInicioRep_Cob");
            autoSeleccionaProvinciaDistrito_CobReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cob", "#txtDescProvinciaRep_Cob", "#txtIdDistritoRep_Cob", "#txtDescDistritoRep_Cob", "#txt_fechaInicioRep_Cob", null, null, null);
            break;
        case '16':
            $("#div_Rep_Cob_8").show();
            completaValores_Cob([19]);
            arrayParameters_Cob = arrayComponentes_Cob;
            break;
        case '17':
            $("#divPDCob21").show();
            $("#divPDCob22").show();
            $("#divPDCob11").show();
            $("#div_Rep_Cob_2").show();
            $("#divPDCob24").show();
            $("#chkExcel_cob").attr('checked', false);
            $(".divPD_CheckExcelCob").fadeIn("slow");
            completaValores_Cob([4, 5, 10]);
            var lista_provincias_sin_todas = ((listaProvincias[0].id == 0) ? ((listaProvincias.slice()).splice(1, listaProvincias.length)) : (listaProvincias));
            //autoSeleccionaProvinciaDistritoCiclos_CobReportes(lista_provincias_sin_todas, usuarioProvincia, usuarioDistrito, "#txt_id_mes_REP_COB");
            autoSeleccionaProvinciaDistrito_CobReportes(lista_provincias_sin_todas, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cob", "#txtDescProvinciaRep_Cob", "#txtIdDistritoRep_Cob", "#txtDescDistritoRep_Cob", "#txt_id_mes_REP_COB", funcionAutoCompDistrito_CobReportes, null, null);
            arrayParameters_Cob = arrayComponentes_Cob;
            agregaComponentesNoObligatoriosCob([0, 3]);
            break; 
        case '18':
            $("#div_Rep_Cob_4").show();
            completaValores_Cob([1, 7]);
            arrayParameters_Cob = arrayComponentes_Cob;
            saltoSiguiente("#txt_id_anio_REP_COB", "#txt_numInscripcionRep_Cob");
            saltoSiguiente("#txt_numInscripcionRep_Cob", "#btnGenerarREP_COB");
            $("#div_Rep_Cob_1").show();
            $("#divPDCob11").show();
            $("#div_Rep_Cob_Word").show();
            $("#txt_id_mes_REP_COB").focus();
            break;
        case '19':
            $("#div_RepCobTipoDocumento").show();
            $("#div_Rep_Cob_3").show();
            $("#chkExcel_cob").attr('checked', false);
            $(".divPD_CheckExcelCob").fadeIn("slow");
            completaValores_Cob([17, 18, 20, 21]);
            saltoSiguiente("#txtIdTipoDocumento_REP_COB", "#txt_numeroDocumentoRep_Cob");
            saltoSiguiente("#txt_numeroDocumentoRep_Cob", "#txt_fechaInicioRep_Cob");
            saltoSiguiente("#txt_fechaInicioRep_Cob", "#txt_fechaFinRep_Cob");
            saltoSiguiente("#txt_fechaFinRep_Cob", "#btnGenerarREP_COB");
            arrayParameters_Cob = arrayComponentes_Cob;
            agregaComponentesNoObligatoriosCob([3, 7]);
            $("#txt_numeroDocumentoRep_Cob").focus();
            asignarValorAC("#txtIdTipoDocumento_REP_COB", "#txtDescTipoDocumento_REP_COB", 2);
            adco("#txtIdTipoDocumento_REP_COB", false);
            break;
        case '20':
            $("#div_Rep_Cob_20").show();
            $(".divPD_CheckExcelCob").fadeIn("slow");
            $("#txt_numConvenioRep_Cob").focus();
            saltoSiguiente("#txt_numConvenioRep_Cob", "#btnGenerarREP_COB");
            completaValores_Cob([22]);
            arrayParameters_Cob = arrayComponentes_Cob;
            break;
    }
}

function cargarGrupoRep_Cob(listaGrupos) {
    var miListaGrupoAutoComp = [];
    for (var i in listaGrupos) {
        miListaGrupoAutoComp.push({
            id: listaGrupos[i].numGrupo,
            descripcion: listaGrupos[i].descripcion
        });
    }
    cargaDataAutoComp(agregaItemTodos(miListaGrupoAutoComp), "#txtIdGrupo_REP_COB", "#txtDescGrupo_REP_COB", "#btnGenerarREP_COB", null, null, null, function () {
        obtenerGrupos("#txtIdGrupo_REP_COB", "#txtDescGrupo_REP_COB", "#btnGenerarREP_COB", false);
    });
}

function completaValores_Cob(arrComponentes) {
    arrayComponentes_Cob = [];
    for (var i in arrComponentes) {
        switch (arrComponentes[i]) {
            case 0:
                arrayComponentes_Cob = arrayComponentes_Cob.concat([{
                        id: "#txtIdTipoPago_REP_COB",
                        descripcion: "TIPO_DE_PAGO",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "tipo_pago"
                    }]);
                break;
            case 1:
                arrayComponentes_Cob = arrayComponentes_Cob.concat([{
                        id: "#txt_id_mes_REP_COB",
                        descripcion: "MES",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "mes"
                    },{
                        id: "#txt_id_anio_REP_COB",
                        descripcion: "A&ntilde;O",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "anio"
                    }
                ]);
                break;
            case 2:
                arrayComponentes_Cob = arrayComponentes_Cob.concat([{
                        id: "#txt_fechaInicioRep_Cob",
                        descripcion: "FECHA_INICIO",
                        tipoDato: TIPO_DATO.STRING,
                        key: "fecha_inicio"
                    }]);
                break;
            case 3:
                arrayComponentes_Cob = arrayComponentes_Cob.concat([{
                        id: "#txt_fechaFinRep_Cob",
                        descripcion: "FECHA_FIN",
                        tipoDato: TIPO_DATO.STRING,
                        key: "fecha_fin"
                    }]);
                break;
            case 4:
                arrayComponentes_Cob = arrayComponentes_Cob.concat([{
                        id: "#txtIdProvinciaRep_Cob",
                        descripcion: "PROVINCIA",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "id_provincia"
                    }]);
                break;
            case 5:
                arrayComponentes_Cob = arrayComponentes_Cob.concat([{
                        id: "#txtIdDistritoRep_Cob",
                        descripcion: "DISTRITO",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "id_distrito"
                    }]);
                break;
            case 6:
                arrayComponentes_Cob = arrayComponentes_Cob.concat([{
                        id: "#txtIdGrupo_REP_COB",
                        descripcion: "GRUPO",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "num_grupo"
                    }]);
                break;
            case 7:
                arrayComponentes_Cob = arrayComponentes_Cob.concat([{
                        id: "#txt_numInscripcionRep_Cob",
                        descripcion: "SUMINISTRO",
                        tipoDato: TIPO_DATO.LONG,
                        key: "num_inscripcion"
                    }]);
                break;
            case 8:
                arrayComponentes_Cob = arrayComponentes_Cob.concat([{
                        id: "#txt_numProgCorteRep_Cob",
                        descripcion: "N\xDAMERO_PROGRAMA_CORTE",
                        tipoDato: TIPO_DATO.LONG,
                        key: "v_nro_programa"
                    }]);
                break;
            case 10:
                arrayComponentes_Cob = arrayComponentes_Cob.concat([{
                        id: "#txtIdCicloRep_Cob",
                        descripcion: "CICLO",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "id_ciclo"
                    }]);
                break;
            case 11:
                arrayComponentes_Cob = arrayComponentes_Cob.concat([{
                        id: "#txtIdSectorRep_Cob",
                        descripcion: "SECTOR",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "id_sector"
                    }]);
                break;
            case 11:
                arrayComponentes_Cob = arrayComponentes_Cob.concat([{
                        id: "#txtIdSectorRep_Cob",
                        descripcion: "SECTOR",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "id_sector"
                    }]);
                break;
            case 12:
                arrayComponentes_Cob = arrayComponentes_Cob.concat([{
                        id: "#txtIdEstadoPredioRep_Cob",
                        descripcion: "ESTADO_PREDIO",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "id_estado_predio"
                    }]);
                break;
            case 13:
                arrayComponentes_Cob = arrayComponentes_Cob.concat([{
                        id: "#txtIdSitAguaRep_Cob",
                        descripcion: "SITUACION_CONEXION_AGUA",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "id_situacion_conexion_agua"
                    }]);
                break;
            case 14:
                arrayComponentes_Cob = arrayComponentes_Cob.concat([{
                        id: "#txtIdClaseCategoriaRep_Cob",
                        descripcion: "CLASE_CATEGORIA",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "id_clase_categoria"
                    }]);
                break;
            case 15:
                arrayComponentes_Cob = arrayComponentes_Cob.concat([{
                        id: "#txtIdModoConvenioRep_Cob",
                        descripcion: "MODO:CONVENIO",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "id_modo_convenio"
                    }]);
                break;
            case 16:
                arrayComponentes_Cob = arrayComponentes_Cob.concat([{
                        id: "#txtIdAccion_Rep_Cob",
                        descripcion: "ACCI\xD3N",
                        tipoDato: TIPO_DATO.INTEGER,
                        key: "id_accion_general"
                    }]);
                break;
            case 17:
                arrayComponentes_Cob = arrayComponentes_Cob.concat([{
                        id: "#txt_fechaInicioRep_Cob",
                        descripcion: "FECHA_INICIO",
                        tipoDato: TIPO_DATO.DATE,
                        key: "fecha_inicio"
                    }]);
                break;
            case 18:
                arrayComponentes_Cob = arrayComponentes_Cob.concat([{
                        id: "#txt_fechaFinRep_Cob",
                        descripcion: "FECHA_FIN",
                        tipoDato: TIPO_DATO.DATE,
                        key: "fecha_fin"
                    }]);
                break;
            case 19:
                arrayComponentes_Cob = arrayComponentes_Cob.concat([{
                        id: "#txt_numReclamoRep_Cob",
                        descripcion: "NUM_RECLAMO",
                        tipoDato: TIPO_DATO.LONG,
                        key: "numReclamo"
                    }]);
                break;
            case 20:
                arrayComponentes_Cob = arrayComponentes_Cob.concat([{
                        id: "#txtIdTipoDocumento_REP_COB",
                        descripcion: "TIPO_DOCUMENTO",
                        tipoDato: TIPO_DATO.STRING,
                        key: "id_tipo_documento"
                    }]);
                break;    
            case 21:
                arrayComponentes_Cob = arrayComponentes_Cob.concat([{
                        id: "#txt_numeroDocumentoRep_Cob",
                        descripcion: "NUM_DOCUMENTO",
                        tipoDato: TIPO_DATO.STRING,
                        key: "num_documento"
                    }]);
                break;
            case 22:
                arrayComponentes_Cob = arrayComponentes_Cob.concat([{
                        id: "#txt_numConvenioRep_Cob",
                        descripcion: "NUM_CONVENIO",
                        tipoDato: TIPO_DATO.LONG,
                        key: "id_corr_convenio"
                    }]);
                break;
        }
    }
}
function habilitar_COB() {
    $("#msjReporte").text("");
    $("#btnGenerarREP_COB").button("option", "disabled", false);
}
function limpia_espacios(id) {
    return $.trim(id);
}
function generarReporte_COB() {
    $("#mensaje_COB_REP").text("");
    var num_reporte = $('input[name=bREP_COB]:checked').attr('value');
    var mensaje = evaluarCamposVacios(arrayComponentes_Cob, null, true);
    var numInscripcion = $("#txt_numInscripcionRep_Cob").val();
    var numConvenio = $("#txt_numConvenioRep_Cob").val();
    var numReclamo=$("#txt_numReclamoRep_Cob").val();
    if (isNotVacio(mensaje))
    {
        $("#mensaje_COB_REP").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        var data = {
            nro_reporte: num_reporte,
            numInscripcion: numInscripcion,
            numReclamo:numReclamo,
            numConvenio: numConvenio
        };
        ajaxGeneral("verificarReportesCobranza.htm", data,
                function () {
                    $("#btnGenerarREP_COB").button("option", "disabled", true);
                },
                function (datar) {
                    ejecutarSuccessDefault(datar, function (msg, datat) {
                        $("#mensaje_COB_REP").html(msg);
                        var formatoExceloPDF = false;
                        var formatoWordoPDF = false;
                        switch (num_reporte) {
                            case '3':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                            case '10':
                            case '11':
                            case '13':
                            case '14':
                            case '15':
                            case '17':
                            case '19':
                            case '20':
                                formatoExceloPDF = true;
                                break;
                            case '18':
                                formatoWordoPDF = true;
                                break;
                        }
                        var dataReport = {
                            filename: "reporte",
                            format: ((formatoWordoPDF ? (valch("#chkWord_cob") ? "docx" : "pdf") : formatoExceloPDF ? ($("#chkExcel_cob").is(":checked") ? "xls" : "pdf") : "pdf")),
                            nro_rep: num_reporte,
                            parametros: serializeParametrosRequest(arrayParameters_Cob)
                        };
                        $.download('GenerarReporteCobranza.htm', $.param(dataReport), "btnGenerarREP_COB", "mensaje_COB_REP", "GENERANDO REPORTE",
                                "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
                        $("#btnGenerarREP_COB").button("option", "disabled", true);
                    }, function (msg) {
                        $("#mensaje_COB_REP").html(msg);
                    }, function (msg) {
                        $("#mensaje_COB_REP").html(msg);
                    });
                }, function () {
        }, function () {
            $("#btnGenerarREP_COB").button("option", "disabled", false);
        }, true);
    }

}
function limpia_espacios(id) {
    return $.trim(id);
}
function habilitar_COB() {
    $("#mensaje_COB_REP").text("");
    $("#btnGenerarREP_COB").button("option", "disabled", false);
}

function autoSeleccionaProvinciaDistritoCiclos_CobReportes(listaProvincias, usuarioProvincia, usuarioDistrito, componentes) {

    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaRep_Cob",
        descCompProvincia: "#txtDescProvinciaRep_Cob",
        idCompDistrito: "#txtIdDistritoRep_Cob",
        descCompDistrito: "#txtDescDistritoRep_Cob",
        idCompSiguiente: "#txtIdCicloRep_Cob",
        funcionDistrito: funcionAutoCompDistrito_CobReportes
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionAutoCompDistrito_CobReportes(idProvincia) {
    return  function (idDistrito) {
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloRep_Cob", "#txtDescCicloRep_Cob", "#txt_id_mes_REP_COB");
    };
}

//Primer método usado, ahora se usa uno más parametrizado
/*
function autoSeleccionaProvinciaDistrito_CobReportes_2(listaProvincias, usuarioProvincia, usuarioDistrito, idCompSiguiente) {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaRep_Cob",
        descCompProvincia: "#txtDescProvinciaRep_Cob",
        idCompDistrito: "#txtIdDistritoRep_Cob",
        descCompDistrito: "#txtDescDistritoRep_Cob",
        idCompSiguiente: idCompSiguiente
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}*/

function autoSeleccionaProvinciaDistrito_CobReportes(listaProvincias, usuarioProvincia, usuarioDistrito, idCompProv, descCompProv, idCompDist,
        descCompDist, idCompSiguiente, funcionDistrito, componentes, booTodos) {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: idCompProv, //"#txtIdProvinciaRep_Cat",
        descCompProvincia: descCompProv, //"#txtDescProvinciaRep_Cat",
        idCompDistrito: idCompDist, //"#txtIdDistritoRep_Cat",        
        descCompDistrito: descCompDist, //"#txtDescDistritoRep_Cat",
        idCompSiguiente: idCompSiguiente,        
        funcionDistrito: funcionDistrito,
        componentes: componentes,
        booTodos: booTodos
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}

function funcionAutoCompDistritoCicloSector_CobReportes(idProvincia, componentes) {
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

function ocultarybloquearREP_Cob() {
    $(".divReporteCob").each(function () {
        $(this).hide();
    });
    adcoui("#btnGenerarREP_COB", false);
    $("#txtHHHCobRep_Cob").prop('checked', true);
}

function crearTablaCobREP_Mac(mydataReportesCobranza) {
    crearTablaREP_Cob("#listCobREP_COB", "#plistCobREP_COB", mydataReportesCobranza);
}

function crearTablaSaneREP_Mac() {
    var mydata = [
        {
            id: "101",
            num: "1",
            invdate: "Suministros en saneamiento",
            name: "<input  type=radio id=b101REP_COB name=bREP_COB value='101' onclick='habilitar_COB()'/>"
        }
    ];
    crearTablaREP_Cob("#listSaneaREP_COB", "#plistSaneaREP_COB", mydata);

}
function crearTablaREP_Cob(tabla, pie, data) {
    jQuery(tabla).jqGrid({
        data: data,
        datatype: "local",
        height: 'auto',
        width: 'auto',
        rowNum: 20,
        rowList: [20,40],
        colNames: ['id', 'N&#176', 'Tipo de Reporte', 'Reporte'],
        colModel: [
            {
                name: 'id',
                index: 'id',
                width: 25,
                sorttype: "int",
                align: 'center',
                hidden: true
            },
            {
                name: 'num',
                index: 'num',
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
        pager: pie,
        viewrecords: true,
        sortname: 'id',
        groupingView: {
            groupField: ['name']
        },
        onSelectRow: function (rowid, status, e) {
//            var idInput = $.trim($("#listDuplicados_Mac").getCell(rowid,'duplicado')).split('"')[1];
            var idRadio = $("#tabsREP_Cob input[value='" + rowid + "']").attr("id");
            if (status) {
                mdch("#" + idRadio, true);
                seleccionarReporteREP_Cob(rowid);
            }
        }
    });
    $.addBtnImprimir("#list48REP_COB");
}

function agregaComponentesNoObligatoriosCob(arrComponentes){
    for(var i in arrComponentes){
        switch(arrComponentes[i]){
            case 0:
                arrayParameters_Cob = arrayParameters_Cob.concat([{
                    id:"#txtDescProvinciaRep_Cob" , 
                    tipoDato: TIPO_DATO.STRING,
                    key:"desc_provincia"
                },{
                    id:"#txtDescDistritoRep_Cob" , 
                    tipoDato: TIPO_DATO.STRING,
                    key:"desc_distrito"
                }]);
                break;
            case 1:
                arrayParameters_Cob= arrayParameters_Cob.concat([{
                    id:"#txt_desc_mes_REP_COB" , 
                    tipoDato: TIPO_DATO.STRING,
                    key:"desc_mes"
                }]);
                break;
            case 2:
                arrayParameters_Cob= arrayParameters_Cob.concat([{
                    id:"#txtDescGrupo_REP_COB" , 
                    tipoDato: TIPO_DATO.STRING,
                    key:"grupo"
                }]);
                break;
            case 3:
                arrayParameters_Cob = arrayParameters_Cob.concat([{
                        id: "#chkExcel_cob",
                        tipoDato: TIPO_DATO.BOOLEAN,
                        key: "flag_excel",
                        tipoComp: "checkbox"
                    }]);
                break;
            case 4:
                arrayParameters_Cob = arrayParameters_Cob.concat([{
                        id: "#chkFactSeisMeses_cob",
                        tipoDato: TIPO_DATO.BOOLEAN,
                        key: "flag_seis_meses",
                        tipoComp: "checkbox"
                    }]);
                break;
            case 5:
                arrayParameters_Cob = arrayParameters_Cob.concat([{
                        id: "#txtIdTipoImpedimento_Rep_Cob",
                        tipoDato: TIPO_DATO.STRING,
                        key: "cod_impedimento"
                    }]);
                break;
            case 6:
                arrayParameters_Cob = arrayParameters_Cob.concat([{
                        id: "#txtDescTipoImpedimento_Rep_Cob",
                        tipoDato: TIPO_DATO.STRING,
                        key: "desc_impedimento"
                    }]);
                break;
            case 7:
                arrayParameters_Cob = arrayParameters_Cob.concat([{
                        id: "#txtDescTipoDocumento_REP_COB",
                        tipoDato: TIPO_DATO.STRING,
                        key: "desc_tipo_documento"
                    }]);
                break;
        }
    }
}
