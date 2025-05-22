<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<div id="seguimientoIncidenciasCI_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">SEGUIMIENTO DE INCIDENCIAS</p>    
            <hr/>
            <div id="msjErrorCI_Mac" class="h15px"></div>
            <hr/>
            <div>
                <table class="w100" cellspacing="7">
                    <tbody>
                        <tr>
                            <td class="tdDer">FECHA INICIO&nbsp;<input style="width: 60px;" id="txt_FechaInicioCI_Mac" type="text" readonly="" /></td>
                            <td class="tdDer">FECHA FINAL&nbsp;<input style="width: 60px;" id="txt_FechaFinCI_Mac" type="text" readonly="" /></td>
                            <td class="tdDer">
                                <button id="btnConsultarCI_Mac">CONSULTAR</button>
                            </td>
                        </tr>
                    </tbody>                    
                </table>                
            </div>
            <div>
                <table id="tbIncidenciasCI_Mac"></table>
                <div id="pTbIncidenciasCI_Mac"></div>
            </div>
            <div id="dialog-accionesIncidenciaCI_Mac"></div>
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_mac_consultarIncidencias();
</script>