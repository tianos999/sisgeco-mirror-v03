//var relojMensajes, relojAlertas, relojNotificaciones;
//function iniciaRelojes() {
//    iniciaRelojMensajes(T_ESPERA_MSJ);
//    iniciaRelojNotificaciones(T_ESPERA_MSJ);
//}
//
//function iniciaRelojMensajes(delay) {
//    relojMensajes = setInterval(function() {
//        cargarMensajesUsuario();
//    }, delay);
//}
//function iniciaRelojAlertas(delay) {
//    relojAlertas = setInterval(function() {
//
//    }, delay);
//}
//function iniciaRelojNotificaciones(delay) {
//    relojNotificaciones = setInterval(function() {
//        cargarNotificacionesUsuario();
//    }, delay);
//}
//
//function cargarNotificacionesUsuario() {
//    ajaxGeneral("cargarNotificacionesUsuario.htm", {},
//            function() {
//            },
//            function(data) {
//                var data1 = JSON.parse(data);
//                var data2 = JSON.parse(data1.data);
//                for (var i in data2) {
//                    if (i === 0) {
//                        data2[i].id = '<strong>' + data2[i].id_usuario_origen + '</strong>';
//                        data2[i].mensaje = '<strong>' + data2[i].mensaje + '</strong>';
//                    }
//                    data2[i].estado_pendiente_lectura = '<button type="button" style="vertical-align: middle;width:30px;" onclick="marcarNotificacionLeida(this,' + data2[i].id + ');"  ><img alt=""  src="imagenes/delete_icon.png" /></button>';
//                }
//                var mcp = jQuery("#tb_notificaciones_ALENOT").jqGrid('getGridParam', 'records');
//                $("#tb_notificaciones_ALENOT").clearGridData();
//                $("#tb_notificaciones_ALENOT").jqGrid('setGridParam', {
//                    data: data2
//                });
//                $("#tb_notificaciones_ALENOT").trigger('reloadGrid');
//                jQuery("#tb_notificaciones_ALENOT").setSelection($("#tb_notificaciones_ALENOT").getDataIDs()[0], true);
//                if (mcp != data2.length && data2.length !== 0) {
//                    $("#tabs_procesos").tabs("option", "selected", 0);
//                }
//            }, function() {
//    }, function() {
//    }, true);
//}
//
//function cargarMensajesUsuario() {
//    ajaxGeneral("cargarMensajesUsuario.htm", {},
//            function() {
//            },
//            function(data) {
//                var data1 = JSON.parse(data);
//                var data2 = JSON.parse(data1.data);
//                for (var i in data2) {
//                    if (i === 0) {
//                        data2[i].dia = '<strong>' + data2[i].dia + '</strong>';
//                        data2[i].hora = '<strong>' + data2[i].hora + '</strong>';
//                        data2[i].id_usuario_origen = '<strong>' + data2[i].id_usuario_origen + '</strong>';
//                        data2[i].mensaje = '<strong>' + data2[i].mensaje + '</strong>';
//                    }
//                    data2[i].estado_pendiente_lectura = '<button type="button" style="vertical-align: middle;width:30px;" onclick="marcarMensajeLeido(this,' + data2[i].id + ');"  ><img alt=""  src="imagenes/delete_icon.png" /></button>';
//                }
//                var mcp = jQuery("#tb_mensajes_ALENOT").jqGrid('getGridParam', 'records');
//                $("#tb_mensajes_ALENOT").clearGridData();
//                $("#tb_mensajes_ALENOT").jqGrid('setGridParam', {
//                    data: data2
//                });
//                $("#tb_mensajes_ALENOT").trigger('reloadGrid');
//                jQuery("#tb_mensajes_ALENOT").setSelection($("#tb_mensajes_ALENOT").getDataIDs()[0], true);
//                if (mcp != data2.length && data2.length !== 0) {
//                    $("#tabs_procesos").tabs("option", "selected", 0);
//                }
//            }, function() {
//    }, function() {
//    }, true);
//}

var usuarioMsjRpta = null;

function responderMensaje(idUsuario) {
    var titulo = 'ENVIAR MENSAJE A USUARIO';
    usuarioMsjRpta = idUsuario;
    if (!crearTabNuevo('accionEnviarMensajeUsuario', titulo)) {
        var arr = $("a:contains(" + titulo + ")");        
        if (arr !== undefined && arr !== null && arr.length !== 0) {
            $(arr[0]).click();
            $("#txtDNI_ALEENVMEN").val(idUsuario);
            $("#txtDNI_ALEENVMEN").autocomplete("search", idUsuario);
            usuarioMsjRpta = null;
        }

    }
}

