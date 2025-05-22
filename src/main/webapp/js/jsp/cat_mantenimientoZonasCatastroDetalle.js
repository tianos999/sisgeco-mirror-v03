/* 
 * @autor pk
 */
var flagValidadorHoras = true;
function inicializar_cat_mantenimientoZonasCatastroDetalle() {
    $("#btnSaveZonaDetalleAdmin").button();
    $("#btnCancelZonaDetalleAdmin").button();
    estilizaBoton("#btnSaveZonaDetalleAdmin", BTN.GUARDAR);
    estilizaBoton("#btnCancelZonaDetalleAdmin", BTN.ATRAS_REGRESAR);
    saltoSiguiente("#txtIdZonaDetalle_Cat", "#txtIdTipoZonaDetalle_Cat");
    saltoSiguiente("#txtDescZonaDetalle_Cat", "#txtIdSectorCalidadAguaDetalle_Cat");
    saltoSiguiente("#txtIdSectorCalidadAguaDetalle_Cat", "#txtIdSectorAguaDetalle_Cat");
    saltoSiguiente("#txtHoraInicioAtencion_cat", "#txtHoraFinAtencion_cat");
    saltoSiguiente("#txtHoraFinAtencion_cat", "#txtHoraInicio2Atencion_cat");
    saltoSiguiente("#txtHoraInicio2Atencion_cat", "#txtHoraFin2Atencion_cat");
    saltoSiguiente("#txtHoraFin2Atencion_cat", "#txtHorasPorDia_cat");
    saltoSiguiente("#txtHorasPorDia_cat", "#txtDiasPorSemana_cat");
    saltoSiguiente("#txtDiasPorSemana_cat", "#txtPresionPromedioMca_cat");
    saltoSiguiente("#txtPresionPromedioMca_cat", "#btnSaveZonaDetalleAdmin");
    //$("#txtHoraInicioAtencion_cat").mask("Hn:Nn xy");
    //$("#txtHoraFinAtencion_cat").mask("Hn:Nn xy");
    $("#btnCancelZonaDetalleAdmin").click(function () {
        var miData = new Object();
        miData.idProvincia = $("#txtIdProvinciaZonaDetalle_Cat").val();
        miData.idDistrito = $("#txtIdDistritoZonaDetalle_Cat").val();
        miData.descProvincia = $("#txtdescProviZonaDetalle_Cat").val();
        miData.descDistrito = $("#txtdescDistriZonaDetalle_Cat").val();
        cargaDinamicoComercial($("#id_flujo_ZonaDetalleAdmin").val(), "accionAdministrarZonasAtras", "#saveZonaDetalleAdmin", miData);
    });
    $("#btnSaveZonaDetalleAdmin").click(function () {
        var prueba = [
            {
                id: "#txtIdZonaDetalle_Cat",
                descripcion: "ID_ZONA"
            },
            {
                id: "#txtIdSectorComercialDetalle_Cat",
                descripcion: "SECTOR_COMERCIAL"
            },
            {
                id: "#txtIdTipoZonaDetalle_Cat",
                descripcion: "TIPO_ZONA"
            },
            {
                id: "#txtDescZonaDetalle_Cat",
                descripcion: "DESCRIPCI&Oacute;N"
            },
            {
                id: "#txtIdSectorCalidadAguaDetalle_Cat",
                descripcion: "SECTOR_CALIDAD_AGUA"
            },
            {
                id: "#txtIdSectorAguaDetalle_Cat",
                descripcion: "SECTOR_AGUA"
            },
            {
                id: "#txtHoraInicioAtencion_cat",
                descripcion: "HORA_INICIO"
            },
            {
                id: "#txtHoraFinAtencion_cat",
                descripcion: "HORA_FIN"
            }/*,
            {
                id: "#txtHorasPorDia_cat",
                descripcion: "HORAS_ABASTECIMIENTO"
            },
            {
                id: "#txtDiasPorSemana_cat",
                descripcion: "D\xCDAS_ABASTECIMIENTO"
            }*/
        ];
        if($.trim($("#txtHoraFin2Atencion_cat").val()).length > 0) {
            prueba.push({
                id:"#txtHoraInicio2Atencion_cat" , 
                descripcion : "HORA_INICIO_2"
            });
        } 
        
        if($.trim($("#txtHoraInicio2Atencion_cat").val()).length > 0) {
            prueba.push({
                id:"#txtHoraFin2Atencion_cat" , 
                descripcion : "HORA_FIN_2"
            });
        }
        
        var mensaje = evaluarCamposVacios(prueba);
        var horasDia = $("#txtHorasPorDia_cat").val();
        var diasSemana = $("#txtDiasPorSemana_cat").val();
        if ($.trim(mensaje).length !== 0 || !flagValidadorHoras || (horasDia < 0 || horasDia > 24) || (diasSemana < 0 || diasSemana > 7)) {
            if ($.trim(mensaje).length !== 0) {
                $("#mensaSaveZonaDetalleAdmin_Cat").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
            } else if (!flagValidadorHoras) {
                $("#mensaSaveZonaDetalleAdmin_Cat").html("<span class='lbFracaso'> VERIFIQUE QUE QUE LA HORA DE FIN SEA MAYOR QUE LA HORA INICIO " + mensaje + "</span>");
                $("#txtHoraInicioAtencion_cat").focus();
            } else if (horasDia < 0 || horasDia > 24) {
                $("#mensaSaveZonaDetalleAdmin_Cat").html("<span class='lbFracaso'>LAS HORAS DE ABASTECIMIENTO DEBE ESTAR ENTRE 0 Y 24</span>");
                $("#txtHorasPorDia_cat").focus();
            } else {
                $("#mensaSaveZonaDetalleAdmin_Cat").html("<span class='lbFracaso'>LOS D\xCDAS DE ABASTECIMIENTO DEBE ESTAR ENTRE 0 Y 7</span>");
                $("#txtDiasPorSemana_cat").focus();
            }
            gotoHead();
        } else {
            var isCoherente = !((horasDia > 0 && diasSemana == 0) || (horasDia == 0 && diasSemana > 0));
            if (!isCoherente) {
                if (horasDia == 0) {
                    $("#mensaSaveZonaDetalleAdmin_Cat").html("<span class='lbFracaso'>SI D\xCDAS DE ABASTECIMIENTO ES MAYOR A 0, DEBE INGRESAR HORAS DE ABASTECIMIENTO MAYOR A 0</span>");
                    $("#txtHorasPorDia_cat").focus();
                } else {
                    $("#mensaSaveZonaDetalleAdmin_Cat").html("<span class='lbFracaso'>SI HORAS DE ABASTECIMIENTO ES MAYOR A 0, DEBE INGRESAR D\xCDAS DE ABASTECIMIENTO MAYOR A 0</span>");
                    $("#txtDiasPorSemana_cat").focus();
                }
            } else {
                $("#dialog-guardarZonaDetalle").dialog("open");
            }
        }
    });
    cargarListasTODetalle_Cat();
    //***********************************************
    //Para que solo permita texto.
    /*$("#txtHoraInicioAtencion_cat").keypress(function(event){
     if(event.which==13 || event.keyCode==9){
     if(validaHora(this,this.value,"#txtFormatoHoraInicio")){
     $("#txtHoraFinAtencion_cat").attr('disabled', false);
     $("#txtHoraFinAtencion_cat").focus();
     }else{
     $("#txtHoraInicioAtencion_cat").focus();
     $("#txtHoraFinAtencion_cat").attr('disabled', true);
     }
     return false;
     }
     });
     
     $("#txtHoraFinAtencion_cat").keypress(function(event){
     if(event.which==13 || event.keyCode==9){
     if(validaHora(this,this.value,"#txtFormatoHoraInicio")){
     flagValidadorHoras=validarHoras_DetalleZona();
     }else{
     $("#txtHoraFinAtencion_cat").focus();
     }
     return false;
     }
     });
     $("#txtHoraFinAtencion_cat").attr('disabled', true);
     */
}
function validarHoras_DetalleZona() {
    var horaIni = $.trim($("#txtHoraInicioAtencion_cat").val()).toUpperCase().split(":");
    var horaFin = $.trim($("#txtHoraFinAtencion_cat").val()).toUpperCase().split(":");
    var hhIni = parseInt(horaIni[0], 10);
    var mmIni = parseInt(horaIni[1], 10);
    var hhFin = parseInt(horaFin[0], 10);
    var mmFin = parseInt(horaFin[1], 10);
    var amPmIni = $.trim($("#txtHoraInicioAtencion_cat").val()).toUpperCase().split(" ")[1];
    var amPmFin = $.trim($("#txtHoraFinAtencion_cat").val()).toUpperCase().split(" ")[1];
    if ((hhFin >= hhIni) && ((amPmFin == amPmIni) || (amPmFin = "PM"))) {
        if (hhFin == hhIni) {
            if (mmFin <= mmIni) {
                $("#mensaSaveZonaDetalleAdmin_Cat").html("<p class='lbFracaso'>HORA DE INICIO NO PUEDE SER MAYOR A HORA DE FIN</p>");
                gotoHead();
                return false;
            } else {
                $("#btnSaveZonaDetalleAdmin").focus();
                $("#mensaSaveZonaDetalleAdmin_Cat").html("<p class='lbinfo'>Los Campos con Asterisco(*) son Obligatorios</p>");
            }
        } else {
            $("#btnSaveZonaDetalleAdmin").focus();
            $("#mensaSaveZonaDetalleAdmin_Cat").html("<p class='lbinfo'>Los Campos con Asterisco(*) son Obligatorios</p>");
        }
    } else { 
        if ((amPmFin == "PM" && amPmIni == "AM")) {
            $("#mensaSaveZonaDetalleAdmin_Cat").html("<p class='lbinfo'>Los Campos con Asterisco(*) son Obligatorios</p>");
            $("#btnSaveZonaDetalleAdmin").focus();
        } else {
            $("#mensaSaveZonaDetalleAdmin_Cat").html("<p class='lbFracaso'>HORA DE INICIO NO PUEDE SER MAYOR A HORA DE FIN</p>");
            gotoHead();
            return false;
        }
    }
    return true;
}
function after_ready_cat_mantenimientoZonasCatastroDetalle(listaTipoZonas, idProvincia, descProvi, idDistrito, descDistri, idZona,
        numZona, descZona, idTipoZona, idZonaNeo, horarioAtencionZona, idSectComerc, numSectAgua, numSectCalidadAgua, horasAbastecimiento, diasAbastecimiento, presionPromedioMca, horarioAtencionZona2) {
    cargaDataAutoCompConTipo(listaTipoZonas, "#txtIdTipoZonaDetalle_Cat", "#txtDescIdTipoZonaDetalle_Cat", "#txtAbrevIdTipoZonaDetalle_Cat", "#txtDescZonaDetalle_Cat", null, '3001', null);
    crearDialogMensajeConfirmacion("#dialog-guardarZonaDetalle", null,
            function () {
                guardarZonaDetalle();
            },
            null,
            "&#191;EST&Aacute; SEGURO DE GUARDAR ZONA?");
    $("#txtdescProviZonaDetalle_Cat").val(descProvi);
    $("#txtdescDistriZonaDetalle_Cat").val(descDistri);
    $("#txtIdProvinciaZonaDetalle_Cat").val(idProvincia);
    $("#txtIdDistritoZonaDetalle_Cat").val(idDistrito);
    $("#txtIdSectorComercialDetalle_Cat").focus();
    if (numZona !== "") {
        $("#txtNumZonaDetalle_Cat").val(numZona);
        $("#txtNumZonaDetalleAux_Cat").val(numZona);
        $("#txtIdZonaDetalle_Cat").val(idZona);
        $("#txtDescZonaDetalle_Cat").val(descZona);
        $("#txtHoraInicioAtencion_cat").val(horarioAtencionZona.split("|")[0]);
        $("#txtHoraFinAtencion_cat").val(horarioAtencionZona.split("|")[1]);
        if(horarioAtencionZona2 !== null && horarioAtencionZona2.length > 0) {
            $("#txtHoraInicio2Atencion_cat").val(horarioAtencionZona2.split("|")[0]);
            $("#txtHoraFin2Atencion_cat").val(horarioAtencionZona2.split("|")[1]);
        }
        $("#txtHorasPorDia_cat").val(horasAbastecimiento >= 0 ? horasAbastecimiento : "");
        $("#txtDiasPorSemana_cat").val(diasAbastecimiento >= 0 ? diasAbastecimiento : "");
        $("#txtPresionPromedioMca_cat").val(presionPromedioMca >= 0 ? presionPromedioMca : "");
        asignarValorACConTipo("#txtIdTipoZonaDetalle_Cat", "#txtDescIdTipoZonaDetalle_Cat", "#txtAbrevIdTipoZonaDetalle_Cat", idTipoZona);
        asignarValorAC("#txtIdSectorComercialDetalle_Cat", "#txtDescSectorComercialDetalle_Cat", idSectComerc);
        asignarValorAC("#txtIdSectorCalidadAguaDetalle_Cat", "#txtDescSectorCalidadAguaDetalle_Cat", numSectCalidadAgua, function (idSectorCalidadAgua) {
            obtenerSectorAguaBySectorCalidad_Cat("#txtIdSectorAguaDetalle_Cat", "#txtDescSectorAguaDetalle_Cat", "#txtHoraInicioAtencion_cat", idSectorCalidadAgua, function () {
                asignarValorAC("#txtIdSectorAguaDetalle_Cat", "#txtDescSectorAguaDetalle_Cat", numSectAgua);
            });
        });
    } else {
        $("#tituloMZC_CAT").html("NUEVA ZONA");
        $("#txtNumZonaDetalle_Cat").val("POR GENERAR");
        $("#txtIdZonaDetalle_Cat").val(idZonaNeo);
        $("#txtIdSectorComercialDetalle_Cat").focus();
    }
}
function guardarZonaDetalle() {
    var data = new Object();
    data.idProvi = $("#txtIdProvinciaZonaDetalle_Cat").val();
    data.idDistri = $("#txtIdDistritoZonaDetalle_Cat").val();
    data.idSectorComercial = $("#txtIdSectorComercialDetalle_Cat").val();
    data.numZona = isNaN($("#txtNumZonaDetalle_Cat").val()) ? -1 : $("#txtNumZonaDetalle_Cat").val();
    data.idZona = $("#txtIdZonaDetalle_Cat").val();
    data.idTipoZona = $("#txtIdTipoZonaDetalle_Cat").val();
    data.descTipoZona = $("#txtAbrevIdTipoZonaDetalle_Cat").val().toUpperCase();
    data.descZona = $("#txtDescZonaDetalle_Cat").val().toUpperCase();
    data.numSectorCalidadAgua = $("#txtIdSectorCalidadAguaDetalle_Cat").val();
    data.numSectorAgua = $("#txtIdSectorAguaDetalle_Cat").val();
    data.horaIni = $("#txtHoraInicioAtencion_cat").val().toUpperCase();
    data.horaFin = $("#txtHoraFinAtencion_cat").val().toUpperCase();
    data.horaIni2 = $("#txtHoraInicio2Atencion_cat").val().toUpperCase();
    data.horaFin2 = $("#txtHoraFin2Atencion_cat").val().toUpperCase();
    data.isUpdate = $.trim($("#txtNumZonaDetalleAux_Cat").val()).length > 0 ? true : false;
    data.horasAbastecimiento = $("#txtHorasPorDia_cat").val();
    data.diasAbastecimiento = $("#txtDiasPorSemana_cat").val();
    data.presionPromedioMca = $("#txtPresionPromedioMca_cat").val();
    ajaxGeneral("guardarTbZona.htm", data, function () {
        $("#mensaSaveZonaDetalleAdmin_Cat").html("<span class='lbinfo2'>Guardando...</span>");
        $("#btnSaveZonaDetalleAdmin").button('option', 'disabled', true);
        adcoui("#btnCancelZonaDetalleAdmin", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            $("#mensaSaveZonaDetalleAdmin_Cat").html(msg + "<span class='lbinfo2'>, REDIRECCIONANDO...</span>");
            $("#txtNumZonaDetalle_Cat").val(data);
            setTimeout(function () {
                $("#btnSaveZonaDetalleAdmin").button('option', 'disabled', false);
                var miData = new Object();
                miData.idProvincia = $("#txtIdProvinciaZonaDetalle_Cat").val();
                miData.idDistrito = $("#txtIdDistritoZonaDetalle_Cat").val();
                miData.descProvincia = $("#txtdescProviZonaDetalle_Cat").val();
                miData.descDistrito = $("#txtdescDistriZonaDetalle_Cat").val();
                cargaDinamicoComercial($("#id_flujo_ZonaDetalleAdmin").val(), "accionAdministrarZonasAtras", "#saveZonaDetalleAdmin", miData);
            }, T_NORMAL);
        }, function (msg) {
            $("#mensaSaveZonaDetalleAdmin_Cat").html(msg);
            $("#btnSaveZonaDetalleAdmin").button("option", "disabled", false);
            adcoui("#btnCancelZonaDetalleAdmin", true);
        }, function (msg) {
            $("#mensaSaveZonaDetalleAdmin_Cat").html(msg);
            $("#btnSaveZonaDetalleAdmin").button("option", "disabled", false);
            adcoui("#btnCancelZonaDetalleAdmin", true);
        });
    }, function () {

    }, function () {
    });
}

