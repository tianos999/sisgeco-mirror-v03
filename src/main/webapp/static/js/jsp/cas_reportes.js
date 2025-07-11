var arrayComponentes_CAS;
var arrayParameters_Cas;

function inicializar_cas_reportes(){
    $("input[name=bREP_CAS]").click(function () {
        $("#list48REP_CAS").setSelection($(this).val());
    });
    $("#btnGenerarREP_CAS").click(function() {
        generarReporteCas();
    });
    buscaEscogeSuministro({
        input:'#txt_numInscripcionREP_CAS',
        next: "#txt_codTipoAccionREP_CAS"
    });
    $("#txt_fechaInicioMED_CAS").datepicker({
        firstDay: 1, 
        changeMonth: true, 
        changeYear: true,
        dateFormat:'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function(date, ints){
            $("#txt_fechaFinMED_CAS").datepicker("option", "minDate", date);
            $("#txt_fechaInicioMED_CAS" ).datepicker( "hide" );
        }
    });
    $("#txt_fechaInicioMED_CAS").mask("99/99/9999");
    $("#txt_fechaFinMED_CAS").datepicker({
        firstDay: 1, 
        changeMonth: true, 
        changeYear: true,
        dateFormat:'dd/mm/yy'
    });
    $("#txt_fechaFinMED_CAS").mask("99/99/9999");
}

