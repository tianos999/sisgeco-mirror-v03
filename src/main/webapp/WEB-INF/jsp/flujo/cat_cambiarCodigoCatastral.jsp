<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<div id="divCambiarCodCatrastralCCC_Cat">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CAMBIO DE C&Oacute;DIGO CATASTRAL</p>
            <p></p>
            <hr><div id="msjCambiarCodigoCatastral" class="mensaje" ><span class="lbinfo">COMPLETE LA INFORMACI&Oacute;N CATASTRAL PARA BUSCAR PREDIOS</span></div><hr>
            <br />
            <table width="100%" align="center" cellspacing="5">
                <caption > <div align="left"><b>OPCIONES DE B&Uacute;SQUEDA</b></div><hr></caption>              
                <tr>
                    <td align="center"><label for="txtProvinciaRP_Cat">(*)PROVINCIA</label></td>
                    <td align="center"><label for="txtDistritoRP_Cat">(*)DISTRITO</label></td>
                    <td align="center"><label for="txtSectorCCC_Cat">SECTOR</label></td>
                    <td align="center"><label for="txtManzanaCCC_Cat">MANZANA</label></td>
                    <td align="center"><label for="txtLoteCCC_Cat">LOTE</label></td>
                    <td align="center"><label for="txtSubLoteCCC_Cat">SUBLOTE</label></td>
                    <td rowspan="2" align="center" valign="middle" ><br /><button id="btnBuscarCCC_Cat" name="btnBuscarCCC_Cat" title="BUSCAR PREDIOS" >Buscar</button><button id="btnReiniciarCCC_Cat" name="btnReiniciarCCC_Cat" title="REINICIAR" >REINICIAR</button></td>
                </tr>
                <tr>
                    <td align="center"><input type="text" id="txtProvinciaCCC_Cat" name="txtProvinciaCCC_Cat" size="7" maxlength="3" class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num_car')"/><input type="text" id="txtProvinciaCCC_Cat2" class="w70" name="txtProvinciaCCC_Cat2" disabled/></td>
                    <td align="center"><input type="text" id="txtDistritoCCC_Cat" name="txtDistritoCCC_Cat"  size="7" maxlength="3" onkeypress="return (event, 'num_car')" class="tdCent "/><input type="text" id="txtDistritoCCC_Cat2" class="w70" name="txtDistritoCCC_Cat2" disabled/></td>
                    <td align="center"><input type="text" id="txtSectorCCC_Cat" name="txtSectorCCC_Cat" size="7" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent basicoRP "/>  <input type="text" id="txtSectorCCC_Cat2" class="w70" name="txtSectorCCC_Cat2" disabled/></td>
                    <td align="center"><input type="text" id="txtManzanaCCC_Cat" name="txtManzanaCCC_Cat" size="7" maxlength="5" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent basicoRP"/> <input type="text" id="txtManzanaCCC_Cat2" class="w70" name="txtManzanaCCC_Cat2" disabled/></td>
                    <td align="center"><input type="text" id="txtLoteCCC_Cat" name="txtLoteCCC_Cat" size="7" maxlength="5" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent basicoRP autocomp ui-autocomplete-input"/> </td>
                    <td align="center"><input type="text" id="txtSubLoteCCC_Cat" name="txtSubLoteCCC_Cat" size="7" maxlength="5" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent basicoRP autocomp ui-autocomplete-input"/> </td>
                </tr>
            </table>
            <table border="0" width="100%" align="center" id="loading_suministros">
                <thead>
                    <tr>
                        <th width="100%" align="center"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td align="center">
                            <div id="mensaje_encontrados" class="lbinfo2"></div>
                            <div id="div_tablaSuministro"></div>
                        </td>
                    </tr>
                </tbody>
            </table>
            <br/>
            <div align="left"><b>OPCIONES DE CAMBIO CATASTRAL</b></div><hr>
            <table  width="90%" >
                <thead>
                    <tr>
                        <th width="10%"><input type="hidden" id="hdd_num_inscripcion" name="hdd_num_inscripcion" ></th>
                        <th width="35%"></th>
                        <th width="10%"></th>
                        <th width="35%"></th>
                    </tr>
                </thead>
                <tbody>

                    <tr>
                        <td colspan="2" align="center" >
                            <input type="radio" name="radiotipoCCC_Cat" value="INDIVIDUAL" id="radIndividualCCC_Cat" /><label for="radIndividualCCC_Cat" >INDIVIDUAL</label>
                            <input type="radio" name="radiotipoCCC_Cat" value="MASIVA" id="radMasivaCCC_Cat" /><label for="radMasivaCCC_Cat"> MASIVA</label>
                        </td>
                        <td></td>
                        <td></td>
                    </tr>
                    <tr>
                        <td>(*)PROVINCIA:</td>
                        <td>
                            <input type="text"  id="txtIdProvinciaNueCCC_Cat" class="w15 tdCent autocomp ui-autocomplete-input" name="txtIdProvinciaNueCCC_Cat"/>
                            <input type="text" id="txtDescProvinciaNueCCC_Cat"  disabled class="w65" />
                        </td>
                        <td><label for="">(*)MANZANA:</label></td>
                        <td>
                            <input type="text"  id="txtIdManzanaNueCCC_Cat" name="txtIdManzanaNueCCC_Cat "  maxlength="5"  class="w15 tdCent textUpper autocomp ui-autocomplete-input"  onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                            <input type="text"  id="txtDescManzanaNueCCC_Cat" name="txtDescManzanaNueCCC_Cat" class="w65 autocomp ui-autocomplete-input " disabled />

                        </td>
                    </tr>
                    <tr>
                        <td>(*)DISTRITO:</td>
                        <td>
                            <input type="text"  id="txtIdDistritoNueCCC_Cat"  name="txtIdDistritoNueCCC_Cat" class="w15 tdCent autocomp ui-autocomplete-input"/>
                            <input type="text" id="txtDescDistritoNueCCC_Cat"  disabled  class="w65 autocomp ui-autocomplete-input"/></td>
                        <td><label for="">(*)LOTE :</label></td>
                        <td>
                            <input type="text" id="txtLoteNueCCC_Cat" name="txtLoteNueCCC_Cat" maxlength="5"  class="w15 tdCent autocomp ui-autocomplete-input" onkeypress="return permite(event, 'num')"/>
                        </td>
                    </tr>
                    <tr>
                        <td><label for="txtIdZonaDatSumRUF_Cat">(*)SECTOR:  </label></td>
                        <td>
                            <input type="text"  id="txtIdSectorNueCCC_Cat" name="txtIdSectorNueCCC_Cat"  maxlength="5"  class="w15 tdCent textUpper autocomp ui-autocomplete-input" onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                            <input type="text"  id="txtDescSectorNueCCC_Cat" name="txtDescSectorNueCCC_Cat"  class="w65 autocomp ui-autocomplete-input" disabled />
                        </td>
                        <td><label for="">(*)SUBLOTE :</label></td>
                        <td>
                            <input type="text" id="txtSubLoteNueCCC_Cat" name="txtSubLoteNueCCC_Cat" maxlength="5"  class="w15 tdCent autocomp ui-autocomplete-input" onkeypress="return permite(event, 'num')"/>
                        </td>
                    </tr>

                </tbody>
            </table>
            <br/>
            <br/>
            <br/>
            <div align="left"><b>SUSTENTO DE CAMBIO</b></div><hr>
            <table width="90%">
                <thead>
                    <tr>
                        <th width="20%"></th>
                        <th width="30%"></th>
                        <th width="20%"></th>
                        <th width="30%"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td><label for="">(*)N&deg; DE DOCUMENTO:</label></td>
                        <td class="tdIzq">
                            <input class="w95 tdCent" type="text" id="txtNroDocCambioCCC_Cat" name="txtNroDocCambioCCC_Cat" maxlength="30"  />
                            <input type="hidden" id="txtNroDocCambioHidenCCC_Cat" name="txtNroDocCambioHidenCCC_Cat" maxlength="30"  />

                        </td>
                        <td align="center">
                            <!--<button class="w100" type="button" id="btnImprimirDocumento_CCC" >IMPRIMIR DOC.</button>-->
                        </td>
                        <td></td>
                    </tr>
                    <tr>
                        <td><label for="">(*)FECHA DE CAMBIO:</label></td>
                        <td>
                            <input class="w95 tdCent autocomp ui-autocomplete-input" type="text" id="txtFechaCambioCCC_Cat" name="txtFechaCambioCCC_Cat" maxlength="2"  disabled/>
                        </td>
                        <td></td>
                        <td></td>
                    </tr>
                    <tr>
                        <td style="float: left;padding-top:6px " ><label style="float: left" for="">(*)MOTIVO DE CAMBIO:</label></td>

                        <td colspan="3">
                            <div align="left"><textarea id="txtMotivoCambioCCC_Cat" name="txtMotivoCambioCCC_Cat" maxlength="100" style="width: 90%;height:95px  ;text-transform: uppercase" onkeypress="return permite(event, 'num_car')"></textarea></div>
                        </td>

                    </tr>
                </tbody>
            </table>
