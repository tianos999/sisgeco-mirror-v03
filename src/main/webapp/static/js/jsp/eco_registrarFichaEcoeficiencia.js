var listaUser;
var edicionAutorizacionNoUsada = true;
var cantidadFilas = 13;
function iniciar_RegistroFichaEcoeficiencia(flujoIncidencia, listaAnio, listaMes, listaUsuarios, indicadoresEcoeficiencia) {
    listaUser = listaUsuarios;
    adco(".txtFicha", false);
    adco(".cmbFicha", false);
    adco(".txtArchivo", false);
    $("#btnRegistrarFichaRFE_ECO").button();
    $("#btnNuevoRFE_ECO").button();
    $("#btnImprimirRFE_ECO").button();
    $("#btnBuscarRFE_ECO").button();
    $("#divCuerpoFicha").hide();
    estilizaBoton("#btnRegistrarFichaRFE_ECO", BTN.GUARDAR);
    estilizaBoton("#btnNuevoRFE_ECO", BTN.NUEVO);
    estilizaBoton("#btnImprimirRFE_ECO", BTN.IMPRIMIR);
    estilizaBoton("#btnBuscarRFE_ECO", BTN.BUSCAR);
    $("#btnImprimirRFE_ECO").button("option", "disabled", true);
    $("#btnRegistrarFichaRFE_ECO").button("option", "disabled", true);

    $("#btnRegistrarFichaRFE_ECO").click(function () {
        if (validarFichaEcoeficiencia()) {
            $("#dialog-ConfirmarRegistrarFichaRFE_ECO").dialog("open");
        }
    });
    $("#btnImprimirRFE_ECO").click(function () {
        imprimirFichaEcoeficiencia();
    });
    $("#btnNuevoRFE_ECO").click(function () {
        nuevaFichaEcoeficienficia();
    });

    $("#btnBuscarRFE_ECO").click(function () {
        var prueba = [{
                id: "#txtIdMesRFE_ECO",
                descripcion: "MES"
            },
            {
                id: "#txtIdAnioRFE_ECO",
                descripcion: "ANIO"
            },
            {
                id: "#txtDniResponsableRFE_ECO",
                descripcion: "RESPONSABLE"
            }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeRFE_ECO").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        } else if ($("#rdRegistroFichaEcoeficienciaRFE_ECO").is(":checked")) {
            setMensaje("#mensajeRFE_ECO", "INGRESE LOS DATOS DE LA FICHA", 1);
            buscarFichaEcoeficienciaParaRegistroOEdicion();
        } else {
            verificarEdicionFichaEcoeficiencia();
        }
    });
    for (var i = 1; i <= cantidadFilas; i++) {
        functionLlenarComboFlujoIncidencia("cmbFlujoRFE_ECO" + i, flujoIncidencia);
        mdch("#flagModificoArchivo_ECO" + i, false);
    }
    cargaDataAutoComp(listaMes, "#txtIdMesRFE_ECO", "#txtDescMesRFE_ECO", "#txtIdAnioRFE_ECO", null, null, "20002");
    cargaDataAutoComp(listaAnio, "#txtIdAnioRFE_ECO", "#txtDescAnioRFE_ECO", "#btnRegistrarFichaRFE_ECO", null, null, "20001");
    llenarDatosUsuariosResponsables();
    llenarIndicadoresEcoeficiencia(indicadoresEcoeficiencia);
    crearDialogMensajeConfirmacion("#dialog-ConfirmarRegistrarFichaRFE_ECO", null, function () {
        obtenerDatosRegistroFichaEcoeficiencia();
    }, null, "&#191;DESEA REGISTRAR LA FICHA ECOEFICIENCIA&#63;");
}

function llenarIndicadoresEcoeficiencia(indicador) {
    indicador = indicador.sort(function (a, b) {
        return a.id - b.id; /* Modificar si se desea otra propiedad */
    });
    var j = 1;
    for (var i in indicador) {
        $("#lblIndicador" + j).html(indicador[i].descripcion);
        j++;
    }
}

