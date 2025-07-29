/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var servicioSeleccionadoCCPF_Fac;
var serviciosSeleccionadosCCPF_Fac = [];
var cantidadNuevosCCPF_Fac = 0;
function after_ready_cargar_cargos_proxima_facturacion(listaServicios) {
    inicializaComponentesCCPF_fac();
    var datos = JSON.parse(listaServicios.data);
    cargaDataAutoComp(datos, "#txtIdServicioCCPF_Fac", "#txtDescServicioCCPF_Fac", "#txtMontoServicioCCPF_Fac", function (id) {
        $("#txtMontoServicioCCPF_Fac").focus();
        cargarMontoDeServicio(id);
    }, null, null);
    $("#btnAgregarCargoSuministro").click(evaluarAgregarCargosTablaCCPF_Fac);
    habilitarAgregarCargoCCPF_Fac(false);
}
function evaluarAgregarCargosTablaCCPF_Fac() {
    var campos = [{
            id: "#txtIdServicioCCPF_Fac",
            descripcion: "SERVICIO"
        },
        {
            id: "#txtMontoServicioCCPF_Fac",
            descripcion: "MONTO"
        },
        {
            id: "#txtObservacionCCPF_Fac",
            descripcion: "OBSERVACI&Oacute;N"
        }];
    var mensaje = evaluarCamposVacios(campos, null, true);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeServicioCargoCCPF_Fac").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        agregarCargosTablaCCPF_Fac();
        //$("#dialog-ConfirmaAgregarActividadEstimada_IDC_MAC").dialog("open");
    }
}
function agregarCargosTablaCCPF_Fac() {

    servicioSeleccionadoCCPF_Fac.observacion = $("#txtObservacionCCPF_Fac").val().toUpperCase();
    servicioSeleccionadoCCPF_Fac.monto = $("#txtMontoServicioCCPF_Fac").val();
    //verificar .length 
    servicioSeleccionadoCCPF_Fac.eliminar = '<button onclick="eliminarCargoCCPF_Fac(' + serviciosSeleccionadosCCPF_Fac.length + ');" class="btnEliminarCargoCCPF_Fac"><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>';
    serviciosSeleccionadosCCPF_Fac.push(servicioSeleccionadoCCPF_Fac);
    $("#listaCargosNuevosCCPF_Fac").clearGridData();
    $("#listaCargosNuevosCCPF_Fac").jqGrid('setGridParam', {
        data: serviciosSeleccionadosCCPF_Fac
    });
    $("#listaCargosNuevosCCPF_Fac").trigger('reloadGrid');
    $(".btnEliminarCargoCCPF_Fac").button();
    limpiarCargoAgregadoCCPF_Fac();
    $("#txtIdServicioCCPF_Fac").focus();
    cantidadNuevosCCPF_Fac++;
    adcoui("#btnGuardarCargosCCPF_Fac", true);
    $("#mensajeServicioCargoCCPF_Fac").html("");
}
//para cargar monto y concepto al seleccionar servicio
function cargarMontoDeServicio(numServicio) {
    ajaxGeneral("buscarDatosServicio.htm", {
        numServicio: numServicio
    },
    function () {
        //before
        $("#txtMontoServicioCCPF_Fac").attr("disabled", true);
        $("#txtObservacionCCPF_Fac").attr("disabled", true);
        $("#btnAgregarCargoSuministro").button("option", "disabled", true);
        setMensaje("#mensajeServicioCargoCCPF_Fac", "CARGANDO INFORMACI&Oacute;N DE SERVICIO...", 1);
        servicioSeleccionadoCCPF_Fac = new Object();
    },
            function (datar) {
                ejecutarSuccessDefault(datar,
                        function (msg, datat) {
                            $("#txtMontoServicioCCPF_Fac").attr("disabled", false);
                            $("#btnAgregarCargoSuministro").button("option", "disabled", false);
                            $("#txtObservacionCCPF_Fac").attr("disabled", false);
                            $("#mensajeServicioCargoCCPF_Fac").html(msg);
                            var obj = JSON.parse(datat);
                            servicioSeleccionadoCCPF_Fac.idConcepto = obj.idConcepto;
                            servicioSeleccionadoCCPF_Fac.concepto = obj.concepto;
                            servicioSeleccionadoCCPF_Fac.numServicio = numServicio;
                            //servicioSeleccionadoCCPF_Fac.monto = obj.monto;
                            $("#txtMontoServicioCCPF_Fac").val("");
                            setTimeout(function () {
                                $("#txtMontoServicioCCPF_Fac").focus();
                            }, 200);
                            
                        }, function (msg) {
                    
                }, function (msg) {
                    
                });
            },
            function () {
            }, function () {
    }, false);

}

