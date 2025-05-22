/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

var tipoSuministroRS_Cat;
var datosPredio_Cat;
var datosSuministro_Cat;
var obligatorioCiiuRS_Cat;
var suministroRS_Cat;
var AGUA_DESAGUE = 1;
var AGUA = 2;
var DESAGUE = 3;
var VALOR_ASIGNADO = 4;
var rutasRepartoRS_Cat;
var rutasLecturaRS_Cat;
function inicia_registrarSuministro_Cat(suministro, fecha, datosSuministro, datosPredio) {

    tipoSuministroRS_Cat = suministro.tipoSuministro;
    suministroRS_Cat = suministro;
    datosPredio_Cat = datosPredio;
    datosSuministro_Cat = datosSuministro;

    crearComponentesRS_Cat(fecha);
    asignarEventosRS_Cat();

    if (datosPredio_Cat != null) {
        $("#txtNumContratoRS_Cat").val(datosPredio_Cat.numContrato);
    }

    if (datosSuministro_Cat != null) {
        autocompletarDatosSuministro();
    }

    iniciarComportamientoUURS_Cat();
}

function iniciarComportamientoUURS_Cat() {
    $("#radIgualTitularSuministroUURS_Cat").removeAttr("checked");
    $("#radIgualDirUUS_Cat").attr("disabled", true);
    $("#radIgualDirUUS_Cat").removeAttr("checked");
    $("#btnBuscarClienteUURS_Cat").show();
    $("#btnNuevoClienteUURS_Cat").hide();
    $("#btnAceptarDirClienteUURS_Cat").hide();
    $("#trClienteRUCUURS_Cat").hide();
    $("#trClienteNaturalUURS_Cat").show();
    $(".rstClienteDirUnidUsoRS_Cat").val("");
    $(".rstClienteDirUnidUsoRS_Cat").attr("disabled");
    $(".rstClienteUnidUsoRS_Cat").val("");
    $(".rstClienteUnidUsoRS_Cat").attr("disabled");
    $("#divDatUURS_Cat").find(":input").val("");
    ocultarDivControlesDirUUS_Cat();
    $("#txtIdTipoDocClienteUURS_Cat").attr("disabled", false);
    $("#txtDocClienteUURS_Cat").attr("disabled", false);
}

