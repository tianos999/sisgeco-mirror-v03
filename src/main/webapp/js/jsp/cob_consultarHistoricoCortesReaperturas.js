
function inicializar_cob_consultarHistoricoCortesReaperturas(listaProvinciasPredio_CHCR_Cob,usuarioProvincia,usuarioDistrito){
    $("#btn_buscarHistoricoCortesReaperturas_CHCR_Cob").click(function(){
        var compSumiCortesReaperturas_CHCR_Cob;
        compSumiCortesReaperturas_CHCR_Cob = [
        {
            id:"#txt_suministroCHCR_Cob" , 
            descripcion : "N\u00b0_SUMINISTRO"
        }];
        var mensaje = evaluarCamposVacios(compSumiCortesReaperturas_CHCR_Cob);
        if($.trim(mensaje).length!=0){
            $("#mensajeCHCR_Cob").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            $("#id_tabla_HistoricoCortesReaperturas_CHCR_Cob").jqGrid('setGridParam',{
                data: null
            });
            var numInscripcion = $("#txt_suministroCHCR_Cob").val();
            var data={
                numSuministro:numInscripcion
            };
            ajaxGeneral("buscarHistoricoCortesReaperturasSuministro_CHCR_Cob.htm",data, function(){
                $("#btn_buscarHistoricoCortesReaperturas_CHCR_Cob").button("option","disabled",true);
                $("#mensajeCHCR_Cob").html("<span class='lbinfo2'>BUSCANDO DATOS...</span>");
            },function(datar){
                ejecutarSuccessDefault(datar,function(msg,datat){
                    $("#mensajeCHCR_Cob").html(msg);
                    var miDatare = JSON.parse(datat);
                    var miData = miDatare.miTOHistoricoCortesReaperturasSuministro;
                    $("#txtNro_CHCR_Cob").val(numInscripcion);
                    $("#txtNombre_CHCR_Cob").val(miData.nombre);
                    $("#txtCodCat_CHCR_Cob").val(miData.codCatastral);
                    $("#txtDir_CHCR_Cob").val(miData.direccion);
                    var listaCortesReaperturasSuministro = miData.listaHistorico;
                    for(var i in listaCortesReaperturasSuministro){
                         listaCortesReaperturasSuministro[i].descTipoAccion=listaCortesReaperturasSuministro[i].codTipoAccion+" - "+listaCortesReaperturasSuministro[i].descTipoAccion;
                    }
                    $("#id_tabla_HistoricoCortesReaperturas_CHCR_Cob").jqGrid('setGridParam',{
                        data: listaCortesReaperturasSuministro
                    });
                    $("#id_tabla_HistoricoCortesReaperturas_CHCR_Cob").trigger('reloadGrid');
                },function(msg){
                    $("#mensajeCHCR_Cob").html(msg);
                    crearTablaHistoricoCortesReaperturas_CHCR_Cob();
                },function(msg){
                    $("#mensajeCHCR_Cob").html(msg);
                });
            }, function(){}, function(){
                $("#btn_buscarHistoricoCortesReaperturas_CHCR_Cob").button("option","disabled",false);
            }, false);
        }
          
    });
}
function  admin_Unidad_CHCR_Cob(numPredio){
    var data={
        numPredio:numPredio,
        idProvincia:$("#hdd_id_Provincia_CHCR_Cob").val(),
        idDistrito:$("#hdd_id_Distrito_CHCR_Cob").val()
    };
    cargaDinamicoComercial($("#idFlujo_CHCR_Cob").val(), "accionActualizarPredio", "#miDiv_CHCR_Cob", data);

}

function crearTablaHistoricoCortesReaperturas_CHCR_Cob(){
    var lastSel;
    $("#id_DivTabla_HistoricoCortesReaperturas_CHCR_Cob").html("<table id='id_tabla_HistoricoCortesReaperturas_CHCR_Cob'></table><div id='pid_tabla_HistoricoCortesReaperturas_CHCR_Cob'></div>");
    jQuery("#id_tabla_HistoricoCortesReaperturas_CHCR_Cob").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        height: 'auto',
        width:720,
        rowNum: 10,
        rowList: [5,10],
        colNames:['N\xB0','Cod. Acci\xF3n.','Tipo Acci\xF3n','Fecha Ejecu.','Fecha Registro','Motivo','N\xB0 Prog. Corte','Id. Acci\xF3n'],
        colModel:[
        {
            name:'idHistoricoCortesReaperturas',
            index:'idHistoricoCortesReaperturas',
            width:70,
            align:'center'
        },

        {
            name:'codTipoAccion',
            index:'codTipoAccion',
            width:70,
            hidden: true,
            align:'left'
        },

        {
            name:'descTipoAccion',
            index:'descTipoAccion',
            width:160,
            align:'left'
        },
        {
            name:'fechaEjecucion',
            index:'fechaEjecucion',
            width:60,
            align:'center'
        },
        {
            name:'fechaRegistro',
            index:'fechaRegistro',
            width:80,
            align:'center'
        },
        {
            name:'motivo',
            index:'motivo',
            width:130,
            align:'left'
        },
        {
            name:'numProgCorte',
            index:'numProgCorte',
            width:70,
            align:'center'
        },
        {
            name:'idAccion',
            index:'idAccion',
            width:60,
            align:'center'
        }
        ],
        pager: "#pid_tabla_HistoricoCortesReaperturas_CHCR_Cob",
        viewrecords: true,
        
        onSelectRow: function(id){
            if(id && id!==lastSel){
                jQuery("#id_tabla_HistoricoCortesReaperturas_CHCR_Cob").saveRow(lastSel,true,'clientArray');
                jQuery("#id_tabla_HistoricoCortesReaperturas_CHCR_Cob").editRow(id,true);
            }
            lastSel=id;
        },
        modal: false,
        caption: "HIST&Oacute;RICO CORTES/REAPERTURAS DEL SUMINISTRO"
    }).navGrid('#pid_tabla_HistoricoCortesReaperturas_CHCR_Cob', {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addBtnImprimir("#id_tabla_HistoricoCortesReaperturas_CHCR_Cob");
}
function mensajitoCHCR_Cob(){
    $("#mensajeCHCR_Cob").html( "<span class='lbFracaso'> PREDIO ANULADO</span>");
}
function after_ready_cob_consultarHistoricoCortesReaperturas(){
    saltoSiguiente("#txt_suministroCHCR_Cob", "#btn_buscarHistoricoCortesReaperturas_CHCR_Cob");
    $("#btn_buscarHistoricoCortesReaperturas_CHCR_Cob").button();
    estilizaBoton("#btn_buscarHistoricoCortesReaperturas_CHCR_Cob", BTN.BUSCAR);
    
    buscaEscogeSuministro({
        input:"#txt_suministroCHCR_Cob",
        btn:"#btn_buscarHistoricoCortesReaperturas_CHCR_Cob"
    });

    crearTablaHistoricoCortesReaperturas_CHCR_Cob();
    $("#txt_suministroCHCR_Cob").focus();
}