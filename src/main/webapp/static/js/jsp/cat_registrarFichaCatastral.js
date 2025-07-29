function inicializarRegistrarFichaCatastral() {
    fichaConSuministroRFC_Cat = $("#txtHNumInscripcionRFC_Cat").val() != '';
    crearComponentesRFC_Cat();
    asignarEventosRFC_Cat();
    iniciarRFC_Cat();
}

function crearComponentesRFC_Cat() {
    $("#btnRegresarRFC_Cat").button();
    estilizaBoton("#btnRegresarRFC_Cat", BTN.ATRAS_REGRESAR);
    $("#btnGuardarRFC_Cat").button();
    estilizaBoton("#btnGuardarRFC_Cat", BTN.GUARDAR);
    $("#btnImprimirRFC_Cat").button();
    estilizaBoton("#btnImprimirRFC_Cat", BTN.IMPRIMIR);
    $("#btnBuscarTitularRFCC_Cat").button();
    estilizaBoton("#btnBuscarTitularRFCC_Cat", BTN.NUEVO);
    $("#btnAceptarDireccionRFCD_Cat").button();
    estilizaBoton("#btnAceptarDireccionRFCD_Cat", BTN.ACEPTAR);
    $('#tabsFichaCatastralRFC_Cat').crearTabs();
    $('#btnAgregarNuevaUU_RFCUU_Cat').button();
    estilizaBoton("#btnAgregarNuevaUU_RFCUU_Cat", BTN.NUEVO);
    $('.btnEliminarUU_RFCUU_Cat').button();
    cargaDataAutoComp(listasTORFC_Cat.listaTipoResponsable, "#txtIdTipoResponsableRFCC_Cat", "#txtDescTipoResponsableRFCC_Cat", "#txtEmailClienteRFCC_Cat", null, null, "3010");
    cargaDataAutoComp(listasTORFC_Cat.listaTipoResponsable, "#txtIdTipoRespEntrevistadoRFCComp_Cat", "#txtDescTipoRespEntrevistadoRFCComp_Cat", "#txtNombreEntrevistadoRFCComp_Cat", null, null, "3010");
    var listaTiposDocumentos = [
        {
            id: "1",
            descripcion: "DNI"
        }, {
            id: "3",
            descripcion: "CARNET EXTRANJERIA"
        }];
    cargaDataAutoComp(listaTiposDocumentos, "#txtIdTipoDocEntrevistadoRFCComp_Cat", "#txtDescTipoDocEntrevistadoRFCComp_Cat", "#txtDocEntrevistadoRFCComp_Cat", function (id) {
        setMaxLengthToTextNumDoc("#txtIdTipoDocEntrevistadoRFCComp_Cat", "#txtDocEntrevistadoRFCComp_Cat");
    }, null, "3007");
    cargaDatosCliente(listasTORFC_Cat.listaTipoDoc, "#txtIdTipoDocTitularRFCC_Cat", "#txtDescTipoDocTitularRFCC_Cat", "#txtDocTitularRFCC_Cat", "#btnBuscarTitularRFCC_Cat",
            "#mensajeRFC_Cat", ".rstTitularBusqRFCC_Cat", ".rstTitularRFCC_Cat", function () {
                //carga
                adCorregirDatosCliente(false);
                asignarValorAC("#txtIdTipoDocTitularRFCC_Cat", "#txtDescTipoDocTitularRFCC_Cat", $("#txtIdTipoDocTitularRFCC_Cat").val());
            }, function (cliente, tipoDoc) {
        //exito busq
        $("#txtTelefonoTitularRFCC_Cat").val(cliente.telefonoCliente);
        $("#txtCelularTitularRFCC_Cat").val(cliente.celularCliente);
        $("#txtEmailClienteRFCC_Cat").val(cliente.emailCliente);
        asignarValorAC("#txtIdTipoResponsableRFCC_Cat", "#txtDescTipoResponsableRFCC_Cat", TIPO_RESPONSABLE.PROPIETARIO);
        if (tipoDoc === TIPO_DOCUMENTO.RUC) {
            $("#txtRazSocialTitularRFCC_Cat").val(cliente.nombreCliente);
        } else {
            $("#txtNombreTitularRFCC_Cat").val(cliente.nombreCliente);
            $("#txtApPaternoTitularRFCC_Cat").val(cliente.apellidoPaterno);
            $("#txtApMaternoTitularRFCC_Cat").val(cliente.apellidoMaterno);
        }
        adCorregirDatosCliente(true);
        $("#txtTelefonoTitularRFCC_Cat").focus();
    }, function (tipoDoc) {
        //fracaso busq
        $("#txtTelefonoTitularRFCC_Cat").val("");
        $("#txtCelularTitularRFCC_Cat").val("");
        $("#txtEmailClienteRFCC_Cat").val("");
        asignarValorAC("#txtIdTipoResponsableRFCC_Cat", "#txtDescTipoResponsableRFCC_Cat", "");
        if (tipoDoc === TIPO_DOCUMENTO.RUC) {
            $("#txtRazSocialTitularRFCC_Cat").focus();
        } else {
            $("#txtNombreTitularRFCC_Cat").focus();
        }
    }, ".trClienteNaturalRFCC_Cat", ".trClienteRUCRFCC_Cat");
    cargaDataAutoComp(listasTORFC_Cat.listaEstadoPredio, "#txtIdEstadoPredioRFCP_Cat", "#txtDescEstadoPredioRFCP_Cat", "#txtIdTipoPropiedadRFCP_Cat", function (id) {
        if (id == 4 && ($("#hddIdEstadoPredioRFCP_Cat").val() != id)) {
            $("#txtIdEstadoPredioRFCP_Cat").val("");
            $("#txtDescEstadoPredioRFCP_Cat").val("");
            setMensaje("#mensajeRFC_Cat", "NO SE ACEPTA SELECCIONAR ANULADO", MSG.FRACASO);
        } else {
            setMensaje("#mensajeRFC_Cat", "COMPLETE LOS DATOS DE LA FICHA CATASTRAL", MSG.INFO);
        }
    }, null, "3002");
//    cargaDataAutoComp(listasTORFC_Cat.listaTipoConstruccionPredio, "#txtIdTipoConstRFCP_Cat", "#txtDescTipoConstRFCP_Cat", "#txtIdMatConstRFCP_Cat", null, null, "3016");
    cargaDataAutoComp(listasTORFC_Cat.listaTipoPropiedad, "#txtIdTipoPropiedadRFCP_Cat", "#txtDescTipoPropiedadRFCP_Cat", "#txtIdSituacionPredioRFCP_Cat", null, null, "3008");
    cargaDataAutoComp(listasTORFC_Cat.listaSituacionPredio, "#txtIdSituacionPredioRFCP_Cat", "#txtDescSituacionPredioRFCP_Cat", "#txtIdMatConstRFCP_Cat", null, null, "9058");
    cargaDataAutoComp(listasTORFC_Cat.listaTipoMaterialConstruccionPredio, "#txtIdMatConstRFCP_Cat", "#txtDescMatConstRFCP_Cat", "#txtIdTipoResRFCP_Cat", null, null, "3009");
    cargaDataAutoComp(listasTORFC_Cat.listaTipoReservorioPredio, "#txtIdTipoResRFCP_Cat", "#txtDescTipoResRFCP_Cat", "#txtIdTipoAbastecimientoRFCP_Cat", null, null, "3018");
    cargaDataAutoComp(listasTORFC_Cat.listaTipoAbastecimientoAgua, "#txtIdTipoAbastecimientoRFCP_Cat", "#txtDescTipoAbastecimientoRFCP_Cat", "#txtIdTipoAlcantarilladoRFCP_Cat", null, null, "3012");
    cargaDataAutoComp(listasTORFC_Cat.listaTipoAlcantarillado, "#txtIdTipoAlcantarilladoRFCP_Cat", "#txtDescTipoAlcantarilladoRFCP_Cat", "#txtIdTipoHuertoJardinRFCP_Cat", null, null, "3019");
    cargaDataAutoComp(listasTORFC_Cat.listaTipoHuertoJardin, "#txtIdTipoHuertoJardinRFCP_Cat", "#txtDescTipoHuertoJardinRFCP_Cat", "#txtNumHabitantesRFCP_Cat", null, null, "9059");
//    cargaDataAutoComp(listasTORFC_Cat.listaTipoPiscinaPredio, "#txtIdPiscinaRFCP_Cat", "#txtDescPiscinaRFCP_Cat", "#txtNumHabitantesRFCP_Cat", null, null, "3017");
    cargaDataAutoComp(listasTORFC_Cat.listaTipoSuministro, "#txtIdTipoSuministroRFCP_Cat", "#txtDescTipoSuministroRFCP_Cat", "#txtIdTipoServicioRFCP_Cat", null, null, "3005");
    cargaDataAutoComp(listasTORFC_Cat.listaTipoServicio, "#txtIdTipoServicioRFCP_Cat", "#txtDescTipoServicioRFCP_Cat", "#txtIdCategoriaPrincipalRFCP_Cat", null, null, "3006");
    cargaDataAutoComp(listasTORFC_Cat.listaCategoriasAto, "#txtIdCategoriaPrincipalRFCP_Cat", "#txtDescCategoriaPrincipalRFCP_Cat", "#btnAgregarNuevaUU_RFCUU_Cat");
    cargaDataAutoCompConTipo(listasTORFC_Cat.listaZonas, "#txtNumZonaDirRFCD_Cat", "#txtDescZonaDirRFCD_Cat", "#txtTipoZonaDirRFCD_Cat", "#txtNumViaDirRFCD_Cat", 2, null, function () {
        if (fichaConSuministroRFC_Cat) {
            obtenerZonas($("#txtProvinciaPredioRFCI_Cat").val(), $("#txtDistritoPredioRFCI_Cat").val(), "#txtNumZonaDirRFCD_Cat", "#txtTipoZonaDirRFCD_Cat", "#txtDescZonaDirRFCD_Cat", "#txtNumViaDirRFCD_Cat", false);
        } else {
            obtenerZonas($("#txtNuevoProvinciaPredioRFCI_Cat").val(), $("#txtNuevoDistritoPredioRFCI_Cat").val(), "#txtNumZonaDirRFCD_Cat", "#txtTipoZonaDirRFCD_Cat", "#txtDescZonaDirRFCD_Cat", "#txtNumViaDirRFCD_Cat", false);
        }
    });
    cargaDataAutoCompConTipo(listasTORFC_Cat.listaVias, "#txtNumViaDirRFCD_Cat", "#txtDescViaDirRFCD_Cat", "#txtTipoViaDirRFCD_Cat", "#txtMznDirRFCD_Cat", 3, null, function () {
        if (fichaConSuministroRFC_Cat) {
            obtenerVias($("#txtProvinciaPredioRFCI_Cat").val(), $("#txtDistritoPredioRFCI_Cat").val(), "#txtNumViaDirRFCD_Cat", "#txtTipoViaDirRFCD_Cat", "#txtDescViaDirRFCD_Cat", "#txtMznDirRFCD_Cat", false);
        } else {
            obtenerVias($("#txtNuevoProvinciaPredioRFCI_Cat").val(), $("#txtNuevoDistritoPredioRFCI_Cat").val(), "#txtNumViaDirRFCD_Cat", "#txtTipoViaDirRFCD_Cat", "#txtDescViaDirRFCD_Cat", "#txtMznDirRFCD_Cat", false);
        }
    });
    cargaDataListAuto(listasTORFC_Cat.listaManzanaMunicipal, "#datalistManzanasMuniRFCD_Cat", "#txtMznDirRFCD_Cat", "#txtLoteDirRFCD_Cat", "8054", function () {});
    cargaDataAutoComp(listasTORFC_Cat.listaDiametroMedidor, "#txtIdDiametroMedidorRFCM_Cat", "#txtDescDiametroMedidorRFCM_Cat", "#txtIdEstadoMedidorRFCM_Cat", null, null, "101");
    cargaDataAutoComp(listasTORFC_Cat.listaEstadoMedidor, "#txtIdEstadoMedidorRFCM_Cat", "#txtDescEstadoMedidorRFCM_Cat", "#txtIdLlavesPasoMedidorRFCM_Cat", null, null, "9005");
    cargaDataAutoComp(listasTORFC_Cat.listaMarcaMedidor, "#txtIdMarcaMedidorRFCM_Cat", "#txtDescMarcaMedidorRFCM_Cat", "#txtIdLlavesPasoMedidorRFCM_Cat");
    cargaDataAutoComp(listasTORFC_Cat.listaLlavesPasoMedidor, "#txtIdLlavesPasoMedidorRFCM_Cat", "#txtDescLlavesPasoMedidorRFCM_Cat", "#txtLecturaMedidorRFCM_Cat", null, null, "121");
    cargaDataAutoComp(listasTORFC_Cat.listaSeguridadMedidor, "#txtIdSeguridadMedidorRFCM_Cat", "#txtDescSeguridadMedidorRFCM_Cat", "#txtIdPosicionMedidorRFCM_Cat", null, null, "122");
    cargaDataAutoComp(listasTORFC_Cat.listaPosicionMedidor, "#txtIdPosicionMedidorRFCM_Cat", "#txtDescPosicionMedidorRFCM_Cat", "#txtIdMarcaMedidorRFCM_Cat", null, null, "9060");
    cargaDataAutoComp(listasTORFC_Cat.listaSituacionConAgua, "#txtIdSituacionCARFCM_Cat", "#txtDescSituacionCARFCM_Cat", "#txtIdSituacionCajaCARFCM_Cat", null, null, "3003");
    cargaDataAutoComp(listasTORFC_Cat.listaSituacionCajaAgua, "#txtIdSituacionCajaCARFCM_Cat", "#txtDescSituacionCajaCARFCM_Cat", "#txtIdUbicacionCajaCARFCM_Cat", null, null, "9063");
    cargaDataAutoComp(listasTORFC_Cat.listaEstadoCajaAgua, "#txtIdEstadoConservacionCajaCARFCM_Cat", "#txtDescEstadoConservacionCajaCARFCM_Cat", "#txtIdExistenFugasCARFCM_Cat", null, null, "3040");
    cargaDataAutoComp(listasTORFC_Cat.listaDiametroConAgua, "#txtIdDiametroCARFCM_Cat", "#txtDescDiametroCARFCM_Cat", "#txtIdMarcoTapaCARFCM_Cat", null, null, "3015");
    cargaDataAutoComp(listasTORFC_Cat.listaMaterialConagua, "#txtIdMaterialConexCARFCM_Cat", "#txtDescMaterialConexCARFCM_Cat", "#txtIdEstadoConservacionCajaCARFCM_Cat", null, null, "3011");
    cargaDataAutoComp(listasTORFC_Cat.listaMarcoTapaConAgua, "#txtIdMarcoTapaCARFCM_Cat", "#txtDescMarcoTapaCARFCM_Cat", "#txtIdMaterialCajaCARFCM_Cat", function(idSeleccionado){
        if (idSeleccionado === '2') {
            asignarValorAC("#txtIdMaterialCajaCARFCM_Cat", "#txtDescMaterialCajaCARFCM_Cat", "");
            asignarValorAC("#txtIdMaterialMarcoTapaCARFCM_Cat", "#txtDescMaterialMarcoTapaCARFCM_Cat", "");
            asignarValorAC("#txtIdEstadoMarcoTapaCARFCM_Cat", "#txtDescEstadoMarcoTapaCARFCM_Cat", "");
            asignarValorAC("#txtIdEstadoConservacionCajaCARFCM_Cat", "#txtDescEstadoConservacionCajaCARFCM_Cat", "");
            $("#txtIdMaterialConexCARFCM_Cat").focus();
        }
        adco("#txtIdMaterialCajaCARFCM_Cat", (idSeleccionado !== '2'));
        adco("#txtIdMaterialMarcoTapaCARFCM_Cat", (idSeleccionado !== '2'));
        adco("#txtIdEstadoMarcoTapaCARFCM_Cat", (idSeleccionado !== '2'));
        adco("#txtIdEstadoConservacionCajaCARFCM_Cat", (idSeleccionado !== '2'));
    }, null, "3037");
    cargaDataAutoComp(listasTORFC_Cat.listaUbicacionConCajaAgua, "#txtIdUbicacionCajaCARFCM_Cat", "#txtDescUbicacionCajaCARFCM_Cat", "#txtIdDiametroCARFCM_Cat", null, null, "3026");
    cargaDataAutoComp(listasTORFC_Cat.listaMaterialCajaConAgua, "#txtIdMaterialCajaCARFCM_Cat", "#txtDescMaterialCajaCARFCM_Cat", "#txtIdMaterialMarcoTapaCARFCM_Cat", null, null, "3024");
    cargaDataAutoComp(listasTORFC_Cat.listaMaterialesMarcoTapaConAgua, "#txtIdMaterialMarcoTapaCARFCM_Cat", "#txtDescMaterialMarcoTapaCARFCM_Cat", "#txtIdEstadoMarcoTapaCARFCM_Cat", null, null, "3045");
    cargaDataAutoComp(listasTORFC_Cat.listaEstadoMarcoTapaConAgua, "#txtIdEstadoMarcoTapaCARFCM_Cat", "#txtDescEstadoMarcoTapaCARFCM_Cat", "#txtIdMaterialConexCARFCM_Cat", null, null, "3046");
    cargaDataAutoComp(listasTORFC_Cat.listaExistenFugasConAgua, "#txtIdExistenFugasCARFCM_Cat", "#txtDescExistenFugasCARFCM_Cat", "#txtIdSituacionCDRFCM_Cat", null, null, "3047");
    cargaDataAutoComp(listasTORFC_Cat.listaNivelPresionConAgua, "#txtIdNivelPresionRFCComp_Cat", "#txtDescNivelPresionRFCComp_Cat", "#txtIdAguaConectadaInteriorRFCComp_Cat", null, null, "3048");
    cargaDataAutoComp(listasTORFC_Cat.listaSituacionConAgua, "#txtIdSituacionCDRFCM_Cat", "#txtDescSituacionCDRFCM_Cat", "#txtIdUbicacionCajaCDRFCM_Cat", null, null, "3003");
    cargaDataAutoComp(listasTORFC_Cat.listaDiametroConDesa, "#txtIdDiametroCDRFCM_Cat", "#txtDescDiametroCDRFCM_Cat", "#txtIdMarcoTapaCDRFCM_Cat", null, null, "3013");
    cargaDataAutoComp(listasTORFC_Cat.listaMarcoTapaConAgua, "#txtIdMarcoTapaCDRFCM_Cat", "#txtDescMarcoTapaCDRFCM_Cat", "#txtIdMaterialCajaCDRFCM_Cat", function (idSeleccionado) {
        if (idSeleccionado === '2') {
            asignarValorAC("#txtIdMaterialCajaCDRFCM_Cat", "#txtDescMaterialCajaCDRFCM_Cat", "");
            asignarValorAC("#txtIdMaterialTapaCDRFCM_Cat", "#txtDescMaterialTapaCDRFCM_Cat", "");
            asignarValorAC("#txtIdEstadoTapaCDRFCM_Cat", "#txtDescEstadoTapaCDRFCM_Cat", "");
            asignarValorAC("#txtIdEstadoCajaCDRFCM_Cat", "#txtDescEstadoCajaCDRFCM_Cat", "");
            $("#chckFlagAtoroFugasCDRFCM_Cat").focus();
        }
        adco("#txtIdMaterialCajaCDRFCM_Cat", (idSeleccionado !== '2'));
        adco("#txtIdMaterialTapaCDRFCM_Cat", (idSeleccionado !== '2'));
        adco("#txtIdEstadoTapaCDRFCM_Cat", (idSeleccionado !== '2'));
        adco("#txtIdEstadoCajaCDRFCM_Cat", (idSeleccionado !== '2'));
    }, null, "3037");
    cargaDataAutoComp(listasTORFC_Cat.listaUbicacionCajaConDesa, "#txtIdUbicacionCajaCDRFCM_Cat", "#txtDescUbicacionCajaCDRFCM_Cat", "#txtIdDiametroCDRFCM_Cat", null, null, "3027");
    cargaDataAutoComp(listasTORFC_Cat.listaMaterialCajaConDesa, "#txtIdMaterialCajaCDRFCM_Cat", "#txtDescMaterialCajaCDRFCM_Cat", "#txtIdMaterialTapaCDRFCM_Cat", null, null, "3025");
    cargaDataAutoComp(listasTORFC_Cat.listaMaterialTapaConDesa, "#txtIdMaterialTapaCDRFCM_Cat", "#txtDescMaterialTapaCDRFCM_Cat", "#txtIdEstadoTapaCDRFCM_Cat", null, null, "3049");
    cargaDataAutoComp(listasTORFC_Cat.listaEstadoTapaConDesa, "#txtIdEstadoTapaCDRFCM_Cat", "#txtDescEstadoTapaCDRFCM_Cat", "#txtIdEstadoCajaCDRFCM_Cat", null, null, "3050");
    cargaDataAutoComp(listasTORFC_Cat.listaEstadoCajaDesague, "#txtIdEstadoCajaCDRFCM_Cat", "#txtDescEstadoCajaCDRFCM_Cat", "#chckFlagAtoroFugasCDRFCM_Cat", null, null, "3041");
    cargaDataAutoComp(listasTORFC_Cat.listaEncuestadores, "#txtDniEncuestadorRFC_Cat", "#txtNombresEncuestadorRFC_Cat", "#txtFechaEncuestaRFC_Cat", null, null, null,
            function () {
                getListaEncuestador("#txtDniEncuestadorRFC_Cat", "#txtNombresEncuestadorRFC_Cat", "#txtFechaEncuestaRFC_Cat");
            }
    );
    cargaDataAutoComp(listasTORFC_Cat.listaSupervisores, "#txtDniSupervisorRFC_Cat", "#txtNombresSupervisorRFC_Cat", "#txtFechaSupervisionRFC_Cat", null, null, null, function () {
        getListaSupervisorEncuesta("#txtDniSupervisorRFC_Cat", "#txtNombresSupervisorRFC_Cat", "#txtFechaSupervisionRFC_Cat");
    });
    /*VMA*/
    cargaDataAutoComp(listasTORFC_Cat.listaCIIUFact, "#txtIdCiiuRFCVMA_Cat", "#txtDescCiiuRFCVMA_Cat", "#txtPrincipalesActividadesPredioRFCVMA_Cat", null, 3, null, function () {
        obtenerCIUU("#txtIdCiiuRFCVMA_Cat", "#txtDescCiiuRFCVMA_Cat", "#txtPrincipalesActividadesPredioRFCVMA_Cat");
    }, null);
    cargaDataAutoComp(listasTORFC_Cat.listaTipoLocalizacion, "#txtIdLocalTrampaGrasaRFCVMA_Cat", "#txtDescLocalTrampaGrasaRFCVMA_Cat", "#txtIdLocalPuntoMuestreoRFCVMA_Cat", null, null, "9061");
    cargaDataAutoComp(listasTORFC_Cat.listaTipoLocalizacion, "#txtIdLocalPuntoMuestreoRFCVMA_Cat", "#txtDescLocalPuntoMuestreoRFCVMA_Cat", "#txtIdCiiuRFCVMA_Cat", null, null, "9061");
    cargaDataAutoComp(listasTORFC_Cat.listaRespuestaBasica, "#txtIdPistaRFCComp_Cat", "#txtDescPistaRFCComp_Cat", "#txtIdMaterialPistaRFCComp_Cat", function (idSeleccionado) {
        if (idSeleccionado === '2') {
            $("#txtIdMaterialPistaRFCComp_Cat").val("");
            $("#txtDescMaterialPistaRFCComp_Cat").val("");
            $("#txtIdVeredaRFCComp_Cat").focus();
        }
        adco("#txtIdMaterialPistaRFCComp_Cat", (idSeleccionado === '1'));
    }, null, "9062");
    cargaDataAutoComp(listasTORFC_Cat.listaRespuestaBasica, "#txtIdVeredaRFCComp_Cat", "#txtDescVeredaRFCComp_Cat", "#txtIdPiscinaRFCComp_Cat", null, null, "9062");
    cargaDataAutoComp(listasTORFC_Cat.listaRespuestaBasica, "#txtIdPiscinaRFCComp_Cat", "#txtDescPiscinaRFCComp_Cat", "#txtIdNivelPresionRFCComp_Cat", null, null, "9062");
    cargaDataAutoComp(listasTORFC_Cat.listaRespuestaBasica, "#txtIdAguaConectadaInteriorRFCComp_Cat", "#txtDescAguaConectadaInteriorRFCComp_Cat", "#txtIdDesagueConectadaInteriorRFCComp_Cat", null, null, "9062");
    cargaDataAutoComp(listasTORFC_Cat.listaRespuestaBasica, "#txtIdDesagueConectadaInteriorRFCComp_Cat", "#txtDescDesagueConectadaInteriorRFCComp_Cat", "#txtIdCasaSirveNegocioRFCComp_Cat", null, null, "9062");
    cargaDataAutoComp(listasTORFC_Cat.listaRespuestaBasica, "#txtIdCasaSirveNegocioRFCComp_Cat", "#txtDescCasaSirveNegocioRFCComp_Cat", "#txtIdAreaNegocioPuntoAguaRFCComp_Cat", null, null, "9062");
    cargaDataAutoComp(listasTORFC_Cat.listaRespuestaBasica, "#txtIdAreaNegocioPuntoAguaRFCComp_Cat", "#txtDescAreaNegocioPuntoAguaRFCComp_Cat", "#txtIdTipoDocEntrevistadoRFCComp_Cat", null, null, "9062");
    cargaDataAutoComp(listasTORFC_Cat.listaTipoMaterialPista, "#txtIdMaterialPistaRFCComp_Cat", "#txtDescMaterialPistaRFCComp_Cat", "#txtIdVeredaRFCComp_Cat", null, null, "9064");
    cargaDataAutoComp(listasTORFC_Cat.listaTipoObservacion, "#txtIdTipoObservacionRFCI_Cat", "#txtDescTipoObservacionRFCI_Cat", "#txtNumInscripcionNuevoRFCI_Cat", function (idSeleccionado) {
        $("#txtNumInscripcionNuevoRFCI_Cat").val("");
        $("#txtNumInscripcionNuevoRFCI_Cat").hide();
         setMensaje("#mensajeRFC_Cat", "", MSG.INFO);
        switch (idSeleccionado) {
            case '1':
                if (fichaConSuministroRFC_Cat) {
                    $("#txtNumInscripcionNuevoRFCI_Cat").show();
                    $("#txtNumInscripcionNuevoRFCI_Cat").focus();
                    llenarCamposVaciosRFC_Cat();
                } else {
                    setMensaje("#mensajeRFC_Cat", "ESTA OBSERVACI\xD3N NO ESTA DISPONIBLE PARA AGREGAR FICHA SIN SUMINISTRO", MSG.FRACASO);
                    asignarValorAC("#txtIdTipoObservacionRFCI_Cat", "#txtDescTipoObservacionRFCI_Cat", '');
                }
                break;
            case '2':
                llenarCamposVaciosRFC_Cat();
                break;
            case '3':
                if (!fichaConSuministroRFC_Cat) {
                    llenarCamposVaciosRFC_Cat();
                    asignarValorAC("#txtIdEstadoPredioRFCP_Cat", "#txtDescEstadoPredioRFCP_Cat", '2');
                } else {
                    setMensaje("#mensajeRFC_Cat", "ESTA OBSERVACI\xD3N NO ESTA DISPONIBLE PARA AGREGAR FICHA A SUMINISTRO EXISTENTE", MSG.FRACASO);
                    asignarValorAC("#txtIdTipoObservacionRFCI_Cat", "#txtDescTipoObservacionRFCI_Cat", '');
                }
                break;
            default :
                console.log("TIPO DE OBSERVACION NO ESPECIFICADO");
        }
    }, null, "9065");
    crearTablaUnidadesUsoRFC_Cat();
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarRFC_Cat", null, function () {
        guardarFichaCatastralRFC_Cat();
    }, null, "\xBFEST\xC1 SEGURO DE GUARDAR LOS DATOS DE LA FICHA CATASTRAL\x3F");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaQuitarUURFC_Cat", null, function () {
        quitarUnidadUsoDeListaRFC_Cat();
    }, function () {
        numUnidadusoSeleccionadaRFC_Cat = 0;
    }, "\xBFEST\xC1 SEGURO DE QUITAR UNIDAD DE USO DE LA LISTA\x3F");
    crearDialogMensajeConfirmacion("#dialog-AsignarCategoriaNuevaUURFC_Cat", function () {
        $("#dialog-AsignarCategoriaNuevaUURFC_Cat").html("<p align='center'><span id='mensajeNuevaCategoriaRFC_Cat'></span><br><strong><span class='textUpper w80' style='font-size:9px'>SELECCIONE CATEGORIA DE UNIDAD DE USO QUE DESEA AGREGAR<br>" +
                "<div class='tdCent w100'><input type='text' id='txtIdCategoriaNuevaRFC_Cat' name='txtIdCategoriaNuevaRFC_Cat' class='w15 tdCent'>" +
                "<input type='text' id='txtDescCategoriaNuevaRFC_Cat' name='txtDescCategoriaNuevaRFC_Cat' class='w55 tdCent' readonly=''></div>" +
                "</span></strong></p>");
        $("#txtIdCategoriaNuevaRFC_Cat").focus();
        //CARGAMOS LISTA
        cargaDataAutoComp(listasTORFC_Cat.listaCategoriasAto, "#txtIdCategoriaNuevaRFC_Cat", "#txtDescCategoriaNuevaRFC_Cat", "#btnAsignarCategoriaNuevaUURFC_Cat_aceptar", function (idCategoria) {
            $("#btnAsignarCategoriaNuevaUURFC_Cat_aceptar").focus();
            idCategoriaNuevaRFC_Cat = idCategoria;
            descCategoriaNuevaRFC_Cat = $("#txtDescCategoriaNuevaRFC_Cat").val();
        });
    }, function () {//funcion aceptar
        agregarNuevaCategoriaUU_RFC_Cat();
    }, function () {//funcion cancelar
        idCategoriaNuevaRFC_Cat = "";
        descCategoriaNuevaRFC_Cat = "";
        $("#dialog-AsignarCategoriaNuevaUURFC_Cat").dialog('close');
    }, "", null, '180', "ACEPTAR", "CANCELAR", false, "SELECCCIONE CATEGOR\xCDA A AGREGAR");
    $("#txtFechaEncuestaRFC_Cat").datepicker({
        firstDay: 1,
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txtFechaSupervisionRFC_Cat").datepicker({
        firstDay: 1,
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txtFechaEncuestaRFC_Cat").mask("99/99/9999");
    $("#txtFechaSupervisionRFC_Cat").mask("99/99/9999");
    carga_Prov_Dist_Sec_Manz_Busca_RFC_Cat(listasTORFC_Cat.listaProvincias, listasTORFC_Cat.usuarioProvincia, listasTORFC_Cat.usuarioDistrito);
    $("#txtNumInscripcionNuevoRFCI_Cat").hide();
    
}

function carga_Prov_Dist_Sec_Manz_Busca_RFC_Cat(listaProvincias, usuarioProvincia, usuarioDistrito) {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtNuevoProvinciaPredioRFCI_Cat",
        descCompProvincia: "#txtNuevoDescProvRFI_Cat",
        idCompDistrito: "#txtNuevoDistritoPredioRFCI_Cat",
        descCompDistrito: "#txtNuevoDescDistRFI_Cat",
        idCompSiguiente: "#txtNuevoSectorPredioRFCI_Cat",
        funcionDistrito: funcionAutoCompDistrito_Sec_Manz_Busca_RFC_Cat
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}

function funcionAutoCompDistrito_Sec_Manz_Busca_RFC_Cat(idProvincia) {
    return function (idDistrito) {
        obtenerSectorComercial(idProvincia, idDistrito, "#txtNuevoSectorPredioRFCI_Cat", "#txtDescSectRFI_Cat", "#txtNuevoManzanaPredioRFCI_Cat", function (idSectorComercial) {
            obtenerManzanas(idProvincia, idDistrito, idSectorComercial, "#txtNuevoManzanaPredioRFCI_Cat", "#txtNuevoDescMzaRFI_Cat", "#txtNuevoLotePredioRFCI_Cat", null, true);
        }, false);
        //Habilitamos Registro de Direccion de Predio
        if ($("#txtNuevoProvinciaPredioRFCI_Cat").val() != "" && $("#txtNuevoDistritoPredioRFCI_Cat").val() != "") {
            dhTabs("#tabsFichaCatastralRFC_Cat", []);
            setMensaje("#mensajeRFC_Cat", "INGRESE LOS DATOS OBLIGATORIOS", MSG.INFO);
        } else {//actualizar zonas y vias y limpiar campos llenados
            setMensaje("#mensajeRFC_Cat", "DEBE SELECCIONAR PROVINCIA Y DISTRITO COMO M\xCDNIMO", MSG.FRACASO);
            $("#txtNuevoProvinciaPredioRFCI_Cat").focus();
            dhTabs("#tabsFichaCatastralRFC_Cat", [2]);
        }
//Cargamos las zonas y vias
        $("#txtNuevoSectorPredioRFCI_Cat").val("");
        $("#txtNuevoManzanaPredioRFCI_Cat").val("");
        $("#txtNuevoLotePredioRFCI_Cat").val("");
        $("#txtNuevoSubLotePredioRFCI_Cat").val("");
        if (fichaConSuministroRFC_Cat) {
//$("#txtProvDistRFCI_Cat").val($("#txtDescProvRFI_Cat").val() + " - " + $("#txtDescDistRFI_Cat").val());
            obtenerZonas($("#txtProvinciaPredioRFCI_Cat").val(), $("#txtDistritoPredioRFCI_Cat").val(), "#txtNumZonaDirRFCD_Cat", "#txtTipoZonaDirRFCD_Cat", "#txtDescZonaDirRFCD_Cat", "#txtNumViaDirRFCD_Cat", false);
            obtenerVias($("#txtProvinciaPredioRFCI_Cat").val(), $("#txtDistritoPredioRFCI_Cat").val(), "#txtNumViaDirRFCD_Cat", "#txtTipoViaDirRFCD_Cat", "#txtDescViaDirRFCD_Cat", "#txtMznDirRFCD_Cat", false);
        } else {
            $("#txtProvDistRFCI_Cat").val($("#txtNuevoDescProvRFI_Cat").val() + " - " + $("#txtNuevoDescDistRFI_Cat").val());
            obtenerZonas($("#txtNuevoProvinciaPredioRFCI_Cat").val(), $("#txtNuevoDistritoPredioRFCI_Cat").val(), "#txtNumZonaDirRFCD_Cat", "#txtTipoZonaDirRFCD_Cat", "#txtDescZonaDirRFCD_Cat", "#txtNumViaDirRFCD_Cat", false);
            obtenerVias($("#txtNuevoProvinciaPredioRFCI_Cat").val(), $("#txtNuevoDistritoPredioRFCI_Cat").val(), "#txtNumViaDirRFCD_Cat", "#txtTipoViaDirRFCD_Cat", "#txtDescViaDirRFCD_Cat", "#txtMznDirRFCD_Cat", false);
        }
        $(".clDirRPCP_Cat").val("");
    };
}

function agregarNuevaCategoriaUU_RFC_Cat() {
    var campo = [{
            id: "#txtIdCategoriaNuevaRFC_Cat",
            descripcion: "CATEGOR\xCDA"
        }];
    var mensaje = evaluarCamposVacios(campo);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeNuevaCategoriaRFC_Cat").html("<span class='lbFracaso'> \xA1ERROR! DEBE SELECCIONAR " + mensaje + "</span>");
        $("#txtIdCategoriaNuevaRFC_Cat").focus();
        return;
    } else {
        $("#dialog-AsignarCategoriaNuevaUURFC_Cat").dialog('close');
        var data = $("#tblListUnidadesUsoRFCUU_Cat").getGridParam('data');
        var newData = new Array();
        for (var i in data) {
            newData.push(data[i]);
        }

        var newElement = new Object();
        newElement.numUnidadUso = numUnidadusoNuevaRFC_Cat + "";
        newElement.idCategoria = idCategoriaNuevaRFC_Cat + "";
        newElement.categoria = descCategoriaNuevaRFC_Cat + "";
        newElement.numHabitantes = "0";
        newElement.tipoUso = "";
        newElement.piso = "";
        newElement.puntosAgua = "";
        newElement.complemento = "";
        newElement.opcion = "<button onclick=\"quitarUnidadUsoRFCUU_Cat(" + newElement.numUnidadUso + ");return false;\" class=\"btnEliminarUU_RFCUU_Cat ui-button ui-widget ui-state-default ui-corner-all ui-button-text-only\" role=\"button\" aria-disabled=\"false\"><span class=\"ui-button-text\"><img src=\"imagenes/delete_icon.png\" width=\"16px\" height=\"16px\"></span></button";
//        newElement.opcion = '<button onclick="quitarUnidadUsoRFCUU_Cat(' + newElement.numUnidadUso + ');return false;" class="btnEliminarUU_RFCUU_Cat"><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>';
        newElement.nueva = "true";
        numUnidadusoNuevaRFC_Cat++;
        newData.push(newElement);
        $("#tblListUnidadesUsoRFCUU_Cat").clearGridData();
        $("#tblListUnidadesUsoRFCUU_Cat").setDataJQrid(newData);
        $("#tblListUnidadesUsoRFCUU_Cat").trigger('reloadGrid');
    }
}

