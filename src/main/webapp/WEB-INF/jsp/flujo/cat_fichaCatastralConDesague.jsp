<%-- 
    Document   : cat_fichaCatastralConDesague
    Created on : 11/12/2017, 09:09:44 AM
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="toConexionDesague" value="${datosFicha.toSuministro.toConexionDesague}"/>
<c:set var="numSuministro" value="${numInscripcion}"/>
<!DOCTYPE html>
<div align="center" >
    <div align="left"><strong>DATOS DE LA CONEXI&Oacute;N DE DESAG&Uuml;E</strong><c:if test="${toConexionDesague eq null and numSuministro ne null}"><span class="lbinfoCursivo"> (Suministro no tiene Conexi&oacute;n Desag&uuml;e)</span></c:if>
        <input type="checkbox" id="chkFlagCajaNoVisibleCDRFCM_Cat" name="chkFlagCajaNoVisibleCDRFCM_Cat" class="tdMid" />
        <label for="chkFlagCajaNoVisibleCDRFCM_Cat" class="tdMid">CAJA NO VISIBLE</label>
    </div><hr/>
    <table class="w100" cellspacing="3"> 
        <thead>
            <tr>
                <th width="20%"></th><th width="30%"></th><th width="20%"></th><th width="30%"></th>
            </tr>
        </thead>
        <tbody>
            <tr><!--1-->
                <td><label for="txtIdSituacionCDRFCM_Cat">(*)SITUACI&Oacute;N CONEXI&Oacute;N</label></td>
                <td>
                    <input type="text" id="txtIdSituacionCDRFCM_Cat" name="txtIdSituacionCDRFCM_Cat" class="w15 tdCent textUpper" value="${toConexionDesague.idSituCodesa}"/>
                    <input type="text" id="txtDescSituacionCDRFCM_Cat" name="txtDescSituacionCDRFCM_Cat" readonly class="w65"/>
                </td><!--6-->
                <td><label for="txtIdMaterialTapaCDRFCM_Cat">MATERIAL TAPA</label></td>
                <td>
                    <input type="text" id="txtIdMaterialTapaCDRFCM_Cat" name="txtIdMaterialTapaCDRFCM_Cat" class="w15 tdCent textUpper" value="${toConexionDesague.idMaterialTapaT}"/>
                    <input type="text" id="txtDescMaterialTapaCDRFCM_Cat" name="txtDescMaterialTapaCDRFCM_Cat" readonly class="w65"/>
                </td> 
            </tr>
            <tr><!--2-->
                <td><label for="txtIdUbicacionCajaCDRFCM_Cat">(*)UBICACI&Oacute;N CAJA</label></td>
                <td>
                    <input type="text" id="txtIdUbicacionCajaCDRFCM_Cat" name="txtIdUbicacionCajaCDRFCM_Cat" class="w15 tdCent textUpper" value="${toConexionDesague.idUbiCajaDesague}"/>
                    <input type="text" id="txtDescUbicacionCajaCDRFCM_Cat" name="txtDescUbicacionCajaCDRFCM_Cat" readonly class="w65"/>
                </td> <!--7-->
                 <td><label for="txtIdEstadoTapaCDRFCM_Cat">ESTADO TAPA</label></td>
                <td>
                    <input type="text" id="txtIdEstadoTapaCDRFCM_Cat" name="txtIdEstadoTapaCDRFCM_Cat" class="w15 tdCent textUpper" value="${toConexionDesague.idEstadoTapaT}"/>
                    <input type="text" id="txtDescEstadoTapaCDRFCM_Cat" name="txtDescEstadoTapaCDRFCM_Cat" readonly class="w65"/>
                </td>              
            </tr>
            <tr><!--3-->
                    <td><label for="txtIdDiametroCDRFCM_Cat">(*)DI&Aacute;METRO CONEXI&Oacute;N</label></td>
                <td>
                    <input type="text" id="txtIdDiametroCDRFCM_Cat" name="txtIdDiametroCDRFCM_Cat" class="w15 tdCent textUpper" value="${toConexionDesague.idDiametroCodesa}"/>
                    <input type="text" id="txtDescDiametroCDRFCM_Cat" name="txtDescDiametroCDRFCM_Cat" readonly class="w65"/>
                </td>       <!--8-->                      
                    <td><label for="txtIdEstadoCajaCDRFCM_Cat">ESTADO CAJA</label></td>
                <td>
                    <input type="text" id="txtIdEstadoCajaCDRFCM_Cat" name="txtIdEstadoCajaCDRFCM_Cat" class="w15 tdCent textUpper" value="${toConexionDesague.idEstadoCajaDesagueT}"/>
                    <input type="text" id="txtDescEstadoCajaCDRFCM_Cat" name="txtDescEstadoCajaCDRFCM_Cat" readonly class="w65"/>
                </td> 
            </tr>
            <tr><!--4-->
                    <td><label for="txtIdMarcoTapaCDRFCM_Cat">(*)MARCO TAPA</label></td>
                <td>
                    <input type="text" id="txtIdMarcoTapaCDRFCM_Cat" name="txtIdMarcoTapaCDRFCM_Cat" class="w15 tdCent textUpper" value="${toConexionDesague.idMarcoTapaT}"/>
                    <input type="text" id="txtDescMarcoTapaCDRFCM_Cat" name="txtDescMarcoTapaCDRFCM_Cat" readonly class="w65"/>
                </td>       <!--9-->                      
                 <td colspan="2" align="left">
                    <input type="checkbox" id="chckFlagAtoroFugasCDRFCM_Cat" name="chckFlagAtoroFugasCDRFCM_Cat" />
                    <label for="chckFlagAtoroFugasCDRFCM_Cat">ATOROS/FUGAS</label>
                </td>                            
            </tr>
            <tr>
                <td><label for="txtIdMaterialCajaCDRFCM_Cat">MATERIAL CAJA</label></td>
                <td>
                    <input type="text" id="txtIdMaterialCajaCDRFCM_Cat" name="txtIdMaterialCajaCDRFCM_Cat" class="w15 tdCent textUpper" value="${toConexionDesague.idMaterialCajaDesague}"/>
                    <input type="text" id="txtDescMaterialCajaCDRFCM_Cat" name="txtDescMaterialCajaCDRFCM_Cat" readonly class="w65"/>
                </td>
            </tr>
        </tbody>
    </table>
</div>