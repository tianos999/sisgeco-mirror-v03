var arrayComponentes_MED;
var arrayParameters_MED;
function inicializar_med_reportes() {

    obtenerGrupos("#txtIdGrupo_MED", "#txtDescGrupo_MED", "#btnGenerarREP_MED", false);
    $("#btnGenerarREP_MED").button("option", "disabled", true);
    $("input[name=bREP_MED]").click(function () {
        $("#list48REP_MED").setSelection($(this).val());
    });

    $("#rbRango_REP_MEd").click(function () {
        if (!$("#div_Rep_Med_5").is(":visible")) {//Para evitar agregar elementos duplicados del array
            $("#div_Rep_Med_5").show();
            $("#div_Rep_Med_6").show();
            arrayComponentes_MED = arrayComponentes_MED.concat([{
                    "id": "#txt_fechaInicioMED_MED",
                    "descripcion": "FECHA_INICIO",
                    "tipoDato": TIPO_DATO.STRING,
                    "key": "fechainicio"
                }]);
            arrayComponentes_MED = arrayComponentes_MED.concat([{
                    "id": "#txt_fechaFinMED_MED",
                    "descripcion": "FECHA_FIN",
                    "tipoDato": TIPO_DATO.STRING,
                    "key": "fechafin"
                }]);
            arrayParameters_MED = arrayComponentes_MED;
            agregaComponentesNoObligatoriosMED([0]);
        }
    });
    $("#rbTodas_REP_MEd").click(function () {
        if ($("#div_Rep_Med_5").is(":visible")) {//Para evitar borrar elementos del array
            $("#div_Rep_Med_5").hide();
            $("#div_Rep_Med_6").hide();
            arrayComponentes_MED.pop();
            arrayComponentes_MED.pop();
            arrayParameters_MED.pop();
            arrayParameters_MED.pop();
            agregaComponentesNoObligatoriosMED([0]);
        }
    });

    $("#chkRangoPeriodo_Med").click(function () {
        if ((this.checked)) {
            $("#chkRangoPeriodos_Med:checkbox").attr("checked", false);
            $("#divPeriodoLectura_Med").show();
            $("#divPeriodoRangoLectura_Med").hide();
            $("#txt_id_mesPeriodoIni_MED").focus();
            $(".ocul").each(function () {
                $(this).hide();
            });
            limpiaRangos();
            saltoSiguiente("#txt_id_anioPeriodoIni_MED", "#btnGenerarREP_MED");
        } else {
            $("#divPeriodoLectura_Med").hide();
        }
    });

    $("#chkRangoPeriodos_Med").click(function () {
        if ((this.checked)) {
            $("#chkRangoPeriodo_Med:checkbox").attr("checked", false);
            $(".ocul").each(function () {
                $(this).show();
            });
            $("#divPeriodoLectura_Med").show();
            $("#divPeriodoRangoLectura_Med").show();
            $("#txt_id_mesPeriodoIni_MED").focus();
            limpiaRangos();
            saltoSiguiente("#txt_id_anioPeriodoIni_MED", "#txt_id_mesPeriodoFin_MED");
        } else {
            $("#divPeriodoLectura_Med").hide();
            $("#divPeriodoRangoLectura_Med").hide();
        }
    });

    $("#btnGenerarREP_MED").click(function () {
        generarReporteMedicion();
    });
    buscaEscogeSuministro({
        input: '#txt_numInscripcionREP_MED',
        btn: '#btnGenerarREP_MED'
    });
    buscaEscogeSuministro({
        input: '#txtNumInscripcionRep_Med',
        btn: '#btnGenerarREP_MED'
    });
    $("#chkFlagCualquierPeriodo_med").click(function () {
        if (valch("#chkFlagCualquierPeriodo_med")) {
            completaValores_MED([1, 2, 16, 18]);
            $("#div_Mes_Ano").hide();
            $("#btnGenerarREP_MED").focus();
        } else {
            completaValores_MED([1, 2, 4, 3, 16, 18]);
            $("#div_Mes_Ano").show();
            $("#txt_id_mesREP_MED").focus();
        }
        arrayParameters_MED = arrayComponentes_MED;
    });
}
function seleccionarReporteREP_Med(sel) {
    $("#msjREP_MED").text("");
    $("#btnGenerarREP_MED").button("option", "disabled", false);
//    var sel=$('input[name=bREP_MED]:checked').attr('value');
    var componentes = {};
    $(".divReporteMed").find("input[type=text]").val("");
    $(".divReporteMed").each(function () {
        $(this).hide();
    });
    switch (sel) {
        case '1':
            $("#div_Rep_Med_1").show();
            $("#div_Rep_Med_2").show();
            $("#div_Rep_Med_3").show();
            $("#div_Rep_Med_4").show();
            saltoSiguiente("#txt_numInscripcionREP_MED", "#chkCriticada_REP_MEd");
            completaValores_MED([0]);
            arrayParameters_MED = arrayComponentes_MED;
            agregaComponentesNoObligatoriosMED([0]);
            $("#txt_numInscripcionREP_MED").focus();
            break;
        case '2':
            $("#div_Rep_Med_7").show();
            $("#div_Provincia").show();
            $("#div_Distrito").show();
            $("#div_Mes_Ano").show();
            completaValores_MED([1, 2, 4, 3]);
            arrayParameters_MED = arrayComponentes_MED;
            componentes = {
                idCompProvincia: "#txtIdProvinciaRep_Med",
                descCompProvincia: "#txtDescProvinciaRep_Med",
                idCompDistrito: "#txtIdDistritoRep_Med",
                descCompDistrito: "#txtDescDistritoRep_Med"
            };
            autoSeleccionaProvinciaDistrito_MedReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_id_mesREP_MED", componentes);
            break;
        case '3':
            $("#div_HC_Rep_MED").show();
            $("#div_Rep_Med_1").show();
            saltoSiguiente("#txt_numInscripcionREP_MED", "#txt_id_mesInic_MED");
            completaValores_MED([0, 5, 6, 7, 8]);
            arrayParameters_MED = arrayComponentes_MED;
            $("#txt_numInscripcionREP_MED").focus();
            break;
        case '4':
            $("#div_Rep_Med_7").show();
            $("#div_Provincia").show();
            $("#div_Distrito").show();
            $("#div_Ciclo").show();
            $("#div_Rep_Periodo_MED").show();
            $("#div_sector_med_rep").show();
            $("#div_Rep_Periodo_MED input:checkbox").attr("checked", false);
            completaValores_MED([1, 2, 9, 17]);
            arrayParameters_MED = arrayComponentes_MED;
            agregaComponentesNoObligatoriosMED([1]);
            componentes = {
                idCompProvincia: "#txtIdProvinciaRep_Med",
                descCompProvincia: "#txtDescProvinciaRep_Med",
                idCompDistrito: "#txtIdDistritoRep_Med",
                descCompDistrito: "#txtDescDistritoRep_Med",
                idCompCiclo: "#txtIdCicloRep_Med",
                descCompCiclo: "#txtDescCicloRep_Med",
                idCompSector: "#txtIdSector2Rep_Med",
                descCompSector: "#txtDescSector2Rep_Med",
                idCompSigCiclo: "#txtIdSector2Rep_Med"
            };
            autoSeleccionaProvinciaDistrito_MedReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdCicloRep_Med", componentes);
            break;
        case '5':
            $("#div_Rep_Med_7").show();
            $("#div_Provincia").show();
            $("#div_Distrito").show();
            $("#div_Ciclo").show();
            $("#div_Rep_Periodo_MED").show();
            $("#div_Rep_Periodo_MED input:checkbox").attr("checked", false);
            completaValores_MED([1, 2, 9]);
            arrayParameters_MED = arrayComponentes_MED;
            agregaComponentesNoObligatoriosMED([1]);
            componentes = {
                idCompProvincia: "#txtIdProvinciaRep_Med",
                descCompProvincia: "#txtDescProvinciaRep_Med",
                idCompDistrito: "#txtIdDistritoRep_Med",
                descCompDistrito: "#txtDescDistritoRep_Med",
                idCompCiclo: "#txtIdCicloRep_Med",
                descCompCiclo: "#txtDescCicloRep_Med",
                idCompSigCiclo: "#chkRangoPeriodo_Med"
            };
            autoSeleccionaProvinciaDistrito_MedReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdCicloRep_Med", componentes);
            break;
        case '6':
        case '7':
            $("#div_HC_Rep_MED").show();
            completaValores_MED([5, 6, 7, 8]);
            arrayParameters_MED = arrayComponentes_MED;
            $("#txt_id_mesInic_MED").focus();
            break;
        case '8':
            $("#div_Rep_Med_7").show();
            $("#div_Provincia").show();
            $("#div_Distrito").show();
            $("#div_Ciclo").hide();
            $("#div_Sector_Ruta_Med_7").show();
            $("#div_Sector").show();
            $("#div_Ruta").show();
            completaValores_MED([1, 2, 11, 12]);
            arrayParameters_MED = arrayComponentes_MED;
            componentes = {
                idCompProvincia: "#txtIdProvinciaRep_Med",
                descCompProvincia: "#txtDescProvinciaRep_Med",
                idCompDistrito: "#txtIdDistritoRep_Med",
                descCompDistrito: "#txtDescDistritoRep_Med",
                idCompSector: "#txtIdSectorRep_Med",
                descCompSector: "#txtDescSectorRep_Med",
                idCompSigSector: "#txtIdRutaRep_Med",
                idCompRuta: "#txtIdRutaRep_Med",
                descCompRuta: "#txtDescRutaRep_Med",
                idCompSigRuta: "#btnGenerarREP_MED"
            };
            autoSeleccionaProvinciaDistrito_MedReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdSectorRep_Med", componentes);
            break;
        case '9':
            $("#div_Rep_Med_7").show();
            $("#div_Provincia").show();
            $("#div_Distrito").show();
            $("#div_Grupo_MED").show();
            completaValores_MED([1, 2, 10]);
            arrayParameters_MED = arrayComponentes_MED;
            componentes = {
                idCompProvincia: "#txtIdProvinciaRep_Med",
                descCompProvincia: "#txtDescProvinciaRep_Med",
                idCompDistrito: "#txtIdDistritoRep_Med",
                descCompDistrito: "#txtDescDistritoRep_Med"
            };
            autoSeleccionaProvinciaDistrito_MedReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdGrupo_MED", componentes);
            break;
        case '10':
        case '11':
            asignarValorAC("#txtIdSectorRep_Med", "#txtDescSectorRep_Med", "");
            asignarValorAC("#txtIdRutaRep_Med", "#txtDescRutaRep_Med", "");
            $("#div_Rep_Med_7").show();
            $("#div_Provincia").show();
            $("#div_Distrito").show();
            $("#div_Ciclo").hide();
            $("#div_Sector_Ruta_Med_7").show();
            $("#div_Sector").show();
            $("#div_Ruta").show();
            completaValores_MED([1, 2, 11, 12]);
            arrayParameters_MED = arrayComponentes_MED;
            componentes = {
                idCompProvincia: "#txtIdProvinciaRep_Med",
                descCompProvincia: "#txtDescProvinciaRep_Med",
                idCompDistrito: "#txtIdDistritoRep_Med",
                descCompDistrito: "#txtDescDistritoRep_Med",
                idCompSector: "#txtIdSectorRep_Med",
                descCompSector: "#txtDescSectorRep_Med",
                idCompSigSector: "#txtIdRutaRep_Med",
                idCompRuta: "#txtIdRutaRep_Med",
                descCompRuta: "#txtDescRutaRep_Med",
                idCompSigRuta: "#btnGenerarREP_MED"
            };
            autoSeleccionaProvinciaDistrito_MedReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdSectorRep_Med", componentes);
            break;
        case '12':
            $("#div_Rep_Med_7").show();
            $("#div_Provincia").show();
            $("#div_Distrito").show();
            $("#div_Ciclo").hide();
            $("#div_Sector_Ruta_Med_7").show();
            $("#div_Sector").show();
            $("#div_Ruta").show();
            $("#div_Mes_Ano").show();
            completaValores_MED([1, 2, 11, 12, 4, 3]);
            arrayParameters_MED = arrayComponentes_MED;
            componentes = {
                idCompProvincia: "#txtIdProvinciaRep_Med",
                descCompProvincia: "#txtDescProvinciaRep_Med",
                idCompDistrito: "#txtIdDistritoRep_Med",
                descCompDistrito: "#txtDescDistritoRep_Med",
                idCompSector: "#txtIdSectorRep_Med",
                descCompSector: "#txtDescSectorRep_Med",
                idCompSigSector: "#txtIdRutaRep_Med",
                idCompRuta: "#txtIdRutaRep_Med",
                descCompRuta: "#txtDescRutaRep_Med",
                idCompSigRuta: "#txt_id_mesREP_MED"
            };
            autoSeleccionaProvinciaDistrito_MedReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdSectorRep_Med", componentes);
            break;
        case '13':
            $("#div_Rep_Med_7").show();
            $("#div_Provincia").show();
            $("#div_Distrito").show();
            $("#div_Ciclo").show();
            $("#div_Mes_Ano").show();
            $("#div_Rep_Med_8").show();//para exportar en excel
            completaValores_MED([1, 2, 9, 4, 3, 16]);
            arrayParameters_MED = arrayComponentes_MED;
            componentes = {
                idCompProvincia: "#txtIdProvinciaRep_Med",
                descCompProvincia: "#txtDescProvinciaRep_Med",
                idCompDistrito: "#txtIdDistritoRep_Med",
                descCompDistrito: "#txtDescDistritoRep_Med",
                idCompCiclo: "#txtIdCicloRep_Med",
                descCompCiclo: "#txtDescCicloRep_Med",
                idCompSigCiclo: "#txt_id_mesREP_MED"
            };
            autoSeleccionaProvinciaDistrito_MedReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdCicloRep_Med", componentes);
            break;
        case '14':
            $("#div_Rep_Med_7").show();
            $("#div_Provincia").show();
            $("#div_Distrito").show();
            $("#div_Ciclo").show();
            $("#div_Sector_Ruta_Med_7").show();
            $("#div_Sector").show();
            $("#div_Mes_Ano").show();
            completaValores_MED([1, 2, 9, 11, 4, 3]);
            arrayParameters_MED = arrayComponentes_MED;
            saltoSiguiente("#txtIdCicloRep_Med", "#txtIdSectorRep_Med");
            componentes = {
                idCompProvincia: "#txtIdProvinciaRep_Med",
                descCompProvincia: "#txtDescProvinciaRep_Med",
                idCompDistrito: "#txtIdDistritoRep_Med",
                descCompDistrito: "#txtDescDistritoRep_Med",
                idCompCiclo: "#txtIdCicloRep_Med",
                descCompCiclo: "#txtDescCicloRep_Med",
                idCompSigCiclo: "#txtIdSectorRep_Med",
                idCompSector: "#txtIdSectorRep_Med",
                descCompSector: "#txtDescSectorRep_Med",
                idCompSigSector: "#txt_id_mesREP_MED"
            };
            autoSeleccionaProvinciaDistrito_MedReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdCicloRep_Med", componentes);
            break;
        case '15':
            $("#div_Rep_Med_7").show();
            $("#div_Provincia").show();
            $("#div_Distrito").show();
            $("#div_Ciclo").show();
            $("#div_Rep_Med_8").show();//para exportar en excel
            completaValores_MED([1, 2, 9]);
            arrayParameters_MED = arrayComponentes_MED;
            componentes = {
                idCompProvincia: "#txtIdProvinciaRep_Med",
                descCompProvincia: "#txtDescProvinciaRep_Med",
                idCompDistrito: "#txtIdDistritoRep_Med",
                descCompDistrito: "#txtDescDistritoRep_Med",
                idCompCiclo: "#txtIdCicloRep_Med",
                descCompCiclo: "#txtDescCicloRep_Med",
                idCompSigCiclo: "#btnGenerarREP_MED"
            };
            autoSeleccionaProvinciaDistrito_MedReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdCicloRep_Med", componentes);
            break;
        case '16':
            $("#div_Rep_Med_7").show();
            $("#div_Mes_Ano").show();
            $("#div_Provincia").show();
            $("#div_Distrito").show();
            $("#div_Ciclo").show();
            $("#div_Categoria").show();
            $("#div_Volumen").show();
            $("#div_Rep_Med_8").show();//para exportar en excel
            completaValores_MED([1, 2, 9, 4, 3, 13, 14, 15, 16]);
            arrayParameters_MED = arrayComponentes_MED;
            componentes = {
                idCompProvincia: "#txtIdProvinciaRep_Med",
                descCompProvincia: "#txtDescProvinciaRep_Med",
                idCompDistrito: "#txtIdDistritoRep_Med",
                descCompDistrito: "#txtDescDistritoRep_Med",
                idCompCiclo: "#txtIdCicloRep_Med",
                descCompCiclo: "#txtDescCicloRep_Med",
                idCompSigCiclo: "#txt_id_mesREP_MED"
            };
            autoSeleccionaProvinciaDistrito_MedReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdCicloRep_Med", componentes);
            saltoSiguiente("#txt_id_anioREP_MED", "#txt_id_CateREP_MED");
            saltoSiguiente("#txt_id_VolumenIniREP_MED", "#txt_id_VolumenFinREP_MED", "num");
            saltoSiguiente("#txt_id_VolumenFinREP_MED", "#btnGenerarREP_MED", "num");
            break;
        case '17':
        case '18':
        case '21':
        case '34':    
        case '37':
        case '38':
        case '39':
            $("#div_Rep_Med_7").show();
            $("#div_Mes_Ano").show();
            $("#div_Provincia").show();
            $("#div_Distrito").show();
            $("#div_Ciclo").show();
            completaValores_MED([1, 2, 9, 4, 3]);
            arrayParameters_MED = arrayComponentes_MED;
            componentes = {
                idCompProvincia: "#txtIdProvinciaRep_Med",
                descCompProvincia: "#txtDescProvinciaRep_Med",
                idCompDistrito: "#txtIdDistritoRep_Med",
                descCompDistrito: "#txtDescDistritoRep_Med",
                idCompCiclo: "#txtIdCicloRep_Med",
                descCompCiclo: "#txtDescCicloRep_Med",
                idCompSigCiclo: "#txt_id_mesREP_MED"
            };
            autoSeleccionaProvinciaDistrito_MedReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdCicloRep_Med", componentes);
            saltoSiguiente("#txt_id_anioREP_MED", "#btnGenerarREP_MED");
            if (sel == '37') {
                asignarValorAC("#txt_id_mesREP_MED","#txt_desc_mesREP_MED", '01');
                asignarValorAC("#txt_id_anioREP_MED","#txt_desc_anioREP_MED", '2021');
            }
            if(sel == '38' || sel == '39') {
                $("#div_Rep_Med_8").show();
            }
            break;
        case '19':
        case '20':
            $("#div_Rep_Med_7").show();
            $("#div_Mes_Ano").show();
            $("#div_Provincia").show();
            $("#div_Distrito").show();
            $("#div_Ciclo").show();
            $("#div_Rep_Med_8").show();//para exportar en excel
            completaValores_MED([1, 2, 9, 4, 3, 16]);
            arrayParameters_MED = arrayComponentes_MED;
            componentes = {
                idCompProvincia: "#txtIdProvinciaRep_Med",
                descCompProvincia: "#txtDescProvinciaRep_Med",
                idCompDistrito: "#txtIdDistritoRep_Med",
                descCompDistrito: "#txtDescDistritoRep_Med",
                idCompCiclo: "#txtIdCicloRep_Med",
                descCompCiclo: "#txtDescCicloRep_Med",
                idCompSigCiclo: "#txt_id_mesREP_MED"
            };
            autoSeleccionaProvinciaDistrito_MedReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdCicloRep_Med", componentes);
            saltoSiguiente("#txt_id_anioREP_MED", "#btnGenerarREP_MED");
            break;
        case '22':
        case '24':
        case '25':
            $("#div_Rep_Med_7").show();
            $("#div_Provincia").show();
            $("#div_Distrito").show();
            $("#div_Mes_Ano").show();
            $("#div_Rep_Med_8").show();//para exportar en excel
            completaValores_MED([1, 2, 4, 3, 16]);
            arrayParameters_MED = arrayComponentes_MED;
            componentes = {
                idCompProvincia: "#txtIdProvinciaRep_Med",
                descCompProvincia: "#txtDescProvinciaRep_Med",
                idCompDistrito: "#txtIdDistritoRep_Med",
                descCompDistrito: "#txtDescDistritoRep_Med",
                idCompCiclo: "#txtIdCicloRep_Med",
                descCompCiclo: "#txtDescCicloRep_Med",
                idCompSigCiclo: "#txt_id_mesREP_MED"
            };
            autoSeleccionaProvinciaDistrito_MedReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_id_mesREP_MED", componentes);
            if (sel == '24') {
                $("#divFlagCualquierPeriodo").show();
                mdch("#chkFlagCualquierPeriodo_med", false);
                completaValores_MED([1, 2, 4, 3, 16, 18]);
                arrayParameters_MED = arrayComponentes_MED;
            }
            break;
        case '23':
        case '31':
        case '41':    
            $("#div_Rep_Med_7").show();
            $("#div_Mes_Ano").show();
            $("#div_Provincia").show();
            $("#div_Distrito").show();
            $("#div_Ciclo").show();
            $("#div_Rep_Med_8").show();//para exportar en excel
            completaValores_MED([1, 2, 9, 4, 3, 16]);
            arrayParameters_MED = arrayComponentes_MED;
            agregaComponentesNoObligatoriosMED([2, 3, 4]);
            componentes = {
                idCompProvincia: "#txtIdProvinciaRep_Med",
                descCompProvincia: "#txtDescProvinciaRep_Med",
                idCompDistrito: "#txtIdDistritoRep_Med",
                descCompDistrito: "#txtDescDistritoRep_Med",
                idCompCiclo: "#txtIdCicloRep_Med",
                descCompCiclo: "#txtDescCicloRep_Med",
                idCompSigCiclo: "#txt_id_mesREP_MED",
                booTodos: true
            };
            var lista_provincias_sin_todas = ((listaProvincias[0].id == 0) ? ((listaProvincias.slice()).splice(1, listaProvincias.length)) : (listaProvincias));
            autoSeleccionaProvinciaDistrito_MedReportes(lista_provincias_sin_todas, usuarioProvincia, usuarioDistrito, "#txtIdCicloRep_Med", componentes);
            saltoSiguiente("#txt_id_anioREP_MED", "#btnGenerarREP_MED");
            mdch("#chkExcel_med", true);
            break;
        case '26':
        case '28':
            $("#div_Rep_Med_7").show();
            $("#div_Provincia").show();
            $("#div_Distrito").show();
            $("#div_Mes_Ano").show();
            $("#div_Rep_Med_8").show();//para exportar en excel
            completaValores_MED([1, 2, 3, 4, 16]);
            arrayParameters_MED = arrayComponentes_MED;
            agregaComponentesNoObligatoriosMED([2, 3, 5]);
            componentes = {
                idCompProvincia: "#txtIdProvinciaRep_Med",
                descCompProvincia: "#txtDescProvinciaRep_Med",
                idCompDistrito: "#txtIdDistritoRep_Med",
                descCompDistrito: "#txtDescDistritoRep_Med",
                idCompCiclo: "#txtIdCicloRep_Med",
                descCompCiclo: "#txtDescCicloRep_Med",
                idCompSigCiclo: "#txt_id_mesREP_MED",
                booTodos: true
            };
            autoSeleccionaProvinciaDistrito_MedReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_id_mesREP_MED", componentes);
            break;
        case '27':
            $("#div_Rep_Med_7").show();
            $("#div_Provincia").show();
            $("#div_Mes_Ano").show();
            $("#div_Rep_Med_8").show();//para exportar en excel
            completaValores_MED([1, 3, 4, 16]);
            arrayParameters_MED = arrayComponentes_MED;
            agregaComponentesNoObligatoriosMED([2, 5]);
            var listaProvinciasSinTodas = ((listaProvincias[0].id == 0) ? ((listaProvincias.slice()).splice(1, listaProvincias.length)) : (listaProvincias));
            cargaDataAutoComp(listaProvinciasSinTodas, "#txtIdProvinciaRep_Med", "#txtDescProvinciaRep_Med", "#txt_id_mesREP_MED");
            //saltoSiguiente("#txtIdProvinciaMSDD_Cat","#txt_id_mesREP_MED");
            $("#txtIdProvinciaRep_Med").focus();
            break;
        case '29':
            $("#div_Rep_Med_1").show();
            $("#div_Mes_Ano").show();
            $("#div_Rep_Med_8").show();//para exportar en excel
            saltoSiguiente("#txt_numInscripcionREP_MED", "#txt_id_mesREP_MED");
            $("#txt_numInscripcionREP_MED").focus();
            completaValores_MED([0, 3, 4, 16]);
            arrayParameters_MED = arrayComponentes_MED;
            break;
        case '30':
            $("#div_Rep_Med_Informe").show();
            $("#divTipoInformeMed_Rep").show();
            $("#divAreaMed_Rep").show();
//            $("#txtIdTipoInformeRep_Med").focus();
            $("#divSuministroRep_Med").show();
            $("#div_Mes_Ano").show();
            $("#div_Rep_Med_Word").show();
            saltoSiguiente("#txtIdTipoInformeRep_Med", "#txtIdAreaRep_Med");
            saltoSiguiente("#txtIdAreaRep_Med", "#txtNumInscripcionRep_Med");
            saltoSiguiente("#txtNumInscripcionRep_Med", "#txt_id_mesREP_MED", 'num');
            saltoSiguiente("#txt_id_mesREP_MED", "#txt_id_anioREP_MED");
            saltoSiguiente("#txt_id_anioREP_MED", "#btnGenerarREP_MED");
            completaValores_MED([4, 3, 19, 20, 21]);
            arrayParameters_MED = arrayComponentes_MED;
            /*CUANDO ESTEN LOS DEMAS INFORMES, ELIMINAR DESDE AQUI*/
            asignarValorAC("#txtIdTipoInformeRep_Med", "#txtDescTipoInformeRep_Med", '1');
            asignarValorAC("#txtIdAreaRep_Med", "#txtDescAreaRep_Med", AREA.MEDICION);
            adco("#txtIdTipoInformeRep_Med", false);
            adco("#txtIdAreaRep_Med", false);
            $("#txtNumInscripcionRep_Med").focus();
            break;
        case '32':
            $("#divSuministroRep_Med").show();
            $("#div_Mes_Ano").show();
            $("#div_Rep_Med_Word").show();
            saltoSiguiente("#txtNumInscripcionRep_Med", "#txt_id_mesREP_MED", 'num');
            saltoSiguiente("#txt_id_mesREP_MED", "#txt_id_anioREP_MED");
            saltoSiguiente("#txt_id_anioREP_MED", "#btnGenerarREP_MED");
            completaValores_MED([4, 3, 21]);
            arrayParameters_MED = arrayComponentes_MED;
            /*CUANDO ESTEN LOS DEMAS INFORMES, ELIMINAR DESDE AQUI*/
            $("#txtNumInscripcionRep_Med").focus();
            break;
        case '33':
            $("#div_Rep_Med_7").show();
            $("#div_Provincia").show();
            $("#div_Distrito").show();
            $("#div_Rep_Med_8").show();//para exportar en excel
            completaValores_MED([1, 2, 16]);
            arrayParameters_MED = arrayComponentes_MED;
            agregaComponentesNoObligatoriosMED([2, 3]);
            componentes = {
                idCompProvincia: "#txtIdProvinciaRep_Med",
                descCompProvincia: "#txtDescProvinciaRep_Med",
                idCompDistrito: "#txtIdDistritoRep_Med",
                descCompDistrito: "#txtDescDistritoRep_Med",
                idCompCiclo: "#txtIdCicloRep_Med",
                descCompCiclo: "#txtDescCicloRep_Med",
                idCompSigCiclo: "#txt_id_mesREP_MED",
                booTodos: true
            };
            autoSeleccionaProvinciaDistrito_MedReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_id_mesREP_MED", componentes);
            break;
        case '35':
            $("#div_RangoFechas").show();
            $("#div_Rep_Med_8").show();//para exportar en excel
            saltoSiguiente("#txt_fechaInicioRep_Med", "#txt_fechaFinRep_Med");
            saltoSiguiente("#txt_fechaFinRep_Med", "#btnGenerarREP_Med");
            completaValores_MED([22, 23]);
            arrayParameters_MED = arrayComponentes_MED;
            break;
        case '36':
             $("#divSuministroRep_Med").show();
            $("#div_Rep_Med_Word").show();
            saltoSiguiente("#txtNumInscripcionRep_Med", "#btnGenerarREP_MED", 'num');
            completaValores_MED([21]);
            arrayParameters_MED = arrayComponentes_MED;
            $("#txtNumInscripcionRep_Med").focus();
            break;
        case '40':
            $("#div_Rep_Med_7").show();
            $("#div_Mes_Ano").show();
            $("#div_Provincia").show();
            $("#div_Distrito").show();
            $("#div_Ciclo").show();
            $("#div_sector_med_rep").show();
            completaValores_MED([1, 2, 9, 4, 3, 17]);
            arrayParameters_MED = arrayComponentes_MED;
            componentes = {
                idCompProvincia: "#txtIdProvinciaRep_Med",
                descCompProvincia: "#txtDescProvinciaRep_Med",
                idCompDistrito: "#txtIdDistritoRep_Med",
                descCompDistrito: "#txtDescDistritoRep_Med",
                idCompCiclo: "#txtIdCicloRep_Med",
                descCompCiclo: "#txtDescCicloRep_Med",
                idCompSector: "#txtIdSector2Rep_Med",
                descCompSector: "#txtDescSector2Rep_Med",
                idCompSigCiclo: "#txtIdSector2Rep_Med",
                idCompSigSector: "#txt_id_mesREP_MED"
            };
            autoSeleccionaProvinciaDistrito_MedReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdCicloRep_Med", componentes);
            saltoSiguiente("#txt_id_anioREP_MED", "#btnGenerarREP_MED");
            $("#div_Rep_Med_8").show();
            break;
    }
}

