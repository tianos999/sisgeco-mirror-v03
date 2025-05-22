<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="div_Plan_Mant">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <input type="hidden" name="id_flujo_DPM" id="id_flujo_DPM" value="${flowExecutionUrl}" />
            <p class="titulo1 ui-widget-header ui-corner-all">DETALLE PLAN DE MANTENIMIENTO N&ordm; ${Num_Plan}</p>
            <div id="mensaPMDet"><p class="lbinfo2">CARGANDO DATOS ...</p></div>
            <table width="85%">
                <tr><td ></td><td ></td><td ></td><td ></td></tr>
                
                <tr>
                    <td ><strong>N° PLAN:</strong></td><td><input type="text" class="txtLabel" disabled id="num_planDPM" name="num_planDPM" value="${Num_Plan}" /></td>
                    <td ><strong>FECHA DEL PLAN</strong></td><td><input type="text" class="txtLabel" disabled id="fechaDPM" name="fechaDPM" /></td>
                </tr>
                <tr>
                    <td ><strong>TIPO DE PLAN</strong></td><td><input type="text" class="txtLabel" disabled id="tipoDPM" name="tipoDPM" /></td>
                    <td ><strong>CANTIDAD </strong></td><td><input type="text" class="txtLabel" disabled id="cantidadDPM" name="cantidadDPM" /></td>
                </tr>
                <tr><td ></td><td ></td><td ></td><td ></td></tr>
                <tr><td ></td><td ></td><td ></td><td ></td></tr>

            </table>
            <input type="hidden" id="numPlanDt" name="numPlanDt" value="${Num_Plan}"/>
            <table id="gridPlanManttoDetalle" align="center"></table>
            <div id="gridPlanManttoDetalle" align="center"></div>
            <div >
                <table width="85%">
                    <tr> 
                        <td>
                            <input type="button" id="reportepdf_DPM" name="reportepdf_DPM" value="REPORTE PDF" />
                            <input type="button" id="reportexls_DPM" name="reportexls_DPM" value="REPORTE XLS" />
                        </td>
                    </tr>
                </table>
            </div>
            <p></p>
            <div align="center"><input type="button" id="btnRegresarDPM" name="btnRegresarDPM" value="REGRESAR"> </div>
            <script type="text/javascript">
               
            </script>
        </div>
    </div>
</div>
<script type="text/javascript">    
   
    $(document).ready(function(){
        inicia_cmed_planMatenimientoDetalle();
        cargaDetallePlanMantenimiento();  
    });
</script>