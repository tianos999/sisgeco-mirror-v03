var fechaActualGOR_Mac;
var flagOficioContrato;
var flagTieneServicioRoturaPavimento;
//var igvPresupuestoUsarGOR_Mac;
var listaTipoServiciosGOR_Mac;

function inicializar_mac_generarOficioRpta(listaServicios, listaTipoServicio, fechaActual) {
//    igvPresupuesto,
    fechaActualGOR_Mac = fechaActual;
    $("#rowEstablecimientGOR_Mac").hide();
    limitarCajaTexto("#txtObservacionesGOR_Mac", 200);
    $("#btnGuardarOficioGOR_Mac").button();
    $("#btnImprimirOficioGOR_Mac").button();
//    $("#btnCancelarGOR_Mac").button();
    $("#btnBuscarFactibilidadGOR_Mac").button();
    $("#btnAddServicioGOR_Mac").button();
    $("#btnAddServicioCDGOR_Mac").button();
    $("#btnNuevoOficioGOR_Mac").button();
    $("#btnAtenderSolicitudGOR_Cat").button();

    estilizaBoton("#btnBuscarFactibilidadGOR_Mac", BTN.BUSCAR);
    estilizaBoton("#btnAddServicioGOR_Mac", BTN.AGREGAR);
    estilizaBoton("#btnAddServicioCDGOR_Mac", BTN.AGREGAR);
    estilizaBoton("#btnAtenderSolicitudGOR_Cat", BTN.ATENDER_ENVIAR);
    estilizaBoton("#btnNuevoOficioGOR_Mac", BTN.NUEVO);
    estilizaBoton("#btnGuardarOficioGOR_Mac", BTN.GUARDAR);
    estilizaBoton("#btnImprimirOficioGOR_Mac", BTN.IMPRIMIR);

    saltoSiguiente("#txtNumFactibilidadBuscarGOR_Mac", "#btnBuscarFactibilidadGOR_Mac", 'num');
    //saltoSiguiente("#btnBuscarFactibilidadGOR_Mac", "#txtIdServicioGOR_Mac");
    saltoSiguiente("#txtIdServicioGOR_Mac", "#txtCantidadGOR_Mac");
    saltoSiguiente("#txtIdServicioCDGOR_Mac", "#txtCantidadCDGOR_Mac");
    saltoSiguiente("#txtCantidadGOR_Mac", "#btnAddServicioGOR_Mac");
    saltoSiguiente("#txtCantidadCDGOR_Mac", "#btnAddServicioCDGOR_Mac");
    //saltoSiguiente("#btnAddServicioGOR_Mac","#txtObservacionesGOR_Mac");
    saltoSiguiente("#txtObservacionesGOR_Mac", "#btnGuardarOficioGOR_Mac");
    saltoSiguiente("#btnGuardarOficioGOR_Mac", "#btnNuevoOficioGOR_Mac");
    saltoSiguiente("#txtPrecioUnitGOR_Mac", "#btnAddServicioGOR_Mac", "num", 2);

    $("#btnAtenderSolicitudGOR_Cat").click(function () {
        atenderSolicitudGOR_Cat();
    });

    $("#btnImprimirOficioGOR_Mac").click(function () {
        return generarRepOficioRptaGOR_Mac();
    });

    $("#btnBuscarFactibilidadGOR_Mac").click(function () {
        isNotVacio($("#txtNumFactibilidadBuscarGOR_Mac").val()) ? buscarFactibilidadGOR_Mac() : $("#txtNumFactibilidadBuscarGOR_Mac").focus();
    });

    $("#btnAddServicioGOR_Mac").click(function () {
        agregarServicioGOR_Mac(TIPOSERVICIO.AGUA, listaServicios, listaTipoServicio);
    });

    $("#btnAddServicioCDGOR_Mac").click(function () {
        agregarServicioGOR_Mac(TIPOSERVICIO.DESAGUE, listaServicios, listaTipoServicio);
    });

    $("#btnGuardarOficioGOR_Mac").click(function () {
        guardarOficioRespuestaGOR_Cat();
    });

    $("#btnNuevoOficioGOR_Mac").click(function () {
        $("#dialog-ConfirmaNuevoOficioGOR_Mac").dialog("open");
    });

    $("#txtIdServicioGOR_Mac").focusout(function () {
        if ($("#txtIdServicioGOR_Mac").val().trim() == '') {
            $("#txtUnidadGOR_Mac").val('');
            $("#txtPrecioUnitGOR_Mac").val('');
        }
    });

    $("#txtIdServicioCDGOR_Mac").focusout(function () {
        if ($("#txtIdServicioCDGOR_Mac").val().trim() == '') {
            $("#txtUnidadCDGOR_Mac").val('');
            $("#txtPrecioUnitCDGOR_Mac").val('');
        }
    });
//    igvPresupuestoUsarGOR_Mac = igvPresupuesto;
    listaTipoServiciosGOR_Mac = listaTipoServicio;
    mostrarVolCientoUno(false);

}
function after_ready_mac_generarOficioRpta() {
    $("#tabs_Gen_OficioResp_Mac").crearTabs();
//    $("#btnCancelarGOR_Mac").hide();
//    $("#tabla_MatAguaGOR_Mac").hide();
//    $("#tabla_MatDesagueGOR_Mac").hide();
    iniciarComponentesGOR_Mac();

    /*carga_tabla_MaterialesGOR_Mac("","#tabla_MatAguaGOR_Mac","listMatAguaGOR_Cat", "MATERIALES PARA AGUA");
     carga_tabla_MaterialesGOR_Mac("","#tabla_MatDesagueGOR_Mac","listMatDesagueGOR_Mat", "MATERIALES PARA ALCANTARILLADO");
     */
    cargaTablaServiciosGOR_Mac("#tablaServiciosGOR_Mac", "listServiciosGOR_Mac", "AGUA");
    cargaTablaServiciosGOR_Mac("#tablaServiciosCDGOR_Mac", "listServiciosCDGOR_Mac", "DESAG\xDCE");
    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaNuevoOficioGOR_Mac", null,
            function () {
                cargaDinamicoComercial($("#hddIdFlujoGOR_Mac").val(), "nuevoOficioRespuesta", "#divGenerarOficioRespuesta_Mac");
            },
            null, "&#191; DESEA RECARGAR PARA INGRESAR NUEVO OFICIO DE RESPUESTA ?");

    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarOficioGOR_Mac", null,
            function () {
                guardarOficioGOR_Mac();
//            $("#dialog-ConfirmaGuardarOficioGOR_Mac")
            },
            null, "&#191; DESEA GUARDAR EL OFICIO DE RESPUESTA ?");
    limpiarComponentesGOR_Mac();
    $("#txtNumFactibilidadBuscarGOR_Mac").focus();
}
function atenderSolicitudGOR_Cat() {
    var numsol = $("#txtNumSolicitudGOR_Mac").val();
    globalSolicitudAtender = numsol;
    if (!crearTabNuevo('accionDerivarSolicitudes', 'DERIVAR SOLICITUDES', '1')) {
        var arr = $("a:contains('DERIVAR SOLICITUDES')");
        if (arr !== undefined && arr != null && arr.length != 0) {
            $("#txtNumBuscarSolicitud_AS").val(numsol);
            setTimeout(function () {
                $("#btnBuscarSolicitud_AS").click();
            }, T_SMALL);
            $(arr[0]).click();
        }
    }
}

