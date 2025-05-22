<%-- 
    Document   : cas_consultarSuministrosImpedimentosPermanente
    Created on : 21/05/2014, 08:17:25 AM
    Author     : jacostap
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="miDiv_CSIP_Cas">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONSULTAR SUMINISTROS CON IMPEDIMENTO PERMANENTE</p>
            <div>
                <input type="radio" name="miRadiotipoCSIP_Cas" value="0" checked id="rbtProvDistCicloCSIP_Cas" ><label for="rbtProvDistCicloCSIP_Cas"> BUSCAR POR PROVINCIA - DISTRITO - CICLO</label>
                <input type="radio" name="miRadiotipoCSIP_Cas" value="1"  id="rbtSuministroCSIP_Cas" ><label for="rbtSuministroCSIP_Cas">BUSCAR POR SUMINISTRO</label>
                
            </div>
            <br/>
            <hr/><div id="mensajeCSIP_Cas" class="mensaje"><span class="lbinfo">INGRESE N&Uacute;MERO DE SUMINISTRO</span></div> <hr/>
            <br />
            <table align="center" class="w100">
                <tr>
                    <td>
                        <div id="div_2_CSIP_Cas">
                            <table width="95%" align="center"  id="tablaCodCastral">
                                <tbody>
                                    <tr><td></td></tr>
                                    <tr>
                                        <td align="center"><label for="txt_idProvinciaCSIP_Cas">(*)PROVINCIA</label></td>
                                        <td align="center"><label for="txt_idDistritoCSIP_Cas">(*)DISTRITO</label></td>
                                        <td align="center"><label for="txtIdCicloCSIP_Cas">(*)CICLO</label></td>
                                        <td align="center"><label for="txtIdImpedimentoCSIP_Cas">IMPEDIMENTO</label></td>
                                    </tr>

                                    <tr>
                                        <td align="center"><input type="text" id="txt_idProvinciaCSIP_Cas" name="txt_idProvinciaCSIP_Cas" size="3" maxlength="3" class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num_car');"/> <input type="text" id="txt_descProvinciaCSIP_Cas" name="txt_descProvinciaCSIP_Cas" class="w65 tdCent" readonly/></td>
                                        <td align="center"><input type="text" id="txt_idDistritoCSIP_Cas" name="txt_idDistritoCSIP_Cas" size="3" maxlength="3" onkeypress="return (event, 'num_car');" class="tdCent "/>  <input type="text" id="txt_descDistritoCSIP_Cas" name="txt_descDistritoCSIP_Cas" readonly  class="w65 tdCent"  /></td>
                                        <td align="center"><input type="text" id="txtIdCicloCSIP_Cas" name="txtIdCicloCSIP_Cas" size="3" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num');" class="tdCent "/>  <input type="text" id="txtDescCicloCSIP_Cas" name="txtDescCicloCSIP_Cas" class="w65 tdCent" readonly /></td>
                                        <td align="center"><input type="text" id="txtIdImpedimentoCSIP_Cas" name="txtIdImpedimentoCSIP_Cas" value=""  size="5" maxlength="5" class="tdCent"/> <input type="text" name="txtDescImpedimentoCSIP_Cas" value="" id="txtDescImpedimentoCSIP_Cas" class="w65 tdCent" readonly/></td>
                                        <td></td>
                                    </tr>
                                    <tr>
                                        <td colspan="6">
                                            <span class="lbinfo">(*) Campos obligatorios.</span>
                                        </td>
                                    </tr>                        
                                </tbody>
                            </table>
                        </div>
                        <div id="div_4_CSIP_Cas">
                            <table width="95%" align="center" cellspacing="5" id="tablaSuministroImpedimentoCSIP_Cas">
                                <tr>
                                    <td colspan="2" class="tdCent">N&deg; DE SUMINISTRO &nbsp;
                                        <input id="txt_suministroCSIP_Cas" name="txt_suministroCSIP_Cas" title="Ingrese Suministro" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num_car');" maxlength="9" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>                        
                                    </td>
                                </tr>               
                            </table>
                        </div>

                        <div align="center">
                            <button type="button" id="btn_buscarImpediSumi_CSIP_Cas" name="btn_buscarImpediSumi_CSIP_Cas">BUSCAR</button>
                            <input type="hidden" id="hdd_id_Provincia_CSIP_Cas" name="hdd_id_Provincia_CSIP_Cas" />
                            <input type="hidden" id="hdd_id_Distrito_CSIP_Cas" name="hdd_id_Distrito_CSIP_Cas" />
                            <input type="hidden"  id="idFlujo_CSIP_Cas" name="idFlujo_CSIP_Cas" value="${flowExecutionUrl}"  />
                        </div>
                    </td>
                </tr>  
            </table>           
            <br />
            <br />
            <div id="id_tabla_SuministrosImpedimentos_CSIP_Cas" >

            </div>

        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_cas_consultarSuministrosImpedimentosPermanente(${listaProvinciasPredio_CSIP_Cas},'${usuarioProvincia}','${usuarioDistrito}',${listaImpedimentosPermanentes});
    $(document).ready(function(){
        after_ready_cas_consultarSuministrosImpedimentosPermanente();        
    }); 
</script>
