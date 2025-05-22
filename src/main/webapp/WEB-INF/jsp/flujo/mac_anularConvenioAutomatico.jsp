<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divAnularConvenioAutomaticoACA_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ANULAR CONVENIO AUTOM&Aacute;TICO</p>        
            <div class="tdCent w100" >
                <div class="tdCent">
                    <table width="100%" align="center">

                        <thead>
                            <tr>
                                <th>(*)PERIODO</th>
                                <th> (*)PROVINCIA</th>
                                <th>(*)DISTRITO</th>
                                <th>(*)CICLO</th>
                                <th> (*)SIT. CONEXi&Oacute;N</th>
                                <th></th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td>(*)MES
                                    <input type="text" name="txtMesACA_Mac" id="txtMesACA_Mac" size="2" maxlength="2" class="w20 tdCent"/>
                                    (*)A&Ntilde;O
                                    <input type="text" name="txtAnioPre_Fact" id="txtAnioACA_Mac" size="4" maxlength="4" class="w20 tdCent"  />    
                                </td>
                                <td>
                                    <input type="text" id="txtIdProvinciaACA_Mac" name="txtIdProvinciaACA_Mac" size="2" maxlength="1"  class="textUpper tdCent" tabindex="1"/>
                                    <input type="text" id="txtDescProvinciaACA_Mac" name="txtDescProvinciaACA_Mac" size="5" readonly="" class="textUpper" /> 
                                </td>
                                <td>
                                    <input type="text" id="txtIdDistritoACA_Mac" name="txtIdDistritoACA_Mac" size="2" maxlength="1"  class="textUpper tdCent" tabindex="2"/>
                                    <input type="text" id="txtDescDistritoACA_Mac" name="txtDescDistritoACA_Mac" size="5" readonly=""  class="textUpper"/>
                                </td>
                                <td>
                                    <input type="text" id="txtIdCicloACA_Mac" name="txtIdCicloACA_Mac" size="2" class="tdCent" value="" tabindex="3"/>
                                    <input type="text" id="txtDescCicloACA_Mac" name="txtDescCicloACA_Mac" size="5" value="" readonly /> 
                                </td>
                                <td>
                                    <input type="text"  id="txtIdSituacionACA_Mac" maxlength="2"  size="2" name="txtIdSituacionAAAD_Cat" class="tdCent textUpper"/>
                                    <input type="text" id="txtDescSituacionACA_Mac"  readonly="" size="5" class="textUpper"/>
                                </td>
                                <td>
                                    <button type="button" id="btnBuscarConveniosAnularACA_Mac" name="btnBuscarConveniosAnularACA_Mac"  title="BUSQUE SUMINISTROS CON CONVENIOS PARA ANULAR">BUSCAR</button>
                                </td>
                            </tr>
                        </tbody>

                    </table>

                </div>
            </div>
            <br/>
            <hr/>        
            <div id="mensajeACA_Mac" class="mensaje">
                <span class="lbinfo">SELECCIONE   SITUACI&Oacute;N DE LA CONEXI&Oacute;N</span>
            </div>            
            <hr/> 
            <br/>
            <br/>            
            <div id="id_tabla_AnularConvenioAutomaticoACA_Mac" >

            </div>            
            <br/>
            <br/>
            <div align="right">
                <input type="hidden" id="txtHPeriodoAca_Mac" name="txtHPeriodoAca_Mac"/>
                <button id="btnAnularACA_Mac" >ANULAR CONVENIOS</button>&nbsp;&nbsp;
                <button id="btnImprimirReporteACA_Mac" >IMPRIMIR</button>
            </div>
            <input type="hidden" id="idFlujoACA_Mac" value="${flowExecutionUrl}">
        </div>
    </div>
    <div id="dialog_confirmaAnulacion_convenio_auto">

    </div>
</div>
<script type="text/javascript"> 
    
  
    
    $(document).ready(function(){
        var objPeriodo = {
            periodo:{ 
                mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
            },
            listaMes : JSON.parse('${listaMes}'),
            listaAnio: JSON.parse('${listaAnio}')
        };
   
        //        after_ready_mac_anularConvenioAutomatico();
        inicializar_mac_anularConvenioAutomatico(${listaProvincias},${usuarioProvincia},${usuarioDistrito},${listaSituacionDatComp}, objPeriodo);
    });
</script>