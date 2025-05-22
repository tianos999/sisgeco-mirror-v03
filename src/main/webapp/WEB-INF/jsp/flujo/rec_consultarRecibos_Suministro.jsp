<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="accionConsultarRecibos">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONSULTAR RECIBOS DEL  SUMINISTRO</p>

            <div class="tdCent h30px">
                SUMINISTRO
                <input id="txt_num_inscripcion_CRS_Cat" name="txt_num_inscripcion_CRS_Cat" title="INGRESE SUMINISTRO" size="40" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="9" />                        
                <button type="button" id="btnBuscar_CRS_Rec" name="btnBuscar_CRS_Rec" title="BUSQUE SUMINISTRO ">BUSCAR</button>
            </div>
            <hr><div id="mensaje_CRS_Rec" class="mensaje "><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr>
            <table class="w90 tdCent" >
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th><th class="w15"></th><th class="w30"></th></tr>
                </thead>
                <tbody> 
                    <tr>
                        <td class="tdIzq">Suministro</td>
                        <td><input type="text" class="txtLabel rstConsultar_CRS_Rec" id="txtNumInscripcion_CRS_Rec" name="txtNumInscripcion_CRS_Rec" disabled/></td>
                        <td class="tdIzq">Cod. catastral</td>
                        <td><input type="text" class="txtLabel rstConsultar_CRS_Rec" id="txtCodCat_CRS_Rec" name="txtCodCat_CRS_Rec" disabled /></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">Cliente</td>
                        <td colspan="3"><input type="text" class="txtLabel rstConsultar_CRS_Rec" id="txtNombre_CRS_Rec" name="txtNombre_CRS_Rec" disabled/></td>
                    </tr>
                    <tr>                       
                        <td class="tdIzq">Direcci&oacute;n del predio</td>
                        <td colspan="3"><input type="text" class="txtLabel rstConsultar_CRS_Rec" id="txtDir_CRS_Rec" name="txtDir_CRS_Rec" disabled /></td>
                    </tr>
                </tbody>
            </table>
            <p class="titulo1 ui-widget-header ui-corner-all">RECIBOS EMITIDOS AL SUMINISTRO</p>
            <div  id="tablaRecibo_CDRS_Rec" align="left">
            </div>          
        </div>
        <div>
            <input type="hidden"  id="idFlujo_CRS_Rec" name="idFlujo_CRS_Rec" value="${flowExecutionUrl}"  />
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_rec_consultarRecibos_Suministro();
    $(document).ready(function(){
        after_ready_rec_consultarRecibos_Suministro('${num_inscripcion}');
    });    
</script>