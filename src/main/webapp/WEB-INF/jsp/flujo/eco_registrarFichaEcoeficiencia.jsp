<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<style>
    .comboEcoeficiencia{
        background: #cff6f6;
        border-radius: 5px;
    } 
</style>
<div id="divPadreMED_CL" class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR FICHA ECOEFICIENCIA</p>
        <div>
            <table class="w100" cellspacing="3">
                <tr><td><hr></td></tr>
                <tr><td align="center"><div id="mensajeRFE_ECO"><span class="lbinfo">INGRESE DATOS DE LA FICHA</span></div></td></tr>
                <tr><td><hr></td></tr>
            </table>
        </div>
        <div>
            <input type="radio" id="rdRegistroFichaEcoeficienciaRFE_ECO" checked="" name="tipoRegUpdRFE_ECO" />                
            <label for="rdRegistroNegociacion_Mac"> REGISTRO</label>                            
            &nbsp;
            <input type="radio" id="rdEdicionFichaEcoeficienciaRFE_ECO" name="tipoRegUpdRFE_ECO" />
            <label for="rdEdicionNegociacion_Mac">EDICIÓN</label>
            <br/><br/>
        </div>
        <div>
            <div>
                <table style="width:80%;">
                    <thead>
                        <tr>
                            <th style="width: 10%"></th>
                            <th style="width: 30%"></th>
                            <th style="width: 10%"></th>
                            <th style="width: 20%"></th>
                            <th style="width: 5%"></th>
                        </tr>
                    </thead>
                    <tbody >
                        <tr>
                            <td> 
                                <label >&nbsp;&nbsp;MES </label>
                            </td>
                            <td class="tdIzq">
                                <input type="text"  id="txtIdMesRFE_ECO" name="txtIdMesRFE_ECO" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescMesRFE_ECO" name="txtDescMesRFE_ECO" size="10" readonly />
                            </td>
                            <td> 
                                <label >&nbsp;&nbsp;A&Ntilde;O </label><br/>
                            </td>
                            <td>
                                <input type="text"  id="txtIdAnioRFE_ECO" name="txtIdAnioRFE_ECO" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescAnioRFE_ECO" name="txtDescAnioRFE_ECO" size="13"  readonly/>
                            </td>
                        </tr>
                        <tr>
                            <td>USUARIO</td> 
                            <td>
                                <select  class="comboEcoeficiencia" id='cmbUsuariosRFE_ECO' name="cmbUsuariosRFE_ECO" onchange="cambiarResponsableUsuarioEcoeficiente(this.value)">
                                    <option  value="0">SELECCIONE</option>
                                </select>
                            </td>
                            <td>RESPONSABLE</td>
                            <td>
                                <input type="text"  id="txtDniResponsableRFE_ECO" name="txtDniResponsableRFE_ECO" hidden="true"  readonly/>
                                <input type="text"  id="txtResponsableRFE_ECO" name="txtResponsableRFE_ECO"  size="40" readonly/>
                            </td>
                            <td>
                                <button type="button" id="btnBuscarRFE_ECO" name="btnBuscarRFE_ECO">BUSCAR</button>  
                            </td>
                        </tr>

                    </tbody>
                </table>
            </div>
            <br>
            <div id="divCuerpoFicha">


                <table style="width:100%;" border="1" >
                    <thead>
                        <tr class="ui-widget-header ui-corner-all">
                            <th style="width: 30%" colspan="2" >INDICADORES</th>
                            <th style="width: 10%">CONSUMO TOTAL DEL MES</th>
                            <th style="width: 10%">¿DISMINUYÓ, AUMENTÓ O SE MANTIENE CONSTANTE CON RESPECTO AL MES ANTERIOR?</th>
                            <th style="width: 5%">COSTO S/</th>
                            <th style="width: 10%">¿ADOPTÓ MEDIDAS EN CUMPLIMIENTO DEL PLAN DE ECOEFICIENCIA?</th>
                            <th style="width: 10%">EVIDENCIA DEL CUMPLIMIENTO</th>
                            <th style="width: 10%">ARCHIVO</th>
                        </tr>
                    </thead>  
                    <tbody>
                        <tr>
                            <td style="display: none;">
                                <input type="text" id="idCorrDetalleFicha1"/>
                            </td>
                            <td>
                                <label id="lblIndicador1"></label>
                            </td>
                            <td height="5">
                                <input type="checkbox" id="chk1" value="1" onchange="activarTuplaEcoeficiencia(this.value)"/>
                            </td>
                            <td  height="18">
                                <input type="text" size="10" placeholder="0.00"  class="txtFicha" style="text-align: center" id="txtCostoTotalRFE_ECO1" name="txtCostoTotalRFE_ECO1" placeholder="0.00" class="txtFicha" style="text-align: center" />
                            </td>
                            <td  height="18">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbFlujoRFE_ECO1' name="cmbFlujoRFE_ECO1">
                                    <option value="-1">SELECCIONE</option>
                                </select>
                            </td>

                            <td  height="10">
                                <input type="text" size="10" placeholder="0.00" class="txtFicha" style="text-align: center" name="txtCostoRFE_ECO1" id="txtCostoRFE_ECO1"/>
                            </td>
                            <td  height="10" style="text-align: center">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbCumplimientoRFE_ECO1' name="cmbCumplimientoRFE_ECO1" onchange="activarDesactivarArchivoEcoefiencia(this.value, this.name)">
                                    <option value="-1">SELECCIONE</option><option value="false">NO</option>
                                    <option value="true">SI</option>
                                </select>
                            </td>
                            <td  height="10" id="archivos1">
                                <input type="file" class="txtArchivo" id="archivoInspeccion_ECO1" accept=".pdf,.jpg" onchange="transformFileToBase64Ecoeficiencia(this.id)">
                                <input type="text" class="txtArchivo" id="nombreArchivoInspeccion_ECO1" hidden="true" disabled="true">
                                <input type="checkbox" id="flagModificoArchivo_ECO1" hidden="true" disabled="true" value="false">
                            </td>
                            <th id="verArchivo1">
                                <a target="_blank" id="visualizarArchivo1" title="ABRIR EVIDENCIA"></a>
                            </th>

                        </tr>
                        <tr>
                            <td style="display: none;">
                                <input type="text" id="idCorrDetalleFicha2"/>
                            </td>
                            <td  >
                                <label id="lblIndicador2"></label>
                            </td>
                            <td height="5">
                                <input type="checkbox" id="chk2" value="2" onchange="activarTuplaEcoeficiencia(this.value)"/>
                            </td>
                            <td  height="18">
                                <input type="text" size="10" placeholder="0.00"  class="txtFicha" style="text-align: center" id="txtCostoTotalRFE_ECO2" name="txtCostoTotalRFE_ECO2" placeholder="0.00" class="txtFicha" style="text-align: center" />
                            </td>
                            <td  height="18">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbFlujoRFE_ECO2' name="cmbFlujoRFE_ECO2">
                                    <option value="-1">SELECCIONE</option>
                                </select>
                            </td>
                            <td  height="10">
                                <input type="text" size="10" placeholder="0.00" class="txtFicha" style="text-align: center" name="txtCosto_ECO" id="txtCostoRFE_ECO2"/>
                            </td>
                            <td  height="10" style="text-align: center">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbCumplimientoRFE_ECO2' name="cmbCumplimientoRFE_ECO2" onchange="activarDesactivarArchivoEcoefiencia(this.value, this.name)">
                                    <option value="-1">SELECCIONE</option>
                                    <option value="false">NO</option>
                                    <option value="true">SI</option>
                                </select>
                            </td>

                            <td id="archivos2"> 
                                <input type="file" class="txtArchivo" id="archivoInspeccion_ECO2" accept=".pdf,.jpg" onchange="transformFileToBase64Ecoeficiencia(this.id)">
                                <input type="text" class="txtArchivo" id="nombreArchivoInspeccion_ECO2" hidden="true" disabled="true">
                                <input type="checkbox" id="flagModificoArchivo_ECO2" hidden="true" disabled="true" value="false">
                            </td>
                            <th id="verArchivo2">
                                <a target="_blank" id="visualizarArchivo2" title="ABRIR EVIDENCIA"></a>
                            </th>
                            <!--<td> <input type="text"  id="txtSuministrosGCN_OTA" size="20" class="tdCent" /> </td>-->

                        </tr>
                        <tr>
                            <td style="display: none;">
                                <input type="text" id="idCorrDetalleFicha3"/>
                            </td>
                            <td  >
                                <label id="lblIndicador3"></label>
                            </td>
                            <td height="5">
                                <input type="checkbox" id="chk3" value="3" onchange="activarTuplaEcoeficiencia(this.value)"/>
                            </td>
                            <td  height="18">
                                <input type="text" size="10" placeholder="0.00"  class="txtFicha" style="text-align: center" id="txtCostoTotalRFE_ECO3" name="txtCostoTotalRFE_ECO3" placeholder="0.00" class="txtFicha" style="text-align: center" />
                            </td>
                            <td  height="18">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbFlujoRFE_ECO3' name="cmbFlujoRFE_ECO3">
                                    <option value="-1">SELECCIONE</option>
                                </select>
                            </td>
                            <td  height="10">
                                <input type="text" size="10" placeholder="0.00" class="txtFicha" style="text-align: center" name="txtCosto3_ECO" id="txtCostoRFE_ECO3"/>
                            </td>
                            <td  height="10" style="text-align: center">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbCumplimientoRFE_ECO3' name="cmbCumplimientoRFE_ECO3" onchange="activarDesactivarArchivoEcoefiencia(this.value, this.name)">
                                    <option value="-1">SELECCIONE</option>
                                    <option value="false">NO</option>
                                    <option value="true">SI</option>
                                </select>
                            </td>
                            <td  height="10" id="archivos3">
                                <input type="file" class="txtArchivo" id="archivoInspeccion_ECO3" accept=".pdf,.jpg" onchange="transformFileToBase64Ecoeficiencia(this.id)">                   
                                <input type="text" class="txtArchivo" id="nombreArchivoInspeccion_ECO3" hidden="true" disabled="true">
                                <input type="checkbox" id="flagModificoArchivo_ECO3" hidden="true" disabled="true" value="false">
                            </td>
                            <th id="verArchivo3">
                                <a target="_blank" id="visualizarArchivo3" name="visualizarArchivo3" title="ABRIR EVIDENCIA"></a>
                            </th>

                        </tr>
                        <tr>
                            <td style="display: none;">
                                <input type="text" id="idCorrDetalleFicha4"/>
                            </td>
                            <td  >
                                <label id="lblIndicador4"></label>
                            </td>
                            <td height="5">
                                <input type="checkbox" id="chk4" value="4" onchange="activarTuplaEcoeficiencia(this.value)"/>
                            </td>
                            <td  height="18">
                                <input type="text" size="10" placeholder="0.00"  class="txtFicha" style="text-align: center" id="txtCostoTotalRFE_ECO4" name="txtCostoTotalRFE_ECO4" placeholder="0.00" class="txtFicha" style="text-align: center" />
                            </td>
                            <td  height="18">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbFlujoRFE_ECO4' name="cmbFlujoRFE_ECO4">
                                    <option value="-1">SELECCIONE</option>
                                </select>
                            </td>
                            <td  height="10">
                                <input type="text" size="10" placeholder="0.00" class="txtFicha" style="text-align: center" name="txtCostoRFE_ECO4" id="txtCostoRFE_ECO4"/>
                            </td>
                            <td  height="10" style="text-align: center">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbCumplimientoRFE_ECO4' name="cmbCumplimientoRFE_ECO4" onchange="activarDesactivarArchivoEcoefiencia(this.value, this.name)">
                                    <option value="-1">SELECCIONE</option>
                                    <option value="false">NO</option>
                                    <option value="true">SI</option>
                                </select>
                            </td>
                            <td  height="10"  id="archivos4">
                                <input type="file" class="txtArchivo" id="archivoInspeccion_ECO4" accept=".pdf,.jpg" onchange="transformFileToBase64Ecoeficiencia(this.id)">              
                                <input type="text" class="txtArchivo" id="nombreArchivoInspeccion_ECO4" hidden="true" disabled="true">
                                <input type="checkbox" id="flagModificoArchivo_ECO4" hidden="true" disabled="true" value="false">
                            </td>
                            <th id="verArchivo4">
                                <a target="_blank" id="visualizarArchivo4" title="ABRIR EVIDENCIA"></a>
                            </th>
                        </tr>
                        <tr>
                            <td style="display: none;">
                                <input type="text" id="idCorrDetalleFicha5"/>
                            </td>
                            <td  >
                                <label id="lblIndicador5"></label>
                            </td>
                            <td height="5">
                                <input type="checkbox" id="chk5" value="5" onchange="activarTuplaEcoeficiencia(this.value)"/>
                            </td>
                            <td  height="18">
                                <input type="text" size="10" placeholder="0.00"  class="txtFicha" style="text-align: center" id="txtCostoTotalRFE_ECO5" name="txtCostoTotalRFE_ECO5" placeholder="0.00" class="txtFicha" style="text-align: center" />
                            </td>
                            <td  height="18">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbFlujoRFE_ECO5' name="cmbFlujoRFE_ECO5">
                                    <option value="-1">SELECCIONE</option>
                                </select>
                            </td>
                            <td  height="10">
                                <input type="text" size="10" placeholder="0.00" class="txtFicha" style="text-align: center" name="txtCostoRFE_ECO5" id="txtCostoRFE_ECO5"/>
                            </td>
                            <td  height="10" style="text-align: center"> 
                                <select class="cmbFicha comboEcoeficiencia" id='cmbCumplimientoRFE_ECO5' name="cmbCumplimientoRFE_ECO5" onchange="activarDesactivarArchivoEcoefiencia(this.value, this.name)">
                                    <option value="-1">SELECCIONE</option>
                                    <option value="false">NO</option>
                                    <option value="true">SI</option>
                                </select>
                            </td>
                            <td  height="10" id="archivos5">
                                <input type="file" class="txtArchivo" id="archivoInspeccion_ECO5" accept=".pdf,.jpg" onchange="transformFileToBase64Ecoeficiencia(this.id)">         
                                <input type="text" class="txtArchivo" id="nombreArchivoInspeccion_ECO5" hidden="true" disabled="true">
                                <input type="checkbox" id="flagModificoArchivo_ECO5" hidden="true" disabled="true" value="false">
                            </td>
                            <th id="verArchivo5">
                                <a target="_blank" id="visualizarArchivo5" title="ABRIR EVIDENCIA"></a>
                            </th>
                        </tr>
                        <tr>
                            <td style="display: none;">
                                <input type="text" id="idCorrDetalleFicha6"/>
                            </td>
                            <td  >
                                <label id="lblIndicador6"></label>
                            </td>
                            <td height="5">
                                <input type="checkbox" id="chk6" value="6" onchange="activarTuplaEcoeficiencia(this.value)"/>
                            </td>
                            <td  height="18">
                                <input type="text" size="10" placeholder="0.00"  class="txtFicha" style="text-align: center" id="txtCostoTotalRFE_ECO6" name="txtCostoTotalRFE_ECO6" placeholder="0.00" class="txtFicha" style="text-align: center" />
                            </td>
                            <td  height="18">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbFlujoRFE_ECO6' name="cmbFlujoRFE_ECO6">
                                    <option value="-1">SELECCIONE</option>
                                </select>
                            </td>
                            <td  height="10">
                                <input type="text" size="10" placeholder="0.00" class="txtFicha" style="text-align: center" name="txtCostoRFE_ECO6" id="txtCostoRFE_ECO6"/>
                            </td>
                            <td  height="10" style="text-align: center">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbCumplimientoRFE_ECO6' name="cmbCumplimientoRFE_ECO6" onchange="activarDesactivarArchivoEcoefiencia(this.value, this.name)">
                                    <option value="-1">SELECCIONE</option>
                                    <option value="false">NO</option>
                                    <option value="true">SI</option>
                                </select>
                            </td>
                            <td  height="10" id="archivos6">
                                <input type="file" class="txtArchivo" id="archivoInspeccion_ECO6" accept=".pdf,.jpg" onchange="transformFileToBase64Ecoeficiencia(this.id)">            
                                <input type="text" class="txtArchivo" id="nombreArchivoInspeccion_ECO6" hidden="true" disabled="true">
                                <input type="checkbox" id="flagModificoArchivo_ECO6" hidden="true" disabled="true" value="false">

                            </td>
                            <th id="verArchivo6">
                                <a target="_blank" id="visualizarArchivo6" title="ABRIR EVIDENCIA"></a>
                            </th>
                        </tr>
                        <tr>
                            <td style="display: none;">
                                <input type="text" id="idCorrDetalleFicha7"/>
                            </td>
                            <td  >
                                <label id="lblIndicador7"></label>
                            </td>
                            <td height="5">
                                <input type="checkbox" id="chk7" value="7" onchange="activarTuplaEcoeficiencia(this.value)"/>
                            </td>
                            <td  height="18">
                                <input type="text" size="10" placeholder="0.00"  class="txtFicha" style="text-align: center" id="txtCostoTotalRFE_ECO7" name="txtCostoTotalRFE_ECO7" placeholder="0.00" class="txtFicha" style="text-align: center" />
                            </td>
                            <td  height="18">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbFlujoRFE_ECO7' name="cmbFlujoRFE_ECO7">
                                    <option value="-1">SELECCIONE</option>
                                </select>
                            </td>
                            <td  height="10">
                                <input type="text" size="10" placeholder="0.00" class="txtFicha" style="text-align: center" name="txtCostoRFE_ECO7" id="txtCostoRFE_ECO7"/>
                            </td>
                            <td  height="10" style="text-align: center">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbCumplimientoRFE_ECO7' name="cmbCumplimientoRFE_ECO7" onchange="activarDesactivarArchivoEcoefiencia(this.value, this.name)">
                                    <option value="-1">SELECCIONE</option>
                                    <option value="false">NO</option>
                                    <option value="true">SI</option>
                                </select>
                            </td>
                            <td  height="10" id="archivos7">
                                <input type="file" class="txtArchivo" id="archivoInspeccion_ECO7" accept=".pdf,.jpg" onchange="transformFileToBase64Ecoeficiencia(this.id)">  
                                <input type="text" class="txtArchivo" id="nombreArchivoInspeccion_ECO7" hidden="true" disabled="true">
                                <input type="checkbox" id="flagModificoArchivo_ECO7" hidden="true" disabled="true" value="false">
                            </td>
                            <th id="verArchivo7">
                                <a target="_blank" id="visualizarArchivo7" title="ABRIR EVIDENCIA"></a>
                            </th>
                        </tr>
                        <tr>
                            <td style="display: none;">
                                <input type="text" id="idCorrDetalleFicha8"/>
                            </td>
                            <td  >
                                <label id="lblIndicador8"></label>
                            </td>
                            <td height="5">
                                <input type="checkbox" id="chk8" value="8" onchange="activarTuplaEcoeficiencia(this.value)"/>
                            </td>
                            <td  height="18">
                                <input type="text" size="10" placeholder="0.00"  class="txtFicha" style="text-align: center" id="txtCostoTotalRFE_ECO8" name="txtCostoTotalRFE_ECO8" placeholder="0.00" class="txtFicha" style="text-align: center" />
                            </td>
                            <td  height="18">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbFlujoRFE_ECO8' name="cmbFlujoRFE_ECO8">
                                    <option value="-1">SELECCIONE</option>
                                </select>
                            </td>
                            <td  height="10">
                                <input type="text" size="10" placeholder="0.00" class="txtFicha" style="text-align: center" name="txtCostoRFE_ECO8" id="txtCostoRFE_ECO8"/>
                            </td>
                            <td  height="10" style="text-align: center">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbCumplimientoRFE_ECO8' name="cmbCumplimientoRFE_ECO8" onchange="activarDesactivarArchivoEcoefiencia(this.value, this.name)">
                                    <option value="-1">SELECCIONE</option><option value="false">NO</option>
                                    <option value="true">SI</option>
                                </select>
                            </td>
                            <td  height="10" id="archivos8">
                                <input type="file" class="txtArchivo" id="archivoInspeccion_ECO8" accept=".pdf,.jpg" onchange="transformFileToBase64Ecoeficiencia(this.id)">                
                                <input type="text" class="txtArchivo" id="nombreArchivoInspeccion_ECO8" hidden="true" disabled="true">
                                <input type="checkbox" id="flagModificoArchivo_ECO8" hidden="true" disabled="true" value="false">
                            </td>
                            <th id="verArchivo8">
                                <a target="_blank" id="visualizarArchivo8" title="ABRIR EVIDENCIA"></a>
                            </th>
                        </tr>
                        <tr>
                            <td style="display: none;">
                                <input type="text" id="idCorrDetalleFicha9"/>
                            </td>
                            <td  >
                                <label id="lblIndicador9"></label>
                            </td>
                            <td height="5">
                                <input type="checkbox" id="chk9" value="9" onchange="activarTuplaEcoeficiencia(this.value)"/>
                            </td>
                            <td  height="18">
                                <input type="text" size="10" placeholder="0.00"  class="txtFicha" style="text-align: center" id="txtCostoTotalRFE_ECO9" name="txtCostoTotalRFE_ECO9" placeholder="0.00" class="txtFicha" style="text-align: center" />
                            </td>
                            <td  height="18">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbFlujoRFE_ECO9' name="cmbFlujoRFE_ECO9">
                                    <option value="-1">SELECCIONE</option>
                                </select>
                            </td>
                            <td  height="10">
                                <input type="text" size="10" placeholder="0.00" class="txtFicha" style="text-align: center" name="txtCostoRFE_ECO9" id="txtCostoRFE_ECO9"/>
                            </td>
                            <td  height="10" style="text-align: center">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbCumplimientoRFE_ECO9' name="cmbCumplimientoRFE_ECO9" onchange="activarDesactivarArchivoEcoefiencia(this.value, this.name)">
                                    <option value="-1">SELECCIONE</option>
                                    <option value="false">NO</option>
                                    <option value="true">SI</option>
                                </select>
                            </td>
                            <td  height="10" id="archivos9">
                                <input type="file" class="txtArchivo" id="archivoInspeccion_ECO9" accept=".pdf,.jpg" onchange="transformFileToBase64Ecoeficiencia(this.id)">                      
                                <input type="text" class="txtArchivo" id="nombreArchivoInspeccion_ECO9" hidden="true" disabled="true">
                                <input type="checkbox" id="flagModificoArchivo_ECO9" hidden="true" disabled="true" value="false">
                            </td>
                            <th id="verArchivo9">
                                <a target="_blank" id="visualizarArchivo9" title="ABRIR EVIDENCIA"></a>
                            </th>
                        </tr>
                        <tr>
                            <td style="display: none;">
                                <input type="text" id="idCorrDetalleFicha10"/>
                            </td>
                            <td  >
                                <label id="lblIndicador10"></label>
                            </td>
                            <td height="5">
                                <input type="checkbox" id="chk10" value="10" onchange="activarTuplaEcoeficiencia(this.value)"/>
                            </td>
                            <td  height="18">
                                <input type="text" size="10" placeholder="0.00"  class="txtFicha" style="text-align: center" id="txtCostoTotalRFE_ECO10" name="txtCostoTotalRFE_ECO10" placeholder="0.00" class="txtFicha" style="text-align: center" />
                            </td>
                            <td  height="18">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbFlujoRFE_ECO10' name="cmbFlujoRFE_ECO10">
                                    <option value="-1">SELECCIONE</option>
                                </select>
                            </td>
                            <td  height="10">
                                <input type="text" size="10" placeholder="0.00" class="txtFicha" style="text-align: center" name="txtCostoRFE_ECO10" id="txtCostoRFE_ECO10"/>
                            </td>
                            <td  height="10" style="text-align: center">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbCumplimientoRFE_ECO10' name="cmbCumplimientoRFE_ECO10" onchange="activarDesactivarArchivoEcoefiencia(this.value, this.name)">
                                    <option value="-1">SELECCIONE</option>
                                    <option value="false">NO</option>
                                    <option value="true">SI</option>
                                </select>
                            </td>
                            <td  height="10" id="archivos10">
                                <input type="file" class="txtArchivo" id="archivoInspeccion_ECO10" accept=".pdf,.jpg" onchange="transformFileToBase64Ecoeficiencia(this.id)">                   
                                <input type="text" class="txtArchivo" id="nombreArchivoInspeccion_ECO10" hidden="true" disabled="true">
                                <input type="checkbox" id="flagModificoArchivo_ECO10" hidden="true" disabled="true" value="false">
                            </td>
                            <th id="verArchivo10">
                                <a target="_blank" id="visualizarArchivo10" title="ABRIR EVIDENCIA"></a>
                            </th>
                        </tr>
                        <tr>
                            <td style="display: none;">
                                <input type="text" id="idCorrDetalleFicha11"/>
                            </td>
                            <td  >
                                <label id="lblIndicador11"></label>
                            </td>
                            <td height="5">
                                <input type="checkbox" id="chk11" value="11" onchange="activarTuplaEcoeficiencia(this.value)"/>
                            </td>
                            <td  height="18">
                                <input type="text" size="10" placeholder="0.00"  class="txtFicha" style="text-align: center" id="txtCostoTotalRFE_ECO11" name="txtCostoTotalRFE_ECO11" placeholder="0.00" class="txtFicha" style="text-align: center" />
                            </td>
                            <td  height="18">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbFlujoRFE_ECO11' name="cmbFlujoRFE_ECO11">
                                    <option value="-1">SELECCIONE</option>
                                </select>
                            </td>
                            <td  height="10">
                                <input type="text" size="10" placeholder="0.00" class="txtFicha" style="text-align: center" name="txtCostoRFE_ECO11" id="txtCostoRFE_ECO11"/>
                            </td>
                            <td  height="10" style="text-align: center">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbCumplimientoRFE_ECO11' name="cmbCumplimientoRFE_ECO11" onchange="activarDesactivarArchivoEcoefiencia(this.value, this.name)">
                                    <option value="-1">SELECCIONE</option>
                                    <option value="false">NO</option>
                                    <option value="true">SI</option>
                                </select>
                            </td>
                            <td  height="10" id="archivos11">
                                <input type="file" class="txtArchivo" id="archivoInspeccion_ECO11" accept=".pdf,.jpg" onchange="transformFileToBase64Ecoeficiencia(this.id)">                  
                                <input type="text" class="txtArchivo" id="nombreArchivoInspeccion_ECO11" hidden="true" disabled="true">
                                <input type="checkbox" id="flagModificoArchivo_ECO11" hidden="true" disabled="true" value="false">
                            </td>
                            <th id="verArchivo11">
                                <a target="_blank" id="visualizarArchivo11" title="ABRIR EVIDENCIA"></a>
                            </th>
                        </tr>
                        <tr>
                            <td style="display: none;">
                                <input type="text" id="idCorrDetalleFicha12"/>
                            </td>
                            <td  >
                                <label id="lblIndicador12"></label>
                            </td>
                            <td height="5">
                                <input type="checkbox" id="chk12" value="12" onchange="activarTuplaEcoeficiencia(this.value)"/>
                            </td>
                            <td  height="18">
                                <input type="text" size="10" placeholder="0.00"  class="txtFicha" style="text-align: center" id="txtCostoTotalRFE_ECO12" name="txtCostoTotalRFE_ECO12" placeholder="0.00" class="txtFicha" style="text-align: center" />
                            </td>
                            <td  height="18">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbFlujoRFE_ECO12' name="cmbFlujoRFE_ECO12">
                                    <option value="-1">SELECCIONE</option>
                                </select>
                            </td>
                            <td  height="10">
                                <input type="text" size="10" placeholder="0.00" class="txtFicha" style="text-align: center" name="txtCostoRFE_ECO12" id="txtCostoRFE_ECO12"/>
                            </td>
                            <td  height="10" style="text-align: center">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbCumplimientoRFE_ECO12' name="cmbCumplimientoRFE_ECO12" onchange="activarDesactivarArchivoEcoefiencia(this.value, this.name)">
                                    <option value="-1">SELECCIONE</option>
                                    <option value="false">NO</option>
                                    <option value="true">SI</option>
                                </select>
                            </td>
                            <td  height="10" id="archivos12">
                                <input type="file" class="txtArchivo" id="archivoInspeccion_ECO12" accept=".pdf,.jpg" onchange="transformFileToBase64Ecoeficiencia(this.id)">             
                                <input type="text" class="txtArchivo" id="nombreArchivoInspeccion_ECO12" hidden="true" disabled="true">
                                <input type="checkbox" id="flagModificoArchivo_ECO12" hidden="true" disabled="true" value="false">
                            </td>
                            <th id="verArchivo12">
                                <a target="_blank" id="visualizarArchivo12" title="ABRIR EVIDENCIA"></a>
                            </th>
                        </tr>
                        <tr>
                            <td style="display: none;">
                                <input type="text" id="idCorrDetalleFicha13"/>
                            </td>
                            <td  >
                                <label id="lblIndicador13"></label>
                            </td>
                            <td height="5">
                                <input type="checkbox" id="chk13" value="13" onchange="activarTuplaEcoeficiencia(this.value)"/>
                            </td>
                            <td  height="18">
                                <input type="text" size="10" placeholder="0.00"  class="txtFicha" style="text-align: center" id="txtCostoTotalRFE_ECO13" name="txtCostoTotalRFE_ECO13" placeholder="0.00" class="txtFicha" style="text-align: center" />
                            </td>
                            <td  height="18">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbFlujoRFE_ECO13' name="cmbFlujoRFE_ECO13">
                                    <option value="-1">SELECCIONE</option>
                                </select>
                            </td>
                            <td  height="10">
                                <input type="text" size="10" placeholder="0.00" class="txtFicha" style="text-align: center" name="txtCostoRFE_ECO13" id="txtCostoRFE_ECO13"/>
                            </td>
                            <td  height="10" style="text-align: center">
                                <select class="cmbFicha comboEcoeficiencia" id='cmbCumplimientoRFE_ECO13' name="cmbCumplimientoRFE_ECO13" onchange="activarDesactivarArchivoEcoefiencia(this.value, this.name)">
                                    <option value="-1">SELECCIONE</option><option value="false">NO</option>
                                    <option value="true">SI</option>
                                </select>
                            </td>
                            <td  height="10" id="archivos13">
                                <input type="file" class="txtArchivo" id="archivoInspeccion_ECO13" accept=".pdf,.jpg" onchange="transformFileToBase64Ecoeficiencia(this.id)">                   
                                <input type="text" class="txtArchivo" id="nombreArchivoInspeccion_ECO13" hidden="true" disabled="true">
                                <input type="checkbox" id="flagModificoArchivo_ECO13" hidden="true" disabled="true" value="false">
                            </td>
                            <th id="verArchivo13">
                                <a target="_blank" id="visualizarArchivo13" title="ABRIR EVIDENCIA"></a>
                            </th>
                        </tr>
                    </tbody>
                </table>
            </div>
            <div>
                <br>
                <button type="button" id="btnNuevoRFE_ECO" name="btnNuevoRFE_ECO">NUEVO</button>   
                <button type="button" id="btnRegistrarFichaRFE_ECO" name="btnRegistrarFichaRFE_ECO">GUARDAR</button>
                <button type="button" id="btnImprimirRFE_ECO" name="btnImprimirRFE_ECO">IMPRIMIR</button>           
            </div>

            <div id="dialog-ConfirmarRegistrarFichaRFE_ECO">
            </div>
            <input type="number" class="txtHidCorrFichaEcoeficienciaRFE_ECO" id="txtHidCorrFichaEcoeficienciaRFE_ECO" hidden="true" disabled="true">  
            <input type="number" class="txtHidUsuarioResponsableRFE_ECO" id="txtHidUsuarioResponsableRFE_ECO" hidden="true" disabled="true">  

        </div>
    </div>
    <script type="text/javascript">
        var listaAnio = ${listaAnio};
        var listaMes = ${listaMes};
        $(document).ready(function () {
            iniciar_RegistroFichaEcoeficiencia(${flujoIncidencia}, listaAnio, listaMes,${listaUsuarios},${indicadoresEcoeficiencia});
        });
    </script>
