<%-- 
    Document   : cal_mantenimientoControlCalidadPuntosDetalle
    Created on : 10/06/2016, 11:48:25 AM
    Author     : Luis Gabriel 
--%>

<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="div_Det_Tabla_Puntos_Control_Calidad">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloMPuntos_CAL">Mantenimiento de Puntos</p>
            <hr />
            <div id="mensaPuntosMantDetaPuntoCC_Cal" class="mensaje">
                <span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span>
            </div>
            <hr /><br />
            <table class="w60">                
                <tr>
                    <td>(*) C&Oacute;DIGO <input type="hidden" id="hddCodigoPunto_mantCCPuntoD_Cal" name="hddCodigoPunto_mantCCPuntoD_Cal" /></td>
                    <td><input type="text" id="txtCodigoPunto_mantCCPuntoD_Cal" name="txtCodigoPunto_mantCCPuntoD_Cal" disabled class="textUpper w65"  onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" maxlength="20"/></td>
                </tr>
                <tr>
                    <td>(*) CATEGOR&Iacute;A </td>
                    <td class="inLine">
                        <input type="text" id="txtIdCategoria_mantCCPuntoD_Cal" name="txtIdCategoria_mantCCPuntoD_Cal" class="textUpper w15" size="5" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num')"  />
                        <input type="text" id="txtDescCategoria_mantCCPuntoD_Cal" name="txtDescCategoria_mantCCPuntoD_Cal" class="textUpper w50" readonly  maxlength="100" />
                    </td>
                </tr>
                <tr>
                    <td>(*) PROVINCIA </td>
                    <td class="inLine">
                        <input type="text" id="txtIdProvincia_mantCCPuntoD_Cal" name="txtIdProvincia_mantCCPuntoD_Cal" class="textUpper w15" size="5" class="tdCent" />
                        <input type="text" id="txtDescProvincia_mantCCPuntoD_Cal" name="txtDescProvincia_mantCCPuntoD_Cal" class="textUpper w50" readonly  maxlength="100" />
                    </td>
                </tr>
                <tr>
                    <td>(*) DISTRITO </td>
                    <td class="inLine">
                        <input type="text" id="txtIdDistrito_mantCCPuntoD_Cal" name="txtIdDistrito_mantCCPuntoD_Cal" class="textUpper w15" size="5" class="tdCent" />
                        <input type="text" id="txtDescDistrito_mantCCPuntoD_Cal" name="txtDescDistrito_mantCCPuntoD_Cal" class="textUpper w50" readonly  maxlength="100" />
                    </td>
                </tr>
                <tr>
                    <td>(*) SECTOR COMERCIAL </td>
                    <td>
                        <input type="text" id="txtIdSectorComercial_mantCCPuntoD_Cal" name="txtIdSectorComercial_mantCCPuntoD_Cal" class="textUpper w15" size="5" class="tdCent" />
                        <input type="text" id="txtDescSectorComercial_mantCCPuntoD_Cal" name="txtDescSectorComercial_mantCCPuntoD_Cal" class="textUpper w50" readonly  maxlength="100" />
                    </td>
                </tr>
                <tr>
                    <td>(*) SECTOR AGUA</td>
                    <td>
                        <input type="text" id="txtIdSectorAgua_mantCCPuntoD_Cal" name="txtIdSectorAgua_mantCCPuntoD_Cal" class="textUpper w15" size="5" class="tdCent" />
                        <input type="text" id="txtDescSectorAgua_mantCCPuntoD_Cal" name="txtDescSectorAgua_mantCCPuntoD_Cal" class="textUpper w50" readonly  maxlength="100" />
                    </td>
                </tr>
                <tr>
                    <td>(*) SUMINISTRO </td>
                    <td><input type="text" id="txtNumeroInscripcion_mantCCPuntoD_Cal" name="txtNumeroInscripcion_mantCCPuntoD_Cal" class="textUpper w65"   maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="9" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3" /></td>
                </tr>
                <tr>
                    <td>(*) DESCRIPCI&Oacute;N</td>
                    <td><textarea id="txtDesc_mantCCPuntoD_Cal" name="txtDesc_mantCCPuntoD_Cal" class="textUpper" rows="3" cols="30"  maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num_car')"/></td>
                </tr>
                <tr>
                    <td>(*) DIRECCI&Oacute;N</td>
                    <td><textarea id="txtDireccion_mantCCPuntoD_Cal" name="txtDireccion_mantCCPuntoD_Cal" class="textUpper" rows="3" cols="30"  maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num_car')"/></td>
                </tr>
                <tr>
                    <td>(*) C&Oacute;DIGO SICCAL</td>
                    <td><input type="text" id="txtCodigoSiccal_mantCCPuntoD_Cal" name="txtCodigoSiccal_mantCCPuntoD_Cal" class="textUpper w65"   maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num_car')" /></td>
                </tr>
                <tr>
                    <td>(*) C&Oacute;DIGO SUNASS</td>
                    <td><input type="text" id="txtCodigoSunass_mantCCPuntoD_Cal" name="txtCodigoSunass_mantCCPuntoD_Cal" class="textUpper w65"   maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num')" /></td>
                </tr>


                <tr></tr>
                <tr></tr>
                <tr></tr>
                <tr></tr>
                <tr>
                    <td colspan="2" class="tdCent">
                        <button  type="button" id="btnNuevoPuntoCC_Cal" name="btnNuevoPuntoCC_Cal" >NUEVO</button>
                        <button  type="button" id="btnGuardaPuntoCC_Cal" name="btnGuardaPuntoCC_Cal" >GUARDAR</button>
                        <!--<button  type="button" id="btnEliminarPuntoCC_Cal" name="btnEliminarPuntoCC_Cal">ELIMINAR </button>-->
                        <button type="button" id="btnCancelarPuntoCC_Cal" name="btnCancelarPuntoCC_Cal" >REGRESAR</button>
                        <input type="hidden" name="id_flujo_AdmPuntoCC_Cal" id="id_flujo_AdmPuntoCC_Cal" value="${flowExecutionUrl}" />
                    </td>
                </tr>
            </table>
            <br/>
        </div>
    </div>