function seleccionarReporteREP_Cas(sel){
    $("#msjREP_CAS").text("");
    $("#btnGenerarREP_CAS").button("option","disabled", false);
//    var sel=$('input[name=bREP_CAS]:checked').attr('value');
    $(".divReporteCas").each(function(){
        $(this).hide();
    });
    $(".divReporteCas").find("input[type=text]").val("");
    var componentes = {};
    switch(sel){            
        case '1':
            $("#div_REP_CAS_7").show();
            $("#div_Provincia_CAS").show();
            $("#div_Distrito_CAS").show();
            $("#div_Ciclo_CAS").show();
            $("#div_Mes_Ano").show();
            completaValores_CAS([1,2,9,4,3]);
            arrayParameters_Cas=arrayComponentes_CAS;
            componentes = {
                idCompProvincia : "#txtIdProvinciaREP_CAS",
                descCompProvincia : "#txtDescProvinciaREP_CAS",
                idCompDistrito : "#txtIdDistritoREP_CAS",
                descCompDistrito : "#txtDescDistritoREP_CAS",
                idCompCiclo: "#txtIdCicloREP_CAS",
                descCompCiclo: "#txtDescCicloREP_CAS",
                idCompSigCiclo: "#txt_id_mesREP_CAS"
            };
            autoSeleccionaProvinciaDistrito_CASReportes(listaProvincias,usuarioProvincia,usuarioDistrito, "#txtIdCicloREP_CAS",false, componentes);
            break;
        case '2':
            $("#div_REP_CAS_1").show();
            $("#div_REP_CAS_5").show();
            $("#div_REP_CAS_6").show();
            $("#lblTipoAccion_REP_CAS").text("TIPO ACCI\xD3N  : ");
            $("#div_REP_CAS_17").show();
            $("#txt_numInscripcionREP_CAS").focus();
            completaValores_CAS([0]);
            arrayParameters_Cas=arrayComponentes_CAS;
            agregaComponentesNoObligatoriosCas([0,1]);
            saltoSiguiente("#txt_codTipoAccionREP_CAS","#txt_fechaInicioMED_CAS");
            break;
        case '3':
            $("#div_REP_CAS_7").show();
            $("#div_Provincia_CAS").show();
            $("#div_Distrito_CAS").show();
            $("#div_Ciclo_CAS").show();
            $("#div_Impedimentos_CAS").show();
            $("#div_Rep_ExportarExcelREP_CAS").show();
            //saltoSiguiente("#txt_numInscripcionREP_CAS", "#txt_id_mesInic_CAS");
            completaValores_CAS([1,2,9]);
            arrayParameters_Cas=arrayComponentes_CAS;
            agregaComponentesNoObligatoriosCas([2]);
            componentes = {
                idCompProvincia : "#txtIdProvinciaREP_CAS",
                descCompProvincia : "#txtDescProvinciaREP_CAS",
                idCompDistrito : "#txtIdDistritoREP_CAS",
                descCompDistrito : "#txtDescDistritoREP_CAS",
                idCompCiclo: "#txtIdCicloREP_CAS",
                descCompCiclo: "#txtDescCicloREP_CAS",
                idCompSigCiclo: "#txtIdImpedimentoREP_CAS"
            };
            autoSeleccionaProvinciaDistrito_CASReportes(listaProvincias,usuarioProvincia,usuarioDistrito, "#txtIdCicloREP_CAS",false, componentes );
            cargaDataAutoComp(listaImpedimentosPermanentes, "#txtIdImpedimentoREP_CAS", "#txtDescImpedimentoREP_CAS", "#btnGenerarREP_CAS", function(){});
            //$("#txt_numInscripcionREP_CAS").focus();
            break;
        case '4':
            $("#div_REP_CAS_7").show();
            $("#div_Provincia_CAS").show();
            $("#div_Distrito_CAS").show();
            $("#div_Ciclo_CAS").show();
            $("#div_Mes_Ano").show();
            $("#lblTipoAccion_REP_CAS").text("(*)TIPO ACCI\xD3N  : ");
            $("#div_Rep_ExportarExcelREP_CAS").show();
            $("#div_REP_CAS_17").show();
            completaValores_CAS([15,1,2,9,4,3]);
            arrayParameters_Cas=arrayComponentes_CAS;
            componentes = {
                idCompProvincia : "#txtIdProvinciaREP_CAS",
                descCompProvincia : "#txtDescProvinciaREP_CAS",
                idCompDistrito : "#txtIdDistritoREP_CAS",
                descCompDistrito : "#txtDescDistritoREP_CAS",
                idCompCiclo: "#txtIdCicloREP_CAS",
                descCompCiclo: "#txtDescCicloREP_CAS",
                idCompSigCiclo: "#txt_id_mesREP_CAS"
            };
            autoSeleccionaProvinciaDistrito_CASReportes(listaProvincias,usuarioProvincia,usuarioDistrito, "#txtIdCicloREP_CAS",true, componentes);
            $("#txt_codTipoAccionREP_CAS").focus();
            saltoSiguiente("#txt_codTipoAccionREP_CAS","#txtIdProvinciaREP_CAS");
            break;
        case '5':
            $("#div_REP_CAS_7").show();
            $("#div_Provincia_CAS").show();
            $("#div_Distrito_CAS").show();
            $("#div_REP_CAS_5").show();
            $("#div_REP_CAS_6").show();

            completaValores_CAS([1, 2,13,14]);
            arrayParameters_Cas = arrayComponentes_CAS;
            componentes = {
                idCompProvincia: "#txtIdProvinciaREP_CAS",
                descCompProvincia: "#txtDescProvinciaREP_CAS",
                idCompDistrito: "#txtIdDistritoREP_CAS",
                descCompDistrito: "#txtDescDistritoREP_CAS"
            };
            autoSeleccionaProvinciaDistrito_CASReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_fechaInicioMED_CAS", true, componentes);
            break;    
        case '6':
        case '7':
            $("#div_HC_REP_CAS").show(); 
            completaValores_CAS([5,6,7,8]);
            $("#txt_id_mesInic_CAS").focus();
            break;            
    }
}
function cargarListaAccionObjetoTipo_REP_CAS(){
    var listaAccionesTmp = JSON.parse(listaAccionesREP_CAS);
    var listaAcciones= new Array();
    var idAnterior = -1;
    for(var i in listaAccionesTmp){
        if(listaAccionesTmp[i].id !=idAnterior){
            listaAccionesTmp[i].descripcion=decodificaHtml(listaAccionesTmp[i].descripcion);
            var ob = new Object();
            ob.id=listaAccionesTmp[i].id;
            ob.descripcion=listaAccionesTmp[i].descripcion;
            ob.otroCampo=listaAccionesTmp[i].req_sumi;
            listaAcciones.push(ob);
        }
        idAnterior = listaAccionesTmp[i].id;
    }
    
    cargaDataAutoComp(listaAcciones, "#txt_codTipoAccionREP_CAS", "#txtDescTipoAccionREP_CAS");
}

