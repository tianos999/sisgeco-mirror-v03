//FUNCIONES AJAX MAIN


/******************************************************************************/


//cambio de codigo catastral
function cargarTablaSuministros(datar) {
    $("#div_tablaSuministro").html("<table id='listSuministrosCCC_Cat'></table><div id='plistSuministrosCCC_Cat'></div>");
    var lastSel;
    var boo = false;
    jQuery("#listSuministrosCCC_Cat").jqGrid({
        data: datar,
        datatype: "local",
        height: 'auto',
        width: 660,
        rowNum: 10,
        rowList: [5, 10, 15],
        colNames: ['Suministro', 'Cod. Catastral', 'Nombre completo', 'Direccion', 'Ciclo'], //,'Seleccion'],
        colModel: [
            {
                name: 'num_inscripcion',
                index: 'num_inscripcion',
                width: 30,
                sorttype: "int",
                align: 'center'
            },
            {
                name: 'cod_catastral',
                index: 'cod_catastral',
                width: 40,
                align: 'center',
                key: true
            },
            {
                name: 'nom_completo',
                index: 'nom_completo',
                width: 80,
                align: 'left'
            },
            {
                name: 'direccion',
                index: 'direccion',
                width: 80,
                align: 'left'
            },
            {
                name: 'id_ciclo',
                index: 'id_ciclo',
                width: 15,
                sorttype: "int",
                align: 'center'
            }/*,
             {
             name:'seleccion',
             index:'seleccion',
             width:15,
             align:'center'
             }*/

        ],
        pager: "#plistSuministrosCCC_Cat",
        viewrecords: true,
        hidegrid: false,
        sortname: 'cod_catastral',
        caption: "Tabla Suministros",
        multiselect: true,
        onSelectRow: function (id, status) {
            if ((id !== lastSel) || !boo) {
                var num_inscripcion = jQuery('#listSuministrosCCC_Cat').getCell(id, "num_inscripcion");
                var cod_catastral = jQuery('#listSuministrosCCC_Cat').getCell(id, "cod_catastral");
                var rpta = cod_catastral.split(".");
                seleccionarSuministro_CCC_Cat(num_inscripcion, cod_catastral, $.trim(rpta[2]), $.trim(rpta[3]), $.trim(rpta[4]), $.trim(rpta[5]));
                mostrarAlertaCambiarCodCatMultipleCCC_Cat(id);
                boo = true;
                lastSel = id;
            }
        },
        beforeSelectRow: function (rowid, e) {
            $("#listSuministrosCCC_Cat").jqGrid('resetSelection');
            return(true);
        },
        onSelectAll: function (d, e) {
            if (e) {
                $('#radMasivaCCC_Cat').attr('checked', true);
                habilitarCajas_Indivual_Masivo_CCC_Cat();
            } else {
                $('#radMasivaCCC_Cat').attr('checked', false);
            }
        }
    });
    $.addBtnImprimir("#listSuministrosCCC_Cat");

}

function guardarPredio(data, funcionAntes, funcionExito) {
    ajaxGeneral('registrarPredio.htm', data, funcionAntes, funcionExito, function () {
    }, function () {
    });
}

function cargaTablaPredios(datar, divTablaPredios, listPredio) {
    var plistPredio = "p".concat(listPredio);
    $("#" + divTablaPredios).html("<table id='" + listPredio + "'></table><div id='" + plistPredio + "'></div>");
    jQuery("#" + listPredio).jqGrid({
        data: datar,
        datatype: "local",
        height: "auto",
        width: 450,
        rowNum: 9,
        rowList: [10],
        colNames: ['Predio', 'Direccion'],
        colModel: [
            {
                name: 'idPredio',
                index: 'idPredio',
                width: 15,
                sorttype: "int",
                align: 'center'
            },
            {
                name: 'direccion',
                index: 'direccion',
                width: 85,
                align: 'left'
            }
        ],
        pager: "#" + plistPredio,
        viewrecords: true,
        sortname: 'idPredio',
        caption: "Tabla de Predios"

    });
    $.addBtnImprimir("#" + listPredio);
}

