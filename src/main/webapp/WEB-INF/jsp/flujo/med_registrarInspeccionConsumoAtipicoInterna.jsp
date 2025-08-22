<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 
<div>
    <table class="w100 tdIzq">
        <thead class="w95">
        <th class="w10"</th>
        <th class="w10"></th>
        <th class="w10"></th>
        <th class="w10"></th>
        <th class="w10"></th>
        <th class="w12"></th>
        <th class="w20"></th>
        </thead>
        <tbody>
            <tr class="tdIzq">
                <td colspan="6" class="w80"><input type="checkbox" id="chkFlagInsIntRICAI_Med" name="chkFlagInsIntRICAI_Med" checked="true"/><label for="chkFlagInsIntRICAI_Med">SE REALIZÓ INSPECCIÓN INTERNA.</label></td>
            </tr> 
            <tr>

            </tr>
            <tr>
                <td>FECHA</td>
                <td><input type="text" id="txtFechaInsIntRICAI_Med" readonly class="tdCent w80"/></td>
                <td>HORA INICIO</td>
                <td><input type="text" id="txtHoraInicioInsIntRICAI_Med" class="tdCent w80"/></td>
                <td>HORA FINAL</td>
                <td><input type="text" id="txtHoraFinalInsIntRICAI_Med" class="tdCent w80"/></td>
                <td></td>
            </tr>
            <tr>
                <td>N&deg; ACTA</td>
                <td><input type="text" id="txtActaInspIntRICAI_Med" class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" /></td>
            </tr>
        </tbody>
    </table>
    <br />
    <div class="inspeccionTipo1RIIECA_Med">
        <table class="w100 tdCent">
            <th>ESTADO</th><th>INODORO</th><th>LAVATORIO</th><th>DUCHA</th><th>URINARIO</th><th>BIDET</th><th>GRIFO</th><th>CISTERNA</th><th>TANQUE</th><th>PISCINA</th>
            <tr>
                <td class="tdIzq">BUENO</td>
                <c:forEach var="i" begin="1" end="9">
                    <td><input onKeyUp="calcularTotalesInstalacionesRICAI_Med();" type="text" id="txtInstal1${i}RICAI_Med" maxlength="3" size="5" class="center tdCent inspInternaRICAI_Med" onkeydown="return permiteOnkeyDown(event, 'num')"></td>
                    </c:forEach> 
            </tr>
            <tr>
                <td class="tdIzq">CON FUGA</td>
                <c:forEach var="i" begin="1" end="9">
                    <td><input onKeyUp="calcularTotalesInstalacionesRICAI_Med();" type="text" id="txtInstal2${i}RICAI_Med" maxlength="3" size="5" class="center tdCent inspInternaRICAI_Med" onkeydown="return permiteOnkeyDown(event, 'num')"></td>
                    </c:forEach>
            </tr>
            <tr>
                <td class="tdIzq">REPARADO</td>
                <c:forEach var="i" begin="1" end="9">
                    <td><input onKeyUp="calcularTotalesInstalacionesRICAI_Med();" type="text" id="txtInstal3${i}RICAI_Med" maxlength="3" size="5" class="center tdCent inspInternaRICAI_Med" onkeydown="return permiteOnkeyDown(event, 'num')"></td>
                    </c:forEach>
            </tr>
            <tr>
                <td class="tdIzq">CLAUSURADO</td>
                <c:forEach var="i" begin="1" end="9">
                    <td><input onKeyUp="calcularTotalesInstalacionesRICAI_Med();" type="text" id="txtInstal4${i}RICAI_Med" maxlength="3" size="5" class="center tdCent inspInternaRICAI_Med" onkeydown="return permiteOnkeyDown(event, 'num')"></td>
                    </c:forEach>
            </tr>
            <!--        <tr>
                        <td colspan="10" class="tdIzq">
                            <button type="button" id="btnCalcularTotalesInstalacionesRICAI_Med" disabled="">CALCULAR</button>
                        </td>
                    </tr>-->
            <tr>
                <td class="tdIzq">TOTALES</td>
                <c:forEach var="i" begin="1" end="9">
                    <td><input type="text" id="txtInstalTotal${i}RICAI_Med" maxlength="3" size="5" class="center txtLabel tdCent inspInternaRICAI_Med" value="0" onkeydown="return permiteOnkeyDown(event, 'num')"></td>
                    </c:forEach>
            </tr>  
        </table>
    </div>
    <br />
    <table>
        <tr>
        <div id="divCausaNoInspeccionInternaRICAI_Med" style="float: left;width: 100%;padding: 3px;" class="tdIzq">
            <input type="radio" name="miRadioCausaNoInspeccionInterna" id="rbtRadioCausaTitularInternaRICAI_Med" class="tdMid" />
            <label id="lblCausa1InternaRICAI_Med" for="rbtRadioCausaTitularInternaRICAI_Med" class="tdMid"> CAUSA ATRIBUIBLE AL TITULAR</label>
            <input type="radio" name="miRadioCausaNoInspeccionInterna" id="rbtRadioCausaEPSGrauInternaRICAI_Med" class="tdMid" /> 
            <label id="lblCausa2InternaRICAI_Med" for="rbtRadioCausaEPSGrauInternaRICAI_Med" class="tdMid" > CAUSA ATRIBUIBLE A EPS SEDACUSCO S.A.</label>
        </div>
        </tr>
        <tr>
            <td>
                <div class="inspeccionTipo1RIIECA_Med tdIzq" >
                    EN INSPECCI&Oacute;N INTERNA SE DETECTARON FUGAS: <input type="checkbox" id="chkFugasVisiblesInspRICAI_Med" name="chkFugasVisiblesInspRICAI_Med" class="tdMid" /><label for="chkFugasVisiblesInspRICAI_Med" class="tdMid" > VISIBLES</label> <input type="checkbox" id="chkFugasNoVisiblesInspRICAI_Med" name="chkFugasNoVisiblesInspRICAI_Med" class="tdMid" /><label for="chkFugasNoVisiblesInspRICAI_Med" class="tdMid" >NO VISIBLES</label>
                </div>
                <br />
                <br />
            </td>
        </tr>
        <tr>
            <td>
                <div class="inspeccionTipo2RIIECA_Med tdIzq" >
                    <input type="checkbox" id="chkFugasNoVisiblesReparadasRICAI_Med" name="chkFugasNoVisiblesReparadasRICAI_Med" class="tdMid" /><label for="chkFugasNoVisiblesReparadasRICAI_Med" class="tdMid" > FUGAS NO VISIBLES FUERON REPARADAS</label>
                </div>
                <br />
                <br />
            </td>
        </tr>
        <tr align="left">
            <td><strong>OBSERVACIONES EN INSPECCI&Oacute;N INTERNA</strong></td>
        </tr>    
        <tr>
            <td><textarea cols="128" rows="1" id="txtObservacionesInternaRICAI_Med" class="textUpper" ></textarea></td>
        </tr>
    </table> 
    <!--CONCLUSI&Oacute;N <input type="text" size="2" id="txtIdTipoConclusionInspeccionRICAII_Med" /> <input type="text" size="25" id="txtDescTipoConclusionInspeccionRICAII_Med" readonly />-->
</div>
