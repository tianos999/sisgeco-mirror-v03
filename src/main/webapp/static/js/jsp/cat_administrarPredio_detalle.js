var listaEstadoPredio_Si_Es_Fac_Pot;
function inicializar_cat_administrarPredio_detalle(listaTipoPropiedadPredio, listaTipoConstruccionPredio,
        listaTipoReservorioPredio, listaTipoPiscinaPredio, listaTipoMaterialConstruccionPredio,
        listaTipoColectorDesaguePredio, listaEstadoPredioPredio, listaProvinciasPredio,
        listaZonas, listaVias, miTOPredio, listaProvinciaSF, predioTitular, listaTipoDocSolicitante, 
        listaHuertoJardinPredio, listaMaterialPistaPredio, listaRespuestaBasica) {
    listaEstadoPredio_Si_Es_Fac_Pot = listaEstadoPredioPredio.slice();
    $('#tabs_APD_Cat').crearTabs();
    bloqueaContenedor("#id_div_AdminPredioDetalleAPD_Cat");
    $("#btnGuardarAPD_Cat").button();
    estilizaBoton("#btnGuardarAPD_Cat", BTN.GUARDAR);
    $("#btnCancelarAPD_Cat").button();
    estilizaBoton("#btnCancelarAPD_Cat", BTN.ATRAS_REGRESAR);
    $("#btnAceptarDirAPD_Cat").button();
    estilizaBoton("#btnAceptarDirAPD_Cat", BTN.ACEPTAR);
    $("#btnBuscarClienteAPT_Cat").button();
    estilizaBoton("#btnBuscarClienteAPT_Cat", BTN.BUSCAR);
    limitarCajaTexto("#txtRefDirAPD_Cat", 100);
    verificarCambiosAC("#txtIdZonaDirAPD_Cat", ["#txtTipoZonaDirAPD_Cat", "#txtDescZonaDirAPD_Cat", "#txtDirConjAPD_Cat"]);
    verificarCambiosAC("#txtIdViaDirAPD_Cat", ["#txtTipoViaDirAPD_Cat", "#txtDescripDescTipoViaDirAPD_Cat", "#txtDirConjAPD_Cat"]);
    verificarCambiosAC("#txtMznDirAPD_Cat", ["#txtDirConjAPD_Cat"]);
    verificarCambiosAC("#txtLoteDirAPD_Cat", ["#txtDirConjAPD_Cat"]);
    verificarCambiosAC("#txtPisoDirAPD_Cat", ["#txtDirConjAPD_Cat"]);
    cargaDataAutoComp(listaTipoPropiedadPredio, "#txtIdTipoPropAPD_Cat", "#txtDescTipoPropAPD_Cat", "#txtIdTipoResAPD_Cat", null, null, "3008");
    cargaDataAutoComp(listaTipoConstruccionPredio, "#txtIdTipoConstAPD_Cat", "#txtDescTipoConstAPD_Cat", "#txtNumSuministroElectricoAPD_Cat", null, null, "3016");
    saltoSiguiente("#txtNumSuministroElectricoAPD_Cat", "#txtIdTipoPropAPD_Cat");
    cargaDataAutoComp(listaTipoReservorioPredio, "#txtIdTipoResAPD_Cat", "#txtDescTipoResAPD_Cat", "#txtIdPiscinaAPD_Cat", null, null, "3018");
    cargaDataAutoComp(listaTipoPiscinaPredio, "#txtIdPiscinaAPD_Cat", "#txtDescPiscinaAPD_Cat", "#txtIdMatConstAPD_Cat", null, null, "3017");
    cargaDataAutoComp(listaTipoMaterialConstruccionPredio, "#txtIdMatConstAPD_Cat", "#txtDescMatConstAPD_Cat", "#txtIdTipoColDesAPD_Cat", null, null, "3009");
    cargaDataAutoComp(listaTipoColectorDesaguePredio, "#txtIdTipoColDesAPD_Cat", "#txtDescTipoColDesAPD_Cat", "#txtIdTipoHuertoJardinAPD_Cat", null, null, "3019");
    cargaDataAutoComp(listaHuertoJardinPredio, "#txtIdTipoHuertoJardinAPD_Cat", "#txtDescTipoHuertoJardinAPD_Cat", "#txtNumHabitantesAPD_Cat", null, null, "9059");
    cargaDataAutoComp(listaRespuestaBasica, "#txtIdFlagPistaAPD_Cat", "#txtDescFlagPistaAPD_Cat", "#txtIdMaterialPistaAPD_Cat", function (idSeleccionado) {
        if (idSeleccionado === '2') {
            $("#txtIdMaterialPistaAPD_Cat").val("");
            $("#txtDescMaterialPistaAPD_Cat").val("");
            $("#txtIdFlagVeredaAPD_Cat").focus();
        }
        adco("#txtIdMaterialPistaAPD_Cat", (idSeleccionado === '1'));
    }, null, "9062");
    cargaDataAutoComp(listaMaterialPistaPredio, "#txtIdMaterialPistaAPD_Cat", "#txtDescMaterialPistaAPD_Cat", "#txtIdFlagVeredaAPD_Cat", null, null, "9064");
    cargaDataAutoComp(listaRespuestaBasica, "#txtIdFlagVeredaAPD_Cat", "#txtDescFlagVeredaAPD_Cat", "#chckFlagHabitadoAPD_Cat", null, null, "9062");
    cargaDataAutoComp(listaEstadoPredioPredio, "#txtIdEstadoPredioAPD_Cat", "#txtDescEstadoPredioAPD_Cat", "#txtIdTipoConstAPD_Cat", null, null, "3002");
    cargaDataAutoComp(listaProvinciasPredio, "#txtIdProvinciaDirAPD_Cat", "#txtDescProvinciaDirAPD_Cat", "#txtIdDistritoDirAPD_Cat",
            function (id_provincia) {
                obtenerDistritos(id_provincia, $("#txtHDistritoAPD_Cat").val(), "#txtIdDistritoDirAPD_Cat", "#txtDescDistritoDirAPD_Cat", "#txtIdZonaDirAPD_Cat");
            });

    cargaDataAutoCompConTipo(listaZonas, "#txtIdZonaDirAPD_Cat", "#txtDescZonaDirAPD_Cat", "#txtTipoZonaDirAPD_Cat", "#txtIdViaDirAPD_Cat", 2, null, function () {
        obtenerZonas($("#txtHProvinciaAPD_Cat").val(), $("#txtHDistritoAPD_Cat").val(), "#txtIdZonaDirAPD_Cat", "#txtTipoZonaDirAPD_Cat", "#txtDescZonaDirAPD_Cat", "#txtIdViaDirAPD_Cat", false);
    });
    cargaDataAutoCompConTipo(listaVias, "#txtIdViaDirAPD_Cat", "#txtDescripDescTipoViaDirAPD_Cat", "#txtTipoViaDirAPD_Cat", "#txtMznDirAPD_Cat", 2, null, function () {
        obtenerVias($("#txtHProvinciaAPD_Cat").val(), $("#txtHDistritoAPD_Cat").val(), "#txtIdViaDirAPD_Cat", "#txtTipoViaDirAPD_Cat", "#txtDescripDescTipoViaDirAPD_Cat", "#txtMznDirAPD_Cat", false);
    });

    cargaDataListAuto(getListaManzanasMunicipalesAPD_Cat(), "#datalistManzanasMuniAPD_Cat", "#txtMznDirAPD_Cat", "#txtLoteDirAPD_Cat", "8054");

    verificarCambiosAC("#txtIdProvinciaAPT_Cat", ["#txtDescProvinciaAPT_Cat", "#txtIdDistritoAPT_Cat", "#txtDescDistritoAPT_Cat"], function () {
        $("#txtIdDistritoAPT_Cat").autocomplete("destroy");
    });

    cargaDataAutoComp(listaProvinciaSF, "#txtIdProvinciaAPT_Cat", "#txtDescProvinciaAPT_Cat", "#txtIdDistritoAPT_Cat",
            function (idProvincia) {
                obtenerDistritos(idProvincia, "0", "#txtIdDistritoAPT_Cat", "#txtDescDistritoAPT_Cat", "#txtIdDistritoAPT_Cat");
            });

    cargarProyectoConexionesAPD_Cat();
    cargaDataAutoComp(datosAPD_Cat.listaTipoServicio, "#txtIdServicioAPD_Cat", "#txtDescServicioAPD_Cat", "#txtIdOrigenConexionAPD_Cat", null, null, "3006");
    cargaDataAutoComp(datosAPD_Cat.listaOrigenConexionFisica, "#txtIdOrigenConexionAPD_Cat", "#txtDescOrigenConexionAPD_Cat", "#txtIdCorrProyectoConexionFAPD_Cat", null, null, "3038");
    cargaDataAutoComp(datosAPD_Cat.listaTipoServicio, "#txtIdServicioFAPD_Cat", "#txtDescServicioFAPD_Cat", "#txtIdOrigenConexionFAPD_Cat", null, null, "3006");
    cargaDataAutoComp(datosAPD_Cat.listaOrigenConexionFisica, "#txtIdOrigenConexionFAPD_Cat", "#txtDescOrigenConexionFAPD_Cat", "#btnGuardarAPD_Cat", null, null, "3038");

    saltoSiguiente("#txtNumHabitantesAPD_Cat", "#txtNumPisosAPD_Cat", 'num');
    saltoSiguiente("#txtNumPisosAPD_Cat", "#txtAreaAPD_Cat", 'num');
    saltoSiguiente("#txtAreaAPD_Cat", "#txtFrenteraAPD_Cat", 'num', 2);
    saltoSiguiente("#txtFrenteraAPD_Cat", "#txtAreaConstAPD_Cat", 'num', 2);
    saltoSiguiente("#txtAreaConstAPD_Cat", "#txtIdFlagPistaAPD_Cat", 'num', 2);
    saltoSiguiente("#txtIdFlagVeredaAPD_Cat", "#chckFlagHabitadoAPD_Cat");
    saltoSiguiente("#chckFlagHabitadoAPD_Cat", "#chkFlagEsConexionMasivaAPD_Cat");

    saltoSiguiente("#txtNombresAPT_Cat", "#txtApePatAPT_Cat", 'car');
    saltoSiguiente("#txtApePatAPT_Cat", "#txtApeMatAPT_Cat", 'car');
    saltoSiguiente("#txtApeMatAPT_Cat", "#txtIdProvinciaAPT_Cat", 'car');
    saltoSiguiente("#txtRazSocialAPT_Cat", "#txtIdProvinciaAPT_Cat", 'car');

    saltoSiguiente("#txtIdProvinciaDirAPD_Cat", "#txtIdDistritoDirAPD_Cat");
    saltoSiguiente("#txtIdDistritoDirAPD_Cat", "#txtIdZonaDirAPD_Cat");
    saltoSiguiente("#txtIdZonaDirAPD_Cat", "#txtIdViaDirAPD_Cat");
    saltoSiguiente("#txtIdViaDirAPD_Cat", "#txtMznDirAPD_Cat");
    saltoSiguiente("#txtMznDirAPD_Cat", "#txtLoteDirAPD_Cat");
    saltoSiguiente("#txtLoteDirAPD_Cat", "#txtNumDirAPD_Cat");
    saltoSiguiente("#txtNumDirAPD_Cat", "#txtPisoDirAPD_Cat");
    saltoSiguiente("#txtPisoDirAPD_Cat", "#txtDepartamentoDirAPD_Cat");
    saltoSiguiente("#txtDepartamentoDirAPD_Cat", "#txtRefDirAPD_Cat");
    saltoSiguiente("#txtRefDirAPD_Cat", "#btnAceptarDirAPD_Cat");

    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarPredioAPD_Cat", null, function () {
        $("#dialog-ConfirmaGuardarPredioAPD_Cat").dialog("close");
        actualizarPredioAPD_Cat();
    }, null, "&#191; ESTA SEGURO DE ACTUALIZAR EL PREDIO ?");

    crearDialogMensajeConfirmacion("#dialog-ConfirmaCancelarPredioAPD_Cat", null,
            function () {
                cargaDinamicoComercial($("#idFlujo_APD_Cat").val(), "accionCancelarActuPredio", "#id_div_AdminPredioDetalleAPD_Cat", {});
            }
    , null, "&#191; ESTA SEGURO DE SALIR DE LA VENTANA ?");

    $("#btnCancelarAPD_Cat").click(function () {
        $("#dialog-ConfirmaCancelarPredioAPD_Cat").dialog("open");
    });
    try {
        var toPredio = JSON.parse(miTOPredio);
        if (toPredio != null) {
            $("#txtnumPredioAPD_Cat").val(toPredio.idPredio);
            $("#txtcodCatastralAPD_Cat").val(toPredio.idProvi + "." + toPredio.idDistri + "." + toPredio.sectorComercial + "." + toPredio.idManzana + "." + toPredio.idLote + "." + toPredio.idSubLote);
            $("#txtIdEstadoPredioAPD_Cat").val(toPredio.estadoPredio);
            if (toPredio.estadoPredio != '1') {
                deshabilitarCamposEdicionAPD_Cat();
                setMensaje("#mensajeAPD_Cat", "EL PREDIO NO ES REAL, NO PODR\xC1 ACTUALIZAR DIRECCI\xD3N DE PREDIO Y TITULAR DE PREDIO", 1);
            }
            $("#txtDirConjAPD_Cat").val(toPredio.direccion);
            $("#txtDireccionAPD_Cat").val(toPredio.direccion);
            $("#txtsuministroAPD_Cat").val(toPredio.suministro);
            $("#txtNumFactibilidadAPD_Cat").val(toPredio.numFactibilidad);
            $("#txtNumSuministroElectricoAPD_Cat").val(toPredio.numSuministroElectrico);
            asignarValorAC("#txtIdEstadoPredioAPD_Cat", "#txtDescEstadoPredioAPD_Cat", toPredio.estadoPredio,
                    function () {
                        if (toPredio.estadoPredio == 1 || toPredio.estadoPredio == 4) {
                            $("#txtIdEstadoPredioAPD_Cat").attr("disabled", true);
                            $("#txtIdTipoConstAPD_Cat").focus();
                        } else {
                            if (toPredio.estadoPredio == 2 || toPredio.estadoPredio == 3) {
                                listaEstadoPredio_Si_Es_Fac_Pot.shift();
                                cargaDataAutoComp(listaEstadoPredio_Si_Es_Fac_Pot, "#txtIdEstadoPredioAPD_Cat", "#txtDescEstadoPredioAPD_Cat", "#txtIdTipoConstAPD_Cat", null, null, "3002");
                            }
                        }
                    });
            var toPredioComplementario = toPredio.to_PredioComplementario;
            if (toPredioComplementario != null) {
                asignarValorAC("#txtIdTipoPropAPD_Cat", "#txtDescTipoPropAPD_Cat", toPredioComplementario.tipoPropiedad);
                asignarValorAC("#txtIdTipoConstAPD_Cat", "#txtDescTipoConstAPD_Cat", toPredio.idTipoConstruccion);
                asignarValorAC("#txtIdTipoResAPD_Cat", "#txtDescTipoResAPD_Cat", toPredioComplementario.tipoReservorio);
                asignarValorAC("#txtIdPiscinaAPD_Cat", "#txtDescPiscinaAPD_Cat", toPredioComplementario.tipoPiscina);
                asignarValorAC("#txtIdMatConstAPD_Cat", "#txtDescMatConstAPD_Cat", toPredioComplementario.tipoMaterialConstruccion);
                asignarValorAC("#txtIdTipoColDesAPD_Cat", "#txtDescTipoColDesAPD_Cat", toPredioComplementario.tipoColector);
                asignarValorAC("#txtIdTipoHuertoJardinAPD_Cat", "#txtDescTipoHuertoJardinAPD_Cat", toPredioComplementario.idTipoHuertoJardinT);
                asignarValorAC("#txtIdFlagPistaAPD_Cat", "#txtDescFlagPistaAPD_Cat", (toPredioComplementario.flagTienePista === "" ? "" : (toPredioComplementario.flagTienePista ? "1" : "2")));
                if ($("#txtIdFlagPistaAPD_Cat").val() === "2") {
                    asignarValorAC("#txtIdMaterialPistaAPD_Cat", "#txtDescMaterialPistaAPD_Cat", "");
                    adco("#txtIdMaterialPistaAPD_Cat", false);
                } else {
                    asignarValorAC("#txtIdMaterialPistaAPD_Cat", "#txtDescMaterialPistaAPD_Cat", toPredioComplementario.idTipoMaterialPistaT);
                }
                asignarValorAC("#txtIdFlagVeredaAPD_Cat", "#txtDescFlagVeredaAPD_Cat", (toPredioComplementario.flagTieneVereda === "" ? "" : (toPredioComplementario.flagTieneVereda ? "1" : "2")));
                $("#txtFrenteraAPD_Cat").val(toPredioComplementario.frentera);
                $("#txtAreaAPD_Cat").val(toPredioComplementario.areaLote);
                $("#txtAreaConstAPD_Cat").val(toPredioComplementario.areaConstruida);
                $("#txtNumPisosAPD_Cat").val(toPredioComplementario.numPisos);
                $("#txtNumHabitantesAPD_Cat").val(toPredioComplementario.numHabitantes);
//                mdch("#chckPoseeJardinAPD_Cat", toPredioComplementario.poseeJardin);
                mdch("#chckFlagHabitadoAPD_Cat", toPredioComplementario.flagHabitado);
            }
            var toDireccion = toPredio.to_PredioDireccion;
            if (toDireccion != null) {
                $("#txtIdProvinciaDirAPD_Cat").val(toDireccion.idProvincia);
                asignarValorAC("#txtIdProvinciaDirAPD_Cat", "#txtDescProvinciaDirAPD_Cat", toDireccion.idProvincia);
                obtenerDistritos(toDireccion.idProvincia, toDireccion.idDistrito, "#txtIdDistritoDirAPD_Cat", "#txtDescDistritoDirAPD_Cat", "#txtIdZonaDirAPD_Cat", null, null, false);
                asignarValorAC("#txtIdDistritoDirAPD_Cat", "#txtDescDistritoDirAPD_Cat", toDireccion.idDistrito);
                adco("#txtIdDistritoDirAPD_Cat", false);
                asignarValorACConTipo("#txtIdZonaDirAPD_Cat", "#txtDescZonaDirAPD_Cat", "#txtTipoZonaDirAPD_Cat", toDireccion.numZona);
                asignarValorACConTipo("#txtIdViaDirAPD_Cat", "#txtDescripDescTipoViaDirAPD_Cat", "#txtTipoViaDirAPD_Cat", toDireccion.numVia);
                $("#txtRefDirAPD_Cat").val(decodificaHtml(toDireccion.referencia));
                $("#txtLoteDirAPD_Cat").val(toDireccion.lote == 0 ? "" : toDireccion.lote);
                $("#txtNumDirAPD_Cat").val(toDireccion.numero == 0 ? "" : toDireccion.numero);
                $("#txtMznDirAPD_Cat").val(decodificaHtml(toDireccion.manzana));
                $("#txtPisoDirAPD_Cat").val(toDireccion.piso);
                $("#txtDepartamentoDirAPD_Cat").val(toDireccion.numDepartamento);
            }
            /*SETTEAR LOS DATOS COMPLEMENTARIOS DEL PREDIO*/
            llenarDatosComplementariosPredio(toPredio);
        }
    } catch (ex) {
        $("#mensajeAPD_Cat").html(msjErrorJSONData);
    }

    cargar_ClienteAP_Cat(predioTitular, listaTipoDocSolicitante);
    $("#btnBuscarClienteAPT_Cat").button("option", "disabled", true);
    $("#txtIdTipoDocAPT_Cat").attr("disabled", true);
    $("#txtDescTipoDocAPT_Cat").attr("disabled", true);
    $("#txtDocAPT_Cat").attr("disabled", true);

    desbloqueaContenedor("#id_div_AdminPredioDetalleAPD_Cat");

    $("#btnGuardarAPD_Cat").click(function () {
        var ixPestaniaSelec = $("#tabs_APD_Cat").tabs('option', 'selected');
        /*EVALUAR COMPONENTES PESTANA DATOS DEL PREDIO*/
        var compDatosPredio_APD_Cat = [
            {
                id: "#txtIdEstadoPredioAPD_Cat",
                descripcion: "ESTADO_PREDIO"
            }, {
                id: "#txtIdTipoConstAPD_Cat",
                descripcion: "TIPO_CONSTRUCCI&Oacute;N"
            }
        ];
        /*EVALUAR CAMPOS CONEXION MASIVA*/
        if (valch("#chkFlagEsConexionMasivaAPD_Cat")) {
            compDatosPredio_APD_Cat = compDatosPredio_APD_Cat.concat(evaluarCamposDatosConexionMasivaAPD_Cat());
        }
        $("#tabs_APD_Cat").tabs({selected: 0});
        var msjeDatosPredio = evaluarCamposVacios(compDatosPredio_APD_Cat);

        if ($.trim(msjeDatosPredio).length != 0) {
            setMensaje("#mensajeAPD_Cat", "CAMPOS FALTANTES EN DATOS DEL PREDIO: " + msjeDatosPredio, MSG.FRACASO);
            return;
        }
        var areaCons = $("#txtAreaConstAPD_Cat").val();
        var areaLote = $("#txtAreaAPD_Cat").val();
        if (parseInt($.trim(areaCons)) > parseInt($.trim(areaLote).length > 0 ? $.trim(areaLote) : "0")) {
            $("#txtAreaAPD_Cat").focus();
            $("#txtAreaAPD_Cat").select();
            setMensaje("#mensajeAPD_Cat", "&Aacute;REA CONSTRUIDA NO DEBE SER MAYOR AL &Aacute;REA DE LOTE", 3);
            return;
        }  
        $("#tabs_APD_Cat").tabs({selected: ixPestaniaSelec});
        /*EVALUAR COMPONENTES PESTANA DIRECCION DEL PREDIO*/
        var compDireccionPredio_APD_Cat = [
            {
                id: "#txtIdProvinciaDirAPD_Cat",
                descripcion: "PROVINCIA"
            },
            {
                id: "#txtIdDistritoDirAPD_Cat",
                descripcion: "DISTRITO"
            },
            {
                id: "#txtIdZonaDirAPD_Cat",
                descripcion: "ZONA"
            },
            {
                id: "#txtIdViaDirAPD_Cat",
                descripcion: "V&Iacute;A"
            },
            {
                id: "#txtDirConjAPD_Cat",
                descripcion: "DIRECCI&Oacute;N"
            }
        ];
        $("#tabs_APD_Cat").tabs({selected: 1});
        var msjeDireccionPredio = evaluarCamposVacios(compDireccionPredio_APD_Cat);

        if ($.trim(msjeDireccionPredio).length != 0) {
            setMensaje("#mensajeAPD_Cat", "CAMPOS FALTANTES EN DIRECCI\xD3N DEL PREDIO: " + msjeDireccionPredio, MSG.FRACASO);
            return;
        }
        $("#tabs_APD_Cat").tabs({selected: ixPestaniaSelec});
        /*EVALUAR COMPONENTES PESTANA TITULAR DEL PREDIO*/
        var compPredio_APD_Cat = [];
        if ($("#chkAceptaCambioAPT_Cat").is(":checked")) {
            if ($.trim($("#txtIdTipoDocAPT_Cat").val()) == "2") {
                compPredio_APD_Cat = compPredio_APD_Cat.concat(
                        {
                            id: "#txtIdTipoDocAPT_Cat",
                            descripcion: "TIPO_DOC"
                        },
                        {
                            id: "#txtDocAPT_Cat",
                            descripcion: "NRO_DOC"
                        },
                        {
                            id: "#txtRazSocialAPT_Cat",
                            descripcion: "RAZON_SOCIAL"
                        },
                        {
                            id: "#txtIdProvinciaAPT_Cat",
                            descripcion: "PROVINCIA_TITULAR"
                        },
                        {
                            id: "#txtIdDistritoAPT_Cat",
                            descripcion: "DISTRITO_TITULAR"
                        }
                );
            } else {
                compPredio_APD_Cat = compPredio_APD_Cat.concat(
                        {
                            id: "#txtIdTipoDocAPT_Cat",
                            descripcion: "TIPO_DOC"
                        },
                        {
                            id: "#txtDocAPT_Cat",
                            descripcion: "NRO_DOC"
                        },
                        {
                            id: "#txtNombresAPT_Cat",
                            descripcion: "NOMBRE_TITULAR"
                        },
                        {
                            id: "#txtApePatAPT_Cat",
                            descripcion: "APELLIDO_PAT"
                        },
                        {
                            id: "#txtApeMatAPT_Cat",
                            descripcion: "APELLIDO_MAT"
                        },
                        {
                            id: "#txtIdProvinciaAPT_Cat",
                            descripcion: "PROVINCIA_TITULAR"
                        },
                        {
                            id: "#txtIdDistritoAPT_Cat",
                            descripcion: "DISTRITO_TITULAR"
                        }
                );
            }

        }
        $("#tabs_APD_Cat").tabs({selected: 2});
        var mensaje = evaluarCamposVacios(compPredio_APD_Cat);

        if ($.trim(mensaje).length != 0) {
            $("#mensajeAPD_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES EN TITULAR DEL PREDIO: " + mensaje + "</span>");
            return;
        }
        $("#tabs_APD_Cat").tabs({selected: ixPestaniaSelec});
        $("#dialog-ConfirmaGuardarPredioAPD_Cat").dialog("open");
    });
    $("#btnAceptarDirAPD_Cat").click(function () {
        $("#txtDirConjAPD_Cat").val("");
        $("#mensajeAPD_Cat").html("");
        var rptaDir = getDireccionAdmPredDeta_Cat();
        if (rptaDir.error !== null) {
            $("#mensajeAPD_Cat").html("<span class='lbFracaso'>" + rptaDir.error + "</span>");
            if (rptaDir.error.indexOf("ZONA") !== -1) {
                $("#txtIdZonaDirAPD_Cat").focus();
            } else if (rptaDir.error.indexOf("VIA") !== -1) {
                $("#txtIdViaDirAPD_Cat").focus();
            } else {
                $("#txtMznDirAPD_Cat").focus();
            }
            gotoHead();
        } else if (rptaDir.dir != null) {
            $("#txtDirConjAPD_Cat").val(rptaDir.dir);
        }
    });
    asignarEventosDatosConexionesPredioAPD_Cat(toPredio);
    $("#txtIdEstadoPredioAPD_Cat").focus();
}