function crearComponentesRS_Cat(fecha) {
    $('#tabs_regsum').crearTabs();
    $("#tabs_regsum").tabs({
        disabled: [4]
    });

    $("#txtFechaConAguaDatCompRUF_Cat").datepicker({
        firstDay: 1,
        maxDate: fecha
    });
    $("#txtFechaConDesaDatCompRUF_Cat").datepicker({
        firstDay: 1,
        maxDate: fecha
    });
    ejecutarAccionChangeComponente("#txtFechaConAguaDatCompRUF_Cat", function () {
        $("#txtIdDiamConAguaDatComp_Cat").focus();
    });
    ejecutarAccionChangeComponente("#txtFechaConDesaDatCompRUF_Cat", function () {
        $("#txtIdDiamConDesaDatComp_Cat").focus();
    });

    $("#btnCancelarSuministroRS_Cat").button();
    $("#btnGuardarSuministroRS_Cat").button();
    $("#btnAceptarDirTitular_Cat").button();

    $("#btnAceptarDirClienteUURS_Cat").button();
    $("#btnVerAgregadosUnidUsoRF_Cat").button();
    $("#btnDetallePredioDirRS_Cat").button();
    $("#btnDetalleTitularSumRS_Cat").button();
    $("#btnDetalleTitularDirSumRS_Cat").button();
    $("#btnDetalleDirTitularPredioRS_Cat").button();
    $("#btnBuscarClienteUURS_Cat").button();
    $("#btnNuevoTitularRS_Cat").button();
    $("#btnBuscarTitularRS_Cat").button();
    $("#btnActualizarUnidUsoRF_Cat").button();
    $("#btnCancelarUnidUsoRF_Cat").button();
    $("#btnAsignarProrrateoAutoRS_Cat").button();
    $("#btnNuevoClienteUURS_Cat").button();

    $("#btnVerSecuenciaRSSR_Cat").button();
    $("#btnSecuenciarRSSR_Cat").button();

    $("#btnVerSecuenciaRSSL_Cat").button();
    $("#btnSecuenciarRSSL_Cat").button();

    estilizaBoton("#btnGuardarSuministroRS_Cat", BTN.GUARDAR);
    estilizaBoton("#btnCancelarSuministroRS_Cat", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnNuevoClienteUURS_Cat", BTN.NUEVO);
    estilizaBoton("#btnCancelarUnidUsoRF_Cat", BTN.CANCELAR);
    estilizaBoton("#btnActualizarUnidUsoRF_Cat", BTN.EDITAR);
    estilizaBoton("#btnBuscarTitularRS_Cat", BTN.BUSCAR);
    estilizaBoton("#btnNuevoTitularRS_Cat", BTN.NUEVO);
    estilizaBoton("#btnAceptarDirTitular_Cat", BTN.ACEPTAR);
    estilizaBoton("#btnAceptarDirClienteUURS_Cat", BTN.ACEPTAR);
    estilizaBoton("#btnAsignarProrrateoAutoRS_Cat", BTN.GENERAR);
    estilizaBoton("#btnBuscarClienteUURS_Cat", BTN.BUSCAR);
    estilizaBoton("#btnNuevoClienteUURS_Cat", BTN.NUEVO);

    estilizaBoton("#btnVerSecuenciaRSSR_Cat", BTN.BUSCAR);
    estilizaBoton("#btnSecuenciarRSSR_Cat", BTN.GUARDAR);

    estilizaBoton("#btnVerSecuenciaRSSL_Cat", BTN.BUSCAR);
    estilizaBoton("#btnSecuenciarRSSL_Cat", BTN.GUARDAR);

    $("#dialog-ConfirmaCancelarRS_Cat").dialog("destroy");
    $("#dialog-DetalleDireccionRS_Cat").dialog("destroy");
    $("#dialog-ConfirmaGuardarRS_Cat").dialog("destroy");

    $("#dialog-DetalleDireccionRS_Cat").dialog({
        closeOnEscape: false,
        autoOpen: false,
        height: 260,
        width: 600,
        resizable: false,
        modal: true,
        title: "DETALLE DIRECCION",
        buttons: {
            Aceptar: function () {
                $(this).dialog("close");
            }
        }
    });
    $("#dialog-ConfirmaCancelarRS_Cat").dialog({
        closeOnEscape: false,
        autoOpen: false,
        height: 140,
        width: 300,
        resizable: false,
        modal: true,
        title: "REGISTRAR SUMINISTRO",
        open: function () {
            $("#msjCancelarRS_Cat").html("<span class='textUpper'><b>&#191; DESEA SALIR DEL REGISTRO DEL SUMINISTRO " + suministroRS_Cat.descTipoSuministro + " ?</b></span>");
        },
        buttons: {
            Aceptar: function () {
                var dataCompleta = {
                    tipoSuministro: tipoSuministroRS_Cat
                };
                if (datosPredio_Cat != null) {
                    dataCompleta = {
                        datosCamposSuministro: JSON.stringify(dataCamposSuministroRC_Cat()),
                        datosCamposPredio: JSON.stringify(datosPredio_Cat),
                        tipoSuministro: tipoSuministroRS_Cat,
                        numContrato: datosPredio_Cat.numContrato,
                        numInscripcion: datosPredio_Cat.numInscripcionPadre,
                        numPredio: $("#txtPredioPadreDatSumRUF_Cat").val()
                    };
                }

                cargaDinamicoComercial($("#idFlujoRS_Cat").val(), "accionCancelarRegSumUniFamDatSum", "#registrarSuministroPadre", dataCompleta);
                $(this).dialog("close");
            },
            Cancelar: function () {
                $(this).dialog("close");
            }
        }
    });
    $("#dialog-ConfirmaGuardarRS_Cat").dialog({
        closeOnEscape: false,
        autoOpen: false,
        height: 155,
        width: 300,
        resizable: false,
        modal: true,
        title: "REGISTRAR SUMINISTRO",
        open: function () {
            verificarSolicitudServicioRS_Cat();
        },
        buttons: {
            Guardar: function () {
                guardarSuministroRS_Cat();
                $(this).dialog("close");
            },
            Cancelar: function () {
                $(this).dialog("close");
            }
        }
    });

    crearDialogMensajeConfirmacion("#dialog-GuardoSuminRS_Cat", null,
            function () {
                irRegistrarSuministroFinalRS_Cat();
            },
            null, "SE GUARD&Oacute; SATISFACTORIAMENTE", null, null, null, null, null, "SE GUARD&Oacute; SUMINISTRO SATISFACTORIAMENTE"
            );
    if (tipoSuministroRS_Cat == UNIFAMILIAR || tipoSuministroRS_Cat == MULTIFAMILIAR_P) {
        obtenerCiclos($("#txtProvinciaPredioRS_Cat").val(), $("#txtDistritoPredioRS_Cat").val(), "#txtIdCicloRS_cat", "#txtDescripcionCicloRS_cat", null);
        $("#rowCicloRS_cat").show();
    }
    if (tipoSuministroRS_Cat == MULTIFAMILIAR_S) {
        $("#rowCicloRS_cat").hide();
    }
    if (tipoSuministroRS_Cat == UNIFAMILIAR || tipoSuministroRS_Cat == MULTIFAMILIAR_S || tipoSuministroRS_Cat == MULTIFAMILIAR_P) {
        obtenerCIUU("#txtIdCiiuUURS_Cat", "#txtDescCiiuRS_Cat", "#radIgualTitularSuministroUURS_Cat");
        crearTablaUURS_Cat("#tablaUURS_Cat", "listUURS_Cat");
    }
    //txtIdProvinciaClienteUURS_Cat", "#txtIdDistritoClienteUURS_Cat", "#txtNumZonaClienteUURS_Cat", "#txtNumViaClienteUURS_Cat", "#txtMznClienteUURS_Cat", "#txtLoteClienteUURS_Cat","#txtNroMunicipalClienteUURS_Cat","#txtPisoClienteUURS_Cat","#txtNroDptoClienteUURS_Cat"
    depCompDir("#txtDirClienteUURS_Cat", [".rstClienteDirUnidUsoRS_Cat"]);
    //$(".classVolAsig").hide();
    $("#txtIdVolAsigUURS_Cat").attr("enabled", false);
//    saltoSiguiente("#txtIdConsumoUURS_Cat", "#txtIdVolAsigUURS_Cat",null,null,function(){                    
//       buscarAsignado();
//    });
//    verificarCambiosAC_Upd("#txtIdConsumoUURS_Cat", ["#txtIdConsumoUURS_Cat","#txtIdVolAsigUURS_Cat","#txtDescVolAsigUURS_Cat"],
    /*function(){
     var valorAsignado = trim($("#txtIdConsumoUURS_Cat").val());
     if(valorAsignado == VALOR_ASIGNADO){
     var idProvincia = $("#txtProvinciaPredioRS_Cat").val();
     var idDistrito = $("#txtDistritoPredioRS_Cat").val();
     var idCategoria = $("#txtIdCategoriaUU_Cat").val();
     var data = {
     idProvincia : idProvincia,
     idDistrito : idDistrito,
     idCategoria : idCategoria
     }
     saltoSiguiente("#txtIdConsumoUURS_Cat", "#txtIdVolAsigUURS_Cat",null,null,function(){                    
     //                    cargaVolumenesAsignados(data);
     });
     cargaVolumenesAsignados(data);
     //saltoSiguiente("#txtIdConsumoUURS_Cat", "#chkUnidUsoTemUURS_Cat");
     saltoSiguiente("#txtIdVolAsigUURS_Cat", "#txtNumHabitantesUURS_Cat");                
     //saltoSiguiente("#chkUnidUsoTemUURS_Cat", "#txtDurTemUniUsoUURS_Cat");                
     //$(".classVolAsig").show();
     $("#txtIdVolAsigUURS_Cat").attr("readonly",false);                
     }
     else{
     //$(".classVolAsig").hide();
     $("#txtIdVolAsigUURS_Cat").attr("readonly",true);
     saltoSiguiente("#txtIdConsumoUURS_Cat", "#txtNumHabitantesUURS_Cat","num");
     }*/
//        });
    //
    crearTablaRSSL_Cat();
    crearTablaRSSR_Cat();
}

function crearTablaRSSL_Cat() {

    var c = ['Secuencia', 'Suministro', 'Cod. Catastral'];
    var cm = [
        {
            name: 'pkTableBeanBindingSecuencia_lectura.numSecLectura',
            index: 'pkTableBeanBindingSecuencia_lectura.numSecLectura',
            width: 1,
            align: 'center',
            sorttype: "int",
            sortable: false,
            key: true
        }, {
            name: 'pkTableBeanBindingSecuencia_lectura.numInscripcion',
            index: 'pkTableBeanBindingSecuencia_lectura.numInscripcion',
            width: 1,
            align: 'center',
            sorttype: "int",
            sortable: false
        }, {
            name: 'codCatastral',
            index: 'codCatastral',
            width: 1,
            align: 'center',
            sortable: false
        }];
    jQuery("#listSecuenciasRSSL_Cat").jqGrid({
        data: [],
        datatype: "local",
        url: "clientArray",
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        height: '225px',
        width: 235,
        rowNum: 10,
        rowList: [10, 15],
        colNames: c,
        colModel: cm,
        viewrecords: true,
        sortname: 'pkTableBeanBindingSecuencia_lectura.numSecLectura',
        caption: "SECUENCIAS DE RUTA LECTURA N&deg:",
        groupingView: {
            groupField: ['pkTableBeanBindingSecuencia_lectura.numSecLectura']
        },
        pager: "#plistSecuenciasRSSL_Cat"
    });

}

function crearTablaRSSR_Cat() {

    var c = ['Secuencia', 'Suministro', 'Cod. Catastral'];
    var cm = [
        {
            name: 'pkTableBeanBindingSecuencia_reparto.numSecReparto',
            index: 'pkTableBeanBindingSecuencia_reparto.numSecReparto',
            width: 1,
            align: 'center',
            sorttype: "int",
            sortable: false,
            key: true
        }, {
            name: 'pkTableBeanBindingSecuencia_reparto.numInscripcion',
            index: 'pkTableBeanBindingSecuencia_reparto.numInscripcion',
            width: 1,
            align: 'center',
            sorttype: "int",
            sortable: false
        }, {
            name: 'codCatastral',
            index: 'codCatastral',
            width: 1,
            align: 'center',
            sortable: false
        }];
    jQuery("#listSecuenciasRSSR_Cat").jqGrid({
        data: [],
        datatype: "local",
        url: "clientArray",
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        height: '225px',
        width: 235,
        rowNum: 10,
        rowList: [10, 15],
        colNames: c,
        colModel: cm,
        viewrecords: true,
        sortname: 'pkTableBeanBindingSecuencia_reparto.numSecReparto',
        caption: "SECUENCIAS DE RUTA REPARTO N&deg:",
        groupingView: {
            groupField: ['pkTableBeanBindingSecuencia_reparto.numSecReparto']
        },
        pager: "#plistSecuenciasRSSR_Cat"
    });

}

function cargaVolumenesAsignados(dataPost) {
    ajaxGeneral("buscarAmbitoTarifarioCategoriaVolumenesAsignadosPorProvinciaDistritoCategoria.htm", dataPost,
            function () {
                setMensaje("#msjGuardoSumRS_Cat", "OBTENIENDO VOLUMENES ASIGNADOS", 1);
            },
            function (datare) {
                ejecutarSuccessDefault(datare, function (msj, data) {
                    var datar = JSON.parse(data);
                    cargaDataAutoComp(datar, "#txtIdVolAsigUURS_Cat", "#txtDescVolAsigUURS_Cat", "#txtNumHabitantesUURS_Cat", null, null, null, function () {
                        cargaVolumenesAsignados(dataPost);
                    });
                    $("#msjGuardoSumRS_Cat").html("");
                }, function (msj) {
                    $("#msjGuardoSumRS_Cat").html("<span class='lbFracaso'>" + msj + "</span>");

                }, function (msj) {
                    $("#msjGuardoSumRS_Cat").html("<span class='lbFracaso'>" + msj + "</span>");
                });
            },
            function (jqXHR, textStatus, errorThrown) {
                $("#msjGuardoSumRS_Cat").html("<span class='lbExcpErr'>" + errorThrown + "</span>");
            }, function () {
        setMensaje("#msjGuardoSumRS_Cat", "", 1);
    }
    );
}

function asignarEventosRS_Cat() {
    if (tipoSuministroRS_Cat == UNIFAMILIAR || tipoSuministroRS_Cat == MULTIFAMILIAR_S || tipoSuministroRS_Cat == MULTIFAMILIAR_P) {
        saltoSiguiente("#txtNumHabitantesUURS_Cat", "#txtProrrateoUURS_Cat", "num");
        saltoSiguiente("#txtProrrateoUURS_Cat", "#chkUnidUsoTemUURS_Cat");
        saltoSiguiente("#radIgualTitularSuministroUURS_Cat", "#txtIdTipoDocClienteUURS_Cat");
        saltoSiguiente("#txtDocClienteUURS_Cat", "#btnBuscarClienteUURS_Cat");
        saltoSiguiente("#txtNombresClienteUURS_Cat", "#txtApePatClienteUURS_Cat");
        saltoSiguiente("#txtApePatClienteUURS_Cat", "#txtApeMatClienteUURS_Cat");
        saltoSiguiente("#txtApeMatClienteUURS_Cat", "#txtTelFijoRS_Cat");
        saltoSiguiente("#txtTelFijoRS_Cat", "#txtCelularClienteUURS_Cat");
        saltoSiguiente("#txtLoteClienteUURS_Cat", "#txtNroMunicipalClienteUURS_Cat");
        saltoSiguiente("#txtNroMunicipalClienteUURS_Cat", "#txtNroDptoClienteUURS_Cat");
        saltoSiguiente("#txtCelularClienteUURS_Cat", "#radIgualDirUUS_Cat");
        saltoSiguiente("#txtMznClienteUURS_Cat", "#txtLoteClienteUURS_Cat");
        saltoSiguiente("#txtNroMunicipalClienteUURS_Cat", "#txtPisoClienteUURS_Cat");
        saltoSiguiente("#txtPisoClienteUURS_Cat", "#txtNroDptoClienteUURS_Cat");
        saltoSiguiente("#txtNroDptoClienteUURS_Cat", "#txtRefDirRS_Cat");
        saltoSiguiente("#txtRefDirRS_Cat", "#btnAceptarDirClienteUURS_Cat");
    }
    /*Unifamiliares no se les puede modificar prorrateo
     */
    if (tipoSuministroRS_Cat == UNIFAMILIAR) {
        $("#txtProrrateoUURS_Cat").attr("readonly", true);
    }
    saltoSiguiente("#txtNumContratoRS_Cat", "#chkPMORS_Cat");
    saltoSiguiente("#txtFechaConAguaDatCompRUF_Cat", "#txtIdDiamConAguaDatComp_Cat");
    saltoSiguiente("#txtManzanaTitularRS_Cat", "#txtLoteTitularRS_Cat");
    saltoSiguiente("#txtLoteTitularRS_Cat", "#txtNroMunicipalTitularRS_Cat");
    saltoSiguiente("#txtNroMunicipalTitularRS_Cat", "#txtPisoTitularRS_Cat");
    saltoSiguiente("#txtPisoTitularRS_Cat", "#txtNroDepartamentoTitularRS_Cat");
    saltoSiguiente("#txtNroDepartamentoTitularRS_Cat", "#txtReferenciaTitularRS_Cat");
    saltoSiguiente("#txtReferenciaTitularRS_Cat", "#btnAceptarDirTitular_Cat");
    saltoSiguiente("#txtDocTitularRS_Cat", "#btnBuscarTitularRS_Cat");
    saltoSiguiente("#txtNombreTitularRS_Cat", "#txtApPaternoTitularRS_Cat");
    saltoSiguiente("#txtApPaternoTitularRS_Cat", "#txtApMaternoTitularRS_Cat");
    saltoSiguiente("#txtApMaternoTitularRS_Cat", "#txtTelefonoTitularRS_Cat");
    saltoSiguiente("#txtTelefonoTitularRS_Cat", "#txtCelularTitularRS_Cat");
    saltoSiguiente("#txtDurTemUniUsoUURS_Cat", "#txtIdCiiuUURS_Cat");

    limitarCajaTexto("#txtRefDirRS_Cat", 100);
    limitarCajaTexto("#txtReferenciaTitularRS_Cat", 100);

    $("#btnCancelarUnidUsoRF_Cat").click(function () {
        cancelarEdicionUURS_Cat();
    });

    $("#btnVerSecuenciaRSSL_Cat").click(function () {
        var ruta = $("#txtRutaLecturaRSSL_Cat").val();
        if (ruta.length === 0) {
            setMensaje("#mensajeRSSL_Cat", "DEBE SELECCIONAR UNA RUTA", 3);
            $("#txtRutaLecturaRSSL_Cat").focus();
        } else {
            obtenerSecuenciasLecturaRS_Cat();
        }
    });

    $("#btnVerSecuenciaRSSR_Cat").click(function () {
        var ruta = $("#txtRutaRepartoRSSR_Cat").val();
        if (ruta.length === 0) {
            setMensaje("#mensajeRSSR_Cat", "DEBE SELECCIONAR UNA RUTA", 3);
            $("#txtRutaRepartoRSSR_Cat").focus();
        } else {
            obtenerSecuenciasRepartoRS_Cat();
        }
    });

    $("#radIgualTitularSuministroRS_Cat").change(function () {
        $("#radIgualDirSuministroRS_Cat").attr("disabled", false);
        $("#radIgualDirSuministroRS_Cat").attr("checked", false);
        $("#radIgualDirSuministroRS_Cat").change();
        if ($("#radIgualTitularSuministroRS_Cat").is(":checked")) {
            $(".rstTitularRS_Cat").each(function () {
                $(this).val();
                $(this).attr("disabled", true);
            });
            $("#formTitularSuminstro").get(0).reset();
            $("#hddOpcionTitularRS_Cat").val("2");
            asignarValorAC("#txtIdTipoDocTitularRS_Cat", "#txtDescTipoDocTitularRS_Cat", suministroRS_Cat.to_cliente.tbClientePK.idTipoDocumentoT,
                    function (tipoDoc) {
                        verificarTipoDocCliente(tipoDoc, "#txtIdTipoDocTitularRS_Cat", "#trClienteNaturalRS_Cat", "#trClienteRUCRS_Cat");
                    });
            asignarValorAC("#txtIdTipoResponsableRS_Cat", "#txtDescTipoResponsableRS_Cat", 1);
            $("#btnBuscarTitularRS_Cat").hide();
            $("#btnNuevoTitularRS_Cat").hide();
        } else {
            $("#btnNuevoTitularRS_Cat").click();
        }
    });

    $("#btnCancelarSuministroRS_Cat").click(function () {
        $("#dialog-ConfirmaCancelarRS_Cat").dialog('open');
    });

    $("#radIgualDirSuministroRS_Cat").change(function () {
        if ($("#radIgualDirSuministroRS_Cat").is(":checked")) {
            $(".rstTitularDirRS_Cat").each(function () {
                $(this).attr("disabled", true);
            });
            $("#btnAceptarDirTitular_Cat").hide();
            $("#formTitularDirSuminstro").get(0).reset();
        } else {
            $(".rstTitularDirRS_Cat").each(function () {
                $(this).val("");
                $(this).attr("disabled", false);
            });
            $("#btnAceptarDirTitular_Cat").show();
            $("#txtIdProvinciaTitularRS_Cat").focus();
        }
    });
    /**********/
    $("#radIgualTitularSuministroUURS_Cat").change(function () {
        habilitarDireccionUURS_Cat();
        var checked = $("#radIgualTitularSuministroUURS_Cat").is(":checked");
        if (checked) {
            var verifica = verificarDirTitSumUURS_Cat();
            if (verifica === true) {
                asignarDatosCompTitSumUURS_Cat();
                $("#btnActualizarUnidUsoRF_Cat").focus();
            } else {
                setMensaje("#mensajeRS_Cat", "NO SE HA ELEGIDO DIRECCI&Oacute;N DEL TITULAR DEL SUMINISTRO (IR A PESTA&Ntilde;A \"TITULAR SUMINISTRO\")", 3);
                $("#radIgualTitularSuministroUURS_Cat").removeAttr("checked");
            }
        } else {
            limpiarDatosClienteUURS_Cat();
        }
    });

    $("#radIgualDirUUS_Cat").change(function () {
        var checked = $("#radIgualDirUUS_Cat").is(":checked");
        if (checked) {
            mostrarDivControlesDirUUS_Cat();

            llenarDataIgualDirSuministroUUS_Cat();
            $("#radIgualDirSuministroUUS_Cat").attr("checked", true);
        } else {
            ocultarDivControlesDirUUS_Cat();
            limpiarDivDirUUS_Cat();
            $("#btnAceptarDirClienteUURS_Cat").show();
        }
    });

    $("#radIgualDirTitularUURS_Cat").click(function () {
        var data = retornarDatosTitularDireccionRS_Cat();
        llenarDatosTitularDirUURS_Cat(data);
    });

    $("#radIgualDirSuministroUUS_Cat").click(function () {
        llenarDataIgualDirSuministroUUS_Cat();
    });

    /************/
    $("#radIgualDirPredioRUF_Cat").click(function () {
        $("#txtDirRepartoRS_Cat").val($("#txtDirSuministroRS_Cat").val());
    });

    $("#radIgualDirTitularRUF_Cat").click(function () {
        $("#txtDirRepartoRS_Cat").val($("#txtDirTitularRS_Cat").val());
    });

    $("#btnDetallePredioDirRS_Cat").click(function () {
        $("#dialog-DetalleDireccionRS_Cat").dialog("open");
    });

    $("#txtProrrateoUURS_Cat").blur(function () {
        var numero = $("#txtProrrateoUURS_Cat").val();
        if (numero <= 100 && numero > 0) {
            $("#lblFracasoProrrateoUURS_Cat").html("");
            return;
        }
        $("#lblFracasoProrrateoUURS_Cat").html("Entre  [1,100]");
        setTimeout(function () {
            $("#lblFracasoProrrateoUURS_Cat").html("");
        }, T_LONG);
    });

    $("#btnGuardarSuministroRS_Cat").click(function () {
        verificarDatosSuministroRS_Cat();
    });
    $("#btnAceptarDirClienteUURS_Cat").click(function () {
        aceptarDireccionClienteUURS_Cat();
    });
    $("#btnAceptarDirTitular_Cat").click(function () {
        aceptarDireccionTitularRS_Cat();
    });

    $("#btnActualizarUnidUsoRF_Cat").click(function () {
        var verificado = verificarDatosUnidUsoRS_Cat();
        if (verificado) {
            actualizarUnidUsoRS_Cat();
        }
    });

    $("#btnBuscarClienteUURS_Cat").click(function () {
        buscarClienteUnidUsoRS_Cat();
    });

    $("#btnNuevoClienteUURS_Cat").click(function () {
        limpiarDatosClienteUURS_Cat();
    });

    $("#btnBuscarTitularRS_Cat").click(function () {
        buscarClienteTitularRS_Cat();
    });

    $("#btnNuevoTitularRS_Cat").click(function () {
        $("#btnBuscarTitularRS_Cat").show();
        $("#btnNuevoTitularRS_Cat").hide();
        $("#btnAceptarDirTitular_Cat").hide();
        $("#mensajeRS_Cat").html("");
        $(".rstTitularRS_Cat").each(function () {
            $(this).attr("disabled", true);
            $(this).val("");
        });
        $(".rstTitularDirRS_Cat").each(function () {
            $(this).attr("disabled", true);
            $(this).val("");
        });
        $("#txtIdTipoDocTitularRS_Cat").attr("disabled", false);
        $("#txtDocTitularRS_Cat").attr("disabled", false);
        asignarValorAC("#txtIdTipoDocTitularRS_Cat", "#txtDescTipoDocTitularRS_Cat", 1, function (tipoDoc) {
            verificarTipoDocCliente(tipoDoc, "#txtDocTitularRS_Cat", "#trClienteNaturalRS_Cat", "#trClienteRUCRS_Cat");
        });
        $("#txtDocTitularRS_Cat").val("");
        $("#txtDocTitularRS_Cat").focus();
    });

    $("#btnAsignarProrrateoAutoRS_Cat").click(function () {
        asignarProrrateoAutoRS_Cat();
    });

    $("#chkUnidUsoTemUURS_Cat").change(function () {
        activaUnidadUsoTemporalUURS();
    });
//    $("#chkUnidUsoTemUURS_Cat").Keydown(function(event){
//        alert(event.which);
//    });
    $("#chkSecuenciarAutomaticoRSSR_Cat").change(function () {
        evaluarCambioSecuenciarAutomaticoRSSR_Cat();
    });
    $("#chkSecuenciarAutomaticoRSSL_Cat").change(function () {
        evaluarCambioSecuenciarAutomaticoRSSL_Cat();
    });
}
function evaluarCambioSecuenciarAutomaticoRSSR_Cat() {
    if ($("#chkSecuenciarAutomaticoRSSR_Cat").is(":checked")) {
        setMensaje("#mensajeRSSR_Cat", "ELIJA LA RUTA DE REPARTO", 1);
        $(".filaSecuenciaRSSR_Cat").hide();
    } else {
        setMensaje("#mensajeRSSR_Cat", "ELIJA LA RUTA DE REPARTO E INGRESE LA SECUENCIA CORRESPONDIENTE", 1);
        $(".filaSecuenciaRSSR_Cat").show();
    }
    $("#txtNumSecuenciaRSSR_Cat").val("");
}
function evaluarCambioSecuenciarAutomaticoRSSL_Cat() {
    if ($("#chkSecuenciarAutomaticoRSSL_Cat").is(":checked")) {
        setMensaje("#mensajeRSSL_Cat", "ELIJA LA RUTA DE LECTURA", 1);
        $(".filaSecuenciaRSSL_Cat").hide();
    } else {
        setMensaje("#mensajeRSSL_Cat", "ELIJA LA RUTA DE LECTURA E INGRESE LA SECUENCIA CORRESPONDIENTE", 1);
        $(".filaSecuenciaRSSL_Cat").show();
    }
    $("#txtNumSecuenciaRSSL_Cat").val("");
}
function mostrarDivControlesDirUUS_Cat() {
    $("#divIgualDirUURS_Cat").show();
    $("#radIgualDirSuministroUUS_Cat").removeAttr("disabled");
    $("#radIgualDirTitularUURS_Cat").removeAttr("disabled");
    $("#btnAceptarDirClienteUURS_Cat").hide();
}

function ocultarDivControlesDirUUS_Cat() {
    $("#radIgualDirSuministroUUS_Cat").removeAttr("checked");
    $("#radIgualDirTitularUURS_Cat").removeAttr("checked");
    $("#divIgualDirUURS_Cat").hide();
}

function limpiarDivDirUUS_Cat() {
    $(".rstClienteDirUnidUsoRS_Cat").val("");
    $(".rstClienteDirUnidUsoRS_Cat").removeAttr("disabled");
}

function llenarDataIgualDirSuministroUUS_Cat() {
    var data = eval(suministroRS_Cat.to_predioDireccion);
    llenarDatosTitularDirUURS_Cat(data);
}

function verificarDirTitSumUURS_Cat() {
    var length = $.trim($("#txtDirTitularRS_Cat").val()).length;
    return length !== 0;
}

function habilitarDireccionUURS_Cat() {
    $("#radIgualDirUUS_Cat").attr("disabled", false);
    $("#radIgualDirUUS_Cat").attr("checked", false);
    $("#radIgualDirUUS_Cat").change();
}

function llenarDatosTitularSuministroUURS_Cat() {
    $(".rstClienteUnidUsoRS_Cat").each(function () {
        $(this).val("");
        $(this).attr("disabled", true);
    });
    var objTitular = retornarDatosTitular();
    llenarDatosTitularUURS_Cat(objTitular);
    $("#btnNuevoClienteUURS_Cat").hide();
    $("#btnBuscarClienteUURS_Cat").hide();
    $("#hddOpcionClienteUURS_Cat").val("2");
}

function asignarDatosCompTitSumUURS_Cat() {
    llenarDatosTitularSuministroUURS_Cat();
    var data = retornarDatosTitularDireccionRS_Cat();
    mostrarDivControlesDirUUS_Cat();
    llenarDatosTitularDirUURS_Cat(data);
    $("#radIgualTitularSuministroUURS_Cat").attr("checked", true);
    $("#radIgualDirUUS_Cat").attr("checked", true);
    $("#radIgualDirTitularUURS_Cat").attr("checked", true);
    $("#radIgualDirUUS_Cat").attr("disabled", true);
    $("#radIgualDirSuministroUUS_Cat").attr("disabled", true);
}

function limpiarDatosClienteUURS_Cat() {
    $("#btnBuscarClienteUURS_Cat").show();
    $("#btnNuevoClienteUURS_Cat").hide();
    $("#mensajeRS_Cat").html("");
    $(".rstClienteUnidUsoRS_Cat").each(function () {
        $(this).attr("disabled", true);
        $(this).val("");
    });
    $(".rstClienteDirUnidUsoRS_Cat").each(function () {
        $(this).attr("disabled", true);
        $(this).val("");
    });
    $("#txtIdTipoDocClienteUURS_Cat").attr("disabled", false);
    $("#txtDocClienteUURS_Cat").attr("disabled", false);
    asignarValorAC("#txtIdTipoDocClienteUURS_Cat", "#txtDescTipoDocClienteUURS_Cat", 1, function (tipoDoc) {
        verificarTipoDocCliente(tipoDoc, "#txtDocClienteUURS_Cat", "#trClienteNaturalUURS_Cat", "#trClienteRUCUURS_Cat");
    });
    $("#radIgualDirSuministroUUS_Cat").removeAttr("disabled");
    $("#radIgualDirUUS_Cat").attr("disabled", true);
    $("#btnAceptarDirClienteUURS_Cat").hide();
    $("#txtDocClienteUURS_Cat").focus();
}

function buscarClienteTitularRS_Cat() {
    $("#mensajeRS_Cat").html("");
    var compTitularRS_Cat = [{
            id: "#txtIdTipoDocTitularRS_Cat",
            descripcion: "TIPO_DOCUMENTO"
        }, {
            id: "#txtDocTitularRS_Cat",
            descripcion: "NUM_DOCUMENTO"
        }];
    var mensaje = evaluarCamposVacios(compTitularRS_Cat);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeRS_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES CLIENTE: " + mensaje + "</span>");
        return;
    }
    var tam, tipoDoc, doc;
    tipoDoc = $.trim($("#txtIdTipoDocTitularRS_Cat").val());
    doc = $.trim($("#txtDocTitularRS_Cat").val());
    tam = tamanioTipoDocCliente(tipoDoc);
    if (doc.length != tam) {
        $("#mensajeRS_Cat").html("<span class='lbFracaso'> Debe escribir " + tam + " digitos</span>");
        $("#txtDocTitularRS_Cat").focus();
        return;
    }
    if (tipoDoc == '2') {
        if (!validaRUC(doc)) {
            $("#txtDocTitularRS_Cat").focus();
            $("#mensajeRS_Cat").html("<span class='lbFracaso'>RUC INVALIDO</span>");
            return;
        }
    }
    funcion_buscar_cliente($("#txtDocTitularRS_Cat").val(), tipoDoc,
            function () {
                setMensaje("#mensajeRS_Cat", "BUSCANDO...", 1);
                $("#txtIdTipoDocTitularRS_Cat").attr("disabled", true);
                $("#txtDocTitularRS_Cat").attr("disabled", true);
                $("#btnNuevoTitularRS_Cat").show();
                $("#btnBuscarTitularRS_Cat").hide();
                $("#btnBuscarTitularRS_Cat").blur();
            },
            function (datare) {
                ejecutarSuccessDefault(datare,
                        function (mensaje, datare) { //SI ENCONTRO
                            var datar = JSON.parse(datare);
                            $("#mensajeRS_Cat").html(mensaje);
                            $(".rstTitularRS_Cat").not(".rstTitularBusqRS_Cat").each(function () {
                                $(this).val("");
                                $(this).attr("disabled", true);
                            });
                            $("#txtNombreTitularRS_Cat").attr('value', decodificaHtml(datar.nombreCliente));
                            $("#txtRazSocialTitularS_Cat").attr('value', decodificaHtml(datar.nombreCliente));
                            $("#txtApPaternoTitularRS_Cat").attr('value', decodificaHtml(datar.apellidoPaterno));
                            $("#txtApMaternoTitularRS_Cat").attr('value', decodificaHtml(datar.apellidoMaterno));
                            $("#txtTelefonoTitularRS_Cat").val(datar.telefonoCliente);
                            $("#txtCelularTitularRS_Cat").val(datar.celularCliente);
                            if (datar.to_ClienteDireccion != null) {
                                $("#hddOpcionTitularRS_Cat").val("1");
                                $("#radIgualDirSuministroRS_Cat").attr("checked", false);
                                $("#radIgualDirSuministroRS_Cat").attr("disabled", true);
                                $(".rstTitularDirRS_Cat").each(function () {
                                    $(this).val("");
                                    $(this).attr("disabled", true);
                                });
                                $("#txtIdProvinciaTitularRS_Cat").val(datar.to_ClienteDireccion.idProvincia);
                                $("#txtDescProvinciaTitularRS_Cat").val(datar.to_ClienteDireccion.descProvincia);
                                $("#txtIdDistritoTitularRS_Cat").val(datar.to_ClienteDireccion.idDistrito);
                                $("#txtDescDistritoTitularRS_Cat").val(datar.to_ClienteDireccion.descDistrito);
                                $("#txtIdZonaTitularRS_Cat").val(datar.to_ClienteDireccion.numZona);
                                $("#txtTipoZonaTitularRS_Cat").val(datar.to_ClienteDireccion.tipoZona);
                                $("#txtDescZonaTitularRS_Cat").attr('value', decodificaHtml(datar.to_ClienteDireccion.descZona));
                                $("#txtNroDepartamentoTitularRS_Cat").val(datar.to_ClienteDireccion.departamento);
                                $("#txtIdViaTitularRS_Cat").val(datar.to_ClienteDireccion.numVia);
                                $("#txtTipoViaTitularRS_Cat").val(datar.to_ClienteDireccion.idTipoViaT);
                                $("#txtDescViaTitularRS_Cat").attr('value', decodificaHtml(datar.to_ClienteDireccion.descVia));
                                $("#txtManzanaTitularRS_Cat").val(datar.to_ClienteDireccion.manzana);
                                $("#txtLoteTitularRS_Cat").val(datar.to_ClienteDireccion.lote);
                                $("#txtNroMunicipalTitularRS_Cat").val(datar.to_ClienteDireccion.numero);
                                $("#txtReferenciaTitularRS_Cat").html(decodificaHtml(datar.to_ClienteDireccion.referencia));
                                $("#txtDirTitularRS_Cat").attr('value', decodificaHtml(datar.to_ClienteDireccion.direccionCompleta));
                            }
                        },
                        function (mensaje) {//NO ENCONTRO
                            $("#mensajeRS_Cat").html("<span class='lbinfo'>INGRESE DATOS PARA REGISTRAR CLIENTE</span>");
                            $(".rstTitularRS_Cat").not(".rstTitularBusqRS_Cat").each(function () {
                                $(this).val("");
                                $(this).removeAttr("disabled");
                            });

                            $("#radIgualDirSuministroRS_Cat").attr("disabled", false);
                            $("#radIgualDirSuministroRS_Cat").attr("checked", false);
                            //                    $("#radIgualDirSuministroRS_Cat").change();
                            $("#hddOpcionTitularRS_Cat").val("0");
                            $("#txtNombreTitularRS_Cat").focus();

                        }, function (mensaje) {
                    ("#mensajeRS_Cat").html(mensaje);
                });
            },
            function () {
                $("#mensajeRS_Cat").html("<span class='lbFracaso'>...Ocurrio algun error en la Transferencia !</span>");
            },
            function () {
                $("#btnBuscarTitularRS_Cat").button("option", "disabled", false);
            });
}

