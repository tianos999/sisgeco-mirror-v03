<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div>
    <table class="w100 tdIzq">
        <tr class="tdIzq">
            <td class="w80"><input type="checkbox" id="chkFlagInsExtMAII_Mac" name="chkFlagInsExtMAII_Mac" checked="true"/>SE REALIZÓ INSPECCIÓN EXTERNA.</td>
            <td class="w25">SUMINISTRO <input type="text" id="txtNumeroInscripcionMAIE_Mac" disabled="" class="txtLabel w40"/></td>
            <!--<td class="w80"><input type="text" id="txtNumeroInscripcionMAIE_Mac" disabled="" class="txtLabel"/></td>-->
        </tr>
    </table>
</div>
<br/>
<div>
    <div class="tdIzq"><span class="lblBold">NOMBRE DEL RECLAMANTE O SU REPRESENTANTE</span></div>
    <hr/>
    <table class="w100">
        <tr>
            <td>APELLIDO PATERNO</td><td><input type="text" id="txtApPaternoReclamanteMAIE_Mac" disabled="" class="txtLabel"/></td>
            <td>APELLIDO MATERNO</td><td><input type="text" id="txtApMaternoReclamanteMAIE_Mac" disabled="" class="txtLabel"/></td>
            <td>NOMBRES</td><td><input type="text" id="txtNombreReclamanteMAIE_Mac" class="txtLabel" disabled=""/></td>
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
                <input type="text" id="txtFechaMAIE_Mac" name="txtFechaMAIE_Mac" readonly class="inspExternaMIIE_Mac tdCent" size="12"/>
            </td>
            <td>(*)Hora Inicio</td>
            <td>
                <input type="text" id="txtHoraInicioMAIE_Mac" class="inspExternaMIIE_Mac tdCent" size="12" />
            </td>
            <td>(*)Hora Final</td>
            <td>
                <input type="text" id="txtHoraFinalMAIE_Mac" class="inspExternaMIIE_Mac tdCent" size="12" />
            </td>
            <td>Num Acta</td>
            <td>
                <input type="text" id="txtNumActaMAIE_Mac" class="inspExternaMIIE_Mac tdCent" size="12" onkeydown="return permiteOnkeyDown(event, 'num');" />
            </td>
        </tr>
    </table>