function deshabilitarCamposEdicionAPD_Cat() {
    $("#btnAceptarDirAPD_Cat").hide();
    adco("#txtIdZonaDirAPD_Cat", false);
    adco("#txtIdViaDirAPD_Cat", false);
    adco("#txtMznDirAPD_Cat", false);
    adco("#txtLoteDirAPD_Cat", false);
    adco("#txtNumDirAPD_Cat", false);
    adco("#txtPisoDirAPD_Cat", false);
    adco("#txtDepartamentoDirAPD_Cat", false);
    adco("#txtRefDirAPD_Cat", false);
    $("#chkAceptaCambioAPT_Cat").hide();
    $("#lblAceptaCambioAPT_Cat").hide();
}

function asignarEventosDatosConexionesPredioAPD_Cat(toPredio) {
    $('#chkFlagEsConexionMasivaAPD_Cat').click(function () {
        habilitarComponentesDatosComplementariosAPD_Cat($(this).is(':checked'));
        if (valch($(this)) && toPredio.idCorrProyectoCoagua > 0 && toPredio.idCorrProyectoCodesa > 0) {
            llenarDatosComplementariosPredio(toPredio);
        }
    });
}

function habilitarComponentesDatosComplementariosAPD_Cat(modo) {
    var msje = modo ? "ES BENEFICIARIO DE UNA CONEXI\xD3N MASIVA, SELECCIONE EL PROYECTO" : "";
    adco("#txtIdCorrProyectoConexionAPD_Cat", modo);
    radco("#txtIdCorrProyectoConexionAPD_Cat", !modo);
    $("#lblInfoConexionMasivaAPD_Cat").html(msje);
    if (modo) {
        $("#txtIdCorrProyectoConexionAPD_Cat").focus();
    } else {
        asignarValorAC("#txtIdCorrProyectoConexionAPD_Cat", "#txtDescCorrProyectoConexionAPD_Cat", '');
        asignarValorAC("#txtIdServicioAPD_Cat", "#txtDescServicioAPD_Cat", '');
        asignarValorAC("#txtIdOrigenConexionAPD_Cat", "#txtDescOrigenConexionAPD_Cat", '');
        $(".tdServicioFaltanteAPD_Cat").hide();
        $("label[for=txtIdOrigenConexionAPD_Cat]").html("(*) ORIG. CONEX. F\xCDSICA");
    }
}

