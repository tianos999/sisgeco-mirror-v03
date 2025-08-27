<%-- 
    Document   : eco_duplicados
    Created on : 07/02/2024, 04:58:38 PM
    Author     : EPS SEDACUSCO
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="ofin_duplicados_rec">
<div class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">DOCUMENTOS ECOEFICIENCIA DUPLICADOS</p>                        
        <hr><div id="msjDuplicados_ECO" class="mensaje "><span class="lbinfo">SELECCIONE EL DOCUMENTO A DUPLICAR</span></div><hr>
        <br/>               
        <div class="w100 tdCent">
            <table class="w100 tdCent" >
                <thead>
                <th class="w50"></th>
                <th class="w50"></th>
                </thead>
                <tbody>
                    <tr>
                        <td align="center" style="vertical-align: top;">
                            <table id="listDuplicados_ECO">
                                <thead>
                                    <tr>
                                        <th>id</th>
                                        <th>duplicado</th>                                            
                                    </tr>
                                </thead>
                                <tbody>
                                    <tr><td>1</td>                                            
                                        <td>
                                            <input type='radio' id='radFichaEcoeficienciaDUP_ECO' checked="" name='radDuplicados_ECO' value="1" /><label class="w95">FICHA ECOEFICIENCIA</label>
                                        </td>                                            
                                    </tr>
                                </tbody>
                            </table>
                        </td>
                        <td class="tdTop">
                            <div id="divInspeccion" class="divReporteRecDuplicados tdCent"> 
                                <strong> N&Uacute;MERO DE FICHA ECOEFICIENCIA</strong> &nbsp;
                                <input type="text" id="txtNumFichaDUP_ECO" name="txtNumFichaDUP_ECO" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent" maxlength="15"/>
                            </div>
                            <br>
                            <div class="tdCent">
                                <button type="button" id="btnImprimirDUP_ECO" name="btnImprimirDUP_ECO" >IMPRIMIR DUPLICADO</button> 
                                <input type="hidden" id="hddOpcionDUP_ECO" name="hddOpcionDUP_ECO" />
                            </div>
                        </td>    
                    </tr>                    
                </tbody>
            </table>

        </div>
        </br>                
    </div>
</div>
</div>
<script type="text/javascript">
    $(document).ready(function () {
       inicializar_ecoeficiencia_duplicados();
    });
            
</script>