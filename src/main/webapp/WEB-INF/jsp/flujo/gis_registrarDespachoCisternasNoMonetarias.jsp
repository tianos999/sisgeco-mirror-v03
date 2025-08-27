<%-- 
    Document   : gis_registro_purga
    Created on : 22/08/2024, 04:48:30 PM
    Author     : EPS SEDACUSCO
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>

<div id="divPadreMED_CL" class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">DESPACHO DE CISTERNAS Y/O HIDROJETS NO MONETARIAS</p>
        <div>
            <table class="w100" cellspacing="3">
                <tr><td><hr></td></tr>
                <tr><td align="center"><div id="mensajeDCNM_GIS"><span class="lbinfo">INGRESE DATOS DEL REGISTRO</span></div></td></tr>
                <tr><td><hr></td></tr>
            </table>
        </div>
        <div>
            <div>
                <table style="width:80%;">
                    <thead>
                        <tr>
                            <th style="width: 10%"></th>
                            <th style="width: 30%"></th>
                            <th style="width: 5%"></th>
                            <th style="width: 5%"></th>
                            <th style="width: 30%"></th>
                        </tr>
                    </thead>
                    <tbody >
                        <tr>
                            <td> 
                                <label >(*)PROVINCIA </label>
                            </td>
                            <td class="tdIzq" colspan="2">
                                <input type="text"  id="txtIdProvinciaDCNM_GIS" name="txtIdProvinciaDCNM_GIS" size="5" class="tdCent textoDespCist"/>
                                <input type="text"  id="txtDesProvinciaDCNM_GIS" name="txtDesProvinciaDCNM_GIS" size="20" readonly class="w60 textoDespCist" />
                            </td>
                            <td> 
                                <label >(*)DISTRITO</label><br/>
                            </td>
                            <td>
                                <input type="text"  id="txtIdDistritoDCNM_GIS" name="txtIdDistritoDCNM_GIS" size="5" class="tdCent textoDespCist"/>
                                <input type="text"  id="txtDesDistritoDCNM_GIS" name="txtDesDistritoDCNM_GIS" class="w70 textoDespCist" readonly/>
                            </td>
                        </tr>
                        <tr>
                            <td> 
                                <label >(*)PERIODO </label>
                            </td>
                            <td class="tdIzq" colspan="2" >
                                <input type="text"  id="txtIdAnioDCNM_GIS" name="txtIdAnioDCNM_GIS" size="5" class="tdCent textoDespCist"/>
                                <input type="text"  id="txtDescAnioDCNM_GIS" name="txtDescAnioDCNM_GIS" size="10" readonly class="w60 tdCent textoDespCist"/>
                            </td>
                            <td> 
                                <label >(*)FECHA </label><br/> 
                            </td>
                            <td>
                                <input type="text" id="txtFechaDCNM_GIS" class="w92 tdCent textoDespCist" name="txtFechaDCNM_GIS" readonly="" >
                            </td>
                        </tr>
                        <tr>
                            <td> 
                                <label >(*)TIPO VEHICULO</label><br/>
                            </td>
                            <td>
                                <input type="text"  id="txtIdTipoVehiculoDCNM_GIS" name="txtIdTipoVehiculoDCNM_GIS" size="5" class="tdCent textoDespCist"/>
                                <input type="text"  id="txtDesTipoVehiculoDCNM_GIS" name="txtDesTipoVehiculoDCNM_GIS" class="w70 textoDespCist" readonly/>
                            </td>
                            <td></td>
                            <td> 
                                <label >(*)PLACA DEL VEHICULO </label><br/> 
                            </td>
                            <td>
                                <input type="text"  id="txtPlacaVehiculoDCNM_GIS" name="txtPlacaVehiculoDCNM_GIS" class="w92 textoDespCist textUpper"/>
                            </td>
                        </tr>
                        <tr>
                            <td> 
                                <label >(*)CAPACIDAD DE ALMACENAMIENTO </label><br/> 
                            </td>
                            <td class="tdIzq">
                                <input type="text"  id="txtCapacidadAlmacenamientoDCNM_GIS" name="txtCapacidadAlmacenamientoDCNM_GIS" class="w92 tdCent textoDespCist"  onkeydown="return permiteOnkeyDown(event, 'num');"/>
                            </td>
                            <td>mm</td>
                            <td> 
                                <label >(*)VOLUMEN DESPACHADO</label><br/> 
                            </td>
                            <td>
                                <input type="text"  id="txtVolumenDespachadoDCNM_GIS" name="txtVolumenDespachadoDCNM_GIS" class="w92 tdCent textoDespCist"  onkeydown="return permiteOnkeyDown(event, 'num');" /> 
                            </td>
                            <td>m3</td>
                        </tr>
                        <tr>
                            <td> 
                                <label >(*)SURTIDOR </label><br/> 
                            </td>
                            <td>
                                <input type="text"  id="txtSurtidorDCNM_GIS" name="txtSurtidorDCNM_GIS" class="w92 tdCent textoDespCist textUpper"/>
                            </td>
                            <td></td>
                            <td> 
                                <label >(*)LUGAR DE DESTINO </label><br/> 
                            </td>
                            <td>
                                <input type="text"  id="txtDestinoDCNM_GIS" name="txtDestinoDCNM_GIS" class="w92 tdCent textoDespCist textUpper"/>
                            </td>
                        </tr>
                        <tr>
                            <td> 
                                <label >(*)LECTURA INICIAL </label><br/> 
                            </td>
                            <td>
                                <input type="text"  id="txtLecturaInicialDCNM_GIS" name="txtLecturaInicialDCNM_GIS" class="w92 tdCent textoDespCist"  onkeydown="return permiteOnkeyDown(event, 'num');"/>
                            </td>
                            <td>m3</td>
                            <td> 
                                <label >(*)LECTURA FINAL </label><br/> 
                            </td>
                            <td>
                                <input type="text"  id="txtLecturaFinalDCNM_GIS" name="txtLecturaFinalDCNM_GIS" class="w92 tdCent textoDespCist" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                            </td>
                            <td>m3</td>
                        </tr>    
                        <tr>

                        </tr>
                        <tr>
                            <td>
                                <label >OBSERVACIÓN</label><br/> 
                            </td>
                            <td colspan="5">
                                <textarea id="txtObservacionDCNM_GIS" name="txtObservacionDCNM_GIS" rows="2" cols="20" class="w90 textoDespCist textUpper" onkeydown="return permiteOnkeyDown(event, 'all');"></textarea>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br>
            <div>
                <br>
                <button type="button" id="btnNuevoDCNM_GIS" name="btnNuevoDCNM_GIS">NUEVO</button>   
                <button type="button" id="btnRegistrarDCNM_GIS" name="btnRegistrarDCNM_GIS">GUARDAR</button>
            </div>

            <div id="dialog-ConfirmarRegistrarDespachoCisternaHidrojetNoMonetarioDCNM_GIS">
            </div>
            <input type="number" class="txtHidCorrFichaEcoeficienciaDCNM_GIS" id="txtHidCorrFichaEcoeficienciaDCNM_GIS" hidden="true" disabled="true">  

        </div>
    </div>




    <script type="text/javascript">
        iniciarRegistroDespachoCisternaHidrojetNoMonetario(${listaProvincias},${usuarioProvincia},${usuarioDistrito},${listaAnio},${listaTipoVehiculo});
    </script>

