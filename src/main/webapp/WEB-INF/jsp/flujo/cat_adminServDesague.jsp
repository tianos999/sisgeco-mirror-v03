<%-- 
    Document   : cat_adminServDesague
    Created on : 03/02/2012, 03:16:47 PM
    Author     : pablojesus
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<p class="titulo1 ui-widget-header ui-corner-all">SERVICIO SOLICITADO : DESAG&Uuml;E</p>
<form id="formDASS_Cat">
    <table align="center" class="w70">
        <tr>
            <td class="w20 tdIzq">(*)N&Uacute;MERO DE SECTOR</td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdSectorDASS_Cat" maxlength="2"  name="txtIdSectorDASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescSectorDASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr> 
        <tr>
            <td class="w20 tdIzq">(*)SITUACI&Oacute;N DE CONEXI&Oacute;N</td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdSituacionDASS_Cat" maxlength="2"  name="txtIdSituacionDASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescSituacionDASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr> 
        <tr>
            <td class="w20 tdIzq">(*)CARACTER&Iacute;STICA </td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdCaracteristicaDASS_Cat" maxlength="2"  name="txtIdCaracteristicaDASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescCaracteristicaDASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr> 
        <tr>
            <td class="w20 tdIzq">(*)MATERIAL </td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdMaterialDASS_Cat" maxlength="2"  name="txtIdMaterialDASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescMaterialDASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr>
        <tr>
            <td class="w20 tdIzq">(*)DI&Aacute;METRO DE RED </td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdDiametroRedDASS_Cat" maxlength="2"  name="txtIdDiametroRedDASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescDiametroRedDASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr> 
        <tr>
            <td class="w20 tdIzq">(*)LONGITUD </td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdLongitudDASS_Cat" maxlength="5"  name="txtIdLongitudDASS_Cat" class="w20 tdCent textUpper"/>&ensp;m 
            </td>
        </tr> 
        <tr>
            <td class="w20 tdIzq">(*)MATERIAL DE CAJA </td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdMaterialCajaDASS_Cat" maxlength="2"  name="txtIdMaterialCajaDASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescMaterialCajaDASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr> 
        <tr>
            <td class="w20 tdIzq">(*)UBICACI&Oacute;N DE CAJA </td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdUbicacionCajaDASS_Cat" maxlength="2"  name="txtIdUbicacionCajaDASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescUbicacionCajaDASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr>
        <tr>
            <td class="w20 tdIzq">(*)DI&Aacute;METRO DE CONEXI&Oacute;N </td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdDiametroDASS_Cat" maxlength="2"  name="txtIdDiametroDASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescDiametroDASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr>
        <tr>
            <td class="w20 tdIzq">(*)TIPO DE DESAG&Uuml;E </td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdTipoDesagueDASS_Cat" maxlength="2"  name="txtIdTipoDesagueDASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescTipoDesagueDASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr>
        <tr>
            <td class="w20 tdIzq">(*)TIPO DE DESECHO </td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdTipoDesechoDASS_Cat" maxlength="2"  name="txtIdTipoDesechoDASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescTipoDesechoDASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr>        
        <tr>
            <td class="w20 tdIzq">(*)ENTIDAD EJECUTORA </td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdEntidadDASS_Cat" maxlength="2"  name="txtIdEntidadDASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescEntidadDASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr>
        <tr>
            <td class="w20 tdIzq">(*)ORIGEN DE LA CONEXI&Oacute;N F&Iacute;SICA</td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdOrigenConexionDASS_Cat" maxlength="2"  name="txtIdOrigenConexionDASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescOrigenConexionDASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr>
        <tr>
            <td class="w20 tdIzq">(*)FECHA CONEXI&Oacute;N</td>
            <td class="w35" colspan="2">
                <input type="text" maxlength="10" id="txtFechaConDesaDASS_Cat" name="txtFechaConDesaDASS_Cat" class="w45 tdCent" readonly />
            </td>
        </tr>
        <tr>
            <td class="w20 tdIzq">MARCO TAPA</td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtMarcoTapaDesaDASS_Cat" name="txtMarcoTapaDesaDASSComp_Cat" class="w20 tdCent textUpper" />
                <input type="text"  id="txtDescMarcoTapaDesaDASSComp_Cat"  readonly="" name="txtDescMarcoTapaDesaDASSComp_Cat" class="w50"/>
            </td>
        </tr>
        <tr>
            <td class="w20 tdIzq">ESTADO DE LA CAJA</td>
            <td class="w35" colspan="2">
                <input type="text"  id="txtEstadoCajaDesagueDesaDASSComp_Cat" name="txtEstadoCajaDesagueDesaDASSComp_Cat" class="w20 tdCent textUpper" />
                <input type="text"  id="txtDescEstadoCajaDesagueDesaDASSComp_Cat" readonly="" name="txtDescEstadoCajaDesagueDesaDASSComp_Cat" class="w50"/>
            </td>
        </tr>
        <tr>
            <td class="w20 tdIzq">TIPO DE CAJA</td>
            <td class="w35" colspan="2">
                <input type="text"  id="txtTipoCajaDesagueDesaDASSComp_Cat" name="txtTipoCajaDesagueDesaDASSComp_Cat" class="w20 tdCent textUpper"/>
                <input type="text"  id="txtDescTipoCajaDesagueDesaDASSComp_Cat" readonly="" name="txtDescTipoCajaDesagueDesaDASSComp_Cat" class="w50"/></td>
        </tr>
        <tr>
            <td class="w20 tdIzq">(*)N° PAPELETA INSCRIPCIÓN </td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtNumPapeletaInscripcionDASSComp_Cat" maxlength="10"  name="txtNumPapeletaInscripcionDASSComp_Cat" class="w20 tdCent textUpper"/>&ensp; 
            </td>
        </tr> 
    </table>
