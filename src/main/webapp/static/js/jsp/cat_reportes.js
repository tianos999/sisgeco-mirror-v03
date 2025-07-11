/* 
 * @autor pk
 */
var listaAnioREP_CAT;
var listaMesREP_CAT;
var arrayChecks_cat;
var msjarrayChecks_cat;
var arrayComponentes_cat;
var arrayParameters_cat;
var funcionAutoCompProvincia_CatReportes;
function inicializar_cat_reportes() {
    $("input[name=bREP_CAT]").click(function () {
        $("#list48REP_CAT").setSelection($(this).val());
    });
    $("#chkFecReg_REP_CAT").change(function () {
        if ($("#chkFecReg_REP_CAT").is(":checked")) {
            $("#txt_id_anioREP_CAT").attr("disabled", false);
            $("#txt_id_mesREP_CAT").attr("disabled", false);
        } else {
            $("#txt_id_anioREP_CAT").attr("disabled", false);
            $("#txt_id_mesREP_CAT").attr("disabled", false);
        }
    });
    buscaEscogeSuministro({
        input: '#txt_numInscripcionREP_CAT',
        btn: "#btnGenerarREP_CAT"
    });
    buscaEscogeSuministro({
        input: '#txt_numInscripcionLongREP_CAT',
        btn: "#btnGenerarREP_CAT"
    });
    buscaEscogeCliente({
        input: '#txtNroDoc_Cat',
        btn: "#btnGenerarREP_CAT",
        idTipoDoc: "#txtIdTipoDocRep_Cat",
        descTipoDoc: "#txtDescTipoDocRep_Cat"
    });

    $("#chkContabilidad_cat").click(function () {
        if (valch("#chkContabilidad_cat")) {
            $("#lblFecha1_Cat").html("FECHA REGISTRO SOLICITUD");
            $("#lblFecha2_Cat").html("FECHA CONVENIO");
            $("#rbtRadioSolicitudFactibilidad_Cat").hide();
            $("#rbtRadioSolicitudConfirmacion_Cat").hide();
            $("#rbtRadioNumeroFactibilidad_Cat").hide();
            $("#rbtRadioSuministro_Cat").hide();
            asignarValorAC("#txtIdUsuarioRegistroRep_Cat", "#txtDescUsuarioRegistroRep_Cat", '-1');
            $("#divRepUsuarioRegistro_Cat").hide();
            $("#lblDocumento1_Cat").hide();
            $("#lblDocumento2_Cat").hide();
            $("#lblDocumento3_Cat").hide();
            $("#lblDocumento4_Cat").hide();
            if (!valch("#rbtRadioFechaRegistroSolicitud_Cat") || !valch("#rbtRadioFechaRegistroSuministro_Cat")) {
                mdch("#rbtRadioFechaRegistroSolicitud_Cat", true);
                cargar_div_tipofecha_Cat('1');
            }
        } else {
            $("#lblFecha1_Cat").html("FECHA REG. SOL.");
            $("#lblFecha2_Cat").html("FECHA REG. SUMIN.");
            $("#rbtRadioSolicitudFactibilidad_Cat").show();
            $("#rbtRadioSolicitudConfirmacion_Cat").show();
            $("#rbtRadioNumeroFactibilidad_Cat").show();
            $("#rbtRadioSuministro_Cat").show();
            $("#divRepUsuarioRegistro_Cat").show();
            $("#lblDocumento1_Cat").show();
            $("#lblDocumento2_Cat").show();
            $("#lblDocumento3_Cat").show();
            $("#lblDocumento4_Cat").show();
        }
    });
    $("#chkImpresionMasivaFCOpcRep_Cat").click(function () {
        if ($("#chkImpresionMasivaFCOpcRep_Cat").is(":checked")) {
            $("#div_Rep_Cat_3").hide();
            $("#divOpcionesImpresionMasiva").show();
            setMensaje("#msjReporteCAT", "INGRESE LOS PARAMETROS DE RANGO INICIAL Y FINAL", 1, true);
            if ($("#txtIdProvinciaRIOpcRep_Cat").attr("disabled") == undefined)
                $("#txtIdProvinciaRIOpcRep_Cat").focus();
            else if ($("#txtIdDistritoRIOpcRep_Cat").attr("disabled") == undefined)
                $("#txtIdDistritoRIOpcRep_Cat").focus();
            else
                $("#txtIdCicloRIOpcRep_Cat").focus();
            completaValores_Cat([37, 38]);
            arrayParameters_cat = arrayComponentes_cat;
            agregaComponentesNoObligatoriosCat([0]);
        } else {
            $("#div_Rep_Cat_3").show();
            $("#divOpcionesImpresionMasiva").hide();
            setMensaje("#msjReporteCAT", "INGRESE NUMERO DE INSCRIPCION", 1, true);
            $("#txt_numInscripcionREP_CAT").focus();
            completaValores_Cat([0]);
            arrayParameters_cat = arrayComponentes_cat;
            agregaComponentesNoObligatoriosCat([0]);
        }
    });
    //Bloquear campos de provincia, distrito y ciclo en caso de impresion de reportes masivo
    adco("#txtIdProvinciaRFOpcRep_Cat", false);
    adco("#txtIdDistritoRFOpcRep_Cat", false);
    adco("#txtIdCicloRFOpcRep_Cat", false);

    checkChangeAutoExcluyentes("#chkFichaUnifamiliarRepCat", "#chkFichaMultifamiliarPrincipalRepCat");
    $("#txt_fechaInicio_2_REP_CAT").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        //maxDate: fechaActual
        onSelect: function () {
            $("#txt_fechaFin_2_REP_CAT").datepicker("option", "minDate", $("#txt_fechaInicio_2_REP_CAT").val());
            setTimeout(function () {
                $("#txt_fechaFin_2_REP_CAT").focus();
            }, 100);
        }
    });
    $("#txt_fechaFin_2_REP_CAT").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {
            setTimeout(function () {
                $("#txtIdTipoSolicitudFactibilidadRep_Cat").focus();
            }, 100);
        }
    });
}