function retornarDatosTitular() {
    var objTitular = {};
    objTitular.idTipoDoc = $("#txtIdTipoDocTitularRS_Cat").val();
    objTitular.numDoc = $("#txtDocTitularRS_Cat").val();
    objTitular.tbClientePK = {
        idTipoDocumentoT: $("#txtIdTipoDocTitularRS_Cat").val(),
        idCliente: $("#txtDocTitularRS_Cat").val()
    };
    objTitular.nombreCliente = $("#txtNombreTitularRS_Cat").val();
    objTitular.razonSocial = $("#txtRazSocialTitularS_Cat").val();
    objTitular.apellidoPaterno = $("#txtApPaternoTitularRS_Cat").val();
    objTitular.apellidoMaterno = $("#txtApMaternoTitularRS_Cat").val();
    objTitular.telefonoCliente = $("#txtTelefonoTitularRS_Cat").val();
    objTitular.celularCliente = $("#txtCelularTitularRS_Cat").val();
    return objTitular;
}

function retornarDatosTitularEnvRS_Cat() {
    var objTitular = {};
    var titular = retornarDatosTitular();
    var opTitular = $("#hddOpcionTitularRS_Cat").val();
    switch (opTitular) {
        case "0":
        {

            objTitular = titular;
            break;
        }
        case "1":
        {

            objTitular.tbClientePK = titular.tbClientePK;
            break;
        }
        case "2":
        {

            break;
        }
        default:
        {

            opTitular = "2";
        }
    }
    objTitular.opTitular = opTitular;
    return objTitular;
}

function retornarDatosTitularDireccionRS_Cat() {
    var objTitularDireccion = {};
    objTitularDireccion.idProvincia = $("#txtIdProvinciaTitularRS_Cat").val();
    objTitularDireccion.idDistrito = $("#txtIdDistritoTitularRS_Cat").val();
    objTitularDireccion.descDistrito = $("#txtDescDistritoTitularRS_Cat").val();
    objTitularDireccion.descZona = $("#txtDescZonaTitularRS_Cat").val();
    objTitularDireccion.descVia = $("#txtDescViaTitularRS_Cat").val();
    objTitularDireccion.numZona = $("#txtIdZonaTitularRS_Cat").val();
    objTitularDireccion.numVia = $("#txtIdViaTitularRS_Cat").val();
    objTitularDireccion.tipoZona = $("#txtTipoZonaTitularRS_Cat").val();
    objTitularDireccion.tipoVia = $("#txtTipoViaTitularRS_Cat").val();
    objTitularDireccion.manzana = $("#txtManzanaTitularRS_Cat").val();
    objTitularDireccion.lote = $("#txtLoteTitularRS_Cat").val();
    objTitularDireccion.piso = $("#txtPisoTitularRS_Cat").val();
    objTitularDireccion.numero = $("#txtNroMunicipalTitularRS_Cat").val();
    objTitularDireccion.referencia = $("#txtReferenciaTitularRS_Cat").val();
    objTitularDireccion.departamento = $("#txtNroDepartamentoTitularRS_Cat").val();
    objTitularDireccion.direccionCompleta = setNoComillasT($("#txtDirTitularRS_Cat").val());
    return objTitularDireccion;
}

function retornarDatosTitularDireccionEnvRS_Cat() {
    var opTitularDireccion = ($("#radIgualDirSuministroRS_Cat").is(":checked")) ? "1" : "0";
    var objTitularDirEnv = {};
    if ($("#hddOpcionTitularRS_Cat").val() == "0" || $("#hddOpcionTitularRS_Cat").val() == "2") {
        switch (opTitularDireccion) {
            case "0":
            {
                var objTitularDir = retornarDatosTitularDireccionRS_Cat();
                objTitularDirEnv.idProvincia = objTitularDir.idProvincia;
                objTitularDirEnv.idDistrito = objTitularDir.idDistrito;
                objTitularDirEnv.numZona = objTitularDir.numZona;
                objTitularDirEnv.numVia = objTitularDir.numVia;
                objTitularDirEnv.manzana = objTitularDir.manzana;
                objTitularDirEnv.lote = objTitularDir.lote;
                objTitularDirEnv.nroMunicipal = objTitularDir.numero;
                objTitularDirEnv.referencia = objTitularDir.referencia
                objTitularDirEnv.nroDepartamento = objTitularDir.departamento;
                objTitularDirEnv.direccion = objTitularDir.direccionCompleta;
                break;
            }
            case "1":
            {

                break;
            }
            default:
                opTitularDireccion = "1";
        }
    }
    objTitularDirEnv.opTitularDireccion = opTitularDireccion;
    return objTitularDirEnv;
}

function retornarDatosConexionAguaRS_Cat() {
    var compConexionAgua = {};
    compConexionAgua.idOrigenConexionFisicaT = $("#txtIdOCFConAguaDatComp_Cat").val();
    compConexionAgua.idTipoAbastecimientoAguaT = $("#txtIdTipoAbasAguaDatComp_Cat").val();
    compConexionAgua.tipoSecAgua = $("#txtIdSectorAbasAguaDatComp_Cat").val();
    compConexionAgua.fechaConagua = $("#txtFechaConAguaDatCompRUF_Cat").val();
    compConexionAgua.idDiametroConaguaT = $("#txtIdDiamConAguaDatComp_Cat").val();
    compConexionAgua.idCaracteristicaAguaT = $("#txtIdCaratAguaDatComp_Cat").val();
    compConexionAgua.idSituacionConaguaT = $("#txtIdSitActAguaDatComp_Cat").val();
    compConexionAgua.idMaterialConaguaT = $("#txtIdMatAguaDatComp_Cat").val();
    compConexionAgua.idDiametroRedAguaT = $("#txtIdDiamRedAguaDatComp_Cat").val();
    compConexionAgua.idMaterialCajaAguaT = $("#txtIdMatCajaAguaDatComp_Cat").val();
    compConexionAgua.idUbicacionCajaAguaT = $("#txtIdUbiCajaAguaDatComp_Cat").val();
    compConexionAgua.idMarcoTapaT = $("#txtIdMarcoTapaAguaDatComp_Cat").val();
    compConexionAgua.idEntidadEjecutoraT = $("#txtIdEntEjecAguaDatComp_Cat").val();
    compConexionAgua.distanciaCajaAguaAlPredio = $("#txtDistanciaCajaAguaAlPredioDatComp_Cat").val();
    compConexionAgua.longitudConagua = $("#txtLongAguaDatComp_Cat").val();
    return compConexionAgua;
}

function retornarDatosConexionDesagueRS_Cat() {
    var compConexionDesague = {};
    compConexionDesague.idOrigenConexionFisicaT = $("#txtIdOCFConDesaDatComp_Cat").val();
    compConexionDesague.idTipoDesagueT = $("#txtIdTipoAbasDesagueDatComp_Cat").val();
    compConexionDesague.tipoSecDes = $("#txtIdSectorAbasDesagueDatComp_Cat").val();
    compConexionDesague.fechaCodesa = $("#txtFechaConDesaDatCompRUF_Cat").val();
    compConexionDesague.idDiametroCodesaT = $("#txtIdDiamConDesaDatComp_Cat").val();
    compConexionDesague.idCaracteristicaDesagueT = $("#txtIdCaratDesaDatComp_Cat").val();
    compConexionDesague.idSituacionCodesaT = $("#txtIdSitActDesaDatComp_Cat").val();
    compConexionDesague.idTipoDesechoT = $("#txtIdTipoDesADesaDatComp_Cat").val();
    compConexionDesague.idMaterialDesagueT = $("#txtIdMatDesaDatComp_Cat").val();
    compConexionDesague.idDiametroRedColectoraT = $("#txtIdDiamRedDesaDatComp_Cat").val();
    compConexionDesague.idMaterialCajaDesagueT = $("#txtIdMatCajaDesaDatComp_Cat").val();
    compConexionDesague.idUbicacionCajaDesagueT = $("#txtIdUbiCajaDesaDatComp_Cat").val();
    compConexionDesague.idEntidadEjecutoraT = $("#txtIdEntEjecDesaDatComp_Cat").val();
    compConexionDesague.idMarcoTapaT = $("#txtMarcoTapaDesaDatComp_Cat").val();
    compConexionDesague.idEstadoCajaDesagueT = $("#txtEstadoCajaDesagueDesaDatComp_Cat").val();
    compConexionDesague.idTipoCajaDesagueT = $("#txtTipoCajaDesagueDesaDatComp_Cat").val();
    compConexionDesague.distanciaCajaDesagueAlPredio = $("#txtDistanciaCajaDesagueAlPredioDatComp_Cat").val();
    compConexionDesague.longitudCodesa = $("#txtLongDesaDatComp_Cat").val();
    return compConexionDesague;
}



function llenarDatosConexion(tbConexionAgua, tbConexionDesague) {
    if (suministroRS_Cat.tipoServicio == AGUA_DESAGUE || suministroRS_Cat.tipoServicio == AGUA) {
        llenarDatosConexionAguaRS_Cat(tbConexionAgua);
    }
    if (suministroRS_Cat.tipoServicio == AGUA_DESAGUE || suministroRS_Cat.tipoServicio == DESAGUE) {
        llenarDatosConexionDesagueRS_Cat(tbConexionDesague);
    }
}

