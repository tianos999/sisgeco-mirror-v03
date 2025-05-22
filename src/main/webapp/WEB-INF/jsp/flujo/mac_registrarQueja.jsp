<%-- 
    Document   : mac_registrarQueja
    Created on : 11/11/2020, 11:33:58 AM
    Author     : EYLER CRUZ
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreRQ_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR QUEJA</p>
            <div>
                <input type="radio"  id="rdoReclamoRQ_Mac"  name="rdoQuejaComercial_RQ" checked value="1" class="clReclamoInformacion_RQ" /><label  class="etiqueta">RECLAMO</label>                        
                <input type="radio"  id="rdoProblemaRQ_Mac"  name="rdoQuejaComercial_RQ"  value="3" class="clReclamoInformacion_RQ" /><label  class="etiqueta">PROBLEMA</label>
            </div>
            </br>
            <div>
                <label id="etiquetaRQ_Mac">NUMERO DE RECLAMO&nbsp;</label>
                <input type="text" id="txtNumumeroRQ_Mac" name="txtNumumeroRQ_Mac" size="15" maxlength="12" onkeydown=" return permiteOnkeyDown(event, 'num')" class="tdCent" />
                &nbsp;&nbsp;&nbsp;
                <button id="btnConsultarRQ_Mac">BUSCAR</button>
            </div>
            <br/>
            <hr/>
            <div id="mensajeRQ_Mac" class="mensaje">
                <span class="lbinfo">INGRESE SUMINISTRO, TIPO DE CONVENIO Y SOLICITANTE</span>
            </div>
            <hr/>
            <br/>
            <div id="tabsRegistrarQuejaRQ_Mac" class="h380px w95" >
                <ul>
                    <li><a id="tInfoPrimariaReclamoRQ_Mac" href="#tabsdivDatosQuejasRQ_Mac"><label id="etiquetaRP">Datos</label></a></li>
                    <li><a id="tInfoPrimariaReclamoRQ_Mac" href="#tabsdivSolicitanteQuejasRQ_Mac"><label >Datos solicitante</label></a></li>
                    <li><a id="tInfoPrimariaReclamoRQ_Mac" href="#tabsdivDocumentosAdjuntosQuejasRQ_Mac"><label >Doc. Adjuntos</label></a></li>
                </ul>
                <div id="tabsdivDatosQuejasRQ_Mac" class="w95 tdIzq">
                    <c:import url="mac_registrarQuejasDatos.jsp"/>
                </div> 
                <div id="tabsdivSolicitanteQuejasRQ_Mac" class="w95 tdIzq">
                    <c:import url="mac_registrarQuejaSolicitante.jsp"/>
                </div> 
                <div id="tabsdivDocumentosAdjuntosQuejasRQ_Mac" class="w95 tdIzq">
                    <c:import url="mac_registrarQuejasDocumentosAdjuntos.jsp"/>
                </div> 
            </div>  

            <button id="btnRecargarRQ_Mac">NUEVO</button>
            <button id="btnRegistrarRQ_Mac"><label id="btnRegistrar">REGISTRA QUEJA DE</label></button>
            <button id="btnDescargarRQ_Mac" disabled="true"><label id="btnDescargar">IMPRIMIR QUEJA DE</label></button>
            <input type="hidden" id="idFlujoRQ_Mac" name="idFlujoRQ_Mac" value="${flowExecutionUrl}"/>
            <input type="hidden" id="hidIdProvinciaRQ_Mac" name="hidIdProvinciaRQ_Mac"/>
            <input type="hidden" id="hidIdDistritoRQ_Mac" name="hidIdDistritoRQ_Mac"/>
        </div>
    <div id="dialog-nuevoRQ_Mac"></div>
    <div id="dialog-registrarQuejaRQ_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>    
    </div>
</div>
<script type="text/javascript">
      var listaTipoDoc = JSON.parse('${listaTipoDocSolicitante}');
      function getListaTipoDocumentoRQ_Mac(){ return ${listaTipoDocSolicitante};}; 
      function getListaProvinciaRQ_Mac(){ return ${listaProvincias};}; 
      function getListaManzanasMunicipalesRQ_Mac(){ return ${listaManzanaMunicipal};}    
      inicializar_mac_registrarQueja();
</script>
