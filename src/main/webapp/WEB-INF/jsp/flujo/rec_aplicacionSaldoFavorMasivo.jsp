<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divASFM">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">APLICACI&Oacute;N DE SALDO A FAVOR MASIVO</p>
            <br/>
            <div>
                <input type="radio" id="rdoProviDist_ASFM" name="rdo_ASFM" checked="true"/><label for="rdoProviDist_ASFM" >POR PROVINCIA - DISTRITO</label>
                <input type="radio" id="rdoSuministro_ASFM" name="rdo_ASFM" /><label for="rdoSuministro_ASFM" >POR SUMINISTRO</label>                
            </div> 
            <br/>
            <hr><div id="mensaje_ASFM" class="mensaje "><span class="lbinfo">INGRESE PROVINCIA Y DISTRITO</span></div><hr>
            <br/>
            <div class="tdCent">
                <table class="w80 tdCent" cellspacing="5" >
                    <tbody>
                        <tr>
                            <td class="tdProvinciaDistrito_ASFM">
                                PROVINCIA&nbsp;
                                <input id="txtIdProvinciaASFM" name="txtIdProvinciaASFM" class="tdCent" type="text" tabindex="2" onkeypress="return (event, 'num_car')" maxlength="3" size="4" >
                                <input id="txtDescProvinciaASFM" name="txtDescProvinciaASFM" class="textUpper" type="text" readonly="" size="15" maxlength="15" >
                            </td>
                            <td class="tdProvinciaDistrito_ASFM">
                                DISTRITO&nbsp;
                                <input id="txtIdDistritoASFM" name="txtIdDistritoASFM" class="tdCent" type="text" tabindex="2" onkeypress="return (event, 'num_car')" maxlength="3" size="4" >
                                <input id="txtDescDistritoASFM" name="txtDescDistritoASFM" class="textUpper" type="text" readonly="" size="15" maxlength="15" >
                            </td>
                            <td class="tdSuministro_ASFM tdDer" >
                                SUMINISTRO&nbsp;
                                <input type="text" id="txtNumSuministro_ASFM" name="txtNumSuministro_ASFM" class="tdCent" size="10" maxlength="10" onkeydown="return permiteOnkeyDown(event, 'num')"/>
                            </td>
                            <td class="tdIzq">
                                <button id="btnBuscarASFM">BUSCAR</button>
                            </td>
                        </tr>
                    </tbody>                    
                </table>                
            </div>
            <hr/>
            <div id="mensajeASFM" class="mensaje">
                <span class="lbinfo">APLICACI&Oacute;N DE SALDO A FAVOR MASIVO</span>
            </div>
            <hr/>
            <br/>
            <div align="center">
                <table id="tablaSuministrosASFM"></table>
                <div id="ptablaSuministrosASFM"></div>
            </div>
            <br/>
            <br/>
            <div>
                <button id="btnAplicarASFM">Aplicar</button>
            </div>
            <br/>
        </div>
    </div>    
</div>
<div id="dialog-ConfirmaGuardarASFMC" ></div> 
<script>
    $(document).ready(function () {
        inicializar_rec_ASFM(${listaProvincias},'${isCajeroCerrado}','${isUsuarioEsRecaudador}','${isUsuarioEsSupervisor}','${isCajaDiaAnteriorCerrada}');
    });
</script>