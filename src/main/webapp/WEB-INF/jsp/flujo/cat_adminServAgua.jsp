<%-- 
    Document   : cat_adminServAgua
    Created on : 03/02/2012, 11:58:05 AM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<p class="titulo1 ui-widget-header ui-corner-all">SERVICIO SOLICITADO : AGUA</p>
<form id="formAASS_Cat">
    <table align="center" class="w70">
        <tr>
            <td class="w10 tdIzq">(*)TIPO ABASTASTECIMIENTO</td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdTipoAbasAASS_Cat" maxlength="2"  name="txtIdTipoAbasAASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescTipoAbasAASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr>

        <tr>
            <td class="w10 tdIzq">(*)N&Uacute;MERO DE SECTOR</td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdSectorAASS_Cat" maxlength="2"  name="txtIdSectorAASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescSectorAASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr>
        <tr>
            <td class="w10 tdIzq">(*)DI&Aacute;METRO DE CONEXI&Oacute;N</td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdDiametroAASS_Cat" maxlength="2"  name="txtIdDiametroAASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescDiametroAASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr>

        <tr>
            <td class="w10 tdIzq">(*)CARACTER&Iacute;STICA </td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdCaracteristicaAASS_Cat" maxlength="2"  name="txtIdCaracteristicaAASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescCaracteristicaAASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr>
        <tr>
            <td class="w10 tdIzq">(*)SITUACI&Oacute;N DE CONEXI&Oacute;N</td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdSituacionAASS_Cat" maxlength="2" name="txtIdSituacionAASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescSituacionAASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr> 
        <tr>
            <td class="w10 tdIzq">(*)MATERIAL</td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdMaterialAASS_Cat" maxlength="2"  name="txtIdMaterialAASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescMaterialAASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr>

        <tr>
            <td class="w10 tdIzq">(*)DI&Aacute;METRO DE RED</td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdDiametroRedAASS_Cat" maxlength="2"  name="txtIdDiametroRedAASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescDiametroRedAASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr> 

        <tr>
            <td class="w10 tdIzq">(*)MATERIAL DE CAJA</td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdMaterialCajaAASS_Cat" maxlength="2"  name="txtIdMaterialCajaAASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescMaterialCajaAASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr> 
        <tr>
            <td class="w10 tdIzq">(*)UBICACI&Oacute;N DE CAJA </td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdUbicacionCajaAASS_Cat" maxlength="2"  name="txtIdUbicacionCajaAASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescUbicacionCajaAASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr>
        <tr>
            <td class="w10 tdIzq">(*)MARCO TAPA </td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdMarcoTapaAASS_Cat" maxlength="2"  name="txtIdMarcoTapaAASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescMarcoTapaAASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr>
        <tr>
            <td class="w10 tdIzq">(*)ENTIDAD EJECUTORA</td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdEntidadAASS_Cat" maxlength="2"  name="txtIdEntidadAASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescEntidadAASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr>
        <tr>
            <td class="w10 tdIzq">(*)ORIGEN DE LA CONEXI&Oacute;N F&Iacute;SICA</td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdOrigenConexionAASS_Cat" maxlength="2"  name="txtIdOrigenConexionAASS_Cat" class="w20 tdCent textUpper"/> 
                <input type="text" id="txtDescOrigenConexionAASS_Cat"  readonly="" class="w50"/>
            </td>
        </tr>
        <tr>
            <td class="w10 tdIzq">(*)FECHA CONEXI&Oacute;N</td>
            <td class="w35" colspan="2">
                <input type="text" maxlength="10" id="txtFechaConAguaAASS_Cat" name="txtFechaConAguaAASS_Cat" class="w45 tdCent" readonly />
            </td>
        </tr>
        <tr>
            <td class="w10 tdIzq">(*)LONGITUD </td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtIdLongitudAASS_Cat" maxlength="5"  name="txtIdLongitudAASS_Cat" class="w20 tdCent textUpper" onkeydown="return permiteOnkeyDown(event,'num')"/>&ensp;m
            </td>
        </tr> 
       
        <tr>
            <td class="w20 tdIzq">(*)N° PAPELETA INSCRIPCIÓN </td> 
            <td class="w35" colspan="2">
                <input type="text"  id="txtNumPapeletaInscripcionAASS_Cat" maxlength="10"  name="txtNumPapeletaInscripcionAASS_Cat" class="w20 tdCent textUpper"/>&ensp; 
        </td>
        </tr>
    </table>
</form>
<br/>
<div class="mensaje  w70" >
    <span class="lbinfo tdIzq">(*) Datos Obligatorios.</span>
</div>
<button type="button" id="btnAgregarAASS_Cat" name="btnAgregarAASS_Cat" title="AGREGAR CONEXI&Oacute;N DE AGUA">AGREGAR CONEXI&Oacute;N</button>
<div id="dialog-ConfirmaGuardarAASS_Cat" ></div>
<input type="hidden" id="txtIdFlujoAASS_Cat" name="txtIdFlujoAASS_Cat" value="${flowExecutionUrl}"/>
<input type="hidden" id="txtIdProvinciaAASS_Cat" name="txtIdProvinciaAASS_Cat" value="${idProvincia}"/>
<input type="hidden" id="txtIdDistritoAASS_Cat" name="txtIdDistritoAASS_Cat" value="${idDistrito}"/>

<script type="text/javascript">
    var factibilidad=JSON.parse( '${factibilidad}' );
    inicializar_cat_adminServAgua(${listaSectorAgua},${listaSituacionAguaDatComp},
    ${listaCaracConexAguaDatComp},${listaMaterialConaguaDatComp},
    ${listaDiametroConAguaDatComp},${listaMaterialCajaAguaDatComp},
    ${listaUbicacionCajaAguaDatComp},${listaMarcoTapaAguaDatComp},
    ${listaTipoAbasteAguaDatComp},${listaEntidadesEjecutorasDatComp},${listaOrigenConexionFisicaDatComp},${listaDiametroRedConAguaDatComp});
        $(document).ready(function(){
            after_ready_cat_adminServAgua();                
        });
    function getFechaActualAASS_Cat(){
        return '${fechaActual.getFecha()}';
    }
</script>
