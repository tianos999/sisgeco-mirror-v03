/* 
 * @autor pk
 */
function inicializar_mac_mantenimientoPozoAgua(){
    $("#btnNuevoSectorMMPA_Mac").button();
    estilizaBoton("#btnNuevoSectorMMPA_Mac", BTN.NUEVO);    
    $("#btnNuevoSectorMMPA_Mac").click(function(){
        cargaDinamicoComercial($("#idFlujoMMPA_Mac").val(), "accionNuevoPozo", "#divPadreSectorMMPA_Mac");                    
    });
}
function editarPozoMMPA_Mac( idProvincia, idDistrito,idCorrPozo){               
    cargaDinamicoComercial($("#idFlujoMMPA_Mac").val(),'accionEditarPozo','#divPadreSectorMMPA_Mac',{
        idPozo:idCorrPozo, 
        idProvincia:idProvincia, 
        idDistrito:idDistrito
    });
}
    
function crearTablaPozoMMPA_Mac(tabla, pie){
    var c = ['ID','ID POZO','PROVINCIA','DISTRITO', 'DESCRIPCION','ESTADO'];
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
        align:'center',
        sorttype: 'int'
        
    },{
        name:'prov',
        index:'prov',
        width:2,
        align:'center'
    },
    {
        name:'dist',
        index:'dist',
        width:2,
        align:'center'
    },{
        name:'desc',
        index:'desc',
        width:8,
        align:'left'
    },{
        name:'estad',
        index:'estad',
        width:4,
        align:'center'
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:650,
        caption: 'POZOS DE AGUA',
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