function actualizarElementoUURFC_Cat(lastSel, nombreCampo, valor) {
    var data = $("#tblListUnidadesUsoRFCUU_Cat").getGridParam('data');
    var newData = new Array();
    for (var i in data) {
        if (i == (lastSel - 1)) {
            data[i][nombreCampo] = valor;
        }
        newData.push(data[i]);
    }
    $("#tblListUnidadesUsoRFCUU_Cat").clearGridData();
    $("#tblListUnidadesUsoRFCUU_Cat").setDataJQrid(newData);
    $("#tblListUnidadesUsoRFCUU_Cat").trigger('reloadGrid');
}

function asignarEventosRFC_Cat() {
    $("#btnGuardarRFC_Cat").click(function () {
        if (!hayCamposObligatoriosVaciosRFC_Cat()) {
            $("#dialog-ConfirmaGuardarRFC_Cat").dialog("open");
        }
    });
    $("#btnImprimirRFC_Cat").click(function () {
        imprimirFichaCatastralRFC_Cat();
    });
    $("#btnRegresarRFC_Cat").click(function () {
        mostrarFormularioInicialRFC_Cat();
    });
    $("#btnAceptarDireccionRFCD_Cat").click(function () {
        resolverDireccionRFC_Cat();
    });
    $("#chckTieneMedidorRFCM_Cat").click(function () {
        habilitarComponentesTieneMedidorRFC_Cat(valch($(this)));
    });
    $("#chckNumMedidorIlegibleRFCM_Cat").click(function () {
        if (valch($(this))) {
            $("#txtNumMedidorRFCM_Cat").val("");
        }
        adco("#txtNumMedidorRFCM_Cat", !valch($(this)));
    });
    $("#chckLecturaIlegibleRFCM_Cat").click(function () {
        if (valch($(this))) {
            $("#txtLecturaMedidorRFCM_Cat").val("");
        }
        adco("#txtLecturaMedidorRFCM_Cat", !valch($(this)));
    });
    $("#chckFlagPoseeTrampaGrasaRFCVMA_Cat").click(function () {
        if (valch($(this))) {
            setTimeout(function () {
                $("#txtIdLocalTrampaGrasaRFCVMA_Cat").focus();
            }, 500);
        }
        adco("#txtIdLocalTrampaGrasaRFCVMA_Cat", valch($(this)));
        $("#txtIdLocalTrampaGrasaRFCVMA_Cat").val("");
        $("#txtDescLocalTrampaGrasaRFCVMA_Cat").val("");
    });
    $("#chckFlagPuntoMuestreoRFCVMA_Cat").click(function () {
        if (valch($(this))) {
            setTimeout(function () {
                $("#txtIdLocalPuntoMuestreoRFCVMA_Cat").focus();
            }, 500);
        }
        adco("#txtIdLocalPuntoMuestreoRFCVMA_Cat", valch($(this)));
        $("#txtIdLocalPuntoMuestreoRFCVMA_Cat").val("");
        $("#txtDescLocalPuntoMuestreoRFCVMA_Cat").val("");
    });
    saltoSiguiente("#txtNumeroFichaRFCI_Cat", "#txtNuevoProvinciaPredioRFCI_Cat");
    saltoSiguiente("#txtNuevoProvinciaPredioRFCI_Cat", "#txtNuevoDistritoPredioRFCI_Cat");
    saltoSiguiente("#txtNuevoDistritoPredioRFCI_Cat", "#txtNuevoSectorPredioRFCI_Cat");
    saltoSiguiente("#txtNuevoSectorPredioRFCI_Cat", "#txtNuevoManzanaPredioRFCI_Cat");
    saltoSiguiente("#txtNuevoManzanaPredioRFCI_Cat", "#txtNuevoLotePredioRFCI_Cat");
    saltoSiguiente("#txtNuevoLotePredioRFCI_Cat", "#txtNuevoSubLotePredioRFCI_Cat");
    saltoSiguiente("#txtNumInscripcionNuevoRFCI_Cat", "#txtDniEncuestadorRFC_Cat");
    saltoSiguiente("#txtNuevoSubLotePredioRFCI_Cat", "#tFichaCatastralTab2", 'num', '0', function () {
        $('#tabsFichaCatastralRFC_Cat').tabs('select', 1);
    });
    saltoSiguiente("#txtIdCategoriaPrincipalRFCP_Cat", "#tFichaCatastralTab5", null, null, function () {
        $('#tabsFichaCatastralRFC_Cat').tabs('select', 4);
    });
    /*VMA*/
    saltoSiguiente("#chckFlagPoseeTrampaGrasaRFCVMA_Cat", "#txtIdLocalTrampaGrasaRFCVMA_Cat");
    saltoSiguiente("#txtIdLocalTrampaGrasaRFCVMA_Cat", "#chckFlagPuntoMuestreoRFCVMA_Cat");
    saltoSiguiente("#chckFlagPuntoMuestreoRFCVMA_Cat", "#txtIdLocalPuntoMuestreoRFCVMA_Cat");
    saltoSiguiente("#txtIdLocalPuntoMuestreoRFCVMA_Cat", "#txtIdCiiuRFCVMA_Cat");
    saltoSiguiente("#txtIdCiiuRFCVMA_Cat", "#txtPrincipalesActividadesPredioRFCVMA_Cat");
    saltoSiguiente("#txtPrincipalesActividadesPredioRFCVMA_Cat", "#txtRazonSocialRFCVMA_Cat");
    saltoSiguiente("#txtRazonSocialRFCVMA_Cat", "#tFichaCatastralTab8", null, null, function () {
        $('#tabsFichaCatastralRFC_Cat').tabs('select', 7);
    });
    /*VMA*/
    /*ENTREVISTADO*/
    saltoSiguiente("#txtIdTipoDocEntrevistadoRFCComp_Cat", "#txtDocEntrevistadoRFCComp_Cat");
    saltoSiguiente("#txtDocEntrevistadoRFCComp_Cat", "#txtIdTipoRespEntrevistadoRFCComp_Cat");
    saltoSiguiente("#txtIdTipoRespEntrevistadoRFCComp_Cat", "#txtNombreEntrevistadoRFCComp_Cat");
    saltoSiguiente("#txtNombreEntrevistadoRFCComp_Cat", "#txtApPaternoEntrevistadoRFCComp_Cat");
    saltoSiguiente("#txtApPaternoEntrevistadoRFCComp_Cat", "#txtApMaternoEntrevistadoRFCComp_Cat");
    saltoSiguiente("#txtApMaternoEntrevistadoRFCComp_Cat", "#txtFronteraRFCComp_Cat");
    /*MEDIDAS*/
    saltoSiguiente("#txtFronteraRFCComp_Cat", "#txtAreaDeLoteRFCComp_Cat");
    saltoSiguiente("#txtAreaDeLoteRFCComp_Cat", "#txtAreaConstruidaRFCComp_Cat");
    saltoSiguiente("#txtAreaConstruidaRFCComp_Cat", "#txtDistLimiteIzqCajaAguaRFCComp_Cat");
    /*UBICACION*/
    saltoSiguiente("#txtDistLimiteIzqCajaAguaRFCComp_Cat", "#txtDistLimiteIzqCajaDesagueRFCComp_Cat");
    saltoSiguiente("#txtDistLimiteIzqCajaDesagueRFCComp_Cat", "#txtDistFronteraCajaAguaRFCComp_Cat");
    saltoSiguiente("#txtDistFronteraCajaAguaRFCComp_Cat", "#txtDistFronteraCajaDesagueRFCComp_Cat");
    saltoSiguiente("#txtDistFronteraCajaDesagueRFCComp_Cat", "#txtLongitudRFCComp_Cat");
    saltoSiguiente("#txtLongitudRFCComp_Cat", "#txtLatitudRFCComp_Cat");
    saltoSiguiente("#txtLatitudRFCComp_Cat", "#tFichaCatastralTab11", null, null, function () {
        $('#tabsFichaCatastralRFC_Cat').tabs('select', 10);
    });
    saltoSiguiente("#chckFlagAtoroFugasCDRFCM_Cat", "#tFichaCatastralTab10", null, null, function () {
        $('#tabsFichaCatastralRFC_Cat').tabs('select', 9);
    });
    saltoSiguiente("#txtNombreTitularRFCC_Cat", "#txtApPaternoTitularRFCC_Cat");
    saltoSiguiente("#txtApPaternoTitularRFCC_Cat", "#txtApMaternoTitularRFCC_Cat");
    saltoSiguiente("#txtApMaternoTitularRFCC_Cat", "#txtTelefonoTitularRFCC_Cat");
    saltoSiguiente("#txtTelefonoTitularRFCC_Cat", "#txtCelularTitularRFCC_Cat");
    saltoSiguiente("#txtCelularTitularRFCC_Cat", "#txtIdTipoResponsableRFCC_Cat");
    saltoSiguiente("#txtRazSocialTitularRFCC_Cat", "#txtTelefonoTitularRFCC_Cat");
    saltoSiguiente("#txtEmailClienteRFCC_Cat", "#tFichaCatastralTab3", null, null, function () {
        if (isNotVacio($("#txtEmailClienteRFCC_Cat").val())) {
            if (!valida_email($("#txtEmailClienteRFCC_Cat").val())) {
                $("#lblMsjeEmailRFCC_Cat").html("EMAIL NO V&Aacute;LIDO");
                $("#txtEmailClienteRFCC_Cat").focus();
                return;
            } else {
                $("#lblMsjeEmailRFCC_Cat").html("");
            }
        }
        $('#tabsFichaCatastralRFC_Cat').tabs('select', 2);
    });
    saltoSiguiente("#txtNumHabitantesRFCP_Cat", "#txtNumPisosRFCP_Cat");
    saltoSiguiente("#txtNumPisosRFCP_Cat", "#chckFlagHabitadoRFCP_Cat");
//    saltoSiguiente("#chckPoseeJardinRFCP_Cat", "#chckFlagHabitadoRFCP_Cat");
    saltoSiguiente("#chckFlagHabitadoRFCP_Cat", "#txtIdTipoSuministroRFCP_Cat");
    saltoSiguiente("#txtMznDirRFCD_Cat", "#txtLoteDirRFCD_Cat");
    saltoSiguiente("#txtLoteDirRFCD_Cat", "#txtNumeroDirRFCD_Cat");
    saltoSiguiente("#txtNumeroDirRFCD_Cat", "#txtBlockRFCD_Cat");
    saltoSiguiente("#txtBlockRFCD_Cat", "#txtPisoDirRFCD_Cat");
    saltoSiguiente("#txtPisoDirRFCD_Cat", "#txtNumeroRFCD_Cat", 'num');
    saltoSiguiente("#txtNumeroRFCD_Cat", "#txtRefDirRFCD_Cat");
    saltoSiguiente("#txtRefDirRFCD_Cat", "#btnAceptarDireccionRFCD_Cat");
    saltoSiguiente("#chckTieneMedidorRFCM_Cat", "#txtNumMedidorRFCM_Cat");
    saltoSiguiente("#txtNumMedidorRFCM_Cat", "#txtIdDiametroMedidorRFCM_Cat");
    saltoSiguiente("#txtLecturaMedidorRFCM_Cat", "#txtIdSeguridadMedidorRFCM_Cat", 'num');
    saltoSiguiente("#txtIdMarcaMedidorRFCM_Cat", "#tFichaCatastralTab7", null, null, function () {
        $('#tabsFichaCatastralRFC_Cat').tabs('select', 6);
    });
    saltoSiguiente("#txtNuevoProvinciaPredioRFCI_Cat", "#txtNuevoDistritoPredioRFCI_Cat", 'num', '0', function () {
        if (!fichaConSuministroRFC_Cat) {
            $("#txtProvDistRFCI_Cat").val($("#txtNuevoDescProvRFI_Cat").val() + " - ");
        }
    });
    saltoSiguiente("#txtDistritoPredioRFCI_Cat", "#txtSectorPredioRFCI_Cat", 'num');
    saltoSiguiente("#txtSectorPredioRFCI_Cat", "#txtManzanaPredioRFCI_Cat", 'num');
    saltoSiguiente("#txtManzanaPredioRFCI_Cat", "#txtLotePredioRFCI_Cat", 'num');
    saltoSiguiente("#txtLotePredioRFCI_Cat", "#txtSubLotePredioRFCI_Cat", 'num');
    saltoSiguiente("#txtSubLotePredioRFCI_Cat", "#tFichaCatastralTab2", 'num', '0', function () {
        if ($("#txtProvinciaPredioRFCI_Cat").val() != "" && $("#txtDistritoPredioRFCI_Cat").val() != "") {
            $('#tabsFichaCatastralRFC_Cat').tabs('select', 1);
            dhTabs("#tabsFichaCatastralRFC_Cat", []);
            setMensaje("#mensajeRFC_Cat", "", MSG.INFO);
        } else {//actualizar zonas y vias y limpiar campos llenados
            setMensaje("#mensajeRFC_Cat", "DEBE SELECCIONAR PROVINCIA Y DISTRITO COMO M\xCDNIMO", MSG.FRACASO);
            $("#txtProvinciaPredioRFCI_Cat").focus();
            dhTabs("#tabsFichaCatastralRFC_Cat", [2]);
            $(".clDirRPCP_Cat").val("");
        }

    });
    saltoSiguiente("#txtFechaEncuestaRFC_Cat", "#txtDniSupervisorRFC_Cat");
    saltoSiguiente("#txtDniSupervisorRFC_Cat", "#txtFechaSupervisionRFC_Cat");
    saltoSiguiente("#txtFechaSupervisionRFC_Cat", "#txtObservacionesRFC_Cat");
    saltoSiguiente("#txtObservacionesRFC_Cat", "#btnGuardarRFC_Cat");
    saltoSiguiente("#txtDistanciaExtremoIzqCARFCM_Cat", "#txtDistanciaFronteraCARFCM_Cat", "num", 2);
    saltoSiguiente("#txtIdExistenFugasCARFCM_Cat", "#tFichaCatastralTab9", "num", 0, function () {
        $('#tabsFichaCatastralRFC_Cat').tabs('select', 8);
    });
    saltoSiguiente("#txtDistanciaExtremoIzqCDRFCM_Cat", "#txtDistanciaFronteraCDRFCM_Cat", "num", 2);
    saltoSiguiente("#radCategoria6RFCP_Cat", "#tFichaCatastralTab5", null, null, function () {
        $('#tabsFichaCatastralRFC_Cat').tabs('select', 4);
    });

    $("#chkCorregirNombresRFCC_Cat").click(function () {
        adco(".rstTitularRFCC_Cat", valch("#chkCorregirNombresRFCC_Cat"));
    });
    $("#btnAgregarNuevaUU_RFCUU_Cat").click(function () {
        $("#dialog-AsignarCategoriaNuevaUURFC_Cat").dialog("open");
    });
    
    $("#txtMznDirRFCD_Cat").focus(function (){
        $("#txtMznDirRFCD_Cat").select();
    });
    $("#txtLoteDirRFCD_Cat").focus(function (){
        $("#txtLoteDirRFCD_Cat").select();
    });
    $("#txtNumeroDirRFCD_Cat").focus(function (){
        $("#txtNumeroDirRFCD_Cat").select();
    });
    $("#txtBlockRFCD_Cat").focus(function (){
        $("#txtBlockRFCD_Cat").select();
    });
    $("#txtPisoDirRFCD_Cat").focus(function (){
        $("#txtPisoDirRFCD_Cat").select();
    });
    $("#txtNumeroRFCD_Cat").focus(function (){
        $("#txtNumeroRFCD_Cat").select();
    });
    $("#txtRefDirRFCD_Cat").focus(function (){
        $("#txtRefDirRFCD_Cat").select();
    });
    $("#txtNumHabitantesRFCP_Cat").focus(function (){
        $("#txtNumHabitantesRFCP_Cat").select();
    });
    $("#txtNumPisosRFCP_Cat").focus(function (){
        $("#txtNumPisosRFCP_Cat").select();
    });
    $("#txtFronteraRFCComp_Cat").focus(function (){
        $("#txtFronteraRFCComp_Cat").select();
    });
    $("#txtAreaDeLoteRFCComp_Cat").focus(function (){
        $("#txtAreaDeLoteRFCComp_Cat").select();
    });
    $("#txtAreaConstruidaRFCComp_Cat").focus(function (){
        $("#txtAreaConstruidaRFCComp_Cat").select();
    });
    $("#txtDistLimiteIzqCajaAguaRFCComp_Cat").focus(function (){
        $("#txtDistLimiteIzqCajaAguaRFCComp_Cat").select();
    });
    $("#txtDistLimiteIzqCajaDesagueRFCComp_Cat").focus(function (){
        $("#txtDistLimiteIzqCajaDesagueRFCComp_Cat").select();
    });
    $("#txtDistFronteraCajaAguaRFCComp_Cat").focus(function (){
        $("#txtDistFronteraCajaAguaRFCComp_Cat").select();
    });
    $("#txtDistFronteraCajaDesagueRFCComp_Cat").focus(function (){
        $("#txtDistFronteraCajaDesagueRFCComp_Cat").select();
    });
    $("#chkFlagCajaNoVisibleCARFCM_Cat").click(function () {
        if (valch($(this))) {
            llenarValoresCajaAguaNoVisibleRFC_Cat();
        }
    });
    $("#chkFlagCajaNoVisibleCDRFCM_Cat").click(function () {
        if (valch($(this))) {
            llenarValoresCajaDesagueNoVisibleRFC_Cat();
        }
    });
}