</form>
</form>
<br/>
<div class="mensaje  w70" >
    <span class="lbinfo tdIzq">(*) Datos Obligatorios.</span>
</div>
<button type="button" id="btnAgregarDASS_Cat" name="btnAgregarDASS_Cat" title="AGREGAR CONEXI&Oacute;N DE DESAG&Uuml;E">AGREGAR CONEXI&Oacute;N</button>
<div id="dialog-ConfirmaGuardarDASS_Cat" ></div>
<input type="hidden" id="txtIdFlujoDASS_Cat" name="txtIdFlujoDASS_Cat" value="${flowExecutionUrl}"/>
<input type="hidden" id="txtIdProvinciaDASS_Cat" name="txtIdProvinciaDASS_Cat" value="${idProvincia}"/>
<input type="hidden" id="txtIdDistritoDASS_Cat" name="txtIdDistritoDASS_Cat" value="${idDistrito}"/>
<script type="text/javascript">
    var listaSituacionAguaDatComp=JSON.parse('${listaSituacionAguaDatComp}');    
    var factibilidad=JSON.parse( '${factibilidad}' );
    inicializar_cat_adminServDesague(${listaSectorDesague},[listaSituacionAguaDatComp[0]],
    ${listaCaracConexDesagueDatComp},${listaMaterialDesagueDatComp},
    ${listaDiametroConDesaDatComp},${listaMaterialCajaDesagueDatComp},
    ${listaUbicacionCajaDesagueDatComp},${listaTipoAbasteDesagueDatComp},
    ${listaTipoDesagueDatComp},${listaEntidadesEjecutorasDatComp},${listaOrigenConexionFisicaDatComp},${listaDiametroRedConDesaDatComp},
    ${listaMarcoTapaDesagueDatComp},${listaEstadoDesagueDatComp},${listaTipoCajaDesagueDatComp});
    $(document).ready(function(){
        after_ready_cat_adminServDesague();
    });
    function getFechaActualDASS_Cat(){
        return '${fechaActual.getFecha()}';
    }
</script>