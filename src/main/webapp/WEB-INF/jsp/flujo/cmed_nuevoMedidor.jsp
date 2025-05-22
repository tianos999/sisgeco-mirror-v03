<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<div id="registrarMedidorPadre">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO DE NUEVO MEDIDOR</p>

            <table width="100%" cellspacing="3" align="center">
                <tr>
                    <td></td>
                    <td align="center">
                        C&Oacute;DIGO DEL MEDIDOR
                        &nbsp;&nbsp;
                        <input type="text" id="txtCodMedidorNM" name="txtCodMedidorNM" onkeydown="return permiteOnkeyDown(event,'num_car');" maxlength="20" size="40" value="${idMedidor}" style="text-align:center;" title="INGRESE C&Oacute;DIGO DEL MEDIDOR" />
                        &nbsp;&nbsp;
                        <button type="button" id="buscarNM" name="buscarNM" title="BUSCAR EL MEDIDOR">BUSCAR</button>
                        &nbsp;&nbsp;<input type="checkbox" id="chkmasivoNM" name="chkmasivoNM" title="HACER MASIVO EL REGISTRO DE MEDIDORES"/>
                        <label for="chkmasivoNM">&#191; MASIVO ?</label>
                    </td>
                </tr>
            </table>
            <hr><div id="mensaNM" class="mensaje" ><span class="lbinfo">LOS CAMPOS CON (*) SON OBLIGATORIOS</span></div><hr>
            <br />
            <div id="tabsNM" align="center" class=" h380px w100">
                <ul>
                    <li><a href="#tabs-1">Datos generales</a></li>
                </ul>
                <div id="tabs-1">
                    <form action=""  id="frmMedidorNuevo">
                        <table width="85%" align="center">
                            <tr class="h20px">
                                <td colspan="3" class="tdDer">
                                    C&Oacute;DIGO DEL MEDIDOR :
                                </td>
                                <td colspan="3" class="tdIzq">
                                    <input type="text" class="txtLabel" id="txtIdMedidorNM" name="txtIdMedidorNM" disabled/>
                                </td>
                            </tr>
                            <tr><td></td></tr>
                            <tr>
                                <td width="20%">(*) MARCA </td>
                                <td width="28%">
                                    <form:select path="listaMarca" class="cmbNADM" id="cmbMarcaNM" name="cmbMarcaNM">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaMarca}" var="tbmarca">
                                            <form:option htmlEscape="" value="${tbmarca.idMarca}" label="${tbmarca.idMarca}-${tbmarca.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td rowspan="22" width="2%"></td>
                                <td rowspan="22" width="2%" style="border-left: 2px solid blue;"></td>
                                <td>(*) ALCANCE (Q3/Q1)</td>
                                <td>
                                    <form:select path="listaAlcance" class="cmbNADM"
                                                 id="cmbAlcanceNM" name="cmbAlcanceNM">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaAlcance}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>
                                <td >(*) MODELO</td>
                                <td>
                                    <select id="cmbModeloNM" name="cmbModeloNM" class="cmbNADM">                                        
                                        <option value="-1"></option>
                                    </select>
                                </td>
                                <td>(*) PMA (bar)</td>
                                <td><input type="text" class="txtNADM" id="txtPmaNM" name="txtPmaNM" maxlength="10" onkeypress="return permite(event,'num');" ></td>
                            </tr>
                            <tr>
                                <td>(*) CONDICI&Oacute;N </td>
                                <td>
                                    <form:select path="listaCondicion" class="cmbNADM"
                                                 id="cmbCondicionNM" name="cmbCondicionNM">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaCondicion}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>(*) TMA (&deg;C)</td>
                                <td><input type="text" class="txtNADM" id="txtTmaNM" name="txtTmaNM" maxlength="10" onkeypress="return permite(event,'num');" ></td>
                            </tr>
                            <tr>
                                <td>(*) CLASE/RATIO</td>
                                <td>
                                    <form:select path="listaClase" class="cmbNADM"
                                                 id="cmbClaseNM" name="cmbClaseNM">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaClase}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>(*) SENSIBILIDAD PERFIL FLUJO</td>
                                <td>
                                    <form:select path="listaSensibilidad" class="cmbNADM"
                                                 id="cmbSensibilidadNM" name="cmbSensibilidadNM">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaSensibilidad}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>
                                <td>(*) CAPACIDAD </td>
                                <td>
                                    <form:select path="listaCapacidad"  class="cmbNADM"
                                                 id="cmbCapacidadNM" name="cmbCapacidadNM">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaCapacidad}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>LUGAR FAB</td>
                                <td>
                                    <form:select path="listaLugar" class="cmbNADM"
                                                 id="cmbLugarNM" name="cmbLugarNM">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaLugar}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>
                                <td>(*) ZONAL </td>
                                <td>
                                    <form:select path="listaProcedencia" class="cmbNADM" id="cmbProcedenciaNM" name="cmbProdencia">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaProcedencia}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>

                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td width="20%">SENTIDO FLUJO</td>
                                <td width="28%">
                                    <form:select path="listaSentido"  class="cmbNADM"
                                                 id="cmbFlujoNM" name="cmbFlujoNM">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaSentido}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>
                                <td>(*) DI&Aacute;M. NOM.</td>
                                <td>
                                    <form:select path="listaDiametro"  class="cmbNADM"
                                                 id="cmbDiametroNM" name="cmbDiametroNM">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaDiametro}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>T. LECTURA</td>
                                <td>
                                    <form:select path="listaTipoLectura"  class="cmbNADM" id="cmbTipoLecturaNM" name="cmbTipoLecturaNM" >
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaTipoLectura}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>
                                <td>(*) AÑO FAB </td>
                                <td ><!--<input type="text" class="txtNADM" id="txtFechaNM" name="txtFechaNM" maxlength="4" >-->
                                    <select id="txtAnioFabNM" name="txtAnioFabNM" style="width:100%">
                                        <option value="-1"></option>
                                        <c:forEach begin="2000" end="${anioActual}" var="i">
                                            <option value="${i}">${i}</option>
                                        </c:forEach>
                                    </select>
                                </td>
                                <td>TIPO</td>
                                <td>
                                    <form:select path="listaTipoMedidor" class="cmbNADM"
                                                 id="cmbTipoNM" name="cmbTipoNM">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaTipoMedidor}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>
                                <td>(*) TIPO MEDICI&Oacute;N</td>
                                <td> 
                                    <form:select path="listaTipoMedicionMedidor" class="cmbNADM"
                                                 id="cmbTipoMedicionNM" name="cmbTipoMedicionNM">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaTipoMedicionMedidor}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>SUB TIPO</td>
                                <td>
                                    <form:select path="listaSubTipoMedidor" class="cmbNADM" id="cmbSubTipoNM" name="cmbSubTipoNM">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaSubTipoMedidor}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>                                
                                <td>(*) ESTADO DE CONSERVACI&Oacute;N</td>
                                <td>
                                    <form:select path="listaEstadoConservacion"  class="cmbNADM"
                                                 id="cmbEstadoConservacionNM" name="cmbEstadoConservacionNM">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaEstadoConservacion}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>T ESFERA</td>
                                <td>
                                    <form:select path="listaEsfera"  class="cmbNADM"
                                                 id="cmbEsferaNM" name="cmbEsferaNM">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaEsfera}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>                                
                                <td>(*) UNID. VERIF. METROL&Oacute;GICA</td>
                                <td>
                                    <form:select path="listaTipoUVM"  class="cmbNADM"
                                                 id="cmbTipoUVM_NM" name="cmbTipoUVM_NM">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaTipoUVM}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>TIPO TRANS.</td>
                                <td>
                                    <form:select path="listaTransmision"  class="cmbNADM"
                                                 id="cmbTransmisionNM" name="cmbTransmisionNM">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaTransmision}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>                                
                                <td>(*) CERTIF. APROB.MODELO</td>
                                <td>
                                    <form:select path="listaTipoCertificadoAprobacion"  class="cmbNADM"
                                                 id="cmbTipoCertificadoAprobacionNM" name="cmbTipoCertificadoAprobacionNM">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaTipoCertificadoAprobacion}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>N° PRECINTO</td>
                                <td><input type="text" class="txtNADM" id="txtPrecintoNM" name="txtPrecintoNM" maxlength="10" onkeypress="return permite(event,'num_car');" ></td>
                            </tr>
                            <tr>                                
                                <td>(*) FABRICANTE</td>
                                <td>
                                    <form:select path="listaFabricante"  class="cmbNADM"
                                                 id="cmbTipoFabricanteNM" name="cmbTipoFabricanteNM">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaFabricante}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>COLOR</td>
                                <td>
                                    <form:select path="listaColor"  class="cmbNADM"
                                                 id="cmbColorNM" name="cmbColorNM">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaColor}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>                                
                                <td> FECHA REGISTRO</td>
                                <td></td>
                                <td>MATERIAL</td>
                                <td>
                                    <form:select path="listaMaterialMedidor"  class="cmbNADM"
                                                 id="cmbMaterialNM" name="cmbMaterialNM">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaMaterialMedidor}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>                                
                                <td>(*) TIPO DE VERIFICACIÓN</td>
                                <td>
                                    <form:select path="listaTipoVerificacionMedidor"  class="cmbNADM"
                                                 id="cmbTipoVerificacionNM" name="cmbTipoVerificacionNM">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaTipoVerificacionMedidor}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td></td>
                                <td></td>
                            </tr>
                            <tr>                                
                                <td>(*) TIPO SOLICITANTE DE VERIFICACIÓN</td>
                                <td>
                                    <form:select path="listaTipoSolicitanteVerificacionMedidor"  class="cmbNADM"
                                                 id="cmbTipoSolicitanteVerificacionNM" name="cmbTipoSolicitanteVerificacionNM">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaTipoSolicitanteVerificacionMedidor}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td></td>
                                <td></td>
                            </tr>
                            <tr>                                
                                <td>(*) CERTIF. VERIFACI&Oacute;N</td>
                                <td><input type="text" class="txtNADM" id="txtCertificadoVerificacionNM" name="txtCertificadoVerificacionNM" maxlength="20" onkeypress="return permite(event,'num_car');" ></td>
                                <td></td>
                                <td></td>
                            </tr>
                            <tr>                                
                                <td>(*) FECHA VERIFACI&Oacute;N</td>
                                <td><input type="text" class="txtNADM" id="txtFechaVerificacionNM" name="txtFechaVerificacionNM" maxlength="10" readonly ></td>
                                <td></td>
                                <td></td>
                            </tr>
                            <tr>                                
                                <td>(*) ERROR RELAT. QPERMANENTE</td>
                                <td><input type="text" class="txtNADM" id="txtErrorRelativoQPermanenteNM" name="txtErrorRelativoQPermanenteNM" maxlength="7" onkeypress="return permite(event,'num');" ></td>
                                <td></td>
                                <td></td>
                            </tr>
                            <tr>                                
                                <td>(*) ERROR RELAT. QTRANSICI&Oacute;N</td>
                                <td><input type="text" class="txtNADM" id="txtErrorRelativoQTransicionNM" name="txtErrorRelativoQTransicionNM" maxlength="7" onkeypress="return permite(event,'num');" ></td>
                                <td></td>
                                <td></td>
                            </tr>
                            <tr>                                
                                <td>(*) ERROR RELAT. QM&Iacute;NIMO</td>
                                <td><input type="text" class="txtNADM" id="txtErrorRelativoQMinimoNM" name="txtErrorRelativoQMinimoNM" maxlength="7" onkeypress="return permite(event,'num');" ></td>
                                <td></td>
                                <td></td>
                            </tr>
                            <tr>                                
                                <td>(*) RESULTADO</td>
                                <td>
                                    <form:select path="listaResultadoVerificacion"  class="cmbNADM"
                                                 id="cmbTipoResultadoVerificacionNM" name="cmbTipoResultadoVerificacionNM">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaResultadoVerificacion}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td></td>
                                <td></td>
                            </tr>
                        </table>
                    </form>
                    <br>
                    <div align="center">                        
                        <button type="button" id="btnGuardarNM"  name="btnGuardarNM" title="GUARDAR MEDIDOR">GUARDAR</button>
                    </div>                    
                </div>                
            </div>
            <br>
        </div>
    </div>
    <div>
        <input id='idFlujoNM' type="hidden" value="${flowExecutionUrl}" />
    </div>
</div>
<div id="dialog-guardarMedidorNM_Cmed">    
</div>
<script>
    iniciar_cmed_nuevoMedidor('${fechaActual.getFecha()}');
    $(document).ready(function(){
        $("#txtCodMedidorNM").focus();
    });
</script>
