<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="administrarMedidorPadre">
    <div class="toggler" id="administrarMedidorPadre_prin" style="display: none">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ADMINISTRAR MEDIDOR</p>
            <div>
                <table width="100%" align="center" cellspacing="3">
                    <tr>
                        <td>
                            <input type="hidden" id="idFlujo_AdminMedidor" value="${flowExecutionUrl}" />
                            <input type="hidden" id="autobuscar_AdminMedidor" value="${idMedidorPreBuscar}" />
                        </td>
                    </tr>
                    <tr>
                        <td colspan="4" class="tdCent">C&Oacute;DIGO DEL MEDIDOR  &nbsp; 
                            <input type="text" id="txtCodMedidorAdm_Ad" name="txtCodMedidorAdm_Ad" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" maxlength="20" size="40" title="INGRESE EL C&Oacute;DIGO DEL MEDIDOR A ADMINISTRAR"/>
                            <button type="button" id="btnBuscarAdm_Ad" name="btnBuscarAdm_Ad" title="BUSCAR MEDIDOR PARA ADMINISTARLO">BUSCAR</button>
                            <button type="button" id="btnBusqAvanz_Ad"  name="btnBusqAvanz_Ad" title="IR A B&Uacute;SQUEDA AVANZADA DE MEDIDORES">B&Uacute;SQUEDA AVANZADA</button>
                        </td>
                    </tr>    
                </table>
            </div>
            <hr><div id="mensaAdm" class="mensaje"><span class="lbinfo">LA CANTIDAD M&Iacute;NIMA DE D&Iacute;GITOS DEL C&Oacute;DIGO DEL MEDIDOR ES 4</span></div> <hr>
            <div class="w80">
                <table class="w100 tdCent">
                    <tr>
                        <td width="50" align="left">Medidor</td>
                        <td width="150"><input type="text"  id="divCodMedidor_Ad" class="txtLabel" align="left" disabled></td>
                        <td width="100" align="left">Suministro </td>
                        <td><input type="text" id="labelCliente_Ad" align="left" class="txtLabel" disabled></td>
                    </tr>
                    <tr>
                        <td width="50" align="left">Estado</td>
                        <td width="150"><input type="text" id="estadoMedidor_Ad" class="txtLabel" align="left" disabled></td>
                        <td width="100" align="left">Direcci&oacute;n </td>
                        <td><input type="text" id="labelDireccion_Ad" align="left" class="txtLabel" disabled></td>
                    </tr>
                    <tr>
                        <td width="50" align="left">Provincia</td>
                        <td width="150"><input type="text" id="proviSuminitroMedidor_Ad" class="txtLabel" align="left" disabled></td>
                        <td width="100" align="left">Distrito</td>
                        <td><input type="text" id="distritoSuministroMedidor_Ad" align="left" class="txtLabel" disabled></td>
                    </tr>
                </table>                
            </div>            
            <br />            
            <div id="tabs_admin_med" class="h370px" style="width:98%">
                <ul>
                    <li><a id="t_tabs_1" href="#tabs-1">Generales</a></li>
                    <li><a id="t_tabs_2" href="#tabs-2"><div id="">Movimientos</div></a></li>
                    <li><a id="t_tabs_3" href="#tabs-3"><div id="">Pruebas de contrastaci&oacute;n</div></a></li>
                    <li><a id="t_tabs_4" href="#tabs-4"><div id="">Planes de mantenimiento</div></a></li>
                    <li><a id="t_tabs_5" href="#tabs-5"><div id="">Precintos</div></a></li>
                </ul>
                <div id="tabs-1">
                    <form action=""  id="frmMedidorAdministrado">
                        <table width="85%" align="center">

                            <tr>
                                <td width="20%">(*)MARCA </td>
                                <td width="28%">
                                    <form:select path="listaMarca" class="cmbNADM" id="cmbMarca_Ad" name="cmbMarca_Ad">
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
                                                 id="cmbAlcanceAD" name="cmbAlcanceAD">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaAlcance}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>
                                <td >(*)MODELO</td>
                                <td>
                                    <select id="cmbModelo_Ad" name="cmbModelo_Ad" class="cmbNADM">
                                        <option value="-1"></option>
                                    </select>
                                </td>
                                <td>(*) PMA (bar)</td>
                                <td><input type="text" class="txtNADM" id="txtPmaAD" name="txtPmaAD" maxlength="10" onkeypress="return permite(event, 'num');" ></td>
                            </tr>
                            <tr>
                                <td>(*)CONDICI&Oacute;N</td>
                                <td>
                                    <form:select path="listaCondicion" class="cmbNADM"
                                                 id="cmbCondicion_Ad" name="cmbCondicion_Ad">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaCondicion}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>(*) TMA (&deg;C)</td>
                                <td><input type="text" class="txtNADM" id="txtTmaAD" name="txtTmaAD" maxlength="10" onkeypress="return permite(event, 'num');" ></td>
                            </tr>
                            <tr>
                                <td>(*)CLASE/RATIO</td>
                                <td>
                                    <form:select path="listaClase" class="cmbNADM"
                                                 id="cmbClase_Ad" name="cmbClase_Ad">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaClase}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>(*) SENSIBILIDAD PERFIL FLUJO</td>
                                <td>
                                    <form:select path="listaSensibilidad" class="cmbNADM"
                                                 id="cmbSensibilidadAD" name="cmbSensibilidadAD">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaSensibilidad}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>
                                <td>(*)CAPACIDAD</td>
                                <td>
                                    <form:select path="listaCapacidad"  class="cmbNADM"
                                                 id="cmbCapacidad_Ad" name="cmbCapacidad_Ad">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaCapacidad}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>LUGAR FAB</td>
                                <td>
                                    <form:select path="listaLugar" class="cmbNADM"
                                                 id="cmbLugar_Ad" name="cmbLugar_Ad">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaLugar}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>
                                <td>(*)ZONAL</td>
                                <td>
                                    <form:select path="listaProcedencia" class="cmbNADM" id="cmbProcedencia_Ad" name="cmbProcedencia_Ad">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaProcedencia}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td width="20%">SENTIDO FLUJO</td>
                                <td width="28%">
                                    <form:select path="listaSentido"  class="cmbNADM"
                                                 id="cmbFlujo_Ad" name="cmbFlujo_Ad">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaSentido}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>
                                <td>(*)DIAM. NOM.</td>
                                <td>
                                    <form:select path="listaDiametro"  class="cmbNADM"
                                                 id="cmbDiametro_Ad" name="cmbDiametro_Ad">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaDiametro}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>T. LECTURA</td>
                                <td>
                                    <form:select path="listaTipoLectura"  class="cmbNADM" id="cmbTipoLectura_Ad" name="cmbTipoLectura_Ad" >
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaTipoLectura}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>
                                <td>(*)AÑO FAB</td>
                                <td>
                                    <select id="txtFecha_Ad" name="txtFecha_Ad" style="width:100%">
                                        <option value="-1"></option>
                                        <c:forEach begin="2000" end="${anioActual}" var="i">
                                            <option value="${i}">${i}</option>
                                        </c:forEach>
                                    </select>
                                </td>
                                <td>TIPO</td>
                                <td>
                                    <form:select path="listaTipoMedidor" class="cmbNADM"
                                                 id="cmbTipo_Ad" name="cmbTipo_Ad">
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
                                                 id="cmbTipoMedicion_Ad" name="cmbTipoMedicion_Ad">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaTipoMedicionMedidor}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>SUB TIPO</td>
                                <td>
                                    <form:select path="listaSubTipoMedidor" class="cmbNADM" id="cmbSubTipo_Ad" name="cmbSubTipo_Ad">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaSubTipoMedidor}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>
                                <td>(*)ESTADO DE CONSERVACION</td>
                                <td>
                                    <form:select path="listaEstadoConservacion"  class="cmbNADM"
                                                 id="cmbEstadoConservacion_Ad" name="cmbEstadoConservacion_Ad">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaEstadoConservacion}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>T ESFERA</td>
                                <td>
                                    <form:select path="listaEsfera"  class="cmbNADM"
                                                 id="cmbEsfera_Ad" name="cmbEsfera_Ad">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaEsfera}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>                                
                                <td>(*)UNID. VERIF. METROL&Oacute;GICA</td>
                                <td>
                                    <form:select path="listaTipoUVM"  class="cmbNADM"
                                                 id="cmbTipoUVM_Ad" name="cmbTipoUVM_Ad">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaTipoUVM}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>TIPO TRANS.</td>
                                <td>
                                    <form:select path="listaTransmision"  class="cmbNADM"
                                                 id="cmbTransmision_Ad" name="cmbTransmision_Ad">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaTransmision}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>                                
                                <td>(*)CERTIF. APROB.MODELO</td>
                                <td>
                                    <form:select path="listaTipoCertificadoAprobacion"  class="cmbNADM"
                                                 id="cmbTipoCertificadoAprobacion_Ad" name="cmbTipoCertificadoAprobacion_Ad">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaTipoCertificadoAprobacion}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>N° PRECINTO</td>
                                <td><input type="text" class="txtNADM" id="txtPrecinto_Ad" name="txtPrecinto_Ad" maxlength="10" onkeypress="return permite(event, 'num');" ></td>
                            </tr>
                            <tr>                                
                                <td>(*) FABRICANTE</td>
                                <td>
                                    <form:select path="listaFabricante"  class="cmbNADM"
                                                 id="cmbTipoFabricanteAD" name="cmbTipoFabricanteAD">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaFabricante}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>COLOR</td>
                                <td>
                                    <form:select path="listaColor"  class="cmbNADM"
                                                 id="cmbColor_Ad" name="cmbColor_Ad">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaColor}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>
                                <td>FECHA DE REGISTRO</td>
                                <td>
                                    <input type="text" id="txtFechaRegistroM_Ad" name="txtFechaRegistroM_Ad" class="txtLabel" disabled>
                                </td>
                                <td>MATERIAL</td>
                                <td>
                                    <form:select path="listaMaterial"  class="cmbNADM"
                                                 id="cmbMaterial_Ad" name="cmbMaterial_Ad">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaMaterial}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>                                
                                <td>(*) TIPO DE VERIFICACIÓN</td>
                                <td>
                                    <form:select path="listaTipoVerificacionMedidor"  class="cmbNADM"
                                                 id="cmbTipoVerificacion_Ad" name="cmbTipoVerificacion_Ad">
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
                                                 id="cmbTipoSolicitanteVerificacion_Ad" name="cmbTipoSolicitanteVerificacion_Ad">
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
                                <td><input type="text" class="txtNADM" id="txtCertificadoVerificacion_Ad" name="txtCertificadoVerificacion_Ad" maxlength="20" onkeypress="return permite(event,'num_car');" ></td>
                                <td></td>
                                <td></td>
                            </tr>
                            <tr>                                
                                <td>(*) FECHA VERIFACI&Oacute;N</td>
                                <td><input type="text" class="txtNADM" id="txtFechaVerificacion_Ad" name="txtFechaVerificacion_Ad" maxlength="10" readonly ></td>
                                <td></td>
                                <td></td>
                            </tr>
                            <tr>                                
                                <td>(*) ERROR RELAT. QPERMANENTE</td>
                                <td><input type="text" class="txtNADM" id="txtErrorRelativoQPermanente_Ad" name="txtErrorRelativoQPermanente_Ad" maxlength="7" onkeypress="return permite(event,'num');" ></td>
                                <td></td>
                                <td></td>
                            </tr>
                            <tr>                                
                                <td>(*) ERROR RELAT. QTRANSICI&Oacute;N</td>
                                <td><input type="text" class="txtNADM" id="txtErrorRelativoQTransicion_Ad" name="txtErrorRelativoQTransicion_Ad" maxlength="7" onkeypress="return permite(event,'num');" ></td>
                                <td></td>
                                <td></td>
                            </tr>
                            <tr>                                
                                <td>(*) ERROR RELAT. QM&Iacute;NIMO</td>
                                <td><input type="text" class="txtNADM" id="txtErrorRelativoQMinimo_Ad" name="txtErrorRelativoQMinimo_Ad" maxlength="7" onkeypress="return permite(event,'num');" ></td>
                                <td></td>
                                <td></td>
                            </tr>
                            <tr>                                
                                <td>(*) RESULTADO</td>
                                <td>
                                    <form:select path="listaResultadoVerificacion"  class="cmbNADM"
                                                 id="cmbTipoResultadoVerificacion_Ad" name="cmbTipoResultadoVerificacion_Ad">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaResultadoVerificacion}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td></td>
                                <td></td>
                            </tr>
                            <tr>                                                           
                                <td colspan="6" align="center" rowspan="2"> 
                                    <br></br>
                                    <security:authorize access="hasAnyAuthority('PERFIL_CM_MODMED')">
                                        <button type="button" id="btnActualizarM_Ad" name="btnActualizarM_Ad" title="ACTUALIZAR MEDIDOR" onclick="actualizarMedidor();">ACTUALIZAR</button>&nbsp;&nbsp;&nbsp;&nbsp;
                                        <button type="button" id="btnEliminarM_Ad" name="btnEliminarM_Ad" title="ELIMINAR MEDIDOR" onclick="$('#dialog-ConfirmElim').dialog('open');" >ELIMINAR</button>
                                    </security:authorize>
                                </td>
                            </tr>
                        </table>
                    </form>
                </div>
                <div id="tabs-2">
                    <div id="tabs-2_1"></div>
                    <br />
                    <div>
                    </div><br>
                    <div id="idbtnNuevoMov_Adi">
                        <security:authorize access="hasAnyAuthority('PERFIL_CM_REGMOV')">
                            <button type='button' id='btnNuevoMov_Ad' name='btnNuevoMov_Ad' title="REGISTRAR UN MOVIMIENTO DEL MEDIDOR" >NUEVO</button>
                        </security:authorize>
                    </div>
                </div>
                <div id="tabs-3">
                    <div id="tabs-3_1"></div>
                    <p></p>
                    <div id="idBtnPrue"></div>
                </div>
                <div id="tabs-4">
                    <div id="tabs-4_1"></div>
                    <p></p>
                </div>
                <div id="tabs-5">
                    <div id="tabs-5_1"></div>
                    <security:authorize access="hasAnyAuthority('PERFIL_CM_MODMED')">
                        <div id="idBtnPrecinto">
                            <p></p>
                            <button type='button' id='btnNuevoPre_Ad' name='btnNuevoPre_Ad'  title="REGISTRAR UN NUEVO PRECINTO DEL MEDIDOR">NUEVO</button>
                        </div>
                    </security:authorize>
                </div>                
            </div>
            <p>&nbsp;
        </div>
    </div>
</div>
<div id="dialog-ConfirmActualizar">    
</div>
<div id="dialog-ConfirmElim">    
</div>
<script type="text/javascript">
    inicia_cmed_administrarMedidor('${fechaActual.getFecha()}');
    $(document).ready(function () {
        $("#administrarMedidorPadre_prin").show();
    <c:if test="${numTab!=null}">
        $("#tabs_admin_med").tabs('option', 'selected',<c:out value="${numTab}"></c:out>);
    </c:if>
        $("#txtCodMedidorAdm_Ad").focus();
    });
</script>
