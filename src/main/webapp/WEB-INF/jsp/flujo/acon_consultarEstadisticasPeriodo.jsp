<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div>
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">An&aacute;lisis de consumos-consultar estad&iacute;sticas de consumos</p>
            <hr>
            <div id="mensajeCons_ACon" class="mensaje"><span class="lbinfo">Los campos con asterisco (*) son obligatorios</span></div>
            <hr><br>
            <div id="tabs_CEP_ACon">
                <ul>
                    <li><a id="t_tabPeriodoCEP_ACon" href="#tabPeriodoCEP_ACon">Por periodo</a></li>
                    <li><a id="t_tabSuministroCEP_ACon" href="#tabSuministroCEP_ACon">Por suministro</a></li>
                </ul>
                <div id="tabPeriodoCEP_ACon">
                    <c:import url="acon_CECPeriodo.jsp" />
                </div>
                <div id="tabSuministroCEP_ACon">
                    <c:import url="acon_CECSuministro.jsp" />                    
                </div>
                <c:set var="periodo" value="${periodoActual.tbPeriodoPK.idPeriodoAnio*100 + periodoActual.tbPeriodoPK.idPeriodoMes}"></c:set>
                <input type="hidden" id="txtHPeriodoCEP_ACon" name="txtHPeriodoCEP_ACon" value="${periodo}"/>
            </div>                   
        </div>
    </div>
</div>
<div id="dialog-charACCEC" title="Informaci&oacute;n de los Consumos del Suministro">    
</div>
<script type="text/javascript">    
    inicializar_acon_consultarEstadisticasPeriodo(${listaProvincias},${usuarioProvincia},${usuarioDistrito},${listaCategorias},${listaTipoAnalisis},${listaGrupos});
    $(document).ready(function(){
        after_ready_acon_consultarEstadisticasPeriodo('${fechaActual.getFecha()}');        
    });
</script>                
