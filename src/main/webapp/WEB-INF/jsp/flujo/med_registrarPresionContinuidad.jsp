<%-- 
    Document   : med_registrarPresionContinuidad
    Created on : 20/10/2020, 11:36:13 AM
    Author     : EYLER CRUZ
--%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>

<div id="divInformeTecnicoOperacionalOPE">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO DE PRESIÓN Y CONTINUIDAD</p>
            <table border="0" width="75%" cellspacing="5"  align="center">
                <thead>
                    <tr>
                        <th width="7%"></th><th width="5%"></th><th width="20%"></th><th width="1%"></th><th width="7%"></th><th width="5%"></th><th width="20%"><th width="1%"></th></th><th width="7%"></th><th width="5%"></th><th width="20%"></th></th><th width="10%"></th>
                    </tr>
                </thead>
                <tbody> 
                    <tr >
                        <td><label for="txtIdProvinciaPC_MED">PROVINCIA</label></td>                        
                        <td><input type="text" id="txtIdProvinciaPC_MED" name="txtIdProvinciaPC_MED" maxlength="4"  class="textUpper w100 tdCent txtLabelPC_MED" tabindex="1"/></td>    
                        <td><input type="text" id="txtDescProvinciaPC_MED" name="txtDescProvinciaPC_MED"  maxlength="8" readonly class="textUpper w100 txtLabelPC_MED" /></td> 
                        <td></td>
                        <td><label for="txtIdDistritoPC_MED">DISTRITO</label></td>
                        <td><input type="text" id="txtIdDistritoPC_MED" name="txtIdDistritoPC_MED"  maxlength="4"  class="textUpper w100 tdCent txtLabelPC_MED" tabindex="2" /></td>    
                        <td><input type="text" id="txtDescDistritoPC_MED" name="txtDescDistritoPC_MED" maxlength="10" readonly=""  class="textUpper w100 txtLabelPC_MED"/></td>
                        <td></td>    
                        <td><label for="txtIdZonaPC_MED">ZONA</label></td>
                        <td><input type="text"   id="txtNumTipoZonaPC_MED" name="txtNumTipoZonaPC_MED"class="textUpper w100 tdCent txtLabelPC_MED" tabindex="2"    onkeydown="return permiteOnkeyDown(event, 'num');"  />   </td>    
                        <td><input type="text"  id="txtDescZonaPC_MED" name="txtDescZonaPC_MED" class="textUpper w100 txtLabelPC_MED"  maxlength="8" readonly  /></td>   
                    
                        <td>
                          <button type="button" id="btnBuscarPC_MED" name="btnBuscarPC_MED">BUSCAR</button> 
                        </td>
                    </tr>
                </tbody>
            </table>
            <br/>
            <hr>
            <div id="mensaPC_MED" class="mensaje "><span class="lbinfo">Ingrese n&uacute;mero de suministro</span></div><hr>
            
            <div id="listaSuministros_PC_Med" class="w100">           
                <table>
                    <tr><td><span class="lbinfo">(*) SOLO SE MUESTRAN SUMINISTROS DE ACUERDO A LA PROVINCIA, DISTRITO Y ZONA SELECCIONADA.</span></td></tr>
                    <tr>
                        <td><table id="listSuministroPC_Med"></table><div id="pListSuministroPC_Med"></div></td>
                    </tr>           
                </table>    
            </div>
            <div>
                <table width="70%" align="center">
                    <thead>
                        <tr><th class="w10"></th><th class="w15"><th class="w20"></th> <th class="w60"></th></th></tr> 
                    </thead>
                    <tbody>
                        <tr>
                            <td colspan="4">
                                <p></p>
                                <b> DATOS DEL SUMINISTRO</b>
                                <hr>
                                <br>
                            </td>
                        </tr>
                        <tr>
                            <td align="left">Suministro:</td>
                            <td > <input type="text"  id="txtNumSuministroPC_MED" class="txtLabel txtLabelPC_MED" align="left" disabled /></td>
                            <td align="left">Ubicación del predio:</td>
                            <td > <input type="text"  id="txtUbicacionPredioPC_MED" class="txtLabel txtLabelPC_MED" align="left" disabled /></td>
                        </tr>
                        <tr>
                            <td align="left">Categoria:</td>
                            <td > <input type="text"  id="txtCategoriaSuministroPC_MED" class="txtLabel txtLabelPC_MED" align="left" disabled /></td>
                            <td align="left">Titular del suministro:</td>
                            <td > <input type="text"  id="txtTitularSuministroPC_MED" class="txtLabel txtLabelPC_MED" align="left" disabled /></td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <div >
                <table width="70%" align="center" style="border-spacing: 0px 5px;">

                    <tbody>
                        <tr>
                            <td colspan="5">
                                <p></p>
                                <b> DATOS DE PRESIÓN Y CONTINUIDAD</b>
                                <hr>
                                <br>
                            </td>
                        </tr>
                        <tr>
                            <td><label class="w10">CONTINUIDAD HORAS</label></td>
                            <td>
                                <input id="txtContinuidadPC_MED" name="txtContinuidadPC_MED" class="w55 textUpper txtLabelPC_MED " /> 
                            </td>
                            <td><label class="w30"> PRESIÓN MCA</label></td>
                            <td>
                                <input id="txtPresionMcaPC_MED" name="txtPresionMcaPC_MED" class="w90 textUpper txtLabelPC_MED" /> 
                            </td>
                        </tr>
                        <tr>
                            <td><label class="w10">HORA TOMA LECTURA</label></td>
                            <td>
                                <input type="text" id="txtHoraLecturaPC_MED" class="w55 tdCent txtLabelPC_MED" size="12" />
                            </td>
                            <td><label class="w30">FECHA TOMA LECTURA</label></td>
                            <td>
                                <input type="text" id="txtFechaLecturaPC_MED" class="w90 tdCent txtLabelPC_MED" size="12" />
                            </td>
                        </tr>
                        <tr>        
                            <td></td>
                        </tr>
                        <tr>
                            <td></td>
                            <td align="center" colspan="2">
                                <button type="button" id="btnNuevoPC_MED" name="btnNuevoPC_MED" >NUEVO</button>
                                <button type="button" id="btnRegistrarPC_MED" name="btnRegistrarPC_MED" >REGISTRAR</button>
                            </td>
                        </tr>
                    </tbody>
                </table>

            </DIV>
            <div id="dialog-NuevoPC_MED"></div>
            <div id="dialog-guardarPC_MED"></div>
            <input type="hidden" name="txtHidIdInformeOpe" id="txtHidIdInformeOpe"/>
        </div>
    </div>

</div>
<script type="text/javascript">
    $(document).ready(function () {
        inicializar_Med_RegPresionContinuidad(${listaTipoZonaPresionContinuidad},${listaMes},${listaAnio},${listaProvinciasGenCarg},${usuarioProvincia},${usuarioDistrito});
    });
</script>