function llenarCamposVaciosRFC_Cat() {
    llenarValoresVaciosDatosPredioRFC_Cat();
    llenarVaciosUnidadesusoRFC_Cat();
    llenarValoresVaciosMedidorRFC_Cat();
    llenarValoresCajaAguaNoVisibleRFC_Cat();
    llenarValoresCajaDesagueNoVisibleRFC_Cat();
    llenarValoresVaciosDatosComplementariosRFC_Cat();
}
function asignarValorDefectoVacioRFC_Cat(idCajaId, idCajaDesc, valorDefecto) {
    if ($.trim($(idCajaId).val()) === '') {
        asignarValorAC(idCajaId, idCajaDesc, valorDefecto);
    }
}

function llenarValoresVaciosDatosPredioRFC_Cat() {
    asignarValorDefectoVacioRFC_Cat("#txtIdEstadoPredioRFCP_Cat", "#txtDescEstadoPredioRFCP_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdTipoPropiedadRFCP_Cat", "#txtDescTipoPropiedadRFCP_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdSituacionPredioRFCP_Cat", "#txtDescSituacionPredioRFCP_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdMatConstRFCP_Cat", "#txtDescMatConstRFCP_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdTipoResRFCP_Cat", "#txtDescTipoResRFCP_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdTipoAbastecimientoRFCP_Cat", "#txtDescTipoAbastecimientoRFCP_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdTipoAlcantarilladoRFCP_Cat", "#txtDescTipoAlcantarilladoRFCP_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdTipoHuertoJardinRFCP_Cat", "#txtDescTipoHuertoJardinRFCP_Cat", '91');
    if ($.trim($("#txtNumHabitantesRFCP_Cat").val()) === '') {
        $("#txtNumHabitantesRFCP_Cat").val(0);
    }
    if ($.trim($("#txtNumPisosRFCP_Cat").val()) === '') {
        $("#txtNumPisosRFCP_Cat").val(0);
    }
}