function getDireccionAdmPredDeta_Cat() {
    var tzona = $("#txtTipoZonaDirAPD_Cat").val();
    var zona = $("#txtDescZonaDirAPD_Cat").val();
    var tvia = $("#txtTipoViaDirAPD_Cat").val();
    var via = $("#txtDescripDescTipoViaDirAPD_Cat").val();
    var mzn = $("#txtMznDirAPD_Cat").val();
    var lote = $("#txtLoteDirAPD_Cat").val();
    var numero = $("#txtNumDirAPD_Cat").val();
    var departamento = $("#txtDepartamentoDirAPD_Cat").val();
    var piso = $("#txtPisoDirAPD_Cat").val();
    var rptaDir = evaluaDireccion(tzona, zona, tvia, via, mzn, lote, numero, departamento, piso);
    return rptaDir;
}
function obtenerDataAPD_Cat(){
    return {
        numPredio: $("#txtnumPredioAPD_Cat").val(),
        idEstado: $("#txtIdEstadoPredioAPD_Cat").val(),
        idConstruccion: $("#txtIdTipoConstAPD_Cat").val(),
        numSuministroElectrico: $("#txtNumSuministroElectricoAPD_Cat").val(),
        idPropiedad: $("#txtIdTipoPropAPD_Cat").val(),
        idReservorio: $("#txtIdTipoResAPD_Cat").val(),
        idPiscina: $("#txtIdPiscinaAPD_Cat").val(),
        idMatConst: $("#txtIdMatConstAPD_Cat").val(),
        idColector: $("#txtIdTipoColDesAPD_Cat").val(),
        numPisos: $("#txtNumPisosAPD_Cat").val(),
        numHabitantes: $("#txtNumHabitantesAPD_Cat").val(),
        areaLote: $("#txtAreaAPD_Cat").val(),
        frentera: $("#txtFrenteraAPD_Cat").val(),
        areaConst: $("#txtAreaConstAPD_Cat").val(),
        idProvincia: $("#txtIdProvinciaDirAPD_Cat").val(),
        idDistrito: $("#txtIdDistritoDirAPD_Cat").val(),
        idTipoHuertoJardinT: $("#txtIdTipoHuertoJardinAPD_Cat").val(),
        flagTienePista: ($("#txtIdFlagPistaAPD_Cat").val() === "1" ? true : ($("#txtIdFlagPistaAPD_Cat").val() === "2" ? false : null)),
        idMaterialPistaT: $("#txtIdMaterialPistaAPD_Cat").val(),
        flagTieneVereda: ($("#txtIdFlagVeredaAPD_Cat").val() === "1" ? true : ($("#txtIdFlagVeredaAPD_Cat").val() === "2" ? false : null)),
        flagHabitado: $("#chckFlagHabitadoAPD_Cat").is(":checked"),
        idZona: $("#txtIdZonaDirAPD_Cat").val(),
        idVia: $("#txtIdViaDirAPD_Cat").val(),
        mzn: $("#txtMznDirAPD_Cat").val(),
        lote: $("#txtLoteDirAPD_Cat").val(),
        numero: $("#txtNumDirAPD_Cat").val(),
        piso: $("#txtPisoDirAPD_Cat").val(),
        dep: $.trim($("#txtDepartamentoDirAPD_Cat").val()),
        referencia: $.trim($("#txtRefDirAPD_Cat").val()),
        dirConj: $.trim($("#txtDirConjAPD_Cat").val()),
        idTipoDoc: $.trim($("#txtIdTipoDocAPT_Cat").val()) == '' ? '0' : $("#txtIdTipoDocAPT_Cat").val(),
        idCliente: $("#txtDocAPT_Cat").val(), //----
        nombreTit: $.trim($("#txtIdTipoDocAPT_Cat").val()) == '2' ? $("#txtRazSocialAPT_Cat").val() : $("#txtNombresAPT_Cat").val(),
        apePaternoTit: $("#txtApePatAPT_Cat").val(),
        apeMaternoTit: $("#txtApeMatAPT_Cat").val(),
        idProvinciaTit: $("#txtIdProvinciaAPT_Cat").val(),
        idDistritoTit: $("#txtIdDistritoAPT_Cat").val(),
        isActClien: $("#chkAceptaCambioAPT_Cat").is(":checked"),
        /*DATOS CONEXIONES DEL PREDIO*/
        toDatosConexionesPredio: obtenerDatosConexionesPredioAPD_Cat()
    };
}
function actualizarPredioAPD_Cat() {
    var data = obtenerDataAPD_Cat();
    ajaxGeneral("actualizarPredioAP_Cat.htm", data, function () {
        $("#btnGuardarAPD_Cat").button('option', 'disabled', true);
        $("#btnCancelarAPD_Cat").button('option', 'disabled', true);
        adcoui("#btnAceptarDirAPD_Cat", false);
        adcoui("#btnBuscarClienteAPT_Cat", false);
        setMensaje("#mensajeAPD_Cat", "GUARDANDO PREDIO...", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            $("#mensajeAPD_Cat").html(msg);
            $("#btnGuardarAPD_Cat").button('option', 'disabled', false);
            $("#btnCancelarAPD_Cat").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajeAPD_Cat").html(msg);
            $("#btnGuardarAPD_Cat").button('option', 'disabled', false);
            $("#btnCancelarAPD_Cat").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajeAPD_Cat").html(msg);
            $("#btnGuardarAPD_Cat").button('option', 'disabled', false);
            $("#btnCancelarAPD_Cat").button('option', 'disabled', false);
        });

    }, function () {
    }, function () {
        adcoui("#btnAceptarDirAPD_Cat", true);
        adcoui("#btnBuscarClienteAPT_Cat", true);
    }, false);
}
function evento_change_chkAceptaCambioAPDT_Cat(flag, idTipoDocumentoT) {
    $("#chkAceptaCambioAPT_Cat").change(function () {
        if ($("#chkAceptaCambioAPT_Cat").is(":checked")) {
            $("#btnBuscarClienteAPT_Cat").button("option", "disabled", false);
            $(".clDocCliAPT").val("");
            $(".clDatCliAPT").val("");
            $(".clDocCliAPT").attr("disabled", false);
            $("#mensajeAPD_Cat").html("<span class='lbinfo2'>INGRESE EL N&Uacute;MERO DE PARA BUSCAR O INGRESAR EL TITULAR</span>");
            //$("#btnBuscarClienteAPT_Cat").click();
            $("#txtIdTipoDocAPT_Cat").focus();
        } else {
            $("#formAPT_Cat").get(0).reset();
            $(".clDocCliAPT").attr("disabled", true);
            $(".clDatCliAPT").attr("disabled", true);
            $("#btnBuscarClienteAPT_Cat").button("option", "disabled", true);
            $("#mensajeAPD_Cat").html("<span class='lbinfo2'>EL PREDIO MANTENDR\xC1 SU ACTUAL TITULAR</span>");
            if (flag) {
                asignarValorAC("#txtIdTipoDocAPT_Cat", "#txtDescTipoDocAPT_Cat", idTipoDocumentoT, function (tipoDoc) {
                    verificarTipoDocCliente(tipoDoc, "#txtDocAPT_Cat", "#rowPersonaNatural", "#rowPersonaJuridica");
                });
            }
        }
    });
}
function cargar_ClienteAP_Cat(predioTitular, listaTipoDocSolicitante) {
    cargaDatosCliente(listaTipoDocSolicitante, "#txtIdTipoDocAPT_Cat", "#txtDescTipoDocAPT_Cat", "#txtDocAPT_Cat", "#btnBuscarClienteAPT_Cat", "#mensajeAPD_Cat", ".clDocCliAPT", ".clDatCliAPT",
            function () {
            },
            function (cliente, tipoDoc) {
                var dir = cliente.to_ClienteDireccion;
                $("#txtTelCellAPT_Cat").val(cliente.celularCliente);
                $("#txtTelFijoAPT_Cat").val(cliente.telefonoCliente);
                if (tipoDoc == 2) {
                    $("#txtRazSocialAPT_Cat").val(cliente.nombreCliente);
                } else {
                    $("#txtNombresAPT_Cat").val(cliente.nombreCliente);
                    $("#txtApePatAPT_Cat").val(cliente.apellidoPaterno);
                    $("#txtApeMatAPT_Cat").val(cliente.apellidoMaterno);
                }
                $("#txtIdProvinciaAPT_Cat").val(dir.idProvincia);
                $("#txtDescProvinciaAPT_Cat").val(dir.descProvincia);
                $("#txtIdDistritoAPT_Cat").val(dir.idDistrito);
                $("#txtDescDistritoAPT_Cat").val(dir.descDistrito);
            },
            function (tipoDoc) {
                $("#btnAceptarDirAPT_Cat").button("option", "disabled", false);
                var estado = tipoDoc == 2;
                $("#txtNombresAPT_Cat").attr("disabled", estado);
                $("#txtApePatAPT_Cat").attr("disabled", estado);
                $("#txtApeMatAPT_Cat").attr("disabled", estado);
                $("#txtRazSocialAPT_Cat").attr("disabled", !estado);
                if (estado) {
                    $("#txtRazSocialAPT_Cat").focus();
                } else {
                    $("#txtNombresAPT_Cat").focus();
                }
                $("#mensajeAPD_Cat").append("<span class='lbFracaso'>, REGISTRE UN NUEVO TITULAR</span>");
            }, "#rowPersonaNatural", "#rowPersonaJuridica"
            );
    var miPredioTitular = JSON.parse(predioTitular);
    if ((miPredioTitular != null && miPredioTitular != "") && miPredioTitular.idTipoDocumentoT != "") {
        asignarValorAC("#txtIdTipoDocAPT_Cat", "#txtDescTipoDocAPT_Cat", miPredioTitular.idTipoDocumentoT, function (tipoDoc) {
            verificarTipoDocCliente(tipoDoc, "#txtDocAPT_Cat", "#rowPersonaNatural", "#rowPersonaJuridica");
        });
    }
}