function functionLlenarComboFlujoIncidencia(combo, flujoIncidencia) {
    const select = document.getElementById(combo);
    flujoIncidencia.forEach(function (e) {
        const option = document.createElement('option');
        option.value = e.id;
        option.text = e.descripcion;
        select.appendChild(option);
    });
}

function llenarDatosUsuariosResponsables() {
    const select = document.getElementById("cmbUsuariosRFE_ECO");
    listaUser.forEach(function (e) {
        const option = document.createElement('option');
        option.value = e.id;
        option.text = e.descripcion;
        select.appendChild(option);
    });
}

function cambiarResponsableUsuarioEcoeficiente(valor) {
    if (valor > 0) {
        for (var i = 0; i < listaUser.length; i++) {
            if (listaUser[i].id == valor) {
                $("#txtResponsableRFE_ECO").val(listaUser[i].otroCampo);
                $("#txtDniResponsableRFE_ECO").val(listaUser[i].tipo);
            }
        }
    } else {
        $("#txtResponsableRFE_ECO").val("");
    }
}

function activarTuplaEcoeficiencia(valor) {
    var campo = "#chk" + valor;
    var activar = valch(campo);
    var cmbCumplimientoRFE_ECO = "#cmbCumplimientoRFE_ECO" + valor;
    var cmbFlujoRFE_ECO = "#cmbFlujoRFE_ECO" + valor;
    var txtCostoTotalRFE_ECO = "#txtCostoTotalRFE_ECO" + valor;
    var txtCostoRFE_ECO = "#txtCostoRFE_ECO" + valor;
    var archivo = "#archivoInspeccion_ECO" + valor;
    var nombreArchivo = "#nombreArchivoInspeccion_ECO" + valor;
    var flagModificoArchivo = "#flagModificoArchivo" + valor;
    adco(txtCostoTotalRFE_ECO, activar);
    adco(cmbCumplimientoRFE_ECO, activar);
    adco(cmbFlujoRFE_ECO, activar);
    adco(txtCostoRFE_ECO, activar);
    adco(archivo, false);
    $(txtCostoTotalRFE_ECO).val("");
    $(txtCostoRFE_ECO).val("");
    $(cmbFlujoRFE_ECO).val("-1");
    $(cmbCumplimientoRFE_ECO).val("-1");
    $(archivo).val("");
    $(nombreArchivo).val("");
    mdch(flagModificoArchivo, activar);
}

function activarDesactivarArchivoEcoefiencia(valor, name) {
    var correlativo = name.substring(18, name.length);
    $("#archivoInspeccion" + correlativo).val("");
    $("#nombreArchivoInspeccion" + correlativo).val("");
    var campo = "#archivoInspeccion" + name.substring(18, name.length);
    var cumplimiento = (valor == 'true');
    if (cumplimiento) {  //si el combo cumplimiento es si se activa e campo archivo
        adco(campo, true);
    } else {
        adco(campo, false);
        mdch("#flagModificoArchivo" + correlativo, false);
    }
}

function transformFileToBase64Ecoeficiencia(valor) {
    var correlativo = valor.substring(21, valor.length);
    var campo = "#archivoInspeccion_ECO" + correlativo;
    var flagModificoArchivo = "#flagModificoArchivo_ECO" + correlativo;
    var archivos = document.getElementById(valor).files;
    var archivo = archivos[0];
    var reader = new FileReader();
    reader.onload = function (event) {
        document.getElementById("nombreArchivoInspeccion_ECO" + correlativo).value = reader.result;
        mdch(flagModificoArchivo, true);
    };
    reader.readAsDataURL(archivo);
    console.log('fuera de reader');
    // objectFileBase64Ecoeficiencia(valor, 'mensajeRRUND_ECO', "nombreArchivoInspeccion1_ECO");
}

function objectFileBase64Ecoeficiencia(idFile, lblMsj, cajaTextoBase64) {
    var archivos = document.getElementById(idFile).files;
    if (!archivos.length) {
        setMensaje('#' + lblMsj, 'CARGUE ARCHIVO', MSG.FRACASO);
        return;
    }
    var archivo = archivos[0];
    var fileTransformToBase64 = {};
    var valorCajaTexto = document.getElementById(cajaTextoBase64).value;
    fileTransformToBase64.archivoBase64 = valorCajaTexto;
    fileTransformToBase64.nombreArchivo = archivo.name;
    fileTransformToBase64.extension = archivo.name.split('.').pop();
    fileTransformToBase64.contentType = archivo.type;
    return fileTransformToBase64;
}

