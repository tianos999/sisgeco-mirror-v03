<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <script src="https://cdn.sheetjs.com/xlsx-0.20.0/package/dist/xlsx.full.min.js"></script>
    </head>
    <body>
        <div id="divMPOPa_OTA">
            <div class="toggler">
                <div id="effect" class="ui-widget-content ui-corner-all">
                    <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE PADRONES</p>
                    <table width="80%" align="center">
                        <!--<tr><td>(*)Archivo</td><td><input type="file" id="archivoMPOPa_OTA" size="20" class="tdCent" accept=".xls, .xlsx"/></td></tr>-->
                       <!--<tr><td><button type="button" id="btnSubirArchivoMPOPa_OTA" onclick="subirArchivoPadronesMPOPa_OTA()">SUBIR</button></td></tr>-->
                        <tr>
                            <th>(*)PROVINCIA</th><th>(*)DISTRITO</th><th>(*)PROYECTO</th>
                        </tr>
                        <tr>
                            <td>
                                <input type="text"  id="txtIdProvinciaMPOPa_OTA" maxlength="3" size="5" class="tdCent" />
                                <input type="text"  id="txtDescProvinciaMPOPa_OTA" readonly class="w70"/>
                            </td>
                            <td>
                                <input type="text"  id="txtIdDistritoMPOPa_OTA" maxlength="3" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescDistritoMPOPa_OTA" readonly class="w70"/>
                            </td>
                            <td>                                
                                <input type="text"  id="txtIdProyectoOtassMPOPa_OTA" maxlength="3" size="5" class="tdCent" />
                                <input type="text"  id="txtDesProyectoOtassMPOPa_OTA" readonly class="w70"/>
                            </td>
                        </tr>
                    </table>
                    <table width="100%">
                        <tr> <td class="tdCent"> <button type="button" id="btnBuscarMPOPa_OTA" class="clsBtnMPOPa_OTA">BUSCAR</button> </td> </tr>                        
                    </table>                    
                    <br/><hr/><div id="mensajeMPOPa_OTA" class="mensaje "><span class="lbinfo">INGRESE PARAMETROS</span></div><hr/>
                    <br/>
                    <div id="tabs_MPOPa_OTA" class="h380px w100" >
                        <ul>
                            <li><a id="liPadronBaseMPOPa_OTA" href="#tabPadronBaseMPOPa_OTA">PADRONES BASE</a></li>                        
                            <li><a id="liPadronMPOPa_OTA" href="#tabPadronMPOPa_OTA">PADRONES</a></li>
                        </ul>
                        <div id="tabPadronBaseMPOPa_OTA">
                            <br/>
                            <table id='tbPadronesBaseMPOPa_OTA'></table><div id='pTbPadronesBaseMPOPa_OTA'></div>
                            <br/>
                            <table id='tbPadronBaseDetalleMPOPa_OTA'></table><div id='pTbPadronBaseDetalleMPOPa_OTA'></div>
                        </div>
                        <div id="tabPadronMPOPa_OTA">
                            <br/>
                            <table id='tbPadronesMPOPa_OTA'></table><div id='pTbPadronesMPOPa_OTA'></div>
                            <br/>
                            <table id='tbPadronDetalleMPOPa_OTA'></table><div id='pTbPadronDetalleMPOPa_OTA'></div>
                            <br/>
                            <div> <button type="button" id="btnNuevoMPOPa_OTA" name="btnNuevoMPOPa_OTA">NUEVO PADRON</button> </div>            
                            <div id="divMPOPaD_OTA" hidden class="clsDivDet">
                                <table width="40%" align="center">
                                    <tr>
                                        <td>(*)Archivo Suministros</td>
                                        <td> <input type="file" id="archivoMPOPa_OTA" accept=".xls, .xlsx" class="clsTxtMPOPa_OTA"/> </td>                            
                                        <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
                                        <td> <button type="button" id="btnCargarArchivoExcelMPOPa_OTA" class="clsBtnMPOPa_OTA clsTxtMPOPa_OTA">CARGAR</button> </td>
                                    </tr>
                                </table>
                                <table width="100%" align="center">
                                    <tr hidden="">
                                        <td>(*)ID Padron</td>
                                        <td colspan="2">                                
                                            <label id="txtIdPadronMPOPa_OTA" class="txtLabel clsTxtMPOPa_OTA"></label>
                                        </td>
                                    </tr>
                                    <tr>
                                        <td class="w8">(*)Proyecto Zonal</td>
                                        <td><input type="text" id="txtIdProyectoOtassZonalMPOPa_OTA" class="tdCent clsTxtMPOPa_OTA clsTxtMPOPa2_OTA" onkeydown="permiteOnkeyDown(event, 'num_car')" size="5" readonly=""></td>
                                        <td><input type="text" id="txtDesProyectoOtassZonalMPOPa_OTA" class="w100 clsTxtMPOPa_OTA" readonly onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                                        <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
                                        <td class="w8">(*)ID Persona Asignada</td> 
                                        <td><input type="text" id="txtIdPersonaAsignadaMPOPa_OTA" class="tdCent clsTxtMPOPa_OTA clsTxtMPOPa2_OTA" onkeydown="permiteOnkeyDown(event, 'num_car')" size="5" readonly=""></td>
                                        <td><input type="text" id="txtDesPersonaAsignadaMPOPa_OTA" class="w100 clsTxtMPOPa_OTA" readonly onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                                        <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
                                        <td class="w8">(*)Nombre Padron</td>
                                        <td><input type="text" id="txtNombrePadronMPOPa_OTA" size="30" onkeydown="return permiteOnkeyDown(event, 'all')" class="tdCent clsTxtMPOPa_OTA clsTxtMPOPa2_OTA" readonly=""></td>
                                    </tr> 
                                </table>
                                <br/><hr/><div id="mensajeDetalleMPOPa_OTA" class="mensaje"><span class="lbinfo">CARGUE ARCHIVO EXCEL CON LOS SUMINISTROS</span></div><hr/>
                                <br/>         
                                <table id='tbSuministrosMPOPa_OTA'></table><div id='pTbSuministrosMPOPa_OTA'></div>
                                <br/>
                                <button type="button" id="btnRegistrarMPOPa_OTA" class="clsBtnMPOPa_OTA clsTxtMPOPa_OTA">REGISTRAR</button>
                                <button type="button" id="btnEliminarMPOPa_OTA" class="clsBtnMPOPa_OTA clsTxtMPOPa_OTA" hidden="">ELIMINAR</button>
                                <button type="button" id="btnLimpiarMPOPa_OTA" class="clsBtnMPOPa_OTA clsTxtMPOPa_OTA">LIMPIAR</button>
                                <button type="button" id="btnCerrarMPOPa_OTA" class="clsBtnMPOPa_OTA clsTxtMPOPa_OTA">CERRAR</button>                    
                            </div>
                        </div>
                    </div>                    
                </div>
            </div>
        </div>
        <div id="dialog-registrarMPOPa_OTA"></div>
        <div id="dialog-eliminarMPOPa_OTA"></div>        
        <script type="text/javascript">
            var listasMPOPa_OTA = {                
                usuarioProvincia: ${usuarioProvincia},
                usuarioDistrito: ${usuarioDistrito},
                usuarioZonal: '${usuarioZonal}',
                listaProvincias: ${listaProvincias},
                listaProyectoOtass: ${listaProyectoOtass},
                listaProyectoOtassZonal: ${listaProyectoOtassZonal},     
                listaProyectoOtassPersonal: ${listaProyectoOtassPersonal}
            };
            ready_ota_mantenimientoProyectoOtassPadrones();
        </script>
    </body>
</html>