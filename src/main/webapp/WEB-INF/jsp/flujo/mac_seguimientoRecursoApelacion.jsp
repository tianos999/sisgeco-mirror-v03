
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<div id="divPadreSRA_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">RECORRIDO DEL APELACI&Oacute;N</p>                        
            <div>
                <table class="w100" cellspacing="3">
                    <tr><td align="center">INGRESE N&Uacute;MERO DE APELACI&Oacute;N &nbsp;
                            <input id="txtCodRecSRA_Mac" type="text" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="11" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"
                                   <c:if test="${numRec!=null && numRec!=''}" >value="${numRec}"</c:if>/>
                            <button type="button" id="btnBusRecSRA_Mac" >BUSCAR</button>
                        </td>
                    </tr>
                    <tr><td><hr></td></tr>
                    <tr><td align="center"><div id="mensajeSRA_Mac"><span class="lbinfo">INGRESE EL N&Uacute;MERO DE APELACI&Oacute;N A CONSULTAR</span></div></td></tr>
                    <tr><td><hr></td></tr>

                </table>
            </div>

            <div>
                <table class="w90" align="center">
                    <thead>
                        <tr><th class="w20"></th><th class="w30"></th> <th class="w20"></th><th class="w30"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td align="left" class="w15">Fecha de Apelaci&oacute;n </td>
                            <td class="w45"><input type="text"  id="txtFechaApelacionSRA_Mac" class="txtLabel" align="left" disabled /></td>
                            <td align="left" class="w15">N&deg; de D&iacute;as Transcurridos</td>
                            <td class="w25"><input type="text" id="txtNumDiasTrasncSRA_Mac" align="left" class="txtLabel" disabled /></td>
                        </tr>         
                        <tr>
                            <td align="left" class="w15">Cliente reclamante</td>
                            <td class="w45"><input type="text" id="txtNombreClienteSRA_Mac" align="left" class="txtLabel" disabled /></td>
                            <td align="left" class="w15">Estado de la Apelaci&oacute;n</td>
                            <td class="w25"><input type="text" id="txtEstadoApelacionSRA_Mac" align="left" class="txtLabel" disabled /></td>
                        </tr>
                        <tr>
                            <td align="left" class="w15">Direcci&oacute;n del cliente </td>
                            <td class="w45"><input type="text" id="txtDireccionClienteSRA_Mac" align="left" class="txtLabel" disabled /></td>
                            <td align="left" class="w15">Suministro</td>
                            <td class="w25"><input type="text" id="txtSuministroSRA_Mac" align="left" class="txtLabel" disabled /></td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div id="divTablaSRA_Mac"></div>
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_mac_seguimientoRecursoApelacion();
    $(document).ready(function(){
        after_ready_mac_seguimientoRecursoApelacion();
    });
</script>