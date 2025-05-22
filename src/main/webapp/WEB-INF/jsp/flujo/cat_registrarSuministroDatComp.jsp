
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<p></p>
<table  width="100%" align="center" cellspacing="5">
    <caption style="width: 100%;"> <div align="left"><B> DATOS DE ABASTECIMIENTO </B> </div><hr></caption>                           
    <tbody>        
        <c:if test="${datosSuministro.tipoServicio eq '1' or datosSuministro.tipoServicio eq '2'}"> 
            <tr><td width="100%">
                    <div class="divConAguaRS_Cat" >
                        <table cellspacing="5"  width="100%"  align="center">
                            <thead><tr><th width="20%"></th>
                                    <th width="5%"></th>
                                    <th width="20%"></th>
                                    <th width="5%"></th>
                                    <th width="20%"></th>
                                    <th width="5%"></th>
                                    <th width="20%"></th>
                                </tr></thead>
                            <tbody>
                                <tr>
                                    <td>(*)TIPO DE AB. DE AGUA</td>
                                    <td><input type="text"  id="txtIdTipoAbasAguaDatComp_Cat" name="txtIdTipoAbasAguaDatComp_Cat"  style="width: 100%;"  maxlength="3" class="rstConAguaRS_Cat tdCent" tabindex="1" /></td>
                                    <td><input type="text"  id="txtDescTipoAbasAguaDatComp_Cat" name="txtDescTipoAbasAguaDatComp_Cat"  style="width: 100%;" readonly  maxlength="" class="rstConAguaRS_Cat"/></td>
                                    <td></td>
                                    <td align="left">(*)SECTOR AGUA</td>
                                    <td><input type="text" id="txtIdSectorAbasAguaDatComp_Cat" name="txtIdSectorAbasAguaDatComp_Cat"  style="width: 100%;"  maxlength="3" class="rstConAguaRS_Cat tdCent" tabindex="2" /></td>
                                    <td><input type="text" id="txtDescSectorAbasAguaDatComp_Cat" name="txtDescSectorAbasAguaDatComp_Cat"  style="width: 100%;" readonly  maxlength="" class="rstConAguaRS_Cat"/></td>
                                </tr></tbody>
                        </table></div>
                </td>
            </tr>
        </c:if>

        <c:if test="${datosSuministro.tipoServicio eq '1' or datosSuministro.tipoServicio eq '3'}"> 
            <tr><td width="100%">
                    <div class="divConDesRS_Cat"><table width="100%" cellspacing="5" align="center" >
                            <thead><tr><th width="20%"></th>
                                    <th width="5%"></th>
                                    <th width="20%"></th>
                                    <th width="5%"></th>
                                    <th width="20%"></th>
                                    <th width="5%"></th>
                                    <th width="20%"></th></tr></thead>
                            <tbody>
                                <tr>
                                    <td>(*)TIPO DE RECEPCI&Oacute;N DE DESAG&Uuml;E</td>
                                    <td><input type="text" id="txtIdTipoAbasDesagueDatComp_Cat" name="txtIdTipoAbasDesagueDatComp_Cat"  style="width: 100%;"  maxlength="3" class="tdCent rstConDesaRS_Cat "/></td>
                                    <td><input type="text" id="txtDescTipoAbasDesagueDatComp_Cat" name="txtDescTipoAbasDesagueDatComp_Cat"  style="width: 100%;" readonly maxlength="" class="rstConDesaRS_Cat"/></td>
                                    <td></td>
                                    <td align="left">(*)SECTOR DE DESAG&Uuml;E</td>
                                    <td><input type="text" id="txtIdSectorAbasDesagueDatComp_Cat" name="txtIdSectorAbasDesagueDatComp_Cat"  style="width: 100%;"  maxlength="3" class="tdCent rstConDesaRS_Cat " /></td>
                                    <td><input type="text" id="txtDescSectorAbasDesagueDatComp_Cat" name="txtDescSectorAbasDesagueDatComp_Cat"  style="width: 100%;" readonly  maxlength="" class="rstConDesaRS_Cat"/></td>
                                </tr></tbody>
                        </table></div>
                </td>
            </tr>
        </c:if>
    </tbody>
