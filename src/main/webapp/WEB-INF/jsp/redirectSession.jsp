<%@ page session="false"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
    <head>
        <title>.::Sistema Comercial EPS-SEDACUSCO::.</title>
    </head>
    <body>
        <div style="height: 700px; width: 90%;">

        </div>
        <script>
            $("#verificarJavascriptEnabled_redirect").html("");
        </script>
        <div id="dialog-redirect" style="display: none" title="LA SESI&Oacute;N HA TERMINADO">
            <p align="center"><label id="msjCierre"></label></p>
            <p align="center"><strong>LA SESION HA TERMINADO</strong></p>
        </div>
        <%
            HttpSession session2 = request.getSession(false);
            if (session2 != null) {
                session2.invalidate();
            }
        %>
        <script type="text/javascript" >
            try {
                $(function () {
                    $("#dialog-redirect").dialog("open");
                });
                $("#dialog:ui-dialog").dialog("destroy");
                $("#dialog-redirect").dialog({
                    autoOpen: true,
                    height: 160,
                    width: 280,
                    modal: true,
                    resizable: false,
                    open: function (event, ui) {
                        $($(this)).parent().children().children('.ui-dialog-titlebar-close').hide();
                    },
                    buttons: {
                        Aceptar: function () {
                            $(this).dialog("close");
                            location = "login.htm";
                            return false;
                        }
                    }
                });
            }
            catch (e) {
                location = "login.htm";
            }
        </script>
    </body>
</html>
