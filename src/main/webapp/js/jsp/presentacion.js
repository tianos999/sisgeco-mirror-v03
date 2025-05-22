function inicia_presentacion(perfilMensajero) {
    $("#tabs-left").tabs();
    var anchotabs = $("#tb_notificaciones_ALENOT").parent().width() - 10;
    jQuery("#tb_alertas_ALENOT").jqGrid({
        datatype: "local",
        height: 'auto',
        width: anchotabs,
        rowNum: 10,
        rowList: [10],
        colNames: ['N\u00B0', 'Descripcion', 'Leido'],
        colModel: [
            {
                name: 'num_servicio',
                index: 'num_servicio',
                width: 1, sorttype: 'int',
                align: "center"
            },
            {
                name: 'descripcion',
                index: 'descripcion',
                width: 8,
                align: "left"
            },
            {
                name: 'Leido',
                index: 'boton',
                width: 1,
                align: "center"
            }
        ],
        viewrecords: true,
        loadtext: 'CARGANDO ALERTAS ...',
        emptyrecords: 'NO HAY ALERTAS',
        caption: "ALERTAS DE SUCESOS",
        hidegrid: false
    });
    jQuery("#tb_notificaciones_ALENOT").jqGrid({
        datatype: "local",
        height: '500',
        width: anchotabs,
        colNames: ['N\u00B0', 'Descripcion', 'Leido'],
        colModel: [
            {
                name: 'id',
                index: 'id',
                width: 1,
                align: "center"
            },
            {
                name: 'mensaje',
                index: 'mensaje',
                width: 8,
                align: "left"
            },
            {
                name: 'estado_pendiente_lectura',
                index: 'boton',
                width: 1,
                align: "center"
            }
        ],
        viewrecords: true,
        loadtext: 'CARGANDO NOTIFICACIONES ...',
        emptyrecords: 'NO HAY NOTIFICACIONES',
        caption: "NOTIFICACIONES DE SISTEMA",
        hidegrid: false,
        scrollerbar:true,
        pager:"p_tb_notificaciones_ALENOT"
    });
    jQuery("#tb_mensajes_ALENOT").jqGrid({
        datatype: "local",
        height: '500',
        width: anchotabs,
        colNames: ['Dia', 'Hora', 'Remitente', 'Mensaje', 'Leido', 'Resp'],
        colModel: [
            {
                name: 'dia',
                index: 'dia',
                width: 2,
                align: "center"
            },
            {
                name: 'hora',
                index: 'hora',
                width: 2,
                align: "center"
            },
            {
                name: 'nombre_usuario_origen',
                index: 'num_servicio',
                width: 3,
                align: "center"
            },
            {
                name: 'mensaje',
                index: 'descripcion',
                width: 8,
                align: "left"
            },
            {
                name: 'estado_pendiente_lectura',
                index: 'boton',
                width: 1,
                align: "center"
            },
            {
                name: 'respuesta',
                index: 'respuesta',
                width: 1,
                align: "center"
            }
        ],
        viewrecords: true,
        loadtext: 'CARGANDO MENSAJES ...',
        emptyrecords: 'NO HAY MENSAJES',
        caption: "MENSAJES DE OTROS USUARIOS",
        hidegrid: false,
        scrollerbar:true,
        pager:"p_tb_mensajes_ALENOT"
    });
    $("#gview_tb_alertas_ALENOT").children(".ui-jqgrid-titlebar").css("background", "#CC3300");
    $("#gview_tb_notificaciones_ALENOT").children(".ui-jqgrid-titlebar").css("background", "#669966");
    $("#gview_tb_mensajes_ALENOT").children(".ui-jqgrid-titlebar").css("background", "steelblue");
    
    if(!perfilMensajero){
        $('#tb_mensajes_ALENOT').hideCol('respuesta');
    }
}