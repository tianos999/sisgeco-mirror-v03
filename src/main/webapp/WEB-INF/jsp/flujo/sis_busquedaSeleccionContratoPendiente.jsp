<%-- 
    Document   : sis_busquedaSeleccionDocumento
    Created on : 03/08/2013, 04:38:43 AM
    Author     : pjatoche
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div class="ui-corner-all">
    <div class="w100">      
        <table class="w100">
            <thead>
                <tr>
                    <th></th>
                    <th></th>
                </tr>
            </thead>
            <tbody>
                <tr>
                    <td class="tdIzq">                        
                        <input type="radio" name="miRadiotipoBSC_Sis" value="1" id="rbtDocumentoBSC_Sis" checked/> 
                        <label for="rbtDocumentoBSC_Sis" id="lblDocumentoBSC_Sis">POR DOCUMENTO</label>
                        <input type="radio" name="miRadiotipoBSC_Sis" value="2" id="rbtSolicitanteBSC_Sis"/> 
                        <label for="rbtSolicitanteBSC_Sis"  id="lblSolicitanteBSC_Sis">POR SOLICITANTE</label>
                    </td>
                    <td class="tdDer">
                        <input type="checkbox" style="visibility: hidden" id="chkAnuladoBSC_Sis"/><label for="chkAnuladoBSC_Sis" style="visibility: hidden">ANULADOS</label>        
                    </td>
                </tr>
            </tbody>
        </table>
    </div>
    <hr/>
    <div id="mensajeBSC_Sis" class="mensaje">
        <span class="lbinfo">INGRESE TIPO DOCUMENTO Y N&Uacute;MERO DE DOCUMENTO</span>
    </div>
    <hr/>
    <div class="tdCent w100">
        <table width="95%" align="center" cellspacing="5" >
            <tr>
                <td>
                    <div id="div_1_BSC_Sis">
                        TIPO DOCUMENTO&nbsp;
                        <input type="text" id="txt_TipoDocumentoBSC_Sis" name="txt_TipoDocumentoBSC_Sis" title="Ingrese Tipo de Documento" class="tdCent textUpper" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="2" size="5"/>
                        <input type="text" id="txt_TipoDocumentoDescBSC_Sis" disabled name="txt_TipoDocumentoDescBSC_Sis" class="tdCent textUpper" size="20"/>
                        &nbsp;&nbsp;&nbsp;N&deg; DOCUMENTO &nbsp;
                        <input type="text" id="txt_NumDocumentoBSC_Sis" name="txt_NumDocumentoBSC_Sis" size="20" title="Ingrese N&uacute;mero de Documento" class="textUpper tdCent" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="8"/>
                    </div>
                </td>            
                <td>
                    <div id="div_2_BSC_Sis">
                        APELLIDO-NOMBRE&nbsp;&nbsp;&nbsp;<input id="txtNombreBSC_Sis" class="textUpper" type="text" name="txtNombreBSC_Sis" maxlength="35" size="35"/>
                    </div>  
                </td>
            </tr>
        </table>
        <div align="center">
            <button type="button" id="btnBuscarBSC_Sis">BUSCAR</button>
        </div>
    </div>   
    <br/>
    <div>
        <table id='listBSC_Sis'></table>
        <div id='plistBSC_Sis'></div>
    </div>   

    <input type="hidden" id="txtHIdInputSelBSC_Sis"/>
    <input type="hidden" id="txtHIdBtnBSC_Sis"/>
    <input type="hidden" id="txtHIdSigBSC_Sis"/>
    <input type="hidden" id="txtHIdUltimoCheckBSC_Sis"/> <!-- almacena el valor de la ultima opcion checkada -->
</div>

<script type="text/javascript">    
    $(document).ready(function(){
        inicializar_sis_busquedaSeleccionContratoPendiente(${listaTipoDocumentoCliente});        
    }); 
</script>