</table>
<table cellspacing="5" align="center" width="100%" id="tbAguaDesague">
    <thead>
        <tr>
            <c:if test="${datosSuministro.tipoServicio eq '1' }"> 
                <th id="tbADThA" width="48%"></th><th id="tbADThE" width="4%"></th><th id="tbADThD" width="48%"></th>
            </c:if>
            <c:if test="${datosSuministro.tipoServicio eq '2'}"> 
                <th id="tbADThA" width="25%"></th><th id="tbADThE" width="48%"></th><th id="tbADThD" width="25%"></th>
            </c:if>
            <c:if test="${datosSuministro.tipoServicio eq '3'}"> 
                <th id="tbADThA" width="25%"></th><th id="tbADThE" width="48%"></th><th id="tbADThD" width="25%"></th>
            </c:if>            
        </tr>
    </thead>
    <tbody>
        <tr>
            <c:if test="${datosSuministro.tipoServicio eq '2' or datosSuministro.tipoServicio eq '3'}"> 
                <td></td>
            </c:if>    
            <c:if test="${datosSuministro.tipoServicio eq '1' or datosSuministro.tipoServicio eq '2'}" > 
                <td class="tdTop">
                    <div class="divConAguaRS_Cat" >
                        <table width="100%" cellspacing="5" align="center" id="tbADAgua">
                            <caption style="width: 100%;" id="tbADAguaC"> <div align="left"><B> CONEXI&Oacute;N DE AGUA </B></div><hr></caption>
                            <thead>
                                <tr>
                                    <th width="45%"></th>
                                    <th width="10%"></th>
                                    <th width="45%"></th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td>(*)ORIGEN CONEXI&Oacute;N F&Iacute;SICA</td>
                                    <td align="right"><input type="text" id="txtIdOCFConAguaDatComp_Cat" name="txtIdOCFConAguaDatComp_Cat" style="width: 100%;"  maxlength="3" class="rstConDesaRS_Cat tdCent" disabled/></td>
                                    <td><input type="text" id="txtDescOCFConAguaDatComp_Cat" name="txtDescOCFConAguaDatComp_Cat"  style="width: 100%;" class="rstConDesaRS_Cat" readonly/></td>
                                </tr>
                                <tr>
                                    <td>(*)FECHA CONEXI&Oacute;N</td>
                                    <td colspan="2"><input type="text" maxlength="10" id="txtFechaConAguaDatCompRUF_Cat" name="txtFechaConAguaDatCompRUF_Cat" class="w100 rstConAguaRS_Cat "  /></td>
                                </tr>
                                <tr>
                                    <td>(*)DI&Aacute;METRO DE CONEXI&Oacute;N</td>
                                    <td align="right"><input type="text" id="txtIdDiamConAguaDatComp_Cat" name="txtIdDiamConAguaDatComp_Cat" style="width: 100%;"  maxlength="" class="rstConAguaRS_Cat tdCent" disabled/></td>
                                    <td><input type="text" id="txtDescDiamConAguaDatComp_Cat" name="txtDescDiamConAguaDatComp_Cat"  style="width: 100%;"  maxlength=""class="rstConAguaRS_Cat" disabled  readonly/></td>
                                </tr>
                                <tr>
                                    <td>(*)CARACTER&Iacute;STICA</td>
                                    <td align="right"><input type="text" id="txtIdCaratAguaDatComp_Cat" name="txtIdCaratAguaDatComp_Cat" style="width: 100%;"  maxlength="" class="rstConAguaRS_Cat tdCent" tabindex="3"  /></td>
                                    <td><input type="text" id="txtDescCaratAguaDatComp_Cat" name="txtDescCaratAguaDatComp_Cat"  style="width: 100%;"  maxlength="" readonly class="rstConAguaRS_Cat" /></td>
                                </tr>
                                <tr>
                                    <td>(*)SITUACI&Oacute;N ACTUAL</td>
                                    <td align="right"><input type="text" id="txtIdSitActAguaDatComp_Cat" name="txtIdSitActAguaDatComp_Cat" style="width: 100%;"  maxlength="" class="rstConAguaRS_Cat tdCent" disabled /></td>
                                    <td><input type="text" id="txtDescSitActAguaDatComp_Cat" name="txtDescSitActAguaDatComp_Cat"  style="width: 100%;"  maxlength="" readonly class="rstConAguaRS_Cat" disabled /> </td>
                                </tr>
                                <tr>
                                    <td>(*)MATERIAL</td>
                                    <td align="right"><input type="text" id="txtIdMatAguaDatComp_Cat" name="txtIdMatAguaDatComp_Cat" style="width: 100%;"  maxlength="" class="rstConAguaRS_Cat tdCent" tabindex="4" /></td>
                                    <td><input type="text" id="txtDescMatAguaDatComp_Cat" name="txtDescMatAguaDatComp_Cat"  style="width: 100%;"  maxlength="" readonly class="rstConAguaRS_Cat"  /> </td>
                                </tr>
                                <tr>
                                    <td>(*)DI&Aacute;METRO DE RED</td>
                                    <td align="right"><input type="text" id="txtIdDiamRedAguaDatComp_Cat" name="txtIdDiamRedAguaDatComp_Cat" style="width: 100%;"  maxlength="" class="rstConAguaRS_Cat tdCent" tabindex="5" /></td>
                                    <td><input type="text" id="txtDescDiamRedAguaDatComp_Cat" name="txtDescDiamRedAguaDatComp_Cat"  style="width: 100%;"  maxlength="" readonly class="rstConAguaRS_Cat"  /> </td>
                                </tr>
                                <tr>
                                    <td>(*)MATERIAL DE LA CAJA</td>
                                    <td align="right"><input type="text" id="txtIdMatCajaAguaDatComp_Cat" name="txtIdMatCajaAguaDatComp_Cat" style="width: 100%;"  maxlength="" class="rstConAguaRS_Cat tdCent" tabindex="6" /></td>
                                    <td><input type="text" id="txtDescMatCajaAguaDatComp_Cat" name="txtDescMatCajaAguaDatComp_Cat"  style="width: 100%;"  maxlength="" readonly class="rstConAguaRS_Cat"  /> </td>
                                </tr>
                                <tr>
                                    <td>(*)UBICACI&Oacute;N DE LA CAJA</td>
                                    <td align="right"><input type="text" id="txtIdUbiCajaAguaDatComp_Cat" name="txtIdUbiCajaAguaDatComp_Cat" style="width: 100%;"  maxlength="" class="rstConAguaRS_Cat tdCent" tabindex="7"  /></td>
                                    <td><input type="text" id="txtDescUbiCajaAguaDatComp_Cat" name="txtDescUbiCajaAguaDatComp_Cat"  style="width: 100%;"  maxlength="" readonly class="rstConAguaRS_Cat"  /> </td>
                                </tr>
                                <tr>
                                    <td>(*)MARCO TAPA</td>
                                    <td align="right"><input type="text" id="txtIdMarcoTapaAguaDatComp_Cat" name="txtIdMarcoTapaAguaDatComp_Cat" style="width: 100%;"  maxlength="" class="rstConAguaRS_Cat tdCent" tabindex="7"  /></td>
                                    <td><input type="text" id="txtDescMarcoTapaAguaDatComp_Cat" name="txtDescMarcoTapaAguaDatComp_Cat"  style="width: 100%;"  maxlength="" readonly class="rstConAguaRS_Cat"  /> </td>
                                </tr>
                                <tr>
                                    <td>(*)ENTIDAD EJECUTORA</td>
                                    <td align="right"><input type="text" id="txtIdEntEjecAguaDatComp_Cat" name="txtIdEntEjecAguaDatComp_Cat" style="width: 100%;"  maxlength="" class="rstConAguaRS_Cat tdCent"  tabindex="8" /></td>
                                    <td><input type="text" id="txtDescEntEjecAguaDatComp_Cat" name="txtDescEntEjecAguaDatComp_Cat"  style="width: 100%;"  maxlength="" readonly class="rstConAguaRS_Cat" /> </td>
                                </tr>
                                <tr>
                                    <td>DISTANCIA CAJA AL PREDIO</td> 
                                    <td align="right"><input type="text"  id="txtDistanciaCajaAguaAlPredioDatComp_Cat" style="width: 100%;" maxlength="5"  name="txtDistanciaCajaAguaAlPredioDatComp_Cat" class="rstConAguaRS_Cat" onkeydown="return permiteOnkeyDown(event,'num');"/></td>
                                    <td>m</td>
                                </tr>
                                <tr>
                                    <td>(*)LONGITUD</td>
                                    <td align="right"><input type="text" id="txtLongAguaDatComp_Cat" name="txtLongAguaDatComp_Cat" style="width: 100%;"  maxlength="5" class="rstConAguaRS_Cat" disabled /></td>
                                    <td>m</td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                </td>
            </c:if>
            <c:if test="${datosSuministro.tipoServicio eq '1'}">
                <td></td>
            </c:if>
            <c:if test="${datosSuministro.tipoServicio eq '1' or datosSuministro.tipoServicio eq '3'}">                
                <td>
                    <div class="divConDesRS_Cat" >
                        <table width="100%" cellspacing="5" align="center" id="tbADDesgue">
                            <caption style="width: 100%;" id="tbADDesagueC"> <div align="left"><B> CONEXI&Oacute;N DE DESAG&Uuml;E</B></div><hr></caption>
                            <thead>
                                <tr>
                                    <th width="45%"></th>
                                    <th width="10%"></th>
                                    <th width="45%"></th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td>(*)ORIGEN CONEXI&Oacute;N F&Iacute;SICA</td>
                                    <td align="right"><input type="text" id="txtIdOCFConDesaDatComp_Cat" name="txtIdOCFConDesaDatComp_Cat" style="width: 100%;"  maxlength="3" class="rstConDesaRS_Cat tdCent" tabindex="9" disabled/></td>
                                    <td><input type="text" id="txtDescOCFConDesaDatComp_Cat" name="txtDescOCFConDesaDatComp_Cat"  style="width: 100%;"  class="rstConDesaRS_Cat" readonly/></td>
                                </tr>
                                <tr>
                                    <td>(*)FECHA CONEXI&Oacute;N</td>
                                    <td colspan="2"><input type="text" maxlength="10" id="txtFechaConDesaDatCompRUF_Cat" name="txtFechaConDesaDatCompRUF_Cat" class="w100 rstConDesaRS_Cat"  tabindex="10" /></td>
                                </tr>
                                <tr>
                                    <td>(*)DI&Aacute;METRO DE CONEXI&Oacute;N</td>
                                    <td align="right"><input type="text" id="txtIdDiamConDesaDatComp_Cat" name="txtIdDiamConDesaDatComp_Cat" style="width: 100%;"  maxlength="" class="rstConDesaRS_Cat tdCent" disabled/></td>
                                    <td><input type="text" id="txtDescDiamConDesaDatComp_Cat" name="txtDescDiamConDesaDatComp_Cat"  style="width: 100%;"  maxlength="" readonly class="rstConDesaRS_Cat" disabled/></td>
                                </tr>
                                <tr>
                                    <td>(*)CARACTER&Iacute;STICA</td>
                                    <td align="right"><input type="text" id="txtIdCaratDesaDatComp_Cat" name="txtIdCaratDesaDatComp_Cat" style="width: 100%;"  maxlength="" class="rstConDesaRS_Cat tdCent" tabindex="11" /></td>
                                    <td><input type="text" id="txtDescCaratDesaDatComp_Cat" name="txtDescCaratDesaDatComp_Cat"  style="width: 100%;"  maxlength="" readonly class="rstConDesaRS_Cat" /></td>
                                </tr>
                                <tr>
                                    <td>(*)SITUACI&Oacute;N ACTUAL</td>
                                    <td align="right"><input type="text" id="txtIdSitActDesaDatComp_Cat" name="txtIdSitActDesaDatComp_Cat" style="width: 100%;"   class="rstConDesaRS_Cat tdCent" disabled/></td>
                                    <td><input type="text" id="txtDescSitActDesaDatComp_Cat" name="txtDescSitActDesaDatComp_Cat"  style="width: 100%;"   readonly class="rstConDesaRS_Cat" disabled/> </td>
                                </tr>
                                <tr>
                                    <td>(*)MATERIAL</td>
                                    <td align="right"><input type="text" id="txtIdMatDesaDatComp_Cat" name="txtIdMatDesaDatComp_Cat" style="width: 100%;"  maxlength="" class="rstConDesaRS_Cat tdCent" tabindex="12"/></td>
                                    <td><input type="text" id="txtDescMatDesaDatComp_Cat" name="txtDescMatDesaDatComp_Cat"  style="width: 100%;"  maxlength="" readonly class="rstConDesaRS_Cat" /> </td>
                                </tr>
                                <tr>
                                    <td>(*)DI&Aacute;METRO DE RED</td>
                                    <td align="right"><input type="text" id="txtIdDiamRedDesaDatComp_Cat" name="txtIdDiamRedDesaDatComp_Cat" style="width: 100%;"  maxlength="" class="rstConDesaRS_Cat tdCent" tabindex="13"/></td>
                                    <td><input type="text" id="txtDescDiamRedDesaDatComp_Cat" name="txtDescDiamRedDesaDatComp_Cat"  style="width: 100%;"  maxlength="" readonly class="rstConDesaRS_Cat"/> </td>
                                </tr>
                                <tr>
                                    <td>(*)MATERIAL DE LA CAJA</td>
                                    <td align="right"><input type="text" id="txtIdMatCajaDesaDatComp_Cat" name="txtIdMatCajaDesaDatComp_Cat" style="width: 100%;"  maxlength="" class="rstConDesaRS_Cat tdCent" tabindex="14"/></td>
                                    <td><input type="text" id="txtDescMatCajaDesaDatComp_Cat" name="txtDescMatCajaDesaDatComp_Cat"  style="width: 100%;"  maxlength="" readonly class="rstConDesaRS_Cat"/> </td>
                                </tr>
                                <tr>
                                    <td>(*)UBICACI&Oacute;N DE LA CAJA</td>
                                    <td align="right"><input type="text" id="txtIdUbiCajaDesaDatComp_Cat" name="txtIdUbiCajaDesaDatComp_Cat" style="width: 100%;"  maxlength="" class="rstConDesaRS_Cat tdCent" tabindex="15"/></td>
                                    <td><input type="text" id="txtDescUbiCajaDesaDatComp_Cat" name="txtDescUbiCajaDesaDatComp_Cat"  style="width: 100%;"  maxlength="" readonly class="rstConDesaRS_Cat"/> </td>
                                </tr>
                                <tr>
                                    <td>(*)TIPO DE RECEPCION DE DESAG&Uuml;E</td>
                                    <td align="right"><input type="text" id="txtIdTipoDesADesaDatComp_Cat" name="txtIdTipoDesADesaDatComp_Cat" style="width: 100%;"   class="rstConDesaRS_Cat tdCent" disabled/></td>
                                    <td ><input type="text" id="txtDescTipoDesADesaDatComp_Cat" name="txtDescTipoDesADesaDatComp_Cat"  style="width: 100%;"   readonly class="rstConDesaRS_Cat"/> </td>
                                </tr>
                                <tr>
                                    <td>(*)ENTIDAD EJECUTORA</td>
                                    <td align="right"><input type="text" id="txtIdEntEjecDesaDatComp_Cat" name="txtIdEntEjecDesaDatComp_Cat" style="width: 100%;"  maxlength="" class="rstConDesaRS_Cat tdCent" tabindex="16"/></td>
                                    <td><input type="text" id="txtDescEntEjecDesaDatComp_Cat" name="txtDescEntEjecDesaDatComp_Cat"  style="width: 100%;"  maxlength="" readonly class="rstConDesaRS_Cat"/> </td>
                                </tr>
                                <tr>
                                    <td >MARCO TAPA</td> 
                                    <td align="right"><input type="text"  id="txtMarcoTapaDesaDatComp_Cat" name="txtMarcoTapaDesaDatComp_Cat" style="width: 100%" class="rstConDesaRS_Cat tdCent" /></td>
                                    <td><input type="text"  id="txtDescMarcoTapaDesaDatComp_Cat"  readonly="" name="txtDescMarcoTapaDesaDatComp_Cat" style="width: 100%" class="rstConDesaRS_Cat"/></td>
                                </tr>
                                <tr>
                                    <td >ESTADO DE LA CAJA</td>
                                    <td align="right"><input type="text"  id="txtEstadoCajaDesagueDesaDatComp_Cat" name="txtEstadoCajaDesagueDesaDatComp_Cat" style="width: 100%" class="rstConDesaRS_Cat tdCent" /> </td>
                                    <td><input type="text"  id="txtDescEstadoCajaDesagueDesaDatComp_Cat" readonly="" name="txtDescEstadoCajaDesagueDesaDatComp_Cat" style="width: 100%" class="rstConDesaRS_Cat"/></td>
                                </tr>
                                <tr>
                                    <td >TIPO DE CAJA</td>
                                    <td align="right"><input type="text"  id="txtTipoCajaDesagueDesaDatComp_Cat" name="txtTipoCajaDesagueDesaDatComp_Cat" style="width: 100%" class="rstConDesaRS_Cat tdCent"/></td>
                                    <td><input type="text"  id="txtDescTipoCajaDesagueDesaDatComp_Cat" readonly="" name="txtDescTipoCajaDesagueDesaDatComp_Cat" style="width: 100%" class="rstConDesaRS_Cat"/></td>
                                </tr>
                                <tr>
                                    <td>DISTANCIA CAJA AL PREDIO</td> 
                                    <td align="right"><input type="text"  id="txtDistanciaCajaDesagueAlPredioDatComp_Cat" style="width: 100%;" maxlength="5"  name="txtDistanciaCajaDesagueAlPredioDatComp_Cat" class="rstConDesaRS_Cat" onkeydown="return permiteOnkeyDown(event,'num');"/></td>
                                    <td>m</td>
                                </tr>
                                <tr>
                                    <td>(*)LONGITUD</td>
                                    <td align="right"><input type="text" id="txtLongDesaDatComp_Cat" name="txtLongDesaDatComp_Cat" style="width: 100%;"  maxlength="3" class="rstConDesaRS_Cat" disabled/></td>
                                    <td>m</td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                </td>
            </c:if>
            <c:if test="${datosSuministro.tipoServicio eq '2' or datosSuministro.tipoServicio eq '3'}"> 
                <td></td>
            </c:if>    
        </tr>
    </tbody>
