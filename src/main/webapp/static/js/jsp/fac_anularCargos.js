/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var filaSeleccionada_fac_anularCargo;
function after_ready_anular_cargos() {
    inicializaComponentesAC_fac();
}

function inicializaComponentesAC_fac() {
    $("#btnBuscarAC_Fac").button();
    $("#btnAnularCargoAC_Fac").button();
    $("#btnSalirAC_Fac").button();
    estilizaBoton("#btnBuscarAC_Fac", BTN.BUSCAR);
    estilizaBoton("#btnAnularCargoAC_Fac", BTN.ELIMINAR);
    estilizaBoton("#btnSalirAC_Fac", BTN.CANCELAR);
    saltoSiguiente("#txtNumInscripcionAC_Fac", "#btnBuscarAC_Fac");
    limitarCajaTexto("#txtObservacionAC_Fac", 512);
    buscaEscogeSuministro({
        input: '#txtNumInscripcionAC_Fac',
        btn: '#btnBuscarAC_Fac'
    });

    adcoui("#btnAnularCargoAC_Fac", false);
    $("#btnBuscarAC_Fac").click(function() {
        verificaDataAC_Fac();
    });
    $("#btnAnularCargoAC_Fac").click(function() {
        var observacion = $("#txtObservacionAC_Fac").val();
        if (observacion.length === 0) {
            setMensaje("#mensajeAC_Fac", "INGRESE EL MOTIVO DE ANULACI&Oacute;N", MSG.FRACASO);
            $("#txtObservacionAC_Fac").focus();
        } else {
            $("#dialog-anularCargoAC_FAC").dialog("open");
        }
    });
    $("#btnSalirAC_Fac").click(function() {
        cerrarPestania();
    });
    crearDialogMensajeConfirmacion("#dialog-anularCargoAC_FAC", null,
            function() {
                anularCargoAC_Fac();
            },
            null,
            "&#191; EST&Aacute; SEGURO DE ELIMINAR EL CARGO SELECCIONADO?");
    creaTablaCargos();
    $("#txtNumInscripcionAC_Fac").focus();
}

function verificaDataAC_Fac() {
    if ($.trim("#txtNumInscripcionAC_Fac").length == 0) {
        setMensaje("#mensajeAC_Fac", "Faltan datos: NRO Inscripcion", 3);
    }
    else {
        buscarUsuarioCargos();
    }
}

function buscarUsuarioCargos() {
    var data = [];
    data = {
        numInscripcion: $.trim($("#txtNumInscripcionAC_Fac").val().toUpperCase())
    };
    ajaxGeneral("buscarSuministroCargos.htm", data, function() {
        setMensaje("#mensajeAC_Fac", "Buscado Suministro...", 1);
    },
            function(datar) {
                limpiaDataAC_SEG();
                ejecutarSuccessDefault(datar, function(mensaje, data) {
                    setMensaje("#mensajeAC_Fac", mensaje, 2);
                    var jSonData = JSON.parse(data);
                    llenaDatosUsuario(jSonData.suministro);
                    llenaUsuarioCargos(jSonData.cargos);
                    adcoui("#btnAnularCargoAC_Fac", false);
                }, function(mensaje) {
                    setMensaje("#mensajeAC_Fac", mensaje, 3);
                }, function(mensaje) {
                    setMensaje("#mensajeAC_Fac", mensaje, 4);
                })
            }, function(mensaje) {
        setMensaje("#mensajeAC_Fac", mensaje, 3);
    }, function() {
    }, false);
}

function llenaDatosUsuario(dataUsuario) {
    $("#txtNumInscripAC_Fac").val(dataUsuario.numInscripcion);
    $("#txtCodCatAC_Fac").val(dataUsuario.codCatastral);
    $("#txtNombreAC_Fac").val(dataUsuario.nombreCliente);
    $("#txtTipoSuministroAC_Fac").val(dataUsuario.descTipoSuministro);
    $("#txtDirAC_Fac").val(dataUsuario.direccionPredio);
}

