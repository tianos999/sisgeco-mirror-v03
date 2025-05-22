<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<div id="divPadreMED_CL" class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">CORTE Y/O REAPERTURA UND</p>
        <div>
            <table class="w100" cellspacing="3">
                <tr> 
                <input type="radio" id="rdControlDocumentacionCR_VMA" checked="" name="grupoTipoControlCR_VMA" />                
                <label>CONTROL DE DOCUMENTACIÓN</label>                            
                &nbsp;
                <input type="radio" id="rdAdecuacionCR_VMA" name="grupoTipoControlCR_VMA"/>
                <label>CONTROL DE ADECUACIÓN</label>
                &nbsp;
                <input type="radio" id="rdObstaculizacionMonitorieCR_VMA" name="grupoTipoControlCR_VMA"/>
                <label>OBSTACULIZACION DE MONITOREO</label>
                <br/><br/>
                </tr>
                <tr><td align="center">INGRESE N&ordm; UND
                        <input id="txtIdCorrCR_VMA" type="text" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="11" size="20" />
                        <button type="button" id="btnBuscarCR_VMA" >BUSCAR</button>
                    </td>
                </tr>
                <tr><td><hr></td></tr>
                <tr><td align="center"><div id="mensajeCR_VMA"><span class="lbinfo">INGRESE EL N&Uacute;MERO DE UND A CONSULTAR</span></div></td></tr>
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
                    <td colspan=4"><input type="text" id="lblSuministroCR_VMA" class="w100 txtLabel txtAP" name="lblSuministroCR_VMA" ></td>
                    <td></td>
                    <td>Categoria:</td>
                    <td colspan=4"><input type="text" id="lblCategoriaCR_VMA" class="w100 txtLabel txtAP" name="lblCategoriaCR_VMA" ></td>
                </tr>
                <tr>
                    <td>Titular:</td>
                    <td colspan=4"><input type="text" id="lblTitularCR_VMA" class="w100 txtLabel txtAP" name="lblTitularCR_VMA" ></td>
                    <td></td>
                    <td>Direccion:</td>
                    <td colspan="2"><input type="text" id="lblDireccionCR_VMA" class="w100 txtLabel txtAP" name="lblDireccionCR_VMA" ></td>
                </tr>
                <tr>
                    <td>CIIU:</td>
                    <td colspan=7"><input type="text" id="lblCiiuCR_VMA" class="w100 txtLabel txtAP" name="lblCiiuCR_VMA" ></td>
                </tr>
                <tr>
                    <td>Estado Actual:</td>
                    <td colspan=4"><input type="text" id="lblDescEstadoCR_VMA" class="w100 txtLabel txtAP" name="lblDescEstadoCR_VMA" ></td>
                    <td></td>
                    <td>N° UND:</td>
                    <td colspan=4"><input type="text" id="lblNumUndCR_VMA" class="w100 txtLabel txtAP" name="lblNumUndCR_VMA" ></td>

                </tr>               
            </table>
        </div>
        <div>
            <table style="width: 60%">
                <thead>
                <th style="width: 10%"></th>
                <th style="width: 10%"></th>
                <th style="width: 3%"></th>
                <th style="width: 5%"></th>
                <th style="width: 10%"></th>
                </thead>
                <tr>
                <hr><p></p>
                </tr>
                <tr >
                    <td>(*) Tipo de acción</td>
                    <td colspan="3">
                        <input type="text" name="txtIdTipoAccionCR_VMA" id="txtIdTipoAccionCR_VMA" maxlength="5"  class="tdCent w10 fieldCR"  onkeydown="return permiteOnkeyDown(event, 'num_car');" tabindex="4"  />
                        <input type="text" name="txtDescTipoAccionCR_VMA" id="txtDescTipoAccionCR_VMA" maxlength="15"  class="textUpper w80 fieldCR" readonly  />
                    </td>


                </tr> 
                <tr>
                    <td>(*) Tipo de corte</td>
                    <td>
                        <input type="radio" id="rdCorteSimpleCR_VMA" name="grupoCorteCR_VMA"/>                
                        <label> Corte simple</label>  
                        &nbsp;
                    </td>
                    <td colspan="2">
                        <input type="radio" id="rdCorteDrasticoCR_VMA" name="grupoCorteCR_VMA"/>
                        <label>Corte drastico</label>
                    </td>
                </tr>          
            </table>
            <br/>
            <table>
                <tr><td><strong>(*) OBSERVACI&Oacute;N </strong></td></tr>
                <tr><td><textarea id="txtObservacionCR_VMA" cols="60" rows="1" class="textUpper"></textarea></td></tr>
            </table> 
        </div>
        <div id="dialog-ConfirmarRegistrarCorteReapertura_VMA">
        </div>
        <br>
        <div>
            <button type="button" id="btnNuevoCR_VMA" name="btnNuevoCR_VMA">NUEVO</button>  
            <button type="button" id="btnRegistrarCR_VMA" name="btnRegistrarCR_VMA" disabled="">GUARDAR</button>
        </div>
        <input type="number" class="txtHidCorrCorteReaperturaCR_VMA" id="txtHidCorrCorteReaperturaCR_VMA" hidden="true" disabled="true">  
        <input type="number" class="txtHidTipoServicioCR_VMA" id="txtHidTipoServicioCR_VMA" hidden="false" disabled="true">  

    </div>
    <script type="text/javascript">
        inicializarComponentesCorteReaperturaUND(${listaTipoAccionUnd});
    </script>
