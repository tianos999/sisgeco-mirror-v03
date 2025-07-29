/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var arrayTipoNotificacionesNPCU_Seg = [];
function iniciaNotificacionesDeCorreo() {
    $("#btnBusUsuarioNPCU_Seg").button();
    estilizaBoton("#btnBusUsuarioNPCU_Seg", BTN.BUSCAR);
    $("#btnAsignarUsuarioNPCU_Seg").button();
    $("#btnGuardarNotificacionesNPCU_Seg").button();
    $(".btnx120g").button();
    estilizaBoton("#btnAsignarUsuarioNPCU_Seg", BTN.AGREGAR);
    estilizaBoton("#btnGuardarNotificacionesNPCU_Seg", BTN.GUARDAR);
    estilizaBoton(".btnx120g", BTN.ELIMINAR);
    saltoSiguiente("#txtIdUsuarioNPCU_Seg", "#btnBusUsuarioNPCU_Seg");
    saltoSiguiente("#idTipoNotificacionNPCU_Seg", "#observacionNPCU_Seg");
    saltoSiguiente("#observacionNPCU_Seg", "#btnAsignarUsuarioNPCU_Seg");
    inicializaComponentesNotificacionesDeCorreo();
    crearTablaNPCU_Seg();
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarNotificaciones_NPCU_Seg", null,
            function () {
                guardarNotificacionDeCorreoaUsuario();
            },
            null,
            "&#191;Seguro que desea guardar las notificaciones a Usuario?");
    adcoui("#btnAsignarUsuarioNPCU_Seg", false);
    adcoui("#btnGuardarNotificacionesNPCU_Seg", false);

}
function crearTablaNPCU_Seg() {
    $("#tablaNPCU_Seg").jqGrid({
        datatype: "local",
        height: 'auto',
        width: '650',
        rowNum: 15,
        rowList: [15],
        colNames: ['ID TIPO NOTIFIC.', 'DESCRIPCI&Oacute;N', 'OBSERVACI&Oacute;N', 'ELIMINAR'],
        colModel: [
            {
                name: 'idTipoNotificacion',
                index: 'idTipoNotificacion',
                width: 100,
                search: false,
                align: 'center'
            },
            {
                name: 'descripcion',
                index: 'descripcion',
                width: 250,
                align: 'left',
                search: true
            },
            {
                name: 'observacion',
                index: 'observacion',
                width: 200,
                align: 'center'
            },
            {
                name: 'opcion',
                index: 'opcion',
                width: 100,
                align: 'center'
            }
        ],
        pager: "#pTablaNPCU_Seg",
        viewrecords: true,
        sortname: 'idTipoNotificacion',
        caption: "TIPO DE NOTIFICIACIONES ASIGNADAS A USUARIO"
    });
    $.addBtnImprimir("#tablaNPCU_Seg");
    // $.addFuncBuscar("#tablaNPCU_Seg");
}
function inicializaComponentesNotificacionesDeCorreo() {

    $("#btnBusUsuarioNPCU_Seg").click(function () {
        if ($.trim($("#txtIdUsuarioNPCU_Seg").val()).length < 0) {
            setMensaje("#mensaje_NPCU", "INGRESE ID DE USUARIO", 1);
        }
        else {
            buscarUsuarioNPCU_SEG();
        }
    });

    $("#btnAsignarUsuarioNPCU_Seg").click(function () {
        if ($.trim($("#txtIdUsuarioNPCU_Seg").val()).length == 0) {
            setMensaje("#mensaje_NPCU", "INGRESE ID DE USUARIO", 3);
        }
        else {
            if ($.trim($("#idTipoNotificacionNPCU_Seg").val()).length == 0) {
                setMensaje("#mensaje_NPCU", "SELECCIONE UN TIPO DE NOTIFICACI&Oacute;N PARA AGREGAR A LA LISTA", 3);
            }
            else {
                agregarTipoNotificacionNPCU_Seg();
                //asignaRoles();
            }
        }
    });
    $("#btnGuardarNotificacionesNPCU_Seg").click(function () {
        $("#dialog-ConfirmaGuardarNotificaciones_NPCU_Seg").dialog("open");
    });
    $("#txtIdUsuarioNPCU_Seg").focus();
}
function agregarTipoNotificacionNPCU_Seg() {
    var idTipoNotificacion = $("#idTipoNotificacionNPCU_Seg").val();
    var descTipoNotificacionNPCU_Seg = $("#descTipoNotificacionNPCU_Seg").val();
    var observacionNPCU_Seg = $("#observacionNPCU_Seg").val();
    if (buscarElementoEnTablaNPCU_Seg(idTipoNotificacion) == -1) {
        //
        var dataGrid = $("#tablaNPCU_Seg").getGridParam('data');
        var data_de_grid = [];
        for (var i in dataGrid) {
            var obj = new Object();
            obj.idTipoNotificacion = dataGrid[i].idTipoNotificacion;
            obj.descripcion = dataGrid[i].descripcion;
            obj.opcion = dataGrid[i].opcion;
            obj.observacion = dataGrid[i].observacion;
            data_de_grid.push(obj);
        }
        var objnew = new Object();
        objnew.idTipoNotificacion = idTipoNotificacion;
        objnew.descripcion = descTipoNotificacionNPCU_Seg;
        objnew.opcion = '<button onclick="quitarTipoNotificacionNPCU_Seg(' + idTipoNotificacion + ');" class="btnx120g">QUITAR</button>';
        objnew.observacion = observacionNPCU_Seg;
        data_de_grid.push(objnew);
        arrayTipoNotificacionesNPCU_Seg = data_de_grid.slice(0);
        $("#tablaNPCU_Seg").clearGridData();
        $("#tablaNPCU_Seg").setDataJQrid(data_de_grid);
        $("#tablaNPCU_Seg").trigger('reloadGrid');
        $(".btnx120g").button();
        estilizaBoton(".btnx120g", BTN.ELIMINAR);

        setMensaje("#mensaje_NPCU", "SE AGREG&Oacute; EL TIPO DE NOTIFICACI&Oacute;N " + idTipoNotificacion + " A LA LISTA DE NOTIFICACIONES", 1);
        //
    } else {
        setMensaje("#mensaje_NPCU", "YA AGREG&Oacute; EL TIPO DE NOTIFICACI&Oacute;N " + idTipoNotificacion + " A LA LISTA DE NOTIFICACIONES", 3);
    }
}
function quitarTipoNotificacionNPCU_Seg(idNotificacion) {
    arrayTipoNotificacionesNPCU_Seg.splice(buscarElementoEnTablaNPCU_Seg(idNotificacion), 1);
    $("#tablaNPCU_Seg").clearGridData();
    $("#tablaNPCU_Seg").setDataJQrid(arrayTipoNotificacionesNPCU_Seg);
    $("#tablaNPCU_Seg").trigger('reloadGrid');
    $(".btnx120g").button();
    estilizaBoton(".btnx120g", BTN.ELIMINAR);
}