var dataArrayCargosCCPF_Fac = [];
function inicializaComponentesCCPF_fac() {
    $("#btnBuscarCCPF_Fac").button();
    $("#btnAgregarCargoSuministro").button();
    $("#btnGuardarCargosCCPF_Fac").button();
    $("#btnSalirCCPF_Fac").button();
    $(".btnEliminarCargoCCPF_Fac").button();

    estilizaBoton("#btnBuscarCCPF_Fac", BTN.BUSCAR);
    estilizaBoton("#btnAgregarCargoSuministro", BTN.AGREGAR);
    estilizaBoton("#btnGuardarCargosCCPF_Fac", BTN.GUARDAR);
    estilizaBoton("#btnSalirCCPF_Fac", BTN.CANCELAR);

    saltoSiguiente("#txtNumInscripcionCCPF_Fac", "#btnBuscarCCPF_Fac");
    saltoSiguiente("#txtIdServicioCCPF_Fac", "#txtMontoServicioCCPF_Fac");
    saltoSiguiente("#txtMontoServicioCCPF_Fac", "#txtObservacionCCPF_Fac");
    saltoSiguiente("#txtObservacionCCPF_Fac", "#btnAgregarCargoSuministro");

    buscaEscogeSuministro({
        input: '#txtNumInscripcionCCPF_Fac',
        btn: '#btnBuscarCCPF_Fac'
    });

    adcoui("#btnGuardarCargosCCPF_Fac", false);
    $("#btnBuscarCCPF_Fac").click(function () {
        verificaDataCCPF_Fac();
    });

    $("#btnGuardarCargosCCPF_Fac").click(function () {
        actualizarMensajeDialioCCPF_Fac();
        dataArrayCargosCCPF_Fac = [];
        for (var i = 0; i < serviciosSeleccionadosCCPF_Fac.length; i++) {
            var objetoClonado = clonarObjeto(serviciosSeleccionadosCCPF_Fac[i]);
            objetoClonado.eliminar = '';
            dataArrayCargosCCPF_Fac.push(objetoClonado);
        }
        if (dataArrayCargosCCPF_Fac.length > 0) {
            $("#dialog-guardarCargosCCPF_FAC").dialog("open");
        }
    });

    $("#btnSalirCCPF_Fac").click(function () {
        cerrarPestania();
    });

    creaTablaCargosNuevosCCPF_Fac();
    creaTablaCargosAnteriorCCPF_Fac();
    // cargaDataAutoComp(estadoProblema, "#txtIdServicioCCPF_Fac", "#txtDescServicioCCPF_Fac", "#btnAgregarCargoSuministro", null, 1);
    $("#txtNumInscripcionCCPF_Fac").focus();
}
function actualizarMensajeDialioCCPF_Fac() {
    crearDialogMensajeConfirmacion("#dialog-guardarCargosCCPF_FAC", null,
            function () {
                guardarSuministroCargosCCPF_Fac();
            },
            null,
            "**EL MONTO DEBE SER COLOCADO SIN IGV <br><br>" +
            "<u>ANTES DE AGREGAR UN CARGO A LAS PR&Oacute;XIMAS FACTURACIONES, REVISE LOS CARGOS QUE EL CLIENTE TIENE PENDIENTE ACTUALMENTE EN LA OPCI&Oacute;N CUENTA CORRIENTE.<br><br>" +
            "ESTA OPCI&Oacute;N LE PERMITE AGREGAR CUALQUIER SERVICIO Y/O ACTIVIDAD PARA SER FACTURADA EN LA PR&Oacute;XIMA FACTURACI&Oacute;N DEL USUARIO, INDEPENDIENTE DEL TIPO DE CONEXI&Oacute;N QUE EL USUARIO POSEA, SEA MUY CUIDADOSO AL UTILIZARLA.</u><br><br>" +
            "<b>JUSTIFICACI&Oacute;N:</b> EN MUCHOS CASOS A USUARIOS QUE SOLO POSEEN AGUA ACTUALMENTE SE LES CARGA CONCEPTOS DE CORTE, REAPERTURAS, ETC DEL ALCANTARILLADO, RECUPEROS, ASI COMO LUCRO CESANTE, ETC ...<br><br>" +
            "EN CASO DE NECESITAR LA ELIMINACI&Oacute;N DE UN CARGO, PUEDE SOLICITARLO A QUIEN CORRESPONDA, MEDIANTE LA OPCI&Oacute;N \"ANULAR CARGOS\" EN EL M&Oacute;DULO DE FACTURACI&Oacute;N, CON LA AUTORIZACI&Oacute;N CORRESPONDIENTE.<br><br>" +
            "<strong>&#191;CONFIRMA QUE DESEA AGREGAR CARGOS AL SUMINISTRO " + $("#txtNumInscripCCPF_Fac").val() + " CON LA DIRECCI&Oacute;N " + $("#txtDirCCPF_Fac").val() + " Y NOMBRE " + $("#txtNombreCCPF_Fac").val() + "?<strong>", 500, 340);

}
function verificaDataCCPF_Fac() {
    $("#mensajeServicioCargoCCPF_Fac").html("");
    if ($.trim($("#txtNumInscripcionCCPF_Fac").val()).length == 0) {
        setMensaje("#mensajeCCPF_Fac", "Faltan datos: N&deg; Inscripcion", 3);
        $("#txtNumInscripcionCCPF_Fac").focus();
    }
    else {
        serviciosSeleccionadosCCPF_Fac = [];
        cantidadNuevosCCPF_Fac = 0;
        buscarSuministroCCPF_Fac();
    }
}

