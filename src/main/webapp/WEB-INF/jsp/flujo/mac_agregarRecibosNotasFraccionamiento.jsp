<%-- 
    Document   : mac_agregarRecibosNotasFraccionamiento
    Created on : 05/05/2022, 02:20:19 PM
    Author     : EYLER CRUZ
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreARNF_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">AGREGAR RECIBOS Y/O NOTAS FRACCIONAMIENTO</p> 
            <div>
                SUMINISTRO
                <input type="text" id="txtNumInscripcionARNF_Mac" class="claseCajasConsultaARNF_Mac tdCent" name="txtNumInscripcionARNF_Mac" size="15" maxlength="12" value="10137834" onkeydown=" return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                &nbsp;&nbsp;&nbsp;
                <button id="btnConsultarARNF_Mac">CONSULTAR</button>
            </div>
            <br/>
            <hr/>        
            <div id="mensajeARNF_Mac" class="mensaje">
                <span class="lbinfo">INGRESE SUMINISTRO</span>
            </div>
            <hr/>        
            <br/>
            <div class="w100">
                <table class="w95 tdCent" >
                    <thead>
                        <tr>
                            <th class="w15"></th><th class="w15"></th>
                            <th class="w10"></th><th class="w25"></th>                                
                            <th class="w15"></th><th class="w15"></th>
                        </tr>
                    </thead>
                    <tbody> 
                        <tr>
                            <td class="tdIzq">Suministro</td>
                            <td class="tdIzq"><label id="txtHNumInscripcionARNF_Mac" class="txtLabel clDatCabecera_ARNF_Mac"/></td>
                            <td class="tdIzq">Solicitante</td>
                            <td class="tdIzq"><label id="txtHDescTipoSolicitanteARNF_Mac" class="txtLabel clDatCabecera_ARNF_Mac" /></td>
                            <td class="tdIzq">N° Fraccionamiento</td>
                            <td class="tdIzq"><label id="txtHNumFraccionamientoARNF_Mac" class="txtLabel clDatCabecera_ARNF_Mac">POR GENERAR</label></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Titular Suministro</td>
                            <td class="tdIzq" colspan="3"><label  id="txtHNombreARNF_Mac" class="txtLabel clDatCabecera_ARNF_Mac"/></td>  
                            <td class="tdIzq">Cod. catastral</td>
                            <td class="tdIzq"><label id="txtHCodCatARNF_Mac" class="txtLabel clDatCabecera_ARNF_Mac" /></td>                            
                        </tr>
                        <tr>                       
                            <td class="tdIzq">Direcci&oacute;n. predio</td>
                            <td colspan="7" class="tdIzq"><label  id="txtHDirARNF_Mac" class="txtLabel clDatCabecera_ARNF_Mac"/></td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div id="tabsGeneConveARNF_Mac" class="h380px w95" >
                <ul>                    
                    <li><a id="tSolicitanteARNF_Mac" href="#tabsdivRecibosARNF_Mac">Recibos</a></li>
                </ul>                
                <div id="tabsdivRecibosARNF_Mac" class="w95 tdIzq">
                    <c:import url="mac_agregarRecibosNotasFraccionamientoRecibos.jsp"/>
                </div>
            </div>
            <br/>
            <button id="btnRegistrarARNF_Mac">REGISTRAR</button>
            <button id="btnDescargarARNF_Mac">IMPRIMIR FRACCIONAMIENTO</button>
            <input type="hidden" id="idFlujoARNF_Mac" value="${flowExecutionUrl}">
            <input type="hidden" id="txtHIdTipoConvenioARNF_Mac" value="" />
            <input type="hidden" id="txtHIdTipoSolicitanteARNF_Mac" value="" />
            <input type="hidden" id="txtHHNumConvenioARNF_Mac" value="" />
            <input type="hidden" id="txtHHNumCuotasARNF_Mac" value="" />
            <input type="hidden" id="txtHHNumCuotasPendientesARNF_Mac" value="" />
        </div>
    </div>
</div>
<div id="dialog-agregarRecibosFraccionamientoARNF_Mac"></div>
<script type="text/javascript">    
    $(document).ready(function(){
        var listas = {
            tipoConvenio : JSON.parse('${listaTipoConvenio}'),
            tipoSolicitante:JSON.parse('${listaTipoSolicitanteConvenio}'),
            tipoFiliacion:JSON.parse('${listaTipoFiliacion}')
        };
        inicializar_mac_agregarRecibosNotasFraccionamiento(listas,${TAM},'${numInscripcion}','${tipoSolicitante}');
    });
</script>
