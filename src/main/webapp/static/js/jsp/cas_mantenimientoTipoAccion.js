function inicializar_cas_mantenimientoTipoAccion(){
    $("#btnNuevoMTA_Cas").button();
    estilizaBoton("#btnNuevoMTA_Cas", BTN.NUEVO);
    asignarEventosMTA_Cas();
}
function asignarEventosMTA_Cas(){
    $("#btnNuevoMTA_Cas").click(function(){
        var data=new Object();
        data.idCorrelRuta=-1;
        cargaDinamicoComercial($("#id_flujo_Mant_TipoAccion").val(), "accionAdminRutaLectDetalle", "#div_Mant_Tabla_TipoAccion", data);
    });
}
function actualizarTipoAccionMTA_Cas(idCorrelRuta){
    var data={
        idCorrelRuta:idCorrelRuta
    };
    cargaDinamicoComercial($("#id_flujo_Mant_TipoAccion").val(), "accionAdminRutaLectDetalle", "#div_Mant_Tabla_TipoAccion", data);
}
function cargarTablaTipoAccion_med(tabla, pie){
    var c = ['ID','C&oacute;digo','Descripci&oacute;n','Costo','Categor&iacute;a','Req. Suministro','Vigente'];
    var cm = [{
        name:'id',
        index:'id',
        width:40,sorttype:"int",
        align:'center', hidden:true
    },{
        name:'idTipoAccion',
        index:'idTipoAccion',
        width:60,
        align:'center'
    },{
        name:'descAccion',
        index:'descAccion',
        width:160,
        align:'left'
    },{
        name:'costoTipoAccion',
        index:'costoTipoAccion',
        width:60,
        align:'center'
    },
    {
        name:'descCategoriaAccion',
        index:'descCategoriaAccion',
        width:140,
        align:'left'
    },
    {
        name:'reqSuministro',
        index:'reqSuministro',
        width:60,
        align:'center'
    },
    {
        name:'flagVigente',
        index:'flagVigente',
        width:60,
        align:'center'
    }
];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm,
        width:650,
        caption: 'Mantenimiento Tipos de Acci&oacute;n',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit:'clientArray',
        rowNum: 10,
        rowList: [10,15,20],
        viewrecords: true,
        viewGrid:true,
        pager: pie,
        sortname: 'id'
    });
  $(tabla).trigger('reloadGrid');
  $.addBtnImprimir(tabla);
}
function after_ready_cas_mantenimientoTipoAccion(tablaCicloMedi,ptablaCicloMedi){
    cargarTablaTipoAccion_med(tablaCicloMedi,ptablaCicloMedi);
}