function limpiarComponentesGOR_Mac() {
    $(".rstGOR_Mac").each(function () {
        $(this).val("");
    });
    $("#mensajeGOR_Mac").html("<span class='lbinfo'>INGRESE N&#186; DE FACTBILIDAD</span>");
//    $("#divPresupuestoNoFactGOR_Cat").hide();
//    $("#divPresupuestoSiFactGOR_Cat").hide();
//    $("#tabla_MatAguaGOR_Mac").hide();
//    $("#tabla_MatDesagueGOR_Mac").hide();
    $("#rowEstablecimientGOR_Mac").hide();
    $("#listServiciosGOR_Mac").clearGridData();
    $("#listServiciosCDGOR_Mac").clearGridData();
//    $("#listMatAguaGOR_Cat").clearGridData();    
//    $("#listMatDesagueGOR_Mat").clearGridData();    
    $("#listServiciosGOR_Mac").trigger('reloadGrid');
    $("#listServiciosCDGOR_Mac").trigger('reloadGrid');
    $("#hddSiGeneraPresupuestoAguaGOR_Mac").val('');
    $("#hddSiGeneraPresupuestoDesagueGOR_Mac").val('');
}
function buscarFactibilidadGOR_Mac() {
    limpiarComponentesGOR_Mac();
    iniciarComponentesGOR_Mac();
    var exito = false;
//    $("#divPresupuestoNoFactGOR_Cat").hide();
//    $("#divPresupuestoSiFactGOR_Cat").hide();
    var numFact = $("#txtNumFactibilidadBuscarGOR_Mac").val();
    var dataPost = {
        numFactibilidad: numFact
    };
    ajaxGeneral('buscarFactibilidad.htm', dataPost,
            function () {
                setMensaje("#mensajeGOR_Mac", "BUSCANDO...", 1);
                $("#btnBuscarFactibilidadGOR_Mac").button("option", "disabled", true);
//            $("#tabla_MatAguaGOR_Mac").hide();
//            $("#tabla_MatDesagueGOR_Mac").hide();
                $("#rowEstablecimientGOR_Mac").hide();
                $("#mensajePresupuestoGOR_Cat").html("");
                $("#mensajePresupuestoCDGOR_Cat").html("");
                esConexionMasiva = false;
            },
            function (datar) {
                ejecutarSuccessDefault(datar,
                        function (mensaje, datare) {
                            $("#mensajeGOR_Mac").html(mensaje);
                            $("#btnGuardarOficioGOR_Mac").button("option", "disabled", false);
                            $("#btnNuevoOficioGOR_Mac").button("option", "disabled", false);
                            adco("#txtObservacionesGOR_Mac", true);
                            var datar_obj = JSON.parse(datare);
                            var datar = datar_obj.cuerpo;
                            var lista_servicio = datar_obj.servicios;
                            
                            cargaDataAutoCompServiciosAguaGOR_Mac(lista_servicio.listaServicioAgua, numFact);
                            cargaDataAutoCompServiciosDesaGOR_Mac(lista_servicio.listaServicioDesague, numFact);
                            var obs = (datar.observacion == null || datar.observacion.length == 0 || datar.observacion.toUpperCase() == "NULL") ? "" : datar.observacion;
                            var rn = (datar.razonNegativa == null || datar.razonNegativa.length == 0 || datar.razonNegativa.toUpperCase() == "NULL") ? "" : "\n" + datar.razonNegativa;
                            $("#txtObservacionesGOR_Mac").val(obs + rn);
                           //nuevo
                            mdch("#chkServidumbre_GOR_Mac",datar.flagServidumbre);
//                            mdch("#chkAmpliacionInfraestructura_GOR_Mac",datar.flagAmpliacionInfraestructura);
                            mdch("#chkSupervisionObras_GOR_Mac",datar.flagSupervisionObra);
//                            mdch("#chkRevisionProyecto_GOR_Mac",datar.flagRevisionProyecto);
                            //
//                    var listaMateriales = datar.tbFactibilidadMat;
//                    var idTipoServFact= datar.idServFactibles;
                            var generaPresupuesto = $.trim(datar.generaPresupuesto);
                            setMensaje("#mensajePresupuestoGOR_Cat", datar.motivoNoGeneraPresupuestoAgua, MSG.FRACASO, true);
                            setMensaje("#mensajePresupuestoCDGOR_Cat", datar.motivoNoGeneraPresupuestoDesague, MSG.FRACASO, true);
                            esConexionMasiva = datar.tbSolicitud.numPredio > 0;
                            /*if(generaPresupuesto == '0'){ 
                             //                        $("#mensajePresupuestoGOR_Cat").html(datar.motivoNoGeneraPresupuestoAgua);
                             //                        $("#mensajePresupuestoCDGOR_Cat").html(datar.motivoNoGeneraPresupuestoDesague);
                             //                        $("#divPresupuestoNoFactGOR_Cat").show();
                             //                        $("#tabs_Gen_OficioResp_Mac").tabs({
                             //                            disabled : [1]
                             //                        });
                             }
                             else */if (generaPresupuesto == '1') {
                                //habilitar las pesta�as respectivas para los presupuestos
                                if (datar.motivoNoGeneraPresupuestoAgua.length === 0) {
                                    habilitarComponentesTabAgua(true);
                                    $("#hddSiGeneraPresupuestoAguaGOR_Mac").val("1");//1 Si genera presupuesto
                                    if (esConexionMasiva) {
                                        mostrarMensajeConexionMasivaGOR_Mac("#mensajePresupuestoGOR_Cat");
                                    }
                                }
                                if (datar.motivoNoGeneraPresupuestoDesague.length === 0) {
                                    habilitarComponentesTabDesague(true);
                                    $("#hddSiGeneraPresupuestoDesagueGOR_Mac").val("1");//1 Si genera presupuesto
                                    if (esConexionMasiva) {
                                        mostrarMensajeConexionMasivaGOR_Mac("#mensajePresupuestoCDGOR_Cat");
                                    }
                                }
//                        $("#tabs_Gen_OficioResp_Mac").tabs({
//                            disabled : []
//                        });
//                        $("#divPresupuestoSiFactGOR_Cat").show();
                                /*if(idTipoServFact=="1" || idTipoServFact=="2"){
                                 var arrMaterialesAgua = [];
                                 for (var i in  listaMateriales)
                                 {
                                 if($.trim(listaMateriales[i].tipoConexion) == "AGUA")
                                 
                                 {
                                 arrMaterialesAgua =arrMaterialesAgua.concat(listaMateriales[i])
                                 }
                                 }
                                 $("#tabla_MatAguaGOR_Mac").show();
                                 $("#listMatAguaGOR_Cat").clearGridData();   
                                 $("#listMatAguaGOR_Cat").jqGrid('setGridParam',{
                                 data:arrMaterialesAgua
                                 });
                                 $("#listMatAguaGOR_Cat").trigger('reloadGrid');
                                 }
                                 if(idTipoServFact=="1" || idTipoServFact=="3"){
                                 var arrMaterialesDesague =[];
                                 for (var i in  listaMateriales)
                                 {
                                 if($.trim(listaMateriales[i].tipoConexion) == "DESAGUE")
                                 
                                 {
                                 arrMaterialesDesague= arrMaterialesDesague.concat(listaMateriales[i])
                                 }
                                 }
                                 $("#tabla_MatDesagueGOR_Mac").show();
                                 $("#listMatDesagueGOR_Mat").clearGridData();
                                 $("#listMatDesagueGOR_Mat").jqGrid('setGridParam',{
                                 data:arrMaterialesDesague
                                 });
                                 $("#listMatDesagueGOR_Mat").trigger('reloadGrid');
                                 }*/
                            }

                            $("#hddGeneraPresupuestoGOR_Mac").val(generaPresupuesto);
//                    $("#mensajePresupuestoGOR_Cat").html("No se puede generar presupuesto porque <strong>"+datar.motivoNoGeneraPresupuesto+"</strong>");
                            $("#txtNumFactibilidadGOR_Mac").val(numFact);
                            $("#txtNumSolicitudGOR_Mac").val(datar.tbSolicitud.num_solicit);
                            $("#txtTipoServicioGOR_Mac").val(datar.tbSolicitud.servicios);
                            $("#txtTipoServFactGOR_Mac").val(datar.descServFactibles);
                            $("#txtNombreClienteGOR_Mac").val(datar.tbSolicitud.codigo + " - " + decodificaHtml(datar.tbSolicitud.nombre));
                            $("#txtDireccionPredioGOR_Mac").val(datar.tbSolicitud.direccion);
                            if (datar.tbSolicitud.descripcionEstablecimiento != null && $.trim(datar.tbSolicitud.descripcionEstablecimiento).length > 0) {
                                $("#txtEstablecimientoGOR_Mac").val(datar.tbSolicitud.descripcionEstablecimiento);
                                $("#rowEstablecimientGOR_Mac").show();
                            }
                            $("#txtIdServicioGOR_Mac").focus();
                            if (!($("#txtTipoServicioGOR_Mac").val().indexOf("CERTIFICADO") == -1)) {
                                $("#btnImprimirOficioGOR_Mac").html("<span class='ui-button-icon-primary ui-icon ui-icon-gear'></span><span class='ui-button-text'>IMPRIMIR CERTIFICADO</span>");
                                $("#btnImprimirOficioGOR_Mac").val("IMPRIMIR CERTIFICADO");
                            }
                            var listaPresupuestoAgua = datar.listaToPresupuestoFactibilidadAgua;
                            var listaPresupuestoDesague = datar.listaToPresupuestoFactibilidadDesague;

                            for (var i in listaPresupuestoAgua) {
                                conviertePresupuestoTablaGOR_Mac(TIPOSERVICIO.AGUA, listaTipoServiciosGOR_Mac, listaPresupuestoAgua[i]);
                            }

                            for (var i in listaPresupuestoDesague) {
                                conviertePresupuestoTablaGOR_Mac(TIPOSERVICIO.DESAGUE, listaTipoServiciosGOR_Mac, listaPresupuestoDesague[i]);
                            }

                            exito = true;
                        },
                        function (mensaje) {
                            $("#mensajeGOR_Mac").html(mensaje);
                        },
                        function (mensaje) {
                            $("#mensajeGOR_Mac").html(mensaje);
                        });
            },
            function (jqXHR, textStatus, mensaje) {
                $("#mensajeGOR_Mac").html(mensaje);
                $("#btnGuardarOficioGOR_Mac").button("option", "disabled", true);
            },
            function () {
                $("#btnBuscarFactibilidadGOR_Mac").button("option", "disabled", false);
                if (exito !== true) {
                    $("#txtNumFactibilidadBuscarGOR_Mac").focus();
                }
            });
}
function getDatosTabla(listTabla) {
    var arrayIdServicios = new Array();
    var listaServicios = $("#" + listTabla).getGridParam('data');
    var i = 0;
    for (var i in listaServicios)
    {
        arrayIdServicios[i] = new Object();
        arrayIdServicios[i].montoSinIgv = listaServicios[i].precio;
        arrayIdServicios[i].idServicio = listaServicios[i].id;
        arrayIdServicios[i].cantidad = listaServicios[i].cantidad;
        arrayIdServicios[i].tConexion = listaServicios[i].tConexion;
        if (arrayIdServicios[i].idServicio == '101') {
            arrayIdServicios[i].volumen = $("#hddVolumenGOR_Mac").val();
        }
    }
    return arrayIdServicios;
}
function guardarOficioRespuestaGOR_Cat() {
    var listaServiciosAgua = $("#listServiciosGOR_Mac").getGridParam('data');
    var listaServiciosDesague = $("#listServiciosCDGOR_Mac").getGridParam('data');
    $("#mensajeGOR_Mac").html("");
    if ($("#hddGeneraPresupuestoGOR_Mac").val() == 0) {
        $("#dialog-ConfirmaGuardarOficioGOR_Mac").dialog("open");
    } else
    {
        if ($("#hddSiGeneraPresupuestoAguaGOR_Mac").val() == '1') {
            if (listaServiciosAgua.length == 0 && !esConexionMasiva) {
                setMensaje("#mensajeGOR_Mac", "NO SE AGREG&Oacute; LISTA DE SERVICIOS PARA PRESUPUESTO DE CONEXI\xD3N DE AGUA", 3);
                $("#tabs_Gen_OficioResp_Mac").tabs({selected: 0});
                $("#txtIdServicioGOR_Mac").focus();
                return;
            }
        }
        if ($("#hddSiGeneraPresupuestoDesagueGOR_Mac").val() == '1') {
            if (listaServiciosDesague.length == 0 && !esConexionMasiva) {
                setMensaje("#mensajeGOR_Mac", "NO SE AGREG&Oacute; LISTA DE SERVICIOS PARA PRESUPUESTO DE CONEXI\xD3N DE DESAG\xDCE</span>", 3);
                $("#tabs_Gen_OficioResp_Mac").tabs({selected: 1});
                $("#txtIdServicioCDGOR_Mac").focus();
                return;
            }
        }
        $("#dialog-ConfirmaGuardarOficioGOR_Mac").dialog("open");
    }
}

