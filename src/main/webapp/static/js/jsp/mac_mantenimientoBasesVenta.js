/* 
 * @autor pk
 */
function inicializar_mac_mantenimientoBaseVenta(){
    $("#btnNuevaBaseMBV_Mac").button();
    estilizaBoton("#btnNuevoBaseMBV_Mac", BTN.NUEVO);    
    $("#btnNuevaBaseMBV_Mac").click(function(){
        cargaDinamicoComercial($("#idFlujoMBV_Mac").val(), "accionNuevoBase", "#divPadreBaseMBV_Mac");                    
    });
}
function editarBaseMBV_Mac(idCorrBase){               
    cargaDinamicoComercial($("#idFlujoMBV_Mac").val(),'accionEdicionBase','#divPadreBaseMBV_Mac',{
        idBase:idCorrBase
    });
}
    
function crearTablaBaseMBV_Mac(tabla, pie){
    var c = ['ID','ID BASE','DESCRIPCION','COSTO', 'HABILITADO'];
    var cm = [{
        name:'id',
        index:'id',
        width:3,
        align:'center',
        hidden:true
       
    },{
        name:'id_btn',
        index:'id_btn',
        width:1,
        align:'left',
        sorttype: 'int'
        
    },{
        name:'descripcion',
        index:'descripcion',
        width:8,
        align:'center'
    },
    {
        name:'precio',
        index:'precio',
        width:2,
        align:'center'
    },{
        name:'flag_habilitado',
        index:'flag_habilitado',
        width:1,
        align:'left'
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:650,
        caption: 'BASES EN VENTA',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        sortname:'id',
        hidegrid: false,
        pager: pie
    })
    $(tabla).navGrid(pie, {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addFuncBuscar(tabla);           
    $(tabla).trigger('reloadGrid');
    $(tabla)[0].triggerToolbar();
    $.addBtnImprimir(tabla);
}
