/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var provinciaUsuarioMIIE_Mac;
var distritoUsuarioMIIE_Mac;
var cantTipoInstalacionMIIE_Mac = 9;
var cantEstadoInstalacionMIIE_Mac = 5;
var f_checkFlagInsIntMAII_Mac, f_UncheckFlagInsIntMAII_Mac, f_checkFlagInsExtMAII_Mac, f_UncheckFlagInsExtMAII_Mac;	

function inicializaMIIE_Mac(fecha, listaProvincias, usuarioProvincia, usuarioDistrito, listaTipoFugaCajaMedidor, listaEstadoSuministroInspeccion, listaTipoAbastecimientoInspeccion, listaPersonaPresenteTipo, listaTipoEstadoInstalacion, listaTipoInstalacion, listaUbicacionMedidor, listaDiametroMedidor, listaManzanaMunicipal) {
    provinciaUsuarioMIIE_Mac = usuarioProvincia;
    distritoUsuarioMIIE_Mac = usuarioDistrito;
    creaComponentesMIIE_Mac(fecha, listaProvincias, usuarioProvincia, usuarioDistrito, listaTipoFugaCajaMedidor, listaEstadoSuministroInspeccion, listaTipoAbastecimientoInspeccion, listaPersonaPresenteTipo, listaTipoEstadoInstalacion, listaTipoInstalacion, listaUbicacionMedidor, listaDiametroMedidor, listaManzanaMunicipal);
    asignaEventosMIIE_Mac();
}
function asignaEventosMIIE_Mac() {
    $("#txtNroDocumentoMIIE_Mac").focus();
    $(".inspInternaMIIE_Mac").attr("disabled", true);
    $(".inspExternaMIIE_Mac").attr("disabled", true);       
    buscaEscogeDocumento({
        input: "#txtNroDocumentoMIIE_Mac",
        btn: "#btnBuscarMIIE_Mac",
        tipo: TIPO_DOC_BED.RECLAMO
    });
    //saltoSiguiente("#txtNroInscripcionMIIE_Mac", "#txtNroReclamoMIIE_Mac","num");
    saltoSiguiente("#txtNroDocumentoMIIE_Mac", "#btnBuscarMIIE_Mac", "num");

    // Acta de Inspeccion Interna
    saltoSiguiente("#txtFechaMAII_Mac", "#txtHoraInicioMAII_Mac");
    saltoSiguiente("#txtHoraInicioMAII_Mac", "#txtHoraFinalMAII_Mac");
    saltoSiguiente("#txtHoraFinalMAII_Mac", "#txtNumActaMAII_Mac");
    saltoSiguiente("#txtNumActaMAII_Mac", "#txtNroMedidorMAII_Mac");

    saltoSiguiente("#txtNroMedidorMAII_Mac", "#txtIdDiametroMedidorMAII_Mac");
    saltoSiguiente("#txtIdDiametroMedidorMAII_Mac", "#txtUltimaLecturaMAII_Mac");
    saltoSiguiente("#txtUltimaLecturaMAII_Mac", "#txtUUSocialMAII_Mac");
    saltoSiguiente("#txtUUSocialMAII_Mac", "#txtUUDomesticoMAII_Mac");
    saltoSiguiente("#txtUUDomesticoMAII_Mac", "#txtUUComercialMAII_Mac");
    saltoSiguiente("#txtUUComercialMAII_Mac", "#txtUUIndustrialMAII_Mac");
    saltoSiguiente("#txtUUIndustrialMAII_Mac", "#txtUUEstatalMAII_Mac");


    saltoSiguiente("#txtLoteMAII_Mac", "#txtNumeroMAII_Mac");

    saltoSiguiente("#txtUUOcupadasSocialMAII_Mac", "#txtUUOcupadasDomesticoMAII_Mac");
    saltoSiguiente("#txtUUOcupadasDomesticoMAII_Mac", "#txtUUOcupadasComercialMAII_Mac");
    saltoSiguiente("#txtUUOcupadasComercialMAII_Mac", "#txtUUOcupadasIndustrialMAII_Mac");
    saltoSiguiente("#txtUUOcupadasIndustrialMAII_Mac", "#txtUUOcupadasEstatalMAII_Mac");
    saltoSiguiente("#txtUUOcupadasEstatalMAII_Mac", "#txtUUDesocupadasSocialMAII_Mac");
    saltoSiguiente("#txtUUDesocupadasSocialMAII_Mac", "#txtUUDesocupadasDomesticoMAII_Mac");
    saltoSiguiente("#txtUUDesocupadasDomesticoMAII_Mac", "#txtUUDesocupadasComercialMAII_Mac");
    saltoSiguiente("#txtUUDesocupadasComercialMAII_Mac", "#txtUUDesocupadasIndustrialMAII_Mac");
    saltoSiguiente("#txtUUDesocupadasIndustrialMAII_Mac", "#txtUUDesocupadasEstatalMAII_Mac");

    saltoSiguiente("#txtPersonaInspeccionMAII_Mac", "#txtIdDocumentoMAII_Mac");
    saltoSiguiente("#txtIdDocumentoMAII_Mac", "#txtIdTipoPersonaMAII_Mac");
    saltoSiguiente("#txtIdTipoPersonaMAII_Mac", "#txtObservacionesPersonaMAII_Mac");

    //Acta de Inspeccion Externa 

    saltoSiguiente("#txtFechaMAIE_Mac", "#txtHoraInicioMAIE_Mac");
    saltoSiguiente("#txtHoraInicioMAIE_Mac", "#txtHoraFinalMAIE_Mac");
    saltoSiguiente("#txtHoraFinalMAIE_Mac", "#txtNumActaMAIE_Mac");
    saltoSiguiente("#txtNumActaMAIE_Mac", "#txtNroMedidorMAIE_Mac");

    saltoSiguiente("#txtNroMedidorMAIE_Mac", "#txtIdDiametroMedidorMAIE_Mac");
    saltoSiguiente("#txtIdDiametroMedidorMAIE_Mac", "#txtUltimaLecturaMAIE_Mac");
    saltoSiguiente("#txtUltimaLecturaMAIE_Mac", "#txtIdUbicacionCajaMAIE_Mac");

    saltoSiguiente("#txtNroHorasMAIE_Mac", "#txtObservacionesSuministroMAIE_Mac");

    saltoSiguiente("#txtPersonaInspeccionMAIE_Mac", "#txtIdDocumentoMAIE_Mac");
    saltoSiguiente("#txtIdDocumentoMAIE_Mac", "#txtIdTipoPersonaMAIE_Mac");
    saltoSiguiente("#txtIdTipoPersonaMAIE_Mac", "#txtObservacionesPersonaMAIE_Mac");

    for (var i = 1; i <= cantEstadoInstalacionMIIE_Mac; i++) {
        for (var j = 1; j <= cantTipoInstalacionMIIE_Mac; j++) {
            if (j < cantTipoInstalacionMIIE_Mac) {
                saltoSiguiente("#txtInstal" + i + j + "MAII_Mac", "#txtInstal" + i + (j + 1) + "MAII_Mac");
            } else {
                if (i < cantEstadoInstalacionMIIE_Mac) {
                    saltoSiguiente("#txtInstal" + i + j + "MAII_Mac", "#txtInstal" + (i + 1) + "1MAII_Mac");
                } else {
                    saltoSiguiente("#txtInstal" + i + j + "MAII_Mac", "#btnCalcularTotalesInstalacionesMAII_Mac");
                }
            }
        }
    }
    saltoSiguiente("#btnCalcularTotalesInstalacionesMAII_Mac", "#txtObservacionesMAII_Mac");

    $(".medidorEnCasoFuga").hide();
    $("#rdMedidorFugaCajaSiMAIE_Mac").click(function () {
        $(".medidorEnCasoFuga").show();
        $("#txtIdMedidorFugaCajaLugarMAIE_Mac").focus();
    });
    $("#rdMedidorFugaCajaNoMAIE_Mac").click(function () {
        $(".medidorEnCasoFuga").hide();
        $("#txtIdUbicacionCajaMAIE_Mac").focus();
    });
    /*$("#rdBusquedaXNumReclamoMIIE_Mac").click(function(){
     $("#txtNroDocumentoMIIE_Mac").focus();
     buscaEscogeDocumento({
     input:"#txtNroDocumentoMIIE_Mac",
     btn:"#btnBuscarMIIE_Mac",
     tipo:TIPO_DOC_BED.RECLAMO
     });
     });
     $("#rdBusquedaXNumReconsideracionMIIE_Mac").click(function(){
     $("#txtNroDocumentoMIIE_Mac").focus();
     buscaEscogeDocumento({
     input:"#txtNroDocumentoMIIE_Mac",
     btn:"#btnBuscarMIIE_Mac",
     tipo:TIPO_DOC_BED.RECONSIDERACION
     });
     });*/
    $("#btnCalcularTotalesInstalacionesMAII_Mac").click(function () {
        calculaTotalInstalacionesMIIE_Mac();
    });

    $("#btnBuscarMIIE_Mac").click(function () {
        limpiarComponentesMIIE_Mac();
        $("#btnBuscarMIIE_Mac").blur();
        var data = [
            {
                id: "#txtNroDocumentoMIIE_Mac",
                descripcion: "N&Uacute;MERO_DE_DOCUMENTO"
            }
        ];
        var mensaje = evaluarCamposVacios(data);
        if ($.trim(mensaje).length != 0) {
            $("#msjMIIE_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            buscarInspeccionInternaExternaMIIE_Mac();
        }
    });
    $("#btnGuardarMIIE_Mac").click(function () {
        validarDatosMIIE_Mac();
    });

    f_checkFlagInsIntMAII_Mac = function () {
        $("#tabMAII_Mac").tabs({
            disabled: false
        });
        $("#tabMAII_Mac").tabs({
            selected: 0
        });
        $(".inspInternaPersonaPresenteMIIE_Mac").attr("disabled", false);
        //$(".clDatosMedidorIntExt").attr("disabled", false);
    };
    f_UncheckFlagInsIntMAII_Mac = function () {
        //unchecked insp int
        $("#tabMAII_Mac").tabs({
            selected: 3
        });
        $("#tabMAII_Mac").tabs({
            disabled: [0, 1, 2]
        });
        $(".inspInternaPersonaPresenteMIIE_Mac").attr("disabled", true);
        $(".inspInternaPersonaPresenteMIIE_Mac").val("");
        $("#txtObservacionesPersonaMAII_Mac").attr("disabled", false);
        $("#txtObservacionesPersonaMAII_Mac").focus();
    };
    f_checkFlagInsExtMAII_Mac = function () {
        $("#tabMAIE_Mac").tabs({
            disabled: false
        });
        $("#tabMAIE_Mac").tabs({
            selected: 0
        });
        $(".inspExternaPersonaPresenteMIIE_Mac").attr("disabled", false);        
        //if($("#chkMedidorMAII_Mac").is(":checked")) $("#chkMedidorMAIE_Mac").click();
    };
    f_UncheckFlagInsExtMAII_Mac = function () {
        $("#tabMAIE_Mac").tabs({
            selected: 3
        });
        $("#tabMAIE_Mac").tabs({
            disabled: [0, 1, 2]
        });
        $(".inspExternaPersonaPresenteMIIE_Mac").attr("disabled", true);
        $(".inspExternaPersonaPresenteMIIE_Mac").val("");
        $("#txtObservacionesPersonaMAIE_Mac").attr("disabled", false);
        $("#txtObservacionesPersonaMAIE_Mac").focus();
    };

    $("#chkFlagInsIntMAII_Mac, #chkFlagInsExtMAII_Mac").change(function () {        
        var idInput = $(this).attr('id');        
        if ($(this).is(":checked")) {
            if (idInput === "chkFlagInsIntMAII_Mac") {
                f_checkFlagInsIntMAII_Mac();
                /*$("#tabMAII_Mac").tabs({
                    disabled: false
                });
                $("#tabMAII_Mac").tabs({
                    selected: 0
                });
                $(".inspInternaPersonaPresenteMIIE_Mac").attr("disabled", false);*/
            } else {
                f_checkFlagInsExtMAII_Mac();
                /*$("#tabMAIE_Mac").tabs({
                    disabled: false
                });
                $("#tabMAIE_Mac").tabs({
                    selected: 0
                });
                $(".inspExternaPersonaPresenteMIIE_Mac").attr("disabled", false);*/
            }
        } else {
            
            if (idInput === "chkFlagInsIntMAII_Mac") {
                f_UncheckFlagInsIntMAII_Mac();
                /*$("#tabMAII_Mac").tabs({
                    selected: 3
                });
                $("#tabMAII_Mac").tabs({
                    disabled: [0, 1, 2]
                });
                $(".inspInternaPersonaPresenteMIIE_Mac").attr("disabled", true);
                $("#txtObservacionesPersonaMAII_Mac").attr("disabled", false);
                $("#txtObservacionesPersonaMAII_Mac").focus();*/

            } else {
                f_UncheckFlagInsExtMAII_Mac();
                /*$("#tabMAIE_Mac").tabs({
                    selected: 3
                });
                $("#tabMAIE_Mac").tabs({
                    disabled: [0, 1, 2]
                });
                $(".inspExternaPersonaPresenteMIIE_Mac").attr("disabled", true);
                $("#txtObservacionesPersonaMAIE_Mac").attr("disabled", false);
                $("#txtObservacionesPersonaMAIE_Mac").focus();*/
            }
        }
    });
    $("#txtNroMedidorMAII_Mac").keyup(function (){
        $("#txtNroMedidorMAIE_Mac").val($("#txtNroMedidorMAII_Mac").val());
    });
    $("#txtUltimaLecturaMAII_Mac").keyup(function (){
        $("#txtUltimaLecturaMAIE_Mac").val($("#txtUltimaLecturaMAII_Mac").val());
    });
    $("#txtPersonaInspeccionMAII_Mac").keyup(function (){
        $("#txtPersonaInspeccionMAIE_Mac").val($("#txtPersonaInspeccionMAII_Mac").val());
    });
    $("#txtIdDocumentoMAII_Mac").keyup(function (){
        $("#txtIdDocumentoMAIE_Mac").val($("#txtIdDocumentoMAII_Mac").val());
    });
    $("#txtObservacionesPersonaMAII_Mac").keyup(function (){
        $("#txtObservacionesPersonaMAIE_Mac").val($("#txtObservacionesPersonaMAII_Mac").val());
    });
    $("input[name=rdPersonaReclamanteMAII_Mac]").change(function () {
        if ($("#rdPersonaReclamanteSiMAII_Mac").is(":checked")) {
            $("#rdPersonaReclamanteSiMAIE_Mac").attr("checked", true);
        } else {
            $("#rdPersonaReclamanteNoMAIE_Mac").attr("checked", true);
        }
    });
    checkChangeAutoIncluyentes("#chkMedidorMAII_Mac", "#chkMedidorMAIE_Mac", true, false);
    $("#chkMedidorMAII_Mac, #chkMedidorMAIE_Mac").change(function () {       
        var idInput = $(this).attr("id");
       if($(this).is(":checked")){
           if (idInput === "chkMedidorMAII_Mac") {
               $(".clDatosMedidorInt").attr("disabled", false);
               if($("#chkFlagInsExtMAII_Mac").is(":checked")){
                   $("#chkMedidorMAIE_Mac").attr("checked", true);                   
                   $(".clDatosMedidorExt").attr("disabled", false);
               }
           }else{
               $(".clDatosMedidorExt").attr("disabled", false);
               if($("#chkFlagInsIntMAII_Mac").is(":checked")){
                   $("#chkMedidorMAII_Mac").attr("checked", true);
                   $(".clDatosMedidorInt").attr("disabled", false);
               }              
           }
           $("#rdMedidorFuncionaSiMAIE_Mac").attr("disabled", false);
           $("#rdMedidorFuncionaNoMAIE_Mac").attr("disabled", false);
           
       }else{
           if (idInput === "chkMedidorMAII_Mac") {               
               $(".clDatosMedidorInt").val("");
               $(".clDatosMedidorInt").attr("disabled", true);
               if($("#chkFlagInsExtMAII_Mac").is(":checked")){
                   $("#chkMedidorMAIE_Mac").attr("checked", false);
                   $(".clDatosMedidorExt").val("");
                   $(".clDatosMedidorExt").attr("disabled", true);
               }
           }else{               
               $(".clDatosMedidorExt").val("");
               $(".clDatosMedidorExt").attr("disabled", true);              
               if($("#chkFlagInsExtMAII_Mac").is(":checked")){
                   $("#chkMedidorMAII_Mac").attr("checked", false);
                   $(".clDatosMedidorInt").val("");
                   $(".clDatosMedidorInt").attr("disabled", true);
               }
           }
            $("#rdMedidorFuncionaSiMAIE_Mac").attr("disabled", true);
           $("#rdMedidorFuncionaNoMAIE_Mac").attr("disabled", true);
       }       
    });
        
}
function buscarInspeccionInternaExternaMIIE_Mac() {
    var tipoBusqueda = 1;//Siempre será inspección por reclamo
    /*if($("#rdBusquedaXNumReclamoMIIE_Mac").is(":checked")){
     tipoBusqueda = 1;
     }*/
    /*if($("#rdBusquedaXNumReconsideracionMIIE_Mac").is(":checked")){
     tipoBusqueda = 2;
     }*/
    var data = {
        tipoBusqueda: tipoBusqueda,
        numDocumento: $("#txtNroDocumentoMIIE_Mac").val()
    };
    ajaxGeneral("buscarInspeccionInternaExterna.htm", data, function () {
        adcoui("#btnBuscarMIIE_Mac", false);
        setMensaje("#msjMIIE_Mac", "BUSCANDO INSPECCIONES DEL RECLAMO...", 1);
    },
            function (datar) {
                ejecutarSuccessDefault(datar, function (msg, datar) {
                    var data = JSON.parse(datar);
                    $("#hddNroDocumentoMIIE_Mac").val($("#txtNroDocumentoMIIE_Mac").val());
                    $("#hddTipoBusquedaMIIE_Mac").val(tipoBusqueda);
                    $(".inspInternaMIIE_Mac").attr("disabled", false);
                    $(".inspExternaMIIE_Mac").attr("disabled", false);
                    completaDatosInspeccionInternaMIIE_Mac(data.inspeccionInterna);
                    completaDatosInspeccionExternaMIIE_Mac(data.inspeccionExterna);
                    setMensaje("#msjMIIE_Mac", msg, 2);                    
                    adcoui("#btnBuscarMIIE_Mac", true);
                    adcoui("#btnGuardarMIIE_Mac", true);
                    adcoui("#btnCalcularTotalesInstalacionesMAII_Mac", true);
                    $("#txtNroDocumentoMIIE_Mac").focus();
                    $("#hidFechaHoraInicioAtencionRARS_mac").val(data.fechaHoraInicioAtencion);
                },
                        function (msg) {
                            setMensaje("#msjMIIE_Mac", msg, 2);
                            $("#txtNroDocumentoMIIE_Mac").focus();
                        },
                        function (msg) {
                            setMensaje("#msjMIIE_Mac", msg, 2);
                            adcoui("#btnBuscarMIIE_Mac", true);
                            $("#txtNroDocumentoMIIE_Mac").focus();
                        });
            },
            function (a, b, errorThrow) {
                setMensaje("#msjMIIE_Mac", errorThrow, 0);
                $("#txtNroDocumentoMIIE_Mac").focus();
            },
            function () {
                adcoui("#btnBuscarMIIE_Mac", true);
            });
}
function completaDatosInspeccionInternaMIIE_Mac(data) {

    $("#txtNumeroInscripcionMAII_Mac").val(data.numInscripcion);
    $("#txtApPaternoReclamanteMAII_Mac").val(data.apPaterno);
    $("#txtApMaternoReclamanteMAII_Mac").val(data.apMaterno);
    $("#txtNombreReclamanteMAII_Mac").val(data.nombres);

    $("#txtApPaternoReclamanteMAIE_Mac").val(data.apPaterno);
    $("#txtApMaternoReclamanteMAIE_Mac").val(data.apMaterno);
    $("#txtNombreReclamanteMAIE_Mac").val(data.nombres);

    $("#txtNroDocumentoReclamanteMAII_Mac").val(data.dni);
    $("#txtRazonSocialReclamanteMAII_Mac").val(data.razonSocial);

    $("#txtUbicaPredioMAII_Mac").val(data.via);
    $("#txtNroPredioMAII_Mac").val(data.numero);
    $("#txtMzPredioMAII_Mac").val(data.manzana);
    $("#txtLotePredioMAII_Mac").val(data.lote);
    $("#txtUrbBarrioPredioMAII_Mac").val(data.zona);
    $("#txtProvinciaPredioMAII_Mac").val(data.nombreProvincia);
    $("#txtDistritoPredioMAII_Mac").val(data.nombreDistrito);

    $("#txtFechaMAII_Mac").val(data.sFecha);
    //console.log("data.sHoraInicioI: " + data.sHoraInicio);
    //console.log("data.sHoraFinI: " + data.sHoraFin);
    $("#txtHoraInicioMAII_Mac").val(data.sHoraInicio);
    $("#txtHoraFinalMAII_Mac").val(data.sHoraFin);
    $("#txtNumActaMAII_Mac").val(data.numActa);

    if(data.idMedidor === ""){
        $("#chkMedidorMAII_Mac").attr("checked", false);
        $(".clDatosMedidorInt").attr("disabled", true);
    }else{
        $("#chkMedidorMAII_Mac").attr("checked", true);
        $("#txtNroMedidorMAII_Mac").val(data.idMedidor);
        asignarValorAC("#txtIdDiametroMedidorMAII_Mac", "#txtDescDiametroMedidorMAII_Mac", data.diametroMedidor);
        $("#txtUltimaLecturaMAII_Mac").val(data.medidorUltimaLectura);   
    }    

    $("#txtUUSocialMAII_Mac").val(data.nroSocial);
    $("#txtUUDomesticoMAII_Mac").val(data.nroDomestica);
    $("#txtUUComercialMAII_Mac").val(data.nroComercial);
    $("#txtUUIndustrialMAII_Mac").val(data.nroIndustrial);
    $("#txtUUEstatalMAII_Mac").val(data.nroEstatal);
    
    if(data.NIdProvincia != 0 ){
        asignarValorAC("#txtIdProvinciaMAII_Mac", "#txtDescProvinciaMAII_Mac", data.NIdProvincia);
        var funcionDistritoMIIE_Mac = funcionAutoCompDistritoMIIE_Mac(data.NIdProvincia);
        obtenerDistritos(data.NIdProvincia, data.NIdDistrito, "#txtIdDistritoMAII_Mac", "#txtDescDistritoMAII_Mac",null, 
                null, true, false);
        funcionDistritoMIIE_Mac(data.NIdDistrito);
        asignarValorAC("#txtIdDistritoMAII_Mac", "#txtDescDistritoMAII_Mac", data.NIdDistrito);
        asignarValorACConTipo("#txtNumZonaMAII_Mac", "#txtDescZonaMAII_MAc", "#txtTipoZonaMAII_Mac", data.NZona);
        asignarValorACConTipo("#txtNumViaMAII_Mac", "#txtDescViaMAII_Mac", "#txtTipoViaMAII_Mac", data.NVia);
    }

    $("#txtMznMAII_Mac").val(data.NManzana);
    $("#txtLoteMAII_Mac").val(data.NLote);
    $("#txtNumeroMAII_Mac").val(data.NNumero);

    $("#txtUUOcupadasSocialMAII_Mac").val(data.nroSocialOcupada);
    $("#txtUUDesocupadasSocialMAII_Mac").val(data.nroSocialDesocupada);
    $("#txtUUOcupadasDomesticoMAII_Mac").val(data.nroDomesticaOcupada);
    $("#txtUUDesocupadasDomesticoMAII_Mac").val(data.nroDomesticaDesocupada);
    $("#txtUUOcupadasComercialMAII_Mac").val(data.nroComercialOcupada);
    $("#txtUUDesocupadasComercialMAII_Mac").val(data.nroComercialDesocupada);
    $("#txtUUOcupadasIndustrialMAII_Mac").val(data.nroIndustrialOcupada);
    $("#txtUUDesocupadasIndustrialMAII_Mac").val(data.nroIndustrialDesocupada);
    $("#txtUUOcupadasEstatalMAII_Mac").val(data.nroEstatalOcupada);
    $("#txtUUDesocupadasEstatalMAII_Mac").val(data.nroEstatalDesocupada);
    data.idEstadoAbastecimientoInspeccionT == 1 ? $("#rdConAbastMAII_Mac").attr("checked", true) : $("#rdSinAbastMAII_Mac").attr("checked", true);

    $("#txtPersonaInspeccionMAII_Mac").val(data.personaPresenteNombres);
    $("#txtIdDocumentoMAII_Mac").val(data.personaPresenteDni);
    data.personaPresenteFlagEsReclamante ? $("#rdPersonaReclamanteSiMAII_Mac").attr("checked", true) : $("#rdPersonaReclamanteNoMAII_Mac").attr("checked", true);
    asignarValorAC("#txtIdTipoPersonaMAII_Mac", "#txtDescTipoPersonaMAII_Mac", data.idPersonaPresenteTipoT);
    $("#txtObservacionesPersonaMAII_Mac").val(data.personaPresenteObservaciones);

    var instalaciones = data.instalaciones;
    for (var v in instalaciones) {
        $("#txtInstal"+instalaciones[v].idTipoEstadoInstalacionT+instalaciones[v].idTipoInstalacionT+"MAII_Mac").val(instalaciones[v].cantidad);        
    }
    calculaTotalInstalacionesMIIE_Mac();
    $("#txtObservacionInstalacionesMAII_Mac").val(data.observacionInstalaciones);
    $("#chkFugasVisiblesMAII_Mac").attr("checked", data.flagFugasVisibles);
    $("#chkFugasNoVisiblesMAII_Mac").attr("checked", data.flagFugasNovisibles);
    $("#chkFlagInsIntMAII_Mac").attr("checked", data.flagInspeccionInternaRealizada);//para que el clik lo active
    //$("#chkFlagInsIntMAII_Mac").click();
    if (!data.flagInspeccionInternaRealizada)
        f_UncheckFlagInsIntMAII_Mac();
    
    else f_checkFlagInsIntMAII_Mac();
}
function completaDatosInspeccionExternaMIIE_Mac(data) {
    $("#txtNumeroInscripcionMAIE_Mac").val(data.numInscripcion);
    $("#txtFechaMAIE_Mac").val(data.sFecha);
    //console.log("data.sHoraInicioE: " + data.sHoraInicio);
    //console.log("data.sHoraFinE: " + data.sHoraFin);
    $("#txtHoraInicioMAIE_Mac").val(data.sHoraInicio);
    $("#txtHoraFinalMAIE_Mac").val(data.sHoraFin);
    $("#txtNumActaMAIE_Mac").val(data.numActa);
    
    if(data.idMedidor === ""){
        $("#chkMedidorMAIE_Mac").attr("checked", false);
        $(".clDatosMedidorExt").attr("disabled", true);        
    }else{
        $("#chkMedidorMAIE_Mac").attr("checked", true);
        $("#txtNroMedidorMAIE_Mac").val(data.idMedidor);
        asignarValorAC("#txtIdDiametroMedidorMAIE_Mac", "#txtDescDiametroMedidorMAIE_Mac", data.idDiametroT);
        $("#txtUltimaLecturaMAIE_Mac").val(data.medidorLectura === -1 ? "" : data.medidorLectura);
    }    
    
    data.flagFunciona ? $("#rdMedidorFuncionaSiMAIE_Mac").attr("checked", true) : $("#rdMedidorFuncionaNoMAIE_Mac").attr("checked", true);
    data.flagFugaEnCaja ? $("#rdMedidorFugaCajaSiMAIE_Mac").attr("checked", true) : $("#rdMedidorFugaCajaNoMAIE_Mac").attr("checked", true);
    if (data.flagFugaEnCaja) {
        $("#rdMedidorFugaCajaSiMAIE_Mac").attr("checked", true)
        asignarValorAC("#txtIdMedidorFugaCajaLugarMAIE_Mac", "#txtDescMedidorFugaCajaLugarMAIE_Mac", data.idTipoFugaCajaMedidorT);
        $(".medidorEnCasoFuga").show();
    } else {
        $("#rdMedidorFugaCajaNoMAIE_Mac").attr("checked", true);
        $(".medidorEnCasoFuga").hide();
    }
    asignarValorAC("#txtIdUbicacionCajaMAIE_Mac", "#txtDescUbicacionCajaMAIE_Mac", data.idUbicacionCajaAguaT);
    $("#txtObservacionesMedidorMAIE_Mac").val(data.observacionesMedidor);

    asignarValorAC("#txtIdEstadoSuministroMAIE_Mac", "#txtDescEstadoSuministroMAIE_Mac", data.idEstadoSuministroInspeccionT);
    asignarValorAC("#txtIdTipoAbastecimientoMAIE_Mac", "#txtDescTipoAbastecimientoMAIE_Mac", data.idTipoAbastecimientoInspeccionT);
    $("#txtNroHorasMAIE_Mac").val(data.numeroHorasServicio === -1 ? "" : data.numeroHorasServicio);
    $("#txtObservacionesSuministroMAIE_Mac").val(data.observacionesSuministro);

    $("#txtPersonaInspeccionMAIE_Mac").val(data.personaPresenteNombres);
    $("#txtIdDocumentoMAIE_Mac").val(data.personaPresenteDni);
    data.personaPresenteFlagEsReclamante ? $("#rdPersonaReclamanteSiMAIE_Mac").attr("checked", true) : $("#rdPersonaReclamanteNoMAIE_Mac").attr("checked", true);
    asignarValorAC("#txtIdTipoPersonaMAIE_Mac", "#txtDescTipoPersonaMAIE_Mac", data.idPersonaPresenteTipoT);
    $("#txtObservacionesPersonaMAIE_Mac").val(data.personaPresenteObservaciones);

    $("#chkFugasVisiblesMAIE_Mac").attr("checked", data.flagFugaVisible);
    $("#chkFugasNoVisiblesMAIE_Mac").attr("checked", data.flagFugaNoVisible);
    $("#chkPresionNormalMAIE_Mac").attr("checked", data.flagPresionNormal);
    $("#chkConexionClandestinaMAIE_Mac").attr("checked", data.flagConexionClandestina);
    $("#txtNroPisosMAIE_Mac").val(data.numeroPisos === -1 ? "" : data.numeroPisos);
    $("#chkFlagInsExtMAII_Mac").attr("checked", data.flagInspeccionExternaRealizada);//para que el clik lo active
    //$("#chkFlagInsExtMAII_Mac").click();
    if (!data.flagInspeccionExternaRealizada) f_UncheckFlagInsExtMAII_Mac();
    else f_checkFlagInsExtMAII_Mac();
}
function camposDatosInspeccionInternaMIIE_Mac() {
    var campos = [
        {
            id: "#txtFechaMAII_Mac",
            descripcion: "FECHA_INSPECCI&Oacute;N"
        },
        {
            id: "#txtHoraInicioMAII_Mac",
            descripcion: "HORA_INICIO_INSPECCI&Oacute;N"
        }
        ,
        {
            id: "#txtHoraFinalMAII_Mac",
            descripcion: "HORA_FINAL_INSPECCI&Oacute;N"
        }
    ];

    var mensaje = evaluarCamposVacios(campos);
    if (mensaje.length > 0) {
        setMensaje("#msjMIIE_Mac", "CAMPOS FALTANTES EN ACTA INSPECCI\xd3N INTERNA: " + mensaje, 3);
        $("#tabInspMIIE_Mac").tabs({
            selected: 0
        });
        return false;
    }

    //Si no hay inspección que no sean obligatorios estos campos
    if ($("#chkFlagInsIntMAII_Mac").is(":checked")) {        
        if($("#chkMedidorMAII_Mac").is(":checked")){            
            var campos = [
                {
                    id: "#txtNroMedidorMAII_Mac",
                    descripcion: "N&deg;_MEDIDOR"
                },
                {
                    id: "#txtIdDiametroMedidorMAII_Mac",
                    descripcion: "DI&Aacute;METRO_MEDIDOR"
                },
                {
                    id: "#txtUltimaLecturaMAII_Mac",
                    descripcion: "&Uacute;LTIMA_LECTURA"
                }
            ];
            var mensaje = evaluarCamposVacios(campos);
            if (mensaje.length > 0) {
                setMensaje("#msjMIIE_Mac", "CAMPOS FALTANTES EN INSPECCI\xd3N INTERNA, DATOS DEL MEDIDOR: " + mensaje, 3);
                $("#tabMAII_Mac").tabs({
                    selected: 0
                });
                return false;
            }
        }

        var campos = [
            {
                id: "#txtIdProvinciaMAII_Mac",
                descripcion: "PROVINCIA_PREDIO"
            },
            {
                id: "#txtIdDistritoMAII_Mac",
                descripcion: "DISTRITO_PREDIO"
            },
            {
                id: "#txtNumZonaMAII_Mac",
                descripcion: "ZONA_PREDIO"
            },
            {
                id: "#txtNumViaMAII_Mac",
                descripcion: "VIA_PREDIO"
            }
        ];
        var mensaje = evaluarCamposVacios(campos);
        if (mensaje.length > 0) {
            setMensaje("#msjMIIE_Mac", "CAMPOS FALTANTES EN INSPECCI\xd3N INTERNA, ACTUALIZACI\xd3N DE PREDIO: " + mensaje, 3);
            $("#tabMAII_Mac").tabs({
                selected: 1
            });
            return false;
        }

        var campos = [
            {
                id: "#txtPersonaInspeccionMAII_Mac",
                descripcion: "NOMBRE_PERSONA_PRESENTE"
            },
            {
                id: "#txtIdDocumentoMAII_Mac",
                descripcion: "DOCUMENTO_PERSONA_PRESENTE"
            },
            {
                id: "#txtIdTipoPersonaMAII_Mac",
                descripcion: "TIPO_PERSONA_PRESENTE"
            }
        ];
        var mensaje = evaluarCamposVacios(campos);
        if (mensaje.length > 0) {
            setMensaje("#msjMIIE_Mac", "CAMPOS FALTANTES EN INSPECCI\xd3N INTERNA, PERSONA PRESENTE: " + mensaje, 3);
            $("#tabMAII_Mac").tabs({
                selected: 3
            });
            return false;
        }
    } else {
        var campos = [
            {
                id: "#txtObservacionesPersonaMAII_Mac",
                descripcion: "OBSERVACIONES"
            }
        ];
        var mensaje = evaluarCamposVacios(campos);
        if (mensaje.length > 0) {
            setMensaje("#msjMIIE_Mac", "CAMPOS FALTANTES EN INSPECCI\xd3N INTERNA, PERSONA PRESENTE: " + mensaje, 3);
            $("#tabMAII_Mac").tabs({
                selected: 3
            });
            return false;
        }
    }
    return true;
}
function camposDatosInspeccionExternaMIIE_Mac() {
    var campos = [
        {
            id: "#txtFechaMAIE_Mac",
            descripcion: "FECHA_INSPECCI&Oacute;N"
        },
        {
            id: "#txtHoraInicioMAIE_Mac",
            descripcion: "HORA_INICIO_INSPECCI&Oacute;N"
        },
        {
            id: "#txtHoraFinalMAIE_Mac",
            descripcion: "HORA_FINAL_INSPECCI&Oacute;N"
        }
    ];
    
    var mensaje = evaluarCamposVacios(campos);
    if (mensaje.length > 0) {
        setMensaje("#msjMIIE_Mac", "CAMPOS FALTANTES EN ACTA INSPECCI\xd3N EXTERNA: " + mensaje, 3);
        $("#tabInspMIIE_Mac").tabs({
            selected: 1
        });
        return false;
    }
    
    if ($("#chkFlagInsExtMAII_Mac").is(":checked")) {

        var mensaje = evaluarCamposVacios(campos);
        if (mensaje.length > 0) {
            setMensaje("#msjMIIE_Mac", "CAMPOS FALTANTES EN ACTA DE INSPECCI\xd3N EXTERNA: " + mensaje, 3);
            $("#tabInspMIIE_Mac").tabs({
                selected: 1
            });
            return false;
        }
        if($("#chkMedidorMAIE_Mac").is(":checked")){
            var campos = [
                {
                    id: "#txtNroMedidorMAIE_Mac",
                    descripcion: "N&deg;_MEDIDOR"
                },
                {
                    id: "#txtIdDiametroMedidorMAIE_Mac",
                    descripcion: "DI&Aacute;METRO_MEDIDOR"
                },
                {
                    id: "#txtUltimaLecturaMAIE_Mac",
                    descripcion: "&Uacute;LTIMA_LECTURA"
                }
            ];
            var mensaje = evaluarCamposVacios(campos);
            if (mensaje.length > 0) {
                setMensaje("#msjMIIE_Mac", "CAMPOS FALTANTES EN INSPECCI\xd3N EXTERNA, DATOS DEL MEDIDOR: " + mensaje, 3);
                $("#tabMAIE_Mac").tabs({
                    selected: 0
                });
                return false;
            }
        }
        var campos = [
            {
                id: "#txtIdEstadoSuministroMAIE_Mac",
                descripcion: "ESTADO_DEL_SUMINISTRO"
            },
            {
                id: "#txtIdTipoAbastecimientoMAIE_Mac",
                descripcion: "TIPO_DE_ABASTECIMIENTO"
            },
            {
                id: "#txtNroHorasMAIE_Mac",
                descripcion: "N&deg;_DE_HORAS"
            },
            {
                id: "#txtIdUbicacionCajaMAIE_Mac",
                descripcion: "UBICACI&Oacute;N_DE_CAJA"
            }
        ];
        var mensaje = evaluarCamposVacios(campos);
        if (mensaje.length > 0) {
            setMensaje("#msjMIIE_Mac", "CAMPOS FALTANTES EN INSPECCI\xd3N EXTERNA, DATOS DEL SUMINISTRO: " + mensaje, 3);
            $("#tabMAIE_Mac").tabs({
                selected: 1
            });
            return false;
        }

        var campos = [
            {
                id: "#txtPersonaInspeccionMAIE_Mac",
                descripcion: "NOMBRE_PERSONA_PRESENTE"
            },
            {
                id: "#txtIdDocumentoMAIE_Mac",
                descripcion: "DOCUMENTO_PERSONA_PRESENTE"
            },
            {
                id: "#txtIdTipoPersonaMAIE_Mac",
                descripcion: "TIPO_PERSONA_PRESENTE"
            }
        ];
        var mensaje = evaluarCamposVacios(campos);
        if (mensaje.length > 0) {
            setMensaje("#msjMIIE_Mac", "CAMPOS FALTANTES EN INSPECCI\xd3N EXTERNA, PERSONA PRESENTE: " + mensaje, 3);
            $("#tabMAIE_Mac").tabs({
                selected: 3
            });
            return false;
        }
    } else {
        var campos = [
            {
                id: "#txtObservacionesPersonaMAIE_Mac",
                descripcion: "OBSERVACIONES"
            }
        ];
        var mensaje = evaluarCamposVacios(campos);
        if (mensaje.length > 0) {
            setMensaje("#msjMIIE_Mac", "CAMPOS FALTANTES EN INSPECCI\xd3N EXTERNA, PERSONA PRESENTE: " + mensaje, 3);
            $("#tabMAIE_Mac").tabs({
                selected: 3
            });
            return false;
        }
    }
    return true;
}
function validarDatosMIIE_Mac() {

    if (camposDatosInspeccionInternaMIIE_Mac() && camposDatosInspeccionExternaMIIE_Mac())
        $("#dialog-ConfirmaGuardarMIIE_Mac").dialog('open');
}

function guardarInspeccionesMIIE_Mac() {
    //Limpiar data no olbigatoria si no hay inspeccion
    if(!$("#chkFlagInsIntMAII_Mac").is(":checked")){
        $(".clInspInternaMIIE_Mac").val("");
        $(".clInstalacionesInpInt").find("input[type=text]").val("");
    }
    if(!$("#chkFlagInsExtMAII_Mac").is(":checked"))$(".clInspExternaMIIE_Mac").val("");    
    
    var data = {
        numDocumento: $("#hddNroDocumentoMIIE_Mac").val(),
        tipoBusqueda: $("#hddTipoBusquedaMIIE_Mac").val(),
        inspeccionInterna: datosInspecionInternaMIIE_Mac(),
        inspeccionExterna: datosInspecionExternaMIIE_Mac(),
        fechaHoraInicioAtencion: $("#hidFechaHoraInicioAtencionMIIE_Mac").val()
    };
    
    ajaxGeneral("guardarInspeccionInternaExterna.htm", data, function () {
        adcoui("#btnBuscarMIIE_Mac", false);
        adcoui("#btnGuardarMIIE_Mac", false);
        adcoui("#btnCalcularTotalesInstalacionesMAII_Mac", false);
    },
            function (datar) {
                ejecutarSuccessDefault(datar, function (msg, datar) {
                    // var data = JSON.parse(datar);           
                    setMensaje("#msjMIIE_Mac", msg, 2);

                    adcoui("#btnBuscarMIIE_Mac", true);
                },
                        function (msg) {
                            setMensaje("#msjMIIE_Mac", msg, 2);
                            adcoui("#btnGuardarMIIE_Mac", true);
                        },
                        function (msg) {
                            setMensaje("#msjMIIE_Mac", msg, 2);
                            adcoui("#btnBuscarMIIE_Mac", true);
                            adcoui("#btnGuardarMIIE_Mac", true);
                        });
            },
            function (a, b, errorThrow) {
                setMensaje("#msjMIIE_Mac", errorThrow, 0);
            },
            function () {
                adcoui("#btnBuscarMIIE_Mac", true);
            });
}
function datosInspecionInternaMIIE_Mac() {
    var datos = {
        fecha: $("#txtFechaMAII_Mac").val(),
        horaInicio: $("#txtHoraInicioMAII_Mac").val(),
        horaFin: $("#txtHoraFinalMAII_Mac").val(),
        idMedidor: $("#txtNroMedidorMAII_Mac").val(),
        diametroMedidor: $("#txtIdDiametroMedidorMAII_Mac").val(),
        medidorUltimaLectura: $("#txtUltimaLecturaMAII_Mac").val(),
        nroSocial: $("#txtUUSocialMAII_Mac").val(),
        nroDomestica: $("#txtUUDomesticoMAII_Mac").val(),
        nroComercial: $("#txtUUComercialMAII_Mac").val(),
        nroIndustrial: $("#txtUUIndustrialMAII_Mac").val(),
        nroEstatal: $("#txtUUEstatalMAII_Mac").val(),
        nIdProvincia: $("#txtIdProvinciaMAII_Mac").val(),
        nIdDistrito: $("#txtIdDistritoMAII_Mac").val(),
        nZona: $("#txtNumZonaMAII_Mac").val(),
        nVia: $("#txtNumViaMAII_Mac").val(),
        nNumero: $("#txtNumeroMAII_Mac").val().toUpperCase(),
        nManzana: $("#txtMznMAII_Mac").val().toUpperCase(),
        nLote: $("#txtLoteMAII_Mac").val(),
        nroSocialOcupada: $("#txtUUOcupadasSocialMAII_Mac").val(),
        nroSocialDesocupada: $("#txtUUDesocupadasSocialMAII_Mac").val(),
        nroDomesticaOcupada: $("#txtUUOcupadasDomesticoMAII_Mac").val(),
        nroDomesticaDesocupada: $("#txtUUDesocupadasDomesticoMAII_Mac").val(),
        nroComercialOcupada: $("#txtUUOcupadasComercialMAII_Mac").val(),
        nroComercialDesocupada: $("#txtUUDesocupadasComercialMAII_Mac").val(),
        nroIndustrialOcupada: $("#txtUUOcupadasIndustrialMAII_Mac").val(),
        nroIndustrialDesocupada: $("#txtUUDesocupadasIndustrialMAII_Mac").val(),
        nroEstatalOcupada: $("#txtUUOcupadasEstatalMAII_Mac").val(),
        nroEstatalDesocupada: $("#txtUUDesocupadasEstatalMAII_Mac").val(),
        idEstadoAbastecimientoInspeccionT: $("#rdConAbastMAII_Mac").is(":checked") ? 1 : 2,
        personaPresenteNombres: $("#txtPersonaInspeccionMAII_Mac").val().toUpperCase(),
        personaPresenteDni: $("#txtIdDocumentoMAII_Mac").val(),
        personaPresenteFlagEsReclamante: $("#rdPersonaReclamanteSiMAII_Mac").is(":checked") ? true : false,
        idPersonaPresenteTipoT: $("#txtIdTipoPersonaMAII_Mac").val(),
        personaPresenteObservaciones: $("#txtObservacionesPersonaMAII_Mac").val().toUpperCase(),
        totalInstalaccionesInternas: JSON.stringify(calculaTotalInstalacionesMIIE_Mac()),
        observacionInstalacion: $("#txtObservacionInstalacionesMAII_Mac").val().toUpperCase(),
        flagFugaVisible: $("#chkFugasVisiblesMAII_Mac").is(":checked"),
        flagFugaNoVisible: $("#chkFugasNoVisiblesMAII_Mac").is(":checked"),
        flagInspeccionInternaRealizada: $("#chkFlagInsIntMAII_Mac").is(":checked"),
        numActa: $("#txtNumActaMAII_Mac").val()
    };
    return datos;
}

function datosInspecionExternaMIIE_Mac() {
    var datos = {
        fecha: $("#txtFechaMAIE_Mac").val(),
        horaInicio: $("#txtHoraInicioMAIE_Mac").val(),
        horaFin: $("#txtHoraFinalMAIE_Mac").val(),
        idMedidor: $("#txtNroMedidorMAIE_Mac").val(),
        diametroMedidor: $("#txtIdDiametroMedidorMAIE_Mac").val(),
        medidorUltimaLectura: $("#txtUltimaLecturaMAIE_Mac").val(),
        flagFunciona: $("#rdMedidorFuncionaSiMAIE_Mac").is(":checked") ? true : false,
        flagFugaEnCaja: $("#rdMedidorFugaCajaSiMAIE_Mac").is(":checked") ? true : false,
        idTipoFugaCajaMedidorT: $("#txtIdMedidorFugaCajaLugarMAIE_Mac").val(),
        idUbicacionCajaAguaT: $("#txtIdUbicacionCajaMAIE_Mac").val(),
        observacionesMedidor: $("#txtObservacionesMedidorMAIE_Mac").val().toUpperCase(),
        idEstadoSuministroInspeccionT: $("#txtIdEstadoSuministroMAIE_Mac").val(),
        idTipoAbastecimientoInspeccionT: $("#txtIdTipoAbastecimientoMAIE_Mac").val(),
        numeroHorasServicio: $("#txtNroHorasMAIE_Mac").val(),
        observacionesSuministro: $("#txtObservacionesSuministroMAIE_Mac").val().toUpperCase(),
        idEstadoAbastecimientoInspeccionT: $("#rdConAbastMAII_Mac").is(":checked") ? 1 : 2,
        personaPresenteNombres: $("#txtPersonaInspeccionMAIE_Mac").val().toUpperCase(),
        personaPresenteDni: $("#txtIdDocumentoMAIE_Mac").val(),
        personaPresenteFlagEsReclamante: $("#rdPersonaReclamanteSiMAIE_Mac").is(":checked") ? true : false,
        idPersonaPresenteTipoT: $("#txtIdTipoPersonaMAIE_Mac").val(),
        personaPresenteObservaciones: $("#txtObservacionesPersonaMAIE_Mac").val().toUpperCase(),
        flagFugaVisible: $("#chkFugasVisiblesMAIE_Mac").is(":checked"),
        flagFugaNoVisible: $("#chkFugasNoVisiblesMAIE_Mac").is(":checked"),
        presionNormal: $("#chkPresionNormalMAIE_Mac").is(":checked"),
        conexionClandestina: $("#chkConexionClandestinaMAIE_Mac").is(":checked"),
        nroPisos: $("#txtNroPisosMAIE_Mac").val(),
        flagInspeccionExternaRealizada: $("#chkFlagInsExtMAII_Mac").is(":checked"),
        numActa:$("#txtNumActaMAIE_Mac").val()
    };
    return datos;
}
function creaComponentesMIIE_Mac(fecha, listaProvincias, usuarioProvincia, usuarioDistrito, listaTipoFugaCajaMedidor, listaEstadoSuministroInspeccion, listaTipoAbastecimientoInspeccion, listaPersonaPresenteTipo, listaTipoEstadoInstalacion, listaTipoInstalacion, listaUbicacionMedidor, listaDiametroMedidor, listaManzanaMunicipal) {
    $("#btnBuscarMIIE_Mac").button();
    estilizaBoton("#btnBuscarMIIE_Mac", BTN.BUSCAR);
    $("#btnGuardarMIIE_Mac").button();
    estilizaBoton("#btnGuardarMIIE_Mac", BTN.GUARDAR);
    $("#btnCalcularTotalesInstalacionesMAII_Mac").button();
    $("#tabInspMIIE_Mac").crearTabs();
    $("#tabMAII_Mac").crearTabs();
    $("#tabMAIE_Mac").crearTabs();

    registrarFechasDependientes("txtFechaMAII_Mac", null, null, null, fecha, true);
    registrarFechasDependientes("txtFechaMAIE_Mac", null, null, null, fecha, true);

    $("#txtHoraInicioMAII_Mac").mask("Hn:Nn xy");
    $("#txtHoraFinalMAII_Mac").mask("Hn:Nn xy");
    $("#txtHoraInicioMAIE_Mac").mask("Hn:Nn xy");
    $("#txtHoraFinalMAIE_Mac").mask("Hn:Nn xy");
    buscarSuministroPorPredioMIIE_Mac(listaProvincias, usuarioProvincia, usuarioDistrito);

    cargaDataAutoComp(listaPersonaPresenteTipo, "#txtIdTipoPersonaMAII_Mac", "#txtDescTipoPersonaMAII_Mac", "#txtObservacionesPersonaMAII_Mac", function(id){
      asignarValorAC("#txtIdTipoPersonaMAIE_Mac", "#txtDescTipoPersonaMAIE_Mac", id);  
    }, null, '8040');

    cargaDataAutoComp(listaTipoFugaCajaMedidor, "#txtIdMedidorFugaCajaLugarMAIE_Mac", "#txtDescMedidorFugaCajaLugarMAIE_Mac", "#txtIdUbicacionCajaMAIE_Mac");
    cargaDataAutoComp(listaUbicacionMedidor, "#txtIdUbicacionCajaMAIE_Mac", "#txtDescUbicacionCajaMAIE_Mac", "#txtObservacionesMedidorMAIE_Mac");
    cargaDataAutoComp(listaDiametroMedidor, "#txtIdDiametroMedidorMAII_Mac", "#txtDescDiametroMedidorMAII_Mac", "#txtUltimaLecturaMAII_Mac", function(id){
        asignarValorAC("#txtIdDiametroMedidorMAIE_Mac", "#txtDescDiametroMedidorMAIE_Mac", id);
    }, null, '101', null, null, true);
    cargaDataAutoComp(listaDiametroMedidor, "#txtIdDiametroMedidorMAIE_Mac", "#txtDescDiametroMedidorMAIE_Mac", "#txtUltimaLecturaMAIE_Mac", null, null, '101', null, null, true);
    cargaDataAutoComp(listaEstadoSuministroInspeccion, "#txtIdEstadoSuministroMAIE_Mac", "#txtDescEstadoSuministroMAIE_Mac", "#txtIdTipoAbastecimientoMAIE_Mac");
    cargaDataAutoComp(listaTipoAbastecimientoInspeccion, "#txtIdTipoAbastecimientoMAIE_Mac", "#txtDescTipoAbastecimientoMAIE_Mac", "#txtNroHorasMAIE_Mac");

    cargaDataAutoComp(listaPersonaPresenteTipo, "#txtIdTipoPersonaMAIE_Mac", "#txtDescTipoPersonaMAIE_Mac", "#txtObservacionesPersonaMAIE_Mac", null, null, '8040');
    cargaDataListAuto(listaManzanaMunicipal, "#datalistManzanasMuniMIIE_Mac", "#txtMznMAII_Mac", "#txtLoteMAII_Mac", "8054", function () {

    });
    limitarCajaTexto("#txtObservacionInstalacionesMAII_Mac", 4000);
    limitarCajaTexto("#txtObservacionesPersonaMAII_Mac", 4000);
    limitarCajaTexto("#txtObservacionesMedidorMAIE_Mac", 4000);
    limitarCajaTexto("#txtObservacionesSuministroMAIE_Mac", 4000);
    limitarCajaTexto("#txtObservacionesPersonaMAIE_Mac", 4000);
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarMIIE_Mac", null,
            function () {
                guardarInspeccionesMIIE_Mac();
            },
            null, '\u00BFDESEA GUARDAR EL ACTA DE INSPECCI&Oacute;N INTERNA Y EXTERNA?');
}
function buscarSuministroPorPredioMIIE_Mac(listaProvincias, usuarioProvincia, usuarioDistrito) {

    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaMAII_Mac",
        descCompProvincia: "#txtDescProvinciaMAII_Mac",
        idCompDistrito: "#txtIdDistritoMAII_Mac",
        descCompDistrito: "#txtDescDistritoMAII_Mac",
        idCompSiguiente: "#txtNumZonaMAII_Mac",
        compAutoFoco: false,
        funcionDistrito: funcionAutoCompDistritoMIIE_Mac
    }

    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);

}

