    

function inicializar_ger_mantenimientoZonal(){
    $("#btnNuevaZonal").click(function(){
        cargaDinamicoComercial($("#id_flujo_Mant_Zonal").val(), "accionMantenimientoZonalDetalle", "#div_Mant_Tabla_Zonal", 
        {idCorrTbZonal:null}
    );
    });
}

function after_ready_ger_mantenimientoZonal(){
    $("#btnNuevaZonal").button();
    estilizaBoton("#btnNuevaZonal",BTN.NUEVO);
    crearTablaZonal("#listZonal_Ger","#plistZonal_Ger");
}
    function crearTablaZonal(tabla, pie){
    var c = ['ID','ID ZONAL','DESCRIPCION','ABREVIATURA'];
    var cm = [
    {
        name:'id',
        index:'id',
        width:2,
        align:'center', 
        hidden:true
    },
    {
        name:'idZonal',
        index:'idZonal',
        width:2,
        align:'center'
    },
    {
        name:'descripcion',
        index:'descripcion', 
        width:3,
        align:'center'
    },
    {
        name: 'abreviatura',
        index: 'abreviatura',
        width: 3,
        align: 'center'
        
    }
    ];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:500,
        caption: 'ZONALES',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 15, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,        
        pager: pie,
        multiselect:false
    });
    $(tabla).trigger('reloadGrid');   
    $.addBtnImprimir(tabla);
//    $.addFuncBuscar(tabla);
}

function cargarVentAdminZonal(idCorrTbZonal,descripcionZonal, abreviatura){
    var obj=new Object();
    obj.idCorrTbZonal=idCorrTbZonal;
    obj.descripcionZonal=descripcionZonal;
    obj.abreviatura=abreviatura;
    cargaDinamicoComercial($("#id_flujo_Mant_Zonal").val(), "accionMantenimientoZonalDetalle", "#div_Mant_Tabla_Zonal",obj);
}