function llenarDatosComplementariosPredio(toPredio) {
    var esConexionMasiva = (toPredio.idCorrProyectoCoagua > 0)
            || (toPredio.idCorrProyectoCodesa > 0);
    var idProyectoAgua = (toPredio.idCorrProyectoCoagua > 0) ? toPredio.idCorrProyectoCoagua : "";
    var idProyectoDesague = (toPredio.idCorrProyectoCodesa > 0) ? toPredio.idCorrProyectoCodesa : "";
    mdch("#chkFlagEsConexionMasivaAPD_Cat", esConexionMasiva);
    if (esConexionMasiva) {
        asignarValorAC("#txtIdCorrProyectoConexionAPD_Cat", "#txtDescCorrProyectoConexionAPD_Cat", isNotVacio(idProyectoAgua) ? idProyectoAgua : idProyectoDesague, function (idProyecto) {
            seleccionarProyectoConexionAPD_Cat(idProyecto);
        });
    } else {
        habilitarComponentesDatosComplementariosAPD_Cat(false);
    }
}

function cargarProyectoConexionesAPD_Cat() {
    cargaDataAutoComp(datosAPD_Cat.listTOProyectoConexiones, "#txtIdCorrProyectoConexionAPD_Cat", "#txtDescCorrProyectoConexionAPD_Cat", "#txtIdCorrProyectoConexionFAPD_Cat", function (idProyecto) {
        limpiarComponentesServicioFaltanteAPD_Cat();
        seleccionarProyectoConexionAPD_Cat(idProyecto);
    }, null, null, function () {
        obtenerProyectoConexionesAPD_Cat();
        cargarProyectoConexionesAPD_Cat();
    });
    cargaDataAutoComp(datosAPD_Cat.listTOProyectoConexiones, "#txtIdCorrProyectoConexionFAPD_Cat", "#txtDescCorrProyectoConexionFAPD_Cat", "#btnGuardarAPD_Cat", function (idProyecto) {
        seleccionarProyectoConexionSFAPD_Cat(idProyecto);
    }, null, null, function () {
        obtenerProyectoConexionesAPD_Cat();
        cargarProyectoConexionesAPD_Cat();
    });
}