function llenarDatosConexionAguaRS_Cat(tbConexionAgua) {
    $(".rstConAguaRS_Cat").each(function () {
        $(this).attr("disabled", true)
    });
    asignarValorAC("#txtIdTipoAbasAguaDatComp_Cat", "#txtDescTipoAbasAguaDatComp_Cat", tbConexionAgua.idTipoAbastecimientoAguaT);
    asignarValorAC("#txtIdSectorAbasAguaDatComp_Cat", "#txtDescSectorAbasAguaDatComp_Cat", tbConexionAgua.numSector);
    $("#txtFechaConAguaDatCompRUF_Cat").val(tbConexionAgua.fechaConagua);
    asignarValorAC("#txtIdDiamConAguaDatComp_Cat", "#txtDescDiamConAguaDatComp_Cat", tbConexionAgua.idDiametroConaguaT);
    asignarValorAC("#txtIdCaratAguaDatComp_Cat", "#txtDescCaratAguaDatComp_Cat", tbConexionAgua.idCaracteristicaAguaT);
    asignarValorAC("#txtIdSitActAguaDatComp_Cat", "#txtDescSitActAguaDatComp_Cat", tbConexionAgua.idSituacionConaguaT);
    asignarValorAC("#txtIdMatAguaDatComp_Cat", "#txtDescMatAguaDatComp_Cat", tbConexionAgua.idMaterialConaguaT);
    asignarValorAC("#txtIdDiamRedAguaDatComp_Cat", "#txtDescDiamRedAguaDatComp_Cat", tbConexionAgua.idDiametroRedAguaT);
    asignarValorAC("#txtIdMatCajaAguaDatComp_Cat", "#txtDescMatCajaAguaDatComp_Cat", tbConexionAgua.idMaterialCajaAguaT);
    asignarValorAC("#txtIdUbiCajaAguaDatComp_Cat", "#txtDescUbiCajaAguaDatComp_Cat", tbConexionAgua.idUbicacionCajaAguaT);
    asignarValorAC("#txtIdMarcoTapaAguaDatComp_Cat", "#txtDescMarcoTapaAguaDatComp_Cat", tbConexionAgua.idMarcoTapaT);
    asignarValorAC("#txtIdEntEjecAguaDatComp_Cat", "#txtDescEntEjecAguaDatComp_Cat", tbConexionAgua.idEntidadEjecutoraT);
    $("#txtLongAguaDatComp_Cat").val(tbConexionAgua.longitudConagua);
}
function llenarDatosConexionDesagueRS_Cat(tbConexionDesague) {
    $(".rstConDesaRS_Cat").each(function () {
        $(this).attr("disabled", true)
    });
    asignarValorAC("#txtIdTipoAbasDesagueDatComp_Cat", "#txtDescTipoAbasDesagueDatComp_Cat", tbConexionDesague.idTipoDesechoT);
    asignarValorAC("#txtIdSectorAbasDesagueDatComp_Cat", "#txtDescSectorAbasDesagueDatComp_Cat", tbConexionDesague.numSectorDesague);
    $("#txtFechaConDesaDatCompRUF_Cat").val(tbConexionDesague.fechaCodesa);
    asignarValorAC("#txtIdDiamConDesaDatComp_Cat", "#txtDescDiamConDesaDatComp_Cat", tbConexionDesague.idDiametroCodesaT);
    asignarValorAC("#txtIdCaratDesaDatComp_Cat", "#txtDescCaratDesaDatComp_Cat", tbConexionDesague.idCaracteristicaDesagueT);
    asignarValorAC("#txtIdSitActDesaDatComp_Cat", "#txtDescSitActDesaDatComp_Cat", tbConexionDesague.idSituacionCodesaT);
    asignarValorAC("#txtIdMatDesaDatComp_Cat", "#txtDescMatDesaDatComp_Cat", tbConexionDesague.idMaterialDesagueT);
    asignarValorAC("#txtIdDiamRedDesaDatComp_Cat", "#txtDescDiamRedDesaDatComp_Cat", tbConexionDesague.idDiametroRedColectoraT);
    asignarValorAC("#txtIdMatCajaDesaDatComp_Cat", "#txtDescMatCajaDesaDatComp_Cat", tbConexionDesague.idMaterialCajaDesagueT);
    asignarValorAC("#txtIdUbiCajaDesaDatComp_Cat", "#txtDescUbiCajaDesaDatComp_Cat", tbConexionDesague.idMaterialCajaDesagueT);
    asignarValorAC("#txtIdEntEjecDesaDatComp_Cat", "#txtDescEntEjecDesaDatComp_Cat", tbConexionDesague.idEntidadEjecutoraT);
    asignarValorAC("#txtIdTipoDesADesaDatComp_Cat", "#txtDescTipoDesADesaDatComp_Cat", tbConexionDesague.idTipoDesagueT);
    asignarValorAC("#txtMarcoTapaDesaDatComp_Cat", "#txtDescMarcoTapaDesaDatComp_Cat", tbConexionDesague.idMarcoTapaT);
    asignarValorAC("#txtEstadoCajaDesagueDesaDatComp_Cat", "#txtDescEstadoCajaDesagueDesaDatComp_Cat", tbConexionDesague.idEstadoCajaDesagueT);
    asignarValorAC("#txtTipoCajaDesagueDesaDatComp_Cat", "#txtDescTipoCajaDesagueDesaDatComp_Cat", tbConexionDesague.idTipoCajaDesagueT);
    $("#txtLongDesaDatComp_Cat").val(tbConexionDesague.longitudCodesa);
}

