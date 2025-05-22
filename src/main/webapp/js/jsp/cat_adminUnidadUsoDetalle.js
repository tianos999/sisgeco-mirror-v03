
var tbProAUUD_Cat = "#tabla_prorrateoAUUD_Cat";
var mensajeAUUD_Cat = "#mensajeAUUD_Cat";
var unidadUsoAUUD_Cat;
var esNuevoAUUD_Cat;
var listaViejaAUUD_Cat = [];
var idTipoConsumoAUUD_Cat;

var UNIFAMILIAR = 1;
var MULTIFAMILIAR_P = 2;
var MULTIFAMILIAR_AC = 3;
var MULTIFAMILIAR_S = 4;
function iniciar_cat_adminUnidadUsoDetalle(esNuevo, listaTipoConsumo, listaTipoDocumento, listaCategorias, tipoSuministroT, listaTipoNegocio, listaTipoConsumoUU, tipoConsumoT) {
    esNuevoAUUD_Cat = esNuevo;
    if (esNuevoAUUD_Cat === false) {
        idTipoConsumoAUUD_Cat = $("#txtIdConsumoAUUD_Cat").val();
    } else {
        idTipoConsumoAUUD_Cat = tipoConsumoT;
        $("#txtProrrateoAUUD_Cat").val("0.00");
    }

    crearComponentes_cat_adminUnidadUsoDetalle(listaTipoConsumoUU, listaTipoDocumento, listaCategorias, listaTipoNegocio);
    registrarEventos_cat_adminUnidadUsoDetalle();
    iniciarVista_cat_adminUnidadUsoDetalle();
    if (tipoSuministroT == UNIFAMILIAR) {
        $("#txtProrrateoAUUD_Cat").attr("readonly", true);
        saltoSiguiente("#txtNumHabitantesAUUD_Cat", "#txtIdCiiuAUUD_Cat");
    }
}

function iniciarVista_cat_adminUnidadUsoDetalle() {
    if (esNuevoAUUD_Cat === false) {
        $("#btn_buscarCliente_AUUD_Cat").hide();
        cambioCategoria($("#txtIdCategoriaAUUD_Cat").val());
    } else {
        $("#btn_NuevoCliente_AUUD_Cat").hide();
        asignarValorAC("#txtIdConsumoAUUD_Cat", "#txtDescConsumoAUUD_Cat", idTipoConsumoAUUD_Cat);
    }
    $("#btn_DarBaja_AUUD_Cat").hide();
    $("#txtIdCategoriaAUUD_Cat").focus();
}