function seleccionarProyectoConexionAPD_Cat(idProyecto) {
    var listProyectos = datosAPD_Cat.listProyectoConexiones;
    for (var i in listProyectos) {
        if (idProyecto.toString() === listProyectos[i].idCorrProyectoConexiones.toString()) {
            var idServicio = listProyectos[i].idTipoServicioT.toString();
            var servicio = "", servicioFaltante = "";
            asignarValorAC("#txtIdServicioAPD_Cat", "#txtDescServicioAPD_Cat", idServicio);
            asignarValorAC("#txtIdOrigenConexionAPD_Cat", "#txtDescOrigenConexionAPD_Cat", listProyectos[i].idOrigenConexionFisicaT);
            if (idServicio !== TIPOSERVICIO.AGUA_DESAGUE) {
                servicio = idServicio === TIPOSERVICIO.AGUA ? 'AGUA' : 'DESAG\xDCE';
                servicioFaltante = idServicio === TIPOSERVICIO.AGUA ? 'DESAG\xDCE' : 'AGUA';
                mostrarServicioFaltanteAPD_Cat(true, servicio, servicioFaltante);
            } else {
                $(".tdServicioFaltanteAPD_Cat").hide();
                $("label[for=txtIdOrigenConexionAPD_Cat]").html("(*) ORIG. CONEX. F\xCDSICA");
            }
            break;
        }
    }
}

