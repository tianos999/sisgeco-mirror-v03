/* 
 * @autor pk
 */
function inicializar_cat_mantenimiento_ciclos(usuarioProvincia,usuarioDistrito){
    $("#btnNuevoCicloMCi_Cat").click(function(){
        var data = new Object();
        var id_provincia=usuarioProvincia;
        var id_distrito=usuarioDistrito;        
        data.idProvincia = id_provincia;
        data.idDistrito = id_distrito;
        cargaDinamicoComercial($("#id_flujo_Mant_Ciclo").val(),"cargarAdminCiclo","#div_Mant_Tabla_Ciclo",data);
    });
}
function after_ready_cat_mantenimiento_ciclos(){
    $("#btnNuevoCicloMCi_Cat").button();
    estilizaBoton("#btnNuevoCicloMCi_Cat", BTN.NUEVO);
    crearTablaCiclo_Cat("#tablaCicloMCi_Cat","#ptablaCicloMCi_Cat");        
}
function cargarVentAdminCiclo(idCiclo,descCiclo,idProvi,idDistri,vigente ){        
    var data = new Object();
    data.idCiclo = idCiclo;
    data.idProvincia = idProvi;
    data.idDistrito = idDistri;
    data.descriCiclo = descCiclo;
    data.vigente = vigente;
    cargaDinamicoComercial($("#id_flujo_Mant_Ciclo").val(),"cargarAdminCiclo","#div_Mant_Tabla_Ciclo",data);        
}

function crearTablaCiclo_Cat(tabla, pie){
    var c = ['ID','NUM CICLO','DESCRIPCI&Oacute;N','LUGAR'];
    var cm = [
    {
        name:'id',
        index:'id',
        width:3,
        align:'center', 
        hidden:true
    },

    {
        name:'idCiclo',
        index:'idCiclo',
        width:3,
        align:'center'
    },

    {
        name:'descripcion',
        index:'descripcion',
        width:4,
        align:'center'
    },

    {
        name:'lugar',
        index:'lugar',
        width:3,
        align:'center'
    }
    ];
    
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:650,
        caption: 'CICLOS',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 15, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        sortname: 'id',
        hidegrid: false,
        pager: pie
    });
    $(tabla).trigger('reloadGrid'); 
    $.addBtnImprimir(tabla);        
}
