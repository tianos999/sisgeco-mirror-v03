<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<div id="ingresarSolicitudServicioFactPadre">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">INGRESAR SOLICITUD SERVICIO DE FACTIBILIDAD</p>            
            <div id="msjErrorISSF_Mac" class="h15px"></div>            
            <table border="0" width="35%" cellspacing="5"  align="center">                 
                <thead>
                    <tr>
                        <th width="7%"></th><th width="20%"></th><th width="15%"></th><th width="50%"></th><th width="7%"></th>
                    </tr>
                </thead>
                <tbody>                       
                    <tr ><td></td>
                        <td><label for="txtIdProvinciaISSF_Mac">PROVINCIA</label></td>                        
                        <td><input type="text" id="txtIdProvinciaISSF_Mac" name="txtIdProvinciaISSF_Mac" maxlength="4"  class="textUpper w100 tdCent" tabindex="1"/></td>    
                        <td><input type="text" id="txtDescProvinciaISSF_Mac" name="txtDescProvinciaISSF_Mac"  maxlength="8" readonly class="textUpper w100 " /></td> 
                        <td></td>
                    </tr> 
                    <tr >
                        <td></td>
                        <td><label for="txtIdDistritoISSF_Mac">DISTRITO</label></td>
                        <td><input type="text" id="txtIdDistritoISSF_Mac" name="txtIdDistritoISSF_Mac"  maxlength="4"  class="textUpper w100 tdCent" tabindex="2" /></td>    
                        <td><input type="text" id="txtDescDistritoISSF_Mac" name="txtDescDistritoISSF_Mac" maxlength="10" readonly=""  class="textUpper w100"/></td>
                        <td></td>
                    </tr>    
                    <tr> <td colspan="5"> &nbsp;</td> </tr>    
                    <tr>
                        <td colspan="5" align="center"> <button type="button" id="btnSiguienteISSF_Mac" name="btnSiguienteISSF_Mac" tabindex="3">SIGUIENTE</button></td>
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
    inicializar_mac_ingresoSolicitudServicioFactInicial(${listaProvinciasGenCarg},${usuarioProvincia},${usuarioDistrito});
</script>