function buscarSuministro_CodCast(arreglo_CCC_Cat) {
    var num_s;
    var dataPost = {
        id_provincia: $.trim($("#txtProvinciaCCC_Cat").val()),
        id_distrito: $.trim($("#txtDistritoCCC_Cat").val()),
        id_sector: $.trim($("#txtSectorCCC_Cat").val()),
        id_manzana: $.trim($("#txtManzanaCCC_Cat").val()),
        lote: $.trim($("#txtLoteCCC_Cat").val()),
        sub_lote: $.trim($("#txtSubLoteCCC_Cat").val())
    };
    ajaxGeneral("buscarSuministros_CodCat.htm", dataPost,
            function () {
                $("#btnBuscarCCC_Cat").blur();
                $("#btnBuscarCCC_Cat").button("option", "disabled", true);
                $("#btnCambiarCodigoCCC_Cat").button("option", "disabled", true);
                $("#div_tablaSuministro").html(ajaxloadingTabla);
                setMensaje("#msjCambiarCodigoCatastral", "BUSCANDO...", 1);
                adcoui("#btnImprimirDocumento_CCC", false);
                adco("#radMasivaCCC_Cat", true);
                adco("#cb_listSuministrosCCC_Cat", true);
            }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, datar) {
                    var datat = JSON.parse(datar);
                    var lista = datat.lista;
                    num_s = datat.total;
                    var isMax = datat.isMax;
                    if (eval(isMax)) {
                        mensaje = mensaje.split("</span>")[0];
                        mensaje = mensaje + ". EN LA TABLA S\xD3LO SE MUESTRAN LOS 100 PRIMEROS.</span>";
                    }
                    $("#msjCambiarCodigoCatastral").html(mensaje);
                    var x = 0;
                    if (lista != null) {
                        for (var i in lista) {
                            var rpta = lista[i].cod_catastral.split("-");
                            lista[i].seleccion = "<input type='radio' name='chk_seleccion_CCC_Cat' id='chk_seleccion" + lista[i].num_inscripcion + "_CCC_Cat' onClick='seleccionarSuministro_CCC_Cat(" + lista[i].num_inscripcion + "," + $.trim(rpta[0]) + "," + $.trim(rpta[1]) + "," + $.trim(rpta[2]) + "," + $.trim(rpta[3]) + "," + $.trim(rpta[4]) + "," + $.trim(rpta[5]) + ")'  />";
                            arreglo_CCC_Cat[i] = lista[i].num_inscripcion;
                            var obj = {
                                num_ruta: lista[i].num_inscripcion
                            };
                            arreglo_CCC_Cat[x++] = obj;
                        }

                    }
                    cargarTablaSuministros(lista);

                    for (var i in lista) {
                        var obj = {
                            num_inscripcion: lista[i].num_inscripcion
                        };

                    }
                    $("#radIndividualCCC_Cat").attr("disabled", false);
                    $("#radMasivaCCC_Cat").attr("disabled", false);
                    $("#radIndividualCCC_Cat").focus();

                    $("#btnBuscarCCC_Cat").button("option", "disabled", true);
                    bloquearcajas_CCC_Cat(true);
                },
                function (mensaje) {
                    cargarTablaSuministros({});
                    $("#btnBuscarCCC_Cat").button("option", "disabled", false);
                    $("#btnBuscarCCC_Cat").val("BUSCAR");
                    //bloquearcajas_CCC_Cat(false);
                    // $("#div_tablaSuministro").html("");
                    $("#msjCambiarCodigoCatastral").html(mensaje);
                }, function (mensaje) {
            $("#btnBuscarCCC_Cat").button("option", "disabled", false);
            $("#btnBuscarCCC_Cat").val("BUSCAR");
            //bloquearcajas_CCC_Cat(false);
            $("#div_tablaSuministro").html("");
            $("#msjCambiarCodigoCatastral").html(mensaje);
        });
        adcoui("#btnImprimirDocumento_CCC", true);
    },
            function () {
            },
            function () {

                if (num_s > 0) {
                    $("#btnCambiarCodigoCCC_Cat").button("option", "disabled", false);
                }
                else {
                    $("#btnCambiarCodigoCCC_Cat").button("option", "disabled", true);
                }

                $("input:radio[name=chk_seleccion_CCC_Cat]").change(function () {
                    $("#radIndividualCCC_Cat").attr("checked", true);
                    var est = $('input:radio[name=chk_seleccion_CCC_Cat]:checked').val();


                });
            });
}

