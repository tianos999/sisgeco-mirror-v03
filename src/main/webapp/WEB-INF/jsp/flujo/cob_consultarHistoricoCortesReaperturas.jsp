<%-- 
    Document   : cob_consultarHistoricoCortesReaperturas
    Created on : 4/06/2014, 12:29:15 PM
    Author     : jacostap
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="miDiv_CHCR_Cob">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONSULTAR HIST&Oacute;RICO CORTES/REAPERTURAS</p>
            <br/>
            <div id="div_4_CHCR_Cob" class="tdCent h30px">
                N&deg; DE SUMINISTRO &nbsp;
                <input id="txt_suministroCHCR_Cob" name="txt_suministroCHCR_Cob" title="Ingrese Suministro" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num_car');" maxlength="9" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button type="button" id="btn_buscarHistoricoCortesReaperturas_CHCR_Cob" name="btn_buscarHistoricoCortesReaperturas_CHCR_Cob">BUSCAR</button>
            </div>
            <hr/><div id="mensajeCHCR_Cob" class="mensaje"><span class="lbinfo">INGRESE N&Uacute;MERO DE SUMINISTRO</span></div> <hr/>
            <div align="center">
                <input type="hidden" id="hdd_id_Provincia_CHCR_Cob" name="hdd_id_Provincia_CHCR_Cob" />
                <input type="hidden" id="hdd_id_Distrito_CHCR_Cob" name="hdd_id_Distrito_CHCR_Cob" />
                <input type="hidden"  id="idFlujo_CHCR_Cob" name="idFlujo_CHCR_Cob" value="${flowExecutionUrl}"  />
            </div>
           <table  class="w90 tdCent">
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th><th class="w15"></th><th class="w30"></th></tr>
                </thead>
                <tr>
                    <td class="tdIzq">Suministro</td>
                    <td><input type="text" class="txtLabel" id="txtNro_CHCR_Cob" name="txtNro_CHCR_Cob" disabled/></td>
                    <td class="tdIzq">Cod catastral</td>
                    <td><input type="text" class="txtLabel" id="txtCodCat_CHCR_Cob" name="txtCodCat_CHCR_Cob" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Cliente</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtNombre_CHCR_Cob" name="txtNombre_CHCR_Cob" disabled/></td>
                </tr>
                <tr>
                    <td class="tdIzq">Direcci&oacute;n del predio</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtDir_CHCR_Cob" name="txtDir_CHCR_Cob"  disabled /></td>
                </tr>
            </table>
            <p class="titulo1 ui-widget-header ui-corner-all">HIST&Oacute;RICO CORTES/REAPERTURAS</p>
            <div id="id_DivTabla_HistoricoCortesReaperturas_CHCR_Cob" >

            </div>

        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_cob_consultarHistoricoCortesReaperturas(${listaProvinciasPredio_CHCR_Cob},'${usuarioProvincia}','${usuarioDistrito}');
    $(document).ready(function(){
        after_ready_cob_consultarHistoricoCortesReaperturas();
    });
</script>