function guardarOficioGOR_Mac() {
    var dataPost = {
        numFactibilidad: $("#txtNumFactibilidadGOR_Mac").val(),
        listaDetalleServicios: JSON.stringify(getDatosTabla("listServiciosGOR_Mac").concat(getDatosTabla("listServiciosCDGOR_Mac"))),
        observaciones: $("#txtObservacionesGOR_Mac").val(),flagServidumbre:valch("#chkServidumbre_GOR_Mac"),
//        flagAmpliacionInfraestructura:valch("#chkAmpliacionInfraestructura_GOR_Mac"),
//        flagRevisionProyecto:valch("#chkRevisionProyecto_GOR_Mac"),
        flagSupervisionObra:valch("#chkSupervisionObras_GOR_Mac"),
        tieneServicioRoturaPavimento: tieneServicioRoturaPavimento("#listServiciosGOR_Mac") || tieneServicioRoturaPavimento("#listServiciosCDGOR_Mac")
    };
    ajaxGeneral("guadarOficioRespuestaFactibilidad.htm", dataPost, function () {
        $("#btnGuardarOficioGOR_Mac").button("option", "disabled", true);
        $("#btnNuevoOficioGOR_Mac").button("option", "disabled", true);
        setMensaje("#mensajeGOR_Mac", "GUARDANDO...", 1);
    },
            function (datar) {
                ejecutarSuccessDefault(datar, function (mensaje, datar) {
                    var d = JSON.parse(datar);
                    flagOficioContrato = d[0].flagOficioContrato;
                    flagTieneServicioRoturaPavimento = d[0].flagTieneServicioRoturaPavimento;
                    $("#hddNum_oficio_GOR_Mac").val(d[0].num_oficio);
                    $("#mensajeGOR_Mac").html(mensaje);
                    $("#btnAtenderSolicitudGOR_Cat").button("option", "disabled", false);
                    $("#btnImprimirOficioGOR_Mac").button("option", "disabled", false);
                    $("#txtNumFactibilidadBuscarGOR_Mac").attr("disabled", true);
                    $("#btnBuscarFactibilidadGOR_Mac").button("option", "disabled", true);
                    $("#btnAddServicioGOR_Mac").button("option", "disabled", true);
                },
                        function (mensaje) {
                            $("#mensajeGOR_Mac").html(mensaje);
                            $("#btnAtenderSolicitudGOR_Cat").button("option", "disabled", true);
                            $("#btnNuevoOficioGOR_Mac").button("option", "disabled", false);
                            $("#btnImprimirOficioGOR_Mac").button("option", "disabled", true);
                        },
                        function (mensaje) {
                            $("#mensajeGOR_Mac").html(mensaje);
                            $("#btnNuevoOficioGOR_Mac").button("option", "disabled", false);
                        }
                );
            }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeGOR_Mac").html(mensaje);
    },
            function () {
                $("#btnNuevoOficioGOR_Mac").button("option", "disabled", false);
                $("#btnAtenderSolicitudGOR_Cat").focus();
            }
    );
}
function carga_tabla_MaterialesGOR_Mac(datar, divTabla, listTabla, titulo) {
    var plistTabla = 'p' + listTabla;
    $(divTabla).html("<table id=" + listTabla + "></table><div id=" + plistTabla + "></div>");
    jQuery("#" + listTabla).jqGrid({
        //data: datar,
        datatype: "local",
        height: 'auto',
        rowNum: 12,
        width: 330,
        rowList: [12],
        colNames: ['ID', 'CANTIDAD', 'DESCRIPCI&Oacute;', 'DI&Aacute;METRO'],
        colModel: [
            {
                name: 'id',
                index: 'id',
                width: 10,
                sorttype: "int",
                hidden: true
            },
            {
                name: 'cantidad',
                index: 'cantidad',
                align: 'center',
                width: 20
            },
            {
                name: 'nombreMaterial',
                index: 'nombreMaterial',
                align: 'center',
                width: 50
            },
            {
                name: 'diametro',
                index: 'diametro',
                width: 20,
                align: 'center'
            }
        ],
        pager: "#" + plistTabla,
        viewrecords: true,
        sortname: 'Macegoria',
        caption: titulo
    });
    $.addBtnImprimir("#" + listTabla);
}

