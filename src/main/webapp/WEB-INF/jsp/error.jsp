<%@ page session="false"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix='c' uri='http://java.sun.com/jstl/core_rt' %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<html>
    <head>
        <link href='imagenes/logo.ico' rel='shortcut icon' type='image/x-icon'/>
        <script type="text/javascript" src="resources/js/jquery-1.5.min.js?1.0.4"></script>
        <script type="text/javascript" src="resources/js/funcionesGenerales.js?1.0.4"></script>
        <script type="text/javascript" src="resources/js/jquery-ui-1.8.20.min.js?1.0.4"></script>
        <link rel="stylesheet" type="text/css" media="screen" href="resources/css/redmond/jquery-ui-1.8.10.custom.css?1.0.4" />
        <link rel="stylesheet" href="resources/css/AdminUsuarios.css?1.0.4"/>
        <script src="resources/js/jquery.client.js?1.0.4" type="text/javascript"></script>
        <script type="text/javascript">
            if ($.client.os == "Windows") {
                document.write('<style type="text/css">html,body,*{font-family: Helvetica;letter-spacing:0px}</style>');
            } else {
                document.write('<style type="text/css">html,body,*{font-family: Verdana, Arial, sans-serif;}</style>');
            }
        </script>
    </head>
    <body>
        <div  id="dialog-redirect" align="center">
            <img alt=""  src="resources/imagenes/warning.jpg" width="50px" />
            <p></p>
            <b><label id="msjErr" style="text-transform: uppercase;font-size: 9px;"></label></b>
        </div>
        <script type="text/javascript"  language="JavaScript">
            <c:set var="invalidarsesion" value="0" />
            $(function () {
                $("#msjErr").hide();
            <c:if test="${not empty param.notfound}">
                $("#msjErr").text("Lo sentimos la pagina no se encuentra disponible.");
            </c:if>
            <c:if test="${not empty param.sessionexceeded}">
                $("#msjErr").text("El usuario ha excedido el maximo de sesiones");
            </c:if>
            <c:if test="${not empty expired_page}">
                $("#msjErr").text("La pagina que ha solicitado ha expirado.");
            </c:if>
            <c:if test="${not empty notfound}">
                $("#msjErr").text("Lo sentimos la pagina no se encuentra disponible.");
            </c:if>
            <c:if test="${not empty param.sinacceso}">
                <c:set var="invalidarsesion" value="1" />
                if (location.pathname == '/SistemaComercialEPS/login.htm')
                    $("#msjErr").text("El usuario ya se encuentra logueado ");
                else
                    $("#msjErr").text("El usuario no tiene acceso al recurso ");
            </c:if>
            <%!
                String jsp_invalidarsesion = "0";
            %>
            <%
                jsp_invalidarsesion = (String) pageContext.getAttribute("invalidarsesion");
                if (jsp_invalidarsesion.equals("1")) {
                    HttpSession session2 = request.getSession(false);
                    if (session2 != null) {
                        session2.invalidate();
                    }
                    response.sendRedirect("login.htm");
                }
            %>
            });
            $(document).ready(function () {
            <c:if test='${invalidarsesion eq "0"}'>
                $("#dialog-redirect").dialog("open");
            </c:if>
            });
            $("#dialog:ui-dialog").dialog("destroy");
            $("#dialog-redirect").dialog({
                autoOpen: false,
                height: 170,
                title: '¡ ADVERTENCIA !',
                width: 280,
                modal: true,
                resizable: false,
                closeOnEscape: false,
                open: function (event, ui) {
                    quitarBotonCloseDialogo($(this));
                    $("#msjErr").show();
                },
                buttons: {
                    Regresar: function () {
                        $(this).dialog("close");
                        location.href = "${pageTarget}";
                        return false;
                    }
                }

            });
        </script>
    </body>   
</html>