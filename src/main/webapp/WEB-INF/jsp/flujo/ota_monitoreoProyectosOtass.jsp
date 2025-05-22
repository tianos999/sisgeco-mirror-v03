<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
    </head>
    <body>
        <div id="divMonitoreoProyectosOtass">
            <div class="toggler">
                <div id="effect" class="ui-widget-content ui-corner-all">
                    
                    <!--====== VISTAS =====-->
                    
                    <p class="titulo1 ui-widget-header ui-corner-all">MONITOREO DE VISITAS</p>                                                            
                    <table width="30%" align="center">
                        <tr>
                            <th hidden="">(*)PROVINCIA</th><th hidden="">(*)DISTRITO</th><th>(*)PROYECTO</th><!--<th>ACTIVIDAD</th>-->
                        </tr>
                        <tr>
                            <td hidden="">
                                <input type="text" id="txtIdProvinciaMonPO_OTA" maxlength="3" size="5" class="tdCent" />
                                <input type="text" id="txtDescProvinciaMonPO_OTA" readonly class="w70"/>
                            </td>
                            <td hidden="">
                                <input type="text" id="txtIdDistritoMonPO_OTA" maxlength="3" size="5" class="tdCent"/>
                                <input type="text" id="txtDescDistritoMonPO_OTA" readonly class="w70"/>
                            </td>
                            <td>                                
                                <input type="text" id="txtIdProyectoOtassMonPO_OTA" maxlength="3" size="5" class="tdCent" />
                                <input type="text" id="txtDesProyectoOtassMonPO_OTA" readonly class="w70"/>
                            </td>
<!--                            <td>                                
                                <input type="text" id="txtIdActividadMonPO_OTA" maxlength="3" size="5" class="tdCent" />
                                <input type="text" id="txtDesActividadOtassMonPO_OTA" readonly class="w70"/>
                            </td>-->
                        </tr>                        
                    </table>
                    <table width="100%" align="center">
                        <tr>
                            <th>ACTIVIDAD</th><th>PERSONA</th><th>SUMINISTRO</th><th>(*)FECHA INCIO</th><th>(*)FECHA FIN</th>
                        </tr>
                        <tr>
                            <td>                                
                                <input type="text" id="txtIdActividadMonPO_OTA" maxlength="3" size="5" class="tdCent" />
                                <input type="text" id="txtDesActividadOtassMonPO_OTA" readonly/>
                            </td>
                            <td> 
                                <input type="text" id="txtIdPersonaMonPO_OTA" maxlength="8" size="5" class="tdCent" /> 
                                <input type="text" id="txtDesPersonaMonPO_OTA" readonly/>
                            </td>
                            <td> <input type="text" id="txtNumInscripcionMonPO_OTA" maxlength="10" size="15" class="tdCent" /> </td>                            
                            <td> <input type="text" id="txtFechaInicioVisitaMonPO_OTA" maxlength="10" size="15"class="tdCent" /> </td>
                            <td> <input type="text" id="txtFechaFinVisitaMonPO_OTA" maxlength="10" size="15" class="tdCent"/> </td>                            
                        </tr>                        
                    </table>
                    <table width="100%">
                        <tr> <td class="tdCent"> <button type="button" id="btnBuscarVisitasMonPO_OTA" class="clsBtnMonPO_OTA">BUSCAR</button> </td> </tr>                        
                    </table>
                    <br/>
                    <!--PROBANDO ENVIAR FILE A SERVIDOR-->
                    <!--<input type="file" id="archivoMonPO_OTA"/> <button onclick="subirArchivoMonPO_OTA()" >ENVIAR</button>-->                     
                    <hr/><div id="mensajeVisitasMonPO_OTA" class="mensaje"><span class="lbinfo">INGRESE PARAMETROS</span></div><hr/>                   
                    <br/>                    
                    <table id='tbVisitasMonPO_OTA'></table><div id='pTbVisitasMonPO_OTA'></div>                    
                    <br/> 
                    
                    <!--====== PAGOS =====-->
                    
                    <p class="titulo1 ui-widget-header ui-corner-all">MONITOREO DE PAGOS DE SUMINISTROS</p>                                                            
                    
                    <table width="50%" align="center">
                        <tr>
                            <th align="left">ID. PADRON</th><th align="left">FECHA INCIO</th><th align="left">FECHA FIN</th>
                        </tr>
                        <tr>
                            <td> <input type="text" id="txtIdPadronMonPO_OTA" maxlength="10" size="15" class="tdCent" /> </td>                            
                            <td> <input type="text" id="txtFechaInicioPagosSuministrosMonPO_OTA" maxlength="10" size="15"class="tdCent" /> </td>
                            <td> <input type="text" id="txtFechaFinPagosSuministrosMonPO_OTA" maxlength="10" size="15" class="tdCent"/> </td>                            
                        </tr>                        
                    </table>
                    <table width="100%">
                        <!--<tr> <td class="tdCent"> <button type="button" id="btnBuscarPagosSuministrosMonPO_OTA" class="clsBtnMonPO_OTA">BUSCAR</button> </td> </tr>-->                        
                        <tr> <td class="tdCent"> <button type="button" id="btnExportarPagosSuministrosMonPO_OTA" class="clsBtnMonPO_OTA">EXPORTAR</button> </td> </tr>                        
                    </table>
                    <br/>                    
                    <hr/><div id="mensajePagosSuministrosMonPO_OTA" class="mensaje"><span class="lbinfo">INGRESE PARAMETROS</span></div><hr/>                   
                    <br/>                    
                    <table id='tbPagosSuministrosMonPO_OTA'></table><div id='pTbPagosSuministrosMonPO_OTA'></div>                    
                    <br/>
                    
                </div>
            </div>
        </div>                
        
        <script type="text/javascript">
            var listasMonPO_OTA = {                
                usuarioProvincia: ${usuarioProvincia},
                usuarioDistrito: ${usuarioDistrito},
                usuarioZonal: '${usuarioZonal}',
                listaProvincias: ${listaProvincias},
                listaProyectoOtass: ${listaProyectoOtass},
                listaProyectoOtassPersonal: ${listaProyectoOtassPersonal}
            };
            ready_ota_monitoreoProyectosOtass();            
        </script>
    </body>
</html>