function validarFichaEcoeficiencia() {
    var mensaje = "";
    for (var i = 1; i <= cantidadFilas; i++) {
        var costoTotal = "#txtCostoTotalRFE_ECO" + i;
        var flujoEcoefiencia = "#cmbFlujoRFE_ECO" + i;
        var costo = "#txtCostoRFE_ECO" + i;
        var cumplimiento = "#cmbCumplimientoRFE_ECO" + i;
        var activo = "#chk" + i;
        var archivoInspeccion = "#archivoInspeccion_ECO" + i;
        var nombreArchivoInspeccion = "#nombreArchivoInspeccion_ECO" + i;
        if (valch(activo)) {
            if (($(costoTotal).val()) === "") {
                mensaje = mensaje + "CostoTotal";
            }
            if (($(costo).val()) === "") {
                mensaje = mensaje + " " + "Costo";
            }
            if (($(flujoEcoefiencia).val()) === "-1") {
                mensaje = mensaje + " " + "Flujo_Ecoefiencia";
            }
            if (($(cumplimiento).val()) === "-1") {
                mensaje = mensaje + " " + "Cumplimiento";
            } else if ($(cumplimiento).val() == "true" && $("#rdRegistroFichaEcoeficienciaRFE_ECO").is(":checked")) { //para registro
                if (($(archivoInspeccion).val()) == undefined || ($(nombreArchivoInspeccion).val()) == undefined || $(archivoInspeccion).val().length < 1) {
                    mensaje = mensaje + " " + "Archivo";
                }
            } else if ($(cumplimiento).val() == "true" && $("#rdEdicionFichaEcoeficienciaRFE_ECO").is(":checked")) { //para actualizacion
                if (($(archivoInspeccion).val()) == undefined || ($(nombreArchivoInspeccion).val()) == undefined || $(archivoInspeccion).val().length < 1) {
                    if ($("#visualizarArchivo" + i).html() != "Ver") {
                        mensaje = mensaje + " " + "Archivo";
                    }
                }
            }

        }
    }
    if ($.trim(mensaje).length != 0) {
        $("#mensajeRFE_ECO").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        gotoHead();
        return false;
    } else {
        return true;
    }
}

function obtenerDatosRegistroFichaEcoeficiencia() {

    var dataToJSON = {
        mes: $("#txtIdMesRFE_ECO").val(),
        anio: $("#txtIdAnioRFE_ECO").val(),
        usuario: $("#cmbUsuariosRFE_ECO").val(),
        dniResponsable: $("#txtDniResponsableRFE_ECO").val(),
        nombreResponsable: $("#txtResponsableRFE_ECO").val(),
        ficha: JSON.stringify(obtenerFormatoFicha()),
        isUpdate: $("#rdEdicionFichaEcoeficienciaRFE_ECO").is(":checked")
    };
    ajaxGeneral("registrarFichaEcoeficiencia.htm", dataToJSON, function () {
        $("#mensajeRFE_ECO").html("<span class='lbinfo'>REGISTRANDO FICHA ECOEFICIENCIA...</span>");
        $("#btnRegistrarFichaRFE_ECO").button("option", "disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            $("#mensajeRFE_ECO").html(msg);
            $("#btnRegistrarFichaRFE_ECO").button("option", "disabled", true);
            $("#btnImprimirRFE_ECO").button("option", "disabled", false);
            gotoHead();
            if ($("#rdEdicionFichaEcoeficienciaRFE_ECO").is(":checked")) {
                $("#txtHidCorrFichaEcoeficienciaRFE_ECO").val(msg.substring(83, (msg.length - 7)));
            } else {
                $("#txtHidCorrFichaEcoeficienciaRFE_ECO").val(msg.substring(82, (msg.length - 7)));
            }

        }, function (msg) {
            $("#mensajeRFE_ECO").html(msg);
            $("#mensajeRFE_ECO").button("option", "disabled", false);
            $("#btnImprimirRFE_ECO").button("option", "disabled", true);
            $("#btnRegistrarFichaRFE_ECO").button("option", "disabled", false);
            // gotoHead();
        }, function (msg) {
            $("#mensajeRFE_ECO").html(msg);
            //gotoHead()
        });
    }, function () {}, function () {});
}