function actualizarCodCatrastal() {
    var dataPost = {
        id_provincia: $("#txtIdProvinciaNueCCC_Cat").val(),
        id_distrito: $("#txtIdDistritoNueCCC_Cat").val(),
        id_sector: $("#txtIdSectorNueCCC_Cat").val(),
        id_manzana: $("#txtIdManzanaNueCCC_Cat").val(),
        lote: $("#txtLoteNueCCC_Cat").val(),
        sub_lote: $("#txtSubLoteNueCCC_Cat").val(),
        nro_documento: $("#txtNroDocCambioCCC_Cat").val(),
        motivo_cambio: $("#txtMotivoCambioCCC_Cat").val(),
        id_provincia_c: $("#txtProvinciaCCC_Cat").val(),
        id_distrito_c: $("#txtDistritoCCC_Cat").val(),
        id_sector_c: $("#txtSectorCCC_Cat").val(),
        id_manzana_c: $("#txtManzanaCCC_Cat").val(),
        lote_c: $("#txtLoteCCC_Cat").val(),
        sub_lote_c: $("#txtSubLoteCCC_Cat").val()
    };

    if ($('#radIndividualCCC_Cat').is(':checked')) {
        dataPost.num_inscripcion = $("#hdd_num_inscripcion").val();//rowCCC_cat.num_inscripcion;
        ajaxGeneral("actualizarCodigoCatatral_Individual.htm", dataPost,
                function () {
                    $("#btnCambiarCodigoCCC_Cat").button("option", "disabled", true);
                    $("#msjCambiarCodigoCatastral").html("<span class='lbinfo2'> Procesando...</span>");
                    adcoui("#btnImprimirDocumento_CCC", false);
                    adcoui("#btnCancelarCCC_Cat", false);
                }, function (datar) {
            ejecutarSuccessDefault(datar,
                    function (mensaje, datar) {
                        $("#msjCambiarCodigoCatastral").html(mensaje);
                        $("#btnNuevoCambiarCodigoCCC_Cat").show();
                        //$("#btnCambiarCodigoCCC_Cat").hide();
                        $("#btnImprimirReporte_CCC").button("option", "disabled", false);
                        $("#btnCambiarCodigoCCC_Cat").button("option", "disabled", true);
                        $("#btnReiniciarCCC_Cat").button("option", "disabled", true);
                        $("#btnImprimirDocumento_CCC").button("option", "disabled", true);
                        gotoHead();
                    },
                    function (mensaje) {
                        $("#btnImprimirReporte_CCC").button("option", "disabled", true);
                        $("#btnCambiarCodigoCCC_Cat").button("option", "disabled", false);
                        $("#msjCambiarCodigoCatastral").html(mensaje);
                        gotoHead();
                    },
                    function (mensaje) {
                        $("#btnImprimirReporte_CCC").button("option", "disabled", true);
                        $("#btnCambiarCodigoCCC_Cat").button("option", "disabled", false);
                        $("#msjCambiarCodigoCatastral").html(mensaje);
                        gotoHead();
                    });
            adcoui("#btnImprimirDocumento_CCC", true);
            adcoui("#btnCancelarCCC_Cat", true);
        },
                function () {
                },
                function () {
                });
    }
    else
    if ($('#radMasivaCCC_Cat').is(':checked')) {
        dataPost.afectados = JSON.stringify(arreglo_CCC_Cat);
        ajaxGeneral("actualizarCodigoCatatral_Masivo.htm", dataPost,
                function () {
                    $("#btnCambiarCodigoCCC_Cat").button("option", "disabled", true);
                    $("#msjCambiarCodigoCatastral").html("<span class='lbinfo2'>Procesando...</span>");
                }, function (datar) {
            ejecutarSuccessDefault(datar,
                    function (mensaje, datar) {
                        $("#msjCambiarCodigoCatastral").html(mensaje);
                        $("#btnNuevoCambiarCodigoCCC_Cat").show();
                        $("#btnImprimirReporte_CCC").button("option", "disabled", false);
                        $("#btnReiniciarCCC_Cat").button("option", "disabled", true);
                        $("#btnImprimirDocumento_CCC").button("option", "disabled", true);

                        var datat = JSON.parse(datar);
                        if (datat != null) {
                            if (datat.length > 0) {
                                llenarTablaSumin_Errores(datat);
                                $("#dialog-ListadoErroresCC").dialog("open");
                            }
                        }
                        gotoHead();
                    },
                    function (mensaje) {
                        $("#msjCambiarCodigoCatastral").html("<span align='center'>Actualizando Tablas...</span>");
                        var datat = JSON.parse(datar);
                        llenarTablaSumin_Errores(datat);
                        $("#btnNuevoCambiarCodigoCCC_Cat").show();
                        //$("#btnCambiarCodigoCCC_Cat").hide();
                        $("#msjCambiarCodigoCatastral").html("");
                        $("#dialog-ListadoErroresCC").dialog("open");
                        gotoHead();
                    },
                    function (mensaje) {
                        $("#msjCambiarCodigoCatastral").html(mensaje);
                        gotoHead();
                    });
        },
                function () {
                },
                function () {
                });
    }
//$("#btnCambiarCodigoCCC_Cat").button("option","disabled",false);
}



