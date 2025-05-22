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
                    <td class="tdIzq" colspan="2">                        
                        <input type="radio" name="miRadiotipoOR_Mac" value="1" id="rbtDocumentoOR_Mac" checked/> 
                        <label for="rbtDocumentoOR_Mac" id="lblDocumentoOR_Mac">POR DOCUMENTO</label>
                        <input type="radio" name="miRadiotipoOR_Mac" value="2" id="rbtSolicitanteOR_Mac"/> 
                        <label for="rbtSolicitanteOR_Mac"  id="lblSolicitanteOR_Mac">POR SOLICITANTE</label>
                    </td>
                </tr>
            </tbody>
        </table>
    </div>
    <hr/>
    <div id="mensajeOR_Mac" class="mensaje">
        <span class="lbinfo">INGRESE TIPO DOCUMENTO Y N&Uacute;MERO DE DOCUMENTO</span>
    </div>
    <hr/>
    <div class="tdCent">
        <table width="95%" align="center" cellspacing="5" >
            <tr>
                <td>
                    <div id="div_1_OR_Mac">
                        TIPO DOCUMENTO&nbsp;
                        <input type="text" id="txt_TipoDocumentoOR_Mac" name="txt_TipoDocumentoOR_Mac" title="Ingrese Tipo de Documento" class="tdCent textUpper" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="2" size="5"/>
                        <input type="text" id="txt_TipoDocumentoDescOR_Mac" disabled name="txt_TipoDocumentoDescOR_Mac" class="tdCent textUpper" size="20"/>
                        &nbsp;&nbsp;&nbsp;N&deg; DOCUMENTO &nbsp;
                        <input type="text" id="txt_NumDocumentoOR_Mac" name="txt_NumDocumentoOR_Mac" size="20" title="Ingrese N&uacute;mero de Documento" class="textUpper tdCent" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="8"/>            
                    </div>
                </td>
                <td>
                    <div id="div_2_OR_Mac">
                        APELLIDO-NOMBRE&nbsp;&nbsp;&nbsp;<input id="txtNombreOR_Mac" class="textUpper" type="text" name="txtNombreOR_Mac" maxlength="35" size="35"/>            
                    </div>          
                </td>
            </tr>
        </table>
        <div >
            <button type="button" id="btnBuscarOR_Mac">BUSCAR</button>
        </div>
    </div>    
    <br/>
    <div>
        <table id='listOR_Mac'></table>
        <div id='plistOR_Mac'></div>
    </div>   

    <input type="hidden" id="txtHIdInputSelOR_Mac"/>
    <input type="hidden" id="txtHIdBtnOR_Mac"/>
    <input type="hidden" id="txtHIdSigOR_Mac"/>
    <input type="hidden" id="txtHIdCorrZonalOR_Mac"/>
    <input type="hidden" id="txtHDescZonalOR_Mac"/>
    <input type="hidden" id="txtHIdUltimoCheckOR_Mac"/> <!-- almacena el valor de la ultima opcion checkada -->
</div>

<script type="text/javascript">    
    $(document).ready(function(){
        inicializar_mac_OficioRespuestaInicial(${listaTipoDocumentoCliente});
    }); 
</script>