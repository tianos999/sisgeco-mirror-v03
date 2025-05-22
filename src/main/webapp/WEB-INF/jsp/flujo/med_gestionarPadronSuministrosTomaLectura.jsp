<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <script src="https://cdn.sheetjs.com/xlsx-0.20.0/package/dist/xlsx.full.min.js"></script>
    </head>
    <body>
        <div id="divGPSTL_MED">
            <div class="toggler">
                <div id="effect" class="ui-widget-content ui-corner-all">
                    <p class="titulo1 ui-widget-header ui-corner-all">GESTIONAR PADRON DE SUMINISTROS PARA TOMA LECTURA</p>
                    <table width="80%" align="center">                       
                        <tr>
                            <th>(*)PROVINCIA</th><th>(*)DISTRITO</th>
                        </tr>
                        <tr>
                            <td>
                                <input type="text"  id="txtIdProvinciaGPSTL_MED" maxlength="3" size="5" class="tdCent" />
                                <input type="text"  id="txtDescProvinciaGPSTL_MED" readonly class="w70"/>
                            </td>
                            <td>
                                <input type="text"  id="txtIdDistritoGPSTL_MED" maxlength="3" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescDistritoGPSTL_MED" readonly class="w70"/>
                            </td>                            
                            <td class="tdCent"> <button type="button" id="btnBuscarGPSTL_MED" class="clsBtnGPSTL_MED">BUSCAR</button> </td>
                        </tr>
                    </table>
                    
                    <br/><hr/><div id="mensajeGPSTL_MED" class="mensaje "><span class="lbinfo">INGRESE PARAMETROS</span></div><hr/>
                    <br/>

                        <div id="tabPadronGPSTL_MED">
                            <br/>
                            <table id='tbPadronesGPSTL_MED'></table><div id='pTbPadronesGPSTL_MED'></div>
                            <br/>
                            <table id='tbPadronDetalleGPSTL_MED'></table><div id='pTbPadronDetalleGPSTL_MED'></div>
                            <br/>
                            <div> <button type="button" id="btnNuevoGPSTL_MED" name="btnNuevoGPSTL_MED">NUEVO PADRON</button> </div>            
                            <div id="divRPSTLD_MED" hidden class="clsDivDet">
                                <table width="40%" align="center">
                                    <tr>
                                        <td><b>(*)Archivo Suministros</b></td>
                                        <td> <input type="file" id="archivoGPSTL_MED" accept=".xls, .xlsx" class="clsTxtGPSTL_MED"/> </td>                            
                                        <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
                                        <td> <button type="button" id="btnCargarArchivoExcelGPSTL_MED" class="clsBtnGPSTL_MED clsTxtGPSTL_MED">CARGAR</button> </td>                                                                                                                          
                                                                                                                          
                                    </tr>
                                </table>
                                <table>
                                    <tr>
                                        <th>(*)Provincia</th><th>(*)Distrito</th><!--<th>(*)ID Persona Asignada</th>--><th>(*)Nombre Padron</th>
                                    </tr>                                    
                                    <td>                                        
                                        <input type="text"  id="txtIdProvincia2GPSTL_MED" maxlength="3" size="3" class="tdCent clsTxtGPSTL_MED clsTxtGPSTL2_MED" readonly=""/>
                                        <input type="text"  id="txtDescProvincia2GPSTL_MED" readonly class="w70"/>
                                    </td>                                    
                                    <td>
                                        <input type="text"  id="txtIdDistrito2GPSTL_MED" maxlength="3" size="3" class="tdCent clsTxtGPSTL_MED clsTxtGPSTL2_MED" readonly="" />
                                        <input type="text"  id="txtDescDistrito2GPSTL_MED" readonly class="w70"/>
                                    </td>                                                                                                                  
<!--                                    <td>
                                        <input type="text" id="txtIdPersonaAsignadaGPSTL_MED" class="tdCent clsTxtGPSTL_MED clsTxtGPSTL2_MED" onkeydown="permiteOnkeyDown(event, 'num_car')" size="4" readonly="">
                                        <input type="text" id="txtDesPersonaAsignadaGPSTL_MED" class="clsTxtGPSTL_MED" readonly onkeydown="permiteOnkeyDown(event, 'num_car')" size="30">
                                    </td>                                    -->
                                    <td>
                                        <input type="text" id="txtNombrePadronGPSTL_MED" size="20" onkeydown="return permiteOnkeyDown(event, 'all')" class="tdCent clsTxtGPSTL_MED clsTxtGPSTL2_MED" readonly="">
                                    </td>
                                </table>
                                
                                <br/><hr/><div id="mensajeDetalleGPSTL_MED" class="mensaje"><span class="lbinfo">CARGUE ARCHIVO EXCEL CON LOS SUMINISTROS</span></div><hr/>
                                <br/>         
                                <table id='tbSuministrosGPSTL_MED'></table><div id='pTbSuministrosGPSTL_MED'></div>
                                <br/>
                                <button type="button" id="btnRegistrarGPSTL_MED" class="clsBtnGPSTL_MED clsTxtGPSTL_MED">REGISTRAR</button>
                                <button type="button" id="btnEliminarGPSTL_MED" class="clsBtnGPSTL_MED clsTxtGPSTL_MED" hidden="">ELIMINAR</button>
                                <button type="button" id="btnLimpiarGPSTL_MED" class="clsBtnGPSTL_MED clsTxtGPSTL_MED">LIMPIAR</button>
                                <button type="button" id="btnCerrarGPSTL_MED" class="clsBtnGPSTL_MED clsTxtGPSTL_MED">CERRAR</button>                    
                                <br/>
                            </div>
                        </div>
                                  
                </div>
            </div>
        </div>
        <div id="dialog-registrarGPSTL_MED"></div>
        <div id="dialog-eliminarGPSTL_MED"></div>            
        <script type="text/javascript">
            var listasGPSTL_MED = {                
                usuarioProvincia: ${usuarioProvincia},
                usuarioDistrito: ${usuarioDistrito},
                usuarioZonal: '${usuarioZonal}',
                listaProvinciasTodos: ${listaProvinciasTodos},
                listaProvincias: ${listaProvincias},
                listaUsuarios: ${listaUsuarios}
            };
            ready_med_gestionarPadronSuministrosTomaLectura();
        </script>
    </body>
</html>