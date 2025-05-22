<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<div>
    <div class="toggler">
        <form action=""  name="formPC_COB" method="post" id="formPC_COB">
            <div  id="effect"  class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all">Prioridad de Pago de Conceptos por Convenio</p>
                <hr/>
                <div id="mensajePC_COB" class="mensaje tdCent">
                    <span class="lbinfo">Seleccione un Concepto</span>
                </div>
                <hr/>
                <br/>
                <table>
                    <tr>
                        <td class="w50" valign="top">
                            <div align="center" >
                                <table id="list48PC_COB"  ></table>
                                <div id="plist48PC_COB"></div>
                            </div> 
                        </td>
                        <td class="w50" valign="top">
                            <table>
                                <tr>
                                    <td class="w20">ID CONCEPTO</td>
                                    <td class="w70">
                                        <input type="hidden"  id="txtIdConceptoHiddenPC_COB" name="txtIdConceptoHiddenPC_COB"/> 
                                        <input type="text"  id="txtIdConceptoPC_COB" name="txtIdConceptoPC_COB" class="w20 tdCent textUpper" readonly/> 
                                    </td>
                                </tr>
                                <tr>
                                    <td class="w20">CONCEPTO</td>
                                    <td class="w70">
                                        <input type="text"  id="txtDescConceptoPC_COB" name="txtDescConceptoPC_COB" class="w100 textUpper" readonly/> 
                                    </td>
                                </tr>
                                <tr>
                                    <td class="w20">PRIORIDAD</td>

                                    <td class="w70">
                                        <input type="text"  id="txtPrioridadPC_COB" name="txtPrioridadPC_COB"  class="w30 tdCent textUpper txt" onkeydown="return permiteOnkeyDown(event,'num')"/> 
                                    </td>
                                </tr>
                                <tr>
                                    <td colspan="2">
                                        <div align="right">
                                            <button type="button" id="btnGuardarPC_COB" name="btnGuardarPC_COB" >GUARDAR PRIORIDAD</button>
                                        </div>
                                    </td>
                                </tr>
                            </table> 
                        </td>
                    </tr> 
                </table>

            </div>            
        </form>
    </div>
</div>
<div id="dialog-ConfirmaGuardarPC_COB">
</div>
<script type="text/javascript">
    $(document).ready(function() {        
        after_ready_cob_prioridad_conceptos();
         
    });
</script>



