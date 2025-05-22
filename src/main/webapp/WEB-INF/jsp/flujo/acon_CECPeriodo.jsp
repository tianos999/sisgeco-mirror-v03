<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div>
    <table class="tdCent w85">            
        <thead>
            <tr>
                <th width="50%"></th>
                <th width="0%"></th>
                <th width="50%"></th>                                
            </tr>
        </thead>
        <tbody>
            <tr>
                <td class="tdBot">
                    <table class="tdIzq w100">
                        <thead>
                            <tr>
                                <th width="30%"></th>
                                <th width="20%"></th>
                                <th width="50%"></th>                                
                            </tr> 
                        </thead>
                        <tbody>
                            <tr>
                                <td>(*)PERIODO:</td>
                                <td>
                                    <input id="txtPeriodoCEP_ACon" name="txtPeriodoCEP_ACon" maxlength="6" class="w95" onkeydown="return permiteOnkeyDown(event, 'num');" />
                                </td>
                                <td>                                        
                                </td>
                            </tr>
                            <tr>
                                <td>(*)PROVINCIA:</td>
                                <td>
                                    <input id="txtIdProvinciaCEP_ACon" name="txtIdProvinciaCEP_ACon" maxlength="6" class="w95 tdCent textUpper"/>
                                </td>
                                <td>
                                    <input id="txtDescProvinciaCEP_ACon" name="txtDescProvinciaCEP_ACon" maxlength="6" class="w95" readonly/>
                                </td>
                            </tr>
                            <tr>
                                <td>(*)DISTRITO:</td>
                                <td>
                                    <input id="txtIdDistritoCEP_ACon" name="txtIdDistritoCEP_ACon" maxlength="6" class="w95 tdCent textUpper"/>
                                </td>
                                <td>
                                    <input id="txtDescDistritoCEP_ACon" name="txtDescDistritoCEP_ACon" maxlength="6" class="w95" readonly/>
                                </td>
                            </tr>
                            <tr>
                                <td>&nbsp;&nbsp;&nbsp;&nbsp;SECTOR:</td>
                                <td>
                                    <input id="txtIdSectorCEP_ACon" name="txtIdSectorCEP_ACon" maxlength="6" class="w95 tdCent textUpper"/>
                                </td>
                                <td>
                                    <input id="txtDescSectorCEP_ACon" name="txtDescSectorCEP_ACon" maxlength="6" class="w95" readonly/>
                                </td>
                            </tr>
                            <tr>
                                <td>&nbsp;&nbsp;&nbsp;&nbsp;ZONA:</td>
                                <td>
                                    <input id="txtIdZonaCEP_ACon" name="txtIdZonaCEP_ACon" maxlength="6" class="w95 tdCent textUpper"/>                                        
                                </td>
                                <td>
                                    <input id="txtDescTZonaCEP_ACon" name="txtDescTZonaCEP_ACon" maxlength="6" class="w20 tdCent textUpper" readonly/>
                                    <input id="txtDescZonaCEP_ACon" name="txtDescZonaCEP_ACon" maxlength="6" class="w70" readonly/>
                                </td>
                            </tr>
                            <tr>
                                <td>&nbsp;&nbsp;&nbsp;&nbsp;V&Iacute;A:</td>
                                <td>
                                    <input id="txtIdViaCEP_ACon" name="txtIdViaCEP_ACon" maxlength="6" class="w95 tdCent textUpper"/>
                                </td>
                                <td>
                                    <input id="txtDescTViaCEP_ACon" name="txtDescTViaCEP_ACon" maxlength="6" class="w20 tdCent textUpper" readonly/>
                                    <input id="txtDescViaCEP_ACon" name="txtDescViaCEP_ACon" maxlength="6" class="w70" readonly/>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </td>
                <td>
                </td>
                <td class="tdBot">
                    <table class="tdIzq w100">
                        <thead>
                            <tr>
                                <th width="40%"></th>
                                <th width="20%"></th>
                                <th width="40%"></th>                                 
                            </tr> 
                        </thead>
                        <tbody>                               
                            <tr>
                                <td>CATEGOR&Iacute;AS</td>
                                <td>
                                    <input id="txtIdCategoriaCEP_ACon" name="txtIdCategoriaCEP_ACon" maxlength="6" class="w95 tdCent textUpper"/>
                                </td>
                                <td>
                                    <input id="txtDescCategoriaCEP_ACon" name="txtDescCategoriaCEP_ACon" maxlength="6" class="w95" readonly/>
                                </td>
                            </tr>
                            <tr>
                                <td>GRUPOS</td>
                                <td>
                                    <input id="txtIdGrupoCEP_ACon" name="txtIdGrupoCEP_ACon" maxlength="6" class="w95 tdCent textUpper"/>
                                </td>
                                <td>
                                    <input id="txtDescGrupoCEP_ACon" name="txtDescGrupoCEP_ACon" maxlength="6" class="w95" readonly/>
                                </td>
                            </tr>
                            <tr>
                                <td>PROB. SUBREGS:</td>
                                <td>
                                    <input id="txtIdProbSubCEP_ACon" name="txtIdProbSubCEP_ACon" maxlength="6" class="w95 tdCent textUpper"/>
                                </td>
                                <td>
                                    <input id="txtDescProbSubCEP_ACon" name="txtDescProbSubCEP_ACon" maxlength="6" class="w95" readonly/>
                                </td>
                            </tr>
                            <tr>
                                <td>VOL.PROM.>=:</td>
                                <td colspan="2">
                                    <input id="txtVolPromCEP_ACon" name="txtVolPromCEP_ACon" maxlength="6" class="w40" onkeydown="return permiteOnkeyDown(event, 'num');" value="0"/>
                                </td>
                            </tr>
                            <tr>
                                <td>FECHA INSTA.(<=):</td>
                                <td colspan="2">
                                    <input id="txtFecInsCEP_ACon" name="txtFecInsCEP_ACon" maxlength="6" class="w40"/>
                                </td>                                
                            </tr>
                        </tbody>
                    </table>
                </td>
            </tr>
        </tbody>
    </table>
    <br><br>
    <div>
        <button type="button"  id="btnConsultarCEP_ACon" name="btnConsultarCEP_ACon" >CONSULTAR</button>
        <button type="button"  id="btnExportarCEP_ACon" name="btnExportarCEP_ACon" >EXPORTAR</button>
    </div>
    <br>
    <table width="100%" align="center">
        <tr>
            <td>
                <div id="divListCEP_ACon" align="center" style="margin-bottom:5px ; margin-top: 5px;  width:100%;height:440px  ">
                    <table id="listCEP_ACon" align="center"></table>
                    <div id="plistCEP_ACon"  align="center"></div>
                </div>
            </td>
        </tr>
    </table>
</div>