function obtenerFormatoFicha() {
    var fichaEcoefiencia = [];
    for (var i = 1; i <= cantidadFilas; i++) {
        var idCorrDetalleFicha = "#idCorrDetalleFicha" + i;
        var costoTotal = "#txtCostoTotalRFE_ECO" + i;
        var flujoEcoefiencia = "#cmbFlujoRFE_ECO" + i;
        var costo = "#txtCostoRFE_ECO" + i;
        var cumplimiento = "#cmbCumplimientoRFE_ECO" + i;
        var activo = "#chk" + i;
        //archivoInspeccion1_ECO   nombreArchivoInspeccion1_ECO
        var archivoInspeccion = "archivoInspeccion_ECO" + i;
        var nombreArchivoInspeccion = "nombreArchivoInspeccion_ECO" + i;
        var flagModificoArchivo = "#flagModificoArchivo_ECO" + i;
        var visualizarArchivo = "#visualizarArchivo" + i;
        var miObjetoFicha = {};
        if (valch(activo)) {
            miObjetoFicha.idCorrDetalleFicha = $(idCorrDetalleFicha).val();
            miObjetoFicha.idIndicadorT = i;
            miObjetoFicha.txtCostoTotal = $(costoTotal).val();
            miObjetoFicha.flujoEcoeficiencia = $(flujoEcoefiencia).val();
            miObjetoFicha.costo = $(costo).val();
            miObjetoFicha.cumplimiento = $(cumplimiento).val();
            miObjetoFicha.flagModificoArchivo = valch(flagModificoArchivo);
            if ($(visualizarArchivo).html() == "Ver") {
                miObjetoFicha.rutaArchivo = obtenerValorHref("visualizarArchivo" + i);
            } else {
                miObjetoFicha.rutaArchivo = "";
            }
            if ($(cumplimiento).val() == 'true' && $("#rdRegistroFichaEcoeficienciaRFE_ECO").is(":checked")) {//para registro
                
                miObjetoFicha.archivo = objectFileBase64Ecoeficiencia(archivoInspeccion, 'mensajeRFE_ECO', nombreArchivoInspeccion);
            }
            if ($(cumplimiento).val() == 'true' && $("#rdEdicionFichaEcoeficienciaRFE_ECO").is(":checked") && valch(flagModificoArchivo)) {
                miObjetoFicha.archivo = objectFileBase64Ecoeficiencia(archivoInspeccion, 'mensajeRFE_ECO', nombreArchivoInspeccion);
            } 
            if($(cumplimiento).val() == 'false' || !valch(flagModificoArchivo)){
                console.log('en if');
                miObjetoFicha.archivo = "";
            }

        } else {
            miObjetoFicha.idCorrDetalleFicha = $(idCorrDetalleFicha).val();
            miObjetoFicha.idIndicadorT = i;
            miObjetoFicha.txtCostoTotal = "";
            miObjetoFicha.flujoEcoeficiencia = "";
            miObjetoFicha.costo = "";
            miObjetoFicha.cumplimiento = "";
            miObjetoFicha.archivo = "";
            miObjetoFicha.flagModificoArchivo = false;
            miObjetoFicha.rutaArchivo = "";
        }
        fichaEcoefiencia.push(miObjetoFicha);
    }
    return fichaEcoefiencia;
}

function imprimirFichaEcoeficiencia() {
    var numInspeccionUnd = parseInt($("#txtHidCorrFichaEcoeficienciaRFE_ECO").val());
    if (numInspeccionUnd.length === 0) {
        setMensaje("#mensajeRFE_ECO", "NO FICHA QUE IMPRIMIR", 2);
        return;
    } else {
        setMensaje("#mensajeRFE_ECO", "FICHA ECOEFICIENCIA IMPRESA CORRECTAMENTE", 2);
        $.download('imprimirFichaEcoeficiencia.htm', 'filename=reporte&format=pdf&idCorrFichaEcoeficiencia=' + numInspeccionUnd, "btnImprimirRFE_ECO", "mensajeRFE_ECO", "GENERANDO IMPRESION", "FICHA ECOEFICIENCIA IMPRESA CORRECTAMENTE", "ECOEFICIENCIA");
    }
}