function crearComponentes_cat_adminUnidadUsoDetalle(listaTipoConsumo, listaTipoDocumento, listaCategorias, listaTipoNegocio) {

    crearTabla_UnidadProrrateo_AUUD_Cat();
    $("#btn_Guardar_AUUD_Cat").button();
    estilizaBoton("#btn_Guardar_AUUD_Cat", BTN.GUARDAR);
    $("#btn_buscarCliente_AUUD_Cat").button();
    estilizaBoton("#btn_buscarCliente_AUUD_Cat", BTN.BUSCAR);
    $("#btn_DarBaja_AUUD_Cat").button();
    estilizaBoton("#btn_DarBaja_AUUD_Cat", BTN.ELIMINAR);
    $("#btn_Regresar_AUUD_Cat").button();
    estilizaBoton("#btn_Regresar_AUUD_Cat", BTN.ATRAS_REGRESAR);
    $("#btn_NuevoCliente_AUUD_Cat").button();
    estilizaBoton("#btn_NuevoCliente_AUUD_Cat", BTN.NUEVO);
    //crearDialogMensajeConfirmacion(divDialog, funcionOpen, funcionAceptar, funcionCancelar, mensaje, width, height, aceptar, cancelar, cerrarDespuesOK, miTitulo)
    crearDialogMensajeConfirmacion("#dialog-ConfirmaCambioTipoConsumoUnidadU_AUUD_Cat", null,
            function () {
                $("#txtIdCategoriaAUUD_Cat").focus();
            },
            function () {
                asignarValorAC("#txtIdConsumoAUUD_Cat", "#txtDescConsumoAUUD_Cat", idTipoConsumoAUUD_Cat);
                $("#txtIdCategoriaAUUD_Cat").focus();

            }, "\n\
        SI CAMBIA EL TIPO DE CONSUMO DE ESTA UNIDAD DE USO, TAMBI&Eacute;N CAMBIAR&Aacute; EN LAS DEMAS UNIDADES DE USO .</br>\n\
        &#191;ESTA SEGURO DE CAMBIAR EL TIPO DE CONSUMO?");

    cargaDataAutoComp(listaTipoConsumo, "#txtIdConsumoAUUD_Cat", "#txtDescConsumoAUUD_Cat", "#txtIdCategoriaAUUD_Cat",
            function (idTipoConsumo) {
                if (idTipoConsumo != idTipoConsumoAUUD_Cat) {
                    $("#dialog-ConfirmaCambioTipoConsumoUnidadU_AUUD_Cat").dialog("open");
                }
            });//No se pone idTablaTipo por ser lista filtrada
    cargaDataAutoComp(listaTipoDocumento, "#txtIdTipoDocumAUUD_Cat", "#txtDescTipoDocumAUUD_Cat", "#txtIdClienteAUUD_Cat",
            function (idTipoDoc) {
                maxlengthTipoDocCliente(idTipoDoc, "#txtIdClienteAUUD_Cat");
                $("#txtIdClienteAUUD_Cat").val("");
            }, null, "3007");
    cargaDataAutoComp(listaCategorias, "#txtIdCategoriaAUUD_Cat", "#txtDescCategoriaAUUD_Cat", "#txtNumHabitantesAUUD_Cat", function (idcat) {
        cambioCategoria(idcat);
    }, null, null, function () {
        obtenerCategoriasAUUD_Cat();
    });

    cargaDataAutoComp(listaTipoNegocio, "#txtIdTipoNegocioAUUD_Cat", "#txtDescTipoNegocioAUUD_Cat", "#txtRucAUUD_Cat",
            function (idTipoNegocio) {
                //  maxlengthTipoDocCliente(idTipoDoc, "#txtIdClienteAUUD_Cat");
                //  $("#txtIdClienteAUUD_Cat").val("");
            }, null, "9031");

    obtenerCIUU("#txtIdCiiuAUUD_Cat", "#txtDescCiiuAUUD_Cat", "#txtIdTipoDocumAUUD_Cat");
}

function verificarProrrateoAUUD_Cat(tabla) {
    try {
        var data = eval($(tabla).getGridParam('data'));
        var suma = 0.0;
        for (var i in data) {
            if (Number(data[i].prorrateo) === 0)
                return 3;
            suma += Number(data[i].prorrateo);
            //console.log("data"+ i + ": "+ data[i].prorrateo);
        }
        suma = suma.toFixed(0);
        console.log("suma fixed 0: " + suma);
        return (suma === "100") ? 1 : 2;
    } catch (e) {
        console.log("error verificarProrrateoAUUD_Cat: " + e.toString());
        return 2;
    }
}

function actualizarSumaProrrateosAUUD_Cat() {
    var data = eval($(tbProAUUD_Cat).getGridParam('data'));
    var suma = Number(0);
    for (var i in data) {
        suma += Number(data[i].prorrateo);
    }
    suma = suma.toFixed(2);
    $("#lblSumaProrrateosAUUD_Cat").html(suma);
}