function obtenerInfoPredio(id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_sublote, funcion) {

    var dataPost = {
        id_provincia: id_provincia,
        id_distrito: id_distrito,
        id_sector: id_sector,
        id_manzana: id_manzana,
        id_lote: id_lote,
        id_sublote: id_sublote
    };
    ajaxGeneral("obtenerInfoPredio.htm", dataPost, function () {
    },
            function (datar) {
                ejecutarSuccessDefault(datar,
                        function (mensaje, datar) {
                            var datare = JSON.parse(datar);
                            funcion(datare);
                        },
                        function () {

                        },
                        function () {

                        });
            }, function () {

    }, function () {

    });
}


function subidmeFicheroCatastro() {
    setMensaje("#td_mensaje_subido_esc", "SUBIENDO ARCHIVO...", MSG.INFO);
    $.ajax_postup({
        url: $("#flujoSubirFicheroCastro").val() + "&_eventId=subelo",
        file_ele_ids: ['archivoSubirFicheroCastro'],
        tamanio: 1,
        data: {
            opcionSubirFicheroCastro: $("#opcionSubirFicheroCastro").val(),
            numInscripcionSubirFicheroCastro: $("#txtnumInscripcionSubirFicheroCastro").val(),
            tipoDocSubirFicheroCastro: $.trim($("#txtIdTipoDocAdjuntoAD_Cat").val()),
            numSolicitudSubirFicheroCastro: $("#txtnumSolicitudSubirFicheroCastro").val()
        },
        fracaso: function (mensaje) {
            $("#td_mensaje_subido_esc").html("<span class='lbFracaso'>" + mensaje + "</span>");
            $("#btn_esc_sube").button("option", "disabled", false);
        },
        success: function (data) {
            $("#divsubirFicherosCatastro").html('');
            $("#divsubirFicherosCatastro").html(data);
        }
    });
}

function obtenerInfoPredioDir(data, funcionAntes, funcionExito, funcionError, funcionCompleto) {
    ajaxGeneral("infoPredio.htm", {
        provincia: data.provincia,
        distrito: data.distrito,
        sector: data.sector,
        manzana: data.manzana,
        lote: data.lote,
        sublote: data.sublote
    }, function () {
        funcionAntes();
    }, function (datare) {
        funcionExito(datare);
    }, function (jqXHR, textStatus, errorThrown) {
        funcionError(jqXHR, textStatus, errorThrown);
    }, function () {
        funcionCompleto();
    });
}

