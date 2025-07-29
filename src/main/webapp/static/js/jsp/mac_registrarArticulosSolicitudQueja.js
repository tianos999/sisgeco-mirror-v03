/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */


function inicializa_mac_registrarArticulosSolicitudQueja() {
    $("#btnGuardarSolictudApelacion").button();
    $("#btnRegresarSolictudApelacion").button();
    $("#btnAgregarAQ_Mac").button();
    saltoSiguiente("#txtArticuloASQ_Mac", "#txtEstadoArticuloASQ_Mac");
    saltoSiguiente("#txtEstadoArticuloASQ_Mac", "#txtAreaDescripcionASQ_Mac");
    saltoSiguiente("#txtAreaDescripcionASQ_Mac", "#btnAgregarAQ_Mac");


    $("#btnAgregarAQ_Mac").click(function () {
        agregarDescripcionRASQ_Mac();
    });

    jQuery("#tablaDescripcionRQ_Mac").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit: 'clientArray',
        height: 'auto',
        rownumbers: true,
        width: 650,
        rowNum: 5,
        rowList: [5, 10],
        caption: "LISTA DE ARTICULOS",
        colNames: ['Numero', 'Articulo', 'Estado', 'Descripcion', 'Eliminar'],
        colModel: [
            {
                name: 'id',
                index: 'id',
                width: 50,
                sorttype: "int",
                align: 'center',
                hidden: true
            },
            {
                name: 'articulo',
                index: 'articulo',
                width: 50,
                align: 'left'
            },
            {
                name: 'estado',
                index: 'estado',
                width: 50,
                align: 'left'
            },
            {
                name: 'descripcion',
                index: 'descripcion',
                width: 400,
                align: 'left'
            },
            {
                name: 'eliminar',
                index: 'eliminar',
                width: 50,
                align: 'center'
            }
        ],
        pager: "#ptablaDescripcionRQ_Mac",
        viewrecords: true
    });
    listAllEstadoArticulos_RARQ_Mac();
    cargarEstadosArticulo_RARQ_Mac();
}

function agregarSolicitudApelacion() {

    var articulo = $("#txtArticuloASQ_Mac").val();
    var estado = $("#txtEstadoArticuloASQ_Mac").val();
    var desc = $("#txtAreaDescripcionASQ_Mac").val();
    if (articulo.length == 0) {
        setMensaje("#mensajeCRQ_Mac", "INGRESE ARTICULO", 3);
        $("#txtArticuloASQ_Mac").focus();
        return;
    }
    if (estado.length == 0) {
        setMensaje("#mensajeCRQ_Mac", "SELECCIONE ESTADO ARTICULO", 3);
        $("#txtDescEstadoArticuloASQ_Mac").focus();
        return;
    }
    if (desc.length == 0) {
        setMensaje("#mensajeCRQ_Mac", "INGRESE DESCRIPCION", 3);
        $("#txtAreaDescripcionASQ_Mac").focus();
        return;
    }
    var data = $("#tablaDescripcionRQ_Mac").getGridParam('data');
    var nextIndex = 1 + data.length;
    var btnEliminar = "<button class=\u0027btnatend\u0027 type=\u0027button\u0027 onclick='delDescripcionRQ_Mac(" + nextIndex + ")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
    var obj = {
        id: nextIndex,
        estado: estado,
        articulo: articulo,
        descripcion: desc.toUpperCase(),
        eliminar: btnEliminar
    };
    data.push(obj);
    $("#tablaDescripcionRQ_Mac").setDataJQrid(data);
    $("#txtArticuloASQ_Mac").val("");
    $("#txtEstadoArticuloASQ_Mac").val("");
    $("#txtDescEstadoArticuloASQ_Mac").val("");
    $("#txtAreaDescripcionASQ_Mac").val("");
    $("#txtArticuloASQ_Mac").focus();
    $("#btnGuardarSolictudApelacion").button("option", "disabled", false);
}

function delDescripcionRQ_Mac(id) {
    $("#tablaDescripcionRQ_Mac").delRowData(id);
    $("#tablaDescripcionRQ_Mac").trigger('reloadGrid');
    $("#txtArticuloASQ_Mac").focus();
    DesHabBtnGuardar(id, "btnGuardarSolictudApelacion");
}

function DesHabBtnGuardar(filas, boton) {
    if (filas == 1) {
        $("#" + boton).button("option", "disabled", true);
    } else {
        $("#" + boton).button("option", "disabled", false);
    }
}
/*
 function verificarEstadoArticulo(id){
 }
 */
function buscarEstadoArticulo() {

    ajaxGeneral("obtenerEstadoArticulos.htm", {
        estadoArticulo: $("#txtEstadoArticuloASQ_Mac").val()
    },
            function () {
                $("#btnAgregarAQ_Mac").button("option", "disabled", true);
            },
            function (datare) {
                ejecutarSuccessDefault(datare,
                        function (mensaje, datar) {
                            var data = JSON.parse(datar);
                            reiniciarFormISS_Mac();
                            cargaDatosFromSuministroISS_Mac(data);
                            setMensaje("#mensajeISS_Mac", mensaje, 0);
                            $("#txtIdServicioISS_Mac").focus();
                            exito = true;
                            $("#txtIdServicioISS_Mac").focus();
                        },
                        function (mensaje) {
                            setMensaje("#mensajeISS_Mac", mensaje, 0);
                            $("#txtNumInscripcionISS_Mac").focus();
                        },
                        function (mensaje) {
                            setMensaje("#mensajeISS_Mac", mensaje, 0);
                            $("#txtNumInscripcionISS_Mac").focus();
                        });
            },
            function (a, b, errorThrow) {
                setMensaje("#mensajeISS_Mac", errorThrow, 0);
            },
            function () {
                $("#btnBuscarXNumContratoISS_Mac").button("option", "disabled", exito);
            }
    );

}