function llenarVaciosUnidadesusoRFC_Cat() {
    var data = $("#tblListUnidadesUsoRFCUU_Cat").getGridParam('data');
    var newData = new Array();
    var unidadUso;
    for (var i in data) {
        unidadUso = data[i];
        if (!isNotVacio(unidadUso.numHabitantes)) {
            unidadUso.numHabitantes = 0;
        }
        if (!isNotVacio(unidadUso.piso)) {
            unidadUso.piso = 0;
        }
        if (!isNotVacio(unidadUso.puntosAgua)) {
            unidadUso.puntosAgua = 0;
        }
        newData.push(unidadUso);
    }
    $("#tblListUnidadesUsoRFCUU_Cat").clearGridData();
    $("#tblListUnidadesUsoRFCUU_Cat").setDataJQrid(newData);
    $("#tblListUnidadesUsoRFCUU_Cat").trigger('reloadGrid');
}

function llenarValoresVaciosMedidorRFC_Cat() {
    if (valch("#chckTieneMedidorRFCM_Cat")) {
        if ($.trim($("#txtNumMedidorRFCM_Cat").val()) === '') {
            $("#txtNumMedidorRFCM_Cat").val(0);
        }
        if ($.trim($("#txtLecturaMedidorRFCM_Cat").val()) === '') {
            $("#txtLecturaMedidorRFCM_Cat").val(0);
        }
        asignarValorDefectoVacioRFC_Cat("#txtIdDiametroMedidorRFCM_Cat", "#txtDescDiametroMedidorRFCM_Cat", '91');
        asignarValorDefectoVacioRFC_Cat("#txtIdEstadoMedidorRFCM_Cat", "#txtDescEstadoMedidorRFCM_Cat", '91');
        asignarValorDefectoVacioRFC_Cat("#txtIdLlavesPasoMedidorRFCM_Cat", "#txtDescLlavesPasoMedidorRFCM_Cat", '91');
        asignarValorDefectoVacioRFC_Cat("#txtIdSeguridadMedidorRFCM_Cat", "#txtDescSeguridadMedidorRFCM_Cat", '91');
        asignarValorDefectoVacioRFC_Cat("#txtIdPosicionMedidorRFCM_Cat", "#txtDescPosicionMedidorRFCM_Cat", '91');
        asignarValorDefectoVacioRFC_Cat("#txtIdMarcaMedidorRFCM_Cat", "#txtDescMarcaMedidorRFCM_Cat", '000');
    }
}

function llenarValoresCajaAguaNoVisibleRFC_Cat() {
    asignarValorDefectoVacioRFC_Cat("#txtIdSituacionCARFCM_Cat", "#txtDescSituacionCARFCM_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdSituacionCajaCARFCM_Cat", "#txtDescSituacionCajaCARFCM_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdUbicacionCajaCARFCM_Cat", "#txtDescUbicacionCajaCARFCM_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdDiametroCARFCM_Cat", "#txtDescDiametroCARFCM_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdMarcoTapaCARFCM_Cat", "#txtDescMarcoTapaCARFCM_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdMaterialCajaCARFCM_Cat", "#txtDescMaterialCajaCARFCM_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdMaterialMarcoTapaCARFCM_Cat", "#txtDescMaterialMarcoTapaCARFCM_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdEstadoMarcoTapaCARFCM_Cat", "#txtDescEstadoMarcoTapaCARFCM_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdMaterialConexCARFCM_Cat", "#txtDescMaterialConexCARFCM_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdEstadoConservacionCajaCARFCM_Cat", "#txtDescEstadoConservacionCajaCARFCM_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdExistenFugasCARFCM_Cat", "#txtDescExistenFugasCARFCM_Cat", '91');
}