function verificarEdicionFichaEcoeficiencia() {
    var dataToJSON = {
        mes: $("#txtIdMesRFE_ECO").val(),
        anio: $("#txtIdAnioRFE_ECO").val(),
        idUsuarioEcoeficiencia: $("#cmbUsuariosRFE_ECO").val()
    };
    ajaxGeneral("verificarEdicionFichaEcoeficiencia.htm", dataToJSON, function () {
        $("#mensajeRFE_ECO").html("<span class='lbinfo'>BUSCANDO AUTORIZACION...</span>");
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            $("#mensajeRFE_ECO").html(msg);
            edicionAutorizacionNoUsada = data;
            var datos = JSON.parse(data);
            if (data == "false") {                //verificando que la edicion no haya sido usada   
                buscarFichaEcoeficienciaParaRegistroOEdicion();
            } else {
                console.log('ya fue usada');
            }
            gotoHead();
        }, function (msg) {
            $("#mensajeRFE_ECO").html(msg);
            // gotoHead();
        }, function (msg) {
            $("#mensajeRFE_ECO").html(msg);
            //gotoHead()
        });
    }, function () {}, function () {});
}

function buscarFichaEcoeficienciaParaRegistroOEdicion() {
    var dataToJSON = {
        mes: $("#txtIdMesRFE_ECO").val(),
        anio: $("#txtIdAnioRFE_ECO").val(),
        idUsuarioEcoeficiencia: $("#cmbUsuariosRFE_ECO").val(),
        isEdicionFicha: $("#rdEdicionFichaEcoeficienciaRFE_ECO").is(":checked")
    };
    ajaxGeneral("buscarFichaEcoeficienciaParaRegistroOEdicion.htm", dataToJSON, function () {
        $("#mensajeRFE_ECO").html("<span class='lbinfo'>VALIDANDO FICHA...</span>");
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {

            var datos = JSON.parse(data);
            if (edicionAutorizacionNoUsada == "false" && $("#rdEdicionFichaEcoeficienciaRFE_ECO").is(":checked")) {
                $("#mensajeRFE_ECO").html(msg);
                OcultarBloquearCamposEcoeficiencia(true);
                llenarDatosFichaActualizar(datos);
                $("#btnRegistrarFichaRFE_ECO").button("option", "disabled", false);
                $("#divCuerpoFicha").show();
            }
            if ($("#rdRegistroFichaEcoeficienciaRFE_ECO").is(":checked")) {
                OcultarBloquearCamposEcoeficiencia(true);
                $("#mensajeRFE_ECO").html(msg);
                $("#btnRegistrarFichaRFE_ECO").button("option", "disabled", false);
                $("#divCuerpoFicha").show();
            }
            gotoHead();
        }, function (msg) {
            $("#mensajeRFE_ECO").html(msg);
            $("#divCuerpoFicha").hide();
            OcultarBloquearCamposEcoeficiencia(true);
            // gotoHead();
        }, function (msg) {
            $("#mensajeRFE_ECO").html(msg);
            $("#divCuerpoFicha").hide();
            OcultarBloquearCamposEcoeficiencia(true);
            //gotoHead()
        });
    }, function () {}, function () {});
}

