<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="administrarMedidorPadre_Cons">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONSULTAR PRUEBAS DE CONTRASTACI&Oacute;n DEL MEDIDOR</p>
            <div>
                <table width="100%" cellspacing="3">
                    <tr>
                        <td colspan="4" class="tdCent">C&Oacute;DIGO DEL MEDIDOR &nbsp;
                            <input type="text" id="txtCodMedidorAdm_Cons" title="INGRESAR C&Oacute:DIGO DE MEDIDOR" name="txtCodMedidorAdm_Cons" onkeydown="return permiteOnkeyDown(event,'num_car_guion');" maxlength="20" size="40" style="text-align:center;"/>
                            <button type="button" id="btnBuscarAdm_Cons" name="btnBuscarAdm_Cons"  title="BUSCAR MEDIDOR" >BUSCAR</button>
                            <button type="button" id="btnBusqAvanz_Cons"  name="btnBusqAvanz_Cons" title="IR A BUSQUEDA AVANZADA">B&Uacute;SQUEDA AVANZADA</button></td>
                    </tr>
                </table>
            </div>
            <hr><div id="mensaAdm_Cons" class="mensaje"><span class="lbinfo">LA CANTIDAD M&Iacute;NIMA DE D&Iacute;GITOS DEL C&Oacute;DIGO DEL MEDIDOR ES 4</span></div> <hr>
            <div class="w80">
                <table class="w100 tdCent">
                    <tr>
                        <td width="50" align="left">Medidor </td>
                        <td width="150"><input type="text"  id="divCodMedidor_Cons" class="txtLabel" align="left" disabled></td>
                        <td width="100" align="left">Suministro </td>
                        <td><input type="text" id="labelCliente_Cons" align="left" class="txtLabel" disabled></td>
                    </tr>
                    <tr>
                        <td width="50" align="left">Estado </td>
                        <td width="150"><input type="text" id="estadoMedidor_Cons" class="txtLabel" align="left" disabled></td>
                        <td width="100" align="left">Direcci&oacute;n </td>
                        <td><input type="text" id="labelDireccion_Cons" align="left" class="txtLabel" disabled></td>
                    </tr>
                    <tr>
                        <td width="50" align="left">Provincia</td>
                        <td width="150"><input type="text" id="proviSuminitroMedidor_Cons" class="txtLabel" align="left" disabled></td>
                        <td width="100" align="left">Distrito</td>
                        <td><input type="text" id="distritoSuministroMedidor_Cons" align="left" class="txtLabel" disabled></td>
                    </tr>
                </table>
            </div>
            <br /> 
            <div id="tabs_Admin_med_Cons">
                <ul>
                    <li><a id="t_tabs_1_Cons" href="#tabs-1_Cons">Generales</a></li>
                    <li><a id="t_tabs_2_Cons" href="#tabs-2_Cons"><div id="">Movimientos</div></a></li>
                    <li><a id="t_tabs_3_Cons" href="#tabs-3_Cons"><div id="">Pruebas contrastaci&oacute;n</div></a></li>

                </ul>
                <div id="tabs-1_Cons">
                    <form action=""  id="frmMedidorAdministrado_Cons">
                        <table width="85%" align="center">
                            <tr>
                                <td width="20%">(*)MARCA </td>
                                <td width="28%">
                                    <form:select path="listaMarca" class="cmbNADM" id="cmbMarca_Cons" name="cmbMarca_Cons">
                                        <form:option htmlEscape="" value="-1" label=""></form:option>
                                        <c:forEach items="${listaMarca}" var="tbmarca">
                                            <form:option htmlEscape="" value="${tbmarca.idMarca}" label="${tbmarca.idMarca}-${tbmarca.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td rowspan="9" width="2%"></td>
                                <td rowspan="12" width="2%" style="border-left: 2px solid blue;"></td>
                                <td width="20%">SENTIDO FLUJO:</td>
                                <td width="28%">
                                    <form:select path="listaSentido"  class="cmbNADM"
                                                 id="cmbFlujo_Cons" name="cmbFlujo_Cons">
                                        <form:option htmlEscape="" value="-1" label=""></form:option>
                                        <c:forEach items="${listaSentido}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>
                                <td >(*)MODELO</td>
                                <td>
                                    <select id="cmbModelo_Cons" name="cmbModelo_Cons" class="cmbNADM">
                                        <option value="-1"></option>
                                    </select>
                                </td>
                                <td>T.LECTURA</td>
                                <td>
                                    <form:select path="listaTipoLectura"  class="cmbNADM" id="cmbTipoLectura_Cons" name="cmbTipoLectura_Cons" >
                                        <form:option htmlEscape="" value="-1" label=""></form:option>
                                        <c:forEach items="${listaTipoLectura}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>
                                <td>(*)CONDICI&Oacute;N </td>
                                <td>
                                    <form:select path="listaCondicion" class="cmbNADM"
                                                 id="cmbCondicion_Cons" name="cmbCondicion_Cons">
                                        <form:option htmlEscape="" value="-1" label=""></form:option>
                                        <c:forEach items="${listaCondicion}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>TIPO</td>
                                <td>
                                    <form:select path="listaTipoMedidor" class="cmbNADM"
                                                 id="cmbTipo_Cons" name="cmbTipo_Cons">
                                        <form:option htmlEscape="" value="-1" label=""></form:option>
                                        <c:forEach items="${listaTipoMedidor}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>
                                <td>(*)CLASE</td>
                                <td>
                                    <form:select path="listaClase" class="cmbNADM"
                                                 id="cmbClase_Cons" name="cmbClase_Cons">
                                        <form:option htmlEscape="" value="-1" label=""></form:option>
                                        <c:forEach items="${listaClase}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>SUB TIPO</td>
                                <td>
                                    <form:select path="listaSubTipoMedidor" class="cmbNADM" id="cmbSubTipo_Cons" name="cmbSubTipo_Cons">
                                        <form:option htmlEscape="" value="-1" label=""></form:option>
                                        <c:forEach items="${listaSubTipoMedidor}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>
                                <td>(*)CAPACIDAD</td>
                                <td>
                                    <form:select path="listaCapacidad"  class="cmbNADM"
                                                 id="cmbCapacidad_Cons" name="cmbCapacidad_Cons">
                                        <form:option htmlEscape="" value="-1" label=""></form:option>
                                        <c:forEach items="${listaCapacidad}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>T.ESFERA</td>
                                <td>
                                    <form:select path="listaEsfera"  class="cmbNADM"
                                                 id="cmbEsfera_Cons" name="cmbEsfera_Cons">
                                        <form:option htmlEscape="" value="-1" label=""></form:option>
                                        <c:forEach items="${listaEsfera}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>
                                <td>(*)PROCEDENCIA</td>
                                <td>
                                    <form:select path="listaProcedencia" class="cmbNADM" id="cmbProcedencia_Cons" name="cmbProcedencia_Cons">
                                        <form:option htmlEscape="" value="-1" label=""></form:option>
                                        <c:forEach items="${listaProcedencia}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>TIPO TRANS</td>
                                <td>
                                    <form:select path="listaTransmision"  class="cmbNADM"
                                                 id="cmbTransmision_Cons" name="cmbTransmision_Cons">
                                        <form:option htmlEscape="" value="-1" label=""></form:option>
                                        <c:forEach items="${listaTransmision}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>
                                <td>(*)DIAM. NOM.</td>
                                <td>
                                    <form:select path="listaDiametro"  class="cmbNADM"
                                                 id="cmbDiametro_Cons" name="cmbDiametro_Cons">
                                        <form:option htmlEscape="" value="-1" label=""></form:option>
                                        <c:forEach items="${listaDiametro}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>N°PRECINTO</td>
                                <td><input type="text" class="txtNADM" id="txtPrecinto_Cons" name="txtPrecinto_Cons" maxlength="10" onkeypress="return permite(event,'num_car');" ></td>
                            </tr>
                            <tr>
                                <td>(*)AÑO FAB</td>
                                <td> <input type="text" class="txtNADM" id="txtFecha_Cons" name="txtFecha_Cons" maxlength="4" >

                                </td>

                                <td>COLOR</td>
                                <td>
                                    <form:select path="listaColor"  class="cmbNADM"
                                                 id="cmbColor_Cons" name="cmbColor_Cons">
                                        <form:option htmlEscape="" value="-1" label=""></form:option>
                                        <c:forEach items="${listaColor}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>
                                <td>(*)TIPO MEDICI&Oacute;N</td>
                                <td>
                                    <form:select path="listaTipoMedicionMedidor" class="cmbNADM"
                                                 id="cmbTipoMedicion_Cons" name="cmbTipoMedicion_Cons">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaTipoMedicionMedidor}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td>MATERIAL </td>
                                <td>
                                    <form:select path="listaMaterial"  class="cmbNADM"
                                                 id="cmbMaterial_Cons" name="cmbMaterial_Cons">
                                        <form:option htmlEscape="" value="-1" label=""></form:option>
                                        <c:forEach items="${listaMaterial}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>
                                <td>LUGAR FAB</td>
                                <td>
                                    <form:select path="listaLugar" class="cmbNADM"
                                                 id="cmbLugar_Cons" name="cmbLugar_Cons">
                                        <form:option htmlEscape="" value="-1" label=""></form:option>
                                        <c:forEach items="${listaLugar}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                            </tr>
                            <tr>                                
                                <td>(*)UNID. VERIF. METROL&Oacute;GICA</td>
                                <td>
                                    <form:select path="listaTipoUVM"  class="cmbNADM"
                                                 id="cmbTipoUVM_Cons" name="cmbTipoUVM_Cons">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaTipoUVM}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td></td>
                                <td>
                                </td>
                            </tr>
                            <tr>                                
                                <td>(*)CERTIF. APROB.MODELO</td>
                                <td>
                                    <form:select path="listaTipoCertificadoAprobacion"  class="cmbNADM"
                                                 id="cmbTipoCertificadoAprobacion_Cons" name="cmbTipoCertificadoAprobacion_Cons">
                                        <form:option value="-1" label=""></form:option>
                                        <c:forEach items="${listaTipoCertificadoAprobacion}" var="tbobjeto">
                                            <form:option htmlEscape="" value="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}" label="${tbobjeto.tbObjetoTipoPK.idObjetoTipo}-${tbobjeto.descripcion}"></form:option>
                                        </c:forEach>
                                    </form:select>
                                </td>
                                <td></td>
                                <td>
                                </td>
                            </tr>
                            <p></p>
                            <tr>
                                <td colspan="6" align="center">
                                </td>
                            </tr>
                        </table>
                    </form>
                </div>
                <div id="tabs-2_Cons">
                    <br/><br/>
                    <div id="tabs-2_1_Cons"></div>
                    <p></p>
                </div>

                <form id="frmConsMedidor" name="frmConsMedidor" action="ReporteContrast_Cons.htm" method="post">
                    <div id="tabs-3_Cons">
                        <label id="msjReporteConsultaActa"></label><br/><br/>
                        <div id="tabs-3_1_Cons"></div>
                        <p></p>
                    </div>
                </form>
            </div>

        </div>
    </div>
    <input type='hidden' id="idFlujoCM_Cmed" value="${flowExecutionUrl}"/>
    <input type='hidden' id="autobuscar_Cmed" value="${idMedidorPreBuscar_Cons}"/>
    <script type="text/javascript">
        inicia_cmed_consultarPruebaConstrastacion();
        $(document).ready(function(){
            $("#txtCodMedidorAdm_Cons").focus();
        });
   </script>