function verificarDatosSuministroRS_Cat() {
    var compRegUniFam = [
        {
            id: "#txtNumPredioRS_Cat",
            descripcion: "NUM_PREDIO"
        }, {
            id: "#txtDirSuministroRS_Cat",
            descripcion: "DIRECCION_PREDIO"
        },
        {
            id: "#txtDirRepartoRS_Cat",
            descripcion: "DIRECCION_REPARTO"
        }, {
            id: "#txtIdTipoServicioRS_Cat",
            descripcion: "TIPO_SERVICIO"
        },
        {
            id: "#txtNumContratoRS_Cat",
            descripcion: "NUM_CONTRATO"
        },
        {
            id: "#txtIdTipoResponsableRS_Cat",
            descripcion: "TIPO_RESPONSABLE"
        }, {
            id: "#txtDirTitularRS_Cat",
            descripcion: "DIRECCION_TITULAR"
        },
        {
            id: "#txtIdTipoDocTitularRS_Cat",
            descripcion: "TIPO_DOC_TITULAR"
        }, {
            id: "#txtDocTitularRS_Cat",
            descripcion: "DOC_TITULAR"
        }
    ];
    if (tipoSuministroRS_Cat == UNIFAMILIAR || tipoSuministroRS_Cat == MULTIFAMILIAR_P) {
        compRegUniFam.push({
            id: "#txtIdCicloRS_cat",
            descripcion: "CICLO"
        });
    }
    switch ($.trim($("#txtIdTipoDocTitularRS_Cat").val())) {
        case "3":
        case "4":
        case "1":
        {
            compRegUniFam.push({
                id: "#txtNombreTitularRS_Cat",
                descripcion: "NOMBRE_TITULAR"
            }, {
                id: "#txtApPaternoTitularRS_Cat",
                descripcion: "AP_PATERNO_TITULAR"
            },
            {
                id: "#txtApMaternoTitularRS_Cat",
                descripcion: "AP_MATERNO_TITULAR"
            });
            break;
        }
        case "2":
        {
            compRegUniFam.push({
                id: "#txtRazSocialTitularS_Cat",
                descripcion: "RAZON_SOCIAL_TITULAR"
            });
            break;
        }
    }

    if (suministroRS_Cat.tipoServicio == AGUA_DESAGUE || suministroRS_Cat.tipoServicio == AGUA)
    {
        var compRegUniFam_agua = [
            {
                id: "#txtIdOCFConAguaDatComp_Cat",
                descripcion: "ORIGEN_CONEXION_FISICA"
            }, {
                id: "#txtIdTipoAbasAguaDatComp_Cat",
                descripcion: "TIPO_ABAS._AGUA"
            }, {
                id: "#txtIdSectorAbasAguaDatComp_Cat",
                descripcion: "SECTOR_AGUA"
            },
            {
                id: "#txtFechaConAguaDatCompRUF_Cat",
                descripcion: "FECHA_CONEXION_AGUA"
            }, {
                id: "#txtIdDiamConAguaDatComp_Cat",
                descripcion: "DIAMETRO_CONEXION_AGUA"
            },
            {
                id: "#txtIdCaratAguaDatComp_Cat",
                descripcion: "CARACTERISTICA_AGUA"
            }, {
                id: "#txtIdSitActAguaDatComp_Cat",
                descripcion: "SITUACION_AGUA"
            },
            {
                id: "#txtIdMatAguaDatComp_Cat",
                descripcion: "MATERIAL_AGUA"
            }, {
                id: "#txtIdDiamRedAguaDatComp_Cat",
                descripcion: "DIAMETRO_RED_AGUA"
            },
            {
                id: "#txtIdMatCajaAguaDatComp_Cat",
                descripcion: "MATERIAL_CAJA_AGUA"
            }, {
                id: "#txtIdUbiCajaAguaDatComp_Cat",
                descripcion: "UBICACION_CAJA_AGUA"
            },
            {
                id: "#txtIdMarcoTapaAguaDatComp_Cat",
                descripcion: "MARCO_TAPA_AGUA"
            },
            {
                id: "#txtIdEntEjecAguaDatComp_Cat",
                descripcion: "ENTIDAD_EJECUTORA_AGUA"
            }, {
                id: "#txtLongAguaDatComp_Cat",
                descripcion: "LONGITUD_AGUA"
            }];
        compRegUniFam = compRegUniFam.concat(compRegUniFam_agua);
    }
    if (suministroRS_Cat.tipoServicio == AGUA_DESAGUE || suministroRS_Cat.tipoServicio == DESAGUE)
    {
        var compRegUniFam_desague = [
            {
                id: "#txtIdOCFConDesaDatComp_Cat",
                descripcion: "ORIGEN_CONEXI&Oacute;N_FISICA"
            }, {
                id: "#txtIdTipoAbasDesagueDatComp_Cat",
                descripcion: "TIPO_ABAS._DESAG&Uuml;E"
            }, {
                id: "#txtIdSectorAbasDesagueDatComp_Cat",
                descripcion: "SECTOR_DESAG&Uuml;E"
            },
            {
                id: "#txtFechaConDesaDatCompRUF_Cat",
                descripcion: "FECHA_CONEXI&Oacute;N_DESAG&Uuml;E"
            }, {
                id: "#txtIdDiamConDesaDatComp_Cat",
                descripcion: "DIAMETRO_DESAG&Uuml;E"
            },
            {
                id: "#txtIdCaratDesaDatComp_Cat",
                descripcion: "CARACTERISTICA_DESAG&Uuml;E"
            }, {
                id: "#txtIdSitActDesaDatComp_Cat",
                descripcion: "SITUACION_DESAG&Uuml;E"
            },
            {
                id: "#txtIdTipoDesADesaDatComp_Cat",
                descripcion: "TIPO_DESECHO"
            }, {
                id: "#txtIdMatDesaDatComp_Cat",
                descripcion: "MATERIAL_DESAG&Uuml;E"
            },
            {
                id: "#txtIdDiamRedDesaDatComp_Cat",
                descripcion: "DIAMETRO_RED_DESAG&Uuml;E"
            }, {
                id: "#txtIdMatCajaDesaDatComp_Cat",
                descripcion: "MATERIAL_CAJA_DESAG&Uuml;E"
            },
            {
                id: "#txtIdUbiCajaDesaDatComp_Cat",
                descripcion: "UBICACION_CAJA_DESAG&Uuml;E"
            }, {
                id: "#txtIdEntEjecDesaDatComp_Cat",
                descripcion: "ENTIDAD_DESAG&Uuml;E"
            },
            {
                id: "#txtLongDesaDatComp_Cat",
                descripcion: "LONGITUD_DESAG&Uuml;E"
            }];
        compRegUniFam = compRegUniFam.concat(compRegUniFam_desague);
    }

    var mensaje = evaluarCamposVacios(compRegUniFam);
    var mensaje1 = evaluarCamposObligatorios();
    if ($.trim(mensaje).length !== 0) {
        $("#mensajeRS_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        return;
    }
    if ($.trim(mensaje1).length !== 0) {
        $("#mensajeRS_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje1 + "</span>");
        return;
    }
    if (tipoSuministroRS_Cat == UNIFAMILIAR || tipoSuministroRS_Cat == MULTIFAMILIAR_S || tipoSuministroRS_Cat == MULTIFAMILIAR_P)
    {
        var listaUnidUso = getListTablaRS_Cat("#listUURS_Cat");

        if (listaUnidUso.length === 0) {
            $("#mensajeRS_Cat").html("<span class='lbFracaso'>DEBE COMPLETAR UNIDAD DE USO</span>");
            return;
        }
        for (var i in listaUnidUso) {
            if (eval(listaUnidUso[i].deFact) === true) {
                $("#mensajeRS_Cat").html("<span class='lbFracaso'>DEBE COMPLETAR DATOS DE UNIDAD DE USO</span>");
                gotoHead();
                return;
            }
        }
        var prorrateo = parseInt(calcularTotalProrrateoUnidUsoRUF_Cat());
        if (prorrateo !== 100) {
            $("#mensajeRS_Cat").html("<span class='lbFracaso'>Debe Completar el 100% del prorrateo total</span>");
            return;
        }
        if (!verificaTipoConsumoUURS_Cat()) {
            $("#mensajeRS_Cat").html("<span class='lbFracaso'>LAS UNIDADES DE USO TIENEN DIFERENTE TIPO DE CONSUMO</span>");
            gotoHead();
            return;
        }
    }
    var dirAntes = $("#txtDirTitularRS_Cat").val();
    var objComponentes = retornarDatosTitularDireccionRS_Cat();
    var rptaDir = evaluaDireccion(objComponentes.tipoZona, objComponentes.descZona, objComponentes.tipoVia, objComponentes.descVia, objComponentes.manzana, objComponentes.lote, objComponentes.numero, objComponentes.departamento);
    if (dirAntes !== rptaDir.dir && !$("#radIgualDirSuministroRS_Cat").is(":checked")) {
        $("#mensajeRS_Cat").html("<span class='lbFracaso'>ACTUALICE Y ACEPTE LA DIRECCI&Oacute;N DEL TITULAR DEL SUMINISTRO</span>");
        return;
    }

    $("#mensajeRS_Cat").html("");

    var rutas = [
        {
            id: "#txtRutaLecturaRSSL_Cat",
            descripcion: "RUTA_DE_LECTURA"
        }, {
            id: "#txtRutaRepartoRSSR_Cat",
            descripcion: "RUTA_DE_REPARTO"
        }];
    if (!$("#chkSecuenciarAutomaticoRSSL_Cat").is(":checked")) {
        rutas.push({
            id: "#txtNumSecuenciaRSSL_Cat",
            descripcion: "SECUENCIA_DE_LECTURA"
        });
    }
    if (!$("#chkSecuenciarAutomaticoRSSR_Cat").is(":checked")) {
        rutas.push({
            id: "#txtNumSecuenciaRSSR_Cat",
            descripcion: "SECUENCIA_DE_REPARTO"
        });
    }
    mensaje = evaluarCamposVacios(rutas);
    if ($.trim(mensaje).length !== 0) {
        $("#mensajeRS_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        return;
    }
    $("#dialog-ConfirmaGuardarRS_Cat").dialog("open");
}


function evaluarCamposObligatorios() {

    if (suministroRS_Cat.tipoServicio == AGUA_DESAGUE || suministroRS_Cat.tipoServicio == AGUA) {
        if (!$("#txtIdSectorAbasAguaDatComp_Cat").hasClass("ui-autocomplete-input")) {
            return "SECTOR DE AGUA VACIO";
        }
    }

    if (suministroRS_Cat.tipoServicio == AGUA_DESAGUE || suministroRS_Cat.tipoServicio == DESAGUE) {
        if (!$("#txtIdSectorAbasDesagueDatComp_Cat").hasClass("ui-autocomplete-input")) {
            return "SECTOR DE DESAG&Uuml;E VACIO";
        }
    }
    if (!$("#txtRutaRepartoRSSR_Cat").hasClass("ui-autocomplete-input")) {
        return "RUTA DE REPARTO VACIA";
    }

    if (!$("#txtRutaLecturaRSSL_Cat").hasClass("ui-autocomplete-input")) {
        return "RUTA DE LECTURA VACIA";
    }

    return "";

}
function verificarSolicitudServicioRS_Cat() {
    var tipoSuministro = suministroRS_Cat.descTipoSuministro;
    $("#msjGuardoSumRS_Cat").html("<span class='textUpper' style='font-size:9px'><b>&#191 Desea guardar suministro " + tipoSuministro + " ?</b>");
    if (tipoSuministroRS_Cat != MULTIFAMILIAR_AC)
    {
        $("#chkASolServRS_Cat_Cat").attr("checked", $("#chkPMORS_Cat").is(":checked"));
        $("#chkASolServRS_Cat_Cat").attr("disabled", $("#chkPMORS_Cat").is(":checked"));
        $("#msjGuardoSumRS_Cat2").show();
    }
    if (tipoSuministroRS_Cat == MULTIFAMILIAR_AC)
    {
        $("#msjGuardoSumRS_Cat2").hide();
    }
}

function cargarDatosSuministroRS_Cat() {
    var datar = suministroRS_Cat;
    var listUnidUsoFact = datar.arrayUnidUsoFact;
    var objFactibilidad = datar.to_factibilidad;
    var objTbConexionAgua = datar.tbConexionAgua;
    var objTbConexionDesague = datar.tbConexionDesague;
    $("#radIgualTitularSuministroRS_Cat").change();
    $("#radIgualDirSuministroRS_Cat").attr("checked", true);
    $("#radIgualDirSuministroRS_Cat").change();
    $("#radIgualTitularSuministroUURS_Cat").change();
    $("#radIgualDirPredioRUF_Cat").click();
    if (tipoSuministroRS_Cat == MULTIFAMILIAR_AC) {
        $("#radIgualDirSuministroRS_Cat").attr("disabled", true);
    }
    if (tipoSuministroRS_Cat == UNIFAMILIAR || tipoSuministroRS_Cat == MULTIFAMILIAR_S || tipoSuministroRS_Cat == MULTIFAMILIAR_P) {
        llenarDatosUnidUsoRF_Cat(listUnidUsoFact);
    }
    if (tipoSuministroRS_Cat == MULTIFAMILIAR_AC) {
        llenarDatosConexion(objTbConexionAgua, objTbConexionDesague);
    }
    if (tipoSuministroRS_Cat != MULTIFAMILIAR_AC) {
        if (datar.tipoServicio === AGUA_DESAGUE.toString() || datar.tipoServicio === AGUA.toString()) {
            if ($.trim((objFactibilidad.idCoaguaDiametro)) !== "") {
                asignarValorAC("#txtIdDiamConAguaDatComp_Cat", "#txtDescDiamConAguaDatComp_Cat", objFactibilidad.idCoaguaDiametro);
            }
            if ($.trim((objFactibilidad.coaguaLongitud)) !== "") {
                $("#txtLongAguaDatComp_Cat").val(objFactibilidad.coaguaLongitud);
            }
            if ($.trim((objFactibilidad.idOrigenConexionAgua)) !== "") {
                asignarValorAC("#txtIdOCFConAguaDatComp_Cat", "#txtDescOCFConAguaDatComp_Cat", objFactibilidad.idOrigenConexionAgua);
            }
            if ($.trim((objFactibilidad.idDiametroRedConagua)) !== "") {
                asignarValorAC("#txtIdDiamRedAguaDatComp_Cat", "#txtDescDiamRedAguaDatComp_Cat", objFactibilidad.idDiametroRedConagua);
            }
        }
        if (datar.tipoServicio === AGUA_DESAGUE.toString() || datar.tipoServicio === DESAGUE.toString()) {
            if ($.trim((objFactibilidad.idCodesaDiametro)) !== "") {
                asignarValorAC("#txtIdDiamConDesaDatComp_Cat", "#txtDescDiamConDesaDatComp_Cat", objFactibilidad.idCodesaDiametro);
            }
            if ($.trim((objFactibilidad.codesaLongitud)) !== "") {
                $("#txtLongDesaDatComp_Cat").val(objFactibilidad.codesaLongitud);
            }
            if ($.trim((objFactibilidad.idOrigenConexionDesague)) !== "") {
                asignarValorAC("#txtIdOCFConDesaDatComp_Cat", "#txtDescOCFConDesaDatComp_Cat", objFactibilidad.idOrigenConexionDesague);
            }
            if ($.trim((objFactibilidad.idTipoDesague)) !== "") {
                asignarValorAC("#txtIdTipoDesADesaDatComp_Cat", "#txtDescTipoDesADesaDatComp_Cat", objFactibilidad.idTipoDesague);
            }
            if ($.trim((objFactibilidad.idDiametroRedCondesa)) !== "") {
                asignarValorAC("#txtIdDiamRedDesaDatComp_Cat", "#txtDescDiamRedDesaDatComp_Cat", objFactibilidad.idDiametroRedCondesa);
            }
        }
    }
}

function cargarListasRS_Cat(listaTipoResponsableDatSum, listaTipoDocumentoDatSum, listaProvincias, listaTipoOrigenDatSum, origenConexionPadre, listaTipoConsumoDatSum,
        listaCategoriasDatSum, listaRutasLectura, listaRutasReparto, listaTipoConsumoUU, listaManzanaMunicipal) {
    cargaDataAutoComp(listaTipoResponsableDatSum, "#txtIdTipoResponsableRS_Cat", "#txtDescTipoResponsableRS_Cat", "#radIgualDirSuministroRS_Cat", null, null, "3010");
    cargaDataAutoComp(listaTipoDocumentoDatSum, "#txtIdTipoDocTitularRS_Cat", "#txtDescTipoDocTitularRS_Cat", "#txtDocTitularRS_Cat",
            function (tipoDoc) {
                verificarTipoDocCliente(tipoDoc, "#txtDocTitularRS_Cat", "#trClienteNaturalRS_Cat", "#trClienteRUCRS_Cat");
            }, null, "3007");
    cargaDataAutoComp(listaProvincias, "#txtIdProvinciaTitularRS_Cat", "#txtDescProvinciaTitularRS_Cat", "#txtIdDistritoTitularRS_Cat",
            function (id_provincia) {
                obtenerDistritos(id_provincia, '0', "#txtIdDistritoTitularRS_Cat", "#txtDescDistritoTitularRS_Cat", "#txtIdZonaTitularRS_Cat",
                        function (id_distrito) {
                            obtenerZonas(id_provincia, id_distrito, "#txtIdZonaTitularRS_Cat", "#txtTipoZonaTitularRS_Cat", "#txtDescZonaTitularRS_Cat", "#txtIdViaTitularRS_Cat");
                            obtenerVias(id_provincia, id_distrito, "#txtIdViaTitularRS_Cat", "#txtTipoViaTitularRS_Cat", "#txtDescViaTitularRS_Cat", "#txtManzanaTitularRS_Cat");
                        }
                );
            });
    cargaDataListAuto(listaManzanaMunicipal, "#datalistManzanasMuniRS_Cat", "#txtManzanaTitularRS_Cat", "#txtLoteTitularRS_Cat", "8054", function () {
        verificarCambiosAC("#txtManzanaTitularRS_Cat", ["#txtDirTitularRS_Cat"]);
    });
    if (listaRutasLectura.length !== 0) {
        rutasLecturaRS_Cat = listaRutasLectura;
        cargaDataAutoComp(listaRutasLectura, "#txtRutaLecturaRSSL_Cat", "#txtDescRutaLecturaRSSL_Cat", "#txtNumSecuenciaRSSL_Cat", function () {
            reiniciarTablaLecturaRS_Cat();
        }, 1, null, function () {
            actualizarListaRutasLecturaRS_Cat(suministroRS_Cat.to_predio.idProvi, suministroRS_Cat.to_predio.idDistri, suministroRS_Cat.to_predio.sectorComercial);
        });
    } else {
        $("#txtRutaLecturaRSSL_Cat").keypress(function (event) {
            var tecla = event.keyCode;
            if (tecla == 115) {
                actualizarListaRutasLecturaRS_Cat(suministroRS_Cat.to_predio.idProvi, suministroRS_Cat.to_predio.idDistri, suministroRS_Cat.to_predio.sectorComercial);
            }
        });
    }
    if (listaRutasReparto.length !== 0) {
        rutasRepartoRS_Cat = listaRutasReparto;
        cargaDataAutoComp(listaRutasReparto, "#txtRutaRepartoRSSR_Cat", "#txtDescRutaRepartoRSSR_Cat", "#txtNumSecuenciaRSSR_Cat", function () {
            reiniciarTablaRepartoRS_Cat();
        }, 1, null, function () {
            actualizarListaRutasRepartoRS_Cat(suministroRS_Cat.to_predio.idProvi, suministroRS_Cat.to_predio.idDistri, suministroRS_Cat.to_predio.sectorComercial);
        });
    } else {
        $("#txtRutaRepartoRSSR_Cat").keypress(function (event) {
            var tecla = event.keyCode;
            if (tecla == 115) {
                actualizarListaRutasRepartoRS_Cat(suministroRS_Cat.to_predio.idProvi, suministroRS_Cat.to_predio.idDistri, suministroRS_Cat.to_predio.sectorComercial);
            }
        });
    }

    asignarValorAC("#txtIdTipoResponsableRS_Cat", "#txtDescTipoResponsableRS_Cat", 1);
    if (tipoSuministroRS_Cat != MULTIFAMILIAR_AC) {
        if (suministroRS_Cat.tipoServicio == AGUA_DESAGUE || suministroRS_Cat.tipoServicio == AGUA) {
            asignarValorAC("#txtIdSitActAguaDatComp_Cat", "#txtDescSitActAguaDatComp_Cat", 1);
        }
        if (suministroRS_Cat.tipoServicio == AGUA_DESAGUE || suministroRS_Cat.tipoServicio == DESAGUE) {
            asignarValorAC("#txtIdSitActDesaDatComp_Cat", "#txtDescSitActDesaDatComp_Cat", 1);
        }
    }
    if (tipoSuministroRS_Cat == UNIFAMILIAR || tipoSuministroRS_Cat == MULTIFAMILIAR_S || tipoSuministroRS_Cat == MULTIFAMILIAR_P) {
        cargaDataAutoComp(listaTipoConsumoUU, "#txtIdConsumoUURS_Cat", "#txtDescConsumoUURS_Cat", "#txtIdVolAsigUURS_Cat", function (idTipoConsumo) {
            verificarTipoConsumoUURS(idTipoConsumo);
        });
        cargaDataAutoComp(listaProvincias, "#txtIdProvinciaClienteUURS_Cat", "#txtDescProvinciaClienteUURS_Cat", "#txtIdDistritoClienteUURS_Cat",
                function (id_provincia) {
                    obtenerDistritos(id_provincia, "0", "#txtIdDistritoClienteUURS_Cat", "#txtDescDistritoClienteUURS_Cat", "#txtNumZonaClienteUURS_Cat", function (id_distrito) {
                        obtenerZonas(id_provincia, id_distrito, "#txtNumZonaClienteUURS_Cat", "#txtTipoZonaClienteUURS_Cat", "#txtDescZonaClienteUURS_Cat", "#txtNumViaClienteUURS_Cat");
                        obtenerVias(id_provincia, id_distrito, "#txtNumViaClienteUURS_Cat", "#txtTipoViaClienteUURS_Cat", "#txtDescViaClienteUURS_Cat", "#txtMznClienteUURS_Cat");
                    });
                });
        cargaDataAutoComp(listaCategoriasDatSum, "#txtIdCategoriaUU_Cat", "#txtDescCategoriaUURS_Cat", "#txtIdConsumoUURS_Cat",
                function (idCategoria) {
                    verificarCategoriaRS_Cat(idCategoria);
                }, null, null, function () {
            obtenerCategorias("#txtIdCategoriaUU_Cat", "#txtDescCategoriaUURS_Cat", "#txtIdConsumoUURS_Cat", function (idCategoria) {
                verificarCategoriaRS_Cat(idCategoria);
            }, false);
        });
        cargaDataAutoComp(listaTipoDocumentoDatSum, "#txtIdTipoDocClienteUURS_Cat", "#txtDescTipoDocClienteUURS_Cat", "#txtDocClienteUURS_Cat",
                function (tipoDoc) {
                    verificarTipoDocCliente(tipoDoc, "#txtDocClienteUURS_Cat", "#trClienteNaturalUURS_Cat", "#trClienteRUCUURS_Cat");
                }, null, "3007");
        asignarValorAC("#txtIdTipoDocClienteUURS_Cat", "#txtDescTipoDocClienteUURS_Cat", 1);
    }
}
function reiniciarTablaRepartoRS_Cat() {
    $("#listSecuenciasRSSR_Cat").clearGridData();
    $("#listSecuenciasRSSR_Cat").trigger('reloadGrid');
    $("#listSecuenciasRSSR_Cat").setCaption("SECUENCIAS DE RUTA REPARTO N&deg: ");
}
function reiniciarTablaLecturaRS_Cat() {
    $("#listSecuenciasRSSL_Cat").clearGridData();
    $("#listSecuenciasRSSL_Cat").trigger('reloadGrid');
    $("#listSecuenciasRSSL_Cat").setCaption("SECUENCIAS DE RUTA LECTURA N&deg: ");
}
function obtenerSecuenciasLecturaRS_Cat() {
    var numRuta = $("#txtRutaLecturaRSSL_Cat").val();
    var numCorrRuta = obtenerNumCorrRutaLecturaRS_Cat();
    var dataToSend = {
        numCorrRuta: numCorrRuta
    };
    ajaxGeneral("obtenerSecuenciasLectura.htm", dataToSend, function () {
        adcoui("#btnVerSecuenciaRSSL_Cat", false);
        setMensaje("#mensajeRSSL_Cat", "OBTENIENDO SECUENCIAS", 1);
        reiniciarTablaLecturaRS_Cat();
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, datare) {
                    var listaSecuencia = JSON.parse(datare);
                    setMensaje("#mensajeRSSL_Cat", mensaje, 0);
                    $("#listSecuenciasRSSL_Cat").setGridParam({
                        data: listaSecuencia
                    });
                    $("#listSecuenciasRSSL_Cat").setCaption("SECUENCIAS DE RUTA LECTURA N&deg: " + numRuta);
                    $("#listSecuenciasRSSL_Cat").trigger('reloadGrid');
                }, function (mensaje) {
            setMensaje("#mensajeRSSL_Cat", mensaje, 0);
        }, function (mensaje) {
            setMensaje("#mensajeRSSL_Cat", mensaje, 0);
        }, true);
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeRSSL_Cat", errorThrow, 0);
    }, function () {
        adcoui("#btnVerSecuenciaRSSL_Cat", true);
    });
}

function obtenerSecuenciasRepartoRS_Cat() {
    var numRuta = $("#txtRutaRepartoRSSR_Cat").val();
    var numCorrRuta = obtenerNumCorrRutaRepartoRS_Cat();
    var dataToSend = {
        numCorrRuta: numCorrRuta
    };
    ajaxGeneral("obtenerSecuenciasReparto.htm", dataToSend, function () {
        adcoui("#btnVerSecuenciaRSSR_Cat", false);
        setMensaje("#mensajeRSSR_Cat", "OBTENIENDO SECUENCIAS", 1);
        reiniciarTablaRepartoRS_Cat();
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, datare) {
                    var listaSecuencia = JSON.parse(datare);
                    setMensaje("#mensajeRSSR_Cat", mensaje, 0);
                    $("#listSecuenciasRSSR_Cat").setGridParam({
                        data: listaSecuencia
                    });
                    $("#listSecuenciasRSSR_Cat").setCaption("SECUENCIAS DE RUTA REPARTO N&deg: " + numRuta);
                    $("#listSecuenciasRSSR_Cat").trigger('reloadGrid');
                }, function (mensaje) {
            setMensaje("#mensajeRSSR_Cat", mensaje, 0);
        }, function (mensaje) {
            setMensaje("#mensajeRSSR_Cat", mensaje, 0);
        }, true);
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeRSSR_Cat", errorThrow, 0);
    }, function () {
        adcoui("#btnVerSecuenciaRSSR_Cat", true);
    });
}

function obtenerNumCorrRutaRepartoRS_Cat() {
    var numRuta = $("#txtRutaRepartoRSSR_Cat").val();
    for (var i in rutasRepartoRS_Cat) {
        if (rutasRepartoRS_Cat[i].id == numRuta) {
            return rutasRepartoRS_Cat[i].tipo || rutasRepartoRS_Cat[i].idCorr;
        }
    }
    return null;
}

function obtenerNumCorrRutaLecturaRS_Cat() {
    var numRuta = $("#txtRutaLecturaRSSL_Cat").val();
    for (var i in rutasLecturaRS_Cat) {
        if (rutasLecturaRS_Cat[i].id == numRuta) {
            return rutasLecturaRS_Cat[i].tipo || rutasLecturaRS_Cat[i].idCorr;
        }
    }
    return null;
}

function actualizarListaRutasLecturaRS_Cat(idProvincia, idDistrito, idSectorComercial) {
    rutasLecturaRS_Cat = null;
    ajaxGeneral("obtenerRutasLecturaTO.htm", {
        idProvincia: idProvincia,
        idDistrito: idDistrito,
        idSectorComercial: idSectorComercial
    },
    function () {
        estilosInicioBusquedaAC("#txtRutaLecturaRSSL_Cat", "#txtDescRutaLecturaRSSL_Cat");
    },
            function (datare) {
                var datarjson = JSON.parse(datare);
                rutasLecturaRS_Cat = datarjson;
                cargaDataAutoComp(datarjson,
                        "#txtRutaLecturaRSSL_Cat", "#txtDescRutaLecturaRSSL_Cat", "#txtNumSecuenciaRSSL_Cat",
                        function (id, data) {
                            reiniciarTablaLecturaRS_Cat();
                        }, 1, null, function () {
                    actualizarListaRutasLecturaRS_Cat(idProvincia, idDistrito, idSectorComercial);
                });
                estilosFinBusquedaAC("#txtRutaLecturaRSSL_Cat", "#txtDescRutaLecturaRSSL_Cat");
                if (datare != '[]') {
                } else {
                    $("#txtDescRutaLecturaRSSL_Cat").addClass("lbFracaso");
                    $("#txtDescRutaLecturaRSSL_Cat").val(".:.ERROR.:.");
                }
            },
            function () {
            },
            function () {
                $("#txtRutaLecturaRSSL_Cat").focus();
            });
}

