

function inicializar_ger_mantenimientoCoordinadorComercialZonal(){
    $("#btnNuevoManCooComZonal_Ger").click(function(){
        cargaDinamicoComercial($("#id_flujo_Mant_Coordinador_Comercial_Zonal").val(), "accionMantenimientoCoordinadorComercialZonalDetalle", "#div_Mant_Tabla_CoordinadorComercialZonal", 
        {idCorrTbZonalCoordinadorComercial:null}
    );
    });
}

function after_ready_ger_mantenimientoCoordinadorComercialZonal(){
    $("#btnNuevoManCooComZonal_Ger").button();
    estilizaBoton("#btnNuevoManCooComZonal_Ger",BTN.NUEVO);
    crearTablaCoordinadorComercial("#listCooComZonal_Ger","#plistCooComZonal_Ger");
}
function crearTablaCoordinadorComercial(tabla, pie){
    var c = ['ID','ID COORDINADOR COMERCIAL','ID ZONAL','ZONAL','COORDINADOR COMERCIAL',"DNI","FECHA REGISTRO","ACTIVO"];
    var cm = [
    {
        name:'id',
        index:'id',
        width:3,
        align:'center', 
        hidden:true
    },
    {
        name:'idCoordinadorComercialZonal',
        index:'idCoordinadorComercialZonal',        
        width:3,
        sorttype:'int',
        align:'center'
    },
    {
        name:'idZonal',
        index:'idZonal', 
        width:2,
        align:'center',
        hidden:true
    },
    {
        name: 'zonal',
        index: 'zonal',
        width: 8,
        align: 'center'
        
    },
    {
        name:'coordinadorComercial',
        index:'coordinadorComercial', 
        align:'center',
        width:8
    },
    {
        name:'usuarioDni',
        index:'usuarioDni',
        align:'center',
        width:3
        
    },
    {
        name:'fechaRegistro',
        index:'fechaRegistro',
        align:'center',
        hidden:true,
        width:4
    },    
    {
        name:'activo',
        index:'activo',
        align:'center',
        width:2
    }
    ];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:700,
        caption: 'COORDINADORES COMERCIALES',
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
        sortname:'idCoordinadorComercialZonal',
        sortorder:'desc',
        multiselect:false        
    });
    $(tabla).trigger('reloadGrid');
    //$(tabla).jqGrid('sortGrid', 'idCoordinadorComercialZonal', true, 'asc');    
    $.addBtnImprimir(tabla);
//    $.addFuncBuscar(tabla);
}

function cargarVentAdminCoordinadorComercialZonal(idCorrTbZonalCoordinadorComercial,idCorrZonal,descripcionZonal, usuarioDni, usuarioApellidoPaterno,usuarioApellidoMaterno, usuarioNombres,fechaRegistro, flagActivo, firmaDigital){
    var obj=new Object();
    obj.idCorrTbZonalCoordinadorComercial=idCorrTbZonalCoordinadorComercial;
    obj.idCorrZonal=idCorrZonal;
    obj.descripcionZonal=descripcionZonal;
    obj.usuarioApellidoPaterno=usuarioApellidoPaterno;
    obj.usuarioApellidoMaterno=usuarioApellidoMaterno;
    obj.usuarioNombres=usuarioNombres;
    obj.usuarioDni=usuarioDni;
    obj.fechaRegistro=fechaRegistro;
    obj.flagActivo=flagActivo;
    obj.flagActivo=flagActivo;
    obj.firmaDigital=firmaDigital;    
    cargaDinamicoComercial($("#id_flujo_Mant_Coordinador_Comercial_Zonal").val(), "accionMantenimientoCoordinadorComercialZonalDetalle", "#div_Mant_Tabla_CoordinadorComercialZonal",obj);
}