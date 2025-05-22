<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<div id="ingresarSolicitudServicioConCostoPadre">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">INGRESAR SOLICITUD SERVICIO CON COSTO</p>            
            <div id="msjErrorISSCC_Mac" class="h15px"></div>            
            <table border="0" width="35%" cellspacing="5"  align="center">                 
                <thead>
                    <tr>
                        <th width="7%"></th><th width="20%"></th><th width="15%"></th><th width="50%"></th><th width="7%"></th>
                    </tr>
                </thead>
                <tbody>                       
                    <tr ><td></td>
                        <td><label for="txtIdProvinciaISSCC_Mac">PROVINCIA</label></td>                        
                        <td><input type="text" id="txtIdProvinciaISSCC_Mac" name="txtIdProvinciaISSCC_Mac" maxlength="4"  class="textUpper w100 tdCent" tabindex="1"/></td>    
                        <td><input type="text" id="txtDescProvinciaISSCC_Mac" name="txtDescProvinciaISSCC_Mac"  maxlength="8" readonly class="textUpper w100 " /></td> 
                        <td></td>
                    </tr> 
                    <tr >
                        <td></td>
                        <td><label for="txtIdDistritoISSCC_Mac">DISTRITO</label></td>
                        <td><input type="text" id="txtIdDistritoISSCC_Mac" name="txtIdDistritoISSCC_Mac"  maxlength="4"  class="textUpper w100 tdCent" tabindex="2" /></td>    
                        <td><input type="text" id="txtDescDistritoISSCC_Mac" name="txtDescDistritoISSCC_Mac" maxlength="10" readonly=""  class="textUpper w100"/></td>
                        <td></td>
                    </tr>    
                    <tr> <td colspan="5"> &nbsp;</td> </tr>    
                    <tr>
                        <td colspan="5" align="center"> <button type="button" id="btnSiguienteISSCC_Mac" name="btnSiguienteISSCC_Mac" tabindex="3">SIGUIENTE</button></td>
                    </tr>          
                </tbody>
            </table>
            <div>
                <input type="hidden" id="txtHFlujoISSSCI_Mac" name="txtHFlujoISSSCI_Mac" value="${flowExecutionUrl}"/>
            </div>
        </div>
    </div>
</div>
<script type="text/javascript">    
    inicializar_mac_ingresoSolicitudServicioConCostoInicial(${listaProvinciasGenCarg},${usuarioProvincia},${usuarioDistrito});
</script>