function llenarValoresCajaDesagueNoVisibleRFC_Cat() {
    asignarValorDefectoVacioRFC_Cat("#txtIdSituacionCDRFCM_Cat", "#txtDescSituacionCDRFCM_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdUbicacionCajaCDRFCM_Cat", "#txtDescUbicacionCajaCDRFCM_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdDiametroCDRFCM_Cat", "#txtDescDiametroCDRFCM_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdMarcoTapaCDRFCM_Cat", "#txtDescMarcoTapaCDRFCM_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdMaterialCajaCDRFCM_Cat", "#txtDescMaterialCajaCDRFCM_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdMaterialTapaCDRFCM_Cat", "#txtDescMaterialTapaCDRFCM_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdEstadoTapaCDRFCM_Cat", "#txtDescEstadoTapaCDRFCM_Cat", '91');
    asignarValorDefectoVacioRFC_Cat("#txtIdEstadoCajaCDRFCM_Cat", "#txtDescEstadoCajaCDRFCM_Cat", '91');
}

function llenarValoresVaciosDatosComplementariosRFC_Cat() {
    if ($.trim($("#txtFronteraRFCComp_Cat").val()) === '') {
        $("#txtFronteraRFCComp_Cat").val(0);
    }
    if ($.trim($("#txtAreaDeLoteRFCComp_Cat").val()) === '') {
        $("#txtAreaDeLoteRFCComp_Cat").val(0);
    }
    if ($.trim($("#txtAreaConstruidaRFCComp_Cat").val()) === '') {
        $("#txtAreaConstruidaRFCComp_Cat").val(0);
    }
    
    if ($("#txtIdSituacionCARFCM_Cat").val() === '1') {
        if ($.trim($("#txtDistLimiteIzqCajaAguaRFCComp_Cat").val()) === '') {
            $("#txtDistLimiteIzqCajaAguaRFCComp_Cat").val(0);
        }
        if ($.trim($("#txtDistFronteraCajaAguaRFCComp_Cat").val()) === '') {
            $("#txtDistFronteraCajaAguaRFCComp_Cat").val(0);
        }
    }
    
    if ($("#txtIdSituacionCDRFCM_Cat").val() === '1') {
        if ($.trim($("#txtDistLimiteIzqCajaDesagueRFCComp_Cat").val()) === '') {
            $("#txtDistLimiteIzqCajaDesagueRFCComp_Cat").val(0);
        }
        if ($.trim($("#txtDistFronteraCajaDesagueRFCComp_Cat").val()) === '') {
            $("#txtDistFronteraCajaDesagueRFCComp_Cat").val(0);
        }
    }
}

function iniciarRFC_Cat() {
    if (fichaConSuministroRFC_Cat) {
        $("#tdAntiguoCodigoCat_RFCI_Cat").show();
        asignarValoresCajasAutocomplRFC_Cat();
        if ($("#txtIdPistaRFCComp_Cat").val() === '2') {
            adco("#txtIdMaterialPistaRFCComp_Cat", false);
        }
        $("#txtNumeroFichaRFCI_Cat").focus();
        asignarValorAC("#txtNuevoProvinciaPredioRFCI_Cat", "#txtNuevoDescProvRFI_Cat", $("#txtProvinciaPredioRFCI_Cat").val());
        $(".trClienteNaturalRFCC_Cat").hide();
        $(".trClienteRUCRFCC_Cat").hide();
        if ($("#txtIdTipoDocTitularRFCC_Cat").val() === '2') {
            setMaxLengthToTextNumDoc("#txtIdTipoDocTitularRFCC_Cat", "#txtDocTitularRFCC_Cat");
            $(".trClienteRUCRFCC_Cat").show();
        } else {
            $(".trClienteNaturalRFCC_Cat").show();
        }
    } else {
        $("#tdAntiguoCodigoCat_RFCI_Cat").hide();
        iniciarComponentesSinSuministroRFC_Cat();
    }
    adco("#txtIdLocalTrampaGrasaRFCVMA_Cat", false);
    adco("#txtIdLocalPuntoMuestreoRFCVMA_Cat", false);
    adcoui("#btnImprimirRFC_Cat", false);
    adCorregirDatosCliente(fichaConSuministroRFC_Cat);
    habilitarComponentesTieneMedidorRFC_Cat(valch($("#chckTieneMedidorRFCM_Cat")));
}

function mostrarFormularioInicialRFC_Cat() {
    var numInscripcion = $("#txtHNumInscripcionRFC_Cat").val();
    cargaDinamicoComercial($("#txtHIdFlujoRFC_Cat").val(), "regresar", "#divFichaCatastralInicioFCI_Cat", {
        numInscripcion: numInscripcion
    });
}

function asignarValoresCajasAutocomplRFC_Cat() {
    asignarValorAC("#txtIdTipoResponsableRFCC_Cat", "#txtDescTipoResponsableRFCC_Cat", $("#txtIdTipoResponsableRFCC_Cat").val());
    asignarValorAC("#txtIdEstadoPredioRFCP_Cat", "#txtDescEstadoPredioRFCP_Cat", $("#txtIdEstadoPredioRFCP_Cat").val());
    asignarValorAC("#txtIdTipoPropiedadRFCP_Cat", "#txtDescTipoPropiedadRFCP_Cat", $("#txtIdTipoPropiedadRFCP_Cat").val());
    asignarValorAC("#txtIdSituacionPredioRFCP_Cat", "#txtDescSituacionPredioRFCP_Cat", $("#txtIdSituacionPredioRFCP_Cat").val());
    asignarValorAC("#txtIdTipoAbastecimientoRFCP_Cat", "#txtDescTipoAbastecimientoRFCP_Cat", $("#txtIdTipoAbastecimientoRFCP_Cat").val());
    asignarValorAC("#txtIdTipoAlcantarilladoRFCP_Cat", "#txtDescTipoAlcantarilladoRFCP_Cat", $("#txtIdTipoAlcantarilladoRFCP_Cat").val());
    asignarValorAC("#txtIdTipoHuertoJardinRFCP_Cat", "#txtDescTipoHuertoJardinRFCP_Cat", $("#txtIdTipoHuertoJardinRFCP_Cat").val());
    asignarValorAC("#txtIdPiscinaRFCP_Cat", "#txtDescPiscinaRFCP_Cat", $("#txtIdPiscinaRFCP_Cat").val());
    asignarValorAC("#txtIdTipoConstRFCP_Cat", "#txtDescTipoConstRFCP_Cat", $("#txtIdTipoConstRFCP_Cat").val());
    asignarValorAC("#txtIdMatConstRFCP_Cat", "#txtDescMatConstRFCP_Cat", $("#txtIdMatConstRFCP_Cat").val());
    asignarValorAC("#txtIdTipoResRFCP_Cat", "#txtDescTipoResRFCP_Cat", $("#txtIdTipoResRFCP_Cat").val());
    asignarValorAC("#txtIdTipoSuministroRFCP_Cat", "#txtDescTipoSuministroRFCP_Cat", $("#txtIdTipoSuministroRFCP_Cat").val());
    asignarValorAC("#txtIdTipoServicioRFCP_Cat", "#txtDescTipoServicioRFCP_Cat", $("#txtIdTipoServicioRFCP_Cat").val());
    asignarValorAC("#txtIdCategoriaPrincipalRFCP_Cat", "#txtDescCategoriaPrincipalRFCP_Cat", $("#txtIdCategoriaPrincipalRFCP_Cat").val());
    asignarValorACConTipo("#txtNumZonaDirRFCD_Cat", "#txtDescZonaDirRFCD_Cat", "#txtTipoZonaDirRFCD_Cat", $("#txtNumZonaDirRFCD_Cat").val());
    asignarValorACConTipo("#txtNumViaDirRFCD_Cat", "#txtDescViaDirRFCD_Cat", "#txtTipoViaDirRFCD_Cat", $("#txtNumViaDirRFCD_Cat").val());
    asignarValorAC("#txtIdDiametroMedidorRFCM_Cat", "#txtDescDiametroMedidorRFCM_Cat", $("#txtIdDiametroMedidorRFCM_Cat").val());
    asignarValorAC("#txtIdEstadoMedidorRFCM_Cat", "#txtDescEstadoMedidorRFCM_Cat", $("#txtIdEstadoMedidorRFCM_Cat").val());
    asignarValorAC("#txtIdLlavesPasoMedidorRFCM_Cat", "#txtDescLlavesPasoMedidorRFCM_Cat", $("#txtIdLlavesPasoMedidorRFCM_Cat").val());
    asignarValorAC("#txtIdSeguridadMedidorRFCM_Cat", "#txtDescSeguridadMedidorRFCM_Cat", $("#txtIdSeguridadMedidorRFCM_Cat").val());
    asignarValorAC("#txtIdPosicionMedidorRFCM_Cat", "#txtDescPosicionMedidorRFCM_Cat", $("#txtIdPosicionMedidorRFCM_Cat").val());
    asignarValorAC("#txtIdMarcaMedidorRFCM_Cat", "#txtDescMarcaMedidorRFCM_Cat", $("#txtIdMarcaMedidorRFCM_Cat").val());
    asignarValorAC("#txtIdSituacionCARFCM_Cat", "#txtDescSituacionCARFCM_Cat", $("#txtIdSituacionCARFCM_Cat").val());
    asignarValorAC("#txtIdMaterialMarcoTapaCARFCM_Cat", "#txtDescMaterialMarcoTapaCARFCM_Cat", $("#txtIdMaterialMarcoTapaCARFCM_Cat").val());
    asignarValorAC("#txtIdEstadoMarcoTapaCARFCM_Cat", "#txtDescEstadoMarcoTapaCARFCM_Cat", $("#txtIdEstadoMarcoTapaCARFCM_Cat").val());
    asignarValorAC("#txtIdEstadoConservacionCajaCARFCM_Cat", "#txtDescEstadoConservacionCajaCARFCM_Cat", $("#txtIdEstadoConservacionCajaCARFCM_Cat").val());
    asignarValorAC("#txtIdDiametroCARFCM_Cat", "#txtDescDiametroCARFCM_Cat", $("#txtIdDiametroCARFCM_Cat").val());
    asignarValorAC("#txtIdMaterialConexCARFCM_Cat", "#txtDescMaterialConexCARFCM_Cat", $("#txtIdMaterialConexCARFCM_Cat").val());
    asignarValorAC("#txtIdMarcoTapaCARFCM_Cat", "#txtDescMarcoTapaCARFCM_Cat", $("#txtIdMarcoTapaCARFCM_Cat").val());
    asignarValorAC("#txtIdUbicacionCajaCARFCM_Cat", "#txtDescUbicacionCajaCARFCM_Cat", $("#txtIdUbicacionCajaCARFCM_Cat").val());
    asignarValorAC("#txtIdMaterialCajaCARFCM_Cat", "#txtDescMaterialCajaCARFCM_Cat", $("#txtIdMaterialCajaCARFCM_Cat").val());
    asignarValorAC("#txtIdSituacionCDRFCM_Cat", "#txtDescSituacionCDRFCM_Cat", $("#txtIdSituacionCDRFCM_Cat").val());
    asignarValorAC("#txtIdDiametroCDRFCM_Cat", "#txtDescDiametroCDRFCM_Cat", $("#txtIdDiametroCDRFCM_Cat").val());
    asignarValorAC("#txtIdUbicacionCajaCDRFCM_Cat", "#txtDescUbicacionCajaCDRFCM_Cat", $("#txtIdUbicacionCajaCDRFCM_Cat").val());
    asignarValorAC("#txtIdMaterialCajaCDRFCM_Cat", "#txtDescMaterialCajaCDRFCM_Cat", $("#txtIdMaterialCajaCDRFCM_Cat").val());
    asignarValorAC("#txtIdMarcoTapaCDRFCM_Cat", "#txtDescMarcoTapaCDRFCM_Cat", $("#txtIdMarcoTapaCDRFCM_Cat").val());
    asignarValorAC("#txtIdMaterialTapaCDRFCM_Cat", "#txtDescMaterialTapaCDRFCM_Cat", $("#txtIdMaterialTapaCDRFCM_Cat").val());
    asignarValorAC("#txtIdEstadoTapaCDRFCM_Cat", "#txtDescEstadoTapaCDRFCM_Cat", $("#txtIdEstadoTapaCDRFCM_Cat").val());
    asignarValorAC("#txtIdEstadoCajaCDRFCM_Cat", "#txtDescEstadoCajaCDRFCM_Cat", $("#txtIdEstadoCajaCDRFCM_Cat").val());
    asignarValorAC("#txtIdPistaRFCComp_Cat", "#txtDescPistaRFCComp_Cat", $("#txtIdPistaRFCComp_Cat").val());
    asignarValorAC("#txtIdMaterialPistaRFCComp_Cat", "#txtDescMaterialPistaRFCComp_Cat", $("#txtIdMaterialPistaRFCComp_Cat").val());
    asignarValorAC("#txtIdVeredaRFCComp_Cat", "#txtDescVeredaRFCComp_Cat", $("#txtIdVeredaRFCComp_Cat").val());
    asignarValorAC("#txtIdPiscinaRFCComp_Cat", "#txtDescPiscinaRFCComp_Cat", $("#txtIdPiscinaRFCComp_Cat").val());
    asignarValorAC("#txtIdNivelPresionRFCComp_Cat", "#txtDescNivelPresionRFCComp_Cat", $("#txtIdNivelPresionRFCComp_Cat").val());
    asignarValorAC("#txtIdAguaConectadaInteriorRFCComp_Cat", "#txtDescAguaConectadaInteriorRFCComp_Cat", $("#txtIdAguaConectadaInteriorRFCComp_Cat").val());
    asignarValorAC("#txtIdDesagueConectadaInteriorRFCComp_Cat", "#txtDescDesagueConectadaInteriorRFCComp_Cat", $("#txtIdDesagueConectadaInteriorRFCComp_Cat").val());
    asignarValorAC("#txtIdCasaSirveNegocioRFCComp_Cat", "#txtDescCasaSirveNegocioRFCComp_Cat", $("#txtIdCasaSirveNegocioRFCComp_Cat").val());
    asignarValorAC("#txtIdAreaNegocioPuntoAguaRFCComp_Cat", "#txtDescAreaNegocioPuntoAguaRFCComp_Cat", $("#txtIdAreaNegocioPuntoAguaRFCComp_Cat").val());

}

//function saltoSiguientesRadiosCategoriaRFC_Cat() {
//    var radAnterior;
//    $(".radCategoriasRFCP_Cat").each(function (i) {
//        if (i > 0) {
//            saltoSiguiente("#" + radAnterior, "#" + $(this).attr("id"));
//        }
//        radAnterior = $(this).attr("id");
//    });
//}

