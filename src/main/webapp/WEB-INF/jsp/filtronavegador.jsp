<%@ page session="false"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=utf-8">
        <link href='imagenes/logo.ico' rel='shortcut icon' type='image/x-icon'/>
        <script src="resources/js/jquery-1.5.min.js?1.0.4" type="text/javascript"></script>
        <script src="resources/js/jquery.client.js?1.0.4" type="text/javascript"></script>
        <title>NAVEGADOR NO SOPORTADO</title>
        <style type="text/css">
            body{
                background-color: #4B8CE7;
            }
            #tb_filtro{
                margin-top: 130px;
                background-color: white;
                border-radius: 15px;
                height: 205px;
            }
            .af{
                font-weight:bold;
            }
        </style>
        <script>
            if ($.client.os === "Windows") {
                document.write('<style type="text/css">html,body,*{font-family: Helvetica;letter-spacing:0px}</style>');
            } else {
                document.write('<style type="text/css">html,body,*{font-family: Verdana, Arial, sans-serif;font-size:9px}</style>');
            }
        </script>
    </head>
    <%
        HttpSession session2 = request.getSession(false);
        if (session2 != null) {
            session2.invalidate();
        }
    %>
    <body>
        <table id="tb_filtro" align="center" cellspacing="3" width="470" style="border-radius:15px;color:#2E6E9E;" >
            <tbody>
                <tr>
                    <td colspan="2" align="center">
                        <b><span style="font-size: 16px;" class="af" >SISGECO v 1.0</span></b>
                    </td>
                </tr>
                <tr>
                    <td align="center" rowspan="5" style="padding-right: 15px">
                        <img alt="" width="120px" src="resources/imagenes/logo.png">
                    </td>
                </tr>
                <tr>
                    <td>Navegador <span style="color:red;"><strong>NO</strong></span> soportado : <span style="text-transform: uppercase"><script>document.write($.client.browser);</script></span></td>
                </tr>
                <tr>
                    <td>Recomendado 
                        <a href="http://www.mozilla.com/es-ES/firefox/">Mozilla Firefox 8+</a>
                        <img src="resources/imagenes/firefox_permitido.png" width="30" height="30">
                    </td>
                </tr>
                <tr>
                    <td colspan="2" align="center">
                        <br>
                        <br>
                        <b>EQUIPO - JDSOFT</b>
                    </td>
                </tr>
            </tbody>
        </table>
    </body>
</html>