function habilitarRep_CAS(){
    $("#msjREP_CAS").text("");
    $("#btnGenerarREP_CAS").button("option", "disabled", false);
}
function habilitarREP_CAS(){
    $("#msjREP_CAS").text("");
    $("#btnGenerarREP_CAS").button("option", "disabled", false);
}
function autoSeleccionaProvinciaDistrito_CASReportes(listaProvincias,usuarioProvincia,usuarioDistrito, idCompSiguiente,booTodos, componentes){    
    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,         
        idCompProvincia : componentes.idCompProvincia,//"#txtIdProvinciaREP_CAS",
        descCompProvincia : componentes.descCompProvincia,//"#txtDescProvinciaREP_CAS",
        idCompDistrito : componentes.idCompDistrito,//"#txtIdDistritoREP_CAS",        
        descCompDistrito : componentes.descCompDistrito,//"#txtDescDistritoREP_CAS",
        idCompSiguiente : idCompSiguiente,    
        booTodos: booTodos,
        funcionDistrito : funcionAutoCompDistrito_CASReportes,
        componentes: componentes
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function completaValores_CAS(arrComponentes){
    arrayComponentes_CAS= [];
    for(var i in arrComponentes){
        switch(arrComponentes[i]){
            case 0:
                arrayComponentes_CAS= arrayComponentes_CAS.concat([{
                    "id":"#txt_numInscripcionREP_CAS" , 
                    "descripcion":"SUMINISTRO",
                    "tipoDato": TIPO_DATO.LONG,
                    "key":"v_suministro"
                }]);
                break;
            case 1:
                arrayComponentes_CAS= arrayComponentes_CAS.concat([{
                    "id":"#txtIdProvinciaREP_CAS" , 
                    "descripcion":"PROVINCIA",
                    "tipoDato": TIPO_DATO.INTEGER,
                    "key":"v_provincia"
                }]);
                break;
            case 2:
                arrayComponentes_CAS= arrayComponentes_CAS.concat([{
                    "id":"#txtIdDistritoREP_CAS" , 
                    "descripcion":"DISTRITO",
                    "tipoDato": TIPO_DATO.INTEGER,
                    "key":"v_distrito"
                }]);
                break;
            case 3:
                arrayComponentes_CAS= arrayComponentes_CAS.concat([{
                    "id":"#txt_id_anioREP_CAS" , 
                    "descripcion":"A&Ntilde;O",
                    "tipoDato": TIPO_DATO.INTEGER,
                    "key":"v_anio"
                }]);
                break;
            case 4:
                arrayComponentes_CAS= arrayComponentes_CAS.concat([{
                    "id":"#txt_id_mesREP_CAS" , 
                    "descripcion":"MES",
                    "tipoDato": TIPO_DATO.INTEGER,
                    "key":"v_mes"
                }]);
                break;
            case 5:
                arrayComponentes_CAS= arrayComponentes_CAS.concat([{
                    "id":"#txt_id_mesInic_CAS" , 
                    "descripcion":"MES_INICIAL"
                }]);
                break;
            case 6:
                arrayComponentes_CAS= arrayComponentes_CAS.concat([{
                    "id":"#txt_id_anioInic_CAS" , 
                    "descripcion":"A&Ntilde;O_INICIAL"
                }]);
                break;
            case 7:
                arrayComponentes_CAS= arrayComponentes_CAS.concat([{
                    "id":"#txt_id_mesFin_CAS" , 
                    "descripcion":"MES_FINAL"
                }]);
                break;
            case 8:
                arrayComponentes_CAS= arrayComponentes_CAS.concat([{
                    "id":"#txt_id_anioFin_CAS" , 
                    "descripcion":"A&Ntilde;O_FINAL"
                }]);
                break;
            case 9:
                arrayComponentes_CAS= arrayComponentes_CAS.concat([{
                    "id":"#txtIdCicloREP_CAS" , 
                    "descripcion":"CICLO",
                    "tipoDato": TIPO_DATO.INTEGER,
                    "key":"v_ciclo"
                }]);
                break;
            case 10:
                arrayComponentes_CAS= arrayComponentes_CAS.concat([{
                    "id":"#txtIdGrupo_CAS" , 
                    "descripcion":"GRUPO"
                }]);
                break;
            case 11:
                arrayComponentes_CAS= arrayComponentes_CAS.concat([{
                    "id":"#txtIdSectorREP_CAS" , 
                    "descripcion":"SECTOR"
                }]);
                break;
            case 12:
                arrayComponentes_CAS= arrayComponentes_CAS.concat([{
                    "id":"#txtIdRutaREP_CAS" , 
                    "descripcion":"RUTA"
                }]);
                break;
            case 13:
                arrayComponentes_CAS= arrayComponentes_CAS.concat([{
                    "id":"#txt_fechaInicioMED_CAS" , 
                    "descripcion":"FECHA_INICIO",
                    "tipoDato": TIPO_DATO.DATE,
                    "key":"v_fecha_inicio"
                }]);
                break;
            case 14:
                arrayComponentes_CAS= arrayComponentes_CAS.concat([{
                    "id":"#txt_fechaFinMED_CAS" , 
                    "descripcion":"FECHA_FIN",
                    "tipoDato": TIPO_DATO.DATE,
                    "key":"v_fecha_fin"
                }]);
                break;
            case 15:
                arrayComponentes_CAS= arrayComponentes_CAS.concat([{
                    "id":"#txt_codTipoAccionREP_CAS" , 
                    "descripcion":"CODIGO_TIPO_ACCION",
                    "tipoDato": TIPO_DATO.INTEGER,
                    "key":"v_cod_tipo_accion"
                }]);
                break;
        }    
    }
}
function after_ready_cas_reportes(listaAnio,listaMes,mydataReportesCAS){
    cargaDataAutoComp(listaMes,"#txt_id_mesREP_CAS" ,"#txt_desc_mesREP_CAS","#txt_id_anioREP_CAS",null, null, "20002");
    cargaDataAutoComp(listaAnio,"#txt_id_anioREP_CAS" ,"#txt_desc_anioREP_CAS","#btnGenerarREP_CAS",null, null, "20001");
    cargaDataAutoComp(listaMes,"#txt_id_mesInic_CAS" ,"#txt_desc_mesInic_CAS","#txt_id_anioInic_CAS",null, null, "20002");
    cargaDataAutoComp(listaAnio,"#txt_id_anioInic_CAS" ,"#txt_desc_anioInic_CAS","#txt_id_mesFin_CAS", null,null, "20001");
    cargaDataAutoComp(listaMes,"#txt_id_mesFin_CAS" ,"#txt_desc_mesFin_CAS","#txt_id_anioFin_CAS",null, null, "20002");       
    cargaDataAutoComp(listaAnio,"#txt_id_anioFin_CAS" ,"#txt_desc_anioFin_CAS","#btnGenerarREP_CAS", function(id){
        var a1=(eval($("#txt_id_mesInic_CAS").val())+eval($("#txt_id_anioInic_CAS").val())*12);
        var a2=(eval($("#txt_id_mesFin_CAS").val())+eval(id)*12);            
        if(a1>a2){
            $("#msjREP_CAS").html("<span class='lbFracaso'>RANGOS INCORRECTOS,LA PERIODO INICIAL DEBE SER MENOR</span>");                                
        }else{
            $("#msjREP_CAS").html("<span class='lbFracaso'></span>"); 
        }

    });
    cargarListaAccionObjetoTipo_REP_CAS();
    saltoSiguiente("#txt_numInscripcionREP_CAS","#txt_codTipoAccionREP_CAS");
    saltoSiguiente("#txt_codTipoAccionREP_CAS","#txt_fechaInicioMED_CAS");
    saltoSiguiente("#txt_fechaInicioMED_CAS","#txt_fechaFinMED_CAS");
    saltoSiguiente("#txt_fechaFinMED_CAS","#btnGenerarREP_CAS");
    
    jQuery("#list48REP_CAS").jqGrid({
        data: mydataReportesCAS,
        datatype: "local",
        height: 'auto',
        width: 'auto',
        rowList: [15],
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
        pager: "#plist48REP_CAS",
        viewrecords: true,
        sortname: 'id',

        groupingView : {
            groupField : ['name']
        },
        onSelectRow:function(rowid,status,e){
//            var idInput = $.trim($("#listDuplicados_Mac").getCell(rowid,'duplicado')).split('"')[1];
            var idRadio = $("#list48REP_CAS input[value='"+rowid+"']").attr("id");
            if(status){
                mdch("#"+idRadio,true);
                seleccionarReporteREP_Cas(rowid);                
            }
        }
    });        
    $.addBtnImprimir("#list48REP_CAS");
    $("#btnGenerarREP_CAS").button();
    $("#btnGenerarREP_CAS").button("option","disabled", true);
    
    estilizaBoton("#btnGenerarREP_CAS", BTN.GENERAR);
    $(".divReporteCas").each(function(){
        $(this).hide();
    });
}
var todosSectoresCas=true;
function funcionAutoCompDistrito_CASReportes(idProvincia, componentes){
    return function(idDistrito){                
        if(componentes.idCompSector!==undefined && componentes.idCompSector!==null)
            obtenerSectorComercial(idProvincia, idDistrito, componentes.idCompSector, componentes.descCompSector, componentes.idCompSigSector, 
                function(idSectorComercial){
                    var sel=$('input[name=bREP_CAS]:checked').attr('value');
                    if(sel==11 && idSectorComercial!=0 )todosSectoresCas=false;
                    else todosSectoresCas=true;
                    if(componentes.idCompRuta!==undefined && componentes.idCompRuta!==null)
                        obtenerRutasLectura(idProvincia, idDistrito, idSectorComercial, idSectorComercial, componentes.idCompRuta, componentes.descCompRuta, componentes.idCompSigRuta, function(){}, todosSectoresCas);
                },
                true);
        if(componentes.idCompCiclo!==undefined && componentes.idCompCiclo!==null)
            obtenerCiclos(idProvincia, idDistrito, componentes.idCompCiclo, componentes.descCompCiclo, componentes.idCompSigCiclo, null, true);
        
    };
}

function getReporteSelREP_Cas(){
    var repSel = 0;
    repSel =  $('input[name=bREP_CAS]:checked').attr('value');
    return repSel;
}

function habilitarREP_CAS(){
    $("#msjREP_CAS").text("");
    $("#btnGenerarREP_CAS").button("option", "disabled", false);
}
function generarReporteCas(){
    $("#msjREP_CAS").text("");
    var formatoExceloPDF_CAS_REPORTES = false;
    var nro_reporte = $('input[name=bREP_CAS]:checked').attr('value');
    switch (nro_reporte) {
        case '3':
        case '4':    
            formatoExceloPDF_CAS_REPORTES = true;
            break;
    }
    var mensaje = evaluarCamposVacios(arrayComponentes_CAS, null, true);
    if($.trim(mensaje).length!=0 || ($('input[name=bREP_CAS]:checked').attr('value')=='11'&& $("#txtIdRutaREP_CAS").val()==0))
    {
        if($.trim(mensaje).length!=0) $("#msjREP_CAS").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
        else $("#msjREP_CAS").html("<span class='lbFracaso'>NO DISPONIBLE PARA: TODAS LAS RUTAS DE LECTURA. SELECCIONE UNA RUTA ESPECIFICA. "+mensaje+"</span>");
    }
    else
    {
        
        $("#chkCriticada_REP_CAS").is(":checked")?$("#chkValor").val(1):$("#chkValor").val(0);
        $("#rdbValor").val($('input:radio[name=rbREP_CAS]:checked').val());
        $("#btnGenerarREP_CAS").button("option", "disabled", true);
        $("#txtIdProvinciaREP_CAS_H").val($("#txtIdProvinciaREP_CAS").val());
        $("#txtIdDistritoREP_CAS_H").val($("#txtIdDistritoREP_CAS").val());
        var dataReport={
            filename: "reporte",
            format: (formatoExceloPDF_CAS_REPORTES ? ($("#chkExcelREP_CAS").is(":checked") ? "xls" : "pdf") : 'pdf'),
            nro_rep:$('input[name=bREP_CAS]:checked').attr('value'),
            parametros: serializeParametrosRequest(arrayParameters_Cas)
        };
        $.download('GenerarReporteCas.htm',$.param(dataReport),"btnGenerarREP_CAS","msjREP_CAS", "GENERANDO REPORTE",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
        $("#btnGenerarREP_CAS").button("option", "disabled", true);
    }
}

function agregaComponentesNoObligatoriosCas(arrComponentes){
    for(var i in arrComponentes){
        switch(arrComponentes[i]){
            case 0:
                arrayParameters_Cas= arrayParameters_Cas.concat([{
                    "id":"#txt_codTipoAccionREP_CAS" , 
                    "tipoDato": TIPO_DATO.INTEGER,
                    "key":"v_cod_tipo_accion"
                },{
                    "id":"#txtDescTipoAccionREP_CAS" , 
                    "tipoDato": TIPO_DATO.STRING,
                    "key":"v_desc_tipo_accion"
                }]);
                break;
            case 1:
                arrayParameters_Cas= arrayParameters_Cas.concat([{
                    "id":"#txt_fechaInicioMED_CAS" , 
                    "tipoDato": TIPO_DATO.DATE,
                    "key":"v_fecha_inicio"
                },{
                    "id":"#txt_fechaFinMED_CAS" , 
                    "tipoDato": TIPO_DATO.DATE,
                    "key":"v_fecha_fin"
                }]);
                break;
            case 2:
                arrayParameters_Cas= arrayParameters_Cas.concat([{
                    "id":"#txtIdImpedimentoREP_CAS" , 
                    "tipoDato": TIPO_DATO.STRING,
                    "key":"cod_impedimento"
                }]);
                break;
        }
    }
}