function seleccionarProyectoConexionSFAPD_Cat(idProyecto) {
    var listProyectos = datosAPD_Cat.listProyectoConexiones;
    for (var i in listProyectos) {
        if (idProyecto.toString() === listProyectos[i].idCorrProyectoConexiones.toString()) {
            var idProyectoMasivo = $("#txtIdCorrProyectoConexionAPD_Cat").val();
            var idServicioFaltante = $("#txtIdServicioAPD_Cat").val() === TIPOSERVICIO.AGUA ? TIPOSERVICIO.DESAGUE : TIPOSERVICIO.AGUA;
            if (idProyectoMasivo !== null && idProyectoMasivo !== undefined) {
                if (idProyectoMasivo !== idProyecto) {
                    if (idServicioFaltante.toString() === listProyectos[i].idTipoServicioT.toString()) {
                        asignarValorAC("#txtIdServicioFAPD_Cat", "#txtDescServicioFAPD_Cat", listProyectos[i].idTipoServicioT);
                        asignarValorAC("#txtIdOrigenConexionFAPD_Cat", "#txtDescOrigenConexionFAPD_Cat", listProyectos[i].idOrigenConexionFisicaT);
                    } else {
                        setMensaje("#mensajeAPD_Cat", "ERROR: EL PROYECTO NO OTORGA EL SERVICIO FALTANTE", MSG.FRACASO);
                        limpiarComponentesServicioFaltanteAPD_Cat();
                    }
                } else {
                    setMensaje("#mensajeAPD_Cat", "ERROR: NO PUEDE ESCOGER EL MISMO PROYECTO", MSG.FRACASO);
                    limpiarComponentesServicioFaltanteAPD_Cat();
                }
            } else {
                $(".tdServicioFaltanteAPD_Cat").hide();
                $("label[for=txtIdOrigenConexionAPD_Cat]").html("(*) ORIG. CONEX. F\xCDSICA");
            }
            break;
        }
    }
}