function actualizarListaRutasRepartoRS_Cat(idProvincia, idDistrito, idSectorComercial) {
    rutasRepartoRS_Cat = null;
    ajaxGeneral("obtenerRutasRepartoTO.htm", {
        idProvincia: idProvincia,
        idDistrito: idDistrito,
        idSectorComercial: idSectorComercial
    },
    function () {
        estilosInicioBusquedaAC("#txtRutaRepartoRSSR_Cat", "#txtDescRutaRepartoRSSR_Cat");
    },
            function (datare) {
                var datarjson = JSON.parse(datare);
                rutasRepartoRS_Cat = datarjson;
                cargaDataAutoComp(datarjson,
                        "#txtRutaRepartoRSSR_Cat", "#txtDescRutaRepartoRSSR_Cat", "#txtNumSecuenciaRSSR_Cat",
                        function (id, data) {
                            reiniciarTablaRepartoRS_Cat();
                        }, 1, null, function () {
                    actualizarListaRutasRepartoRS_Cat(idProvincia, idDistrito, idSectorComercial);
                });
                estilosFinBusquedaAC("#txtRutaRepartoRSSR_Cat", "#txtDescRutaRepartoRSSR_Cat");
                if (datare != '[]') {
                } else {
                    $("#txtDescRutaRepartoRSSR_Cat").addClass("lbFracaso");
                    $("#txtDescRutaRepartoRSSR_Cat").val(".:.ERROR.:.");
                }
            },
            function () {
            },
            function () {
                $("#txtRutaRepartoRSSR_Cat").focus();
            });

}

function dataCamposSuministroRC_Cat() {
    var dataPost = {};
    dataPost.tipoSuministro = suministroRS_Cat.tipoSuministro;
    dataPost.idCorrRutaLectura = obtenerNumCorrRutaLecturaRS_Cat();
    dataPost.idCorrRutaReparto = obtenerNumCorrRutaRepartoRS_Cat();
    dataPost.numSecuenciaLectura = $("#txtNumSecuenciaRSSL_Cat").val();
    dataPost.numSecuenciaReparto = $("#txtNumSecuenciaRSSR_Cat").val();
    dataPost.observacionRutaLectura = $("#txtObvsRSSL_Cat").val();
    dataPost.observacionRutaReparto = $("#txtObvsRSSR_Cat").val();
    dataPost.secuenciarLecturaAutomatico = $("#chkSecuenciarAutomaticoRSSL_Cat").is(":checked");
    dataPost.secuenciarRepartoAutomatico = $("#chkSecuenciarAutomaticoRSSR_Cat").is(":checked");
    if (tipoSuministroRS_Cat == MULTIFAMILIAR_AC || tipoSuministroRS_Cat == MULTIFAMILIAR_S)
    {
        dataPost.numInscripcionPadre = suministroRS_Cat.numInscripcionPadre;
    }
    if (tipoSuministroRS_Cat == UNIFAMILIAR || tipoSuministroRS_Cat == MULTIFAMILIAR_P) {
        dataPost.idCiclo = $("#txtIdCicloRS_cat").val();
    }

    if (tipoSuministroRS_Cat !== MULTIFAMILIAR_AC)
    {
        dataPost.solicitudServ = ($("#chkASolServRS_Cat_Cat").is(":checked")) ? 1 : 0;
        dataPost.opDireccionReparto = $("#radIgualDirPredioRUF_Cat").is(":checked") ? '1' : '2',
                dataPost.objTitularDireccion = JSON.stringify(retornarDatosTitularDireccionEnvRS_Cat());

        if (tipoSuministroRS_Cat == MULTIFAMILIAR_S) {
            dataPost.objTitular = JSON.stringify(retornarDatosTitularEnvRS_Cat());
            dataPost.tipoResponsable = $("#txtIdTipoResponsableRS_Cat").val();
            dataPost.numPredio = $("#txtNumPredioRS_Cat").val();
        }

        if (tipoSuministroRS_Cat == UNIFAMILIAR || tipoSuministroRS_Cat == MULTIFAMILIAR_S || tipoSuministroRS_Cat == MULTIFAMILIAR_P) {
            dataPost.arrayUnidUso = JSON.stringify(retornarDatosUnidadUso());
        }

        dataPost.pmo = $("#chkPMORS_Cat").is(":checked");
        dataPost.numContr = $("#txtNumContratoRS_Cat").val();

        if (suministroRS_Cat.tipoServicio == AGUA_DESAGUE || suministroRS_Cat.tipoServicio == AGUA) {
            dataPost.objConexionAgua = JSON.stringify(retornarDatosConexionAguaRS_Cat());
        }
        if (suministroRS_Cat.tipoServicio == AGUA_DESAGUE || suministroRS_Cat.tipoServicio == DESAGUE) {
            dataPost.objConexionDesague = JSON.stringify(retornarDatosConexionDesagueRS_Cat());
        }
        //        }
    }
    return dataPost;
}

function guardarSuministroRS_Cat() {
    ajaxGeneral("guardarSuministro.htm", dataCamposSuministroRC_Cat(),
            function () {
                setMensaje("#mensajeRS_Cat", "Guardando ... ", 1);
                adcoui("#btnGuardarSuministroRS_Cat", false);
            },
            function (datar) {
                ejecutarSuccessDefault(datar,
                        function (mensaje, datar) {
                            var datare = JSON.parse(datar);
                            $("#dialog-GuardoSuminRS_Cat").dialog("open");
                            //setMensaje("#mensajeRS_Cat", mensaje,0);
                            $("#mensajeRS_Cat").html("");
                            $("#dialog-GuardoSuminRS_Cat").dialog("option", "buttons", {
                                Aceptar: function () {
                                    $(this).dialog("close");
                                    var parametros = {
                                        numInscripcion: datare.num_inscripcion,
                                        solicitudServ: datare.num_solicitudServ
                                    };
                                    cargaDinamicoComercial($("#idFlujoRS_Cat").val(), "accionMensajeGuardoSuministro", "#cat_registrarUniFamiliarDatSum", parametros);
                                }
                            });
                        }, function (mensaje) {
                    setMensaje("#mensajeRS_Cat", mensaje, 0);
                }, function (mensaje) {
                    setMensaje("#mensajeRS_Cat", mensaje, 0);
                });
            }, function () {
    },
            function () {
                adcoui("#btnGuardarSuministroRS_Cat", true);
            });
}
function autocompletarDatosSuministro() {
    if (suministroRS_Cat.tipoServicio === AGUA_DESAGUE.toString() || suministroRS_Cat.tipoServicio === AGUA.toString()) {
        mdch("#chkPMORS_Cat", datosSuministro_Cat.pmo);
        asignarValorAC("#txtIdTipoAbasAguaDatComp_Cat", "#txtDescTipoAbasAguaDatComp_Cat", JSON.parse(datosSuministro_Cat.objConexionAgua).idTipoAbastecimientoAguaT);
        asignarValorAC("#txtIdSectorAbasAguaDatComp_Cat", "#txtDescSectorAbasAguaDatComp_Cat", JSON.parse(datosSuministro_Cat.objConexionAgua).tipoSecAgua);
        $("#txtFechaConAguaDatCompRUF_Cat").val(JSON.parse(datosSuministro_Cat.objConexionAgua).fechaConagua);
        asignarValorAC("#txtIdCaratAguaDatComp_Cat", "#txtDescCaratAguaDatComp_Cat", JSON.parse(datosSuministro_Cat.objConexionAgua).idCaracteristicaAguaT);
        asignarValorAC("#txtIdMatAguaDatComp_Cat", "#txtDescMatAguaDatComp_Cat", JSON.parse(datosSuministro_Cat.objConexionAgua).idMaterialConaguaT);
        asignarValorAC("#txtIdDiamRedAguaDatComp_Cat", "#txtDescDiamRedAguaDatComp_Cat", JSON.parse(datosSuministro_Cat.objConexionAgua).idDiametroRedAguaT);
        asignarValorAC("#txtIdMatCajaAguaDatComp_Cat", "#txtDescMatCajaAguaDatComp_Cat", JSON.parse(datosSuministro_Cat.objConexionAgua).idMaterialCajaAguaT);
        asignarValorAC("#txtIdUbiCajaAguaDatComp_Cat", "#txtDescUbiCajaAguaDatComp_Cat", JSON.parse(datosSuministro_Cat.objConexionAgua).idUbicacionCajaAguaT);
        asignarValorAC("#txtIdMarcoTapaAguaDatComp_Cat", "#txtDescMarcoTapaAguaDatComp_Cat", JSON.parse(datosSuministro_Cat.objConexionAgua).idMarcoTapaT);
        asignarValorAC("#txtIdEntEjecAguaDatComp_Cat", "#txtDescEntEjecAguaDatComp_Cat", JSON.parse(datosSuministro_Cat.objConexionAgua).idEntidadEjecutoraT);
    }
    if (suministroRS_Cat.tipoServicio === AGUA_DESAGUE.toString() || suministroRS_Cat.tipoServicio === DESAGUE.toString()) {
        asignarValorAC("#txtIdTipoAbasDesagueDatComp_Cat", "#txtDescTipoAbasDesagueDatComp_Cat", JSON.parse(datosSuministro_Cat.objConexionDesague).idTipoDesagueT);
        asignarValorAC("#txtIdSectorAbasDesagueDatComp_Cat", "#txtDescSectorAbasDesagueDatComp_Cat", JSON.parse(datosSuministro_Cat.objConexionDesague).tipoSecDes);
        $("#txtFechaConDesaDatCompRUF_Cat").val(JSON.parse(datosSuministro_Cat.objConexionDesague).fechaCodesa)
        asignarValorAC("#txtIdCaratDesaDatComp_Cat", "#txtDescCaratDesaDatComp_Cat", JSON.parse(datosSuministro_Cat.objConexionDesague).idCaracteristicaDesagueT);
        asignarValorAC("#txtIdMatDesaDatComp_Cat", "#txtDescMatDesaDatComp_Cat", JSON.parse(datosSuministro_Cat.objConexionDesague).idMaterialDesagueT);
        asignarValorAC("#txtIdDiamRedDesaDatComp_Cat", "#txtDescDiamRedDesaDatComp_Cat", JSON.parse(datosSuministro_Cat.objConexionDesague).idDiametroRedColectoraT);
        asignarValorAC("#txtIdMatCajaDesaDatComp_Cat", "#txtDescMatCajaDesaDatComp_Cat", JSON.parse(datosSuministro_Cat.objConexionDesague).idMaterialCajaDesagueT);
        asignarValorAC("#txtIdUbiCajaDesaDatComp_Cat", "#txtDescUbiCajaDesaDatComp_Cat", JSON.parse(datosSuministro_Cat.objConexionDesague).idUbicacionCajaDesagueT);
        asignarValorAC("#txtIdEntEjecDesaDatComp_Cat", "#txtDescEntEjecDesaDatComp_Cat", JSON.parse(datosSuministro_Cat.objConexionDesague).idEntidadEjecutoraT);
        asignarValorAC("#txtMarcoTapaDesaDatComp_Cat", "#txtDescMarcoTapaDesaDatComp_Cat", JSON.parse(datosSuministro_Cat.objConexionDesague).idMarcoTapaT);
        asignarValorAC("#txtEstadoCajaDesagueDesaDatComp_Cat", "#txtDescEstadoCajaDesagueDesaDatComp_Cat", JSON.parse(datosSuministro_Cat.objConexionDesague).idEstadoCajaDesagueT);
        asignarValorAC("#txtTipoCajaDesagueDesaDatComp_Cat", "#txtDescTipoCajaDesagueDesaDatComp_Cat", JSON.parse(datosSuministro_Cat.objConexionDesague).idTipoCajaDesagueT);
    }
}

function crearTablaUURS_Cat(divTabla, listUnidUso) {
    var pListUnidUso = "p".concat(listUnidUso);
    $(divTabla).html("<table id='" + listUnidUso + "'></table><div id='" + pListUnidUso + "'></div>");
    jQuery("#" + listUnidUso).jqGrid({
        datatype: "local",
        height: 'auto',
        rowNum: 20,
        width: 720,
        rowList: [20,40,60],
        colNames: ['Num', 'id', 'idc', 'Categoria', 'id3', 'Tipo Consumo', 'idVA', 'descVA', 'id4', 'Tipo CIIU', 'Prorrateo', 'Habitantes',
            'Cliente', 'objCliente', 'objClienteDir', 'opClienteUnidUso', 'deFact', 'Temporal', 'FlagTemporal', 'Duracion'],
        colModel: [
            {
                name: 'id',
                index: 'id',
                align: 'center',
                width: 1,
                hidden: true,
                key: true,
                height: 20
            },
            {
                name: 'numUnidadUso',
                index: 'numUnidadUso',
                align: 'center',
                width: 15
            },
            {
                name: 'idCategoria',
                index: 'idCategoria',
                width: 1,
                hidden: true,
                align: 'center'
            },
            {
                name: 'descCate',
                index: 'descCate',
                width: 30,
                align: 'center'
            },
            {
                name: 'idTipoConsumo',
                index: 'idTipoConsumo',
                width: 1,
                hidden: true,
                align: 'center'
            },
            {
                name: 'descTipoConsumo',
                index: 'descTipoConsumo',
                width: 1,
                hidden: true,
                align: 'center'
            },
            {
                name: 'idValorAsignado',
                index: 'idValorAsignado',
                width: 1,
                hidden: true,
                align: 'center'
            },
            {
                name: 'descValorAsignado',
                index: 'descValorAsignado',
                width: 1,
                hidden: true,
                align: 'center'
            },
            {
                name: 'idCIIU',
                index: 'idCIIU',
                width: 1,
                hidden: true,
                align: 'center'
            },
            {
                name: 'descCIIU',
                height: 20,
                index: 'descCIIU',
                width: 30,
                align: 'center'
            },
            {
                name: 'prorrateo',
                index: 'prorrateo',
                width: 20,
                align: 'center'
            },
            {
                name: 'numHabitantes',
                index: 'numHabitantes',
                width: 15,
                align: 'center'
            },
            {
                name: 'nombreCliente',
                index: 'nombreCliente',
                width: 40,
                align: 'center',
                classes: 'textUpper'
            },
            {
                name: 'objClienteUnidUso',
                index: 'objClienteUnidUso',
                width: 1,
                hidden: true,
                align: 'center'
            },
            {
                name: 'objClienteDirUnidUso',
                index: 'objClienteDirUnidUso',
                width: 1,
                hidden: true,
                align: 'center'
            },
            {
                name: 'opClienteUnidUso',
                index: 'opClienteUnidUso',
                width: 1,
                hidden: true,
                align: 'center'
            },
            {
                name: 'deFact',
                index: 'deFact',
                width: 1,
                hidden: true,
                align: 'center'
            },
            {
                name: 'temporal',
                index: 'temporal',
                align: 'center',
                width: 15
            },
            {
                name: 'flagTemporal',
                index: 'flagTemporal',
                align: 'center',
                hidden: true

            },
            {
                name: 'duracion',
                index: 'duracion',
                align: 'center',
                width: 15
            }

        ],
        pager: "#" + pListUnidUso,
        viewrecords: true,
        onSelectRow: function(id){
            if(id && id!==lastSel){
                jQuery("#" + listUnidUso).saveRow(lastSel,true,'clientArray');
                jQuery("#" + listUnidUso).editRow(id,true);
            }
            lastSel=id;
        },
        hidegrid: false,
        sortname: 'categoria',
        caption: "Tabla Unidad de Uso"
    });
    $.addBtnImprimir("#" + listUnidUso);
}

/************************************ UNIDAD USO *******************************/

function aceptarDireccionTitularRS_Cat() {
    var comp = [{
            id: "#txtIdProvinciaTitularRS_Cat",
            descripcion: "PROVINCIA"
        }, {
            id: "#txtIdDistritoTitularRS_Cat",
            descripcion: "DISTRITO"
        },
        {
            id: "#txtIdZonaTitularRS_Cat",
            descripcion: "ZONA"
        }, {
            id: "#txtIdViaTitularRS_Cat",
            descripcion: "V&Iacute;A"
        }];
    var objComponentes = retornarDatosTitularDireccionRS_Cat();
    var rptaDir = evaluaDireccion(objComponentes.tipoZona, objComponentes.descZona, objComponentes.tipoVia, objComponentes.descVia, objComponentes.manzana, objComponentes.lote, objComponentes.numero, objComponentes.departamento);
    if (rptaDir.error != null) {
        $("#mensajeRS_Cat").html("<span class='lbFracaso'>" + rptaDir.error + "</span>");
        $("#txtDirTitularRS_Cat").val("");
        gotoHead();
    }
    else {
        $("#mensajeRS_Cat").html("");
        $("#txtDirTitularRS_Cat").val(rptaDir.dir);
    }
    if ($("#radIgualDirTitularUURS_Cat").is(":checked"))
        $("#radIgualDirTitularUURS_Cat").click();
    if ($("#radIgualDirTitularRUF_Cat").is(":checked"))
        $("#radIgualDirTitularRUF_Cat").click();
}

function actualizarUnidUsoRS_Cat() {
    var arrayUnidUso = obtenerDataUURS_Cat();
    $("#listUnidUsoRS_Cat").setRowData(arrayUnidUso.id, arrayUnidUso);
    $("#listUURS_Cat").trigger('reloadGrid');
    $('#tabs_regsum').tabs({
        disabled: []
    });
    $('#tabs_regsum').tabs('select', 3);
    $("#tabs_regsum").tabs({
        disabled: [4]
    });
    adcoui("#btnGuardarSuministroRS_Cat", true);
    notificarProrrateoUURS_Cat();
    notificaTipoConsumoUURS_Cat();

}