function registrarEventos_cat_adminUnidadUsoDetalle() {
    saltoSiguiente("#txtNumHabitantesAUUD_Cat", "#txtProrrateoAUUD_Cat", 2);

    /*Se va a modifcar desde la tabla el nuevo prorrateo
     * saltoSiguiente("#txtProrrateoAUUD_Cat","#txtIdCiiuAUUD_Cat", 'num', 6, function(){        
     var prorrateo = $("#txtProrrateoAUUD_Cat").val();
     if(prorrateo>100){
     setMensaje(mensajeAUUD_Cat,"EL PRORRATEO DEBE SER MENOR IGUAL A 100",3);
     }                
     var pro100 = verificarProrrateoAUUD_Cat(tbProAUUD_Cat);
     if(pro100 === 1){
     setMensaje(mensajeAUUD_Cat,"LA SUMA DE PRORRATEOS ES 100",2);
     }else{
     if(pro100===2)setMensaje(mensajeAUUD_Cat,"LA SUMA DE PRORRATEOS DEBE SER 100, ACTUALICE LOS PRORRATEOS",3);            
     else setMensaje(mensajeAUUD_Cat,"LA SUMA DE PRORRATEOS DEBE SER 100, ACTUALICE LOS PRORRATEOS",3);
     }
     actualizarSumaProrrateosAUUD_Cat();
     });*/
    saltoSiguiente("#txtIdCiiuAUUD_Cat", "#txtNombreComercialAUUD_Cat");
    saltoSiguiente("#txtIdTipoDocumAUUD_Cat", "#txtIdClienteAUUD_Cat");
    saltoSiguiente("#txtIdClienteAUUD_Cat", "#btn_buscarCliente_AUUD_Cat");
    
    saltoSiguiente("#txtNombreComercialAUUD_Cat", "#txtIdTipoNegocioAUUD_Cat");
    saltoSiguiente("#txtIdTipoNegocioAUUD_Cat", "#txtRucAUUD_Cat");
    saltoSiguiente("#txtRucAUUD_Cat", "#btn_Guardar_AUUD_Cat");

    $("#txtProrrateoAUUD_Cat").keyup(function (event) {
        var p = permiteOnkeyDown(event, 'num');
        if (p === true) {
            var id = obtenerProrrateo_AUUD_Cat(false);
            var dataTab = eval($(tbProAUUD_Cat).getGridParam('data'));
            dataTab[id].prorrateo = $("#txtProrrateoAUUD_Cat").val();
            $(tbProAUUD_Cat).jqGrid('setGridParam', {
                data: dataTab
            });
            $(tbProAUUD_Cat).trigger('reloadGrid');
            actualizarSumaProrrateosAUUD_Cat();
        }
        return p;
    });

    $("#btn_Regresar_AUUD_Cat").click(function () {
        var data = {
            numInscripcion: $("#hdn_num_inscripcion_AUUD_Cat").val()
        };
        cargaDinamicoComercial($("#idFlujo_AUUD_Cat").val(), "atrasAdminUnidadUso", "#miDivUnidadUso", data);
    });
    $("#btn_buscarCliente_AUUD_Cat").click(function () {
        var compUnid_AUUD_Cat = [{
                id: "#txtIdTipoDocumAUUD_Cat",
                descripcion: "TIPO_DOCUMENTO"
            }, {
                id: "#txtIdClienteAUUD_Cat",
                descripcion: "NUM_DOCUMENTO"
            }];
        var mensaje = evaluarCamposVacios(compUnid_AUUD_Cat);
        if ($.trim(mensaje).length != 0) {
            $(mensajeAUUD_Cat).html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            var tam = tamanioTipoDocCliente($.trim($("#txtIdTipoDocumAUUD_Cat").val()));
            if ($.trim($("#txtIdTipoDocumAUUD_Cat").val()) != '9') {
                if ($("#txtIdClienteAUUD_Cat").val().length != tam) {
                    $(mensajeAUUD_Cat).html("<span class='lbFracaso'> Debe escribir " + tam + " digitos</span>");
                    return;
                }
            }
            ajaxGeneral("buscarClientePK.htm", {
                tipoDocumento: $("#txtIdTipoDocumAUUD_Cat").val(),
                idCliente: $("#txtIdClienteAUUD_Cat").val()
            },
                    function () {
                        $(mensajeAUUD_Cat).html("<span class='lbinfo2'>BUSCANDO CLIENTE...</span>");
                        $("#txtNombreClienteAUUD_Cat").val("");
                        adcoui("#btn_Guardar_AUUD_Cat", false);
                        adcoui("#btn_Regresar_AUUD_Cat", false);
                    }, function (datar) {
                ejecutarSuccessDefault(datar, function (msg, data) {
                    $(mensajeAUUD_Cat).html(msg);
                    var datat = JSON.parse(data);
                    $("#txtNombreClienteAUUD_Cat").val(datat.nombreCompletoCliente);
                    $("#btn_NuevoCliente_AUUD_Cat").show();
                    $("#btn_buscarCliente_AUUD_Cat").hide();
                    $("#txtIdTipoDocumAUUD_Cat").attr("disabled", true);
                    $("#txtIdClienteAUUD_Cat").attr("disabled", true);
                }, function (msg) {
                    $(mensajeAUUD_Cat).html(msg);
                    $("#txtIdClienteAUUD_Cat").focus();
                }, function (msg) {
                    $(mensajeAUUD_Cat).html(msg);
                });
            }, function () {}, function () {
                adcoui("#btn_Guardar_AUUD_Cat", true);
                adcoui("#btn_Regresar_AUUD_Cat", true);
            }, true);

        }
    });

    $("#btn_NuevoCliente_AUUD_Cat").click(function () {
        adco("#txtIdTipoDocumAUUD_Cat", true);
        adco("#txtIdClienteAUUD_Cat", true);
        $("#btn_NuevoCliente_AUUD_Cat").hide();
        $("#btn_buscarCliente_AUUD_Cat").show();
        $("#txtNombreClienteAUUD_Cat").val("");
        $("#txtIdClienteAUUD_Cat").focus();
    });

    $("#btn_Guardar_AUUD_Cat").click(function () {
        var evaluar = evaluarCamposGuardarUUUUD_Cat();
        if (evaluar === true) {
            var pro100 = verificarProrrateoAUUD_Cat(tbProAUUD_Cat);
            if (pro100 === 1) {
                $("#dialog-ConfirmaGuardarUnidadU_AUUD_Cat").dialog("open");
            } else {
                if (pro100 === 2)
                    setMensaje(mensajeAUUD_Cat, "LA SUMA DE PRORRATEOS ES " + $("#lblSumaProrrateosAUUD_Cat").html() + ", DEBE SER IGUAL A 100", 3);
                else
                    setMensaje(mensajeAUUD_Cat, "HAY UNIDADES DE USO CON PRORRATEO 0.00. ASIGNE UN NUEVO VALOR. ", 3);
            }
        }
    });

    $("#btn_DarBaja_AUUD_Cat").click(function () {
        var pro100 = verificarProrrateoAUUD_Cat(tbProAUUD_Cat);
        if (pro100 === 1) {
            $("#dialog-ConfirmaDarBajaUnidadU_AUUD_Cat").dialog("open");
        } else {
            if (pro100 === 2)
                setMensaje(mensajeAUUD_Cat, "LA SUMA DE PRORRATEOS DE LAS UNIDADES DE USO DEBE SER 100 PARA PODER DAR DE BAJA A LA UNIDAD " + $("#lblnumUnidAUUD").val(), 3);
            else
                setMensaje(mensajeAUUD_Cat, "HAY UNIDADES DE USO CON PRORRATEO 0.00. ASIGNE UN NUEVO VALOR. ", 3);
        }
    });

    $("#chkOpGuardarAUUD_Cat").change(function () {
        var chk = valch("#chkOpGuardarAUUD_Cat");
        if (chk === true) {
            mostrarDivDatosAUUD_Cat();
        }
    });
    $("#chkOpDarBajaAUUD_Cat").change(function () {
        var chk = valch("#chkOpDarBajaAUUD_Cat");
        if (chk === true) {
            ocultarDivDatosAUUD_Cat();
        }
    });

    $("#chkAutomaticoAUUD_Cat").change(function () {
        var chk = valch("#chkAutomaticoAUUD_Cat");
        if (chk === true) {
            asignarProrrateosIgualesAUUD_Cat();
        } else {
            asignarListaViejaAUUD_Cat();
        }
    });

    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarUnidadU_AUUD_Cat", null,
            function () {
                guardarAUUD_Cat();
            }, null, "&#191;DESEA GUARDAR LOS DATOS DE LA UNIDAD USO?");

    crearDialogMensajeConfirmacion("#dialog-ConfirmaDarBajaUnidadU_AUUD_Cat",
            null, function () {
                darBajaAUUD_Cat();
            }, null, "&#191;DESEA DAR DE BAJA A LA UNIDAD USO?");

    $("#chkUnidUsoTemAUUD_Cat").change(function () {
        activaUnidadUsoTemporalAUUD_Cat();
    });

    buscaEscogeCliente({
        input: '#txtIdClienteAUUD_Cat',
        btn: "#btn_buscarCliente_AUUD_Cat",
        idTipoDoc: "#txtIdTipoDocumAUUD_Cat",
        descTipoDoc: "#txtDescTipoDocumAUUD_Cat"
    });
}