<!--            </td>
            </tr>
            <tr><td></td></tr> -->
            <br/>
            <div colspan="2" align="center">
                    <button type="button" id="btnNuevoCambiarCodigoCCC_Cat" name="btnNuevoCambiarCodigoCCC_Cat">NUEVO</button>
                    <button type="button" id="btnCambiarCodigoCCC_Cat" name="btnCambiarCodigoCCC_Cat" title="Actualizar Datos">Actualizar C&oacute;digo</button>
                    <button type="button" id="btnImprimirReporte_CCC" >IMPRIMIR REPORTE</button>
                    <button type="button" id="btnCancelarCCC_Cat" title="CANCELAR">CERRAR</button>
                    <input type="hidden" id="idFlujoCCC_Cat" value="${flowExecutionUrl}" />
                    <input type="hidden" id="txtHPredioSelCCC_Cat" name="txtHPredioSelCCC_Cat" />
<!--                </td></tr>
            </table>-->
            </div>
        </div>
    </div>
</div>
<div id="dialog-ActualizarCC" title="MENSAJE DE CONFIRMACI&Oacute;N">
    <p></p><div id="id_dialog_confirmacion" style="text-transform: uppercase;text-align: center;font-weight: bold;font-size: 9px"></div>
</div>

<div id="dialog-ListadoErroresCC" title="Lista de suministros que no se pudieron actualizar">
    <form id="formRep_Sum_CCC" action="seguridadComercial/GenerarRep_Sumin_CCC.htm" method="post" >
        <div id="id_Tabla_erroresCCC"></div>
        <input type="hidden" name="afectadosCCC" id="afectadosCCC" />
        <p  align="right" ><input type="submit" align="right" name="btnRepCCC_Cat" id="btnRepCCC_Cat" value="IMPRIMIR"/></p>
    </form>
</div>

<div id="dialog-confirmaCancelarCC" ></div>
<div id="dialog-confirmaNuevoCC" ></div>
<div id="dialog-alertaCambioCC" >
    <br/><center><b>ESTIMADO USUARIO, EL PREDIO SELECCIONADO TIENE M&Aacute;S DE UN SUMINISTRO ASIGNADO, EN CASO DE CONTINUAR, LOS CAMBIOS SE EFECTUAR&Aacute;N EN AMBOS SUMINISTROS.</b></center>
</div>

<script type="text/javascript">
    $(document).ready(function () {
        inicializar_cat_cambiarCodigoCatastral(${listaProvinciasPredio},${usuarioProvincia}, '${usuarioDistrito}', '${fechaActual.getFecha()}');
    });
</script>