function seleccionarReporteREP_Cat(sel) {
    $("#msjReporteCAT").text("");
//    var sel=$('input[name=bREP_CAT]:checked').attr('value');
    $(".divReporteCat").find("input[type=text]").val("");
    adcoui("#btnGenerarREP_CAT", true);
    $(".divReporteCat").each(function () {
        $(this).hide();
    });
    var componentes = {};
    switch (sel) {
        case '1':
            $("#divImpresionMasiva").show();
            $("#div_Rep_Cat_3").show();
            completaValores_Cat([0]);
            arrayParameters_cat = arrayComponentes_cat;
            agregaComponentesNoObligatoriosCat([0]);
            $("#chkImpresionMasivaFCOpcRep_Cat").attr("checked", false);
            $("#txt_numInscripcionREP_CAT").focus();
            saltoSiguiente("#txt_numInscripcionREP_CAT", "#btnGenerarREP_CAT");
            componentes = {
                idCompCiclo: "#txtIdCicloRIOpcRep_Cat",
                descCompCiclo: "#txtDescCicloRIOpcRep_Cat",
                idCompSigCiclo: "#txtIdSectorRIOpcRep_Cat",
                idCompSector: "#txtIdSectorRIOpcRep_Cat",
                descCompSector: "#txtDescSectorRIOpcRep_Cat",
                idCompSigSector: "#txtIdManzanaRIOpcRep_Cat",
                idCompMzna: "#txtIdManzanaRIOpcRep_Cat",
                descCompMzna: "#txtDescManzanaRIOpcRep_Cat",
                idCompSigMzna: "#txtIdSectorRFOpcRep_Cat"
            };
            autoSeleccionaProvinciaDistrito_CatReportes(listaSoloProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRIOpcRep_Cat", "#txtDescProvinciaRIOpcRep_Cat", "#txtIdDistritoRIOpcRep_Cat", "#txtDescDistritoRIOpcRep_Cat", "#txtIdCicloRIOpcRep_Cat", "2", componentes);
            break;
        case '2':
//            $("#divOpcionesFichaBlancoCat").show();
//            $("#chkFichaUnifamiliarRepCat").focus();
//            msjarrayChecks_cat = "TIPO DE FICHA CATASTRAL";
            completaValores_Cat([]);
            arrayParameters_cat = arrayComponentes_cat;
//            agregaComponentesNoObligatoriosCat([13]);
            break;
        case '3':
            $("#div_Rep_Cat_1").show();
            $("#divPD11").show();
            $("#divPD12").show();
            $("#divConexionADCat").show();
            completaValores_Cat([1, 2]);
            arrayParameters_cat = arrayComponentes_cat;
            agregaComponentesNoObligatoriosCat([2]);
            autoSeleccionaProvinciaDistrito_CatReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cat", "#txtDescProvinciaRep_Cat", "#txtIdDistritoRep_Cat", "#txtDescDistritoRep_Cat", "#chkConexCortada_Cat", null, null, true);
            break;
        case '4':
        case '6':
            $("#div_Rep_Cat_1").show();
            $("#divPD11").show( );
            $("#divPD12").show( );
            $("#divPD13").show( );
            $("#divPD42").show( );
            $("#divPD34").hide( );
            completaValores_Cat([1, 2, 3]);
            arrayParameters_cat = arrayComponentes_cat;
            componentes = {
                idCompSector: "#txtIdSectorRep_Cat",
                descCompSector: "#txtDescSectorRep_Cat",
                idCompSigSector: "#btnGenerarREP_CAT"
            };
            autoSeleccionaProvinciaDistrito_CatReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cat", "#txtDescProvinciaRep_Cat", "#txtIdDistritoRep_Cat", "#txtDescDistritoRep_Cat", "#txtIdSectorRep_Cat", "1", componentes, true);
            break;
        case '22':
        case '23':
            $("#div_Rep_Cat_1").show();
            $("#divPD11").show();
            $("#divPD12").show();
            $("#divPD13").show();
            $("#divPD42").show();
            $("#divPD34").hide();
            completaValores_Cat([1, 2, 3]);
            arrayParameters_cat = arrayComponentes_cat;
            agregaComponentesNoObligatoriosCat([11, 14]);
            componentes = {
                idCompSector: "#txtIdSectorRep_Cat",
                descCompSector: "#txtDescSectorRep_Cat",
                idCompSigSector: "#btnGenerarREP_CAT"
            };
            autoSeleccionaProvinciaDistrito_CatReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cat", "#txtDescProvinciaRep_Cat", "#txtIdDistritoRep_Cat", "#txtDescDistritoRep_Cat", "#txtIdSectorRep_Cat", "1", componentes, false);
            break;
        case '5':
            $("p.pFlotante").remove();
            $("#lblTipSumRep_Cat").html("(*)TIPO SUMINISTRO");
            $("#chkFecReg_REP_CAT").change();
            $("#txtIdCicloRep_Cat").unbind("keypress");
            $("#div_Rep_Cat_1").show();
            $("#div_Rep_Cat_2").show();
            $("#divPD01").show();
            $("#divPD11").show();
            $("#divPD12").show();
            $("#divPD13").show();
            $("#divPD31").show();
            $("#divPD32").show();
            $("#divPD41").before("<p class=pFlotante></p>");
            $("#divPD41").show();
            $("#divPD51").show();
            $("#divPD52").before("<p class=pFlotante></p>");
            $("#divPD52").show( );
            $("#divPD71").show( );
            $("#divPD72").before("<p class=pFlotante></p>");
            $("#divPD72").show( );
            saltoSiguiente("#txtIdTipoSuministroRep_Cat", "#txtIdCicloRep_Cat");
            saltoSiguiente("#txtIdMedidorRep_Cat", "#txtIdTipoServicioRep_Cat");
            saltoSiguiente("#txtIdSitAguaRep_Cat", "#txt_id_mesREP_CAT");
            saltoSiguiente("#txt_id_mesREP_CAT", "#txt_id_anioREP_CAT");
            saltoSiguiente("#txt_id_anioREP_CAT", "#btnGenerarREP_CAT");
            cargaDataAutoComp(agregaItemTodos(listaTipoServicio), "#txtIdTipoServicioRep_Cat", "#txtDescTipoServicioRep_Cat", "#txtIdSitAguaRep_Cat", null, null, "3006");
            completaValores_Cat([1, 2, 3, 4, 7, 5, 6, 9, 33, 34]);
            arrayParameters_cat = arrayComponentes_cat;
            componentes = {
                idCompCiclo: "#txtIdCicloRep_Cat",
                descCompCiclo: "#txtDescCicloRep_Cat",
                idCompSigCiclo: "#txtIdMedidorRep_Cat",
                idCompSector: "#txtIdSectorRep_Cat",
                descCompSector: "#txtDescSectorRep_Cat",
                idCompSigSector: "#txtIdTipoSuministroRep_Cat"
            };
            autoSeleccionaProvinciaDistrito_CatReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cat", "#txtDescProvinciaRep_Cat", "#txtIdDistritoRep_Cat", "#txtDescDistritoRep_Cat", "#txtIdSectorRep_Cat", "1", componentes);
            break;
        case '20':
            $("p.pFlotante").remove();
            $("#div_Rep_Cat_1").show();
            $("#div_Rep_Cat_2").show();
            $("#divPD01").show();
            $("#divPD11").show();
            $("#divPD12").show();
            $("#divPD13").show();
            $("#divPD31").show();
            $("#divPD32").show();
            $("#divPD42").before("<p class=pFlotante></p>");
            $("#divPD42").show();
            $("#divPD61").show();
            $("#divPD62").before("<p class=pFlotante></p>");
            $("#divPD62").show();
            $("#div_Rep_Excel").show();
            saltoSiguiente("#txtIdTipoSuministroRep_Cat", "#txtIdCicloRep_Cat");
            saltoSiguiente("#txtIdEstadoPredioRep_Cat", "#txtIdOrigenConexionAguaRep_Cat");
            saltoSiguiente("#txtIdOrigenConexionAguaRep_Cat", "#txtIdOrigenConexionDesagueRep_Cat");
            saltoSiguiente("#txtIdOrigenConexionDesagueRep_Cat", "#btnGenerarREP_CAT");
            completaValores_Cat([1, 2, 3, 4, 7, 8, 22, 23]);
            arrayParameters_cat = arrayComponentes_cat;
            componentes = {
                idCompCiclo: "#txtIdCicloRep_Cat",
                descCompCiclo: "#txtDescCicloRep_Cat",
                idCompSigCiclo: "#txtIdEstadoPredioRep_Cat",
                idCompSector: "#txtIdSectorRep_Cat",
                descCompSector: "#txtDescSectorRep_Cat",
                idCompSigSector: "#txtIdTipoSuministroRep_Cat"
            };
            autoSeleccionaProvinciaDistrito_CatReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cat", "#txtDescProvinciaRep_Cat", "#txtIdDistritoRep_Cat", "#txtDescDistritoRep_Cat", "#txtIdSectorRep_Cat", "1", componentes);
            break;
        case '7':
            $("p.pFlotante").remove();
            $("#lblTipSumRep_Cat").html("(*)TIPO SUMINISTRO");
            $("#div_Rep_Cat_1").show( );
            $("#divPD11").show();
            $("#divPD12").show();
            $("#divPD13").show();
            $("#divPD51").show();
            $("#divPD73").before("<p class=pFlotante></p>");
            $("#divPD73").show();
            $("#div_Rep_Cat_2").show();
            $("#divPD31").show();
            completaValores_Cat([1, 2, 3, 4, 6, 35]);//no necesario tipodeservicio(6)
            arrayParameters_cat = arrayComponentes_cat;
            componentes = {
                idCompSector: "#txtIdSectorRep_Cat",
                descCompSector: "#txtDescSectorRep_Cat",
                idCompSigSector: "#txtIdTipoSuministroRep_Cat"
            };
            autoSeleccionaProvinciaDistrito_CatReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cat", "#txtDescProvinciaRep_Cat", "#txtIdDistritoRep_Cat", "#txtDescDistritoRep_Cat", "#txtIdSectorRep_Cat", "1", componentes, true);
            saltoSiguiente("#txtIdTipoSuministroRep_Cat", "#txtIdTipoServicioRep_Cat");
            saltoSiguiente("#txtIdTipoServicioRep_Cat", "#txtIdSitConexRep_Cat");
            cargaDataAutoComp(agregaItemTodos($.grep(listaTipoServicio, function (toServicio) {
                return toServicio.id == TIPOSERVICIO.AGUA || toServicio.id == TIPOSERVICIO.AGUA_DESAGUE;
            })), "#txtIdTipoServicioRep_Cat", "#txtDescTipoServicioRep_Cat", "#txtIdSitConexRep_Cat");
            saltoSiguiente("#txtIdSitConexRep_Cat", "#btnGenerarREP_CAT");
            break;
        case '8':
            $("#div_Rep_Cat_1").show( );
            $("#divPD11").show( );
            $("#divPD12").show( );
            $("#divCajaUsu").show();
            $("#div_periodo").show( );
            $("#divPD31").show( );
            saltoSiguiente("#txt_fechaInicioREP_CAT", "#txt_fechaFinREP_CAT");
            saltoSiguiente("#txt_fechaFinREP_CAT", "#txt_usuarioREP_CAT");
            saltoSiguiente("#txt_usuarioREP_CAT", "#btnGenerarREP_CAT");
            completaValores_Cat([1, 2, 11, 12]);
            arrayParameters_cat = arrayComponentes_cat;
            agregaComponentesNoObligatoriosCat([3]);
            autoSeleccionaProvinciaDistrito_CatReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cat", "#txtDescProvinciaRep_Cat", "#txtIdDistritoRep_Cat", "#txtDescDistritoRep_Cat", "#txt_fechaInicioREP_CAT");
            break;
        case '9':
            $("#div_Rep_Cat_1").show();
            $("#divPD21Opc").show();
            $("#divPD12Opc").show();
            $("#div_Rep_Cat_2").show();
            $("#divPD34").show();
            $("#txtIdDistritoOpcRep_Cat").unbind("keypress");
            saltoSiguiente("#txtIdDistritoOpcRep_Cat", "#txtIdCicloOpcRep_Cat");
            completaValores_Cat([30, 31, 32]);
            arrayParameters_cat = arrayComponentes_cat;
            autoSeleccionaProvinciaDistrito_CatReportesOpc(listaSoloProvincias, usuarioProvincia, usuarioDistrito, "#txtIdCicloOpcRep_Cat");
            saltoSiguiente("#txtIdCicloOpcRep_Cat", "#btnGenerarREP_CAT");
            break;
        case '10':
            $("#lblTipSumRep_Cat").html("(*)TIPO SUMINISTRO");
            $("#div_Rep_Cat_1").show();
            $("#divPD11").show();
            $("#divPD12").show();
            $("#divPD13").show();
            $("#div_Rep_Cat_2").show();
            $("#divPD31").show();
            $("#divPD51").show();
            $("#divPDTieneCaja").show();
            $("#divPD34").hide();
            $("p.pFlotante").remove();
            componentes = {
                idCompSector: "#txtIdSectorRep_Cat",
                descCompSector: "#txtDescSectorRep_Cat",
                idCompSigSector: "#txtIdTipoSuministroRep_Cat"
            };
            autoSeleccionaProvinciaDistrito_CatReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cat", "#txtDescProvinciaRep_Cat", "#txtIdDistritoRep_Cat", "#txtDescDistritoRep_Cat", "#txtIdSectorRep_Cat", "1", componentes);
            completaValores_Cat([1, 2, 3, 4, 6]);
            arrayParameters_cat = arrayComponentes_cat;
            agregaComponentesNoObligatoriosCat([4]);
            saltoSiguiente("#txtIdTipoSuministroRep_Cat", "#txtIdTipoServicioRep_Cat");
            cargaDataAutoComp($.grep(listaTipoServicio, function (toServicio) {
                return toServicio.id == TIPOSERVICIO.AGUA || toServicio.id == TIPOSERVICIO.DESAGUE;
            }), "#txtIdTipoServicioRep_Cat", "#txtDescTipoServicioRep_Cat", "#btnGenerarREP_CAT", null, null, "3006");
            break;
        case '11':
            $("#div_Rep_Cat_1").show();
            $("#divPD11").show();
            $("#divPD12").show();
            $("#div_Rep_Excel").show();
            completaValores_Cat([1, 2]);
            arrayParameters_cat = arrayComponentes_cat;
            autoSeleccionaProvinciaDistrito_CatReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cat", "#txtDescProvinciaRep_Cat", "#txtIdDistritoRep_Cat", "#txtDescDistritoRep_Cat", "#btnGenerarREP_CAT");
            break;
        case '12':
            $("p.pFlotante").remove();
            $("#div_Rep_Cat_1").show();
            $("#divPD11").show();
            $("#divPD12").show();
            $("#divPD13").show();
            $("#divPD14").show();
            $("#divPD15").show();
            $("#divPD16").show();
            $("#div_Rep_Cat_2").show();
            $("#divPD31").show();
            $("#divPD33").show();
            $("#divPD81").before("<p class=pFlotante></p>");
            $("#divPD81").show();
            $("#divPD82").show();
            $("#txtIdMznRep_Cat").val("");
            $("#txtDescMznRep_Cat").val("");
            $("#txtIdSectorRep_Cat").unbind("keypress");
            $("#div_Rep_Excel").show();
            saltoSiguiente("#txtIdLoteRep_Cat", "#txtIdSubLoteRep_Cat");
            saltoSiguiente("#txtIdSubLoteRep_Cat", "#txtIdTipoSuministroRep_Cat");
            saltoSiguiente("#txtIdTipoSuministroRep_Cat", "#txt_id_categoriaREP_CAT");
            saltoSiguiente("#txt_id_categoriaREP_CAT", "#txt_id_diametrocoaguaREP_CAT");
            saltoSiguiente("#txt_id_diametrocoaguaREP_CAT", "#txt_id_diametrocodesaREP_CAT");
            saltoSiguiente("#txt_id_diametrocodesaREP_CAT", "#btnGenerarREP_CAT");
            completaValores_Cat([1, 2, 3, 18, 4, 27, 28, 29]);
            arrayParameters_cat = arrayComponentes_cat;
            agregaComponentesNoObligatoriosCat([5, 6]);
            componentes = {
                idCompSector: "#txtIdSectorRep_Cat",
                descCompSector: "#txtDescSectorRep_Cat",
                idCompSigSector: "#txtIdMznRep_Cat",
                idCompMzna: "#txtIdMznRep_Cat",
                descCompMzna: "#txtDescMznRep_Cat",
                idCompSigMzna: "#txtIdLoteRep_Cat"
            };
            var lista_provincias_sin_todas = ((listaProvincias[0].id == 0) ? ((listaProvincias.slice()).splice(1, listaProvincias.length)) : (listaProvincias));
            autoSeleccionaProvinciaDistrito_CatReportes(lista_provincias_sin_todas, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cat", "#txtDescProvinciaRep_Cat", "#txtIdDistritoRep_Cat", "#txtDescDistritoRep_Cat", "#txtIdSectorRep_Cat", "1", componentes);
            break;
        case '13':
            $("#div_Rep_Cat_1").show( );
            $("#divPD11").show( );
            $("#divPD12").show( );
            $("#div_periodo").show( );
            $("#divCajaNumInscriLong").show();
            $("#divPD31").show( );
            saltoSiguiente("#txt_fechaInicioREP_CAT", "#txt_fechaFinREP_CAT");
            saltoSiguiente("#txt_fechaFinREP_CAT", "#txt_numInscripcionLongREP_CAT");
            saltoSiguiente("#txt_numInscripcionLongREP_CAT", "#btnGenerarREP_CAT");
            completaValores_Cat([1, 2, 11, 12, 13]);
            arrayParameters_cat = arrayComponentes_cat;
            autoSeleccionaProvinciaDistrito_CatReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cat", "#txtDescProvinciaRep_Cat", "#txtIdDistritoRep_Cat", "#txtDescDistritoRep_Cat", "#txt_fechaInicioREP_CAT");
            break;
        case '14':
            $("#div_Rep_Cat_1").show( );
            $("#divPD11").show();
            $("#divPD12").show();
            $("#div_Rep_Cat_2").show();
            $("#divPD42").show();
            $("#div_Rep_Excel").show();
            saltoSiguiente("#txtIdDistritoRep_Cat", "#txtIdEstadoPredioRep_Cat");
            saltoSiguiente("#txtIdEstadoPredioRep_Cat", "#btnGenerarREP_CAT");
            completaValores_Cat([1, 2, 8]);
            arrayParameters_cat = arrayComponentes_cat;
            agregaComponentesNoObligatoriosCat([23]);
            var lista_provincias_sin_todas = ((listaProvincias[0].id == 0) ? ((listaProvincias.slice()).splice(1, listaProvincias.length)) : (listaProvincias));
            autoSeleccionaProvinciaDistrito_CatReportes(lista_provincias_sin_todas, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cat", "#txtDescProvinciaRep_Cat", "#txtIdDistritoRep_Cat", "#txtDescDistritoRep_Cat", "#chkActivo_REP_MEd", null, null, true);
            break;
        case '15':
        case '17':
        case '18':
            $("#div_Rep_Cat_1").show( );
            $("#divPD11").show();
            $("#divPD12").show();
            $("#divRepFact_Cat").show();
            completaValores_Cat([1, 2, 15]);
            arrayParameters_cat = arrayComponentes_cat;
            autoSeleccionaProvinciaDistrito_CatReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cat", "#txtDescProvinciaRep_Cat", "#txtIdDistritoRep_Cat", "#txtDescDistritoRep_Cat", "#txt_id_mesRepFactI_Cat", null, null, true);
            break;
        case '16':
            $("#div_Rep_Cat_1").show( );
            $("#divPD11").show( );
            $("#divPD12").show( );
            completaValores_Cat([1, 2]);
            arrayParameters_cat = arrayComponentes_cat;
            autoSeleccionaProvinciaDistrito_CatReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cat", "#txtDescProvinciaRep_Cat", "#txtIdDistritoRep_Cat", "#txtDescDistritoRep_Cat", "#btnGenerarREP_CAT");
            break;
        case '19':
            $("#div_Rep_Cat_1").show( );
            $("#divPD11").show();
            $("#divPD12").show();
            $("#div_tipoDocumento").show();
            completaValores_Cat([1, 2, 25, 26]);
            arrayParameters_cat = arrayComponentes_cat;
            saltoSiguiente("#txtNroDoc_Cat", "#btnGenerarREP_CAT");
            $("#txtNroDoc_Cat").val("");
            $("#txtIdTipoDocRep_Cat").val("");
            $("#txtDescTipoDocRep_Cat").val("");
            limpiaDatDoc();
            autoSeleccionaProvinciaDistrito_CatReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cat", "#txtDescProvinciaRep_Cat", "#txtIdDistritoRep_Cat", "#txtDescDistritoRep_Cat", "#txtIdTipoDocRep_Cat");
            break;

        case '21':
            $("#div_Rep_Cat_1").show( );
            $("#divPD11").show( );
            $("#divPD12").show( );
            $("#divPD13").show( );
            $("#divPD14").show( );
            $("#txtIdMznRep_Cat").val("");
            $("#txtDescMznRep_Cat").val("");
            completaValores_Cat([1, 2, 3, 18]);
            arrayParameters_cat = arrayComponentes_cat;
            agregaComponentesNoObligatoriosCat([11, 14, 15]);
            componentes = {
                idCompSector: "#txtIdSectorRep_Cat",
                descCompSector: "#txtDescSectorRep_Cat",
                idCompSigSector: "#txtIdMznRep_Cat",
                idCompMzna: "#txtIdMznRep_Cat",
                descCompMzna: "#txtDescMznRep_Cat",
                idCompSigMzna: "#btnGenerarREP_CAT"
            };
            autoSeleccionaProvinciaDistrito_CatReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cat", "#txtDescProvinciaRep_Cat", "#txtIdDistritoRep_Cat", "#txtDescDistritoRep_Cat", "#txtIdSectorRep_Cat", "1", componentes);
            break;
        case '24':
            $("#div_Rep_Cat_1").show();
            $("#divPD11").show();
            $("#divPD12").show();
            completaValores_Cat([1, 2]);
            arrayParameters_cat = arrayComponentes_cat;
            agregaComponentesNoObligatoriosCat([11]);
            autoSeleccionaProvinciaDistrito_CatReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cat", "#txtDescProvinciaRep_Cat", "#txtIdDistritoRep_Cat", "#txtDescDistritoRep_Cat", "#btnGenerarREP_CAT", null, null, true);
            break;
        case '25':
        case '32':
            $("#div_Rep_Cat_1").show();
            $("#divPD11").show();
            $("#divPD12").show();
            $("#divRepConexNuevasInst_Cat").show();
            $("#div_Rep_Excel").show();
            completaValores_Cat([1, 2, 36]);
            arrayParameters_cat = arrayComponentes_cat;
            agregaComponentesNoObligatoriosCat([11, 12]);
            autoSeleccionaProvinciaDistrito_CatReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cat", "#txtDescProvinciaRep_Cat", "#txtIdDistritoRep_Cat", "#txtDescDistritoRep_Cat", "#txt_id_mesRepConexNuevasInst_Cat", null, null, true);
            break;
        case '26':
            $("#div_Rep_Cat_1").show();
            $("#divPD11").show();
            $("#divPD12").show();
            $("#divRepConexNuevasInst_Cat").show();
            $("#divRepServicios_Cat").show();
            completaValores_Cat([1, 2, 36, 39]);
            saltoSiguiente("#txt_id_anioRepConexNuevasInst_Cat", "#txtIdServicioISSRep_Cat");
            saltoSiguiente("#txtIdServicioISSRep_Cat", "#btnGenerarREP_CAT");
            arrayParameters_cat = arrayComponentes_cat;
            autoSeleccionaProvinciaDistrito_CatReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cat", "#txtDescProvinciaRep_Cat", "#txtIdDistritoRep_Cat", "#txtDescDistritoRep_Cat", "#txt_id_mesRepConexNuevasInst_Cat", null, null, true);
            break;
        case '27':
            $("#div_Rep_Cat_1").show();
            $("#divPD11").show();
            $("#divPD12").show();
            completaValores_Cat([1, 2]);
            arrayParameters_cat = arrayComponentes_cat;
            agregaComponentesNoObligatoriosCat([11]);
            autoSeleccionaProvinciaDistrito_CatReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cat", "#txtDescProvinciaRep_Cat", "#txtIdDistritoRep_Cat", "#txtDescDistritoRep_Cat", "#btnGenerarREP_CAT", null, null, true);
            break;
        case '28':
            $("#div_Rep_Cat_1").show();
            $("#divPD11").show();
            $("#divPD12").show();
            $("#div_Rep_Excel").show();
            completaValores_Cat([1, 2]);
            arrayParameters_cat = arrayComponentes_cat;
            agregaComponentesNoObligatoriosCat([11]);
            autoSeleccionaProvinciaDistrito_CatReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cat", "#txtDescProvinciaRep_Cat", "#txtIdDistritoRep_Cat", "#txtDescDistritoRep_Cat", "#btnGenerarREP_CAT", null, null, true);
            break;
        case '29':
            $("#divRepHistoricoSolicitudes_Cat").show();
            completaValores_Cat([41]);
            arrayParameters_cat = arrayComponentes_cat;
            agregaComponentesNoObligatoriosCat([16]);
            autoSeleccionaProvinciaDistrito_CatReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaHistoricoSolicitudes_Cat", "#txtDescProvinciaHistoricoSolicitudes_Cat", "#txtIdDistritoHistoricoSolicitudes_Cat", "#txtDescDistritoHistoricoSolicitudes_Cat", "#btnGenerarREP_CAT", null, null, true);
            $("#txt_id_mesRepHistoricoSolicitudes_Cat").focus();
            saltoSiguiente("#txt_id_mesRepHistoricoSolicitudes_Cat", "#txt_id_anioRepHistoricoSolicitudes_Cat");
            saltoSiguiente("#txt_id_anioRepHistoricoSolicitudes_Cat", "#txtIdProvinciaHistoricoSolicitudes_Cat");
            saltoSiguiente("#txtIdProvinciaHistoricoSolicitudes_Cat", "#txtIdDistritoHistoricoSolicitudes_Cat");
            saltoSiguiente("#txtIdDistritoHistoricoSolicitudes_Cat", "#btnGenerarREP_CAT");
            break;
        case '30':
            $("#divRepHistoricoOperaciones_Cat").show();
            $("#div_Rep_Excel").show();
            completaValores_Cat([42]);
            arrayParameters_cat = arrayComponentes_cat;
            agregaComponentesNoObligatoriosCat([17]);
            var lista_provincias_sin_todas = ((listaProvincias[0].id == 0) ? ((listaProvincias.slice()).splice(1, listaProvincias.length)) : (listaProvincias));
            autoSeleccionaProvinciaDistrito_CatReportes(lista_provincias_sin_todas, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRepHistoricoOperaciones_Cat", "#txtDescProvinciaRepHistoricoOperaciones_Cat", "#txtIdDistritoRepHistoricoOperaciones_Cat", "#txtDescDistritoRepHistoricoOperaciones_Cat", "#btnGenerarREP_CAT", null, null, true);
            $("#txt_id_operacionRepHistoricoOperaciones_Cat").focus();
            saltoSiguiente("#txt_id_operacionRepHistoricoOperaciones_Cat", "#txt_id_mesRepHistoricoOperaciones_Cat");
            saltoSiguiente("#txt_id_mesRepHistoricoOperaciones_Cat", "#txt_id_anioRepHistoricoOperaciones_Cat");
            saltoSiguiente("#txt_id_anioRepHistoricoOperaciones_Cat", "#txtIdProvinciaRepHistoricoOperaciones_Cat");
            saltoSiguiente("#txtIdProvinciaRepHistoricoOperaciones_Cat", "#txtIdDistritoRepHistoricoOperaciones_Cat");
            saltoSiguiente("#txtIdDistritoRepHistoricoOperaciones_Cat", "#btnGenerarREP_CAT");
            break;
        case '31':
            $("#div_Rep_Cat_TipoFecha").show();
            $("#div_Rep_Contabilidad").show();
            $("#rbtRadioSolicitudFactibilidad_Cat").show();
            $("#rbtRadioSolicitudConfirmacion_Cat").show();
            $("#rbtRadioNumeroFactibilidad_Cat").show();
            $("#rbtRadioSuministro_Cat").show();
            $("#lblDocumento1_Cat").show();
            $("#lblDocumento2_Cat").show();
            $("#lblDocumento3_Cat").show();
            $("#lblDocumento4_Cat").show();
            $("#div_Rep_Excel").show();
            saltoSiguiente("#txtIdProvinciaRep_Cat", "#txtIdDistritoRep_Cat");
            saltoSiguiente("#txtIdDistritoRep_Cat", "#txt_fechaInicio_2_REP_CAT");
            saltoSiguiente("#txt_fechaInicio_2_REP_CAT", "#txt_fechaFin_2_REP_CAT");
            saltoSiguiente("#txt_fechaFin_2_REP_CAT", "#txtIdTipoSolicitudFactibilidadRep_Cat");
            saltoSiguiente("#txtIdTipoSolicitudFactibilidadRep_Cat", "#txtIdUsuarioRegistroRep_Cat");
            saltoSiguiente("#txtIdUsuarioRegistroRep_Cat", "#btnGenerarREP_CAT");
            saltoSiguiente("#txt_numeroDocumentoREP_CAT", "#btnGenerarREP_CAT");
            cargar_div_tipofecha_Cat('1');
            mdch("#rbtRadioFechaRegistroSolicitud_Cat", true);
            mdch("#chkContabilidad_cat", false);
            completaValores_Cat([44, 45, 46]);
            arrayParameters_cat = arrayComponentes_cat;
            agregaComponentesNoObligatoriosCat([11, 18, 19, 20, 21, 22, 24, 26, 27]);
            autoSeleccionaProvinciaDistrito_CatReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cat", "#txtDescProvinciaRep_Cat", "#txtIdDistritoRep_Cat", "#txtDescDistritoRep_Cat", "#txt_fechaInicio_2_REP_CAT", null, null, true);
            break;
        case '33':
            $("#div_Rep_Cat_1").show();
            $("#divPD11").show();
            $("#div_periodo").show();
            saltoSiguiente("#txtIdProvinciaRep_Cat", "#txt_fechaInicioREP_CAT");
            saltoSiguiente("#txt_fechaInicioREP_CAT", "#txt_fechaFinREP_CAT");
            saltoSiguiente("#txt_fechaFinREP_CAT", "#btnGenerarREP_CAT");
            $("#div_Rep_Excel").show();
            completaValores_Cat([1, 47, 48]);
            arrayParameters_cat = arrayComponentes_cat;
            autoSeleccionaProvinciaDistrito_CatReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRep_Cat", "#txtDescProvinciaRep_Cat", "#txtIdDistritoRep_Cat", "#txtDescDistritoRep_Cat", "#txt_fechaInicioREP_CAT");
            break;
        case '34':
            //  $("#divImpresionMasiva").show();
            $("#div_periodo").show( );
            completaValores_Cat([47, 48]);
            arrayParameters_cat = arrayComponentes_cat;
            agregaComponentesNoObligatoriosCat([0]);
            $("#chkImpresionMasivaFCOpcRep_Cat").attr("checked", false);
            $("#txt_numInscripcionREP_CAT").focus();
            saltoSiguiente("#txt_numInscripcionREP_CAT", "#btnGenerarREP_CAT");
            componentes = {
                idCompCiclo: "#txtIdCicloRIOpcRep_Cat",
                descCompCiclo: "#txtDescCicloRIOpcRep_Cat",
                idCompSigCiclo: "#txtIdSectorRIOpcRep_Cat",
                idCompSector: "#txtIdSectorRIOpcRep_Cat",
                descCompSector: "#txtDescSectorRIOpcRep_Cat",
                idCompSigSector: "#txtIdManzanaRIOpcRep_Cat",
                idCompMzna: "#txtIdManzanaRIOpcRep_Cat",
                descCompMzna: "#txtDescManzanaRIOpcRep_Cat",
                idCompSigMzna: "#txtIdSectorRFOpcRep_Cat"
            };
            autoSeleccionaProvinciaDistrito_CatReportes(listaSoloProvincias, usuarioProvincia, usuarioDistrito, "#txtIdProvinciaRIOpcRep_Cat", "#txtDescProvinciaRIOpcRep_Cat", "#txtIdDistritoRIOpcRep_Cat", "#txtDescDistritoRIOpcRep_Cat", "#txtIdCicloRIOpcRep_Cat", "2", componentes);
            $("#div_Rep_Excel").show();
            break;
        case '35':
            $("#divRepConexNuevasInst_Cat").show();
            $("#div_Rep_Cat_3").show();
            completaValores_Cat([0, 36]);
            arrayParameters_cat = arrayComponentes_cat;
            $("#div_Rep_Cat_Word").show();
            $("#txt_numInscripcionREP_CAT").focus();
            saltoSiguiente("#txt_numInscripcionREP_CAT", "#txt_id_mesRepConexNuevasInst_Cat");
            saltoSiguiente("#txt_id_mesRepConexNuevasInst_Cat", "#txt_id_anioRepConexNuevasInst_Cat");
            saltoSiguiente("#txt_id_anioRepConexNuevasInst_Cat", "#btnGenerarREP_CAT");
            break;
        case '36':
            $("#div_periodo").show( );
            completaValores_Cat([47, 48]);
            arrayParameters_cat = arrayComponentes_cat;
            agregaComponentesNoObligatoriosCat([0]);
            $("#chkImpresionMasivaFCOpcRep_Cat").attr("checked", false);
            $("#txt_fechaInicioREP_CAT").focus();
            saltoSiguiente("#txt_fechaInicioREP_CAT", "#txt_fechaFinREP_CAT");
            saltoSiguiente("#txt_fechaFinREP_CAT", "#btnGenerarREP_CAT");
            $("#div_Rep_Excel").show();
            break;
        case '37':
            mdch("#chkSolicitudConfirmacion_Rep_Cat", true);
            $("#div_cambioNombre").show();
            completaValores_Cat([49]);
            arrayParameters_cat = arrayComponentes_cat;
            agregaComponentesNoObligatoriosCat([28]);
            console.log(arrayParameters_cat);
            break;

    }
}

function limpiar_fechas_Cat() {
    $("#txt_fechaInicio_2_REP_CAT").val("");
    $("#txt_fechaFin_2_REP_CAT").val("");
    $("#txt_numeroDocumentoREP_CAT").val("");
}
function cargar_div_tipofecha_Cat(sel) {
    $(".divTipoBusqueda_Cat").each(function () {
        $(this).hide();
    });
    asignarValorAC("#txtIdTipoSolicitudFactibilidadRep_Cat", "#txtDescTipoSolicitudFactibilidadRep_Cat", '-1');
    asignarValorAC("#txtIdUsuarioRegistroRep_Cat", "#txtDescUsuarioRegistroRep_Cat", '-1');
//    $("#txtIdUsuarioRegistroRep_Cat").val("");
//    $("#txtDescUsuarioRegistroRep_Cat").val("");
    $("#divRepTipoSolicitudesFact_Cat").hide();
    $("#divRepUsuarioRegistro_Cat").hide();
    limpiar_fechas_Cat();
    switch (sel) {
        case '1':
        case '2':
            $("#divRepTipoSolicitudesFact_Cat").show();
            $("#divRepUsuarioRegistro_Cat").show();
            $("#div_Rep_Cat_1").show();
            $("#divPD11").show();
            $("#divPD12").show();
            $("#div_periodo_2").show();
            setTimeout(function () {
                $("#txtIdProvinciaRep_Cat").focus();
            }, 150);
            if (valch("#chkContabilidad_cat")) {
                saltoSiguiente("#txtIdTipoSolicitudFactibilidadRep_Cat", "#btnGenerarREP_CAT");
                $("#divRepUsuarioRegistro_Cat").hide();
            } else {
                $("#divRepUsuarioRegistro_Cat").show();
                saltoSiguiente("#txtIdTipoSolicitudFactibilidadRep_Cat", "#txtIdUsuarioRegistroRep_Cat");
            }
            break;
        case '3':
        case '4':
        case '5':
        case '6':
        case '37':
            $("#lblEtiquetaSolicitud").html("N&#176; 2&#176; SOLICITUD");
            $("#div_numeroDocumento_Cat").show();
            $("#txt_numeroDocumentoREP_CAT").focus();
            break;
    }
    $("#txtTipoFecha_Cat").val(sel);
}

function autoSeleccionaProvinciaDistrito_CatReportes(listaProvincias, usuarioProvincia, usuarioDistrito, idCompProv, descCompProv, idCompDist,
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
        funcionDistrito: opcParaFuncionDistrito === '1' ? funcionAutoCompDistrito_CatReportes : opcParaFuncionDistrito === '2' ? funcionAutoCompDistrito_CatReportesRI : /*opcParaFuncionDistrito==='3'?funcionAutoCompDistrito_CatReportesRF:*/null,
        componentes: componentes,
        booTodos: booTodos
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}

function autoSeleccionaProvinciaDistrito_CatReportesOpc(listaProvincias, usuarioProvincia, usuarioDistrito, idCompSiguiente) {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaOpcRep_Cat",
        descCompProvincia: "#txtDescProvinciaOpcRep_Cat",
        idCompDistrito: "#txtIdDistritoOpcRep_Cat",
        descCompDistrito: "#txtDescDistritoOpcRep_Cat",
        idCompSiguiente: idCompSiguiente,
        funcionDistrito: funcionAutoCompDistritoOpc_CatReportes
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}

function autoSeleccionaProvinciaDistrito_CatReportesHistSolic(listaProvincias, usuarioProvincia, usuarioDistrito, idCompSiguiente) {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaHistoricoSolicitudes_Cat",
        descCompProvincia: "#txtDescProvinciaHistoricoSolicitudes_Cat",
        idCompDistrito: "#txtIdDistritoHistoricoSolicitudes_Cat",
        descCompDistrito: "#txtDescDistritoHistoricoSolicitudes_Cat",
        idCompSiguiente: idCompSiguiente,
        funcionDistrito: funcionAutoCompDistritoHistSolic_CatReportes
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);

}
function funcionAutoCompDistritoHistSolic_CatReportes(idProvincia) {

    return function (idDistrito) {
        agregar_distrito_rep_cat(idDistrito);

    };
}
function agregar_distrito_rep_cat(idDistrito) {
    if (distritos_seleccionados.length == 0) {//es el primero
        distritos_seleccionados += idDistrito;
        $("#distritosdivRepHistoricoSolicitudes_Cat").html("ID DE DISTRITOS SELECCIONADOS : " + distritos_seleccionados);
        $("#txtDistritosSelecionados_Rep_Cat").val(distritos_seleccionados);
    } else {
        if (!existe_distrito_rep_cat(idDistrito)) {
            distritos_seleccionados += "," + idDistrito;
            $("#distritosdivRepHistoricoSolicitudes_Cat").html("ID DE DISTRITOS SELECCIONADOS : " + distritos_seleccionados);
            $("#txtDistritosSelecionados_Rep_Cat").val(distritos_seleccionados);
        }

    }
}
function existe_distrito_rep_cat(idDistrito) {
    var array_distritos = distritos_seleccionados.split(",");
    var existe = false;
    for (var i = 0; i < array_distritos.length; i++) {
        if (array_distritos[i] == idDistrito) {
            existe = true;
            break;
        }
    }
    return existe;
}

function after_ready_cat_reportes(listaEstadoPredio, listaTipoSuministro,
        listaSituacionAgua, parListaAnio, parListaMes, listaOrigenConexionFisica, fecha, listaTipoDocumento,
        listaSituacionDatComp, listaCategorias, listaDiametroCoagua, listaDiametroCodesa, listaServicios, listaTipoSolicitudFactibilidad, mydataReportesCatastro) {
    listaAnioREP_CAT = parListaAnio;
    listaMesREP_CAT = parListaMes;
    saltoSiguiente("#txtIdLoteRep_Cat", "#txtIdSubLoteRep_Cat");
    saltoSiguiente("#chkConexCortada_Cat", "#btnGenerarREP_CAT");
    cargaDataAutoComp((agregaItemTodos(listaEstadoPredio)).sort(sortById), "#txtIdEstadoPredioRep_Cat", "#txtDescEstadoPredioRep_Cat", "#txtIdSitAguaRep_Cat", null, null, "3002");
    cargaDataAutoComp(agregaItemTodos(listaTipoSuministro), "#txtIdTipoSuministroRep_Cat", "#txtDescTipoSuministroRep_Cat", "#txtIdTipoServicioRep_Cat", null, null, "3005");
    cargaDataAutoComp(agregaItemTodos(listaSituacionAgua), "#txtIdSitAguaRep_Cat", "#txtDescSitAguaRep_Cat", "#txtIdOrigenConexionDesagueRep_Cat", null, null, "3003");
    cargaDataAutoComp(agregaItemTodos(listaOrigenConexionFisica), "#txtIdOrigenConexionAguaRep_Cat", "#txtDescOrigenConexionAguaRep_Cat", "#txt_id_mesREP_CAT", null, null, "3038");
    cargaDataAutoComp(agregaItemTodos(listaOrigenConexionFisica), "#txtIdOrigenConexionDesagueRep_Cat", "#txtDescOrigenConexionDesagueRep_Cat", "#txt_id_anioREP_CAT", null, null, "3038");

    cargaDataAutoComp(agregaItemTodos(getMesesRep_Cat()), "#txt_id_mesREP_CAT", "#txt_desc_mesREP_CAT", "#txtIdCicloRep_Cat", null, null, "20002");
    cargaDataAutoComp(agregaItemTodos(getAniosRep_Cat()), "#txt_id_anioREP_CAT", "#txt_desc_anioREP_CAT", "#btnGenerarREP_CAT", null, null, "20001");

    cargaDataAutoComp(getMesesRep_Cat(), "#txt_id_mesRepFactS_Cat", "#txt_desc_mesRepFactS_Cat", "#txt_id_anioRepFactS_Cat", null, null, "20002");
    cargaDataAutoComp(getAniosRep_Cat(), "#txt_id_anioRepFactS_Cat", "#txt_desc_anioRepFactS_Cat", "#btnGenerarREP_CAT", null, null, "20001");
    cargaDataAutoComp(getMesesRep_Cat(), "#txt_id_mesRepFactI_Cat", "#txt_desc_mesRepFactI_Cat", "#txt_id_anioRepFactI_Cat", null, null, "20002");
    cargaDataAutoComp(getAniosRep_Cat(), "#txt_id_anioRepFactI_Cat", "#txt_desc_anioRepFactI_Cat", "#txt_id_mesRepFactS_Cat", null, null, "20001");
    cargaDataAutoComp(getMesesRep_Cat(), "#txt_id_mesRepConexNuevasInst_Cat", "#txt_desc_mesRepConexNuevasInst_Cat", "#txt_id_anioRepConexNuevasInst_Cat", null, null, "20002");
    cargaDataAutoComp(getAniosRep_Cat(), "#txt_id_anioRepConexNuevasInst_Cat", "#txt_desc_anioRepConexNuevasInst_Cat", "#btnGenerarREP_CAT", null, null, "20001");
    cargaDataAutoComp(getMesesRep_Cat(), "#txt_id_mesRepHistoricoSolicitudes_Cat", "#txt_desc_mesRepHistoricoSolicitudes_Cat", "#txt_id_anioRepHistoricoSolicitudes_Cat", function () {
        $("#txt_id_anioRepHistoricoSolicitudes_Cat").focus();
    }, null, "20002");
    cargaDataAutoComp(getAniosRep_Cat(), "#txt_id_anioRepHistoricoSolicitudes_Cat", "#txt_desc_anioRepHistoricoSolicitudes_Cat", "#txtIdProvinciaHistoricoSolicitudes_Cat", function () {
        $("#txtIdProvinciaHistoricoSolicitudes_Cat").focus();
    }, null, "20001");

    cargaDataAutoComp(listaTipoDocumento, "#txtIdTipoDocRep_Cat", "#txtDescTipoDocRep_Cat", "#txtNroDoc_Cat",
            function (id) {
                setMaxLengthToTextNumDoc("#txtIdTipoDocRep_Cat", "#txtNroDoc_Cat");
                var longitud = $("#txtNroDoc_Cat").attr("maxlength");
                if ($("#txtNroDoc_Cat").val().length > longitud) {
                    $("#txtNroDoc_Cat").val("");
                }
            }, 1, '3007');
    cargaDataAutoComp(listaServicios, "#txtIdServicioISSRep_Cat", "#txtDescServicioISSRep_Cat", "#btnGenerarREP_CAT");
    var data = [{
            id: "0",
            descripcion: "SIN MEDIDOR"
        }, {
            id: "1",
            descripcion: "CON MEDIDOR"
        }];
    cargaDataAutoComp(agregaItemTodos(data), "#txtIdMedidorRep_Cat", "#txtDescMedidorRep_Cat", "#txtIdTipoServicioRep_Cat");
    cargaDataAutoComp(agregaItemTodos(listaSituacionDatComp), "#txtIdSitConexRep_Cat", "#txtDescSitConexRep_Cat", "#btnGenerarREP_CAT");
    cargaDataAutoComp(agregaItemTodos(listaCategorias), "#txt_id_categoriaREP_CAT", "#txt_desc_categoriaREP_CAT", "#txt_id_diametroconexionREP_CAT");
    cargaDataAutoComp(agregaItemTodos(listaDiametroCoagua), "#txt_id_diametrocoaguaREP_CAT", "#txt_desc_diametrocoaguaREP_CAT", "txt_id_diametrocodesaREP_CAT", null, null, "3015");
    cargaDataAutoComp(agregaItemTodos(listaDiametroCodesa), "#txt_id_diametrocodesaREP_CAT", "#txt_desc_diametrocodesaREP_CAT", "#btnGenerarREP_CAT", null, null, "3013");
//para operaciones
    cargaDataAutoComp(getMesesRep_Cat(), "#txt_id_mesRepHistoricoOperaciones_Cat", "#txt_desc_mesRepHistoricoOperaciones_Cat", "#txt_id_anioRepHistoricoOperaciones_Cat", function () {
        $("#txt_id_anioRepHistoricoOperaciones_Cat").focus();
    }, null, "20002");
    cargaDataAutoComp(getAniosRep_Cat(), "#txt_id_anioRepHistoricoOperaciones_Cat", "#txt_desc_anioRepHistoricoOperaciones_Cat", "#txtIdProvinciaRepHistoricoOperaciones_Cat", function () {
        $("#txtIdProvinciaRepHistoricoOperaciones_Cat").focus();
    }, null, "20001");
    cargaDataAutoComp(listaOperaciones_Reporte_Catastro, "#txt_id_operacionRepHistoricoOperaciones_Cat", "#txt_desc_operacionRepHistoricoOperaciones_Cat", "#txt_id_mesRepHistoricoOperaciones_Cat", function () {
        $("#txt_id_mesRepHistoricoOperaciones_Cat").focus();
    }, null, null);
    cargaDataAutoComp(agregaItemTodos(listaTipoSolicitudFactibilidad).sort(sortById), "#txtIdTipoSolicitudFactibilidadRep_Cat", "#txtDescTipoSolicitudFactibilidadRep_Cat", "#txtIdUsuarioRegistroRep_Cat");

    //agregaItemTodos .sort(sortById)
    asignarValorAC("#txtIdTipoSuministroRep_Cat", "#txtDescTipoSuministroRep_Cat", '-1');
    asignarValorAC("#txtIdMedidorRep_Cat", "#txtDescMedidorRep_Cat", '-1');
//    asignarValorAC("#txtIdTipoServicioRep_Cat", "#txtDescTipoServicioRep_Cat",'1');
    asignarValorAC("#txtIdEstadoPredioRep_Cat", "#txtDescEstadoPredioRep_Cat", '-1');
    asignarValorAC("#txtIdSitAguaRep_Cat", "#txtDescSitAguaRep_Cat", '-1');
    asignarValorAC("#txtIdOrigenConexionAguaRep_Cat", "#txtDescOrigenConexionAguaRep_Cat", '-1');
    asignarValorAC("#txtIdOrigenConexionDesagueRep_Cat", "#txtDescOrigenConexionDesagueRep_Cat", '-1');
    asignarValorAC("#txt_id_mesREP_CAT", "#txt_desc_mesREP_CAT", '-1');
    asignarValorAC("#txt_id_anioREP_CAT", "#txt_desc_anioREP_CAT", '-1');
    asignarValorAC("#txt_id_categoriaREP_CAT", "#txt_desc_categoriaREP_CAT", '-1');
    asignarValorAC("#txt_id_diametrocoaguaREP_CAT", "#txt_desc_diametrocoaguaREP_CAT", '-1');
    asignarValorAC("#txt_id_diametrocodesaREP_CAT", "#txt_desc_diametrocodesaREP_CAT", '-1');
    asignarValorAC("#txtIdSitConexRep_Cat", "#txtDescSitConexRep_Cat", '-1');
    asignarValorAC("#txtIdTipoSolicitudFactibilidadRep_Cat", "#txtDescTipoSolicitudFactibilidadRep_Cat", '-1');

    jQuery("#list48REP_CAT").jqGrid({
        data: mydataReportesCatastro,
        datatype: "local",
        height: 'auto',
        rowNum: 37,
        width: 'auto',
        rowList: [37],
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
            var idRadio = $("#list48REP_CAT input[value='" + rowid + "']").attr("id");
            if (status) {
                mdch("#" + idRadio, true);
                seleccionarReporteREP_Cat(rowid);
            }
        }
    });
    $.addBtnImprimir("#list48REP_CAT");
    $("#txt_fechaInicioREP_CAT").click(function () {
        limpiarfechasReporte();
    });


    $("#btnGenerarREP_CAT").button();
    estilizaBoton("#btnGenerarREP_CAT", BTN.GENERAR);
    $(".divReporteCat").each(function () {
        $(this).hide();
    });

    var dates = $("#txt_fechaInicioREP_CAT, #txt_fechaFinREP_CAT").datepicker({
        changeMonth: true,
        changeYear: true,
        numberOfMonths: 1,
        dateFormat: 'dd/mm/yy',
        onSelect: function (selectedDate) {
            var option = this.id === "txt_fechaInicioREP_CAT" ? "minDate" : "maxDate",
                    instance = $(this).data("datepicker");
            var date = $.datepicker.parseDate(
                    instance.settings.dateFormat ||
                    $.datepicker._defaults.dateFormat,
                    selectedDate, instance.settings);
            dates.not(this).datepicker("option", option, date);
            if (this.id === "txt_fechaInicioREP_CAT") {
                var depart = $.datepicker.parseDate('dd/mm/yy', selectedDate);
                // depart.setDate(depart.getDate() + parseInt('35'));
                // dates.not(this).datepicker("option", "maxDate", depart);
            }
        }
    });
    cargarListaUsuarioSistema();
    $("#txt_fechaInicioREP_CAT").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fecha
    });
    $("#txt_fechaFinREP_CAT").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fecha
    });
    //Ocultar txtDescripcion 
    $("#txtDescProvinciaRIOpcRep_Cat").hide();
    $("#txtDescDistritoRIOpcRep_Cat").hide();
    $("#txtDescCicloRIOpcRep_Cat").hide();
    $("#txtDescSectorRIOpcRep_Cat").hide();
    $("#txtDescManzanaRIOpcRep_Cat").hide();
    $("#txtDescProvinciaRFOpcRep_Cat").hide();
    $("#txtDescDistritoRFOpcRep_Cat").hide();
    $("#txtDescCicloRFOpcRep_Cat").hide();
    $("#txtDescSectorRFOpcRep_Cat").hide();
    $("#txtDescManzanaRFOpcRep_Cat").hide();

    setMensaje("#msjReporteCAT", "", 1);