function cambioCategoria(idCategoria) {
    if (esCategoriaDomestica(idCategoria)) {
        $("#divDatosNegocioAUUD_Cat").hide();
    } else {
        $("#divDatosNegocioAUUD_Cat").show();
    }
    if (idCategoria == CATEGORIA.COMERCIAL || idCategoria == CATEGORIA.INDUSTRIAL) {
        $("#tdCIUUAUUD_Cat").html("(*) TIPO DE CIIU");
    } else {
        $("#tdCIUUAUUD_Cat").html("TIPO DE CIIU");
    }
}

function ocultarDivDatosAUUD_Cat() {
    var dataUU = eval($(tbProAUUD_Cat).getGridParam('data'));
    var dataNewUU = [];
    for (var i in dataUU) {
        if (dataUU[i].numUnidadUso != unidadUsoAUUD_Cat.numUnidadUso) {
            dataNewUU.push(dataUU[i]);
        }
    }
    $(tbProAUUD_Cat).clearGridData();
    $(tbProAUUD_Cat).jqGrid('setGridParam', {
        data: dataNewUU
    });
    $(tbProAUUD_Cat).trigger('reloadGrid');

    $("#chkAutomaticoAUUD_Cat").removeAttr("checked");

    $("#tdDatosAUUD_Cat").hide();
    $("#btn_DarBaja_AUUD_Cat").show();
    $("#btn_Guardar_AUUD_Cat").hide();
    $("#divDatosResponsableAUUD_Cat").hide();
    $("#divDatosNegocioAUUD_Cat").hide();
    actualizarSumaProrrateosAUUD_Cat();
}