function obtenerPredioPadre(numpredio, funcionAntes, funcionExito) {
    ajaxGeneral("tienePredioPadre.htm", {
        predio: numpredio
    }, function () {
        funcionAntes();
    }, function (datare) {
        funcionExito(datare);
    }, function () {
    }, function () {
    }
    );
}

function obtenerPrediosHijosDeSuministro(num_inscripcion, funcionAntes, funcionExito, funcionError, funcionCompleto) {
    ajaxGeneral("obtenerPrediosHijosDeSuministro.htm", {
        num_inscripcion: num_inscripcion
    }, function () {
        funcionAntes();
    }, function (datare) {
        funcionExito(datare);
    }, function () {
    }, function () {
        funcionCompleto();
    });
}

function buscarPorCategoriaYAmbito(data, funcionAntes, funcion_success, funcion_error, funcion_complete) {
    ajaxGeneral("buscarPorCategoriaYAmbito.htm", {
        idCategoria: data.idCategoria,
        idAmbito: data.idAmbito
    },
    function () {
        funcionAntes();
    },
            function (datar) {
                funcion_success(datar);

            }, function () {
    }, function () {
        funcion_complete();
    }, false);
}


function cargaPredio(numPredio) {
    limpiaResultadosSuministros();
    ajaxGeneral("buscarInfoPredioPorNumPredio.htm", {
        numPredio: numPredio
    }, function () {
        bloqueaContenedor('#cat_buscarSuministroPorPredioPadre');
    },
            function (datar) {
                ejecutarSuccessDefault(datar, function (msg, data) {
                    bloqueaContenedor('#cat_buscarSuministroPorPredioPadre');
                    $("#mensajeBSP_Cat").html(msg);
                    var datar = JSON.parse(data);
                    $('#txtCodigoCatastral_Cat').val(datar.codCatastral);
                    $('#txtEstadoPredio_Cat').val(datar.estadoPredio);
                    $('#txtTipoSuministro_Cat').val(datar.tipoSuministro);
                    $('#txtTitularSuministro_Cat').val(datar.titularSuministro);
                    $('#txtTipoServicio_Cat').val(datar.tipoServicio);
                    $('#txtPoseeSuministro_Cat').val(datar.existeSuministro);
                    $('#txtNumSuministro_Cat').val(datar.numSuministro);
                    if (datar.tipoSuministro !== '') {
                        var deudaExiste = (datar.montoDeuda == null) ? '' : ((datar.montoDeuda !== '0.00') ? 'SI' : 'NO');
                        $('#txtPoseeDeuda_Cat').val(deudaExiste);
                        $('#txtMontoDeuda_Cat').val(datar.montoDeuda);
                        var lista_categorias = datar.listaCategorias;
                        if (lista_categorias)
                            $("#txtCategoria_Cat").val(getDescripcionCategoriasFromListTO(lista_categorias));
                        if (datar.diametroConagua != null) {
                            $('#divInfoConAgua').fadeIn();
                            $('#txtSituacionConagua_Cat').val(datar.situacionConagua);
                            $('#txtDiametroConagua_Cat').val(datar.diametroConagua);
                        }
                        if (datar.diametroCodesa != null) {
                            $('#divInfoConDesague').fadeIn();
                            $('#txtSituacionCodesa_Cat').val(datar.situacionCodesa);
                            $('#txtDiametroCodesa_Cat').val(datar.diametroCodesa);
                        }
                    }

                }, function (msg) {
                    $("#mensajeBSP_Cat").html(msg);
                }, function (msg) {
                    $("#mensajeBSP_Cat").html(msg);
                });
            }, function () {
    }, function () {
        desbloqueaContenedor('#cat_buscarSuministroPorPredioPadre');
    }, false);
}

function modificarAmbito(numCategoria, numAmbito) {
    ajaxGeneral('modificarAmbitoPorNumCategoria.htm', {
        numPredio: numCategoria,
        numAbito: numCategoria
    }, function () {
    }, function (datare) {
        bloqueaContenedor('#div_Mant_Tabla_Categoria');
    }, function () {
    }, function () {
        desbloqueaContenedor('#cat_buscarSuministroPorPredioPadre');
    });
}



// MANTENIMIENTO CATEGORIA