function guardarSuministroCargosCCPF_Fac() {
    var exito = false;
    var data = [];
    data = {
        suministro: $("#txtNumInscripCCPF_Fac").val(),
        cargos: JSON.stringify(dataArrayCargosCCPF_Fac)
    };
    ajaxGeneral("guardarSuministroCargos.htm", data, function () {
        setMensaje("#mensajeCCPF_Fac", "Guardando cargos a suministro...", 1);
        $("#mensajeServicioCargoCCPF_Fac").html("");
        adcoui("#btnGuardarCargosCCPF_Fac", false);
    },
            function (datar) {
                adcoui("#btnGuardarCargosCCPF_Fac", false);
                ejecutarSuccessDefault(datar, function (mensaje, data) {
                    gotoHead();
                    buscarSuministroCCPF_Fac();
                    setMensaje("#mensajeCCPF_Fac", mensaje, 2);
                    $("#mensajeServicioCargoCCPF_Fac").html("");
                    adcoui("#btnGuardarCargosCCPF_Fac", false);
                    //reiniciamos componentes
                    servicioSeleccionadoCCPF_Fac;
                    serviciosSeleccionadosCCPF_Fac = [];
                    cantidadNuevosCCPF_Fac = 0;
                    dataArrayCargosCCPF_Fac = [];
                    exito = true;
                }, function (mensaje) {
                    setMensaje("#mensajeCCPF_Fac", mensaje, 3);
                }, function (mensaje) {
                    setMensaje("#mensajeCCPF_Fac", mensaje, 4);
                })
            }, function (mensaje) {
        setMensaje("#mensajeCCPF_Fac", mensaje, 3);
    }, function () {
        adcoui("#btnGuardarCargosCCPF_Fac", !exito);
    }, false);
}