function mostrarDivDatosAUUD_Cat() {
    var dataUU = eval($(tbProAUUD_Cat).getGridParam('data'));
    dataUU.push(unidadUsoAUUD_Cat);
    $(tbProAUUD_Cat).clearGridData();
    $(tbProAUUD_Cat).jqGrid('setGridParam', {
        data: dataUU
    });
    $(tbProAUUD_Cat).trigger('reloadGrid');

    $("#chkAutomaticoAUUD_Cat").removeAttr("checked");

    $("#tdDatosAUUD_Cat").show();
    $("#btn_DarBaja_AUUD_Cat").hide();
    $("#btn_Guardar_AUUD_Cat").show();
    $("#divDatosResponsableAUUD_Cat").show();
    cambioCategoria($("#txtIdCategoriaAUUD_Cat").val());
    actualizarSumaProrrateosAUUD_Cat();
}

function asignarProrrateosIgualesAUUD_Cat() {
    var dataUU = eval($(tbProAUUD_Cat).getGridParam('data'));
    var cantProrrateos = dataUU.length;
    var prorrateo = Number(100 / cantProrrateos);
    listaViejaAUUD_Cat = clonarObjeto(dataUU);
    prorrateo = prorrateo.toFixed(6);
    console.log("prorrateo: " + prorrateo);
    var i = 0;
    for (i in dataUU) {
        dataUU[i].prorrateo = prorrateo.valueOf();
        if (dataUU[i].numUnidadUsoC == 'Por Generar')
            $("#txtProrrateoAUUD_Cat").val(dataUU[i].prorrateo);
    }
    dataUU[i].prorrateo = Number((100 - prorrateo * (cantProrrateos - 1)));
    dataUU[i].prorrateo = dataUU[i].prorrateo.toFixed(6).valueOf();
    //console.log(dataUU.toSource());
    $(tbProAUUD_Cat).clearGridData();
    $(tbProAUUD_Cat).jqGrid('setGridParam', {
        data: dataUU
    });
    $(tbProAUUD_Cat).trigger('reloadGrid');

    actualizarSumaProrrateosAUUD_Cat();
}

function asignarListaViejaAUUD_Cat() {
    $(tbProAUUD_Cat).clearGridData();
    $(tbProAUUD_Cat).jqGrid('setGridParam', {
        data: listaViejaAUUD_Cat
    });
    $(tbProAUUD_Cat).trigger('reloadGrid');
    $("#txtProrrateoAUUD_Cat").val($(tbProAUUD_Cat).getCell("000", 'prorrateo'));
    actualizarSumaProrrateosAUUD_Cat();
}