//    $("#chkSoloUsuariosHabilitadosRep_Cat").on("change", function () {
//        obtenerUsuariosSistemaFlagHabilitados("#txtIdUsuarioRegistroRep_Cat", "#txtDescUsuarioRegistroRep_Cat", "#btnGenerarREP_CAT", "#msjReporteCAT",valch("#chkSoloUsuariosHabilitadosRep_Cat"));
//    });
}
function getMesesRep_Cat() {
    var meses = listaMesREP_CAT;
    return meses;
}

function getAniosRep_Cat() {
    var anios = listaAnioREP_CAT;
    return anios;
}

//Se agrego los valores tipoDato y key para fines de serializar los parametros
function completaValores_Cat(arrComponentes) {
    arrayComponentes_cat = [];
    arrayChecks_cat = [];
    for (var i in arrComponentes) {
        switch (arrComponentes[i]) {
            case 0:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txt_numInscripcionREP_CAT",
                        "descripcion": "NUM_INSCRIPCI&Oacute;N",
                        "tipoDato": TIPO_DATO.LONG,
                        "key": "num_inscripcion"
                    }]);
                break;
            case 1:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txtIdProvinciaRep_Cat",
                        "descripcion": "PROVINCIA",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_provincia"
                    }]);
                break;
            case 2:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txtIdDistritoRep_Cat",
                        "descripcion": "DISTRITO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_distrito"
                    }]);
                break;
            case 3:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txtIdSectorRep_Cat",
                        "descripcion": "SECTOR",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_sector"
                    }]);
                break;
            case 4:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txtIdTipoSuministroRep_Cat",
                        "descripcion": "TIPO_SUMINISTRO",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "id_tipo_suministro"
                    }]);
                break;
            case 5:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txtIdMedidorRep_Cat",
                        "descripcion": "OPCION_MEDIDOR",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "is_medidor"
                    }]);
                break;
            case 6:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txtIdTipoServicioRep_Cat",
                        "descripcion": "TIPO_SERVICIO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_tipo_servicio"
                    }]);
                break;
            case 7:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txtIdCicloRep_Cat",
                        "descripcion": "CICLO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_ciclo"
                    }]);
                break;
            case 8:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txtIdEstadoPredioRep_Cat",
                        "descripcion": "ESTADO_PREDIO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_estado"
                    }]);
                break;
            case 9:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txtIdSitAguaRep_Cat",
                        "descripcion": "SITUACI&Oacute;N_AGUA",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_situacion_agua"
                    }]);
                break;
            case 10:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txt_periodoREP_CAT",
                        "descripcion": "PERIODO"
                    }]);
                break;
            case 11:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txt_fechaInicioREP_CAT",
                        "descripcion": "FECHA_INICIO",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "fecha_inicio"
                    }]);
                break;
            case 12:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txt_fechaFinREP_CAT",
                        "descripcion": "FECHA_FIN",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "fecha_final"
                    }]);
                break;
            case 13:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txt_numInscripcionLongREP_CAT",
                        "descripcion": "NUM_INSCRIPCI&Oacute;N",
                        "tipoDato": TIPO_DATO.LONG,
                        "key": "num_inscripcion"
                    }]);
                break;
            case 14:
                arrayChecks_cat = arrayChecks_cat.concat([{
                        "id": "#chkFactible_REP_MEd"
                    }]);
                break;
            case 15:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txt_id_mesRepFactI_Cat",
                        "descripcion": "MES_INFERIOR",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "mes_inferior"
                    }, {
                        "id": "#txt_id_anioRepFactI_Cat",
                        "descripcion": "A&Ntilde;O_INFERIOR",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "anio_inferior"
                    }, {
                        "id": "#txt_id_mesRepFactS_Cat",
                        "descripcion": "MES_SUPERIOR",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "mes_superior"
                    }, {
                        "id": "#txt_id_anioRepFactS_Cat",
                        "descripcion": "A&Ntilde;O_SUPERIOR",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "anio_superior"
                    }]);
                break;
            case 16:
                arrayChecks_cat = arrayChecks_cat.concat([{
                        "id": "#chkAnulado_REP_MEd"
                    }]);
                break;
            case 17:
                arrayChecks_cat = arrayChecks_cat.concat([{
                        "id": "#chkPotencial_REP_MEd"
                    }]);
                break;
            case 18:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txtIdMznRep_Cat",
                        "descripcion": "MANZANA",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_manzana"
                    }]);
                break;
            case 19:
                arrayChecks_cat = arrayChecks_cat.concat([{
                        "id": "#chkUniFam_REP_MEd"
                    }]);
                break;
            case 20:
                arrayChecks_cat = arrayChecks_cat.concat([{
                        "id": "#chkMultiFam_REP_MEd"
                    }]);
                break;
            case 21:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txt_numRutaLecturaREP_CAT",
                        "descripcion": "RUTA_LECTURA"
                    }]);
                break;
            case 22:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txtIdOrigenConexionAguaRep_Cat",
                        "descripcion": "ORIGEN_CONEXI&Oacute;N_AGUA",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_origen_conexion_agua"
                    }]);
                break;
            case 23:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txtIdOrigenConexionDesagueRep_Cat",
                        "descripcion": "ORIGEN_CONEXI&Oacute;N_DESAG&Uuml;E",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_origen_conexion_desague"
                    }]);
                break;
            case 24:
                arrayChecks_cat = arrayChecks_cat.concat([{
                        "id": "#chkActivo_REP_MEd"
                    }]);
                break;
            case 25:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txtIdTipoDocRep_Cat",
                        "descripcion": "TIPO DE DOCUMENTO",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "id_tipo_documento"
                    }]);
                break;
            case 26:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txtNroDoc_Cat",
                        "descripcion": "NUMERO_DE_DOCUMENTO",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "num_documento"
                    }]);
                break;
            case 27:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txt_id_categoriaREP_CAT",
                        "descripcion": "CATEGORIA",
                        "tipoDato": TIPO_DATO.LONG,
                        "key": "id_categoria"
                    }]);
                break;
            case 28:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txt_id_diametrocoaguaREP_CAT",
                        "descripcion": "DIAMETRO_CONEXION_AGUA",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "id_diametro_coagua"
                    }]);
                break;
            case 29:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txt_id_diametrocodesaREP_CAT",
                        "descripcion": "DIAMETRO_CONEXION_DESAGUE",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "id_diametro_codesa"
                    }]);
                break;
            case 30:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txtIdProvinciaOpcRep_Cat",
                        "descripcion": "PROVINCIA",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_provincia_opc"
                    }]);
                break;
            case 31:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txtIdDistritoOpcRep_Cat",
                        "descripcion": "DISTRITO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_distrito_opc"
                    }]);
                break;
            case 32:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txtIdCicloOpcRep_Cat",
                        "descripcion": "CICLO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_ciclo_opc"
                    }]);
                break;
            case 33:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txt_id_mesREP_CAT",
                        "descripcion": "MES_REGISTRO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "mes"
                    }]);
                break;
            case 34:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txt_id_anioREP_CAT",
                        "descripcion": "A\xd1O_REGISTRO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "anio"
                    }]);
                break;
            case 35:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txtIdSitConexRep_Cat",
                        "descripcion": "SITUACI&Oacute;N_CONEXI&OacuteN",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "id_situacion_conexion"
                    }]);
                break;
            case 36:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txt_id_mesRepConexNuevasInst_Cat",
                        "descripcion": "MES",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "v_mes"
                    },
                    {
                        "id": "#txt_id_anioRepConexNuevasInst_Cat",
                        "descripcion": "A\xd1O",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "v_anio"
                    }]);
                break;
            case 37:
                arrayComponentes_cat = arrayComponentes_cat.concat([
                    {
                        "id": "#txtIdProvinciaRIOpcRep_Cat",
                        "descripcion": "PROVINCIA_RANGO_INICIAL",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "v_id_provincia_RI"
                    },
                    {
                        "id": "#txtIdDistritoRIOpcRep_Cat",
                        "descripcion": "DISTRITO_RANGO_INICIAL",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "v_id_distrito_RI"
                    },
                    {
                        "id": "#txtIdCicloRIOpcRep_Cat",
                        "descripcion": "CICLO_RANGO_INICIAL",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "v_id_ciclo_RI"
                    },
                    {
                        "id": "#txtIdSectorRIOpcRep_Cat",
                        "descripcion": "SECTOR_RANGO_INICIAL",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "v_id_sector_RI"
                    },
                    {
                        "id": "#txtIdManzanaRIOpcRep_Cat",
                        "descripcion": "MANZANA_RANGO_INICIAL",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "v_id_manzana_RI"
                    }
                ]);
                break;
            case 38:
                arrayComponentes_cat = arrayComponentes_cat.concat([
                    {
                        "id": "#txtIdProvinciaRFOpcRep_Cat",
                        "descripcion": "PROVINCIA_RANGO_FINAL",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "v_id_provincia_RF"
                    },
                    {
                        "id": "#txtIdDistritoRFOpcRep_Cat",
                        "descripcion": "DISTRITO_RANGO_FINAL",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "v_id_distrito_RF"
                    },
                    {
                        "id": "#txtIdCicloRFOpcRep_Cat",
                        "descripcion": "CICLO_RANGO_FINAL",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "v_id_ciclo_RF"
                    },
                    {
                        "id": "#txtIdSectorRFOpcRep_Cat",
                        "descripcion": "SECTOR_RANGO_FINAL",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "v_id_sector_RF"
                    },
                    {
                        "id": "#txtIdManzanaRFOpcRep_Cat",
                        "descripcion": "MANZANA_RANGO_FINAL",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "v_id_manzana_RF"
                    }
                ]);
                break;
            case 39:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txtIdServicioISSRep_Cat",
                        "descripcion": "SERVICIO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "num_servicio"
                    }]);
                break;
            case 40:
                arrayChecks_cat = arrayChecks_cat.concat([{
                        "id": "#chkFichaUnifamiliarRepCat"
                    }, {
                        "id": "#chkFichaMultifamiliarPrincipalRepCat"
                    }]);
                break;
            case 41:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txt_id_anioRepHistoricoSolicitudes_Cat",
                        "descripcion": "A&Ntilde;O",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "anio"
                    }, {
                        "id": "#txt_id_mesRepHistoricoSolicitudes_Cat",
                        "descripcion": "MES",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "mes"
                    }, {
                        "id": "#txtIdProvinciaHistoricoSolicitudes_Cat",
                        "descripcion": "PROVINCIA",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "provincia"
                    }, {
                        "id": "#txtIdDistritoHistoricoSolicitudes_Cat",
                        "descripcion": "DISTRITO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "distrito"
                    }, {
                        "id": "#txt_desc_mesRepHistoricoSolicitudes_Cat",
                        "descripcion": "DESC_MES",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_mes"
                    }]);
                break;
            case 42:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txt_id_operacionRepHistoricoOperaciones_Cat",
                        "descripcion": "OPERACI&Oacute;N",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "operacion"
                    }, {
                        "id": "#txt_id_mesRepHistoricoOperaciones_Cat",
                        "descripcion": "MES",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "mes"
                    }, {
                        "id": "#txt_id_anioRepHistoricoOperaciones_Cat",
                        "descripcion": "A&Ntilde;O",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "anio"
                    }, {
                        "id": "#txtIdProvinciaRepHistoricoOperaciones_Cat",
                        "descripcion": "PROVINCIA",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "provincia"
                    }, {
                        "id": "#txtIdDistritoRepHistoricoOperaciones_Cat",
                        "descripcion": "DISTRITO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "distrito"
                    }]);
                break;
            case 43:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#chkExcel_cat",
                        "descripcion": "EXPORTAR_A_EXCEL",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "exportar"
                    }]);
                break;
            case 44:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txtTipoFecha_Cat",
                        "descripcion": "TIPO_FECHA",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "tipo_fecha"
                    }]);
                break;
            case 45:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txtIdTipoSolicitudFactibilidadRep_Cat",
                        "descripcion": "TIPO_SOLICITUD_FACTIBILIDAD",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_tipo_solicitud_factibilidad"
                    }]);
                break;
            case 46:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txtIdUsuarioRegistroRep_Cat",
                        "descripcion": "ID_USUARIO_REGISTRO",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "id_usuario_registro"
                    }]);
                break;
            case 47:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txt_fechaInicioREP_CAT",
                        "descripcion": "FECHA_INICIO",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha_inicio"
                    }]);
                break;
            case 48:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txt_fechaFinREP_CAT",
                        "descripcion": "FECHA_FIN",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha_final"
                    }]);
                break;
            case 49:
                arrayComponentes_cat = arrayComponentes_cat.concat([{
                        "id": "#txt_numeroSolicitudREP_CAT",
                        "descripcion": "NUM_SOLICITUD",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "num_solicitud"
                    }]);
                break;


        }
    }
}
function limpiarfechasReporte() {
    $("#txt_fechaInicioREP_CAT").val("");
    $("#txt_fechaFinREP_CAT").val("");
}
function cambiarEtiquetaSolicitudCatRep(valor) {
    if (valch($("#chkSolicitudConfirmacion_Rep_Cat"))) {
        $("#lblEtiquetaSolicitud").html("(*)N&#176; SEGUNDA SOLICITUD");
    } else {
        $("#lblEtiquetaSolicitud").html("(*)N&#176; PRIMERA SOLICITUD");
    }
}