function marcarMensajeLeido(boton, id) {
//    var fila = $(boton).parent().parent();
//    if (fila.parent().children("tr").length == 2) {
//        var tabs = $("#tabs-left ul li a").tabs();
//        $(tabs).each(function(a, b) {
//            if (a === 1)
//                $(b).text("Mensajes(0)");
//        });
//    }
//    fila.remove();
    ajaxGeneral("marcarMensajeLeido.htm",
            {
                id_mensaje: id
            },
    function() {
        $('#tb_mensajes_ALENOT').jqGrid('delRowData',id);
        $("#tb_mensajes_ALENOT").trigger('reloadGrid');
        var mcp = jQuery("#tb_mensajes_ALENOT").jqGrid('getGridParam', 'records');
        var tabs = $("#tabs-left ul li a").tabs();
        $(tabs).each(function(a, b) {
            if (a === 1)
                $(b).text("Mensajes(" + mcp + ")");
        });
    },
            function(data) {

            }, function() {
    }, function() {
    }, true);
}

function marcarNotificacionLeida(boton, id) {
    ajaxGeneral("marcarNotificacionLeida.htm",
            {
                id_mensaje: id
            },
    function() {
        $('#tb_notificaciones_ALENOT').jqGrid('delRowData',id);
        $("#tb_notificaciones_ALENOT").trigger('reloadGrid');
        var mcp = jQuery("#tb_notificaciones_ALENOT").jqGrid('getGridParam', 'records');
        var tabs = $("#tabs-left ul li a").tabs();
        $(tabs).each(function(a, b) {
            if (a === 0)
                $(b).text("Notificaciones(" + mcp + ")");
        });
    },
            function(data) {

            }, function() {
    }, function() {
    }, true);
}

function cargarMensajesUsuarioWS(data1) {
//    var data1 = JSON.parse(data);
    var data2 = JSON.parse(data1.data);
    for (var i in data2) {
        if (i === 0) {
            data2[i].dia = '<strong>' + data2[i].dia + '</strong>';
            data2[i].hora = '<strong>' + data2[i].hora + '</strong>';
            data2[i].nombre_usuario_origen = '<strong>' + data2[i].nombre_usuario_origen + '</strong>';
            data2[i].mensaje = '<strong>' + data2[i].mensaje + '</strong>';
        }

        data2[i].respuesta = '<button type="button" style="vertical-align: middle;width:30px;" onclick="responderMensaje(\'' + data2[i].id_usuario_origen + '\');"  ><img alt=""  src="resources/imagenes/page-next.png" /></button>';
        data2[i].estado_pendiente_lectura = '<button type="button" style="vertical-align: middle;width:30px;" onclick="marcarMensajeLeido(this,' + data2[i].id + ');"  ><img alt=""  src="imagenes/delete_icon.png" /></button>';
    }
    var mcp = jQuery("#tb_mensajes_ALENOT").jqGrid('getGridParam', 'records');
    $("#tb_mensajes_ALENOT").clearGridData();
    $("#tb_mensajes_ALENOT").jqGrid('setGridParam', {
        data: data2
    });
    $("#tb_mensajes_ALENOT").trigger('reloadGrid');
    jQuery("#tb_mensajes_ALENOT").setSelection($("#tb_mensajes_ALENOT").getDataIDs()[0], true);
    if (mcp != data2.length && data2.length !== 0) {
        $("#tabs_procesos").tabs("option", "selected", 0);
        var tabs = $("#tabs-left ul li a").tabs();
        $(tabs).each(function(a, b) {
            if (a === 1)
                $(b).text("Mensajes(" + data2.length + ")");
        });
    }
}

function cargarNotificacionesUsuarioWS(data1) {
//    var data1 = JSON.parse(data);
    var data2 = JSON.parse(data1.data);
    for (var i in data2) {
        if (i === 0) {
            data2[i].id = '<strong>' + data2[i].id_usuario_origen + '</strong>';
            data2[i].mensaje = '<strong>' + data2[i].mensaje + '</strong>';
        }
        data2[i].estado_pendiente_lectura = '<button type="button" style="vertical-align: middle;width:30px;" onclick="marcarNotificacionLeida(this,' + data2[i].id + ');"  ><img alt=""  src="imagenes/delete_icon.png" /></button>';
    }
    var mcp = jQuery("#tb_notificaciones_ALENOT").jqGrid('getGridParam', 'records');
    $("#tb_notificaciones_ALENOT").clearGridData();
    $("#tb_notificaciones_ALENOT").jqGrid('setGridParam', {
        data: data2
    });
    $("#tb_notificaciones_ALENOT").trigger('reloadGrid');
    jQuery("#tb_notificaciones_ALENOT").setSelection($("#tb_notificaciones_ALENOT").getDataIDs()[0], true);
    if (mcp != data2.length && data2.length !== 0) {
        $("#tabs_procesos").tabs("option", "selected", 0);
        var tabs = $("#tabs-left ul li a").tabs();
        $(tabs).each(function(a, b) {
            if (a === 0)
                $(b).text("Notificaciones(" + data2.length + ")");
        });
    }
}