function evaluarCamposGuardarUUUUD_Cat() {
    var compUnid_AUUD_Cat = [
        {
            id: "#txtIdCategoriaAUUD_Cat",
            descripcion: "CATEGOR&Iacute;A"
        },

        {
            id: "#txtIdConsumoAUUD_Cat",
            descripcion: "CONSUMO"
        },

        {
            id: "#txtNumHabitantesAUUD_Cat",
            descripcion: "N\xB0_HABITANTES"
        },

        {
            id: "#txtIdClienteAUUD_Cat",
            descripcion: "NRO_DOCUMENTO"
        },

        {
            id: "#txtNombreClienteAUUD_Cat",
            descripcion: "NOMBRE_CLIENTE"
        }
    ];

    var idCategoria = $("#txtIdCategoriaAUUD_Cat").val();
    if (idCategoria == CATEGORIA.COMERCIAL || idCategoria == CATEGORIA.INDUSTRIAL) {
        compUnid_AUUD_Cat = compUnid_AUUD_Cat.concat({
            id: "#txtIdCiiuAUUD_Cat",
            descripcion: "CIIU"
        });
    }
    if (!esCategoriaDomestica(idCategoria)) {
        compUnid_AUUD_Cat = compUnid_AUUD_Cat.concat({
            id: "#txtNombreComercialAUUD_Cat",
            descripcion: "NOMBRE_COMERCIAL"
        });
        compUnid_AUUD_Cat = compUnid_AUUD_Cat.concat({
            id: "#txtIdTipoNegocioAUUD_Cat",
            descripcion: "TIPO_DE_NEGOCIO"
        });
    }
    if ($("#chkUnidUsoTemAUUD_Cat").is(":checked")) {
        compUnid_AUUD_Cat.push({
            id: "#txtDurTemUniUsoAUUD_Cat",
            descripcion: "DURACION"
        })
    }
    var mensaje = evaluarCamposVacios(compUnid_AUUD_Cat);
    if ($.trim(mensaje).length != 0) {
        setMensaje(mensajeAUUD_Cat, "CAMPOS FALTANTES: " + mensaje, 3);
        return false;
    } else {
        return validarRUC();
    }
}

function validarRUC(){
    if($.trim($("#txtRucAUUD_Cat").val()).length != 0 && !validaRUC($.trim($("#txtRucAUUD_Cat").val()))){
        setMensaje(mensajeAUUD_Cat, "RUC INV&Aacute;LIDO", 3);
        return false;
    }
    setMensaje(mensajeAUUD_Cat, "", 0);
    return true;
}

function esCategoriaDomestica(idCategoria) {
    return idCategoria == CATEGORIA.DOMESTICA_1 || idCategoria == CATEGORIA.DOMESTICA_2;
}

function obtenerDataGuardarAUUD_Cat() {
    var data = {};
    var dataTablaUnidP_AUUD_Cat = eval($(tbProAUUD_Cat).getGridParam('data'));
    var numero = isNumeric($("#lblnumUnidAUUD").val());
    data.numUnidadUso = numero === true ? Number($("#lblnumUnidAUUD").val()) : "";
    data.numInscripcion = $("#lblnumSumiAUUD").val();
    data.idCategoria = $("#txtIdCategoriaAUUD_Cat").val();
    data.idConsumo = $("#txtIdConsumoAUUD_Cat").val();
    data.numHabitantes = $("#txtNumHabitantesAUUD_Cat").val();
    data.idciiu = $("#txtIdCiiuAUUD_Cat").val();
    data.idTipoDocumento = $("#txtIdTipoDocumAUUD_Cat").val();
    data.idCliente = $("#txtIdClienteAUUD_Cat").val();
    data.prorrateo = $("#txtProrrateoAUUD_Cat").val();
    data.flagTemporal = $("#chkUnidUsoTemAUUD_Cat").is(":checked") ? true : false;
    data.duracion = $("#chkUnidUsoTemAUUD_Cat").is(":checked") ? $("#txtDurTemUniUsoAUUD_Cat").val() : -1;
    data.unidades = JSON.stringify(dataTablaUnidP_AUUD_Cat);
    if (!esCategoriaDomestica(data.idCategoria)) {
        data.rucNegocio = $("#txtRucAUUD_Cat").val();
        data.idTipoNegocio = $("#txtIdTipoNegocioAUUD_Cat").val();
        data.nombreComercial = $("#txtNombreComercialAUUD_Cat").val();
    }
    return data;
}

function obtenerDataDarBajaAUUD_Cat() {
    var data = {};
    var dataTablaUnidP_AUUD_Cat = eval($(tbProAUUD_Cat).getGridParam('data'));
    data.numUnidadUso = Number($("#lblnumUnidAUUD").val());
    data.unidades = JSON.stringify(dataTablaUnidP_AUUD_Cat);
    return data;
}

