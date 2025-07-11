

function inicializar_ger_mantenimientoJefeZonal(){
    $("#btnNuevoJefeZonal").click(function(){
        cargaDinamicoComercial($("#id_flujo_Mant_Jefe_Zonal").val(), "accionMantenimientoJefeZonalDetalle", "#div_Mant_Tabla_JefeZonal", 
        {idCorrTbZonalJefe:null}
    );
    });
}

function after_ready_ger_mantenimientoJefeZonal(){
    $("#btnNuevoJefeZonal").button();
    estilizaBoton("#btnNuevoJefeZonal",BTN.NUEVO);
    crearTablaJefeZonal("#listJefeZonal_Ger","#plistJefeZonal_Ger");
}
function crearTablaJefeZonal(tabla, pie){
    var c = ['ID','ID JEFE ZONAL','ID ZONAL','ZONAL','JEFE',"DNI","FECHA REGISTRO","ACTIVO"];
    var cm = [
    {
        name:'id',
        index:'id',
        width:3,
        align:'center',        
        hidden:true
    },
    {
        name:'idJefeZonal',
        index:'idJefeZonal',
        width:3,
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
        name:'jefe',
        index:'jefe', 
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
        caption: 'JEFES ZONALES',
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
    $(tabla).jqGrid('sortGrid', 'idJefeZonal', true, 'asc');
    $.addBtnImprimir(tabla);
//    $.addFuncBuscar(tabla);
}

function cargarVentAdminJefeZonal(idCorrTbZonalJefe,idCorrZonal,descripcionZonal, usuarioDni, usuarioApellidoPaterno,usuarioApellidoMaterno, usuarioNombres,fechaRegistro, flagActivo, firmaDigital){
    var obj=new Object();
    obj.idCorrTbZonalJefe=idCorrTbZonalJefe;
    obj.idCorrZonal=idCorrZonal;
    obj.descripcionZonal=descripcionZonal;
    obj.usuarioApellidoPaterno=usuarioApellidoPaterno;
    obj.usuarioApellidoMaterno=usuarioApellidoMaterno;
    obj.usuarioNombres=usuarioNombres;
    obj.usuarioDni=usuarioDni;
    obj.fechaRegistro=fechaRegistro;
    obj.flagActivo=flagActivo;
    obj.firmaDigital=firmaDigital;
    cargaDinamicoComercial($("#id_flujo_Mant_Jefe_Zonal").val(), "accionMantenimientoJefeZonalDetalle", "#div_Mant_Tabla_JefeZonal",obj);
}