function resolverDireccionRFC_Cat() {
    $("#txtDireccionRFCD_Cat").val("");
    $("#mensajeRFC_Cat").html("");
    var rptaDir = getConcatenaDireccionRFC_Cat();
    if (rptaDir.error !== null) {
        setMensaje("#mensajeRFC_Cat", "ERROR EN PREDIO: " + rptaDir.error + ". RESUELVA Y ACEPTE DIRECCI&Oacute;N", MSG.FRACASO);
        if (rptaDir.error.indexOf("ZONA") !== -1) {
            $("#txtNumZonaDirRFCD_Cat").focus();
        } else if (rptaDir.error.indexOf("VIA") !== -1) {
            $("#txtNumViaDirRFCD_Cat").focus();
        } else {
            $("#txtMznDirRFCD_Cat").focus();
        }
    } else {
        if (rptaDir.dir !== null) {
            $("#txtDireccionRFCD_Cat").val(rptaDir.dir);
        }
    }
}

function getConcatenaDireccionRFC_Cat() {
    var tzona = $("#txtTipoZonaDirRFCD_Cat").val();
    var zona = $("#txtDescZonaDirRFCD_Cat").val();
    var tvia = $("#txtTipoViaDirRFCD_Cat").val();
    var via = $("#txtDescViaDirRFCD_Cat").val();
    var mzn = $("#txtMznDirRFCD_Cat").val();
    var lote = $("#txtLoteDirRFCD_Cat").val();
    var numMunicipal = $("#txtNumeroDirRFCD_Cat").val();
    var block = $("#txtBlockRFCD_Cat").val();
    var piso = $("#txtPisoDirRFCD_Cat").val();
    var numero = $("#txtNumeroRFCD_Cat").val();
    var rptaDir = evaluaDireccionFicha(tzona, zona, tvia, via, numMunicipal, mzn, lote, block, piso, numero);
    return rptaDir;
}

function crearTablaUnidadesUsoRFC_Cat() {
    var lastSel;
    tableToGrid("#tblListUnidadesUsoRFCUU_Cat", {
        colNames: ['N\xB0 UU', 'IdCategoria', 'Categor\xEDa', '(*)HABITANTES', 'Tipo Uso (Actividad)', '(*)Piso', '(*)Puntos Agua', 'Complemento', 'Opcion', 'Nueva'],
        colModel: [
            {name: 'numUnidadUso', index: 'numUnidadUso', width: 2, align: 'center', sortable: false, classes: 'btnTr'},
            {name: 'idCategoria', index: 'idCategoria', hidden: true},
            {name: 'categoria', index: 'categoria', width: 2, align: 'left', sortable: false},
            {name: 'numHabitantes', index: 'numHabitantes', width: 2, align: 'center', sortable: false, formatter: {number: {decimalPlaces: 0}}, editable: true,
                editoptions: {
                    size: 5,
                    maxlength: 5,
                    dataEvents: [
                        {
                            type: 'keydown',
                            fn: function (e) {
                                var p = permiteOnkeyDown(e, "num");
                                if (p && (e.keyCode ? e.keyCode : e.which) === 13) {
                                    $('#' + lastSel + '_tipoUso').focus();
                                    return false;
                                }
                                return p;
                            }
                        }, {
                            type: 'blur',
                            fn: function (e) {
                                auxNumHabitantes = e.target.value;
                                $('#' + lastSel + '_tipoUso').focus();
                            }
                        }
                    ]
                }
            },
            {name: 'tipoUso', index: 'tipoUso', width: 3, align: 'center', sortable: false, edittype: 'textarea', editable: true, classes: 'textUpper',
                editoptions: {
                    rows: 2,
                    cols: 17,
                    maxlength: 150,
//                    class: 'textUpper',
                    dataEvents: [
                        {
                            type: 'keydown',
                            fn: function (e) {
                                if ((e.keyCode ? e.keyCode : e.which) === 13) {
                                    $('#' + lastSel + '_piso').focus();
                                    return false;
                                }
                                return true;
                            }
                        }, {
                            type: 'blur',
                            fn: function (e) {
                                auxTipoUso = e.target.value;
                                $('#' + lastSel + '_piso').focus();
                            }
                        }
                    ]
                }
            },
            {name: 'piso', index: 'piso', width: 2, align: 'center', sortable: false, formatter: {number: {decimalPlaces: 0}}, editable: true,
                editoptions: {
                    size: 5,
                    maxlength: 2,
                    dataEvents: [
                        {
                            type: 'keydown',
                            fn: function (e) {
                                var p = permiteOnkeyDown(e, "num");
                                if (p && (e.keyCode ? e.keyCode : e.which) === 13) {
                                    $('#' + lastSel + '_puntosAgua').focus();
                                    return false;
                                }
                                return p;
                            }
                        }, {
                            type: 'blur',
                            fn: function (e) {
                                auxPiso = e.target.value;
                                $('#' + lastSel + '_puntosAgua').focus();
                            }
                        }
                    ]
                }
            },
            {name: 'puntosAgua', index: 'puntosAgua', width: 2, align: 'center', sortable: false, formatter: {number: {decimalPlaces: 0}}, editable: true,
                editoptions: {
                    size: 5,
                    maxlength: 3,
                    dataEvents: [
                        {
                            type: 'keydown',
                            fn: function (e) {
                                var p = permiteOnkeyDown(e, "num");
                                if (p && (e.keyCode ? e.keyCode : e.which) === 13) {
                                    $('#' + lastSel + '_complemento').focus();
                                    return false;
                                }
                                return p;
                            }
                        }, {
                            type: 'blur',
                            fn: function (e) {
                                auxPuntosAgua = e.target.value;
                                $('#' + lastSel + '_complemento').focus();
                            }
                        }
                    ]
                }
            },
            {name: 'complemento', index: 'complemento', width: 3, align: 'center', sortable: false, edittype: 'textarea', editable: true, classes: 'textUpper',
                editoptions: {
                    rows: 2,
                    cols: 17,
                    maxlength: 150,
//                    class: 'textUpper',
                    dataEvents: [
                        {
                            type: 'keydown',
                            fn: function (e) {
                                if ((e.keyCode ? e.keyCode : e.which) === 13) {
                                    auxComplemento = e.target.value;
                                    $("#tblListUnidadesUsoRFCUU_Cat").saveRow(lastSel, true, 'clientArray');
                                    actualizarValoresUU_RFC_Cat(lastSel);
                                }
                                return true;
                            }
                        }, {
                            type: 'blur',
                            fn: function (e) {
                                auxComplemento = e.target.value;
                                $("#tblListUnidadesUsoRFCUU_Cat").saveRow(lastSel, true, 'clientArray');
                                actualizarValoresUU_RFC_Cat(lastSel);
                            }
                        }
                    ]
                }
            }, {
                name: 'opcion', index: 'opcion', width: 1
            }, {
                name: 'nueva', index: 'nueva', hidden: true
            }
        ],
        width: 680,
        caption: 'UNIDADES DE USO',
        height: 'auto',
        sortname: 'nombres',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [10, 20],
        viewrecords: true,
        hidegrid: false,
        onSelectRow: function (rowid, status, e) {
            if (status) {
                if (lastSel != rowid) {
                    actualizarValoresUU_RFC_Cat(lastSel);
                }
                $("#tblListUnidadesUsoRFCUU_Cat").saveRow(lastSel, true, 'clientArray');
                $("#tblListUnidadesUsoRFCUU_Cat").editRow(rowid, true);
                lastSel = rowid;
            }
        }, gridComplete: function () {
            $('.btnEliminarUU_RFCUU_Cat').button();
        },
        pager: "#pTblListUnidadesUsoRFCUU_Cat"
    });
    $("#tblListUnidadesUsoRFCUU_Cat").trigger('reloadGrid');
}

function actualizarValoresUU_RFC_Cat(lastSel) {
    if (auxNumHabitantes != "") {
        actualizarElementoUURFC_Cat(lastSel, 'numHabitantes', auxNumHabitantes);
        auxNumHabitantes = "";
    }
    if (auxTipoUso != "") {
        actualizarElementoUURFC_Cat(lastSel, 'tipoUso', auxTipoUso);
        auxTipoUso = "";
    }
    if (auxPiso != "") {
        actualizarElementoUURFC_Cat(lastSel, 'piso', auxPiso);
        auxPiso = "";
    }
    if (auxPuntosAgua != "") {
        actualizarElementoUURFC_Cat(lastSel, 'puntosAgua', auxPuntosAgua);
        auxPuntosAgua = "";
    }
    if (auxComplemento != "") {
        actualizarElementoUURFC_Cat(lastSel, 'complemento', auxComplemento);
        auxComplemento = "";
    }
}

function habilitarComponentesTieneMedidorRFC_Cat(modo) {
    $(".compMedidorRFCM_Cat").attr("disabled", !modo);
    if (modo) {
        mdch("#chckNumMedidorIlegibleRFCM_Cat", false);
        mdch("#chckLecturaIlegibleRFCM_Cat", false);
        $("#txtNumMedidorRFCM_Cat").focus();
    }
}

