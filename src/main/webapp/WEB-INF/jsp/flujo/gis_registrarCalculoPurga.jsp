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
        <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR CALCULO POR PURGAS</p>
        <div>
            <table class="w100" cellspacing="3">
                <tr><td><hr></td></tr>
                <tr><td align="center"><div id="mensajeCP_GIS"><span class="lbinfo">INGRESE DATOS DEL REGISTRO</span></div></td></tr>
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
                                <label >PROVINCIA </label>
                            </td>
                            <td class="tdIzq" colspan="2">
                                <input type="text"  id="txtIdProvinciaCP_GIS" name="txtIdProvinciaCP_GIS" size="5" class="tdCent textoPurga"/>
                                <input type="text"  id="txtDesProvinciaCP_GIS" name="txtDesProvinciaCP_GIS" size="20" readonly class="w75 textoPurga" />
                            </td>
                            <td> 
                                <label >DISTRITO</label><br/>
                            </td>
                            <td>
                                <input type="text"  id="txtIdDistritoCP_GIS" name="txtIdDistritoCP_GIS" size="5" class="tdCent textoPurga"/>
                                <input type="text"  id="txtDesDistritoCP_GIS" name="txtDesDistritoCP_GIS" class="w70 textoPurga" readonly/>
                            </td>
                        </tr>
                        <tr>
                            <td> 
                                <label >PERIODO </label>
                            </td>
                            <td class="tdIzq" colspan="2" >
                                <input type="text"  id="txtIdAnioCP_GIS" name="txtIdAnioCP_GIS" size="5" class="tdCent textoPurga"/>
                                <input type="text"  id="txtDescAnioCP_GIS" name="txtDescAnioCP_GIS" size="10" readonly class="w75 tdCent textoPurga"/>
                            </td>
                            <td> 
                                <label >FECHA </label><br/> 
                            </td>
                            <td>
                                <input type="text" id="txtFechaCP_GIS" class="w90 tdCent textoPurga" name="txtFechaCP_GIS" readonly="" >
                            </td>
                        </tr>
                        <tr>
                            <td> 
                                <label >DIRECCIÓN </label><br/> 
                            </td>
                            <td colspan="4">
                                <input type="text"  id="txtDireccionCP_GIS" name="txtDireccionCP_GIS" class="w95 textoPurga textUpper"/>
                            </td>
                        </tr> 
                        <tr>
                            <td> 
                                <label >TIPO DE TRABAJO </label><br/> 
                            </td>
                            <td class="tdIzq" colspan="2">
                                <input type="text"  id="txtIdTipoTrabajoCP_GIS" name="txtIdTipoTrabajoCP_GIS" size="5" class="tdCent textoPurga"/>
                                <input type="text"  id="txtDescTipoTrabajoCP_GIS" name="txtDescTipoTrabajoCP_GIS" size="10" readonly class="w75 tdCent textoPurga"/>
                            </td>
                        </tr>
                        <tr>
                            <td> 
                                <label >LATITUD </label><br/> 
                            </td>
                            <td colspan="2">
                                <input type="text"  id="txtLatitudCP_GIS" name="txtLatitudCP_GIS" placeholder="-0.00000" class="w90 textoPurga" />
                            </td>
                            <td> 
                                <label >LONGITUD </label><br/> 
                            </td>
                            <td>
                                <input type="text"  id="txtLongitudCP_GIS" name="txtLongitudCP_GIS" placeholder="-0.00000" class="w90 textoPurga"/>
                            </td>
                        </tr> 
                        <tr>
                            <td> 
                                <label >DIAMETRO DE ORIFICIO GCI </label><br/> 
                            </td>
                            <td>
                                <input type="text"  id="txtDiametroOrificioCP_GIS" name="txtDiametroOrificioCP_GIS" class="w95 tdCent textoPurga" onkeypress ="limpiarCamposParaCalcular(this.name);" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                            </td>
                            <td>mm</td>
                            <td> 
                                <label >PRESION </label><br/> 
                            </td>
                            <td>
                                <input type="text"  id="txtPresionCP_GIS" name="txtPresionCP_GIS" class="w80 tdCent textoPurga" onkeypress ="limpiarCamposParaCalcular(this.name);" onkeydown="return permiteOnkeyDown(event, 'num');"/>mca
                            </td>
                        </tr> 
                        <tr>
                            <td> 
                                <label >HORA DE INICIO </label><br/> 
                            </td>
                            <td>
                                <input type="text"  id="txtHoraInicioCP_GIS" name="txtHoraInicioCP_GIS" class="w95 tdCent textoPurga" placeholder="00:00:00" onkeypress ="limpiarCamposParaCalcular(this.name);"/>
                            </td>
                            <td></td>
                            <td> 
                                <label >HORA FIN  </label><br/> 
                            </td>
                            <td>
                                <input type="text"  id="txtHoraFinCP_GIS" name="txtHoraFinCP_GIS" class="w90 tdCent textoPurga"  onblur="calcularDatosRCP();" placeholder="00:00:00" onkeypress ="limpiarCamposParaCalcular(this.name);"/>
                            </td>
                        </tr>
                        <tr>
                            <td> 
                                <label >TIEMPO DE PURGA </label><br/> 
                            </td>
                            <td>
                                <input type="text"  id="txtTiempoPurgaCP_GIS" name="txtTiempoPurgaCP_GIS" size="10" readonly class="w95 tdCent textoPurga"/> 
                            </td>
                            <td>Min</td>
                            <td colspan="2">
                                 <center><button type="button" id="btnCalcularCP_GIS" name="btnCalcularCP_GIS">CALCULAR</button>  </center> 
                            </td>
                          </tr>    
                         <tr>
                        <td> 
                            <label >CAUDAL</label><br/> 
                        </td>
                        <td>
                            <input type="text"  id="txtCaudalCP_GIS" name="txtCaudalCP_GIS" class="w95 tdCent textoPurga" readonly onkeydown="return permiteOnkeyDown(event, 'num');" /> 
                        </td>
                        <td>m3/S</td>
                        <td> 
                            <label >VOLUMEN</label><br/> 
                        </td>
                        <td>
                            <input type="text"  id="txtVolumenCP_GIS" name="txtVolumenCP_GIS" class="w85 tdCent textoPurga" readonly onkeydown="return permiteOnkeyDown(event, 'num');" /> m3
                        </td>
                    </tr>
                    <tr>
                        <td>
                            <label >OBSERVACIÓN</label><br/> 
                        </td>
                        <td colspan="4">
                            <textarea id="txtObservacionCP_GIS" name="txtObservacionCP_GIS" rows="2" cols="20" class="w95 textoPurga textUpper" onkeydown="return permiteOnkeyDown(event, 'all');"></textarea>
                        </td>
                    </tr>
                    </tbody>
                </table>
            </div>
            <br>
            <div>
                <br>
                <button type="button" id="btnNuevoCP_GIS" name="btnNuevoCP_GIS">NUEVO</button>   
                <button type="button" id="btnRegistrarCP_GIS" name="btnRegistrarCP_GIS">GUARDAR</button>
            </div>

            <div id="dialog-ConfirmarRegistrarCalculoPurgaCP_GIS">
            </div>
            <input type="number" class="txtHidCorrFichaEcoeficienciaCP_GIS" id="txtHidCorrFichaEcoeficienciaCP_GIS" hidden="true" disabled="true">  

        </div>
    </div>




    <script type="text/javascript">
        console.log(${listaTipoTrabajo});
        iniciarRegistroCalculoPurga(${listaProvincias},${usuarioProvincia},${usuarioDistrito},${listaAnio},${listaTipoTrabajo});
    </script>