function guardarAUUD_Cat() {
    var data = obtenerDataGuardarAUUD_Cat();
    var exito = false;
    var url;
    if (esNuevoAUUD_Cat === true) {
        url = "registrarUnidadUso.htm";
    } else {
        url = "actualizarUnidadUso.htm";
    }
    ajaxGeneral(url, data, function () {
        $(mensajeAUUD_Cat).html("<span class='lbinfo'>GUARDANDO UNIDAD DE USO...</span>");
        adcoui("#btn_DarBaja_AUUD_Cat", false);
        adcoui("#btn_Guardar_AUUD_Cat", false);
        adcoui("#btn_Regresar_AUUD_Cat", false);
        adcoui("#btn_NuevoCliente_AUUD_Cat", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            exito = true;
            setMensaje(mensajeAUUD_Cat, msg, 0);
            gotoHead();
            setTimeout(function () {
                $("#btn_Regresar_AUUD_Cat").click();
            }, T_NORMAL);
        }, function (msg) {
            setMensaje(mensajeAUUD_Cat, msg, 0);
        }, function (msg) {
            setMensaje(mensajeAUUD_Cat, msg, 0);
        });
    }, function () {}, function () {
        if (esNuevoAUUD_Cat !== true) {
            adcoui("#btn_DarBaja_AUUD_Cat", !exito);
        }
        adcoui("#btn_Guardar_AUUD_Cat", !exito);
        adcoui("#btn_Regresar_AUUD_Cat", true);
        adcoui("#btn_NuevoCliente_AUUD_Cat", !exito);
    }, true);
}

function darBajaAUUD_Cat() {
    var data = obtenerDataDarBajaAUUD_Cat();
    var exito = false;
    ajaxGeneral("darBajaUnidadUso.htm", data, function () {
        setMensaje(mensajeAUUD_Cat, "ACTUALIZANDO UNIDADES DE USO...", 2);
        adcoui("#btn_DarBaja_AUUD_Cat", false);
        adcoui("#btn_Regresar_AUUD_Cat", false);
        adcoui("#btn_NuevoCliente_AUUD_Cat", false);
    },
            function (datar) {
                ejecutarSuccessDefault(datar, function (msg, data) {
                    setMensaje(mensajeAUUD_Cat, msg, 0);
                    $("#dialog-ConfirmaDarBajaUnidadU_AUUD_Cat").dialog('close');
                    exito = true;
                    setTimeout(function () {
                        $("#btn_Regresar_AUUD_Cat").click();
                    }, T_NORMAL);
                }, function (msg) {
                    setMensaje(mensajeAUUD_Cat, msg, 0);
                }, function (msg) {
                    setMensaje(mensajeAUUD_Cat, msg, 0);
                });
            }, function (a, b, errorThrow) {
        $(mensajeAUUD_Cat).html(errorThrow);
    }, function () {
        adcoui("#btn_DarBaja_AUUD_Cat", !exito);
        adcoui("#btn_Guardar_AUUD_Cat", !exito);
        adcoui("#btn_Regresar_AUUD_Cat", true);
        adcoui("#btn_NuevoCliente_AUUD_Cat", !exito);
    }, false);
}