</table>

<script type="text/javascript" language="javascript">
    $(document).ready(function(){
        var listas={
            idProvincia:${idProvincia},
            idDistrito:${idDistrito},
            listaSectorAgua:${listaSectorAgua},
            listaSectorDesague:${listaSectorDesague},            
            listaOCFDatComp:${listaOCFDatComp},
            listaTipoAbasteAguaDatComp:${listaTipoAbasteAguaDatComp},
            listaDiametroConAguaDatComp:${listaDiametroConAguaDatComp},
            listaDiametroRedConAguaDatComp:${listaDiametroRedConAguaDatComp},
            listaCaracConexAguaDatComp:${listaCaracConexAguaDatComp},
            listaSituacionAguaDatComp:${listaSituacionAguaDatComp},
            listaMarcoTapaAguaDatComp:${listaMarcoTapaAguaDatComp},
            listaMaterialConaguaDatComp:${listaMaterialConaguaDatComp},            
            listaMaterialCajaAguaDatComp:${listaMaterialCajaAguaDatComp},
            listaUbicacionCajaAguaDatComp:${listaUbicacionCajaAguaDatComp},
            listaEntidadesEjecutorasDatComp:${listaEntidadesEjecutorasDatComp},            
            listaTipoAbasteDesagueDatComp:${listaTipoAbasteDesagueDatComp},
            listaDiametroConDesaDatComp:${listaDiametroConDesaDatComp},
            listaDiametroRedConDesaDatComp:${listaDiametroRedConDesaDatComp},
            listaCaracConexDesagueDatComp:${listaCaracConexDesagueDatComp},
            listaTipoDesagueDatComp:${listaTipoDesagueDatComp},
            listaMaterialDesagueDatComp:${listaMaterialDesagueDatComp},                                                         
            listaMaterialCajaDesagueDatComp:${listaMaterialCajaDesagueDatComp},        
            listaUbicacionCajaDesagueDatComp:${listaUbicacionCajaDesagueDatComp},
            listaEstadoDesagueDatComp:${listaEstadoDesagueDatComp},
            listaTipoCajaDesagueDatComp:${listaTipoCajaDesagueDatComp}
        };
        after_ready_cat_registrarSuministroDatComp(${datosSuministro.tipoServicio},listas);    
    });        
</script>