function obtenerDataUURS_Cat() {
    var arrayUnidUso;
    var objClienteUnidUso = {};
    var objClienteDirUnidUso = {};
    var opClienteUU = $("#hddOpcionClienteUURS_Cat").val();
    var opClienteDirUU = ($("#radIgualDirUUS_Cat").is(":checked")) ? ($("#radIgualDirSuministroUUS_Cat").is(":checked") ? "1" : "2") : "0";
    var k = $("#hddIdUnidUsoRS_Cat").val();
    var btn = "<input type='button' id='btn_tbm_\u0022" + (k) + "\u0022' class='btnTr' onclick='editarUnidUsoRS_Cat(\u0022" + (k) + "\u0022)' value='" + k + "'  />"
    var tipoDoc = $("#txtIdTipoDocClienteUURS_Cat").val();
    arrayUnidUso = getItemFromJQGRID("#listUURS_Cat", k);
    objClienteUnidUso.tbClientePK = {
        idTipoDocumentoT: tipoDoc,
        idCliente: $("#txtDocClienteUURS_Cat").val()
    };
    objClienteUnidUso.nombreCliente = $("#txtNombresClienteUURS_Cat").val();
    objClienteUnidUso.apellidoPaterno = $("#txtApePatClienteUURS_Cat").val();
    objClienteUnidUso.apellidoMaterno = $("#txtApeMatClienteUURS_Cat").val();
    objClienteUnidUso.telefonoCliente = $("#txtTelFijoRS_Cat").val();
    objClienteUnidUso.celularCliente = $("#txtCelularClienteUURS_Cat").val();
    objClienteUnidUso.razonSocial = $("#txtRazSocialClienteUURS_Cat").val();
    objClienteDirUnidUso = retornarDatosTitularDirUURS_Cat();

    objClienteUnidUso.opClienteUU = opClienteUU;
    objClienteDirUnidUso.opClienteDirUU = opClienteDirUU;

    arrayUnidUso.objClienteUnidUso = JSON.stringify(objClienteUnidUso);
    arrayUnidUso.objClienteDirUnidUso = JSON.stringify(objClienteDirUnidUso);

    arrayUnidUso.id = arrayUnidUso.id;
    arrayUnidUso.numUnidadUso = btn;
    arrayUnidUso.idCategoria = $("#txtIdCategoriaUU_Cat").val();
    arrayUnidUso.descCate = $("#txtDescCategoriaUURS_Cat").val();
    arrayUnidUso.idTipoConsumo = $("#txtIdConsumoUURS_Cat").val();
    arrayUnidUso.descTipoConsumo = $("#txtDescConsumoUURS_Cat").val();

    arrayUnidUso.idValorAsignado = $("#txtIdVolAsigUURS_Cat").val();
    arrayUnidUso.descValorAsignado = $("#txtDescVolAsigUURS_Cat").val();

    arrayUnidUso.idCIIU = $("#txtIdCiiuUURS_Cat").val();
    arrayUnidUso.descCIIU = $("#txtDescCiiuRS_Cat").val();
    arrayUnidUso.numHabitantes = $("#txtNumHabitantesUURS_Cat").val();
    if (tipoDoc == "2") {
        arrayUnidUso.nombreCliente = $.trim(objClienteUnidUso.razonSocial);
    } else {
        arrayUnidUso.nombreCliente = $.trim(objClienteUnidUso.nombreCliente + " " + objClienteUnidUso.apellidoPaterno + " " + objClienteUnidUso.apellidoMaterno);
    }
    arrayUnidUso.deFact = false;
    arrayUnidUso.prorrateo = $("#txtProrrateoUURS_Cat").val();
    arrayUnidUso.flagTemporal = $("#chkUnidUsoTemUURS_Cat").is(":checked") ? true : false;
    arrayUnidUso.temporal = "<input type='checkbox' " + (arrayUnidUso.flagTemporal ? "checked='checked'" : "") + " onClick='this.checked= !this.checked'>";
    arrayUnidUso.duracion = arrayUnidUso.flagTemporal ? $("#txtDurTemUniUsoUURS_Cat").val() : "--";

    return arrayUnidUso;
}

function aceptarDireccionClienteUURS_Cat() {
    var comp = [{
            id: "#txtIdProvinciaClienteUURS_Cat",
            descripcion: "PROVINCIA"
        }, {
            id: "#txtIdDistritoClienteUURS_Cat",
            descripcion: "DISTRITO"
        },
        {
            id: "#txtNumZonaClienteUURS_Cat",
            descripcion: "ZONA"
        }, {
            id: "#txtNumViaClienteUURS_Cat",
            descripcion: "V&Iacute;A"
        }];
    var mensaje = evaluarCamposVacios(comp);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeRS_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES CLIENTE: " + mensaje + "</span>");
        return;
    }
    var objComponentes = {
        tipoZona: $("#txtTipoZonaClienteUURS_Cat").val(),
        descZona: $("#txtDescZonaClienteUURS_Cat").val(),
        tipoVia: $("#txtTipoViaClienteUURS_Cat").val(),
        descVia: $("#txtDescViaClienteUURS_Cat").val(),
        manzana: $("#txtMznClienteUURS_Cat").val(),
        lote: $("#txtLoteClienteUURS_Cat").val(),
        numero: $("#txtNroMunicipalClienteUURS_Cat").val(),
        departamento: $("#txtNroDptoClienteUURS_Cat").val()
    };
    var rptaDir = evaluaDireccion(objComponentes.tipoZona, objComponentes.descZona, objComponentes.tipoVia, objComponentes.descVia, objComponentes.manzana, objComponentes.lote, objComponentes.numero, objComponentes.departamento);
    if (rptaDir.error != null) {
        $("#mensajeRS_Cat").html("<span class='lbFracaso'>" + rptaDir.error + "</span>");
        $("#txtDirClienteUURS_Cat").val("");
        gotoHead();
    }
    else {
        $("#mensajeRS_Cat").html("");
        $("#txtDirClienteUURS_Cat").val(rptaDir.dir);
    }
}

function llenarDatosUnidUsoRF_Cat(listaUnidUso) {
    var prorrateo = redondea(((100 - calcularTotalProrrateoUnidUsoRUF_Cat()) / listaUnidUso.length), 2);
    var cont = Number(0);
    for (var i in listaUnidUso) {
        listaUnidUso[i].prorrateo = prorrateo;
        listaUnidUso[i].id = parseInt(++cont);
        listaUnidUso[i].deFact = true;
        listaUnidUso[i].numUnidadUso = "<input type='button' id='btn_tbm_\u0022" + (i) + "\u0022' class='btnTr' onclick='editarUnidUsoRS_Cat(\u0022" + (listaUnidUso[i].id) + "\u0022)' value='" + listaUnidUso[i].id + "'  />";
        listaUnidUso[i].descCate = buscarAC("#txtIdCategoriaUU_Cat", listaUnidUso[i].idCategoria);
        listaUnidUso[i].idCIIU = listaUnidUso[i].idCiiu;
        listaUnidUso[i].descCIIU = buscarAC("#txtIdCiiuUURS_Cat", listaUnidUso[i].idCiiu);
        //listaUnidUso[i].flagTemporal=listaUnidUso[i].flagTemporal;
        listaUnidUso[i].temporal = "<input type='checkbox' " + (listaUnidUso[i].flagTemporal ? "checked='checked'" : "") + " onClick='this.checked= !this.checked'>";
        listaUnidUso[i].duracion = listaUnidUso[i].duracion == -1 ? "--" : listaUnidUso[i].duracion;
        $("#listUURS_Cat").addRowData(listaUnidUso[i].numUnidadUso, listaUnidUso[i]);
    }
    $("#listUURS_Cat").trigger('reloadGrid');
    $("#txtTotalProrrateoUURS_Cat").text(calcularTotalProrrateoUnidUsoRUF_Cat());
}

function llenarDatosTitularUURS_Cat(objTitular) {
    asignarValorAC("#txtIdTipoDocClienteUURS_Cat", "#txtDescTipoDocClienteUURS_Cat", $.trim(objTitular.tbClientePK.idTipoDocumentoT));
    $("#txtDocClienteUURS_Cat").val(objTitular.tbClientePK.idCliente);
    verificarTipoDocCliente($("#txtIdTipoDocClienteUURS_Cat").val(), "#txtDocClienteUURS_Cat", "#trClienteNaturalUURS_Cat", "#trClienteRUCUURS_Cat");
    if (objTitular.tbClientePK.idTipoDocumentoT == "2") {
        $("#txtRazSocialClienteUURS_Cat").val(objTitular.razonSocial);
    } else {
        $("#txtNombresClienteUURS_Cat").val(objTitular.nombreCliente);
        $("#txtApePatClienteUURS_Cat").val(objTitular.apellidoPaterno);
        $("#txtApeMatClienteUURS_Cat").val(objTitular.apellidoMaterno);
    }
    $("#txtTelFijoRS_Cat").val(objTitular.telefonoCliente);
    $("#txtCelularClienteUURS_Cat").val(objTitular.celularCliente);
}

function llenarDatosTitularDirUURS_Cat(objDir) {
    $(".rstClienteDirUnidUsoRS_Cat").val("");
    $(".rstClienteDirUnidUsoRS_Cat").attr("disabled", true);
    llenarDatosDirUURS_Cat(objDir);
}

function llenarDatosDirUURS_Cat(objDir) {
    asignarValorAC("#txtIdProvinciaClienteUURS_Cat", "#txtDescProvinciaClienteUURS_Cat", objDir.idProvincia)
    $("#txtIdDistritoClienteUURS_Cat").val(objDir.idDistrito);
    $("#txtDescDistritoClienteUURS_Cat").val(objDir.descDistrito);
    $("#txtNumZonaClienteUURS_Cat").val(objDir.numZona);
    $("#txtTipoZonaClienteUURS_Cat").val(objDir.tipoZona);
    $("#txtDescZonaClienteUURS_Cat").val(objDir.descZona);
    $("#txtNumViaClienteUURS_Cat").val(objDir.numVia);
    $("#txtTipoViaClienteUURS_Cat").val(objDir.tipoVia);
    $("#txtDescViaClienteUURS_Cat").val(objDir.descVia);
    $("#txtMznClienteUURS_Cat").val(objDir.manzana);
    $("#txtLoteClienteUURS_Cat").val((objDir.lote == 0) ? "" : objDir.lote);
    $("#txtNroMunicipalClienteUURS_Cat").val((objDir.numero == 0) ? "" : objDir.numero);
    $("#txtNroDptoClienteUURS_Cat").val((objDir.departamento == 0) ? "" : objDir.departamento);
    $("#txtPisoClienteUURS_Cat").val((objDir.piso == 0) ? "" : objDir.piso);
    $("#txtRefDirRS_Cat").val(objDir.referencia);
    $("#txtDirClienteUURS_Cat").val(objDir.direccionCompleta);
}

function retornarDatosTitularDirUURS_Cat() {
    var objClienteDireccionUU = {};
    objClienteDireccionUU.idProvincia = $("#txtIdProvinciaClienteUURS_Cat").val();
    objClienteDireccionUU.descProvincia = $("#txtDescProvinciaClienteUURS_Cat").val();
    objClienteDireccionUU.idDistrito = $("#txtIdDistritoClienteUURS_Cat").val();
    objClienteDireccionUU.descDistrito = $("#txtDescDistritoClienteUURS_Cat").val();
    objClienteDireccionUU.numZona = $("#txtNumZonaClienteUURS_Cat").val();
    objClienteDireccionUU.tipoZona = $("#txtTipoZonaClienteUURS_Cat").val();
    objClienteDireccionUU.descZona = $("#txtDescZonaClienteUURS_Cat").val();
    objClienteDireccionUU.numVia = $("#txtNumViaClienteUURS_Cat").val();
    objClienteDireccionUU.tipoVia = $("#txtTipoViaClienteUURS_Cat").val();
    objClienteDireccionUU.descVia = $("#txtDescViaClienteUURS_Cat").val();
    objClienteDireccionUU.manzana = $("#txtMznClienteUURS_Cat").val();
    objClienteDireccionUU.lote = $("#txtLoteClienteUURS_Cat").val();
    objClienteDireccionUU.nroMunicipal = $("#txtNroMunicipalClienteUURS_Cat").val();
    objClienteDireccionUU.numero = objClienteDireccionUU.nroMunicipal;
    objClienteDireccionUU.referencia = $("#txtRefDirRS_Cat").val();
    objClienteDireccionUU.nroDepartamento = $("#txtNroDptoClienteUURS_Cat").val();
    objClienteDireccionUU.departamento = objClienteDireccionUU.nroDepartamento;
    objClienteDireccionUU.piso = $("#txtPisoClienteUURS_Cat").val();
    objClienteDireccionUU.direccion = setNoComillasT($("#txtDirClienteUURS_Cat").val());
    objClienteDireccionUU.direccionCompleta = objClienteDireccionUU.direccion;
    return objClienteDireccionUU;
}

function buscarClienteUnidUsoRS_Cat() {
    $("#mensajeRS_Cat").html("");
    var compClienteUURS_Cat = [{
            id: "#txtIdTipoDocClienteUURS_Cat",
            descripcion: "TIPO_DOCUMENTO"
        }, {
            id: "#txtDocClienteUURS_Cat",
            descripcion: "NUM_DOCUMENTO"
        }];
    var mensaje = evaluarCamposVacios(compClienteUURS_Cat);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeRS_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES CLIENTE: " + mensaje + "</span>");
        return;
    }
    var tam, tipoDoc, doc;
    tipoDoc = $.trim($("#txtIdTipoDocClienteUURS_Cat").val());
    doc = $.trim($("#txtDocClienteUURS_Cat").val());
    tam = tamanioTipoDocCliente(tipoDoc);
    if (doc.length < tam) {
        $("#mensajeRS_Cat").html("<span class='lbFracaso'> Debe escribir " + tam + " digitos</span>");
        return;
    }
    if (tipoDoc == '2') {
        if (!validaRUC(doc)) {
            $("#txtDocClienteUURS_Cat").focus();
            $("#mensajeRS_Cat").html("<span class='lbFracaso'>RUC INVALIDO</span>");
            return;
        }
    }
    funcion_buscar_cliente($("#txtDocClienteUURS_Cat").val(), tipoDoc,
            function () {
                setMensaje("#mensajeRS_Cat", "BUSCANDO...", 1);
                $("#txtIdTipoDocClienteUURS_Cat").attr("disabled", true);
                $("#txtDocClienteUURS_Cat").attr("disabled", true);
                $("#btnBuscarClienteUURS_Cat").hide();
                $("#btnNuevoClienteUURS_Cat").show();
                $("#btnBuscarClienteUURS_Cat").button("option", "disabled", true);
                $("#btnBuscarClienteUURS_Cat").blur();
            },
            function (datare) {
                ejecutarSuccessDefault(datare,
                        function (mensaje, datare) { //SI ENCONTRO
                            var datar = JSON.parse(datare);
                            $("#mensajeRS_Cat").html(mensaje);
                            $("#btnAceptarDirClienteUURS_Cat").hide();
                            $(".rstClienteUnidUsoRS_Cat").not(".rstClienteBusqUURS_Cat").each(function () {
                                $(this).val("");
                                $(this).attr("disabled");
                            });
                            llenarDatosTitularUURS_Cat(datar);
                            if (datar.to_ClienteDireccion != null) {
                                $("#hddOpcionClienteUURS_Cat").val("1");
                                $("#radIgualDirUUS_Cat").attr("checked", false).attr("disabled", true);
                                $("#divIgualDirUURS_Cat").hide();
                                $(".rstClienteDirUnidUsoRS_Cat").each(function () {
                                    $(this).val("");
                                    $(this).attr("disabled");
                                });
                                llenarDatosTitularDirUURS_Cat(datar.to_ClienteDireccion);
                            }
                        },
                        function (mensaje) {//NO ENCONTRO                                                        
                            $("#mensajeRS_Cat").html("<span class='lbinfo'>INGRESE DATOS PARA REGISTRAR CLIENTE</span>");
                            $("#btnAceptarDirClienteUURS_Cat").show();
                            $(".rstClienteUnidUsoRS_Cat").not(".rstClienteBusqUURS_Cat").each(function () {
                                $(this).val("");
                                $(this).removeAttr("disabled");
                            });
                            $("#radIgualDirUUS_Cat").removeAttr("disabled");
                            $("#radIgualDirUUS_Cat").attr("checked", false);
                            $("#radIgualDirUUS_Cat").change();
                            $("#hddOpcionClienteUURS_Cat").val("0");
                            $("#txtNombresClienteUURS_Cat").focus();
                            $(".rstClienteDirUnidUsoRS_Cat").removeAttr("disabled");
                            $(".rstClienteDirUnidUsoRS_Cat").val("");
                            $("#radIgualDirUUS_Cat").attr("disabled");
                        }, function (mensaje) {
                    $("#mensajeRS_Cat").html(mensaje);
                }, true);
            },
            function () {
                $("#mensajeRS_Cat").html("<span class='lbFracaso'>...Ocurrio algun error en la Transferencia !</span>");
            },
            function () {
                $("#btnBuscarClienteUURS_Cat").button("option", "disabled", false);
            });
}