function llenarDatosFichaActualizar(datos) {
    console.log(datos);
    $("#btnBuscarRFE_ECO").button("option", "disabled", false);
    var detalle = datos.listaFichaEcoeficienciaDetalle;
    for (var i in detalle) {
        $("#archivos" + detalle[i].idIndicador).show();
        $("#verArchivo" + detalle[i].idIndicador).show();
        $("#idCorrDetalleFicha" + detalle[i].idIndicador).val(detalle[i].idCorrFichaEcoeficienciaDetalle);
        if (detalle[i].idFlujoEcoefiencia == "") {
            $("#chk" + detalle[i].idIndicador).attr("checked", false);
        } else {
            $("#chk" + detalle[i].idIndicador).attr("checked", true);
            activarTuplaEcoeficiencia(detalle[i].idIndicador);
            $("#txtCostoTotalRFE_ECO" + detalle[i].idIndicador).val(detalle[i].consumoTotal);
            $("#txtCostoRFE_ECO" + detalle[i].idIndicador).val(detalle[i].costo);
            $("#cmbCumplimientoRFE_ECO" + detalle[i].idIndicador).val((detalle[i].cumplimientoEcoeficiencia) ? "true" : "false");
            $("#cmbFlujoRFE_ECO" + detalle[i].idIndicador).val(detalle[i].idFlujoEcoefiencia);
            $("#cmbCumplimientoRFE_ECO" + detalle[i].idIndicador);
            if (detalle[i].cumplimientoEcoeficiencia) {
                adco("#archivoInspeccion_ECO" + detalle[i].idIndicador, true);
                $("#visualizarArchivo" + detalle[i].idIndicador).prop('href', detalle[i].urlArchivo);
                $("#visualizarArchivo" + detalle[i].idIndicador).html("Ver");
            }
            mdch("#flagModificoArchivo_ECO" + detalle[i].idIndicador, false);
        }
    }
}

function OcultarBloquearCamposEcoeficiencia(valor) {
    $("#btnRegistrarFichaRFE_ECO").button("option", "disabled", valor);
    $("#btnBuscarRFE_ECO").button("option", "disabled", valor);
    adco("#txtIdMesRFE_ECO", !valor);
    adco("#txtIdAnioRFE_ECO", !valor);
    adco("#cmbUsuariosRFE_ECO", !valor);
    adco("#rdEdicionFichaEcoeficienciaRFE_ECO", !valor);
    adco("#rdRegistroFichaEcoeficienciaRFE_ECO", !valor);
}

function nuevaFichaEcoeficienficia() {
    $("#divCuerpoFicha").hide();
    adco("#txtIdMesRFE_ECO", true);
    adco("#txtIdAnioRFE_ECO", true);
    $("#txtIdMesRFE_ECO").val("");
    $("#txtDescMesRFE_ECO").val("");
    $("#txtIdAnioRFE_ECO").val("");
    $("#txtDescAnioRFE_ECO").val("");
    adco("#cmbUsuariosRFE_ECO", true);
    $("#cmbUsuariosRFE_ECO").val(-1);
    $("#txtResponsableRFE_ECO").val("");
    $("#txtHidCorrFichaEcoeficienciaRFE_ECO").val("");
    $("#txtHidUsuarioResponsableRFE_ECO").val("");
    $("#btnBuscarRFE_ECO").button("option", "disabled", false);
    adco("#rdEdicionFichaEcoeficienciaRFE_ECO", true);
    adco("#rdRegistroFichaEcoeficienciaRFE_ECO", true);
    $("#btnRegistrarFichaRFE_ECO").button("option", "disabled", true);
    $("#btnImprimirRFE_ECO").button("option", "disabled", true);
    setMensaje("#mensajeRFE_ECO", "INGRESE DATOS DE LA FICHA", 1);
    for (var i = 1; i <= cantidadFilas; i++) {
        $("#chk" + i).attr("checked", false);
        activarTuplaEcoeficiencia(i);
        $("#archivos" + i).show();
        $("#verArchivo" + i).show();
        $("#archivoInspeccion" + i).val("");
        $("#nombreArchivoInspeccion" + i).val("");
        $("#idCorrDetalleFicha" + i).val("");
        mdch("#flagModificoArchivo_ECO" + i, false);
        $("#visualizarArchivo" + i).html("");
        $("#visualizarArchivo" + i).prop('href', null);
    }
}


function obtenerValorHref(componente) {
    var anchor = document.getElementById(componente);
    var href_val = anchor.getAttribute("href");
    var href_val = href_val.split("#"); // Si no funciona proba: var href_val =  href_val.split("\#");
    var ancla_actual = href_val[href_val.length - 1];
    return ancla_actual;
}
