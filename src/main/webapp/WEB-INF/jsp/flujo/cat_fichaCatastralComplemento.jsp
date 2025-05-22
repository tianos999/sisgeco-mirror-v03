<%-- 
    Document   : cat_fichaCatastralComplemento
    Created on : 23/09/2018 11:37:48 AM
    Author     : LuisGabriel
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<c:set var="toFicha" value="${datosFicha}"/>
<c:set var="toPredio" value="${datosFicha.toPredio}"/>
<c:set var="toSuministro" value="${datosFicha.toSuministro}"/>
<c:set var="toConeAgua" value="${toSuministro.toConexionAgua}"/>
<c:set var="toConeDesa" value="${toSuministro.toConexionDesague}"/>
<!DOCTYPE html>
<div align="center" >
    <div align="left"><strong>DATOS COMPLEMENTARIOS</strong></div><hr/>
    <table class="w100" cellspacing="3"> 
        <thead>
            <tr>
                <th width="20%"></th><th width="18%"></th><th width="46%"></th><th width="18%"></th>
            </tr>
        </thead>
        <tbody>
            <tr><!--1-->
                <td><label for="txtIdPistaRFCComp_Cat">PISTA</label></td>
                <td>
                    <input type="text" id="txtIdPistaRFCComp_Cat" name="txtIdPistaRFCComp_Cat" class="w20 tdCent textUpper" value="<c:if test="${toPredio.flagTienePista == true}">1</c:if><c:if test="${toPredio.flagTienePista == false}">2</c:if>"/>
                        <input type="text" id="txtDescPistaRFCComp_Cat" name="txtDescPistaRFCComp_Cat" readonly class="w50"/>
                    </td> <!--6-->
                    <td><label for="txtIdAguaConectadaInteriorRFCComp_Cat">1. CONEXI&Oacute;N DE AGUA CONECTADA AL INTERIOR</label></td>
                    <td>
                        <input type="text" id="txtIdAguaConectadaInteriorRFCComp_Cat" name="txtIdAguaConectadaInteriorRFCComp_Cat" class="w20 tdCent textUpper" value="<c:if test="${toPredio.flagConexionAguaExternaInterior == true}">1</c:if><c:if test="${toPredio.flagConexionAguaExternaInterior == false}">2</c:if>"/>
                        <input type="text" id="txtDescAguaConectadaInteriorRFCComp_Cat" name="txtDescAguaConectadaInteriorRFCComp_Cat" readonly class="w50"/>
                    </td> 
                </tr>
                <tr><!--2-->
                    <td><label for="txtIdMaterialPistaRFCComp_Cat">MATERIAL DE PISTA</label></td>
                    <td>
                        <input type="text" id="txtIdMaterialPistaRFCComp_Cat" name="txtIdMaterialPistaRFCComp_Cat" class="w20 tdCent textUpper" value="${toPredio.idMaterialPistaT}"/>
                        <input type="text" id="txtDescMaterialPistaRFCComp_Cat" name="txtDescMaterialPistaRFCComp_Cat" readonly class="w50"/>
                    </td><!--7-->
                    <td><label for="txtIdDesagueConectadaInteriorRFCComp_Cat">2. CONEXI&Oacute;N DE DESAGUE CONECTADA AL INTERIOR</label></td>
                    <td>
                        <input type="text" id="txtIdDesagueConectadaInteriorRFCComp_Cat" name="txtIdDesagueConectadaInteriorRFCComp_Cat" class="w20 tdCent textUpper" value="<c:if test="${toPredio.flagConexionDesagueExternaInterior == true}">1</c:if><c:if test="${toPredio.flagConexionDesagueExternaInterior == false}">2</c:if>"/>
                        <input type="text" id="txtDescDesagueConectadaInteriorRFCComp_Cat" name="txtDescDesagueConectadaInteriorRFCComp_Cat" readonly class="w50"/>
                    </td> 
                </tr>
                <tr><!--3-->
                    <td><label for="txtIdVeredaRFCComp_Cat">VEREDA</label></td>
                    <td>
                        <input type="text" id="txtIdVeredaRFCComp_Cat" name="txtIdVeredaRFCComp_Cat" class="w20 tdCent textUpper" value="<c:if test="${toPredio.flagTieneVereda == true}">1</c:if><c:if test="${toPredio.flagTieneVereda == false}">2</c:if>"/>
                        <input type="text" id="txtDescVeredaRFCComp_Cat" name="txtDescVeredaRFCComp_Cat" readonly class="w50"/>
                    </td><!--8--> 
                    <td><label for="txtIdCasaSirveNegocioRFCComp_Cat">3. LA CASA U HOGAR TAMBI&Eacute;N SIRVE PARA NEGOCIO</label></td>
                    <td>
                        <input type="text" id="txtIdCasaSirveNegocioRFCComp_Cat" name="txtIdCasaSirveNegocioRFCComp_Cat" class="w20 tdCent textUpper" value="<c:if test="${toPredio.flagCasaSirveNegocio == true}">1</c:if><c:if test="${toPredio.flagCasaSirveNegocio == false}">2</c:if>"/>
                        <input type="text" id="txtDescCasaSirveNegocioRFCComp_Cat" name="txtDescCasaSirveNegocioRFCComp_Cat" readonly class="w50"/>
                    </td>             
                </tr>
                <tr><!--4-->
                    <td><label for="txtIdPiscinaRFCComp_Cat">PISCINA</label></td>
                    <td>
                        <input type="text" id="txtIdPiscinaRFCComp_Cat" name="txtIdPiscinaRFCComp_Cat" class="w20 tdCent textUpper" value="<c:if test="${toPredio.flagTienePiscina == true}">1</c:if><c:if test="${toPredio.flagTienePiscina == false}">2</c:if>"/>
                        <input type="text" id="txtDescPiscinaRFCComp_Cat" name="txtDescPiscinaRFCComp_Cat" readonly class="w50"/>
                    </td><!--9-->
                    <td><label for="txtIdAreaNegocioPuntoAguaRFCComp_Cat">4. &Aacute;REA DONDE ESTA EL NEGOCIO TIENE PUNTO AGUA</label></td>
                    <td>
                        <input type="text" id="txtIdAreaNegocioPuntoAguaRFCComp_Cat" name="txtIdAreaNegocioPuntoAguaRFCComp_Cat" class="w20 tdCent textUpper" value="<c:if test="${toPredio.flagAreaNegocioTienePuntoAgua == true}">1</c:if><c:if test="${toPredio.flagAreaNegocioTienePuntoAgua == false}">2</c:if>"/>
                        <input type="text" id="txtDescAreaNegocioPuntoAguaRFCComp_Cat" name="txtDescAreaNegocioPuntoAguaRFCComp_Cat" readonly class="w50"/>
                    </td> 
                </tr>
                <tr><!--5-->
                    <td><label for="txtIdNivelPresionRFCComp_Cat">NIVEL DE PRESI&Oacute;N</label></td>
                    <td>
                        <input type="text" id="txtIdNivelPresionRFCComp_Cat" name="txtIdNivelPresionRFCComp_Cat" class="w20 tdCent textUpper" value="${toPredio.idNivelPresionT}"/>
                        <input type="text" id="txtDescNivelPresionRFCComp_Cat" name="txtDescNivelPresionRFCComp_Cat" readonly class="w50"/>
                    </td>
                </tr>
            </tbody>
        </table>
        <br/>
        <div align="left"><strong>DATOS DEL ENTREVISTADO</strong></div><hr/>
        <table class="w100" align="center" cellspacing="5">                                   
            <thead>
                <tr>
                    <th width="10%"></th><th width="20%"></th><th width="10%"></th><th width="20%"></th><th width="10%"></th><th width="20%"></th></th>
                </tr>
            </thead>
            <tbody>
                <tr>
                    <td class="tdIzq"><label for="txtIdTipoDocEntrevistadoRFCComp_Cat">T. DOC.</label></td>
                    <td><input type="text" id="txtIdTipoDocEntrevistadoRFCComp_Cat" name="txtIdTipoDocEntrevistadoRFCComp_Cat" class="w10 textUpper  tdCent" value="" />
                        <input type="text" id="txtDescTipoDocEntrevistadoRFCComp_Cat" name="txtDescTipoDocEntrevistadoRFCComp_Cat"  class="w80 textUpper" readonly /></td>
                    <td class="tdIzq"> <label for="txtDocEntrevistadoRFCComp_Cat">N&deg; DOC.</label></td>
                    <td><input type="text" id="txtDocEntrevistadoRFCComp_Cat" name="txtDocEntrevistadoRFCComp_Cat" class="w95 tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="12" /> </td>
                    <td><label for="txtIdTipoRespEntrevistadoRFCComp_Cat">T.RESPONS.</label></td>
                    <td > <input type="text" id="txtIdTipoRespEntrevistadoRFCComp_Cat" name="txtIdTipoRespEntrevistadoRFCComp_Cat"   class="textUpper tdCent w10" value=""/>
                        <input type="text" id="txtDescTipoRespEntrevistadoRFCComp_Cat" name="txtDescTipoRespEntrevistadoRFCComp_Cat" class="textUpper w80" disabled readonly/></td>
                </tr>                                
                <tr>
                    <td><label for="txtNombreEntrevistadoRFCComp_Cat">NOMBRES</label> </td>
                    <td ><input type="text" id="txtNombreEntrevistadoRFCComp_Cat" name="txtNombreEntrevistadoRFCComp_Cat" class="w95 textUpper" onkeydown="return permiteOnkeyDown(event, 'car')"  value=""/></td>
                    <td class="tdIzq"> <label for="txtApPaternoEntrevistadoRFCComp_Cat">APE. PAT.</label> </td>
                    <td><input type="text" id="txtApPaternoEntrevistadoRFCComp_Cat" name="txtApPaternoEntrevistadoRFCComp_Cat"  class="w95 textUpper" onkeydown="return permiteOnkeyDown(event, 'car')" value=""/> </td>
                    <td class="tdIzq"> <label for="txtApMaternoEntrevistadoRFCComp_Cat">APE. MAT.</label>  </td>
                    <td><input type="text" id="txtApMaternoEntrevistadoRFCComp_Cat" name="txtApMaternoEntrevistadoRFCComp_Cat" class="w100 textUpper" onkeydown="return permiteOnkeyDown(event, 'car')" value=""/> </td>
                </tr>
            </tbody>
        </table>
        <br/>
        <div align="left"><strong>MEDIDAS DEL LOTE</strong></div><hr/>
        <table class="w100" align="center" cellspacing="5">                                   
            <thead>
                <tr>
                    <th width="10%"></th><th width="20%"></th><th width="10%"></th><th width="20%"></th><th width="10%"></th><th width="20%"></th></th>
                </tr>
            </thead>
            <tbody>
                <tr>
                    <td class="tdIzq"><label for="txtFronteraRFCComp_Cat">(*)FRONTERA</label></td>
                        <td><input type="text" id="txtFronteraRFCComp_Cat" name="txtFronteraRFCComp_Cat" class="w90 textUpper  tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" value="${toPredio.frontera}" />
                <td class="tdIzq"> <label for="txtAreaDeLoteRFCComp_Cat">(*)&Aacute;REA DE LOTE</label></td>
                <td><input type="text" id="txtAreaDeLoteRFCComp_Cat" name="txtAreaDeLoteRFCComp_Cat" class="w90 tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" value="${toPredio.areaLote}" /> </td>
                <td><label for="txtAreaConstruidaRFCComp_Cat">(*)&Aacute;REA CONSTRUIDA</label></td>
                <td > <input type="text" id="txtAreaConstruidaRFCComp_Cat" name="txtAreaConstruidaRFCComp_Cat" class="textUpper tdCent w90" onkeydown="return permiteOnkeyDown(event, 'num')" value="${toPredio.areaConstruida}" />
            </tr>                                
        </tbody>
    </table>
    <br/>
    <div align="left"><strong>UBICACIÓN DE LA CONEXIÓN DE AGUA Y DESAGUE (MT.)</strong></div><hr/>
    <table class="w100" align="center" cellspacing="5">                                   
        <thead>
            <tr>
                <th width="10%"></th><th width="20%"></th><th width="10%"></th><th width="20%"></th><th width="10%"></th><th width="20%"></th>
            </tr>
        </thead>
        <tbody>
            <tr><td colspan="4">Límite del Predio(Distancia Extremo izquierdo a caja)</td></tr>
            <tr>
                <td class="tdIzq"><label for="txtDistLimiteIzqCajaAguaRFCComp_Cat">AGUA</label></td>
                <td><input type="text" id="txtDistLimiteIzqCajaAguaRFCComp_Cat" name="txtDistLimiteIzqCajaAguaRFCComp_Cat" class="w90 textUpper  tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" value="${toConeAgua.distanciaExtremoIzqCaja}" />
                <td class="tdIzq"> <label for="txtDistLimiteIzqCajaDesagueRFCComp_Cat">DESAGUE</label></td>
                <td><input type="text" id="txtDistLimiteIzqCajaDesagueRFCComp_Cat" name="txtDistLimiteIzqCajaDesagueRFCComp_Cat" class="w90 tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" value="${toConeDesa.distanciaExtremoIzqCaja}" /> </td>                
            </tr>                                
            <tr><td colspan="4">Frontera del Predio (Distancia Frontera a caja)</td></tr>
            <tr>
                <td class="tdIzq"><label for="txtDistFronteraCajaAguaRFCComp_Cat">AGUA</label></td>
                <td><input type="text" id="txtDistFronteraCajaAguaRFCComp_Cat" name="txtDistFronteraCajaAguaRFCComp_Cat" class="w90 textUpper  tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" value="${toConeAgua.distanciaFronteraCaja}" />
                <td class="tdIzq"> <label for="txtDistFronteraCajaDesagueRFCComp_Cat">DESAGUE</label></td>
                <td><input type="text" id="txtDistFronteraCajaDesagueRFCComp_Cat" name="txtDistFronteraCajaDesagueRFCComp_Cat" class="w90 tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" value="${toConeDesa.distanciaFronteraCaja}" /> </td>
            </tr> 
        </tbody>
    </table>
    <br/>
    <div align="left"><strong>COORDENADAS GEOGR&Aacute;FICAS (M&aacute;ximo 8 decimales)</strong></div><hr/>
    <table class="w100" align="center" cellspacing="5">                                   
        <thead>
            <tr>
                <th width="10%"></th><th width="20%"></th><th width="10%"></th><th width="20%"></th><th width="10%"></th><th width="20%"></th>
            </tr>
        </thead>
        <tbody>
            <tr>
                <td class="tdIzq"><label for="txtLongitudRFCComp_Cat">LONGITUD</label></td>
                <td><input type="text" id="txtLongitudRFCComp_Cat" name="txtLongitudRFCComp_Cat" class="w90 textUpper  tdCent" onkeydown="return permiteOnkeyDown(event, 'num_punto_guion')" value="${toFicha.longitud}" />
                <td class="tdIzq"><label for="txtLatitudRFCComp_Cat">LATITUD</label></td>
                <td><input type="text" id="txtLatitudRFCComp_Cat" name="txtLatitudRFCComp_Cat" class="w90 tdCent" onkeydown="return permiteOnkeyDown(event, 'num_punto_guion')" value="${toFicha.latitud}" /> </td>                
            </tr>                                
        </tbody>
    </table>
</div>