function buscarSuministroCCPF_Fac() {
    var data = [];
    data = {
        numInscripcion: $.trim($("#txtNumInscripcionCCPF_Fac").val().toUpperCase())
    };
    ajaxGeneral("buscarSuministroCargos.htm", data, function () {
        setMensaje("#mensajeCCPF_Fac", "Buscado Suministro...", 1);
    },
            function (datar) {
                limpiaDataCCPF_Fac();
                ejecutarSuccessDefault(datar, function (mensaje, data) {
                    setMensaje("#mensajeCCPF_Fac", mensaje, 2);
                    var jSonData = JSON.parse(data);
                    llenaDatosSuministroCCPF_Fac(jSonData.suministro);
                    llenaCargosAnteriorCCPF_Fac(jSonData.cargos);
                    habilitarAgregarCargoCCPF_Fac(true);
                    $("#txtIdServicioCCPF_Fac").focus();
                    adcoui("#btnGuardarCargosCCPF_Fac", false);
                }, function (mensaje, data) {
                    setMensaje("#mensajeCCPF_Fac", mensaje, 3);
                    console.log(data);
                    if (data != "") {
                        var jSonData = JSON.parse(data);
                        llenaDatosSuministroCCPF_Fac(jSonData.suministro);
                        llenaCargosAnteriorCCPF_Fac(jSonData.cargos);
                        habilitarAgregarCargoCCPF_Fac(true);
                        $("#txtIdServicioCCPF_Fac").focus();
                        adcoui("#btnGuardarCargosCCPF_Fac", false);
                    }
                }, function (mensaje) {
                    setMensaje("#mensajeCCPF_Fac", mensaje, 4);
                })
            }, function (mensaje) {
        setMensaje("#mensajeCCPF_Fac", mensaje, 3);
    }, function () {
    }, false);
}

function llenaDatosSuministroCCPF_Fac(dataUsuario) {
    $("#txtNumInscripCCPF_Fac").val(dataUsuario.numInscripcion);
    $("#txtCodCatCCPF_Fac").val(dataUsuario.codCatastral);
    $("#txtNombreCCPF_Fac").val(dataUsuario.nombreCliente);
    $("#txtTipoSuministroCCPF_Fac").val(dataUsuario.descTipoSuministro);
    $("#txtDirCCPF_Fac").val(dataUsuario.direccionPredio);
}

function llenaCargosAnteriorCCPF_Fac(listaCargos) {

    $("#listaCargosAnteriorCCPF_Fac").clearGridData();
    $("#listaCargosAnteriorCCPF_Fac").jqGrid('setGridParam', {
        data: listaCargos
    });
    $("#listaCargosAnteriorCCPF_Fac").trigger('reloadGrid');
}

