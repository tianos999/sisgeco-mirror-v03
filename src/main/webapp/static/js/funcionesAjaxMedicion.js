//FUNCIONES AJAX MAIN
function crearTablaLCM_Med(tabla, pie){
    var c = ['NUM HISTO','RUTA','SUMINISTRO','COD CATASTRAL','MEDIDOR','FECHA LECTURA','COD. CRITICA','COD. OBSERV','LECTURA ','NUEVA LECTURA'];
    var cm = [
    {
        name:'numHisto',
        index:'numHisto', 
        width:60,
        align:'center',sorttype:"int",
        search:false
    },
    {
        name:'ruta',
        index:'ruta', sorttype:"int",
        width:60,
        align:'center'        
    },
    {
        name:'numInscripcion',
        index:'numInscripcion', sorttype:"int",
        width:120,
        align:'center'
    },

    {
        name:'codCatastral',
        index:'codCatastral', 
        width:120
    },

    {
        name:'codMedidor',
        index:'codMedidor', 
        width:120
    },
    {
        name:'fechaLectura',
        index:'fechaLectura', 
        width:120
    },
    {
        name:'codCritica',sorttype:"int",
        index:'codCritica', 
        width:100
    },
    {
        name:'codObservacion',
        index:'codObservacion', sorttype:"int",
        width:100
    },

    {
        name:'lecturaCritica',sorttype:"int",
        index:'lecturaCritica', 
        width:100
    },

    {
        name:'lecturaNeo',sorttype:"int",
        index:'lecturaNeo', 
        width:100
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:740,
        caption: 'LECTURAS LE&Iacute;DAS',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        sortname: 'numHisto',
        
        pager: pie
    });
    $.addFuncBuscar(tabla);    
    $(tabla)[0].triggerToolbar();  
    $(tabla).trigger('reloadGrid');   
    $.addBtnImprimir(tabla);
}