function listAllEstadoArticulos_RARQ_Mac() {
    ajaxGeneral("obtenerEstadosArticulo.htm", {}, function () {
        setMensaje("#mensajeISS_Mac", "Cargando Estados ...", 1);
        $("#tabsISS_MacDatosIniciales").block(
                {
                    message: "<span class=\"lbinfo\">Cargando Listas Necesarias</span>",
                    css: {
                        backgroundColor: '#B0C4DE',
                        opacity: 0.4
                    }
                }
        );
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    cargaDataAutoComp(eval(data), "#txtEstadoArticuloASQ_Mac", "#txtDescEstadoArticuloASQ_Mac", null, function (id) {
                        // verificarEstadoArticulo(id);
                    });
                },
                function (mensaje) {
                }, function (mensaje) {});
    }, function () {}, function () {}, true);
}

/*function getListaEstadoArticulo(){
 return "";
 }*/

function cargarEstadosArticulo_RARQ_Mac() {
    cargaDataAutoComp(getListaEstadoArticulo(), "#txtEstadoArticuloASQ_Mac", "#txtDescEstadoArticuloASQ_Mac", null, function (id) {
        getItemFromLisObjtWithID(getListaEstadoArticulo(), id);
        saltoSiguiente("#txtEstadoArticuloASQ_Mac", "#txtDescEstadoArticuloASQ_Mac");

    }, 2, null, function () {
    });
}

function agregarDescripcionRASQ_Mac() {
    var articulo = $("#txtArticuloASQ_Mac").val();
    var desc = $("#txtAreaDescripcionASQ_Mac").val();
    var estado = $("#txtEstadoArticuloASQ_Mac").val();

    var campos = [];
    campos.push({
        id: "#txtArticuloASQ_Mac",
        descripcion: "NUMERO_ARTICULO"
    },
            {
                id: "#txtAreaDescripcionASQ_Mac",
                descripcion: "DESCRIPCION_ARTICULO"
            },
            {
                id: "#txtEstadoArticuloASQ_Mac",
                descripcion: "ESTADO_ARTICULO"
            }
    );

    var mensaje = evaluarCamposVacios(campos);
    if (mensaje.length > 0) {
        setMensaje("#mensajeRQRS_Mac", "CAMPOS FALTANTES EN ART\xCDCULOS: " + mensaje, 3);
        $("#tabsCRQ_Mac").tabs({
            selected: 1
        });
        return;
    }

    var data = $("#tablaDescripcionRQ_Mac").getGridParam('data');
    var nextIndex = 1 + data.length;
    var btnEliminar = "<button class=\u0027btnatend\u0027 type=\u0027button\u0027 onclick='delDescripcionRQ_Mac(" + nextIndex + ")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
    var obj = {
        id: nextIndex,
        articulo: articulo,
        estado: estado,
        descripcion: desc.toUpperCase(),
        eliminar: btnEliminar
    };
    data.push(obj);
    $("#tablaDescripcionRQ_Mac").setDataJQrid(data);
    $("#txtArticuloASQ_Mac").val("");
    $("#txtDescEstadoArticuloASQ_Mac").val("");
    $("#txtEstadoArticuloASQ_Mac").val("");
    $("#txtAreaDescripcionASQ_Mac").val("");
    $("#txtArticuloASQ_Mac").focus();
    verificarEstadoArticulo($("#txtEstadoArticuloASQ_Mac").val(), 1);
}

function delDescripcionRQ_Mac(id) {
    var estadoArticulo = $("#tablaDescripcionRQ_Mac").jqGrid('getCell', id, 'estado');
    verificarEstadoArticulo(estadoArticulo, 0);
    console.log("estadoArticulo = " + estadoArticulo);
    $("#tablaDescripcionRQ_Mac").delRowData(id);
    $("#tablaDescripcionRQ_Mac").trigger('reloadGrid');
    $("#txtAreaDescripcionASQ_Mac").focus();
}

function verificarEstadoArticulo(id, opcion) {//opcion 0 quitar, 1 agregar, 
    switch (id) {
        case '1':
            console.log("anterior tieneFundado=" + tieneFundado);
            if (opcion == 0) {
                tieneFundado--;
            } else {
                tieneFundado++;
            }
            console.log("nuevo tieneFundado=" + tieneFundado);
            break;
        case '2':
        case '4':
            console.log("anterior tieneInfundado_Nulidad=" + tieneInfundado_Nulidad);
            if (opcion == 0) {
                tieneInfundado_Nulidad--;
            } else {
                tieneInfundado_Nulidad++;
            }
            console.log("nuevo tieneInfundado_Nulidad=" + tieneInfundado_Nulidad);
            break;
        default :
            break;
    }
    if (tieneFundado <= 0 && tieneInfundado_Nulidad > 0) {
        mdch("#chkRetornoReclamoASQ_Mac", false);
    } else {
        mdch("#chkRetornoReclamoASQ_Mac", false);
    }
}