function limpiaRangos() {
    $("#txt_id_mesPeriodoIni_MED").val("");
    $("#txt_desc_mesPeriodoIni_MED").val("");
    $("#txt_id_anioPeriodoIni_MED").val("");
    $("#txt_desc_anioPeriodoIni_MED").val("");
    $("#txt_id_mesPeriodoFin_MED").val("");
    $("#txt_desc_mesPeriodoFin_MED").val("");
    $("#txt_id_anioPeriodoFin_MED").val("");
    $("#txt_desc_anioPeriodoFin_MED").val("");
}
function completaValores_MED(arrComponentes) {
    arrayComponentes_MED = [];
    for (var i in arrComponentes) {
        switch (arrComponentes[i]) {
            case 0:
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#txt_numInscripcionREP_MED",
                        "descripcion": "NUM_INSCRIPCION",
                        "tipoDato": TIPO_DATO.LONG,
                        "key": "num_inscripcion"
                    }]);
                break;
            case 1:
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#txtIdProvinciaRep_Med",
                        "descripcion": "PROVINCIA",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_provincia"
                    }]);
                break;
            case 2:
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#txtIdDistritoRep_Med",
                        "descripcion": "DISTRITO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_distrito"
                    }]);
                break;
            case 3:
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#txt_id_anioREP_MED",
                        "descripcion": "A&Ntilde;O",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "anio"
                    }]);
                break;
            case 4:
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#txt_id_mesREP_MED",
                        "descripcion": "MES",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "mes"
                    }]);
                break;
            case 5:
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#txt_id_mesInic_MED",
                        "descripcion": "MES_INICIAL",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "mes1"
                    }]);
                break;
            case 6:
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#txt_id_anioInic_MED",
                        "descripcion": "A&Ntilde;O_INICIAL",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "anio1"
                    }]);
                break;
            case 7:
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#txt_id_mesFin_MED",
                        "descripcion": "MES_FINAL",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "mes2"
                    }]);
                break;
            case 8:
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#txt_id_anioFin_MED",
                        "descripcion": "A&Ntilde;O_FINAL",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "anio2"
                    }]);
                break;
            case 9:
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#txtIdCicloRep_Med",
                        "descripcion": "CICLO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_ciclo"
                    }]);
                break;
            case 10:
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#txtIdGrupo_MED",
                        "descripcion": "GRUPO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "num_grupo"
                    }]);
                break;
            case 11:
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#txtIdSectorRep_Med",
                        "descripcion": "SECTOR",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "numSector"
                    }]);
                break;
            case 12:
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#txtIdRutaRep_Med",
                        "descripcion": "RUTA",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "numRuta"
                    }]);
                break;
            case 13:
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#txt_id_CateREP_MED",
                        "descripcion": "CATEGOR\xEDA",
                        "tipoDato": TIPO_DATO.LONG,
                        "key": "id_categoria"
                    }]);
                break;
            case 14:
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#txt_id_VolumenIniREP_MED",
                        "descripcion": "VOLUMEN_INICIO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "volumen_inicio"
                    }]);
                break;
            case 15:
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#txt_id_VolumenFinREP_MED",
                        "descripcion": "VOLUMEN_FIN",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "volumen_fin"
                    }]);
                break;
            case 16://para exporta a excel
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#chkExcel_med",
                        "descripcion": "EXPORTAR_A_EXCEL",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "exportar"
                    }]);
                break;
            case 17:
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#txtIdSector2Rep_Med",
                        "descripcion": "SECTOR",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_sector"
                    }]);
                break;
            case 18:
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#chkFlagCualquierPeriodo_med",
                        "tipoDato": TIPO_DATO.BOOLEAN,
                        "key": "flag_cualquier_periodo",
                        "tipoComp": "checkbox"
                    }]);
                break;
            case 19:
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#txtIdTipoInformeRep_Med",
                        "tipoDato": TIPO_DATO.STRING,
                        "descripcion": "TIPO_INFORME",
                        "key": "id_tipo_informe"
                    }]);
                break;
            case 20:
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#txtIdAreaRep_Med",
                        "tipoDato": TIPO_DATO.STRING,
                        "descripcion": "\xC1REA",
                        "key": "id_area"
                    }]);
                break;
            case 21:
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#txtNumInscripcionRep_Med",
                        "tipoDato": TIPO_DATO.LONG,
                        "descripcion": "SUMINISTRO",
                        "key": "num_inscripcion"
                    }]);
                break;
            case 22:
                $("label[for=txt_fechaInicioRep_Med]").html("(*)DESDE");
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#txt_fechaInicioRep_Med",
                        "descripcion": "FECHA_INICIO",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha_inicio"
                    }]);
                break;
            case 23:
                $("label[for=txt_fechaFinRep_Med]").html("(*)HASTA");
                arrayComponentes_MED = arrayComponentes_MED.concat([{
                        "id": "#txt_fechaFinRep_Med",
                        "descripcion": "FECHA_FIN",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha_fin"
                    }]);
                break;    
        }
    }
}
function limpia_espacios(id) {
    return $.trim(id);
}

