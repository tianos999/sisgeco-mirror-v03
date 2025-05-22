<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<div id="divPadreMED_CL" class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">ASIGNACION DE PLAZOS UND</p>
        <div>
            <table class="w100" cellspacing="3">
                <tr> 
                <input type="radio" id="rdControlDocumentacionAP_VMA" checked="" name="grupoCorteAP_UND" onchange="desactivarCamposAP_vma();"/>                
                <label> CONTROL DE DOCUMENTACIÓN</label>                            
                &nbsp;
                <input type="radio" id="rdControlAdecuacionAP_VMA" name="grupoCorteAP_UND" onchange="desactivarCamposAP_vma();"/>
                <label>CONTROL DE ADECUACIÓN</label>
                &nbsp;
                <input type="radio" id="rdObstaculizacionMonitoreoAP_VMA" name="grupoCorteAP_UND" onchange="desactivarCamposAP_vma();"/>
                <label>OBSTACULIZACION DE MONITOREO</label>
                <br/><br/>
                </tr>
                <tr><td align="center">INGRESE N&ordm; UND
                        <input id="txtIdCorrAP_VMA" type="text" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="11" size="20" />
                        <button type="button" id="btnBuscarAP_VMA" >BUSCAR</button>
                    </td>
                </tr>
                <tr><td><hr></td></tr>
                <tr><td align="center"><div id="mensajeAP_Vma"><span class="lbinfo">INGRESE EL N&Uacute;MERO DE UND A CONSULTAR</span></div></td></tr>
                <tr><td><hr></td></tr>
            </table>
        </div>
        <div>
            <table style="width: 80%">
                <thead>
                <th style="width: 10%"></th>
                <th style="width: 10%"></th>
                <th style="width: 3%"></th>
                <th style="width: 5%"></th>
                <th style="width: 10%"></th>
                <th style="width: 3%"></th>
                <th style="width: 10%"></th>
                <th style="width: 30%"></th>
                </thead>
                <tr>
                    <td colspan="8">
                        <b>DATOS DEL SUMINISTRO</b>
                        <hr>
                        <p></p>
                    </td>
                </tr>
                <tr>
                    <td>Suministro :</td>
                    <td colspan=4"><input type="text" id="lblSuministroAP_VMA" class="w100 txtLabel txtAP" name="lblSuministroAP_VMA" ></td>
                    <td></td>
                    <td>Categoria:</td>
                    <td colspan=4"><input type="text" id="lblCategoriaAP_VMA" class="w100 txtLabel txtAP" name="lblCategoriaAP_VMA" ></td>
                </tr>
                <tr>
                    <td>Titular:</td>
                    <td colspan=4"><input type="text" id="lblTitularAP_VMA" class="w100 txtLabel txtAP" name="lblTitularAP_VMA" ></td>
                    <td></td>
                    <td>Direccion:</td>
                    <td colspan="2"><input type="text" id="lblDireccionAP_VMA" class="w100 txtLabel txtAP" name="lblDireccionAP_VMA" ></td>
                </tr>
                <tr>
                    <td>CIIU:</td>
                    <td colspan=7"><input type="text" id="lblCiiuAP_VMA" class="w100 txtLabel txtAP" name="lblCiiuAP_VMA" ></td>
                </tr>
                <tr>
                    <td>Estado Actual:</td>
                    <td colspan=4"><input type="text" id="lblDescEstadoAP_VMA" class="w100 txtLabel txtAP" name="lblDescEstadoAP_VMA" ></td>
                    <td></td>
                    <td>N° UND:</td>
                    <td colspan=4"><input type="text" id="lblNumUndAP_VMA" class="w100 txtLabel txtAP" name="lblNumUndAP_VMA" ></td>

                </tr>               
            </table>
        </div>
        <div>
            <table style="width: 60%">
                <thead>
                <th style="width: 5%"></th>
                <th style="width: 10%"></th>
                <th style="width: 3%"></th>
                <th style="width: 5%"></th>
                <th style="width: 10%"></th>
                </thead>
                <tr>
                <hr><p></p>
                </tr>

                <tr>
                    <td>N°Carta(*):</td>
                    <td><input type="text" id="txtnumCartaAP_VMA" class="w100 tdCent fieldAP textUpper" name="txtnumCartaAP_VMA" ></td>
                    <td></td>
                </tr>
                <tr>
                    <td>
                        Archivo carta(*):
                    </td>
                    <td colspan="4"> <input type="file" id="archivoCartaAP_VMA" name="archivoCartaAP_VMA" accept=".pdf, .img" onchange="transformFileToBase64AsignacionPlazos(this.id)" />
                        <input type="text" class="fieldAP" id="nombreArchivoCartaAP_VMA" hidden="true" disabled="true">
                    </td>
                </tr>
                <tr>
                    <td>Fecha Notificacion(*): </td>
                    <td ><input type="text" id="txtFechaNotificacionAP_VMA" class="w100 tdCent fieldAP" name="txtFechaNotificacionAP_VMA" readonly="" onchange="cambiarFechaNotificacion(this.value)"></td>
                    <td></td>
                    <td id="plazoMaximoLbl">Plazo maximo(*): </td>
                    <td id="plazoMaximoTxt"><input type="text" id="txtFechaNotificacionMaxAP_VMA" class="w90 tdCent fieldAP" name="txtFechaNotificacionMaxAP_VMA" readonly="true"></td>
                </tr>
                <tr>
                    <td>Entrega Documentos:</td>
                    <td>
                        <input type="checkbox" id="chkEntregaDocumentosAP_VMA" onchange="activarCampoArchivo()"/>
                    </td>
                    <td></td>
                </tr>
                <tr id="camposArchivoAP_VMA">
                    <td id="etiqueArchivoAP_VMA">Archivo adjunto(*):</td>
                    <td colspan="4" > <input type="file" id="archivoEntregadoAP_VMA" accept=".pdf, .img" onchange="transformFileToBase64AsignacionPlazos(this.id)">
                        <input type="text" class="fieldAP" id="nombreEntregadoAP_VMA" hidden="true" disabled="true" >
                    </td>
                </tr>
                <tr id="divEstadoSituacional" hidden="true">
                    <td>Estado Situacional(*):</td>
                    <td colspan="4">
                        <input type="text" name="txtIdEstadoSituacionalAP_VMA" id="txtIdEstadoSituacionalAP_VMA" maxlength="5"  class="tdCent w10 fieldAP" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="4" />
                        <input type="text" name="txtDescEstadoSituacionalAP_VMA" id="txtDescEstadoSituacionalAP_VMA"  class="textUpper w85 fieldAP" readonly/>
                    </td>
                </tr>
                <tr id="camposActaAP_VMA">
                    <td id="etiqueArchivoActaAP_VMA">Archivo Acta(*):</td>
                    <td colspan="4" > <input type="file" id="archivoActaEntregadoAP_VMA" accept=".pdf, .img" onchange="transformFileToBase64AsignacionPlazos(this.id)">
                        <input type="text" class="fieldAP" id="nombreEntregadoActaAP_VMA" hidden="true" disabled="true">
                    </td>
                </tr>
            </table>
             <br/>
            <table>
                <tr><td><strong>(*) OBSERVACI&Oacute;N </strong></td></tr>
                <tr><td><textarea id="txtObservacionAP_VMA" cols="60" rows="1" class="textUpper"></textarea></td></tr>
            </table> 
        </div>
        <div id="dialog-ConfirmarRegistrarAsignacionPlazo_VMA">
        </div>
        <br>
        <div>
            <button type="button" id="btnNuevoAP_VMA" name="btnNuevoAP_VMA">NUEVO</button>  
            <button type="button" id="btnRegistrarAP_VMA" name="btnRegistrarAP_VMA" disabled="">GUARDAR</button>
            <button type="button" id="btnImprimirAP_VMA" name="btnImprimirAP_VMA" disabled="">IMPRIMIR</button> 
        </div>
        <input type="number" class="txtHidCorrAsignacionPlazosAP_VMA" id="txtHidCorrAsignacionPlazosAP_VMA" hidden="true" disabled="true">  

    </div>
    <script type="text/javascript">
        console.log(${listaEstadoSituacional});
        inicializarComponentesAsignacionPlazosUND(${listaEstadoSituacional});
    </script>
