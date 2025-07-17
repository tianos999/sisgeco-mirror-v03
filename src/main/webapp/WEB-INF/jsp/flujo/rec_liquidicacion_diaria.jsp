<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="accionActualizarSumiUsuario">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">LIQUIDACI&Oacute;N DE CAJA DIARIA</p>

            <div class="tdCent w95">
                <table align="center" width="80%">
                    <tr><td>FECHA</td>
                        <td><span align="center">(*)PROVINCIA</span></td>
                        <td><span align="center">(*)DISTRITO</span></td>
                        <td></td>
                    </tr>
                    <tr>
                        <td><span class="lbinfo">
                                <input type="text" id="fecha_LD_Rec" name="fecha_LD_Rec" readonly class="tdCent" />                              
                                <input type="hidden" id="num_liquidacion_LD_Rec" name="num_liquidacion_LD_Rec"  />
                            </span>
                        </td>
                        <td>
                            <div id="divLD11"  class="divReporteCat inLine">
                                <input type="text"  id="txtIdProvinciaLD_Rec" name="txtIdProvinciaLD_Rec" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescProvinciaLD_Rec" name="txtDescProvinciaLD_Rec" size="15" readonly />
                            </div>
                        </td>
                        <td>
                            <div id="divLD12"  class="divReporteCat inLine">
                                <input type="text"  id="txtIdDistritoLD_Rec" name="txtIdDistritoLD_Rec" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescDistritoLD_Rec" name="txtDescDistritoLD_Rec" size="15"  readonly/>
                            </div>
                        </td>
                        <td><button type="button" id="btnBuscarLD_Rec" name="btnBuscarLD_Rec" title="">BUSCAR</button>
                        </td>
                    </tr>
                </table>
            </div>
            <hr><div id="mensaliquidacion_LD" class="mensaje "><span class="lbinfo">LIQUIDACI&Oacute;N DE CAJA DIARIA</span></div><hr>
            <br/>

            <table id='tablaConceptosLD_Rec' ></table>
            <div id='ptablaConceptosLD_Rec'></div>            
            <br>
            <div align="right" class="w95">
                <security:authorize access="hasAuthority('PERFIL_REC_LIQDIAEJE')">
                    <button type="button" id="btn_LiquiddarLD_Rec" name="btn_LiquiddarLD_Rec" >LIQUIDAR</button>
                </security:authorize>
                <button type="button" id="btn_ReporteLiquiddarLD_Rec" name="btn_ReporteLiquiddarLD_Rec" >Imprimir</button>
            </div>
            <input type="hidden" id="hdd_id_provinciaLD_Rec" name="hdd_id_provinciaLD_Rec" />
            <input type="hidden" id="hdd_id_distritoLD_Rec" name="hdd_id_distritoLD_Rec" />
            <input type="hidden" id="hdd_fechaLD_Rec" name="hdd_fechaLD_Rec" />
            <input type="hidden" id="hdd_totalImporte_Rec" name="hdd_totalImporte_Rec" />
        </div>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        inicializar_rec_liquidicacion_diaria(${listaProvincias},${usuarioProvincia},${usuarioDistrito});        
    });
</script>