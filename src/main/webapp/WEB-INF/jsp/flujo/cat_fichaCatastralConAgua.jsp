<%-- 
    Document   : cat_fichaCatastralConAgua
    Created on : 07/12/2017, 11:37:48 AM
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="toConexionAgua" value="${datosFicha.toSuministro.toConexionAgua}"/>
<c:set var="numSuministro" value="${numInscripcion}"/>
<!DOCTYPE html>
<div align="center" >
    <div align="left"><strong>DATOS DE LA CONEXI&Oacute;N DE AGUA</strong><c:if test="${toConexionAgua eq null and numSuministro ne null}"><span class="lbinfoCursivo"> (Suministro no tiene Conexi&oacute;n Agua)</span></c:if>
    <input type="checkbox" id="chkFlagCajaNoVisibleCARFCM_Cat" name="chkFlagCajaNoVisibleCARFCM_Cat" class="tdMid" />
        <label for="chkFlagCajaNoVisibleCARFCM_Cat" class="tdMid">CAJA NO VISIBLE</label>
    </div><hr/>
        <table class="w100" cellspacing="3"> 
            <thead>
                <tr>
                    <th width="20%"></th><th width="30%"></th><th width="20%"></th><th width="30%"></th>
                </tr>
            </thead>
            <tbody>
                <tr><!--1-->
                    <td><label for="txtIdSituacionCARFCM_Cat">(*)SITUACI&Oacute;N CONEXI&Oacute;N</label></td>
                    <td>
                        <input type="text" id="txtIdSituacionCARFCM_Cat" name="txtIdSituacionCARFCM_Cat" class="w15 tdCent textUpper" value="${toConexionAgua.idSituConAgua}"/>
                    <input type="text" id="txtDescSituacionCARFCM_Cat" name="txtDescSituacionCARFCM_Cat" readonly class="w65"/>
                </td><!--7-->
                <td><label for="txtIdMaterialMarcoTapaCARFCM_Cat">MATERIAL MARCO TAPA</label></td>
                <td>
                    <input type="text" id="txtIdMaterialMarcoTapaCARFCM_Cat" name="txtIdMaterialMarcoTapaCARFCM_Cat" class="w15 tdCent textUpper" value="${toConexionAgua.idMaterialMarcoTapaT}"/>
                    <input type="text" id="txtDescMaterialMarcoTapaCARFCM_Cat" name="txtDescMaterialMarcoTapaCARFCM_Cat" readonly class="w65"/>
                </td> 
            </tr>
            <tr><!--2-->
                <td><label for="txtIdSituacionCARFCM_Cat">(*)SITUACI&Oacute;N DE CAJA</label></td>
                <td>
                    <input type="text" id="txtIdSituacionCajaCARFCM_Cat" name="txtIdSituacionCajaCARFCM_Cat" class="w15 tdCent textUpper" value=""/>
                    <input type="text" id="txtDescSituacionCajaCARFCM_Cat" name="txtDescSituacionCajaCARFCM_Cat" readonly class="w65"/>
                </td><!--8-->
                <td><label for="txtIdEstadoMarcoTapaCARFCM_Cat">ESTADO MARCO TAPA</label></td>
                <td>
                    <input type="text" id="txtIdEstadoMarcoTapaCARFCM_Cat" name="txtIdEstadoMarcoTapaCARFCM_Cat" class="w15 tdCent textUpper" value="${toConexionAgua.idEstadoMarcoTapaT}"/>
                    <input type="text" id="txtDescEstadoMarcoTapaCARFCM_Cat" name="txtDescEstadoMarcoTapaCARFCM_Cat" readonly class="w65"/>
                </td> 
            </tr>
            <tr><!--3-->
                <td><label for="txtIdUbicacionCajaCARFCM_Cat">(*)UBICACI&Oacute;N CAJA</label></td>
                <td>
                    <input type="text" id="txtIdUbicacionCajaCARFCM_Cat" name="txtIdUbicacionCajaCARFCM_Cat" class="w15 tdCent textUpper" value="${toConexionAgua.idUbiCajaAgua}"/>
                    <input type="text" id="txtDescUbicacionCajaCARFCM_Cat" name="txtDescUbicacionCajaCARFCM_Cat" readonly class="w65"/>
                </td><!--9--> 
                <td><label for="txtIdMaterialConexCARFCM_Cat">(*)MATERIAL CONEXI&Oacute;N</label></td>
                <td>
                    <input type="text" id="txtIdMaterialConexCARFCM_Cat" name="txtIdMaterialConexCARFCM_Cat" class="w15 tdCent textUpper" value="${toConexionAgua.idMaterialConAgua}"/>
                    <input type="text" id="txtDescMaterialConexCARFCM_Cat" name="txtDescMaterialConexCARFCM_Cat" readonly class="w65"/>
                </td>               

            </tr>
            <tr><!--4-->
                <td><label for="txtIdDiametroCARFCM_Cat">(*)DI&Aacute;METRO CONEXI&Oacute;N</label></td>
                <td>
                    <input type="text" id="txtIdDiametroCARFCM_Cat" name="txtIdDiametroCARFCM_Cat" class="w15 tdCent textUpper" value="${toConexionAgua.idDiametroConAgua}"/>
                    <input type="text" id="txtDescDiametroCARFCM_Cat" name="txtDescDiametroCARFCM_Cat" readonly class="w65"/>
                </td><!--10-->
                <td><label for="txtIdEstadoConservacionCajaCARFCM_Cat">ESTADO CAJA</label></td>
                <td>
                    <input type="text" id="txtIdEstadoConservacionCajaCARFCM_Cat" name="txtIdEstadoConservacionCajaCARFCM_Cat" class="w15 tdCent textUpper" value="${toConexionAgua.idEstadoCajaAguaT}"/>
                    <input type="text" id="txtDescEstadoConservacionCajaCARFCM_Cat" name="txtDescEstadoConservacionCajaCARFCM_Cat" readonly class="w65"/>
                </td>
            </tr>
            <tr><!--5-->
                <td><label for="txtIdMarcoTapaCARFCM_Cat">(*)MARCO TAPA</label></td>
                <td>
                    <input type="text" id="txtIdMarcoTapaCARFCM_Cat" name="txtIdMarcoTapaCARFCM_Cat" class="w15 tdCent textUpper" value="${toConexionAgua.idMarcoTapaT}"/>
                    <input type="text" id="txtDescMarcoTapaCARFCM_Cat" name="txtDescMarcoTapaCARFCM_Cat" readonly class="w65"/>
                </td>  <!--11-->
                <td><label for="txtIdExistenFugasCARFCM_Cat">(*)EXISTEN FUGAS</label></td>
                <td>
                    <input type="text" id="txtIdExistenFugasCARFCM_Cat" name="txtIdExistenFugasCARFCM_Cat" class="w15 tdCent textUpper"/>
                    <input type="text" id="txtDescExistenFugasCARFCM_Cat" name="txtDescExistenFugasCARFCM_Cat" readonly class="w65"/>
                </td>
            </tr>
            <tr><!--6-->
                <td><label for="txtIdMaterialCajaCARFCM_Cat">MATERIAL CAJA</label></td>
                <td>
                    <input type="text" id="txtIdMaterialCajaCARFCM_Cat" name="txtIdMaterialCajaCARFCM_Cat" class="w15 tdCent textUpper" value="${toConexionAgua.idMaterialCajaAgua}"/>
                    <input type="text" id="txtDescMaterialCajaCARFCM_Cat" name="txtDescMaterialCajaCARFCM_Cat" readonly class="w65"/>
                </td>
            </tr>
        </tbody>
    </table>
</div>
