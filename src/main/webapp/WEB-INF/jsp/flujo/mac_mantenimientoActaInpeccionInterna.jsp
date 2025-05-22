<%-- 
    Document   : Mac_actaInpeccionInterna
    Created on : 17/05/2013, 11:08:21 AM
    Author     : cesar
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div>
    <table class="w100 tdIzq">
        <tr class="tdIzq">
            <td class="w80"><input type="checkbox" id="chkFlagInsIntMAII_Mac" name="chkFlagInsIntMAII_Mac" checked="true"/>SE REALIZÓ INSPECCIÓN INTERNA.</td>
            <td class="w20">SUMINISTRO <input type="text" id="txtNumeroInscripcionMAII_Mac" disabled="" class="txtLabel w40" /></td>
            <!--<td class="w80"><input type="text" id="txtNumeroInscripcionMAII_Mac" disabled="" class="txtLabel"/></td>-->
        </tr>
    </table>   
</div>
<br/> 
<div>
    <div class="tdIzq"><span class="lblBold">NOMBRE DEL RECLAMANTE O SU REPRESENTANTE</span></div>
    <hr/>
    <table class="w100">
        <tr>
            <td>APELLIDO PATERNO</td><td><input type="text" id="txtApPaternoReclamanteMAII_Mac" disabled="" class="txtLabel" disabled=""/></td>
            <td>APELLIDO MATERNO</td><td><input type="text" id="txtApMaternoReclamanteMAII_Mac" disabled="" class="txtLabel" disabled=""/></td>
            <td>NOMBRES</td><td><input type="text" id="txtNombreReclamanteMAII_Mac" class="txtLabel" disabled=""/></td>
        </tr>
        <tr>
            <td>DOCUMENTO DE IDENTIDAD</td><td colspan="5"><input type="text" id="txtNroDocumentoReclamanteMAII_Mac" class="txtLabel" disabled="" /></td>
        </tr>
        <tr>
            <td>RAZ&Oacute;N SOCIAL</td><td colspan="5"><input type="text" size="80" id="txtRazonSocialReclamanteMAII_Mac" class="txtLabel" disabled="" /></td>
        </tr>
    </table>
</div>
<div>
    <br/>
    <div class="tdIzq"><span class="lblBold">DATOS DEL PREDIO</span></div>
    <hr/>
    <table class="w100">
        <tr>
            <td>CALLE, JIRON, AVENIDA</td><td><input type="text" size="30" id="txtUbicaPredioMAII_Mac" class="txtLabel" disabled="" /></td>
            <td>N&Uacute;MERO</td><td><input type="text" size="5" id="txtNroPredioMAII_Mac" class="txtLabel" disabled="" /></td>
            <td>MANZANA</td><td><input type="text" size="5" id="txtMzPredioMAII_Mac" class="txtLabel" disabled="" /></td>
            <td>LOTE</td><td><input type="text" size="5" id="txtLotePredioMAII_Mac" class="txtLabel" disabled="" /></td>
        </tr>
        <tr>
            <td>URBANIZACI&Oacute;N, BARRIO</td><td><input type="text" size="30" id="txtUrbBarrioPredioMAII_Mac" class="txtLabel" disabled="" /></td>
            <td>PROVINCIA</td><td colspan="2"><input type="text" size="20" id="txtProvinciaPredioMAII_Mac" class="txtLabel" disabled="" /></td>
            <td>DISTRITO</td><td colspan="2"><input type="text" size="20" id="txtDistritoPredioMAII_Mac" class="txtLabel" disabled="" /></td>
        </tr>
    </table>
</div>
<br/>
<hr/>
<div>
    <table class="w100">
        <tr>
            <td>(*)Fecha</td>
            <td>
                <input type="text" id="txtFechaMAII_Mac" name="txtFechaMAII_Mac" class="inspInternaMIIE_Mac tdCent" readonly size="12" />
            </td>
            <td>(*)Hora Inicio</td>
            <td>
                <input type="text" id="txtHoraInicioMAII_Mac" class="inspInternaMIIE_Mac tdCent" size="12" />
            </td>
            <td>(*)Hora Final</td>
            <td>
                <input type="text" id="txtHoraFinalMAII_Mac" class="inspInternaMIIE_Mac tdCent" size="12" />
            </td>
            <td>Num Acta</td>
            <td>
                <input type="text" id="txtNumActaMAII_Mac" class="inspInternaMIIE_Mac tdCent" size="12" onkeydown="return permiteOnkeyDown(event, 'num');"/>
            </td>
        </tr>
    </table>
