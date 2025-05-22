<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="consultarSumiPorCodCatatral">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONSULTAR SUMINISTRO POR C&Oacute;DIGO CATASTRAL</p>                        

            <p></p>
            <hr><div id="mensajeCSCC_Cat" class="mensaje" ><span class="lbinfo">COMPLETE LA INFORMACI&Oacute;N CATASTRAL PARA BUSCAR SUMINISTROS</span></div><hr>
            <br />
            <form id="formCSCC_Cat">
                <table width="100%" align="center" cellspacing="5">
                    <tr>
                        <td align="center"><label for="txtProvinciaCSCC_Cat">(*)PROVINCIA</label></td>
                        <td align="center"><label for="txtDistritoCSCC_Cat">(*)DISTRITO</label></td>
                        <td align="center"><label for="txtSectorCSCC_Cat">(*)SECTOR</label></td>
                        <td align="center"><label for="txtManzanaCSCC_Cat">(*)MANZANA</label></td>
                        <td align="center"><label for="txtLoteCSCC_Cat">LOTE</label></td>
                        <td align="center"><label for="txtSubLoteCSCC_Cat">SUBLOTE</label></td>
                        <td rowspan="2" align="center" valign="middle" ><br />
                            <button type="button" id="btnBuscarCSCC_Cat" name="btnBuscarCSCC_Cat" title="BUSCAR " >Buscar suministros</button>
                            <button type="button" id="btnReiniciarCSCC_Cat" name="btnReiniciarCSCC_Cat" title="REINICIAR " >Reiniciar</button></td>
                    </tr>
                    <tr >
                        <td align="center"><input type="text" id="txtProvinciaCSCC_Cat" size="6" class="tdCent rstConsultarCSCC_Cat" name="txtProvinciaCSCC_Cat" /></td>
                        <td align="center"><input type="text" id="txtDistritoCSCC_Cat" size="6" class="tdCent rstConsultarCSCC_Cat" name="txtDistritoCSCC_Cat" /></td>
                        <td align="center"><input type="text" id="txtSectorCSCC_Cat" size="6" class="tdCent rstConsultarCSCC_Cat" name="txtSectorCSCC_Cat" /></td>
                        <td align="center"><input type="text" id="txtManzanaCSCC_Cat" size="6" class="tdCent rstConsultarCSCC_Cat" name="txtManzanaCSCC_Cat" /></td>
                        <td align="center"><input type="text" id="txtLoteCSCC_Cat" size="6" maxlength="5" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent rstConsultarCSCC_Cat" name="txtLoteCSCC_Cat" /></td>
                        <td align="center"><input type="text" id="txtSubLoteCSCC_Cat" size="6" maxlength="5" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent rstConsultarCSCC_Cat" name="txtSubLoteCSCC_Cat" /></td>

                    </tr>
                    <tr class="displayNone">
                        <td align="center"><input type="hidden" id="hddProvinciaCSCC_Cat" size="8" class="tdCent" name="hddProvinciaCSCC_Cat" /></td>
                        <td align="center"><input type="hidden" id="hddDistritoCSCC_Cat" size="8" class="tdCent" name="hddDistritoCSCC_Cat" /></td>
                        <td align="center"><input type="hidden" id="hddSectorCSCC_Cat" size="8" class="tdCent" name="hddSectorCSCC_Cat" /></td>
                        <td align="center"><input type="hidden" id="hddManzanaCSCC_Cat" size="8" class="tdCent" name="hddManzanaCSCC_Cat" /></td>
                        <td align="center"><input type="hidden" id="hddLoteCSCC_Cat" size="8" class="tdCent" name="hddLoteCSCC_Cat" /></td>
                        <td align="center"><input type="hidden" id="hddSubLoteCSCC_Cat" size="8" class="tdCent" name="hddSubLoteCSCC_Cat" /></td>
                        <td align="center"><input type="text" id="txtDescProvinciaCSCC_Cat" name="txtDescProvinciaCSCC_Cat" disabled/></td>
                        <td align="center"><input type="text" id="txtDescDistritoCSCC_Cat"  name="txtDescDistritoCSCC_Cat" disabled/></td>
                        <td align="center"><input type="text" id="txtDescSectorCSCC_Cat"  name="txtDescSectorCSCC_Cat" disabled/></td>
                        <td align="center"><input type="text" id="txtDescManzanaCSCC_Cat"  name="txtDescManzanaCSCC_Cat" disabled/></td>
                    </tr>
                </table>
            </form>
            <p></p>
            <div id="divTablaSuministroCSCC_Cat"></div>
            <p></p>
            <button type="button" id="btnImprimirReporteCSCC_Cat" name="btnImprimirReporteCSCC_Cat" title="IMPRIMIR REPORTE" disabled>IMPRIMIR REPORTE</button>
        </div>
    </div>
    <script type="text/javascript">
        inicializar_cat_consultarSuministroPorCodCat();
        $(document).ready(function(){
            after_ready_cat_consultarSuministroPorCodCat(${listaProvincias},${usuarioProvincia},'${usuarioDistrito}');            
        });
    </script>