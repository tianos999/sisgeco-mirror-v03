<%@ page session="false"%>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<%@page import="javax.naming.AuthenticationException"%>
<%@taglib prefix='c' uri='http://java.sun.com/jstl/core_rt' %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>

<html>
    <head>
        <link href='resources/imagenes/logo.ico' rel='shortcut icon' type='image/x-icon'/>
        <script src="resources/js/jquery-1.5.min.js?1.0.4" type="text/javascript"></script>
        <script src="resources/js/funcionesGenerales.js?1.0.4" type="text/javascript"></script>
        <script src="resources/js/jquery.ui.au.min.js?1.0.4" type="text/javascript"></script>
        <script src="resources/js/jquery.client.js?1.0.4" type="text/javascript"></script>
        <script src="resources/js/funcionesLogin.js?1.0.5" type="text/javascript"></script>
        <link rel="stylesheet" type="text/css" media="screen" href="resources/css/redmond/jquery-ui-1.8.10.custom.css?1.0.4" />
        <link rel="stylesheet" href="resources/css/AdminUsuarios.css?1.0.4"/>
        
        <title>INICIO DE SESI&Oacute;N </title>
        <script type="text/javascript">
            if ($.client.os == "Windows") {
                document.write('<style type="text/css">html,body,*{font-family: Helvetica;letter-spacing:0px}</style>');
            } else {
                document.write('<style type="text/css">html,body,*{font-family: Verdana, Arial, sans-serif;}</style>');
            }
        </script>
        <%@include file="flujo/param_general.jsp" %>
    </head>
    <body>
        <div id="verificarJavascriptEnabled_login" class="javascriptdisabled">
            Si esta viendo esto es porque: Javascript est&aacute; deshabilitado y no se puede continuar
            <script>$("#verificarJavascriptEnabled_login").html("");</script>
        </div>
        <div id="div_PrincipalLogin">
            <div id="div_PrincipalLoginInterno">
                <div id="div_PLI_con">
                    <div id="div_PLI_tit">
                        <p><label class="lbinfo4 f12pt">SISTEMA DE GESTI&Oacute;N COMERCIAL - SISGECO 1.1</label></p>
                        <p><label class="lbinfo4 f11pt"> INICIO DE SESI&Oacute;N</label></p>
                    </div>
                    <div>
                        <div id="div_login_logo" style=""></div>
                        <div id="div_login">
                            <form action="/SistemaComercialEPS/do-login" method="POST" name="formLogin" id="formLogin" >
                                <table align="center" cellspacing="2"  cellpading="1">
                                    <tr><td align="center"  colspan="2" height="20px"><div id="mensaje_login" class="lbinfo">INGRESE SU NOMBRE DE USUARIO Y CONTRASE&Ntilde;A</div><td></tr>
                                    <tr><td>
                                    <table cellspacing="5"   cellpading="5" align="center">
                                            <tr><td align="left">USUARIO</td><td>
                                            <input autofocus placeholder="INGRESE SU USUARIO" 
                                            	type='text' id="txtUsuario_Login" name='username' 
                                            	size="25" onkeypress="return permite(event, 'num_car')" 
                                            	maxlength="8" value='<c:if test="${not empty param.badCredentials}">
                                            	<c:out value="${SPRING_SECURITY_LAST_USERNAME}"/></c:if>'/>
                                            	</td></tr>
                                            	
                                            <tr><td align="left">PASSWORD</td><td>
                                            	<input placeholder="INGRESE SU CONTRASE&Ntilde;A" type='password' 
                                            	id="txtPassword_Login" name='password' size="25" maxlength="20" 
                                            	onkeypress="return permite(event, 'num_car');" />
                                          	</td></tr>
                                            </table>
                                            </td></tr>
                                        <tr><td  align="center" colspan="2">
                                                <button type="submit" id="btnIngresar_Login" name="btnIngresar_Login"  >INGRESAR</button>
                                                <!-- input type="reset"  id="btnReset_Login" name="btnReset_Login"  value="Limpiar"/ -->
                                                <button type="button" id="btnOlvidoContrasena_Login" name="btnOlvidoContrasena_Login"  >&iquest;Olvid&oacute; Contrase&ntilde;a?</button>
                                            </td></tr>
                                    </table>
                                </form>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
            <script type="text/javascript">
                $(window).resize(function () {
                    loginResponsive();
                });
                function loginResponsive() {
                    var ancho = $(window).width();
                    var alto = $(window).height();
                    var anchoLogin = 405;
                    var altoLogin = 205;
                    var scala = (ancho - anchoLogin) / anchoLogin;
                    $("#div_PLI_con").css("transform", "scale(" + scala.toFixed(2) + ")");
                }
                loginResponsive();
                $(document).ready(function () {
                    inicializaLogin();
                    if (${ not empty param.badCredentials}) {
                        var mensaje = <%out.println("'" + this.getServletContext().getAttribute("MOTIVO_ERROR_LOGUEO") + "'");%>;
                        $("#mensaje_login").removeClass("lbinfo");
                        $("#mensaje_login").addClass("lbFracaso");
                        $("#mensaje_login").text(mensaje);
                    }
                    $("#txtUsuario_Login").focus();
                });
        </script>
    </body>
</html>