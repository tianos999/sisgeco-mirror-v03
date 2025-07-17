<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>

<c:set var="perfilMensajero" value="false" />

<div id="tb_alertasnotificaciones_ALENOT" style="width: 750px;margin-left: auto;margin-right: auto;">
    <div class="beTitle">BANDEJA DE ENTRADA</div>
    <div id="tabs-left">
        <ul>
            <li><a href="#tabs-1">Notificaciones</a></li>
            <li><a href="#tabs-2">Mensajes</a></li>
            <li><a href="#tabs-3">Alertas</a></li>
        </ul>
        <div id="tabs-1">
            <table id="tb_notificaciones_ALENOT" alt="notificacion" >
                
            </table>
            <div id="p_tb_notificaciones_ALENOT" ></div>
        </div>
        <div id="tabs-2">
            <table id="tb_mensajes_ALENOT"  alt="mensaje">

            </table>
            <div id="p_tb_mensajes_ALENOT" ></div>
        </div>
        <div id="tabs-3">
            <table id="tb_alertas_ALENOT" alt="alerta">
            </table>
        </div>
    </div>
</div>
<security:authorize access="hasAuthority('PERFIL_MENSAJERO')">
    <c:set var="perfilMensajero" value="true" />
</security:authorize>
<script>
    $(document).ready(function() {
        var perfilMensajero = '${perfilMensajero}' == 'true';
        inicia_presentacion(perfilMensajero);
    });
</script>