function cargaTablaServiciosGOR_Mac(divTabla, nombreTabla, tipoServicio) {
    $(divTabla).html("<table id='" + nombreTabla + "' class='w100'></table><div id='p" + nombreTabla + "' class='w100'></div>");
    jQuery("#" + nombreTabla + "").jqGrid({
        datatype: "local",
        // data: datar,
        height: "auto",
        width: 630,
        rowNum: 5,
        rowList: [5, 10, 15],
        colNames: ['ID SERV', 'SERVICIO', 'PAGO', 'CANTIDAD', 'UNIDAD', 'PRECIO', 'MONTO SIN. IGV', 'TIPO SERV.', 'ID TIPO SERV.', "<img src=\u0027resources/imagenes/delete_icon.png\u0027/>", "TIPO CONEX."],
        colModel: [
            {
                name: 'id',
                index: 'id',
                width: 3,
                align: 'center',
                sorttype: "int",
                sortable: false
            },
            {
                name: 'descripcion',
                index: 'descripcion',
                width: 10,
                align: 'left',
                sortable: false
            },
            {
                name: 'pago',
                index: 'pago',
                width: 2,
                align: 'center',
                sortable: false
            },
            {
                name: 'cantidad',
                index: 'cantidad',
                width: 3,
                align: 'center',
                sortable: false
            },
            {
                name: 'unidad',
                index: 'unidad',
                width: 3,
                align: 'center',
                sortable: false
            },
            {
                name: 'precio',
                index: 'precio',
                width: 3,
                align: 'center',
                sortable: false
            },
            {
                name: 'precioSinIgv',
                index: 'precioSinIgv',
                width: 6,
                align: 'center',
                sortable: false
            },
            {
                name: 'tserv',
                index: 'tserv',
                width: 4,
                align: 'center',
                hidden: true
            },
            {
                name: 'idTserv',
                index: 'idTserv',
                width: 4,
                align: 'left',
                hidden: true
            },
            {
                name: 'btnEliminar',
                index: 'btnEliminar',
                width: 2,
                align: 'center',
                sortable: false
            },
            {
                name: 'tConexion',
                index: 'tConexion',
                hidden: true
            }
        ],
        pager: "#p" + nombreTabla + "",
        caption: "TABLA DE SERVICIOS DE CONEXI\xD3N DE " + tipoServicio,
        viewrecords: true,
        sortname: 'id'
    });
    $.addBtnImprimir("#" + nombreTabla + "");
}