function verificarDatosUnidUsoRS_Cat() {
    var compUnidUso = [{
            id: "#txtIdCategoriaUU_Cat",
            descripcion: "CATEGOR&Iacute;A"
        }, {
            id: "#txtIdConsumoUURS_Cat",
            descripcion: "CONSUMO"
        },
        {
            id: "#txtNumHabitantesUURS_Cat",
            descripcion: "N\xB0_HABITANTES"
        }];
    if (eval(obligatorioCiiuRS_Cat))
        compUnidUso.push({
            id: "#txtIdCiiuUURS_Cat",
            descripcion: "CIIU"
        });
    compUnidUso.push({
        id: "#txtIdTipoDocClienteUURS_Cat",
        descripcion: "TIPO_DOC"
    }, {
        id: "#txtDocClienteUURS_Cat",
        descripcion: "NUM_DOC"
    });
    if ($("#chkUnidUsoTemUURS_Cat").is(":checked"))
        compUnidUso.push(
                {
                    id: "#txtDurTemUniUsoUURS_Cat",
                    descripcion: "DURACION"
                }
        );
    switch ($("#txtIdTipoDocClienteUURS_Cat").val()) {
        case "3":
        case "4":
        case "1":
        {
            compUnidUso.push({
                id: "#txtNombresClienteUURS_Cat",
                descripcion: "NOMBRE"
            },
            {
                id: "#txtApePatClienteUURS_Cat",
                descripcion: "AP_PAT"
            },
            {
                id: "#txtApeMatClienteUURS_Cat",
                descripcion: "AP_MAT"
            });
            break;
        }
        case "2":
        {
            compUnidUso.push({
                id: "#txtRazSocialClienteUURS_Cat",
                descripcion: "RAZ.SOCIAL"
            });
            break;
        }
    }
    compUnidUso.push({
        id: "#txtIdProvinciaClienteUURS_Cat",
        descripcion: "PROVINCIA"
    }, {
        id: "#txtIdDistritoClienteUURS_Cat",
        descripcion: "DISTRITO"
    },
    {
        id: "#txtNumZonaClienteUURS_Cat",
        descripcion: "NUM_ZONA"
    }, {
        id: "#txtNumViaClienteUURS_Cat",
        descripcion: "NUM_VIA"
    },
    {
        id: "#txtDirClienteUURS_Cat",
        descripcion: "DIRECCION"
    });
    if (trim($("#txtIdConsumoUURS_Cat").val()) == VALOR_ASIGNADO) {
        compUnidUso.push({
            id: "#txtIdVolAsigUURS_Cat",
            descripcion: "VALOR_ASIGNADO"
        })
    }
    ;
    var mensaje = evaluarCamposVacios(compUnidUso);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeRS_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES UNID.USO: " + mensaje + "</span>");
        return false;
    }
    var valorProrrateo = parseInt($("#txtProrrateoUURS_Cat").val());
    if (Math.round(valorProrrateo) > parseInt(100) || isNaN(valorProrrateo)) {
        $("#mensajeRS_Cat").html("<span class='lbFracaso'>ERROR: EL PRORRATEO ASIGNADO EXCEDE EL PRORRATEO TOTAL</span>");
        return false;
    }
    else {
        return true;
    }
}

function cancelarEdicionUURS_Cat() {
    $('#tabs_regsum').tabs({
        disabled: []
    });
    $('#tabs_regsum').tabs('select', 3);
    $("#tabs_regsum").tabs({
        disabled: [4]
    });
    setMensaje("#mensajeRS_Cat", "", 0);
    adcoui("#btnGuardarSuministroRS_Cat", true);
    notificarProrrateoUURS_Cat();
}

function editarUnidUsoRS_Cat(id) {
    $('#tabs_regsum').tabs({
        disabled: []
    });
    adcoui("#btnGuardarSuministroRS_Cat", false);
    $("#hddIdUnidUsoRS_Cat").val(id);
    iniciarComportamientoUURS_Cat();
    llenarDatosDivUURS_Cat(id);
    $('#tabs_regsum').tabs('select', 4);
    $("#tabs_regsum").tabs({
        disabled: [3]
    });
    setMensaje("#mensajeRS_Cat", "SE HA EDITADO UNIDAD DE USO", 1);
    $("#txtIdConsumoUURS_Cat").focus();
}

function llenarDatosDivUURS_Cat(id) {
    var data = $("#listUURS_Cat").getRowData(id);
    $("#listUURS_Cat").setSelection(id, true);
    $("#txtIdCategoriaUU_Cat").attr("disabled", true);
    asignarValorAC("#txtIdCategoriaUU_Cat", "#txtDescCategoriaUURS_Cat", data.idCategoria, function (idCategoria) {
        verificarCategoriaRS_Cat(idCategoria);
    });
    if (data.flagTemporal == "true") {
        $("#chkUnidUsoTemUURS_Cat").attr("checked", true);
        $("#txtDurTemUniUsoUURS_Cat").attr("disabled", false);
        $("#txtDurTemUniUsoUURS_Cat").val(data.duracion);
        saltoSiguiente("#chkUnidUsoTemUURS_Cat", "#txtDurTemUniUsoUURS_Cat");
    }
    else {
        $("#chkUnidUsoTemUURS_Cat").attr("checked", false);
        $("#txtDurTemUniUsoUURS_Cat").attr("disabled", true);
        $("#txtDurTemUniUsoUURS_Cat").val("");
        saltoSiguiente("#chkUnidUsoTemUURS_Cat", "#txtIdCiiuUURS_Cat");
    }

    if (data.idCIIU != "" && data.idCIIU !== undefined) {
        $("#txtIdCiiuUURS_Cat").attr("disabled", true);
        saltoSiguiente("#txtProrrateoUURS_Cat", "#radIgualTitularSuministroUURS_Cat");
        asignarValorAC("#txtIdCiiuUURS_Cat", "#txtDescCiiuRS_Cat", data.idCIIU);
    }
    if (data.idTipoConsumo != "" && data.idTipoConsumo !== undefined) {
        $("#txtDescConsumoUURS_Cat").val(data.descTipoConsumo);
        $("#txtIdConsumoUURS_Cat").val(data.idTipoConsumo);
        if (data.idTipoConsumo == VALOR_ASIGNADO) {
            $("#txtDescVolAsigUURS_Cat").val(data.descValorAsignado);
            $("#txtIdVolAsigUURS_Cat").val(data.idValorAsignado);
        }
    }
    $("#txtNumHabitantesUURS_Cat").val(data.numHabitantes);
    $("#txtProrrateoUURS_Cat").val(data.prorrateo);
    $(".rstClienteUnidUsoRS_Cat").val("");
    var nc = $.trim(data.nombreCliente);
    if (nc.length === 0) {
        return;
    }

    var objCliDirUU = data.objClienteDirUnidUso;
    var objCliUU = data.objClienteUnidUso;
    if (objCliDirUU != "" && objCliDirUU !== undefined && objCliUU != "" && objCliUU !== undefined) {
        var objClienteDirUnidUso = JSON.parse(objCliDirUU);
        var objClienteUnidUso = JSON.parse(objCliUU);
        var opClienteDirUU = objClienteDirUnidUso.opClienteDirUU;
        var opClienteUU = objClienteUnidUso.opClienteUU;
        var tipoDoc = objClienteUnidUso.tbClientePK.idTipoDocumentoT;
        var numDoc = objClienteUnidUso.tbClientePK.idCliente;
        switch (opClienteUU) {
            case "0":
                llenarDatosTitularUURS_Cat(objClienteUnidUso);
                $("#btnBuscarClienteUURS_Cat").hide();
                $("#btnNuevoClienteUURS_Cat").show();
                $(".rstClienteBusqUURS_Cat").attr("disabled", true);
                $(".rstClienteUnidUsoRS_Cat").not(".rstClienteBusqUURS_Cat").removeAttr("disabled");
                $("#radIgualDirUUS_Cat").removeAttr("disabled");
                switch (opClienteDirUU) {
                    case "0":
                        $("#hddOpcionClienteUURS_Cat").val("0");
                        $(".rstClienteDirUnidUsoRS_Cat").removeAttr("disabled");
                        $(".rstClienteDirUnidUsoRS_Cat").val("");
                        $("#radIgualDirUUS_Cat").removeAttr("disabled");
                        $("#btnAceptarDirClienteUURS_Cat").show();
                        llenarDatosDirUURS_Cat(objClienteDirUnidUso);
                        break;
                    case "1":
                        mostrarDivControlesDirUUS_Cat();
                        $("#radIgualDirUUS_Cat").attr("checked", true);
                        $("#radIgualDirSuministroUUS_Cat").attr("checked", true);
                        llenarDataIgualDirSuministroUUS_Cat();
                        break;
                    case "2":
                        mostrarDivControlesDirUUS_Cat();
                        $("#radIgualDirUUS_Cat").attr("checked", true);
                        $("#radIgualDirTitularUURS_Cat").attr("checked", true);
                        var datar = retornarDatosTitularDireccionRS_Cat();
                        llenarDatosTitularDirUURS_Cat(datar);
                        break;
                }
                break;
            case "1":
                asignarValorAC("#txtIdTipoDocClienteUURS_Cat", "#txtDescTipoDocClienteUURS_Cat", tipoDoc, function () {
                    $("#txtDocClienteUURS_Cat").val(numDoc);
                    $("#btnBuscarClienteUURS_Cat").click();
                });
                break;
            case "2":
                asignarDatosCompTitSumUURS_Cat();
                break;
        }
    }
}


function verificarCategoriaRS_Cat(categoria) {
    if (categoria == "5" || categoria == "4" || categoria == "6") {
        obligatorioCiiuRS_Cat = true;
    }
    else {
        obligatorioCiiuRS_Cat = false;
    }
}

function notificarProrrateoUURS_Cat() {
    var prorrateo = calcularTotalProrrateoUnidUsoRUF_Cat();
    $("#txtTotalProrrateoUURS_Cat").text(prorrateo);
    if (prorrateo < 100) {
        setMensaje("#mensajeUURS_Cat", "EL TOTAL DE PRORRATEO ES INFERIOR A 100, PUEDE USAR LA ASIGNACI&Oacute;N AUTOM&Aacute;TICA", 3);
    } else if (prorrateo > 100) {
        setMensaje("#mensajeUURS_Cat", "EL TOTAL DE PRORRATEO ES SUPERIOR A 100, PUEDE USAR LA ASIGNACI&Oacute;N AUTOM&Aacute;TICA", 3);
    } else {
        setMensaje("#mensajeUURS_Cat", "TOTAL DE PRORRATEO ES CORRECTA", 1);
    }
}
function notificaTipoConsumoUURS_Cat() {
    if (!verificaTipoConsumoUURS_Cat()) {
        setMensaje("#mensajeUURS_Cat", "LAS UNIDADES DE USO TIENEN DIFERENTE TIPO DE CONSUMO", 3);
    }

}
function verificaTipoConsumoUURS_Cat() {
    var arrayUnidUso = getListTablaRS_Cat("#listUURS_Cat");
    var tipoConsumo = arrayUnidUso[0].idTipoConsumo;
    for (var i in arrayUnidUso) {
        if (arrayUnidUso[i].idTipoConsumo != undefined) {
            if (tipoConsumo != arrayUnidUso[i].idTipoConsumo) {
                return false;
                break;
            }
        }

    }
    return true;
}

function calcularTotalProrrateoUnidUsoRUF_Cat() {
    var totalProrrateo = 0;
    var arrayUnidUso = getListTablaRS_Cat("#listUURS_Cat");
    for (var j in arrayUnidUso) {
        if (arrayUnidUso[j].prorrateo != "")
            totalProrrateo += parseFloat(arrayUnidUso[j].prorrateo);
    }
    return Math.round(totalProrrateo);
}
function asignarProrrateoAutoRS_Cat() {
    var arrayUnidUso = getListTablaRS_Cat("#listUURS_Cat");
    for (var i in arrayUnidUso) {
        arrayUnidUso[i].prorrateo = redondea((100 / arrayUnidUso.length), 2);
        $("#listUURS_Cat").setRowData(arrayUnidUso[i].id, arrayUnidUso[i]);
        $("#listUURS_Cat").trigger('reloadGrid');
    }
}

function getListTablaRS_Cat(listTabla) {
    return jQuery(listTabla).getGridParam('data');
}

function retornarDatosUnidadUso() {
    var arrayUnidUso = [];
    var data = getListTablaRS_Cat("#listUURS_Cat");
    for (var i in data) {
        arrayUnidUso[i] = {};
        arrayUnidUso[i].objClienteUnidUso = data[i].objClienteUnidUso;
        arrayUnidUso[i].objClienteDirUnidUso = data[i].objClienteDirUnidUso;
        arrayUnidUso[i].idCategoria = data[i].idCategoria;
        arrayUnidUso[i].idTipoConsumo = data[i].idTipoConsumo;
        arrayUnidUso[i].idCIIU = data[i].idCIIU;
        arrayUnidUso[i].numHabitantes = data[i].numHabitantes;
        arrayUnidUso[i].prorrateo = data[i].prorrateo;
        arrayUnidUso[i].volAsig = data[i].idValorAsignado;
        arrayUnidUso[i].flagTemporal = data[i].flagTemporal;
        arrayUnidUso[i].duracion = data[i].flagTemporal ? data[i].duracion : -1;

    }
    return arrayUnidUso;


}

function activaUnidadUsoTemporalUURS() {
    if ($("#chkUnidUsoTemUURS_Cat").is(":checked")) {
        $("#txtDurTemUniUsoUURS_Cat").attr('disabled', false);
        saltoSiguiente("#chkUnidUsoTemUURS_Cat", "#txtDurTemUniUsoUURS_Cat");
        saltoSiguiente("#txtDurTemUniUsoUURS_Cat", "#txtIdCiiuUURS_Cat");
        $("#txtDurTemUniUsoUURS_Cat").focus();
    } else {
        $("#txtDurTemUniUsoUURS_Cat").attr('disabled', true);
        saltoSiguiente("#chkUnidUsoTemUURS_Cat", "#txtIdCiiuUURS_Cat");
        $("#txtIdCiiuUURS_Cat").focus();
    }
}

function verificarTipoConsumoUURS(idTipoConsumo) {
    if (idTipoConsumo == VALOR_ASIGNADO) {
        var idProvincia = $("#txtProvinciaPredioRS_Cat").val();
        var idDistrito = $("#txtDistritoPredioRS_Cat").val();
        var idCategoria = $("#txtIdCategoriaUU_Cat").val();
        var data = {
            idProvincia: idProvincia,
            idDistrito: idDistrito,
            idCategoria: idCategoria
        }
        saltoSiguiente("#txtIdConsumoUURS_Cat", "#txtIdVolAsigUURS_Cat");
        cargaVolumenesAsignados(data);
        $("#txtIdVolAsigUURS_Cat").attr("readonly", false);
    }
    else {
        asignarValorAC("#txtIdVolAsigUURS_Cat", "#txtDescVolAsigUURS_Cat", "");
        $("#txtIdVolAsigUURS_Cat").attr("readonly", true);
        saltoSiguiente("#txtIdConsumoUURS_Cat", "#txtNumHabitantesUURS_Cat", "num");
    }
}

function decodicarHTMLDatosSuministro() {
    $("#txtApPaternoTitularRS_Cat").attr('value', decodificaHtml($("#txtApPaternoTitularRS_Cat").val())); // attr para input
    $("#txtApMaternoTitularRS_Cat").attr('value', decodificaHtml($("#txtApMaternoTitularRS_Cat").val())); // attr para input
    $("#txtNombreTitularRS_Cat").attr('value', decodificaHtml($("#txtNombreTitularRS_Cat").val())); // attr para input
    $("#txtRazSocialTitularS_Cat").attr('value', decodificaHtml($("#txtRazSocialTitularS_Cat").val())); // attr para input
    $("#txtNombreTitularPredioRS_Cat").attr('value', decodificaHtml($("#txtNombreTitularPredioRS_Cat").val())); // attr para input
    $("#txtDescZonaTitularRS_Cat").attr('value', decodificaHtml($("#txtDescZonaTitularRS_Cat").val())); // attr para input
    $("#txtDescViaTitularRS_Cat").attr('value', decodificaHtml($("#txtDescViaTitularRS_Cat").val())); // attr para input
    $("#txtDirTitularRS_Cat").attr('value', decodificaHtml($("#txtDirTitularRS_Cat").val())); // attr para input
    $("#txtDirRepartoRS_Cat").attr('value', decodificaHtml($("#txtDirRepartoRS_Cat").val())); // attr para input
    $("#txtDirSuministroRS_Cat").attr('value', decodificaHtml($("#txtDirSuministroRS_Cat").val())); // attr para input
    $("#txtReferenciaTitularRS_Cat").html(decodificaHtml($("#txtReferenciaTitularRS_Cat").val()));//html solo tipo textarea  
}
