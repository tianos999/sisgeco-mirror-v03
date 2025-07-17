<%@ page session="false"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@taglib uri="http://java.sun.com/jstl/core_rt" prefix="c_rt" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
    <head>
        <title>.::Sistema Comercial EPS-GRAU::.</title>
        <%@include file="param.jsp" %>
        <script src="resources/js/jquery-1.5.min.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/jquery-ui-1.8.20.min.js?1.0.9" type="text/javascript" ></script>
        <script src="resources/js/autocomplete/selectFirst.js?1.0.9" type="text/javascript" ></script>
        <script src="resources/js/jqgrid/grid.locale-es.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/jqgrid/jquery.jqGrid.min.js?1.0.9" type="text/javascript"></script>
        <!--<script src="resources/js/jqgrid/jquery.jqGrid.min4.4.3.js?1.0.9" type="text/javascript"></script>-->
        <!--<script src="resources/js/jqgrid/jquery.jqGrid.min4.6.0.js?1.0.9" type="text/javascript"></script>-->
        
        <script src="resources/js/jquery.filestyle.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/menu/fg.menu.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/jprintarea.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/json2.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/file/jquery-custom-file-input.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/download_ajax.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/jquery.blockUI.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/jalert/jquery.alerts.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/jquery.client.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/funcionesGenerales.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/funcionesSisgeco.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/funcionesAjaxListas.js?1.0.9" type="text/javascript"></script>
        <!--<script src="resources/js/funcionesRefacturarRecibosNegociacion.js?1.0.9" type="text/javascript"></script>-->
        <script src="resources/js/jquery.maskedinput-1.2.2.min.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/jvalidate/jquery.delegate.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/jvalidate/jquery.validate.pack.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/jvalidate/additional-methods.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/jquery.addslashes.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/ui.tabs.closable.min.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/jquery.ui.datepicker-es.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/upload_ajax.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/printJQGrid.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/jquery.clockpick.1.2.9.min.js?1.0.9" type="text/javascript"></script>
        <script type='text/javascript' src='resources/dwr/engine.js?1.0.9'></script>
        <script type='text/javascript' src='resources/dwr/interface/metodosJava.js?1.0.9'></script>
        <script src="resources/js/unicasesioncontrol.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/jsmodal.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/jquery.contextmenu.r2.min.js?1.0.9" type="text/javascript"></script>
        <script src="https://cdn.sheetjs.com/xlsx-0.20.0/package/dist/xlsx.full.min.js"></script>

        <link href='resources/imagenes/logo.ico' rel='shortcut icon' type='image/x-icon'/>
        <link rel="stylesheet" type="text/css" media="screen" href="resources/css/redmond/jquery-ui-1.8.10.custom.css?1.0.9" />
        <link rel="stylesheet" type="text/css" media="screen" href="resources/css/ui.jqgrid.css?1.0.9" />
        <link rel="stylesheet" href="resources/css/menu/fg.menu.css?1.0.9"/>
        <link rel="stylesheet" href="resources/css/sisgeco.css?1.0.9"/>
        <link rel="stylesheet" href="resources/css/jalert/jquery.alerts.css?1.0.9"/>
        <link rel="stylesheet" href="resources/css/clockpick.css?1.0.9" type="text/css">
        <link rel="stylesheet" href="resources/css/jsmodal.css?1.0.9" type="text/css">

        <security:authorize access="hasRole('PERFIL_SISGECO')">
            <%@include file="menu/inicial_menu_SISGECO_js.jsp" %>
        </security:authorize>

        <script type="text/javascript">
            $.jgrid.no_legacy_api = true;
            $.jgrid.useJSON = true;
            if ($.client.os === "Windows") {
                document.write('<style type="text/css">html,body,*{font-family: Helvetica;letter-spacing:0px}</style>');
            } else {
                document.write('<style type="text/css">html,body,*{font-family: Verdana, Arial, sans-serif;font-size:9px}</style>');
            }
        </script>
    </head>
    <body onload="relojMostrar();">
        <!--<script>
            ko.applyBindings({name:ko.observable('World')});  
        </script>-->
        <!--        <div>-->
    <header>
        <table id="menu" align="center">
            <tr><td colspan="3"><hr style="margin-top:1px;margin-bottom:1px;"></td></tr>
            <tr>
                <td class="tdIzq" colspan="3"  >
                    <security:authorize access="hasRole('PERFIL_SISGECO')">
                        <%@include file="menu/inicial_menu_SISGECO.jsp" %>
                    </security:authorize>
                    
                    <%-- JAFETH --%>
					<%-- JAFETH --%>
                    <%@include file="menu/inicial_menu_SISGECO.jsp" %>
                    <%-- JAFETH --%>
                    <%-- JAFETH --%>
                    
                </td>
            </tr>
        </table>
    </header>
    <!--        </div>-->
    <!--        <div>-->    
    <table id="tb_Contenido" align="center">
        <tr><td colspan="3"><hr style="margin-top:1px;margin-bottom:1px;"></td></tr>
        <tr>
            <td class="tdIzq"><span style="color:#E6F2F6">USUARIO : </span><strong><span style="color:#E6F2F6;" id="spnUsuarioLogueadoSisgeco">${usuarioLogueado}</span></strong>
                <span style="color:#E6F2F6"> || PROVINCIA - DISTRITO: </span><strong><span style="color:#E6F2F6;">${usuarioDescProvincia} - ${usuarioZonal}</span></strong>
                <span style="color:#E6F2F6"> || FECHA: </span><strong><span style="color:#E6F2F6;">${fechaActual.getFecha()} <span id="relojInicialSisgeco"></span></span></strong>
                <input type="hidden" id="Dni_Usuario" name="Dni_Usuario" value="${usuarioLogueadoDNI}">
                <input type="hidden" id="horaServAplicacion" value="${fechaActual.getHora()}"/>
                <input type="hidden" id="minutosServAplicacion" value="${fechaActual.getMinuto()}"/>
                <input type="hidden" id="segundosServAplicacion" value="${fechaActual.getSegundo()}"/>
            </td>
            <td class="tdDer"><a id="hrefcerrarsesion" href="salirsistema.htm">CERRAR SESI&Oacute;N</a></td>
        </tr>
        <tr></tr>
        <tr><td colspan="3"><hr style="margin-top:1px;margin-bottom:1px;"></td></tr>
        <tr>
            <td id="td_Contenido" colspan="3" style="vertical-align:top">
                <div id="tabs_procesos">
                    <ul>
                        <li><a id="tab_prin" href="#tab_prin_cont" >Contenido Principal</a></li>
                    </ul>
                    <div id="tab_prin_cont">
                        <div id="contenidodinamico" align="center" style="height:750px">
                            <table id="tb_saludo_logo">
                                <tr>
                                    <td colspan="3">
                                        <p class="tdCent lbinfo4 lbsaludo">SISTEMA DE GESTI&Oacute;N COMERCIAL - SISGECO v1.1</p>
                                        <p class="tdCent lbinfo4 lbsaludo">BIENVENIDO</p>
                                    </td>
                                </tr>
                            </table>
                            <security:authorize access="hasAnyRole('PERFIL_MAC_ADMIN_ALERTAS','PERFIL_CAT_ADMIN_ALERTAS','PERFIL_CM_ADMIN_ALERTAS','PERFIL_MED_ADMIN_ALERTAS','PERFIL_FAC_ADMIN_ALERTAS','PERFIL_COB_ADMIN_ALERTAS','PERFIL_CAS_ADMIN_ALERTAS','PERFIL_REC_ADMIN_ALERTAS')">
                                <jsp:include page="presentacion.jsp" />
                            </security:authorize>
                        </div>
                    </div>
                </div>
            </td>
        </tr>
    </table>
    <footer>
        <div align="center">
            <b>SISTEMA COMERCIAL - &copy;Todos los derechos reservados EPS GRAU S.A.<br>PIURA - PER&Uacute;.<br> ${fechaActual.getAnio()}</b>
        </div>
    </footer>
    <!--        </div>-->
    <input id='idFlujo_Inicial' type="hidden" value="${flowExecutionUrl}">
    <div id="vacio"></div>
    <div id="refresco_cerrartab_cerrarventana_au" style="display: none">0</div>
    <div id="dialogo-seleccionSuministro"></div>
    <div id="dialogo-seleccionBaseEnVenta"></div>
    <div id="dialogo-seleccionDocumento"></div>
    <div id="dialogo-seleccionContrato"></div>
    <div id="dialogo-seleccionCliente"></div>
    <div id="dialogo-seleccionOficioRespuesta"></div>
    <div id="dialogo-seleccionConvenio"></div>
    <div id="dialogo-seleccionReciboFacturacion"></div>
    <div id="dialogo-seleccionReciboColateral"></div>
    <div id="dialogo-seleccionNotaPago"></div>
    <div id="dialogo-seleccionAccionConImpedimetoSuministro"></div>
    <div id="dialogo-seleccionTicket"></div>
    <div id="dialogo-visorReciboFacturacion"></div>
    <div id="dialogo-visorNota"></div>
    <div id="dialogo-visorNotaCobranza"></div>
    <div id="dialogo-visorConvenio"></div>
    <div id="dialogo-informadoInfocorp"></div>
    <div id="dialogo-seleccionGestionCobranza"></div>
    <div id="div-notificaciones"></div>
    <div id="dialogo-seleccionComprobantePago"></div>
    <input id="hurlpadretodo" type="hidden">
    <div id="dialog-redirect-sesion-terminada" style="display: none" title="LA SESSI&Oacute;N HA TERMINADO!"> <p align="center"><label id="msjCierre"></label></p> <p align="center"><strong>LA SESION HA TERMINADO</strong></p> </div>
    <div id="dialog-sisgeco-ticketera" style="display: none" title="Sisgeco Ticketera"><label id="dialog-sisgeco-ticketera-mensaje"></label></div>
        <security:authorize access="hasAnyRole('PERFIL_REC_PAG','PERFIL_REC_RECFAC','PERFIL_REC_RECFACPAG','PERFIL_REC_RECFACCHE','PERFIL_REC_RECCOLPAG','PERFIL_REC_RECCOL','PERFIL_REC_NOT','PERFIL_REC_NOTPAG','PERFIL_REC_PROC_ARCHI_REC_BANC','PERFIL_REC_SANEAPAGO','PERFIL_MAC_IMPTICCTACTE','PERFIL_REC_IMPRIMIR_DUPLICADOS')">
        <div style="position: absolute;margin-top: -9999999px;margin-left: -99999px;">
            <object name="imprenta" id="imprenta" type="application/x-java-applet" height="100" width="600">
                <param name="code" value="Impresor.class" />
                <param name="archive" value="imp/impa.jar" />
                No se ha podido cargar el Applet de Impresi&oacute;n
            </object>
        </div>
    </security:authorize>
    <div id="div_cierre_sesion"></div>
    <script type="text/javascript">
        function disableF5(e) {
            if ((e.which || e.keyCode) == 116) {
                e.preventDefault();
            }
        }
        $(document).on("keydown", disableF5);
        arrancaInicial();
        $("#hurlpadretodo").val(document.location.origin + "<%=request.getContextPath()%>");

        $("#hrefcerrarsesion").click(function () {
            $("#div_cierre_sesion").html("salir_enlace");
        });

        $(document).ready(function () {
            iniciaRelojUsuario();
            //SisgecoWs.initialize();
        });
        $(window).resize(function () {
            //principalResponsive();
        });
        function principalResponsive() {
            var ancho = $(window).width();
            var alto = $(window).height();
            var anchoLogin = 800;
            var scala = (ancho - anchoLogin) / anchoLogin;
            if (scala > 1.28) {
                scala = 1.28;
            } else if (scala < 1) {
                scala = 1;
            }
            if ((anchoLogin * scala) <= 1024) {
                $('body').css("transform", "scale(" + scala.toFixed(2) + ")");
                $('body').css("margin-top", (((alto * scala) - alto) / 2).toFixed(0) + "px");
            } else {
                $('body').css("transform", "scale(1)");
                $('body').css("margin-top", "0px");
            }
        }
        //principalResponsive();
        if (typeof window.event === 'undefined') {
            document.onkeypress = function (e) {
                var test_var = e.target.nodeName.toUpperCase();
                if (e.target.type)
                    var test_type = e.target.type.toUpperCase();
                //var test_class = event.srcElement.class.toUpperCase();
                if ((test_var === 'INPUT' && (test_type === 'TEXT' || test_type === 'NUMBER' || test_type === 'PASSWORD')) || test_var === 'TEXTAREA' /*|| test_class === 'CAMPOEDITABLE'*/) {
                    return e.keyCode;
                } else if (e.keyCode === 8) {
                    e.preventDefault();
                }
            };
        } else {
            document.onkeydown = function () {
                var test_var = event.srcElement.tagName.toUpperCase();
                if (event.srcElement.type)
                    var test_type = event.srcElement.type.toUpperCase();
                //var test_class = event.srcElement.class.toUpperCase();
                if ((test_var === 'INPUT' && test_type === 'TEXT' || test_type === 'NUMBER' || test_type === 'PASSWORD') || test_var === 'TEXTAREA' /*|| test_class === 'CAMPOEDITABLE'*/) {
                    return event.keyCode;
                } else if (event.keyCode === 8) {
                    event.returnValue = false;
                }
            };
        }
        gotoHead();
        $(window).ready(function () {
            var uri = function () {
                var query_string = {};
                var query = window.location.search.substring(1);
                var vars = query.split("&");
                for (var i = 0; i < vars.length; i++) {
                    var pair = vars[i].split("=");
                    if (typeof query_string[pair[0]] === "undefined") {
                        query_string[pair[0]] = pair[1];
                    } else if (typeof query_string[pair[0]] === "string") {
                        var arr = [query_string[pair[0]], pair[1]];
                        query_string[pair[0]] = arr;
                    } else {
                        query_string[pair[0]].push(pair[1]);
                    }
                }
                return query_string;
            }();
            if (uri.accion) {
                $("input[onclick*='" + uri.accion + "']").click();
            }
        });     
//        crearTabNuevo('accionLevantamientoImpedimentosPermanentesMasivo', this.value, AREA.MAC);          
    </script>
</body>
</html>	