function llenaUsuarioCargos(listaCargos) {
    var fila = 0;
    for (var i in listaCargos) {
        if (fila % 15 == 0) {
            fila = 0;
        }
        fila = fila + 1;
        listaCargos[i].id = listaCargos[i].idCargo;
        listaCargos[i].idCargo = "<input type=\u0027button\u0027 id=\u0027btn_tbm_" + i + "\u0027 class=\u0027btnTr\u0027 onclick=\u0027activarBtnAnular(" + listaCargos[i].idCargo + ")\u0027 value=\u0027" + listaCargos[i].idCargo + "\u0027>";
        listaCargos[i].idConcepto = "" + listaCargos[i].idConcepto;
        listaCargos[i].concepto = "" + listaCargos[i].concepto;
        listaCargos[i].fechaRegistro = "" + listaCargos[i].fechaRegistro;
        listaCargos[i].monto = "" + listaCargos[i].monto;
    }
    $("#listaCargosAC_Fac").clearGridData();
    $("#listaCargosAC_Fac").jqGrid('setGridParam', {
        data: listaCargos
    })
    $("#listaCargosAC_Fac").trigger('reloadGrid');

}

function creaTablaCargos() {
    var c = ['id', 'N\xB0 Cargo', 'Concepto', 'Descripcion', 'Fecha de Registro', 'Monto(s/)'];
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
            name: 'idCargo',
            index: 'idCargo',
            width: 1,
            align: 'center',
            sortable: false

        },
        {
            name: 'idConcepto',
            index: 'idConcepto',
            width: 1,
            align: 'center'
        },
        {
            name: 'concepto',
            index: 'concepto',
            width: 2,
            align: 'center'
        },
        {
            name: 'fechaRegistro',
            index: 'fechaRegistro',
            width: 1,
            align: 'center'
        },
        {
            name: 'monto',
            index: 'monto',
            width: 2,
            align: 'center'
        }];


    jQuery("#listaCargosAC_Fac").jqGrid({
        colNames: c,
        colModel: cn,
        width: 600,
        caption: 'Lista de Cargos',
        height: 'auto',
        sortname: 'id',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [10, 15, 20],
        viewrecords: true,
        viewGrid: true,
        pager: $("#plistaCargosAC_Fac")
    });

    $("#listaCargosAC_Fac").trigger('reloadGrid');
}

function activarBtnAnular(fila) {

    jQuery("#listaCargosAC_Fac").jqGrid('setSelection', fila);
    adcoui("#btnAnularCargoAC_Fac", true);
}

function anularCargoAC_Fac() {
    var filaSeleccionada_fac_anularCargo;
    filaSeleccionada_fac_anularCargo = jQuery("#listaCargosAC_Fac").jqGrid('getGridParam', 'selrow');
    var observacion = $("#txtObservacionAC_Fac").val();
    if (filaSeleccionada_fac_anularCargo > 0) {
        //        var cargoSelect=$("#listaCargosAC_Fac").getRowData(filaSeleccionada_fac_anularCargo);  
        var data = {
            idCargo: filaSeleccionada_fac_anularCargo,
            observacion: observacion
        };
        ajaxGeneral("eliminaCargo.htm", data, function() {
            setMensaje("#mensajeAC_Fac", "Eliminando Cargo...", 1);
            adcoui("#btnAnularCargoAC_Fac", false);
            limpiaDataAC_SEG();
        }, function(datar) {
            ejecutarSuccessDefault(datar, function(mensaje, data) {
                buscarUsuarioCargos();
                setMensaje("#mensajeAC_Fac", mensaje, 2);
            }, function(mensaje) {
                setMensaje("#mensajeAC_Fac", mensaje, 3);
            }, function(mensaje) {
                setMensaje("#mensajeAC_Fac", mensaje, 3);
            });
        }, function() {
        }, function() {

        });
    }
    else {
        setMensaje("mensajeAC_Fac", "Seleccione un Cargo", 3);
    }
}

function limpiaDataAC_SEG() {
    $("#txtNumInscripAC_Fac").val("");
    $("#txtCodCatAC_Fac").val("");
    $("#txtNombreAC_Fac").val("");
    $("#txtTipoSuministroAC_Fac").val("");
    $("#txtDirAC_Fac").val("");
    $("#listaCargosAC_Fac").clearGridData();

}