function hayCamposObligatoriosVaciosRFC_Cat() {
    setMensaje("#mensajeRFC_Cat", "", MSG.INFO2);
    var tabSel = $("#tabsFichaCatastralRFC_Cat").tabs("option", "selected");
    /*Datos Identificaci�n*/
    $("#tabsFichaCatastralRFC_Cat").tabs("select", 0);
    if (!fichaConSuministroRFC_Cat) {
        var componentes = [
            {
                id: "#txtNuevoProvinciaPredioRFCI_Cat",
                descripcion: "PROVINCIA"
            }, {
                id: "#txtNuevoDistritoPredioRFCI_Cat",
                descripcion: "DISTRITO"
            }];
        var mensaje = evaluarCamposVacios(componentes);
        if (isNotVacio(mensaje)) {
            setMensaje("#mensajeRFC_Cat", "CAMPOS FALTANTES EN DATOS IDENTIFICACION: " + mensaje, MSG.FRACASO);
            return true;
        }
    }

    /*Datos Cliente*/
    $("#tabsFichaCatastralRFC_Cat").tabs("select", 1);
    var componentes = [
        {
            id: "#txtIdTipoDocTitularRFCC_Cat",
            descripcion: "TIPO_DOCUMENTO"
        }, {
            id: "#txtDocTitularRFCC_Cat",
            descripcion: "N\xDAMERO_DOCUMENTO"
        }
    ];
    if ($("#txtIdTipoDocTitularRFCC_Cat").val() === TIPO_DOCUMENTO.RUC) {
        componentes.push({
            id: "#txtRazSocialTitularRFCC_Cat",
            descripcion: "RAZ\xD3N_SOCIAL"
        });
    } else {
        componentes.push({
            id: "#txtNombreTitularRFCC_Cat",
            descripcion: "NOMBRES"
        }, {
            id: "#txtApPaternoTitularRFCC_Cat",
            descripcion: "APELLIDO_PATERNO"
        }, {
            id: "#txtApMaternoTitularRFCC_Cat",
            descripcion: "APELLIDO_MATERNO"
        });
    }

    componentes.push({
        id: "#txtIdTipoResponsableRFCC_Cat",
        descripcion: "TIPO_RESPONSABLE"
    });
    var mensaje = evaluarCamposVacios(componentes);
    if (isNotVacio(mensaje)) {
        setMensaje("#mensajeRFC_Cat", "CAMPOS FALTANTES EN DATOS CLIENTE: " + mensaje, MSG.FRACASO);
        return true;
    }
    /*Datos Direcci�n Predio*/
    $("#tabsFichaCatastralRFC_Cat").tabs("select", 2);
    componentes = [
        {
            id: "#txtDireccionRFCD_Cat",
            descripcion: "DIRECCI\xD3N"
        }
    ];
    var mensaje = evaluarCamposVacios(componentes);
    if (isNotVacio(mensaje)) {
        setMensaje("#mensajeRFC_Cat", "CAMPOS FALTANTES EN DIRECCI\xD3N PREDIO: LLENE LOS CAMPOS Y ACEPTE DIRECCI\xD3N", MSG.FRACASO);
        return true;
    }
    /*Datos Predio*/
    $("#tabsFichaCatastralRFC_Cat").tabs("select", 3);
    componentes = [
        {
            id: "#txtIdEstadoPredioRFCP_Cat",
            descripcion: "ESTADO_PREDIO"
        }, {
            id: "#txtIdTipoPropiedadRFCP_Cat",
            descripcion: "TIPO_PROPIEDAD"
        }, {
            id: "#txtIdSituacionPredioRFCP_Cat",
            descripcion: "SITUACI\xD3N_PREDIO"
        }, {
            id: "#txtIdMatConstRFCP_Cat",
            descripcion: "TIPO_MATERIAL_CONSTRUCCI\xD3N"
        }, {
            id: "#txtIdTipoResRFCP_Cat",
            descripcion: "TIPO_ALMACENAMIENTO"
        }, {
            id: "#txtIdTipoAlcantarilladoRFCP_Cat",
            descripcion: "TIPO_ALCANTARILLADO"
        }, {
            id: "#txtIdTipoHuertoJardinRFCP_Cat",
            descripcion: "HUERTO_JARDIN"
        }, {
            id: "#txtNumHabitantesRFCP_Cat",
            descripcion: "NUM_HABITANTES"
        }, {
            id: "#txtNumPisosRFCP_Cat",
            descripcion: "NUM_PISOS"
        }
    ];
    
    /*Datos Suministro*/
    /*
    if ($("#txtIdEstadoPredioRFCP_Cat").val() === '1') {
        componentes.push({
            id: "#txtIdTipoSuministroRFCP_Cat",
            descripcion: "TIPO_SUMINISTRO"
        }, {
            id: "#txtIdTipoServicioRFCP_Cat",
            descripcion: "TIPO_SERVICIO"
        });
    }*/

    var mensaje = evaluarCamposVacios(componentes);
    if (isNotVacio(mensaje)) {
        setMensaje("#mensajeRFC_Cat", "CAMPOS FALTANTES EN DATOS PREDIO: " + mensaje, MSG.FRACASO);
        return true;
    }

    /*Datos Unidades de Uso*/
    $("#tabsFichaCatastralRFC_Cat").tabs("select", 4);
    var lista = $("#tblListUnidadesUsoRFCUU_Cat").getGridParam("data");
    var unidadUso;
    for (var i in lista) {
        unidadUso = lista[i];
        if (!isNotVacio(unidadUso.numHabitantes) || !isNotVacio(unidadUso.piso) || !isNotVacio(unidadUso.puntosAgua)) {
            setMensaje("#mensajeRFC_Cat", "CAMPOS FALTANTES EN UNIDADES DE USO: HAY CAMPOS OBLIGATORIOS VAC\xCDOS, REVISE POR FAVOR", MSG.FRACASO);
            return true;
        }
    }
    /*Datos Medidor*/
    if (valch("#chckTieneMedidorRFCM_Cat")) {
        $("#tabsFichaCatastralRFC_Cat").tabs("select", 5);
        componentes = [];
        if (!valch("#chckNumMedidorIlegibleRFCM_Cat")) {
            componentes.push({id: "#txtNumMedidorRFCM_Cat",
                descripcion: "N\xDAMERO_MEDIDOR"});
        }
        if (!valch("#chckLecturaIlegibleRFCM_Cat")) {
            componentes.push({id: "#txtLecturaMedidorRFCM_Cat",
                descripcion: "LECTURA_MEDIDOR"
            });
        }
        componentes.push({
            id: "#txtIdDiametroMedidorRFCM_Cat",
            descripcion: "DI\xC1METRO_MEDIDOR"
        }, {
            id: "#txtIdEstadoMedidorRFCM_Cat",
            descripcion: "ESTADO_MEDIDOR"
        }, {
            id: "#txtIdLlavesPasoMedidorRFCM_Cat",
            descripcion: "LLAVES_DE_PASO"
        }, {
            id: "#txtIdSeguridadMedidorRFCM_Cat",
            descripcion: "SEGURIDAD_MEDIDOR"
        }, {
            id: "#txtIdPosicionMedidorRFCM_Cat",
            descripcion: "POSICI\xD3N_MEDIDOR"
        }, {
            id: "#txtIdMarcaMedidorRFCM_Cat",
            descripcion: "MARCA_MEDIDOR"
        });
        var mensaje = evaluarCamposVacios(componentes);
        if (isNotVacio(mensaje)) {
            setMensaje("#mensajeRFC_Cat", "CAMPOS FALTANTES EN DATOS MEDIDOR: " + mensaje, MSG.FRACASO);
            return true;
        }
    }
    /*VMA*/
    if (valch("#chckFlagPoseeTrampaGrasaRFCVMA_Cat") || valch("#chckFlagPuntoMuestreoRFCVMA_Cat")) {
        $("#tabsFichaCatastralRFC_Cat").tabs("select", 6);
        componentes = [];
        if (valch("#chckFlagPoseeTrampaGrasaRFCVMA_Cat")) {
            componentes.push({id: "#txtIdLocalTrampaGrasaRFCVMA_Cat",
                descripcion: "LOCAL._TRAMPA_GRASA"});
        }
        if (valch("#chckFlagPuntoMuestreoRFCVMA_Cat")) {
            componentes.push({id: "#txtIdLocalPuntoMuestreoRFCVMA_Cat",
                descripcion: "LOCAL._TRAMPA_GRASA"
            });
        }

        var mensaje = evaluarCamposVacios(componentes);
        if (isNotVacio(mensaje)) {
            setMensaje("#mensajeRFC_Cat", "CAMPOS FALTANTES EN DATOS VMA: " + mensaje, MSG.FRACASO);
            return true;
        }
    }

    /*Datos Conexi�n Agua*/
    $("#tabsFichaCatastralRFC_Cat").tabs("select", 7);
    componentes = [
        {
            id: "#txtIdSituacionCARFCM_Cat",
            descripcion: "SITUACI\xD3N_CONEXI\xD3N"
        }, {
            id: "#txtIdSituacionCajaCARFCM_Cat",
            descripcion: "SITUACI\xD3N_CAJA"
        }, {
            id: "#txtIdUbicacionCajaCARFCM_Cat",
            descripcion: "UBICACI\xD3N_CAJA"
        }, {
            id: "#txtIdDiametroCARFCM_Cat",
            descripcion: "DI\xC1METRO_CONEXI\xD3N"
        }, {
            id: "#txtIdMarcoTapaCARFCM_Cat",
            descripcion: "MARCO_TAPA"
        }, {
            id: "#txtIdMaterialConexCARFCM_Cat",
            descripcion: "MATERIAL_CONEXI\xD3N"
        }, {
            id: "#txtIdExistenFugasCARFCM_Cat",
            descripcion: "EXISTEN_FUGAS"
        }];
    if ($("#txtIdMarcoTapaCARFCM_Cat").val() !== '2') {//sin caja
        componentes.push({
            id: "#txtIdMaterialCajaCARFCM_Cat",
            descripcion: "MATERIAL_CAJA"
        }, {
            id: "#txtIdEstadoConservacionCajaCARFCM_Cat",
            descripcion: "ESTADO_CAJA"
        });
        if ($("#txtIdMarcoTapaCARFCM_Cat").val() !== '1') {
            componentes.push({
                id: "#txtIdMaterialMarcoTapaCARFCM_Cat",
                descripcion: "MATERIAL_MARCO_TAPA"
            }, {
                id: "#txtIdEstadoMarcoTapaCARFCM_Cat",
                descripcion: "ESTADO_MARCO_TAPA"
            });
        }
    }


    var mensaje = evaluarCamposVacios(componentes);
    if (isNotVacio(mensaje)) {
        setMensaje("#mensajeRFC_Cat", "CAMPOS FALTANTES EN CONEXI\xD3N DE AGUA: " + mensaje, MSG.FRACASO);
        return true;
    }
    /*Datos Conexi�n Desag�e*/
    $("#tabsFichaCatastralRFC_Cat").tabs("select", 8);
    componentes = [
        {
            id: "#txtIdSituacionCDRFCM_Cat",
            descripcion: "SITUACI\xD3N_CONEXI\xD3N"
        }, {
            id: "#txtIdUbicacionCajaCDRFCM_Cat",
            descripcion: "UBICACI\xD3N_CAJA"
        }, {
            id: "#txtIdDiametroCDRFCM_Cat",
            descripcion: "DI\xC1METRO_CONEXI\xD3N"
        }, {
            id: "#txtIdMarcoTapaCDRFCM_Cat",
            descripcion: "MARCO_TAPA"
        }];
    if ($("#txtIdMarcoTapaCDRFCM_Cat").val() !== '2') {//sin caja
        componentes.push({
            id: "#txtIdMaterialCajaCDRFCM_Cat",
            descripcion: "MATERIAL_CAJA"
        }, {
            id: "#txtIdEstadoCajaCDRFCM_Cat",
            descripcion: "ESTADO_CAJA"
        });
        if ($("#txtIdMarcoTapaCARFCM_Cat").val() === '3') {
            componentes.push({
                id: "#txtIdMaterialTapaCDRFCM_Cat",
                descripcion: "MATERIAL_TAPA"
            }, {
                id: "#txtIdEstadoTapaCDRFCM_Cat",
                descripcion: "ESTADO_TAPA"
            });
        }
    }

    var mensaje = evaluarCamposVacios(componentes);
    if (isNotVacio(mensaje)) {
        setMensaje("#mensajeRFC_Cat", "CAMPOS FALTANTES EN CONEXI\xD3N DE DESAG\xDCE: " + mensaje, MSG.FRACASO);
        return true;
    }
    /*Datos Complementarios*/
    $("#tabsFichaCatastralRFC_Cat").tabs("select", 9);
    componentes = [];
//        {
//            id: "#txtIdPistaRFCComp_Cat",
//            descripcion: "PISTA"
//        }];
    if ($("#txtIdPistaRFCComp_Cat").val() === '1') {
        componentes.push({
            id: "#txtIdMaterialPistaRFCComp_Cat",
            descripcion: "MATERIAL_PISTA"
        });
    }/*
    componentes.push({
        id: "#txtIdVeredaRFCComp_Cat",
        descripcion: "VEREDA"
    }, {
        id: "#txtIdPiscinaRFCComp_Cat",
        descripcion: "PISCINA"
    }, {
        id: "#txtIdNivelPresionRFCComp_Cat",
        descripcion: "NIVEL_PRESI\xD3N"
    }, {
        id: "#txtIdAguaConectadaInteriorRFCComp_Cat",
        descripcion: "AGUA_CONECTADA_INTERIOR"
    }, {
        id: "#txtIdDesagueConectadaInteriorRFCComp_Cat",
        descripcion: "DESAGUE_CONECTADO_INTERIOR"
    }, {
        id: "#txtIdCasaSirveNegocioRFCComp_Cat",
        descripcion: "CASA_SIRVE_NEGOCIO"
    }, {
        id: "#txtIdAreaNegocioPuntoAguaRFCComp_Cat",
        descripcion: "AREA_NEGOCIO_PUNTO_AGUA"
    }
    );*/
    /*DATOS DE ENTREVISTADO*/
    /*
     componentes.push({
     id: "#txtIdTipoDocEntrevistadoRFCComp_Cat",
     descripcion: "TIPO_DOCUMENTO"
     }, {
     id: "#txtDocEntrevistadoRFCComp_Cat",
     descripcion: "DOCUMENTO"
     }, {
     id: "#txtIdTipoRespEntrevistadoRFCComp_Cat",
     descripcion: "TIPO_RESP."
     }, {
     id: "#txtNombreEntrevistadoRFCComp_Cat",
     descripcion: "NOMBRES"
     }, {
     id: "#txtApPaternoEntrevistadoRFCComp_Cat",
     descripcion: "APELLIDO_PATERNO"
     }, {
     id: "#txtApMaternoEntrevistadoRFCComp_Cat",
     descripcion: "APELLIDO_MATERNO"
     });*/
    /*MEDIDAS DEL LOTE*/
    componentes.push({
        id: "#txtFronteraRFCComp_Cat",
        descripcion: "FRONTERA"
    }, {
        id: "#txtAreaDeLoteRFCComp_Cat",
        descripcion: "AREA_LOTE"
    }, {
        id: "#txtAreaConstruidaRFCComp_Cat",
        descripcion: "AREA_CONSTRUIDA"
    });
    /*UBICACION DE LA CONEXION DE AGUA Y DESAGUE*/
    if ($("#txtIdSituacionCARFCM_Cat").val() === '1') {
        componentes.push({
            id: "#txtDistLimiteIzqCajaAguaRFCComp_Cat",
            descripcion: "DIST_LIMITE_IZQUIERDO_AGUA"
        }, {
            id: "#txtDistFronteraCajaAguaRFCComp_Cat",
            descripcion: "DIST_FRONTERA_AGUA"
        });
    }
    var areaCons = $("#txtAreaConstruidaRFCComp_Cat").val();
    var areaLote = $("#txtAreaDeLoteRFCComp_Cat").val();
    if (parseInt($.trim(areaCons)) > parseInt($.trim(areaLote).length > 0 ? $.trim(areaLote) : "0")) {
        $("#txtAreaDeLoteRFCComp_Cat").focus();
        setMensaje("#mensajeRFC_Cat", "&Aacute;REA CONSTRUIDA NO DEBE SER MAYOR AL &Aacute;REA DE LOTE", 3);
        return true;
    }
    if ($("#txtIdSituacionCDRFCM_Cat").val() === '1') {
        componentes.push({
            id: "#txtDistLimiteIzqCajaDesagueRFCComp_Cat",
            descripcion: "DIST_LIMITE_IZQUIERDO_DESAGUE"
        }, {
            id: "#txtDistFronteraCajaDesagueRFCComp_Cat",
            descripcion: "DIST_FRONTERA_DESAGUE"
        });
    }

    var mensaje = evaluarCamposVacios(componentes);
    if (isNotVacio(mensaje)) {
        setMensaje("#mensajeRFC_Cat", "CAMPOS FALTANTES DATOS COMPLEMENTARIOS: " + mensaje, MSG.FRACASO);
        return true;
    }
    /*DATOS ENCUESTADOR / SUPERVISOR*/
    componentes = [
        {
            id: "#txtDniEncuestadorRFC_Cat",
            descripcion: "DNI_ENCUESTADOR"
        }, {
            id: "#txtFechaEncuestaRFC_Cat",
            descripcion: "FECHA_ENCUESTA"
        }, {
            id: "#txtDniSupervisorRFC_Cat",
            descripcion: "DNI_SUPERVISOR"
        }, {
            id: "#txtFechaSupervisionRFC_Cat",
            descripcion: "FECHA_SUPERVISI\xD3N"
        }, {
            id: "#txtDniDigitadorRFC_Cat",
            descripcion: "DNI_DIGITADOR"
        }
    ];
    var mensaje = evaluarCamposVacios(componentes);
    if (isNotVacio(mensaje)) {
        setMensaje("#mensajeRFC_Cat", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
        return true;
    }
    $("#tabsFichaCatastralRFC_Cat").tabs("select", 10);
    fn_ver_png("div_croquis_FCC", "div_salida_to_bd_base64_FCC", "hddURLD_FCC", false);
    return false;
}

function guardarFichaCatastralRFC_Cat() {
    var exito = false;
    var toFichaCatastral = getDatosFichaCatastralGuardarRFC_Cat();
    ajaxGeneral("guardarFichaCatastral.htm", {
        toFichaCatastral: JSON.stringify(toFichaCatastral)
    },
            function () {
                setMensaje("#mensajeRFC_Cat", "GUARDANDO DATOS DE LA FICHA CATASTRAL. ESPERE POR FAVOR ...", MSG.INFO);
                adcoui("#btnGuardarRFC_Cat", false);
                adcoui("#btnRegresarRFC_Cat", false);
                $("#txtHIdCorrFichaRFC_Cat").val("");
                bloqueaContenedor($("#divFichaCatastralRFC_Cat"));
            }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    var datar = JSON.parse(data);
                    setMensaje("#mensajeRFC_Cat", mensaje, MSG.INFO2);
                    $("#txtHIdCorrFichaRFC_Cat").val(datar);
                    exito = true;
                }, function (mensaje) {
            setMensaje("#mensajeRFC_Cat", mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensajeRFC_Cat", mensaje, MSG.EXCEPTION);
        });
    }, function () {
        desbloqueaContenedor($("#divFichaCatastralRFC_Cat"));
        console.log("Error");
    }, function () {
        adcoui("#btnGuardarRFC_Cat", !exito);
        adcoui("#btnRegresarRFC_Cat", true);
        adcoui("#btnImprimirRFC_Cat", exito);
        desbloqueaContenedor($("#divFichaCatastralRFC_Cat"));
        console.log("Completado");
    });
}

function getDatosFichaCatastralGuardarRFC_Cat() {
    var toFicha = {
        numeroFicha:$("#txtNumeroFichaRFCI_Cat").val(),
        numInscripcion: $("#txtHNumInscripcionRFC_Cat").val(),
        idProvincia: $("#txtProvinciaPredioRFCI_Cat").val(),
        idDistrito: $("#txtDistritoPredioRFCI_Cat").val(),
        idSector: $("#txtSectorPredioRFCI_Cat").val(),
        idManzana: $("#txtManzanaPredioRFCI_Cat").val(),
        lote: $("#txtLotePredioRFCI_Cat").val(),
        sublote: $("#txtSubLotePredioRFCI_Cat").val(),
        idEncuestador: $("#txtDniEncuestadorRFC_Cat").val(),
        fechaEncuesta: $("#txtFechaEncuestaRFC_Cat").val(),
        idSupervisor: $("#txtDniSupervisorRFC_Cat").val(),
        observaciones: $("#txtObservacionesRFC_Cat").val().toUpperCase(),
        idProvinciaNuevo: $("#txtNuevoProvinciaPredioRFCI_Cat").val(),
        idDistritoNuevo: $("#txtNuevoDistritoPredioRFCI_Cat").val(),
        idSectorNuevo: $("#txtNuevoSectorPredioRFCI_Cat").val(),
        idManzanaNuevo: $("#txtNuevoManzanaPredioRFCI_Cat").val(),
        loteNuevo: $("#txtNuevoLotePredioRFCI_Cat").val(),
        subloteNuevo: $("#txtNuevoSubLotePredioRFCI_Cat").val(),
        fechaSupervision: $("#txtFechaSupervisionRFC_Cat").val(),
        idTipoDocumentoEntrevistadoT: $("#txtIdTipoDocEntrevistadoRFCComp_Cat").val(),
        numDocumentoEntrevistado: $("#txtDocEntrevistadoRFCComp_Cat").val(),
        idTipoResponsableEntrevistadoT: $("#txtIdTipoRespEntrevistadoRFCComp_Cat").val(),
        nombresEntrevistado: $("#txtNombreEntrevistadoRFCComp_Cat").val().toUpperCase(),
        apellidoPaternoEntrevistado: $("#txtApPaternoEntrevistadoRFCComp_Cat").val().toUpperCase(),
        apellidoMaternoEntrevistado: $("#txtApMaternoEntrevistadoRFCComp_Cat").val().toUpperCase(),
        idTipoObservacionT: $("#txtIdTipoObservacionRFCI_Cat").val(),
        numInscripcionNuevo: $("#txtNumInscripcionNuevoRFCI_Cat").val(),
        latitud: $("#txtLatitudRFCComp_Cat").val(),
        longitud: $("#txtLongitudRFCComp_Cat").val(),
        toCliente: getTOClienteFichaRFC_Cat(),
        toPredio: getTOPredioFichaRFC_Cat(),
        toSuministro: getTOSuministroFichaRFC_Cat(),
        toMedidor: (valch("#chckTieneMedidorRFCM_Cat") ? getTOMedidorFichaRFC_Cat() : ""),
        croquis: $("#hddURLD_FCC").val()
    };
    return toFicha;
}