</div>
<div id="dialog-eliminarPuntoCC_Cal">
</div>
<div id="dialog-guardarPuntoCC_Cal">
</div>
<div id="dialog-ConfirmaNuevoPuntoCC_Cal" >
    <p class="tdCent" id="msjConfirmaNuevoPuntoCC_Cal"></p>
</div>
<script type="text/javascript">

    var listaProvincias = ${listaProvincias};
    var usuarioProvincia = ${usuarioProvincia};
    var usuarioDistrito = ${usuarioDistrito};
    var listaCategoriaPunto = ${listaCategoriaPunto};
    var listaSectoresComerciales = null;
    var listaSectoresOperacionales = null;
    // var listaSectorComercial = ${listaSectorComercial};
    $(document).ready(function () {
        $("#btnEliminarPuntoCC_Cal").button();
        $("#btnGuardaPuntoCC_Cal").button();
        $("#btnCancelarPuntoCC_Cal").button();
        $("#btnNuevoPuntoCC_Cal").button();
        estilizaBoton("#btnGuardaPuntoCC_Cal", BTN.GUARDAR);
        estilizaBoton("#btnEliminarPuntoCC_Cal", BTN.ELIMINAR);
        estilizaBoton("#btnCancelarPuntoCC_Cal", BTN.ATRAS_REGRESAR);
        estilizaBoton("#btnNuevoPuntoCC_Cal", BTN.NUEVO);
        autoSeleccionaProvinciaDistrito_Cal(${listaProvincias}, ${usuarioProvincia}, ${usuarioDistrito}, "txtIdSectorComercial_mantCCPuntoD_Cal")
        after_ready_cal_mantenimientoPuntoDetalleCC('${idCodigoPunto}', '${idCategoriaPuntoT}', '${idProvincia}', '${descProvincia}', '${idDistrito}', '${descDistrito}', '${numSectorComercial}', '${numSectorAgua}', '${numInscripcion}', '${descripcion}', '${direccion}', '${codigoSiccal}', '${codigoSunass}');

        if ($("#txtCodigoPunto_mantCCPuntoD_Cal").val() == '') {
            $("#tituloMPunto_CAL").html("NUEVO PUNTO");
            $("#btnEliminarPuntoCC_Cal").button('option', 'disabled', true);
            $("#txtCodigoPunto_mantCCPuntoD_Cal").prop("disabled", false);
            $("#txtCodigoPunto_mantCCPuntoD_Cal").focus();
        } else {
            $("#txtCodigoPunto_mantCCPuntoD_Cal").prop("disabled", true);
            $("#btnNuevoPuntoCC_Cal").hide();
            $("#txtIdCategoria_mantCCPuntoD_Cal").focus();
        }
        $("#btnCancelarPuntoCC_Cal").click(function () {
            cargaDinamicoComercial($("#id_flujo_AdmPuntoCC_Cal").val(), "atras", "#div_Det_Tabla_Puntos_Control_Calidad", null);
        });
        $("#btnNuevoPuntoCC_Cal").click(function () {
            $("#dialog-ConfirmaNuevoPuntoCC_Cal").dialog("open");
        });
        $("#btnEliminarPuntoCC_Cal").click(function () {
            $("#dialog-eliminarPuntoCC_Cal").dialog("open");
        });
        cargaDataAutoComp(listaCategoriaPunto, "#txtIdCategoria_mantCCPuntoD_Cal", "#txtDescCategoria_mantCCPuntoD_Cal", "#txtIdProvincia_mantCCPuntoD_Cal", function () {
            $("#txtIdProvincia_mantCCPuntoD_Cal").focus();
        });
    });

    function after_ready_cal_mantenimientoPuntoDetalleCC(idCodigoPunto, idCategoriaPuntoT, idProvincia, descProvincia, idDistrito, descDistrito, numSectorComercial, numSectorAgua, numInscripcion, descripcion, direccion, codigoSiccal, codigoSunass) {
        $("#hddCodigoPunto_mantCCPuntoD_Cal").val(idCodigoPunto);
        $("#txtCodigoPunto_mantCCPuntoD_Cal").val(idCodigoPunto);
        $("#txtIdCategoria_mantCCPuntoD_Cal").val(idCategoriaPuntoT);
        $("#txtDescCategoria_mantCCPuntoD_Cal").val(buscarDescripcionDeListaById(listaCategoriaPunto, idCategoriaPuntoT));
        $("#txtIdProvincia_mantCCPuntoD_Cal").val(idProvincia);
        $("#txtDescProvincia_mantCCPuntoD_Cal").val(descProvincia);
        $("#txtIdDistrito_mantCCPuntoD_Cal").val(idDistrito);
        $("#txtDescDistrito_mantCCPuntoD_Cal").val(descDistrito);
        $("#txtIdSectorComercial_mantCCPuntoD_Cal").val(numSectorComercial);
        $("#txtIdSectorAgua_mantCCPuntoD_Cal").val(numSectorAgua);
        if (descProvincia != "" && descDistrito != "") {
            cargarSectorComercial(numSectorComercial);
            cargarSectorOperacional(numSectorAgua);
        }
        $("#txtNumeroInscripcion_mantCCPuntoD_Cal").val(numInscripcion);
        $("#txtDesc_mantCCPuntoD_Cal").val(descripcion);
        $("#txtDireccion_mantCCPuntoD_Cal").val($.trim(direccion));
        $("#txtCodigoSiccal_mantCCPuntoD_Cal").val(codigoSiccal);
        $("#txtCodigoSunass_mantCCPuntoD_Cal").val(codigoSunass);

        saltoSiguiente("#txtCodigoPunto_mantCCPuntoD_Cal", "#txtIdCategoria_mantCCPuntoD_Cal");
        saltoSiguiente("#txtIdCategoria_mantCCPuntoD_Cal", "#txtIdProvincia_mantCCPuntoD_Cal");
        saltoSiguiente("#txtIdProvincia_mantCCPuntoD_Cal", "#txtIdDistrito_mantCCPuntoD_Cal");
        saltoSiguiente("#txtIdDistrito_mantCCPuntoD_Cal", "#txtIdSectorComercial_mantCCPuntoD_Cal");
        saltoSiguiente("#txtIdSectorComercial_mantCCPuntoD_Cal", "#txtIdSectorAgua_mantCCPuntoD_Cal");
        saltoSiguiente("#txtIdSectorAgua_mantCCPuntoD_Cal", "#txtNumeroInscripcion_mantCCPuntoD_Cal");
        saltoSiguiente("#txtNumeroInscripcion_mantCCPuntoD_Cal", "#txtDesc_mantCCPuntoD_Cal");
        saltoSiguiente("#txtDesc_mantCCPuntoD_Cal", "#txtDireccion_mantCCPuntoD_Cal");
        saltoSiguiente("#txtDireccion_mantCCPuntoD_Cal", "#txtCodigoSiccal_mantCCPuntoD_Cal");
        saltoSiguiente("#txtCodigoSiccal_mantCCPuntoD_Cal", "#txtCodigoSunass_mantCCPuntoD_Cal");
        saltoSiguiente("#txtCodigoSunass_mantCCPuntoD_Cal", "#btnGuardaPuntoCC_Cal");

    }
    $("#btnGuardaPuntoCC_Cal").click(function () {
        var campos = [
            {
                id: "#txtCodigoPunto_mantCCPuntoD_Cal",
                descripcion: "C&Oacute;DIGO"
            },
            {
                id: "#txtIdCategoria_mantCCPuntoD_Cal",
                descripcion: "CATEGOR&Iacute;A"
            },
            {
                id: "#txtIdProvincia_mantCCPuntoD_Cal",
                descripcion: "PROVINCIA"
            },
            {
                id: "#txtIdDistrito_mantCCPuntoD_Cal",
                descripcion: "DISTRITO"
            },
            {
                id: "#txtIdSectorComercial_mantCCPuntoD_Cal",
                descripcion: "SECTOR_COMERCIAL"
            },
            {
                id: "#txtIdSectorAgua_mantCCPuntoD_Cal",
                descripcion: "SECTOR_OPERACIONAL"
            },
            {
                id: "#txtNumeroInscripcion_mantCCPuntoD_Cal",
                descripcion: "N&Uacute;MERO_INSCRIPCI&Oacute;N"
            },
            {
                id: "#txtDesc_mantCCPuntoD_Cal",
                descripcion: "DESCRIPCI&Oacute;N"
            },
            {
                id: "#txtDireccion_mantCCPuntoD_Cal",
                descripcion: "DIRECCI&Oacute;N"
            },
            {
                id: "#txtCodigoSiccal_mantCCPuntoD_Cal",
                descripcion: "C&Oacute;DIGO_SICCAL"
            },
            {
                id: "#txtCodigoSunass_mantCCPuntoD_Cal",
                descripcion: "C&Oacute;DIGO_SUNASS"
            }
        ];
        var mensaje = evaluarCamposVacios(campos);
        if ($.trim(mensaje).length != 0) {
            $("#mensaPuntosMantDetaPuntoCC_Cal").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
            $("#txtDesc_mantCCPD_Cal").focus();
        } else {
            $("#dialog-guardarPuntoCC_Cal").dialog("open");
        }
    });
    crearDialogMensajeConfirmacion("#dialog-guardarPuntoCC_Cal", null,
            function () {
                actualizar_PuntosAjax($("#id_flujo_AdmPuntoCC_Cal").val());
                $("#dialog-guardarPuntoCC_Cal").dialog("close");
            },
            null,
            "&#191;Seguro que desea guardar el Punto?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaNuevoPuntoCC_Cal", null,
            function () {
                cargaDinamicoComercial($("#id_flujo_AdmPuntoCC_Cal").val(), "accionNuevoMantPuntoCC", "#div_Det_Tabla_Puntos_Control_Calidad", null);
            },
            null, "&#191; DESEA RECARGAR PARA INGRESAR NUEVO PUNTO ?");

    $("#btnNuevoPuntoCC_Cal").click(function () {
        $("#dialog-ConfirmaNuevoPuntoCC_Cal").dialog("open");
    });
    function actualizar_PuntosAjax(urlflow) {
        var data = new Object();
        data.idCodigoPunto = esn($.trim($("#txtCodigoPunto_mantCCPuntoD_Cal").val()));
        data.idCategoriaPuntoT = esn($.trim($("#txtIdCategoria_mantCCPuntoD_Cal").val()));
//        data.idZonal = esn($.trim($("#txtZonal_mantCCPuntoD_Cal").val()));
//        data.idLocalidad = esn($.trim($("#txtIdLocalidad_mantCCPuntoD_Cal").val()));
        data.idProvincia = esn($.trim($("#txtIdProvincia_mantCCPuntoD_Cal").val()));
        data.idDistrito = esn($.trim($("#txtIdDistrito_mantCCPuntoD_Cal").val()));
        data.numSectorComercial = esn($.trim($("#txtIdSectorComercial_mantCCPuntoD_Cal").val()));
        data.numSectorAgua= esn($.trim($("#txtIdSectorAgua_mantCCPuntoD_Cal").val()));
        data.numInscripcion = esn($.trim($("#txtNumeroInscripcion_mantCCPuntoD_Cal").val()));
        data.descripcion = esn($.trim($("#txtDesc_mantCCPuntoD_Cal").val()));
        data.direccion = esn($.trim($("#txtDireccion_mantCCPuntoD_Cal").val()));
        data.codigoSiccal = esn($.trim($("#txtCodigoSiccal_mantCCPuntoD_Cal").val()));
        data.codigoSunass = esn($.trim($("#txtCodigoSunass_mantCCPuntoD_Cal").val()));
        var isUpdate = $.trim($("#hddCodigoPunto_mantCCPuntoD_Cal").val()).length > 0 ? true : false;
        data.isUpdate = isUpdate;
        ajaxGeneral("guardarPuntoControlCalidad.htm", data, function () {
            $("#mensaPuntosMantDetaPuntoCC_Cal").html("<span class='lbinfo'>Guardando...</span>");
            $("#btnGuardaPuntoCC_Cal").button('option', 'disabled', true);
            $("#btnEliminarPuntoCC_Cal").button('option', 'disabled', true);
            adcoui("#btnCancelarPuntoCC_Cal", false);
        }, function (datar) {
            ejecutarSuccessDefault(datar, function (msg, data) {

                if (isUpdate) {
                    $("#mensaPuntosMantDetaPuntoCC_Cal").html(msg + "<span class='lbinfo2'>, REDIRECCIONANDO...</span>");
                    gotoHead();
                    setTimeout(function () {
                        $("#btnGuardaPuntoCC_Cal").button('option', 'disabled', false);
                        $("#btnEliminarPuntoCC_Cal").button('option', 'disabled', false);

                        cargaDinamicoComercial(urlflow, "atras", "#div_Det_Tabla_Puntos_Control_Calidad", null);
                    }, T_NORMAL);
                } else {
                    $("#mensaPuntosMantDetaPuntoCC_Cal").html(msg);
                    gotoHead();
                }
            }, function (msg) {
                $("#mensaPuntosMantDetaPuntoCC_Cal").html(msg);
                $("#btnGuardaPuntoCC_Cal").button("option", "disabled", false);
            }, function (msg) {
                $("#mensaPuntosMantDetaPuntoCC_Cal").html(msg);
                $("#btnGuardaPuntoCC_Cal").button("option", "disabled", false);
            });
        }, function () {

        }, function () {
            adcoui("#btnCancelarPuntoCC_Cal", true);
        });
    }
    buscaEscogeSuministro({
        input: '#txtNumeroInscripcion_mantCCPuntoD_Cal'
    });
    function autoSeleccionaProvinciaDistrito_Cal(listaProvincias, usuarioProvincia, usuarioDistrito, idCompSiguiente) {
        var dataAutoSeleccionaProvinciaDistrito = {
            listaProvincias: listaProvincias,
            usuarioProvincia: usuarioProvincia,
            usuarioDistrito: usuarioDistrito,
            idCompProvincia: "#txtIdProvincia_mantCCPuntoD_Cal",
            descCompProvincia: "#txtDescProvincia_mantCCPuntoD_Cal",
            idCompDistrito: "#txtIdDistrito_mantCCPuntoD_Cal",
            descCompDistrito: "#txtDescDistrito_mantCCPuntoD_Cal",
            idCompSiguiente: idCompSiguiente,
            funcionDistrito: funcionAutoCompDistritoSector_Cal
        };
        autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    }

    function funcionAutoCompDistritoSector_Cal(idProvincia) {
        return  function (idDistrito) {
            obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorComercial_mantCCPuntoD_Cal", "#txtDescSectorComercial_mantCCPuntoD_Cal", "#txtIdSectorAgua_mantCCPuntoD_Cal",
                    function (idSectorComercial) {
                        obtenerFuenteAbastecimiento(idProvincia, idDistrito, "#txtIdSectorAgua_mantCCPuntoD_Cal", "#txtDescSectorAgua_mantCCPuntoD_Cal", "#txtNumeroInscripcion_mantCCPuntoD_Cal",
                                function () {
                                    setTimeout(function () {
                                        $("#txtNumeroInscripcion_mantCCPuntoD_Cal").focus();
                                    }, 50);


                                });
                    });
            $("#txtIdSectorAgua_mantCCPuntoD_Cal").val("");
            $("#txtDescSectorAgua_mantCCPuntoD_Cal").val("");
        };
    }

    function cargarSectorComercial(idSectorComercial) {
        var descripcion = "";
        $.ajax({
            url: 'seguridadComercial/obtenerSectores.htm',
            data: {idProvincia: $("#txtIdProvincia_mantCCPuntoD_Cal").val(), idDistrito: $("#txtIdDistrito_mantCCPuntoD_Cal").val(), todos: false},
            success: function (data, textStatus, jqXHR) {
                var datare = JSON.parse(data);
                listaSectoresComerciales = datare;
                $("#txtDescSectorComercial_mantCCPuntoD_Cal").val(buscarDescripcionDeListaById(listaSectoresComerciales, idSectorComercial));
                cargaDataAutoComp(listaSectoresComerciales, "#txtIdSectorComercial_mantCCPuntoD_Cal", "#txtDescSectorComercial_mantCCPuntoD_Cal", "#txtIdSectorAgua_mantCCPuntoD_Cal");
            }
        });

    }
    function cargarSectorOperacional(idSectorOperacional) {//sector de agua (Fuente de abastecimiento)
        var descripcion = "";
        $.ajax({
            url: 'seguridadComercial/obtenerSectorAgua.htm',
            data: {provincia: $("#txtIdProvincia_mantCCPuntoD_Cal").val(), distrito: $("#txtIdDistrito_mantCCPuntoD_Cal").val(), todos: false},
            success: function (data, textStatus, jqXHR) {
                var datare = JSON.parse(data);
                listaSectoresOperacionales = datare;
                $("#txtDescSectorAgua_mantCCPuntoD_Cal").val(buscarDescripcionDeListaById(listaSectoresOperacionales, idSectorOperacional));
                cargaDataAutoComp(listaSectoresOperacionales, "#txtIdSectorAgua_mantCCPuntoD_Cal", "#txtDescSectorAgua_mantCCPuntoD_Cal", "#txtNumeroInscripcion_mantCCPuntoD_Cal", function () {
                    $("#txtNumeroInscripcion_mantCCPuntoD_Cal").focus();
                });
            }
        });
    }

</script>
