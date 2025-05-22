function inicializar_mac_buscarSuministro_Avanzado(){
    $("#btnBuscarBSA_Mac").click(function(){
        if(($.trim($("#txtNombreBSA_Mac").val()).length+$.trim($("#txtIdZonaBSA_Mac").val()).length+
            $.trim($("#txtIdViaBSA_Mac").val()).length+$.trim($("#txtDireccionBSA_Mac").val()).length)>0){
            var data={
                nombre:$.trim($("#txtNombreBSA_Mac").val()),
                zona:($.trim($("#txtDescZonaBSA_Mac").val())),
                via:($.trim($("#txtDescViaBSA_Mac").val())),
                direccion:$.trim($("#txtDireccionBSA_Mac").val())
                
            }
            ajaxGeneral("buscarSuministro_Avanzado.htm", data, function(){
                $("#tabla_suministros_BSA_Mac").clearGridData();
                $("#tabla_suministros_BSA_Mac").trigger('reloadGrid');
                setMensaje("#mensajeBSA_Mac","BUSCANDO...",1);                            
                $("#btnBuscarBSA_Mac").button("option","disabled",true);
            }, function(datar){
                ejecutarSuccessDefault(datar,function(msg,datat){
                    $("#mensajeBSA_Mac").html(msg);
                    var data = JSON.parse(datat);
                    $("#tabla_suministros_BSA_Mac").jqGrid('setGridParam',{data: data});
                    $("#tabla_suministros_BSA_Mac").trigger('reloadGrid');
                    
                }, function(msg){$("#mensajeBSA_Mac").html(msg);}, function(msg){$("#mensajeBSA_Mac").html(msg);});
                
            }, function(){},function(){
                $("#btnBuscarBSA_Mac").button("option","disabled",false);
            },false);
        }else{
            $("#mensajeBSA_Mac").html("<span class='lbFracaso'>Ingrese al Menos Un Par&aacute;metro de B&uacute;squeda</span>");
        }
            
        
    });
}
function crearComponentes_BSA_Mac(){
    $("#btnBuscarBSA_Mac").button();
    estilizaBoton("#btnBuscarBSA_Mac",BTN.BUSCAR);
    saltoSiguiente("#txtNombreBSA_Mac", "#txtDireccionBSA_Mac");
    saltoSiguiente("#txtDireccionBSA_Mac", "#btnBuscarBSA_Mac");

    jQuery("#tabla_suministros_BSA_Mac").jqGrid({
        data: {},
        datatype: "local",
        width:700,
        height: 'auto',
        rowNum: 10,
        rowList: [10,20,30],
        colNames:['Num Suministro','Cod_Catastral','Nombre','Direccion'],
        colModel:[
            {name:'num_inscrip',index:'num_inscrip',align:'center',sorttype:"int",width:40},
            {name:'cod_catastral', index:'cod_catastral',width:50, align:'center'},
            {name:'nombre',index:'nombre',width:150, align:'center'},
            {name:'direccion',index:'direccion',align:'center', width:150}
        ],
        pager: "#ptabla_suministros_BSA_Mac",
        viewrecords: true,
        groupingView : {
            groupField : ['id_corr_recfac']
        },
        caption: "Suministros Encontrados"
    });
    $.addBtnImprimir("#tabla_suministros_BSA_Mac");
}
function after_ready_mac_buscarSuministro_Avanzado(){
    crearComponentes_BSA_Mac();
    $("#txtNombreBSA_Mac").focus();
}