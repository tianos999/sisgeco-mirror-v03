<%@ page session="false"%>
<%@ taglib prefix='c' uri='http://java.sun.com/jstl/core_rt' %>
<table id="tb_RECCONT" cellspacing="5" cellpading="5" style="display: none">
    <tr><td align="center" colspan="2"><b>RECUPERAR CONTRASE&Ntilde;A</b></td></tr>
    <tr><td align="center" height="20px"  colspan="2"><div id="mensaje_login"  class="lbInfo2"></div></td>
    <tr><td align="center" >USUARIO  &nbsp; <input type='text' id="usuario"   onkeypress="return permite(event, 'num')" maxlength="8" value='<c:out value="${SPRING_SECURITY_LAST_USERNAME}"/>' /></td></tr>
    <tr><td></td></tr>
    <tr><td colspan="2" align="center">
            <button type="button" id="btnEnviarCorreo" name="btnEnviarCorreo" >ENVIAR CORREO</button>
            <button name="btnCancelar" id="btnCancelar" type="button" >CANCELAR</button>
        </td></tr>
</table>
<%
    HttpSession session2 = request.getSession(false);
    if (session2 != null) {
        session2.invalidate();
    }
%>
<script>
    $(document).ready(function () {
        inicia_recupero_contrasenia();
        $("#tb_RECCONT").show();
    });
</script>