function mostrarServicioFaltanteAPD_Cat(modo, servicio, servicioFaltante) {
    servicio = (servicio !== null && servicio !== undefined) ? servicio : "";
    $("label[for=txtIdOrigenConexionAPD_Cat]").html("(*) ORIG CONEX " + servicio);
    if (modo) {
        $("#lblServicioFaltanteAPD_Cat").html("DATOS DEL SERVICIO FALTANTE: " + servicioFaltante);
        $("label[for=txtIdOrigenConexionFAPD_Cat]").html("(*) ORIG CONEX " + servicioFaltante);
        adco("#txtIdCorrProyectoConexionFAPD_Cat", true);
        radco("#txtIdCorrProyectoConexionFAPD_Cat", false);
        $("#txtIdCorrProyectoConexionFAPD_Cat").focus();
        $(".tdServicioFaltanteAPD_Cat").show();
    } else {
        $(".tdServicioFaltanteAPD_Cat").hide();
    }
}

function obtenerProyectoConexionesAPD_Cat() {
    ajaxGeneral("obtenerProyectoConexionesByProvinciaDistrito.htm", {
        idProvincia: $("#txtHProvinciaAPD_Cat").val(),
        idDistrito: $("#txtHDistritoAPD_Cat").val()
    }, function () {
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    datosAPD_Cat.listTOProyectoConexiones = getListaTOProyectoConexiones(eval(data));
                    datosAPD_Cat.listProyectoConexiones = eval(data);
                },
                function (mensaje) {
                }, function (mensaje) {
        });
    }, function () {
    }, function () {
    }, false);
}