function generarReporteCatastro() {
    $("#msjReporteCAT").text("");
    console.log(arrayComponentes_cat);
    var mensaje = evaluarCamposVacios(arrayComponentes_cat, null, false);
    mensaje += evaluarChecksMarcados(arrayChecks_cat, mensaje, msjarrayChecks_cat);

    if ($.trim(mensaje).length !== 0)
    {
        $("#msjReporteCAT").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else
    {
        if (!$("#txt_id_anioREP_CAT").is(":hidden") && !$("#txt_id_mesREP_CAT").is(":hidden") && $("#txt_id_anioREP_CAT").val() === -1 & $("#txt_id_mesREP_CAT").val() !== -1 & $('input[name=bREP_CAT]:checked').attr('value') === 4)
            $("#msjReporteCAT").html("<span class='lbFracaso'>ES NECESARIO QUE INGRESE EL A&Ntilde;O DE REGISTRO, PARA BUSCAR POR MES DE REGISTRO</span>");
        else {
            if ($('input[name=bREP_CAT]:checked').attr('value') === 18 && (!verificarDocRep_Cat())) {
                return;
            } else {
                var data = {
                    nro_reporte: $('input[name=bREP_CAT]:checked').attr('value'),
                    num_inscripcion: $("#txt_numInscripcionREP_CAT").val(),
                    id_tipo_cliente: $("#txtIdTipoDocRep_Cat").val(),
                    id_cliente: $("#txtNroDoc_Cat").val(),
                    impresion_masiva: $("#chkImpresionMasivaFCOpcRep_Cat").is(":checked")
                };
                var formatoExceloPDF_CAT_REPORTES = false;
                var formatoWordoPDF_CAT_REPORTES = false;
                switch ($('input[name=bREP_CAT]:checked').attr('value')) {
                    case '11':
                    case '12':
                    case '14':
                    case '20':
                    case '25':
                    case '28':
                    case '30':
                    case '31':
                    case '32':
                    case '33':
                    case '34':
                    case '36':
                    case '37':
                        formatoExceloPDF_CAT_REPORTES = true;
                        break;
                    case '35':
                        formatoWordoPDF_CAT_REPORTES = true;
                        break;
                }
                ajaxGeneral("verificarReportesCat.htm", data,
                        function () {
                            $("#btnGenerarREP_CAT").button("option", "disabled", true);
                            setMensaje("#msjReporteCAT", "VERIFICANDO USUARIO...", 1);
                        },
                        function (datar) {
                            ejecutarSuccessDefault(datar, function (msg, datat) {
                                $("#msjReporteCAT").html(msg);
                                var numero_reporte = $('input[name=bREP_CAT]:checked').attr('value');
                                var dataReport = {
                                    filename: "reporte",
                                    format: (formatoWordoPDF_CAT_REPORTES ? (valch("#chkWord_cat") ? "docx" : "pdf") : ((numero_reporte == 29) ? ("xls") : (((formatoExceloPDF_CAT_REPORTES) ? ($("#chkExcel_cat").is(":checked") ? "xls" : "pdf") : "pdf")))),
                                    nro_rep: numero_reporte,
                                    parametros: serializeParametrosRequest(arrayParameters_cat)
                                };

                                $.download('GenerarReporteCatastro.htm', $.param(dataReport), "btnGenerarREP_CAT", "msjReporteCAT", "GENERANDO REPORTE...",
                                        "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
                            }, function (msg) {
                                $("#msjReporteCAT").html(msg);
                            }, function (msg) {
                                $("#msjReporteCAT").html(msg);
                            }, null, null, null, false);

                        }, function () {
                }, function () {
//                    $("#btnGenerarREP_CAT").button("option", "disabled", false);
                }, true);
            }
        }

    }

}
function limpia_espacios(id) {
    return $.trim(id);
}
function habilitar_CAT() {

    $("#msjReporteCAT").text("");
    $("#btnGenerarREP_CAT").button("option", "disabled", false);
}


function limpiaDatDoc() {

    $("#txtNroDoc_Cat").val("");
    $("#txtIdTipoDocRep_Cat").val("");
    $("#txtDescTipoDocRep_Cat").val("");
}

function cargarListaUsuarioSistema() {
    obtenerUsuariosSistema("#txt_usuarioREP_CAT", "#txt_nombUsuarioREP_CAT", "#btnGenerarREP_CAT", "");
    obtenerUsuariosSistema("#txtIdUsuarioRegistroRep_Cat", "#txtDescUsuarioRegistroRep_Cat", "#btnGenerarREP_CAT", "#msjReporteCAT");
    cargaDataAutoComp(agregaItemTodos(obtenerDataAC("#txtIdUsuarioRegistroRep_Cat")).sort(sortById), "#txtIdUsuarioRegistroRep_Cat", "#txtDescUsuarioRegistroRep_Cat", "#btnGenerarREP_CAT");
}
//Caso general en la mayoria de reportes
function funcionAutoCompDistrito_CatReportes(idProvincia, componentes) {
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
function funcionAutoCompDistrito_CatReportesRI(idProvincia, componentes) {
    return function (idDistrito) {
        obtenerCiclos(idProvincia, idDistrito, componentes.idCompCiclo, componentes.descCompCiclo, componentes.idCompSigCiclo, function () {
            //asignar valor de provincia, distrito y ciclo en el Rango final
            $("#txtIdProvinciaRFOpcRep_Cat").val(idProvincia);
            $("#txtIdDistritoRFOpcRep_Cat").val(idDistrito);
            $("#txtIdCicloRFOpcRep_Cat").val($(componentes.idCompCiclo).val());
            funcionAutoCompSectorMznasCatReportes(idProvincia, idDistrito);
            obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorRIOpcRep_Cat", "#txtDescSectorRIOpcRep_Cat", componentes.idCompSigSector,
                    function (idSectorComercial) {
                        $("#txtIdSectorRFOpcRep_Cat").val("");
                        $("#txtIdManzanaRFOpcRep_Cat").val("");
                        obtenerManzanas(idProvincia, idDistrito, idSectorComercial, componentes.idCompMzna, componentes.descCompMzna, componentes.idCompSigMzna, function () {
                            $("#txtIdManzanaRFOpcRep_Cat").val("");
                        }, false);
                    }, false);
//                asignarValorAC("#txtIdCicloRFOpcRep_Cat", "#txtDescCicloRFOpcRep_Cat", $(componentes.idCompCiclo).val());
        }, false);
        obtenerSectorComercial(idProvincia, idDistrito, componentes.idCompSector, componentes.descCompSector, componentes.idCompSigSector,
                function (idSectorComercial) {
                    obtenerManzanas(idProvincia, idDistrito, idSectorComercial, componentes.idCompMzna, componentes.descCompMzna, componentes.idCompSigMzna, null, false);
                }, false);
    };
}
//Para rango final
function funcionAutoCompDistrito_CatReportesRF(idProvincia, componentes) {
    return function (idDistrito) {
        obtenerCiclos(idProvincia, idDistrito, componentes.idCompCiclo, componentes.descCompCiclo, componentes.idCompSigCiclo, null, false);
        obtenerSectorComercial(idProvincia, idDistrito, componentes.idCompSector, componentes.descCompSector, componentes.idCompSigSector,
                function (idSectorComercial) {
                    var idSectorRI = $("#txtIdSectorRIOpcRep_Cat").val();
                    if (idSectorComercial >= idSectorRI)
                        obtenerManzanas(idProvincia, idDistrito, idSectorComercial, componentes.idCompMzna, componentes.descCompMzna, componentes.idCompSigMzna, function () {
                            var idManzanaRI = $("#txtIdManzanaRIOpcRep_Cat").val();
                            var idManzanaRF = $("#txtIdManzanaRFOpcRep_Cat").val();
                            if (idManzanaRI > idManzanaRF) {
                                setTimeout(function () {
                                    $("#txtIdManzanaRFOpcRep_Cat").val("");
                                }, T_SMALL);
                                return;
                            }
                        }, false);
                    else {
                        setTimeout(function () {
                            $("#txtIdSectorRFOpcRep_Cat").val("");
                        }, T_SMALL);
                        return;
                    }
                }, false);
    };
}
function funcionAutoCompSectorMznasCatReportes(idProvincia, idDistrito) {
    obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorRFOpcRep_Cat", "#txtDescSectorRIOpcRep_Cat", "#txtIdManzanaRFOpcRep_Cat",
            function (idSectorComercial) {
                var idSectorRI = Number($("#txtIdSectorRIOpcRep_Cat").val());
                if (Number(idSectorComercial) >= idSectorRI)
                    obtenerManzanas(idProvincia, idDistrito, idSectorComercial, "#txtIdManzanaRFOpcRep_Cat", "#txtDescManzanaRFOpcRep_Cat", "#btnGenerarREP_CAT", function (idManzana) {
                        var idManzanaRI = Number($("#txtIdManzanaRIOpcRep_Cat").val());
                        if (Number(idManzana) < idManzanaRI) {
                            setTimeout(function () {
                                $("#txtIdManzanaRFOpcRep_Cat").val("");
                            }, T_SMALL);
                            return;
                        }
                    }, false);
                else {
                    setTimeout(function () {
                        $("#txtIdSectorRFOpcRep_Cat").val("");
                    }, T_SMALL);
                    return;
                }
            }, false);
}
function funcionAutoCompDistritoOpc_CatReportes(idProvincia) {

    return function (idDistrito) {
        obtenerCiclosOpc(idProvincia, idDistrito, "#txtIdCicloOpcRep_Cat", "#txtDescCicloOpcRep_Cat", "#btnGenerarREP_CAT");
        //obtenerSituacionConexion("#txtSitConexRep_Cat");
        //sobtenerRutasLectura(idProvincia, idDistrito, -1, "#txt_numRutaLecturaREP_CAT", "#txt_descRutaLecturaREP_CAT", "#btnGenerarREP_CAT");
    };
}

function obtenerCiclosOpc(idProvincia, idDistrito, txtIdCiclo, txtDescCiclo, txtIdSiguiente, funcion, booTodos, asyn) {
    var data = {
        idProvincia: idProvincia,
        idDistrito: idDistrito,
        todos: (booTodos !== undefined && booTodos !== null) ? booTodos : false
    };
    ajaxListaAutoComplete('obtenerCiclosOpc.htm', data, txtIdCiclo, txtDescCiclo, txtIdSiguiente, funcion, asyn);
}

function verificarDocRep_Cat() {
    var longitud = $("#txtNroDoc_Cat").attr("maxlength");
    if ($("#txtNroDoc_Cat").val().length !== longitud) {
        $("#msjReporteCAT").html("<span class='lbFracaso'>DOCUMENTO INV&Aacute;LIDO, DEBE TENER " + longitud + " D&Iacute;GITOS</span>");
        $("#txtNroDoc_Cat").focus();
        return false;
    }
    return true;
}

function agregaComponentesNoObligatoriosCat(arrComponentes) {
    for (var i in arrComponentes) {
        switch (arrComponentes[i]) {
            case 0:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#chkImpresionMasivaFCOpcRep_Cat",
                        "tipoDato": TIPO_DATO.BOOLEAN,
                        "key": "impresion_masiva",
                        "tipoComp": "checkbox"
                    }]);
                break;
            case 2:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#chkConexCortada_Cat",
                        "tipoDato": TIPO_DATO.BOOLEAN,
                        "key": "conexionCortada",
                        "tipoComp": "checkbox"
                    }]);
                break;
            case 3:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#txt_usuarioREP_CAT",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "id_usuario"
                    }]);
                break;
            case 4:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#chkIdTieneCajaRep_Cat",
                        "tipoDato": TIPO_DATO.BOOLEAN,
                        "key": "tiene_caja",
                        "tipoComp": "checkbox"
                    }]);
                break;
            case 5:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#txtIdLoteRep_Cat",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_lote"
                    }]);
                break;
            case 6:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#txtIdSubLoteRep_Cat",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_sublote"
                    }]);
                break;
            case 7:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#chkActivo_REP_MEd",
                        "tipoDato": TIPO_DATO.BOOLEAN,
                        "key": "activo",
                        "tipoComp": "checkbox"
                    }]);
                break;
            case 8:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#chkFactible_REP_MEd",
                        "tipoDato": TIPO_DATO.BOOLEAN,
                        "key": "factible",
                        "tipoComp": "checkbox"
                    }]);
                break;
            case 9:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#chkPotencial_REP_MEd",
                        "tipoDato": TIPO_DATO.BOOLEAN,
                        "key": "potencial",
                        "tipoComp": "checkbox"
                    }]);
                break;
            case 10:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#chkAnulado_REP_MEd",
                        "tipoDato": TIPO_DATO.BOOLEAN,
                        "key": "anulada",
                        "tipoComp": "checkbox"
                    }]);
                break;
            case 11:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#txtDescProvinciaRep_Cat",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_provincia"
                    }, {
                        "id": "#txtDescDistritoRep_Cat",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_distrito"
                    }]);
                break;
            case 12:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#txt_desc_mesRepConexNuevasInst_Cat",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "v_desc_mes"
                    }]);
                break;
            case 13:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#chkFichaUnifamiliarRepCat",
                        "tipoDato": TIPO_DATO.BOOLEAN,
                        "key": "flagFichaUnifamiliar",
                        "tipoComp": "checkbox"
                    }, {
                        "id": "#chkFichaMultifamiliarPrincipalRepCat",
                        "tipoDato": TIPO_DATO.BOOLEAN,
                        "key": "flagFichaMultifamiliarPrincipal",
                        "tipoComp": "checkbox"
                    }]);
                break;
            case 14:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#txtDescSectorRep_Cat",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_sector"
                    }]);
                break;
            case 15:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#txtDescMznRep_Cat",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_manzana"
                    }]);
                break;
            case 16:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#txt_desc_mesRepHistoricoSolicitudes_Cat",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_mes"
                    }]);
                break;
            case 17:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#txt_desc_mesRepHistoricoOperaciones_Cat",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_mes"
                    },
                    {
                        "id": "#txtDescProvinciaRepHistoricoOperaciones_Cat",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_provincia"
                    },
                    {
                        "id": "#txtDescDistritoRepHistoricoOperaciones_Cat",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_distrito"
                    }]);
                break;
            case 18:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#txt_fechaInicio_2_REP_CAT",
                        "descripcion": "FECHA_INICIO",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha_inicio"
                    }]);
                break;
            case 19:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#txt_fechaFin_2_REP_CAT",
                        "descripcion": "FECHA_FIN",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha_final"
                    }]);
                break;

            case 20:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#txt_numeroDocumentoREP_CAT",
                        "descripcion": "NUMERO_DOCUMENTO",
                        "tipoDato": TIPO_DATO.LONG,
                        "key": "numero_documento"
                    }]);
                break;
            case 21:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#txtIdProvinciaRep_Cat",
                        "descripcion": "PROVINCIA",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_provincia"
                    }]);
                break;
            case 22:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#txtIdDistritoRep_Cat",
                        "descripcion": "DISTRITO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_distrito"
                    }]);
                break;
            case 23:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#txtDescEstadoPredioRep_Cat",
                        "descripcion": "DESCRIPCION_ESTADO",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_estado"
                    }]);
                break;
            case 24:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#txtDescTipoSolicitudFactibilidadRep_Cat",
                        "descripcion": "DESCRIPCION_TIPO_SOLICITUD_FACTIBILIDAD",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_tipo_solicitud_factibilidad"
                    }]);
                break;
            case 25:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#txtIdUsuarioRegistroRep_Cat",
                        "descripcion": "ID_USUARIO_REGISTRO",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "id_usuario_registro"
                    }]);
                break;
            case 26:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#txtDescUsuarioRegistroRep_Cat",
                        "descripcion": "NOMBRE_USUARIO_REGISTRO",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_usuario_registro"
                    }]);
                break;
            case 27:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#chkContabilidad_cat",
                        "tipoDato": TIPO_DATO.BOOLEAN,
                        "key": "flag_contabilidad",
                        "tipoComp": "checkbox"
                    }]);
                break;
            case 28:
                arrayParameters_cat = arrayParameters_cat.concat([{
                        "id": "#chkSolicitudConfirmacion_Rep_Cat",
                        "tipoDato": TIPO_DATO.BOOLEAN,
                        "key": "solicitud_confirmacion",
                        "tipoComp": "checkbox"
                    }]);
                break;
        }
    }
}