function getTOClienteFichaRFC_Cat() {
    return {
        idTipoDocT: $("#txtIdTipoDocTitularRFCC_Cat").val(),
        idCliente: $("#txtDocTitularRFCC_Cat").val(),
        nombres: $("#txtNombreTitularRFCC_Cat").val().toUpperCase(),
        apellidoPaterno: $("#txtApPaternoTitularRFCC_Cat").val().toUpperCase(),
        apellidoMaterno: $("#txtApMaternoTitularRFCC_Cat").val().toUpperCase(),
        razonSocial: $("#txtRazSocialTitularRFCC_Cat").val().toUpperCase(),
        telefono: $("#txtTelefonoTitularRFCC_Cat").val(),
        celular: $("#txtCelularTitularRFCC_Cat").val(),
        idTipoResponsableT: $("#txtIdTipoResponsableRFCC_Cat").val(),
        email: $("#txtEmailClienteRFCC_Cat").val(),
        flagNombresActualizados: valch("#chkCorregirNombresRFCC_Cat")
    };
}

function getTOPredioFichaRFC_Cat() {
    return {
        idEstadoPredioT: $("#txtIdEstadoPredioRFCP_Cat").val(),
        idTipoPropiedadT: $("#txtIdTipoPropiedadRFCP_Cat").val(),
        idTipoMaterialConstruccionT: $("#txtIdMatConstRFCP_Cat").val(),
        idTipoReservorioT: $("#txtIdTipoResRFCP_Cat").val(),
        numHabitantes: $("#txtNumHabitantesRFCP_Cat").val(),
        numPisos: $("#txtNumPisosRFCP_Cat").val(),
        flagHabitado: valch("#chckFlagHabitadoRFCP_Cat"),
        idSituacionPredioT: $("#txtIdSituacionPredioRFCP_Cat").val(),
        idTipoAbastecimientoT: $("#txtIdTipoAbastecimientoRFCP_Cat").val(),
        idTipoAlcantarilladoT: $("#txtIdTipoAlcantarilladoRFCP_Cat").val(),
        idTipoHuertoJardinT: $("#txtIdTipoHuertoJardinRFCP_Cat").val(),
        flagTienePista: ($.trim($("#txtIdPistaRFCComp_Cat").val()) === '' ? null : $("#txtIdPistaRFCComp_Cat").val() === '1'),
        idMaterialPistaT: $("#txtIdMaterialPistaRFCComp_Cat").val(),
        flagTieneVereda: ($.trim($("#txtIdVeredaRFCComp_Cat").val()) === '' ? null : $("#txtIdVeredaRFCComp_Cat").val() === '1'),
        flagTienePiscina: ($.trim($("#txtIdPiscinaRFCComp_Cat").val()) === '' ? null : $("#txtIdPiscinaRFCComp_Cat").val() === '1'),
        idNivelPresionT: $("#txtIdNivelPresionRFCComp_Cat").val(),
        flagConexionAguaExternaInterior: ($.trim($("#txtIdAguaConectadaInteriorRFCComp_Cat").val()) === '' ? null : $("#txtIdAguaConectadaInteriorRFCComp_Cat").val() === '1'),
        flagConexionDesagueExternaInterior: ($.trim($("#txtIdDesagueConectadaInteriorRFCComp_Cat").val()) === '' ? null : $("#txtIdDesagueConectadaInteriorRFCComp_Cat").val() === '1'),
        flagCasaSirveNegocio: ($.trim($("#txtIdCasaSirveNegocioRFCComp_Cat").val()) === '' ? null : $("#txtIdCasaSirveNegocioRFCComp_Cat").val() === '1'),
        flagAreaNegocioTienePuntoAgua: ($.trim($("#txtIdAreaNegocioPuntoAguaRFCComp_Cat").val()) === '' ? null : $("#txtIdAreaNegocioPuntoAguaRFCComp_Cat").val() === '1'),
        frontera: $("#txtFronteraRFCComp_Cat").val(),
        areaLote: $("#txtAreaDeLoteRFCComp_Cat").val(),
        areaConstruida: $("#txtAreaConstruidaRFCComp_Cat").val(),
        toPredioDireccion: {
            idProvincia: ($("#txtProvinciaPredioRFCI_Cat").val() !== "" ? $("#txtProvinciaPredioRFCI_Cat").val() : $("#txtNuevoProvinciaPredioRFCI_Cat").val()),
            idDistrito: ($("#txtDistritoPredioRFCI_Cat").val() !== "" ? $("#txtDistritoPredioRFCI_Cat").val() : $("#txtNuevoDistritoPredioRFCI_Cat").val()),
            numZona: $("#txtNumZonaDirRFCD_Cat").val(),
            numVia: $("#txtNumViaDirRFCD_Cat").val(),
            numeroMunicipal: $("#txtNumeroDirRFCD_Cat").val(),
            lote: $("#txtLoteDirRFCD_Cat").val(),
            piso: $("#txtPisoDirRFCD_Cat").val(),
            manzana: $("#txtMznDirRFCD_Cat").val().toUpperCase(),
            referencia: $("#txtRefDirRFCD_Cat").val().toUpperCase(),
            direccionCompleta: $("#txtDireccionRFCD_Cat").val().toUpperCase(),
            block: $("#txtBlockRFCD_Cat").val(),
            numero: $("#txtNumeroRFCD_Cat").val()
        }
    };
}

function getTOSuministroFichaRFC_Cat() {
    return {
        idTipoSuministroT: $("#txtIdTipoSuministroRFCP_Cat").val(),
        idTipoServicioT: $("#txtIdTipoServicioRFCP_Cat").val(),
        idCorrCategoriaPrincipal: $("#txtIdCategoriaPrincipalRFCP_Cat").val(),
        listUnidadesUso: getListaUnidadesUsoFichaRFC_Cat(),
        toConexionAgua: {
            idSituConAgua: $("#txtIdSituacionCARFCM_Cat").val(),
            idSituacionCajaAguaT: $("#txtIdSituacionCajaCARFCM_Cat").val(),
            idUbiCajaAgua: $("#txtIdUbicacionCajaCARFCM_Cat").val(),
            idDiametroConAgua: $("#txtIdDiametroCARFCM_Cat").val(),
            idMarcoTapaT: $("#txtIdMarcoTapaCARFCM_Cat").val(),
            idMaterialCajaAgua: $("#txtIdMaterialCajaCARFCM_Cat").val(),
            idMaterialMarcoTapaT: $("#txtIdMaterialMarcoTapaCARFCM_Cat").val(),
            idEstadoMarcoTapaT: $("#txtIdEstadoMarcoTapaCARFCM_Cat").val(),
            idMaterialConAgua: $("#txtIdMaterialConexCARFCM_Cat").val(),
            idEstadoCajaAguaT: $("#txtIdEstadoConservacionCajaCARFCM_Cat").val(),
            idExistenFugasT: $("#txtIdExistenFugasCARFCM_Cat").val(),
            idNivelPresionT: $("#txtIdNivelPresionRFCComp_Cat").val(),
            distanciaExtremoIzqCaja: $("#txtDistLimiteIzqCajaAguaRFCComp_Cat").val(),
            distanciaFronteraCaja: $("#txtDistFronteraCajaAguaRFCComp_Cat").val(),
            flagCajaVisible: !valch("#chkFlagCajaNoVisibleCARFCM_Cat")
        },
        toConexionDesague: {
            idSituCodesa: $("#txtIdSituacionCDRFCM_Cat").val(),
            idUbiCajaDesague: $("#txtIdUbicacionCajaCDRFCM_Cat").val(),
            idDiametroCodesa: $("#txtIdDiametroCDRFCM_Cat").val(),
            idMarcoTapaT: $("#txtIdMarcoTapaCDRFCM_Cat").val(),
            idMaterialCajaDesague: $("#txtIdMaterialCajaCDRFCM_Cat").val(),
            idMaterialTapaT: $("#txtIdMaterialTapaCDRFCM_Cat").val(),
            idEstadoTapaT: $("#txtIdEstadoTapaCDRFCM_Cat").val(),
            idEstadoCajaDesagueT: $("#txtIdEstadoCajaCDRFCM_Cat").val(),
            flagAtorosFugas: valch("#chckFlagAtoroFugasCDRFCM_Cat"),
            distanciaExtremoIzqCaja: $("#txtDistLimiteIzqCajaDesagueRFCComp_Cat").val(),
            distanciaFronteraCaja: $("#txtDistFronteraCajaDesagueRFCComp_Cat").val(),
            flagPoseeTrampaGrasa: valch("#chckFlagPoseeTrampaGrasaRFCVMA_Cat"),
            idLocalizacionTrampaGrasa: $("#txtIdLocalTrampaGrasaRFCVMA_Cat").val(),
            flagPuntoMuestreo: valch("#chckFlagPuntoMuestreoRFCVMA_Cat"),
            idLocalizacionPuntoMuestreo: $("#txtIdLocalPuntoMuestreoRFCVMA_Cat").val(),
            idCiuu: $("#txtIdCiiuRFCVMA_Cat").val(),
            descripcionCiuu: $("#txtDescCiiuRFCVMA_Cat").val().toUpperCase(),
            razonSocial: $("#txtRazonSocialRFCVMA_Cat").val().toUpperCase(),
            actividades: $("#txtPrincipalesActividadesPredioRFCVMA_Cat").val().toUpperCase(),
            flagCajaVisible: !valch("#chkFlagCajaNoVisibleCDRFCM_Cat")
        }
    };
}

function getListaUnidadesUsoFichaRFC_Cat() {
    var lista = $("#tblListUnidadesUsoRFCUU_Cat").getGridParam("data");
    var listaUU = [];
    var unidadUso;
    for (var i in lista) {
        unidadUso = lista[i];
        listaUU.push({
            numUnidadUso: unidadUso.numUnidadUso,
            idCategoria: unidadUso.idCategoria,
            numHabitantes: unidadUso.numHabitantes,
            tipoUso: (unidadUso.tipoUso).toUpperCase(),
            piso: unidadUso.piso,
            puntosAgua: unidadUso.puntosAgua,
            complemento: (unidadUso.complemento).toUpperCase(),
            flagNueva: unidadUso.nueva
        });
    }
    return listaUU;
}

function getTOMedidorFichaRFC_Cat() {
    return {
        idMedidor: $("#txtNumMedidorRFCM_Cat").val(),
        idDiametroMedidorT: $("#txtIdDiametroMedidorRFCM_Cat").val(),
        idEstadoMedidorT: $("#txtIdEstadoMedidorRFCM_Cat").val(),
        idMarcaMedidor: $("#txtIdMarcaMedidorRFCM_Cat").val(),
        idLlavesPasoT: $("#txtIdLlavesPasoMedidorRFCM_Cat").val(),
        idSeguridadMedidorT: $("#txtIdSeguridadMedidorRFCM_Cat").val(),
        idPosicionMedidorT: $("#txtIdPosicionMedidorRFCM_Cat").val(),
        lectura: $("#txtLecturaMedidorRFCM_Cat").val(),
        flagNumeroMedidorIlegible: valch("#chckNumMedidorIlegibleRFCM_Cat"),
        flagLecturaIlegible: valch("#chckLecturaIlegibleRFCM_Cat"),
        flagTieneMedidor: valch("#chckTieneMedidorRFCM_Cat")
    };
}

function imprimirFichaCatastralRFC_Cat() {
    setMensaje("#mensajeRFC_Cat", "", MSG.INFO2);
    var idCorrFicha = $("#txtHIdCorrFichaRFC_Cat").val();
    if (idCorrFicha.length === 0) {
        setMensaje("#mensajeRFC_Cat", "NO SE PUEDE IMPRIMIR FICHA CATASTRAL", MSG.FRACASO);
        return;
    }
    $.download('imprimirFichaCatastral.htm', 'filename=reporte&format=pdf&idCorrFicha=' + idCorrFicha, "btnImprimirRFC_Cat",
            "mensajeRFC_Cat", "IMPRIMIENDO FICHA CATASTRAL", "FICHA CATASTRAL IMPRESO CORRECTAMENTE", "OCURRIO UN ERROR AL IMPRIMIR FICHA CATASTRAL");
}

function adCorregirDatosCliente(valor) {
    mdch("#chkCorregirNombresRFCC_Cat", false);
    adco("#chkCorregirNombresRFCC_Cat", valor);
}

function iniciarComponentesSinSuministroRFC_Cat() {
    setTimeout(function () {
        $("#txtNumeroFichaRFCI_Cat").focus();
        setMensaje("#mensajeRFC_Cat", "SELECCIONE PROVINCIA Y DISTRITO COMO M\xCDNIMO", MSG.INFO);
    }, 500);
    dhTabs("#tabsFichaCatastralRFC_Cat", [2]);
    adco(".codCadIdenRFI_Cat", true);
    adco(".rstTitularBusqRFCC_Cat", true);
    $("#btnBuscarTitularRFCC_Cat").attr("value", "BUSCAR");
    $("#btnBuscarTitularRFCC_Cat").button({label: "BUSCAR"});
    estilizaBoton("#btnBuscarTitularRFCC_Cat", BTN.BUSCAR);
}


function quitarUnidadUsoRFCUU_Cat(numUnidadUso) {
    numUnidadusoSeleccionadaRFC_Cat = numUnidadUso;
    $("#dialog-ConfirmaQuitarUURFC_Cat").dialog("open");
}

function quitarUnidadUsoDeListaRFC_Cat() {
    var data = $("#tblListUnidadesUsoRFCUU_Cat").getGridParam('data');
    var newData = new Array();
    for (var i in data) {
        if (data[i].numUnidadUso != numUnidadusoSeleccionadaRFC_Cat) {
            newData.push(data[i]);
        }
    }
    $("#tblListUnidadesUsoRFCUU_Cat").clearGridData();
    $("#tblListUnidadesUsoRFCUU_Cat").setDataJQrid(newData);
    $("#tblListUnidadesUsoRFCUU_Cat").trigger('reloadGrid');
}