function limpiarComponentesServicioFaltanteAPD_Cat() {
    asignarValorAC("#txtIdCorrProyectoConexionFAPD_Cat", "#txtDescCorrProyectoConexionFAPD_Cat", '');
    asignarValorAC("#txtIdServicioFAPD_Cat", "#txtDescServicioFAPD_Cat", "");
    asignarValorAC("#txtIdOrigenConexionFAPD_Cat", "#txtDescOrigenConexionFAPD_Cat", "");
}

function obtenerDatosConexionesPredioAPD_Cat() {
    var toDatosComplementariosPredio = {};
    if (valch("#chkFlagEsConexionMasivaAPD_Cat")) {
        var idServicio1 = $("#txtIdServicioAPD_Cat").val();
        switch (idServicio1) {
            case TIPOSERVICIO.AGUA_DESAGUE:
                toDatosComplementariosPredio.flagConexionAgua = true;
                toDatosComplementariosPredio.flagConexionDesague = true;
                toDatosComplementariosPredio.idOrigenCoaguaFisicaT = $("#txtIdOrigenConexionAPD_Cat").val();
                toDatosComplementariosPredio.idOrigenCodesaFisicaT = $("#txtIdOrigenConexionAPD_Cat").val();
                toDatosComplementariosPredio.idCorrProyectoCoagua = $("#txtIdCorrProyectoConexionAPD_Cat").val();
                toDatosComplementariosPredio.idCorrProyectoCodesa = $("#txtIdCorrProyectoConexionAPD_Cat").val();
                break;
            case TIPOSERVICIO.AGUA:
                var idProyectoCodesa = $("#txtIdCorrProyectoConexionFAPD_Cat").val().trim();
                toDatosComplementariosPredio.flagConexionAgua = true;
                toDatosComplementariosPredio.idOrigenCoaguaFisicaT = $("#txtIdOrigenConexionAPD_Cat").val();
                toDatosComplementariosPredio.idCorrProyectoCoagua = $("#txtIdCorrProyectoConexionAPD_Cat").val();
                toDatosComplementariosPredio.flagConexionDesague = false;
                if (idProyectoCodesa !== null && idProyectoCodesa !== undefined && isNotVacio(idProyectoCodesa)) {
                    toDatosComplementariosPredio.flagConexionDesague = true;
                    toDatosComplementariosPredio.idOrigenCodesaFisicaT = $("#txtIdOrigenConexionFAPD_Cat").val();
                    toDatosComplementariosPredio.idCorrProyectoCodesa = $("#txtIdCorrProyectoConexionFAPD_Cat").val();
                }
                break;
            case TIPOSERVICIO.DESAGUE:
                var idProyectoCoagua = $("#txtIdCorrProyectoConexionFAPD_Cat").val().trim();
                toDatosComplementariosPredio.flagConexionDesague = true;
                toDatosComplementariosPredio.idOrigenCodesaFisicaT = $("#txtIdOrigenConexionAPD_Cat").val();
                toDatosComplementariosPredio.idCorrProyectoCodesa = $("#txtIdCorrProyectoConexionAPD_Cat").val();
                toDatosComplementariosPredio.flagConexionAgua = false;
                if (idProyectoCoagua !== null && idProyectoCoagua !== undefined && isNotVacio(idProyectoCoagua)) {
                    toDatosComplementariosPredio.flagConexionAgua = true;
                    toDatosComplementariosPredio.idOrigenCoaguaFisicaT = $("#txtIdOrigenConexionFAPD_Cat").val();
                    toDatosComplementariosPredio.idCorrProyectoCoagua = $("#txtIdCorrProyectoConexionFAPD_Cat").val();
                }
                break;
        }
    }
    return JSON.stringify(toDatosComplementariosPredio);
}

function evaluarCamposDatosConexionMasivaAPD_Cat() {
    var compCM = [
        {
            id: "#txtIdCorrProyectoConexionAPD_Cat",
            descripcion: "PROYECTO_DE_CONEXI\xD3N"
        },
        {
            id: "#txtIdServicioAPD_Cat",
            descripcion: "SERVICIO"
        },
        {
            id: "#txtIdOrigenConexionAPD_Cat",
            descripcion: "ORIGEN_CONEXI\xD3N_F\xCDSICA"
        }
    ];
    return compCM;
}