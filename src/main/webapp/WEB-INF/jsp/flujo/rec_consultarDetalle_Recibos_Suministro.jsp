<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="accionConsultarRecibos">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all"> 
            <table class="w90 tdCent" >
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th><th class="w15"></th><th class="w30"></th></tr>
                </thead>
                <tbody> 
                    <tr>
                        <td class="tdIzq"></td>
                        <td><input type="hidden" class="txtLabel rstAdminUU_Cat" id="txtNumInscripcion_CDRS_Rec" name="txtNumInscripcion_CDRS_Rec"  disabled/></td>
                        <td class="tdIzq"></td>
                        <td></td>
                    </tr>
                    
                </tbody>
            </table> 

            <p class="titulo1 ui-widget-header ui-corner-all">DETALLE DEL RECIBO</p>
            <hr><div id="mensaje_CDRS_Rec" class="mensaje "><span class="lbinfo"></span></div><hr><br>
            <div  id="tablaDetalle_Recibo_CDRS_Rec" align="center">
            </div>
            <br>
            <div align="right" class="w85">
                <button type="button" id="btnImprimir_CDRS_Rec" name="btnImprimir_CDRS_Rec"  >IMPRIMIR</button>
                <button type="button" id="btnRegresar_CDRS_Rec" name="btnRegresar_CDRS_Rec" onclick="regresar_principal_recibo_CRS_Rec();return false;" >REGRESAR</button>
            </div> 
        </div>
        <div>
            <input type="hidden"  id="idFlujo_CDRS_Rec" name="idFlujo_CDRS_Rec" value="${flowExecutionUrl}"  />
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_rec_consultarDetalleRecibos_Suministro('${num_inscripcion}','${id_recibo}');
    $(document).ready(function(){
        after_ready_rec_consultarDetalleRecibos_Suministro('${id_recibo}');
    });    
</script>