function inicializar_mac_consultaRecibosxSuministro() {
    saltoSiguiente("#txtNumInscripcion_CRS_Mac", "#rb1_todos_CRS_Mac", "num");
    saltoSiguiente("#rb1_todos_CRS_Mac", "#rb2_periodo_CRS_Mac");
    saltoSiguiente("#rb2_periodo_CRS_Mac", "#rb1_rango_CRS_Mac");
    saltoSiguiente("#rb1_rango_CRS_Mac", "#btnBuscar_CRS_Mac");
    $("#txtNumInscripcion_CRS_Mac").focus();
    $("#tablaDetalleSumiDependiente").hide();
    $("#btnBuscar_CRS_Mac").button();
    estilizaBoton("#btnBuscar_CRS_Mac", BTN.BUSCAR);
    crearTabladeRecibos_CRS_Mac();
    $("#fecha1_CRS_Mac").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        onSelect: function(dateText, inst) {
        }
    });
    $("#fecha2_CRS_Mac").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        onSelect: function(dateText, inst) {
            $("#btnBuscar_CRS_Mac").focus();
        }
    });

    $("#dialog-detalleRecibo").dialog({
        autoOpen: false,
        height: 430,
        width: 750,
        modal: true,
        resizable: false,
        buttons: {
            Cancelar: function() {
                $(this).dialog("close");
            }

        }
    });

    $("#btnBuscar_CRS_Mac").click(function() {
        limpiarDatosCRS_Mac();
        var compCRS_Mac = [
            {
                id: "#txtNumInscripcion_CRS_Mac",
                descripcion: "NUM_INSCRIPCION"
            }];

        var sel = $('input[name=grupo_radio_CRS_Mac]:checked').attr('value');

        switch (sel) {

            case '2':
                {
                    compCRS_Mac = compCRS_Mac.concat({
                        id: "#fecha1_CRS_Mac",
                        descripcion: "PERIODO"
                    });
                }
                break;
            case '3':
                {
                    compCRS_Mac = compCRS_Mac.concat({
                        id: "#fecha1_CRS_Mac",
                        descripcion: "FECHA_INICIAL"
                    });
                    compCRS_Mac = compCRS_Mac.concat({
                        id: "#fecha2_CRS_Mac",
                        descripcion: "FECHA_FINAL"
                    });
                }
                break;
        }

        var mensaje = evaluarCamposVacios(compCRS_Mac);
        if ($.trim(mensaje).length != 0) {
            $("#mensa_CRS_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            function_cargar_Recibos_Suministro_CRS_Mac();
        }

    });
    $("input[name=grupo_radio_CRS_Mac]").click(function() {
        var sel = $('input[name=grupo_radio_CRS_Mac]:checked').attr('value');

        switch (sel) {
            case '1':
                {
                    $("#fecha1_CRS_Mac").attr("disabled", true);
                    $("#fecha2_CRS_Mac").attr("disabled", true);
                    $("#fecha1_CRS_Mac").val('');
                    $("#fecha2_CRS_Mac").val('');

                }
                break;
            case '2':
                {
                    $("#fecha1_CRS_Mac").attr("disabled", true);
                    $("#fecha2_CRS_Mac").attr("disabled", true);
                    $("#fecha2_CRS_Mac").val('');

                    $("#fecha1_CRS_Mac").focus();
                }
                break;
            case '3':
                {
                    $("#fecha1_CRS_Mac").attr("disabled", false);
                    $("#fecha2_CRS_Mac").attr("disabled", false);
                    $("#fecha1_CRS_Mac").focus();

                }
                break;
        }
        $("#fecha1_CRS_Mac").val('');
        $("#fecha2_CRS_Mac").val('');
    });

    buscaEscogeSuministro({
        input: '#txtNumInscripcion_CRS_Mac',
        btn: '#btnBuscar_CRS_Mac'
    });
}

function limpiarDatosCRS_Mac() {
    $("#divDatosCRS_Mac").find(":input").val("");
    $("#tabla_recibos_CRS_Mac").clearGridData();
    $("#tabla_recibos_CRS_Mac").trigger('reloadGrid');
    $("#txtHNumInscripcion_CRS_Mac").val('');
}