function crearTabla_UnidadProrrateo_AUUD_Cat() {
    var lastSel;
    var boo = false;

    var opciones = {
        datatype: "local",
        url: 'clientArray',
        editurl: 'clientArray',
        cellsubmit: 'clientArray',
        height: 'auto',
        width: '270',
        rowNum: 20,
        rowList: [20, 40],
        colNames: ['NUM.UNIDA', 'NUM.UNIDAD', 'CATEGOR&Iacute;A', 'PRORRATEO'],
        colModel: [
            {
                name: 'numUnidadUso',
                index: 'numUnidadUso',
                width: 2,
                align: 'center',
                sorttype: "int",
                sortable: false,
                hidden: true,
                key: true
            }, {
                name: 'numUnidadUsoC',
                index: 'numUnidadUsoC',
                width: 2,
                sortable: false,
                sorttype: "int",
                align: 'center'
            },
            {
                name: 'descCategoria',
                index: 'descCategoria',
                width: 2,
                sortable: false,
                align: 'center'
            },
            {
                name: 'prorrateo',
                index: 'prorrateo',
                width: 2,
                align: 'center',
                sortable: false,
                editable: true,
                editrules: {
                    number: true,
                    maxValue: 100,
                    required: true,
                    minValue: 0
                },
                editoptions: {
                    dataEvents: [
                        {
                            type: 'keydown',
                            fn: function (e) {
                                var p = permiteOnkeyDown(e, "num");
                                if (p && (e.keyCode ? e.keyCode : e.which) == 13) {
                                    jQuery(tbProAUUD_Cat).saveRow(lastSel, true, 'clientArray');
                                    var prorrateo = obtenerProrrateo_AUUD_Cat(true);
                                    $("#txtProrrateoAUUD_Cat").val(prorrateo);
                                    actualizarSumaProrrateosAUUD_Cat();
                                }
                                return p;
                            }
                        }, {
                            type: 'blur',
                            fn: function (e) {
                                jQuery(tbProAUUD_Cat).saveRow(lastSel, true, 'clientArray');
                                var prorrateo = obtenerProrrateo_AUUD_Cat(true);
                                $("#txtProrrateoAUUD_Cat").val(prorrateo);
                                actualizarSumaProrrateosAUUD_Cat();
                            }
                        }
                    ]
                },
                formatter: 'number',
                formatoptions: {decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 6}
                //formatter: {number : {decimalSeparator:".", thousandsSeparator: " ", decimalPlaces: 3, defaultValue: '0.00'}}
            }
        ],
        pager: "#ptabla_prorrateoAUUD_Cat",
        viewrecords: true,
        sortname: 'numUnidadUso',

        onSelectRow: function (id) {
            if ((id && id !== lastSel) || !boo) {
                jQuery(tbProAUUD_Cat).saveRow(lastSel, true, 'clientArray');
                jQuery(tbProAUUD_Cat).editRow(id, true);
                boo = false;
            }
            lastSel = id
        },
        afterInsertRow: function (rowid, rowdata, rowelem) {
            var numUnidadUso = 0;
            if (esNuevoAUUD_Cat === true) {
                if (rowid == '000') {
                    $("#" + rowid).find('td').each(function (i) {
                        $(this).parent().css('background', 'yellow');
                    });
                }
            } else {
                numUnidadUso = $("#lblnumUnidAUUD").val();
                if (rowdata.numUnidadUso == numUnidadUso) {
                    unidadUsoAUUD_Cat = rowdata;
                    $("#" + rowid).find('td').each(function (i) {
                        $(this).parent().css('background', 'yellow');
                    });
                }
            }
        },
        modal: false,
        groupingView: {
            groupField: ['numUnidadUso']
        },
        caption: 'Prorrateos de Unidades de Uso a actualizar'
    };
    tableToGrid(tbProAUUD_Cat, opciones);
    $(tbProAUUD_Cat).trigger('reloadGrid');
    $.addBtnImprimir(tbProAUUD_Cat);
}

function obtenerProrrateo_AUUD_Cat(val) {
    var dataTab = eval($(tbProAUUD_Cat).getGridParam('data'));
    var id = 0;
    for (var i in dataTab) {
        var uu = dataTab[i];
        if (esNuevoAUUD_Cat === true) {
            var esNumero = isNumeric(uu.numUnidadUso);
            if (!esNumero) {
                id = i;
                break;
            }
        } else {
            var numero = $("#lblnumUnidAUUD").val();
            if (numero == uu.numUnidadUso) {
                id = i;
                break;
            }
        }
    }
    if (val === true) {
        return dataTab[id].prorrateo;
    } else {
        return id;
    }
}

function activaUnidadUsoTemporalAUUD_Cat() {
    if ($("#chkUnidUsoTemAUUD_Cat").is(":checked")) {
        $("#txtDurTemUniUsoAUUD_Cat").attr('disabled', false);
        $("#txtDurTemUniUsoAUUD_Cat").focus();
    } else {
        $("#txtDurTemUniUsoAUUD_Cat").attr('disabled', true);
    }
}

function obtenerCategoriasAUUD_Cat() {
    obtenerCategorias("#txtIdCategoriaAUUD_Cat", "#txtDescCategoriaAUUD_Cat", "#txtNumHabitantesAUUD_Cat", function (idcat) {
        if (idcat == CATEGORIA.COMERCIAL || idcat == CATEGORIA.INDUSTRIAL) {
            $("#tdCIUUAUUD_Cat").html("(*) TIPO DE CIIU");
        } else {
            $("#tdCIUUAUUD_Cat").html("TIPO DE CIIU");
        }
    }, false, null, null, function () {
        obtenerCategoriasAUUD_Cat()
    });
}