function agregarServicioGOR_Mac(tipoServicio, listaServicios, listaTipoServicio) {
    var txtIdServicio, txtDescServicio, txtCantidad, idTabla, txtUnidad, txtPrecioUnit, nombrePestania, txtTotal;
    if (tipoServicio == TIPOSERVICIO.AGUA) {
        txtIdServicio = "#txtIdServicioGOR_Mac";
        txtDescServicio = "#txtDescServicioGOR_Mac";
        txtCantidad = "#txtCantidadGOR_Mac";
        idTabla = "#listServiciosGOR_Mac";
        txtUnidad = "#txtUnidadGOR_Mac";
        txtPrecioUnit = "#txtPrecioUnitGOR_Mac";
        nombrePestania = "AGUA";
        txtTotal = "#txtTotalGOR_Mac";
    } else if (tipoServicio == TIPOSERVICIO.DESAGUE) {
        txtIdServicio = "#txtIdServicioCDGOR_Mac";
        txtDescServicio = "#txtDescServicioCDGOR_Mac";
        txtCantidad = "#txtCantidadCDGOR_Mac";
        idTabla = "#listServiciosCDGOR_Mac";
        txtUnidad = "#txtUnidadCDGOR_Mac";
        txtPrecioUnit = "#txtPrecioUnitCDGOR_Mac";
        nombrePestania = "DESAG\xDCE";
        txtTotal = "#txtTotalCDGOR_Mac";
    }
    var isServConCosto = $("#hddIdClaseActividadServicioTGOR_Mac").val().toString() === TIPO_CLASE_ACTIVIDAD.CON_COSTO.toString();
    var v_GOR_Mac = [
        {
            id: txtIdServicio,
            descripcion: "ID_SERVICIO"
        }];
    if (isServConCosto) {
        v_GOR_Mac.push({
            id: txtPrecioUnit,
            descripcion: "PRECIO_UNITARIO"
        });
    } else {
        v_GOR_Mac.push({
            id: txtCantidad,
            descripcion: "CANTIDAD"
        });
    }
    var idServCientoUno = $("#txtIdServicioGOR_Mac").val() == '101';
    if (idServCientoUno) {
        v_GOR_Mac.push({
            id: "#txtVolumenGOR_Mac",
            descripcion: "VOLUMEN"
        });
    }
    var mensaje = evaluarCamposVacios(v_GOR_Mac);
    $("#mensajeReporte_AS").html("");//limpio mensajes
    $("#mensajeGOR_Mac").html("");//limpio mensajes
    if ($.trim(mensaje).length != 0)
        $("#mensajeGOR_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN PRESUPUESTO CONEX. " + nombrePestania + ": " + mensaje + "</span>");
    else
    {
        var selected = $.trim($(txtIdServicio).val());
        if (selected.length == 0) {
            return;
        }
        var tbServicioRep = getItemFromJQGRID(idTabla, selected);
        if (tbServicioRep != null) {
            setMensaje("#mensajeGOR_Mac", "EN PRESUPUESTO CONEX. " + nombrePestania + ": ESTE SERVICIO YA HA SIDO AGREGADO, SELECCIONE OTRO", 3);
            return;
        }

        var tbServicio = new Object();
        tbServicio = getItemFromLisObjtWithID(listaServicios, selected);
        if (tbServicio != null) {
            var esServicioConexionEndogena = tbServicio.id.toString() === SERVICIOS.CONEXION_ENDOGENA_AGUA.toString()
                    || tbServicio.id.toString() === SERVICIOS.CONEXION_ENDOGENA_DESAGUE.toString();
            tbServicio.pago = tbServicio.pago ? 'SI' : 'NO';

            var arrayTipoServicio = listaTipoServicio;
            var tserv = "";
            var idTserv = "";

            for (var i in arrayTipoServicio)
                if (arrayTipoServicio[i].id == tbServicio.tserv) {
                    tserv = arrayTipoServicio[i].descripcion;
                    idTserv = arrayTipoServicio[i].id;

                    break;
                }
            tbServicio.tserv = tserv;
            tbServicio.idTserv = idTserv;
            tbServicio.cantidad = $(txtCantidad).val();
            tbServicio.unidad = $(txtUnidad).val();
            tbServicio.precioSinIgv = precioSinIgv;
            tbServicio.precio = (esServicioConexionEndogena || isServConCosto) ? $(txtPrecioUnit).val() : tbServicio.precio;
            var precioSinIgv = redondea(tbServicio.precio * parseFloat($(txtCantidad).val()), 2);
            tbServicio.precioSinIgv = precioSinIgv;
            tbServicio.btnEliminar = "<button class=\u0027btnatend\u0027 type=\u0027button\u0027 id='btn_tbm_'" + tbServicio.id + " class='btnTr'onclick='eliminarRegistroTablaGOR_Mac(\u0022" + tbServicio.id + "\u0022,\u0022" + idTabla + "\u0022,\u0022" + txtTotal + "\u0022)' ><img src=\u0027resources/imagenes/delete_icon.png\u0027/></button>";
            tbServicio.tConexion = tipoServicio;
            $(idTabla).addRowData($(idTabla).getGridParam('records'), tbServicio, "last");
            $(idTabla).setGridParam({
                rowNum: $(idTabla).getGridParam('rowNum') + 1
            });
            $(idTabla).trigger('reloadGrid');
            actualizarImporteTotal(idTabla, txtTotal);
            $(txtCantidad).val('');
            $(txtIdServicio).val('');
            $(txtDescServicio).val('');
            $(txtUnidad).val('');
            $(txtPrecioUnit).val('');
            $("#mensajeGOR_Mac").html("");
            $(txtIdServicio).focus();
            if (idServCientoUno) {
                $("#hddVolumenGOR_Mac").val($("#txtVolumenGOR_Mac").val());
               mostrarVolCientoUno(false);
            }
        }
    }
}
function conviertePresupuestoTablaGOR_Mac(tipoServicio, listaTipoServicio, itemPresupuesto) {
    var idTabla, nombrePestania, txtTotal;
    if (tipoServicio == TIPOSERVICIO.AGUA) {
        idTabla = "#listServiciosGOR_Mac";
        nombrePestania = "AGUA";
        txtTotal = "#txtTotalGOR_Mac";
    } else if (tipoServicio == TIPOSERVICIO.DESAGUE) {
        idTabla = "#listServiciosCDGOR_Mac";
        nombrePestania = "DESAG\xDCE";
        txtTotal = "#txtTotalCDGOR_Mac";
    }
    var tbServicio = new Object();
    tbServicio.id = itemPresupuesto.idServicio;
    tbServicio.descripcion = itemPresupuesto.descripcionServicio;
    tbServicio.pago = itemPresupuesto.pago;
    var arrayTipoServicio = listaTipoServicio;
    var tserv = "";
    var idTserv = "";
    for (var i in arrayTipoServicio) {
        if (arrayTipoServicio[i].id == tbServicio.tserv) {
            tserv = arrayTipoServicio[i].descripcion;
            idTserv = arrayTipoServicio[i].id;

            break;
        }
    }
    tbServicio.tserv = tserv;
    tbServicio.idTserv = idTserv;
    tbServicio.cantidad = itemPresupuesto.cantidad;
    tbServicio.unidad = itemPresupuesto.unidadMedida;
    tbServicio.precio = itemPresupuesto.precioUnitario;
    var precioSinIgv = redondea(itemPresupuesto.precioTotal, 2);
    tbServicio.precioSinIgv = precioSinIgv;
    if (itemPresupuesto.permiteEliminar) {
        tbServicio.btnEliminar = "<button class=\u0027btnatend\u0027 type=\u0027button\u0027 id='btn_tbm_'" + tbServicio.id + " class='btnTr'onclick='eliminarRegistroTablaGOR_Mac(\u0022" + tbServicio.id + "\u0022,\u0022" + idTabla + "\u0022,\u0022" + txtTotal + "\u0022)' ><img src=\u0027resources/imagenes/delete_icon.png\u0027/></button>";
    } else {
        tbServicio.btnEliminar = "";
    }

    tbServicio.tConexion = tipoServicio;
    $(idTabla).addRowData($(idTabla).getGridParam('records'), tbServicio, "last");
    $(idTabla).setGridParam({
        rowNum: $(idTabla).getGridParam('rowNum') + 1
    });
    $(idTabla).trigger('reloadGrid');
    actualizarImporteTotal(idTabla, txtTotal);
}
function eliminarRegistroTablaGOR_Mac(id, idTabla, txtTotal) {
    jQuery(idTabla).delRowData(id);
    $(idTabla).trigger('reloadGrid');
    actualizarImporteTotal(idTabla, txtTotal);
}

