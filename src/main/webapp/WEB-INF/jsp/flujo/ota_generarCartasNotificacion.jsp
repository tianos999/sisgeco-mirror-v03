<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
    </head>
    <body>
        <div id="divGCN_OTA">
            <div class="toggler">
                <div id="effect" class="ui-widget-content ui-corner-all">
                    <p class="titulo1 ui-widget-header ui-corner-all">GENERAR CARTAS DE NOTIFICACION</p>
                    <!--<p class="titulo1 ui-widget-header ui-corner-all">REDACTAR CARTA</p>-->                    
                    <div id="tabs_GCN_OTA" class="h380px w100" >
                        <ul>
                            <li><a id="liSuministrosGCN_OTA" href="#tabSuministrosGCN_OTA">SUMINISTROS</a></li>                        
                            <li><a id="liCartaNotificacionGCN_OTA" href="#tabCartaNotificacionGCN_OTA">CARTA</a></li>
                        </ul>
                        <div id="tabSuministrosGCN_OTA">
                            <table width="40%" align="center">
                                <tr>
                                    <td>(*)Suministros</td>
                                    <td> <input type="file" id="archivoGCN_OTA" accept=".xls, .xlsx"/> </td>
                                    <!--<td> <input type="text"  id="txtSuministrosGCN_OTA" size="20" class="tdCent" /> </td>-->
                                    <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
                                    <td> <button type="button" id="btnCargarArchivoExcelGCN_OTA" onclick="cargarArchivoExcelGCN_OTA()">CARGAR</button> </td>
                                </tr>
                            </table>
                            <br/><hr/><div id="mensajeTabSumGCN_OTA" class="mensaje "><span class="lbinfo">CARGUE ARCHIVO EXCEL CON LOS SUMINISTROS</span></div><hr/>
                            <br/>
                            <table id='tbSuministrosGCN_OTA'></table><div id='pTbSuministrosGCN_OTA'></div>
                        </div>
                        <div id="tabCartaNotificacionGCN_OTA">
                             <!--PLANTILLA DE CARTA DE NOTIFICACION-->
                             <br>
                            <table width="100%" align="center">
                                <tr>
                                    <th>(*)PROVINCIA</th><th>(*)DISTRITO</th><th>(*)PROYECTO</th><th>ACTIVIDAD</th>
                                </tr>
                                <tr>
                                    <td>
                                        <input type="text" id="txtIdProvinciaGCN_OTA" maxlength="3" size="5" class="tdCent" />
                                        <input type="text" id="txtDescProvinciaGCN_OTA" readonly class="w70"/>
                                    </td>
                                    <td>
                                        <input type="text" id="txtIdDistritoGCN_OTA" maxlength="3" size="5" class="tdCent"/>
                                        <input type="text" id="txtDescDistritoGCN_OTA" readonly class="w70"/>
                                    </td>
                                    <td>                                
                                        <input type="text" id="txtIdProyectoOtassGCN_OTA" maxlength="3" size="5" class="tdCent" />
                                        <input type="text" id="txtDesProyectoOtassGCN_OTA" readonly class="w70"/>
                                    </td>
                                    <td>                                
                                        <input type="text" id="txtIdActividadGCN_OTA" maxlength="3" size="5" class="tdCent" />
                                        <input type="text" id="txtDesActividadOtassGCN_OTA" readonly class="w70"/>
                                    </td>
                                </tr>                        
                            </table>
                             <table width="100%" hidden="">
                                 <tr> <td class="tdCent"> <button type="button" id="btnBuscarGCN_OTA" class="clsBtnGCN_OTA">BUSCAR</button> </td> </tr>                        
                            </table>
                            <br/>
                            <br/><hr/><div id="mensajeTabCartaGCN_OTA" class="mensaje"><span class="lbinfo">INGRESE PARAMETROS</span></div><hr/>                   
                            <br/>
                            <br>
                            <table class="w90">
                                <thead>
                                    <tr>
                                        <th class="w20"></th> <th class="w5"></th> <th class="w75"></th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <tr>
                                        <td class="logo" align="center">
                                            <img src="<%= request.getContextPath()%>/resources/imagenes/logoeps.png" width="64" height="48"/><br/>
                                            RUC: 20102762925
                                        </td>
                                        <td colspan="2" class="marg5"><label id="lblCabeceraCartaGCN_OTA" class="lblBold" style="text-decoration: underline"></label></td>
                                    </tr>
                                    <!--<tr>
                                        <td colspan="3"> <label>${usuarioDescDistrito} - PER&Uacute;</label> </td>
                                    </tr>-->
                                    <tr><td></td></tr>
                                    <tr><td></td></tr>
                                    <tr><td></td></tr>
                                    <tr><td></td></tr>
                                    <tr>
                                        <td class="tdIzq"><label class="lblBold">SE&Ntilde;OR</label></td>
                                        <td></td>
                                        <td> <label id="txtNomPdteTrassCartaRemiGCN_OTA" class=""> {nombreTitular} </label> </td>
                                    </tr>
                                    <tr>
                                        <td class="tdIzq"><label class="lblBold">DIRECCI&Oacute;N</label></td>
                                        <td></td>
                                        <td> <label id="lblDireccionPerdioCartaRemiGCN_OTA" class=""> {direccionPredio} </label> </td>
                                    </tr>
                                    <tr>
                                        <td class="tdIzq"><label class="lblBold">ASUNTO</label></td>
                                        <td></td>
                                        <td> <label id="lblAsuntoCartaGCN_OTA" class="textUpper"></label> </td>
                                    </tr>        
                                    <tr>
                                        <td class="tdIzq"><label class="lblBold">REFERENCIA</label></td>
                                        <td></td>
                                        <!--<td> <label id="lblReferenciaCartaGCN_OTA" class="textUpper"></label> </td>-->
                                        <td> <input type="text" id="txtReferenciaCartaGCN_OTA" class="textUpper" size="87"/> </td>
                                    </tr>
                                    <tr > <td class="tdIzq tdTop" style="padding-top: 20px" colspan="3"><label ><b>CUERPO DE LA CARTA</b> (Este texto es editable)</label></td> </tr>
                                    <tr>
                                        <td colspan="3"> <div id="divCuerpoCartaGCN_OTA" contenteditable="true" class="w90" style="border-width: 1px; border-style: solid; line-height: 1.3; font-size: 8pt; height: 300px; text-align : justify; padding: 30px 30px 30px 30px;"></div> 
                                    </tr>
                                </tbody>
                            </table>
                            <br>
                            <table width="100%">
                                <button id="btnGenerarCartaNotificacionGCN_OTA">GENERAR CARTA</button>
                            </table>      
                        </div>
                    </div>                                                           
                    <br>                    
                    <!--=======================================-->
                    
                    <br/>
                </div>
            </div>
        </div>
        <script type="text/javascript">
            var listasGCN_OTA = {                
                usuarioProvincia: ${usuarioProvincia},
                usuarioDistrito: ${usuarioDistrito},
                usuarioZonal: '${usuarioZonal}',
                listaProvincias: ${listaProvincias},
                listaProyectoOtass: ${listaProyectoOtass}
            };
            ready_ota_generarCartasNotificacion();
        </script>
    </body>
</html>