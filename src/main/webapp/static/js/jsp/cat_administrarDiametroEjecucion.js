function inicializar_cat_administrarDiametroEjecucion(){
    ajaxGeneral("buscarTodosDiametrosEjecutores.htm",{}, function(){
        setMensaje("#mensajeADE","BUSCANDO...",1);        
    }, function(datare){
        var datar =JSON.parse(datare);
        cargarTablaDiametEjec(datar);
    }, function(){}, function(){});
}


function cargarTablaDiametEjec(datar){
    jQuery("#listAdDiamEjec").jqGrid({
        data: datar,
        datatype: "local",
        height: 'auto',
        rowNum: 15,
        rowList: [15],
        
        colNames:['Id','Provincia', 'Distrito','Tipo Conex','Diametro', 'Fec. Asign','Responsable','Estado', 'Fec. Cese'],
        colModel:[

        {
            name:'num_diam_ejec',
            index:'num_diam_ejec', 
            width:80,
            align:'center'
        },

        {
            name:'provincia',
            index:'provincia', 
            width:280
        },

        {
            name:'distrito',
            index:'distrito', 
            width:300
        },

        {
            name:'tipo_conex',
            index:'tipo_conex', 
            width:300
        },

        {
            name:'diametro',
            index:'diametro', 
            width:300
        },

        {
            name:'fecha_desig',
            index:'fecha_desig', 
            width:300
        },

        {
            name:'responsable',
            index:'responsable', 
            width:300
        },

        {
            name:'estad',
            index:'estad', 
            width:300
        },

        {
            name:'fechacese',
            index:'fechacese', 
            width:300
        }

        ],
        pager: "#plistAdDiamEjec",
        viewrecords: true,
        sortname: 'num_diam_ejec',
        groupingView : {
            groupField : ['num_diam_ejec']
        },
        caption: "MANTENIMIENTO DE TABLAS"
    });     
    $.addFuncBuscar("#listAdDiamEjec");
    $("#listAdDiamEjec")[0].triggerToolbar();
    $.addBtnImprimir("#listAdDiamEjec");
}