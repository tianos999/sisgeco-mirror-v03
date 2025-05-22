
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<div id="divPadreSRR_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">RECORRIDO DE LA RECONSIDERACI&Oacute;N</p>                        
            <div>
                <table class="w100" cellspacing="3">
                    <tr><td align="center">INGRESE N&Uacute;MERO DE RECONSIDERACI&Oacute;N &nbsp;
                            <input id="txtCodRecSRR_Mac" type="text" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="11" size="40"placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"
                                   <c:if test="${numRec!=null && numRec!=''}" >value="${numRec}"</c:if>/>
                            <button type="button" id="btnBusRecSRR_Mac" >BUSCAR</button>
                        </td>
                    </tr>
                    <tr><td><hr></td></tr>
                    <tr><td align="center"><div id="mensajeSRR_Mac"><span class="lbinfo">INGRESE EL N&Uacute;MERO DE RECONSIDERACI&Oacute;N A CONSULTAR</span></div></td></tr>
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
                            <td align="left" class="w15">Fecha de Reconsideraci&oacute;n </td>
                            <td class="w45"><input type="text"  id="txtFechaReconsideracionSRR_Mac" class="txtLabel" align="left" disabled /></td>
                            <td align="left" class="w15">N&deg; de D&iacute;as Transcurridos </td>
                            <td class="w25"><input type="text" id="txtNumDiasTranscSRR_Mac" align="left" class="txtLabel" disabled /></td>
                        </tr>         
                        <tr>
                            <td align="left" class="w15">Cliente reclamante</td>
                            <td class="w45"><input type="text" id="txtNombreClienteSRR_Mac" align="left" class="txtLabel" disabled /></td>
                            <td align="left" class="w15">Estado de Reconsideraci&oacute;n</td>
                            <td class="w25"><input type="text" id="txtEstadoReconsideracionSRR_Mac" align="left" class="txtLabel" disabled /></td>
                        </tr>
                        <tr>
                            <td align="left" class="w15">Direcci&oacute;n del cliente </td>
                            <td class="w45"><input type="text" id="txtDireccionClienteSRR_Mac" align="left" class="txtLabel" disabled /></td>
                            <td align="left" class="w15">Suministro</td>
                            <td class="w25"><input type="text" id="txtSuministroSRR_Mac" align="left" class="txtLabel" disabled /></td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div id="divTablaSRR_Mac"></div>
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_Mac_seguimientoRecursoReconsideracion();
    $(document).ready(function(){
        after_ready_Mac_seguimientoRecursoReconsideracion();
    });
</script>