function getImporteTotalAAGOR_Mac(idTabla) {
    var datar = jQuery(idTabla).getGridParam('data');
    var total = 0;
    for (var i in datar) {
        total += parseFloat(datar[i].precio * datar[i].cantidad);
    }
    return total;
}

function actualizarImporteTotal(idTabla, txtTotal) {
    var total = getImporteTotalAAGOR_Mac(idTabla);
    $(txtTotal).val(redondea(total, 2));
    actualizarImporteTotalPresupuestoGOR_Mac();
}
function actualizarImporteTotalPresupuestoGOR_Mac() {
    var totalPresupuesto = 0;
    var totalPresupuestoAgua = getImporteTotalAAGOR_Mac("#listServiciosGOR_Mac");
    var totalPresupuestoDesague = getImporteTotalAAGOR_Mac("#listServiciosCDGOR_Mac");
    if (isNaN(parseFloat(totalPresupuestoAgua))) {
        totalPresupuestoAgua = 0;
    }
    if (isNaN(parseFloat(totalPresupuestoDesague))) {
        totalPresupuestoDesague = 0;
    }
    totalPresupuesto = parseFloat(totalPresupuestoAgua) + parseFloat(totalPresupuestoDesague);
    $("#txtTotalPresupuestoGOR_Mac").val(redondea(totalPresupuesto, 2));
}

