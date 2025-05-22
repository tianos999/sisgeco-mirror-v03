<%-- 
    Document   : cat_adminServAgua
    Created on : 03/02/2012, 11:58:05 AM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<p class="titulo1 ui-widget-header ui-corner-all">SERVICIO SOLICITADO : AGUA</p>

<div id="tabsADASS_Cat" class="h380px w95">
    <ul>
        <li><a id="tAcuerdoRAE_Mac" href="#tabAcuerdoRAE_Mac">Acuerdo</a></li>
        <li><a id="tDesistimientoRAE_Mac" href="#tabDesistimientoRAE_Mac">Desistimiento</a></li>
    </ul>
<div id="tabAcuerdoRAE_Mac">            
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
