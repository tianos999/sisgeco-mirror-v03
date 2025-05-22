<%-- 
    Document   : cat_fichaCatastralPredio
    Created on : 22/11/2017, 03:56:18 PM
    Author     : root
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<c:set var="toSuministro" value="${datosFicha.toSuministro}"/>
<c:set var="toPredio" value="${datosFicha.toPredio}"/>
<c:set var="toConAgua" value="${toSuministro.toConexionAgua}"/>
<div align="center">
    <div align="left"><strong>DATOS DEL PREDIO</strong></div><hr/>
    <table class="w100" align="center" cellspacing="5">                                   
        <thead>
            <tr>
                <th width="19%"></th><th width="5%"></th><th width="20%"></th><th width="5%"></th><th width="15%"></th><th width="10%"></th><th width="10%"></th>
            </tr>
        </thead>
        <tbody>
            <tr><td><label for="txtIdEstadoPredioRFCP_Cat">(*)ESTADO PREDIO</label></td><!--1-->
                <td><input type="text" id="txtIdEstadoPredioRFCP_Cat" name="txtIdEstadoPredioRFCP_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car')" class="w100 tdCent textUpper blockRP_Cat" value="${toPredio.idEstadoPredioT}"/>
                    <input type="hidden" id="hddIdEstadoPredioRFCP_Cat" name="hddIdEstadoPredioRFCP_Cat" value="${toPredio.idEstadoPredioT}" />
                </td>
                <td><input type="text" id="txtDescEstadoPredioRFCP_Cat" name="txtDescEstadoPredioRFCP_Cat" readonly class="w100"/></td>
                <td></td>                                
                <!--7-->
                <td><label for="txtIdTipoAlcantarilladoRFCP_Cat">(*)TIPO ALCANTARILLADO (COLECTOR DESAGUE)</label></td>
                <td colspan="2">
                    <input type="text" id="txtIdTipoAlcantarilladoRFCP_Cat" name="txtIdTipoAlcantarilladoRFCP_Cat" class="w15 tdCent textUpper blockRP_Cat" value="${toPredio.idTipoAlcantarilladoT}"/>
                    <input type="text" id="txtDescTipoAlcantarilladoRFCP_Cat" name="txtDescTipoAlcantarilladoRFCP_Cat" readonly class="w75 blockRP_Cat"/>
                </td>
            </tr>
            <tr><!--2-->
                <td><label for="txtIdTipoPropiedadRFCP_Cat">(*)TIPO PROPIEDAD</label> </td>
                <td><input type="text" id="txtIdTipoPropiedadRFCP_Cat" name="txtIdTipoPropiedadRFCP_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car')" class="w100 tdCent textUpper blockRP_Cat" value="${toPredio.idTipoPropiedadT}"/></td>
                <td><input type="text" id="txtDescTipoPropiedadRFCP_Cat" name="txtDescTipoPropiedadRFCP_Cat" readonly class="w100 blockRP_Cat"/></td>
                <td></td><!--8-->
                <td><label for="txtIdTipoHuertoJardinRFCP_Cat">(*)HUERTO/JARD&Iacute;N</label></td>
                <td colspan="2">
                    <input type="text" id="txtIdTipoHuertoJardinRFCP_Cat" name="txtIdTipoHuertoJardinRFCP_Cat" class="w15 tdCent textUpper blockRP_Cat" value="${toPredio.idTipoHuertoJardinT}"/>
                    <input type="text" id="txtDescTipoHuertoJardinRFCP_Cat" name="txtDescTipoHuertoJardinRFCP_Cat" readonly class="w75 blockRP_Cat"/>
                </td>
            </tr>
            <tr><!--3-->
                <td><label for="txtIdSituacionPredioRFCP_Cat">(*)SITUACI&Oacute;N DE PREDIO</label></td>
                <td><input type="text" id="txtIdSituacionPredioRFCP_Cat" name="txtIdSituacionPredioRFCP_Cat" class="w100 tdCent textUpper blockRP_Cat" value="${toPredio.idSituacionPredioT}"/></td>
                <td><input type="text" id="txtDescSituacionPredioRFCP_Cat" name="txtDescSituacionPredioRFCP_Cat" readonly class="w100 blockRP_Cat"/></td>
                <td></td><!--9-->
                <td><label>N&deg; DE HABITANTES</label></td>
                <td><input type="text" id="txtNumHabitantesRFCP_Cat" name="txtNumHabitantesRFCP_Cat" maxlength="2" onkeydown="return permiteOnkeyDown(event, 'num')" class="w100 blockRP_Cat" value="${toPredio.numHabitantes}"/></td>
                <td></td>
            </tr>             
            <tr><!--4-->
                <td><label for="txtIdMatConstRFCP_Cat">(*)MATERIAL DE CONST.</label></td>
                <td><input type="text" id="txtIdMatConstRFCP_Cat" name="txtIdMatConstRFCP_Cat" class="w100 tdCent textUpper blockRP_Cat" value="${toPredio.idTipoMaterialConstruccionT}"/></td>
                <td><input type="text" id="txtDescMatConstRFCP_Cat" name="txtDescMatConstRFCP_Cat" readonly class="w100 blockRP_Cat"/></td>
                <td></td><!--10-->
                <td>N&deg; DE PISOS </td>
                <td><input type="text" id="txtNumPisosRFCP_Cat" name="txtNumPisosRFCP_Cat" maxlength="2" onkeydown="return permiteOnkeyDown(event, 'num')" class="w100 blockRP_Cat" value="${toPredio.numPisos}"/></td>
                <td></td>
            </tr>             
            <tr><!--5-->
                <td><label for="txtIdTipoResRFCP_Cat">(*)TIPO DE ALMACENAMIENTO (RSERVORIO)</label></td>
                <td><input type="text" id="txtIdTipoResRFCP_Cat" name="txtIdTipoResRFCP_Cat" class="w100 tdCent textUpper blockRP_Cat" value="${toPredio.idTipoReservorioT}"/></td>
                <td><input type="text" id="txtDescTipoResRFCP_Cat" name="txtDescTipoResRFCP_Cat" readonly class="w100 blockRP_Cat"/></td>
                <td></td><!--11-->
                <td colspan="2" align="left">
                    <input type="checkbox" id="chckFlagHabitadoRFCP_Cat" name="chckFlagHabitadoRFCP_Cat" class="blockRP_Cat" <c:if test="${toPredio.flagHabitado}">checked</c:if>/>
                    <label for="chckFlagHabitadoRFCP_Cat">HABITADO</label>
                </td>
            </tr>                                                                                 
            <tr><!--6-->
                <td><label for="txtIdTipoAbastecimientoRFCP_Cat">(*)TIPO ABASTECIMIENTO</label></td>
                <td><input type="text" id="txtIdTipoAbastecimientoRFCP_Cat" name="txtIdTipoAbastecimientoRFCP_Cat" class="w100 tdCent textUpper blockRP_Cat" value="${toConAgua.idTipoAbasteAgua}"/></td>
                <td><input type="text" id="txtDescTipoAbastecimientoRFCP_Cat" name="txtDescTipoAbastecimientoRFCP_Cat" readonly class="w100 blockRP_Cat"/></td>
                <td></td>
                <td colspan="2">
            </tr>                                                                                 
        </tbody>
    </table><br/>
    <div align="left"><strong>DATOS DEL SUMINISTRO</strong></div><hr/>
    <table class="w100" align="center" cellspacing="5">                                   
        <thead>
            <tr>
                <th width="19%"></th><th width="5%"></th><th width="20%"></th><th width="5%"></th><th width="15%"></th><th width="10%"></th><th width="10%"></th>
            </tr>
        </thead>
        <tbody>
            <tr><td><label for="txtIdTipoSuministroRFCP_Cat">TIPO SUMINISTRO</label></td>
                <td><input type="text" id="txtIdTipoSuministroRFCP_Cat" name="txtIdTipoSuministroRFCP_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car')" class="w100 tdCent textUpper blockRP_Cat" value="${toSuministro.idTipoSuministroT}"/></td>
                <td><input type="text" id="txtDescTipoSuministroRFCP_Cat" name="txtDescTipoSuministroRFCP_Cat" readonly class="w100"/></td>
                <td></td>                                
                <td><label for="txtIdPiscinaRFCP_Cat">TIPO SERVICIO</label></td>
                <td colspan="2">
                    <input type="text" id="txtIdTipoServicioRFCP_Cat" name="txtIdTipoServicioRFCP_Cat" class="w15 tdCent textUpper blockRP_Cat" value="${toSuministro.idTipoServicioT}"/>
                    <input type="text" id="txtDescTipoServicioRFCP_Cat" name="txtDescTipoServicioRFCP_Cat" readonly class="w75 blockRP_Cat"/>
                </td>
            </tr>
            <tr><td><label for="txtIdCategoriaPrincipalRFCP_Cat">CATEGOR&Iacute;A PRINCIPAL</label></td>
                <td><input type="text" id="txtIdCategoriaPrincipalRFCP_Cat" name="txtIdCategoriaPrincipalRFCP_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car')" class="w100 tdCent textUpper blockRP_Cat" value="${toSuministro.idCorrCategoriaPrincipal}"/></td>
                <td><input type="text" id="txtDescCategoriaPrincipalRFCP_Cat" name="txtDescCategoriaPrincipalRFCP_Cat" readonly class="w100"/></td>
                <td colspan="3"></td>                                
            </tr>
        </tbody>
    </table>
</div>