</div>
<br/>
<div id="tabMAII_Mac" >
    <ul>
        <li><a id="t_tabMedidorMAII_Mac" href="#tabMedidorMAII_Mac">DATOS DEL MEDIDOR</a></li>       
        <li><a id="t_tabActualizacionPredioMAII_Mac" href="#tabActualizacionPredioMAII_Mac">ACTUALIZACI&Oacute;N DE PREDIO</a></li>        
        <li><a id="t_tabInspeccionInstalacionesMAII_Macc" href="#tabInspeccionInstalacionesMAII_Mac">INSPECCI&Oacute;N DE INSTALACIONES</a></li>        
        <li><a id="t_tabPersonaPresenteMAII_Macc" href="#tabPersonaPresenteMAII_Mac">PERSONA PRESENTE</a></li>        
    </ul>
    <div id="tabMedidorMAII_Mac">
        <table class="w100">
            <tr>
                <td><input type="checkbox" id="chkMedidorMAII_Mac" name="chkMedidorMAII_Mac" checked="true"/>&nbsp;N&deg; MEDIDOR</td><td><input type="text" size="20" id="txtNroMedidorMAII_Mac" class="inspInternaMIIE_Mac clInspInternaMIIE_Mac clDatosMedidorIntExt clDatosMedidorInt" maxlength="20" onkeydown="return permiteOnkeyDown(event,'num_car');"/></td>
                <td>(*)DI&Aacute;METRO</td>
                <td>
                    <input type="text" size="3" id="txtIdDiametroMedidorMAII_Mac" class="inspInternaMIIE_Mac tdCent clInspInternaMIIE_Mac clDatosMedidorIntExt clDatosMedidorInt" maxlength="5" onkeydown="return permiteOnkeyDown(event,'num');" />
                    <input type="text" size="15" id="txtDescDiametroMedidorMAII_Mac" class="inspInternaMIIE_Mac clDatosMedidorIntExt clDatosMedidorInt" readonly="" />
                </td>
                <td>(*)&Uacute;LTIMA LECTURA</td><td><input type="text" size="15" id="txtUltimaLecturaMAII_Mac" class="inspInternaMIIE_Mac clInspInternaMIIE_Mac clDatosMedidorIntExt clDatosMedidorInt" maxlength="9" onkeydown="return permiteOnkeyDown(event,'num_car');" /></td>                
            </tr>             
        </table>
        <br/>
        <table  class="w100">
            <tr>
                <td colspan="6">
                    <div class="tdIzq"><span class="lblBold">TIPOS DE UNIDADES DE USO</span> (N&uacute;mero de Conexiones Asociadas)</div>
                    <hr/>
                </td>
            </tr>
            <tr>
                <td>SOCIAL</td><td><input type="text" size="5" id="txtUUSocialMAII_Mac"  class="tdCent inspInternaMIIE_Mac" maxlength="3" onkeydown="return permiteOnkeyDown(event,'num');"/></td>
                <td>DOM&Eacute;STICO</td><td><input type="text" size="5" id="txtUUDomesticoMAII_Mac" class="tdCent inspInternaMIIE_Mac" maxlength="3" onkeydown="return permiteOnkeyDown(event,'num');"/></td>
                <td>COMERCIAL</td><td><input type="text" size="5" id="txtUUComercialMAII_Mac"  class="tdCent inspInternaMIIE_Mac" maxlength="3" onkeydown="return permiteOnkeyDown(event,'num');" /></td>   
                <td>INDUSTRIAL</td><td><input type="text" size="5" id="txtUUIndustrialMAII_Mac"  class="tdCent inspInternaMIIE_Mac" maxlength="3" onkeydown="return permiteOnkeyDown(event,'num');" /></td>   
                <td>ESTATAL</td><td><input type="text" size="5" id="txtUUEstatalMAII_Mac" class="tdCent inspInternaMIIE_Mac" maxlength="3" onkeydown="return permiteOnkeyDown(event,'num');" /></td>   
            </tr>
        </table>

    </div>
    <div id="tabActualizacionPredioMAII_Mac">
        <table class="w100">
            <tr>
                <td colspan="4">
                    <div class="tdIzq"><span class="lblBold">UBICACI&Oacute;N DEL PREDIO</span></div>
                    <hr/>
                </td>
            </tr>
            <tr>
                <td>(*)PROVINCIA</td>
                <td>
                    <input type="text"  id="txtIdProvinciaMAII_Mac"  name="txtIdProvinciaMAII_Mac" size="5" class="textUpper tdCent"/>
                    <input type="text" id="txtDescProvinciaMAII_Mac"  readonly=""/>
                </td>
                <td>(*)DISTRITO </td>
                <td>
                    <input type="text"  id="txtIdDistritoMAII_Mac"  name="txtIdDistritoMAII_Mac" size="5" class="textUpper tdCent" /> 
                    <input type="text" id="txtDescDistritoMAII_Mac" readonly="" />
                </td>
            </tr>
            <tr>
                <td>(*)ZONA </td>
                <td>
                    <input type="text"  id="txtNumZonaMAII_Mac" name="txtNumZonaMAII_Mac"  maxlength="5" size="5" class="textUpper tdCent inspInternaMIIE_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car')"  />
                    <input type="text"  id="txtTipoZonaMAII_Mac" name="txtTipoZonaMAII_Mac" readonly   size="5" class="tdCent textUpper inspInternaMIIE_Mac"/>                
                    <input type="text"  id="txtDescZonaMAII_MAc" name="txtDescZonaMAII_MAc" readonly class="inspInternaMIIE_Mac" />
                </td>
                <td>(*)V&Iacute;A </td>
                <td>
                    <input type="text"  id="txtNumViaMAII_Mac" name="txtIdViaMAII_Mac" maxlength="5" size="5" class="textUpper tdCent inspInternaMIIE_Mac"  onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                    <input type="text"  id="txtTipoViaMAII_Mac" name="txtTipoViaMAII_Mac"  readonly size="5" class="tdCent textUpper inspInternaMIIE_Mac"/>             
                    <input type="text"  id="txtDescViaMAII_Mac" name="txtDescViaMAII_Mac"  readonly class="inspInternaMIIE_Mac"/>
                </td>
            </tr>
            <tr>
                <td>MANZANA </td>
                <td colspan="3"><input type="text" id="txtMznMAII_Mac"  name="txtMznMAII_Mac" list ="datalistManzanasMuniMIIE_Mac" maxlength="5" size="5" onkeydown="return permiteOnkeyDown(event,'num_car')" class="textUpper tdCent inspInternaMIIE_Mac"/>
                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;LOTE
                    <input type="text" id="txtLoteMAII_Mac" name="txtLoteMAII_Mac" maxlength="5" size="5" onkeydown="return permiteOnkeyDown(event, 'num_car')" size="5" class="tdCent textUpper inspInternaMIIE_Mac"/> 
                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;N&Uacute;MERO
                    <input type="text" id="txtNumeroMAII_Mac" name="txtNumeroMAII_Mac" maxlength="5" size="5" class="center tdCent textUpper inspInternaMIIE_Mac" onkeydown="return permiteOnkeyDown(event, 'num')">
                </td>
            </tr>           
            <tr>
                <td colspan="4"> <br/>
                    <div class="tdIzq"><span class="lblBold">TIPOS DE UNIDADES DE USO</span> </div>
                    <hr/>
                </td>
            </tr>
            <tr class="tdIzq">
                <td colspan="2">N&uacute;mero de Conexiones Asociadas</td><td colspan="2">Estado del Abastecimiento</td>
            </tr>
            <tr>
                <td colspan="2">
                    <div>
                        <table class="tdCent">
                            <th></th><th>SOCIAL</th><th>DOM&Eacute;STICO</th><th>COMERCIAL</th><th>INDUSTRIAL</th><th>ESTATAL</th>
                            <tr class="tdCent">
                                <td class="tdIzq">Ocupadas</td>
                                <td><input type="text" id="txtUUOcupadasSocialMAII_Mac" name="txtUUOcupadasSocialMAII_Mac" maxlength="5" size="5" class="center tdCent textUpper inspInternaMIIE_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"></td>
                                <td><input type="text" id="txtUUOcupadasDomesticoMAII_Mac" name="txtUUOcupadasDomesticoMAII_Mac" maxlength="5" size="5" class="center tdCent textUpper inspInternaMIIE_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"></td>
                                <td><input type="text" id="txtUUOcupadasComercialMAII_Mac" name="txtUUOcupadasComercialMAII_Mac" maxlength="5" size="5" class="center tdCent textUpper inspInternaMIIE_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"></td>
                                <td><input type="text" id="txtUUOcupadasIndustrialMAII_Mac" name="txtUUOcupadasIndustrialMAII_Mac" maxlength="5" size="5" class="center tdCent textUpper inspInternaMIIE_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"></td>
                                <td><input type="text" id="txtUUOcupadasEstatalMAII_Mac" name="txtUUOcupadasEstatalMAII_Mac" maxlength="5" size="5" class="center tdCent textUpper inspInternaMIIE_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"></td>
                            </tr>
                            <tr class="tdCent">
                                <td class="tdIzq">Desocupadas</td>
                                <td><input type="text" id="txtUUDesocupadasSocialMAII_Mac" name="txtUUDesocupadasSocialMAII_Mac" maxlength="5" size="5" class="center tdCent textUpper inspInternaMIIE_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"></td>
                                <td><input type="text" id="txtUUDesocupadasDomesticoMAII_Mac" name="txtUUDesocupadasDomesticoMAII_Mac" maxlength="5" size="5" class="center tdCent textUpper inspInternaMIIE_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"></td>
                                <td><input type="text" id="txtUUDesocupadasComercialMAII_Mac" name="txtUUDesocupadasComercialMAII_Mac" maxlength="5" size="5" class="center tdCent textUpper inspInternaMIIE_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"></td>
                                <td><input type="text" id="txtUUDesocupadasIndustrialMAII_Mac" name="txtUUDesocupadasIndustrialMAII_Mac" maxlength="5" size="5" class="center tdCent textUpper inspInternaMIIE_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"></td>
                                <td><input type="text" id="txtUUDesocupadasEstatalMAII_Mac" name="txtUUDesocupadasEstatalMAII_Mac" maxlength="5" size="5" class="center tdCent textUpper inspInternaMIIE_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"></td>
                            </tr>
                        </table>
                    </div>
                </td>
                <td colspan="2" class="tdTop">
                    <label for="rdConAbastMAII_Mac">NORMAL</label>
                    <input type="radio" id="rdConAbastMAII_Mac" name="rdAbastecimientoMAII_Mac" checked=""/>
                    <label for="rdSinAbastMAII_Mac">SIN ABASTECIMIENTO</label>
                    <input type="radio" id="rdSinAbastMAII_Mac" name="rdAbastecimientoMAII_Mac"/>
                </td>
            </tr>   
        </table>      


    </div>
    <div id="tabInspeccionInstalacionesMAII_Mac" class="clInspInternaMIIE_Mac">
        <table class="w100 tdCent">
            <th>ESTADO</th><th>INODORO</th><th>LAVATORIO</th><th>DUCHA</th><th>URINARIO</th><th>BIDET</th><th>GRIFO</th><th>CISTERNA</th><th>TANQUE</th><th>PISCINA</th>
            <tr>
                <td class="tdIzq">BUENO</td>
                <c:forEach var="i" begin="1" end="9">
                    <td><input type="text" id="txtInstal1${i}MAII_Mac" maxlength="3" size="5" class="center tdCent inspInternaMIIE_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"></td>
                    </c:forEach> 
            </tr>
            <tr>
                <td class="tdIzq">CON FUGA</td>
                <c:forEach var="i" begin="1" end="9">
                    <td><input type="text" id="txtInstal2${i}MAII_Mac" maxlength="3" size="5" class="center tdCent inspInternaMIIE_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"></td>
                    </c:forEach>
            </tr>
            <tr>
                <td class="tdIzq">REPARADO</td>
                <c:forEach var="i" begin="1" end="9">
                    <td><input type="text" id="txtInstal3${i}MAII_Mac" maxlength="3" size="5" class="center tdCent inspInternaMIIE_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"></td>
                    </c:forEach>
            </tr>
            <tr>
                <td class="tdIzq">CLAUSURADO</td>
                <c:forEach var="i" begin="1" end="9">
                    <td><input type="text" id="txtInstal4${i}MAII_Mac" maxlength="3" size="5" class="center tdCent inspInternaMIIE_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"></td>
                    </c:forEach>
            </tr>
            <tr>
                <td class="tdIzq">DESABASTECIDO</td>
                <c:forEach var="i" begin="1" end="9">
                    <td><input type="text" id="txtInstal5${i}MAII_Mac" maxlength="3" size="5" class="center tdCent inspInternaMIIE_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"></td>
                    </c:forEach>
            </tr>
            <tr>
                <td colspan="10" class="tdIzq">
                    <button type="button" id="btnCalcularTotalesInstalacionesMAII_Mac" disabled="">CALCULAR</button>
                </td>
            </tr>
            <tr></tr>
            <tr>
                <td class="tdIzq">TOTALES</td>
                <c:forEach var="i" begin="1" end="9">
                    <td><input type="text" id="txtInstalTotal${i}MAII_Mac" maxlength="3" size="5" class="center txtLabel tdCent inspInternaMIIE_Mac" value="0" onkeydown="return permiteOnkeyDown(event, 'num')"></td>
                    </c:forEach>
            </tr>  
        </table>
        <br />
        <table class="w100">
            <tr>
                <td class="w20 tdTop">PRESENTA FUGAS</td>
                <td>
                    <label for="chkFugasVisiblesMAII_Mac">VISIBLES</label>
                    <input type="checkbox" id="chkFugasVisiblesMAII_Mac"/>
                    &nbsp;&nbsp;
                    <label for="chkFugasNoVisiblesMAII_Mac">NO VISIBLES</label>
                    <input type="checkbox" id="chkFugasNoVisiblesMAII_Mac"/>
                </td>
            </tr>
            <tr><td colspan="2"><br/></td></tr>
            <tr>
                <td class="w20 tdTop">OBSERVACIONES</td>
                <td class="w80">
                    <textarea id="txtObservacionInstalacionesMAII_Mac" class="textUpper inspInternaMIIE_Mac" cols="80" rows="4"></textarea>

                </td>
            </tr>
        </table>
    </div>
    <div id="tabPersonaPresenteMAII_Mac">      
        <table class="w100">
            <tr>
                <td>(*)NOMBRE DE LA PERSONA</td>
                <td>
                    <input type="text" id="txtPersonaInspeccionMAII_Mac" size="40" maxlength="100" class=" textUpper inspInternaMIIE_Mac inspInternaPersonaPresenteMIIE_Mac" onkeydown="return permiteOnkeyDown(event,'all');" />
                </td>
                <td class="tdCent">RECLAMANTE</td>
                <td>
                    <label for="rdPersonaReclamanteSiMAII_Mac">SI</label>
                    <input type="radio" id="rdPersonaReclamanteSiMAII_Mac" class="inspInternaPersonaPresenteMIIE_Mac" checked="" name="rdPersonaReclamanteMAII_Mac" />
                    <label for="rdPersonaReclamanteNoMAII_Mac">NO</label>
                    <input type="radio" id="rdPersonaReclamanteNoMAII_Mac" class="inspInternaPersonaPresenteMIIE_Mac" name="rdPersonaReclamanteMAII_Mac" />
                </td>
            </tr>
            <tr>
                <td>(*)N&deg; DNI</td>
                <td class="tdTop" colspan="3">
                    <input type="text"  id="txtIdDocumentoMAII_Mac" size="20" maxlength="8" name="txtIdDocumentoMAII_Mac" class="textUpper inspInternaMIIE_Mac inspInternaPersonaPresenteMIIE_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"/>                            
                </td>               
            </tr>
            <tr>
                <td class="tdTop">(*)TIPO DE PERSONA</td>
                <td class="tdTop" colspan="3">
                    <input type="text"  id="txtIdTipoPersonaMAII_Mac"  name="txtIdTipoPersonaMAII_Mac" size="3" class="textUpper tdCent inspInternaMIIE_Mac inspInternaPersonaPresenteMIIE_Mac"/>
                    <input type="text" id="txtDescTipoPersonaMAII_Mac" class="inspInternaMIIE_Mac inspInternaPersonaPresenteMIIE_Mac" size="15"  readonly=""/>
                </td>
            </tr>
            <tr>
                <td class="w20 tdTop">OBSERVACIONES</td>
                <td class="w80" colspan="3">
                    <textarea id="txtObservacionesPersonaMAII_Mac" class="textUpper inspInternaMIIE_Mac" cols="80" rows="4"></textarea>
                </td>
            </tr>        
        </table>
    </div>
</div>
