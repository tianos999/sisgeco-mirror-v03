<%-- 
    Document   : med_seguimientoCriticasSuministro
    Created on : 04/10/2019, 08:30:45 AM
    Author     : papu
--%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>

<div id="divInformeTecnicoOperacionalOPE">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">INFORME TECNICO OPERACIONAL</p>
            <br/>
            <div width="60%" align="center">
                                <label>Nº RECLAMO</label>                   

                                 <input type="text"  id="txtNumReclamoITO_OPE" name="txtNumReclamoITO_OPE"  class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" />

                                <button type="button" id="btnBuscarITO_OPE" name="btnBuscarITO_OPE" >BUSCAR</button>
            </div>
            <br/>
            <hr><div id="mensaITO_OPE" class="mensaje "><span class="lbinfo">Ingrese n&uacute;mero de reclamo</span></div><hr>
            <div>
                    <table width="90%" align="center">
                           <thead>
                                 <tr><th class="w10"></th><th class="w15"><th class="w20"></th> <th class="w60"></th></th></tr> 
                            </thead>
                            <tbody>
                                 <tr>
                                    <td align="left">N° reclamo:</td>
                                    <td> <input type="text"  id="txtNumeroReclamoITO_OPE" class="txtLabel txtLabelITO_OPE " align="left" disabled /></td>
                                    <td align="left">Nombre reclamante:</td>
                                    <td> <input type="text"  id="txtNombreReclamanteITO_OPE" class="txtLabel txtLabelITO_OPE" align="left" disabled/></td>
                                </tr>
                                <tr>
                                    <td align="left">Meses reclamados:</td>
                                    <td colspan="3"> <textArea type="text"  id="txtMesesReclamadosITO_OPE" class="txtLabel txtLabelITO_OPE" align="left" disabled /></td>
                                </tr>
                                <tr>
                                    <td align="left">Suministro:</td>
                                    <td > <input type="text"  id="txtSuministroITO_OPE" class="txtLabel txtLabelITO_OPE" align="left" disabled /></td>
                                    <td align="left">Ubicación del predio:</td>
                                    <td > <input type="text"  id="txtUbicacionPredioITO_OPE" class="txtLabel txtLabelITO_OPE" align="left" disabled /></td>
                                </tr>
                                <tr>
                                    <td align="left">Horario de abastecimiento del suministro:</td>
                                    <td > <input type="text"  id="txtHorarioITO_OPE" class="txtLabel txtLabelITO_OPE" align="left" disabled/></td>
                                    <td align="left">Fuente de abastecimiento:</td>
                                    <td > <input type="text"  id="txtFuenteAbastecimientoITO_OPE" class="txtLabel txtLabelITO_OPE" align="left" disabled/></td>
                                </tr>                               
                                <tr>
                                    <td colspan="2">
                                        <p></p>
                                        <b> Reporte de interrupciones</b>
                                        <hr>
                                        <br>
                                    </td>
                                </tr>
                                <tr>
                                    <td align="left" colspan="3">En el período reclamado hubo interrupciones en el abastecimiento:</td>
                                    <td > <input type="checkbox"  id="txtInterrupcionAbastecimientoITO_OPE" class="checkboxITO_OPE" /><label id="idInterrupcionAbastecimientoITO_OPE" class="textoEtiqueta">NO</label></td>
                                </tr>
                                <tr>
                                    <td align="left" colspan="3">Se adjunta reporte de interrupciones en las fuentes de abastecimiento en los meses reclamados:</td>
                                    <td > <input type="checkbox"  id="txtReporteInterrupcionesITO_OPE" class="checkboxITO_OPE" /><label id="idReporteInterrupcionesITO_OPE" class="textoEtiqueta">NO</label></td>
                                </tr>
                                
                                <tr>
                                   <td colspan="2">
                                       <br>
                                        <b> Reporte de válvulas de purga de aire</b>
                                        <hr>
                                        <br>
                                    </td>
                                </tr>
                                <tr>
                                    <td align="left" colspan="3">Existe VPA en la zona</td>
                                    <td > <input type="checkbox"  id="txtVpaZonaITO_OPE" class="checkboxITO_OPE" /><label id="idVpaZonaITO_OPE" class="textoEtiqueta">NO</label></td>
                                </tr>
                                <tr>
                                    <td align="left" colspan="3">El VPA se encuentra operativo</td>
                                    <td > <input type="checkbox"  id="txtVpaOperativoITO_OPE" class="checkboxITO_OPE" /><label id="idVpaOperativoITO_OPE" class="textoEtiqueta">NO</label></td>
                                </tr>
                                <tr>
                                    <td align="left" colspan="3">Se anexa plano de curvas de nivel</td>
                                    <td > <input type="checkbox"  id="txtVpaPlanoCurvaITO_OPE" class="checkboxITO_OPE" /><label id="idVpaPlanoCurvaITO_OPE" class="textoEtiqueta">NO</label></td>
                                </tr>
                                 <tr>
                                   <td colspan="2">
                                       <br>
                                        <b> Otros datos del abastecimiento</b>
                                        <hr>
                                        <br>
                                    </td>
                                </tr>
                               <tr>
                                    <td class="tdIzq">
                                        Reporte de presión
                                    </td>
                                    <td class="tdIzq" colspan="3">
                                        <textarea id="txtReportePresionITO_OPE" name="txtReportePresionITO_OPE" rows="2" cols="20" class="w80 textUpper txtLabelITO_OPE" onkeydown="return permiteOnkeyDown(event, 'all');"></textarea>
                                    </td>
                                </tr>
                                <tr>
                                    <td class="tdIzq">
                                        Observaciones
                                    </td>
                                    <td class="tdIzq" colspan="3">
                                        <textarea id="txtObservacionesITO_OPE" name="txtObservacionesITO_OPE" rows="2" cols="20" class="w80 textUpper txtLabelITO_OPE" onkeydown="return permiteOnkeyDown(event, 'all');"></textarea>
                                    </td>
                                </tr>
                                 <tr>
                                    <td class="tdIzq">
                                        Conclusiones
                                    </td>
                                    <td class="tdIzq" colspan="3">
                                        <textarea id="txtConclusionesITO_OPE" name="txtConclusionesITO_OPE" rows="2" cols="20" class="w80 textUpper txtLabelITO_OPE" onkeydown="return permiteOnkeyDown(event, 'all');"></textarea>
                                    </td>
                                </tr>
                                
                                <TR>
                                    <td class="w30">
                                        <div class="w45 inLine">
                                            <label for="txt_fechaInicioRep_Mac">Fecha de informe</label>    
                                        </div>
                                    </td>
                                    <td>
                                        <div class="w55 inLine">
                                            <input type="Text" id="txt_fechaInformeITO_OPE" size="23"  class="tdCent" name="txt_fechaInformeITO_OPE" placeholder="dd/mm/yyyy" />  
                                        </div>
                                    </td>
                                </TR>
                                
                            </tbody>
                    </table>
                    
            </DIV>
            <div>
                <form id="formPMYO_OPE" method="post" action="#">
                    <div  id="divTablaPMYO_OPE" align="center">
                        <table id='tablaPMYO_OPE'></table><div id='pTablaPMYO_OPE'></div>
                    </div>
                    <br/>
                    <div align="center">
                            <button type="button" id="btnNuevoITO_OPE" name="btnNuevoITO_OPE" >NUEVO</button>
                            <button type="button" id="btnRegistrarITO_OPE" name="btnRegistrarITO_OPE" >REGISTRAR</button>
                            <button type="button" id="btnImprimirITO_OPE" name="btnImprimirITO_OPE" >IMPRIMIR</button>
                    </div>
                    <br/>
                 </form>
            </div>
             <div id="dialog-NuevoITO_OPE"></div>
             <div id="dialog-guardarITO_OPE"></div>
             <input type="hidden" name="txtHidIdInformeOpe" id="txtHidIdInformeOpe"/>
        </div>
    </div>

</div>
<script type="text/javascript">
  
    inicializar_OPE_informeTecnicoOperacional();
    $(document).ready(function () {
         after_ready_OPE_informeTecnicoOperacional();
    });
</script>