function generarRepOficioRptaGOR_Mac() {
    $("#mensajeReporte_AS").html("");
//    var numSolicitud = $("#txtNumSolicitudGOR_Mac").val();    
    var tipoDocumento = 'OFICIO';
    if ($("#btnImprimirOficioGOR_Mac").val().indexOf("CERTIFICADO") != -1) {
        tipoDocumento = 'CERTIFICADO';
    }
    //if(flagOficioContrato==true){
    //par num_solicitud se obtiene en controlador
    var listDocAdjuntos = [{
            id: DOCUMENTOS_ADJUNTOS.MODELO_CONTRATO,
            docAdjunto: "MODELO DE CONTRATO",
            flagAdjunto: flagOficioContrato
        }, {
            id: DOCUMENTOS_ADJUNTOS.PRESUPUESTO_CONEXION_AGUA,
            docAdjunto: "PRESUPUETO DE CONEXI\xD3N DE AGUA",
            flagAdjunto: true
        }, {
            id: DOCUMENTOS_ADJUNTOS.PRESUPUESTO_CONEXION_DESAGUE,
            docAdjunto: "PRESUPUETO DE CONEXI\xD3N DE DESAG\xDCE",
            flagAdjunto: true
        }, {
            id: DOCUMENTOS_ADJUNTOS.SOLICITUD_ROTURA_PAVIMENTO,
            docAdjunto: "SOLICITUD DE ROTURA DE PAVIMENTO",
            flagAdjunto: true
        }, {
            id: DOCUMENTOS_ADJUNTOS.FACTIBILIDAD,
            docAdjunto: "FACTIBILIDAD",
            flagAdjunto: true
        }, {
            id: DOCUMENTOS_ADJUNTOS.CERTIFICADO_FACTIBILIDAD,
            docAdjunto: "CERTIFICADO DE FACTIBILIDAD",
            flagAdjunto: true
        }];
    var dataReport = {
        filename: 'reporte',
        format: 'pdf',
        tipo_documento: tipoDocumento,
        num_oficio: $("#hddNum_oficio_GOR_Mac").val(),
        listDocAdjuntos: JSON.stringify(listDocAdjuntos)
    };
    $.download('GenerarRep_Mac_OficioRpta.htm', $.param(dataReport), "btnImprimirOficioGOR_Mac", "mensajeReporte_AS", "GENERANDO OFICIO DE RESPUESTA",
            "OFICIO DE RESPUESTA GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR OFICIO DE RESPUESTA");
}

function iniciarComponentesGOR_Mac() {
    $("#btnNuevoOficioGOR_Mac").button("option", "disabled", true);
    $("#btnGuardarOficioGOR_Mac").button("option", "disabled", true);
    $("#btnImprimirOficioGOR_Mac").button("option", "disabled", true);
    $("#btnAtenderSolicitudGOR_Cat").button("option", "disabled", true);
    habilitarComponentesTabAgua(false);
    habilitarComponentesTabDesague(false);
    adco("#txtObservacionesGOR_Mac", false);
}

