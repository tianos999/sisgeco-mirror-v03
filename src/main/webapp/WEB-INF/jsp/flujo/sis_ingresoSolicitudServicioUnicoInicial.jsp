<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<jsp:useBean id="tbServicio" scope="request" class="comercial.entity.TbServicio"></jsp:useBean>

    <div id="ingresarSolicitudServicioUnico${sufijo}">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">INGRESAR SOLICITUD SERVICIO - ${tbServicio.descripcion}</p>              
            <c:if test="${!tieneAsiento}">
                <div id="msjError${sufijo}" class="h15px lbFracaso">SERVICIO NO CUENTA CON INTERFAZ CONTABLE PARA GENERAR ASIENTOS</div>  
            </c:if>
            <c:if test="${tieneAsiento}">
                <div id="msjError${sufijo}" class="h15px"></div>  
                <table border="0" width="35%" cellspacing="5"  align="center">                 
                    <thead>
                        <tr>
                            <th width="7%"></th><th width="20%"></th><th width="15%"></th><th width="50%"></th><th width="7%"></th>
                        </tr>
                    </thead>
                    <tbody>                       
                        <tr ><td></td>
                            <td><label for="txtIdProvincia${sufijo}">PROVINCIA</label></td>                        
                            <td><input type="text" id="txtIdProvincia${sufijo}" name="txtIdProvincia${sufijo}" maxlength="4"  class="textUpper w100 tdCent" tabindex="1"/></td>    
                            <td><input type="text" id="txtDescProvincia${sufijo}" name="txtDescProvincia${sufijo}"  maxlength="8" readonly class="textUpper w100 " /></td> 
                            <td></td>
                        </tr> 
                        <tr >
                            <td></td>
                            <td><label for="txtIdDistrito${sufijo}">DISTRITO</label></td>
                            <td><input type="text" id="txtIdDistrito${sufijo}" name="txtIdDistrito${sufijo}"  maxlength="4"  class="textUpper w100 tdCent" tabindex="2" /></td>    
                            <td><input type="text" id="txtDescDistrito${sufijo}" name="txtDescDistrito${sufijo}" maxlength="10" readonly=""  class="textUpper w100"/></td>
                            <td></td>
                        </tr>    
                        <tr> <td colspan="5"> &nbsp;</td> </tr>    
                        <tr>
                            <td colspan="5" align="center"> <button type="button" id="btnSiguiente${sufijo}" name="btnSiguiente${sufijo}" tabindex="3">SIGUIENTE</button></td>
                        </tr>          
                    </tbody>
                </table>
                <div>
                    <input type="hidden" id="txtHFlujo${sufijo}" name="txtHFlujo${sufijo}" value="${flowExecutionUrl}"/>
                </div>
                <script type="text/javascript">
                    inicializar_mac_ingresoSolicitudServicioUnicoInicial(${listaProvinciasGenCarg}, '${sufijo}');
                </script>
            </c:if>
        </div>
    </div>
</div>