//si no lo encuestra devuelve null, si lo encuentra devuelve el indice del array
function buscarElementoEnTablaNPCU_Seg(id_elemento) {
    var dataGrid = $("#tablaNPCU_Seg").getGridParam('data');
    var indice = -1;
    for (var i in dataGrid) {
        if (dataGrid[i].idTipoNotificacion == id_elemento) {
            indice = i;
            break;
        }
    }
    return indice;
}

//function para guardar notificaciones
function guardarNotificacionDeCorreoaUsuario() {
    var data = new Object();
    data.idUsuario = $("#txtIdUsuarioNPCU_Seg").val();
    data.listaNotificaciones = JSON.stringify(arrayTipoNotificacionesNPCU_Seg);

    ajaxGeneral("guardarTipoNotificacionesaUsuario.htm", data, function () {
        setMensaje("#mensaje_NPCU", "GUARDANDO NOTIFICACIONES A USUARIO", 1);
        adcoui("#btnBusUsuarioNPCU_Seg", false);
        adcoui("#btnGuardarNotificacionesNPCU_Seg", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            setMensaje("#mensaje_NPCU", mensaje, 2);
            //deshailitar botones
            adcoui("#btnAsignarUsuarioNPCU_Seg", false);
            adcoui("#btnGuardarNotificacionesNPCU_Seg", false);
            limpiarElementosNPCU_Seg();

        }, function (mensaje) {
            setMensaje("#mensaje_NPCU", mensaje, 3);
            $("#idTipoNotificacionNPCU_Seg").focus();
            adcoui("#btnBusUsuarioNPCU_Seg", true);
            adcoui("#btnGuardarNotificacionesNPCU_Seg", true);
        }, function (mensaje) {
            setMensaje("#mensaje_NPCU", mensaje, 4);
            adcoui("#btnBusUsuarioNPCU_Seg", true);
            adcoui("#btnGuardarNotificacionesNPCU_Seg", true);
        })
    }, function () {
    }, function () {
        $("#txtIdUsuarioNPCU_Seg").focus();
    })
}
//function para obtener notificaciones de correo de usuario