function habilitarREP_MED() {
    $("#msjREP_MED").text("");
    $("#btnGenerarREP_MED").button("option", "disabled", false);
}
function generarReporteMedicion() {
    $("#msjREP_MED").text("");

    var mensaje = evaluarCamposVacios(arrayComponentes_MED, null, true);
    if ($.trim(mensaje).length !== 0 || ($('input[name=bREP_MED]:checked').attr('value') === '11' && $("#txtIdRutaRep_Med").val() === 0))
    {
        if ($.trim(mensaje).length !== 0)
            $("#msjREP_MED").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        else
            $("#msjREP_MED").html("<span class='lbFracaso'>NO DISPONIBLE PARA: TODAS LAS RUTAS DE LECTURA. SELECCIONE UNA RUTA ESPECIFICA. " + mensaje + "</span>");
    } else
    {
        $("#chkCriticada_REP_MEd").is(":checked") ? $("#chkValor").val(1) : $("#chkValor").val(0);
        $("#rdbValor").val($('input:radio[name=rbREP_MEd]:checked').val());
        $("#btnGenerarREP_MED").button("option", "disabled", true);
        $("#txtIdProvinciaRep_Med_H").val($("#txtIdProvinciaRep_Med").val());
        $("#txtIdDistritoRep_Med_H").val($("#txtIdDistritoRep_Med").val());
//        var enio=$("#formREP_MED").serialize();
        //(($('input[name=bREP_MED]:checked').attr('value') === "13") ||($('input[name=bREP_MED]:checked').attr('value') === "16") || ($('input[name=bREP_MED]:checked').attr('value') === "19") || ($('input[name=bREP_MED]:checked').attr('value') === "20"))
        var formatoExceloPDF = false;
        var formatoWordoPDF = false;
        var num_reporteSeleccionado = $('input[name=bREP_MED]:checked').attr('value');
        switch (num_reporteSeleccionado) {
            case '13':
            case '15':
            case '16':
            case '19':
            case '20':
            case '22':
            case '23':
            case '24':
            case '25':
            case '26':
            case '27':
            case '28':
            case '29':
            case '31':
            case '33':
            case '35':
            case '38':
            case '39':
            case '40':
            case '41':  
                formatoExceloPDF = true;
                break;
            case '30':
            case '32':
            case '36':
                formatoWordoPDF = true;
                break;
        }
        var dataReport = {
            filename: "reporte",
            format: ((formatoWordoPDF ? (valch("#chkWord_med") ? "docx" : "pdf") : formatoExceloPDF ? ($("#chkExcel_med").is(":checked") ? "xls" : "pdf") : "pdf")),
            nro_reporte: $('input[name=bREP_MED]:checked').attr('value'),
            parametros: serializeParametrosRequest(arrayParameters_MED)
        };
        $.download('GenerarReporteMedicion.htm', $.param(dataReport), "btnGenerarREP_MED", "msjREP_MED", "GENERANDO REPORTE",
                "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
        $("#btnGenerarREP_MED").button("option", "disabled", true);
//        $.download('GenerarReporteMedicion.htm','filename=reporte&format=pdf&' + enio,"btnGenerarREP_MED","msjREP_MED", "GENERANDO REPORTE",
//            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
//        $("#btnGenerarREP_MED").button("option", "disabled", true);
    }
}
function after_ready_med_reportes(listaAnio, listaMes, fechaActual, listaCategorias, listaTipoInforme, listaAreasInformeAtipico, mydataReportesMedicion) {
    cargaDataAutoComp(listaMes, "#txt_id_mesREP_MED", "#txt_desc_mesREP_MED", "#txt_id_anioREP_MED", null, null, "20002");
    cargaDataAutoComp(listaAnio, "#txt_id_anioREP_MED", "#txt_desc_anioREP_MED", "#btnGenerarREP_MED", null, null, "20001");
    cargaDataAutoComp(listaMes, "#txt_id_mesInic_MED", "#txt_desc_mesInic_MED", "#txt_id_anioInic_MED", null, null, "20002");
    cargaDataAutoComp(listaAnio, "#txt_id_anioInic_MED", "#txt_desc_anioInic_MED", "#txt_id_mesFin_MED", null, null, "20001");
    cargaDataAutoComp(listaMes, "#txt_id_mesFin_MED", "#txt_desc_mesFin_MED", "#txt_id_anioFin_MED", null, null, "20002");
    cargaDataAutoComp(listaAnio, "#txt_id_anioFin_MED", "#txt_desc_anioFin_MED", "#btnGenerarREP_MED", function (id) {

        var a1 = (eval($("#txt_id_mesInic_MED").val()) + eval($("#txt_id_anioInic_MED").val()) * 12);
        var a2 = (eval($("#txt_id_mesFin_MED").val()) + eval(id) * 12);
        if (a1 > a2) {
            $("#msjREP_MED").html("<span class='lbFracaso'>RANGOS INCORRECTOS,LA PERIODO INICIAL DEBE SER MENOR</span>");
        } else {
            $("#msjREP_MED").html("<span class='lbFracaso'></span>");
        }

    });
    cargaDataAutoComp(listaMes, "#txt_id_mesPeriodoIni_MED", "#txt_desc_mesPeriodoIni_MED", "#txt_id_anioPeriodoIni_MED", null, null, "20002");
    cargaDataAutoComp(listaAnio, "#txt_id_anioPeriodoIni_MED", "#txt_desc_anioPeriodoIni_MED", "#txt_id_mesPeriodoFin_MED", null, null, "20001");
    cargaDataAutoComp(listaMes, "#txt_id_mesPeriodoFin_MED", "#txt_desc_mesPeriodoFin_MED", "#txt_id_anioPeriodoFin_MED", null, null, "20002");
    cargaDataAutoComp(listaAnio, "#txt_id_anioPeriodoFin_MED", "#txt_desc_anioPeriodoFin_MED", "#btnGenerarREP_MED", function (id) {
        var a1 = (eval($("#txt_id_mesPeriodoIni_MED").val()) + eval($("#txt_id_anioPeriodoIni_MED").val()) * 12);
        var a2 = (eval($("#txt_id_mesPeriodoFin_MED").val()) + eval(id) * 12);
        if (a1 > a2) {
            $("#msjREP_MED").html("<span class='lbFracaso'>RANGOS INCORRECTOS,LA PERIODO INICIAL DEBE SER MENOR</span>");
            $("#btnGenerarREP_MED").button("option", "disabled", true);

        } else {
            $("#msjREP_MED").html("<span class='lbFracaso'></span>");
            $("#btnGenerarREP_MED").button("option", "disabled", false);
        }

    });
    cargaDataAutoComp(listaTipoInforme, "#txtIdTipoInformeRep_Med", "#txtDescTipoInformeRep_Med", "#txtIdAreaRep_Med", function (id) {
        if (id === '1') {//Oficio
            setTimeout(function () {
                asignarValorAC("#txtIdAreaRep_Med", "#txtDescAreaRep_Med", AREA.MEDICION);
                adco("#txtIdAreaRep_Med", false);
                $("#txtNumInscripcionRep_Med").focus();
            }, 500);
        } else if (id === '2') {//reclamo
            setTimeout(function () {
                adco("#txtIdAreaRep_Med", true);
                $("#txtIdAreaRep_Med").focus();
            }, 500);
        }
    });
    cargaDataAutoComp(listaAreasInformeAtipico, "#txtIdAreaRep_Med", "#txtDescAreaRep_Med", "#txtIdAreaRep_Med");
    
    cargaDataAutoComp(agregaItemTodasCategorias(listaCategorias), "#txt_id_CateREP_MED", "#txt_desc_CateREP_MED", "#txt_id_VolumenIniREP_MED");
    jQuery("#list48REP_MED").jqGrid({
        data: mydataReportesMedicion,
        datatype: "local",
        height: 'auto',
        width: 'auto',
        rowNum: 40,
        rowList: [40],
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
                width: 480,
                align: 'left',
                classes: 'textUpper'
            },
            {
                name: 'name',
                index: 'name',
                width: 120,
                align: 'center',
                editable: true
            }
        ],
        pager: "#plist48REP_MED",
        viewrecords: true,
        sortname: 'id',
        groupingView: {
            groupField: ['name']
        },
        onSelectRow: function (rowid, status, e) {
//            var idInput = $.trim($("#listDuplicados_Mac").getCell(rowid,'duplicado')).split('"')[1];
            var idRadio = $("#list48REP_MED input[value='" + rowid + "']").attr("id");
            if (status) {
                mdch("#" + idRadio, true);
                seleccionarReporteREP_Med(rowid);
            }
        }
    });
    $.addBtnImprimir("#list48REP_MED");
    $("#btnGenerarREP_MED").button();
    $("#btnGenerarREP_MED").button("option", "disabled", true);

    estilizaBoton("#btnGenerarREP_MED", BTN.GENERAR);
    $(".divReporteMed").each(function () {
        $(this).hide();
    });
    //agregando fecha
    
    //asignando eventos fechas
     $("#txt_fechaInicioRep_Med").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function () {
            $("#txt_fechaFinRep_Med").datepicker("option", "minDate", $("#txt_fechaInicioRep_Med").val());
            if ($("#txt_fechaInicioRep_Med").val() == fechaActual) {
                $("#txt_fechaFinRep_Med").val(fechaActual);
            }
            setTimeout(function () {
                $("#txt_fechaFinRep_Med").focus();
            }, 100);
        }
    });
    $("#txt_fechaInicioRep_Med").mask("99/99/9999");
    $("#txt_fechaFinRep_Med").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txt_fechaFinRep_Med").mask("99/99/9999");
    $("#txt_fechaFinRep_Med").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txtFechaDespachoRep_Mac").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });

    
    registrarFechasDependientes("txt_fechaInicioMED_MED", "txt_fechaFinMED_MED", null, null, fechaActual, true);
    saltoSiguiente("#chkCriticada_REP_MEd", "#rbTodas_REP_MEd");
    saltoSiguiente("#rbTodas_REP_MEd", "#rbRango_REP_MEd");
    saltoSiguiente("#rbRango_REP_MEd", "#btnGenerarREP_MED");
    saltoSiguiente("#chkRangoPeriodo_Med", "#chkRangoPeriodos_Med");
    saltoSiguiente("#chkRangoPeriodos_Med", "#btnGenerarREP_MED");
}
function autoSeleccionaProvinciaDistrito_MedReportes(listaProvincias, usuarioProvincia, usuarioDistrito, idCompSiguiente, componentes) {

    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: componentes.idCompProvincia, //"#txtIdProvinciaRep_Med",
        descCompProvincia: componentes.descCompProvincia, //"#txtDescProvinciaRep_Med",
        idCompDistrito: componentes.idCompDistrito, //"#txtIdDistritoRep_Med",        
        descCompDistrito: componentes.descCompDistrito, //"#txtDescDistritoRep_Med",
        idCompSiguiente: idCompSiguiente,
        funcionDistrito: funcionAutoCompDistrito_MedReportes,
        booTodos: (componentes.booTodos == true ? componentes.booTodos : false),
        componentes: componentes
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
var todosSectores = true;
function funcionAutoCompDistrito_MedReportes(idProvincia, componentes) {
    return function (idDistrito) {
        if (componentes.idCompSector !== undefined && componentes.idCompSector !== null)
            obtenerSectorComercial(idProvincia, idDistrito, componentes.idCompSector, componentes.descCompSector, componentes.idCompSigSector,
                    function (idSectorComercial) {
                        var sel = $('input[name=bREP_MED]:checked').attr('value');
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

function agregaComponentesNoObligatoriosMED(arrComponentes) {
    for (var i in arrComponentes) {
        switch (arrComponentes[i]) {
            case 0:
                arrayParameters_MED = arrayParameters_MED.concat([{
                        "id": "#chkCriticada_REP_MEd",
                        "tipoDato": TIPO_DATO.BOOLEAN,
                        "key": "criticada",
                        "tipoComp": "checkbox"
                    }, {
                        "id": "#rbRango_REP_MEd",
                        "tipoDato": TIPO_DATO.BOOLEAN,
                        "key": "ver_rangos",
                        "tipoComp": "checkbox"
                    }]);
                break;
            case 1:
                arrayParameters_MED = arrayParameters_MED.concat([{
                        "id": "#txt_id_mesPeriodoIni_MED",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "mesini"
                    }, {
                        "id": "#txt_id_anioPeriodoIni_MED",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "anioini"
                    }, {
                        "id": "#txt_id_mesPeriodoFin_MED",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "mesfin"
                    }, {
                        "id": "#txt_id_anioPeriodoFin_MED",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "aniofin"
                    }]);
                break;
            case 2://DESCRIPCION PROVINCIA
                arrayParameters_MED = arrayParameters_MED.concat([{
                        "id": "#txtDescProvinciaRep_Med",
                        "descripcion": "DESCRIPCION_PROVINCIA",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_provincia"
                    }]);
                break;
            case 3://DESCRIPCION DISTRITO
                arrayParameters_MED = arrayParameters_MED.concat([{
                        "id": "#txtDescDistritoRep_Med",
                        "descripcion": "DESCRIPCION_DISTRITO",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_distrito"
                    }]);
                break;
            case 4://DESCRIPCION CICLO
                arrayParameters_MED = arrayParameters_MED.concat([{
                        "id": "#txtDescCicloRep_Med",
                        "descripcion": "DESCRIPCION_CICLO",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_ciclo"
                    }]);
                break;
            case 5: //DESCRIPCION MES
                arrayParameters_MED = arrayParameters_MED.concat([{
                        "id": "#txt_desc_mesREP_MED",
                        "descripcion": "DESCRIPCION_MES",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_mes"
                    }]);
                break;
        }
    }
}