function funcionAutoCompDistritoMIIE_Mac(id_provincia) {
    return function (id_distrito) {
        obtenerZonas(id_provincia, id_distrito, "#txtNumZonaMAII_Mac", "#txtTipoZonaMAII_Mac", "#txtDescZonaMAII_MAc", "#txtNumViaMAII_Mac");
        obtenerVias(id_provincia, id_distrito, "#txtNumViaMAII_Mac", "#txtTipoViaMAII_Mac", "#txtDescViaMAII_Mac", "#txtMznMAII_Mac");
    }
}
function limpiarComponentesMIIE_Mac() {
    adcoui("#btnGuardarMIIE_Mac", false);
    adcoui("#btnCalcularTotalesInstalacionesMAII_Mac", false);
    $(".inspInternaMIIE_Mac").attr("disabled", true);
    $(".inspExternaMIIE_Mac").attr("disabled", true);
    $(".inspInternaMIIE_Mac").val("");
    if (provinciaUsuarioMIIE_Mac > 0 && distritoUsuarioMIIE_Mac > 0) {
        asignarValorAC("#txtIdProvinciaMAII_Mac", "#txtDescProvinciaMAII_Mac", provinciaUsuarioMIIE_Mac);
        asignarValorAC("#txtIdDistritoMAII_Mac", "#txtDescDistritoMAII_Mac", distritoUsuarioMIIE_Mac);
    }

    $("#rdConAbastMAII_Mac").attr("checked", true);
    $("#rdPersonaReclamanteSiMAII_Mac").attr("checked", true);
    $("#chkFugasVisiblesMAII_Mac").attr("checked", false);
    $("#chkFugasNoVisiblesMAII_Mac").attr("checked", false);

    $(".inspExternaMIIE_Mac").val("");
    $("#rdMedidorFuncionaSiMAIE_Mac").attr("checked", true);
    $("#rdMedidorFugaCajaNoMAIE_Mac").attr("checked", true);
    $("#rdPersonaReclamanteSiMAIE_Mac").attr("checked", true);
    $("#msjMIIE_Mac").html("");

}
function calculaTotalInstalacionesMIIE_Mac() {
    var datosInpeccion = new Array();
    for (var j = 1; j <= cantTipoInstalacionMIIE_Mac; j++) {
        var sumaCol = 0;
        var datos = new Array();
        for (var i = 1; i <= cantEstadoInstalacionMIIE_Mac; i++) {
            var valorEvaluado = parseInt($("#txtInstal" + i + j + "MAII_Mac").val());
            var valorNumerico = !isNaN(valorEvaluado) ? valorEvaluado : 0;
            sumaCol += valorNumerico;
            datos.push(valorNumerico);
        }
        $("#txtInstalTotal" + j + "MAII_Mac").val(sumaCol);
        datosInpeccion.push(datos);
    }
    return datosInpeccion;
}