function cargarNotificacionesDeCorreoByIdUsuario(idUsuario) {
    var data = new Object();
    data.idUsuario = idUsuario;

    ajaxGeneral("obtenerNotificacionDeCorreoByIdUsuario.htm", data, function () {
        setMensaje("#mensaje_NPCU", "CARGANDO NOTIFICACIONES DE USUARIO " + idUsuario + "...", 1);
        $("#tablaNPCU_Seg").clearGridData();
        arrayTipoNotificacionesNPCU_Seg = [];
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            setMensaje("#mensaje_NPCU", mensaje, 1);
            //deshailitar botones
            if (data != "") {
                var datajson = JSON.parse(data);
                llenarTablaNotificacionesAsignadas_NPCU_Seg(datajson);
            }
        }, function (mensaje) {
            setMensaje("#mensaje_NPCU", mensaje, 3);
            $("#idTipoNotificacionNPCU_Seg").focus();
        }, function (mensaje) {
            setMensaje("#mensaje_NPCU", mensaje, 4);
        })
    }, function () {
    }, function () {
        $("#txtIdUsuarioNPCU_Seg").focus();
    })
}
function llenarTablaNotificacionesAsignadas_NPCU_Seg(data) {
    $("#tablaNPCU_Seg").clearGridData();
    for (var i in data) {
        if (data[i].observacion == undefined) {
            data[i].observacion = "";
        }
        data[i].descripcion = buscarDescripcionDeListaById(listaTipoNotificaciones, data[i].idTipoNotificacion);
        data[i].opcion = '<button onclick="quitarTipoNotificacionNPCU_Seg(' + data[i].idTipoNotificacion + ');" class="btnEliminarNPCU_Seg"><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>';
    }
    arrayTipoNotificacionesNPCU_Seg = data.slice(0);
    $("#tablaNPCU_Seg").jqGrid('setGridParam', {
        data: data
    });
    $("#tablaNPCU_Seg").trigger('reloadGrid');
    $(".btnEliminarNPCU_Seg").button();
    // estilizaBoton(".btnEliminarNPCU_Seg", BTN.EDITAR);
}

function buscarUsuarioNPCU_SEG() {
    var data = new Object();
    data.idUsuario = $("#txtIdUsuarioNPCU_Seg").val().toUpperCase();
    ajaxGeneral("buscarUsuario.htm", data, function () {
        setMensaje("#mensaje_NPCU", "BUSCANDO USUARIO", 1);
        adco("#btnAsignarUsuarioNPCU_Seg", false);
        adcoui("#btnBusUsuarioNPCU_Seg", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            var dataJSON = JSON.parse(data);
            $("#txtNombreUsuarioNPCU_Seg").val(dataJSON.usuario);
            if (dataJSON.flagHabilitado == true) {
                adcoui("#btnAsignarUsuarioNPCU_Seg", true);
                setMensaje("#mensaje_NPCU", mensaje, 1);
                llenaListaTipoNotificaciones_NPCU_SEG();
                cargarNotificacionesDeCorreoByIdUsuario($("#txtIdUsuarioNPCU_Seg").val());
                setTimeout(function () {
                    $("#idTipoNotificacionNPCU_Seg").focus();
                }, 150);
                adcoui("#btnGuardarNotificacionesNPCU_Seg", true);
            } else {
                setMensaje("#mensaje_NPCU", "USUARIO NO TIENE ESTADO HABILITADO", 3);
                adcoui("#btnAsignarUsuarioNPCU_Seg", false);
                $("#txtIdUsuarioNPCU_Seg").focus();
            }
            adcoui("#btnBusUsuarioNPCU_Seg", true);
        }, function (mensaje) {
            setMensaje("#mensaje_NPCU", mensaje, 3);
            $("#txtIdUsuarioNPCU_Seg").focus();
            $("#txtNombreUsuarioNPCU_Seg").val("");
            limpiarElementosNPCU_Seg();
            $("#tablaNPCU_Seg").clearGridData();
            arrayTipoNotificacionesNPCU_Seg = [];
            adcoui("#btnBusUsuarioNPCU_Seg", true);
        });
    }, function (mensaje) {
        setMensaje("#mensaje_NPCU", mensaje, 4);
        $("#txtNombreUsuarioNPCU_Seg").val("");
        limpiarElementosNPCU_Seg();
        $("#tablaNPCU_Seg").clearGridData();
        arrayTipoNotificacionesNPCU_Seg = [];
        adcoui("#btnBusUsuarioNPCU_Seg", true);
    }, function () {
    })
}
function limpiarElementosNPCU_Seg() {
    $("#idTipoNotificacionNPCU_Seg").val("");
    $("#descTipoNotificacionNPCU_Seg").val("");
    $("#observacionNPCU_Seg").val("");
}
function llenaListaTipoNotificaciones_NPCU_SEG() {
    cargaDataAutoComp(listaTipoNotificaciones, "#idTipoNotificacionNPCU_Seg", "#descTipoNotificacionNPCU_Seg", "#btnAsignarUsuarioNPCU_Seg", function () {
        $("#observacionNPCU_Seg").val("");
        $("#observacionNPCU_Seg").focus();
    }, null, "9024");
}