function creaTablaCargosNuevosCCPF_Fac() {
    var c = ['id', 'servicio', 'Id Concepto', 'Concepto', 'Observacion/Sustento', 'Monto(s/)', 'Eliminar'];
    var cn = [
        {
            name: 'id',
            index: 'id',
            width: 1,
            align: 'center',
            sortable: false,
            hidden: true
        },
        {
            name: 'numServicio',
            index: 'numServicio',
            width: 1,
            align: 'center',
            sortable: false,
            hidden: true
        },
        {
            name: 'idConcepto',
            index: 'idConcepto',
            width: 50,
            align: 'center'
        },
        {
            name: 'concepto',
            index: 'concepto',
            width: 100,
            align: 'center'
        },
        {
            name: 'observacion',
            index: 'observacion',
            width: 150,
            align: 'center'
        },
        {
            name: 'monto',
            index: 'monto',
            width: 50,
            align: 'center'
        },
        {
            name: 'eliminar',
            index: 'eliminar',
            width: 50,
            align: 'center'
        }];


    jQuery("#listaCargosNuevosCCPF_Fac").jqGrid({
        colNames: c,
        colModel: cn,
        width: 400,
        caption: 'LISTA DE CARGOS POR AGREGAR',
        height: 'auto',
        sortname: 'idConcepto',
        sortorder: "asc",
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [10, 15, 20],
        viewrecords: true,
        viewGrid: true,
        pager: $("#plistaCargosNuevosCCPF_Fac")
    });
    $("#listaCargosNuevosCCPF_Fac").trigger('reloadGrid');
}
function creaTablaCargosAnteriorCCPF_Fac() {
    var c = ['id', 'Id Concepto', 'Concepto', 'Monto(s/)'];
    //tipo 1 = nuevo, 0 = anterior
    var cn = [
        {
            name: 'id',
            index: 'id',
            width: 1,
            align: 'center',
            sortable: false,
            hidden: true
        },
        {
            name: 'idConcepto',
            index: 'idConcepto',
            width: 25,
            align: 'center'
        },
        {
            name: 'concepto',
            index: 'concepto',
            width: 75,
            align: 'center'
        },
        {
            name: 'monto',
            index: 'monto',
            width: 30,
            align: 'center'
        }];


    jQuery("#listaCargosAnteriorCCPF_Fac").jqGrid({
        colNames: c,
        colModel: cn,
        width: 300,
        caption: 'LISTA DE CARGOS ACTUALES',
        height: 'auto',
        sortname: 'concepto',
        sortorder: "asc",
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [10, 15, 20],
        viewrecords: true,
        viewGrid: true,
        pager: $("#plistaCargosAnteriorCCPF_Fac")
    });
    $("#listaCargosAnteriorCCPF_Fac").trigger('reloadGrid');
}

function limpiaDataCCPF_Fac() {
    $("#txtNumInscripCCPF_Fac").val("");
    $("#txtCodCatCCPF_Fac").val("");
    $("#txtNombreCCPF_Fac").val("");
    $("#txtTipoSuministroCCPF_Fac").val("");
    $("#txtDirCCPF_Fac").val("");
    $("#listaCargosNuevosCCPF_Fac").clearGridData();
    $("#listaCargosAnteriorCCPF_Fac").clearGridData();
    limpiarCargoAgregadoCCPF_Fac();
    habilitarAgregarCargoCCPF_Fac(false);
}


function habilitarAgregarCargoCCPF_Fac(valor) {
    $("#txtIdServicioCCPF_Fac").attr("disabled", !valor);
    $("#txtMontoServicioCCPF_Fac").attr("disabled", !valor);
    $("#txtObservacionCCPF_Fac").attr("disabled", !valor);
    adcoui("#btnAgregarCargoSuministro", valor);
}

function limpiarCargoAgregadoCCPF_Fac() {
    $("#txtIdServicioCCPF_Fac").val("");
    $("#txtDescServicioCCPF_Fac").val("");
    $("#txtMontoServicioCCPF_Fac").val("");
    $("#txtObservacionCCPF_Fac").val("");
    servicioSeleccionadoCCPF_Fac = new Object();
}

function eliminarCargoCCPF_Fac(indice) {
    serviciosSeleccionadosCCPF_Fac.splice(indice, 1);
    $("#listaCargosNuevosCCPF_Fac").clearGridData();
    //actualizar indice de eliminar actividades
    for (var i = 0; i < serviciosSeleccionadosCCPF_Fac.length; i++) {
        serviciosSeleccionadosCCPF_Fac[i].eliminar = ('<button onclick="eliminarCargoCCPF_Fac(' + i + ');" class="btnEliminarCargoCCPF_Fac"><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>');
    }
    $("#listaCargosNuevosCCPF_Fac").setDataJQrid(serviciosSeleccionadosCCPF_Fac);
    $("#listaCargosNuevosCCPF_Fac").trigger('reloadGrid');
    $(".btnEliminarCargoCCPF_Fac").button();
    cantidadNuevosCCPF_Fac--;
    adcoui("#btnGuardarCargosCCPF_Fac", (cantidadNuevosCCPF_Fac > 0 ? true : false));
}