function tieneServicioRoturaPavimento(idTabla) {
    var listaServicios = $(idTabla).getGridParam('data');
    for (var i in listaServicios) {
        var idServicioTabla = listaServicios[i].id;
        var rpta = esServicioParaRoturaPavimento(idServicioTabla);
        if (rpta)
            return rpta;
    }
    return false;
}

function cargaDataAutoCompServiciosAguaGOR_Mac(listaServicioAgua, numFactibilidad) {
    cargaDataAutoComp(listaServicioAgua, "#txtIdServicioGOR_Mac", "#txtDescServicioGOR_Mac", "#txtCantidadGOR_Mac", function (id) {
        asignarUnidadPrecioServiciosGOR_Mac(id, listaServicioAgua, "#txtUnidadGOR_Mac", "#txtPrecioUnitGOR_Mac", "#txtCantidadGOR_Mac");
    }, 2, null, function () {
        obtenerServiciosPorFactibilidad(numFactibilidad, true, "#txtIdServicioGOR_Mac", "#txtDescServicioGOR_Mac", "#txtUnidadGOR_Mac", "#txtPrecioUnitGOR_Mac", "#txtCantidadGOR_Mac");
    });
}

function cargaDataAutoCompServiciosDesaGOR_Mac(listaServicioDesague, numFactibilidad) {
    cargaDataAutoComp(listaServicioDesague, "#txtIdServicioCDGOR_Mac", "#txtDescServicioCDGOR_Mac", "#txtCantidadCDGOR_Mac", function (id) {
        asignarUnidadPrecioServiciosGOR_Mac(id, listaServicioDesague, "#txtUnidadCDGOR_Mac", "#txtPrecioUnitCDGOR_Mac", "#txtCantidadCDGOR_Mac");
    }, 2, null, function () {
        obtenerServiciosPorFactibilidad(numFactibilidad, false, "#txtIdServicioCDGOR_Mac", "#txtDescServicioCDGOR_Mac", "#txtUnidadCDGOR_Mac", "#txtPrecioUnitCDGOR_Mac", "#txtCantidadCDGOR_Mac");
    });
}

function asignarUnidadPrecioServiciosGOR_Mac(idServicio, lista_servicio, idUnidad, idPrecioUnit, idCantidad) {
    for (var i in lista_servicio) {
        var id_aux = $.trim(lista_servicio[i].id);
        if (id_aux == idServicio) {
            var idClase = $.trim(lista_servicio[i].idClasAct).toString();
            $(idUnidad).val(lista_servicio[i].unidad);
            if (idClase === TIPO_CLASE_ACTIVIDAD.CON_COSTO.toString()) {
                $(idPrecioUnit).val("");
                $(idCantidad).val("1");
                adco(idPrecioUnit, true);
                radco(idPrecioUnit, false);
                adco(idCantidad, false);
                radco(idCantidad, true);
                $(idPrecioUnit).focus();
            } else {
                $(idPrecioUnit).val(lista_servicio[i].precio);
                $(idCantidad).val("");
                adco(idPrecioUnit, false);
                radco(idPrecioUnit, true);
                adco(idCantidad, true);
                radco(idCantidad, false);
                $(idCantidad).focus();
            }
            $("#hddIdClaseActividadServicioTGOR_Mac").val(idClase);
        }
    }
    if (idServicio == '101') {
        mostrarVolCientoUno(true);
        saltoSiguiente("#txtPrecioUnitGOR_Mac", "#txtVolumenGOR_Mac");
        saltoSiguiente("#txtVolumenGOR_Mac", "#btnAddServicioGOR_Mac");
    } else {
        mostrarVolCientoUno(false);
    }
}

function obtenerServiciosPorFactibilidad(numFactibilidad, isAgua, txtIdServicio, txtDescServicio, txtUnidad, txtPrecio, txtIdSiguiente) {
    ajaxGeneral("obtenerServiciosPorFactibilidad.htm", {
        numFactibilidad: numFactibilidad
    },
            function () {
                $(txtIdServicio).autocomplete("destroy");
                $(txtDescServicio).val("");
                $(txtIdServicio).val("");
                $(txtUnidad).val("");
                $(txtPrecio).val("");
            }, function (datar) {
        var lista = [];
        if (isAgua === true) {
            lista = JSON.parse(datar).listaServicioAgua;
        } else {
            lista = JSON.parse(datar).listaServicioDesague;
        }
        cargaDataAutoComp(lista, txtIdServicio, txtDescServicio, txtIdSiguiente,
                function (idServicio) {
                    asignarUnidadPrecioServiciosGOR_Mac(idServicio, JSON.parse(datar), txtUnidad, txtPrecio, txtIdSiguiente);
                }, null, null, function () {
            obtenerServiciosPorFactibilidad(numFactibilidad, isAgua, txtIdServicio, txtDescServicio, txtUnidad, txtPrecio, txtIdSiguiente);
        });
    }, function () {}, function () {}, false);
}

function habilitarComponentesTabAgua(flag) {
    adco("#txtIdServicioGOR_Mac", flag);
    adco("#txtCantidadGOR_Mac", flag);
    adcoui("#btnAddServicioGOR_Mac", flag);
}

function habilitarComponentesTabDesague(flag) {
    adco("#txtIdServicioCDGOR_Mac", flag);
    adco("#txtCantidadCDGOR_Mac", flag);
    adcoui("#btnAddServicioCDGOR_Mac", flag);
}

function mostrarMensajeConexionMasivaGOR_Mac(divMensaje) {
    var msje = "POR SER CONEXI\xD3N MASIVA EL PRESUPUESTO PUEDE SER CERO";
    setMensaje(divMensaje, msje, MSG.INFO, true);
}

function mostrarVolCientoUno(valor) {
    if (valor) {
        $(".cientoUno").show();
    } else {
        $(".cientoUno").hide();
    }
}