
function inicializar_cas_consultarSuministrosImpedimentosPermanente(listaProvinciasPredio_CSIP_Cas,usuarioProvincia,usuarioDistrito,listaImpedimentosPermanentes){
    $("#rbtProvDistCicloCSIP_Cas").click(function(){
        if($("#rbtProvDistCicloCSIP_Cas").is(":checked")){
            $("#mensajeCSIP_Cas").html("<span class='lbinfo'>SELECCIONE PAR&Aacute;METROS</span>");
            $("#div_2_CSIP_Cas").fadeIn();
            $("#div_4_CSIP_Cas").hide();
            seleccionaProvinciaDistritoCSIP_Cas(listaProvinciasPredio_CSIP_Cas,usuarioProvincia, usuarioDistrito);
        }
    });
    $("#rbtSuministroCSIP_Cas").click(function(){
        if($("#rbtSuministroCSIP_Cas").is(":checked")){
            $("#mensajeCSIP_Cas").html("<span class='lbinfo'>INGRESE N\u00b0 DE SUMINISTRO</span>");
            $("#div_2_CSIP_Cas").hide();
            $("#div_4_CSIP_Cas").fadeIn();
            $("#txt_suministroCSIP_Cas").focus();
        }
    });
    
    $("#btn_buscarImpediSumi_CSIP_Cas").click(function(){
        var tipo_busq=0;
        var compSumiImpedimento_CSIP_Cas;
        if($("#rbtSuministroCSIP_Cas").is(":checked")){
            compSumiImpedimento_CSIP_Cas = [
            {
                id:"#txt_suministroCSIP_Cas" , 
                descripcion : "N\u00b0_SUMINISTRO"
            }];
            tipo_busq=1;
        }else{
            if($("#rbtProvDistCicloCSIP_Cas").is(":checked")){
                compSumiImpedimento_CSIP_Cas = [
                {
                    id:"#txt_idProvinciaCSIP_Cas" , 
                    descripcion : "PROVINCIA"
                },

                {
                    id:"#txt_idDistritoCSIP_Cas" , 
                    descripcion : "DISTRITO"
                },

                {
                    id:"#txtIdCicloCSIP_Cas" , 
                    descripcion : "CICLO"
                }];
                tipo_busq=2;
            }
        }
        var mensaje = evaluarCamposVacios(compSumiImpedimento_CSIP_Cas);
        if($.trim(mensaje).length!=0){
            $("#mensajeCSIP_Cas").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            $("#id_tabla_SumiImpedimentos_CSIP_Cas").jqGrid('setGridParam',{
                data: null
            });
            var codImpedimentoEnviar = $("#txtIdImpedimentoCSIP_Cas").val()=="-1"?"":$("#txtIdImpedimentoCSIP_Cas").val();
            var data={
                idProvincia:$("#txt_idProvinciaCSIP_Cas").val(),
                idDistrito:$("#txt_idDistritoCSIP_Cas").val(),
                idCiclo:$("#txtIdCicloCSIP_Cas").val(),
                numSuministro:$("#txt_suministroCSIP_Cas").val(),
                idCodImpedimento:codImpedimentoEnviar,
                tipo_busq:tipo_busq
            };
            ajaxGeneral("buscarSuministrosConImpedimento_CSIP_Cas.htm",data, function(){
                $("#btn_buscarImpediSumi_CSIP_Cas").button("option","disabled",true);
                $("#mensajeCSIP_Cas").html("<span class='lbinfo2'>BUSCANDO DATOS...</span>");
            },function(datar){
                ejecutarSuccessDefault(datar,function(msg,datat){
                    $("#mensajeCSIP_Cas").html(msg);
                    var listaSumiImpedimentos=JSON.parse(datat);
                    for(var i in listaSumiImpedimentos){
                        listaSumiImpedimentos[i].subsanado=eval(listaSumiImpedimentos[i].subsanado)?"SI":"NO";
                         listaSumiImpedimentos[i].descObservacion=listaSumiImpedimentos[i].codObservacion+" - "+listaSumiImpedimentos[i].descObservacion;
                    }
                    $("#id_tabla_SumiImpedimentos_CSIP_Cas").jqGrid('setGridParam',{
                        data: listaSumiImpedimentos
                    });
                    $("#id_tabla_SumiImpedimentos_CSIP_Cas").trigger('reloadGrid');
                },function(msg){
                    $("#mensajeCSIP_Cas").html(msg);
                    crearTablaSuministrosImpedimentos_CSIP_Cas();
                },function(msg){
                    $("#mensajeCSIP_Cas").html(msg);
                });
            }, function(){}, function(){
                $("#btn_buscarImpediSumi_CSIP_Cas").button("option","disabled",false);
            }, false);
        }
          
    });
    seleccionaProvinciaDistritoCSIP_Cas(listaProvinciasPredio_CSIP_Cas,usuarioProvincia, usuarioDistrito);
    cargaDataAutoComp(agregaItemTodos(listaImpedimentosPermanentes), "#txtIdImpedimentoCSIP_Cas", "#txtDescImpedimentoCSIP_Cas", "#btn_buscarImpediSumi_CSIP_Cas", function(){});
}
function  admin_Unidad_CSIP_Cas(numPredio){
    var data={
        numPredio:numPredio,
        idProvincia:$("#hdd_id_Provincia_CSIP_Cas").val(),
        idDistrito:$("#hdd_id_Distrito_CSIP_Cas").val()
    };
    cargaDinamicoComercial($("#idFlujo_CSIP_Cas").val(), "accionActualizarPredio", "#miDiv_CSIP_Cas", data);

}