</div>
<br/>
<br/>
<div id="tabMAIE_Mac" >
    <ul>
        <li><a id="t_tabMedidorMAIE_Mac" href="#tabMedidorMAIE_Mac">DATOS DEL MEDIDOR </a></li>
        <li><a id="t_tabSuministroMAIE_Mac" href="#tabSuministroMAIE_Mac">DATOS DEL  SUMINISTRO</a></li>
        <li><a id="t_tabActualizacionPredioMAIE_Mac" href="#tabActualizacionPredioMAIE_Mac">ACTUALIZACI&Oacute;N DE PREDIO</a></li>
        <li><a id="t_tabPersonaPresenteMAIE_Mac" href="#tabPersonaPresenteMAIE_Mac">PERSONA PRESENTE</a></li>
    </ul>
    <div id="tabMedidorMAIE_Mac">
        <table class="w100 h100px" >
            <tr>
                <td><input type="checkbox" id="chkMedidorMAIE_Mac" name="chkMedidorMAIE_Mac" checked="true"/>&nbsp;N&deg; MEDIDOR</td><td><input type="text" size="15" id="txtNroMedidorMAIE_Mac" class="inspExternaMIIE_Mac clInspExternaMIIE_Mac clDatosMedidorIntExt clDatosMedidorExt" maxlength="20" onkeydown="return permiteOnkeyDown(event,'num_car');" /></td>
                <td>(*)DI&Aacute;METRO</td><td>
                    <input type="text" size="3" id="txtIdDiametroMedidorMAIE_Mac" name="txtIdDiametroMedidorMAIE_Mac" class="tdCent inspExternaMIIE_Mac clInspExternaMIIE_Mac clDatosMedidorIntExt clDatosMedidorExt"/>
                    <input type="text" size="15" id="txtDescDiametroMedidorMAIE_Mac" class="inspExternaMIIE_Mac clDatosMedidorIntExt clDatosMedidorExt" readonly="" />
                </td>
                <td>(*)&Uacute;LTIMA LECTURA</td><td><input type="text" size="15" id="txtUltimaLecturaMAIE_Mac" class="inspExternaMIIE_Mac clInspExternaMIIE_Mac clDatosMedidorIntExt clDatosMedidorExt" maxlength="9" onkeydown="return permiteOnkeyDown(event,'num_car');" /></td>
            </tr>
            <tr><td><br/></td></tr>
            <tr>
                <td>FUNCIONA</td>
                <td colspan="4">
                    <label for="rdMedidorFuncionaSiMAIE_Mac">SI</label>
                    <input type="radio" id="rdMedidorFuncionaSiMAIE_Mac" checked="" name="rdMedidorFuncionaMAIE_Mac" disabled = "true" class="clDatosMedidorExt"/>
                    <label for="rdMedidorFuncionaNoMAIE_Mac">NO</label>
                    <input type="radio" id="rdMedidorFuncionaNoMAIE_Mac" name="rdMedidorFuncionaMAIE_Mac" disabled = "true" class="clDatosMedidorExt"/>
                </td>
            </tr>
            <tr><td><br/></td></tr>
            <tr>
                <td class="tdTop">FUGA EN CAJA</td>
                <td >
                    <label for="rdMedidorFugaCajaSiMAIE_Mac" class="tdMid">SI</label>
                    <input type="radio" id="rdMedidorFugaCajaSiMAIE_Mac" name="rdMedidorFugaCajaMAIE_Mac" />
                    <label for="rdMedidorFugaCajaNoMAIE_Mac">NO</label>
                    <input type="radio" id="rdMedidorFugaCajaNoMAIE_Mac" name="rdMedidorFugaCajaMAIE_Mac" checked=""/>
                </td>
                <td class="medidorEnCasoFuga">LUGAR DE FUGA </td>
                <td class="tdTop medidorEnCasoFuga" colspan="3">
                    <input type="text"  id="txtIdMedidorFugaCajaLugarMAIE_Mac"  name="txtIdMedidorFugaCajaLugarMAIE_Mac" size="3" class="textUpper tdCent inspExternaMIIE_Mac"/>
                    <input type="text" id="txtDescMedidorFugaCajaLugarMAIE_Mac" class="inspExternaMIIE_Mac" size="15"  readonly=""/>
                </td>
            </tr>
            <tr><td><br/></td></tr>
            <tr>
                <td class="tdTop">(*)UBICACI&Oacute;N DE CAJA</td>
                <td class="tdTop" colspan="3">
                    <input type="text"  id="txtIdUbicacionCajaMAIE_Mac"  name="txtIdUbicacionCajaMAIE_Mac" size="3" class="textUpper tdCent inspExternaMIIE_Mac clInspExternaMIIE_Mac"/>
                    <input type="text" id="txtDescUbicacionCajaMAIE_Mac" class="inspExternaMIIE_Mac" size="15"  readonly=""/>
                </td>
            </tr>
            <tr>
                <td class="tdTop">OBSERVACIONES DEL MEDIDOR</td>
                <td  colspan="3">
                    <textarea id="txtObservacionesMedidorMAIE_Mac" class="textUpper inspExternaMIIE_Mac" cols="40" rows="3"></textarea>
                </td>
            </tr>
        </table>
    </div>
    <div id="tabSuministroMAIE_Mac">
        <table class="w100">
            <tr>
                <td class="tdTop">(*)ESTADO DEL SUMINISTRO</td>
                <td class="tdTop">
                    <input type="text"  id="txtIdEstadoSuministroMAIE_Mac"  name="txtIdEstadoSuministroMAIE_Mac" size="3" class="textUpper tdCent inspExternaMIIE_Mac clInspExternaMIIE_Mac"/>
                    <input type="text" id="txtDescEstadoSuministroMAIE_Mac" class="inspExternaMIIE_Mac" size="15"  readonly=""/>
                </td>

            </tr>
            <tr>
                <td class="tdTop">(*)TIPO DE ABASTECIMIENTO</td>
                <td class="tdTop" >
                    <input type="text"  id="txtIdTipoAbastecimientoMAIE_Mac"  name="txtIdTipoAbastecimientoMAIE_Mac" size="3" class="textUpper tdCent inspExternaMIIE_Mac clInspExternaMIIE_Mac"/>
                    <input type="text" id="txtDescTipoAbastecimientoMAIE_Mac" class="inspExternaMIIE_Mac" size="15"  readonly=""/>
                </td>
                <td class="tdTop">(*)N&deg; DE HORAS</td>
                <td>
                    <input type="text"  id="txtNroHorasMAIE_Mac"  name="txtNroHorasMAIE_Mac" maxlength="3" size="3" class="textUpper tdCent inspExternaMIIE_Mac clInspExternaMIIE_Mac" onkeydown="return permiteOnkeyDown(event,'num');"/>
                </td>
            </tr>
            <tr>
                <td class="tdTop">OBSERVACIONES DEL SUMINISTRO</td>
                <td  >
                    <textarea id="txtObservacionesSuministroMAIE_Mac" class="textUpper inspExternaMIIE_Mac" cols="40" rows="3"></textarea>
                </td>
            </tr>
        </table>

    </div>
    <div id="tabActualizacionPredioMAIE_Mac">
        <table class="w100">
            <tr>
                <td class="w20 tdTop">PRESENTA FUGAS</td>
                <td>
                    <label for="chkFugasVisiblesMAIE_Mac">VISIBLES</label>
                    <input type="checkbox" id="chkFugasVisiblesMAIE_Mac"/>
                    <label for="chkFugasNoVisiblesMAIE_Mac">NO VISIBLES</label>
                    <input type="checkbox" id="chkFugasNoVisiblesMAIE_Mac"/>
                </td>
            </tr>
            <tr>
                <td class="w20 tdTop">PRESI&Oacute;N NORMAL</td>
                <td>
                    <input type="checkbox" id="chkPresionNormalMAIE_Mac"/>
                </td>
            </tr>
            <tr>
                <td class="w20 tdTop">CONEXI&Oacute;N CLANDESTINA</td>
                <td>
                    <input type="checkbox" id="chkConexionClandestinaMAIE_Mac"/>
                </td>
            </tr>
            <tr>
                <td class="w20 tdTop">N&Uacute;MERO DE PISOS</td>
                <td class="w80">
                    <input type="text" id="txtNroPisosMAIE_Mac" size="10" maxlength="3" class=" inspExternaMIIE_Mac" onkeydown="return permiteOnkeyDown(event,'num');" />
                </td>
            </tr>
        </table>
    </div>

    <DIV id="tabPersonaPresenteMAIE_Mac">
        <table class="w100">
            <tr>
                <td>(*)NOMBRE DE LA PERSONA</td>
                <td>
                    <input type="text" id="txtPersonaInspeccionMAIE_Mac" size="40" maxlength="100" class=" textUpper inspExternaMIIE_Mac inspExternaPersonaPresenteMIIE_Mac" onkeydown="return permiteOnkeyDown(event,'all');" />
                </td>
                <td class="tdCent">RECLAMANTE</td>
                <td>
                    <label for="rdPersonaReclamanteSiMAIE_Mac">SI</label>
                    <input type="radio" id="rdPersonaReclamanteSiMAIE_Mac" class="inspExternaPersonaPresenteMIIE_Mac" checked="" name="rdPersonaReclamanteMAIE_Mac" />
                    <label for="rdPersonaReclamanteNoMAIE_Mac">NO</label>
                    <input type="radio" id="rdPersonaReclamanteNoMAIE_Mac" class="inspExternaPersonaPresenteMIIE_Mac" name="rdPersonaReclamanteMAIE_Mac" />
                </td>
            </tr>
            <tr>
                <td>(*)N&deg; DNI</td>
                <td class="tdTop" colspan="3">
                    <input type="text"  id="txtIdDocumentoMAIE_Mac" size="20" maxlength="8" name="txtIdDocumentoMAIE_Mac" class="textUpper inspExternaMIIE_Mac inspExternaPersonaPresenteMIIE_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"/>
                </td>
            </tr>
            <tr>
                <td class="tdTop">(*)TIPO DE PERSONA</td>
                <td class="tdTop" colspan="3">
                    <input type="text"  id="txtIdTipoPersonaMAIE_Mac"  name="txtIdTipoPersonaMAIE_Mac" size="3" class="textUpper tdCent inspExternaMIIE_Mac inspExternaPersonaPresenteMIIE_Mac"/>
                    <input type="text" id="txtDescTipoPersonaMAIE_Mac" class="inspExternaMIIE_Mac inspExternaPersonaPresenteMIIE_Mac" size="15"  readonly=""/>
                </td>
            </tr>
            <tr>
                <td class="w20 tdTop">OBSERVACIONES</td>
                <td class="w80" colspan="3">
                    <textarea id="txtObservacionesPersonaMAIE_Mac" class="textUpper inspExternaMIIE_Mac" cols="80" rows="4"></textarea>
                </td>
            </tr>
        </table>
    </div>
</div>
