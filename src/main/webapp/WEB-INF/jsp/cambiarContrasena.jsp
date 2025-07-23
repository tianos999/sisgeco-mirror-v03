<%@ page session="false"%>
<%@page import="org.springframework.security.web.authentication.AbstractProcessingFilter"%>
<%@page import="javax.naming.AuthenticationException"%>
<%@ taglib prefix='c' uri='http://java.sun.com/jstl/core_rt' %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<html>
    <head>
        <link href='imagenes/logo.ico' rel='shortcut icon' type='image/x-icon'/>
        <script type="text/javascript" src="resources/js/jquery-1.5.min.js?1.0.4"></script>
        <script type="text/javascript" src="resources/js/jquery-ui-1.8.20.min.js?1.0.4"></script>
        <link rel="stylesheet" type="text/css" media="screen" href="resources/css/redmond/jquery-ui-1.8.10.custom.css?1.0.4" />
        <link rel="stylesheet" href="resources/css/AdminUsuarios.css?1.0.4"/>
        <script src="resources/js/funcionesAjaxSeguridad.js?1.0.4" type="text/javascript" charset="utf-8"></script>
        <script src="resources/js/funcionesGenerales.js?1.0.4" type="text/javascript" charset="utf-8"></script>
        <script src="resources/js/jquery.client.js?1.0.4" type="text/javascript" charset="utf-8"></script>
        <script src="resources/js/cambiarcontrasenia.js?1.0.4" type="text/javascript" charset="utf-8"></script>
        <script type="text/javascript">
            if ($.client.os === "Windows") {
                document.write('<style type="text/css">html,body,*{font-family: Helvetica;letter-spacing:0px}</style>');
            } else {
                document.write('<style type="text/css">html,body,*{font-family: Verdana, Arial, sans-serif;}</style>');
            }
        </script>
        <%@include file="flujo/param_general.jsp" %>
        <title>Cambio de Contrase&ntilde;a </title>
    </head>
    <body >
        <form action="#"  method="POST">
            <table style="padding:10px;margin-top: 80px;border-radius:15px;background-color: #FFF;" align="center" border="0"  cellspacing="5" cellpadding="3"  width="380">
                <tr><td colspan="2" align="center"> <label class="lbinfo" style="font-size: 16px;color:rgb(46, 110, 158);"> SISGECO v 1.0</label></td></tr>
                <tr><td align="center" colspan="2"><b>CAMBIO DE CONTRASE&Ntilde;A</b></td></tr>
                <tr><td colspan="3" align="center"><img src="resources/imagenes/alert.jpg"  width='25' style="vertical-align: middle" /><b><label class="lbinfo2">Por seguridad actualice su contrase&ntilde;a</label></b></td></tr>
                <tr><td align="center"  colspan="2"><div class="lbFracaso" id="mensaje" style="font-size: 15px;">${mensaje}</div></td>
                <tr><td align="center"  colspan="2"><div id="mensaje1" ></div></td></tr>
                <tr><td align="left"  width="50%" style="font-size: 14px;">Contrase&ntilde;a</td><td ><input type='password' autocomplete="off" id="contrasena_actual" size="40"  onkeydown="return permiteOnkeyDown(event, 'num_car')" maxlength="40" /></td></tr>
                <tr><td align="left" style="font-size: 14px;">Confirmar Contrase&ntilde;a</td><td ><input type='password' autocomplete="off" id="contrasena_nueva" size="40" maxlength="40" onkeydown="return permiteOnkeyDown(event, 'num_car')" /></td></tr>
                <tr><td colspan="2" align="center">
                        <security:authorize access="hasAnyAuthority('PERFIL_SISGECO','PERFIL_ADMUSU') ">
                            <input name="btnContinuar" id="btnContinuar" type="button" value="Iniciar Sesion"/> 
                        </security:authorize>
                        <input type="button" id="btnCambiar" name="btnCambiar"   value="Cambiar Contrasena"/>
                        <input type="reset" id="resete" name="reset"  value="Limpiar" />
                        <input type="button" id="btnCancelar" name="btnCambiar"   value="Cancelar"/>
                        <input type="hidden" id="tkRECCON" value="${numCambioContrasena}"/>
                    </td>
                </tr>
            </table>
        </form>
        <script type="text/javascript">
            $(document).ready(function () {
                inicializa_cambiarContrasenia();
            });
        </script>
    </body>
</html>