function cargarListasTODetalle_Cat() {
    cargaDataAutoComp(listaTODetalle_Cat.listaSectorComercial, "#txtIdSectorComercialDetalle_Cat", "#txtDescSectorComercialDetalle_Cat", "#txtIdTipoZonaDetalle_Cat", null, null, null, function () {
        obtenerSectorComercial($("#txtIdProvinciaZonaDetalle_Cat").val(), $("#txtIdDistritoZonaDetalle_Cat").val(), "#txtIdSectorComercialDetalle_Cat", "#txtDescSectorComercialDetalle_Cat", "#txtIdTipoZonaDetalle_Cat", null, false, false);
    });
    cargaDataAutoComp(listaTODetalle_Cat.listaSectorCalidadAgua, "#txtIdSectorCalidadAguaDetalle_Cat", "#txtDescSectorCalidadAguaDetalle_Cat", "#txtIdSectorAguaDetalle_Cat", function (idSectorCalidadAgua) {
        obtenerSectorAguaBySectorCalidad_Cat("#txtIdSectorAguaDetalle_Cat", "#txtDescSectorAguaDetalle_Cat", "#txtHoraInicioAtencion_cat", idSectorCalidadAgua, function () {
            setTimeout(function () {
                $("#txtIdSectorAguaDetalle_Cat").focus();
            }, 300);
        });
    }, null, null, function () {
        obtenerSectorCalidadAgua_Cat("#txtIdSectorCalidadAguaDetalle_Cat", "#txtDescSectorCalidadAguaDetalle_Cat", "#txtIdSectorAguaDetalle_Cat", $("#txtIdProvinciaZonaDetalle_Cat").val(), $("#txtIdDistritoZonaDetalle_Cat").val(), function (idSectorCalidadAgua) {
            console.log("Se selecciono un sector Calidad");
            obtenerSectorAguaBySectorCalidad_Cat("#txtIdSectorAguaDetalle_Cat", "#txtDescSectorAguaDetalle_Cat", "#txtHoraInicioAtencion_cat", idSectorCalidadAgua, function () {
                setTimeout(function () {
                    $("#txtIdSectorAguaDetalle_Cat").focus();
                }, 300);
            });
        });
    });
}