function  crearTabladeRecibos_CRS_Mac() {
    jQuery("#tabla_recibos_CRS_Mac").jqGrid({
        data: {},
        datatype: "local",
        width: 800,
        height: 'auto',
        rowNum: 10,
        rowList: [10, 20, 30],
        colNames: ['Ver', 'Cod Recibo', 'Cod Nota', 'Estado', 'Fecha Vencimiento', 'Fecha Cancelacion', 'Monto Total', 'Monto Pendiente', 'Vol Facturado', 'Tipo Consumo', 'Lectura Anterior', 'Lectura Actual'],
        colModel: [
            {
                name: 'id_corr_recfac',
                index: 'id_corr_recfac',
                align: 'center',
                sorttype: "int",
                width: 2,
                sortable: false
            },
            {
                name: 'id_recibo',
                index: 'id_recibo',
                width: 7,
                sorttype: "int",
                align: 'center',
                sortable: false
            },
            {
                name: 'cod_nota',
                index: 'cod_nota',
                width: 5,
                sorttype: "int",
                align: 'center',
                sortable: false
            },
            {
                name: 'estado',
                index: 'estado',
                width: 6,
                align: 'center',
                key: true,
                sortable: false
            },
            {
                name: 'vencimiento',
                index: 'vencimiento',
                width: 5,
                align: 'center',
                sortable: false
            },
            {
                name: 'cancelado',
                index: 'cancelado',
                align: 'center',
                width: 6,
                sortable: false
            },
            {
                name: 'total',
                index: 'total',
                width: 5,
                sorttype: "int",
                align: 'center',
                sortable: false
            },
            {
                name: 'total_pendiente',
                index: 'total_pendiente',
                width: 5,
                sorttype: "int",
                align: 'center',
                sortable: false
            },
            {
                name: 'volumen_facturado',
                index: 'volumen_facturado',
                width: 5,
                sorttype: "int",
                align: 'center',
                sortable: false
            },
            {
                name: 'tipo_consumo',
                index: 'tipo_consumo',
                width: 5,
                align: 'center',
                sortable: false
            },
            {
                name: 'lectura_anterior',
                index: 'lectura_anterior',
                width: 5,
                align: 'center',
                sortable: false
            },
            {
                name: 'lectura_actual',
                index: 'lectura_actual',
                width: 5,
                align: 'center',
                sortable: false
            }
        ],
        pager: "#ptabla_recibos_CRS_Mac",
        viewrecords: true,
        groupingView: {
            groupField: ['id_corr_recfac']
        },
        caption: ""
    });
    $.addBtnImprimir("#tabla_recibos_CRS_Mac");
}

function function_cargar_Recibos_Suministro_CRS_Mac() {
    var data = {
        num_inscripcion: $("#txtNumInscripcion_CRS_Mac").val(),
        opcion: $("input[name='grupo_radio_CRS_Mac']:checked").val(),
        fecha1: $("#fecha1_CRS_Mac").val(),
        fecha2: $("#fecha2_CRS_Mac").val()
    };
    var exito = false;
    ajaxGeneral("cargarRecibos_x_Suministros.htm", data,
            function() {
                $("#txtNumInscripcion_CRS_Mac").button('option', 'disabled', true);
                setMensaje("#mensa_CRS_Mac", "BUSCANDO...", 1);
            }, function(datar) {
        ejecutarSuccessDefault(datar, function(msg, datat) {
            $("#mensa_CRS_Mac").html(msg);
            $("#txtHNumInscripcion_CRS_Mac").val(data.num_inscripcion);
            var mydata = JSON.parse(datat);
            $("#txt_nombre_cliente_CRS_Mac").val(mydata.nombre);
            $("#txt_direccion_predio_CRS_Mac").val(mydata.direccion);
            $("#txt_cod_catastral_CRS_Mac").val(mydata.cod_catastral);
            $("#txt_habilitado_CRS_Mac").val(mydata.habilitado ? "HABILITADO" : "DESHABILITADO");
            var lista_categorias = mydata.listaCategorias;

            var categoriaSuministro = getDescripcionCategoriasFromListTO(lista_categorias);
            $("#txtCategoria_CRS_Mac").val(categoriaSuministro);

            var lista_recibos = mydata.data;
            if (lista_recibos != null) {
                for (var i in lista_recibos) {
                    lista_recibos[i].id_corr_recfac = "<input type='button' class=btnTr name='btn" + lista_recibos[i].id_corr_recfac + "_CRS_Mac' id='btn" + lista_recibos[i].id_corr_recfac + "_CRS_Mac' value='ver' onclick=\u0027ver_detalle_recibo_CRS_Mac(\u0022" + lista_recibos[i].id_corr_recfac + "\u0022,\u0022" + lista_recibos[i].id_recibo + "\u0022);\u0027  />";
                    lista_recibos[i].total = '<div align=right >' + eval(lista_recibos[i].total).toFixed(2) + '</div>';
                    lista_recibos[i].total_pendiente = '<div align=right >' + eval(lista_recibos[i].total_pendiente).toFixed(2) + '</div>';
                }
                $("#tabla_recibos_CRS_Mac").jqGrid('setGridParam', {
                    data: lista_recibos
                });
            }
            exito = true;
        }, function(msg) {
            $("#mensa_CRS_Mac").html(msg);

        }, function(msg) {
            $("#mensa_CRS_Mac").html(msg);
        });
    }, function() {
    }, function() {
        $("#tabla_recibos_CRS_Mac").trigger('reloadGrid');
        $("#txtNumInscripcion_CRS_Mac").button('option', 'disabled', false);
        if (exito == false) {
            $("#txtNumInscripcion_CRS_Mac").focus();
        }
    }, false);
}

function ver_detalle_recibo_CRS_Mac(id_corr, id_recibo) {
    $("#id_elejido_CRS_Mac").val(id_corr);
    $("#id_recibo_elejido_CRS_Mac").val(id_recibo);
    abrirVisorReciboFacturacion({
        corRecFac: id_corr,
        codRecFac: id_recibo,
        numInscripcion: $("#txtHNumInscripcion_CRS_Mac").val()
    });
}