function crearTablaSuministrosImpedimentos_CSIP_Cas(){
    var lastSel;
    $("#id_tabla_SuministrosImpedimentos_CSIP_Cas").html("<table id='id_tabla_SumiImpedimentos_CSIP_Cas'></table><div id='pid_tabla_SumiImpedimentos_CSIP_Cas'></div>");
    jQuery("#id_tabla_SumiImpedimentos_CSIP_Cas").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        height: 'auto',
        width:720,
        rowNum: 10,
        rowList: [5,10],
        colNames:['Suministro','Titular','Direcci&oacute;n','Cod. Imped.','Impedimento','Fecha Imped.','Fecha Actu. Impedi.','Subsanado','Fecha Subsana.','Observaci&oacute;n'],
        colModel:[
        {
            name:'numInscripcion',
            index:'numInscripcion',
            width:70,
            align:'center'
        },

        {
            name:'nombreTitularSuministro',
            index:'nombreTitularSuministro',
            width:130,
            align:'left'
        },

        {
            name:'direccionPredioSuministro',
            index:'direccionPredioSuministro',
            width:130,
            align:'left'
        },

        {
            name:'codObservacion',
            index:'codObservacion',
            width:80,
            hidden: true,
            align:'center'
        },

        {
            name:'descObservacion',
            index:'descObservacion',
            width:120,
            align:'left'
        },
        {
            name:'fechaImpedimento',
            index:'fechaImpedimento',
            width:90,
            align:'center'
        },
        {
            name:'fechaActualizacionImpedimento',
            index:'fechaActualizacionImpedimento',
            width:60,
            hidden: true,
            align:'center'
        },
        {
            name:'subsanado',
            index:'subsanado',
            width:80,
            align:'center'
        },
        {
            name:'fechaSubsanacion',
            index:'fechaSubsanacion',
            width:90,
            align:'center'
        },
        {
            name:'observacionSubsanacion',
            index:'observacionSubsanacion',
            width:130,
            align:'left'
        }
        ],
        pager: "#pid_tabla_SumiImpedimentos_CSIP_Cas",
        viewrecords: true,
        
        onSelectRow: function(id){
            if(id && id!==lastSel){
                jQuery("#id_tabla_SumiImpedimentos_CSIP_Cas").saveRow(lastSel,true,'clientArray');
                jQuery("#id_tabla_SumiImpedimentos_CSIP_Cas").editRow(id,true);
            }
            lastSel=id;
        },
        modal: false,
        caption: "SUMINISTRO(S) CON IMPEDIMENTOS ENCONTRADOS"
    }).navGrid('#pid_tabla_SumiImpedimentos_CSIP_Cas', {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addBtnImprimir("#id_tabla_SumiImpedimentos_CSIP_Cas");
}
function mensajitoCSIP_Cas(){
    $("#mensajeCSIP_Cas").html( "<span class='lbFracaso'> PREDIO ANULADO</span>");
}
function after_ready_cas_consultarSuministrosImpedimentosPermanente(){
    $("#div_4_CSIP_Cas").hide();
    saltoSiguiente("#txt_suministroCSIP_Cas", "#btn_buscarImpediSumi_CSIP_Cas");
    $("#btn_buscarImpediSumi_CSIP_Cas").button();
    estilizaBoton("#btn_buscarImpediSumi_CSIP_Cas", BTN.BUSCAR);
    
    buscaEscogeSuministro({
        input:"#txt_suministroCSIP_Cas",
        btn:"#btn_buscarImpediSumi_CSIP_Cas"
    });

    crearTablaSuministrosImpedimentos_CSIP_Cas();
    $("#txt_numPredioCSIP_Cas").focus();
}
function seleccionaProvinciaDistritoCSIP_Cas(listaProvinciasPredio_CSIP_Cas,usuarioProvincia, usuarioDistrito){
    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvinciasPredio_CSIP_Cas,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txt_idProvinciaCSIP_Cas",
        descCompProvincia : "#txt_descProvinciaCSIP_Cas",
        idCompDistrito : "#txt_idDistritoCSIP_Cas",
        descCompDistrito : "#txt_descDistritoCSIP_Cas",
        idCompSiguiente : "#txtIdCicloCSIP_Cas",
        funcionDistrito : funcionAutoCompDistritoCSIP_Cas
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionAutoCompDistritoCSIP_Cas(idProvincia){
    return  function(idDistrito){
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloCSIP_Cas", "#txtDescCicloCSIP_Cas", "#txtIdImpedimentoCSIP_Cas");
    };
}