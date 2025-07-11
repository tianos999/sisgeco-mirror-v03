var arrayComponentes_FAC;
function inicializar_fac_reportes(){
    $("input[name=bREP_FAC]").click(function () {
        $("#list48REP_FAC").setSelection($(this).val());
    });
    $("#btnGenerarREP_FAC").click(function() {
        generarReporteFacturacion();
    });
    buscaEscogeSuministro({
        input:'#txt_numInscripcionREP_FAC',
        btn:null,
        next: "#txt_id_mesInic_FAC"
    });
    $("#txt_fechaInicioRep_Fac").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {
            $("#txt_fechaFinRep_Fac").datepicker("option", "minDate", $("#txt_fechaInicioRep_Fac").val());
            setTimeout(function () {
                $("#txt_fechaFinRep_Fac").focus();
            }, 100);
        }
    });
    $("#txt_fechaFinRep_Fac").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy'
    });
}
function seleccionarReporteREP_Fac(sel){
    $("#msjREP_FAC").text("");
    $("#btnGenerarREP_FAC").button("option","disabled", false);
//    var sel=$('input[name=bREP_FAC]:checked').attr('value');
    $(".divReporteFac").each(function(){
        $(this).hide();
    });
    $(".divReporteFac").find("input[type=text]").val("");
    var componentes = {};
    switch(sel){
        case '1':
            $("#div_HC_REP_FAC").show();
            $("#div_REP_FAC_1").show();
            saltoSiguiente("#txt_numInscripcionREP_FAC", "#txt_id_mesInic_FAC");
            completaValores_FAC([0,5,6,7,8]);
            $("#txt_numInscripcionREP_FAC").focus();
            break;
        case '2':
        case '3':
            asignarValorAC("#txtIdSectorREP_FAC", "#txtDescSectorREP_FAC", "");
            asignarValorAC("#txtIdRutaREP_FAC", "#txtDescRutaREP_FAC", "");
            $("#div_REP_FAC_7").show();
            $("#div_Provincia_FAC").show();
            $("#div_Distrito_FAC").show();
            $("#div_Ciclo_FAC").hide();
            $("#div_Sector_Ruta_FAC_7").show();
            $("#div_Sector_FAC").show();
            $("#div_Ruta_FAC").show();
            completaValores_FAC([1,2,11,12]);
            componentes = {
                idCompProvincia : "#txtIdProvinciaREP_FAC",
                descCompProvincia : "#txtDescProvinciaREP_FAC",
                idCompDistrito : "#txtIdDistritoREP_FAC",
                descCompDistrito : "#txtDescDistritoREP_FAC",
                idCompSector: "#txtIdSectorREP_FAC",
                descCompSector: "#txtDescSectorREP_FAC",
                idCompSigSector: "#txtIdRutaREP_FAC",
                idCompRuta: "#txtIdRutaREP_FAC",
                descCompRuta: "#txtDescRutaREP_FAC",
                idCompSigRuta: "#btnGenerarREP_FAC"
            };
            autoSeleccionaProvinciaDistrito_FACReportes(listaProvincias,usuarioProvincia,usuarioDistrito, "#txtIdSectorREP_FAC", componentes, false);
            break;
        case '4':
            asignarValorAC("#txtIdCicloREP_FAC", "#txtDescCicloREP_FAC", "");
            asignarValorAC("#txt_id_mesREP_FAC", "#txt_desc_mesREP_FAC", "");
            asignarValorAC("#txt_id_anioREP_FAC", "#txt_desc_anioREP_FAC", "");
            $("#div_REP_FAC_7").show();
            $("#div_Provincia_FAC").show();
            $("#div_Distrito_FAC").show();
            $("#div_Ciclo_FAC").show();
            $("#div_Mes_Ano_FAC").show();
            completaValores_FAC([1,2,9,4,3]);
            componentes = {
                idCompProvincia : "#txtIdProvinciaREP_FAC",
                descCompProvincia : "#txtDescProvinciaREP_FAC",
                idCompDistrito : "#txtIdDistritoREP_FAC",
                descCompDistrito : "#txtDescDistritoREP_FAC",
                idCompCiclo: "#txtIdCicloREP_FAC",
                descCompCiclo: "#txtDescCicloREP_FAC",
                idCompSigCiclo: "#txt_id_mesREP_FAC"
            };
            autoSeleccionaProvinciaDistrito_FACReportes(listaProvincias,usuarioProvincia,usuarioDistrito, "#txtIdCicloREP_FAC", componentes, false);
            break;
        case '5':
            asignarValorAC("#txtIdCicloREP_FAC", "#txtDescCicloREP_FAC", "");
            asignarValorAC("#txt_id_mesREP_FAC", "#txt_desc_mesREP_FAC", "");
            asignarValorAC("#txt_id_anioREP_FAC", "#txt_desc_anioREP_FAC", "");
            asignarValorAC("#txtIdSectorREP_FAC", "#txtDescSectorREP_FAC", "");
            asignarValorAC("#txtIdRutaREP_FAC", "#txtDescRutaREP_FAC", "");
            $("#div_REP_FAC_7").show();
            $("#div_Provincia_FAC").show();
            $("#div_Distrito_FAC").show();
            $("#div_Ciclo_FAC").show();
            $("#div_Sector_Ruta_FAC_7").show();
            $("#div_Sector_FAC").show();
            $("#div_Ruta_FAC").show();
            $("#div_Mes_Ano_FAC").show();
            completaValores_FAC([1,2,9,11,12,4,3]);
            componentes = {
                idCompProvincia : "#txtIdProvinciaREP_FAC",
                descCompProvincia : "#txtDescProvinciaREP_FAC",
                idCompDistrito : "#txtIdDistritoREP_FAC",
                descCompDistrito : "#txtDescDistritoREP_FAC",
                idCompCiclo: "#txtIdCicloREP_FAC",
                descCompCiclo: "#txtDescCicloREP_FAC",
                idCompSigCiclo: "#txtIdSectorREP_FAC",
                idCompSector: "#txtIdSectorREP_FAC",
                descCompSector: "#txtDescSectorREP_FAC",
                idCompSigSector: "#txtIdRutaREP_FAC",
                idCompRuta: "#txtIdRutaREP_FAC",
                descCompRuta: "#txtDescRutaREP_FAC",
                idCompSigRuta: "#txt_id_mesREP_FAC"
            };
            autoSeleccionaProvinciaDistrito_FACReportes(listaProvincias,usuarioProvincia,usuarioDistrito, "#txtIdCicloREP_FAC", componentes, false);
            break;
        case '6':
            asignarValorAC("#txtIdCicloREP_FAC", "#txtDescCicloREP_FAC", "");
            asignarValorAC("#txt_id_mesREP_FAC", "#txt_desc_mesREP_FAC", "");
            asignarValorAC("#txt_id_anioREP_FAC", "#txt_desc_anioREP_FAC", "");
            asignarValorAC("#txtIdSectorREP_FAC", "#txtDescSectorREP_FAC", "");
            asignarValorAC("#txtIdRutaREP_FAC", "#txtDescRutaREP_FAC", "");
            $("#div_REP_FAC_7").show();
            $("#div_Provincia_FAC").show();
            $("#div_Distrito_FAC").show();
            $("#div_Ciclo_FAC").show();
            $("#div_Sector_Ruta_FAC_7").show();
            $("#div_Sector_FAC").show();
            $("#div_Mes_Ano_FAC").show();
            $("#div_REP_FAC_4").show();
            $("#div_REP_FAC_3").show();
            completaValores_FAC([1,2,9,11,4,3]);
            componentes = {
                idCompProvincia : "#txtIdProvinciaREP_FAC",
                descCompProvincia : "#txtDescProvinciaREP_FAC",
                idCompDistrito : "#txtIdDistritoREP_FAC",
                descCompDistrito : "#txtDescDistritoREP_FAC",
                idCompCiclo: "#txtIdCicloREP_FAC",
                descCompCiclo: "#txtDescCicloREP_FAC",
                idCompSigCiclo: "#txtIdSectorREP_FAC",
                idCompSector: "#txtIdSectorREP_FAC",
                descCompSector: "#txtDescSectorREP_FAC",
                idCompSigSector: "#txt_id_mesREP_FAC"
            };
            autoSeleccionaProvinciaDistrito_FACReportes(listaProvincias,usuarioProvincia,usuarioDistrito, "#txtIdCicloREP_FAC", componentes, false);
            break;
       case '7':
       case '9':
            asignarValorAC("#txtIdCicloREP_FAC", "#txtDescCicloREP_FAC", "");
            asignarValorAC("#txt_id_mesREP_FAC", "#txt_desc_mesREP_FAC", "");
            asignarValorAC("#txt_id_anioREP_FAC", "#txt_desc_anioREP_FAC", "");
            $("#div_REP_FAC_7").show();
            $("#div_Provincia_FAC").show();
            $("#div_Distrito_FAC").show();
            $("#div_Ciclo_FAC").show();
            $("#div_Sector_FAC").show();
            $("#div_Mes_Ano_FAC").show();
            completaValores_FAC([1,2,9,4,3]);
            componentes = {
                idCompProvincia : "#txtIdProvinciaREP_FAC",
                descCompProvincia : "#txtDescProvinciaREP_FAC",
                idCompDistrito : "#txtIdDistritoREP_FAC",
                descCompDistrito : "#txtDescDistritoREP_FAC",
                idCompCiclo: "#txtIdCicloREP_FAC",
                descCompCiclo: "#txtDescCicloREP_FAC",
                idCompSigCiclo: "#txt_id_mesREP_FAC"
            };
            autoSeleccionaProvinciaDistrito_FACReportes(listaProvincias,usuarioProvincia,usuarioDistrito, "#txtIdCicloREP_FAC", componentes, false);
            break;
       case '12':
       case '16':
       case '17':
            asignarValorAC("#txtIdCicloREP_FAC", "#txtDescCicloREP_FAC", "");
            asignarValorAC("#txt_id_mesREP_FAC", "#txt_desc_mesREP_FAC", "");
            asignarValorAC("#txt_id_anioREP_FAC", "#txt_desc_anioREP_FAC", "");
            $("#div_REP_FAC_7").show();
            $("#div_Provincia_FAC").show();
            $("#div_Distrito_FAC").show();
            $("#div_Ciclo_FAC").show();
            $("#div_Mes_Ano_FAC").show();
            $("#div_Rep_ExportarExcel_REP_FAC").show();
            completaValores_FAC([1,2,9,4,3]);
            componentes = {
                idCompProvincia : "#txtIdProvinciaREP_FAC",
                descCompProvincia : "#txtDescProvinciaREP_FAC",
                idCompDistrito : "#txtIdDistritoREP_FAC",
                descCompDistrito : "#txtDescDistritoREP_FAC",
                idCompCiclo: "#txtIdCicloREP_FAC",
                descCompCiclo: "#txtDescCicloREP_FAC",
                idCompSigCiclo: "#txt_id_mesREP_FAC"
            };
            autoSeleccionaProvinciaDistrito_FACReportes(listaProvincias,usuarioProvincia,usuarioDistrito, "#txtIdCicloREP_FAC", componentes, false);
            break;
       case '8':
            asignarValorAC("#txtIdCicloREP_FAC", "#txtDescCicloREP_FAC", "");
            asignarValorAC("#txt_id_mesREP_FAC", "#txt_desc_mesREP_FAC", "");
            asignarValorAC("#txt_id_anioREP_FAC", "#txt_desc_anioREP_FAC", "");
            $("#div_REP_FAC_7").show();
            $("#div_Provincia_FAC").show();
            $("#div_Distrito_FAC").show();
            $("#div_Ciclo_FAC").show();
            $("#div_Sector_FAC").show();
            $("#div_Mes_Ano_FAC").show();
            $("#div_OtrosFiltrosREP_FAC").show();
            completaValores_FAC([1,2,9,4,3,13]);
            componentes = {
                idCompProvincia : "#txtIdProvinciaREP_FAC",
                descCompProvincia : "#txtDescProvinciaREP_FAC",
                idCompDistrito : "#txtIdDistritoREP_FAC",
                descCompDistrito : "#txtDescDistritoREP_FAC",
                idCompCiclo: "#txtIdCicloREP_FAC",
                descCompCiclo: "#txtDescCicloREP_FAC",
                idCompSigCiclo: "#txt_id_mesREP_FAC"
            };
            autoSeleccionaProvinciaDistrito_FACReportes(listaProvincias,usuarioProvincia,usuarioDistrito, "#txtIdCicloREP_FAC", componentes, false);
            saltoSiguiente("#txt_id_anioREP_FAC","#txtIdOrigenConsumoREP_FAC");
            break;
        case '10':
        case '13':
            $("#div_REP_FAC_7").show();
            $("#div_Provincia_FAC").show();
            $("#div_Distrito_FAC").show();
            $("#div_REP_FAC_fecha_inicial").show();
            $("#div_REP_FAC_fecha_final").show();
            $("#div_Rep_ExportarExcel_REP_FAC").show();
            completaValores_FAC([1, 2, 15, 16]);
            componentes = {
                idCompProvincia: "#txtIdProvinciaREP_FAC",
                descCompProvincia: "#txtDescProvinciaREP_FAC",
                idCompDistrito: "#txtIdDistritoREP_FAC",
                descCompDistrito: "#txtDescDistritoREP_FAC"
            };
            autoSeleccionaProvinciaDistrito_FACReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_fechaInicioRep_Fac", componentes, true);
            saltoSiguiente("#txtIdProvinciaREP_FAC", "#txtIdDistritoREP_FAC");
            saltoSiguiente("#txtIdDistritoREP_FAC", "#txt_fechaInicioRep_Fac");
            saltoSiguiente("#txt_fechaInicioRep_Fac", "#txt_fechaFinRep_Fac");
            saltoSiguiente("#txt_fechaFinRep_Fac", "#btnGenerarREP_FAC");
            break;
        case '11':
        case '14':
            $("#div_REP_FAC_7").show();
            $("#div_Provincia_FAC").show();
            $("#div_Distrito_FAC").show();
            $("#div_Mes_Ano_FAC").show();
            componentes = {
                idCompProvincia: "#txtIdProvinciaREP_FAC",
                descCompProvincia: "#txtDescProvinciaREP_FAC",
                idCompDistrito: "#txtIdDistritoREP_FAC",
                descCompDistrito: "#txtDescDistritoREP_FAC"
            };
            autoSeleccionaProvinciaDistrito_FACReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_id_mesREP_FAC", componentes, true);
            saltoSiguiente("#txtIdDistritoREP_FAC", "#txt_id_mesREP_FAC");
            saltoSiguiente("#txt_id_anioREP_FAC", "#btnGenerarREP_FAC");
            $("#txtIdProvinciaREP_FAC").focus();
            completaValores_FAC([1, 2, 3, 4]);
            $("#div_Rep_ExportarExcel_REP_FAC").show();
            break;
        case '15':
            $("#div_REP_FAC_1").show();
            $("#div_Mes_Ano_FAC").show();
            asignarValorAC("#txt_id_mesREP_FAC", "#txt_desc_mesREP_FAC", "");
            asignarValorAC("#txt_id_anioREP_FAC", "#txt_desc_anioREP_FAC", "");
            saltoSiguiente("#txt_numInscripcionREP_FAC", "#txt_id_mesREP_FAC");
            completaValores_FAC([0,3,4]);
            $("#txt_numInscripcionREP_FAC").focus();
            break;
        case '18':
            asignarValorAC("#txtIdCicloREP_FAC", "#txtDescCicloREP_FAC", "");
            asignarValorAC("#txt_id_mesREP_FAC", "#txt_desc_mesREP_FAC", "");
            asignarValorAC("#txt_id_anioREP_FAC", "#txt_desc_anioREP_FAC", "");
            $("#div_REP_FAC_7").show();
            $("#div_Provincia_FAC").show();
            $("#div_Distrito_FAC").show();
            $("#div_Ciclo_FAC").show();
            $("#div_Rep_ExportarExcel_REP_FAC").show();
            completaValores_FAC([1,2,9]);
            componentes = {
                idCompProvincia : "#txtIdProvinciaREP_FAC",
                descCompProvincia : "#txtDescProvinciaREP_FAC",
                idCompDistrito : "#txtIdDistritoREP_FAC",
                descCompDistrito : "#txtDescDistritoREP_FAC",
                idCompCiclo: "#txtIdCicloREP_FAC",
                descCompCiclo: "#txtDescCicloREP_FAC",
                idCompSigCiclo: "#txt_id_mesREP_FAC"
            };
            autoSeleccionaProvinciaDistrito_FACReportes(listaProvincias,usuarioProvincia,usuarioDistrito, "#txtIdCicloREP_FAC", componentes, false);
            break;
    }
}
function habilitarREP_FAC(){
    $("#msjREP_FAC").text("");
    $("#btnGenerarREP_FAC").button("option", "disabled", false);
}
function completaValores_FAC(arrComponentes){
    arrayComponentes_FAC= [];
    for(var i in arrComponentes){
        switch(arrComponentes[i]){
            case 0:
                arrayComponentes_FAC= arrayComponentes_FAC.concat([{
                    "id":"#txt_numInscripcionREP_FAC" , 
                    "descripcion":"SUMINISTRO"
                }]);
                break;
            case 1:
                arrayComponentes_FAC= arrayComponentes_FAC.concat([{
                    "id":"#txtIdProvinciaREP_FAC" , 
                    "descripcion":"PROVINCIA"
                }]);
                break;
            case 2:
                arrayComponentes_FAC= arrayComponentes_FAC.concat([{
                    "id":"#txtIdDistritoREP_FAC" ,
                    "descripcion":"DISTRITO"
                }]);
                break;
            case 3:
                arrayComponentes_FAC= arrayComponentes_FAC.concat([{
                    "id":"#txt_id_anioREP_FAC" , 
                    "descripcion":"A&Ntilde;O"
                }]);
                break;
            case 4:
                arrayComponentes_FAC= arrayComponentes_FAC.concat([{
                    "id":"#txt_id_mesREP_FAC" , 
                    "descripcion":"MES"
                }]);
                break;
            case 5:
                arrayComponentes_FAC= arrayComponentes_FAC.concat([{
                    "id":"#txt_id_mesInic_FAC" , 
                    "descripcion":"MES_INICIAL"
                }]);
                break;
            case 6:
                arrayComponentes_FAC= arrayComponentes_FAC.concat([{
                    "id":"#txt_id_anioInic_FAC" , 
                    "descripcion":"A&Ntilde;O_INICIAL"
                }]);
                break;
            case 7:
                arrayComponentes_FAC= arrayComponentes_FAC.concat([{
                    "id":"#txt_id_mesFin_FAC" , 
                    "descripcion":"MES_FINAL"
                }]);
                break;
            case 8:
                arrayComponentes_FAC= arrayComponentes_FAC.concat([{
                    "id":"#txt_id_anioFin_FAC" , 
                    "descripcion":"A&Ntilde;O_FINAL"
                }]);
                break;
            case 9:
                arrayComponentes_FAC= arrayComponentes_FAC.concat([{
                    "id":"#txtIdCicloREP_FAC" , 
                    "descripcion":"CICLO"
                }]);
                break;
            case 10:
                arrayComponentes_FAC= arrayComponentes_FAC.concat([{
                    "id":"#txtIdGrupo_FAC" , 
                    "descripcion":"GRUPO"
                }]);
                break;
            case 11:
                arrayComponentes_FAC= arrayComponentes_FAC.concat([{
                    "id":"#txtIdSectorREP_FAC" , 
                    "descripcion":"SECTOR"
                }]);
                break;
            case 12:
                arrayComponentes_FAC= arrayComponentes_FAC.concat([{
                    "id":"#txtIdRutaREP_FAC" , 
                    "descripcion":"RUTA"
                }]);
                break;
            case 13:
                arrayComponentes_FAC= arrayComponentes_FAC.concat([{
                    "id":"#txtIdOrigenConsumoREP_FAC" , 
                    "descripcion":"TIPO_FACTURACI&Oacute;N"
                }]);
                break;
            case 14:
                arrayComponentes_FAC= arrayComponentes_FAC.concat([{
                    "id":"#txtNumReclamo_Rep_Fac" , 
                    "descripcion":"RECLAMO"
                }]);
                break;
            case 15:
                arrayComponentes_FAC = arrayComponentes_FAC.concat([{
                        "id": "#txt_fechaInicioRep_Fac",
                        "tipoDato": TIPO_DATO.DATE,
                        "descripcion": "fecha_inicio"
                    }]);
                break;
            case 16:
                arrayComponentes_FAC = arrayComponentes_FAC.concat([{
                        "id": "#txt_fechaFinRep_Fac",
                        "tipoDato": TIPO_DATO.DATE,
                        "descripcion": "fecha_fin"
                    }]);
                break;
        }
    }
}
function autoSeleccionaProvinciaDistrito_FACReportes(listaProvincias, usuarioProvincia, usuarioDistrito, idCompSiguiente, componentes, booTodos) {
    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : componentes.idCompProvincia,//"#txtIdProvinciaREP_FAC",
        descCompProvincia : componentes.descCompProvincia,//"#txtDescProvinciaREP_FAC",
        idCompDistrito : componentes.idCompDistrito,//"#txtIdDistritoREP_FAC",
        descCompDistrito : componentes.descCompDistrito,//"#txtDescDistritoREP_FAC",
        idCompSiguiente : idCompSiguiente,
        funcionDistrito : funcionAutoCompDistrito_FACReportes,
        componentes : componentes,
        booTodos: booTodos
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function after_ready_fac_reportes(listaAnio,listaMes,fechaActual,listaTipoConsumo, mydataReportesFacturacion){
    cargaDataAutoComp(listaMes,"#txt_id_mesREP_FAC" ,"#txt_desc_mesREP_FAC","#txt_id_anioREP_FAC",null, null, "20002");
    cargaDataAutoComp(listaAnio,"#txt_id_anioREP_FAC" ,"#txt_desc_anioREP_FAC","#btnGenerarREP_FAC",null, null, "20001");
    cargaDataAutoComp(listaMes,"#txt_id_mesInic_FAC" ,"#txt_desc_mesInic_FAC","#txt_id_anioInic_FAC",null, null, "20002");
    cargaDataAutoComp(listaAnio,"#txt_id_anioInic_FAC" ,"#txt_desc_anioInic_FAC","#txt_id_mesFin_FAC", null,null, "20001");
    cargaDataAutoComp(listaMes,"#txt_id_mesFin_FAC" ,"#txt_desc_mesFin_FAC","#txt_id_anioFin_FAC",null, null, "20002");
    cargaDataAutoComp(listaAnio,"#txt_id_anioFin_FAC" ,"#txt_desc_anioFin_FAC","#btnGenerarREP_FAC", function(id){
        var a1=(eval($("#txt_id_mesInic_FAC").val())+eval($("#txt_id_anioInic_FAC").val())*12);
        var a2=(eval($("#txt_id_mesFin_FAC").val())+eval(id)*12);
        if(a1>a2){
            $("#msjREP_FAC").html("<span class='lbFracaso'>RANGOS INCORRECTOS,LA PERIODO INICIAL DEBE SER MENOR</span>");
        }else{
            $("#msjREP_FAC").html("<span class='lbFracaso'></span>");
        }

    });
    cargaDataAutoComp(listaTipoConsumo, "#txtIdOrigenConsumoREP_FAC", "#txtDescOrigenConsumoREP_FAC","#btnGenerarREP_FAC",null, null, "4002");
    jQuery("#list48REP_FAC").jqGrid({
        data: mydataReportesFacturacion,
        datatype: "local",
        height: 'auto',
        width: 'auto',
        rowNum: 20,
        rowList: [20,40],
        colNames:['No','Tipo de Reporte', 'Reporte'],
        colModel:[
        {
            name:'id',
            index:'id', 
            width:25, 
            sorttype:"int", 
            align:'center'
        },

        {
            name:'invdate',
            index:'invdate', 
            width:400,
            align:'left',
            classes:'textUpper'
        },

        {
            name:'name',
            index:'name', 
            width:200, 
            align:'center',
            editable:true
        }
        ],
        pager: "#plist48REP_FAC",
        viewrecords: true,
        sortname: 'id',

        groupingView : {
            groupField : ['name']
        },
        onSelectRow:function(rowid,status,e){
//            var idInput = $.trim($("#listDuplicados_Mac").getCell(rowid,'duplicado')).split('"')[1];            
            var idRadio = $("#list48REP_FAC input[value='"+rowid+"']").attr("id");
            if(status){
                mdch("#"+idRadio,true);
                seleccionarReporteREP_Fac(rowid);
            }
        }
    });
    $.addBtnImprimir("#list48REP_FAC");
    $("#btnGenerarREP_FAC").button();
    $("#btnGenerarREP_FAC").button("option","disabled", true);
    
    estilizaBoton("#btnGenerarREP_FAC", BTN.GENERAR);
    $(".divReporteFac").each(function(){
        $(this).hide();
    });
}
var todosSectoresFacturacion=true;
function funcionAutoCompDistrito_FACReportes(idProvincia, componentes){
    return function(idDistrito){
        if(componentes.idCompSector!==undefined && componentes.idCompSector!==null)
            obtenerSectorComercial(idProvincia, idDistrito, componentes.idCompSector, componentes.descCompSector, componentes.idCompSigSector,
                function(idSectorComercial){
                    var sel=$('input[name=bREP_FAC]:checked').attr('value');
                    if(sel===11 && idSectorComercial!==0 )todosSectoresFacturacion=false;
                    else todosSectoresFacturacion=true;
                    if(componentes.idCompRuta!==undefined && componentes.idCompRuta!==null)
                        obtenerRutasReparto(idProvincia, idDistrito, idSectorComercial, componentes.idCompRuta, componentes.descCompRuta, componentes.idCompSigRuta, function(){}, todosSectoresFacturacion);
                },
                true,false);
        if(componentes.idCompCiclo!==undefined && componentes.idCompCiclo!==null)
            obtenerCiclos(idProvincia, idDistrito, componentes.idCompCiclo, componentes.descCompCiclo, componentes.idCompSigCiclo, null, true,false);
                                   
    };
}
function habilitarREP_FAC(){
    $("#msjREP_FAC").text("");
    $("#btnGenerarREP_FAC").button("option", "disabled", false);
}
function generarReporteFacturacion(){
    $("#msjREP_FAC").text("");
    var mensaje = evaluarCamposVacios(arrayComponentes_FAC,null,true);
    
    var formatoExceloPDF_FAC_REPORTES = false;
    switch ($('input[name=bREP_FAC]:checked').attr('value')) {
        case '10':
        case '11':
        case '12':
        case '13':
        case '14':
        case '16':
        case '17':
        case '18':
            formatoExceloPDF_FAC_REPORTES = true;
            break;
    }
    
    if($.trim(mensaje).length!==0 || ($('input[name=bREP_FAC]:checked').attr('value')==='3'&& $("#txtIdRutaREP_FAC").val()===0))
    { 
        if($.trim(mensaje).length!==0) $("#msjREP_FAC").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>"); 
        else $("#msjREP_FAC").html("<span class='lbFracaso'>NO DISPONIBLE PARA: TODAS LAS RUTAS DE LECTURA. SELECCIONE UNA RUTA ESPECIFICA. "+mensaje+"</span>");
    }else
    {
        $("#chkCriticada_REP_FAC").is(":checked")?$("#chkValorREP_FAC").val(1):$("#chkValorREP_FAC").val(0);
        $("#rdbValorREP_FAC").val($('input:radio[name=rbREP_FAC]:checked').val());
        $("#btnGenerarREP_FAC").button("option", "disabled", true);
        $("#txtIdProvinciaREP_FAC_H").val($("#txtIdProvinciaREP_FAC").val());
        $("#txtIdDistritoREP_FAC_H").val($("#txtIdDistritoREP_FAC").val());
        var enio=$("#formREP_FAC").serialize();
        $.download('GenerarReporteFacturacion.htm', 'filename=reporte&format=' + (formatoExceloPDF_FAC_REPORTES ? ($("#chkExcelRep_Fac").is(":checked") ? "xls" : "pdf") : "pdf") + '&' + enio, "btnGenerarREP_FAC", "msjREP_FAC", "GENERANDO REPORTE",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
        $("#btnGenerarREP_FAC").button("option", "disabled", true);
    }
}