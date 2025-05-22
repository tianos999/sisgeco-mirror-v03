<%@page contentType="text/html" pageEncoding="UTF-8"%>
<jsp:useBean id="tbServicio" scope="request" class="comercial.entity.TbServicio"></jsp:useBean>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div class="tdCent w100">
    <table class="w100" cellspacing="5">
        <thead>
            <tr>
                <th class="w20"/>
                <th class="w80"/>
            </tr>
        </thead>
        <tbody>
            <tr>                
                <td class="tdIzq">(*)SERVICIO</td>
                <td class="tdIzq">
                    <input id="txtIdServicio${sufijo}" name="txtIdServicio${sufijo}" size="5" class="textUpper" readonly="" disabled="" value="${tbServicio.numServicio}" />                
                    <input id="txtDescServicio${sufijo}" name="txtDescServicio${sufijo}" size="70" class="textUpper" readonly="" disabled="" value="${tbServicio.descripcion}"/>
                </td>
            </tr>
            <tr>
                <td class="tdIzq">
                    (*)&Aacute;REA RESPONSABLE
                </td>
                <td class="tdIzq">
                    <input type="text" id="txtIdAreaRes${sufijo}" name="txtIdAreaRes${sufijo}" size="5" readonly="" disabled="" value="${area.tbObjetoTipoPK.idObjetoTipo}"/>
                    <input type="text" id="txtDescAreaRes${sufijo}" name="txtDescAreaRes${sufijo}" size="70" readonly="" disabled="" value="${area.descripcion}"/>
                </td>
            </tr>
            <tr > 
                <td class="tdIzq">OBSERVACI&Oacute;N</td>
                <td class="tdIzq">
                    <textarea type="text" cols="96" rows="8" id="txtObservacion${sufijo}" name="txtObservacion${sufijo}" class="textUpper" onkeydown="return permiteOnkeyDown(event, 'all')"></textarea>
                </td>                
            </tr>
        </tbody>
    </table>
</div>
<c:if test="${!isSinCosto}">
    <div class="w100 tdCent" >
        <div class="tdCent w100">
            <table class="w100">
                <tr>
                    <td>
                        <div class="w100 tdDer" id="divMontos${sufijo}">
                            <table class="w35" align="right">
                                <thead>
                                    <tr><th class="w45"></th><th class="w55"></th></tr>
                                </thead>
                                <tbody>
                                    <tr>
                                        <td>IMPORTE (S/)</td>
                                        <td class="tdCent"><input  type="text" id="txtImporte${sufijo}" name="txtImporte${sufijo}" class="w70 tdDer" maxlength="10" onkeydown="return permiteOnkeyDown(event, 'num');"></td>
                                    </tr>
                                    <tr>
                                        <td>IGV (${igv})(S/)</td>
                                        <td class="tdCent"><input  type="text" id="txtIGV${sufijo}" name="txtIGV${sufijo}" class="w70 tdDer" readonly disabled="" value="0.00"></td>
                                    </tr>
                                    <tr>
                                        <td>REDONDEO (S/)</td>
                                        <td class="tdCent">(&nbsp;<input  type="text" id="txtRedondeo${sufijo}" name="txtRedondeo${sufijo}" class="w70 tdDer" readonly disabled="" value="0.00">&nbsp;)</td>
                                    </tr>
                                    <tr>
                                        <td>TOTAL (S/)</td>
                                        <td class="tdCent"><input  type="text" id="txtTotal${sufijo}" name="txtTotal${sufijo}" class="w70 tdDer" readonly disabled="" value="0.00"></td>
                                    </tr>
                                </tbody>
                            </table>
                        </div>                                                        
                    </td>                                                              
                </tr> 
                <tr><td><br /></td></tr>
            </table>
        </div>
        <br>
    </div>
</c:if>