// FIN MANTENIMIENTO CATEGORIA

// MANTENIMIENTO SECTOR COMERCIAL
function crearTablaSectorMSC_Cat(tabla, pie) {
    var c = ['ID SECTOR', 'NUM. SEC. COMERCIAL', 'DESCRIPCI&Oacute;N', 'PROVINCIA', 'DISTRITO'];
    var cm = [{
            name: 'id',
            index: 'id',
            width: 3,
            align: 'center',
            hidden: true
        }, {
            name: 'acc',
            index: 'acc',
            width: 3,
            align: 'center'
        }, {
            name: 'desc',
            index: 'desc',
            width: 8,
            align: 'left'
        }, {
            name: 'prov',
            index: 'prov',
            width: 2,
            align: 'center'
        },
        {
            name: 'dist',
            index: 'dist',
            width: 2,
            align: 'center'
        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 650,
        caption: 'SECTOR COMERCIAL',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [10, 15, 20],
        viewrecords: true,
        viewGrid: true,
        hidegrid: false,
        pager: pie
    });
    $(tabla).navGrid(pie, {
        search: true,
        edit: false,
        add: false,
        del: false,
        searchtext: "Buscar"
    });
    $.addFuncBuscar(tabla);
    $(tabla).trigger('reloadGrid');
    $(tabla)[0].triggerToolbar();
    $.addBtnImprimir(tabla);
}
// FIN MANTENIMIENTO SECTOR COMERCIAL

//DOC ESCANEADOS

function llenaTablaDocumentosDownDoc_Cat(datar) {
    $("#tabla_DocumentoDownDoc_Cat").html("<table id='list_DocumentoDownDoc_Cat'></table><div id='plist_DocumentoDownDoc_Cat'></div>");
    jQuery("#list_DocumentoDownDoc_Cat").jqGrid({
        data: datar,
        datatype: "local",
        height: "auto",
        width: 550,
        rowNum: 10,
        rowList: [10],
        colNames: ['DESCARGA', 'TIPO DOCUMENTO', 'ID TIPO DOCUMENTO', 'NUM DOCUMENTO', 'OPERADOR', 'FECHA SUBIDA'],
        colModel: [
            {
                name: 'descarga',
                index: 'descarga',
                width: 2,
                align: 'center'
            },
            {
                name: 'tipoDocumento',
                index: 'tipoDocumento',
                width: 3,
                align: 'center'
            },
            {
                name: 'idTipoDocumento',
                index: 'idTipoDocumento',
                width: 3,
                align: 'left',
                hidden: true
            },
            {
                name: 'numDocumento',
                index: 'numDocumento',
                width: 3,
                align: 'center'
            },
            {
                name: 'idOperador',
                index: 'idOperador',
                width: 2,
                align: 'center'
            },
            {
                name: 'fecha',
                index: 'fecha',
                width: 3,
                align: 'center'
            }
        ],
        pager: "#plist_DocumentoDownDoc_Cat",
        viewrecords: true,
        caption: "DOCUMENTOS OBTENIDOS"
    });
    $.addBtnImprimir("#list_DocumentoDownDoc_Cat");
}

//COPIADO DE funcionesAjaxFacturacion,

function crearTablaGrupo_Cat(tabla, pie) {
    var c = ['ID', 'NUM GRUPO', 'DESCRIPCI&Oacute;N','HABILITADO'];
    var cm = [
        {
            name: 'id',
            index: 'id',
            width: 3,
            align: 'center',
            hidden: true,
            search: false
        },
        {
            name: 'idGrupo',
            index: 'idGrupo',
            width: 100,
            align: 'center',
            search: false
        },
        {
            name: 'descripcion',
            index: 'descripcion',
            width: 470,
            search: true
        },
        {
            name: 'flagHabilitado',
            index: 'flagHabilitado',
            width: 80,
            align: 'center',
            search: true
        }
    ];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 650,
        caption: 'GRUPOS',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 15,
        rowList: [10, 15, 20],
        viewrecords: true,
        viewGrid: true,
        hidegrid: false,
        pager: pie
    });
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla);
    $.addFuncBuscar(tabla);
}
